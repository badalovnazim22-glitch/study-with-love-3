package com.studywithlove.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.widget.Toast;

import androidx.core.content.FileProvider;

import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public final class AppUpdater {
    private static final String RELEASE_API =
            "https://api.github.com/repos/badalovnazim22-glitch/study-with-love-3/releases/latest";
    private static final String APK_URL =
            "https://github.com/badalovnazim22-glitch/study-with-love-3/releases/latest/download/app-release.apk";
    private static final String PREFS = "study_app_updates";
    private static final String PENDING_APK = "pending_apk";
    private static final String PENDING_VERSION = "pending_version";
    private static final String INSTALL_LAUNCHED = "install_launched";
    private static final String LAST_AUTO_CHECK = "last_auto_check";
    private static final String LAST_OFFERED_VERSION = "last_offered_version";
    private static volatile String latestReleaseNotes = "";
    private static volatile String latestReleaseApkUrl = APK_URL;
    public interface DownloadObserver {
        void onProgress(int percent, boolean known);
        void onFinished(boolean success);
    }
    private static volatile DownloadObserver downloadObserver;
    public static void setDownloadObserver(DownloadObserver observer) { downloadObserver = observer; }
    private static void publishDownloadProgress(int percent, boolean known) {
        DownloadObserver observer=downloadObserver;
        if(observer!=null) observer.onProgress(percent,known);
    }
    private static void publishDownloadFinished(boolean success) {
        DownloadObserver observer=downloadObserver;
        if(observer!=null) observer.onFinished(success);
    }
    private static final int MAX_APK_BYTES = 100 * 1024 * 1024;
    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    private static final String UPDATE_CHANNEL = "app_updates";
    private static final String UPDATE_ACTION = "com.studywithlove.app.CHECK_UPDATES";
    private static final String LAST_NOTIFIED_VERSION = "last_notified_version";

    public static void scheduleAutomaticChecks(android.content.Context context) {
        try {
            android.app.AlarmManager alarm=(android.app.AlarmManager)context.getSystemService(android.content.Context.ALARM_SERVICE);
            if(alarm==null)return;
            Intent intent=new Intent(context,UpdateCheckReceiver.class).setAction(UPDATE_ACTION);
            int flags=PendingIntent.FLAG_UPDATE_CURRENT;
            if(Build.VERSION.SDK_INT>=23)flags|=PendingIntent.FLAG_IMMUTABLE;
            PendingIntent pending=PendingIntent.getBroadcast(context,7732,intent,flags);
            alarm.setInexactRepeating(android.app.AlarmManager.RTC_WAKEUP,System.currentTimeMillis()+android.app.AlarmManager.INTERVAL_HALF_DAY,android.app.AlarmManager.INTERVAL_HALF_DAY,pending);
        } catch(Exception ignored) {}
    }

    public static void checkAndNotify(android.content.Context context, Runnable completion) {
        if(context==null){if(completion!=null)completion.run();return;}
        new Thread(()->{
            try {
                String latest=fetchLatestVersion();
                android.content.pm.PackageInfo info=context.getPackageManager().getPackageInfo(context.getPackageName(),0);
                String current=info.versionName==null?"0":info.versionName;
                if(compareVersions(latest,current)<=0)return;
                android.content.SharedPreferences p=context.getSharedPreferences(PREFS,android.content.Context.MODE_PRIVATE);
                if(latest.equals(p.getString(LAST_NOTIFIED_VERSION,"")))return;
                if(Build.VERSION.SDK_INT>=33 && context.checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)!=android.content.pm.PackageManager.PERMISSION_GRANTED)return;
                android.app.NotificationManager manager=(android.app.NotificationManager)context.getSystemService(android.content.Context.NOTIFICATION_SERVICE);
                if(manager==null)return;
                if(Build.VERSION.SDK_INT>=26){
                    android.app.NotificationChannel channel=new android.app.NotificationChannel(UPDATE_CHANNEL,"Обновления приложения",android.app.NotificationManager.IMPORTANCE_DEFAULT);
                    channel.setDescription("Сообщения о новых версиях Study with Love");
                    manager.createNotificationChannel(channel);
                }
                Intent open=new Intent(context,MainActivity.class);
                open.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP|Intent.FLAG_ACTIVITY_NEW_TASK);
                open.putExtra("show_update_prompt",true);
                int piFlags=PendingIntent.FLAG_UPDATE_CURRENT;
                if(Build.VERSION.SDK_INT>=23)piFlags|=PendingIntent.FLAG_IMMUTABLE;
                PendingIntent tap=PendingIntent.getActivity(context,7733,open,piFlags);
                String note=latestReleaseNotes==null?"":latestReleaseNotes.trim();
                if(note.length()>120)note=note.substring(0,117)+"…";
                if(note.isEmpty())note="Установи последнюю версию с новыми улучшениями.";
                androidx.core.app.NotificationCompat.Builder builder=new androidx.core.app.NotificationCompat.Builder(context,UPDATE_CHANNEL)
                    .setSmallIcon(R.drawable.ic_notification)
                    .setContentTitle("Доступна новая версия Study with Love")
                    .setContentText("Версия "+latest+" · "+note)
                    .setStyle(new androidx.core.app.NotificationCompat.BigTextStyle().bigText("Версия "+latest+". "+note))
                    .setPriority(androidx.core.app.NotificationCompat.PRIORITY_DEFAULT)
                    .setAutoCancel(true)
                    .setContentIntent(tap);
                manager.notify(7732,builder.build());
                p.edit().putString(LAST_NOTIFIED_VERSION,latest).apply();
            } catch(Exception ignored) {} finally {
                if(completion!=null)completion.run();
            }
        },"app-update-notification-check").start();
    }

    private static android.content.Context dialogContext(Activity activity){
        android.content.SharedPreferences prefs=activity.getSharedPreferences("study_progress",Activity.MODE_PRIVATE);
        ThemePalette palette=ThemePalette.resolve(activity,prefs);
        android.view.ContextThemeWrapper themed=new android.view.ContextThemeWrapper(activity,
                palette.dark?R.style.AppDialogDark:R.style.AppDialogLight);
        themed.getTheme().applyStyle(ThemePalette.accentStyleForColor(palette.accent),true);
        return themed;
    }

    private static int[] palette(Activity activity){
        android.content.SharedPreferences prefs=activity.getSharedPreferences("study_progress",Activity.MODE_PRIVATE);
        ThemePalette p=ThemePalette.resolve(activity,prefs);
        return new int[]{p.accent,p.surface,p.soft,p.text,p.muted,p.border};
    }
    private AppUpdater() {}

    public static void checkAndOffer(Activity activity) { check(activity, true, null); }
    public static void checkAndOffer(Activity activity, Runnable completion) { check(activity, true, completion); }

    public static void checkAutomatically(Activity activity) {
        if(activity==null || activity.isFinishing()) return;
        android.content.SharedPreferences p=activity.getSharedPreferences(PREFS,Activity.MODE_PRIVATE);
        long last=p.getLong(LAST_AUTO_CHECK,0L);
        if(System.currentTimeMillis()-last<12L*60L*60L*1000L)return;
        check(activity,false,null);
    }

    private static void check(Activity activity, boolean manual, Runnable completion) {
        if(activity==null || activity.isFinishing())return;
        ProgressDialog progress=null;
        if(manual){progress=new ProgressDialog(dialogContext(activity));progress.setMessage("Проверяем наличие обновлений…");progress.setCancelable(false);progress.show();}
        final ProgressDialog shownProgress=progress;
        new Thread(() -> {
            String latestVersion=null;String error=null;
            try {
                latestVersion=fetchLatestVersion();
                if(latestVersion==null || latestVersion.trim().isEmpty())throw new Exception("Latest release version is empty");
            } catch(Exception e){error="Не удалось проверить обновления. Проверь подключение к интернету и попробуй ещё раз.";}
            final String foundVersion=latestVersion;final String failure=error;
            if(failure==null && !manual) activity.getSharedPreferences(PREFS,Activity.MODE_PRIVATE).edit().putLong(LAST_AUTO_CHECK,System.currentTimeMillis()).apply();
            MAIN.post(()->{
                try {
                    if(activity.isFinishing() || (Build.VERSION.SDK_INT>=17 && activity.isDestroyed()))return;
                    if(shownProgress!=null)shownProgress.dismiss();
                    if(failure!=null){if(manual)Toast.makeText(activity,failure,Toast.LENGTH_LONG).show();return;}
                    String current=installedVersion(activity);
                    if(compareVersions(foundVersion,current)<=0){
                        if(manual)showNoUpdatesDialog(activity,current);
                        return;
                    }
                    android.content.SharedPreferences p=activity.getSharedPreferences(PREFS,Activity.MODE_PRIVATE);
                    String pendingVersion=p.getString(PENDING_VERSION,"");
                    if(!pendingVersion.isEmpty() && compareVersions(foundVersion,pendingVersion)>0){
                        String pendingPath=p.getString(PENDING_APK,"");
                        if(!pendingPath.isEmpty()){File stale=new File(pendingPath);if(stale.isFile())stale.delete();}
                        p.edit().remove(PENDING_APK).remove(PENDING_VERSION).remove(INSTALL_LAUNCHED).apply();
                    }
                    if(!manual && foundVersion.equals(p.getString(LAST_OFFERED_VERSION,"")))return;
                    p.edit().putString(LAST_OFFERED_VERSION,foundVersion).apply();
                    showUpdateScreen(activity,foundVersion,manual);
                } finally {
                    if(completion!=null)completion.run();
                }
            });
        },"app-update-check").start();
    }

    private static void showUpdateScreen(Activity activity,String version,boolean manual){
        int pad=(int)(activity.getResources().getDisplayMetrics().density*18);
        int[] colors=palette(activity);int accent=colors[0],surface=colors[1],soft=colors[2],ink=colors[3],muted=colors[4],border=colors[5];
        android.widget.LinearLayout panel=new android.widget.LinearLayout(activity);
        panel.setOrientation(android.widget.LinearLayout.VERTICAL);panel.setGravity(android.view.Gravity.CENTER_HORIZONTAL);
        panel.setPadding(pad,pad,pad,pad);
        panel.setBackground(roundRect(surface,32,border,activity));panel.setClipToOutline(true);
        android.widget.TextView title=new android.widget.TextView(activity);title.setText("Доступно обновление");title.setTextColor(ink);title.setTextSize(20);title.setTypeface(android.graphics.Typeface.DEFAULT,android.graphics.Typeface.BOLD);title.setGravity(android.view.Gravity.CENTER);panel.addView(title,new android.widget.LinearLayout.LayoutParams(-1,-2));
        android.widget.TextView versionLabel=new android.widget.TextView(activity);versionLabel.setText("Версия "+version);versionLabel.setTextColor(accent);versionLabel.setTextSize(13);versionLabel.setTypeface(android.graphics.Typeface.DEFAULT,android.graphics.Typeface.BOLD);versionLabel.setGravity(android.view.Gravity.CENTER);versionLabel.setPadding(0,pad/3,0,0);panel.addView(versionLabel,new android.widget.LinearLayout.LayoutParams(-1,-2));
        android.widget.LinearLayout actions=new android.widget.LinearLayout(activity);
        actions.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        actions.setGravity(android.view.Gravity.CENTER);
        android.widget.TextView notes=new android.widget.TextView(activity);
        notes.setText("Что нового");notes.setTextColor(accent);notes.setTextSize(11);notes.setTypeface(android.graphics.Typeface.DEFAULT,android.graphics.Typeface.BOLD);
        notes.setGravity(android.view.Gravity.CENTER);notes.setBackground(roundRect(soft,18,0,activity));notes.setClickable(true);
        android.widget.LinearLayout.LayoutParams notesButtonLp=new android.widget.LinearLayout.LayoutParams(0,dp(activity,46),1f);notesButtonLp.rightMargin=dp(activity,4);
        actions.addView(notes,notesButtonLp);
        android.widget.TextView later=new android.widget.TextView(activity);
        later.setText("Позже");later.setTextColor(muted);later.setTextSize(14);later.setTypeface(android.graphics.Typeface.DEFAULT,android.graphics.Typeface.BOLD);
        later.setGravity(android.view.Gravity.CENTER);later.setBackground(roundRect(soft,18,0,activity));later.setClickable(true);
        android.widget.LinearLayout.LayoutParams laterLp=new android.widget.LinearLayout.LayoutParams(0,dp(activity,46),1f);laterLp.leftMargin=dp(activity,4);laterLp.rightMargin=dp(activity,4);
        actions.addView(later,laterLp);
        android.widget.TextView update=new android.widget.TextView(activity);
        update.setText("Обновить");update.setTextColor(0xFFFFFFFF);update.setTextSize(14);update.setTypeface(android.graphics.Typeface.DEFAULT,android.graphics.Typeface.BOLD);
        update.setGravity(android.view.Gravity.CENTER);update.setBackground(roundRect(accent,18,0,activity));update.setClickable(true);
        android.widget.LinearLayout.LayoutParams updateLp=new android.widget.LinearLayout.LayoutParams(0,dp(activity,46),1f);updateLp.leftMargin=dp(activity,4);
        actions.addView(update,updateLp);
        android.widget.LinearLayout.LayoutParams actionsLp=new android.widget.LinearLayout.LayoutParams(-1,-2);actionsLp.topMargin=pad;
        panel.addView(actions,actionsLp);
        android.app.AlertDialog dialog=new android.app.AlertDialog.Builder(dialogContext(activity)).setView(panel).create();
        notes.setOnClickListener(v->showReleaseNotesDialog(activity,version));
        later.setOnClickListener(v->dialog.dismiss());
        update.setOnClickListener(v->{dialog.dismiss();download(activity,version);});
        dialog.show();
        if(dialog.getWindow()!=null){
            dialog.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT));
        }
    }

    private static void showReleaseNotesDialog(Activity activity,String version){
        int pad=dp(activity,18);
        int[] colors=palette(activity);int accent=colors[0],surface=colors[1],soft=colors[2],ink=colors[3],muted=colors[4],border=colors[5];
        android.widget.LinearLayout panel=new android.widget.LinearLayout(activity);
        panel.setOrientation(android.widget.LinearLayout.VERTICAL);panel.setPadding(pad,pad,pad,pad);
        panel.setBackground(roundRect(surface,26,border,activity));
        android.widget.TextView title=new android.widget.TextView(activity);
        title.setText("Что нового");title.setTextColor(ink);title.setTextSize(19);
        title.setTypeface(android.graphics.Typeface.DEFAULT,android.graphics.Typeface.BOLD);
        panel.addView(title,new android.widget.LinearLayout.LayoutParams(-1,-2));
        android.widget.TextView versionLabel=new android.widget.TextView(activity);
        versionLabel.setText("Версия "+version);versionLabel.setTextColor(accent);versionLabel.setTextSize(12);
        versionLabel.setTypeface(android.graphics.Typeface.DEFAULT,android.graphics.Typeface.BOLD);
        versionLabel.setPadding(0,dp(activity,4),0,pad/2);
        panel.addView(versionLabel,new android.widget.LinearLayout.LayoutParams(-1,-2));
        android.widget.TextView notesText=new android.widget.TextView(activity);
        notesText.setText(formatReleaseNotes(latestReleaseNotes));notesText.setTextColor(muted);notesText.setTextSize(13);
        notesText.setLineSpacing(dp(activity,3),1f);notesText.setPadding(dp(activity,12),dp(activity,10),dp(activity,12),dp(activity,10));
        notesText.setBackground(roundRect(soft,16,0,activity));
        android.widget.ScrollView scroll=new android.widget.ScrollView(activity);
        scroll.setFillViewport(false);scroll.setVerticalScrollBarEnabled(true);
        scroll.addView(notesText,new android.widget.ScrollView.LayoutParams(-1,-2));
        panel.addView(scroll,new android.widget.LinearLayout.LayoutParams(-1,dp(activity,220)));
        android.app.AlertDialog dialog=new android.app.AlertDialog.Builder(dialogContext(activity)).setView(panel).create();
        dialog.show();
        if(dialog.getWindow()!=null)dialog.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT));
    }

    private static int dp(Activity activity,int value){return (int)(value*activity.getResources().getDisplayMetrics().density+0.5f);}

    private static CharSequence formatReleaseNotes(String raw){
        String value=raw==null?"":raw.replace("\r","");
        String[] lines=value.split("\n");
        StringBuilder formatted=new StringBuilder();
        for(String original:lines){
            String line=original.trim();
            if(line.isEmpty())continue;
            if(line.matches("^#{1,6}\\s+.*"))line=line.replaceFirst("^#{1,6}\\s+","");
            if(line.startsWith("- ")||line.startsWith("* ")||line.startsWith("• "))line="• "+line.substring(2).trim();
            else if(line.matches("^\\d+[.)]\\s+.*"))line="• "+line.replaceFirst("^\\d+[.)]\\s+","");
            if(formatted.length()>0)formatted.append("\n");
            formatted.append(line);
        }
        return formatted.length()==0?"Исправления и улучшения приложения.":formatted.toString();
    }

    private static void showNoUpdatesDialog(Activity activity,String version){
        int pad=(int)(activity.getResources().getDisplayMetrics().density*18);
        int[] colors=palette(activity);int accent=colors[0],surface=colors[1],soft=colors[2],ink=colors[3],muted=colors[4],border=colors[5];
        android.widget.LinearLayout panel=new android.widget.LinearLayout(activity);
        panel.setOrientation(android.widget.LinearLayout.VERTICAL);
        panel.setGravity(android.view.Gravity.CENTER_HORIZONTAL);
        panel.setPadding(pad,pad,pad,pad);
        panel.setBackground(roundRect(surface,26,border,activity));
        android.widget.TextView icon=new android.widget.TextView(activity);
        icon.setText("✓");icon.setTextSize(27);icon.setTextColor(0xFFFFFFFF);icon.setGravity(android.view.Gravity.CENTER);
        icon.setBackground(roundRect(accent,30,0,activity));
        android.widget.LinearLayout.LayoutParams iconLp=new android.widget.LinearLayout.LayoutParams(pad*3,pad*3);
        iconLp.gravity=android.view.Gravity.CENTER_HORIZONTAL;panel.addView(icon,iconLp);
        android.widget.TextView title=new android.widget.TextView(activity);
        title.setText("Обновлений пока нет");title.setTextColor(ink);title.setTextSize(20);
        title.setTypeface(android.graphics.Typeface.DEFAULT,android.graphics.Typeface.BOLD);
        title.setGravity(android.view.Gravity.CENTER);title.setPadding(0,pad,0,pad/3);
        panel.addView(title,new android.widget.LinearLayout.LayoutParams(-1,-2));
        android.widget.TextView message=new android.widget.TextView(activity);
        message.setText("Установлена последняя версия "+version+" ♡");message.setTextColor(muted);
        message.setTextSize(14);message.setGravity(android.view.Gravity.CENTER);
        message.setPadding(0,0,0,pad/3);panel.addView(message,new android.widget.LinearLayout.LayoutParams(-1,-2));
        android.widget.TextView okay=new android.widget.TextView(activity);
        okay.setText("Хорошо");okay.setTextColor(0xFFFFFFFF);okay.setTextSize(14);okay.setTypeface(android.graphics.Typeface.DEFAULT,android.graphics.Typeface.BOLD);
        okay.setGravity(android.view.Gravity.CENTER);okay.setBackground(roundRect(accent,18,0,activity));okay.setClickable(true);
        android.widget.LinearLayout.LayoutParams okayLp=new android.widget.LinearLayout.LayoutParams(-1,dp(activity,46));okayLp.topMargin=pad;
        panel.addView(okay,okayLp);
        AlertDialog dialog=new AlertDialog.Builder(dialogContext(activity)).setView(panel).create();
        okay.setOnClickListener(v->dialog.dismiss());
        dialog.show();
        if(dialog.getWindow()!=null)dialog.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT));
    }

    private static android.graphics.drawable.GradientDrawable roundRect(int color,int radius,int stroke,Activity activity){
        android.graphics.drawable.GradientDrawable d=new android.graphics.drawable.GradientDrawable();d.setColor(color);d.setCornerRadius(radius*activity.getResources().getDisplayMetrics().density);if(stroke!=0)d.setStroke((int)(activity.getResources().getDisplayMetrics().density),stroke);return d;
    }

    private static String fetchLatestVersion() throws Exception {
        latestReleaseApkUrl=APK_URL;
        HttpURLConnection api = null;
        try {
            String uncachedApi = RELEASE_API + "?_=" + System.currentTimeMillis();
            api = (HttpURLConnection) new URL(uncachedApi).openConnection();
            api.setRequestMethod("GET");
            api.setConnectTimeout(10000);
            api.setReadTimeout(12000);
            api.setRequestProperty("Accept", "application/vnd.github+json");
            api.setRequestProperty("User-Agent", "Study-with-Love-Updater");
            api.setRequestProperty("Cache-Control", "no-cache");
            int status = api.getResponseCode();
            if (status == 200) {
                JSONObject release = new JSONObject(readText(api.getInputStream(), 1024 * 1024));
                String tag = release.optString("tag_name", "").trim();
                latestReleaseNotes=release.optString("body","").trim();
                org.json.JSONArray assets=release.optJSONArray("assets");
                if(assets!=null){
                    for(int i=0;i<assets.length();i++){
                        JSONObject asset=assets.optJSONObject(i);
                        if(asset!=null && "app-release.apk".equals(asset.optString("name",""))){
                            String assetUrl=asset.optString("browser_download_url","").trim();
                            if(assetUrl.startsWith("https://"))latestReleaseApkUrl=assetUrl;
                            break;
                        }
                    }
                }
                if (!tag.isEmpty() && latestReleaseApkUrl.startsWith("https://")) return stripVersionPrefix(tag);
            }
        } catch (Exception ignored) {
            // Continue with the public GitHub release redirect below.
        } finally {
            if (api != null) api.disconnect();
        }

        HttpURLConnection web = null;
        try {
            URL latestUrl = new URL("https://github.com/badalovnazim22-glitch/study-with-love-3/releases/latest");
            web = (HttpURLConnection) latestUrl.openConnection();
            web.setInstanceFollowRedirects(false);
            web.setConnectTimeout(10000);
            web.setReadTimeout(12000);
            web.setRequestMethod("GET");
            web.setRequestProperty("User-Agent", "Study-with-Love-Updater");
            int status = web.getResponseCode();
            String location = web.getHeaderField("Location");
            if (location == null || location.trim().isEmpty()) {
                if (status >= 200 && status < 300) {
                    location = web.getURL().toString();
                } else {
                    throw new Exception("GitHub release lookup HTTP " + status);
                }
            }
            java.util.regex.Matcher matcher = java.util.regex.Pattern
                    .compile("/releases/tag/([^/?#]+)")
                    .matcher(location);
            if (!matcher.find()) throw new Exception("GitHub latest release tag not found");
            return stripVersionPrefix(java.net.URLDecoder.decode(matcher.group(1), "UTF-8"));
        } finally {
            if (web != null) web.disconnect();
        }
    }

    private static String stripVersionPrefix(String tag) {
        String value = tag == null ? "" : tag.trim();
        return value.startsWith("v") || value.startsWith("V") ? value.substring(1) : value;
    }

    private static void download(Activity activity, String version) {
        int pad=(int)(activity.getResources().getDisplayMetrics().density*18);
        int[] colors=palette(activity);int accent=colors[0],surface=colors[1],soft=colors[2],ink=colors[3],muted=colors[4],border=colors[5];
        android.widget.LinearLayout panel=new android.widget.LinearLayout(activity);panel.setOrientation(android.widget.LinearLayout.VERTICAL);panel.setPadding(pad,pad,pad,pad);
        panel.setBackground(roundRect(surface,26,border,activity));
        android.widget.TextView title=new android.widget.TextView(activity);title.setText("Загрузка обновления");title.setTextColor(ink);title.setTextSize(18);title.setTypeface(android.graphics.Typeface.DEFAULT,android.graphics.Typeface.BOLD);title.setGravity(android.view.Gravity.CENTER);panel.addView(title,new android.widget.LinearLayout.LayoutParams(-1,-2));
        android.widget.TextView statusText=new android.widget.TextView(activity);statusText.setText("Подготовка версии "+version);statusText.setTextColor(muted);statusText.setTextSize(12);statusText.setGravity(android.view.Gravity.CENTER);statusText.setPadding(0,pad/3,0,0);panel.addView(statusText,new android.widget.LinearLayout.LayoutParams(-1,-2));
        android.widget.ProgressBar progressBar=new android.widget.ProgressBar(activity,null,android.R.attr.progressBarStyleHorizontal);progressBar.setMax(100);progressBar.setProgress(0);
        android.graphics.drawable.GradientDrawable track=roundRect(soft,16,0,activity);
        android.graphics.drawable.GradientDrawable fill=roundRect(accent,16,0,activity);
        android.graphics.drawable.ClipDrawable clipped=new android.graphics.drawable.ClipDrawable(fill,android.view.Gravity.LEFT,android.graphics.drawable.ClipDrawable.HORIZONTAL);
        android.graphics.drawable.LayerDrawable progressLayers=new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[]{track,clipped});progressLayers.setId(0,android.R.id.background);progressLayers.setId(1,android.R.id.progress);progressBar.setProgressDrawable(progressLayers);
        android.widget.LinearLayout.LayoutParams barLp=new android.widget.LinearLayout.LayoutParams(-1,(int)(9*activity.getResources().getDisplayMetrics().density));barLp.topMargin=pad;barLp.bottomMargin=pad/2;panel.addView(progressBar,barLp);
        android.widget.TextView percent=new android.widget.TextView(activity);percent.setText("0%");percent.setTextColor(accent);percent.setTextSize(12);percent.setTypeface(android.graphics.Typeface.DEFAULT,android.graphics.Typeface.BOLD);percent.setGravity(android.view.Gravity.CENTER);panel.addView(percent,new android.widget.LinearLayout.LayoutParams(-1,-2));
        AlertDialog progress=new AlertDialog.Builder(dialogContext(activity)).setView(panel).setCancelable(false).create();progress.show();
        if(progress.getWindow()!=null){
            progress.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT));
            progress.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT));
        }
        publishDownloadProgress(0,false);

        new Thread(() -> {
            HttpURLConnection connection = null;
            File temporary = null;
            String error = null;
            try {
                String selectedApkUrl=latestReleaseApkUrl;
                connection = (HttpURLConnection) new URL(selectedApkUrl).openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(15000);
                connection.setReadTimeout(30000);
                connection.setInstanceFollowRedirects(true);
                connection.setRequestProperty("User-Agent", "Study-with-Love-Updater");
                int status = connection.getResponseCode();
                if (status != 200) throw new Exception("HTTP " + status);
                int total = connection.getContentLength();
                if (total > MAX_APK_BYTES) throw new Exception("Файл обновления слишком большой.");
                File base = activity.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                if (base == null) throw new Exception("Нет доступа к папке загрузок.");
                File dir = new File(base, "updates");
                if (!dir.exists() && !dir.mkdirs()) throw new Exception("Не удалось создать папку обновления.");
                temporary = new File(dir, "study-with-love-update.apk.part");
                File target = new File(dir, "study-with-love-update.apk");
                long copied = 0;
                try (InputStream in = connection.getInputStream();
                     FileOutputStream out = new FileOutputStream(temporary)) {
                    byte[] buffer = new byte[8192];
                    int count;
                    while ((count = in.read(buffer)) != -1) {
                        copied += count;
                        if (copied > MAX_APK_BYTES) throw new Exception("Файл обновления слишком большой.");
                        out.write(buffer, 0, count);
                        if (total > 0) {
                            int value = (int) Math.min(100, copied * 100 / total);
                            MAIN.post(() -> {progressBar.setProgress(value);percent.setText(value+"%");statusText.setText("Скачиваем файл обновления…");publishDownloadProgress(value,true);});
                        }
                    }
                    out.getFD().sync();
                }
                if (copied < 100000) throw new Exception("Файл обновления слишком мал или повреждён.");
                PackageInfo downloadedInfo=activity.getPackageManager().getPackageArchiveInfo(temporary.getAbsolutePath(),0);
                if(downloadedInfo==null || downloadedInfo.applicationInfo==null)throw new Exception("Не удалось проверить APK обновления.");
                if(!activity.getPackageName().equals(downloadedInfo.packageName))throw new Exception("APK не относится к Study with Love.");
                String downloadedVersion=downloadedInfo.versionName==null?"":downloadedInfo.versionName;
                if(compareVersions(downloadedVersion,version)!=0)throw new Exception("Получен APK версии "+downloadedVersion+", ожидалась версия "+version+". Повтори проверку обновлений.");
                if (target.exists() && !target.delete()) throw new Exception("Не удалось заменить предыдущий файл обновления.");
                if (!temporary.renameTo(target)) throw new Exception("Не удалось сохранить APK.");
                activity.getSharedPreferences(PREFS, Activity.MODE_PRIVATE)
                        .edit().putString(PENDING_APK, target.getAbsolutePath())
                        .putString(PENDING_VERSION, version)
                        .putBoolean(INSTALL_LAUNCHED, false).apply();
                MAIN.post(() -> {
                    if (activity.isFinishing() || (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed())) return;
                    progress.dismiss();
                    publishDownloadProgress(100,true);
                    publishDownloadFinished(true);
                    installPending(activity);
                });
            } catch (Exception e) {
                error = "Не удалось скачать обновление. Проверь интернет и попробуй ещё раз.";
            } finally {
                if (connection != null) connection.disconnect();
                if (temporary != null && temporary.exists()) temporary.delete();
            }
            if (error != null) {
                String failure = error;
                MAIN.post(() -> {
                    if (activity.isFinishing() || (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed())) return;
                    progress.dismiss();
                    publishDownloadFinished(false);
                    Toast.makeText(activity, failure, Toast.LENGTH_LONG).show();
                });
            }
        }, "app-update-download").start();
    }

    public static void resumePendingInstall(Activity activity) {
        if (activity == null || activity.isFinishing()) return;
        String path = activity.getSharedPreferences(PREFS, Activity.MODE_PRIVATE)
                .getString(PENDING_APK, "");
        if (path.isEmpty()) return;
        File apk = new File(path);
        if (!apk.isFile() || apk.length() < 100000) {
            activity.getSharedPreferences(PREFS, Activity.MODE_PRIVATE)
                    .edit().remove(PENDING_APK).remove(PENDING_VERSION)
                    .remove(INSTALL_LAUNCHED).apply();
            return;
        }
        android.content.SharedPreferences prefs=activity.getSharedPreferences(PREFS, Activity.MODE_PRIVATE);
        String targetVersion=prefs.getString(PENDING_VERSION, "");
        if (!targetVersion.isEmpty() && compareVersions(installedVersion(activity), targetVersion) >= 0) {
            prefs.edit().remove(PENDING_APK).remove(PENDING_VERSION).remove(INSTALL_LAUNCHED).apply();
            return;
        }
        if (prefs.getBoolean(INSTALL_LAUNCHED, false)) return;
        if (Build.VERSION.SDK_INT >= 26 &&
                !activity.getPackageManager().canRequestPackageInstalls()) return;
        installFile(activity, apk);
    }

    private static void installPending(Activity activity) {
        String path = activity.getSharedPreferences(PREFS, Activity.MODE_PRIVATE)
                .getString(PENDING_APK, "");
        if (path.isEmpty()) return;
        File apk = new File(path);
        if (Build.VERSION.SDK_INT >= 26 &&
                !activity.getPackageManager().canRequestPackageInstalls()) {
            new AlertDialog.Builder(dialogContext(activity))
                    .setTitle("Разрешение на установку")
                    .setMessage("Android попросит разрешить Study with Love устанавливать обновления. Включи разрешение, затем вернись в приложение.")
                    .setNegativeButton("Позже", null)
                    .setPositiveButton("Открыть настройки", (dialog, which) -> {
                        Intent intent = new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                                Uri.parse("package:" + activity.getPackageName()));
                        activity.startActivity(intent);
                    }).show();
            return;
        }
        installFile(activity, apk);
    }

    private static void installFile(Activity activity, File apk) {
        try {
            Uri uri = FileProvider.getUriForFile(activity,
                    activity.getPackageName() + ".fileprovider", apk);
            Intent intent = new Intent(Intent.ACTION_INSTALL_PACKAGE);
            intent.setDataAndType(uri, "application/vnd.android.package-archive");
            intent.setClipData(android.content.ClipData.newRawUri("Study with Love update", uri));
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            activity.startActivity(intent);
            activity.getSharedPreferences(PREFS, Activity.MODE_PRIVATE)
                    .edit().putBoolean(INSTALL_LAUNCHED, true).apply();
        } catch (Exception e) {
            Toast.makeText(activity, "Не удалось открыть установщик Android.", Toast.LENGTH_LONG).show();
        }
    }

    private static String installedVersion(Activity activity) {
        try {
            PackageInfo info = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0);
            return info.versionName == null ? "0" : info.versionName;
        } catch (Exception ignored) {
            return "0";
        }
    }

    private static int compareVersions(String first, String second) {
        String[] a = first.split("\\.");
        String[] b = second.split("\\.");
        int count = Math.max(a.length, b.length);
        for (int i = 0; i < count; i++) {
            int x = i < a.length ? parsePart(a[i]) : 0;
            int y = i < b.length ? parsePart(b[i]) : 0;
            if (x != y) return Integer.compare(x, y);
        }
        return 0;
    }

    private static int parsePart(String value) {
        String digits = value.replaceAll("[^0-9]", "");
        try { return digits.isEmpty() ? 0 : Integer.parseInt(digits); }
        catch (Exception ignored) { return 0; }
    }

    private static String readText(InputStream stream, int maxBytes) throws Exception {
        try (InputStream in = stream;
             java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream()) {
            byte[] buffer = new byte[4096];
            int count;
            while ((count = in.read(buffer)) != -1) {
                if (out.size() + count > maxBytes) throw new Exception("Ответ слишком большой.");
                out.write(buffer, 0, count);
            }
            return out.toString("UTF-8");
        }
    }
}
