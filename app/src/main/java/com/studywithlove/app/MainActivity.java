package com.studywithlove.app;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.compose.ui.platform.ComposeView;
import com.studywithlove.app.presentation.home.HomeScreenKt;
import androidx.lifecycle.ViewModelProvider;
import com.studywithlove.app.presentation.settings.viewmodel.SettingsViewModel;
import android.app.AlertDialog;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import android.view.View;
import android.util.Log;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TimePicker;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.HorizontalScrollView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.DatePicker;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.Toast;
import android.widget.FrameLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import nl.dionsegijn.konfetti.core.Party;
import nl.dionsegijn.konfetti.core.PartyFactory;
import nl.dionsegijn.konfetti.core.Position;
import nl.dionsegijn.konfetti.core.models.Shape;
import nl.dionsegijn.konfetti.core.emitter.Emitter;
import nl.dionsegijn.konfetti.core.emitter.EmitterConfig;
import nl.dionsegijn.konfetti.xml.KonfettiView;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.facebook.shimmer.Shimmer;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.bumptech.glide.Glide;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.TimeZone;

public class MainActivity extends ComponentActivity {
    private static final java.util.concurrent.ExecutorService QUIZ_HISTORY_EXECUTOR = java.util.concurrent.Executors.newSingleThreadExecutor();
    /** Lightweight illustrated home-stat artwork; no 3D renderer or external assets required. */
    private static final class HomeStatsIllustrationView extends View {
        private final int type;
        private final android.graphics.Paint p = new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
        private final android.graphics.Path path = new android.graphics.Path();
        HomeStatsIllustrationView(Context context, int type) {
            super(context);
            this.type = type;
            setLayerType(View.LAYER_TYPE_SOFTWARE, null);
            setContentDescription(type == 0 ? "Иллюстрация пламени" : type == 1 ? "Иллюстрация книг" : "Иллюстрация кубка");
        }
        private void fill(android.graphics.Canvas c, int color) {
            p.setStyle(android.graphics.Paint.Style.FILL); p.setColor(color);
            p.setShader(null); p.clearShadowLayer(); c.drawPath(path,p);
        }
        private void rounded(android.graphics.Canvas c, float l,float t,float r,float b,float radius,int color) {
            p.setStyle(android.graphics.Paint.Style.FILL); p.setShader(null); p.setColor(color);
            p.clearShadowLayer(); c.drawRoundRect(l,t,r,b,radius,radius,p);
        }
        private void gradient(android.graphics.Canvas c, float l,float t,float r,float b,float radius,int a,int z) {
            p.setStyle(android.graphics.Paint.Style.FILL); p.setShader(new android.graphics.LinearGradient(l,t,r,b,a,z,android.graphics.Shader.TileMode.CLAMP));
            p.setShadowLayer(3.2f,0,2f,0x26000000); c.drawRoundRect(l,t,r,b,radius,radius,p);
            p.setShader(null); p.clearShadowLayer();
        }
        @Override protected void onDraw(android.graphics.Canvas canvas) {
            super.onDraw(canvas);
            float sx=getWidth()/64f, sy=getHeight()/56f;
            canvas.save(); canvas.scale(sx,sy);
            p.setStyle(android.graphics.Paint.Style.FILL); p.setShader(null); p.clearShadowLayer();
            p.setColor(type==0?0x22FF9B54:type==1?0x224E8EBA:0x22E8B94D);
            canvas.drawCircle(32,28,24,p);
            p.setColor(type==0?0x16FFB56D:type==1?0x164D8DAD:0x16D8A52B);
            canvas.drawCircle(32,28,19,p);
            if(type==0) drawFlame(canvas);
            else if(type==1) drawBooks(canvas);
            else drawTrophy(canvas);
            canvas.restore();
        }
        private void drawFlame(android.graphics.Canvas c) {
            path.reset(); path.moveTo(32,49); path.cubicTo(12,45,19,29,28,16);
            path.cubicTo(28,25,36,24,35,8); path.cubicTo(53,25,52,43,39,49); path.close();
            p.setShader(new android.graphics.LinearGradient(20,12,43,50,0xFFFFD36B,0xFFE94B36,android.graphics.Shader.TileMode.CLAMP));
            p.setShadowLayer(5,0,3,0x55E95A2E); c.drawPath(path,p); p.setShader(null); p.clearShadowLayer();
            path.reset(); path.moveTo(32,46); path.cubicTo(23,40,29,32,34,26);
            path.cubicTo(34,33,42,34,39,42); path.cubicTo(38,45,35,47,32,46); path.close();
            p.setShader(new android.graphics.LinearGradient(30,25,36,47,0xFFFFF2A5,0xFFFF8A35,android.graphics.Shader.TileMode.CLAMP));
            c.drawPath(path,p); p.setShader(null);
            p.setColor(0xFFFFE8A0); c.drawCircle(18,20,1.5f,p); c.drawCircle(47,17,1.2f,p); c.drawCircle(48,34,1f,p);
        }
        private void drawBooks(android.graphics.Canvas c) {
            c.save(); c.rotate(-8,32,29);
            gradient(c,11,34,53,47,3,0xFF526F9C,0xFF293E68);
            gradient(c,14,20,55,34,3,0xFFCC7184,0xFF98445D);
            gradient(c,9,8,51,22,3,0xFF6D9D82,0xFF376B59);
            rounded(c,13,10,47,19,2,0xFFF2DFC0);
            rounded(c,18,22,51,31,2,0xFFF4E3C8);
            rounded(c,15,36,49,44,2,0xFFF0DEC0);
            p.setColor(0xFFCFAD73); p.setStrokeWidth(1.3f); p.setStyle(android.graphics.Paint.Style.STROKE);
            c.drawLine(17,13,43,13,p); c.drawLine(20,25,47,25,p); c.drawLine(16,39,45,39,p);
            p.setStyle(android.graphics.Paint.Style.FILL);
            rounded(c,10,8,14,22,1,0xFF3D705B); rounded(c,12,20,17,34,1,0xFF9A4A60); rounded(c,9,34,14,47,1,0xFF354C78);
            c.restore();
        }
        private void drawTrophy(android.graphics.Canvas c) {
            p.setStyle(android.graphics.Paint.Style.STROKE); p.setStrokeWidth(4.2f); p.setStrokeCap(android.graphics.Paint.Cap.ROUND);
            p.setColor(0xFFD89B32); c.drawArc(9,16,27,37,285,155,false,p); c.drawArc(37,16,55,37,100,155,false,p);
            p.setStyle(android.graphics.Paint.Style.FILL);
            path.reset(); path.moveTo(18,9); path.lineTo(46,9); path.lineTo(43,25);
            path.cubicTo(41,34,36,37,32,37); path.cubicTo(25,37,20,32,19,24); path.close();
            p.setShader(new android.graphics.LinearGradient(16,10,47,35,0xFFFFE995,0xFFB97819,android.graphics.Shader.TileMode.CLAMP));
            p.setShadowLayer(4,0,2,0x44A96A18); c.drawPath(path,p); p.setShader(null); p.clearShadowLayer();
            p.setColor(0xFFFFF0B2); c.drawRoundRect(22,12,25,27,1.5f,1.5f,p);
            gradient(c,28,36,36,44,2,0xFFF6D77A,0xFFB87920);
            gradient(c,21,43,43,49,3,0xFFFFDF83,0xFFB8751D);
            p.setColor(0xFFFFF0B0); c.drawCircle(32,22,2.1f,p);
        }
    }
    public static volatile boolean activityVisible=false;
    private static volatile MainActivity foregroundActivity;
    private int BG = 0xFFF8F7FC, PINK = 0xFF8070A8, PALE = 0xFFF0EDFA, DARK = 0xFF292638, MUTED = 0xFF858096, ON_ACCENT = 0xFFFFFFFF, SUCCESS = 0xFF287A43, ERROR = 0xFFB64242;
    private int progressMonthOffset = 0;
    private LinearLayout progressCalendarHost;
    private LinearLayout statsCalendarHost;
    private LinearLayout root;
    private ScrollView activeScrollView;
    private int pendingSettingsScrollY=0;
    private String currentScreen = "home";
    private String appliedThemeKey = "";
    private boolean appliedDarkAppearance = false;
    private String renderedScreen = "";
    private final List<String> screenHistory = new ArrayList<>();
    private boolean navigatingBack = false;
    private int screenSwipeDirection = 0;
    private boolean lessonsSearchOpen = false;
    private long lastBackPressedAt=0L;
    private SharedPreferences prefs;
    private FirebaseAnalytics firebaseAnalytics;
    private String selectedTopic = null, selectedChapter = null;
    private TextView topicProgressLabel;
    private ProgressBar topicProgressBar;
    private Button[] progressButtons = new Button[4];
    private final Handler timerHandler = new Handler(Looper.getMainLooper());
    private final Handler settingsHandler = new Handler(Looper.getMainLooper());
    private Runnable scheduledThemeTick, ambienceAutoStopTick;
    private boolean pinDialogVisible=false,pinUnlocked=false,pinWasBackgrounded=false;
    private Runnable timerTick;
    private TextView timerDisplay, timerStatus, studyTimeValue, breakTimeValue;
    private TimerRingView timerRing;
    private android.animation.ValueAnimator timerPulseAnimator;
    private android.animation.ObjectAnimator flowerBreatheAnimator;
    private final List<MiniQuestion> miniQuestions=new ArrayList<>();
    private final List<MiniQuestion> miniWrongQuestions=new ArrayList<>();
    private final Map<String,List<MiniQuestion>> questionBank=new HashMap<>();
    private final StringBuilder miniDeferredFeedback=new StringBuilder();
    private int miniScore=0;
    private String miniTopic="";
    private boolean weaknessTrainingMode=false,miniResultSaved=false;
    /** Consistent lightweight outline icons used by the app's primary navigation. */
    private static class NavigationIconView extends View {
        private final android.graphics.Paint paint=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
        private final android.graphics.Path path=new android.graphics.Path();
        private final int type,color;
        NavigationIconView(Context context,int type,int color){super(context);this.type=type;this.color=color;setContentDescription(new String[]{"Главная","Уроки","Прогресс","Экзамен","Дневник","Таймер"}[Math.max(0,Math.min(5,type))]);}
        @Override protected void onDraw(android.graphics.Canvas canvas){
            super.onDraw(canvas);
            float scale=Math.min(getWidth(),getHeight())/24f;
            canvas.save();
            canvas.translate((getWidth()-24f*scale)/2f,(getHeight()-24f*scale)/2f);
            canvas.scale(scale,scale);
            paint.setColor(color);paint.setStyle(android.graphics.Paint.Style.STROKE);paint.setStrokeWidth(1.85f);
            paint.setStrokeCap(android.graphics.Paint.Cap.ROUND);paint.setStrokeJoin(android.graphics.Paint.Join.ROUND);
            path.reset();
            switch(type){
                case 0: // Home
                    path.moveTo(2.5f,10.5f);path.lineTo(12,3);path.lineTo(21.5f,10.5f);
                    path.moveTo(5,9.5f);path.lineTo(5,20.5f);path.lineTo(19,20.5f);path.lineTo(19,9.5f);
                    path.moveTo(9.5f,20.5f);path.lineTo(9.5f,14);path.lineTo(14.5f,14);path.lineTo(14.5f,20.5f);
                    canvas.drawPath(path,paint);break;
                case 1: // Open book
                    path.moveTo(12,6.5f);path.cubicTo(9,4.5f,5.5f,4.5f,3,5.5f);path.lineTo(3,19);
                    path.cubicTo(6.5f,17.8f,9.5f,18.2f,12,20);
                    path.cubicTo(14.5f,18.2f,17.5f,17.8f,21,19);path.lineTo(21,5.5f);
                    path.cubicTo(18.5f,4.5f,15,4.5f,12,6.5f);path.moveTo(12,6.5f);path.lineTo(12,20);
                    canvas.drawPath(path,paint);break;
                case 2: // Progress chart
                    path.moveTo(3,20.5f);path.lineTo(21,20.5f);
                    path.moveTo(4,16.5f);path.lineTo(9,11.5f);path.lineTo(13,14.5f);path.lineTo(19.5f,6);
                    path.moveTo(16,6);path.lineTo(19.5f,6);path.lineTo(19.5f,9.5f);
                    canvas.drawPath(path,paint);break;
                case 3: // Exam clipboard
                    path.moveTo(8,5.5f);path.lineTo(5,5.5f);path.lineTo(5,21);path.lineTo(19,21);path.lineTo(19,5.5f);path.lineTo(16,5.5f);
                    path.moveTo(9,4);path.lineTo(15,4);path.quadTo(16.5f,4,16.5f,5.5f);path.lineTo(16.5f,7);path.lineTo(7.5f,7);path.lineTo(7.5f,5.5f);path.quadTo(7.5f,4,9,4);
                    path.moveTo(8.5f,13);path.lineTo(10.5f,15);path.lineTo(15.5f,10.5f);
                    canvas.drawPath(path,paint);break;
                case 4: // Diary / notes
                    path.moveTo(5,3.5f);path.lineTo(19,3.5f);path.lineTo(19,20.5f);path.lineTo(5,20.5f);path.close();
                    path.moveTo(8.5f,8);path.lineTo(15.5f,8);path.moveTo(8.5f,12);path.lineTo(15.5f,12);path.moveTo(8.5f,16);path.lineTo(13.5f,16);
                    canvas.drawPath(path,paint);break;
                default: // Focus timer
                    canvas.drawCircle(12,12.5f,8.5f,paint);
                    path.moveTo(12,7);path.lineTo(12,12.5f);path.lineTo(16,15);
                    path.moveTo(9,2.5f);path.lineTo(15,2.5f);
                    path.moveTo(12,2.5f);path.lineTo(12,4);
                    canvas.drawPath(path,paint);break;
            }
            canvas.restore();
        }
    }

    /** Matching outline icons for the Lessons screen action row. */
    private static class HeaderActionIconView extends View {
        private final android.graphics.Paint p=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
        private final android.graphics.Path path=new android.graphics.Path();
        private final int type,color;
        HeaderActionIconView(Context c,int type,int color){super(c);this.type=type;this.color=color;setContentDescription(type==0?"Мои слабые места":type==1?"Поиск уроков и тем":"Сортировка предметов");}
        @Override protected void onDraw(android.graphics.Canvas c){
            super.onDraw(c);
            float d=getResources().getDisplayMetrics().density,iconScale=0.76f;
            c.save();c.translate(getWidth()/2f-12f*d*iconScale,getHeight()/2f-12f*d*iconScale);c.scale(d*iconScale,d*iconScale);
            p.setColor(color);p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(1.9f);p.setStrokeCap(android.graphics.Paint.Cap.ROUND);p.setStrokeJoin(android.graphics.Paint.Join.ROUND);
            path.reset();
            if(type==0){
                path.moveTo(12,3.2f);path.cubicTo(9.5f,1.8f,7.2f,3.2f,7.1f,5.4f);path.cubicTo(4.3f,5.1f,2.7f,7.2f,3.5f,9.5f);path.cubicTo(1.7f,11.2f,2.8f,14.1f,5.1f,14.7f);path.cubicTo(4.6f,17.5f,7.2f,19.4f,9.5f,18.1f);path.cubicTo(10.2f,20.8f,13.8f,20.8f,14.5f,18.1f);path.cubicTo(16.8f,19.4f,19.4f,17.5f,18.9f,14.7f);path.cubicTo(21.2f,14.1f,22.3f,11.2f,20.5f,9.5f);path.cubicTo(21.3f,7.2f,19.7f,5.1f,16.9f,5.4f);path.cubicTo(16.8f,3.2f,14.5f,1.8f,12,3.2f);path.moveTo(12,3.5f);path.lineTo(12,18.5f);path.moveTo(7.2f,7.2f);path.quadTo(10,7.3f,10,10);path.moveTo(16.8f,7.2f);path.quadTo(14,7.3f,14,10);path.moveTo(5.2f,13);path.quadTo(8,12.2f,9,14.8f);path.moveTo(18.8f,13);path.quadTo(16,12.2f,15,14.8f);
                c.drawPath(path,p);
            }else if(type==1){
                c.drawCircle(10.5f,10.5f,6.3f,p);path.moveTo(15.2f,15.2f);path.lineTo(21,21);c.drawPath(path,p);
            }else{
                p.setStyle(android.graphics.Paint.Style.FILL);c.drawCircle(12,5,1.55f,p);c.drawCircle(12,12,1.55f,p);c.drawCircle(12,19,1.55f,p);
            }
            c.restore();
        }
    }

    private static class TimerRingView extends View {
        private final android.graphics.Paint paint=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
        private final android.graphics.RectF arc=new android.graphics.RectF();
        private int trackColor,progressColor,fillColor;
        private float progress=0f,pulse=1f;
        private android.animation.ValueAnimator progressAnimator,pulseAnimator;
        TimerRingView(Context c,int fill,int track,int accent){super(c);fillColor=fill;trackColor=track;progressColor=accent;setLayerType(View.LAYER_TYPE_SOFTWARE,null);}
        void setProgress(float value){float target=Math.max(0f,Math.min(1f,value));if(progressAnimator!=null)progressAnimator.cancel();progressAnimator=android.animation.ValueAnimator.ofFloat(progress,target);progressAnimator.setDuration(420);progressAnimator.setInterpolator(new android.view.animation.DecelerateInterpolator());progressAnimator.addUpdateListener(a->{progress=(float)a.getAnimatedValue();invalidate();});progressAnimator.start();}
        void setRunning(boolean running){if(pulseAnimator!=null){pulseAnimator.cancel();pulseAnimator=null;}if(!running){pulse=1f;invalidate();return;}pulseAnimator=android.animation.ValueAnimator.ofFloat(1f,1.012f);pulseAnimator.setDuration(1800);pulseAnimator.setRepeatMode(android.animation.ValueAnimator.REVERSE);pulseAnimator.setRepeatCount(android.animation.ValueAnimator.INFINITE);pulseAnimator.setInterpolator(new android.view.animation.AccelerateDecelerateInterpolator());pulseAnimator.addUpdateListener(a->{pulse=(float)a.getAnimatedValue();invalidate();});pulseAnimator.start();}
        @Override protected void onDraw(android.graphics.Canvas c){
            super.onDraw(c);
            float cx=getWidth()/2f,cy=getHeight()/2f,d=getResources().getDisplayMetrics().density;
            float stroke=12f*d,r=Math.min(cx,cy)-stroke*2.25f;
            if(r<=0)return;
            c.save();c.scale(pulse,pulse,cx,cy);
            paint.clearShadowLayer();paint.setShader(null);paint.setStyle(android.graphics.Paint.Style.FILL);
            paint.setColor(fillColor);c.drawCircle(cx,cy,r-stroke*.45f,paint);
            paint.setStyle(android.graphics.Paint.Style.STROKE);paint.setStrokeCap(android.graphics.Paint.Cap.ROUND);
            paint.setStrokeWidth(2f*d);paint.setColor(trackColor);c.drawCircle(cx,cy,r+stroke*.72f,paint);
            arc.set(cx-r,cy-r,cx+r,cy+r);
            paint.setStrokeWidth(stroke);paint.setColor(trackColor);c.drawArc(arc,0,360,false,paint);
            paint.setStrokeWidth(1.5f*d);paint.setStrokeCap(android.graphics.Paint.Cap.ROUND);
            for(int i=0;i<60;i++){
                double a=Math.toRadians(i*6-90);float inner=r+stroke*1.12f,outer=inner+(i%5==0?5f:2.5f)*d;
                paint.setColor(i%5==0?progressColor:trackColor);
                c.drawLine(cx+(float)Math.cos(a)*inner,cy+(float)Math.sin(a)*inner,cx+(float)Math.cos(a)*outer,cy+(float)Math.sin(a)*outer,paint);
            }
            if(progress>.0005f){
                paint.setStyle(android.graphics.Paint.Style.STROKE);paint.setStrokeWidth(stroke);paint.setStrokeCap(android.graphics.Paint.Cap.ROUND);
                paint.setColor(progressColor);paint.setShadowLayer(13f*d,0,0,progressColor);
                c.drawArc(arc,-90,Math.min(359.8f,360f*progress),false,paint);paint.clearShadowLayer();
                float angle=(float)Math.toRadians(-90+360f*progress),x=cx+(float)Math.cos(angle)*r,y=cy+(float)Math.sin(angle)*r;
                paint.setStyle(android.graphics.Paint.Style.FILL);paint.setColor(0xFFFFFFFF);c.drawCircle(x,y,stroke*.48f,paint);
                paint.setColor(progressColor);c.drawCircle(x,y,stroke*.31f,paint);
            }
            paint.setShader(null);paint.setStyle(android.graphics.Paint.Style.FILL);c.restore();
        }
        @Override protected void onDetachedFromWindow(){if(progressAnimator!=null)progressAnimator.cancel();if(pulseAnimator!=null)pulseAnimator.cancel();super.onDetachedFromWindow();}
    }
    private static class MiniQuestion { String prompt,explanation,type,answer,topic; String[] options; int correct; MiniQuestion(String p,String[] o,int c,String e){this(p,o,c,e,"choice",o!=null&&c>=0&&c<o.length?o[c]:"");} MiniQuestion(String p,String[] o,int c,String e,String t,String a){prompt=p;options=o;correct=c;explanation=e;type=t;answer=a;topic="";} }
    private Button timerStartButton, timerPauseButton;
    private EditText customMinutesInput;
    private long appUsageStartedElapsed = 0L;
    private int selectedStudyMinutes = 25, selectedBreakMinutes = 5;
    private long timerEndElapsed = 0L, timerRemainingMs = 0L;
    private boolean timerRunning = false, timerIsBreak = false;
    private long timerSessionStarted = 0L;
    private volatile boolean ambiencePlaying=false;
    private volatile boolean ambienceLoading=false;
    private android.media.AudioManager ambienceAudioManager;
    private Object ambienceFocusRequest;
    private volatile int ambienceGeneration=0;
    private android.graphics.Bitmap cachedBackgroundBitmap;
    private String cachedBackgroundUri="";
    private Thread ambienceThread;
    private android.media.AudioTrack ambienceTrack;
    private android.media.MediaPlayer ambiencePlayer;
    private final android.media.AudioManager.OnAudioFocusChangeListener ambienceFocusListener=change->{if(ambiencePlayer!=null){if(change==android.media.AudioManager.AUDIOFOCUS_LOSS||change==android.media.AudioManager.AUDIOFOCUS_LOSS_TRANSIENT){try{if(ambiencePlayer.isPlaying())ambiencePlayer.pause();}catch(Exception ignored){}}else if(change==android.media.AudioManager.AUDIOFOCUS_GAIN){try{ambiencePlayer.start();}catch(Exception ignored){}}}};

    private String pendingReviewKey="";
    private static final String PREFS = "study_progress";
    private MistakeStore mistakeStore;
    private MistakeStore mistakeStore(){if(mistakeStore==null)mistakeStore=new MistakeStore(this);return mistakeStore;}
    private static final int PICK_BACKGROUND = 7412, PICK_TOPIC_PHOTO = 7415, PICK_TOPIC_CAMERA = 7418, DIARY_EXPORT = 7419, DIARY_PDF_EXPORT = 7420, WEEKLY_BACKUP_FOLDER = 7421;
    private static final int BACKUP_EXPORT = 7413, BACKUP_IMPORT = 7414, WEEKLY_IMAGE_EXPORT = 7416, PDF_REPORT_EXPORT = 7417, STATS_CSV_EXPORT = 7422;
    private android.graphics.Bitmap pendingWeeklyBitmap;
    private static final String[] DAY_NAMES = {"Воскресенье", "Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота"};
    private final List<String> reminderTimes = new ArrayList<>();
    private final List<CheckBox> dayChecks = new ArrayList<>();
    private final Map<String, List<String>> chapters = new LinkedHashMap<>();
    private final String[] messages = {"Ты отлично справляешься! ❤️", "Я верю в тебя, у тебя всё получится! 🌸", "Не сдавайся: маленькие шаги приводят к большим результатам! 💗", "Ты справишься! И не забывай улыбаться ❤️"};

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this::handleBackNavigation);
        }
        prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        if(!prefs.getBoolean("theme_keys_v2_migrated",false)){
            SharedPreferences.Editor themeMigration=prefs.edit();
            if("pink".equals(prefs.getString("app_theme","")))themeMigration.putString("app_theme","lavender");
            themeMigration.putBoolean("theme_keys_v2_migrated",true).apply();
        }
        firebaseAnalytics = FirebaseAnalytics.getInstance(this);
        firebaseAnalytics.logEvent("app_open", null);
        // Сохраняем выбранную пользователем тему между версиями приложения.
        // Не сбрасываем lavender/custom и другие палитры при запуске.
        selectedStudyMinutes=Math.max(1,Math.min(600,prefs.getInt("selected_study_minutes",25)));
        selectedBreakMinutes=Math.max(1,Math.min(30,prefs.getInt("selected_break_minutes",5)));
        int openedReminder=getIntent()==null?-1:getIntent().getIntExtra("opened_reminder_id",-1);if(openedReminder>0)prefs.edit().putLong("reminder_opened_at_"+openedReminder,System.currentTimeMillis()).apply();
        if(prefs.getBoolean("hide_recent_preview",false))getWindow().addFlags(android.view.WindowManager.LayoutParams.FLAG_SECURE);
        applySavedTheme();
        getWindow().getDecorView().setBackgroundColor(BG);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        updateSystemBarIcons();
        SharedPreferences timerPrefs=getSharedPreferences("timer_runtime",MODE_PRIVATE);if(!timerPrefs.contains("timer_service_end_wall")&&prefs.contains("timer_service_end_wall")){SharedPreferences.Editor migrate=timerPrefs.edit();migrate.putLong("timer_service_end_wall",prefs.getLong("timer_service_end_wall",0)).putLong("timer_service_duration",prefs.getLong("timer_service_duration",60000)).putBoolean("timer_service_break",prefs.getBoolean("timer_service_break",false)).apply();prefs.edit().remove("timer_service_end_wall").remove("timer_service_duration").remove("timer_service_break").apply();}long restoredEnd=timerPrefs.getLong("timer_service_end_wall",0);if(restoredEnd>System.currentTimeMillis()){timerRunning=true;timerIsBreak=timerPrefs.getBoolean("timer_service_break",false);timerRemainingMs=FocusTimerController.remaining(this);timerEndElapsed=FocusTimerController.endTime(this);long duration=timerPrefs.getLong("timer_service_duration",timerRemainingMs);timerSessionStarted=System.currentTimeMillis()-Math.max(0,duration-timerRemainingMs);}
        getWindow().setStatusBarColor(BG); getWindow().setNavigationBarColor(BG);
        Set<String> visits = new TreeSet<>(prefs.getStringSet("visit_days", new TreeSet<String>())); visits.add(todayKey()); prefs.edit().putStringSet("visit_days", visits).apply();
        // Migrate the last recorded study date from older app versions into the calendar history.
        String previousStudyDate = prefs.getString("last_study_date", "");
        if (!previousStudyDate.isEmpty()) {
            Set<String> history = new TreeSet<>(prefs.getStringSet("study_days", new TreeSet<String>()));
            history.add(previousStudyDate);
            prefs.edit().putStringSet("study_days", history).apply();
        }
        syncStudyDaysToRoom();
        loadChapters();
        loadQuestionBank();
        setupDynamicShortcuts();
        scheduleReminders(this); rescheduleFutureLetterReminders(this); WeeklyReportReceiver.schedule(this); WeeklyBackupReceiver.schedule(this); StudyWidgetProvider.updateAll(this);
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 20);
        if (!prefs.getBoolean("welcome_done", false)) showWelcome();
        else if (state != null) {
            currentScreen=state.getString("saved_screen","home");
            selectedChapter=state.getString("saved_chapter",selectedChapter);
            selectedTopic=state.getString("saved_topic",selectedTopic);
            quizDifficulty=state.getInt("saved_quiz_difficulty",quizDifficulty);
            quizTimed=state.getBoolean("saved_quiz_timed",quizTimed);
            quizScore=state.getInt("saved_quiz_score",quizScore);
            quizStreak=state.getInt("saved_quiz_streak",quizStreak);
            quizBestStreak=state.getInt("saved_quiz_best_streak",quizBestStreak);
            quizRoundCorrect=state.getInt("saved_quiz_round_correct",quizRoundCorrect);
            quizLevel=state.getInt("saved_quiz_level",quizLevel);
            englishQuestionIndex=state.getInt("saved_english_question_index",englishQuestionIndex);
            englishQuestionCount=state.getInt("saved_english_question_count",englishQuestionCount);
            englishRoundCorrect=state.getInt("saved_english_round_correct",englishRoundCorrect);
            englishBestStreak=state.getInt("saved_english_best_streak",englishBestStreak);
            int[] savedOrder=state.getIntArray("saved_english_question_order");
            if(savedOrder!=null){englishQuestionOrder.clear();for(int item:savedOrder)englishQuestionOrder.add(item);}
            if("math_quiz_game".equals(currentScreen)||("math_quiz".equals(currentScreen)&&state.getBoolean("saved_quiz_active",false))){quizActive=true;showMathQuizQuestion();}
            else if("english_quiz_game".equals(currentScreen)){quizActive=true;showEnglishQuizQuestion();}
            else showScreenByKey(currentScreen);
        } else { showHome(); handleQuickAction(getIntent()); }
        if(!prefs.getString("app_pin_hash","").isEmpty())showPinLockDialog();
        AppUpdater.scheduleAutomaticChecks(this);
        if(prefs.getBoolean("welcome_done",false)){
            new Handler(Looper.getMainLooper()).postDelayed(()->{
                if(!isFinishing() && !isDestroyed()){
                    if(getIntent()!=null && getIntent().getBooleanExtra("show_update_prompt",false)){
                        getIntent().removeExtra("show_update_prompt");
                        AppUpdater.checkAndOffer(this);
                    } else {
                        AppUpdater.checkAutomatically(this);
                    }
                }
            },2800);
        }
    }

    private void setupDynamicShortcuts(){
        if(Build.VERSION.SDK_INT<25)return;try{android.content.pm.ShortcutManager manager=getSystemService(android.content.pm.ShortcutManager.class);if(manager==null)return;List<android.content.pm.ShortcutInfo> items=new ArrayList<>();
            String[] ids={"focus25","future_letter","diary"};String[] labels={"Фокус 25 минут","Письмо себе","Дневник"};String[] actions={"com.studywithlove.app.SHORTCUT_FOCUS","com.studywithlove.app.SHORTCUT_LETTER","com.studywithlove.app.SHORTCUT_DIARY"};
            for(int i=0;i<ids.length;i++){Intent intent=new Intent(this,MainActivity.class).setAction(actions[i]).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP|Intent.FLAG_ACTIVITY_SINGLE_TOP);android.content.pm.ShortcutInfo info=new android.content.pm.ShortcutInfo.Builder(this,ids[i]).setShortLabel(labels[i]).setLongLabel(labels[i]).setIcon(android.graphics.drawable.Icon.createWithResource(this,R.mipmap.ic_launcher)).setIntent(intent).build();items.add(info);}manager.setDynamicShortcuts(items);
        }catch(Exception ignored){}
    }
    private void handleQuickAction(Intent intent){
        if(intent==null)return;String action=intent.getAction();if("com.studywithlove.app.SHORTCUT_FOCUS".equals(action)){intent.setAction(null);showPomodoro();timerIsBreak=false;selectedStudyMinutes=Math.max(1,prefs.getInt("selected_study_minutes",25));timerRemainingMs=selectedStudyMinutes*60000L;updateTimerDisplay();startTimer();}
        else if(intent.getBooleanExtra("open_pomodoro_from_tile",false)){intent.removeExtra("open_pomodoro_from_tile");showPomodoro();if(timerRunning)updateTimerDisplay();}
        else if("com.studywithlove.app.SHORTCUT_LETTER".equals(action)){intent.setAction(null);showFutureLetters();}
        else if("com.studywithlove.app.SHORTCUT_DIARY".equals(action)){intent.setAction(null);showDiary();}
    }
    @Override protected void onSaveInstanceState(Bundle outState){
        super.onSaveInstanceState(outState);
        outState.putString("saved_screen",currentScreen);
        outState.putBoolean("saved_quiz_active",quizActive);
        outState.putString("saved_chapter",selectedChapter);
        outState.putString("saved_topic",selectedTopic);
        outState.putInt("saved_quiz_difficulty",quizDifficulty);
        outState.putBoolean("saved_quiz_timed",quizTimed);
        outState.putInt("saved_quiz_score",quizScore);
        outState.putInt("saved_quiz_streak",quizStreak);
        outState.putInt("saved_quiz_best_streak",quizBestStreak);
        outState.putInt("saved_quiz_round_correct",quizRoundCorrect);
        outState.putInt("saved_quiz_level",quizLevel);
        outState.putInt("saved_english_question_index",englishQuestionIndex);
        outState.putInt("saved_english_question_count",englishQuestionCount);
        outState.putInt("saved_english_round_correct",englishRoundCorrect);
        outState.putInt("saved_english_best_streak",englishBestStreak);
        int[] order=new int[englishQuestionOrder.size()];
        for(int i=0;i<englishQuestionOrder.size();i++)order[i]=englishQuestionOrder.get(i);
        outState.putIntArray("saved_english_question_order",order);
    }

    @Override protected void onNewIntent(Intent intent){super.onNewIntent(intent);setIntent(intent);handleQuickAction(intent);}
    private void launchAiTutor() {
        // Открываем ИИ независимо от дополнительных учебных данных.
        // Контекст формируется уже после открытия экрана, чтобы ошибка
        // в фильтрах или хранилище ошибок не закрывала всё приложение.
        try {
            Intent intent = new Intent(MainActivity.this, AiTutorActivity.class);
            startActivity(intent);
        } catch (Exception error) {
            android.util.Log.e("MainActivity", "Не удалось открыть ИИ-помощника", error);
            android.widget.Toast.makeText(
                    MainActivity.this,
                    "Не удалось открыть ИИ-помощника. Попробуй ещё раз.",
                    android.widget.Toast.LENGTH_LONG
            ).show();
        }
    }

    private void showWelcome() { renderWelcomeStep(0, "", "neutral", "lavender", "Математика", 15, 1); }

    private void renderWelcomeStep(int step, String name, String address, String theme, String focus, int minutes, int slide) {
        currentScreen = "welcome";
        applyWelcomeTheme(theme);
        int[] liveAccents={0xFFC97891,0xFF8070A8,0xFF659B86,0xFF5D91B5,0xFFD88968,0xFFC49318};
        if(step==4) PINK=liveAccents[Math.max(0,Math.min(liveAccents.length-1,slide))];
        base("", "");
        root.setPadding(dp(20), dp(16), dp(20), dp(18));
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(4), dp(4), dp(4), dp(4));
        root.addView(page, new LinearLayout.LayoutParams(-1, -1));

        LinearLayout progress = new LinearLayout(this);
        progress.setGravity(Gravity.CENTER);
        for (int i=0;i<3;i++) {
            View dot = new View(this);
            GradientDrawable d = new GradientDrawable();
            d.setShape(GradientDrawable.OVAL);
            d.setColor(i <= (step==0?0:(step<=2?1:2)) ? PINK : (isDarkWelcome(theme) ? 0xFF554956 : 0xFFEADDE2));
            dot.setBackground(d);
            LinearLayout.LayoutParams dotParams = new LinearLayout.LayoutParams(dp((step==0?0:(step<=2?1:2))==i?10:7),dp((step==0?0:(step<=2?1:2))==i?10:7));
            dotParams.setMargins(dp(5),0,dp(5),0);
            progress.addView(dot,dotParams);
        }
        page.addView(progress,lp(-1,28,0,0,0,22));

        if (step == 0) {
            TextView flower = text("🌷", 82, PINK, true);
            flower.setGravity(Gravity.CENTER);
            page.addView(flower,lp(-1,142,0,0,0,12));
            android.animation.ObjectAnimator bloom = android.animation.ObjectAnimator.ofPropertyValuesHolder(flower,
                    android.animation.PropertyValuesHolder.ofFloat(View.SCALE_X,0.88f,1.08f,1f),
                    android.animation.PropertyValuesHolder.ofFloat(View.SCALE_Y,0.88f,1.08f,1f),
                    android.animation.PropertyValuesHolder.ofFloat(View.ROTATION,-5f,4f,0f));
            bloom.setDuration(1400); bloom.setRepeatCount(android.animation.ValueAnimator.INFINITE); bloom.setRepeatMode(android.animation.ValueAnimator.REVERSE); bloom.start();
            addText(page,"Как тебя называть?",25,DARK,true);
            addText(page,"Можно просто ник — имя можно изменить позже в настройках.",14,MUTED,false);
            EditText input = new EditText(this);
            input.setSingleLine(true); input.setText(name); input.setHint("Например, Аня или Sunny");
            input.setTextSize(18); input.setTextColor(DARK); input.setHintTextColor(MUTED);
            input.setPadding(dp(15),dp(10),dp(15),dp(10)); input.setBackground(shape(PALE,16,PINK));
            input.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(24)});
            page.addView(input,lp(-1,58,0,20,0,6));
            TextView error = text("Пожалуйста, введи имя или ник.",12,0xFFE05A70,false);
            error.setVisibility(View.GONE); page.addView(error,lp(-1,-2,0,0,0,4));
            page.addView(new android.widget.Space(this),new LinearLayout.LayoutParams(1,0,1f));
            TextView skip=text("Пропустить",14,MUTED,true);skip.setGravity(Gravity.CENTER);skip.setPadding(0,dp(12),0,dp(8));page.addView(skip,lp(-1,42,0,4,0,0));
            Runnable continueName=()->{
                String value=input.getText().toString().trim();
                if(value.isEmpty()){input.setBackground(shape(PALE,16,0xFFE05A70));error.setVisibility(View.VISIBLE);input.requestFocus();return;}
                ((android.view.inputmethod.InputMethodManager)getSystemService(INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(input.getWindowToken(),0);
                bloom.cancel();renderWelcomeStep(1,value,address,theme,focus,minutes,slide);
            };
            skip.setOnClickListener(v->{bloom.cancel();renderWelcomeStep(1,"Друг",address,theme,focus,minutes,slide);});
            input.addTextChangedListener(new android.text.TextWatcher(){
                public void beforeTextChanged(CharSequence s,int st,int c,int a){}
                public void onTextChanged(CharSequence s,int st,int before,int count){flower.setScaleX(1f+Math.min(.22f,s.length()*.012f));flower.setScaleY(1f+Math.min(.22f,s.length()*.012f));if(!s.toString().trim().isEmpty()){error.setVisibility(View.GONE);input.setBackground(shape(PALE,16,PINK));}}
                public void afterTextChanged(android.text.Editable e){}
            });
            input.setOnEditorActionListener((v,action,event)->{continueName.run();return true;});
            input.requestFocus();
            getWindow().setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE|android.view.WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);
        } else if (step == 1) {
            addText(page,"Как к тебе обращаться?",25,DARK,true);
            addText(page,"Выбери один вариант.",14,MUTED,false);
            String[] labels={"Девушка","Парень","Не указывать"};
            String[] values={"female","male","neutral"};
            for(int i=0;i<3;i++){
                final String value=values[i];
                Button choice=button((address.equals(value)?"✓  ":"")+labels[i],address.equals(value));
                page.addView(choice,lp(-1,54,0,12,0,3));
                choice.setOnClickListener(v->{v.performHapticFeedback(android.view.HapticFeedbackConstants.VIRTUAL_KEY);renderWelcomeStep(2,name,value,theme,focus,minutes,slide);});
            }
            page.addView(new android.widget.Space(this),new LinearLayout.LayoutParams(1,0,1f));
            TextView skip=text("Пропустить",14,MUTED,true);skip.setGravity(Gravity.CENTER);skip.setPadding(0,dp(12),0,dp(8));page.addView(skip,lp(-1,42,0,8,0,0));skip.setOnClickListener(v->renderWelcomeStep(2,name,"neutral",theme,focus,minutes,slide));
        } else if (step == 2) {
            addText(page,"Выбери аватарку",25,DARK,true);
            addText(page,"Её можно будет поменять позже.",14,MUTED,false);
            String[] avatars={"🌸","🐰","🦋","🐱","🌷"};
            String[] moreAvatars={"⭐","📚","🌻","🧸","🍓","💗","🦄","🐼","🐨","🍀","🌙","✨","🎀","🐥","🪻","🌈","🍒","🧁","🪴","💜"};
            android.widget.GridLayout avatarGrid=new android.widget.GridLayout(this);avatarGrid.setColumnCount(3);
            String selectedAvatar=prefs.getString("onboarding_avatar","🌸");
            Runnable renderAvatarChoices=()->{
                avatarGrid.removeAllViews();
                for(String avatar:avatars){
                    Button av=button((selectedAvatar.equals(avatar)?"✓  ":"")+avatar,selectedAvatar.equals(avatar));
                    android.widget.GridLayout.LayoutParams ap=new android.widget.GridLayout.LayoutParams();
                    ap.width=0;ap.height=dp(76);ap.columnSpec=android.widget.GridLayout.spec(android.widget.GridLayout.UNDEFINED,1f);
                    ap.setMargins(dp(5),dp(6),dp(5),dp(6));avatarGrid.addView(av,ap);
                    av.setOnClickListener(v->{prefs.edit().putString("onboarding_avatar",avatar).apply();renderWelcomeStep(3,name,address,theme,focus,minutes,slide);});
                }
                Button plus=button("＋",false);
                android.widget.GridLayout.LayoutParams pp=new android.widget.GridLayout.LayoutParams();
                pp.width=0;pp.height=dp(76);pp.columnSpec=android.widget.GridLayout.spec(android.widget.GridLayout.UNDEFINED,1f);
                pp.setMargins(dp(5),dp(6),dp(5),dp(6));avatarGrid.addView(plus,pp);
                plus.setOnClickListener(v->{
                    android.widget.GridLayout moreGrid=new android.widget.GridLayout(this);moreGrid.setColumnCount(4);
                    for(String emoji:moreAvatars){TextView option=text(emoji,25,DARK,false);option.setGravity(Gravity.CENTER);option.setBackground(shape(selectedAvatar.equals(emoji)?0xFFFFE3EC:PALE,14,selectedAvatar.equals(emoji)?PINK:0));
                        android.widget.GridLayout.LayoutParams ep=new android.widget.GridLayout.LayoutParams();ep.width=dp(56);ep.height=dp(56);ep.setMargins(dp(3),dp(3),dp(3),dp(3));moreGrid.addView(option,ep);
                        option.setOnClickListener(q->{prefs.edit().putString("onboarding_avatar",emoji).apply();renderWelcomeStep(3,name,address,theme,focus,minutes,slide);((android.app.Dialog)moreGrid.getTag()).dismiss();});
                    }
                    android.widget.ScrollView scroll=new android.widget.ScrollView(this);scroll.setPadding(dp(8),dp(4),dp(8),dp(4));scroll.addView(moreGrid);
                    android.app.AlertDialog picker=new android.app.AlertDialog.Builder(dialogContext()).setTitle("Другие аватары").setView(scroll).setNegativeButton("Закрыть",null).create();moreGrid.setTag(picker);picker.show();
                });
            };
            renderAvatarChoices.run();
            page.addView(avatarGrid,lp(-1,-2,0,22,0,0));
            page.addView(new android.widget.Space(this),new LinearLayout.LayoutParams(1,0,1f));
            TextView skip=text("Пропустить",14,MUTED,true);skip.setGravity(Gravity.CENTER);skip.setPadding(0,dp(12),0,dp(8));page.addView(skip,lp(-1,42,0,8,0,0));skip.setOnClickListener(v->renderWelcomeStep(3,name,address,theme,focus,minutes,slide));
        } else if (step == 3) {
            addText(page,"Выбери тему приложения",25,DARK,true);
            addText(page,"Можно выбрать светлое или тёмное оформление.",14,MUTED,false);
            String[][] choices={{"pink","Розовая"},{"lavender","Лавандовая"},{"lilac","Сиреневая"},{"mint","Мятная"},{"white","Белая"},{"night","Ночная"}};
            for(String[] c:choices){
                Button option=button((theme.equals(c[0])?"✓  ":"")+c[1],theme.equals(c[0]));
                page.addView(option,lp(-1,64,0,14,0,4));
                option.setOnClickListener(v->{v.performHapticFeedback(android.view.HapticFeedbackConstants.VIRTUAL_KEY);renderWelcomeStep(4,name,address,c[0],focus,minutes,slide);});
            }
            page.addView(new android.widget.Space(this),new LinearLayout.LayoutParams(1,0,1f));
            TextView skip=text("Пропустить",14,MUTED,true);skip.setGravity(Gravity.CENTER);skip.setPadding(0,dp(12),0,dp(8));page.addView(skip,lp(-1,42,0,8,0,0));skip.setOnClickListener(v->renderWelcomeStep(4,name,address,theme,focus,minutes,slide));
        } else if (step == 4) {
            addText(page,"Выбери цвет акцента",25,DARK,true);
            addText(page,"Он сразу применяется к кнопкам и деталям.",14,MUTED,false);
            int[] accents={0xFFC97891,0xFF8070A8,0xFF659B86,0xFF5D91B5,0xFFD88968,0xFFC49318};
            String[] names={"Розовый","Лавандовый","Мятный","Голубой","Персик","Золотой"};
            int accentIndex=Math.max(0,Math.min(accents.length-1,slide));
            LinearLayout preview=card();preview.setPadding(dp(14),dp(12),dp(14),dp(12));preview.setBackground(shape(PALE,20,PINK));
            addText(preview,"Предпросмотр",14,DARK,true);
            Button sample=button("Моя первая цель  ·  1 минута",true);preview.addView(sample,lp(-1,46,0,8,0,0));
            page.addView(preview,lp(-1,-2,0,12,0,14));
            android.widget.GridLayout palette=new android.widget.GridLayout(this);palette.setColumnCount(3);
            for(int i=0;i<accents.length;i++){
                final int index=i;
                TextView swatch=text((i==accentIndex?"✓  ":"")+names[i],13,accents[i],true);
                swatch.setGravity(Gravity.CENTER);swatch.setBackground(shape(PALE,15,accents[i]));
                android.widget.GridLayout.LayoutParams p=new android.widget.GridLayout.LayoutParams();p.width=0;p.height=dp(52);
                p.columnSpec=android.widget.GridLayout.spec(android.widget.GridLayout.UNDEFINED,1f);p.setMargins(dp(4),dp(4),dp(4),dp(4));
                palette.addView(swatch,p);
                swatch.setOnClickListener(v->{v.performHapticFeedback(android.view.HapticFeedbackConstants.VIRTUAL_KEY);renderWelcomeStep(5,name,address,theme,focus,minutes,index);});
            }
            page.addView(palette,lp(-1,-2,0,0,0,10));
            page.addView(new android.widget.Space(this),new LinearLayout.LayoutParams(1,0,1f));
            TextView skip=text("Пропустить",14,MUTED,true);skip.setGravity(Gravity.CENTER);skip.setPadding(0,dp(12),0,dp(8));page.addView(skip,lp(-1,42,0,8,0,0));skip.setOnClickListener(v->renderWelcomeStep(5,name,address,theme,focus,minutes,slide));
        } else {
            int[] accents={0xFFC97891,0xFF8979B8,0xFF659B86,0xFF5D91B5,0xFFD88968,0xFFC49318};
            int chosen=accents[Math.max(0,Math.min(accents.length-1,slide))];
            prefs.edit().putString("display_name",name.isEmpty()?"Друг":name)
                    .putString("profile_gender",address).putString("app_theme",theme)
                    .putInt("app_accent_color",chosen).putString("learning_focus",focus)
                    .putInt("daily_goal_minutes",minutes).putInt("weekly_goal_minutes",minutes*5)
                    .putBoolean("welcome_done",true).putBoolean("onboarding_gift_flower",true)
                    .putInt("flower_petals",Math.max(1,prefs.getInt("flower_petals",0)))
                    .putString("onboarding_avatar",prefs.getString("onboarding_avatar","🌸")).apply();
            applySavedTheme();
            TextView flower=text("🌸",82,PINK,true);flower.setGravity(Gravity.CENTER);page.addView(flower,lp(-1,145,0,0,0,8));
            TextView confetti=text("✦   ✧   ✦   ✿   ✧",20,PINK,true);confetti.setGravity(Gravity.CENTER);page.addView(confetti,lp(-1,32,0,0,0,8));
            android.animation.ObjectAnimator confettiAnim=android.animation.ObjectAnimator.ofFloat(confetti,View.TRANSLATION_Y,-dp(8),dp(8));confettiAnim.setDuration(700);confettiAnim.setRepeatCount(5);confettiAnim.setRepeatMode(android.animation.ValueAnimator.REVERSE);confettiAnim.start();
            addText(page,"Рада познакомиться, "+(name.isEmpty()?"друг":name)+"!",24,DARK,true);
            addText(page,"Твой первый цветочек уже ждёт тебя в приложении 🌷",14,MUTED,false);
            LinearLayout gift=card();gift.setGravity(Gravity.CENTER);gift.setBackground(shape(PALE,18,PINK));addText(gift,"🎁  Подарок за регистрацию: первая наклейка-цветок",14,DARK,true);page.addView(gift,lp(-1,-2,0,16,0,10));
            addText(page,"Первый маленький успех — сделай 1 минуту фокуса.",14,MUTED,false);
            page.addView(new android.widget.Space(this),new LinearLayout.LayoutParams(1,0,1f));
            Button begin=button("Начать 1 минуту фокуса",true);page.addView(begin,lp(-1,52,0,18,0,6));begin.setOnClickListener(v->{selectedStudyMinutes=1;timerRemainingMs=60000L;showPomodoro();});
            TextView later=text("Пропустить",14,MUTED,true);later.setGravity(Gravity.CENTER);later.setPadding(0,dp(12),0,dp(8));page.addView(later,lp(-1,42,0,4,0,0));later.setOnClickListener(v->showHome());
        }
    }

    private boolean isDarkWelcome(String theme){return "night".equals(theme);}
    
    private void applyWelcomeTheme(String theme) {
        ThemePalette palette=ThemePalette.resolveTheme(this,prefs,theme);
        BG=palette.background;PINK=palette.accent;PALE=palette.soft;DARK=palette.text;MUTED=palette.muted;ON_ACCENT=palette.onAccent;SUCCESS=palette.success;ERROR=palette.error;
        getTheme().applyStyle(ThemePalette.accentStyleForColor(PINK),true);
        if(getWindow()!=null){getWindow().setStatusBarColor(BG);getWindow().setNavigationBarColor(BG);}
    }

    private void loadChapters() {
        chapters.clear();
        add("1️⃣ Натуральные числа и действия с ними", "1.1. Натуральные числа", "1.2. Сравнение и упорядочивание", "1.3. Округление натуральных чисел", "1.4. Сложение и вычитание натуральных чисел", "1.5. Квадрат и куб натурального числа", "1.6. Умножение и деление натуральных чисел", "1.7. Числовые выражения", "1.8. Делители и кратные числа", "1.9. Простые и составные числа", "1.10. Признаки делимости");
        add("2️⃣ Обыкновенные дроби", "2.1. Правильные и неправильные дроби", "2.2. Сравнение и упорядочивание", "2.11. Сокращение дробей", "2.12. Приведение дробей к общему знаменателю", "2.3. Сложение и вычитание дробей с разными знаменателями", "2.4. Сложение смешанных чисел", "2.5. Вычитание смешанных чисел", "2.6. Умножение обыкновенных дробей", "2.7. Умножение смешанных чисел", "2.8. Деление обыкновенных дробей", "2.9. Деление смешанных чисел", "2.10. Нахождение части числа и числа по его части");
        add("3️⃣ Десятичные дроби", "3.1. Десятичные дроби", "3.2. Сравнение и упорядочивание", "3.3. Округление десятичных дробей", "3.4. Перевод обыкновенной дроби в десятичную и наоборот", "3.5. Сложение и вычитание десятичных дробей", "3.6. Умножение и деление десятичных дробей на степени числа 10", "3.7. Умножение десятичной дроби на натуральное число", "3.8. Умножение десятичных дробей", "3.9. Деление десятичной дроби на натуральное число", "3.10. Деление числа на десятичную дробь", "3.11. Действия над обыкновенными и десятичными дробями", "3.12. Среднее арифметическое десятичных дробей", "3.13. Задачи на десятичные дроби");
        add("4️⃣ Процент", "4.1. Процент, обыкновенная дробь, десятичная дробь", "4.2. Процент от числа", "4.3. Нахождение числа по проценту", "4.4. Увеличение и уменьшение величины на определённый процент", "4.5. Отношение и пропорция", "4.6. Решение задач на проценты");
        Set<String> ids = prefs.getStringSet("custom_lesson_ids", new TreeSet<String>());
        for (String id : ids) {
            String name = prefs.getString("custom_lesson_name_" + id, "Мой урок");
            chapters.put("CUSTOM:" + id + ":" + name, new ArrayList<>(prefs.getStringSet("custom_lesson_topics_" + id, new TreeSet<String>())));
        }
        SharedPreferences.Editor reviewMigration=prefs.edit();boolean migratedReviewDates=false;for(Map.Entry<String,List<String>> entry:chapters.entrySet())for(String topic:entry.getValue())if(topicProgressForChapter(entry.getKey(),topic)==100){String key="topic_completed_at_"+topicStorageSuffix(entry.getKey(),topic);if(!prefs.contains(key)){reviewMigration.putLong(key,System.currentTimeMillis());migratedReviewDates=true;}}if(migratedReviewDates)reviewMigration.apply();
    }
    private void add(String name, String... topics) { List<String> list = new ArrayList<>(); for (String t : topics) list.add(t); chapters.put(name, list); }

    /** Mirrors the legacy study-day set into Room without blocking the first screen. */
    private void syncStudyDaysToRoom() {
        final Set<String> legacyDays = new TreeSet<>(
                prefs.getStringSet("study_days", new TreeSet<String>()));
        new Thread(() -> {
            try {
                List<StudyDayEntity> rows = new ArrayList<>();
                for (String day : legacyDays) {
                    if (day != null && day.matches("\\d{4}-\\d{2}-\\d{2}")) {
                        rows.add(new StudyDayEntity(day));
                    }
                }
                if (!rows.isEmpty()) {
                    StudyHistoryDatabase.getInstance(getApplicationContext())
                            .studyDayDao().insertAll(rows);
                }
            } catch (Exception error) {
                Log.w("StudyWithLove", "Room study history sync skipped", error);
            }
        }, "study-history-room-sync").start();
    }

    /** Seven-day activity chart based on real completed-study dates, not app visits. */
    private void addWeeklyStudyChart(LinearLayout container) {
        int periodDays = prefs == null ? 7 : prefs.getInt("stats_activity_period_days", 7);
        if (periodDays != 30) periodDays = 7;

        LinearLayout periodRow = new LinearLayout(this);
        periodRow.setOrientation(LinearLayout.HORIZONTAL);
        periodRow.setGravity(Gravity.CENTER_VERTICAL);
        TextView caption = text("УЧЕБНАЯ АКТИВНОСТЬ", 10, MUTED, true);
        caption.setLetterSpacing(0.08f);
        periodRow.addView(caption, new LinearLayout.LayoutParams(0, -2, 1f));
        String[] periodLabels = {"7 дней", "30 дней"};
        int[] periodValues = {7, 30};
        for (int i = 0; i < periodValues.length; i++) {
            final int selectedPeriod = periodValues[i];
            TextView chip = text(periodLabels[i], 10, periodDays == selectedPeriod ? PINK : MUTED, true);
            chip.setGravity(Gravity.CENTER);
            chip.setPadding(dp(11), dp(7), dp(11), dp(7));
            chip.setBackground(shape(periodDays == selectedPeriod ? 0xFFF0EDFA : Color.TRANSPARENT, 12, 0));
            chip.setOnClickListener(v -> {
                if (prefs != null) prefs.edit().putInt("stats_activity_period_days", selectedPeriod).apply();
                showDetailedStats();
            });
            LinearLayout.LayoutParams chipParams = lp(-2, -2, i == 0 ? 0 : 5, 0, 0, 0);
            periodRow.addView(chip, chipParams);
        }
        container.addView(periodRow, lp(-1, -2, 0, 0, 0, 3));

        Set<String> activeDays = prefs == null ? new TreeSet<String>()
                : new TreeSet<>(prefs.getStringSet("study_days", new TreeSet<String>()));
        Calendar day = Calendar.getInstance(AppTime.zone());
        day.add(Calendar.DAY_OF_YEAR, -(periodDays - 1));
        SimpleDateFormat keyFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        keyFormat.setTimeZone(AppTime.zone());
        SimpleDateFormat labelFormat = new SimpleDateFormat(periodDays == 7 ? "EE" : "d", new Locale("ru"));
        labelFormat.setTimeZone(AppTime.zone());
        List<BarEntry> entries = new ArrayList<>();
        List<String> labels = new ArrayList<>();
        int activeCount = 0;
        int periodMinutes = 0;
        int maxDailyMinutes = 0;
        String bestDayDate = "—";
        int[] weekdayMinutes = new int[8];
        Calendar previousDay = Calendar.getInstance(AppTime.zone());
        previousDay.add(Calendar.DAY_OF_YEAR, -(periodDays * 2 - 1));
        int previousPeriodMinutes = 0;
        for (int i = 0; i < periodDays; i++) {
            String previousKey = keyFormat.format(previousDay.getTime());
            previousPeriodMinutes += studyMinutesForDate(previousKey);
            previousDay.add(Calendar.DAY_OF_YEAR, 1);
        }
        for (int i = 0; i < periodDays; i++) {
            String key = keyFormat.format(day.getTime());
            int minutes = studyMinutesForDate(key);
            // Include legacy focus records even if an older app build missed the study-day marker.
            boolean active = activeDays.contains(key) || minutes > 0;
            if (active) activeCount++;
            periodMinutes += minutes;
            weekdayMinutes[day.get(Calendar.DAY_OF_WEEK)] += minutes;
            if (minutes > maxDailyMinutes) {
                maxDailyMinutes = minutes;
                SimpleDateFormat bestDayFormat = new SimpleDateFormat("d MMM", new Locale("ru"));
                bestDayFormat.setTimeZone(AppTime.zone());
                bestDayDate = bestDayFormat.format(day.getTime());
            }
            entries.add(new BarEntry(i, minutes));
            if (periodDays == 30 && (i == 0 || day.get(Calendar.DAY_OF_MONTH) == 1)) {
                SimpleDateFormat monthBoundaryFormat = new SimpleDateFormat("d MMM", new Locale("ru"));
                monthBoundaryFormat.setTimeZone(AppTime.zone());
                labels.add(monthBoundaryFormat.format(day.getTime()));
            } else {
                labels.add(labelFormat.format(day.getTime()));
            }
            day.add(Calendar.DAY_OF_YEAR, 1);
        }

        BarChart chart = new BarChart(this);
        chart.setBackgroundColor(Color.TRANSPARENT);
        chart.setDrawGridBackground(false);
        chart.setDrawBorders(false);
        chart.getDescription().setEnabled(false);
        chart.getLegend().setEnabled(false);
        chart.setTouchEnabled(false);
        chart.setScaleEnabled(false);
        chart.setPinchZoom(false);
        chart.setExtraOffsets(0, 0, 0, 0);
        chart.setViewPortOffsets(dp(2), dp(4), dp(2), dp(22));

        BarDataSet dataSet = new BarDataSet(entries, "");
        dataSet.setColor(PINK);
        dataSet.setDrawValues(periodDays == 7);
        dataSet.setValueTextSize(9f);
        dataSet.setValueTextColor(MUTED);
        dataSet.setValueFormatter(new com.github.mikephil.charting.formatter.ValueFormatter() {
            @Override public String getBarLabel(BarEntry entry) {
                return entry.getY() <= 0 ? "" : Math.round(entry.getY()) + "м";
            }
        });
        dataSet.setHighLightAlpha(0);
        BarData data = new BarData(dataSet);
        data.setBarWidth(periodDays == 7 ? 0.46f : 0.62f);
        chart.setData(data);

        XAxis xAxis = chart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawAxisLine(false);
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1f);
        xAxis.setLabelCount(periodDays == 7 ? 7 : 10, false);
        xAxis.setTextSize(9f);
        xAxis.setTextColor(MUTED);
        xAxis.setValueFormatter(new com.github.mikephil.charting.formatter.ValueFormatter() {
            @Override public String getFormattedValue(float value) {
                int index = Math.round(value);
                return index >= 0 && index < labels.size() ? labels.get(index) : "";
            }
        });

        chart.getAxisLeft().setAxisMinimum(0f);
        chart.getAxisLeft().setAxisMaximum(Math.max(35f, maxDailyMinutes * 1.38f));
        chart.getAxisLeft().setDrawLabels(false);
        chart.getAxisLeft().setDrawAxisLine(false);
        chart.getAxisLeft().setDrawGridLines(true);
        chart.getAxisLeft().setGridColor(blendColors(BG, PINK, isDarkAppearance() ? 0.22f : 0.12f));
        chart.getAxisLeft().setGridLineWidth(0.7f);
        chart.getAxisRight().setEnabled(false);
        chart.animateY(420);
        container.addView(chart, lp(-1, periodDays == 7 ? 116 : 142, 0, 3, 0, 8));

        int averageMinutes = periodMinutes / periodDays;
        LinearLayout metrics = new LinearLayout(this);
        metrics.setOrientation(LinearLayout.HORIZONTAL);
        metrics.setGravity(Gravity.CENTER_VERTICAL);
        String[] metricValues = {periodMinutes + " мин", activeCount + "/" + periodDays, averageMinutes + " мин"};
        String[] metricLabels = {"ВСЕГО", "АКТИВНЫЕ ДНИ", "СРЕДНЕЕ В ДЕНЬ"};
        for (int i = 0; i < metricValues.length; i++) {
            LinearLayout metric = new LinearLayout(this);
            metric.setOrientation(LinearLayout.VERTICAL);
            metric.setGravity(Gravity.CENTER);
            metric.setPadding(dp(5), dp(9), dp(5), dp(9));
            metric.setBackground(shape(themeSurfaceColor(PALE), 13, 0));
            TextView value = text(metricValues[i], 16, DARK, true);
            value.setGravity(Gravity.CENTER);
            metric.addView(value, lp(-1, -2, 0, 0, 0, 3));
            TextView label = text(metricLabels[i], 8, MUTED, true);
            label.setGravity(Gravity.CENTER);
            metric.addView(label, lp(-1, -2, 0, 0, 0, 0));
            LinearLayout.LayoutParams metricParams = new LinearLayout.LayoutParams(0, -2, 1f);
            metricParams.setMargins(dp(i == 0 ? 0 : 4), 0, dp(i == 2 ? 0 : 4), 0);
            metrics.addView(metric, metricParams);
        }
        container.addView(metrics, lp(-1, -2, 0, 1, 0, 2));
        int averageActiveDay = activeCount == 0 ? 0 : periodMinutes / activeCount;
        addText(container, "В среднем за учебный день: " + averageActiveDay + " мин", 10, MUTED, false);
        if (periodDays == 7) {
            int weeklyGoal = Math.max(1, prefs == null ? 300 : prefs.getInt("weekly_goal_minutes", 300));
            int goalPercent = periodMinutes * 100 / weeklyGoal;
            int remainingGoal = Math.max(0, weeklyGoal - periodMinutes);
            LinearLayout goalSummary = new LinearLayout(this);
            goalSummary.setOrientation(LinearLayout.VERTICAL);
            goalSummary.setPadding(dp(11), dp(9), dp(11), dp(9));
            goalSummary.setBackground(shape(isDarkAppearance() ? 0xFF302B38 : 0xFFF4F1FA, 14, 0));
            LinearLayout goalHeader = new LinearLayout(this);
            goalHeader.setGravity(Gravity.CENTER_VERTICAL);
            TextView goalTitle = text("НЕДЕЛЬНАЯ ЦЕЛЬ", 9, MUTED, true);
            goalHeader.addView(goalTitle, new LinearLayout.LayoutParams(0, -2, 1f));
            goalHeader.addView(text(Math.min(100, goalPercent) + "%", 12, PINK, true));
            goalSummary.addView(goalHeader, lp(-1, -2, 0, 0, 0, 5));
            addText(goalSummary, periodMinutes + " из " + weeklyGoal + " минут"
                    + (remainingGoal > 0 ? " · осталось " + remainingGoal + " мин" : " · цель выполнена"), 10, DARK, true);
            ProgressBar goalBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
            goalBar.setIndeterminate(false);
            goalBar.setMax(100);
            goalBar.setProgress(Math.min(100, goalPercent));
            goalBar.setProgressDrawable(roundedAchievementProgress(isDarkAppearance() ? 0xFF514650 : 0xFFECE6F4, PINK));
            goalSummary.addView(goalBar, lp(-1, 7, 0, 6, 0, 0));
            container.addView(goalSummary, lp(-1, -2, 0, 2, 0, 5));
        }
        addText(container, periodMinutes > 0
                ? "Лучший день: " + bestDayDate + " · " + maxDailyMinutes + " мин"
                : "Пока нет данных о времени занятий за этот период", 10, MUTED, false);
        int difference = periodMinutes - previousPeriodMinutes;
        String comparison;
        if (previousPeriodMinutes == 0) {
            comparison = "Сравнение появится после накопления данных за предыдущий период";
        } else {
            int changePercent = Math.round(Math.abs(difference) * 100f / previousPeriodMinutes);
            comparison = difference > 0
                    ? "На " + difference + " мин (+" + changePercent + "%) больше предыдущих " + periodDays + " дней"
                    : difference < 0
                    ? "На " + Math.abs(difference) + " мин (-" + changePercent + "%) меньше предыдущих " + periodDays + " дней"
                    : "Столько же, сколько за предыдущие " + periodDays + " дней";
        }
        addText(container, comparison, 10, MUTED, false);

        int regularity = periodDays == 0 ? 0 : activeCount * 100 / periodDays;
        int currentRun = currentStreak();
        int longestRun = Math.max(currentRun, prefs == null ? 0 : prefs.getInt("longest_streak", 0));
        addText(container, "Регулярность: " + regularity + "% · Сейчас подряд: " + currentRun
                + " дн. · Рекорд: " + longestRun + " дн.", 10, MUTED, false);

        int bestWeekday = 0;
        for (int weekday = 1; weekday <= 7; weekday++) {
            if (bestWeekday == 0 || weekdayMinutes[weekday] > weekdayMinutes[bestWeekday]) bestWeekday = weekday;
        }
        if (periodMinutes > 0 && bestWeekday > 0 && weekdayMinutes[bestWeekday] > 0) {
            String[] weekdayNames = {"", "воскресенье", "понедельник", "вторник", "среда",
                    "четверг", "пятница", "суббота"};
            addText(container, "Больше всего времени на учёбу: " + weekdayNames[bestWeekday]
                    + " · " + weekdayMinutes[bestWeekday] + " мин", 10, MUTED, false);
        }

        // A compact week-by-week breakdown makes the 30-day view easier to compare.
        if (periodDays == 30) {
            int weekCount = (periodDays + 6) / 7;
            int[] weeklyTotals = new int[weekCount];
            int maxWeeklyMinutes = 0;
            Calendar weeklyDay = Calendar.getInstance(AppTime.zone());
            weeklyDay.add(Calendar.DAY_OF_YEAR, -(periodDays - 1));
            for (int week = 0; week < weekCount; week++) {
                int daysInWeek = Math.min(7, periodDays - week * 7);
                for (int d = 0; d < daysInWeek; d++) {
                    String dateKey = keyFormat.format(weeklyDay.getTime());
                    weeklyTotals[week] += studyMinutesForDate(dateKey);
                    weeklyDay.add(Calendar.DAY_OF_YEAR, 1);
                }
                maxWeeklyMinutes = Math.max(maxWeeklyMinutes, weeklyTotals[week]);
            }

            LinearLayout weeklyBreakdown = new LinearLayout(this);
            weeklyBreakdown.setOrientation(LinearLayout.VERTICAL);
            weeklyBreakdown.setPadding(0, dp(8), 0, 0);
            addText(weeklyBreakdown, "РАСПРЕДЕЛЕНИЕ ПО НЕДЕЛЯМ", 10, MUTED, true);
            for (int week = 0; week < weekCount; week++) {
                LinearLayout weekRow = new LinearLayout(this);
                weekRow.setOrientation(LinearLayout.VERTICAL);
                weekRow.setPadding(0, dp(5), 0, dp(2));
                LinearLayout weekLabels = new LinearLayout(this);
                weekLabels.setGravity(Gravity.CENTER_VERTICAL);
                int daysInWeek = Math.min(7, periodDays - week * 7);
                String dayUnit = daysInWeek == 1 ? "день" : (daysInWeek < 5 ? "дня" : "дней");
                TextView weekName = text("Неделя " + (week + 1) + " · " + daysInWeek + " " + dayUnit, 10, DARK, true);
                weekLabels.addView(weekName, new LinearLayout.LayoutParams(0, -2, 1f));
                TextView weekValue = text(weeklyTotals[week] + " мин", 10, MUTED, true);
                weekLabels.addView(weekValue);
                weekRow.addView(weekLabels, lp(-1, -2, 0, 0, 0, 4));
                ProgressBar weekBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
                weekBar.setIndeterminate(false);
                weekBar.setMax(Math.max(1, maxWeeklyMinutes));
                weekBar.setProgress(weeklyTotals[week]);
                weekBar.setProgressDrawable(roundedAchievementProgress(isDarkAppearance() ? 0xFF514650 : 0xFFECE6F4, PINK));
                weekRow.addView(weekBar, lp(-1, 6, 0, 0, 0, 0));
                weeklyBreakdown.addView(weekRow, lp(-1, -2, 0, 0, 0, 1));
            }
            container.addView(weeklyBreakdown, lp(-1, -2, 0, 3, 0, 0));
        }
    }

    private static String todayKey() {
        SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        f.setTimeZone(AppTime.zone());
        return f.format(new Date());
    }

    private static int reminderRequestCode(int day, int hour, int minute) { return 5000 + day * 10000 + hour * 100 + minute; }

    private void chooseQuietTime(String key){String value=prefs.getString(key,key.endsWith("start")?"22:00":"08:00");String[] p=value.split(":");int h=22,m=0;try{h=Integer.parseInt(p[0]);m=Integer.parseInt(p[1]);}catch(Exception ignored){}new TimePickerDialog(dialogContext(),(view,hour,minute)->{String time=String.format(Locale.US,"%02d:%02d",hour,minute);prefs.edit().putString(key,time).apply();scheduleReminders(this);showSettings();},h,m,true).show();}
    private static void scheduleEveningRest(Context context,SharedPreferences p,AlarmManager am){
        Intent intent=new Intent(context,ReminderReceiver.class).setAction("study_evening_rest").putExtra("message","На сегодня достаточно. Пора отдохнуть и восстановить силы 🌙").putExtra("id",9810);
        PendingIntent pi=PendingIntent.getBroadcast(context,9810,intent,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
        if(!p.getBoolean("evening_rest_enabled",false)||!p.getBoolean("notifications_enabled",true)){am.cancel(pi);pi.cancel();return;}
        int hour=21,minute=0;try{String[] bits=p.getString("quiet_hours_start","22:00").split(":");hour=Integer.parseInt(bits[0]);minute=Integer.parseInt(bits[1]);if(hour<18){hour=21;minute=0;}}catch(Exception ignored){}
        Calendar next=Calendar.getInstance(AppTime.zone());next.set(Calendar.HOUR_OF_DAY,hour);next.set(Calendar.MINUTE,minute);next.set(Calendar.SECOND,0);next.set(Calendar.MILLISECOND,0);if(next.getTimeInMillis()<=System.currentTimeMillis())next.add(Calendar.DAY_OF_YEAR,1);
        if(Build.VERSION.SDK_INT>=31&&!am.canScheduleExactAlarms())am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,next.getTimeInMillis(),pi);else if(Build.VERSION.SDK_INT>=23)am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,next.getTimeInMillis(),pi);else am.setExact(AlarmManager.RTC_WAKEUP,next.getTimeInMillis(),pi);
    }
    private static boolean isQuietHour(int hour,int minute,SharedPreferences p){if(!p.getBoolean("quiet_hours_enabled",false))return false;try{String[] a=p.getString("quiet_hours_start","22:00").split(":"),b=p.getString("quiet_hours_end","08:00").split(":");int start=Integer.parseInt(a[0])*60+Integer.parseInt(a[1]),end=Integer.parseInt(b[0])*60+Integer.parseInt(b[1]),now=hour*60+minute;if(start==end)return true;return start<end?(now>=start&&now<end):(now>=start||now<end);}catch(Exception e){return false;}}
    public static void scheduleReminders(Context context) {
        SharedPreferences p = context.getSharedPreferences(PREFS, MODE_PRIVATE);
        AlarmManager am = (AlarmManager) context.getSystemService(ALARM_SERVICE);
        scheduleEveningRest(context,p,am);
        // Cancel alarms from the previous saved schedule.
        Set<String> oldKeys = p.getStringSet("scheduled_alarm_keys", new TreeSet<String>());
        for (String key : new TreeSet<>(oldKeys)) {
            try {
                String[] bits = key.split("_");
                int day = Integer.parseInt(bits[0]);
                String[] hm = bits[1].split(":");
                int hour = Integer.parseInt(hm[0]), minute = Integer.parseInt(hm[1]);
                int id = reminderRequestCode(day, hour, minute);
                Intent old = new Intent(context, ReminderReceiver.class).setAction("study_reminder_" + key);
                PendingIntent oldPi = PendingIntent.getBroadcast(context, id, old, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
                am.cancel(oldPi); oldPi.cancel();
            } catch (Exception ignored) { }
        }
        // Cancel the four fixed reminders from version 1, if this is an upgrade.
        for (int i = 0; i < 4; i++) {
            Intent old = new Intent(context, ReminderReceiver.class).setAction(null);
            PendingIntent pi = PendingIntent.getBroadcast(context, 300 + i, old, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            am.cancel(pi); pi.cancel();
        }
        if (!p.getBoolean("notifications_enabled", true) || p.getBoolean("do_not_disturb", false)) { p.edit().putStringSet("scheduled_alarm_keys", new TreeSet<String>()).apply(); return; }
        Set<String> days = p.getStringSet("reminder_days", null);
        if (days == null) { days = new TreeSet<>(); for (int d = 1; d <= 7; d++) days.add(String.valueOf(d)); }
        Set<String> times = p.getStringSet("reminder_times", null);
        if (times == null) times = new TreeSet<>(java.util.Arrays.asList("20:00"));
        Set<String> newKeys = new TreeSet<>();
        TimeZone tz = AppTime.zone();
        for (String dayValue : days) for (String timeValue : times) {
            try {
                int day = Integer.parseInt(dayValue);
                String[] parts = timeValue.split(":");
                int hour = Integer.parseInt(parts[0]), minute = Integer.parseInt(parts[1]);
                if(isQuietHour(hour,minute,p))continue;
                String key = day + "_" + String.format(Locale.US, "%02d:%02d", hour, minute);
                Calendar next = Calendar.getInstance(tz);
                next.set(Calendar.DAY_OF_WEEK, day);
                next.set(Calendar.HOUR_OF_DAY, hour); next.set(Calendar.MINUTE, minute);
                next.set(Calendar.SECOND, 0); next.set(Calendar.MILLISECOND, 0);
                if (next.getTimeInMillis() <= System.currentTimeMillis()) next.add(Calendar.DAY_OF_YEAR, 7);
                int id = reminderRequestCode(day, hour, minute);
                Intent intent = new Intent(context, ReminderReceiver.class).setAction("study_reminder_" + key)
                        .putExtra("message", "🌸 Пора немного позаниматься! Ты сможешь!").putExtra("id", id);
                PendingIntent pi = PendingIntent.getBroadcast(context, id, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
                if (Build.VERSION.SDK_INT >= 23) { if (Build.VERSION.SDK_INT < 31 || am.canScheduleExactAlarms()) am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, next.getTimeInMillis(), pi); else am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, next.getTimeInMillis(), pi); } else am.setExact(AlarmManager.RTC_WAKEUP, next.getTimeInMillis(), pi);
                newKeys.add(key);
            } catch (Exception ignored) { }
        }
        p.edit().putStringSet("scheduled_alarm_keys", newKeys).apply();
    }

    private void compactButtons(View view) {
        if (view instanceof Button) {
            android.view.ViewGroup.LayoutParams params = view.getLayoutParams();
            int compactHeight = dp(48);
            if (params != null && params.height > 0 && params.height < compactHeight) {
                params.height = compactHeight;
                view.setLayoutParams(params);
            }
            view.setMinimumHeight(compactHeight);
            return;
        }
        if (view instanceof android.view.ViewGroup) {
            android.view.ViewGroup group = (android.view.ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                compactButtons(group.getChildAt(i));
            }
        }
    }

    private void base(String title, String subtitle) {
        final boolean backNavigation=navigatingBack;
        final boolean screenChanged=!currentScreen.equals(renderedScreen);
        if (screenChanged && firebaseAnalytics != null && !"welcome".equals(currentScreen)) {
            firebaseAnalytics.setCurrentScreen(this, currentScreen, null);
        }
        if (!"flower".equals(currentScreen) && flowerBreatheAnimator!=null) { flowerBreatheAnimator.cancel(); flowerBreatheAnimator=null; }
        if (screenChanged) { if (!renderedScreen.isEmpty() && !navigatingBack) screenHistory.add(renderedScreen); renderedScreen=currentScreen; }
        navigatingBack=false;
        LinearLayout shell = new LinearLayout(this);
        shell.setOrientation(LinearLayout.VERTICAL);
        boolean lightHome = "home".equals(currentScreen) && !isDarkAppearance();
        int screenBg = lightHome ? Color.WHITE : BG;
        android.graphics.drawable.GradientDrawable homeGradient = new android.graphics.drawable.GradientDrawable(
                android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{0xFFFFFFFF, 0xFFFCFAFF, 0xFFF8F6FF});
        if (lightHome) shell.setBackground(homeGradient);
        else shell.setBackgroundColor(screenBg);
        if (getWindow() != null) getWindow().setStatusBarColor(screenBg);
        ScrollView scroll = new ScrollView(this);
        activeScrollView = scroll;
        // Единое поведение прокрутки для всех экранов приложения.
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        scroll.setSmoothScrollingEnabled(true);
        scroll.setVerticalScrollBarEnabled(false);
        scroll.setOverScrollMode(View.OVER_SCROLL_IF_CONTENT_SCROLLS);
        if (Build.VERSION.SDK_INT >= 29) scroll.setEdgeEffectColor(PINK);
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setClipChildren(false);
        root.setClipToPadding(false);
        root.setPadding(dp(15), dp(12), dp(15), currentScreen.equals("home") ? dp(132) : dp(112));
        if (lightHome) root.setBackground(new android.graphics.drawable.GradientDrawable(
                android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{0xFFFFFFFF, 0xFFFCFAFF, 0xFFF8F6FF}));
        else root.setBackgroundColor(screenBg); // Keep the home feature grid clear of the floating navigation.
        installThemeFontListener(root);
        String customBg=prefs.getString("custom_background_uri","");
        if(!customBg.isEmpty()){try{if(!customBg.equals(cachedBackgroundUri)||cachedBackgroundBitmap==null){java.io.InputStream in=getContentResolver().openInputStream(android.net.Uri.parse(customBg));if(in!=null){android.graphics.Bitmap decoded=android.graphics.BitmapFactory.decodeStream(in);in.close();cachedBackgroundBitmap=decoded;cachedBackgroundUri=customBg;}}if(cachedBackgroundBitmap!=null){Drawable photo=new android.graphics.drawable.BitmapDrawable(getResources(),cachedBackgroundBitmap);photo.setAlpha(42);root.setBackground(photo);}}catch(Exception ignored){}}
        // Keep a consistent reading width on tablets while using the full
        // available width on phones. All dimensions remain density-independent.
        android.widget.FrameLayout contentFrame = new android.widget.FrameLayout(this);
        int screenWidthDp = getResources().getConfiguration().screenWidthDp;
        int contentWidthDp = Math.min(screenWidthDp, 600);
        android.widget.FrameLayout.LayoutParams contentParams =
                new android.widget.FrameLayout.LayoutParams(
                        dp(contentWidthDp), android.view.ViewGroup.LayoutParams.WRAP_CONTENT,
                        Gravity.TOP | Gravity.CENTER_HORIZONTAL);
        contentFrame.addView(root, contentParams);
        scroll.addView(contentFrame, new android.widget.ScrollView.LayoutParams(-1, -2));
        android.widget.FrameLayout swipeHost=new android.widget.FrameLayout(this);
        swipeHost.setClipChildren(false);
        swipeHost.setClipToPadding(false);
        swipeHost.addView(scroll,new android.widget.FrameLayout.LayoutParams(-1,-1));
        LinearLayout swipePreview=new LinearLayout(this);
        swipePreview.setOrientation(LinearLayout.VERTICAL);
        swipePreview.setGravity(Gravity.CENTER);
        swipePreview.setPadding(dp(24),dp(24),dp(24),dp(24));
        swipePreview.setBackground(homePanel(isDarkAppearance()?0xFFB9A5E8:PINK,24,isDarkAppearance()?0.13f:0.07f));
        swipePreview.setAlpha(0f);
        swipePreview.setVisibility(View.GONE);
        TextView previewMark=text("✦",30,PINK,true);previewMark.setGravity(Gravity.CENTER);
        swipePreview.addView(previewMark,lp(-1,48,0,0,0,10));
        TextView previewTitle=text("",22,DARK,true);previewTitle.setGravity(Gravity.CENTER);previewTitle.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        swipePreview.addView(previewTitle,lp(-1,-2,0,0,0,6));
        TextView previewHint=text("Перейти к разделу",12,MUTED,false);previewHint.setGravity(Gravity.CENTER);
        swipePreview.addView(previewHint,lp(-1,-2,0,0,0,0));
        swipeHost.addView(swipePreview,new android.widget.FrameLayout.LayoutParams(-1,-1));
        shell.addView(swipeHost,new LinearLayout.LayoutParams(-1,0,1f));
        final float[] gesture={0f,0f,0f,0f};
        final int[] gestureDirection={0};
        final boolean[] horizontalGesture={false};
        final boolean[] settling={false};
        final long[] gestureTime={0L};
        final android.view.VelocityTracker[] swipeVelocity={null};
        final String[] mainKeys={"home","math","progress","exam","diary","timer"};
        final String[] mainTitles={"Главная","Уроки","Прогресс","Экзамен","Дневник","Таймер"};
        final String[] mainScreens={"home","chapters","progress","exam","diary","pomodoro"};
        scroll.setOnTouchListener((view,event)->{
            int action=event.getActionMasked();
            if(action==android.view.MotionEvent.ACTION_DOWN){
                scroll.animate().cancel();swipePreview.animate().cancel();settling[0]=false;
                if(swipeVelocity[0]!=null){swipeVelocity[0].recycle();swipeVelocity[0]=null;}
                swipeVelocity[0]=android.view.VelocityTracker.obtain();
                swipeVelocity[0].addMovement(event);
                gesture[0]=event.getX();gesture[1]=event.getY();gesture[2]=0f;gesture[3]=0f;
                gestureTime[0]=event.getEventTime();
                horizontalGesture[0]=false;gestureDirection[0]=0;
                return false;
            }
            if(action==android.view.MotionEvent.ACTION_MOVE){
                if(swipeVelocity[0]!=null)swipeVelocity[0].addMovement(event);
                float dx=event.getX()-gesture[0],dy=event.getY()-gesture[1];
                if(!horizontalGesture[0]&&Math.abs(dx)>dp(16)&&Math.abs(dx)>Math.abs(dy)*1.30f){
                    if(currentScreen.startsWith("settings")||"welcome".equals(currentScreen))return false;
                    horizontalGesture[0]=true;
                    String active=currentScreen.equals("home")?"home":
                        (currentScreen.equals("chapters")||currentScreen.equals("math_chapters")||currentScreen.equals("topics")||currentScreen.equals("topic"))?"math":
                        (currentScreen.equals("progress")||currentScreen.equals("flower")||currentScreen.equals("achievements")||currentScreen.equals("stats"))?"progress":
                        currentScreen.equals("exam")?"exam":(currentScreen.equals("diary")||currentScreen.equals("letters"))?"diary":
                        currentScreen.equals("pomodoro")?"timer":"";
                    int idx=-1;for(int n=0;n<mainKeys.length;n++)if(mainKeys[n].equals(active)){idx=n;break;}
                    int dir=dx<0?1:-1;int next=idx+dir;
                    gestureDirection[0]=(idx>=0&&next>=0&&next<mainKeys.length)?dir:0;
                    if(gestureDirection[0]!=0){
                        previewTitle.setText(mainTitles[next]);
                        swipePreview.setVisibility(View.VISIBLE);
                        swipePreview.setAlpha(1f);
                        swipePreview.setTranslationX(dir*swipeHost.getWidth());
                    }
                }
                if(horizontalGesture[0]){
                    float width=Math.max(1,swipeHost.getWidth());
                    if(gestureDirection[0]==0){
                        scroll.setTranslationX(dx*0.16f);
                        swipePreview.setAlpha(0f);
                    }else{
                        float clamped=Math.max(-width*0.82f,Math.min(width*0.82f,dx));
                        scroll.setTranslationX(clamped);
                        swipePreview.setTranslationX((dx<0?width:-width)+clamped);
                        swipePreview.setAlpha(0f);
                    }
                    gesture[2]=dx;gesture[3]=event.getX();
                    return true;
                }
                return false;
            }
            if(action==android.view.MotionEvent.ACTION_UP||action==android.view.MotionEvent.ACTION_CANCEL){
                if(!horizontalGesture[0])return false;
                if(swipeVelocity[0]!=null){
                    swipeVelocity[0].addMovement(event);
                    swipeVelocity[0].computeCurrentVelocity(1000);
                }
                float dx=action==android.view.MotionEvent.ACTION_CANCEL?0f:event.getX()-gesture[0];
                float velocity=swipeVelocity[0]==null?0f:swipeVelocity[0].getXVelocity();
                if(swipeVelocity[0]!=null){swipeVelocity[0].recycle();swipeVelocity[0]=null;}
                float width=Math.max(1,swipeHost.getWidth());
                boolean fastEnough=Math.abs(velocity)>=dp(650)&&Math.signum(velocity)==Math.signum(dx)&&Math.abs(dx)>=dp(36);
                boolean commit=action!=android.view.MotionEvent.ACTION_CANCEL&&gestureDirection[0]!=0&&
                        (Math.abs(dx)>=width*0.24f||fastEnough);
                settling[0]=true;
                scroll.animate().cancel();
                swipePreview.animate().cancel();
                horizontalGesture[0]=false;
                if(commit){
                    int dir=gestureDirection[0];
                    // Rebuild the destination screen immediately after release;
                    // avoid a full-screen settle animation that delays UI rendering.
                    scroll.setTranslationX(0f);
                    swipePreview.setVisibility(View.GONE);
                    swipePreview.setAlpha(0f);
                    navigateMainSectionBySwipe(dir);
                }else{
                    scroll.animate().translationX(0f).setDuration(115)
                        .setInterpolator(new android.view.animation.DecelerateInterpolator()).withEndAction(()->{
                            if(settling[0]){swipePreview.setVisibility(View.GONE);swipePreview.setAlpha(0f);}
                        }).start();
                }
                return true;
            }
            return horizontalGesture[0];
        });
        // Навигация размещается поверх содержимого в прозрачном overlay-контейнере.
        if (!currentScreen.equals("welcome")) {
            android.widget.FrameLayout overlay=new android.widget.FrameLayout(this);
            overlay.addView(shell,new android.widget.FrameLayout.LayoutParams(-1,-1));
            View navigation=bottomNavigation();
            android.widget.FrameLayout.LayoutParams navParams=new android.widget.FrameLayout.LayoutParams(-1,dp(62),Gravity.BOTTOM|Gravity.CENTER_HORIZONTAL);
            navParams.leftMargin=dp(24);navParams.rightMargin=dp(24);navParams.bottomMargin=dp(10);
            overlay.addView(navigation,navParams);
            if(Build.VERSION.SDK_INT>=21){
                overlay.setOnApplyWindowInsetsListener((view,insets)->{
                    int safeBottom=0;
                    if(Build.VERSION.SDK_INT>=30){android.graphics.Insets bars=insets.getInsets(android.view.WindowInsets.Type.navigationBars()|android.view.WindowInsets.Type.displayCutout());safeBottom=bars.bottom;}
                    else safeBottom=insets.getSystemWindowInsetBottom();
                    android.widget.FrameLayout.LayoutParams safeParams=(android.widget.FrameLayout.LayoutParams)navigation.getLayoutParams();
                    safeParams.bottomMargin=dp(10)+safeBottom;navigation.setLayoutParams(safeParams);
                    return insets;
                });
            }
            navigation.setTranslationY(0f);navigation.setAlpha(1f);
            setContentView(overlay);
        } else {
            setContentView(shell);
        }
        // Появление экрана выполняется одной каскадной анимацией ниже,
        // без второго параллельного эффекта на всём контейнере.
        if(currentScreen.startsWith("settings_") || "settings".equals(currentScreen)) {
            final int restoreY=pendingSettingsScrollY;
            scroll.post(()->scroll.scrollTo(0,restoreY));
            pendingSettingsScrollY=0;
        }
        // Унифицируем высоту обычных кнопок во всех разделах приложения.
        // Не затрагиваем поля ввода, нижнюю навигацию и специальные элементы.
        compactButtons(shell);
        if (Build.VERSION.SDK_INT >= 21) {
            shell.setOnApplyWindowInsetsListener((view, insets) -> {
                int top,bottom;
                if (Build.VERSION.SDK_INT >= 30) { android.graphics.Insets bars=insets.getInsets(android.view.WindowInsets.Type.systemBars()); top=bars.top; bottom=bars.bottom; }
                else { top=insets.getSystemWindowInsetTop(); bottom=insets.getSystemWindowInsetBottom(); }
                view.setPadding(0,top,0,bottom);
                return insets;
            });
            shell.requestApplyInsets();
        }
        boolean swipeNavigation=screenSwipeDirection!=0;
        scroll.setAlpha(1f); scroll.setTranslationY(0f);
        boolean quizQuestionScreen="math_quiz".equals(currentScreen)||"english_quiz_game".equals(currentScreen);
        if(quizQuestionScreen&&!prefs.getBoolean("reduce_motion",false)){
            scroll.setAlpha(0f);scroll.setTranslationY(0f);scroll.setLayerType(View.LAYER_TYPE_HARDWARE,null);
            scroll.animate().alpha(1f).setStartDelay(0).setDuration(105).setInterpolator(new android.view.animation.DecelerateInterpolator()).start();
        } else if (!swipeNavigation && !prefs.getBoolean("reduce_motion", false)) {
            scroll.setAlpha(0f); scroll.setTranslationY(dp(backNavigation?-8:8));
            scroll.setLayerType(View.LAYER_TYPE_HARDWARE, null);
            scroll.animate().alpha(1f).translationY(0f).setStartDelay(12).setDuration(180)
                .setInterpolator(new android.view.animation.DecelerateInterpolator()).start();
            View nav=shell.getChildCount()>1?shell.getChildAt(1):null;
            if(nav!=null){nav.setAlpha(0f);nav.animate().alpha(1f).setStartDelay(20).setDuration(160)
                .setInterpolator(new android.view.animation.DecelerateInterpolator()).start();}
        } else {
            scroll.setLayerType(View.LAYER_TYPE_NONE, null);
            scroll.setAlpha(1f); scroll.setTranslationY(0f);
        }
        if (currentScreen.equals("home")) {
        LinearLayout brandRow = new LinearLayout(this);
        brandRow.setGravity(Gravity.CENTER_VERTICAL);
        brandRow.setPadding(dp(12), dp(7), dp(8), dp(7));
        brandRow.setBackground(shape(Color.WHITE, 30, 0));
        TextView flower = text("✿", 16, PINK, true);
        brandRow.addView(flower, lp(24, 24, 0, 0, 7, 0));
        TextView brand = text("STUDY WITH LOVE", 9, PINK, true);
        brand.setLetterSpacing(0.10f);
        brandRow.addView(brand, new LinearLayout.LayoutParams(0, dp(24), 1f));
        if (currentScreen.equals("home")) {
            if (todayKey().equals(prefs.getString("daily_mood_date", ""))) {
                String moodValue = prefs.getString("daily_mood", "");
                String[] moodFaces = {"😴", "😌", "🙂", "😊", "⚡"};
                try {
                    int moodIndex = Integer.parseInt(moodValue);
                    if (moodIndex >= 0 && moodIndex < moodFaces.length) {
                        TextView moodBadge = text(moodFaces[moodIndex], 19, DARK, false);
                        moodBadge.setGravity(Gravity.CENTER);
                        moodBadge.setContentDescription("Настроение сегодня");
                        brandRow.addView(moodBadge, lp(38, 42, 2, 0, 4, 0));
                    }
                } catch (Exception ignored) {}
            }
            TextView settings = text("⚙", 19, PINK, false); settings.setGravity(Gravity.CENTER);
            settings.setBackgroundColor(android.graphics.Color.TRANSPARENT);
            settings.setContentDescription("Открыть настройки");
            settings.setMinimumWidth(dp(48));settings.setMinimumHeight(dp(48));
            brandRow.addView(settings, lp(48, 48, 5, 0, 0, 0));
            settings.setOnClickListener(v -> {settings.animate().rotationBy(90f).scaleX(1.18f).scaleY(1.18f).setDuration(170).withEndAction(()->{settings.animate().rotationBy(90f).scaleX(1f).scaleY(1f).setDuration(180).start();showSettings();}).start();});
        }
        root.addView(brandRow, lp(-1, 48, 0, 0, 0, 16));
        }
        if (!title.isEmpty()) {
            if (!"home".equals(currentScreen) && !"welcome".equals(currentScreen)) {
                LinearLayout titleRow=new LinearLayout(this);
                titleRow.setGravity(Gravity.CENTER_VERTICAL);
                TextView back=text("‹",25,PINK,true);
                back.setGravity(Gravity.CENTER);
                back.setContentDescription("Назад");
                back.setBackground(new android.graphics.drawable.InsetDrawable(shape(themeSurfaceColor(PALE),11,0),dp(8)));
                back.setOnClickListener(v->handleBackNavigation());
                back.setMinimumWidth(dp(48));back.setMinimumHeight(dp(48));
                titleRow.addView(back,lp(48,48,0,0,10,0));
                TextView h = text(title, 22, DARK, true);
                h.setLetterSpacing(-0.02f);
                titleRow.addView(h,new LinearLayout.LayoutParams(0,dp(48),1f));
                if("math_quiz".equals(currentScreen)||"english_quiz".equals(currentScreen)){
                    TextView awards=text("🏅",21,PINK,true);awards.setGravity(Gravity.CENTER);
                    awards.setBackground(shape(themeSurfaceColor(PALE),13,0));awards.setContentDescription("Достижения");awards.setMinimumWidth(dp(48));awards.setMinimumHeight(dp(48));
                    awards.setOnClickListener(v->{if("math_quiz".equals(currentScreen))showMathQuizAchievements();else showEnglishQuizAchievements();});
                    titleRow.addView(awards,lp(48,48,0,0,0,0));
                }
                root.addView(titleRow,lp(-1,48,0,0,0,10));
            } else {
                TextView h = text(title, 23, DARK, true);
                h.setLetterSpacing(-0.02f);
                root.addView(h, lp(-1, -2, 0, 0, 0, 6));
            }
        }
        if (!subtitle.isEmpty()) {
            TextView sub = text(subtitle, "home".equals(currentScreen) ? 12 : 13, MUTED, false);
            sub.setLineSpacing("home".equals(currentScreen) ? 0 : dp(2), 1f);
            if ("home".equals(currentScreen)) sub.setMaxLines(2);
            root.addView(sub, lp(-1, -2, 0, 0, 0, 16));
        }
        if (screenChanged) {
            final LinearLayout screenRoot = root;
            screenRoot.post(() -> animateScreenEntrance(screenRoot));
        }
    }

    // Единый мягкий переход для всех разделов приложения.
    private void animateScreenEntrance(LinearLayout screenRoot) {
        if (screenRoot == null || screenRoot != root || prefs == null
                || prefs.getBoolean("reduce_motion", false)) return;
        android.view.animation.Interpolator easing =
                new android.view.animation.DecelerateInterpolator(1.6f);
        int direction=screenSwipeDirection;screenSwipeDirection=0;
        if(direction!=0){
            for(int i=0;i<screenRoot.getChildCount();i++){
                View child=screenRoot.getChildAt(i);
                if(child!=null){child.animate().cancel();child.setAlpha(1f);child.setTranslationX(0f);child.setTranslationY(0f);}
            }
            return;
        }
        int count = screenRoot.getChildCount();
        for (int i = 0; i < count; i++) {
            View child = screenRoot.getChildAt(i);
            if (child == null) continue;
            child.animate().cancel();
            child.setAlpha(0f);
            child.setTranslationY(dp(9));
            child.setTranslationX(0f);
            child.animate().alpha(1f).translationY(0f).translationX(0f)
                    .setStartDelay(Math.min(i * 12L, 72L))
                    .setDuration(190L)
                    .setInterpolator(easing)
                    .start();
        }
    }

    private void navigateMainSectionBySwipe(int direction){
        if(currentScreen.startsWith("settings")||"welcome".equals(currentScreen))return;
        String active=currentScreen.equals("home")?"home":
                (currentScreen.equals("chapters")||currentScreen.equals("math_chapters")||currentScreen.equals("topics")||currentScreen.equals("topic"))?"math":
                (currentScreen.equals("progress")||currentScreen.equals("flower")||currentScreen.equals("achievements")||currentScreen.equals("stats"))?"progress":
                currentScreen.equals("exam")?"exam":(currentScreen.equals("diary")||currentScreen.equals("letters"))?"diary":
                currentScreen.equals("pomodoro")?"timer":"";
        String[] keys={"home","math","progress","exam","diary","timer"};
        int index=-1;for(int i=0;i<keys.length;i++)if(keys[i].equals(active)){index=i;break;}
        if(index<0)return;
        int next=index+direction;if(next<0||next>=keys.length)return;
        screenSwipeDirection=direction;
        switch(keys[next]){
            case "home":showHome();break;
            case "math":showChapters();break;
            case "progress":showProgress();break;
            case "exam":showExam();break;
            case "diary":showDiary();break;
            case "timer":showPomodoro();break;
        }
    }

    private View bottomNavigation() {
        LinearLayout bar=new LinearLayout(this);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER);
        bar.setPadding(dp(5),dp(4),dp(5),dp(4));
        GradientDrawable navBg=new GradientDrawable();
        navBg.setColor(isDarkAppearance()?0xF5211E29:0xF5FFFFFF);
        navBg.setCornerRadius(dp(30));
        navBg.setStroke(dp(1),isDarkAppearance()?0x55393442:0x55ECEAF2);
        bar.setBackground(navBg);
        bar.setElevation(dp(10));
        bar.setClipToOutline(true);
        String[] labels={"Главная","Уроки","Прогресс","Экзамен","Дневник","Таймер"};
        String active=currentScreen.equals("home")?"home":(currentScreen.equals("chapters")||currentScreen.equals("math_chapters")||currentScreen.equals("topics")||currentScreen.equals("topic"))?"math":currentScreen.equals("progress")||currentScreen.equals("flower")||currentScreen.equals("achievements")||currentScreen.equals("stats")?"progress":currentScreen.equals("exam")?"exam":currentScreen.equals("diary")||currentScreen.equals("letters")?"diary":currentScreen.equals("pomodoro")?"timer":"";
        String[] keys={"home","math","progress","exam","diary","timer"};
        for(int i=0;i<keys.length;i++){
            final String key=keys[i];
            boolean selected=key.equals(active);
            android.widget.FrameLayout item=new android.widget.FrameLayout(this);
            item.setBackground(selected
                ?shape(adjustColor(PINK,0.88f),24,0)
                :shape(0x00FFFFFF,24,0));

            // Нижняя панель без подписей: крупные иконки расположены строго по центру вкладок.
            android.widget.FrameLayout iconSlot=new android.widget.FrameLayout(this);
            iconSlot.setBackgroundColor(android.graphics.Color.TRANSPARENT);
            NavigationIconView icon=new NavigationIconView(this,i,selected?0xFFFFFFFF:MUTED);
            icon.setContentDescription(translate(labels[i]));
            android.widget.FrameLayout.LayoutParams iconParams=
                new android.widget.FrameLayout.LayoutParams(dp(25),dp(25),Gravity.CENTER);
            iconSlot.setTranslationY(0f);
            iconSlot.addView(icon,iconParams);
            item.addView(iconSlot,new android.widget.FrameLayout.LayoutParams(-1,-1));
            item.setContentDescription(labels[i]);
            item.setFocusable(true);
            item.setMinimumHeight(dp(52));
            if(selected && !prefs.getBoolean("reduce_motion",false)){
                item.setScaleX(0.94f);item.setScaleY(0.94f);item.setAlpha(0.82f);
                item.post(()->item.animate().scaleX(1f).scaleY(1f).alpha(1f)
                    .setDuration(220).setInterpolator(new android.view.animation.OvershootInterpolator(1.15f)).start());
            }

            LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-1,1f);
            p.setMargins(dp(1),0,dp(1),0);
            bar.addView(item,p);
            item.setOnClickListener(v->{
                Runnable navigate=()->{
                    if(key.equals("home"))showHome();else if(key.equals("math"))showChapters();else if(key.equals("progress"))showProgress();else if(key.equals("exam"))showExam();else if(key.equals("diary"))showDiary();else if(key.equals("timer"))showPomodoro();
                };
                if(prefs.getBoolean("reduce_motion",false)){navigate.run();return;}
                v.performHapticFeedback(android.view.HapticFeedbackConstants.VIRTUAL_KEY);
                icon.animate().cancel();
                icon.setScaleX(1f);icon.setScaleY(1f);icon.setRotation(0f);icon.setTranslationY(0f);
                // Переход выполняется сразу; короткая анимация не блокирует навигацию.
                navigate.run();
                icon.animate().scaleX(1.14f).scaleY(1.14f).translationY(-dp(2)).rotation(-3f)
                    .setDuration(65).setInterpolator(new android.view.animation.DecelerateInterpolator())
                    .withEndAction(()->icon.animate().scaleX(1f).scaleY(1f).translationY(0f).rotation(0f)
                        .setDuration(85).setInterpolator(new android.view.animation.DecelerateInterpolator()).start()).start();
            });
        }
        return bar;
    }

    @android.annotation.SuppressLint("WrongConstant")
    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data){super.onActivityResult(requestCode,resultCode,data);if(requestCode==PICK_TOPIC_CAMERA&&resultCode==RESULT_OK&&data!=null&&data.getExtras()!=null){try{android.graphics.Bitmap photo=(android.graphics.Bitmap)data.getExtras().get("data");if(photo!=null){String suffix=topicStorageSuffix(selectedChapter,selectedTopic);java.io.File file=new java.io.File(getFilesDir(),"topic_photo_"+Math.abs(suffix.hashCode())+".jpg");java.io.FileOutputStream out=new java.io.FileOutputStream(file);photo.compress(android.graphics.Bitmap.CompressFormat.JPEG,90,out);out.close();prefs.edit().putString("topic_photo_file_"+suffix,file.getAbsolutePath()).remove("topic_photo_"+suffix).apply();showTopic(selectedTopic);}}catch(Exception e){showAppWarning("Не удалось сохранить фото");}return;}if(resultCode!=RESULT_OK||data==null||data.getData()==null)return;android.net.Uri uri=data.getData();if(requestCode==WEEKLY_BACKUP_FOLDER){try{getContentResolver().takePersistableUriPermission(uri,data.getFlags()&(Intent.FLAG_GRANT_READ_URI_PERMISSION|Intent.FLAG_GRANT_WRITE_URI_PERMISSION));prefs.edit().putString("weekly_backup_tree_uri",uri.toString()).apply();WeeklyBackupReceiver.schedule(this);showSettings();showAppMessage("Папка резервных копий сохранена ♡");}catch(Exception e){showAppWarning("Не удалось сохранить доступ к папке");}return;}if(requestCode==PICK_BACKGROUND){try{getContentResolver().takePersistableUriPermission(uri,Intent.FLAG_GRANT_READ_URI_PERMISSION);}catch(Exception ignored){}prefs.edit().putString("custom_background_uri",uri.toString()).apply();showSettings();showAppMessage("Фото установлено как фон ♡");}else if(requestCode==PICK_TOPIC_PHOTO){try{getContentResolver().takePersistableUriPermission(uri,Intent.FLAG_GRANT_READ_URI_PERMISSION);}catch(Exception ignored){}prefs.edit().putString("topic_photo_"+topicStorageSuffix(selectedChapter,selectedTopic),uri.toString()).apply();showTopic(selectedTopic);}else if(requestCode==WEEKLY_IMAGE_EXPORT){try{java.io.OutputStream out=getContentResolver().openOutputStream(uri,"wt");if(out==null||pendingWeeklyBitmap==null)throw new Exception();pendingWeeklyBitmap.compress(android.graphics.Bitmap.CompressFormat.PNG,100,out);out.close();pendingWeeklyBitmap.recycle();pendingWeeklyBitmap=null;showAppMessage("Итоги недели сохранены ♡");}catch(Exception e){showAppWarning("Не удалось сохранить изображение");}}else if(requestCode==PDF_REPORT_EXPORT){try{writeProgressPdf(uri);showAppMessage("PDF-отчёт сохранён ♡");}catch(Exception e){showAppWarning("Не удалось создать PDF-отчёт");}}else if(requestCode==DIARY_EXPORT){try{java.io.OutputStream out=getContentResolver().openOutputStream(uri,"wt");if(out==null)throw new Exception();out.write(createDiaryExportText().getBytes("UTF-8"));out.close();showAppMessage("Дневник экспортирован в TXT ♡");}catch(Exception e){showAppWarning("Не удалось экспортировать дневник");}}else if(requestCode==DIARY_PDF_EXPORT){try{writeDiaryPdf(uri);showAppMessage("Дневник экспортирован в PDF ♡");}catch(Exception e){showAppWarning("Не удалось создать PDF дневника");}}else if(requestCode==BACKUP_EXPORT){try{java.io.OutputStream out=getContentResolver().openOutputStream(uri,"wt");if(out==null)throw new Exception();out.write(createBackupJson().getBytes("UTF-8"));out.close();showAppMessage("Резервная копия сохранена ♡");}catch(Exception e){showAppWarning("Не удалось сохранить копию");}}else if(requestCode==STATS_CSV_EXPORT){try{java.io.OutputStream out=getContentResolver().openOutputStream(uri,"wt");if(out==null)throw new Exception();out.write(createStatsCsv().getBytes("UTF-8"));out.close();showAppMessage("Статистика экспортирована в CSV ♡");}catch(Exception e){showAppWarning("Не удалось экспортировать статистику");}}else if(requestCode==BACKUP_IMPORT){try{java.io.InputStream in=getContentResolver().openInputStream(uri);java.io.ByteArrayOutputStream bytes=new java.io.ByteArrayOutputStream();byte[] buffer=new byte[4096];int n;while((n=in.read(buffer))>0)bytes.write(buffer,0,n);in.close();restoreBackupJson(new String(bytes.toByteArray(),"UTF-8"));showAppMessage("Данные восстановлены ♡");loadChapters();showHome();}catch(Exception e){showAppMessage("Файл копии не удалось прочитать");}}}

    private LinearLayout settingsGroup(String title) {
        LinearLayout group=new LinearLayout(this);
        group.setOrientation(LinearLayout.VERTICAL);
        // Минималистичные настройки: заголовки без разделительных линий и рамок.
        group.setPadding(0,dp(10),0,dp(8));group.setBackgroundColor(android.graphics.Color.TRANSPARENT);
        TextView heading=text(title,18,PINK,true);
        heading.setLetterSpacing(0.035f);
        group.addView(heading,lp(-1,-2,0,0,0,10));
        return group;
    }

    private String pinHash(String pin,String salt){try{javax.crypto.spec.PBEKeySpec spec=new javax.crypto.spec.PBEKeySpec(pin.toCharArray(),android.util.Base64.decode(salt,android.util.Base64.NO_WRAP),120000,256);byte[] hash=javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(spec).getEncoded();spec.clearPassword();return android.util.Base64.encodeToString(hash,android.util.Base64.NO_WRAP);}catch(Exception e){return "";}}
    private void showPinSetupDialog(){
        LinearLayout body=new LinearLayout(this);body.setOrientation(LinearLayout.VERTICAL);body.setPadding(dp(20),dp(8),dp(20),dp(4));EditText first=new EditText(this);first.setSingleLine(true);first.setInputType(android.text.InputType.TYPE_CLASS_NUMBER|android.text.InputType.TYPE_NUMBER_VARIATION_PASSWORD);first.setHint("Новый PIN · 4–8 цифр");styleFormField(first);body.addView(first,lp(-1,52,0,0,0,8));EditText second=new EditText(this);second.setSingleLine(true);second.setInputType(android.text.InputType.TYPE_CLASS_NUMBER|android.text.InputType.TYPE_NUMBER_VARIATION_PASSWORD);second.setHint("Повтори PIN");styleFormField(second);body.addView(second,lp(-1,52,0,0,0,8));android.app.AlertDialog dialog=new android.app.AlertDialog.Builder(dialogContext()).setTitle("Защита приложения").setView(body).setNegativeButton("Отмена",null).setNeutralButton(prefs.getString("app_pin_hash","").isEmpty()?"":"Отключить PIN",(d,w)->prefs.edit().remove("app_pin_hash").remove("app_pin_salt").apply()).setPositiveButton("Сохранить PIN",null).create();dialog.setOnShowListener(v->{if(prefs.getString("app_pin_hash","").isEmpty())dialog.getButton(-3).setVisibility(View.GONE);dialog.getButton(-1).setOnClickListener(q->{String a=first.getText().toString(),b=second.getText().toString();if(!a.matches("[0-9]{4,8}")){first.setError("Нужно от 4 до 8 цифр");return;}if(!a.equals(b)){second.setError("PIN-коды не совпадают");return;}byte[] bytes=new byte[16];new java.security.SecureRandom().nextBytes(bytes);String salt=android.util.Base64.encodeToString(bytes,android.util.Base64.NO_WRAP);prefs.edit().putString("app_pin_salt",salt).putString("app_pin_hash",pinHash(a,salt)).apply();dialog.dismiss();showAppMessage("PIN-код установлен");});});dialog.show();
    }
    private void showPinLockDialog(){if(pinDialogVisible||prefs==null||prefs.getString("app_pin_hash","").isEmpty())return;pinDialogVisible=true;LinearLayout body=new LinearLayout(this);body.setOrientation(LinearLayout.VERTICAL);body.setPadding(dp(20),dp(8),dp(20),dp(4));EditText pin=new EditText(this);pin.setSingleLine(true);pin.setInputType(android.text.InputType.TYPE_CLASS_NUMBER|android.text.InputType.TYPE_NUMBER_VARIATION_PASSWORD);pin.setHint("Введи PIN-код");styleFormField(pin);body.addView(pin,lp(-1,52,0,0,0,0));android.app.AlertDialog dialog=new android.app.AlertDialog.Builder(dialogContext()).setTitle("Приложение защищено").setMessage("Введи свой PIN, чтобы продолжить.").setView(body).setCancelable(false).setPositiveButton("Разблокировать",null).create();dialog.setOnShowListener(v->dialog.getButton(-1).setOnClickListener(q->{String salt=prefs.getString("app_pin_salt","");if(pinHash(pin.getText().toString(),salt).equals(prefs.getString("app_pin_hash",""))){pinUnlocked=true;pinDialogVisible=false;dialog.dismiss();}else{pin.setError("Неверный PIN");pin.setText("");}}));dialog.setOnCancelListener(d->pinDialogVisible=false);dialog.show();}
    private class SettingsCheckDrawable extends android.graphics.drawable.Drawable {
        private final android.graphics.Paint paint=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
        private final boolean checked;
        private final int accent;
        SettingsCheckDrawable(boolean checked,int accent){this.checked=checked;this.accent=accent;}
        @Override public int getIntrinsicWidth(){return dp(20);}
        @Override public int getIntrinsicHeight(){return dp(20);}
        @Override public void draw(android.graphics.Canvas canvas){
            android.graphics.Rect b=getBounds();float side=Math.min(b.width(),b.height());float cx=b.exactCenterX(),cy=b.exactCenterY(),r=side*0.39f;
            paint.setStyle(android.graphics.Paint.Style.FILL);paint.setColor(checked?accent:0x00FFFFFF);canvas.drawCircle(cx,cy,r,paint);
            paint.setStyle(android.graphics.Paint.Style.STROKE);paint.setStrokeWidth(Math.max(1.8f,side*0.075f));paint.setStrokeCap(android.graphics.Paint.Cap.ROUND);paint.setStrokeJoin(android.graphics.Paint.Join.ROUND);paint.setColor(checked?accent:0xFFBDAEB6);canvas.drawCircle(cx,cy,r,paint);
            if(checked){paint.setStyle(android.graphics.Paint.Style.STROKE);paint.setStrokeWidth(Math.max(2f,side*0.085f));paint.setColor(android.graphics.Color.WHITE);android.graphics.Path p=new android.graphics.Path();p.moveTo(cx-side*0.19f,cy);p.lineTo(cx-side*0.045f,cy+side*0.14f);p.lineTo(cx+side*0.22f,cy-side*0.17f);canvas.drawPath(p,paint);}
        }
        @Override public void setAlpha(int alpha){paint.setAlpha(alpha);invalidateSelf();}
        @Override public void setColorFilter(android.graphics.ColorFilter filter){paint.setColorFilter(filter);invalidateSelf();}
        @Override public int getOpacity(){return android.graphics.PixelFormat.TRANSLUCENT;}
    }

    private void styleRoundCheckBox(CheckBox box) {
        if(box==null)return;
        android.graphics.drawable.StateListDrawable states=new android.graphics.drawable.StateListDrawable();
        states.addState(new int[]{android.R.attr.state_checked},new SettingsCheckDrawable(true,PINK));
        states.addState(new int[]{},new SettingsCheckDrawable(false,PINK));
        if(Build.VERSION.SDK_INT>=21)box.setButtonTintList(null);
        box.setButtonDrawable(states);
        box.setTag("round_checkbox");
        box.setCompoundDrawablePadding(dp(8));
        box.setMinHeight(dp(40));
        box.setGravity(Gravity.CENTER_VERTICAL);
        box.setIncludeFontPadding(false);
        box.setPadding(0,dp(2),dp(4),dp(2));
        box.setButtonDrawable(states);
        box.setOnTouchListener((v,event)->{if(event.getAction()==android.view.MotionEvent.ACTION_DOWN){v.animate().cancel();v.animate().scaleX(0.985f).scaleY(0.985f).setDuration(75).start();}else if(event.getAction()==android.view.MotionEvent.ACTION_UP||event.getAction()==android.view.MotionEvent.ACTION_CANCEL){v.animate().cancel();v.animate().scaleX(1f).scaleY(1f).setDuration(180).setInterpolator(new android.view.animation.OvershootInterpolator(1.15f)).start();}return false;});
        if(Build.VERSION.SDK_INT>=21){
            android.graphics.drawable.GradientDrawable rippleMask=new android.graphics.drawable.GradientDrawable();
            rippleMask.setColor(0xFFFFFFFF);rippleMask.setCornerRadius(dp(14));
            box.setBackground(new android.graphics.drawable.RippleDrawable(android.content.res.ColorStateList.valueOf(0x18C97891),null,rippleMask));
        }
    }

    private void addSettingsToggle(LinearLayout host,String label,String key,boolean defaultValue,Runnable afterChange){
        LinearLayout row=new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(2),dp(3),dp(2),dp(3));
        TextView title=text(translate(label),14,DARK,false);
        title.setGravity(Gravity.CENTER_VERTICAL);
        title.setMinHeight(dp(42));
        row.addView(title,new LinearLayout.LayoutParams(0,-2,1f));
        android.widget.Switch toggle=new android.widget.Switch(this);
        toggle.setShowText(false);
        toggle.setChecked(prefs.getBoolean(key,defaultValue));
        if(Build.VERSION.SDK_INT>=21){
            int inactiveThumb=blendColors(DARK,BG,0.24f);
            int inactiveTrack=blendColors(DARK,BG,0.70f);
            int activeTrack=blendColors(PINK,BG,0.48f);
            toggle.setThumbTintList(new android.content.res.ColorStateList(
                new int[][]{new int[]{android.R.attr.state_checked},new int[]{}},
                new int[]{PINK,inactiveThumb}));
            toggle.setTrackTintList(new android.content.res.ColorStateList(
                new int[][]{new int[]{android.R.attr.state_checked},new int[]{}},
                new int[]{(activeTrack&0x00FFFFFF)|0x99000000,(inactiveTrack&0x00FFFFFF)|0x55000000}));
        }
        if(Build.VERSION.SDK_INT>=21){
            android.util.TypedValue ripple=new android.util.TypedValue();
            if(getTheme().resolveAttribute(android.R.attr.selectableItemBackground,ripple,true))
                row.setBackgroundResource(ripple.resourceId);
        }
        row.setClickable(true);
        row.setFocusable(true);
        row.addView(toggle,lp(58,42,8,0,0,0));
        host.addView(row,lp(-1,50,0,0,0,0));
        toggle.setOnCheckedChangeListener((button,checked)->{
            prefs.edit().putBoolean(key,checked).apply();
            if(afterChange!=null)afterChange.run();
        });
        row.setOnClickListener(v->toggle.setChecked(!toggle.isChecked()));
        title.setOnClickListener(v->toggle.setChecked(!toggle.isChecked()));
    }

    private void showSettings() {
        try {
            showSettingsInternal();
        } catch (RuntimeException error) {
            android.util.Log.e("StudyWithLove", "Failed to open settings", error);
            try {
                new android.app.AlertDialog.Builder(dialogContext())
                    .setTitle("Не удалось открыть настройки")
                    .setMessage("Произошла внутренняя ошибка. Попробуй открыть настройки ещё раз.")
                    .setPositiveButton("Понятно", null)
                    .show();
            } catch (RuntimeException dialogError) {
                android.widget.Toast.makeText(this, "Не удалось открыть настройки. Попробуй ещё раз.", android.widget.Toast.LENGTH_LONG).show();
            }
        }
    }

    private void showSettingsInternal() {
        if ((currentScreen.startsWith("settings_") || "settings".equals(currentScreen)) && activeScrollView != null) pendingSettingsScrollY=activeScrollView.getScrollY();
        if (!currentScreen.startsWith("settings_")) currentScreen="settings";
        String activeSection = currentScreen.startsWith("settings_") ? currentScreen.substring("settings_".length()) : "menu";
        boolean sectionPage = !"menu".equals(activeSection);
        String sectionTitle = "appearance".equals(activeSection) ? "Оформление и темы" : "study".equals(activeSection) ? "Обучение и цели" : "notifications_sound".equals(activeSection) ? "Напоминания и звуки" : "profile_ai".equals(activeSection) ? "Профиль и помощник" : "data_security".equals(activeSection) ? "Приватность и данные" : "О приложении";
        base(sectionPage ? sectionTitle : "Настройки ⚙", sectionPage ? "" : "");
        LinearLayout sectionMenu = new LinearLayout(this);
        sectionMenu.setOrientation(LinearLayout.VERTICAL);
        String[][] sections = {
            {"appearance","🎨","Оформление и темы"},
            {"study","📚","Обучение и цели"},
            {"notifications_sound","🔔","Напоминания и звуки"},
            {"profile_ai","👤","Профиль и помощник"},
            {"data_security","🛡","Приватность и данные"},
            {"about","ⓘ","О приложении"}
        };
        for (String[] section : sections) {
            Button item = button(section[1] + "   " + section[2] + "   ›", false);
            item.setGravity(Gravity.CENTER_VERTICAL);
            item.setTextColor(DARK);
            item.setTextSize(16);
            item.setTypeface(Typeface.create(selectedFontFamily(), Typeface.BOLD));
            item.setLetterSpacing(0.005f);
            item.setAllCaps(false);
            item.setBackground(shape(themeSurfaceColor(PALE),16,blendColors(PALE,BG,0.22f)));
            item.setElevation(0f);
            item.setPadding(dp(14),0,dp(12),0);
            sectionMenu.addView(item, lp(-1, 52, 0, 0, 0, 6));
            item.setOnClickListener(v -> { currentScreen = "settings_" + section[0]; showSettings(); });
        }
        Button composeSettingsPreview = button("✦  Новый экран настроек · Compose", false);
        composeSettingsPreview.setGravity(Gravity.CENTER_VERTICAL | Gravity.START);
        composeSettingsPreview.setTextColor(DARK);
        composeSettingsPreview.setTextSize(14);
        composeSettingsPreview.setAllCaps(false);
        composeSettingsPreview.setBackground(shape(themeSurfaceColor(PALE), 16, blendColors(PINK, BG, 0.30f)));
        sectionMenu.addView(composeSettingsPreview, lp(-1, 50, 0, 0, 0, 8));
        composeSettingsPreview.setOnClickListener(v -> showComposeSettings());

        if (!sectionPage) root.addView(sectionMenu, lp(-1, -2, 0, 0, 0, 12));

        LinearLayout profile=settingsGroup("ПРОФИЛЬ");
        profile.setTag("profile_ai");
        EditText name=new EditText(this);name.setSingleLine(true);name.setTextSize(16);name.setTextColor(DARK);
        name.setHint(translate("Как к тебе обращаться?"));name.setText(prefs.getString("display_name",""));
        styleFormField(name);
        profile.addView(name,lp(-1,54,0,2,0,10));
        addText(profile,"ФОРМА ОБРАЩЕНИЯ",11,PINK,true);
        String gender=prefs.getString("profile_gender","female");FrameLayout genderRow=settingsSegmentedSelector(new String[]{"Девушка","Парень"},"male".equals(gender)?1:0,new OnAction[]{()->prefs.edit().putString("profile_gender","female").apply(),()->prefs.edit().putString("profile_gender","male").apply()});profile.addView(genderRow,lp(-1,48,0,4,0,8));
        addText(profile,"ОБРАЩЕНИЕ",11,PINK,true);
        String addressStyle=prefs.getString("address_style","you");FrameLayout addressRow=settingsSegmentedSelector(new String[]{"На ты","На вы"},"formal".equals(addressStyle)?1:0,new OnAction[]{()->prefs.edit().putString("address_style","you").apply(),()->prefs.edit().putString("address_style","formal").apply()});profile.addView(addressRow,lp(-1,44,0,4,0,8));addText(profile,"АВАТАР",11,PINK,true);android.widget.GridLayout avatarGrid=new android.widget.GridLayout(this);avatarGrid.setColumnCount(6);String[] profileAvatars={"🌸","🐰","🦋","🐱","🌷","⭐"};String currentAvatar=prefs.getString("onboarding_avatar","🌸");for(String avatarChoice:profileAvatars){TextView av=text(avatarChoice,23,currentAvatar.equals(avatarChoice)?PINK:DARK,true);av.setGravity(Gravity.CENTER);av.setBackground(shape(currentAvatar.equals(avatarChoice)?blendColors(PINK,Color.WHITE,0.78f):themeSurfaceColor(PALE),14,currentAvatar.equals(avatarChoice)?PINK:0));android.widget.GridLayout.LayoutParams avp=new android.widget.GridLayout.LayoutParams();avp.width=0;avp.height=dp(52);avp.columnSpec=android.widget.GridLayout.spec(android.widget.GridLayout.UNDEFINED,1f);avp.setMargins(dp(2),dp(2),dp(2),dp(2));avatarGrid.addView(av,avp);av.setElevation(dp(currentAvatar.equals(avatarChoice)?2:0));av.setOnClickListener(v->{prefs.edit().putString("onboarding_avatar",avatarChoice).apply();showSettings();});}TextView moreAvatar=text("＋",21,PINK,true);moreAvatar.setGravity(Gravity.CENTER);moreAvatar.setBackground(shape(themeSurfaceColor(PALE),14,blendColors(PINK,BG,0.30f)));android.widget.GridLayout.LayoutParams moreAvatarLp=new android.widget.GridLayout.LayoutParams();moreAvatarLp.width=0;moreAvatarLp.height=dp(48);moreAvatarLp.columnSpec=android.widget.GridLayout.spec(android.widget.GridLayout.UNDEFINED,1f);moreAvatarLp.setMargins(dp(2),dp(2),dp(2),dp(2));avatarGrid.addView(moreAvatar,moreAvatarLp);moreAvatar.setOnClickListener(v->{String[] extra={"⭐","📚","🌻","🧸","🍓","💗","🦄","🐼","🐨","🍀","🌙","✨","🎀","🐥","🪻","🌈","🍒","🧁","🪴","💜"};android.widget.GridLayout choices=new android.widget.GridLayout(this);choices.setColumnCount(4);android.app.AlertDialog picker=new android.app.AlertDialog.Builder(dialogContext()).setTitle("Другие аватары").setView(choices).setNegativeButton("Закрыть",null).create();for(String emoji:extra){TextView option=text(emoji,25,DARK,false);option.setGravity(Gravity.CENTER);option.setBackground(shape(themeSurfaceColor(PALE),14,blendColors(PALE,BG,0.20f)));android.widget.GridLayout.LayoutParams ep=new android.widget.GridLayout.LayoutParams();ep.width=dp(54);ep.height=dp(54);ep.setMargins(dp(3),dp(3),dp(3),dp(3));choices.addView(option,ep);option.setOnClickListener(q->{prefs.edit().putString("onboarding_avatar",emoji).apply();picker.dismiss();showSettings();});}android.widget.ScrollView scroll=new android.widget.ScrollView(this);scroll.setPadding(dp(8),dp(4),dp(8),dp(4));scroll.addView(choices);picker.setView(scroll);picker.show();});profile.addView(avatarGrid,lp(-1,60,0,4,0,10));
        addSettingsToggle(profile,"Показывать талисман и эмодзи","mascot_enabled",true,null);
        Button saveName=button("Сохранить имя",true);saveName.setOnClickListener(v->{String value=name.getText().toString().trim();if(value.isEmpty()){name.setError("Введи имя");return;}prefs.edit().putString("display_name",value).apply();showAppMessage("Имя сохранено ♡");});
        profile.addView(saveName,lp(-1,48,0,0,0,0));root.addView(profile,lp(-1,-2,0,0,0,4));
        
        LinearLayout appearance=settingsGroup("ВНЕШНИЙ ВИД");
        appearance.setTag("appearance");
        addText(appearance,"Тема приложения",14,DARK,true);
        
        String[] names={"Розовая","Лавандовая","Сиреневая","Мятная","Тёмная","Белая","Кофейная","Золотая","Люкс","Небесная","Персиковая","Красная","LV"};
        String[] keys={"pink","lavender","lilac","mint","night","white","brown","gold","luxury","sky","peach","red","lv"};
        int paletteColumns = getResources().getConfiguration().screenWidthDp < 380 ? 2 : 3;
        LinearLayout palette=new LinearLayout(this);palette.setOrientation(LinearLayout.VERTICAL);
        String activeTheme=prefs.getString("app_theme","lavender");
        for(int rowIndex=0;rowIndex<keys.length;rowIndex+=paletteColumns){
            LinearLayout paletteRow=new LinearLayout(this);paletteRow.setOrientation(LinearLayout.HORIZONTAL);
            for(int colIndex=0;colIndex<paletteColumns && rowIndex+colIndex<keys.length;colIndex++){
                int i=rowIndex+colIndex;final String key=keys[i];final int color=ThemePalette.swatch(key);final String label=names[i];boolean selected=activeTheme.equals(key);
                LinearLayout option=new LinearLayout(this);option.setGravity(Gravity.CENTER_VERTICAL);option.setPadding(dp(6),dp(4),dp(3),dp(4));
                GradientDrawable optionBg=new GradientDrawable();
                optionBg.setColor(isDarkAppearance()?(selected?blendColors(BG,color,0.18f):blendColors(BG,PALE,0.30f)):(selected?blendColors(color,0xFFFFFFFF,0.84f):blendColors(color,0xFFFFFFFF,0.93f)));
                optionBg.setCornerRadius(dp(12));
                optionBg.setStroke(dp(selected?2:1),selected?color:blendColors(color,0xFFFFFFFF,0.58f));
                option.setBackground(optionBg);
                ThemeSwatchView swatch=new ThemeSwatchView(this,color,selected);
                option.addView(swatch,lp(25,25,0,0,5,0));TextView labelView=text(label,11,DARK,true);labelView.setSingleLine(true);labelView.setEllipsize(android.text.TextUtils.TruncateAt.END);
                option.addView(labelView,new LinearLayout.LayoutParams(0,dp(28),1f));
                LinearLayout.LayoutParams optionLp=new LinearLayout.LayoutParams(0,dp(42),1f);optionLp.setMargins(dp(2),dp(2),dp(2),dp(2));paletteRow.addView(option,optionLp);
                option.setOnClickListener(v->{prefs.edit().putString("app_theme",key).remove("app_accent_color").apply();applySavedTheme();showSettings();});
            }
            if(paletteRow.getChildCount()<paletteColumns)paletteRow.addView(new View(this),new LinearLayout.LayoutParams(0,dp(42),paletteColumns-paletteRow.getChildCount()));
            palette.addView(paletteRow,lp(-1,46,0,0,0,0));
        }
        appearance.addView(palette,lp(-1,-2,0,7,0,5));
        LinearLayout fontGroup=settingsGroup("ШРИФТ ПРИЛОЖЕНИЯ");
        
        String[] fontNames={"Современный","Округлый","С засечками","Моноширинный","Узкий","Средний"};
        String[] fontKeys={"sans","rounded","serif","mono","condensed","medium"};
        String[] fontFamilies={"sans-serif","sans-serif-rounded","serif","monospace","sans-serif-condensed","sans-serif-medium"};
        String activeFont=prefs.getString("app_font","sans");
        android.widget.GridLayout fontGrid=new android.widget.GridLayout(this);fontGrid.setColumnCount(2);
        for(int i=0;i<fontKeys.length;i++){final String key=fontKeys[i],family=fontFamilies[i];boolean selected=activeFont.equals(key);Button choice=button((selected?"✓  ":"")+translate(fontNames[i]),selected);choice.setTextSize(13);choice.setTypeface(Typeface.create(family,Typeface.BOLD));if(selected){GradientDrawable selectedFontBg=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{adjustColor(PINK,0.96f),adjustColor(PINK,0.80f)});selectedFontBg.setCornerRadius(dp(13));selectedFontBg.setStroke(dp(1),adjustColor(PINK,0.82f));choice.setBackground(selectedFontBg);}else choice.setBackground(shape(themeSurfaceColor(PALE),13,blendColors(PALE,BG,0.22f)));android.widget.GridLayout.LayoutParams fp=new android.widget.GridLayout.LayoutParams();fp.width=0;fp.height=dp(48);fp.columnSpec=android.widget.GridLayout.spec(i%2,1f);fp.setMargins(dp(3),dp(3),dp(3),dp(3));fontGrid.addView(choice,fp);choice.setOnClickListener(v->{prefs.edit().putString("app_font",key).apply();showSettings();});}
        fontGroup.addView(fontGrid,lp(-1,-2,0,4,0,0));appearance.addView(fontGroup,lp(-1,-2,0,4,0,6));
        LinearLayout fontSizeGroup=settingsGroup("РАЗМЕР ТЕКСТА");
        fontSizeGroup.setTag("appearance");
        
        float[] textScales={0.9f,1.0f,1.15f,1.3f};
        String[] textScaleNames={"Маленький","Обычный","Крупный","Очень крупный"};
        float activeScale=prefs.getFloat("app_text_scale",1.0f);
        int selectedScale=1;
        for(int i=0;i<textScales.length;i++)if(Math.abs(activeScale-textScales[i])<0.01f)selectedScale=i;
        OnAction[] scaleActions=new OnAction[textScales.length];
        for(int i=0;i<textScales.length;i++){final float scale=textScales[i];scaleActions[i]=()->{prefs.edit().putFloat("app_text_scale",scale).apply();refreshSettingsWithFade();};}
        FrameLayout scaleStrip=settingsSegmentedSelector(textScaleNames,selectedScale,scaleActions);
        fontSizeGroup.addView(scaleStrip,lp(-1,48,0,5,0,0));
        appearance.addView(fontSizeGroup,lp(-1,-2,0,4,0,6));
        addSettingsToggle(appearance,"Меньше анимации","reduce_motion",false,null);
        addSettingsToggle(appearance,"Автоматическая тёмная тема по расписанию","scheduled_dark_enabled",false,()->{applySavedTheme();updateSystemBarIcons();showSettings();});
        LinearLayout darkSchedule=new LinearLayout(this);darkSchedule.setOrientation(LinearLayout.HORIZONTAL);darkSchedule.setGravity(Gravity.CENTER_VERTICAL);darkSchedule.setPadding(dp(2),dp(3),dp(2),dp(3));
        TextView darkClock=text("◷",22,PINK,true);darkClock.setGravity(Gravity.CENTER);darkSchedule.addView(darkClock,lp(34,40,0,0,8,0));
        LinearLayout darkTimes=new LinearLayout(this);darkTimes.setOrientation(LinearLayout.HORIZONTAL);darkTimes.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout darkStartBox=new LinearLayout(this);darkStartBox.setOrientation(LinearLayout.VERTICAL);darkStartBox.setGravity(Gravity.CENTER_VERTICAL);TextView darkStartCaption=text("Начало",10,MUTED,false);darkStartBox.addView(darkStartCaption,lp(-1,-2,0,0,0,1));TextView darkStartValue=text(prefs.getString("scheduled_dark_start","21:00"),15,DARK,true);darkStartBox.addView(darkStartValue,lp(-1,-2,0,0,0,0));
        TextView darkArrow=text("—",14,MUTED,true);darkArrow.setGravity(Gravity.CENTER);
        LinearLayout darkEndBox=new LinearLayout(this);darkEndBox.setOrientation(LinearLayout.VERTICAL);darkEndBox.setGravity(Gravity.CENTER_VERTICAL);TextView darkEndCaption=text("Конец",10,MUTED,false);darkEndBox.addView(darkEndCaption,lp(-1,-2,0,0,0,1));TextView darkEndValue=text(prefs.getString("scheduled_dark_end","07:00"),15,DARK,true);darkEndBox.addView(darkEndValue,lp(-1,-2,0,0,0,0));
        darkTimes.addView(darkStartBox,new LinearLayout.LayoutParams(0,-2,1f));darkTimes.addView(darkArrow,lp(28,40,0,0,0,0));darkTimes.addView(darkEndBox,new LinearLayout.LayoutParams(0,-2,1f));darkSchedule.addView(darkTimes,new LinearLayout.LayoutParams(0,-2,1f));
        darkStartBox.setOnClickListener(v->chooseClockPreference("scheduled_dark_start","Начало тёмной темы","21:00"));darkEndBox.setOnClickListener(v->chooseClockPreference("scheduled_dark_end","Конец тёмной темы","07:00"));darkClock.setOnClickListener(v->chooseClockPreference("scheduled_dark_start","Начало тёмной темы","21:00"));darkSchedule.setOnClickListener(v->chooseClockPreference("scheduled_dark_end","Конец тёмной темы","07:00"));
        if(prefs.getBoolean("scheduled_dark_enabled",false)) appearance.addView(darkSchedule,lp(-1,48,0,0,0,8));
        LinearLayout orderCard=card();orderCard.setPadding(dp(10),dp(5),dp(10),dp(5));Button orderHome=button("↕  Изменить порядок блоков",false);orderHome.setBackgroundColor(android.graphics.Color.TRANSPARENT);orderHome.setOnClickListener(v->showHomeBlockOrderDialog());orderCard.addView(orderHome,lp(-1,44,0,0,0,0));appearance.addView(orderCard,lp(-1,-2,0,4,0,7));
        root.addView(appearance,lp(-1,-2,0,0,0,4));
        LinearLayout appearanceActions=card();
        appearanceActions.setPadding(dp(12),dp(5),dp(12),dp(5));
        Button systemTheme=button("Цвета и тёмная тема — как в системе   ›","system".equals(activeTheme));systemTheme.setCompoundDrawablesRelative(settingsIcon(0),null,null,null);systemTheme.setCompoundDrawablePadding(dp(10));systemTheme.setGravity(Gravity.CENTER_VERTICAL|Gravity.START);systemTheme.setBackground(shape(isDarkAppearance()?0xFF25212B:0xFFFFFFFF,12,0));systemTheme.setOnClickListener(v->{prefs.edit().putString("app_theme","system").remove("app_accent_color").apply();applySavedTheme();showSettings();});appearanceActions.addView(systemTheme,lp(-1,42,0,2,0,2));
        View actionDivider=new View(this);actionDivider.setBackgroundColor(isDarkAppearance()?0xFF49404B:0xFFECE5E9);appearanceActions.addView(actionDivider,lp(-1,1,0,3,0,3));
        Button choosePhoto=button("Выбрать фото фона   ›",false);choosePhoto.setCompoundDrawablesRelative(settingsIcon(1),null,null,null);choosePhoto.setCompoundDrawablePadding(dp(10));choosePhoto.setGravity(Gravity.CENTER_VERTICAL|Gravity.START);choosePhoto.setBackground(shape(isDarkAppearance()?0xFF25212B:0xFFFFFFFF,12,0));choosePhoto.setOnClickListener(v->{Intent pick=new Intent(Intent.ACTION_OPEN_DOCUMENT);pick.addCategory(Intent.CATEGORY_OPENABLE);pick.setType("image/*");pick.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION|Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);startActivityForResult(pick,PICK_BACKGROUND);});
        appearanceActions.addView(choosePhoto,lp(-1,42,0,2,0,2));
        View actionDivider2=new View(this);actionDivider2.setBackgroundColor(isDarkAppearance()?0xFF49404B:0xFFECE5E9);appearanceActions.addView(actionDivider2,lp(-1,1,0,3,0,3));
        Button clearPhoto=button("Убрать фото фона   ›",false);clearPhoto.setCompoundDrawablesRelative(settingsIcon(2),null,null,null);clearPhoto.setCompoundDrawablePadding(dp(10));clearPhoto.setGravity(Gravity.CENTER_VERTICAL|Gravity.START);clearPhoto.setBackground(shape(isDarkAppearance()?0xFF25212B:0xFFFFFFFF,12,0));clearPhoto.setOnClickListener(v->{prefs.edit().remove("custom_background_uri").apply();showSettings();});appearanceActions.addView(clearPhoto,lp(-1,42,0,2,0,2));
        appearance.addView(appearanceActions,lp(-1,-2,0,5,0,0));


        LinearLayout language=settingsGroup("ЯЗЫК ПРИЛОЖЕНИЯ");
        language.setTag("appearance");
        
        String[] languageNames={"Русский","English","Azərbaycan dili"};String[] languageKeys={"ru","en","az"};String selectedLanguage=prefs.getString("app_language","ru");
        LinearLayout languageCard=card();languageCard.setPadding(dp(12),dp(4),dp(12),dp(4));
        for(int i=0;i<languageKeys.length;i++){final String key=languageKeys[i];boolean selected=selectedLanguage.equals(key);Button choice=button((selected?"✓  ":"")+languageNames[i],selected);choice.setGravity(Gravity.CENTER);choice.setTextColor(Color.BLACK);choice.setBackground(shape(selected?blendColors(PINK,0xFFFFFFFF,0.86f):(isDarkAppearance()?0xFF303238:0xFFF7F7FA),13,selected?PINK:0));languageCard.addView(choice,lp(-1,44,0,3,0,3));choice.setOnClickListener(v->{prefs.edit().putString("app_language",key).apply();showSettings();});}
        language.addView(languageCard,lp(-1,-2,0,5,0,0));
        root.addView(language,lp(-1,-2,0,0,0,4));

        LinearLayout weekly=settingsGroup("НЕДЕЛЬНАЯ ЦЕЛЬ");weekly.setTag("study");EditText weeklyInput=new EditText(this);weeklyInput.setSingleLine(true);weeklyInput.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);weeklyInput.setText(String.valueOf(prefs.getInt("weekly_goal_minutes",300)));weeklyInput.setHint("Например, 300");styleFormField(weeklyInput);weeklyInput.setBackgroundColor(Color.TRANSPARENT);weekly.addView(weeklyInput,lp(-1,48,0,6,0,7));Button saveWeekly=button("Сохранить цель недели",true);saveWeekly.setOnClickListener(v->{try{int value=Integer.parseInt(weeklyInput.getText().toString().trim());if(value<30||value>10080)throw new Exception();prefs.edit().putInt("weekly_goal_minutes",value).apply();showAppMessage("Недельная цель обновлена ♡");}catch(Exception e){weeklyInput.setError("Укажи от 30 до 10080 минут");}});weekly.addView(saveWeekly,lp(-1,43,0,0,0,0));root.addView(weekly,lp(-1,-2,0,0,0,4));
        LinearLayout testOptions=settingsGroup("НАСТРОЙКИ ТЕСТОВ");testOptions.setTag("study");addSettingsToggle(testOptions,"Показывать правильный ответ сразу","show_correct_immediately",true,null);int reviewDays=prefs.getInt("weakness_review_interval_days",1);int[] reviewIntervals={1,3,7,14};int reviewIdx=0;for(int ri=0;ri<reviewIntervals.length;ri++)if(reviewIntervals[ri]==reviewDays)reviewIdx=ri;final int[] reviewSelected={reviewIdx};String[] reviewLabels={"1 день","3 дня","7 дней","14 дней"};Button reviewInterval=button("Интервал повторения ошибок · "+reviewLabels[reviewIdx],false);reviewInterval.setOnClickListener(v->{reviewSelected[0]=(reviewSelected[0]+1)%reviewIntervals.length;prefs.edit().putInt("weakness_review_interval_days",reviewIntervals[reviewSelected[0]]).apply();reviewInterval.setText("Интервал повторения ошибок · "+reviewLabels[reviewSelected[0]]);});testOptions.addView(reviewInterval,lp(-1,44,0,4,0,0));root.addView(testOptions,lp(-1,-2,0,0,0,4));

        LinearLayout reminders=settingsGroup("НАПОМИНАНИЯ");
        reminders.setTag("notifications_sound");
        addSettingsToggle(reminders,"Включить напоминания о занятиях","notifications_enabled",true,()->{scheduleReminders(this);if(prefs.getBoolean("notifications_enabled",true)&&Build.VERSION.SDK_INT>=33&&checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},20);});
        addSettingsToggle(reminders,"Тихие часы для уведомлений","quiet_hours_enabled",false,()->{scheduleReminders(this);showSettings();});
        if(prefs.getBoolean("quiet_hours_enabled",false)){
            LinearLayout quietRange=card();quietRange.setPadding(dp(10),dp(7),dp(10),dp(7));addText(quietRange,"ТИХИЕ ЧАСЫ",10,PINK,true);TextView quietHint=text("Уведомления будут отключены в выбранный период",11,MUTED,false);quietRange.addView(quietHint,lp(-1,-2,0,2,0,5));LinearLayout quietTimes=new LinearLayout(this);quietTimes.setOrientation(LinearLayout.HORIZONTAL);quietTimes.setGravity(Gravity.CENTER_VERTICAL);LinearLayout quietStartBox=new LinearLayout(this);quietStartBox.setOrientation(LinearLayout.VERTICAL);quietStartBox.setGravity(Gravity.CENTER);quietStartBox.setPadding(dp(4),dp(3),dp(4),dp(3));quietStartBox.setBackgroundColor(android.graphics.Color.TRANSPARENT);addText(quietStartBox,"НАЧАЛО",8,MUTED,true);TextView quietStartValue=text(prefs.getString("quiet_hours_start","22:00"),17,DARK,true);quietStartBox.addView(quietStartValue,lp(-1,25,0,1,0,0));LinearLayout quietMiddle=new LinearLayout(this);quietMiddle.setGravity(Gravity.CENTER);TextView quietArrow=text("→",20,PINK,true);quietMiddle.addView(quietArrow);quietTimes.addView(quietStartBox,new LinearLayout.LayoutParams(0,dp(50),1f));quietTimes.addView(quietMiddle,new LinearLayout.LayoutParams(dp(28),dp(50)));LinearLayout quietEndBox=new LinearLayout(this);quietEndBox.setOrientation(LinearLayout.VERTICAL);quietEndBox.setGravity(Gravity.CENTER);quietEndBox.setPadding(dp(4),dp(3),dp(4),dp(3));quietEndBox.setBackgroundColor(android.graphics.Color.TRANSPARENT);addText(quietEndBox,"КОНЕЦ",8,MUTED,true);TextView quietEndValue=text(prefs.getString("quiet_hours_end","08:00"),17,DARK,true);quietEndBox.addView(quietEndValue,lp(-1,25,0,1,0,0));quietTimes.addView(quietEndBox,new LinearLayout.LayoutParams(0,dp(50),1f));quietRange.addView(quietTimes,lp(-1,-2,0,0,0,0));quietStartBox.setOnClickListener(v->chooseQuietTime("quiet_hours_start"));quietEndBox.setOnClickListener(v->chooseQuietTime("quiet_hours_end"));quietStartBox.setContentDescription(translate("Начало"));quietEndBox.setContentDescription(translate("Конец"));reminders.addView(quietRange,lp(-1,-2,0,4,0,6));
        }
        Button reminderSettings=button("Настроить дни и время",false);reminderSettings.setOnClickListener(v->showReminderSettings());reminders.addView(reminderSettings,lp(-1, 48,0,0,0,0));addSettingsToggle(reminders,"Недельный отчёт","weekly_report_enabled",true,()->WeeklyReportReceiver.schedule(this));int repeat=prefs.getInt("reminder_repeat_minutes",0);int[] repeats={0,5,10,15,30};String[] repeatNames={"Не повторять","5 минут","10 минут","15 минут","30 минут"};int ri=0;for(int k=0;k<repeats.length;k++)if(repeats[k]==repeat)ri=k;final int[] repeatIndex={ri};Button repeatButton=button("Повтор напоминания · "+repeatNames[ri],false);repeatButton.setOnClickListener(v->{repeatIndex[0]=(repeatIndex[0]+1)%repeats.length;prefs.edit().putInt("reminder_repeat_minutes",repeats[repeatIndex[0]]).apply();repeatButton.setText("Повтор напоминания · "+repeatNames[repeatIndex[0]]);});reminders.addView(repeatButton,lp(-1,42,0,3,0,3));String tone=prefs.getString("reminder_tone","soft");String[] tones={"soft","neutral","strict"},toneNames={"Мягкий","Нейтральный","Строгий"};int ti=0;for(int k=0;k<tones.length;k++)if(tones[k].equals(tone))ti=k;final int[] toneIndex={ti};Button toneButton=button("Тон напоминаний · "+toneNames[ti],false);toneButton.setOnClickListener(v->{toneIndex[0]=(toneIndex[0]+1)%tones.length;prefs.edit().putString("reminder_tone",tones[toneIndex[0]]).apply();toneButton.setText("Тон напоминаний · "+toneNames[toneIndex[0]]);});reminders.addView(toneButton,lp(-1,42,0,2,0,3));addSettingsToggle(reminders,"Напоминания о письмах себе","future_letters_enabled",true,()->rescheduleFutureLetterReminders(this));addSettingsToggle(reminders,"Вечернее напоминание об отдыхе","evening_rest_enabled",false,()->scheduleReminders(this));for(int childIndex=0;childIndex<reminders.getChildCount();childIndex++){View reminderChild=reminders.getChildAt(childIndex);if(reminderChild instanceof LinearLayout && ((LinearLayout)reminderChild).getOrientation()==LinearLayout.HORIZONTAL){android.view.ViewGroup.LayoutParams compactLp=reminderChild.getLayoutParams();if(compactLp instanceof LinearLayout.LayoutParams){((LinearLayout.LayoutParams)compactLp).height=dp(44);reminderChild.setLayoutParams(compactLp);}}}root.addView(reminders,lp(-1,-2,0,0,0,3));

        LinearLayout focus=settingsGroup("РЕЖИМ ФОКУСА");
        focus.setTag("notifications_sound");
        addSettingsToggle(focus,"Не отвлекать","do_not_disturb",false,()->scheduleReminders(this));root.addView(focus,lp(-1,-2,0,0,0,4));
        LinearLayout feedbackSettings=settingsGroup("ЗВУК И ОТКЛИК");feedbackSettings.setTag("notifications_sound");addSettingsToggle(feedbackSettings,"Вибрация при действиях","haptics_enabled",true,null);addSettingsToggle(feedbackSettings,"Звук завершения темы","topic_sound_enabled",true,null);addSettingsToggle(feedbackSettings,"Звук окончания Pomodoro","timer_sound_enabled",true,null);addSettingsToggle(feedbackSettings,"Звук правильного ответа","correct_answer_sound_enabled",true,null);addSettingsToggle(feedbackSettings,"Уведомление об окончании таймера","timer_notification_enabled",true,null);
        addText(feedbackSettings,"ГРОМКОСТЬ СИГНАЛОВ",11,PINK,true);android.widget.SeekBar soundVolume=new android.widget.SeekBar(this);soundVolume.setMax(100);soundVolume.setProgress(prefs.getInt("completion_sound_volume",55));if(Build.VERSION.SDK_INT>=21)soundVolume.setProgressTintList(android.content.res.ColorStateList.valueOf(PINK));feedbackSettings.addView(soundVolume,lp(-1,38,0,0,0,5));soundVolume.setOnSeekBarChangeListener(new android.widget.SeekBar.OnSeekBarChangeListener(){public void onProgressChanged(android.widget.SeekBar b,int value,boolean user){if(user)prefs.edit().putInt("completion_sound_volume",value).apply();}public void onStartTrackingTouch(android.widget.SeekBar b){}public void onStopTrackingTouch(android.widget.SeekBar b){}});
        addSettingsToggle(feedbackSettings,"Автовключение выбранной атмосферы при открытии","ambience_autostart",false,null);
root.addView(feedbackSettings,lp(-1,-2,0,0,0,4));

        LinearLayout backup=settingsGroup("РЕЗЕРВНАЯ КОПИЯ");
        backup.setTag("data_security");
        backup.setPadding(dp(14),dp(14),dp(14),dp(14));
        backup.setBackground(shape(themeSurfaceColor(PALE),18,blendColors(PINK,BG,isDarkAppearance()?0.42f:0.72f)));
        addText(backup,"Сохраняй учебные данные и настройки в отдельный файл, чтобы при необходимости перенести их на другое устройство.",12,MUTED,false);
        
        Button export=button("Экспортировать копию",true);export.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("application/json");i.putExtra(Intent.EXTRA_TITLE,"study_with_love_backup.json");startActivityForResult(i,BACKUP_EXPORT);});backup.addView(export,lp(-1, 48,0,7,0,7));
        LinearLayout diaryExports=new LinearLayout(this);diaryExports.setOrientation(LinearLayout.HORIZONTAL);diaryExports.setGravity(Gravity.CENTER_VERTICAL);
        Button diaryTxt=button("Дневник · TXT",false);diaryTxt.setTextSize(12);diaryTxt.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("text/plain");i.putExtra(Intent.EXTRA_TITLE,"study_with_love_diary.txt");startActivityForResult(i,DIARY_EXPORT);});
        Button diaryPdf=button("Дневник · PDF",false);diaryPdf.setTextSize(12);diaryPdf.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("application/pdf");i.putExtra(Intent.EXTRA_TITLE,"study_with_love_diary.pdf");startActivityForResult(i,DIARY_PDF_EXPORT);});
        diaryExports.addView(diaryTxt,new LinearLayout.LayoutParams(0,dp(44),1f));diaryExports.addView(new View(this),lp(8,1,0,0,0,0));diaryExports.addView(diaryPdf,new LinearLayout.LayoutParams(0,dp(44),1f));backup.addView(diaryExports,lp(-1,44,0,0,0,7));Button resetProgress=button("Сбросить только учебный прогресс",false);resetProgress.setTextColor(0xFFB32635);resetProgress.setOnClickListener(v->new android.app.AlertDialog.Builder(dialogContext()).setTitle("Сбросить прогресс?").setMessage("Будут удалены учебные отметки, серии и статистика. Дневник, письма, настройки и резервные копии останутся.").setNegativeButton("Отмена",null).setPositiveButton("Сбросить",(d,w)->{SharedPreferences.Editor e=prefs.edit();for(String key:prefs.getAll().keySet())if((key.startsWith("progress_")&&!key.equals("progress_display")&&!key.equals("progress_month_offset"))||key.startsWith("done_")||key.startsWith("topic_completed_at_")||key.startsWith("focus_minutes_")||key.startsWith("focus_remainder_ms_"))e.remove(key);e.remove("done_count").remove("study_days").remove("last_study_date").remove("current_streak").remove("longest_streak").remove("focus_total_minutes").apply();loadChapters();showHome();showAppMessage("Учебный прогресс сброшен. Дневник сохранён.");}).show());backup.addView(resetProgress,lp(-1,46,0,2,0,5));Button restore=button("Восстановить из копии",false);restore.setTextColor(0xFFB32635);restore.setOnClickListener(v->new android.app.AlertDialog.Builder(dialogContext()).setTitle("Восстановить данные?")
            .setMessage("Текущие данные приложения будут заменены содержимым выбранной копии. Перед продолжением убедись, что у тебя есть актуальная резервная копия.")
            .setNegativeButton("Отмена",null).setPositiveButton("Продолжить",(dialog,which)->{Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("application/json");startActivityForResult(i,BACKUP_IMPORT);}).show());backup.addView(restore,lp(-1,48,0,0,0,0));addSettingsToggle(backup,"Автоматическая копия каждое воскресенье","weekly_backup_enabled",false,()->WeeklyBackupReceiver.schedule(this));Button chooseBackupFolder=button(prefs.getString("weekly_backup_tree_uri","").isEmpty()?"Выбрать папку для копий":"Изменить папку для копий",false);chooseBackupFolder.setOnClickListener(v->{Intent pick=new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);pick.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION|Intent.FLAG_GRANT_WRITE_URI_PERMISSION|Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);startActivityForResult(pick,WEEKLY_BACKUP_FOLDER);});backup.addView(chooseBackupFolder,lp(-1,44,0,3,0,5));long backupAt=prefs.getLong("weekly_backup_last_success",0L);addSettingsToggle(backup,"Скрывать содержимое в списке недавних приложений","hide_recent_preview",false,()->{if(prefs.getBoolean("hide_recent_preview",false))getWindow().addFlags(android.view.WindowManager.LayoutParams.FLAG_SECURE);else getWindow().clearFlags(android.view.WindowManager.LayoutParams.FLAG_SECURE);});Button pinButton=button(prefs.getString("app_pin_hash","").isEmpty()?"Установить PIN-код":"Изменить или отключить PIN-код",false);pinButton.setOnClickListener(v->showPinSetupDialog());backup.addView(pinButton,lp(-1,46,0,6,0,0));root.addView(backup,lp(-1,-2,0,0,0,4));

        LinearLayout updates=new LinearLayout(this);
        updates.setOrientation(LinearLayout.VERTICAL);
        updates.setTag("about");
        updates.setPadding(0,dp(8),0,dp(4));
        updates.setBackgroundColor(android.graphics.Color.TRANSPARENT);

        String installedVersion="—";
        try { installedVersion=getPackageManager().getPackageInfo(getPackageName(),0).versionName; } catch(Exception ignored) {}

        LinearLayout updateStatus=new LinearLayout(this);updateStatus.setOrientation(LinearLayout.VERTICAL);updateStatus.setPadding(dp(14),dp(13),dp(14),dp(13));updateStatus.setBackground(shape(Color.WHITE,20,0));
        LinearLayout updateTop=new LinearLayout(this);updateTop.setGravity(Gravity.CENTER_VERTICAL);
        TextView updateIcon=text("✓",22,0xFFFFFFFF,true);updateIcon.setGravity(Gravity.CENTER);GradientDrawable updateIconBg=new GradientDrawable();updateIconBg.setColor(PINK);updateIconBg.setShape(GradientDrawable.OVAL);updateIcon.setBackground(updateIconBg);updateTop.addView(updateIcon,lp(42,42,0,0,11,0));
        LinearLayout updateWords=new LinearLayout(this);updateWords.setOrientation(LinearLayout.VERTICAL);TextView updateTitle=text(translate("Обновлений пока нет"),15,DARK,true);updateWords.addView(updateTitle,lp(-1,-2,0,0,0,3));TextView updateSubtitle=text(translate("Установлена последняя версия"),12,MUTED,false);updateWords.addView(updateSubtitle,lp(-1,-2,0,0,0,0));updateTop.addView(updateWords,new LinearLayout.LayoutParams(0,-2,1f));
        TextView currentBadge=text(translate("АКТУАЛЬНО"),9,PINK,true);currentBadge.setGravity(Gravity.CENTER);currentBadge.setPadding(dp(8),dp(5),dp(8),dp(5));currentBadge.setBackground(shape(BG,10,0));updateTop.addView(currentBadge,lp(-2,-2,0,0,0,0));updateStatus.addView(updateTop,lp(-1,-2,0,0,0,6));
        TextView versionLabel=text(translate("Версия · ")+installedVersion,11,MUTED,false);updateStatus.addView(versionLabel,lp(-1,-2,0,0,0,0));
        updates.addView(updateStatus,lp(-1,-2,0,7,0,4));

        TextView checkUpdates=new TextView(this);
        checkUpdates.setText(translate("Проверить обновление"));
        checkUpdates.setTextSize(14);
        checkUpdates.setTextColor(0xFF30394A);
        checkUpdates.setTypeface(Typeface.create(selectedFontFamily(),Typeface.BOLD));
        checkUpdates.setGravity(Gravity.CENTER);
        checkUpdates.setIncludeFontPadding(false);
        checkUpdates.setClickable(true);
        checkUpdates.setFocusable(true);
        checkUpdates.setPadding(dp(14),dp(10),dp(14),dp(10));
        GradientDrawable checkUpdatesBg=new GradientDrawable();
        checkUpdatesBg.setColor(0xFFE8EDF5);
        checkUpdatesBg.setCornerRadius(dp(18));
        checkUpdatesBg.setStroke(dp(1),0xFFD4DCE8);
        checkUpdates.setBackground(checkUpdatesBg);
        if(Build.VERSION.SDK_INT>=21)checkUpdates.setBackgroundTintList(null);
        checkUpdates.setElevation(0f);
        checkUpdates.setTranslationZ(0f);
        checkUpdates.setAlpha(1f);
        checkUpdates.setOnClickListener(v->{checkUpdates.setText(translate("Проверяем наличие обновлений…"));checkUpdates.setEnabled(false);checkUpdates.setAlpha(0.78f);AppUpdater.checkAndOffer(this,()->{if(!isFinishing()&&!isDestroyed()){checkUpdates.setText(translate("Проверить обновление"));checkUpdates.setEnabled(true);checkUpdates.setAlpha(1f);}});});
        updates.addView(checkUpdates,lp(-1,48,0,2,0,0));
        updates.setVisibility(sectionPage && "about".equals(activeSection) ? View.VISIBLE : View.GONE);
        updates.setAlpha(1f);
        updates.setEnabled(true);
        root.addView(updates,lp(-1,-2,0,0,0,4));

        for (int i = 0; i < root.getChildCount(); i++) {
            View child = root.getChildAt(i);
            Object tag = child.getTag();
            if (tag instanceof String) child.setVisibility(sectionPage && activeSection.equals(tag) ? View.VISIBLE : View.GONE);
        }
        // Настройки: единый плоский стиль без теней у карточек, плиток и вложенных элементов.
        removeSettingsShadows(root);

        // Увеличиваем читаемость текста во всех подразделах настроек.
        enlargeSettingsText(root);
        backHome();
    }

    private void enlargeSettingsText(View view) {
        if(view instanceof TextView){
            TextView label=(TextView)view;
            float density=getResources().getDisplayMetrics().density;
            float scale=effectiveTextScale();
            float size=label.getTextSize()/Math.max(0.1f,density*scale);
            label.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,Math.min(38f,Math.max(8f,size+1.5f))*density*scale);
        }
        if(view instanceof android.view.ViewGroup){
            android.view.ViewGroup group=(android.view.ViewGroup)view;
            for(int i=0;i<group.getChildCount();i++)enlargeSettingsText(group.getChildAt(i));
        }
    }

    private void removeSettingsShadows(View view) {
        if(view==null)return;
        view.setElevation(0f);
        view.setTranslationZ(0f);
        if(view instanceof android.view.ViewGroup){
            android.view.ViewGroup group=(android.view.ViewGroup)view;
            for(int i=0;i<group.getChildCount();i++)removeSettingsShadows(group.getChildAt(i));
        }
    }

    private void updateSystemBarIcons() {
        if(Build.VERSION.SDK_INT<23||getWindow()==null)return;
        boolean lightIcons=!ThemePalette.resolve(this,prefs).dark;
        if(Build.VERSION.SDK_INT>=30){
            android.view.WindowInsetsController controller=getWindow().getInsetsController();
            if(controller!=null){int flags=android.view.WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS;
                if(Build.VERSION.SDK_INT>=26)flags|=android.view.WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
                controller.setSystemBarsAppearance(lightIcons?flags:0,flags);}
        }else{
            View decor=getWindow().getDecorView();
            int flags=decor.getSystemUiVisibility();
            flags&=~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
            if(Build.VERSION.SDK_INT>=26)flags&=~View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
            if(lightIcons){flags|=View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;if(Build.VERSION.SDK_INT>=26)flags|=View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;}
            decor.setSystemUiVisibility(flags);
        }
    }

    private int parseClockMinutes(String value,int fallback){try{String[] p=value.split(":");return Math.max(0,Math.min(1439,Integer.parseInt(p[0])*60+Integer.parseInt(p[1])));}catch(Exception e){return fallback;}}
    private void chooseClockPreference(String key,String title,String fallback){String value=prefs.getString(key,fallback);int hour=21,minute=0;try{String[] p=value.split(":");hour=Integer.parseInt(p[0]);minute=Integer.parseInt(p[1]);}catch(Exception ignored){}new TimePickerDialog(dialogContext(),(view,h,m)->{prefs.edit().putString(key,String.format(Locale.US,"%02d:%02d",h,m)).apply();applySavedTheme();updateSystemBarIcons();showSettings();},hour,minute,true).show();}
    private void applySavedTheme() {
        ThemePalette palette=ThemePalette.resolve(this,prefs);
        appliedThemeKey=palette.theme;appliedDarkAppearance=palette.dark;
        BG=palette.background;PINK=palette.accent;PALE=palette.soft;DARK=palette.text;MUTED=palette.muted;ON_ACCENT=palette.onAccent;SUCCESS=palette.success;ERROR=palette.error;
        applyAccentOverlay(palette.theme);
        if(getWindow()!=null){
            getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(BG));
            getWindow().getDecorView().setBackgroundColor(BG);
            getWindow().setStatusBarColor(BG);
            getWindow().setNavigationBarColor(BG);
            if(Build.VERSION.SDK_INT>=29){getWindow().setStatusBarContrastEnforced(false);getWindow().setNavigationBarContrastEnforced(false);}
            if(Build.VERSION.SDK_INT>=30)getWindow().setDecorFitsSystemWindows(false);
            updateSystemBarIcons();
        }
    }
    private void showCustomThemeAccentPicker(){
        final String[] names={"Розовый","Лавандовый","Мятный","Голубой","Персиковый","Красный","Золотой","Графитовый"};
        final int[] colors={0xFFC97891,0xFF8070A8,0xFF659B86,0xFF5D91B5,0xFFD88968,0xFFB32635,0xFFC49318,0xFF65758B};
        new android.app.AlertDialog.Builder(dialogContext()).setTitle(translate("Цвет акцента")).setItems(new String[]{translate(names[0]),translate(names[1]),translate(names[2]),translate(names[3]),translate(names[4]),translate(names[5]),translate(names[6]),translate(names[7])},(dialog,which)->{
            prefs.edit().putString("app_theme","custom").putInt("app_accent_color",colors[which]).apply();
            showCustomThemeBackgroundPicker();
        }).setNegativeButton("Отмена",null).show();
    }
    private void showCustomThemeBackgroundPicker(){
        String[] names={"Светлый","Тёмно-серый","Чёрный"};String[] keys={"light","dark","black"};
        new android.app.AlertDialog.Builder(dialogContext()).setTitle(translate("Цвет фона")).setItems(new String[]{translate(names[0]),translate(names[1]),translate(names[2])},(dialog,which)->{
            prefs.edit().putString("app_theme","custom").putString("custom_theme_background",keys[which]).apply();
            applySavedTheme();updateSystemBarIcons();showSettings();
        }).setNegativeButton("Отмена",null).show();
    }

    private int accentStyleForColor(int color){return ThemePalette.accentStyleForColor(color);}
    private void applyAccentOverlay(String theme){
        getTheme().applyStyle(accentStyleForColor(ThemePalette.resolve(this,prefs).accent),true);
    }

        private void addDailyMoodCard(LinearLayout host) {
        LinearLayout moodCard = card();
        moodCard.setPadding(dp(13), dp(10), dp(13), dp(10));
        addText(moodCard, "КАК ТЫ СЕБЯ ЧУВСТВУЕШЬ?", 11, isDarkAppearance()?blendColors(PINK,Color.WHITE,0.30f):0xFF7776B8, true);
        TextView hint = text("Выбери настроение — подскажу, с чего начать.", 12, MUTED, false);
        moodCard.addView(hint, lp(-1, -2, 0, 2, 0, 7));
        String[] faces = {"😴", "😌", "🙂", "😊", "⚡"};
        String[] names = {"Усталость", "Спокойно", "Нормально", "Радостно", "Много энергии"};
        String[] hints = {"Предлагаю короткую сессию на 5 минут.", "Можно спокойно повторить знакомую тему.", "Выбери одну небольшую задачу.", "Хороший момент для новой темы.", "Попробуй сложную задачу или длинную сессию."};
        String today = todayKey();
        String selected = prefs.getString("daily_mood_date", "").equals(today) ? prefs.getString("daily_mood", "") : "";
        if (!selected.isEmpty()) return;
        LinearLayout choices = new LinearLayout(this);
        choices.setOrientation(LinearLayout.HORIZONTAL);
        for (int i = 0; i < faces.length; i++) {
            final int index = i;
            LinearLayout option = new LinearLayout(this);
            option.setOrientation(LinearLayout.VERTICAL);
            option.setGravity(Gravity.CENTER);
            option.setPadding(dp(2), dp(4), dp(2), dp(4));
            boolean active = selected.equals(String.valueOf(i));
            option.setBackground(shape(active ? (isDarkAppearance()?blendColors(PINK,BG,0.72f):blendColors(PINK,BG,0.88f)) : 0x00FFFFFF, 14, active ? (isDarkAppearance()?PINK:0xFFAAA2DA) : 0));
            TextView face = text(faces[i], 22, DARK, false);
            face.setGravity(Gravity.CENTER);
            option.addView(face, lp(-1, 32, 0, 0, 0, 1));
            TextView label = text(names[i], 10, active ? (isDarkAppearance()?0xFFD7CFF8:0xFF7776B8) : MUTED, active);
            label.setGravity(Gravity.CENTER);
            label.setMaxLines(1);
            option.addView(label, lp(-1, 20, 0, 0, 0, 0));
            option.setContentDescription(names[i] + ". " + hints[i]);
            option.setFocusable(true);
            choices.addView(option, new LinearLayout.LayoutParams(0, dp(56), 1f));
            option.setOnClickListener(v -> {
                String moodDate = todayKey();
                String entryId = prefs.getString("daily_mood_entry_" + moodDate, "");
                if (entryId.isEmpty()) entryId = String.valueOf(System.currentTimeMillis());
                Set<String> ids = new TreeSet<>(prefs.getStringSet("diary_ids", new TreeSet<String>()));
                ids.add(entryId);
                String diaryText = "Самочувствие: " + names[index] + ". " + hints[index];
                prefs.edit().putString("daily_mood_date", moodDate).putString("daily_mood", String.valueOf(index))
                    .putString("daily_mood_entry_" + moodDate, entryId)
                    .putString("diary_" + entryId, diaryText).putString("diary_tag_" + entryId, "Самочувствие")
                    .putStringSet("diary_ids", ids).apply();
                showHome();
                showAppMessage("Настроение сохранено в дневнике ♡");
            });
        }
        moodCard.addView(choices, lp(-1, 58, 0, 0, 0, 0));
        host.addView(moodCard, lp(-1, -2, 0, 0, 0, 12));
    }

    private android.graphics.drawable.Drawable homePanel(int tint, int radius, float tintStrength) {
        int surface = themeSurfaceColor(0xFFFFFFFF);
        if (!isDarkAppearance()) {
            surface = blendColors(surface, Color.BLACK, 0.05f);
        }
        boolean dark = isDarkAppearance();
        int tinted = blendColors(surface, tint, tintStrength);
        // A soft upper reflection gives legacy Android cards the same glass-like finish
        // as the Compose surfaces, while keeping the selected theme accent visible.
        int highlight = blendColors(tinted, Color.WHITE, dark ? 0.07f : 0.20f);
        GradientDrawable panel = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{highlight, tinted, surface});
        panel.setCornerRadius(dp(radius));
        int edge = blendColors(surface, dark ? Color.WHITE : tint, dark ? 0.075f : 0.065f);
        panel.setStroke(Math.max(1, dp(1)), edge);
        return panel;
    }

    private void showHome() {
        currentScreen = "home";
        StudyWidgetProvider.updateAll(this);
        String displayName = prefs.getString("display_name", "Друг");
        int hourNow = Calendar.getInstance(AppTime.zone()).get(Calendar.HOUR_OF_DAY);
        String avatar = prefs.getString("onboarding_avatar", "");
        String greetingTitle = (!prefs.getBoolean("mascot_enabled",true)||avatar.isEmpty() ? "" : avatar + "  ") + (hourNow < 12 ? "Доброе утро, " + displayName : hourNow < 18 ? "Добрый день, " + displayName : "Как прошёл день, " + displayName + "?");
        String lastStudy = prefs.getString("last_study_date", "");
        boolean returningAfterGap = !lastStudy.isEmpty() && !todayKey().equals(lastStudy) && !isYesterday(lastStudy);
        int dailyGoal = prefs.getInt("daily_goal_minutes", 15);
        int dailyDone = studyMinutesForDate(todayKey());
        int remaining = Math.max(0, dailyGoal - dailyDone);
        String goalStatus = remaining == 0 ? g("Сегодня ты уже многое сделала. Отдыхай с лёгким сердцем ♡","Сегодня ты уже многое сделал. Отдыхай с лёгким сердцем ♡") : remaining <= 5 ? "Ещё немного — и цель будет рядом. У тебя получится ♡" : "До цели осталось " + remaining + " мин. — двигайся в своём темпе ♡";
        String homeSubtitle = returningAfterGap
                ? "Рада тебя видеть. Давай начнём с малого. · " + goalStatus
                : (currentStreak() > 0 ? "🔥 Серия: " + currentStreak() + " " + dayWord(currentStreak()) : "Начни новую серию сегодня") + " · " + goalStatus;
        base(greetingTitle, homeSubtitle);

        int totalTopics = 0, completedTopics = 0;
        for (Map.Entry<String, List<String>> entry : chapters.entrySet()) {
            for (String topic : entry.getValue()) {
                if (!isTopicInExamScope(entry.getKey(), topic)) continue;
                totalTopics++;
                if (topicProgressForChapter(entry.getKey(), topic) == 100) completedTopics++;
            }
        }
        int overall = totalTopics == 0 ? 0 : completedTopics * 100 / totalTopics;
        int streak = currentStreak();
        int done = prefs.getBoolean("exam_topic_filter_enabled", false)
                ? completedTopics : prefs.getInt("done_count", 0);

        String resumeTopic = prefs.getString("recent_topic", "");
        String resumeChapter = prefs.getString("recent_chapter", "");
        boolean resumeFound = !resumeTopic.isEmpty() && !resumeChapter.isEmpty()
                && chapters.containsKey(resumeChapter)
                && chapters.get(resumeChapter).contains(resumeTopic);
        if (!resumeFound) {
            for (Map.Entry<String, List<String>> entry : chapters.entrySet()) {
                for (String topic : entry.getValue()) {
                    if (!isTopicInExamScope(entry.getKey(), topic)) continue;
                    if (topicProgressForChapter(entry.getKey(), topic) < 100) {
                        resumeTopic = topic;
                        resumeChapter = entry.getKey();
                        resumeFound = true;
                        break;
                    }
                }
                if (resumeFound) break;
            }
        }
        if (!resumeFound) {
            for (Map.Entry<String, List<String>> entry : chapters.entrySet()) {
                if (!entry.getValue().isEmpty()) {
                    resumeTopic = entry.getValue().get(0);
                    resumeChapter = entry.getKey();
                    resumeFound = true;
                    break;
                }
            }
        }

        final String topicToResume = resumeTopic;
        final String chapterToResume = resumeChapter;
        final boolean hasResumeTopic = resumeFound;

        // Refined progress panel: concise hierarchy and less vertical waste.
        LinearLayout continueCard = card();
        continueCard.setPadding(dp(18), dp(16), dp(18), dp(16));
        continueCard.setBackground(shape(Color.WHITE, 19, 0xFFE5DCF2));
        continueCard.setElevation(0f);
        TextView progressCaption=text("ТВОЙ ПРОГРЕСС",11,PINK,true);
        continueCard.addView(progressCaption,lp(-1,-2,0,0,0,4));
        TextView encouragement=text("Каждый урок приближает к цели",21,DARK,true);
        encouragement.setMaxLines(2);
        encouragement.setLineSpacing(dp(1),1.0f);
        continueCard.addView(encouragement,lp(-1,-2,0,0,0,8));
        LinearLayout overallHead = new LinearLayout(this);
        overallHead.setGravity(Gravity.CENTER_VERTICAL);
        overallHead.addView(text("Учебный план", 13, DARK, true),
                new LinearLayout.LayoutParams(0, dp(22), 1f));
        overallHead.addView(text(overall + "%", 19, PINK, true));
        continueCard.addView(overallHead, lp(-1, 25, 0, 0, 0, 3));
        ProgressBar overallBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        overallBar.setMax(100);
        overallBar.setProgress(overall);
        if (Build.VERSION.SDK_INT >= 21) {
            overallBar.setProgressTintList(android.content.res.ColorStateList.valueOf(PINK));
            overallBar.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(blendColors(PALE, BG, 0.28f)));
        }
        overallBar.setIndeterminate(false);
        overallBar.setProgressDrawable(roundedAchievementProgress(isDarkAppearance() ? 0xFF514650 : 0xFFEEDFE5, PINK));
        continueCard.addView(overallBar, lp(-1, 15, 0, 3, 0, 6));
        LinearLayout completedRow = new LinearLayout(this);
        completedRow.setGravity(Gravity.CENTER_VERTICAL);
        TextView completedLabel=text(completedTopics + " из " + totalTopics + " тем завершено",12,DARK,false);
        completedRow.addView(completedLabel,new LinearLayout.LayoutParams(0,dp(20),1f));
        LinearLayout progressDots = new LinearLayout(this);
        progressDots.setGravity(Gravity.CENTER_VERTICAL);
        for (int dotIndex=0; dotIndex<3; dotIndex++) {
            View dot = new View(this);
            GradientDrawable dotShape = new GradientDrawable();
            dotShape.setShape(GradientDrawable.OVAL);
            dotShape.setColor(dotIndex==0 ? 0xFF8F75C7 : 0xFFD9D0E8);
            dot.setBackground(dotShape);
            LinearLayout.LayoutParams dotLp = new LinearLayout.LayoutParams(dp(dotIndex==0?7:5),dp(dotIndex==0?7:5));
            dotLp.setMargins(dp(3),0,dp(2),0);
            progressDots.addView(dot,dotLp);
        }
        completedRow.addView(progressDots);
        continueCard.addView(completedRow,lp(-1,-2,0,0,0,8));
        if(hasResumeTopic){
            Button resumeButton=button("▶  Продолжить · "+topicToResume,true);
            resumeButton.setAllCaps(false);
            resumeButton.setTextSize(13);
            resumeButton.setMaxLines(1);
            resumeButton.setEllipsize(android.text.TextUtils.TruncateAt.END);
            resumeButton.setBackground(shape(0xFF9477CA,14,0));
            if (Build.VERSION.SDK_INT >= 21) {
                resumeButton.setBackgroundTintList(null);
                resumeButton.setStateListAnimator(null);
            }
            resumeButton.setElevation(dp(1));
            resumeButton.setTextColor(Color.WHITE);
            resumeButton.setMinHeight(dp(34));
            resumeButton.setOnClickListener(v->{
                if(chapters.containsKey(chapterToResume)&&chapters.get(chapterToResume).contains(topicToResume)){
                    selectedChapter=chapterToResume;
                    selectedTopic=topicToResume;
                    showTopic(topicToResume);
                }else showChapters();
            });
            continueCard.addView(resumeButton,lp(-1,40,0,0,0,0));
        }
        ComposeView progressCompose = new ComposeView(this);
        HomeScreenKt.setHomeContent(
                progressCompose,
                overall,
                completedTopics,
                totalTopics,
                0,
                prefs.getInt("weekly_goal_minutes", 300),
                isDarkAppearance(),
                true,
                false,
                () -> {
                    if (hasResumeTopic
                            && chapters.containsKey(chapterToResume)
                            && chapters.get(chapterToResume).contains(topicToResume)) {
                        selectedChapter = chapterToResume;
                        selectedTopic = topicToResume;
                        showTopic(topicToResume);
                    } else {
                        showChapters();
                    }
                },
                () -> { }
        );
        root.addView(progressCompose, lp(-1, -2, 0, 1, 0, 6));
        progressCompose.setTag("home_progress");

        addDailyMoodCard(root);
        if(root.getChildCount()>0)root.getChildAt(root.getChildCount()-1).setTag("home_mood");

        // Three balanced stat cards: crisp custom artwork, large value, short label.
        LinearLayout homeStats = new LinearLayout(this);
        homeStats.setOrientation(LinearLayout.HORIZONTAL);
        homeStats.setGravity(Gravity.CENTER_VERTICAL);
        int[] statValues = {streak, done, prefs.getInt("longest_streak", streak)};
        String[] statLabels = {"дней подряд", "уроков", "личный рекорд"};
        for (int statIndex = 0; statIndex < statValues.length; statIndex++) {
            LinearLayout statCard = new LinearLayout(this);
            statCard.setOrientation(LinearLayout.HORIZONTAL);
            statCard.setGravity(Gravity.CENTER_VERTICAL);
            statCard.setPadding(dp(5), dp(4), dp(3), dp(4));
            int[][] lightSurfaces = {
                    {0xFFEDE3FA, 0xFFDCCCF1},
                    {0xFFE8DDF8, 0xFFD8C8EF},
                    {0xFFEFE4FB, 0xFFDDCEF2}
            };
            int[][] darkSurfaces = {
                    {0xFF343F55, 0xFF293448},
                    {0xFF403A55, 0xFF302B43},
                    {0xFF344653, 0xFF293A47}
            };
            int[] surface = isDarkAppearance() ? darkSurfaces[statIndex] : lightSurfaces[statIndex];
            GradientDrawable glass = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                    new int[]{surface[0], surface[1]});
            glass.setCornerRadius(dp(17));
            statCard.setBackground(glass);
            statCard.setElevation(0f);

            TextView statIcon = text(new String[]{"🔥", "📚", "🏆"}[statIndex], 26, PINK, true);
            statIcon.setGravity(Gravity.CENTER);
            statCard.addView(statIcon, lp(36, 38, 0, 0, 2, 0));

            LinearLayout statWords = new LinearLayout(this);
            statWords.setOrientation(LinearLayout.VERTICAL);
            statWords.setGravity(Gravity.CENTER_VERTICAL);
            TextView statValue = text(String.valueOf(statValues[statIndex]), 18, isDarkAppearance() ? 0xFFF7F5FF : 0xFF30364A, true);
            statValue.setIncludeFontPadding(false);
            statValue.setSingleLine(true);
            statWords.addView(statValue, lp(-1, -2, 0, 0, 0, 2));
            TextView statLabel = text(statLabels[statIndex], 8, isDarkAppearance() ? 0xFFD0CBE0 : 0xFF77758A, true);
            statLabel.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
            statLabel.setMaxLines(2);
            statLabel.setIncludeFontPadding(false);
            statLabel.setLineSpacing(0, 0.98f);
            statLabel.setEllipsize(android.text.TextUtils.TruncateAt.END);
            statWords.addView(statLabel, lp(-1, -2, 0, 0, 0, 0));
            statCard.addView(statWords, new LinearLayout.LayoutParams(0, -1, 1f));

            statCard.setAlpha(0f);
            statCard.setTranslationY(dp(4));
            statCard.postDelayed(() -> statCard.animate().alpha(1f).translationY(0f).setDuration(200)
                    .setInterpolator(new android.view.animation.DecelerateInterpolator()).start(), statIndex * 40L);
            LinearLayout.LayoutParams statLp = new LinearLayout.LayoutParams(0, dp(62), 1f);
            statLp.setMargins(dp(3), 0, dp(3), 0);
            homeStats.addView(statCard, statLp);
        }
        root.addView(homeStats, lp(-1, -2, 0, 0, 0, 7));
        homeStats.setTag("home_stats");

        // Weekly activity: one clear goal line, compact progress track and seven day markers.
        int weeklyGoal = prefs.getInt("weekly_goal_minutes", 300);
        int weeklyDone = weeklyMinutesLast7Days();
        int weeklyPercent = weeklyGoal <= 0 ? 0 : Math.min(100, weeklyDone * 100 / weeklyGoal);
        LinearLayout weeklyCard = card();
        weeklyCard.setBackground(homePanel(PINK, 21, isDarkAppearance() ? 0.12f : 0.07f));
        weeklyCard.setElevation(0f);
        weeklyCard.setPadding(dp(14), dp(12), dp(14), dp(11));
        LinearLayout weeklyHead = new LinearLayout(this);
        weeklyHead.setGravity(Gravity.CENTER_VERTICAL);
        weeklyHead.addView(text("НЕДЕЛЬНАЯ ЦЕЛЬ", 12, PINK, true),
                new LinearLayout.LayoutParams(0, dp(20), 1f));
        weeklyHead.addView(text(weeklyPercent + "%", 13, PINK, true));
        weeklyCard.addView(weeklyHead, lp(-1, 20, 0, 0, 0, 2));
        addText(weeklyCard, weeklyDone + " из " + weeklyGoal + " минут", 17, DARK, true);
        ProgressBar weeklyBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        weeklyBar.setMax(100);
        weeklyBar.setProgress(weeklyPercent);
        if (Build.VERSION.SDK_INT >= 21) {
            weeklyBar.setProgressTintList(android.content.res.ColorStateList.valueOf(PINK));
            weeklyBar.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(blendColors(PALE, BG, 0.28f)));
        }
        weeklyBar.setMinimumHeight(0);
        weeklyBar.setPadding(0, 0, 0, 0);
        weeklyCard.addView(weeklyBar, lp(-1, 7, 0, 5, 0, 3));
        int weeklyRemaining = Math.max(0, weeklyGoal - weeklyDone);
        ThemePalette weeklyPalette = ThemePalette.resolve(this, prefs);
        String weeklyMotivation = weeklyRemaining == 0
                ? "Цель недели выполнена — отличная работа! ♡"
                : "Осталось " + weeklyRemaining + " минут. Это всего "
                + ((weeklyRemaining + 9) / 10) + " дней по 10 минут в день!";
        TextView weeklyMotivationText = text(weeklyMotivation, 10, weeklyPalette.accent, false);
        weeklyMotivationText.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        weeklyCard.addView(weeklyMotivationText, lp(-1, -2, 0, 0, 0, 1));
        LinearLayout daysRow = new LinearLayout(this);
        daysRow.setOrientation(LinearLayout.HORIZONTAL);
        daysRow.setGravity(Gravity.CENTER_VERTICAL);
        Calendar weekDay = Calendar.getInstance(AppTime.zone());
        weekDay.setFirstDayOfWeek(Calendar.MONDAY);
        weekDay.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        SimpleDateFormat weekDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        String[] weekLabels = {"ПН", "ВТ", "СР", "ЧТ", "ПТ", "СБ", "ВС"};
        String todayDate = todayKey();
        for (int dayIndex = 0; dayIndex < 7; dayIndex++) {
            String dateKey = weekDateFormat.format(weekDay.getTime());
            int dayMinutes = studyMinutesForDate(dateKey);
            boolean isToday = todayDate.equals(dateKey);
            LinearLayout dayCell = new LinearLayout(this);
            dayCell.setOrientation(LinearLayout.VERTICAL);
            dayCell.setGravity(Gravity.CENTER);
            TextView dayName = text(weekLabels[dayIndex], 9, isToday ? PINK : MUTED, true);
            dayName.setGravity(Gravity.CENTER);
            dayCell.addView(dayName, lp(-1, 14, 0, 0, 0, 2));
            if (isToday) dayCell.setBackground(homePanel(PINK, 10, isDarkAppearance() ? 0.22f : 0.13f));
            TextView dayMark = text(dayMinutes > 0 ? "●" : "·",
                    dayMinutes > 0 ? 15 : 14, dayMinutes > 0 ? PINK : MUTED, true);
            dayMark.setGravity(Gravity.CENTER);
            dayCell.addView(dayMark, lp(-1, 18, 0, 0, 0, 0));
            TextView minutesLabel = text(dayMinutes > 0 ? dayMinutes + "м" : "—", 9, MUTED, false);
            minutesLabel.setGravity(Gravity.CENTER);
            dayCell.addView(minutesLabel, lp(-1, 13, 0, 0, 0, 0));
            daysRow.addView(dayCell, new LinearLayout.LayoutParams(0, dp(48), 1f));
            weekDay.add(Calendar.DAY_OF_YEAR, 1);
        }
        weeklyCard.addView(daysRow, lp(-1, 48, 0, 3, 0, 0));
        ComposeView weeklyCompose = new ComposeView(this);
        HomeScreenKt.setHomeContent(
                weeklyCompose,
                overall,
                completedTopics,
                totalTopics,
                weeklyDone,
                weeklyGoal,
                isDarkAppearance(),
                false,
                true,
                () -> { },
                () -> showSettings()
        );
        root.addView(weeklyCompose, lp(-1, -2, 0, 0, 0, 8));
        weeklyCompose.setTag("home_weekly");
        weeklyCard.setTag("home_weekly");

        LinearLayout aiCard = card();
        aiCard.setOrientation(LinearLayout.HORIZONTAL);
        aiCard.setGravity(Gravity.CENTER_VERTICAL);
        aiCard.setPadding(dp(12), dp(6), dp(12), dp(6));
        aiCard.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{0xFFE8DDF8,0xFFDCCBF1,0xFFEDE4FB}));
        ((GradientDrawable)aiCard.getBackground()).setCornerRadius(dp(20));
        aiCard.setElevation(0f);
        TextView aiIcon = text("✧", 28, isDarkAppearance()?blendColors(PINK,Color.WHITE,0.30f):PINK, true);
        aiIcon.setGravity(Gravity.CENTER);
        aiCard.addView(aiIcon, lp(34, 36, 0, 0, 7, 0));
        LinearLayout aiWords = new LinearLayout(this);
        aiWords.setOrientation(LinearLayout.VERTICAL);
        addText(aiWords, "Есть вопросы по теме?", 15, DARK, true);
        addText(aiWords, "Спроси ИИ-помощника", 12, MUTED, false);
        aiCard.addView(aiWords, new LinearLayout.LayoutParams(0, -2, 1f));
        HomeAiRobotView aiRobot = new HomeAiRobotView(this);
        aiCard.addView(aiRobot,lp(60,54,3,0,0,0));
        aiCard.addView(text("›", 27, 0xFF8064B9, true));
        aiCard.setOnClickListener(v -> launchAiTutor());
        root.addView(aiCard, lp(-1, 62, 0, 0, 0, 7));aiCard.setTag("home_ai");

        addHomeFeatureGrid(root);


        LinearLayout reminder = card();
        reminder.setOrientation(LinearLayout.HORIZONTAL);
        reminder.setGravity(Gravity.CENTER_VERTICAL);
        reminder.setPadding(dp(12), dp(8), dp(12), dp(8));
        boolean darkReminder = isDarkAppearance();
        GradientDrawable reminderGlass = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                darkReminder
                        ? new int[]{0xFF302A43, 0xFF292438}
                        : new int[]{0xFFF1ECFA, 0xFFEDE7F7});
        reminderGlass.setCornerRadius(dp(17));
        reminderGlass.setStroke(Math.max(1, dp(1)), darkReminder ? 0x445E5278 : 0x1AD2C7E5);
        reminder.setBackground(reminderGlass);
        LinearLayout reminderWords = new LinearLayout(this);
        reminderWords.setOrientation(LinearLayout.VERTICAL);
        addText(reminderWords, "НАПОМИНАНИЯ", 10, isDarkAppearance()?0xFFD9C9FF:0xFF8068A8, true);
        addText(reminderWords, reminderSummary(), 12, DARK, false);
        reminder.addView(reminderWords, new LinearLayout.LayoutParams(0, -2, 1f));
        reminder.addView(text("›", 22, isDarkAppearance()?0xFFD9C9FF:0xFF8068A8, true), lp(24, 28, 2, 0, 0, 0));
        reminder.setOnClickListener(v -> showReminderSettings());
        root.addView(reminder, lp(-1, 56, 0, 2, 0, 1));reminder.setTag("home_reminders");

        TextView made = text("Сделано с любовью ♡", 11, DARK, false);
        made.setGravity(Gravity.CENTER);
        root.addView(made, lp(-1, 24, 0, 2, 0, 0));
        reorderHomeBlocks();
        applyHomeBlockVisibility();
        animateHomeCascade();
    }

    private void addHomeFeatureGrid(LinearLayout parent){
        String[] titles={"Атмосфера","Планер","Награды","Напарник","Викторина"};
        String[] accessibilityTitles={"Атмосфера","Планировщик","Достижения","Напарник","Викторина"};
        String[] details={"Настройся на учёбу","Планируй свой день","Отмечай свои победы","Учитесь вместе","Проверь свои знания"};
        int[] iconColors={0xFF647CE8,0xFF4298D2,0xFFD69A32,0xFF38A99A,0xFF9270D9};
        Runnable[] actions={this::showAtmosphere,this::showPlanner,this::showAchievements,this::showStudyBuddy,this::showQuizHub};
        LinearLayout quickAccessGroup=new LinearLayout(this);
        quickAccessGroup.setOrientation(LinearLayout.VERTICAL);
        TextView quickAccessTitle=text(translate("БЫСТРЫЙ ДОСТУП"),10,MUTED,true);
        quickAccessTitle.setLetterSpacing(0.08f);
        quickAccessTitle.setPadding(dp(2),0,0,0);
        quickAccessGroup.addView(quickAccessTitle,lp(-1,18,0,0,0,2));
        LinearLayout row=new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setClipChildren(false);
        row.setClipToPadding(false);
        for(int index=0;index<5;index++){
            LinearLayout tile=card();
            tile.setOrientation(LinearLayout.VERTICAL);
            tile.setGravity(Gravity.CENTER);
            tile.setPadding(dp(1),dp(5),dp(1),dp(4));
            tile.setBackground(homePanel(0xFFB9A5E8,14,isDarkAppearance()?0.16f:0.085f));
            tile.setElevation(dp(2));
            tile.setClipToOutline(true);

            // Цветная объёмная иллюстрация вместо стандартной белой пиктограммы.
            HomeFeatureArtView featureArt=new HomeFeatureArtView(this,index+1);
            featureArt.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
            LinearLayout.LayoutParams iconArtLp=lp(52,52,0,0,0,2);
            iconArtLp.gravity=Gravity.CENTER_HORIZONTAL;
            tile.addView(featureArt,iconArtLp);

            TextView title=text(titles[index],9,DARK,true);
            title.setGravity(Gravity.CENTER);
            title.setMaxLines(2);
            title.setMinLines(2);
            title.setEllipsize(android.text.TextUtils.TruncateAt.END);
            title.setIncludeFontPadding(false);
            title.setLineSpacing(0,0.95f);
            tile.addView(title,new LinearLayout.LayoutParams(-1,dp(26)));

            tile.setContentDescription(accessibilityTitles[index]+". "+details[index]);
            tile.setFocusable(true);
            final Runnable featureAction=actions[index];
            tile.setOnClickListener(v->animateQuickAccessTap(tile,featureAction));
            LinearLayout.LayoutParams cardLp=new LinearLayout.LayoutParams(0,dp(84),1f);
            cardLp.setMargins(dp(1),0,dp(1),0);
            row.addView(tile,cardLp);
        }
        quickAccessGroup.addView(row,lp(-1,84,0,0,0,5));
        quickAccessGroup.setTag("home_emotions");
        parent.addView(quickAccessGroup,lp(-1,-2,0,0,0,3));
    }

    private int homeFeatureAccent(){return PINK;}

    /** Palette sample drawn directly to Canvas to bypass Android drawable tinting. */
    private class ThemeSwatchView extends View{
        private final int color;private final boolean selected;
        private final android.graphics.Paint p=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
        ThemeSwatchView(Context context,int color,boolean selected){super(context);this.color=color;this.selected=selected;}
        @Override protected void onDraw(android.graphics.Canvas canvas){
            super.onDraw(canvas);float cx=getWidth()/2f,cy=getHeight()/2f,r=Math.min(getWidth(),getHeight())*.46f;
            p.setStyle(android.graphics.Paint.Style.FILL);p.setColor(color);canvas.drawCircle(cx,cy,r,p);
            p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(dp(selected?2:1));p.setColor(selected?Color.WHITE:blendColors(color,Color.BLACK,0.12f));canvas.drawCircle(cx,cy,r,p);
            if(selected){p.setStyle(android.graphics.Paint.Style.FILL);p.setColor(onAccentTextColor(color));p.setTypeface(Typeface.create(Typeface.DEFAULT,Typeface.BOLD));p.setTextSize(dp(15));p.setTextAlign(android.graphics.Paint.Align.CENTER);canvas.drawText("✓",cx,cy-(p.ascent()+p.descent())/2f,p);}
        }
    }

    private static class HomeAiRobotView extends View {
        private final android.graphics.Paint p = new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
        HomeAiRobotView(Context c){super(c);setLayerType(View.LAYER_TYPE_SOFTWARE,null);setContentDescription("Милый фиолетовый робот-помощник");}
        @Override protected void onDraw(android.graphics.Canvas c){
            super.onDraw(c);
            float sx=getWidth()/82f, sy=getHeight()/76f;
            c.save();c.scale(sx,sy);
            p.setStyle(android.graphics.Paint.Style.FILL);p.setShader(null);
            p.setColor(0x33745AA8);p.setShadowLayer(5,0,3,0x44745AA8);c.drawOval(13,65,69,73,p);p.clearShadowLayer();
            p.setColor(0xFFBCA7EB);c.drawRoundRect(8,25,19,53,6,6,p);c.drawRoundRect(63,25,74,53,6,6,p);
            p.setShader(new android.graphics.LinearGradient(18,8,62,61,0xFFFDFBFF,0xFFB9A5E8,android.graphics.Shader.TileMode.CLAMP));
            p.setShadowLayer(5,0,3,0x44705AA6);c.drawRoundRect(13,15,69,65,16,16,p);p.setShader(null);p.clearShadowLayer();
            p.setColor(0xFF8E73CB);c.drawRoundRect(28,5,54,20,7,7,p);
            p.setColor(0xFFBDA8EB);c.drawRoundRect(30,3,52,17,6,6,p);
            p.setColor(0xFF8064BD);c.drawCircle(41,2.5f,3,p);p.setColor(0xFFE9DFFF);c.drawCircle(41,2.5f,1.4f,p);
            p.setShader(new android.graphics.LinearGradient(19,24,62,57,0xFF26365D,0xFF101B3B,android.graphics.Shader.TileMode.CLAMP));
            c.drawRoundRect(19,25,63,54,10,10,p);p.setShader(null);
            p.setColor(0xFF79E6F2);p.setShadowLayer(3,0,0,0xAA79E6F2);
            c.drawOval(28,34,34,40,p);c.drawOval(48,34,54,40,p);p.clearShadowLayer();
            p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(2.2f);p.setStrokeCap(android.graphics.Paint.Cap.ROUND);
            p.setColor(0xFF79E6F2);c.drawArc(35,39,47,49,15,150,false,p);p.setStyle(android.graphics.Paint.Style.FILL);
            p.setColor(0xFFFFD98A);c.drawCircle(12,17,2,p);c.drawCircle(70,12,1.8f,p);
            c.restore();
        }
    }

    private class HomeFeatureArtView extends View {
        private final android.graphics.Paint paint = new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
        private final android.graphics.Path path = new android.graphics.Path();
        private final int kind;
        HomeFeatureArtView(Context context, int kind) {
            super(context);
            this.kind = kind;
            setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        }
        private void gradientShape(android.graphics.Canvas c, android.graphics.Path shape, int top, int bottom) {
            paint.reset();
            paint.setAntiAlias(true);
            paint.setStyle(android.graphics.Paint.Style.FILL);
            paint.setShader(new android.graphics.LinearGradient(0, 0, 0, 64, top, bottom, android.graphics.Shader.TileMode.CLAMP));
            paint.setShadowLayer(4.5f, 0, 3f, 0x3A5C4A91);
            c.drawPath(shape, paint);
            paint.clearShadowLayer();
            paint.setShader(null);
        }
        private void round(android.graphics.Canvas c, float l, float t, float r, float b, float radius, int top, int bottom) {
            paint.reset(); paint.setAntiAlias(true); paint.setStyle(android.graphics.Paint.Style.FILL);
            paint.setShader(new android.graphics.LinearGradient(l,t,r,b,top,bottom,android.graphics.Shader.TileMode.CLAMP));
            paint.setShadowLayer(4f,0,2.5f,0x335B4A8A); c.drawRoundRect(l,t,r,b,radius,radius,paint);
            paint.clearShadowLayer(); paint.setShader(null);
        }
        private void circle(android.graphics.Canvas c,float x,float y,float radius,int top,int bottom) {
            paint.reset(); paint.setAntiAlias(true); paint.setStyle(android.graphics.Paint.Style.FILL);
            paint.setShader(new android.graphics.LinearGradient(x-radius,y-radius,x+radius,y+radius,top,bottom,android.graphics.Shader.TileMode.CLAMP));
            paint.setShadowLayer(3.5f,0,2.5f,0x335B4A8A); c.drawCircle(x,y,radius,paint);
            paint.clearShadowLayer(); paint.setShader(null);
        }
        private void stroke(android.graphics.Canvas c,int color,float width) {
            paint.reset(); paint.setAntiAlias(true); paint.setStyle(android.graphics.Paint.Style.STROKE);
            paint.setStrokeWidth(width); paint.setStrokeCap(android.graphics.Paint.Cap.ROUND);
            paint.setStrokeJoin(android.graphics.Paint.Join.ROUND); paint.setColor(color);
        }
        @Override protected void onDraw(android.graphics.Canvas canvas) {
            super.onDraw(canvas);
            float w=getWidth(),h=getHeight(); if(w<=0||h<=0)return;
            canvas.save(); canvas.scale(w/64f,h/64f);
            if(kind==1) {
                path.reset(); path.moveTo(11,47); path.cubicTo(2,46,3,33,13,31);
                path.cubicTo(12,20,26,15,34,25); path.cubicTo(44,18,56,24,55,34);
                path.cubicTo(65,37,60,49,50,49); path.close();
                gradientShape(canvas,path,0xFFFDFDFF,0xFFB8A5F1);
                stroke(canvas,0xFF58BFEF,3.2f); canvas.drawArc(17,30,47,46,15,145,false,paint);
                canvas.drawArc(14,33,50,49,15,145,false,paint);
                circle(canvas,48,13,4,0xFFFFE89A,0xFFE9A93D);
                circle(canvas,17,18,2.5f,0xFFFFE89A,0xFFE9A93D);
            } else if(kind==2) {
                round(canvas,12,9,53,55,10,0xFFE9DFFF,0xFF8C70D4);
                round(canvas,17,14,49,49,7,0xFFC9B4F4,0xFF9275D9);
                round(canvas,37,8,46,26,3,0xFFFFE7A0,0xFFE6A63D);
                stroke(canvas,0xFFEEE8FF,2.2f); canvas.drawLine(24,29,39,29,paint); canvas.drawLine(24,36,35,36,paint);
                circle(canvas,43,43,9,0xFF9FE3FF,0xFF3999E5);
                stroke(canvas,0xFFFFFFFF,2.6f); path.reset(); path.moveTo(38,43); path.lineTo(42,47); path.lineTo(49,39); canvas.drawPath(path,paint);
            } else if(kind==3) {
                path.reset(); for(int i=0;i<10;i++){double a=-Math.PI/2+i*Math.PI/5;float r=i%2==0?22:10;float x=32+(float)Math.cos(a)*r,y=23+(float)Math.sin(a)*r;if(i==0)path.moveTo(x,y);else path.lineTo(x,y);}path.close();
                gradientShape(canvas,path,0xFFFFF3B8,0xFFE99B20);
                round(canvas,17,43,47,50,4,0xFFBBA2F1,0xFF8061C7);
                round(canvas,21,49,43,55,3,0xFFFFD978,0xFFD88B24);
                stroke(canvas,0xFFFFF0C0,2f); canvas.drawLine(23,16,28,12,paint); canvas.drawLine(36,12,41,16,paint);
            } else if(kind==4) {
                circle(canvas,25,29,17,0xFFE5D9FF,0xFF9C82E2);
                circle(canvas,43,35,15,0xFFD7F4FF,0xFF69B9ED);
                circle(canvas,20,28,1.5f,0xFF59427D,0xFF59427D); circle(canvas,30,28,1.5f,0xFF59427D,0xFF59427D);
                circle(canvas,40,34,1.4f,0xFF315E91,0xFF315E91); circle(canvas,47,34,1.4f,0xFF315E91,0xFF315E91);
                stroke(canvas,0xFF7156A9,1.8f); canvas.drawArc(21,28,30,36,15,150,false,paint);
                stroke(canvas,0xFF3D83B8,1.8f); canvas.drawArc(39,34,48,42,15,150,false,paint);
                circle(canvas,12,13,3,0xFFFFE4A0,0xFFE5A43C);
            } else {
                circle(canvas,30,30,24,0xFFF2EAFE,0xFF9B7CE0);
                paint.reset(); paint.setAntiAlias(true); paint.setColor(0xFFFFFFFF);
                paint.setTypeface(android.graphics.Typeface.create("sans-serif-rounded",android.graphics.Typeface.BOLD));
                paint.setTextSize(38); paint.setTextAlign(android.graphics.Paint.Align.CENTER); canvas.drawText("?",30,43,paint);
                circle(canvas,48,47,10,0xFFB6ECFF,0xFF3997E4);
                stroke(canvas,0xFFFFFFFF,2.4f); path.reset(); path.moveTo(43,47); path.lineTo(47,51); path.lineTo(54,43); canvas.drawPath(path,paint);
                circle(canvas,49,9,3,0xFFFFE8A4,0xFFE6A53D);
            }
                        // Тонкие блики поверх иллюстрации усиливают объём без изменения её размера.
            paint.reset();
            paint.setAntiAlias(true);
            paint.setStyle(android.graphics.Paint.Style.FILL);
            paint.setShader(new android.graphics.LinearGradient(12, 8, 36, 35,
                    0x66FFFFFF, 0x00FFFFFF, android.graphics.Shader.TileMode.CLAMP));
            canvas.drawOval(12, 8, 38, 29, paint);
            paint.setShader(null);
            paint.setColor(0x88FFFFFF);
            canvas.drawCircle(19, 13, 2.0f, paint);
            canvas.restore();
        }
    }
    private void reorderHomeBlocks(){
        if(root==null)return;String[] defaults={"mood","stats","weekly","ai","emotions","planner","reminders"};String saved=prefs.getString("home_block_order","mood,stats,weekly,ai,emotions,planner,reminders");List<String> order=new ArrayList<>();for(String key:saved.split(","))if(java.util.Arrays.asList(defaults).contains(key)&&!order.contains(key))order.add(key);for(String key:defaults)if(!order.contains(key))order.add(key);order.remove("reminders");order.add("reminders");Map<String,List<View>> groups=new LinkedHashMap<>();for(String key:defaults)groups.put(key,new ArrayList<View>());int first=-1;for(int i=0;i<root.getChildCount();i++){Object tag=root.getChildAt(i).getTag();if(tag instanceof String&&((String)tag).startsWith("home_")){String key=((String)tag).substring(5);if(groups.containsKey(key)){if(first<0)first=i;groups.get(key).add(root.getChildAt(i));}}}if(first<0)return;for(List<View> group:groups.values())for(View v:group)root.removeView(v);int at=Math.min(first,root.getChildCount());for(String key:order)for(View v:groups.get(key))root.addView(v,at++);
    }
    private void showHomeBlockOrderDialog(){
        final String[] keys={"mood","stats","weekly","ai","emotions","planner","reminders"};
        final String[] names={"Настроение","Статистика","Недельная цель","Карточка ИИ","Плитки эмоций","План на день","Напоминания"};
        final String[] prefKeys={"home_show_mood","home_show_stats","home_show_weekly","home_show_ai","home_show_emotions","home_show_planner","home_show_reminders"};
        List<String> order=new ArrayList<>();
        for(String key:prefs.getString("home_block_order","mood,stats,weekly,ai,emotions,planner,reminders").split(","))if(java.util.Arrays.asList(keys).contains(key)&&!order.contains(key))order.add(key);
        for(String key:keys)if(!order.contains(key))order.add(key);
        Map<String,Boolean> visibility=new HashMap<>();
        for(int i=0;i<keys.length;i++)visibility.put(keys[i],prefs.getBoolean(prefKeys[i],true));
        LinearLayout body=new LinearLayout(this);body.setOrientation(LinearLayout.VERTICAL);body.setPadding(dp(12),dp(8),dp(12),dp(8));
        android.app.AlertDialog dialog=new android.app.AlertDialog.Builder(dialogContext()).setTitle(translate("Блоки главного экрана")).setView(body).setNegativeButton("Закрыть",null).setPositiveButton("Сохранить",(d,w)->{
            SharedPreferences.Editor edit=prefs.edit().putString("home_block_order",android.text.TextUtils.join(",",order));
            for(int i=0;i<keys.length;i++)edit.putBoolean(prefKeys[i],visibility.get(keys[i]));
            edit.apply();showHome();
        }).create();
        Runnable[] render={null};
        render[0]=()->{
            body.removeAllViews();
            for(int i=0;i<order.size();i++){
                final int index=i;String key=order.get(i);int pos=java.util.Arrays.asList(keys).indexOf(key);
                LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.CENTER_VERTICAL);row.setPadding(0,dp(2),0,dp(2));
                TextView label=text(names[pos],13,DARK,true);row.addView(label,new LinearLayout.LayoutParams(0,dp(42),1f));
                android.widget.Switch toggle=new android.widget.Switch(this);toggle.setShowText(false);toggle.setChecked(visibility.get(key));
                if(Build.VERSION.SDK_INT>=21){toggle.setThumbTintList(new android.content.res.ColorStateList(new int[][]{new int[]{android.R.attr.state_checked},new int[]{}},new int[]{PINK,0xFFE3E3E8}));toggle.setTrackTintList(new android.content.res.ColorStateList(new int[][]{new int[]{android.R.attr.state_checked},new int[]{}},new int[]{0x66C97891,0x33777777}));}
                toggle.setOnCheckedChangeListener((button,checked)->visibility.put(key,checked));
                row.addView(toggle,lp(52,40,4,0,4,0));
                Button up=button("↑",false),down=button("↓",false);up.setEnabled(index>0);down.setEnabled(index<order.size()-1);
                row.addView(up,lp(34,38,2,0,2,0));row.addView(down,lp(34,38,2,0,0,0));
                up.setOnClickListener(v->{java.util.Collections.swap(order,index,index-1);render[0].run();});
                down.setOnClickListener(v->{java.util.Collections.swap(order,index,index+1);render[0].run();});
                body.addView(row,lp(-1,44,0,1,0,1));
            }
        };
        render[0].run();dialog.show();polishDialog(dialog);
    }
    private void applyHomeBlockVisibility(){
        if(root==null)return;
        String[] keys={"home_mood","home_stats","home_weekly","home_ai","home_emotions","home_planner","home_reminders"};
        String[] prefsKeys={"home_show_mood","home_show_stats","home_show_weekly","home_show_ai","home_show_emotions","home_show_planner","home_show_reminders"};
        for(int i=0;i<keys.length;i++)for(int j=0;j<root.getChildCount();j++){View child=root.getChildAt(j);if(keys[i].equals(child.getTag()))child.setVisibility(prefs.getBoolean(prefsKeys[i],true)?View.VISIBLE:View.GONE);}
    }

    // Endless arithmetic challenge. Best scores and unlocked awards are stored locally.
    private final Random quizRandom = new Random();
    private final Handler quizHandler = new Handler(Looper.getMainLooper());
    private Runnable quizTick;
    private boolean quizActive = false, quizTimed = true;
    private int quizDifficulty = 0, quizScore = 0, quizStreak = 0, quizBestStreak = 0, quizRoundCorrect = 0;
    private int quizAnswer = 0, quizSeconds = 15, quizLevel = 1;
    private String lastMathQuestionText="",lastMathExplanation="";
    private int lastMathUserAnswer=-1,lastMathCorrectAnswer=0;
    private long quizDeadline = 0L;
    private TextView quizTimerLabel, quizQuestionLabel, quizScoreLabel, quizLevelLabel, quizStreakLabel, quizFlameView;
    private ProgressBar quizTimerBar;
    private View quizTransitionOverlay;

    private int quizTimeForDifficulty() { return quizDifficulty == 0 ? 15 : quizDifficulty == 1 ? 10 : 6; }
    private int quizPointsForCorrectAnswer(){int difficultyBonus=quizDifficulty*2;int streakBonus=Math.min(8,Math.max(0,quizStreak-1));int speedBonus=quizTimed?(quizDifficulty+1):0;return 10+difficultyBonus+streakBonus+speedBonus;}
    private void animateQuizQuestionEntry(){if(root==null||prefs.getBoolean("reduce_motion",false))return;root.setAlpha(0f);root.setTranslationY(dp(7));root.animate().alpha(1f).translationY(0f).setDuration(210).setInterpolator(new android.view.animation.DecelerateInterpolator(1.5f)).start();}
    private void transitionQuizScreen(Runnable change){
        if(prefs.getBoolean("reduce_motion",false)){change.run();return;}
        android.view.View decor=getWindow()==null?null:getWindow().getDecorView();
        if(!(decor instanceof android.view.ViewGroup)){change.run();return;}
        android.view.ViewGroup host=(android.view.ViewGroup)decor;
        if(quizTransitionOverlay!=null){
            quizTransitionOverlay.animate().cancel();
            if(quizTransitionOverlay.getParent()==host)host.removeView(quizTransitionOverlay);
            quizTransitionOverlay=null;
        }
        View dim=new View(this);
        dim.setBackgroundColor(Color.BLACK);
        dim.setAlpha(0f);
        dim.setClickable(true);
        host.addView(dim,new android.view.ViewGroup.LayoutParams(-1,-1));
        quizTransitionOverlay=dim;
        dim.animate().alpha(0.13f).setDuration(95).setInterpolator(new android.view.animation.DecelerateInterpolator()).withEndAction(()->{
            change.run();
            dim.animate().alpha(0f).setDuration(145).setInterpolator(new android.view.animation.DecelerateInterpolator()).withEndAction(()->{
                if(dim.getParent()==host)host.removeView(dim);
                if(quizTransitionOverlay==dim)quizTransitionOverlay=null;
            }).start();
        }).start();
    }
    private void addQuizResultRecord(LinearLayout parent,String bestKey){int record=prefs.getInt(bestKey,0);LinearLayout panel=new LinearLayout(this);panel.setGravity(Gravity.CENTER_VERTICAL);panel.setPadding(dp(15),dp(11),dp(15),dp(11));panel.setBackground(shape(themeSurfaceColor(blendColors(PINK,BG,0.91f)),18,0));TextView medal=text("🏆",25,PINK,true);panel.addView(medal,lp(40,40,0,0,10,0));LinearLayout copy=new LinearLayout(this);copy.setOrientation(LinearLayout.VERTICAL);addText(copy,"ЛИЧНЫЙ РЕКОРД",9,PINK,true);addText(copy,record+" очков",19,DARK,true);panel.addView(copy,new LinearLayout.LayoutParams(0,-2,1f));TextView tag=text(record>0?"ЛУЧШИЙ":"ПЕРВЫЙ",9,PINK,true);panel.addView(tag);parent.addView(panel,lp(-1,-2,0,0,0,12));}
    private String quizDifficultyName() { return quizDifficulty == 0 ? "Лёгкая" : quizDifficulty == 1 ? "Средняя" : "Тяжёлая"; }
    private String quizModeName() { return quizTimed ? "С таймером" : "Без времени"; }

    private void showQuizHub() {
        stopQuizTimer();
        quizActive=false;
        currentScreen="math_quiz";
        base("Викторина","");

        int softAccent=themeSurfaceColor(blendColors(PINK,BG,0.90f));
        int softerAccent=themeSurfaceColor(blendColors(PINK,BG,0.94f));
        LinearLayout hero=new LinearLayout(this);
        hero.setOrientation(LinearLayout.HORIZONTAL);
        hero.setGravity(Gravity.CENTER_VERTICAL);
        hero.setPadding(dp(17),dp(13),dp(13),dp(13));
        hero.setBackground(shape(softAccent,22,0));
        LinearLayout heroText=new LinearLayout(this);
        heroText.setOrientation(LinearLayout.VERTICAL);
        addText(heroText,"ТВОЯ УЧЕБНАЯ ИГРА",10,PINK,true);
        addText(heroText,"Учись играя ✨",19,DARK,true);
        addText(heroText,"Выбирай предмет и\nоткрывай новые знания",12,MUTED,false);
        hero.addView(heroText,new LinearLayout.LayoutParams(0,-2,1f));
        TextView heroArt=text("📚",48,DARK,true);
        heroArt.setGravity(Gravity.CENTER);
        hero.addView(heroArt,lp(82,78,0,0,0,0));
        root.addView(hero,lp(-1,-2,0,0,0,14));

        addText(root,"ВЫБЕРИ ПРЕДМЕТ",11,PINK,true);
        LinearLayout tiles=new LinearLayout(this);
        tiles.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout math=quizSubjectTile("🧮","Математика","Примеры и уровни",themeSurfaceColor(blendColors(PINK,BG,0.88f)));
        LinearLayout english=quizSubjectTile("🇬🇧","Английский","Слова и перевод",themeSurfaceColor(blendColors(PINK,BG,0.88f)));
        LinearLayout.LayoutParams mlp=new LinearLayout.LayoutParams(0,dp(146),1f);
        mlp.setMargins(0,0,dp(5),0);tiles.addView(math,mlp);
        LinearLayout.LayoutParams elp=new LinearLayout.LayoutParams(0,dp(146),1f);
        elp.setMargins(dp(5),0,0,0);tiles.addView(english,elp);
        math.setOnClickListener(v->transitionQuizScreen(()->showMathQuiz()));
        english.setOnClickListener(v->transitionQuizScreen(()->showEnglishQuiz()));
        root.addView(tiles,lp(-1,-2,0,0,0,14));

        addText(root,"ТВОИ РЕЗУЛЬТАТЫ",11,PINK,true);
        LinearLayout stats=new LinearLayout(this);
        stats.setOrientation(LinearLayout.HORIZONTAL);
        stats.setGravity(Gravity.CENTER_VERTICAL);
        stats.setPadding(dp(14),dp(11),dp(14),dp(11));
        stats.setBackground(shape(softerAccent,18,0));
        TextView statsIcon=text("🏆",25,DARK,true);
        statsIcon.setGravity(Gravity.CENTER);
        stats.addView(statsIcon,lp(40,42,0,0,9,0));
        LinearLayout statsText=new LinearLayout(this);
        statsText.setOrientation(LinearLayout.VERTICAL);
        addText(statsText,"Математика  ·  "+prefs.getInt("quiz_best_score",0)+" очков",12,DARK,true);
        addText(statsText,"Английский  ·  "+prefs.getInt("english_quiz_best",0)+" очков",12,DARK,true);
        stats.addView(statsText,new LinearLayout.LayoutParams(0,-2,1f));
        root.addView(stats,lp(-1,-2,0,0,0,9));

    }

    private LinearLayout quizSubjectTile(String symbol,String name,String detail,int bgColor) {
        LinearLayout tile=new LinearLayout(this);
        tile.setOrientation(LinearLayout.VERTICAL);
        tile.setGravity(Gravity.CENTER);
        tile.setPadding(dp(9),dp(9),dp(9),dp(8));
        ThemePalette quizPalette=ThemePalette.resolve(this,prefs);
        GradientDrawable glassTile=(GradientDrawable)homePanel(bgColor,21,
                quizPalette.dark?0.18f:0.10f);
        if(Build.VERSION.SDK_INT>=21){
            tile.setBackground(new android.graphics.drawable.RippleDrawable(
                    android.content.res.ColorStateList.valueOf(
                            0x26000000|(quizPalette.accent&0x00FFFFFF)),
                    glassTile,shape(bgColor,21,0)));
            tile.setElevation(dp(3));
            tile.setClipToOutline(true);
        }else{
            tile.setBackground(glassTile);
        }
        TextView icon=text(symbol,35,DARK,true);
        icon.setGravity(Gravity.CENTER);
        tile.addView(icon,lp(-1,53,0,0,0,4));
        TextView title=text(name,15,DARK,true);
        title.setGravity(Gravity.CENTER);
        tile.addView(title,lp(-1,-2,0,0,0,3));
        TextView subtitle=text(detail,10,MUTED,false);
        subtitle.setGravity(Gravity.CENTER);
        tile.addView(subtitle,lp(-1,-2,0,0,0,5));
        return tile;
    }

    private int englishQuestionIndex=0,englishQuizScore=0,englishQuestionCount=0,englishBestStreak=0,englishRoundCorrect=0;
    private final List<Integer> englishQuestionOrder=new ArrayList<>();
    // Vocabulary data attribution: shamilfrontend/english-russian-dictionary; translations based on Wiktionary (CC BY-SA 3.0), with MyMemory fallback. Filtered for the quiz.
    private final String[][][] englishWords={
        {{"Apple","Яблоко"},{"Book","Книга"},{"Window","Окно"},{"Morning","Утро"},{"Friend","Друг"},{"Water","Вода"},{"School","Школа"},{"Happy","Счастливый"},{"Always","Всегда"},{"Garden","Сад"},{"Family","Семья"},{"Yellow","Жёлтый"},{"Small","Маленький"},{"Beautiful","Красивый"},{"Mother","Мама"},{"Quickly","Быстро"},{"Bread","Хлеб"},{"Winter","Зима"},{"Teacher","Учитель"},{"Journey","Путешествие"},{"Pencil","Карандаш"},{"River","Река"},{"Cloud","Облако"},{"Breakfast","Завтрак"},{"Market","Рынок"},{"Picture","Картина"},{"Listen","Слушать"},{"Answer","Ответ"},{"Carefully","Осторожно"},{"Cousin","Двоюродный брат или сестра"},{"Village","Деревня"},{"Thirsty","Хотеть пить"},{"Borrow","Брать взаймы"},{"Choose","Выбирать"},{"Quiet","Тихий"},{"Useful","Полезный"},{"Laugh","Смеяться"},{"Behind","Позади"},{"Between","Между"},{"Early","Рано"},{"Strong","Сильный"},{"Healthy","Здоровый"},{"Travel","Путешествовать"},{"Weather","Погода"},{"Promise","Обещание"},{"Build","Строить"},{"Forget","Забывать"},{"Carry","Нести"},{"Different","Разный"},{"Airport","Аэропорт"},{"Arrive","Прибывать"},{"Autumn","Осень"},{"Basket","Корзина"},{"Become","Становиться"},{"Begin","Начинать"},{"Bottle","Бутылка"},{"Bright","Яркий"},{"Calendar","Календарь"},{"Camera","Камера"},{"Care","Забота"},{"Catch","Ловить"},{"Ceiling","Потолок"},{"Change","Менять"},{"Circle","Круг"},{"Clean","Чистый"},{"Climb","Взбираться"},{"Corner","Угол"},{"Country","Страна"},{"Dance","Танцевать"},{"Daughter","Дочь"},{"Decide","Решать"},{"Delicious","Вкусный"},{"Dream","Мечта"},{"During","Во время"},{"Enough","Достаточно"},{"Enjoy","Наслаждаться"},{"Excited","Взволнованный"},{"Explain","Объяснять"},{"Famous","Известный"},{"Finish","Заканчивать"},{"Follow","Следовать"},{"Forest","Лес"},{"Friendly","Дружелюбный"},{"Future","Будущее"},{"Guess","Догадываться"},{"Happen","Случаться"},{"Invite","Приглашать"},{"Kitchen","Кухня"},{"Learn","Учить"},{"Message","Сообщение"},{"Neighbour","Сосед"},{"Outside","Снаружи"},{"Remember","Помнить"},{"Return","Возвращаться"},{"Season","Время года"},{"Share","Делиться"},{"Together","Вместе"},{"new","новый"},{"home","дом"},{"about","кругом, вокруг, повсюду"},{"page","страница"},{"search","искать, поискать, разыскивать, вести поиск"},{"free","свободный, вольный"},{"other","другой, иной"},{"information","информация, сообщение, сведение"},{"time","время"},{"site","местоположение, местонахождение, место, положение, участок"},{"their","их, ихний"},{"news","новость"},{"use","употребление, применение, использование"},{"see","видеть, увидеть"},{"only","единственный, единый"},{"contact","контакт, соприкосновение, прикосновение"},{"business","предприятие, бизнес, компания, фирма"},{"web","сеть, сетка"},{"now","сейчас, ныне"},{"help","помощь"},{"get","доставать, достать"},{"view","вид"},{"online","онлайн, онлайновый"},{"first","первый"},{"services","услуги"},{"these","эти"},{"click","щёлканье, щелчок"},{"like","нравиться, любить"},{"service","услуга"},{"find","находить, найти"},{"price","цена, стоимость"},{"date","дата"},{"back","задний, тыльный, хвостовой"},{"top","вершина, верх, верхушка"},{"list","список"},{"name","имя"},{"just","просто, только"},{"over","оконченный"},{"state","государство, держава, нация"},{"year","год"},{"day","день"},{"email","электронная почта, имейл, мейл"},{"world","мир, свет"},{"next","следующий, будущий"},{"used","используемый, использованный"},{"work","работа, труд"},{"last","последний, конечный, завершающий, заключительный"},{"products","товары"},{"music","музыка"},{"buy","покупать, купить"},{"data","данные, информация"},{"make","делать, сделать, изготавливать, изготовлять, изготовить"},{"product","продукт, товар"},{"system","система"},{"post","столб"},{"add","добавлять, добавить"},{"policy","политика, линия, курс"},{"number","число"},{"please","пожалуйста как вводное слово"},{"copyright","авторское право"},{"support","поддерживать, поддержать"},{"after","после, потом"},{"best","лучший, наилучший"},{"software","программное обеспечение, софтвер, ПО, софт"},{"jan","Январь"},{"good","хороший, добрый"},{"video","видео"},{"well","хорошо"},{"info","для сведения"},{"rights","прав"},{"public","общественный, общедоступный"},{"books","книг"},{"high","высокий"},{"through","через, сквозь"},{"links","ссылки"},{"review","пересмотр, повторение"},{"years","годы"},{"order","порядок"},{"privacy","секретность (информации), конфиденциальность"},{"items","предметы, элементы"},{"company","компания, фирма, общество, товарищество, предприятие, корпорация"},{"read","читать, прочитать"},{"group","группа, коллектив"},{"sex","пол"},{"user","потребитель, потребительница, клиент"},{"said","сказал"},{"set","класть, положить, ставить, поставить"},{"under","под, ниже"},{"general","общий"},{"research","исследование"},{"university","университет"},{"january","январь"},{"mail","почта"},{"full","полный, наполненный, заполненный, переполненный"},{"map","карта, план"},{"reviews","отзывы"},{"program","программа"},{"life","жизнь"},{"games","игры"},{"way","путь, дорога"},{"days","дни"},{"management","управление, менеджмент"},{"part","часть, доля"},{"great","великий, большой"},{"united","объединённый, соединённый"},{"hotel","гостиница, отель"},{"real","настоящий, истинный, действительный, реальный"},{"item","предмет, штука, вещь"},{"international","международный, интернациональный"},{"center","центра"},{"store","склад, хранилище"},{"comments","комментарии"},{"made","стали"},{"development","развитие"},{"report","сообщать, сообщить"},{"details","деталями"},{"line","выстилать, выстелить"},{"terms","условия (финансовые"},{"before","до, прежде, перед, пред"},{"hotels","гостиницы"},{"send","посылать, слать, послать, отправлять, отправить"},{"right","исправлять, исправить, поправлять, поправить"},{"type","тип, вид, род"},{"because","потому что"},{"local","местный, локальный"},{"those","те"},{"using","использование"},{"results","результаты"},{"office","служба, обряд"},{"education","образование, обучение, воспитание, просвещение"},{"national","национальный, народный, государственный"},{"car","колесное транспортное средство"},{"design","план, конструкция, дизайн, проект"},{"take","взятие"},{"posted","опубликовано"},{"internet","интернет"},{"address","ухаживание"},{"community","общность"},{"within","внутри"},{"states","состояний"},{"area","площадь"},{"want","хотеть, захотеть, желать, пожелать"},{"phone","телефон"},{"shipping","перевозка, доставка, отправка"},{"reserved","скрытный, сдержанный, замкнутый"},{"subject","подверженный, подлежащий"},{"forum","форум"},{"long","длинный"},{"based","основанный"},{"code","код"},{"show","показывать, показать"},{"even","ровный, гладкий, плоский"},{"black","чёрный"},{"check","проверка, контроль"},{"special","особый, особенный, специальный"},{"prices","цены"},{"website","веб-сайт, сайт, веб-страница"},{"index","указатель, индекс"},{"women","Женщины"},{"sign","признак"},{"file","дело, папка, досье, пачка, связка"},{"link","связь, соединение"},{"open","открытый"},{"today","сегодня"},{"technology","технология, техника"},{"case","дело, случай"},{"project","проект, план"},{"same","одинаковый, тот же, тот же самый"},{"pages","страницах"},{"version","версия, вариант"},{"section","сечение, разрез, отрезок, секция"},{"own","свой, собственный"},{"found","основывать, основать, учреждать, учредить"},{"sports","спорт"},{"house","вмещать"},{"related","связанный"},{"security","безопасность, надёжность"},{"county","графство"},{"american","американ"},{"photo","цены"},{"game","игра"},{"members","участники"},{"power","власть, влияние"},{"while","пока, в то время как"},{"network","сеть, сетка"},{"down","вниз, книзу"},{"computer","компьютер, ЭВМ"},{"systems","систем"},{"total","итог, сумма"},{"place","место"},{"end","конец, край"},{"following","следующий"},{"download","скачивание, скачка"},{"without","без, в отсутствие"},{"per","в"},{"access","доступ"},{"think","обдумывать, обдумать, размышлять, размыслить"},{"current","поток, течение"},{"posts","записей"},{"big","большой, великий, крупный"},{"media","медиа"},{"law","право, закон"},{"control","управлять, контролировать"},{"history","история"},{"pictures","изображения"},{"size","размер, величина, объём"},{"art","искусство, умение"},{"personal","личный, персональный"},{"since","с"},{"including","в том числе"},{"guide","гид, экскурсовод, проводник, проводница"},{"shop","рабочие"},{"directory","указатель, перечень, каталог, справочник"},{"board","доска"},{"white","белый"},{"text","текст"},{"rating","рейтинг"},{"rate","пропорция, отношение, курс, коэффициент, ставка"},{"government","правительство"},{"children","с рвотой"},{"usa","сша"},{"students","учащихся"},{"shopping","посещение магазина с целью совершения покупок"},{"account","счёт"},{"times","на"},{"sites","Знакомств"},{"level","ровный"},{"digital","пальцевой"},{"profile","профиль"},{"previous","предыдущий, прошлый"},{"form","форма, фигура"},{"events","события"},{"love","ноль"},{"old","старый"},{"john","нужник, сортир, толчок"},{"main","главный, основной"},{"call","звать, позвать, вызывать, вызвать, кликать"},{"hours","часы"},{"image","образ, изображение"},{"department","отдел, отделение"},{"title","титул, звание"},{"description","описание"},{"insurance","страховка"},{"another","другой"},{"property","имущество, собственность"},{"class","класс, разряд"},{"still","неподвижный"},{"money","деньги"},{"listing","объявление"},{"content","довольный"},{"private","частный, приватный, личный"},{"little","маленький, малый"},{"visit","посещать, посетить, навещать, навестить"},{"save","спасать, спасти"},{"tools","инструментов"},{"low","низкий"},{"reply","отвечать, ответить"},{"customer","клиент, покупатель, заказчик"},{"december","декабрьский"},{"compare","сравнивать, сравнить"},{"movies","кино"},{"include","включать, включить, присоединять, присоединить"},{"college","колледж"},{"value","ценность, стоимость"},{"article","статья"},{"man","мужчина, муж, мужик"},{"card","карта, козырь"},{"jobs","вакансии"},{"provide","обеспечивать, обеспечить"},{"food","еда, пища"},{"source","источник, исток, ключ, первоисточник"},{"author","автор, создатель, творец"},{"sale","продажа"},{"around","вокруг"},{"print","печатать, напечатать"},{"course","курс, направление"},{"job","работа, дело, задача, задание"},{"canada","канада"},{"process","процесс"},{"teen","подросток"},{"room","комната"},{"stock","инвентарь, ассортимент, запас"},{"training","тренировка, обучение, тренинг"},{"credit","верить, поверить, доверять, доверить"},{"point","пункт"},{"join","соединять, соединить, скреплять, скрепить, объединять, объединить"},{"science","наука"},{"men","люди"},{"categories","категории"},{"advanced","продвинутый, передовой"},{"sales","организация продаж"},{"look","смотреть, посмотреть, глядеть, поглядеть"},{"english","английским языком"},{"left","левый"},{"team","команда"},{"estate","имение"},{"box","букс, самшит"},{"conditions","условия"},{"select","отбирать"},{"photos","фото"},{"gay","весёлый, радостный, жизнерадостный"},{"thread","нить, нитка"},{"week","неделя"},{"category","категория"},{"note","знак"},{"live","жить, прожить"},{"large","большой, крупный"},{"gallery","галерея"},{"table","стол"},{"register","запись, регистр, опись"},{"however","однако, тем не менее"},{"june","июньский"},{"october","октябрьский"},{"november","ноябрьский"},{"library","библиотека"},{"really","действительно"},{"action","действие, поступок, акция, акт, деяние"},{"start","начало, старт"},{"series","серия, последовательность, ряд"},{"model","модель"},{"features","характеристики"},{"air","проветривать, проветрить"},{"industry","отрасль, промышленность"},{"plan","план, чертёж, схема"},{"human","человеческий, людской"},{"provided","предоставленное"},{"required","необходимости"},{"second","второй"},{"accessories","принадлежности"},{"cost","стоить"},{"movie","фильм, кинофильм, кинокартина, картина"},{"forums","форумы"},{"march","март"},{"september","сентябрьский"},{"better","лучше, лучший"},{"say","говорить, сказать"},{"questions","вопросов"},{"july","июльский"},{"medical","медицинский, врачебный"},{"test","проба, тест, испытание"},{"come","приходить, подходить"},{"server","сервер"},{"study","учить, изучать, исследовать, готовиться"},{"application","применение, приложение"},{"cart","телега, воз, повозка, арба"},{"staff","штат служащих"},{"articles","статьи(-ей)"},{"signal","сигнал"},{"feedback","отзыв, отклик, обратная связь, оценка, фидбэк"},{"again","опять, снова"},{"play","играть, поиграть, играться"},{"looking","поиск"},{"issues","вопросов"},{"april","апреля"},{"never","никогда"},{"users","пользователи"},{"complete","завершать, завершить, заканчивать, закончить"},{"street","улица"},{"topic","тема"},{"comment","комментировать"},{"financial","финансовый"},{"things","вещи"},{"working","действие, функционирование"},{"against","против"},{"standard","стандартный"},{"person","человек, личность, особа, персона, индивидуум"},{"below","под"},{"mobile","мобильный, подвижной, передвижной"},{"less","меньше, менее"},{"blog","блог"},{"party","вечеринка"},{"payment","платёж, оплата, плата, уплата, выплата"},{"equipment","оборудование, снаряжение"},{"login","логин"},{"student","студент, студентка, учащийся, учащаяся"},{"let","пускать, пустить, позволять, позволить"},{"programs","программы"},{"offers","предложениях"},{"legal","юридический, правовой"},{"above","над"},{"recent","недавний"},{"park","парк"},{"stores","магазины"},{"side","сторона, бок"},{"act","действие, акт, поступок, дело"},{"problem","проблема"},{"red","красный"},{"give","давать, дать, передавать, передать"},{"memory","память"},{"performance","выполнение, исполнение"},{"social","общительный"},{"august","август"},{"quote","цитата"},{"language","язык, речь"},{"story","рассказ, повесть, история"},{"sell","продавать, продать"},{"options","опции"},{"experience","опыт"},{"rates","тарифы"},{"create","создавать, создать, творить, сотворить"},{"key","ключ"},{"body","тело"},{"young","молодой"}},
        {{"Improve","Улучшать"},{"Knowledge","Знание"},{"Environment","Окружающая среда"},{"Careful","Осторожный"},{"Achievement","Достижение"},{"Decision","Решение"},{"Available","Доступный"},{"Describe","Описывать"},{"Opportunity","Возможность"},{"Reliable","Надёжный"},{"Suggest","Предлагать"},{"Successful","Успешный"},{"Behaviour","Поведение"},{"Discover","Открывать"},{"Consider","Рассматривать"},{"Purpose","Цель"},{"Require","Требовать"},{"Accurate","Точный"},{"Advice","Совет"},{"Avoid","Избегать"},{"Benefit","Польза"},{"Challenge","Испытание"},{"Confident","Уверенный"},{"Develop","Развивать"},{"Effective","Эффективный"},{"Effort","Усилие"},{"Encourage","Поощрять"},{"Essential","Необходимый"},{"Familiar","Знакомый"},{"Flexible","Гибкий"},{"Influence","Влияние"},{"Manage","Управлять"},{"Notice","Замечать"},{"Prevent","Предотвращать"},{"Reduce","Сокращать"},{"Similar","Похожий"},{"Specific","Конкретный"},{"Various","Различные"},{"Volunteer","Доброволец"},{"Waste","Тратить впустую"},{"Achieve","Достигать"},{"Appropriate","Подходящий"},{"Despite","Несмотря на"},{"Adapt","Адаптировать"},{"Admire","Восхищаться"},{"Advantage","Преимущество"},{"Afford","Позволить себе"},{"Analyze","Анализировать"},{"Announce","Объявлять"},{"Anxious","Тревожный"},{"Argument","Аргумент"},{"Arrange","Организовывать"},{"Attempt","Попытка"},{"Aware","Осведомлённый"},{"Balance","Баланс"},{"Blame","Винить"},{"Certain","Определённый"},{"Claim","Утверждать"},{"Communicate","Общаться"},{"Complex","Сложный"},{"Concern","Беспокойство"},{"Conclude","Делать вывод"},{"Conflict","Конфликт"},{"Consist","Состоять"},{"Consume","Потреблять"},{"Context","Контекст"},{"Convenient","Удобный"},{"Convince","Убеждать"},{"Curious","Любознательный"},{"Demand","Требовать"},{"Depend","Зависеть"},{"Determine","Определять"},{"Disadvantage","Недостаток"},{"Disappoint","Разочаровывать"},{"Efficient","Эффективный"},{"Establish","Создавать"},{"Estimate","Оценивать"},{"Expand","Расширять"},{"Expect","Ожидать"},{"Frequent","Частый"},{"Identify","Определять"},{"Ignore","Игнорировать"},{"Independent","Независимый"},{"Indicate","Указывать"},{"Maintain","Поддерживать"},{"Mention","Упоминать"},{"Occur","Происходить"},{"Participate","Участвовать"},{"Perform","Выполнять"},{"Recognize","Узнавать"},{"Recommend","Рекомендовать"},{"Respond","Отвечать"},{"Reveal","Раскрывать"},{"Schedule","Расписание"},{"Separate","Отдельный"},{"Solution","Решение"},{"Structure","Структура"},{"Suitable","Подходящий"},{"Suppose","Предполагать"},{"Survive","Выживать"},{"Treat","Обращаться"},{"Typical","Типичный"},{"miles","мили"},{"sound","здоровый, крепкий"},{"resource","ресурс, запас, средство"},{"present","нынешний, настоящий"},{"applications","отклики"},{"either","каждый"},{"ago","тому назад, назад"},{"document","документ"},{"word","слово"},{"works","работы"},{"material","материальный"},{"bill","счёт"},{"written","написанный, письменный"},{"federal","федеративный, союзный"},{"hosting","хостинг"},{"rules","правила"},{"final","выпускной"},{"adult","взрослый, взрослая"},{"tickets","тикеты"},{"thing","вещь, нечто, предмет"},{"centre","центр"},{"requirements","требованиям"},{"cheap","дешёвый, недорогой"},{"nude","голый, нагой, обнажённый"},{"kids","дети"},{"finance","финансы"},{"true","верный, истинный, правдивый"},{"minutes","протокол"},{"else","ещё"},{"mark","знак, отметка"},{"third","третий"},{"rock","горная порода"},{"gifts","Подарки"},{"europe","европа"},{"reading","чтение"},{"topics","темы"},{"tips","насадки статического давления"},{"plus","плюс"},{"auto","Автоматический режим"},{"cover","крышка"},{"usually","обычно"},{"edit","редакция, редактирование, правка"},{"videos","видео"},{"percent","процент"},{"fast","прочный, крепкий"},{"function","функция"},{"fact","факт"},{"unit","единица"},{"getting","приобретение, получение"},{"global","сферический"},{"tech","технический колледж, техническое училище"},{"meet","встречать, встретить"},{"far","далеко"},{"economic","экономический, хозяйственный"},{"player","игрок, играющий"},{"projects","проектов"},{"lyrics","лирические стихи, лирика"},{"often","часто"},{"subscribe","подписывать, подписать"},{"submit","подчиняться, подчиниться, покоряться, покориться"},{"germany","германия"},{"amount","количество, сумма"},{"watch","наручные часы, часы"},{"included","включены"},{"feel","чувствовать, трогать"},{"though","тем не менее, однако, всё-таки"},{"bank","банк"},{"risk","риск, опасность"},{"thanks","спасибо, благодарю"},{"everything","всё"},{"deals","купонов"},{"words","ссора"},{"production","производственная"},{"commercial","реклама"},{"weight","вес"},{"town","город"},{"heart","сердце"},{"advertising","реклама"},{"received","полученного"},{"treatment","обращение, обхождение"},{"newsletter","бюллетень, вестник"},{"archives","архивы"},{"points","стрелка"},{"magazine","журнал"},{"error","ошибка"},{"jun","чон"},{"girl","девочка, девушка"},{"currently","сейчас"},{"toys","игрушки"},{"registered","зарегистрированный"},{"clear","чистый, прозрачный"},{"golf","гольф"},{"receive","получать, получить"},{"domain","владение"},{"methods","измерения"},{"chapter","глава, раздел"},{"makes","делает"},{"protection","защита, охрана"},{"policies","политикой"},{"loan","заём, ссуда, кредит"},{"wide","широкий"},{"beauty","красота, прелесть, краса, лепота"},{"manager","менеджер, администратор, управляющий, заведующий"},{"india","Индия"},{"position","положение, позиция"},{"sort","тип, сорт, вид, род"},{"listings","объявления"},{"models","моделей"},{"known","известный"},{"half","половина, одна вторая чего-либо"},{"cases","случаях"},{"step","шаг"},{"florida","Флорида"},{"quick","быстрый"},{"none","никто"},{"wireless","беспроводный, беспроводной, беспроволочный"},{"license","лицензия, удостоверение, разрешение"},{"paul","Пол"},{"friday","пятницу"},{"lake","лак"},{"whole","целый, цельный, целостный, полный, весь"},{"annual","ежегодный, годичный, годовой"},{"published","опубликовали"},{"later","позже, позднее"},{"basic","основной, элементарный"},{"shows","представлен"},{"corporate","корпоративный"},{"google","гугление"},{"church","церковь (здание)"},{"method","галогенов"},{"purchase","покупка, закупка, купля"},{"customers","клиенты"},{"active","активный, деятельный"},{"response","ответ"},{"practice","практика, тренировка, упражнение"},{"hardware","металлические изделия"},{"figure","рисунок"},{"materials","сырья"},{"fire","клёвый"},{"holiday","праздник"},{"chat","разговаривать, болтать"},{"designed","предусмотрена"},{"along","вдоль"},{"among","среди, средь, между"},{"death","смерть, гибель, погибель, кончина"},{"writing","письменность, письмо"},{"speed","скорость"},{"countries","Страны"},{"loss","потеря, утеря, утрата, пропажа"},{"brand","головня, головешка"},{"discount","скидка, дисконт"},{"higher","высшем"},{"effects","последствия"},{"created","создан"},{"standards","стандарты"},{"oil","масло"},{"bit","удила"},{"political","политический"},{"increase","возрастать, возрасти, увеличиваться, увеличиться, расти, вырасти"},{"advertise","объявлять, информировать, извещать"},{"kingdom","королевство"},{"base","основа, фундамент, база, основание, базис"},{"near","близкий, ближний"},{"environmental","экологический"},{"thought","мысль, дума, идея"},{"stuff","добро, вещи, штуки"},{"french","французский"},{"storage","хранение, сохранение"},{"doing","поступок, деяние, действие, дело"},{"loans","займы"},{"shoes","обувь"},{"entry","вход, въезд"},{"stay","пребывание где-либо"},{"nature","природа"},{"orders","Клиентов"},{"availability","наличие"},{"africa","Африка"},{"summary","резюме, итог, конспект"},{"turn","вращаться, вертеться, поворачиваться, повернуться, крутиться"},{"mean","собираться, намереваться"},{"growth","рост"},{"notes","Пояснение"},{"agency","действие, воздействие"},{"king","король, царь, князь"},{"monday","понедельник"},{"european","европейских"},{"activity","деятельность, активность"},{"copy","копия, дубликат"},{"although","хотя, хоть и, хоть"},{"drug","лекарство"},{"western","западный"},{"income","доход, приход, прибыль, заработок, поступления"},{"force","сила"},{"employment","работа, занятие, служба"},{"overall","общий, всеобщий, полный, всеобъемлющий"},{"bay","залив, бухта"},{"commission","поручение, миссия"},{"package","пакет, свёрток"},{"contents","содержание, содержимое"},{"players","игроки"},{"engine","двигатель, мотор"},{"port","портвейн"},{"album","альбом"},{"regional","региональный"},{"stop","останавливаться, остановиться"},{"supplies","поставки"},{"started","Начато"},{"administration","администрация, управление, руководство"},{"bar","прут, стержень, брус"},{"institute","институт, учреждение, заведение"},{"views","представления"},{"plans","Просмотреть планы подписки"},{"double","двойной"},{"dog","преследовать"},{"screen","экран, ширма, заслон, завеса, перегородка"},{"exchange","обмен"},{"types","типы, виды"},{"soon","скоро, вскоре"},{"sponsored","спонсируемый"},{"lines","строки"},{"electronic","электронный"},{"continue","продолжать, продолжить"},{"across","через, поперёк"},{"benefits","Выгоды"},{"apply","прилагать, прикладывать, приложить"},{"someone","кто-то, кто-нибудь, некто, кто-либо, кое-кто"},{"held","принадлежащих"},{"anything","всё, что-нибудь"},{"printer","печатник, типограф"},{"condition","условие"},{"believe","верить, поверить"},{"organization","организация, организованность"},{"effect","эффект, результат, воздействие, влияние, следствие"},{"asked","написал"},{"mind","ум, разум, рассудок, интеллект"},{"sunday","воскресенье"},{"selection","выбор, отбор, селекция"},{"casino","казино, игорный дом"},{"lost","заблудиться"},{"menu","меню"},{"volume","объём"},{"cross","крест"},{"anyone","кто-нибудь, кто-либо (в вопросительных предложениях)"},{"mortgage","ипотека"},{"hope","надеяться, уповать"},{"corporation","корпорация"},{"wish","желание"},{"inside","внутренность"},{"mature","зрелый, взрослый, развитой"},{"role","роль"},{"rather","лучше, скорее"},{"weeks","недели"},{"addition","сложение, прибавление"},{"came","пришел"},{"supply","снабжать, снабдить, поставлять, поставить"},{"nothing","ничто, ничего"},{"executive","исполнительный"},{"running","подряд"},{"lower","нижний"},{"necessary","необходимый, нужный"},{"union","союз, соединение, объединение, слияние, уния"},{"jewelry","драгоценности"},{"clothing","одежда"},{"mon","щая"},{"particular","конкретный, отдельный, частный"},{"names","разделов"},{"homepage","главная страница"},{"hour","час"},{"gas","газ"},{"skills","навыки"},{"bush","куст, кустарник"},{"career","карьера"},{"military","военный, воинский, войсковой"},{"rental","аренда"},{"leave","оставлять, оставить"},{"teens","ЛИЦА ЮНОШЕСКОГО ВОЗРАСТА"},{"pre","обнаженный подросток"},{"huge","огромный, громадный, здоровенный"},{"sat","уд"},{"facilities","объекта"},{"zip","свист"},{"bid","приказывать, приказать"},{"kind","вид, разновидность, сорт, род, тип"},{"middle","середина, средина"},{"move","двигаться"},{"cable","трос, канат"},{"opportunities","возможности"},{"taking","принимаемый"},{"values","величина"},{"division","раздел, деление"},{"coming","наступление, приход"},{"tuesday","вторник"},{"object","объект, предмет, вещь"},{"lesbian","лесбийский, лесбиянский"},{"machine","машина, механизм"},{"logo","логотип, лого"},{"length","длина"},{"actually","действительно, вообще-то, на самом деле, фактически"},{"nice","милый, приятный, хороший"},{"score","счёт, результат, балл, счёты"},{"statistics","статистика"},{"client","клиент, клиентка, заказчик, заказчица"},{"returns","возвраты"},{"capital","капитал, состояние, богатство"},{"sample","образец, проба, экземпляр"},{"investment","инвестирование"},{"sent","отправлено"},{"shown","показанный"},{"saturday","суббота"},{"christmas","Рождество"},{"england","Англия"},{"culture","культура"},{"band","лента, тесьма, повязка, обод, обруч, полоска"},{"flash","вспыхивать, вспыхнуть"},{"lead","свинец"},{"choice","выбор"},{"starting","начало"},{"registration","регистрация"},{"fri","пят"},{"thursday","четверг"},{"courses","курсов"},{"consumer","потребитель, потребительница"},{"foreign","иностранный, зарубежный, иноземный, заграничный, чужеземный"},{"artist","художник, художница, артист, артистка"},{"channel","русло, ложе"},{"letter","буква"},{"mode","лад, тональность"},{"phones","телефонов"},{"ideas","Идеи"},{"wednesday","Среда"},{"fund","фонд, капитал"},{"summer","лето"},{"allow","позволять, позволить, разрешать, разрешить"},{"degree","диплом, степень"},{"contract","контракт, договор"},{"button","пуговица"},{"wed","жениться, пожениться"},{"homes","престарелых"},{"super","супер, превосходный, классный, потрясный"},{"male","мужской"},{"matter","материя"},{"custom","обычай, традиция"},{"almost","почти, почти что, словно"},{"asian","азиатский"},{"distribution","распространение, раздача, распределение, дистрибуция"},{"editor","редактор, редакторка"},{"industrial","промышленный, индустриальный, производственный"},{"cause","причина, основание"},{"potential","потенциал, задатки"},{"focus","фокус"},{"late","поздний"},{"fall","падать, упасть"},{"idea","идея"},{"female","женский"},{"responsible","ответственный"},{"communications","ОБМЕН ИНФОРМАЦИЕЙ"},{"win","побеждать, победить, побить, выигрывать, выиграть"},{"associated","Связанные"},{"thomas","Томас"},{"primary","первичный"},{"cancer","рак"},{"numbers","количество"},{"reason","причина"},{"tool","инструмент, орудие"},{"browser","веб-браузер, браузер"},{"spring","весна"},{"foundation","основание, учреждение"},{"documents","кументам"},{"communication","распространение, передача, сообщение"},{"feature","особенность, свойство, признак, черта"},{"bed","кровать"},{"comes","Комит"},{"police","полиция, милиция"},{"everyone","все, каждый, всякий"},{"approach","подходить, приближаться"},{"cameras","ые камеры"},{"brown","коричневый, бурый"},{"physical","физический, материальный"},{"operating","условия"},{"hill","холм, возвышенность"},{"maps","карты"},{"medicine","лекарство, медикамент"},{"deal","сделка, соглашение"},{"hold","держать"},{"ratings","рейтинги"},{"chicago","Чикаго"},{"forms","формы"},{"glass","стекло"},{"tue","вт"},{"smith","кузнец"},{"wanted","желаемый, требуемый, желанный, нужный"},{"developed","развитый"},{"thank","благодарить, поблагодарить"},{"safe","безопасный"},{"unique","уникальный, исключительный, единственный, неповторимый"},{"survey","опрос"},{"prior","предшествовавший, предшествующий, прежний"},{"telephone","телефон"}},
        {{"Consequently","Следовательно"},{"Nevertheless","Тем не менее"},{"Significant","Значительный"},{"Reluctant","Неохотный"},{"Assumption","Предположение"},{"Circumstance","Обстоятельство"},{"Distinguish","Различать"},{"Comprehensive","Всесторонний"},{"Inevitable","Неизбежный"},{"Furthermore","Кроме того"},{"Contribution","Вклад"},{"Emphasize","Подчёркивать"},{"Evidence","Доказательство"},{"Enhance","Улучшать"},{"Ambiguous","Неоднозначный"},{"Anticipate","Предвидеть"},{"Coherent","Связный"},{"Consecutive","Последовательный"},{"Contradict","Противоречить"},{"Convey","Передавать"},{"Credible","Заслуживающий доверия"},{"Deduce","Делать вывод"},{"Diminish","Уменьшать"},{"Elaborate","Подробный"},{"Empirical","Эмпирический"},{"Feasible","Осуществимый"},{"Fundamental","Фундаментальный"},{"Hypothesis","Гипотеза"},{"Imply","Подразумевать"},{"Indifferent","Равнодушный"},{"Justify","Обосновывать"},{"Notion","Понятие"},{"Obscure","Неясный"},{"Persist","Продолжать упорно"},{"Preliminary","Предварительный"},{"Profound","Глубокий"},{"Proportion","Пропорция"},{"Subsequent","Последующий"},{"Substantial","Значительный"},{"Tentative","Предварительный"},{"Transform","Преобразовывать"},{"Undermine","Подрывать"},{"Valid","Обоснованный"},{"Whereas","В то время как"},{"Advocate","Выступать в поддержку"},{"Albeit","Хотя"},{"Allocate","Распределять"},{"Alter","Изменять"},{"Analogy","Аналогия"},{"Apparent","Очевидный"},{"Arbitrary","Произвольный"},{"Articulate","Чётко выражать"},{"Assert","Заявлять"},{"Bias","Предвзятость"},{"Cease","Прекращать"},{"Compile","Составлять"},{"Conceive","Представлять"},{"Conclusive","Окончательный"},{"Consensus","Общее мнение"},{"Constrain","Ограничивать"},{"Contemporary","Современный"},{"Controversy","Спор"},{"Conventional","Традиционный"},{"Correlate","Соотноситься"},{"Criterion","Критерий"},{"Crucial","Крайне важный"},{"Deviate","Отклоняться"},{"Discrepancy","Несоответствие"},{"Discourse","Рассуждение"},{"Discriminate","Различать"},{"Eliminate","Устранять"},{"Exaggerate","Преувеличивать"},{"Exhibit","Демонстрировать"},{"Explicit","Явный"},{"Fluctuate","Колебаться"},{"Hierarchy","Иерархия"},{"Implement","Осуществлять"},{"Inherent","Неотъемлемый"},{"Interpret","Толковать"},{"Intervene","Вмешиваться"},{"Legitimate","Законный"},{"Magnitude","Величина"},{"Manipulate","Манипулировать"},{"Meticulous","Тщательный"},{"Obtain","Получать"},{"Paradox","Парадокс"},{"Precede","Предшествовать"},{"Predominant","Преобладающий"},{"Presume","Предполагать"},{"Rational","Рациональный"},{"Reinforce","Укреплять"},{"Resemble","Напоминать"},{"Restrict","Ограничивать"},{"Retain","Сохранять"},{"Sufficient","Достаточный"},{"Sustain","Поддерживать"},{"Undertake","Предпринимать"},{"Unify","Объединять"},{"Utilize","Использовать"},{"Widespread","Широко распространённый"},{"respect","уважение, почтение"},{"unknown","неизвестный, незнакомый, неведомый"},{"specified","указано"},{"restaurant","ресторан"},{"trip","поездка, путешествие, экскурсия"},{"procedures","процедурами"},{"poor","бедный, нищий"},{"eyes","глаза"},{"relationship","отношение, взаимоотношение, взаимосвязь, касательство, связь"},{"workers","рабочих"},{"farm","ферма"},{"fucking","ебля, ебание"},{"georgia","Джорджия"},{"peace","мир, покой, спокойствие"},{"traditional","традиционный"},{"campus","кампус"},{"tom","кот"},{"showing","с отображением"},{"creative","созидательный, творческий"},{"coast","побережье, берег"},{"progress","продвижение"},{"funding","финансирование"},{"devices","устройств"},{"lord","хозяин"},{"grant","предоставлять, предоставить"},{"sub","суб"},{"agree","соглашаться, согласиться"},{"fiction","художественная литература, беллетристика, фикшен, фикшн"},{"hear","слышать, услышать"},{"sometimes","иногда, временами, порой, подчас"},{"watches","часы"},{"careers","карьера"},{"beyond","за, позади, дальше"},{"led","Светодиод"},{"museum","музей"},{"fan","веер"},{"transport","перевозить, перевезти"},{"interesting","интересный, занятный"},{"blogs","блоги"},{"wife","жена, супруга, жёнка"},{"evaluation","оценка, оценивание"},{"former","бывший, прежний, предыдущий"},{"hits","Просмотров"},{"zone","зона, пояс, район, полоса, область"},{"cat","кошка, кот"},{"galleries","галереи"},{"references","характеристика (отзыв)"},{"presented","представленный"},{"jack","домкрат"},{"flat","плоский, ровный, пологий"},{"flow","течение, поток"},{"agencies","агентства"},{"respective","соответствующий"},{"columbia","Колумбия"},{"setting","обстановка"},{"scale","шкала"},{"stand","стоять"},{"economy","экономия"},{"highest","высший, наивысший, высочайший"},{"helpful","полезный, призванный помочь, помогающий"},{"monthly","ежемесячный"},{"critical","придирчивый"},{"frame","формировать, составлять"},{"musical","музыкальный"},{"definition","определение, дефиниция"},{"secretary","секретарь"},{"angeles","Анджелес"},{"path","тропинка"},{"australian","Австралия"},{"employee","работник, работница, служащий, служащая, сотрудник, сотрудница"},{"chief","глава"},{"bottom","дно, низ"},{"magazines","Журналы"},{"packages","пакеты"},{"detail","деталь"},{"francisco","Франсиско"},{"changed","изменены"},{"pet","домашнее животное, любимец, питомец"},{"individuals","физические лица"},{"royal","царский, королевский"},{"switch","выключатель, переключатель, ключ"},{"largest","наибольший, крупнейший"},{"african","Африканский"},{"guy","парень"},{"titles","заголовки"},{"guidelines","руководящие принципы"},{"justice","справедливость"},{"connect","связывать, связать, соединять, соединить, подключать, подключить"},{"bible","библия"},{"applied","прикладной, практический"},{"weekly","еженедельный"},{"vol","объём"},{"installation","установка, инсталляция, монтаж"},{"described","описанный"},{"suite","свита"},{"vegas","Вегас"},{"square","квадрат"},{"attention","внимание, внимательность"},{"advance","продвигать, продвинуть"},{"skip","перескакивать"},{"diet","рацион, диета, питание, пища, стол, еда"},{"army","армия, войско, войска"},{"auction","аукцион"},{"gear","снаряжение"},{"lee","защита, укрытие"},{"difference","различие, отличие, разница"},{"allowed","дозволенный, разрешённый"},{"correct","правильный, верный, корректный"},{"nation","нация, народ"},{"selling","продажа"},{"lots","много"},{"piece","кусок, часть"},{"sheet","лист, листок"},{"firm","фирма"},{"regulations","правила, нормы"},{"elements","расследования"},{"species","вид"},{"jump","прыгать, прыгнуть, скакать, скакнуть"},{"cells","клетках"},{"module","модуль"},{"resort","курорт, здравница"},{"facility","возможность, благоприятное условие"},{"random","случайный, произвольный, выбранный наугад"},{"pricing","ценообразование"},{"dvds","ДВД"},{"certificate","документ, свидетельство, сертификат, удостоверение"},{"minister","священник"},{"motion","движение"},{"looks","наружность, внешность"},{"fashion","мода"},{"directions","направления"},{"visitors","посетители"},{"documentation","документация"},{"monitor","наставник"},{"trading","торговля"},{"calls","вызовы"},{"whose","чей"},{"coverage","охват, покрытие"},{"chance","возможность, шанс"},{"vision","зрение"},{"ending","завершение, окончание, конец"},{"clients","клиенты"},{"actions","задачи"},{"discuss","обсуждать, обсудить, дискутировать"},{"accept","принимать, принять, соглашаться, согласиться"},{"automotive","самоходный"},{"naked","голый, нагой, обнажённый"},{"goal","цель"},{"sold","количество"},{"wind","ветер"},{"clinical","клинический"},{"situation","ситуация, обстановка, положение"},{"sciences","науки"},{"markets","рынки"},{"lowest","нижайший, низший, самый низкий"},{"highly","высоко"},{"publishing","Издательство"},{"appear","появляться, появиться"},{"developing","развивающийся"},{"currency","валюта"},{"leather","кожа"},{"milf","большая добыча"},{"temperature","температура"},{"palm","ладонь"},{"announcements","уведомления"},{"patient","терпеливый"},{"actual","реальный, действительный, настоящий"},{"historical","исторический"},{"stone","камень"},{"bob","качаться, выныривать, вынырнуть"},{"commerce","торговля, коммерция"},{"ringtones","рингтоны"},{"perhaps","может быть"},{"difficult","трудный, тяжёлый, тяжкий, сложный"},{"scientific","научный"},{"satellite","сателлит, спутник"},{"fit","подходящий, соответствующий"},{"tests","испытаний"},{"accounts","учетные записи"},{"amateur","любитель, любительница"},{"pain","боль"},{"particularly","особенно, в частности"},{"factors","факторы"},{"coffee","кофе"},{"cum","с, совмещённый"},{"buyer","покупатель, покупательница"},{"cultural","культурный"},{"steve","Стив"},{"easily","свободно, удобно"},{"oral","ротовой, оральный"},{"ford","брод, переправа"},{"poster","постер, афиша"},{"edge","край, грань, кромка"},{"functional","функционировать, действовать, рабочий, работать"},{"root","корень, корни, коренья"},{"closed","закрытый, замкнутый"},{"ice","охлаждать"},{"pink","розовый"},{"zealand","Зеландия"},{"monitoring","мониторинг, контроль, надзор, наблюдение"},{"graduate","выпускник, выпускница, дипломант, дипломантка"},{"shot","выстрел"},{"architecture","архитектура"},{"initial","начальный, исходный, первоначальный, первичный, оригинальный"},{"label","ярлык, этикетка, наклейка, бирка, лейбл"},{"thinking","мышление"},{"llc","ООО"},{"sec","сек"},{"canon","канон, правило"},{"hardcore","неприличный"},{"league","лига, союз, объединение"},{"minute","минута"},{"bus","автобус"},{"provider","спонсор"},{"optional","дополнительно"},{"dictionary","словарь, лексикон"},{"manufacturing","производство, изготовление"},{"sections","секции"},{"chair","стул"},{"fishing","рыбалка"},{"phase","фаза"},{"fields","поля"},{"bag","сумка, мешок"},{"fantasy","фантазия, воображение, вымысел"},{"letters","переписка, корреспонденция (собрание писем)"},{"motor","мотор, двигатель"},{"professor","профессор, профессорша"},{"install","устанавливать, установить, инсталлировать, монтировать"},{"shirt","рубашка, сорочка"},{"apparel","одежда"},{"generally","вообще, широко"},{"continued","продолжение"},{"foot","нога, ступня, стопа"},{"mass","масса"},{"crime","преступление, злодеяние, злодейство"},{"count","считать, посчитать, счесть, сосчитать"},{"breast","грудь"},{"techniques","методы (технические приемы)"},{"johnson","Для анализа использовалось"},{"websites","веб-сайты"},{"religion","религия, вера, вероисповедание"},{"driving","движущий, приводной"},{"permission","разрешение, позволение"},{"surgery","операция"},{"patch","заплата, заплатка, латка"},{"heat","тепло, жар"},{"wild","дикий"},{"measures","вентиляцией"},{"generation","создание, генерирование, формирование"},{"miss","промах"},{"chemical","химический"},{"doctor","доктор, докторша"},{"task","задание, задача, работа"},{"brought","принес"},{"nor","ни"},{"component","компонент, составная часть"},{"enable","уполномочивать"},{"bug","клоп"},{"santa","Санта-Клаус"},{"mid","середина сайта"},{"guarantee","гарантия, порука, поручительство"},{"leader","лидер"},{"diamond","алмаз"},{"israel","Израиль"},{"processes","процессы"},{"soft","мягкий"},{"servers","серверы и"},{"alone","один, сам"},{"meetings","совещание"},{"seconds","секунды"},{"jones","жаждать, желать"},{"arizona","Аризона"},{"keyword","ключевое слово"},{"interests","участия"},{"flight","полёт"},{"congress","конгресс, съезд"},{"fuel","топливо, горючее"},{"username","логин"},{"fuck","ебать"},{"produced","произведенный"},{"italian","итальянский"},{"paperback","в мягком переплёте, в мягкой обложке (о книге)"},{"classifieds","объявления"},{"wait","ждать, ожидать, выжидать, дожидаться"},{"supported","Евросоюза"},{"saint","святой, святая"},{"rose","роза, шиповник"},{"freedom","свобода, воля, вольность"},{"competition","соревнование"},{"creating","создание"},{"jim","Джим"},{"drugs","ветеринарные лекарства"},{"joint","совместный, объединённый"},{"premium","премиальный"},{"providers","провайдеры"},{"fresh","свежий"},{"attorney","юрист, юристка, адвокат"},{"upgrade","модернизация, апгрейд, обновление"},{"factor","фактор"},{"thousands","тысячи"},{"stream","ручей, речка, поток, речушка"},{"apartments","Апартаменты"},{"pick","кирка, кайло"},{"hearing","слышащий"},{"eastern","восточный"},{"auctions","Аукционы"},{"therapy","терапия, лечение"},{"entries","записи"},{"dates","даты"},{"signed","подписанный"},{"upper","верхний"},{"administrative","административный"},{"serious","серьёзный"},{"prime","первичный, первый"},{"limit","предел, лимит, граница, ограничение"},{"began","начало"},{"louis","Луис"},{"steps","этапов"},{"errors","ошибок"},{"shops","магазины"},{"bondage","рабство, неволя"},{"del","от"},{"efforts","усилиям НКО"},{"informed","информированный"},{"thoughts","ваши мысли"},{"creek","бухточка, бухта, залив"},{"quantity","количество"},{"urban","городской"},{"practices","практики, методы"},{"sorted","отсортировано"},{"reporting","предоставление отчета"},{"tours","туры"},{"platform","помост, подиум, платформа, эстрада"},{"load","груз"},{"affiliate","присоединяться, присоединиться"},{"labor","труд"},{"immediately","немедленно, тотчас, сию минуту"},{"admin","сисадмин"},{"nursing","сестринский"},{"defense","оборона, защита"},{"machines","машин"},{"designated","Назначенный"},{"tags","теги"},{"heavy","тяжёлый, тяжкий"},{"covered","покрытый, закрытый, прикрытый"},{"recovery","возврат"},{"guys","ребята"},{"integrated","интегрированный, объединённый, комплексный"},{"configuration","конфигурация"},{"cock","курок"},{"merchant","купец, торговец"},{"expert","экспертный"},{"universal","вселенский, космический"},{"protect","защищать, защитить, оберегать, беречь"},{"drop","капля"},{"solid","твёрдый"},{"presentation","представление, презентация"},{"languages","языки"},{"became","стало"},{"orange","апельсин"},{"compliance","согласие, соответствие"},{"vehicles","ТС"},{"theme","тема"},{"rich","богатый, состоятельный, зажиточный, обеспеченный, имущий"},{"marine","морской"},{"improvement","улучшение, усовершенствование, исправление, совершенствование"},{"guitar","гитара"},{"finding","обнаружения"},{"examples","примеры"},{"saying","пословица, поговорка, присказка, присловье"},{"spirit","душа, дух"},{"claims","ФОРМУЛА ИЗОБРЕТЕНИЯ"},{"porno","порнография, порнуха, порнушка, порно"},{"acceptance","получение"},{"strategies","Стратегии"},{"affairs","отдела"},{"intended","предполагаемый, намеченный"},{"goals","цели"},{"hire","нанимать"},{"election","выборы"},{"branch","ветвь, ветка"},{"charges","садок"},{"serve","подача"},{"affiliates","партнёры"},{"reasons","причин"},{"magic","волшебство, магия, колдовство"},{"mount","скакун"},{"smart","сообразительный, находчивый, понятливый, смышлёный"},{"talking","беседа, разговор"},{"ones","единицы"},{"latin","латинский язык"},{"multimedia","мультимедиа"},{"rank","ранг, звание"},{"computing","информатика"},{"element","элемент, звено, составная часть"},{"birth","роды, рождение"},{"virus","вирус"},{"abuse","злоупотребление"},{"interactive","интерактивный, взаимодействующий"},{"requests","запросы"}}
    };
    private void shuffleEnglishQuestionOrder(){
        englishQuestionOrder.clear();
        for(int i=0;i<englishWords[quizDifficulty].length;i++)englishQuestionOrder.add(i);
        java.util.Collections.shuffle(englishQuestionOrder,quizRandom);
    }

    private String englishReviewErrorKey(String word){
        return "english_review_errors_"+Integer.toHexString(word.toLowerCase(Locale.ROOT).hashCode());
    }

    private int englishReviewErrorCount(String word){
        return prefs.getInt(englishReviewErrorKey(word),0);
    }

    private String englishReviewDueKey(String word){
        return "english_review_due_"+Integer.toHexString(word.toLowerCase(Locale.ROOT).hashCode());
    }

    private String englishReviewStageKey(String word){
        return "english_review_stage_"+Integer.toHexString(word.toLowerCase(Locale.ROOT).hashCode());
    }

    private void saveEnglishReviewWord(String[] word){
        java.util.Set<String> saved=new java.util.HashSet<>(prefs.getStringSet("english_review_words",new java.util.HashSet<>()));
        java.util.Set<String> mastered=new java.util.HashSet<>(prefs.getStringSet("english_mastered_words",new java.util.HashSet<>()));
        String encoded=word[0]+"|||"+word[1];
        mastered.removeIf(item->item.split(java.util.regex.Pattern.quote("|||"),2)[0].equalsIgnoreCase(word[0]));
        int errors=englishReviewErrorCount(word[0]);
        SharedPreferences.Editor editor=prefs.edit().putInt(englishReviewErrorKey(word[0]),Math.min(99,errors+1));
        editor.putInt(englishReviewStageKey(word[0]),0);
        editor.putLong(englishReviewDueKey(word[0]),System.currentTimeMillis());
        saved.add(encoded);
        editor.putStringSet("english_review_words",saved).putStringSet("english_mastered_words",mastered).apply();
    }

    private void removeEnglishReviewWord(String encoded){
        java.util.Set<String> saved=new java.util.HashSet<>(prefs.getStringSet("english_review_words",new java.util.HashSet<>()));
        saved.remove(encoded);
        String[] pair=encoded.split(java.util.regex.Pattern.quote("|||"),2);
        SharedPreferences.Editor editor=prefs.edit().putStringSet("english_review_words",saved);
        if(pair.length==2){
            editor.remove(englishReviewErrorKey(pair[0]));
            editor.remove(englishReviewDueKey(pair[0]));
            editor.remove(englishReviewStageKey(pair[0]));
        }
        editor.apply();
    }

    private void scheduleEnglishReview(String encoded,boolean remembered){
        String[] pair=encoded.split(java.util.regex.Pattern.quote("|||"),2);
        if(pair.length!=2)return;
        String word=pair[0];
        SharedPreferences.Editor editor=prefs.edit();
        if(!remembered){
            int errors=englishReviewErrorCount(word);
            editor.putInt(englishReviewErrorKey(word),Math.min(99,errors+1));
            editor.putInt(englishReviewStageKey(word),0);
            editor.putLong(englishReviewDueKey(word),System.currentTimeMillis()+10L*60L*1000L);
        }else{
            int stage=prefs.getInt(englishReviewStageKey(word),0);
            if(stage>=4){
                java.util.Set<String> mastered=new java.util.HashSet<>(prefs.getStringSet("english_mastered_words",new java.util.HashSet<>()));
                mastered.add(encoded);
                prefs.edit().putStringSet("english_mastered_words",mastered).apply();
                removeEnglishReviewWord(encoded);
                showEnglishReview();
                return;
            }
            long[] intervals={1L,3L,7L,14L};
            editor.putInt(englishReviewStageKey(word),stage+1);
            editor.putLong(englishReviewDueKey(word),System.currentTimeMillis()+intervals[stage]*24L*60L*60L*1000L);
        }
        editor.apply();
        showEnglishReview();
    }

    private void showEnglishReview(){
        stopQuizTimer();quizActive=false;currentScreen="english_review";base("Повторение слов","Интервальное повторение помогает запоминать надолго");
        java.util.Set<String> saved=prefs.getStringSet("english_review_words",new java.util.HashSet<>());
        java.util.List<String> allWords=new java.util.ArrayList<>(saved);
        long now=System.currentTimeMillis();
        allWords.sort((left,right)->{
            String[] a=left.split(java.util.regex.Pattern.quote("|||"),2);
            String[] b=right.split(java.util.regex.Pattern.quote("|||"),2);
            int priority=Integer.compare(b.length==2?englishReviewErrorCount(b[0]):0,a.length==2?englishReviewErrorCount(a[0]):0);
            if(priority!=0)return priority;
            long ad=a.length==2?prefs.getLong(englishReviewDueKey(a[0]),0L):0L;
            long bd=b.length==2?prefs.getLong(englishReviewDueKey(b[0]),0L):0L;
            boolean aDue=ad<=now,bDue=bd<=now;
            if(aDue!=bDue)return aDue?-1:1;
            return Long.compare(ad,bd);
        });
        int dueCount=0;
        java.util.List<String> dueWords=new java.util.ArrayList<>();
        for(String encoded:allWords){
            String[] pair=encoded.split(java.util.regex.Pattern.quote("|||"),2);
            if(pair.length==2&&prefs.getLong(englishReviewDueKey(pair[0]),0L)<=now){dueCount++;dueWords.add(encoded);}
        }
        boolean showAll=prefs.getBoolean("english_review_show_all",false);
        java.util.List<String> words=showAll?allWords:dueWords;
        addText(root,"К ПОВТОРЕНИЮ · "+allWords.size()+"     СЕГОДНЯ · "+dueCount,12,PINK,true);
        if(!allWords.isEmpty()){
            Button filter=button(showAll?"Показывать только на сегодня":"Показать все слова · "+allWords.size(),false);
            filter.setOnClickListener(v->{prefs.edit().putBoolean("english_review_show_all",!showAll).apply();showEnglishReview();});
            root.addView(filter,lp(-1,38,0,5,0,8));
        }
        if(allWords.isEmpty()){
            LinearLayout empty=card();
            empty.setOrientation(LinearLayout.VERTICAL);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(dp(18),dp(20),dp(18),dp(18));
            addText(empty,"Пока нет слов для повторения",16,DARK,true);
            int mastered=prefs.getStringSet("english_mastered_words",new java.util.HashSet<>()).size();
            addText(empty,mastered>0
                    ?"Отличная работа! Все добавленные слова выучены. Новые слова появятся здесь после ошибок в тренировке."
                    :"Начни тренировку английского. Слова, в которых ошибёшься, автоматически попадут сюда.",
                    12,MUTED,false);
            Button start=button("Начать тренировку",false);
            start.setOnClickListener(v->showEnglishQuiz());
            empty.addView(start,lp(-1,42,0,12,0,0));
            root.addView(empty,lp(-1,-2,0,10,0,8));
        }else if(words.isEmpty()){
            LinearLayout empty=card();
            empty.setOrientation(LinearLayout.VERTICAL);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(dp(18),dp(20),dp(18),dp(18));
            addText(empty,"На сегодня всё!",16,DARK,true);
            addText(empty,"Новых слов для повторения пока нет. Можно вернуться, когда наступит следующий срок, или посмотреть весь список.",12,MUTED,false);
            Button all=button("Посмотреть все слова",false);
            all.setOnClickListener(v->{prefs.edit().putBoolean("english_review_show_all",true).apply();showEnglishReview();});
            empty.addView(all,lp(-1,42,0,12,0,0));
            root.addView(empty,lp(-1,-2,0,10,0,8));
        }
        for(String encoded:words){
            String[] pair=encoded.split(java.util.regex.Pattern.quote("|||"),2);if(pair.length!=2)continue;
            String word=pair[0];
            LinearLayout item=card();
            item.setOrientation(LinearLayout.VERTICAL);
            item.setGravity(Gravity.TOP);
            item.setPadding(dp(14),dp(10),dp(14),dp(10));
            TextView wordLabel=text(word,19,DARK,true);
            wordLabel.setVisibility(View.VISIBLE);
            item.addView(wordLabel,new LinearLayout.LayoutParams(-1,dp(27)));
            int errors=englishReviewErrorCount(word);
            long due=prefs.getLong(englishReviewDueKey(word),0L);
            String status=due<=now?"Пора повторить":"Следующее повторение: "+android.text.format.DateFormat.format("dd.MM",due);
            int stage=Math.max(0,Math.min(4,prefs.getInt(englishReviewStageKey(word),0)));
            TextView meta=text("Ошибки: "+errors+" · Этап: "+stage+"/4",11,MUTED,true);
            meta.setVisibility(View.VISIBLE);
            item.addView(meta,new LinearLayout.LayoutParams(-1,dp(20)));
            TextView dueLabel=text(status,10,MUTED,false);
            dueLabel.setVisibility(View.VISIBLE);
            item.addView(dueLabel,new LinearLayout.LayoutParams(-1,dp(19)));
            LinearLayout stages=new LinearLayout(this);
            stages.setOrientation(LinearLayout.HORIZONTAL);
            for(int step=0;step<4;step++){
                View segment=new View(this);
                segment.setBackground(shape(step<stage?PINK:PALE,4,0));
                LinearLayout.LayoutParams segmentParams=new LinearLayout.LayoutParams(0,dp(5),1f);
                if(step>0)segmentParams.leftMargin=dp(4);
                stages.addView(segment,segmentParams);
            }
            item.addView(stages,new LinearLayout.LayoutParams(-1,dp(5)));
            TextView translation=text(pair[1],13,DARK,false);
            translation.setVisibility(View.GONE);
            item.addView(translation,new LinearLayout.LayoutParams(-1,dp(22)));
            LinearLayout actions=new LinearLayout(this);
            actions.setOrientation(LinearLayout.HORIZONTAL);
            Button reveal=button("Показать",false);reveal.setTextSize(12);
            Button forgotten=button("Не помню",false);forgotten.setTextSize(11);forgotten.setVisibility(View.GONE);
            Button remembered=button("Помню",false);remembered.setTextSize(11);remembered.setVisibility(View.GONE);
            reveal.setOnClickListener(v->{translation.setVisibility(View.VISIBLE);reveal.setVisibility(View.GONE);forgotten.setVisibility(View.VISIBLE);remembered.setVisibility(View.VISIBLE);});
            forgotten.setOnClickListener(v->scheduleEnglishReview(encoded,false));
            remembered.setOnClickListener(v->scheduleEnglishReview(encoded,true));
            actions.addView(reveal,new LinearLayout.LayoutParams(0,dp(36),1f));
            actions.addView(forgotten,new LinearLayout.LayoutParams(0,dp(36),1f));
            actions.addView(remembered,new LinearLayout.LayoutParams(0,dp(36),1f));
            item.addView(actions,new LinearLayout.LayoutParams(-1,dp(36)));
            root.addView(item,lp(-1,157,0,0,0,8));
        }
        Button back=button("← К английскому",false);back.setOnClickListener(v->showEnglishQuiz());root.addView(back,lp(-1,44,0,10,0,0));
    }


    /** Soft lavender/blue ambient background with blurred radial color blooms. */
    private static final class EnglishAmbientDrawable extends android.graphics.drawable.Drawable {
        private final android.graphics.Paint p=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
        @Override public void draw(android.graphics.Canvas c){
            android.graphics.Rect b=getBounds();if(b.isEmpty())return;
            p.setShader(new android.graphics.LinearGradient(0,b.top,b.right,b.bottom,new int[]{0xFFF0E9FF,0xFFE5F0FF,0xFFF5ECFF,0xFFE9E8FF},null,android.graphics.Shader.TileMode.CLAMP));
            c.drawRect(b,p);p.setShader(null);
            p.setShader(new android.graphics.RadialGradient(b.width()*.12f,b.height()*.12f,b.width()*.48f,new int[]{0x88C4A5FF,0x44C4A5FF,0x00C4A5FF},null,android.graphics.Shader.TileMode.CLAMP));
            c.drawRect(b,p);
            p.setShader(new android.graphics.RadialGradient(b.width()*.9f,b.height()*.52f,b.width()*.52f,new int[]{0x7798D8FF,0x3398D8FF,0x0098D8FF},null,android.graphics.Shader.TileMode.CLAMP));
            c.drawRect(b,p);p.setShader(null);
        }
        @Override public void setAlpha(int alpha){} @Override public void setColorFilter(android.graphics.ColorFilter filter){}
        @Override public int getOpacity(){return android.graphics.PixelFormat.OPAQUE;}
    }

    /** Layered frosted-glass surface, drawn with lightweight Canvas primitives (API 23+). */
    private static final class EnglishGlassDrawable extends android.graphics.drawable.Drawable {
        private final android.graphics.Paint paint=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
        private final int topColor,bottomColor,edgeColor;
        private final float radius;
        EnglishGlassDrawable(int top,int bottom,float radius,int edge){this.topColor=top;this.bottomColor=bottom;this.radius=radius;this.edgeColor=edge;paint.setDither(true);}
        @Override public void draw(android.graphics.Canvas canvas){
            android.graphics.Rect b=getBounds();if(b.isEmpty())return;
            android.graphics.RectF r=new android.graphics.RectF(b.left+1,b.top+1,b.right-1,b.bottom-1);
            paint.setStyle(android.graphics.Paint.Style.FILL);paint.setShader(new android.graphics.LinearGradient(r.left,r.top,r.right,r.bottom,topColor,bottomColor,android.graphics.Shader.TileMode.CLAMP));
            canvas.drawRoundRect(r,radius,radius,paint);paint.setShader(null);
            android.graphics.Path top=new android.graphics.Path();float cut=r.top+r.height()*0.48f;
            top.moveTo(r.left+radius,r.top);top.lineTo(r.right-radius,r.top);top.quadTo(r.right,r.top,r.right,r.top+radius);
            top.lineTo(r.right,cut);top.quadTo(r.centerX(),cut+radius*0.16f,r.left,cut);top.lineTo(r.left,r.top+radius);top.quadTo(r.left,r.top,r.left+radius,r.top);top.close();
            paint.setShader(new android.graphics.LinearGradient(0,r.top,0,cut,0xBFFFFFFF,0x12FFFFFF,android.graphics.Shader.TileMode.CLAMP));canvas.drawPath(top,paint);paint.setShader(null);
            paint.setStyle(android.graphics.Paint.Style.STROKE);paint.setStrokeWidth(1.25f);paint.setColor(edgeColor);canvas.drawRoundRect(r,radius,radius,paint);
            android.graphics.RectF inner=new android.graphics.RectF(r.left+2,r.top+2,r.right-2,r.bottom-2);
            paint.setStrokeWidth(0.7f);paint.setColor(0xAFFFFFFF);canvas.drawRoundRect(inner,Math.max(2,radius-2),Math.max(2,radius-2),paint);
            paint.setStyle(android.graphics.Paint.Style.FILL);
            paint.setShader(new android.graphics.RadialGradient(r.left+r.width()*0.22f,r.top+r.height()*0.08f,Math.max(r.width(),r.height())*0.72f,new int[]{0x55FFFFFF,0x12FFFFFF,0x00FFFFFF},null,android.graphics.Shader.TileMode.CLAMP));
            canvas.drawRoundRect(r,radius,radius,paint);paint.setShader(null);
            paint.setColor(0x70FFFFFF);paint.setStrokeWidth(1.1f);paint.setStyle(android.graphics.Paint.Style.STROKE);
            canvas.drawLine(r.left+radius,r.top+1,r.right-radius,r.top+1,paint);
            paint.setStyle(android.graphics.Paint.Style.FILL);paint.setColor(Color.WHITE);
        }
        @Override public void setAlpha(int alpha){paint.setAlpha(alpha);invalidateSelf();}
        @Override public void setColorFilter(android.graphics.ColorFilter filter){paint.setColorFilter(filter);invalidateSelf();}
        @Override public int getOpacity(){return android.graphics.PixelFormat.TRANSLUCENT;}
    }

    /** Small glossy illustrated icons; no emoji glyphs or heavyweight 3D runtime. */
    private static final class EnglishPremiumIconView extends View {
        private final int type;
        private final android.graphics.Paint p=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
        private final android.graphics.Path path=new android.graphics.Path();
        EnglishPremiumIconView(Context c,int type){super(c);this.type=type;setContentDescription(new String[]{"Кубок","Росток","Молния","Пламя","Портфель","Повторить ошибки","Часы","Луна","Книги"}[Math.max(0,Math.min(8,type))]);}
        private void fill(android.graphics.Canvas c,int a,int b){p.setStyle(android.graphics.Paint.Style.FILL);p.setShader(new android.graphics.LinearGradient(12,8,48,54,a,b,android.graphics.Shader.TileMode.CLAMP));p.setShadowLayer(3,0,2,0x440E1648);c.drawPath(path,p);p.setShader(null);p.clearShadowLayer();}
        @Override protected void onDraw(android.graphics.Canvas c){
            super.onDraw(c);float scale=Math.min(getWidth(),getHeight())/64f;if(scale<=0)return;c.save();c.translate((getWidth()-64*scale)/2f,(getHeight()-64*scale)/2f);c.scale(scale,scale);
            p.setStyle(android.graphics.Paint.Style.FILL);p.setShader(new android.graphics.RadialGradient(25,17,48,new int[]{0xFFFFFFFF,0x88FFFFFF,0x08FFFFFF},null,android.graphics.Shader.TileMode.CLAMP));c.drawCircle(32,32,29,p);p.setShader(null);
            if(type==0)drawCup(c);else if(type==1)drawSprout(c);else if(type==2)drawBolt(c);else if(type==3)drawFlame(c);else if(type==4)drawBag(c);else if(type==5)drawRepeat(c);else if(type==6)drawClock(c);else if(type==7)drawMoon(c);else drawBooks(c);
            p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(1.2f);p.setColor(0xBFFFFFFF);c.drawArc(8,7,56,55,205,105,false,p);p.setStyle(android.graphics.Paint.Style.FILL);c.restore();
        }
        private void drawCup(android.graphics.Canvas c){
            p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(4);p.setStrokeCap(android.graphics.Paint.Cap.ROUND);p.setColor(0xFFE5A52F);c.drawArc(7,16,27,39,285,150,false,p);c.drawArc(37,16,57,39,105,150,false,p);
            path.reset();path.moveTo(17,10);path.lineTo(47,10);path.lineTo(44,28);path.cubicTo(42,38,37,42,32,42);path.cubicTo(25,42,20,37,19,28);path.close();fill(c,0xFFFFF2A5,0xFFC47A17);
            p.setColor(0xFFFFF8D8);c.drawRoundRect(22,13,26,29,2,2,p);p.setColor(0xFFFFE58C);c.drawCircle(32,24,3,p);
            p.setStyle(android.graphics.Paint.Style.FILL);p.setShader(new android.graphics.LinearGradient(0,42,0,55,0xFFFFE38A,0xFFB96D16,android.graphics.Shader.TileMode.CLAMP));c.drawRoundRect(28,40,36,49,2,2,p);c.drawRoundRect(20,49,44,55,3,3,p);p.setShader(null);
        }
        private void drawSprout(android.graphics.Canvas c){
            p.setColor(0xFF8B633A);c.drawRoundRect(29,29,35,54,3,3,p);
            path.reset();path.moveTo(31,35);path.cubicTo(9,34,9,13,28,15);path.cubicTo(38,19,36,29,31,35);path.close();fill(c,0xFFB7F3B9,0xFF278A68);
            path.reset();path.moveTo(33,34);path.cubicTo(32,13,49,8,54,20);path.cubicTo(55,31,43,36,33,34);path.close();fill(c,0xFFD5FFC9,0xFF3B9D72);
            p.setColor(0xAAFFFFFF);p.setStrokeWidth(1.7f);p.setStyle(android.graphics.Paint.Style.STROKE);c.drawLine(15,18,27,29,p);c.drawLine(47,16,36,29,p);p.setStyle(android.graphics.Paint.Style.FILL);
        }
        private void drawBolt(android.graphics.Canvas c){
            path.reset();path.moveTo(37,7);path.lineTo(16,35);path.lineTo(29,35);path.lineTo(24,57);path.lineTo(49,26);path.lineTo(35,26);path.close();fill(c,0xFFFFFFB7,0xFF8552E8);
            p.setColor(0xDFFFFFFF);p.setStrokeWidth(2);p.setStyle(android.graphics.Paint.Style.STROKE);c.drawLine(34,13,23,31,p);p.setStyle(android.graphics.Paint.Style.FILL);
        }
        private void drawFlame(android.graphics.Canvas c){
            path.reset();path.moveTo(32,56);path.cubicTo(9,50,17,29,29,15);path.cubicTo(28,26,37,25,36,7);path.cubicTo(55,27,53,48,32,56);path.close();fill(c,0xFFFFE77A,0xFFE64C78);
            path.reset();path.moveTo(33,50);path.cubicTo(21,44,29,32,35,27);path.cubicTo(35,36,44,38,40,47);path.cubicTo(38,51,35,52,33,50);path.close();fill(c,0xFFFFF5C2,0xFFFF9A47);
        }
        private void drawBag(android.graphics.Canvas c){
            p.setShader(new android.graphics.LinearGradient(12,18,52,55,0xFFB7D8FF,0xFF6B75D8,android.graphics.Shader.TileMode.CLAMP));p.setShadowLayer(3,0,2,0x443D3C91);c.drawRoundRect(11,22,53,52,8,8,p);p.setShader(null);p.clearShadowLayer();
            p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(4);p.setStrokeCap(android.graphics.Paint.Cap.ROUND);p.setColor(0xFF6460BA);c.drawArc(21,9,43,34,185,170,false,p);p.setColor(0xFFFFFFFF);p.setStrokeWidth(1.5f);c.drawRoundRect(15,26,49,48,5,5,p);p.setStyle(android.graphics.Paint.Style.FILL);p.setColor(0xFFFFE9A6);c.drawRoundRect(27,30,37,36,2,2,p);
        }
        private void drawClock(android.graphics.Canvas c){
            p.setShader(new android.graphics.LinearGradient(13,10,51,54,0xFFFFFFFF,0xFFB9C9FF,android.graphics.Shader.TileMode.CLAMP));
            p.setShadowLayer(4,0,3,0x554D4A9B);c.drawCircle(32,32,23,p);p.setShader(null);p.clearShadowLayer();
            p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(2.2f);p.setColor(0xFF8273CF);c.drawCircle(32,32,23,p);
            p.setStrokeCap(android.graphics.Paint.Cap.ROUND);p.setStrokeWidth(3.5f);c.drawLine(32,32,32,18,p);c.drawLine(32,32,43,37,p);
            p.setStyle(android.graphics.Paint.Style.FILL);p.setColor(0xFFFFFFFF);c.drawCircle(32,32,3,p);
            p.setColor(0x99FFFFFF);c.drawCircle(23,18,5,p);
        }
        private void drawMoon(android.graphics.Canvas c){
            p.setShader(new android.graphics.LinearGradient(13,9,49,54,0xFFFFFFFF,0xFFB6A0F5,android.graphics.Shader.TileMode.CLAMP));
            p.setShadowLayer(5,1,3,0x665F48B2);
            path.reset();path.moveTo(43,10);path.cubicTo(22,11,13,29,22,45);path.cubicTo(31,59,52,50,55,34);path.cubicTo(45,39,32,30,35,18);path.cubicTo(36,14,39,11,43,10);path.close();c.drawPath(path,p);
            p.setShader(null);p.clearShadowLayer();p.setColor(0xAAFFFFFF);c.drawCircle(19,17,2,p);c.drawCircle(48,13,1.8f,p);
        }
        private void drawBooks(android.graphics.Canvas c){
            p.setShader(new android.graphics.LinearGradient(10,15,52,53,0xFFFFF5FF,0xFFB5A0EF,android.graphics.Shader.TileMode.CLAMP));
            p.setShadowLayer(4,0,3,0x554F3D91);
            c.save();c.rotate(-9,28,34);c.drawRoundRect(9,18,34,51,5,5,p);c.restore();
            p.setShader(new android.graphics.LinearGradient(25,11,56,52,0xFFFFFFFF,0xFF8C75D8,android.graphics.Shader.TileMode.CLAMP));
            c.drawRoundRect(29,13,54,49,5,5,p);p.setShader(null);p.clearShadowLayer();
            p.setColor(0xFFFFFFFF);p.setStrokeWidth(2);p.setStyle(android.graphics.Paint.Style.STROKE);
            c.drawLine(34,19,49,19,p);c.drawLine(34,24,47,24,p);p.setStyle(android.graphics.Paint.Style.FILL);
            p.setColor(0x66FFFFFF);c.drawRoundRect(13,22,17,46,2,2,p);
        }
        private void drawRepeat(android.graphics.Canvas c){
            p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(5);p.setStrokeCap(android.graphics.Paint.Cap.ROUND);p.setColor(0xFF8057D8);c.drawArc(12,12,52,52,205,250,false,p);
            path.reset();path.moveTo(12,13);path.lineTo(26,12);path.lineTo(19,25);path.close();p.setStyle(android.graphics.Paint.Style.FILL);p.setShader(new android.graphics.LinearGradient(12,12,25,25,0xFFD9C7FF,0xFF7550C9,android.graphics.Shader.TileMode.CLAMP));c.drawPath(path,p);p.setShader(null);
            p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(4);p.setColor(0xFFB79BEE);c.drawArc(20,20,48,48,20,190,false,p);p.setStyle(android.graphics.Paint.Style.FILL);
        }
    }

    private void showEnglishQuiz(){
        stopQuizTimer();quizActive=false;currentScreen="english_quiz";base("Английский","");
        // Screen-scoped Premium Glassmorphism: all changes stay inside English selection screen.
        GradientDrawable englishBackdrop=new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{0xFFF0E9FF,0xFFE3F0FF,0xFFF5ECFF,0xFFE8E8FF});
        root.setBackground(new EnglishAmbientDrawable());
        int glass=0xBFFFFFFF,ink=0xFF25205F,muted=0xFF66618F,purple=0xFF6935D8;
        int masteredCount=prefs.getStringSet("english_mastered_words",new java.util.HashSet<>()).size();
        int reviewCount=prefs.getStringSet("english_review_words",new java.util.HashSet<>()).size();

        // Dynamic personal record card (same preference keys and scoring data as before).
        int best=prefs.getInt("english_quiz_best",0),total=prefs.getInt("english_quiz_total_correct",0);
        int next=((best/50)+1)*50,progress=best%50;
        LinearLayout record=new LinearLayout(this);record.setOrientation(LinearLayout.VERTICAL);
        record.setPadding(dp(13),dp(10),dp(13),dp(9));
        record.setBackground(new EnglishGlassDrawable(0xFFD5F0FF,0xFFD8C8FF,dp(25),0xFFFFFFFF));
        record.setElevation(dp(8));record.setLayerType(View.LAYER_TYPE_SOFTWARE,null);
        LinearLayout recordHead=new LinearLayout(this);recordHead.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout recordLabels=new LinearLayout(this);recordLabels.setOrientation(LinearLayout.VERTICAL);
        TextView recordEyebrow=text("ЛИЧНЫЙ РЕКОРД",10,0xFF55518C,true);
        TextView recordTitle=text("Твой лучший результат",15,ink,true);
        recordLabels.addView(recordEyebrow);recordLabels.addView(recordTitle,lp(-1,-2,0,5,0,0));
        recordHead.addView(recordLabels,new LinearLayout.LayoutParams(0,-2,1f));
        LinearLayout scoreBadge=new LinearLayout(this);scoreBadge.setGravity(Gravity.CENTER);
        scoreBadge.setBackground(new EnglishGlassDrawable(0xFFFDFEFF,0xCDE4F1FF,dp(28),0xFFFFFFFF));scoreBadge.setElevation(dp(5));scoreBadge.setLayerType(View.LAYER_TYPE_SOFTWARE,null);
        TextView scoreValue=text(String.valueOf(best),28,0xFF29215F,true);scoreValue.setGravity(Gravity.CENTER);
        scoreBadge.addView(scoreValue,lp(82,54,0,0,0,0));
        EnglishPremiumIconView trophy=new EnglishPremiumIconView(this,0);
        recordHead.addView(scoreBadge,lp(-2,54,0,0,7,0));
        recordHead.addView(trophy,lp(58,58,0,0,0,0));record.addView(recordHead);
        TextView scoreMeta=text("Очков · "+total+" правильных ответов",10,ink,true);
        record.addView(scoreMeta,lp(-1,-2,0,7,0,0));
        ProgressBar recordBar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);
        recordBar.setMax(50);recordBar.setProgress(progress);
        GradientDrawable recordTrack=new GradientDrawable();recordTrack.setColor(0x75FFFFFF);recordTrack.setCornerRadius(dp(20));
        GradientDrawable recordFill=new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT,new int[]{0xFF5B37E8,0xFF9C57F5});recordFill.setCornerRadius(dp(20));
        android.graphics.drawable.LayerDrawable recordLayers=new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[]{
                recordTrack,new android.graphics.drawable.ClipDrawable(recordFill,Gravity.LEFT,android.graphics.drawable.ClipDrawable.HORIZONTAL)});
        recordLayers.setId(0,android.R.id.background);recordLayers.setId(1,android.R.id.progress);
        recordBar.setProgressDrawable(recordLayers);record.addView(recordBar,lp(-1,6,0,9,0,5));
        record.addView(text(best==0?"До первой отметки: 50 очков":"Для следующей отметки: "+(50-progress)+" очков    ·    цель: "+next,10,0xFF514B83,false));
        root.addView(record,lp(-1,-2,0,0,0,13));

        TextView wordStats=text("Выучено слов: "+masteredCount+"    ·    К повторению: "+reviewCount,12,0xFF514D83,true);
        root.addView(wordStats,lp(-1,-2,0,0,0,8));
        LinearLayout reviewButton=new LinearLayout(this);reviewButton.setGravity(Gravity.CENTER);
        reviewButton.setOrientation(LinearLayout.HORIZONTAL);
        reviewButton.setPadding(dp(12),0,dp(12),0);
        reviewButton.setBackground(new EnglishGlassDrawable(0xFFFDFBFF,0xD8E6DCFF,dp(25),0xFFB69AEF));
        reviewButton.setElevation(dp(5));reviewButton.setLayerType(View.LAYER_TYPE_SOFTWARE,null);
        EnglishPremiumIconView repeatIcon=new EnglishPremiumIconView(this,5);
        reviewButton.addView(repeatIcon,lp(34,34,0,0,7,0));
        reviewButton.addView(text("Повторить ошибки · "+reviewCount,14,purple,true));
        reviewButton.setOnClickListener(v->showEnglishReview());applyPressFeedback(reviewButton);
        root.addView(reviewButton,lp(-1,50,0,0,0,14));

        addText(root,"РЕЖИМ ИГРЫ",12,muted,true);
        LinearLayout modeRow=new LinearLayout(this);modeRow.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout timed=new LinearLayout(this);timed.setGravity(Gravity.CENTER);timed.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout free=new LinearLayout(this);free.setGravity(Gravity.CENTER);free.setOrientation(LinearLayout.HORIZONTAL);
        EnglishPremiumIconView clockIcon=new EnglishPremiumIconView(this,6),moonIcon=new EnglishPremiumIconView(this,7);
        timed.addView(clockIcon,lp(30,30,0,0,7,0));timed.addView(text("С таймером",13,ink,true));
        free.addView(moonIcon,lp(30,30,0,0,7,0));free.addView(text("Без времени",13,ink,true));
        Runnable syncMode=()->{
            Drawable selected=new EnglishGlassDrawable(0xFFAA8AFF,0xFF6537D6,dp(25),0xFFFFFFFF);
            Drawable idle=new EnglishGlassDrawable(0xDDFEFDFF,0xBFE7E9FF,dp(25),0xFFFFFFFF);
            timed.setBackground(quizTimed?selected:idle);free.setBackground(quizTimed?idle:selected);
            timed.setElevation(quizTimed?dp(6):dp(1));free.setElevation(quizTimed?dp(1):dp(6));
            timed.setLayerType(View.LAYER_TYPE_SOFTWARE,null);free.setLayerType(View.LAYER_TYPE_SOFTWARE,null);
            clockIcon.setAlpha(quizTimed?1f:.86f);moonIcon.setAlpha(quizTimed?.86f:1f);
            for(int i=0;i<timed.getChildCount();i++)if(timed.getChildAt(i) instanceof TextView)((TextView)timed.getChildAt(i)).setTextColor(quizTimed?Color.WHITE:ink);
            for(int i=0;i<free.getChildCount();i++)if(free.getChildAt(i) instanceof TextView)((TextView)free.getChildAt(i)).setTextColor(quizTimed?ink:Color.WHITE);
        };
        modeRow.addView(timed,new LinearLayout.LayoutParams(0,dp(46),1f));
        View modeGap=new View(this);modeRow.addView(modeGap,lp(8,1,0,0,0,0));
        modeRow.addView(free,new LinearLayout.LayoutParams(0,dp(46),1f));
        syncMode.run();root.addView(modeRow,lp(-1,46,0,0,0,5));
        TextView modeHint=text(quizTimed?"Режим выбран: с таймером — тренируй скорость":"Режим выбран: без времени — учись спокойно",11,muted,true);
        root.addView(modeHint,lp(-1,-2,0,2,0,13));

        addText(root,"ВЫБЕРИ УРОВЕНЬ",12,muted,true);
        String[] names={"Начальный","Средний","Продвинутый"};
        String[] hints={"Повседневные слова и простые переводы","Базовые слова и полезные выражения","Сложная лексика и точные значения"};
        String[] icons={"","", ""};
        int[] iconBgs={0xFFDFF1FF,0xFFEAE1FF,0xFFF7E2F1};
        int[] iconInk={0xFF4D9A78,0xFF8060D8,0xFFE16A78};
        TextView[] levelMeta=new TextView[3];
        for(int i=0;i<3;i++){
            final int difficulty=i;
            LinearLayout item=new LinearLayout(this);item.setOrientation(LinearLayout.HORIZONTAL);
            item.setGravity(Gravity.CENTER_VERTICAL);item.setPadding(dp(11),dp(9),dp(12),dp(9));
            item.setBackground(new EnglishGlassDrawable(0xFFFDFEFF,0xDDE7E7FF,dp(23),0xFFFFFFFF));
            item.setElevation(dp(5));item.setLayerType(View.LAYER_TYPE_SOFTWARE,null);
            EnglishPremiumIconView emblem=new EnglishPremiumIconView(this,i+1);
            emblem.setBackground(new EnglishGlassDrawable(0xFFFFFFFF,iconBgs[i],dp(19),0xFFFFFFFF));
            emblem.setElevation(dp(4));emblem.setLayerType(View.LAYER_TYPE_SOFTWARE,null);
            item.addView(emblem,lp(58,58,0,0,12,0));
            LinearLayout words=new LinearLayout(this);words.setOrientation(LinearLayout.VERTICAL);
            words.addView(text(names[i],15,ink,true));
            TextView description=text(hints[i],10,muted,false);description.setMaxLines(2);
            words.addView(description,lp(-1,-2,0,3,0,0));
            levelMeta[i]=text(englishWords[i].length+" слов"+(quizTimed?" · "+(i==0?"15":i==1?"10":"6")+" сек на вопрос":""),10,purple,true);
            words.addView(levelMeta[i],lp(-1,-2,0,4,0,0));
            item.addView(words,new LinearLayout.LayoutParams(0,-2,1f));
            TextView arrow=text("›",27,purple,true);arrow.setGravity(Gravity.CENTER);
            item.addView(arrow,lp(24,44,0,0,0,0));
            item.setOnClickListener(v->{quizDifficulty=difficulty;startEnglishQuiz();});
            applyPressFeedback(item);root.addView(item,lp(-1,84,0,0,0,9));
        }
        // Keep metadata in sync with the selected mode without touching quiz rules.
        Runnable refreshLevelMeta=()->{for(int i=0;i<3;i++)if(levelMeta[i]!=null)levelMeta[i].setText(englishWords[i].length+" слов"+(quizTimed?" · "+(i==0?"15":i==1?"10":"6")+" сек на вопрос":""));};
        timed.setOnClickListener(v->{quizTimed=true;syncMode.run();modeHint.setText("⚡ Режим выбран: с таймером — тренируй скорость");refreshLevelMeta.run();});
        free.setOnClickListener(v->{quizTimed=false;syncMode.run();modeHint.setText("🌿 Режим выбран: без времени — учись спокойно");refreshLevelMeta.run();});

        LinearLayout back=new LinearLayout(this);back.setGravity(Gravity.CENTER);back.setOrientation(LinearLayout.HORIZONTAL);
        back.setBackground(new EnglishGlassDrawable(0xFFFDFEFF,0xDDE9F0FF,dp(26),0xFFFFFFFF));
        back.setElevation(dp(5));back.setLayerType(View.LAYER_TYPE_SOFTWARE,null);
        EnglishPremiumIconView bag=new EnglishPremiumIconView(this,4);back.addView(bag,lp(34,34,0,0,8,0));
        back.addView(text("К предметам",14,purple,true));
        back.setOnClickListener(v->showQuizHub());applyPressFeedback(back);
        root.addView(back,lp(-1,50,0,4,0,4));
    }

    private void startEnglishQuiz(){stopQuizTimer();quizActive=true;quizScore=0;quizStreak=0;englishBestStreak=0;englishRoundCorrect=0;quizStreakLabel=null;quizLevel=1;englishQuestionIndex=0;englishQuestionCount=0;shuffleEnglishQuestionOrder();showEnglishQuizQuestion();}

    private void showEnglishQuizQuestion(){
        currentScreen="english_quiz_game";if(englishQuestionOrder.isEmpty()||englishQuestionIndex>=englishQuestionOrder.size()){int previous=englishQuestionOrder.isEmpty()?-1:englishQuestionOrder.get(englishQuestionOrder.size()-1);shuffleEnglishQuestionOrder();if(englishQuestionOrder.size()>1&&englishQuestionOrder.get(0)==previous)java.util.Collections.swap(englishQuestionOrder,0,1);englishQuestionIndex=0;}String[] q=englishWords[quizDifficulty][englishQuestionOrder.get(englishQuestionIndex)];base("Уровень "+quizLevel+"  ·  "+(quizDifficulty==0?"Начальный":quizDifficulty==1?"Средний":"Продвинутый"),quizTimed?"Английский · с таймером":"Английский · без времени");
        LinearLayout top=card();top.setPadding(dp(15),dp(12),dp(15),dp(12));LinearLayout line=new LinearLayout(this);line.setGravity(Gravity.CENTER_VERTICAL);quizScoreLabel=text("Очки: "+quizScore,14,DARK,true);line.addView(quizScoreLabel,new LinearLayout.LayoutParams(0,-2,1f));LinearLayout englishStreakBox=new LinearLayout(this);englishStreakBox.setGravity(Gravity.CENTER);englishStreakBox.setPadding(dp(9),dp(5),dp(9),dp(5));englishStreakBox.setBackground(shape(blendColors(PINK,BG,0.82f),18,0));quizFlameView=text("🔥",15,PINK,true);englishStreakBox.addView(quizFlameView,lp(-2,-2,0,0,4,0));quizStreakLabel=text(String.valueOf(quizStreak),13,PINK,true);englishStreakBox.addView(quizStreakLabel);line.addView(englishStreakBox);quizLevelLabel=text("  ·  "+(englishQuestionCount+1),11,MUTED,true);line.addView(quizLevelLabel);top.addView(line);root.addView(top,lp(-1,-2,0,0,0,10));
        quizTimerLabel=null;quizTimerBar=null;if(quizTimed){quizSeconds=quizTimeForDifficulty();quizDeadline=SystemClock.elapsedRealtime()+quizSeconds*1000L;quizTimerLabel=text(quizSeconds+" сек",23,DARK,true);quizTimerLabel.setGravity(Gravity.CENTER);root.addView(quizTimerLabel,lp(-1,34,0,0,0,4));quizTimerBar=createRoundedQuizProgressBar();root.addView(quizTimerBar,lp(-1,9,0,0,0,12));}else{
            LinearLayout relaxedRow=new LinearLayout(this);relaxedRow.setGravity(Gravity.CENTER_VERTICAL);relaxedRow.setPadding(dp(10),0,dp(7),0);relaxedRow.setBackground(shape(blendColors(PALE,BG,0.22f),16,0));
            View spacer=new View(this);relaxedRow.addView(spacer,new LinearLayout.LayoutParams(0,dp(38),1f));
            TextView explain=text("Объяснить",10,PINK,true);explain.setGravity(Gravity.CENTER);explain.setPadding(dp(11),dp(6),dp(11),dp(6));explain.setBackground(shape(blendColors(PINK,BG,0.84f),14,0));
            explain.setOnClickListener(v->{android.app.AlertDialog dialog=new android.app.AlertDialog.Builder(dialogContext()).setTitle("Разбор слова").setMessage(q[0]+"  —  "+q[1]+"\n\nЗапомни перевод и попробуй выбрать его среди вариантов.").setPositiveButton("Понятно",null).create();dialog.setOnShowListener(d->{dialog.getButton(-1).setTextColor(PINK);});dialog.show();});
            relaxedRow.addView(explain);root.addView(relaxedRow,lp(-1,42,0,0,0,9));
        }
        LinearLayout question=card();question.setGravity(Gravity.CENTER);question.setPadding(dp(12),dp(22),dp(12),dp(22));addText(question,"ВЫБЕРИ ПРАВИЛЬНЫЙ ПЕРЕВОД",11,MUTED,true);TextView prompt=text(q[0],30,DARK,true);prompt.setGravity(Gravity.CENTER);question.addView(prompt,lp(-1,66,0,5,0,0));root.addView(question,lp(-1,-2,0,0,0,14));
        List<String> choices=new ArrayList<>();choices.add(q[1]);while(choices.size()<4){String[] candidate=englishWords[quizDifficulty][quizRandom.nextInt(englishWords[quizDifficulty].length)];if(!choices.contains(candidate[1]))choices.add(candidate[1]);}java.util.Collections.shuffle(choices,quizRandom);
        List<Button> answerButtons=new ArrayList<>();final boolean[] answerChosen={false};
        for(int i=0;i<4;i+=2){LinearLayout row=new LinearLayout(this);row.setOrientation(LinearLayout.HORIZONTAL);for(int j=i;j<i+2;j++){String answer=choices.get(j);Button option=button(answer,false);option.setTextSize(14);option.setAllCaps(false);option.setMinWidth(0);option.setMinimumWidth(0);option.setMaxLines(2);option.setEllipsize(android.text.TextUtils.TruncateAt.END);option.setGravity(Gravity.CENTER);option.setPadding(dp(6),dp(7),dp(6),dp(7));answerButtons.add(option);option.setOnClickListener(v->{if(!quizActive||!"english_quiz_game".equals(currentScreen)||answerChosen[0])return;answerChosen[0]=true;boolean correct=answer.equals(q[1]);if(!correct)saveEnglishReviewWord(q);for(Button candidate:answerButtons){candidate.setEnabled(false);String candidateText=candidate.getText().toString();if(candidateText.equals(q[1])){candidate.setBackground(shape(quizFeedbackBackground(true),20,quizFeedbackBorder(true)));candidate.setTextColor(quizFeedbackText(true));candidate.animate().scaleX(1.035f).scaleY(1.035f).setDuration(170).withEndAction(()->candidate.animate().scaleX(1f).scaleY(1f).setDuration(190).start()).start();}else if(candidate==option&&!correct){candidate.setBackground(shape(quizFeedbackBackground(false),20,quizFeedbackBorder(false)));candidate.setTextColor(quizFeedbackText(false));}}
            haptic(option,correct);if(correct){quizStreak++;animateEnglishStreak(quizFlameView,quizStreakLabel,quizStreak);quizStreakLabel.setText(String.valueOf(quizStreak));}else{quizStreak=0;if(quizStreakLabel!=null){quizStreakLabel.setText("0");quizStreakLabel.setBackground(shape(blendColors(PALE,BG,0.12f),18,0));if(quizFlameView!=null){quizFlameView.animate().cancel();quizFlameView.setScaleX(1f);quizFlameView.setScaleY(1f);}}}
            new Handler(Looper.getMainLooper()).postDelayed(()->submitEnglishQuizAnswer(correct),360);});option.setIncludeFontPadding(false);LinearLayout.LayoutParams op=new LinearLayout.LayoutParams(0,dp(72),1f);op.setMargins(dp(5),0,dp(5),0);row.addView(option,op);}root.addView(row,lp(-1,72,0,0,0,8));}

        if(quizTimed){quizTick=()->{if(!quizActive||!"english_quiz_game".equals(currentScreen))return;long left=quizDeadline-SystemClock.elapsedRealtime();if(left<=0){if(quizTimerLabel!=null)quizTimerLabel.setText("0 сек");if(quizTimerBar!=null)quizTimerBar.setProgress(0);endEnglishQuiz(true);return;}int sec=(int)((left+999)/1000);if(quizTimerLabel!=null){quizTimerLabel.setText(sec+" сек");quizTimerLabel.setTextColor(sec<=3?0xFFC65B5B:DARK);}if(quizTimerBar!=null){quizTimerBar.setProgress((int)Math.max(0,Math.min(1000,left*1000L/(quizSeconds*1000L))));if(Build.VERSION.SDK_INT>=21)quizTimerBar.setProgressTintList(android.content.res.ColorStateList.valueOf(sec<=3?ERROR:PINK));}quizHandler.postDelayed(quizTick,50);};quizHandler.post(quizTick);}
    }

    private void animateEnglishStreak(TextView flame,TextView label,int streak){
        if(flame==null)return;
        flame.animate().cancel();flame.setScaleX(1f);flame.setScaleY(1f);
        float target=1f+Math.min(0.45f,Math.max(0,streak)*0.045f);
        SpringAnimation sx=new SpringAnimation(flame,DynamicAnimation.SCALE_X,target);
        SpringAnimation sy=new SpringAnimation(flame,DynamicAnimation.SCALE_Y,target);
        sx.setSpring(new SpringForce(target).setDampingRatio(SpringForce.DAMPING_RATIO_LOW_BOUNCY).setStiffness(SpringForce.STIFFNESS_MEDIUM));
        sy.setSpring(new SpringForce(target).setDampingRatio(SpringForce.DAMPING_RATIO_LOW_BOUNCY).setStiffness(SpringForce.STIFFNESS_MEDIUM));
        sx.start();sy.start();
    }

    private void submitEnglishQuizAnswer(boolean correct){if(!quizActive)return;transitionQuizScreen(()->{if(!quizActive)return;stopQuizTimer();englishQuestionCount++;if(!correct){endEnglishQuiz(false);return;}englishRoundCorrect++;quizScore+=quizPointsForCorrectAnswer();englishBestStreak=Math.max(englishBestStreak,quizStreak);prefs.edit().putInt("english_quiz_total_correct",prefs.getInt("english_quiz_total_correct",0)+1).apply();if(quizScore>prefs.getInt("english_quiz_best",0)){prefs.edit().putInt("english_quiz_best",quizScore).apply();celebrate();}quizLevel=quizScore/50+1;unlockEnglishQuizAwards();englishQuestionIndex++;showEnglishQuizQuestion();});}

    private void endEnglishQuiz(boolean timeout){if(!quizActive)return;quizActive=false;stopQuizTimer();try{unlockEnglishQuizAwards();}catch(Throwable error){Log.e("StudyWithLove","English quiz awards update failed",error);}currentScreen="english_quiz_result";recordQuizAttempt("english",quizScore,englishRoundCorrect,englishBestStreak,quizDifficulty,quizTimed);base(timeout?"Время вышло! ⏰":"Игра окончена",timeout?"Попробуешь ещё раз?":"Ошибки помогают учиться.");LinearLayout result=new LinearLayout(this);result.setOrientation(LinearLayout.VERTICAL);result.setGravity(Gravity.CENTER);result.setPadding(dp(13),dp(12),dp(13),dp(13));result.setBackground(shape(themeSurfaceColor(blendColors(PALE,BG,0.20f)),22,0));addText(result,"ТВОЙ РЕЗУЛЬТАТ",12,PINK,true);LinearLayout scoreLine=new LinearLayout(this);scoreLine.setGravity(Gravity.CENTER);TextView score=text(String.valueOf(quizScore),46,DARK,true);score.setGravity(Gravity.CENTER);TextView points=text("  ОЧКОВ",12,PINK,true);points.setGravity(Gravity.BOTTOM);scoreLine.addView(score);scoreLine.addView(points);result.addView(scoreLine,lp(-1,62,0,4,0,8));        LinearLayout resultStats=new LinearLayout(this);resultStats.setOrientation(LinearLayout.HORIZONTAL);resultStats.setGravity(Gravity.CENTER);resultStats.setPadding(0,dp(7),0,0);
        String[] statValues={String.valueOf(quizRoundCorrect),String.valueOf(quizLevel),String.valueOf(englishBestStreak)};String[] statLabels={"Правильных","Уровень","Лучшая серия"};int[] statColors={0xFFE5F3E9,0xFFE8EFFB,0xFFF0E9FA};
        for(int i=0;i<3;i++){LinearLayout tile=new LinearLayout(this);tile.setOrientation(LinearLayout.VERTICAL);tile.setGravity(Gravity.CENTER);tile.setPadding(dp(4),dp(8),dp(4),dp(8));tile.setBackground(shape(statColors[i],15,0));TextView value=text(statValues[i],18,DARK,true);value.setGravity(Gravity.CENTER);tile.addView(value,lp(-1,-2,0,0,0,2));TextView label=text(statLabels[i],9,MUTED,true);label.setGravity(Gravity.CENTER);tile.addView(label,lp(-1,-2,0,0,0,0));LinearLayout.LayoutParams tileLp=new LinearLayout.LayoutParams(0,dp(58),1f);tileLp.setMargins(dp(3),0,dp(3),0);resultStats.addView(tile,tileLp);}
        result.addView(resultStats,lp(-1,-2,0,0,0,0));root.addView(result,lp(-1,-2,0,0,0,7));addQuizResultRecord(root,"english_quiz_best");addQuizHistoryChart(root,"english");Button retry=button("↻  Играть ещё раз",true);retry.setOnClickListener(v->startEnglishQuiz());root.addView(retry,lp(-1,50,0,0,0,7));Button awards=button("🏅  Достижения английского",false);awards.setOnClickListener(v->showEnglishQuizAchievements());root.addView(awards,lp(-1,46,0,0,0,5));}

    private void unlockEnglishQuizAwards(){int total=prefs.getInt("english_quiz_total_correct",0);int[] thresholds={1,5,10,25,50,100};for(int n:thresholds)if(total>=n)unlockQuizAward("english_award_correct_"+n);if(englishBestStreak>=5)unlockQuizAward("english_award_streak_5");if(englishBestStreak>=10)unlockQuizAward("english_award_streak_10");if(prefs.getInt("english_quiz_best",0)>=100)unlockQuizAward("english_award_score_100");if(quizDifficulty==2&&quizScore>=100)unlockQuizAward("english_award_advanced");if(total>=200)unlockQuizAward("english_award_correct_200");if(total>=500)unlockQuizAward("english_award_correct_500");if(englishBestStreak>=15)unlockQuizAward("english_award_streak_15");if(prefs.getInt("english_quiz_best",0)>=500)unlockQuizAward("english_award_score_500");if(quizDifficulty==2&&quizScore>=250)unlockQuizAward("english_award_advanced_250");if(total>=1000)unlockQuizAward("english_award_correct_1000");if(englishBestStreak>=20)unlockQuizAward("english_award_streak_20");if(prefs.getInt("english_quiz_best",0)>=750)unlockQuizAward("english_award_score_750");if(quizDifficulty==2&&quizScore>=500)unlockQuizAward("english_award_advanced_500");}

    private void showEnglishQuizAchievements(){stopQuizTimer();quizActive=false;currentScreen="english_quiz_awards";base("Награды английского 🇬🇧","Твои успехи в изучении слов");String[][] awards={{"🌱","Первое слово","Первый правильный перевод","english_award_correct_1"},{"⭐","Пять слов","5 правильных переводов","english_award_correct_5"},{"🧠","Словарный запас","10 правильных переводов","english_award_correct_10"},{"🔥","25 побед","25 правильных переводов","english_award_correct_25"},{"💎","Полсотни","50 правильных переводов","english_award_correct_50"},{"🌟","Сотня слов","100 правильных переводов","english_award_correct_100"},{"⚡","Серия из пяти","5 верных ответов подряд","english_award_streak_5"},{"🚀","Без остановки","10 верных ответов подряд","english_award_streak_10"},{"🥇","Сто очков","100 очков за раунд","english_award_score_100"},{"🏆","Продвинутый","100 очков на сложном уровне","english_award_advanced"},{"📚","Двести переводов","200 правильных переводов","english_award_correct_200"},{"🌟","Пятьсот переводов","500 правильных переводов","english_award_correct_500"},{"🔥","Языковой поток","15 верных ответов подряд","english_award_streak_15"},{"💎","Сильный результат","500 очков за раунд","english_award_score_500"},{"👑","Мастер английского","250 очков на продвинутом уровне","english_award_advanced_250"},{"🏅","Тысяча переводов","1000 правильных переводов","english_award_correct_1000"},{"🌪️","Двадцать подряд","20 верных ответов подряд","english_award_streak_20"},{"💠","Рекорд 750","750 очков за раунд","english_award_score_750"},{"🏆","Лингвист-мастер","500 очков на продвинутом уровне","english_award_advanced_500"}};int opened=0;for(String[] x:awards)if(prefs.getBoolean(x[3],false))opened++;addText(root,"ОТКРЫТО "+opened+" ИЗ "+awards.length,12,PINK,true);for(String[] x:awards){boolean ok=prefs.getBoolean(x[3],false);LinearLayout item=card();item.setOrientation(LinearLayout.HORIZONTAL);item.setGravity(Gravity.CENTER_VERTICAL);TextView icon=text(ok?x[0]:"🔒",26,ok?PINK:MUTED,true);item.addView(icon,lp(44,44,0,0,8,0));LinearLayout words=new LinearLayout(this);words.setOrientation(LinearLayout.VERTICAL);addText(words,x[1],14,ok?DARK:MUTED,true);addText(words,x[2],11,MUTED,false);item.addView(words,new LinearLayout.LayoutParams(0,-2,1f));item.addView(text(ok?"✓":"···",16,ok?PINK:MUTED,true));root.addView(item,lp(-1,-2,0,0,0,7));}Button back=button("←  К английскому",false);back.setOnClickListener(v->showEnglishQuiz());root.addView(back,lp(-1,44,0,10,0,0));}
    private void addQuizAwardsIcon(LinearLayout parent,Runnable action){
        LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
        TextView awards=text("🏅",21,PINK,true);awards.setGravity(Gravity.CENTER);
        awards.setContentDescription("Достижения");
        awards.setBackground(shape(themeSurfaceColor(PALE),15,0));
        awards.setOnClickListener(v->action.run());
        row.addView(awards,lp(44,44,0,0,0,0));
        parent.addView(row,lp(-1,44,0,0,0,6));
    }

    private void addQuizRecordCard(LinearLayout parent,String bestKey,String totalKey,String subject){
        int best=prefs.getInt(bestKey,0),total=prefs.getInt(totalKey,0);int next=((best/50)+1)*50;int progress=best%50;
        ThemePalette recordPalette=ThemePalette.resolve(this,prefs);
        int recordAccent=recordPalette.accent;
        LinearLayout record=new LinearLayout(this);record.setOrientation(LinearLayout.VERTICAL);record.setPadding(dp(16),dp(14),dp(16),dp(13));
        record.setBackground(homePanel(recordAccent,20,recordPalette.dark?0.14f:0.055f));
        if(Build.VERSION.SDK_INT>=21){
            record.setElevation(dp(3));
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                record.setOutlineAmbientShadowColor(recordPalette.dark?0x44000000:0x222E2448);
                record.setOutlineSpotShadowColor(recordPalette.dark?0x55000000:0x332E2448);
            }
        }
        LinearLayout header=new LinearLayout(this);header.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout labels=new LinearLayout(this);labels.setOrientation(LinearLayout.VERTICAL);
        addText(labels,"ЛИЧНЫЙ РЕКОРД",10,recordAccent,true);
        addText(labels,"Твой лучший результат",13,DARK,true);
        header.addView(labels,new LinearLayout.LayoutParams(0,-2,1f));
        TextView bestValue=text(best+"",27,DARK,true);bestValue.setGravity(Gravity.CENTER);
        GradientDrawable scoreBadge=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{blendColors(recordAccent,0xFFFFFFFF,0.78f),blendColors(recordAccent,BG,0.90f)});
        scoreBadge.setCornerRadii(new float[]{dp(24),dp(24),dp(24),dp(24),dp(12),dp(12),dp(12),dp(12)});
        scoreBadge.setStroke(dp(1),blendColors(recordAccent,BG,0.55f));bestValue.setBackground(scoreBadge);
        bestValue.setPadding(dp(17),dp(5),dp(17),dp(5));bestValue.setMinWidth(dp(76));header.addView(bestValue,lp(-2,48,0,0,0,0));record.addView(header);
        LinearLayout meta=new LinearLayout(this);meta.setGravity(Gravity.CENTER_VERTICAL);
        meta.addView(text("ОЧКОВ",9,recordAccent,true));meta.addView(text("  ·  "+total+" правильных ответов",10,MUTED,true));record.addView(meta,lp(-1,-2,0,5,0,0));
        ProgressBar bar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);bar.setMax(50);bar.setProgress(progress);
        GradientDrawable recordTrack=new GradientDrawable();recordTrack.setColor(blendColors(PALE,BG,0.16f));recordTrack.setCornerRadius(dp(20));
        GradientDrawable recordFill=new GradientDrawable();recordFill.setColor(recordAccent);recordFill.setCornerRadius(dp(20));
        android.graphics.drawable.ClipDrawable recordClip=new android.graphics.drawable.ClipDrawable(recordFill,Gravity.LEFT,android.graphics.drawable.ClipDrawable.HORIZONTAL);
        android.graphics.drawable.LayerDrawable recordLayers=new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[]{recordTrack,recordClip});
        recordLayers.setId(0,android.R.id.background);recordLayers.setId(1,android.R.id.progress);bar.setProgressDrawable(recordLayers);
        bar.setMinimumHeight(dp(4));bar.setIndeterminate(false);
        record.addView(bar,lp(-1,4,0,7,0,3));
        addText(record,best==0?"До первой отметки: 50 очков":"До следующей отметки: "+(50-progress)+" очков  ·  цель "+next,10,MUTED,false);
        parent.addView(record,lp(-1,-2,0,0,0,12));
    }

    private void showMathQuiz() {
        stopQuizTimer();
        quizActive = false;
        currentScreen = "math_quiz";
        base("Математика 🧮", "");
        addQuizRecordCard(root,"quiz_best_score","quiz_total_correct","математике");
        addText(root,"РЕЖИМ ИГРЫ",12,PINK,true);
        FrameLayout modeTrack=new FrameLayout(this);
        modeTrack.setBackground(shape(PALE,18,0));
        View modeIndicator=new View(this);modeIndicator.setBackground(shape(PINK,15,0));
        FrameLayout.LayoutParams indicatorLp=new FrameLayout.LayoutParams(0,dp(36),Gravity.START|Gravity.CENTER_VERTICAL);indicatorLp.leftMargin=dp(3);modeTrack.addView(modeIndicator,indicatorLp);
        LinearLayout modeLabels=new LinearLayout(this);modeLabels.setOrientation(LinearLayout.HORIZONTAL);
        TextView timedMode=text("⏱ С таймером",14,quizTimed?0xFFFFFFFF:DARK,true);timedMode.setGravity(Gravity.CENTER);
        TextView freeMode=text("☁ Без времени",14,quizTimed?DARK:0xFFFFFFFF,true);freeMode.setGravity(Gravity.CENTER);
        modeLabels.addView(timedMode,new LinearLayout.LayoutParams(0,dp(42),1f));modeLabels.addView(freeMode,new LinearLayout.LayoutParams(0,dp(42),1f));
        modeTrack.addView(modeLabels,new FrameLayout.LayoutParams(-1,-1));
        TextView selectedModeHint=text(quizTimed?"🔥 Режим выбран: с таймером · скорость приносит больше азарта":"🌿 Режим выбран: без времени · играй в своём темпе",11,MUTED,true);
        TextView[] mathLevelMeta=new TextView[3];
        Runnable updateModeSelection=()->{int target=quizTimed?0:Math.max(0,(modeTrack.getWidth()-dp(6))/2+dp(3));modeIndicator.animate().translationX(target).setDuration(220).start();timedMode.setTextColor(quizTimed?0xFFFFFFFF:DARK);freeMode.setTextColor(quizTimed?DARK:0xFFFFFFFF);selectedModeHint.setText(quizTimed?"🔥 Режим выбран: с таймером · скорость приносит больше азарта":"🌿 Режим выбран: без времени · играй в своём темпе");for(int i=0;i<3;i++)if(mathLevelMeta[i]!=null)mathLevelMeta[i].setText(quizTimed?(i==0?"15 секунд на вопрос":i==1?"10 секунд на вопрос":"6 секунд на вопрос"):"");};
        modeTrack.post(()->{FrameLayout.LayoutParams p=(FrameLayout.LayoutParams)modeIndicator.getLayoutParams();p.width=Math.max(0,(modeTrack.getWidth()-dp(6))/2);modeIndicator.setLayoutParams(p);updateModeSelection.run();});
        timedMode.setOnClickListener(v->{quizTimed=true;updateModeSelection.run();});freeMode.setOnClickListener(v->{quizTimed=false;updateModeSelection.run();});
        root.addView(modeTrack,lp(-1,42,0,0,0,3));
        root.addView(selectedModeHint,lp(-1,-2,0,0,0,11));
        addText(root,"ВЫБЕРИ УРОВЕНЬ",12,PINK,true);
        String[] names={"Лёгкая","Средняя","Тяжёлая"};String[] details={"Простые примеры и таблица умножения 2–5","Умножение и деление, числа до 100","Сложные примеры и большие числа"};String[] icons={"🧩","📐","🧠"};
        for(int i=0;i<3;i++){
            final int d=i;LinearLayout item=new LinearLayout(this);item.setOrientation(LinearLayout.HORIZONTAL);item.setGravity(Gravity.CENTER_VERTICAL);item.setPadding(dp(14),dp(12),dp(13),dp(12));
            item.setBackground(shape(blendColors(PALE,BG,0.16f),20,0));
            int[] emblemBgs={0xFFE7F4EC,0xFFE8F0FC,0xFFF0EAF9};TextView emblem=text(icons[i],29,DARK,true);emblem.setGravity(Gravity.CENTER);emblem.setBackground(shape(emblemBgs[i],17,0));item.addView(emblem,lp(50,50,0,0,12,0));
            LinearLayout words=new LinearLayout(this);words.setOrientation(LinearLayout.VERTICAL);addText(words,names[i],15,DARK,true);addText(words,details[i],11,MUTED,false);mathLevelMeta[i]=text(quizTimed?(i==0?"15 секунд на вопрос":i==1?"10 секунд на вопрос":"6 секунд на вопрос"):"",10,PINK,true);words.addView(mathLevelMeta[i]);
            item.addView(words,new LinearLayout.LayoutParams(0,-2,1f));TextView arrow=text("›",25,PINK,true);item.addView(arrow);item.setOnClickListener(v->{quizDifficulty=d;startMathQuiz();});root.addView(item,lp(-1,-2,0,0,0,9));
        }

    }

    private void startMathQuiz() {
        stopQuizTimer();quizActive=true;quizScore=0;quizStreak=0;quizBestStreak=0;quizRoundCorrect=0;quizStreakLabel=null;quizLevel=1;
        showMathQuizQuestion();
    }

    private int[] makeQuizProblem() {
        int scale=Math.min(40,quizLevel-1), op=quizRandom.nextInt(4),a,b,result;
        int max=quizDifficulty==0?Math.min(30,20+scale):quizDifficulty==1?Math.min(180,100+scale*2):Math.min(700,300+scale*10);
        if(op==0){a=1+quizRandom.nextInt(max);b=1+quizRandom.nextInt(max);result=a+b;return new int[]{a,b,op,result};}
        if(op==1){a=1+quizRandom.nextInt(max);b=1+quizRandom.nextInt(a);result=a-b;return new int[]{a,b,op,result};}
        if(op==2){
            int low=quizDifficulty==0?2:quizDifficulty==1?2:12;
            int high=quizDifficulty==0?5:quizDifficulty==1?12:30;
            a=low+quizRandom.nextInt(high-low+1);b=low+quizRandom.nextInt(high-low+1);
            if(quizDifficulty==2&&quizRandom.nextBoolean())a+=quizRandom.nextInt(20);
            result=a*b;return new int[]{a,b,op,result};
        }
        int divisor,quotient;
        if(quizDifficulty==0){divisor=2+quizRandom.nextInt(4);quotient=2+quizRandom.nextInt(9);}
        else if(quizDifficulty==1){divisor=2+quizRandom.nextInt(11);quotient=5+quizRandom.nextInt(16);}
        else {divisor=12+quizRandom.nextInt(19);quotient=12+quizRandom.nextInt(29);}
        a=divisor*quotient;b=divisor;result=quotient;return new int[]{a,b,op,result};
    }

    private GradientDrawable quizTimerFillDrawable;
    private ProgressBar createRoundedQuizProgressBar(){
        ProgressBar bar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);
        bar.setMax(1000);
        GradientDrawable track=new GradientDrawable();track.setColor(blendColors(PALE,BG,0.22f));track.setCornerRadius(dp(20));
        quizTimerFillDrawable=new GradientDrawable();quizTimerFillDrawable.setColor(0xFF4B9FAF);quizTimerFillDrawable.setCornerRadius(dp(20));
        android.graphics.drawable.ClipDrawable clipped=new android.graphics.drawable.ClipDrawable(quizTimerFillDrawable,Gravity.LEFT,android.graphics.drawable.ClipDrawable.HORIZONTAL);
        android.graphics.drawable.LayerDrawable layers=new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[]{track,clipped});
        layers.setId(0,android.R.id.background);layers.setId(1,android.R.id.progress);bar.setProgressDrawable(layers);bar.setProgress(1000);
        return bar;
    }
    private void animateQuizStreak(){
        if(quizStreakLabel==null)return;
        quizStreakLabel.setText(String.valueOf(quizStreak));
        if(quizFlameView==null)return;
        quizFlameView.animate().cancel();quizFlameView.setScaleX(1f);quizFlameView.setScaleY(1f);
        float target=1f+Math.min(0.45f,quizStreak*0.045f);
        SpringAnimation sx=new SpringAnimation(quizFlameView,DynamicAnimation.SCALE_X,target),sy=new SpringAnimation(quizFlameView,DynamicAnimation.SCALE_Y,target);
        sx.setSpring(new SpringForce(target).setDampingRatio(SpringForce.DAMPING_RATIO_LOW_BOUNCY).setStiffness(SpringForce.STIFFNESS_MEDIUM));
        sy.setSpring(new SpringForce(target).setDampingRatio(SpringForce.DAMPING_RATIO_LOW_BOUNCY).setStiffness(SpringForce.STIFFNESS_MEDIUM));
        sx.start();sy.start();
    }

    private String buildMathExplanation(int a,int b,int operation,int answer) {
        if(operation==0)return "Сложи числа: "+a+" + "+b+" = "+answer+".";
        if(operation==1)return "Вычти второе число из первого: "+a+" − "+b+" = "+answer+".";
        if(operation==2)return "Умножение — это повторное сложение: "+a+" × "+b+" = "+answer+".";
        return "Проверь деление умножением: "+b+" × "+answer+" = "+a+". Значит, "+a+" ÷ "+b+" = "+answer+".";
    }

    private void showMathQuizQuestion() {
        currentScreen="math_quiz";
        int[] problem=makeQuizProblem();quizAnswer=problem[3];
        String sign=problem[2]==0?"+":problem[2]==1?"−":problem[2]==2?"×":"÷";
        lastMathQuestionText=problem[0]+" "+sign+" "+problem[1];lastMathCorrectAnswer=quizAnswer;lastMathUserAnswer=-1;
        lastMathExplanation=buildMathExplanation(problem[0],problem[1],problem[2],quizAnswer);
        base("Уровень "+quizLevel+"  ·  "+quizDifficultyName(),"Режим: "+quizModeName()+(quizTimed?" · реши до окончания времени":" · решай в своём темпе"));
        LinearLayout top=card();top.setPadding(dp(15),dp(12),dp(15),dp(12));
        LinearLayout topLine=new LinearLayout(this);topLine.setGravity(Gravity.CENTER_VERTICAL);
        quizScoreLabel=text("Очки: "+quizScore,14,DARK,true);topLine.addView(quizScoreLabel,new LinearLayout.LayoutParams(0,-2,1f));
        LinearLayout streakBox=new LinearLayout(this);streakBox.setGravity(Gravity.CENTER);streakBox.setPadding(dp(10),dp(6),dp(10),dp(6));streakBox.setBackground(shape(0xFFFFF0E5,20,0));
        quizFlameView=text("🔥",19,0xFFE56B32,true);quizFlameView.setGravity(Gravity.CENTER);streakBox.addView(quizFlameView,lp(-2,-2,0,0,4,0));
        quizStreakLabel=text(String.valueOf(quizStreak),14,0xFFE56B32,true);quizStreakLabel.setGravity(Gravity.CENTER);streakBox.addView(quizStreakLabel);topLine.addView(streakBox);
        quizLevelLabel=text("  ·  "+quizLevel,11,MUTED,true);topLine.addView(quizLevelLabel);top.addView(topLine);
        root.addView(top,lp(-1,-2,0,0,0,12));
        quizTimerLabel=null;quizTimerBar=null;
        if(quizTimed){
            quizTimerLabel=text(quizTimeForDifficulty()+" сек",23,DARK,true);quizTimerLabel.setGravity(Gravity.CENTER);
            root.addView(quizTimerLabel,lp(-1,36,0,0,0,4));
            quizTimerBar=createRoundedQuizProgressBar();
            root.addView(quizTimerBar,lp(-1,9,0,0,0,12));
        }else{
        }
        LinearLayout question=card();question.setGravity(Gravity.CENTER);question.setPadding(dp(12),dp(25),dp(12),dp(25));
        addText(question,"СКОЛЬКО БУДЕТ?",11,MUTED,true);
        quizQuestionLabel=text(problem[0]+" "+sign+" "+problem[1]+" = ?",36,DARK,true);quizQuestionLabel.setGravity(Gravity.CENTER);
        question.addView(quizQuestionLabel,lp(-1,72,0,5,0,0));root.addView(question,lp(-1,-2,0,0,0,16));
        List<Integer> choices=new ArrayList<>();choices.add(quizAnswer);
        while(choices.size()<4){int delta=1+quizRandom.nextInt(Math.max(4,quizDifficulty==0?8:quizDifficulty==1?20:40));int candidate=quizAnswer+(quizRandom.nextBoolean()?delta:-delta);if(candidate>=0&&!choices.contains(candidate))choices.add(candidate);}
        java.util.Collections.shuffle(choices,quizRandom);
        final boolean[] mathAnswerChosen={false};
        for(int i=0;i<4;i+=2){
            LinearLayout row=new LinearLayout(this);row.setOrientation(LinearLayout.HORIZONTAL);
            for(int j=i;j<i+2;j++){final int answer=choices.get(j);Button option=button(String.valueOf(answer),false);option.setTextSize(20);option.setAllCaps(false);option.setMinWidth(0);option.setMinimumWidth(0);option.setMaxLines(1);option.setGravity(Gravity.CENTER);option.setPadding(dp(6),dp(8),dp(6),dp(8));option.setOnClickListener(v->{if(!quizActive||mathAnswerChosen[0])return;mathAnswerChosen[0]=true;boolean correct=answer==quizAnswer;option.setBackground(shape(quizFeedbackBackground(correct),22,quizFeedbackBorder(correct)));option.setTextColor(quizFeedbackText(correct));if(correct){option.setElevation(dp(5));option.animate().scaleX(1.045f).scaleY(1.045f).setDuration(150).withEndAction(()->option.animate().scaleX(1f).scaleY(1f).setDuration(190).start()).start();}if(!correct){for(int k=0;k<row.getChildCount();k++){View child=row.getChildAt(k);if(child instanceof Button&&((Button)child).getText().toString().equals(String.valueOf(quizAnswer))){child.setBackground(shape(quizFeedbackBackground(true),22,quizFeedbackBorder(true)));((Button)child).setTextColor(quizFeedbackText(true));}}}haptic(option,correct);new Handler(Looper.getMainLooper()).postDelayed(()->submitMathQuizAnswer(answer),250);});LinearLayout.LayoutParams op=new LinearLayout.LayoutParams(0,dp(62),1f);op.setMargins(dp(5),0,dp(5),0);row.addView(option,op);}
            root.addView(row,lp(-1,-2,0,0,0,8));
        }
        if(quizTimed){
            quizSeconds=quizTimeForDifficulty();quizDeadline=SystemClock.elapsedRealtime()+quizSeconds*1000L;
            quizTick=()->{
                if(!quizActive||!"math_quiz".equals(currentScreen))return;
                long left=quizDeadline-SystemClock.elapsedRealtime();
                if(left<=0){if(quizTimerLabel!=null)quizTimerLabel.setText("0 сек");if(quizTimerBar!=null)quizTimerBar.setProgress(0);endMathQuiz(true);return;}
                int sec=(int)((left+999)/1000);if(quizTimerLabel!=null){quizTimerLabel.setText(sec+" сек");quizTimerLabel.setTextColor(sec<=3?0xFFC65B5B:DARK);}
                if(quizTimerBar!=null){quizTimerBar.setProgress((int)Math.max(0,Math.min(1000,left*1000L/(quizSeconds*1000L))));if(Build.VERSION.SDK_INT>=21)quizTimerBar.setProgressTintList(android.content.res.ColorStateList.valueOf(sec<=3?0xFFC65B5B:0xFF4B9FAF));}
                quizHandler.postDelayed(quizTick,50);
            };
            quizHandler.post(quizTick);
        }
    }

    private int quizFeedbackBackground(boolean correct){return blendColors(correct?SUCCESS:ERROR,BG,isDarkAppearance()?0.78f:0.90f);}
    private int quizFeedbackBorder(boolean correct){return blendColors(correct?SUCCESS:ERROR,BG,isDarkAppearance()?0.32f:0.42f);}
    private int quizFeedbackText(boolean correct){return accessibleTextColor(correct?SUCCESS:ERROR,quizFeedbackBackground(correct),4.5);}

    private void submitMathQuizAnswer(int answer) {
        if(!quizActive)return;
        transitionQuizScreen(()->{
            if(!quizActive)return;
            stopQuizTimer();
            lastMathUserAnswer=answer;
            if(answer!=quizAnswer){endMathQuiz(false);return;}
            quizStreak++;quizRoundCorrect++;quizScore+=quizPointsForCorrectAnswer();quizBestStreak=Math.max(quizBestStreak,quizStreak);animateQuizStreak();haptic(root,true);
            prefs.edit().putInt("quiz_total_correct",prefs.getInt("quiz_total_correct",0)+1).apply();
            if(quizScore>prefs.getInt("quiz_best_score",0)){prefs.edit().putInt("quiz_best_score",quizScore).apply();celebrate();}
            quizLevel=quizScore/50+1;
            unlockQuizAwards();
            showMathQuizQuestion();
        });
    }

    private void stopQuizTimer(){if(quizTick!=null){quizHandler.removeCallbacks(quizTick);quizTick=null;}}

    private void endMathQuiz(boolean timeout) {
        if(!quizActive)return;quizActive=false;stopQuizTimer();
        try { unlockQuizAwards(); } catch (Throwable error) { Log.e("StudyWithLove","Math quiz awards update failed",error); }
        currentScreen="math_quiz_result";
        recordQuizAttempt("math",quizScore,quizRoundCorrect,quizBestStreak,quizDifficulty,quizTimed);
        base(timeout?"Время вышло! ⏰":"Игра окончена",timeout?"Сегодня темп был непростым — завтра получится лучше ♡":"Ничего страшного, каждая попытка помогает. Завтра получится ещё лучше ♡");
        LinearLayout result=new LinearLayout(this);result.setOrientation(LinearLayout.VERTICAL);result.setGravity(Gravity.CENTER);result.setPadding(0,dp(12),0,dp(16));
        addText(result,"ТВОЙ РЕЗУЛЬТАТ",12,PINK,true);
        LinearLayout scoreLine=new LinearLayout(this);scoreLine.setGravity(Gravity.CENTER);
        TextView score=text(String.valueOf(quizScore),48,DARK,true);score.setGravity(Gravity.CENTER);
        TextView points=text("  ОЧКОВ",12,PINK,true);points.setGravity(Gravity.BOTTOM);
        scoreLine.addView(score);scoreLine.addView(points);result.addView(scoreLine,lp(-1,62,0,4,0,8));
        LinearLayout resultStats=new LinearLayout(this);resultStats.setOrientation(LinearLayout.HORIZONTAL);resultStats.setGravity(Gravity.CENTER);resultStats.setPadding(0,dp(7),0,0);
        String[] statValues={String.valueOf(quizRoundCorrect),String.valueOf(quizLevel),String.valueOf(quizBestStreak)};String[] statLabels={"Правильных","Уровень","Лучшая серия"};int[] statColors={0xFFE5F3E9,0xFFE8EFFB,0xFFF0E9FA};
        for(int i=0;i<3;i++){LinearLayout tile=new LinearLayout(this);tile.setOrientation(LinearLayout.VERTICAL);tile.setGravity(Gravity.CENTER);tile.setPadding(dp(4),dp(8),dp(4),dp(8));tile.setBackground(shape(statColors[i],15,0));TextView value=text(statValues[i],18,DARK,true);value.setGravity(Gravity.CENTER);tile.addView(value,lp(-1,-2,0,0,0,2));TextView label=text(statLabels[i],9,MUTED,true);label.setGravity(Gravity.CENTER);tile.addView(label,lp(-1,-2,0,0,0,0));LinearLayout.LayoutParams tileLp=new LinearLayout.LayoutParams(0,dp(58),1f);tileLp.setMargins(dp(3),0,dp(3),0);resultStats.addView(tile,tileLp);}
        result.addView(resultStats,lp(-1,-2,0,0,0,0));
        root.addView(result,lp(-1,-2,0,0,0,8));
        if(timeout||lastMathUserAnswer!=lastMathCorrectAnswer){LinearLayout review=card();review.setPadding(dp(15),dp(13),dp(15),dp(13));addText(review,"РАЗБОР ПРИМЕРА",11,PINK,true);addText(review,lastMathQuestionText+" = "+lastMathCorrectAnswer,19,DARK,true);if(lastMathUserAnswer>=0)addText(review,"Твой ответ: "+lastMathUserAnswer,12,MUTED,false);addText(review,lastMathExplanation,12,MUTED,false);root.addView(review,lp(-1,-2,0,0,0,9));}
        addQuizResultRecord(root,"quiz_best_score");
        addQuizHistoryChart(root,"math");
        Button retry=button("↻  Играть ещё раз",true);retry.setOnClickListener(v->showMathQuiz());root.addView(retry,lp(-1,52,0,0,0,8));
        Button awards=button("🏅  Мои достижения",false);awards.setOnClickListener(v->showMathQuizAchievements());root.addView(awards,lp(-1,48,0,0,0,8));
    }

    /** Persist completed quiz rounds in Room without blocking the UI thread. */
    private void recordQuizAttempt(String subject,int score,int correct,int bestStreak,int difficulty,boolean timed) {
        final QuizAttemptEntity attempt=new QuizAttemptEntity(subject,score,correct,bestStreak,difficulty,timed?1:0,System.currentTimeMillis());
        QUIZ_HISTORY_EXECUTOR.execute(() -> {
            try { StudyHistoryDatabase.getInstance(getApplicationContext()).quizAttemptDao().insert(attempt); }
            catch (Exception error) { Log.w("StudyWithLove","Quiz attempt could not be saved",error); }
        });
    }

    /** Display the last seven active calendar days with daily scores summed. */

    private void addQuizHistoryChart(LinearLayout parent,String subject) {
        try {
            boolean dark=isDarkAppearance();
            LinearLayout chartCard=card();
            chartCard.setOrientation(LinearLayout.VERTICAL);
            chartCard.setPadding(dp(11),dp(8),dp(11),dp(5));

            int savedPeriod=prefs.getInt("quiz_history_period_days",7);
            final int[] selectedPeriod={savedPeriod==30?30:7};
            final BarChart[] chartRef={null};
            LinearLayout heading=new LinearLayout(this);
            heading.setOrientation(LinearLayout.HORIZONTAL);
            heading.setGravity(Gravity.CENTER_VERTICAL);
            TextView title=text("ИСТОРИЯ РЕЗУЛЬТАТОВ",10,PINK,true);
            title.setLetterSpacing(0.045f);
            heading.addView(title,new LinearLayout.LayoutParams(0,-2,1f));
            String[] periodLabels={"7 дней","1 месяц"};
            int[] periodValues={7,30};
            for(int i=0;i<periodValues.length;i++){
                final int period=periodValues[i];
                boolean selected=selectedPeriod[0]==period;
                TextView chip=text(periodLabels[i],10,selected?PINK:MUTED,true);
                chip.setGravity(Gravity.CENTER);
                chip.setPadding(dp(9),dp(7),dp(9),dp(7));
                chip.setBackground(shape(selected?(dark?blendColors(PALE,BG,0.18f):0xFFF0EDFA):Color.TRANSPARENT,12,0));
                chip.setOnClickListener(v->{
                    if(selectedPeriod[0]==period)return;
                    selectedPeriod[0]=period;
                    prefs.edit().putInt("quiz_history_period_days",period).apply();
                    for(int j=1;j<heading.getChildCount();j++){
                        View child=heading.getChildAt(j);
                        boolean active=periodValues[j-1]==period;
                        ((TextView)child).setTextColor(active?PINK:MUTED);
                        child.setBackground(shape(active?(isDarkAppearance()?blendColors(PALE,BG,0.18f):0xFFF0EDFA):Color.TRANSPARENT,12,0));
                    }
                    if(chartRef[0]!=null)loadQuizHistoryChart(chartRef[0],subject,period);
                });
                heading.addView(chip,lp(-2,-2,i==0?0:4,0,0,0));
            }
            chartCard.addView(heading,lp(-1,-2,0,0,0,1));
            chartCard.addView(text("Сумма очков за каждый день",11,MUTED,false),lp(-1,-2,0,2,0,0));
            BarChart chart=new BarChart(this);
            chartRef[0]=chart;
            chart.setRenderer(new RoundedBarChartRenderer(chart,chart.getAnimator(),chart.getViewPortHandler(),dp(4)));
            chart.setNoDataText("Заверши первую игру — здесь появится график");
            chart.setNoDataTextColor(MUTED);
            chart.getDescription().setEnabled(false);
            chart.getLegend().setEnabled(false);
            chart.setTouchEnabled(false);
            chart.setScaleEnabled(false);
            chart.setPinchZoom(false);
            chart.setDrawGridBackground(false);
            chart.setDrawBarShadow(false);
            chart.setDrawValueAboveBar(true);
            chart.setExtraBottomOffset(dp(2));
            chart.setExtraTopOffset(dp(2));
            chart.setExtraLeftOffset(dp(2));
            chart.setExtraRightOffset(dp(2));
            chart.setBackgroundColor(android.graphics.Color.TRANSPARENT);
            chart.getAxisRight().setEnabled(false);
            chart.getAxisLeft().setAxisMinimum(0f);
            chart.getAxisLeft().setDrawAxisLine(false);
            chart.getAxisLeft().setDrawGridLines(true);
            chart.getAxisLeft().setGridColor(dark?0xFF48414D:blendColors(BG,MUTED,0.22f));
            chart.getAxisLeft().setGridLineWidth(0.7f);
            chart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
            chart.getXAxis().setDrawAxisLine(false);
            chart.getXAxis().setDrawLabels(true);
            chart.getXAxis().setDrawGridLines(false);
            chart.getXAxis().setGranularity(1f);
            chart.getXAxis().setAvoidFirstLastClipping(true);
            chart.getXAxis().setTextColor(MUTED);
            chart.getAxisLeft().setTextColor(MUTED);
            chart.getAxisLeft().setTextSize(8f);
            chart.getXAxis().setTextSize(8f);
            chart.getXAxis().setYOffset(1f);
            chartCard.addView(chart,lp(-1,82,0,0,0,0));
            parent.addView(chartCard,lp(-1,-2,0,0,0,10));
            loadQuizHistoryChart(chart,subject,selectedPeriod[0]);
        } catch (Throwable error) {
            Log.e("StudyWithLove","quiz daily history chart failed; keeping quiz result visible",error);
        }
    }

    private void loadQuizHistoryChart(BarChart chart,String subject,int periodDays) {
        QUIZ_HISTORY_EXECUTOR.execute(() -> {
            try {
                List<DailyQuizScore> days=StudyHistoryDatabase.getInstance(getApplicationContext())
                        .quizAttemptDao().getDailyTotals(subject,periodDays);
                runOnUiThread(() -> {
                    if(isFinishing()||isDestroyed())return;
                    if(days==null||days.isEmpty()){
                        chart.clear();
                        chart.invalidate();
                        return;
                    }
                    java.util.Collections.reverse(days);
                    List<BarEntry> entries=new ArrayList<>();
                    List<String> labels=new ArrayList<>();
                    for(int i=0;i<days.size();i++){
                        DailyQuizScore day=days.get(i);
                        entries.add(new BarEntry(i,day.totalScore));
                        labels.add(day.dayLabel);
                    }
                    BarDataSet set=new BarDataSet(entries,"Очки за день");
                    set.setColor(PINK);
                    set.setValueTextColor(DARK);
                    set.setValueTextSize(8f);
                    set.setHighLightColor(PINK);
                    set.setDrawValues(true);
                    BarData data=new BarData(set);
                    data.setBarWidth(0.22f);
                    chart.setData(data);
                    chart.getXAxis().setValueFormatter(new IndexAxisValueFormatter(labels));
                    chart.getXAxis().setLabelCount(Math.min(periodDays==30?6:7,labels.size()),false);
                    chart.getAxisLeft().setGranularity(1f);
                    chart.setFitBars(true);
                    chart.invalidate();
                });
            } catch(Exception error) {
                Log.w("StudyWithLove","Quiz daily history chart unavailable",error);
            }
        });
    }

    /** Lottie animates the result; Konfetti celebrates it with motion preferences respected. */
    private void addQuizVisualCelebration(LinearLayout parent,boolean celebrate) {
        try {
        if(!celebrate)return;
        FrameLayout stage=new FrameLayout(this);
        stage.setClipChildren(false);
        stage.setClipToPadding(false);
        LottieAnimationView animation=new LottieAnimationView(this);
        animation.setAnimation(R.raw.quiz_success);
        animation.setRepeatCount(0);
        animation.setScaleType(ImageView.ScaleType.FIT_CENTER);
        stage.addView(animation,new FrameLayout.LayoutParams(dp(92),dp(92),Gravity.CENTER));
        KonfettiView confetti=new KonfettiView(this);
        stage.addView(confetti,new FrameLayout.LayoutParams(-1,dp(110)));
        parent.addView(stage,lp(-1,104,0,2,0,5));
        animation.playAnimation();
        stage.post(() -> {
            if(!isFinishing()&&!isDestroyed()&&!prefs.getBoolean("reduce_motion",false)
                    &&prefs.getBoolean("celebrations_enabled",true)) {
                EmitterConfig emitter=new Emitter(180L,TimeUnit.MILLISECONDS).max(90);
                Party party=new PartyFactory(emitter).spread(360)
                        .shapes(Arrays.asList(Shape.Square.INSTANCE,Shape.Circle.INSTANCE))
                        .colors(Arrays.asList(0xFF9CB8F2,0xFFC7A9E8,0xFFFFC6D8,0xFFB9DCCB))
                        .setSpeedBetween(0f,22f).position(new Position.Relative(0.5,0.25)).build();
                confetti.start(party);
            }
        });
    
        } catch (Throwable error) { Log.e("StudyWithLove", "quiz celebration failed; keeping quiz result visible", error); }
    }

    private void unlockQuizAward(String key){if(!prefs.getBoolean(key,false)){String date=new SimpleDateFormat("d MMMM yyyy",new Locale("ru")).format(new Date());prefs.edit().putBoolean(key,true).putString("achievement_date_"+key,date).apply();haptic(root,true);celebrate();}}
    private void unlockQuizAwards() {
        int total=prefs.getInt("quiz_total_correct",0),best=prefs.getInt("quiz_best_score",0);
        int[] thresholds={1,5,10,25,50,100};
        for(int i=0;i<thresholds.length;i++)if(total>=thresholds[i])unlockQuizAward("quiz_award_correct_"+thresholds[i]);
        if(quizBestStreak>=5)unlockQuizAward("quiz_award_streak_5");
        if(quizBestStreak>=10)unlockQuizAward("quiz_award_streak_10");
        if(best>=100)unlockQuizAward("quiz_award_score_100");
        if(best>=250)unlockQuizAward("quiz_award_score_250");
        if(quizDifficulty==2&&quizScore>=100)unlockQuizAward("quiz_award_hard");if(total>=200)unlockQuizAward("quiz_award_correct_200");if(total>=500)unlockQuizAward("quiz_award_correct_500");if(quizBestStreak>=15)unlockQuizAward("quiz_award_streak_15");if(best>=500)unlockQuizAward("quiz_award_score_500");if(quizDifficulty==2&&quizScore>=250)unlockQuizAward("quiz_award_hard_250");if(total>=1000)unlockQuizAward("quiz_award_correct_1000");if(quizBestStreak>=20)unlockQuizAward("quiz_award_streak_20");if(best>=750)unlockQuizAward("quiz_award_score_750");if(quizDifficulty==2&&quizScore>=500)unlockQuizAward("quiz_award_hard_500");
    }

    private void showMathQuizAchievements() {
        stopQuizTimer();quizActive=false;currentScreen="math_quiz_awards";
        base("Награды викторины 🏅","Каждая открытая награда — твоя маленькая победа");
        int total=prefs.getInt("quiz_total_correct",0);
        addText(root,"ОТКРЫТО "+countQuizAwards()+" ИЗ 20",12,PINK,true);
        String[][] awards={
            {"🌱","Первый шаг","Решить первый пример","quiz_award_correct_1"},
            {"⭐","Пять побед","Дать 5 правильных ответов","quiz_award_correct_5"},
            {"🧠","Разминка окончена","Дать 10 правильных ответов","quiz_award_correct_10"},
            {"🔥","Двадцать пять","Дать 25 правильных ответов","quiz_award_correct_25"},
            {"💎","Полсотни","Дать 50 правильных ответов","quiz_award_correct_50"},
            {"🌟","Сотня ответов","Дать 100 правильных ответов","quiz_award_correct_100"},
            {"⚡","На одном дыхании","Серия из 5 верных ответов","quiz_award_streak_5"},
            {"🚀","Без остановки","Серия из 10 верных ответов","quiz_award_streak_10"},
            {"🥇","Сотня очков","Набрать 100 очков за забег","quiz_award_score_100"},
            {"🏆","Большая победа","Набрать 250 очков за забег","quiz_award_score_250"},
            {"🔥","Эксперт","Набрать 100 очков на тяжёлой сложности","quiz_award_hard"},{"📘","Двести ответов","Дать 200 правильных ответов","quiz_award_correct_200"},{"🌠","Пятьсот ответов","Дать 500 правильных ответов","quiz_award_correct_500"},{"💫","Длинная серия","15 верных ответов подряд","quiz_award_streak_15"},{"💰","Полтысячи очков","Набрать 500 очков за раунд","quiz_award_score_500"},{"👑","Мастер сложного уровня","Набрать 250 очков на тяжёлой сложности","quiz_award_hard_250"},
            {"🏅","Тысяча ответов","Дать 1000 правильных ответов","quiz_award_correct_1000"},
            {"🌪️","Двадцать подряд","20 верных ответов подряд","quiz_award_streak_20"},
            {"💠","Рекорд 750","Набрать 750 очков за раунд","quiz_award_score_750"},
            {"🏆","Гроссмейстер","Набрать 500 очков на тяжёлой сложности","quiz_award_hard_500"}
        };
        for(String[] a:awards){
            boolean unlocked=prefs.getBoolean(a[3],false);
            LinearLayout item=card();item.setOrientation(LinearLayout.HORIZONTAL);item.setGravity(Gravity.CENTER_VERTICAL);item.setPadding(dp(13),dp(11),dp(13),dp(11));
            TextView icon=text(unlocked?a[0]:"🔒",27,unlocked?PINK:MUTED,true);item.addView(icon,lp(46,48,0,0,10,0));
            LinearLayout words=new LinearLayout(this);words.setOrientation(LinearLayout.VERTICAL);
            addText(words,a[1],14,unlocked?DARK:MUTED,true);addText(words,unlocked?"Открыто · "+a[2]:a[2],11,MUTED,false);
            item.addView(words,new LinearLayout.LayoutParams(0,-2,1f));
            TextView state=text(unlocked?"✓":"···",17,unlocked?PINK:MUTED,true);item.addView(state);
            root.addView(item,lp(-1,-2,0,0,0,7));
        }
    }

    private int countQuizAwards(){
        String[] keys={"quiz_award_correct_1","quiz_award_correct_5","quiz_award_correct_10","quiz_award_correct_25","quiz_award_correct_50","quiz_award_correct_100","quiz_award_streak_5","quiz_award_streak_10","quiz_award_score_100","quiz_award_score_250","quiz_award_hard","quiz_award_correct_200","quiz_award_correct_500","quiz_award_streak_15","quiz_award_score_500","quiz_award_hard_250","quiz_award_correct_1000","quiz_award_streak_20","quiz_award_score_750","quiz_award_hard_500"};
        int n=0;for(String key:keys)if(prefs.getBoolean(key,false))n++;return n;
    }

    private String dailyMotivation() {String last=prefs.getString("last_study_date","");if(!last.isEmpty()&&!todayKey().equals(last)&&!isYesterday(last))return "♡  Давно не занимались? Ничего страшного — начни с 5 минут. Ты справишься.";return "✧  "+messages[Math.floorMod(todayKey().hashCode(),messages.length)]; }
     private String word(int n) { int x=n%10, y=n%100; if(x==1 && y!=11)return "урок"; if(x>=2&&x<=4&&(y<12||y>14))return "урока"; return "уроков"; }
    private boolean viewContainsText(View view,String query){
        if(view==null)return false;
        if(view instanceof TextView){
            CharSequence value=((TextView)view).getText();
            if(value!=null&&value.toString().toLowerCase(Locale.ROOT).contains(query))return true;
        }
        if(view instanceof android.view.ViewGroup){
            android.view.ViewGroup group=(android.view.ViewGroup)view;
            for(int i=0;i<group.getChildCount();i++)if(viewContainsText(group.getChildAt(i),query))return true;
        }
        return false;
    }

    private TextView createStandardBackButton(Runnable action){
        TextView back=text("‹",25,PINK,true);
        back.setGravity(Gravity.CENTER);
        back.setContentDescription("Назад");
        back.setBackground(new android.graphics.drawable.InsetDrawable(shape(themeSurfaceColor(PALE),11,0),dp(8)));
        back.setOnClickListener(v->action.run());
        back.setMinimumWidth(dp(48));back.setMinimumHeight(dp(48));
        return back;
    }

    private void showChapters() {
        currentScreen = "chapters";
        lessonsSearchOpen=false;
        base("", "");
        LinearLayout lessonTop=new LinearLayout(this);
        lessonTop.setGravity(Gravity.CENTER_VERTICAL);
        TextView lessonBack=createStandardBackButton(()->showHome());lessonTop.addView(lessonBack,lp(48,48,0,0,10,0));
        TextView pageTitle=text("Уроки 📚",25,DARK,true);
        pageTitle.setGravity(Gravity.CENTER_VERTICAL);pageTitle.setSingleLine(true);pageTitle.setIncludeFontPadding(false);
        lessonTop.addView(pageTitle,new LinearLayout.LayoutParams(0,dp(44),1f));
        LinearLayout lessonActions=new LinearLayout(this);lessonActions.setGravity(Gravity.CENTER_VERTICAL|Gravity.RIGHT);
        HeaderActionIconView weaknessAction=new HeaderActionIconView(this,0,PINK);
        lessonActions.addView(weaknessAction,lp(40,40,0,0,0,0));weaknessAction.setOnClickListener(v->showWeaknessTrainer());
        HeaderActionIconView search=new HeaderActionIconView(this,1,PINK);
        lessonActions.addView(search,lp(40,40,0,0,0,0));
        HeaderActionIconView orderButton=new HeaderActionIconView(this,2,PINK);
        lessonActions.addView(orderButton,lp(40,40,0,0,0,0));lessonTop.addView(lessonActions,lp(-2,40,0,0,0,0));
        root.addView(lessonTop,lp(-1,46,0,0,0,1));

        LinearLayout inlineSearch=new LinearLayout(this);
        inlineSearch.setGravity(Gravity.CENTER_VERTICAL);
        inlineSearch.setPadding(dp(12),0,dp(8),0);
        inlineSearch.setBackground(shape(themeSurfaceColor(0xFFFFF5F7),15,isDarkAppearance()?0xFF49404B:0xFFF0DCE4));
        TextView inlineSearchIcon=text("⌕",22,PINK,true);
        inlineSearchIcon.setVisibility(View.GONE);
        EditText inlineQuery=new EditText(this);
        inlineQuery.setSingleLine(true);
        inlineQuery.setTextSize(14);
        inlineQuery.setTextColor(DARK);
        inlineQuery.setHintTextColor(MUTED);
        inlineQuery.setHint("Найти предмет или тему");
        inlineQuery.setBackgroundColor(0x00000000);
        inlineQuery.setPadding(0,0,0,0);
        inlineSearch.addView(inlineQuery,new LinearLayout.LayoutParams(0,dp(44),1f));
        TextView closeSearch=text("×",26,PINK,true);
        closeSearch.setGravity(Gravity.CENTER);
        closeSearch.setContentDescription("Закрыть поиск");
        inlineSearch.addView(closeSearch,0,lp(38,44,0,0,8,0));
        TextView clearSearch=text("×",22,MUTED,true);
        clearSearch.setGravity(Gravity.CENTER);
        clearSearch.setVisibility(View.GONE);
        inlineSearch.addView(clearSearch,lp(32,44,0,0,0,0));
        clearSearch.setOnClickListener(v->inlineQuery.setText(""));
        inlineSearch.setVisibility(View.GONE);
        root.addView(inlineSearch,lp(-1,48,0,0,0,5));
        TextView orderLabel=text("МОИ ПРЕДМЕТЫ",12,PINK,true);
        orderLabel.setGravity(Gravity.CENTER_VERTICAL);
        root.addView(orderLabel,lp(-1,27,0,0,0,5));
        inlineSearch.setAlpha(0f);inlineSearch.setTranslationY(-dp(8));
        Runnable closeInlineSearch=()->{
            if(!lessonsSearchOpen)return;
            lessonsSearchOpen=false;
            android.view.inputmethod.InputMethodManager imm=(android.view.inputmethod.InputMethodManager)getSystemService(INPUT_METHOD_SERVICE);
            if(imm!=null)imm.hideSoftInputFromWindow(inlineQuery.getWindowToken(),0);
            inlineSearch.animate().alpha(0f).translationY(-dp(7)).setDuration(150).withEndAction(()->{
                inlineQuery.setText("");root.removeView(inlineSearch);root.removeView(lessonTop);
                root.addView(lessonTop,0);root.addView(inlineSearch,1);
                inlineSearch.setVisibility(View.GONE);inlineSearch.setAlpha(1f);inlineSearch.setTranslationY(0f);
                for(int i=0;i<root.getChildCount();i++)root.getChildAt(i).setVisibility(View.VISIBLE);
            }).start();
        };
        closeSearch.setOnClickListener(v->closeInlineSearch.run());
        search.setOnClickListener(v->{
            if(lessonsSearchOpen){closeInlineSearch.run();return;}
            lessonsSearchOpen=true;
            root.removeView(lessonTop);root.removeView(inlineSearch);
            inlineSearch.setVisibility(View.VISIBLE);inlineSearch.setAlpha(0f);inlineSearch.setTranslationY(-dp(7));
            root.addView(inlineSearch,0);
            inlineSearch.animate().alpha(1f).translationY(0f).setDuration(210).setInterpolator(new android.view.animation.DecelerateInterpolator()).start();
            inlineQuery.requestFocus();
            inlineQuery.post(()->{android.view.inputmethod.InputMethodManager imm=(android.view.inputmethod.InputMethodManager)getSystemService(INPUT_METHOD_SERVICE);if(imm!=null)imm.showSoftInput(inlineQuery,android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT);});
        });
        inlineQuery.addTextChangedListener(new android.text.TextWatcher(){
            public void beforeTextChanged(CharSequence s,int st,int count,int after){}
            public void onTextChanged(CharSequence s,int st,int before,int count){
                String q=s.toString().trim().toLowerCase(Locale.ROOT);
                clearSearch.setVisibility(q.isEmpty()?View.GONE:View.VISIBLE);
                for(int i=0;i<root.getChildCount();i++){
                    View child=root.getChildAt(i);
                    if(child==lessonTop||child==inlineSearch||child==orderLabel)continue;
                    child.setVisibility(q.isEmpty()||viewContainsText(child,q)?View.VISIBLE:View.GONE);
                }
            }
            public void afterTextChanged(android.text.Editable e){}
        });
        orderButton.setOnClickListener(v->{
            String[] labels={"По умолчанию","По названию А—Я","Сначала новые","По прогрессу"};
            String[] values={"default","alpha","new","progress"};
            LinearLayout menuBody=new LinearLayout(this);menuBody.setOrientation(LinearLayout.VERTICAL);menuBody.setPadding(dp(16),dp(10),dp(16),dp(12));menuBody.setBackground(shape(0xFFFFFBFC,22,0xFFF0DCE4));
            TextView menuTitle=text("СОРТИРОВКА ПРЕДМЕТОВ",11,PINK,true);menuTitle.setPadding(dp(5),dp(5),dp(5),dp(10));menuBody.addView(menuTitle);
            android.app.AlertDialog dialog=new android.app.AlertDialog.Builder(dialogContext()).setView(menuBody).create();
            for(int i=0;i<labels.length;i++){final String value=values[i];LinearLayout option=new LinearLayout(this);option.setGravity(Gravity.CENTER_VERTICAL);option.setPadding(dp(12),0,dp(12),0);option.setBackground(shape(prefs.getString("lesson_sort","default").equals(value)?0xFFFFEAF0:0xFFFFFFFF,14,0xFFF3E2E8));TextView label=text(labels[i],14,DARK,prefs.getString("lesson_sort","default").equals(value));option.addView(label,new LinearLayout.LayoutParams(0,dp(48),1f));TextView check=text(prefs.getString("lesson_sort","default").equals(value)?"✓":"",17,PINK,true);option.addView(check);LinearLayout.LayoutParams op=new LinearLayout.LayoutParams(-1,dp(48));op.bottomMargin=dp(7);menuBody.addView(option,op);option.setOnClickListener(q->{prefs.edit().putString("lesson_sort",value).apply();dialog.dismiss();showChapters();});}
            dialog.setOnShowListener(q->{if(dialog.getWindow()!=null){dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);dialog.getWindow().setDimAmount(0.28f);}});dialog.show();polishDialog(dialog);
        });
        List<String> mathTopics=chapters.get("1️⃣ Натуральные числа и действия с ними");int total=0,done=0;for(List<String> topics:chapters.values()){total+=topics.size();done+=countCompleted(topics);}
        int mathTotal=0,mathDone=0;for(Map.Entry<String,List<String>> e:chapters.entrySet())if(!e.getKey().startsWith("CUSTOM:")){mathTotal+=e.getValue().size();mathDone+=countCompleted(e.getValue());}
        LinearLayout math=new LinearLayout(this);math.setOrientation(LinearLayout.VERTICAL);math.setBackground(shape(themeSurfaceColor(PALE),20,0));math.setPadding(dp(2),dp(8),dp(2),dp(8));math.setOnClickListener(v->animateLessonTap(math,()->showMathChapters()));
        LinearLayout mathTop=new LinearLayout(this);mathTop.setGravity(Gravity.CENTER_VERTICAL);TextView mathIcon=text("📐",27,PINK,true);mathTop.addView(mathIcon,lp(42,42,0,0,10,0));LinearLayout mathWords=new LinearLayout(this);mathWords.setOrientation(LinearLayout.VERTICAL);addText(mathWords,"Математика",16,DARK,true);mathTop.addView(mathWords,new LinearLayout.LayoutParams(0,-2,1f));TextView arrow=text("›",25,PINK,false);mathTop.addView(arrow);math.addView(mathTop,lp(-1,-2,0,0,0,7));
        TextView mathCount=text(mathDone+" из "+mathTotal+" тем",12,MUTED,true);mathCount.setGravity(Gravity.CENTER_VERTICAL|Gravity.LEFT);mathCount.setIncludeFontPadding(false);mathCount.setSingleLine(true);math.addView(mathCount,lp(-1,24,0,0,0,2));ProgressBar mathBar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);mathBar.setMax(Math.max(1,mathTotal));mathBar.setProgress(mathDone);mathBar.setProgressTintList(android.content.res.ColorStateList.valueOf(PINK));mathBar.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFFF3E5EA));math.addView(mathBar,lp(-1,6,0,3,0,0));root.addView(math,lp(-1,-2,0,0,0,8));
        Set<String> ids=prefs.getStringSet("custom_lesson_ids",new TreeSet<String>());List<String> lessonOrder=new ArrayList<>(ids);String sort=prefs.getString("lesson_sort","default");if("alpha".equals(sort))java.util.Collections.sort(lessonOrder,(a,b)->prefs.getString("custom_lesson_name_"+a,"").compareToIgnoreCase(prefs.getString("custom_lesson_name_"+b,"")));else if("new".equals(sort))java.util.Collections.sort(lessonOrder,java.util.Collections.reverseOrder());else if("progress".equals(sort))java.util.Collections.sort(lessonOrder,(a,b)->{String na=prefs.getString("custom_lesson_name_"+a,""),nb=prefs.getString("custom_lesson_name_"+b,"");List<String> ta=chapters.get("CUSTOM:"+a+":"+na),tb=chapters.get("CUSTOM:"+b+":"+nb);int ca=ta==null?0:countCompleted(ta),cb=tb==null?0:countCompleted(tb);int sa=ta==null?0:ta.size(),sb=tb==null?0:tb.size();double pa=sa==0?0:(double)ca/sa,pb=sb==0?0:(double)cb/sb;return Double.compare(pb,pa);});
        for(String id:lessonOrder){String name=prefs.getString("custom_lesson_name_"+id,"Мой урок");List<String> topics=chapters.get("CUSTOM:"+id+":"+name);if(topics==null)topics=new ArrayList<>();int c=countCompleted("CUSTOM:"+id+":"+name,topics),n=topics.size();LinearLayout item=new LinearLayout(this);item.setOrientation(LinearLayout.VERTICAL);item.setBackground(shape(themeSurfaceColor(PALE),20,0));item.setPadding(dp(3),dp(8),dp(3),dp(8));LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.CENTER_VERTICAL);TextView emoji=text(prefs.getString("custom_lesson_emoji_"+id,"📚"),25,PINK,true);row.addView(emoji,lp(40,40,0,0,9,0));LinearLayout words=new LinearLayout(this);words.setOrientation(LinearLayout.VERTICAL);addText(words,prefs.getString("custom_lesson_emoji_"+id,"📚")+"  "+name,15,DARK,true);addText(words,c+" из "+n+" тем",11,MUTED,false);row.addView(words,new LinearLayout.LayoutParams(0,-2,1f));TextView go=text("›",24,PINK,false);row.addView(go);item.addView(row);ProgressBar bar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);bar.setMax(Math.max(1,n));bar.setProgress(c);bar.setProgressTintList(android.content.res.ColorStateList.valueOf(PINK));bar.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFFF3E5EA));item.addView(bar,lp(-1,5,0,7,0,0));item.setOnClickListener(v->animateLessonTap(item,()->{selectedChapter="CUSTOM:"+id+":"+name;showTopics(selectedChapter);}));item.setOnLongClickListener(v->{confirmDeleteCustomLesson(id,name);return true;});root.addView(item,lp(-1,-2,0,0,0,7));}
        TextView add=text("＋  Добавить свой урок",14,PINK,true);add.setGravity(Gravity.CENTER);add.setBackgroundColor(android.graphics.Color.TRANSPARENT);add.setPadding(dp(8),dp(5),dp(8),dp(5));add.setOnClickListener(v->addCustomLesson());root.addView(add,lp(-1,42,0,3,0,9));
        String recent=prefs.getString("recent_topic","");String recentChapter=prefs.getString("recent_chapter","");if(!recent.isEmpty()&&!recentChapter.isEmpty()&&chapters.containsKey(recentChapter)){Button last=button("↗  Продолжить: "+recent,false);last.setOnClickListener(v->{selectedChapter=recentChapter;selectedTopic=recent;showTopic(recent);});root.addView(last,lp(-1,46,0,0,0,3));}
        LinearLayout stats=new LinearLayout(this);stats.setOrientation(LinearLayout.VERTICAL);stats.setPadding(dp(2),dp(7),dp(2),dp(4));stats.setBackgroundColor(android.graphics.Color.TRANSPARENT);addText(stats,"ТВОЙ УЧЕБНЫЙ РИТМ",10,PINK,true);addText(stats,done+" из "+total+" тем завершено",15,DARK,true);addText(stats,"Продолжай в своём темпе — каждый пройденный раздел приближает к цели ♡",10,MUTED,false);ProgressBar allBar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);allBar.setMax(Math.max(1,total));allBar.setProgress(done);allBar.setProgressTintList(android.content.res.ColorStateList.valueOf(PINK));allBar.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFFF3E5EA));stats.addView(allBar,lp(-1,5,0,5,0,0));root.addView(stats,lp(-1,-2,0,5,0,2));
    }

    private void showMathChapters() {
        currentScreen = "math_chapters"; base("Математика 📐", "Выбери раздел и продолжай обучение");
        int number = 1;
        for (String chapter : chapters.keySet()) {
            if (chapter.startsWith("CUSTOM:")) continue;
            final String selected = chapter; String pretty = chapter.replaceFirst("^[^ ]+\\s*", "");
            actionRegular("РАЗДЕЛ " + number + "\n" + pretty, chapters.get(chapter).size() + " учебных тем", () -> { selectedChapter = selected; showTopics(selected); }); number++;
        }
    }
    private void addCustomLesson() {
        final String[] chosenEmoji={"📚"};String[] emojis={"📚","📐","🌸","🧪","🌍","🎨","🎵","📝","💡","⭐","📖","✏️","🧠","🔬","🧬","🧮","🗺️","🏛️","🎭","🎹","🪴","🦋","☀️","🌙","💗","💜","🩵","🍀","🌷","🪻","🧸","🐱","🐰","🍓","🍒","🍉","🍰","🧁","☕","🫧","✨","🔥","🏆","🎯","💫","🪄","🧩","🪐","🌈","🦄"};
        LinearLayout dialogBody=new LinearLayout(this);dialogBody.setOrientation(LinearLayout.VERTICAL);dialogBody.setPadding(dp(20),dp(8),dp(20),dp(4));TextView hint=text("Создай отдельный предмет и добавляй в него свои темы. Например: английский, история или биология.",13,MUTED,false);hint.setLineSpacing(dp(3),1f);dialogBody.addView(hint,lp(-1,-2,0,0,0,10));
        LinearLayout emojiRow=new LinearLayout(this);emojiRow.setGravity(Gravity.CENTER_VERTICAL);String[] basicEmojis={"📚","📐","🌸","🧪"};TextView[] basicViews=new TextView[basicEmojis.length];
        Runnable refreshBasic=()->{for(int i=0;i<basicViews.length;i++){boolean on=chosenEmoji[0].equals(basicEmojis[i]);basicViews[i].setBackground(shape(on?0xFFFFE3EC:PALE,13,on?PINK:0));}};
        for(int i=0;i<basicEmojis.length;i++){final String emoji=basicEmojis[i];TextView option=text(emoji,24,DARK,false);option.setGravity(Gravity.CENTER);basicViews[i]=option;LinearLayout.LayoutParams ep=new LinearLayout.LayoutParams(0,dp(48),1f);ep.setMargins(dp(2),0,dp(2),0);emojiRow.addView(option,ep);option.setOnClickListener(v->{chosenEmoji[0]=emoji;refreshBasic.run();});}
        TextView more=text("＋",25,PINK,true);more.setGravity(Gravity.CENTER);more.setContentDescription(translate("Добавить эмодзи к теме"));more.setBackground(shape(0xFFFFF0F4,13,0xFFF2DDE4));emojiRow.addView(more,lp(48,48,3,0,0,0));more.setOnClickListener(v->{android.widget.GridLayout grid=new android.widget.GridLayout(this);grid.setColumnCount(5);for(String emoji:emojis){TextView option=text(emoji,23,DARK,false);option.setGravity(Gravity.CENTER);option.setBackground(shape(chosenEmoji[0].equals(emoji)?0xFFFFE3EC:PALE,12,chosenEmoji[0].equals(emoji)?PINK:0));android.widget.GridLayout.LayoutParams ep=new android.widget.GridLayout.LayoutParams();ep.width=dp(48);ep.height=dp(44);ep.setMargins(dp(2),dp(2),dp(2),dp(2));grid.addView(option,ep);option.setOnClickListener(q->{chosenEmoji[0]=emoji;refreshBasic.run();showAppMessage("Эмодзи выбрано");((android.app.Dialog)grid.getTag()).dismiss();});}android.widget.ScrollView scroll=new android.widget.ScrollView(this);scroll.setPadding(dp(12),dp(8),dp(12),dp(8));scroll.addView(grid);android.app.AlertDialog picker=new android.app.AlertDialog.Builder(dialogContext()).setTitle("Выбери эмодзи").setView(scroll).setNegativeButton("Закрыть",null).create();grid.setTag(picker);picker.show();});
        dialogBody.addView(emojiRow,lp(-1,52,0,0,0,10));EditText input = new EditText(this); input.setSingleLine(true); input.setTextSize(16);input.setPadding(dp(14),dp(8),dp(14),dp(8));input.setTextColor(DARK);input.setHint("Как назовём урок?");input.setBackground(shape(PALE,15,0));input.setHintTextColor(MUTED);dialogBody.addView(input,lp(-1,52,0,0,0,0));
        android.app.AlertDialog addDialog=new android.app.AlertDialog.Builder(dialogContext()).setTitle("♡  Добавить свой урок").setView(dialogBody)
            .setNegativeButton("Отмена", null).setPositiveButton("Создать урок", (d,w) -> {
                String name=input.getText().toString().trim(); if(name.isEmpty()){showAppMessage("Введи название урока");return;}
                String id=String.valueOf(System.currentTimeMillis()); Set<String> ids=new TreeSet<>(prefs.getStringSet("custom_lesson_ids",new TreeSet<String>()));ids.add(id);
                prefs.edit().putStringSet("custom_lesson_ids",ids).putString("custom_lesson_name_"+id,name).putString("custom_lesson_emoji_"+id,chosenEmoji[0]).putStringSet("custom_lesson_topics_"+id,new TreeSet<String>()).apply();
                selectedChapter="CUSTOM:"+id+":"+name;chapters.put(selectedChapter,new ArrayList<String>());showTopics(selectedChapter);
            }).create();
        addDialog.setOnShowListener(v->{if(addDialog.getWindow()!=null)addDialog.getWindow().setBackgroundDrawable(shape(BG,22,0));addDialog.getButton(-1).setTextColor(PINK);addDialog.getButton(-2).setTextColor(MUTED);});
        addDialog.show();polishDialog(addDialog);
    }
    private String topicContentKey(String lessonId,String topic){return "custom_topic_content_"+lessonId+"_"+android.util.Base64.encodeToString(topic.getBytes(java.nio.charset.StandardCharsets.UTF_8),android.util.Base64.URL_SAFE|android.util.Base64.NO_WRAP);}
    private void openCustomTopicDialog(String chapter,String oldName,String oldContent){
        String[] parts=chapter.split(":",3);if(parts.length<3)return;String lessonId=parts[1];
        LinearLayout body=new LinearLayout(this);body.setOrientation(LinearLayout.VERTICAL);body.setPadding(dp(20),dp(8),dp(20),dp(4));
        TextView note=text("Название и материал темы можно будет изменить позже.",12,MUTED,false);body.addView(note,lp(-1,-2,0,0,0,8));
        EditText name=new EditText(this);name.setSingleLine(true);name.setTextSize(16);name.setTextColor(DARK);name.setHint("Название темы");name.setText(oldName==null?"":oldName);styleFormField(name);body.addView(name,lp(-1,50,0,0,0,9));
        EditText content=new EditText(this);content.setTextSize(15);content.setTextColor(DARK);content.setHint("Добавь конспект, объяснение или заметки…");content.setGravity(Gravity.TOP);content.setMinLines(4);content.setText(oldContent);styleFormField(content);body.addView(content,lp(-1,118,0,0,0,0));
        android.app.AlertDialog dialog=new android.app.AlertDialog.Builder(dialogContext()).setTitle(oldName==null?"♡  Новая тема":"✎  Изменить тему").setView(body).setNegativeButton("Отмена",null).setPositiveButton(oldName==null?"Добавить":"Сохранить",null).create();
        dialog.setOnShowListener(v->dialog.getButton(-1).setOnClickListener(q->{
            String n=name.getText().toString().trim();if(n.isEmpty()){name.setError("Введи название");name.requestFocus();return;}
            Set<String> topics=new TreeSet<>(prefs.getStringSet("custom_lesson_topics_"+lessonId,new TreeSet<String>()));
            if(topics.contains(n)&&(oldName==null||!oldName.equals(n))){name.setError("Такая тема уже существует");name.requestFocus();return;}
            SharedPreferences.Editor e=prefs.edit();
            if(oldName!=null&&!oldName.equals(n)){topics.remove(oldName);topics.add(n);int oldProgress=prefs.getInt("progress_"+oldName,0);e.remove("progress_"+oldName).remove("done_"+oldName);if(oldProgress>0)e.putInt("progress_"+n,oldProgress);e.remove(topicContentKey(lessonId,oldName));}else topics.add(n);
            e.putStringSet("custom_lesson_topics_"+lessonId,topics).putString(topicContentKey(lessonId,n),content.getText().toString().trim()).apply();chapters.put(chapter,new ArrayList<>(topics));if(oldName!=null&&oldName.equals(selectedTopic))selectedTopic=n;dialog.dismiss();showTopics(chapter);
        }));
        dialog.show();polishDialog(dialog);
    }
    private void addCustomTopic(String chapter){openCustomTopicDialog(chapter,null,"");}

    private void showTopics(String chapter) {
        currentScreen = "topics";
        boolean customLesson = chapter.startsWith("CUSTOM:");
        base(customLesson ? chapter.split(":", 3)[2] : chapter, "Выбери тему, которую хочешь изучить:");
        List<String> topicOrder=new ArrayList<>(chapters.get(chapter));
        if(customLesson&&"alpha".equals(prefs.getString("lesson_sort","default")))java.util.Collections.sort(topicOrder,String.CASE_INSENSITIVE_ORDER);
        for(String topic:topicOrder){
            int percent=topicProgressForChapter(chapter,topic);
            LinearLayout topicItem=action((percent==100?"✓  ":"♡  ")+topic,"Изучено на "+percent+"%",()->{selectedTopic=topic;showTopic(topic);});
            if(customLesson)topicItem.setOnLongClickListener(v->{confirmDeleteCustomTopic(chapter,topic);return true;});
        }
        if(customLesson){Button addTopic=button("＋  Добавить тему",true);addTopic.setOnClickListener(v->addCustomTopic(chapter));root.addView(addTopic,lp(-1,50,0,10,0,8));}
        // Возврат выполняется стрелкой в верхней панели.
    }

    private void confirmDeleteCustomLesson(String id,String name){
        new android.app.AlertDialog.Builder(dialogContext()).setTitle("Удалить предмет?")
            .setMessage("«"+name+"» и все его темы будут удалены. Это действие нельзя отменить.")
            .setNegativeButton("Отмена",null).setPositiveButton("Удалить",(d,w)->{
                Set<String> ids=new TreeSet<>(prefs.getStringSet("custom_lesson_ids",new TreeSet<String>()));ids.remove(id);
                Set<String> topics=new TreeSet<>(prefs.getStringSet("custom_lesson_topics_"+id,new TreeSet<String>()));
                SharedPreferences.Editor e=prefs.edit().putStringSet("custom_lesson_ids",ids).remove("custom_lesson_name_"+id).remove("custom_lesson_emoji_"+id).remove("custom_lesson_topics_"+id);
                int removedCompleted=0;for(String t:topics){if(prefs.getInt("progress_"+t,0)>=100||prefs.getBoolean("done_"+t,false))removedCompleted++;e.remove(topicContentKey(id,t)).remove("progress_"+t).remove("done_"+t);}if(removedCompleted>0)e.putInt("done_count",Math.max(0,prefs.getInt("done_count",0)-removedCompleted));
                e.apply();chapters.remove("CUSTOM:"+id+":"+name);
                if(selectedChapter!=null&&selectedChapter.startsWith("CUSTOM:"+id+":")){selectedChapter=null;selectedTopic=null;}
                showChapters();showAppMessage("Предмет удалён");
            }).show();
    }

    private void confirmDeleteCustomTopic(String chapter,String topic){
        String[] parts=chapter.split(":",3);if(parts.length<2)return;String id=parts[1];
        new android.app.AlertDialog.Builder(dialogContext()).setTitle("Удалить тему?")
            .setMessage("Тема «"+topic+"» и её учебный материал будут удалены.")
            .setNegativeButton("Отмена",null).setPositiveButton("Удалить",(d,w)->{
                Set<String> topics=new TreeSet<>(prefs.getStringSet("custom_lesson_topics_"+id,new TreeSet<String>()));topics.remove(topic);
                prefs.edit().putStringSet("custom_lesson_topics_"+id,topics).remove(topicContentKey(id,topic)).remove("progress_"+topic).remove("done_"+topic).apply();
                chapters.put(chapter,new ArrayList<>(topics));showTopics(chapter);showAppMessage("Тема удалена");
            }).show();
    }

    private void showTopic(String topic) {
        currentScreen = "topic";
        if(selectedChapter!=null)prefs.edit().putString("recent_chapter",selectedChapter).putString("recent_topic",topic).apply();
        selectedTopic=topic;
        base("Твоя тема 📖", "Учись в своём темпе — каждый шаг важен");
        int percent = topicProgress(topic);
        LinearLayout box = card();
        addText(box, topic, 20, DARK, true);
        String customBody="";if(selectedChapter!=null&&selectedChapter.startsWith("CUSTOM:")){String[] customParts=selectedChapter.split(":",3);if(customParts.length>=2)customBody=prefs.getString(topicContentKey(customParts[1],topic),"");}addText(box,customBody.isEmpty()?"Открой соответствующий урок в учебнике, изучи материал и реши задания. Отмечай свой прогресс — он сохранится автоматически.":customBody,15,MUTED,false);
        topicProgressLabel = text("ТВОЙ ПРОГРЕСС: " + percent + "%", 13, PINK, true); box.addView(topicProgressLabel, lp(-1, -2, 0, 0, 0, 5));
        topicProgressBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal); topicProgressBar.setMax(100); topicProgressBar.setProgress(percent);
        if (Build.VERSION.SDK_INT >= 21) { topicProgressBar.setProgressTintList(android.content.res.ColorStateList.valueOf(PINK)); topicProgressBar.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(themeSurfaceColor(0xFFFFE2EA))); }
        box.addView(topicProgressBar, lp(-1, 8, 0, 0, 0, 5));
        root.addView(box, lp(-1, -2, 0, 0, 0, 14));
        addTopicStudyCard(topic);
        addTopicReflection(topic);
        addOwnQuestionCard(topic);
        addTopicPhoto(topic);
        if(selectedChapter!=null&&selectedChapter.startsWith("CUSTOM:")){String[] cp=selectedChapter.split(":",3);if(cp.length>=2){LinearLayout manage=new LinearLayout(this);Button editTopic=button("✎  Изменить содержание",false),deleteTopic=button("Удалить тему",false);manage.addView(editTopic,new LinearLayout.LayoutParams(0,dp(48),1f));manage.addView(deleteTopic,new LinearLayout.LayoutParams(0,dp(48),1f));editTopic.setOnClickListener(v->openCustomTopicDialog(selectedChapter,topic,prefs.getString(topicContentKey(cp[1],topic),"")));deleteTopic.setOnClickListener(v->{new android.app.AlertDialog.Builder(dialogContext()).setTitle("Удалить тему?").setMessage("Тема и её содержание будут удалены.").setNegativeButton("Отмена",null).setPositiveButton("Удалить",(d,w)->{Set<String> ts=new TreeSet<>(prefs.getStringSet("custom_lesson_topics_"+cp[1],new TreeSet<String>()));ts.remove(topic);prefs.edit().putStringSet("custom_lesson_topics_"+cp[1],ts).remove(topicContentKey(cp[1],topic)).remove("progress_"+topic).remove("done_"+topic).apply();chapters.put(selectedChapter,new ArrayList<>(ts));showTopics(selectedChapter);}).show();});root.addView(manage,lp(-1,48,0,0,0,12));}}

        addText(root, "ОТМЕТИТЬ ПРОГРЕСС", 12, PINK, true);
        LinearLayout levels = new LinearLayout(this);
        levels.setOrientation(LinearLayout.HORIZONTAL);
        int[] values = {25, 50, 75, 100};
        for (int index = 0; index < values.length; index++) {
            final int value = values[index];
            Button b = button(value + "%", percent >= value);
            progressButtons[index] = b;
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, dp(48), 1f);
            params.setMargins(dp(2), dp(4), dp(2), dp(10));
            levels.addView(b, params);
            b.setOnClickListener(v -> {
                int oldProgress=topicProgress(topic); saveTopicProgress(topic,value);
                if(value==100)recordStudyDay(); if(oldProgress<100&&value==100)playTopicCompleteSound();
                refreshTopicProgress(value);
                if (value == 100) showPraise();
            });
        }
        root.addView(levels, lp(-1, -2, 0, 0, 0, 8));

        Button done = button("✅  "+(g("Я позанималась сегодня","Я позанимался сегодня")), true);
        done.setOnClickListener(v -> markDone());
        root.addView(done, lp(-1, 54, 0, 4, 0, 10));
        Button mini=button("📝  Мини-тест по теме · 5 вопросов",true);
        mini.setOnClickListener(v->startMiniTest(topic));
        root.addView(mini,lp(-1,50,0,0,0,14));
    }

    private String topicRule(String topic){
        String t=topic.toLowerCase(new Locale("ru"));
        if(t.contains("процент"))return "1% — это одна сотая часть числа. Чтобы найти p% от числа, умножь число на p/100. Чтобы найти число по его проценту, раздели известную часть на p/100.";
        if(t.contains("пропорц")||t.contains("отношение"))return "В пропорции a/b = c/d произведение крайних членов равно произведению средних: a · d = b · c. В отношении сохраняй один и тот же множитель для обеих величин.";
        if(t.contains("десятич")||t.contains("округлен")||t.contains("среднее"))return "Записывай числа так, чтобы запятые стояли друг под другом. При умножении учитывай общее число знаков после запятой, при делении перенеси запятую в делителе и делимом одинаково.";
        if(t.contains("сокращ"))return "Раздели числитель и знаменатель на одно и то же общее число, отличное от нуля. Значение дроби при этом не меняется.";
        if(t.contains("знаменател"))return "Чтобы сложить или вычесть дроби, сначала приведи их к общему знаменателю. Затем выполни действие с числителями.";
        if(t.contains("сравнен"))return "Сначала приведи числа к сопоставимому виду. Для дробей с одинаковым знаменателем сравни числители; для десятичных дробей сравни разряды слева направо.";
        if(t.contains("смешан"))return "Для сложения или вычитания смешанных чисел отдельно работай с целыми и дробными частями. Если нужно, преобразуй смешанное число в неправильную дробь.";
        if(t.contains("умнож"))return "При умножении дробей перемножь числители и знаменатели. Перед вычислением можно сократить общий множитель по диагонали.";
        if(t.contains("делен"))return "Деление на дробь замени умножением на обратную дробь. Переверни вторую дробь, затем перемножь.";
        if(t.contains("части числа"))return "Чтобы найти часть числа, раздели число на знаменатель и умножь на числитель. Чтобы найти целое по части, выполни обратные действия.";
        if(t.contains("округлен"))return "Посмотри на цифру справа от нужного разряда: 0–4 — оставь разряд без изменения, 5–9 — увеличь его на единицу.";
        if(t.contains("делим")||t.contains("делител")||t.contains("кратн"))return "Делитель делит число без остатка. Кратные получаются умножением числа на натуральные множители.";
        if(t.contains("прост")||t.contains("состав"))return "Простое число имеет ровно два натуральных делителя: 1 и само число. У составного делителей больше двух.";
        if(t.contains("квадрат")||t.contains("куб"))return "Квадрат числа — произведение числа на себя. Куб — произведение трёх одинаковых множителей.";
        if(t.contains("выражен"))return "Соблюдай порядок действий: сначала скобки, затем умножение и деление, после этого сложение и вычитание.";
        if(t.contains("сложен")||t.contains("вычит"))return "При сложении и вычитании выравнивай разряды. Проверяй вычитание обратным сложением.";
        if(t.contains("умножен")||t.contains("делен"))return "Умножение можно проверить делением, а деление — умножением. Следи за разрядами и остатком.";
        return "Прочитай условие, выдели известные данные, выбери подходящее действие и проверь результат обратным действием.";
    }
    private String topicExample(String topic){
        String t=topic.toLowerCase(new Locale("ru"));
        if(t.contains("процент"))return "20% от 150: 150 · 20/100 = 30.";
        if(t.contains("пропорц")||t.contains("отношение"))return "2 : 3 = 8 : 12, потому что обе части первого отношения умножили на 4.";
        if(t.contains("десятич"))return "2,4 + 0,35 = 2,75. Запятые записываем друг под другом.";
        if(t.contains("сокращ"))return "6/8 = 3/4: делим числитель и знаменатель на 2.";
        if(t.contains("знаменател"))return "1/3 + 1/4 = 4/12 + 3/12 = 7/12.";
        if(t.contains("сравнен"))return "3/8 меньше 5/8, потому что знаменатели одинаковы, а 3 меньше 5.";
        if(t.contains("смешан"))return "2 1/3 = (2 · 3 + 1)/3 = 7/3.";
        if(t.contains("умнож"))return "2/3 · 3/5 = 6/15 = 2/5.";
        if(t.contains("делен"))return "2/3 ÷ 4/5 = 2/3 · 5/4 = 10/12 = 5/6.";
        if(t.contains("части числа"))return "3/4 от 20: 20 ÷ 4 · 3 = 15.";
        if(t.contains("округлен"))return "7,46 до десятых = 7,5.";
        if(t.contains("квадрат"))return "6² = 6 · 6 = 36; 6³ = 6 · 6 · 6 = 216.";
        if(t.contains("выражен"))return "8 + 3 · 4 = 8 + 12 = 20.";
        return "Если 24 разделить на 6, получится 4; проверка: 4 · 6 = 24.";
    }
    private void addTopicStudyCard(String topic){
        LinearLayout c=card();c.setOrientation(LinearLayout.HORIZONTAL);c.setGravity(Gravity.CENTER_VERTICAL);c.setPadding(dp(16),dp(13),dp(14),dp(13));
        c.setBackground(shape(themeSurfaceColor(0xFFFFF4F8),18,blendColors(PINK,0xFFFFFFFF,0.62f)));
        LinearLayout copy=new LinearLayout(this);copy.setOrientation(LinearLayout.VERTICAL);
        addText(copy,"💡  КАРТОЧКА ТЕМЫ",11,PINK,true);addText(copy,"Правило, пример и шаги решения",14,DARK,true);
        TextView arrow=text("›",28,PINK,true);arrow.setGravity(Gravity.CENTER);
        c.addView(copy,new LinearLayout.LayoutParams(0,-2,1f));c.addView(arrow,lp(28,38,0,0,0,0));
        c.setClickable(true);c.setFocusable(true);
        c.setOnClickListener(v->{
            String lower=topic.toLowerCase(new Locale("ru"));
            String[] steps=lower.contains("знаменател")?new String[]{"Найди общий знаменатель для дробей","Преобразуй дроби, сохранив их значения","Выполни действие с числителями и сократи ответ"}:lower.contains("процент")?new String[]{"Переведи процент в дробь со знаменателем 100","Умножь исходное число на эту дробь","Проверь, соответствует ли результат условию"}:lower.contains("десятич")?new String[]{"Выравняй запятые и разряды","Выполни действие по разрядам","Проверь положение запятой в результате"}:lower.contains("смешан")?new String[]{"Преобразуй смешанные числа в неправильные дроби","Выполни действие с дробями","Сократи ответ и при необходимости верни смешанное число"}:lower.contains("делен")?new String[]{"Запиши обратную дробь для делителя","Замени деление умножением","Перемножь и сократи результат"}:new String[]{"Прочитай условие и выдели известные данные","Выбери подходящее правило и выполни действие","Проверь ответ обратным действием"};
            StringBuilder details=new StringBuilder("Главное правило\n").append(topicRule(topic)).append("\n\nПример решения\n").append(topicExample(topic)).append("\n\nШаги решения\n");
            for(int i=0;i<steps.length;i++)details.append(i+1).append(". ").append(steps[i]).append(i==steps.length-1?"":"\n");
            new android.app.AlertDialog.Builder(dialogContext()).setTitle("Карточка темы · "+topic).setMessage(details.toString()).setPositiveButton("Понятно",null).show();
        });
        root.addView(c,lp(-1,-2,0,0,0,12));
    }
    private void addTopicReflection(String topic){
        LinearLayout c=card();addText(c,"✍️  ОБЪЯСНИ СВОИМИ СЛОВАМИ",11,PINK,true);addText(c,"Представь, что объясняешь правило другу. Что самое важное нужно запомнить?",13,MUTED,false);
        EditText explanation=new EditText(this);explanation.setHint("Я понял(а), что...");explanation.setTextSize(14);explanation.setTextColor(DARK);explanation.setGravity(Gravity.TOP);explanation.setMinLines(3);explanation.setPadding(dp(12),dp(9),dp(12),dp(9));explanation.setBackground(shape(0xFFFFFBFC,14,0xFFEADDE2));String saved=prefs.getString("topic_explanation_"+topicStorageSuffix(selectedChapter,topic),"");explanation.setText(saved);c.addView(explanation,lp(-1,96,0,7,0,8));
        Button save=button("Сохранить объяснение в дневник",false);save.setOnClickListener(v->{String value=explanation.getText().toString().trim();if(value.isEmpty()){explanation.setError("Напиши объяснение");return;}String id=String.valueOf(System.currentTimeMillis());String entry="Моё объяснение темы «"+topic+"»:\\n"+value;Set<String> ids=new TreeSet<>(prefs.getStringSet("diary_ids",new TreeSet<String>()));ids.add(id);prefs.edit().putString("topic_explanation_"+topicStorageSuffix(selectedChapter,topic),value).putString("diary_"+id,entry).putString("diary_tag_"+id,"Учёба").putStringSet("diary_ids",ids).apply();showAppMessage("Объяснение сохранено в дневник ♡");});c.addView(save,lp(-1, 48,0,0,0,0));root.addView(c,lp(-1,-2,0,0,0,12));
    }
    private void addTopicPhoto(String topic){
        String suffix=topicStorageSuffix(selectedChapter,topic),key="topic_photo_"+suffix,uri=prefs.getString(key,""),file=prefs.getString("topic_photo_file_"+suffix,"");LinearLayout c=card();addText(c,"📷  ФОТО ЗАДАЧИ",11,PINK,true);addText(c,"Сохрани снимок задания из учебника, чтобы вернуться к нему позже.",12,MUTED,false);
        if(!uri.isEmpty()||!file.isEmpty()){try{ImageView image=new ImageView(this);image.setScaleType(ImageView.ScaleType.CENTER_INSIDE);image.setBackground(shape(blendColors(PALE,BG,0.28f),14,0));c.addView(image,lp(-1,190,0,6,0,7));Object source=file.isEmpty()?android.net.Uri.parse(uri):file;Glide.with(this).load(source).placeholder(shape(blendColors(PALE,BG,0.28f),14,0)).error(shape(blendColors(PALE,BG,0.28f),14,0)).into(image);}catch(Exception ignored){}}
        LinearLayout actions=new LinearLayout(this);actions.setOrientation(LinearLayout.HORIZONTAL);Button camera=button("📷  Камера",false),gallery=button("Из галереи",false);actions.addView(camera,new LinearLayout.LayoutParams(0,dp(48),1f));actions.addView(gallery,new LinearLayout.LayoutParams(0,dp(48),1f));camera.setOnClickListener(v->{Intent take=new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);if(take.resolveActivity(getPackageManager())!=null)startActivityForResult(take,PICK_TOPIC_CAMERA);else showAppMessage("Камера недоступна");});gallery.setOnClickListener(v->{Intent pick=new Intent(Intent.ACTION_OPEN_DOCUMENT);pick.addCategory(Intent.CATEGORY_OPENABLE);pick.setType("image/*");pick.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION|Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);startActivityForResult(pick,PICK_TOPIC_PHOTO);});c.addView(actions,lp(-1,48,0,5,0,0));root.addView(c,lp(-1,-2,0,0,0,12));
    }
    private void loadQuestionBank(){
        questionBank.clear();
        try(java.io.InputStream in=getAssets().open("question_bank.json")){
            java.io.ByteArrayOutputStream out=new java.io.ByteArrayOutputStream();byte[] buffer=new byte[8192];int n;while((n=in.read(buffer))>0)out.write(buffer,0,n);
            org.json.JSONObject data=new org.json.JSONObject(new String(out.toByteArray(),java.nio.charset.StandardCharsets.UTF_8));
            org.json.JSONArray all=data.getJSONArray("questions");
            for(int i=0;i<all.length();i++){
                org.json.JSONObject item=all.getJSONObject(i);String topic=item.getString("topic"),type=item.optString("type","choice"),answer=item.optString("answer","");
                org.json.JSONArray arr=item.optJSONArray("options");String[] options=null;int correct=-1;
                if(arr!=null){options=new String[arr.length()];for(int k=0;k<arr.length();k++){options[k]=arr.getString(k);if(options[k].trim().equalsIgnoreCase(answer.trim()))correct=k;}}
                MiniQuestion q=new MiniQuestion(item.getString("prompt"),options,correct,item.optString("explanation",""),type,answer);q.topic=topic;
                List<MiniQuestion> list=questionBank.get(topic);if(list==null){list=new ArrayList<>();questionBank.put(topic,list);}list.add(q);
            }
        }catch(Exception e){android.util.Log.e("StudyWithLove","Question bank load failed",e);}
        Set<String> customCards=prefs.getStringSet("custom_question_cards",new TreeSet<String>());
        for(String payload:customCards){try{org.json.JSONObject item=new org.json.JSONObject(payload);String topic=item.optString("topic",""),prompt=item.optString("prompt","").trim(),answer=item.optString("answer","").trim();if(topic.isEmpty()||prompt.isEmpty()||answer.isEmpty())continue;List<MiniQuestion> list=questionBank.get(topic);if(list==null){list=new ArrayList<>();questionBank.put(topic,list);}boolean duplicate=false;for(MiniQuestion existing:list)if(normalizeAnswer(existing.prompt).equals(normalizeAnswer(prompt))){duplicate=true;break;}if(!duplicate){MiniQuestion q=new MiniQuestion(prompt,null,-1,item.optString("note",""),"input",answer);q.topic=topic;list.add(q);}}catch(Exception ignored){}}
    }
    private void addOwnQuestionCard(String topic){
        Set<String> saved=prefs.getStringSet("custom_question_cards",new TreeSet<String>());int count=0;for(String payload:saved)try{if(topic.equals(new org.json.JSONObject(payload).optString("topic","")))count++;}catch(Exception ignored){}
        LinearLayout section=card();addText(section,"✎  МОИ КАРТОЧКИ И ЗАМЕТКИ",11,PINK,true);addText(section,"Добавляй свои вопросы прямо во время учёбы. Они сохраняются на устройстве и попадут в мини-тесты этой темы.",12,MUTED,false);addText(section,"Сохранено карточек: "+count,12,DARK,true);
        Button add=button("＋  Быстро добавить карточку",true);section.addView(add,lp(-1, 48,0,5,0,0));
        add.setOnClickListener(v->{
            LinearLayout form=new LinearLayout(this);form.setOrientation(LinearLayout.VERTICAL);form.setPadding(dp(4),dp(4),dp(4),dp(2));
            EditText prompt=new EditText(this);prompt.setHint("Вопрос или формулировка правила");prompt.setMinLines(2);prompt.setGravity(Gravity.TOP);prompt.setTextSize(14);styleFormField(prompt);form.addView(prompt,lp(-1,78,0,0,0,8));
            EditText answer=new EditText(this);answer.setHint("Краткий правильный ответ");answer.setSingleLine(true);answer.setTextSize(14);styleFormField(answer);form.addView(answer,lp(-1,48,0,0,0,8));
            EditText note=new EditText(this);note.setHint("Пояснение или заметка (необязательно)");note.setMinLines(2);note.setGravity(Gravity.TOP);note.setTextSize(13);styleFormField(note);form.addView(note,lp(-1,68,0,0,0,0));
            android.app.AlertDialog dialog=new android.app.AlertDialog.Builder(dialogContext()).setTitle("Новая карточка").setView(form).setNegativeButton("Отмена",null).setPositiveButton("Сохранить",null).create();dialog.setOnShowListener(d->dialog.getButton(-1).setOnClickListener(v2->{
                String p=prompt.getText().toString().trim(),a=answer.getText().toString().trim(),n=note.getText().toString().trim();
                if(p.length()<5||p.length()>240){prompt.setError("Вопрос должен содержать от 5 до 240 символов");return;}
                if(a.isEmpty()||a.length()>120){answer.setError("Ответ должен содержать от 1 до 120 символов");return;}
                if(n.length()>400){note.setError("Пояснение — не более 400 символов");return;}
                List<MiniQuestion> existing=questionBank.get(topic);if(existing!=null)for(MiniQuestion q:existing)if(normalizeAnswer(q.prompt).equals(normalizeAnswer(p))){prompt.setError("Такой вопрос уже есть в этой теме");return;}
                int ownCount=0;for(String raw:prefs.getStringSet("custom_question_cards",new TreeSet<String>()))try{if(topic.equals(new org.json.JSONObject(raw).optString("topic","")))ownCount++;}catch(Exception ignored){}
                if(ownCount>=100){showAppMessage("В одной теме можно сохранить не более 100 карточек");return;}
                try{org.json.JSONObject item=new org.json.JSONObject();item.put("topic",topic);item.put("prompt",p);item.put("answer",a);item.put("note",n);Set<String> cards=new TreeSet<>(prefs.getStringSet("custom_question_cards",new TreeSet<String>()));cards.add(item.toString());prefs.edit().putStringSet("custom_question_cards",cards).apply();loadQuestionBank();dialog.dismiss();showTopic(topic);showAppMessage("Карточка сохранена ♡");}catch(Exception ex){showAppWarning("Не удалось сохранить карточку");}
            }));dialog.show();polishDialog(dialog);
        });
        Button manage=button("Мои карточки · посмотреть и удалить",false);section.addView(manage,lp(-1, 48,0,6,0,0));
        manage.setOnClickListener(v->{List<String> payloads=new ArrayList<>(),labels=new ArrayList<>();for(String raw:prefs.getStringSet("custom_question_cards",new TreeSet<String>()))try{org.json.JSONObject item=new org.json.JSONObject(raw);if(topic.equals(item.optString("topic",""))){payloads.add(raw);labels.add(item.optString("prompt","Карточка"));}}catch(Exception ignored){}if(payloads.isEmpty()){showAppMessage("В этой теме пока нет своих карточек");return;}new android.app.AlertDialog.Builder(dialogContext()).setTitle("Мои карточки").setItems(labels.toArray(new String[0]),(dlg,index)->{String raw=payloads.get(index);try{org.json.JSONObject item=new org.json.JSONObject(raw);new android.app.AlertDialog.Builder(dialogContext()).setTitle(item.optString("prompt","Карточка")).setMessage("Ответ: "+item.optString("answer","")+(item.optString("note","").isEmpty()?"":"\\n\\nЗаметка: "+item.optString("note",""))).setNegativeButton("Закрыть",null).setPositiveButton("Удалить",(d,w)->{Set<String> cards=new TreeSet<>(prefs.getStringSet("custom_question_cards",new TreeSet<String>()));cards.remove(raw);prefs.edit().putStringSet("custom_question_cards",cards).apply();loadQuestionBank();showTopic(topic);}).show();}catch(Exception ignored){}}).show();});
        root.addView(section,lp(-1,-2,0,0,0,12));
    }
    private void startMiniTest(String topic){
        miniTopic=topic;miniQuestions.clear();miniWrongQuestions.clear();miniDeferredFeedback.setLength(0);miniScore=0;weaknessTrainingMode=false;miniResultSaved=false;
        List<MiniQuestion> bank=questionBank.get(topic);
        if(bank!=null&&!bank.isEmpty()){
            List<MiniQuestion> shuffled=new ArrayList<>(bank);java.util.Collections.shuffle(shuffled,quizRandom);
            miniQuestions.addAll(shuffled.subList(0,Math.min(5,shuffled.size())));
        }else for(int i=0;i<5;i++)miniQuestions.add(makeMiniQuestion(topic));
        renderMiniTest(0,false);
    }
    private void startWeaknessTraining(){
        miniTopic="Мои слабые места";miniQuestions.clear();miniWrongQuestions.clear();miniDeferredFeedback.setLength(0);miniScore=0;weaknessTrainingMode=true;miniResultSaved=false;
        mistakeStore().migrateLegacy(prefs);
        long nextDue=Long.MAX_VALUE;for(String payload:mistakeStore().newestPayloads(10)){try{org.json.JSONObject o=new org.json.JSONObject(payload);long due=o.optLong("next_review_at",0L);if(due>System.currentTimeMillis()){nextDue=Math.min(nextDue,due);continue;}org.json.JSONArray a=o.optJSONArray("options");String[] opts=null;int correct=-1;if(a!=null){opts=new String[a.length()];for(int i=0;i<a.length();i++){opts[i]=a.getString(i);if(opts[i].equalsIgnoreCase(o.optString("answer")))correct=i;}}MiniQuestion restored=new MiniQuestion(o.optString("prompt"),opts,correct,o.optString("explanation"),o.optString("type","choice"),o.optString("answer"));restored.topic=o.optString("topic","");miniQuestions.add(restored);}catch(Exception ignored){}}
        if(miniQuestions.isEmpty()){showWeaknessTrainer();if(nextDue!=Long.MAX_VALUE)showAppMessage("Следующее повторение запланировано на "+new SimpleDateFormat("dd.MM.yyyy",Locale.getDefault()).format(new Date(nextDue)));return;}renderMiniTest(0,false);
    }
    private String classifyMistake(MiniQuestion q,String userAnswer){String t=(q.topic+" "+q.prompt).toLowerCase(new Locale("ru"));if(t.contains("сокращ"))return "Сокращение";if(t.contains("знаменател"))return "Общий знаменатель";if(t.contains("округлен")||t.contains("десятич")||t.contains("запят"))return "Запятая или разряд";if(t.contains("вычит")||q.prompt.contains("−")||q.prompt.contains(" - "))return "Знак действия";if(t.contains("делен"))return "Деление";return "Вычисление";}
    private void recordMistake(MiniQuestion q,String userAnswer){
        try{
            org.json.JSONObject o=new org.json.JSONObject();o.put("topic",q.topic==null||q.topic.isEmpty()?miniTopic:q.topic);o.put("next_review_at",System.currentTimeMillis()+Math.max(1,prefs.getInt("weakness_review_interval_days",1))*86400000L);o.put("kind",classifyMistake(q,userAnswer));o.put("type",q.type);o.put("prompt",q.prompt);o.put("answer",q.answer);o.put("user_answer",userAnswer);o.put("explanation",q.explanation);
            org.json.JSONArray a=new org.json.JSONArray();if(q.options!=null)for(String option:q.options)a.put(option);o.put("options",a);
            String topic=q.topic==null||q.topic.isEmpty()?miniTopic:q.topic;mistakeStore().migrateLegacy(prefs);mistakeStore().save(topic,q.prompt,o.toString());
        }catch(Exception ignored){}
    }
    private void clearMistake(MiniQuestion q){
        try{mistakeStore().migrateLegacy(prefs);String topic=q.topic==null?"":q.topic;mistakeStore().delete(topic,q.prompt);}catch(Exception ignored){}
    }
    private String normalizeAnswer(String value){return value==null?"":value.trim().toLowerCase(new Locale("ru")).replace(" ","").replace(",",".").replace("−","-");}
    private void acceptMiniAnswer(MiniQuestion q,String userAnswer,int index,boolean wrongOnly,View source){
        boolean correct=normalizeAnswer(userAnswer).equals(normalizeAnswer(q.answer));
        if(correct){miniScore++;clearMistake(q);haptic(source,true);playCorrectAnswerSound();}else{miniWrongQuestions.add(q);recordMistake(q,userAnswer);haptic(source,false);if(source!=null)source.animate().translationX(dp(8)).setDuration(45).withEndAction(()->source.animate().translationX(-dp(8)).setDuration(45).withEndAction(()->source.animate().translationX(0).setDuration(45).start()).start()).start();}
        if(source instanceof Button){Button chosen=(Button)source;chosen.setBackground(shape(quizFeedbackBackground(correct),22,quizFeedbackBorder(correct)));chosen.setTextColor(quizFeedbackText(correct));new Handler(android.os.Looper.getMainLooper()).postDelayed(()->{if(!isFinishing()){chosen.setBackground(shape(0xFFFFFFFF,22,0xFFEADDE2));chosen.setTextColor(DARK);}},1050);}
        boolean immediate=prefs.getBoolean("show_correct_immediately",true);
        if(!correct&&!immediate){if(miniDeferredFeedback.length()>0)miniDeferredFeedback.append("\\n\\n");miniDeferredFeedback.append("• ").append(q.prompt).append("\\nПравильный ответ: ").append(q.answer).append("\\n").append(q.explanation);}
        TextView feedback=text(correct?"✓  Верно! "+q.explanation:immediate?("✦  Правильный ответ: "+q.answer+"\\n"+q.explanation):"Ответ сохранён. Разбор появится в конце теста.",13,correct?0xFF287A43:0xFF9B4A58,true);feedback.setPadding(dp(12),dp(10),dp(12),dp(10));feedback.setBackground(shape(correct?0xFFF0F8F1:0xFFFFF2F2,14,0));root.addView(feedback,lp(-1,-2,0,7,0,4));
        if(!correct){
            Button explainAi=button("✧  Объясни эту ошибку",false);
            explainAi.setContentDescription("Попросить ИИ объяснить ошибку в задании");
            explainAi.setOnClickListener(v->{
                Intent intent=new Intent(this,AiTutorActivity.class);
                String context="Помоги разобраться с ошибкой в учебном задании. Тема: "+(q.topic==null||q.topic.isEmpty()?miniTopic:q.topic)+". Вопрос: "+q.prompt+". Мой неверный ответ: "+userAnswer+". Правильный ответ: "+q.answer+". Краткое объяснение: "+q.explanation+". Объясни пошагово и доброжелательно, не просто сообщай ответ.";
                intent.putExtra("study_context",context);
                intent.putExtra("offline_fallback","Нет интернета — вот разбор из банка:\n\nТема: "+(q.topic==null||q.topic.isEmpty()?miniTopic:q.topic)+"\nЗадание: "+q.prompt+"\nПравильный ответ: "+q.answer+"\n\n"+q.explanation);
                startActivity(intent);
            });
            root.addView(explainAi,lp(-1,48,0,0,0,4));
        }
        if(!wrongOnly){Button similar=button("↻  Дай похожую задачу",false);similar.setOnClickListener(v->{MiniQuestion next=makeMiniQuestion(q.topic==null||q.topic.isEmpty()?miniTopic:q.topic);miniQuestions.add(Math.min(index+1,miniQuestions.size()),next);showAppMessage("Похожая задача добавлена в тест");});root.addView(similar,lp(-1,46,0,0,0,4));}
        new Handler(Looper.getMainLooper()).postDelayed(()->{if(!isFinishing())renderMiniTest(index+1,wrongOnly);},correct?1050:3500);
    }
    private MiniQuestion makeMiniQuestion(String topic){
        String t=topic.toLowerCase(new Locale("ru"));
        boolean pct=t.contains("процент")||t.contains("отношение")||t.contains("пропорц");
        boolean dec=t.contains("десятич")||t.contains("округлен")||t.contains("среднее арифмет");
        boolean frac=t.contains("дроб")||t.contains("смешан")||t.contains("часть числа")||t.contains("числа по его части");
        int answer;String prompt,explain;boolean decimalAnswer=false;
        if(pct){int a=20+quizRandom.nextInt(181);if(t.contains("пропорц")||t.contains("отношение")){int unitPrice=2+quizRandom.nextInt(6),baseCount=2+quizRandom.nextInt(5);answer=unitPrice*2;prompt=baseCount+" одинаковых предмета стоят "+(unitPrice*baseCount)+". Сколько стоят "+(baseCount*2)+" таких предметов?";explain="Количество увеличилось в 2 раза, значит стоимость тоже: "+(unitPrice*baseCount)+" · 2 = "+answer+".";}else{int p=10*(1+quizRandom.nextInt(8));answer=a*p/100;prompt="Найди "+p+"% от "+a;explain=p+"% от "+a+" = "+answer+".";}}
        else if(dec){decimalAnswer=true;int a=12+quizRandom.nextInt(80),b=11+quizRandom.nextInt(70);answer=a+b;prompt="Вычисли "+String.format(Locale.GERMANY,"%.1f",a/10.0)+" + "+String.format(Locale.GERMANY,"%.1f",b/10.0);explain=String.format(Locale.GERMANY,"%.1f + %.1f = %.1f",a/10.0,b/10.0,answer/10.0);}
        else if(frac){int d=2+quizRandom.nextInt(8),n=2+quizRandom.nextInt(9);answer=n;prompt="Найди 1/"+d+" от "+(d*n);explain="Одна "+1+"/"+d+" часть от "+(d*n)+" равна "+answer+".";}
        else{int a=17+quizRandom.nextInt(70),b=6+quizRandom.nextInt(30);answer=a+b;prompt="Вычисли "+a+" + "+b;explain=a+" + "+b+" = "+answer+".";}
        List<Integer> order=new ArrayList<>();order.add(answer);int attempts=0;while(order.size()<4&&attempts++<100){int delta=1+quizRandom.nextInt(9);int candidate=answer+(quizRandom.nextBoolean()?delta:-delta);if(candidate>=0&&!order.contains(candidate))order.add(candidate);}while(order.size()<4)order.add(answer+order.size()+attempts++);
        java.util.Collections.shuffle(order,quizRandom);String[] opts=new String[4];int correct=0;for(int i=0;i<4;i++){opts[i]=decimalAnswer?String.format(Locale.GERMANY,"%.1f",order.get(i)/10.0):String.valueOf(order.get(i));if(order.get(i)==answer)correct=i;}
        MiniQuestion generated=new MiniQuestion(prompt,opts,correct,explain,"choice",opts[correct]);generated.topic=topic;return generated;
    }
    private void renderMiniTest(int index,boolean wrongOnly){
        List<MiniQuestion> list=wrongOnly?miniWrongQuestions:miniQuestions;
        if(index>=list.size()){showMiniTestResult(wrongOnly);return;}
        currentScreen="mini_test";base((weaknessTrainingMode?"Мои слабые места":"Мини-тест")+" · "+(index+1)+"/"+list.size(),"Отвечай в своём темпе — после ответа будет короткое объяснение");
        MiniQuestion original=list.get(index);MiniQuestion q=new MiniQuestion(original.prompt,original.options==null?null:original.options.clone(),original.correct,original.explanation,original.type,original.answer);q.topic=original.topic;if(q.options!=null)java.util.Collections.shuffle(java.util.Arrays.asList(q.options),quizRandom);LinearLayout panel=card();panel.setPadding(dp(16),dp(18),dp(16),dp(18));addText(panel,"ВОПРОС "+(index+1)+" ИЗ "+list.size(),11,PINK,true);addText(panel,q.type.equals("input")?"✍️  ВПИШИ ОТВЕТ":q.type.equals("true_false")?"⚖️  ВЕРНО ИЛИ НЕВЕРНО":q.type.equals("find_error")?"🔎  НАЙДИ ОШИБКУ":"ВЫБЕРИ ОТВЕТ",10,MUTED,true);addText(panel,q.prompt,20,DARK,true);root.addView(panel,lp(-1,-2,0,0,0,14));
        final boolean[] answered={false};
        if("input".equals(q.type)){
            EditText input=new EditText(this);input.setSingleLine(true);input.setTextSize(19);input.setTextColor(DARK);input.setHint("Твой ответ");input.setPadding(dp(14),dp(8),dp(14),dp(8));input.setBackground(shape(0xFFFFFFFF,15,0xFFEADDE2));root.addView(input,lp(-1,52,0,0,0,9));
            Button submit=button("Проверить ответ",true);root.addView(submit,lp(-1,48,0,0,0,8));submit.setOnClickListener(v->{if(answered[0])return;String value=input.getText().toString();if(value.trim().isEmpty()){input.setError("Введи ответ");return;}answered[0]=true;acceptMiniAnswer(q,value,index,wrongOnly,submit);});
        }else{
            String[] opts=q.options==null?new String[]{"Верно","Неверно"}:q.options;Button[] answerButtons=new Button[opts.length];
            for(int i=0;i<opts.length;i++){final String answer=opts[i];Button b=button(answer,false);answerButtons[i]=b;b.setTextSize(17);root.addView(b,lp(-1,50,0,0,0,8));b.setOnClickListener(v->{if(answered[0])return;answered[0]=true;for(int k=0;k<opts.length;k++){Button choice=answerButtons[k];boolean isRight=normalizeAnswer(opts[k]).equals(normalizeAnswer(q.answer));if(isRight){choice.setBackground(shape(0xFFE4F4E8,22,0xFF75B987));choice.setTextColor(0xFF287A43);}else if(choice==b){choice.setBackground(shape(0xFFFFE8E8,22,0xFFE58A8A));choice.setTextColor(0xFFB64242);}}acceptMiniAnswer(q,answer,index,wrongOnly,b);new Handler(android.os.Looper.getMainLooper()).postDelayed(()->{for(Button option:answerButtons){option.setBackground(shape(0xFFFFFFFF,22,0xFFEADDE2));option.setTextColor(DARK);}},260);});}
        }
        if(!q.explanation.isEmpty()){TextView hint=text("После ответа появится разбор решения",11,MUTED,false);root.addView(hint,lp(-1,-2,0,3,0,0));}
        Button quit=button("Завершить тест",false);quit.setOnClickListener(v->showMiniTestResult(wrongOnly));root.addView(quit,lp(-1,48,0,8,0,0));
    }
    private void saveMiniTestResult(){try{org.json.JSONObject o=new org.json.JSONObject();o.put("topic",miniTopic);o.put("score",miniScore);o.put("total",miniQuestions.size());o.put("wrong",miniWrongQuestions.size());o.put("date",todayKey());String key="test_result_"+System.currentTimeMillis();prefs.edit().putString(key,o.toString()).apply();List<String> keys=new ArrayList<>();for(String k:prefs.getAll().keySet())if(k.startsWith("test_result_"))keys.add(k);java.util.Collections.sort(keys);for(int i=0;i<keys.size()-100;i++)prefs.edit().remove(keys.get(i)).apply();}catch(Exception ignored){}}
    private void showMiniTestResult(boolean wrongOnly){
        currentScreen="mini_test_result";base(weaknessTrainingMode?"Результат тренажёра":"Результат мини-теста","Ошибки — это подсказка, что повторить");if(!miniResultSaved){saveMiniTestResult();miniResultSaved=true;}
        int total=miniQuestions.size();if(miniDeferredFeedback.length()>0){LinearLayout review=card();addText(review,"РАЗБОР ОТВЕТОВ",12,PINK,true);addText(review,miniDeferredFeedback.toString(),13,DARK,false);root.addView(review,lp(-1,-2,0,0,0,12));}LinearLayout resultCard=card();resultCard.setGravity(Gravity.CENTER);addText(resultCard,"ТВОЙ РЕЗУЛЬТАТ",11,PINK,true);TextView score=text(miniScore+" / "+total,38,DARK,true);score.setGravity(Gravity.CENTER);resultCard.addView(score,lp(-1,60,0,6,0,4));addText(resultCard,miniWrongQuestions.isEmpty()?"Все ответы верные — отлично!":"Ошибок: "+miniWrongQuestions.size()+". Они сохранены в журнале.",13,MUTED,false);root.addView(resultCard,lp(-1,-2,0,0,0,14));
        if(miniWrongQuestions.isEmpty()&&!pendingReviewKey.isEmpty()){prefs.edit().putBoolean(pendingReviewKey,true).apply();pendingReviewKey="";}
        if(!miniWrongQuestions.isEmpty()){Button repeat=button("↻  Повторить ошибки",true);repeat.setOnClickListener(v->{miniQuestions.clear();miniQuestions.addAll(miniWrongQuestions);miniWrongQuestions.clear();miniScore=0;miniResultSaved=false;renderMiniTest(0,false);});root.addView(repeat,lp(-1,50,0,0,0,8));}
        Button again=button(weaknessTrainingMode?"Пройти тренажёр ещё раз":"Пройти тест заново",false);again.setOnClickListener(v->{if(weaknessTrainingMode)startWeaknessTraining();else startMiniTest(miniTopic);});root.addView(again,lp(-1,48,0,0,0,8));backHome();
    }
    private int countMistakes(){int n=0;for(String k:prefs.getAll().keySet())if(k.startsWith("mistake_"))n++;return n;}
    private void showWeaknessTrainer(){
        currentScreen="weakness_trainer";base("Мои слабые места","Повторяй именно те задания, в которых ошибалась");
        Map<String,Integer> byTopic=new TreeMap<>();Map<String,Map<String,Integer>> kinds=new TreeMap<>();List<String> keys=new ArrayList<>();
        for(String key:prefs.getAll().keySet())if(key.startsWith("mistake_")){keys.add(key);try{org.json.JSONObject o=new org.json.JSONObject(prefs.getString(key,"{}"));String topic=o.optString("topic","Другая тема"),kind=o.optString("kind","Вычисление");byTopic.put(topic,byTopic.containsKey(topic)?byTopic.get(topic)+1:1);Map<String,Integer> group=kinds.get(topic);if(group==null){group=new TreeMap<>();kinds.put(topic,group);}group.put(kind,group.containsKey(kind)?group.get(kind)+1:1);}catch(Exception ignored){}}
        LinearLayout summary=card();summary.setBackgroundColor(android.graphics.Color.TRANSPARENT);summary.setElevation(0f);addText(summary,"ЗАПИСЕЙ В ЖУРНАЛЕ",11,PINK,true);addText(summary,String.valueOf(keys.size()),34,DARK,true);addText(summary,"Сохраняются неверные ответы и тип затруднения.",12,MUTED,false);root.addView(summary,lp(-1,-2,0,0,0,12));
        if(keys.isEmpty()) {
            LinearLayout calmEmpty=new LinearLayout(this);calmEmpty.setOrientation(LinearLayout.VERTICAL);calmEmpty.setGravity(Gravity.CENTER_HORIZONTAL);calmEmpty.setPadding(dp(12),dp(16),dp(12),dp(16));calmEmpty.setBackgroundColor(android.graphics.Color.TRANSPARENT);calmEmpty.setElevation(0f);
            TextView calmFlower=text("🌷",44,PINK,true);calmFlower.setGravity(Gravity.CENTER);calmEmpty.addView(calmFlower,lp(-1,62,0,0,0,8));
            TextView calmTitle=text("Пока всё получается!",18,DARK,true);calmTitle.setGravity(Gravity.CENTER);calmEmpty.addView(calmTitle,lp(-1,-2,0,0,0,7));
            TextView calmDescription=text("Здесь появятся темы, которые стоит повторить. Начни с любого урока.",14,MUTED,false);calmDescription.setGravity(Gravity.CENTER);calmEmpty.addView(calmDescription,lp(-1,-2,0,0,0,12));
            Button startLessons=button("Перейти к урокам",true);startLessons.setOnClickListener(v->showChapters());calmEmpty.addView(startLessons,lp(-1,48,0,0,0,0));
            root.addView(calmEmpty,lp(-1,-2,0,0,0,10));
        } else for(Map.Entry<String,Integer> e:byTopic.entrySet()){LinearLayout item=card();item.setBackgroundColor(android.graphics.Color.TRANSPARENT);item.setElevation(0f);addText(item,e.getKey(),14,DARK,true);addText(item,e.getValue()+" ошибок в журнале",12,MUTED,false);Map<String,Integer> group=kinds.get(e.getKey());if(group!=null){StringBuilder types=new StringBuilder("Типы: ");for(Map.Entry<String,Integer> kind:group.entrySet()){if(types.length()>6)types.append(" · ");types.append(kind.getKey()).append(" (").append(kind.getValue()).append(")");}addText(item,types.toString(),11,PINK,false);}root.addView(item,lp(-1,-2,0,0,0,6));}
        if(!keys.isEmpty()) {
            Button train=button("🧠  Тренировать мои ошибки",true);
            train.setOnClickListener(v->startWeaknessTraining());
            root.addView(train,lp(-1,50,0,10,0,8));
        }
    }
    private void addEmptyState(LinearLayout host, String emoji, String title, String description, String actionLabel, Runnable action) {
        LinearLayout empty = card();
        empty.setGravity(Gravity.CENTER_HORIZONTAL);
        empty.setPadding(dp(18), dp(18), dp(18), dp(18));
        TextView art = text(emoji, 44, PINK, true); art.setGravity(Gravity.CENTER); art.setContentDescription(title);
        empty.addView(art, lp(-1, 66, 0, 0, 0, 8));
        TextView heading = text(title, 17, DARK, true); heading.setGravity(Gravity.CENTER);
        empty.addView(heading, lp(-1, -2, 0, 0, 0, 6));
        TextView detail = text(description, 13, MUTED, false); detail.setGravity(Gravity.CENTER);
        empty.addView(detail, lp(-1, -2, 0, 0, 0, 12));
        Button actionButton = button(actionLabel, true); empty.addView(actionButton, lp(-1, 48, 0, 0, 0, 0));
        actionButton.setOnClickListener(v -> action.run()); host.addView(empty, lp(-1, -2, 0, 0, 0, 10));
    }

    private void addSpacedRepetitionSection(){
        LinearLayout section=card();section.setBackgroundColor(android.graphics.Color.TRANSPARENT);section.setElevation(0);section.setPadding(0,dp(4),0,dp(4));addText(section,"🔁  ПОРА ПОВТОРИТЬ",12,PINK,true);int count=0;long now=System.currentTimeMillis();
        for(Map.Entry<String,List<String>> entry:chapters.entrySet())for(String topic:entry.getValue()){
            String suffix=topicStorageSuffix(entry.getKey(),topic);long completed=prefs.getLong("topic_completed_at_"+suffix,0);if(completed<=0)continue;long age=(now-completed)/86400000L;
            for(int interval:new int[]{3,7,14})if(age>=interval&&!prefs.getBoolean("review_done_"+suffix+"_"+interval,false)){
                final int dueInterval=interval;count++;TextView item=text("•  "+topic+"  ·  "+interval+" "+dayWord(interval),13,DARK,true);section.addView(item,lp(-1,34,0,1,0,1));Button review=button("Повторить тему",false);review.setOnClickListener(v->{selectedChapter=entry.getKey();selectedTopic=topic;pendingReviewKey="review_done_"+suffix+"_"+dueInterval;startMiniTest(topic);});section.addView(review,lp(-1, 48,0,0,0,8));
            }
        }
        if(count==0)addText(section,"Пока всё повторено. Следующая проверка появится через 3, 7 и 14 дней после завершения темы ♡",12,MUTED,false);
        root.addView(section,lp(-1,-2,0,0,0,12));
    }

    private void refreshTopicProgress(int value) {
        if (topicProgressLabel != null) topicProgressLabel.setText("ТВОЙ ПРОГРЕСС: " + value + "%");
        if (topicProgressBar != null) topicProgressBar.setProgress(value);
        int[] values = {25, 50, 75, 100};
        for (int i = 0; i < progressButtons.length; i++) {
            if (progressButtons[i] != null) progressButtons[i].setBackground(shape(value >= values[i] ? PINK : PALE, 18, value >= values[i] ? PINK : 0xFFFFDCE6));
            if (progressButtons[i] != null) progressButtons[i].setTextColor(value >= values[i] ? 0xFFFFFFFF : PINK);
        }
    }

    private void playTimerFinishSound(boolean focusFinished){if(prefs==null||!prefs.getBoolean("timer_sound_enabled",true))return;LocalSoundPlayer.play(this,focusFinished,prefs.getInt("completion_sound_volume",55));}
    private void playCorrectAnswerSound(){if(prefs!=null&&prefs.getBoolean("correct_answer_sound_enabled",true))LocalSoundPlayer.play(this,false,prefs.getInt("completion_sound_volume",55));}
    private void playTopicCompleteSound(){
        if(prefs==null||!prefs.getBoolean("topic_sound_enabled",true))return;
        LocalSoundPlayer.play(this,true,prefs.getInt("completion_sound_volume",55));
    }

    private void showPraise() {
        showAppMessage(g("Умничка! ❤️", "Молодец! ❤️"));
    }

    private String topicStorageSuffix(String chapter,String topic) {
        if(chapter!=null&&chapter.startsWith("CUSTOM:")){String[] p=chapter.split(":",3);if(p.length>=2)return "custom_"+p[1]+"_"+android.util.Base64.encodeToString(topic.getBytes(java.nio.charset.StandardCharsets.UTF_8),android.util.Base64.URL_SAFE|android.util.Base64.NO_WRAP);}
        return topic;
    }
    private int topicProgressForChapter(String chapter,String topic) {
        String suffix=topicStorageSuffix(chapter,topic),pk="progress_"+suffix,dk="done_"+suffix;
        if(chapter!=null&&chapter.startsWith("CUSTOM:")&&!prefs.contains(pk)&&!prefs.contains(dk)){int old=prefs.getInt("progress_"+topic,0);boolean wasDone=prefs.getBoolean("done_"+topic,false);if(old>0||wasDone)prefs.edit().putInt(pk,old).putBoolean(dk,wasDone).remove("progress_"+topic).remove("done_"+topic).apply();}
        if(prefs.getBoolean(dk,false))return 100;return Math.max(0,Math.min(100,prefs.getInt(pk,0)));
    }
    private int topicProgress(String topic){return topicProgressForChapter(selectedChapter,topic);}
    private void saveTopicProgressForChapter(String chapter,String topic,int value){
        int old=topicProgressForChapter(chapter,topic),next=Math.max(0,Math.min(100,value));String suffix=topicStorageSuffix(chapter,topic);
        SharedPreferences.Editor e=prefs.edit().putInt("progress_"+suffix,next).putBoolean("done_"+suffix,next==100);
        if(old<100&&next==100){e.putInt("done_count",prefs.getInt("done_count",0)+1).putLong("topic_completed_at_"+suffix,System.currentTimeMillis());haptic(root,true);celebrate();}if(old==100&&next<100)e.putInt("done_count",Math.max(0,prefs.getInt("done_count",0)-1)).remove("topic_completed_at_"+suffix);e.apply();updateAchievementDates();
    }
    private void saveTopicProgress(String topic,int value){saveTopicProgressForChapter(selectedChapter,topic,value);}

    private void recordStudyDay() {
        String today = todayKey();
        String last = prefs.getString("last_study_date", "");
        Set<String> history = new TreeSet<>(prefs.getStringSet("study_days", new TreeSet<String>()));
        history.add(today);
        if (!today.equals(last)) {
            int streak = prefs.getInt("current_streak", 0);
            if (isYesterday(last)) streak++; else if(isOneDayGap(last)&&!weekKey().equals(prefs.getString("streak_freeze_week",""))){streak++;prefs.edit().putString("streak_freeze_week",weekKey()).putString("streak_freeze_used_date",today).apply();}else streak = 1;
            prefs.edit().putInt("current_streak", streak)
                    .putInt("longest_streak", Math.max(streak, prefs.getInt("longest_streak", 0)))
                    .putString("last_study_date", today)
                    .putStringSet("study_days", history).apply();
            StudyWidgetProvider.updateAll(this);updateAchievementDates();
        } else {
            prefs.edit().putStringSet("study_days", history).apply();
        }
        syncStudyDaysToRoom();
    }

    private void markDone() {
        recordStudyDay();updateAchievementDates();
        showAppMessage("Сегодняшнее занятие отмечено ♡");
    }


    private void renderProgressCalendar() {
        if(progressCalendarHost==null)return;progressCalendarHost.removeAllViews();
        LinearLayout calendarCard = card();
        addText(calendarCard, "📅  ДНИ ЗАНЯТИЙ", 12, PINK, true);
        Calendar month = Calendar.getInstance(AppTime.zone());
        month.add(Calendar.MONTH, progressMonthOffset);
        int todayDay = month.get(Calendar.DAY_OF_MONTH);
        int monthNumber = month.get(Calendar.MONTH);
        int yearNumber = month.get(Calendar.YEAR);
        String monthLabel = new SimpleDateFormat("LLLL yyyy", new Locale("ru")).format(month.getTime());
        LinearLayout monthNav = new LinearLayout(this); monthNav.setGravity(Gravity.CENTER_VERTICAL);
        Button prevMonth = button("‹", false); prevMonth.setContentDescription(translate("Предыдущий месяц")); prevMonth.setTextSize(22);
        monthNav.addView(prevMonth, lp(40, 40, 0, 0, 6, 0));
        TextView monthTitle = text(monthLabel.substring(0, 1).toUpperCase(new Locale("ru")) + monthLabel.substring(1), 17, DARK, true);
        monthTitle.setGravity(Gravity.CENTER);
        monthNav.addView(monthTitle, new LinearLayout.LayoutParams(0, dp(36), 1f));
        Button nextMonth = button("›", false); nextMonth.setContentDescription(translate("Следующий месяц")); nextMonth.setTextSize(22);
        nextMonth.setEnabled(progressMonthOffset < 0);
        monthNav.addView(nextMonth, lp(40, 40, 6, 0, 0, 0));
        calendarCard.addView(monthNav, lp(-1, 40, 0, 5, 0, 2));
        prevMonth.setOnClickListener(v -> { progressMonthOffset--; renderProgressCalendar(); });
        nextMonth.setOnClickListener(v -> { if (progressMonthOffset < 0) { progressMonthOffset++; renderProgressCalendar(); } });
        Set<String> studiedDays = new TreeSet<>(prefs.getStringSet("study_days", new TreeSet<String>()));
        Set<String> visitedDays = new TreeSet<>(prefs.getStringSet("visit_days", new TreeSet<String>()));
        Calendar first = (Calendar) month.clone();
        first.set(Calendar.DAY_OF_MONTH, 1);
        int offset = (first.get(Calendar.DAY_OF_WEEK) + 5) % 7;
        int daysInMonth = month.getActualMaximum(Calendar.DAY_OF_MONTH);
        LinearLayout weekHeader = new LinearLayout(this);
        weekHeader.setOrientation(LinearLayout.HORIZONTAL);
        String[] shortDays = {"Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс"};
        for (String dayLabel : shortDays) {
            TextView cell = text(dayLabel, 11, MUTED, true);
            cell.setGravity(Gravity.CENTER);
            weekHeader.addView(cell, new LinearLayout.LayoutParams(0, dp(22), 1f));
        }
        calendarCard.addView(weekHeader, lp(-1, 20, 0, 2, 0, 1));
        LinearLayout week = null;
        for (int slot = 0; slot < 42; slot++) {
            if (slot % 7 == 0) { week = new LinearLayout(this); week.setOrientation(LinearLayout.HORIZONTAL); week.setGravity(Gravity.CENTER_VERTICAL); calendarCard.addView(week, lp(-1, 30, 0, 1, 0, 1)); }
            TextView cell = text("", 12, DARK, true); cell.setGravity(Gravity.CENTER); cell.setIncludeFontPadding(false); cell.setMinHeight(dp(28)); cell.setMinWidth(dp(26));
            if (slot >= offset && slot < offset + daysInMonth) {
                int day = slot - offset + 1;
                String dateKey = String.format(Locale.US, "%04d-%02d-%02d", yearNumber, monthNumber + 1, day);
                boolean studied = studiedDays.contains(dateKey), visited = visitedDays.contains(dateKey), isToday = progressMonthOffset == 0 && day == todayDay;
                cell.setText(String.valueOf(day));
                int minutes=studyMinutesForDate(dateKey);
                int surface=themeSurfaceColor(0xFFFFFFFF);
                int heatColor=minutes>=60?blendColors(surface,PINK,0.48f):minutes>=30?blendColors(surface,PINK,0.34f):minutes>=15?blendColors(surface,PINK,0.22f):studied?blendColors(surface,PINK,0.12f):(isToday?blendColors(surface,PINK,0.16f):(visited?themeSurfaceColor(0xFFF1F0F2):surface));
                cell.setTextColor(studied?PINK:DARK);
                cell.setBackground(shape(heatColor,9,isToday?PINK:(studied?blendColors(PINK,BG,0.35f):0x00FFFFFF)));
                cell.setElevation(dp(1)); if (isToday) cell.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
            }
            LinearLayout.LayoutParams dayCell=new LinearLayout.LayoutParams(0,dp(28),1f); dayCell.gravity=Gravity.CENTER; dayCell.setMargins(dp(1),0,dp(1),0); week.addView(cell,dayCell);
        }
        addText(calendarCard, "♥ Учебные дни: " + countStudyDaysThisMonth(studiedDays, yearNumber, monthNumber) + "   ·   Заходила: " + countStudyDaysThisMonth(visitedDays, yearNumber, monthNumber), 12, MUTED, false);
        progressCalendarHost.addView(calendarCard, lp(-1, -2, 0, 0, 0, 0));

    }
    private void showProgress() {
        saveForegroundUsage();
        currentScreen = "progress";
        base("Мой прогресс 📊", "Здесь видно, сколько уже изучено по каждой теме");
        int totalTopics = 0, completedTopics = 0;
        for (String chapter : chapters.keySet()) {
            for (String topic : chapters.get(chapter)) {
                if(!isTopicInExamScope(chapter,topic))continue;
                totalTopics++;
                if (topicProgressForChapter(chapter,topic) == 100) completedTopics++;
            }
        }
        int overall = totalTopics == 0 ? 0 : completedTopics * 100 / totalTopics;

        progressCalendarHost=new LinearLayout(this);progressCalendarHost.setOrientation(LinearLayout.VERTICAL);renderProgressCalendar();root.addView(progressCalendarHost,lp(-1,-2,0,0,0,14));

        LinearLayout summary = card();
        addText(summary, "🌸  ОБЩИЙ РЕЗУЛЬТАТ", 12, PINK, true);
        addText(summary, overall + "% изучено", 27, DARK, true);
        addText(summary, completedTopics + " из " + totalTopics + " тем завершено", 14, MUTED, false);
        addText(summary, "⏱ Сегодня: " + studyMinutesForDate(todayKey()) + " минут по таймеру", 14, PINK, true);
        addText(summary, "Всего: " + totalStudyMinutes() + " минут", 13, MUTED, false);
        addProgressLine(summary, "Весь учебный план", overall);
        root.addView(summary, lp(-1, -2, 0, 0, 0, 8));
        TextView detailedStatsAction=text("◷  Моя статистика  ›",15,PINK,true);
        detailedStatsAction.setGravity(Gravity.CENTER_VERTICAL);
        detailedStatsAction.setPadding(dp(4),dp(8),dp(4),dp(8));
        detailedStatsAction.setBackgroundColor(android.graphics.Color.TRANSPARENT);
        detailedStatsAction.setOnClickListener(v->showDetailedStats());
        root.addView(detailedStatsAction,lp(-1,42,0,0,0,12));

        for (String chapter : chapters.keySet()) {
            List<String> topics = new ArrayList<>();
            for(String topic:chapters.get(chapter))if(isTopicInExamScope(chapter,topic))topics.add(topic);
            if(topics.isEmpty())continue;
            int sum = 0;
            for (String topic : topics) sum += topicProgressForChapter(chapter,topic);
            int chapterPercent = sum / topics.size();
            LinearLayout section = card();
            TextView chapterBadge = text("✿  РАЗДЕЛ " + (new ArrayList<>(chapters.keySet()).indexOf(chapter) + 1), 12, PINK, true);
            chapterBadge.setBackground(shape(themeSurfaceColor(PALE), 16, blendColors(PINK,BG,0.55f)));
            chapterBadge.setPadding(dp(10), dp(7), dp(10), dp(7));
            section.addView(chapterBadge, lp(-2, -2, 0, 0, 0, 8));
            addText(section, chapter.replaceFirst("^[^ ]+\\s*", ""), 17, DARK, true);
            addText(section, chapterPercent + "% · " + countCompleted(chapter,topics) + " из " + topics.size() + " тем полностью изучено", 13, MUTED, false);
            addProgressLine(section, "Прогресс раздела", chapterPercent);
            for (String topic : topics) {
                int value = topicProgressForChapter(chapter,topic);
                addProgressLine(section, topic + " — " + value + "%", value);
            }
            root.addView(section, lp(-1, -2, 0, 0, 0, 12));
        }
    }

    /** Reads persisted daily focus totals defensively for statistics and calendar views. */
    private int studyMinutesForDate(String dateKey) {
        if (prefs == null || dateKey == null || !dateKey.matches("\\d{4}-\\d{2}-\\d{2}")) return 0;
        return Math.max(0, prefs.getInt("focus_minutes_" + dateKey, 0));
    }

    private int totalStudyMinutes() { return prefs == null ? 0 : Math.max(0, prefs.getInt("focus_total_minutes", 0)); }

    private void showPomodoro() {
        currentScreen="pomodoro";
        base("Таймер","");
        int bg=themeSurfaceColor(0xFFFFFFFF);
        int track=themeSurfaceColor(PALE);
        int fg=DARK;
        int muted=MUTED;
        if(timerRemainingMs<=0)timerRemainingMs=(timerIsBreak?selectedBreakMinutes:selectedStudyMinutes)*60000L;
        int diameter=Math.min(dp(342),Math.max(dp(270),getResources().getDisplayMetrics().widthPixels-dp(44)));
        LinearLayout screen=new LinearLayout(this);screen.setOrientation(LinearLayout.VERTICAL);screen.setGravity(Gravity.CENTER_HORIZONTAL);screen.setPadding(0,dp(2),0,dp(8));
        FrameLayout dial=new FrameLayout(this);dial.setBackgroundColor(android.graphics.Color.TRANSPARENT);dial.setClickable(true);dial.setFocusable(true);
        timerRing=new TimerRingView(this,bg,track,PINK);
        dial.addView(timerRing,new FrameLayout.LayoutParams(-1,-1));
        LinearLayout center=new LinearLayout(this);center.setOrientation(LinearLayout.VERTICAL);center.setGravity(Gravity.CENTER);
        TextView phase=text(timerIsBreak?"ПЕРЕРЫВ":"ВРЕМЯ ФОКУСА",11,muted,true);phase.setLetterSpacing(0.16f);phase.setGravity(Gravity.CENTER);center.addView(phase,lp(-1,-2,0,0,0,10));
        timerDisplay=text(formatTimer(timerRemainingMs),56,fg,true);timerDisplay.setGravity(Gravity.CENTER);timerDisplay.setIncludeFontPadding(false);timerDisplay.setTypeface(android.graphics.Typeface.create("sans-serif",android.graphics.Typeface.BOLD));center.addView(timerDisplay,lp(-1,-2,0,0,0,8));
        TextView hint=text(timerRunning?"Ты в потоке":"Нажми, чтобы начать",13,muted,false);hint.setGravity(Gravity.CENTER);center.addView(hint,lp(-1,-2,0,0,0,0));
        dial.addView(center,new FrameLayout.LayoutParams(-1,-1));screen.addView(dial,new LinearLayout.LayoutParams(diameter,diameter));
        timerStatus=text(timerIsBreak?"Отдых тоже часть успеха":"Один шаг за раз",14,muted,false);timerStatus.setGravity(Gravity.CENTER);timerStatus.setPadding(dp(12),dp(16),dp(12),dp(12));screen.addView(timerStatus,lp(-1,-2,0,0,0,4));
        TextView presetsTitle=text("ДЛИТЕЛЬНОСТЬ ФОКУСА",11,muted,true);presetsTitle.setGravity(Gravity.CENTER);screen.addView(presetsTitle,lp(-1,-2,0,3,0,3));
        LinearLayout focusPresets=new LinearLayout(this);focusPresets.setGravity(Gravity.CENTER);focusPresets.setOrientation(LinearLayout.HORIZONTAL);
        for(int minutes:new int[]{15,25,30,45,60}){Button chip=button(minutes+"м",selectedStudyMinutes==minutes);chip.setTextSize(12);LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(0,dp(38),1f);cp.setMargins(dp(2),0,dp(2),0);focusPresets.addView(chip,cp);chip.setOnClickListener(v->{if(timerRunning)return;selectedStudyMinutes=minutes;prefs.edit().putInt("selected_study_minutes",minutes).apply();if(!timerIsBreak)timerRemainingMs=minutes*60000L;showPomodoro();});}
        screen.addView(focusPresets,lp(-1,40,0,0,0,3));
        boolean standardDuration=selectedStudyMinutes==15||selectedStudyMinutes==25||selectedStudyMinutes==30||selectedStudyMinutes==45||selectedStudyMinutes==60;
        Button customDuration=button((standardDuration?"◷  ":"✓  ")+"Своя длительность · "+selectedStudyMinutes+" мин",!standardDuration);
        customDuration.setTextSize(12);
        customDuration.setAllCaps(false);
        customDuration.setEnabled(!timerRunning);
        customDuration.setOnClickListener(v->{
            if(timerRunning)return;
            int initialHour=Math.min(23,selectedStudyMinutes/60);
            int initialMinute=selectedStudyMinutes%60;
            new TimePickerDialog(dialogContext(),(picker,hour,minute)->{
                int chosen=Math.max(1,Math.min(600,hour*60+minute));
                selectedStudyMinutes=chosen;
                prefs.edit().putInt("selected_study_minutes",chosen).apply();
                if(!timerIsBreak)timerRemainingMs=chosen*60000L;
                showPomodoro();
            },initialHour,initialMinute,true).show();
        });
        screen.addView(customDuration,lp(-1,40,0,0,0,5));
        TextView breakTitle=text("КОРОТКИЙ И ДЛИННЫЙ ПЕРЕРЫВ",11,muted,true);breakTitle.setGravity(Gravity.CENTER);screen.addView(breakTitle,lp(-1,-2,0,3,0,3));
        LinearLayout breakPresets=new LinearLayout(this);breakPresets.setGravity(Gravity.CENTER);breakPresets.setOrientation(LinearLayout.HORIZONTAL);
        for(int minutes:new int[]{3,5,10}){Button chip=button("Короткий "+minutes,selectedBreakMinutes==minutes);chip.setTextSize(12);LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(0,dp(40),1f);cp.setMargins(dp(2),0,dp(2),0);breakPresets.addView(chip,cp);chip.setOnClickListener(v->{if(timerRunning)return;selectedBreakMinutes=minutes;prefs.edit().putInt("selected_break_minutes",minutes).apply();showPomodoro();});}
        screen.addView(breakPresets,lp(-1,40,0,0,0,2));
        LinearLayout longBreakPresets=new LinearLayout(this);longBreakPresets.setGravity(Gravity.CENTER);longBreakPresets.setOrientation(LinearLayout.HORIZONTAL);
        int longBreak=Math.max(15,prefs.getInt("pomodoro_long_break_minutes",15));
        for(int minutes:new int[]{15,20,30}){Button chip=button("Длинный "+minutes,longBreak==minutes);chip.setTextSize(11);LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(0,dp(38),1f);cp.setMargins(dp(2),0,dp(2),0);longBreakPresets.addView(chip,cp);chip.setOnClickListener(v->{if(timerRunning)return;prefs.edit().putInt("pomodoro_long_break_minutes",minutes).apply();showPomodoro();});}
        screen.addView(longBreakPresets,lp(-1,40,0,0,0,7));
        int todaySessions=prefs.getInt("pomodoro_completed_sessions_"+todayKey(),0),weekSessions=0;Calendar weekCursor=Calendar.getInstance(AppTime.zone());SimpleDateFormat weekFmt=new SimpleDateFormat("yyyy-MM-dd",Locale.US);weekFmt.setTimeZone(AppTime.zone());for(int day=0;day<7;day++){weekSessions+=prefs.getInt("pomodoro_completed_sessions_"+weekFmt.format(weekCursor.getTime()),0);weekCursor.add(Calendar.DAY_OF_YEAR,-1);}
        int pauseCount=prefs.getInt("pomodoro_pause_count_"+todayKey(),0);long pauseTotal=prefs.getLong("pomodoro_pause_total_ms_"+todayKey(),0L);String averagePause=pauseCount==0?"—":String.format(Locale.getDefault(),"%.1f мин",(pauseTotal/60000.0)/pauseCount);
        TextView stats=text("Сегодня: "+todaySessions+" полных сессий   ·   7 дней: "+weekSessions+"\nСреднее время до паузы сегодня: "+averagePause,11,muted,false);stats.setGravity(Gravity.CENTER);stats.setPadding(dp(4),dp(5),dp(4),dp(5));screen.addView(stats,lp(-1,-2,0,0,0,3));
        LinearLayout controls=new LinearLayout(this);controls.setGravity(Gravity.CENTER);controls.setOrientation(LinearLayout.HORIZONTAL);
        timerStartButton=button(timerRunning?"Продолжается":"Начать фокус",true);timerStartButton.setEnabled(!timerRunning);timerStartButton.setTextSize(14);
        timerStartButton.setOnClickListener(v->{startTimer();});
        timerPauseButton=button("Пауза",false);timerPauseButton.setTextSize(14);timerPauseButton.setEnabled(timerRunning);timerPauseButton.setOnClickListener(v->pauseTimer());
        dial.setOnClickListener(v->{if(timerRunning)pauseTimer();else if(timerStartButton!=null)timerStartButton.performClick();});
        Button reset=button("Сбросить",false);reset.setTextSize(14);reset.setOnClickListener(v->{
            long elapsed=timerRunning&&!timerIsBreak?Math.max(0,System.currentTimeMillis()-timerSessionStarted):0;
            FocusTimerController.clearIfMatches(this,timerEndElapsed);
            timerHandler.removeCallbacks(timerTick);timerRunning=false;cancelTimerFinishAlarm();
            try{startService(new Intent(this,FocusTimerService.class).setAction(FocusTimerService.ACTION_STOP).putExtra("elapsed_ms",elapsed).putExtra("break",timerIsBreak).putExtra("expected_end_wall",timerEndElapsed));}catch(Exception ignored){}
            getWindow().clearFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            if(timerPulseAnimator!=null){timerPulseAnimator.cancel();timerPulseAnimator=null;}
            if(timerDisplay!=null)timerDisplay.animate().cancel();timerIsBreak=false;timerRemainingMs=selectedStudyMinutes*60000L;showPomodoro();
        });
        LinearLayout.LayoutParams main=new LinearLayout.LayoutParams(0,dp(44),1.35f);main.setMargins(dp(2),0,dp(2),0);controls.addView(timerStartButton,main);
        LinearLayout.LayoutParams side=new LinearLayout.LayoutParams(0,dp(44),0.72f);side.setMargins(dp(2),0,dp(2),0);controls.addView(timerPauseButton,side);controls.addView(reset,side);
        timerStartButton.setTextSize(12);timerPauseButton.setTextSize(12);reset.setTextSize(12);
        screen.addView(controls,lp(-1,48,0,6,0,0));
        timerDisplay.setOnLongClickListener(v->{if(timerRunning)return true;new TimePickerDialog(dialogContext(),(picker,hour,minute)->{selectedStudyMinutes=Math.max(1,Math.min(600,hour*60+minute));prefs.edit().putInt("selected_study_minutes",selectedStudyMinutes).apply();if(!timerIsBreak)timerRemainingMs=selectedStudyMinutes*60000L;showPomodoro();},selectedStudyMinutes/60,selectedStudyMinutes%60,true).show();return true;});
        root.addView(screen,lp(-1,-2,0,6,0,10));
        updateTimerRingProgress(timerRemainingMs);
        if(timerRunning){updateTimerDisplay();timerStartButton.setEnabled(false);timerPauseButton.setEnabled(true);if(timerTick==null){timerTick=new Runnable(){public void run(){updateTimerDisplay();long left=FocusTimerController.remainingUntil(timerEndElapsed);if(left<=0)finishTimerPhase();else timerHandler.postDelayed(this,250);}};timerHandler.post(timerTick);}}
    }

    private String formatTimer(long ms) {
        long sec = Math.max(0, ms / 1000); return String.format(Locale.US, "%02d:%02d", sec / 60, sec % 60);
    }

    private void startTimer() {
        if (timerRunning) return;
        if (timerRemainingMs <= 0) timerRemainingMs = (timerIsBreak ? selectedBreakMinutes : selectedStudyMinutes) * 60000L;
        long controllerEnd=FocusTimerController.startSegment(this,timerRemainingMs,timerIsBreak);if(controllerEnd<=0L){controllerEnd=FocusTimerController.endTime(this);if(controllerEnd<=System.currentTimeMillis())return;timerIsBreak=FocusTimerController.isBreak(this);timerRemainingMs=FocusTimerController.remaining(this);}timerRunning = true; timerSessionStarted = System.currentTimeMillis()-Math.max(0,FocusTimerController.duration(this)-timerRemainingMs); timerEndElapsed = controllerEnd; if(timerRing!=null)timerRing.setRunning(true);
        if(!timerIsBreak)prefs.edit().putLong("focus_started_wall",System.currentTimeMillis()).putBoolean("focus_left_app",false).apply();
        try{Intent service=new Intent(this,FocusTimerService.class).setAction(FocusTimerService.ACTION_START).putExtra("duration_ms",timerRemainingMs).putExtra("break",timerIsBreak);if(Build.VERSION.SDK_INT>=26)startForegroundService(service);else startService(service);}catch(Exception ignored){}
        getWindow().addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        timerTick = new Runnable() { @Override public void run() { updateTimerDisplay(); long left = FocusTimerController.remainingUntil(timerEndElapsed); if (left <= 0) finishTimerPhase(); else timerHandler.postDelayed(this, 250); } };
        if(timerPulseAnimator!=null){timerPulseAnimator.cancel();timerPulseAnimator=null;}if(timerDisplay!=null){timerDisplay.setScaleX(1f);timerDisplay.setScaleY(1f);if(!prefs.getBoolean("reduce_motion",false)){timerPulseAnimator=android.animation.ValueAnimator.ofFloat(1f,1.045f);timerPulseAnimator.setDuration(1050);timerPulseAnimator.setRepeatMode(android.animation.ValueAnimator.REVERSE);timerPulseAnimator.setRepeatCount(android.animation.ValueAnimator.INFINITE);timerPulseAnimator.addUpdateListener(a->{if(timerDisplay!=null){float s=(float)a.getAnimatedValue();timerDisplay.setScaleX(s);timerDisplay.setScaleY(s);}});timerPulseAnimator.start();}}
        if (timerStartButton != null) timerStartButton.setEnabled(false);
        if (timerPauseButton != null) timerPauseButton.setEnabled(true);
        timerHandler.post(timerTick);
    }

    private void pauseTimer() {
        if (!timerRunning) return;
        timerRemainingMs = FocusTimerController.remainingUntil(timerEndElapsed);
        FocusTimerController.clearIfMatches(this,timerEndElapsed);
        timerRunning = false; timerHandler.removeCallbacks(timerTick); cancelTimerFinishAlarm(); try{Intent pause=new Intent(this,FocusTimerService.class).setAction(FocusTimerService.ACTION_PAUSE).putExtra("elapsed_ms",Math.max(0,System.currentTimeMillis()-timerSessionStarted)).putExtra("break",timerIsBreak).putExtra("expected_end_wall",timerEndElapsed);startService(pause);}catch(Exception ignored){} getWindow().clearFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        if(timerPulseAnimator!=null){timerPulseAnimator.cancel();timerPulseAnimator=null;}if(timerRing!=null)timerRing.setRunning(false);if (timerDisplay != null) { timerDisplay.setText(formatTimer(timerRemainingMs)); timerDisplay.animate().scaleX(1f).scaleY(1f).setDuration(220).start(); }
        if (timerStartButton != null) { timerStartButton.setEnabled(true); timerStartButton.setText("▶  Продолжить"); }
        if (timerPauseButton != null) timerPauseButton.setEnabled(false);
    }

    /** Decorative flowers and hearts are reserved for the feminine profile. */
    private String profileDecorations(String value){
        if(value==null||!isMaleProfile())return value;
        return value.replace("🌸","").replace("🌷","").replace("🌹","").replace("🌺","")
                .replace("🌻","").replace("🌼","").replace("💐","").replace("🪷","")
                .replace("❤️","").replace("💗","").replace("💕","").replace("💖","")
                .replace("💞","").replace("💓","").replace("💘","").replace("♥","").replace("♡","");
    }
    private boolean isMaleProfile(){return prefs!=null && "male".equals(prefs.getString("profile_gender","female"));}
    private String g(String feminine,String masculine){return isMaleProfile()?masculine:feminine;}
    private void updateTimerDisplay() {
        long left=FocusTimerController.remainingUntil(timerEndElapsed);
        if (timerDisplay != null) timerDisplay.setText(formatTimer(left));
        updateTimerRingProgress(left);
    }
    private void updateTimerRingProgress(long remainingMs) {
        if(timerRing==null)return;
        long total=Math.max(1L,(timerIsBreak?Math.max(1,prefs.getInt("pomodoro_current_break_minutes",selectedBreakMinutes)):selectedStudyMinutes)*60000L);
        timerRing.setProgress(1f-Math.max(0L,Math.min(total,remainingMs))/(float)total);
        timerRing.setRunning(timerRunning);
    }

    private void cancelTimerFinishAlarm() {
        try { Intent intent=new Intent(this,ReminderReceiver.class).setAction("study_timer_finish");PendingIntent pi=PendingIntent.getBroadcast(this,910,intent,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);((AlarmManager)getSystemService(ALARM_SERVICE)).cancel(pi);pi.cancel(); } catch(Exception ignored) { }
    }

    private void showTimerNotification(String title,String message) {
        if(Build.VERSION.SDK_INT>=33&&checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)return;
        String channel="study_timer_finished";
        android.app.NotificationManager manager=(android.app.NotificationManager)getSystemService(NOTIFICATION_SERVICE);
        if(Build.VERSION.SDK_INT>=26){android.app.NotificationChannel c=new android.app.NotificationChannel(channel,"Окончание таймера",android.app.NotificationManager.IMPORTANCE_DEFAULT);c.setDescription("Уведомления о завершении учёбы и перерыва");manager.createNotificationChannel(c);}
        Intent open=new Intent(this,MainActivity.class);PendingIntent pi=PendingIntent.getActivity(this,910,open,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
        android.app.Notification.Builder builder=Build.VERSION.SDK_INT>=26?new android.app.Notification.Builder(this,channel):new android.app.Notification.Builder(this);
        builder.setSmallIcon(R.drawable.ic_notification).setContentTitle(title).setContentText(message).setAutoCancel(true).setContentIntent(pi);
        manager.notify(910,builder.build());
    }

    private void finishTimerPhase() {
        boolean focusFinished=!timerIsBreak;
        playTimerFinishSound(!timerIsBreak);
        timerHandler.removeCallbacks(timerTick); timerRunning = false; cancelTimerFinishAlarm(); getWindow().clearFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON); if(timerPulseAnimator!=null){timerPulseAnimator.cancel();timerPulseAnimator=null;} timerRemainingMs = 0;
        if (!timerIsBreak) { timerIsBreak = true; int completed=prefs.getInt("pomodoro_cycle_count",0);if(prefs.getLong("pomodoro_last_finish_wall",0L)!=timerEndElapsed)completed=(completed+1)%4;int breakMinutes=(completed==0)?Math.max(15,prefs.getInt("pomodoro_long_break_minutes",15)):selectedBreakMinutes; timerRemainingMs = breakMinutes * 60000L;prefs.edit().putInt("pomodoro_current_break_minutes",breakMinutes).apply(); showAppMessage(g("Ты большая умничка! Время отдохнуть 🌸","Ты большой молодец! Время отдохнуть 🌸")); }
        else { timerIsBreak = false; timerRemainingMs = selectedStudyMinutes * 60000L; showAppMessage(g("Перерыв окончен. Ты готова продолжать! 💗","Перерыв окончен. Ты готов продолжать! 💗")); }
        if ("pomodoro".equals(currentScreen)) showPomodoro();
        if(focusFinished){prefs.edit().putBoolean("diary_prefill_timer_win",true).putBoolean("timer_finish_prompt_pending",false).apply();showTimerFinishPrompt();}
    }

    private void showTimerFinishPrompt(){new android.app.AlertDialog.Builder(dialogContext()).setTitle("Фокус-сессия завершена 🌸").setMessage("Хочешь записать эту маленькую победу в дневник?").setNegativeButton("Позже",null).setPositiveButton("Записать",(d,w)->showDiary()).show();}

    // App usage is tracked separately; only an explicit study action records a study day.
    private void saveForegroundUsage() { appUsageStartedElapsed=0L; }

    @Override protected void onResume() { super.onResume(); foregroundActivity=this; AppUpdater.resumePendingInstall(this); activityVisible=true; appUsageStartedElapsed=SystemClock.elapsedRealtime(); if(prefs!=null){int pendingReminder=prefs.getInt("pending_reminder_id",-1);long pendingAt=prefs.getLong("pending_reminder_at",0L);if(pendingReminder>0){prefs.edit().putLong("reminder_opened_at_"+pendingReminder,System.currentTimeMillis()).remove("pending_reminder_id").remove("pending_reminder_at").apply();}if(pinWasBackgrounded&&!prefs.getString("app_pin_hash","").isEmpty()){pinWasBackgrounded=false;showPinLockDialog();}String previousTheme=appliedThemeKey;boolean previousDark=appliedDarkAppearance;applySavedTheme();updateSystemBarIcons();if(!previousTheme.equals(appliedThemeKey)||previousDark!=appliedDarkAppearance)showScreenByKey(currentScreen);if(scheduledThemeTick!=null)settingsHandler.removeCallbacks(scheduledThemeTick);scheduledThemeTick=new Runnable(){public void run(){if(isFinishing())return;String before=appliedThemeKey;boolean beforeDark=appliedDarkAppearance;applySavedTheme();if(!before.equals(appliedThemeKey)||beforeDark!=appliedDarkAppearance){updateSystemBarIcons();showScreenByKey(currentScreen);}settingsHandler.postDelayed(this,60000L);}};settingsHandler.postDelayed(scheduledThemeTick,60000L);updateAchievementDates();scheduleReminders(this);rescheduleFutureLetterReminders(this);WeeklyReportReceiver.schedule(this);WeeklyBackupReceiver.schedule(this);StudyWidgetProvider.updateAll(this);if(prefs.getBoolean("timer_finish_prompt_pending",false)){prefs.edit().putBoolean("timer_finish_prompt_pending",false).apply();showTimerFinishPrompt();}} }
    @Override public void onConfigurationChanged(android.content.res.Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        int scrollY=activeScrollView==null?0:activeScrollView.getScrollY();
        long quizRemaining=quizActive&&quizTimed&&quizDeadline>0L?Math.max(0L,quizDeadline-SystemClock.elapsedRealtime()):-1L;
        applySavedTheme();
        updateSystemBarIcons();
        if("math_quiz".equals(currentScreen)&&quizActive)showMathQuizQuestion();else showScreenByKey(currentScreen);
        if(quizRemaining>=0L&&quizActive&&quizTimed){
            quizDeadline=SystemClock.elapsedRealtime()+quizRemaining;
            quizSeconds=(int)Math.max(1L,(quizRemaining+999L)/1000L);
        }
        if(activeScrollView!=null)activeScrollView.post(()->activeScrollView.scrollTo(0,scrollY));
    }

    @Override protected void onPause() { if(scheduledThemeTick!=null)settingsHandler.removeCallbacks(scheduledThemeTick);if(!pinDialogVisible&&!prefs.getString("app_pin_hash","").isEmpty()){pinUnlocked=false;pinWasBackgrounded=true;}if(foregroundActivity==this)foregroundActivity=null;activityVisible=false;saveForegroundUsage();appUsageStartedElapsed=0L;super.onPause(); }

    private void showMessage() {
        currentScreen = "message";
        base("Послание для тебя 💌", "Маленькое напоминание с любовью:");
        String messageText=messages[new Random().nextInt(messages.length)];if(!prefs.getBoolean("mascot_enabled",true))messageText=messageText.replaceAll("[\\p{So}\\uFE0F]","");TextView message = text(messageText, 22, PINK, true);
        message.setGravity(Gravity.CENTER); message.setPadding(dp(12), dp(26), dp(12), dp(26));
        LinearLayout messageCard = card(); messageCard.setGravity(Gravity.CENTER); messageCard.addView(message, lp(-1, -2, 0, 0, 0, 0));
        root.addView(messageCard, lp(-1, -2, 0, 8, 0, 14));
        Button generate = button("✨  Сгенерировать ещё послание", true);
        generate.setOnClickListener(v -> message.setText(messages[new Random().nextInt(messages.length)]));
        root.addView(generate, lp(-1, 52, 0, 0, 0, 10)); backHome();
    }

    private void showExam() {
        currentScreen="exam";base("Мой экзамен ✨","");
        Set<String> savedIds=new TreeSet<>(prefs.getStringSet("exam_goal_ids",new TreeSet<String>()));
        if(savedIds.isEmpty()&&!prefs.getString("exam_title","").isEmpty()&&!prefs.getString("exam_date","").isEmpty()){
            String legacy="legacy_exam";savedIds.add(legacy);
            prefs.edit().putString("exam_goal_title_"+legacy,prefs.getString("exam_title","")).putString("exam_goal_date_"+legacy,prefs.getString("exam_date","")).putStringSet("exam_goal_ids",savedIds).apply();
        }

        final int lavender=themeSurfaceColor(0xFFF0ECFA), outline=blendColors(PINK,BG,0.46f);
        LinearLayout hero=new LinearLayout(this);hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(dp(15),dp(11),dp(15),dp(10));
        ThemePalette examPalette=ThemePalette.resolve(this,prefs);
        // Clean pearl-lavender glass finish: no grey cast or harsh white hotspots.
        GradientDrawable examHeroGradient=new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{0xFFF0EAFE,0xFFFCFAFF,0xFFECE4FC});
        examHeroGradient.setGradientType(GradientDrawable.LINEAR_GRADIENT);
        examHeroGradient.setCornerRadius(dp(25));
        examHeroGradient.setStroke(dp(1),0xFFD9CFF0);
        hero.setBackground(examHeroGradient);
        if(Build.VERSION.SDK_INT>=21)hero.setElevation(dp(1));
        addText(hero,"ГЛАВНЫЙ ЭКЗАМЕН",11,MUTED,true);

        LinearLayout heroRow=new LinearLayout(this);heroRow.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout heroWords=new LinearLayout(this);heroWords.setOrientation(LinearLayout.VERTICAL);
        TextView heroName=text("Главная цель пока не выбрана",25,DARK,true);heroName.setMaxLines(2);
        TextView heroDate=text("",12,DARK,false);
        heroWords.addView(heroName);heroWords.addView(heroDate,lp(-1,-2,0,1,0,0));
        heroRow.addView(heroWords,new LinearLayout.LayoutParams(0,-2,1f));

        final long[] remaining={0L};final boolean[] weeks={prefs.getBoolean("exam_countdown_weeks",false)};
        View ring=new View(this){
            private final android.graphics.Paint p=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
            @Override protected void onDraw(android.graphics.Canvas c){
                super.onDraw(c);
                float cx=getWidth()/2f, radius=Math.min(getWidth()*.43f,dp(39));
                float centerY=getHeight()*.78f;
                p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(dp(6));p.setStrokeCap(android.graphics.Paint.Cap.ROUND);
                p.setColor(blendColors(examPalette.accent,examPalette.surface,.78f));
                c.drawArc(cx-radius,centerY-radius,cx+radius,centerY+radius,180,180,false,p);
                float sweep=remaining[0]<0?0:Math.max(4,Math.min(180,(remaining[0]/30f)*180f));
                p.setColor(examPalette.accent);c.drawArc(cx-radius,centerY-radius,cx+radius,centerY+radius,180,sweep,false,p);
                p.setStyle(android.graphics.Paint.Style.FILL);p.setColor(DARK);
                p.setTypeface(android.graphics.Typeface.create("sans-serif",android.graphics.Typeface.BOLD));
                String value=remaining[0]<0?"—":(weeks[0]?(remaining[0]/7)+"н "+(remaining[0]%7)+"д":String.valueOf(remaining[0]));
                p.setTextSize(dp(weeks[0]?17:25));p.setTextAlign(android.graphics.Paint.Align.CENTER);
                c.drawText(value,cx,getHeight()*.77f,p);
            }
        };
        ring.setLayerType(View.LAYER_TYPE_SOFTWARE,null);
        LinearLayout countdown=new LinearLayout(this);countdown.setOrientation(LinearLayout.VERTICAL);countdown.setGravity(Gravity.CENTER);
        countdown.addView(ring,lp(88,62,0,0,0,0));
        TextView heroCaption=text("дней осталось",9,DARK,false);heroCaption.setGravity(Gravity.CENTER);
        countdown.addView(heroCaption,lp(-1,-2,0,-5,0,0));
        heroRow.addView(countdown,lp(96,68,4,0,0,0));
        hero.addView(heroRow,lp(-1,-2,0,0,0,0));

        LinearLayout segment=new LinearLayout(this);segment.setOrientation(LinearLayout.HORIZONTAL);
        segment.setPadding(dp(3),dp(3),dp(3),dp(3));segment.setBackground(shape(0x00FFFFFF,22,outline));
        TextView onlyDays=text("Только дни",11,DARK,true),weekDays=text("Недели + дни",11,DARK,true);
        onlyDays.setGravity(Gravity.CENTER);weekDays.setGravity(Gravity.CENTER);
        segment.addView(onlyDays,new LinearLayout.LayoutParams(0,dp(29),1f));
        segment.addView(weekDays,new LinearLayout.LayoutParams(0,dp(29),1f));
        Runnable styleSegment=()->{
            onlyDays.setBackground(shape(weeks[0]?0x00FFFFFF:0xFFFFFFFF,18,0));
            weekDays.setBackground(shape(weeks[0]?0xFFFFFFFF:0x00FFFFFF,18,0));
            onlyDays.setElevation(weeks[0]?0:dp(2));weekDays.setElevation(weeks[0]?dp(2):0);
            onlyDays.setTextColor(DARK);weekDays.setTextColor(DARK);
        };
        onlyDays.setOnClickListener(v->{weeks[0]=false;prefs.edit().putBoolean("exam_countdown_weeks",false).apply();styleSegment.run();ring.invalidate();});
        weekDays.setOnClickListener(v->{weeks[0]=true;prefs.edit().putBoolean("exam_countdown_weeks",true).apply();styleSegment.run();ring.invalidate();});
        styleSegment.run();hero.addView(segment,lp(168,30,0,3,0,0));

        TextView prepLabel=text("Подготовка начнётся после добавления цели",11,DARK,false);
        hero.addView(prepLabel,lp(-1,-2,0,4,0,1));
        final float[] progressValue={0f};
        View prepBar=new View(this){
            private final android.graphics.Paint p=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
            @Override protected void onDraw(android.graphics.Canvas c){
                super.onDraw(c);float h=getHeight(),w=getWidth(),center=h/2f,trackH=dp(7),radius=trackH/2f;
                float left=dp(1),right=w-dp(1);
                p.setStyle(android.graphics.Paint.Style.FILL);
                p.setColor(blendColors(examPalette.accent,examPalette.surface,.72f));
                c.drawRoundRect(left,center-trackH/2f,right,center+trackH/2f,radius,radius,p);
                float fill=Math.max(dp(3),Math.min(right-left,(right-left)*progressValue[0]));
                // Restore the vivid purple-to-gold progress treatment from the earlier design.
                p.setShader(new android.graphics.LinearGradient(left,center,left+fill,center,
                        new int[]{0xFF8068B4,0xFFB88BCF,0xFFD8B45E},
                        null,android.graphics.Shader.TileMode.CLAMP));
                c.drawRoundRect(left,center-trackH/2f,left+fill,center+trackH/2f,radius,radius,p);p.setShader(null);
                float knobX=Math.max(left,Math.min(right,left+fill)),knobR=dp(7);
                p.setColor(0xFFFFFCFF);p.setShadowLayer(dp(2),0,dp(1),0x26000000);
                c.drawCircle(knobX,center,knobR,p);p.clearShadowLayer();
                p.setColor(0xFFAA91D2);p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(dp(1));
                c.drawCircle(knobX,center,knobR,p);p.setStyle(android.graphics.Paint.Style.FILL);
            }
        };
        prepBar.setLayerType(View.LAYER_TYPE_SOFTWARE,null);hero.addView(prepBar,lp(-1,20,0,0,0,0));
        root.addView(hero,lp(-1,-2,0,0,0,7));

        Button newGoal=button("＋  Новая цель",false);
        newGoal.setTextSize(16);newGoal.setBackground(shape(themeSurfaceColor(0xFFF0ECFA),22,outline));newGoal.setElevation(dp(3));
        newGoal.setOnClickListener(v->showExamGoalForm(null));root.addView(newGoal,lp(-1,48,0,0,0,12));

        LinearLayout topicsButton=new LinearLayout(this);topicsButton.setGravity(Gravity.CENTER_VERTICAL);topicsButton.setPadding(dp(15),0,dp(15),0);
        topicsButton.setBackground(shape(themeSurfaceColor(0xFFF0ECFA),20,0));topicsButton.setElevation(dp(2));
        TextView topicsLabel=text("📚  Темы для экзамена",15,DARK,true);topicsButton.addView(topicsLabel,new LinearLayout.LayoutParams(0,-2,1f));
        TextView arrow=text("›",29,DARK,false);topicsButton.addView(arrow);
        topicsButton.setOnClickListener(v->showExamTopics());root.addView(topicsButton,lp(-1,52,0,0,0,10));

        LinearLayout goals=new LinearLayout(this);goals.setOrientation(LinearLayout.VERTICAL);root.addView(goals,lp(-1,-2,0,0,0,0));
        final Runnable[] render={null};
        render[0]=()->{
            goals.removeAllViews();
            Set<String> ids=new TreeSet<>(prefs.getStringSet("exam_goal_ids",new TreeSet<String>()));
            List<String> order=new ArrayList<>(ids);java.util.Collections.sort(order,java.util.Collections.reverseOrder());
            String mainId=prefs.getString("exam_main_goal_id","");if(!ids.contains(mainId))mainId="";
            if(mainId.isEmpty()&&!order.isEmpty())mainId=order.get(0);
            final String selectedMain=mainId;
            if(!selectedMain.isEmpty()){
                String title=prefs.getString("exam_goal_title_"+selectedMain,""),date=prefs.getString("exam_goal_date_"+selectedMain,"");
                long remain=daysUntil(date);remaining[0]=remain;heroName.setText(title);
                String shownDate=date.length()==10?date.substring(8,10)+"."+date.substring(5,7)+"."+date.substring(0,4):date;
                heroDate.setText("Дата экзамена: "+shownDate);
                heroCaption.setText(remain==0?"сегодня":"дней осталось");
                long total=0,elapsed=0;
                try{java.text.SimpleDateFormat df=new java.text.SimpleDateFormat("yyyy-MM-dd",Locale.US);df.setTimeZone(AppTime.zone());java.util.Date created=df.parse(prefs.getString("exam_goal_created_"+selectedMain,todayKey()));java.util.Date exam=df.parse(date);java.util.Date today=df.parse(todayKey());if(created!=null&&exam!=null&&today!=null){total=Math.max(1,(exam.getTime()-created.getTime())/86400000L+1);elapsed=Math.max(0,Math.min(total,(today.getTime()-created.getTime())/86400000L+1));}}catch(Exception ignored){}
                progressValue[0]=total>0?Math.min(1f,(float)elapsed/(float)total):0f;
                prepLabel.setText(total>0?"Прошло "+elapsed+" из "+total+" дней подготовки · "+(elapsed*100/total)+"%":"Прогресс подготовки появится после выбора даты");
                prefs.edit().putString("exam_main_goal_id",selectedMain).apply();
            }else{
                remaining[0]=0;heroName.setText("Главная цель пока не выбрана");heroDate.setText("");heroCaption.setText("дней осталось");
                progressValue[0]=0f;prepLabel.setText("Добавь цель, чтобы увидеть прогресс подготовки");
            }
            ring.invalidate();prepBar.invalidate();
            if(order.isEmpty()){
                LinearLayout empty=card();empty.setGravity(Gravity.CENTER);empty.setBackground(shape(themeSurfaceColor(0xFFF0ECFA),20,0));
                addText(empty,"Пока нет целей",15,DARK,true);addText(empty,"Добавь первую дату экзамена или важную цель.",12,MUTED,false);
                goals.addView(empty,lp(-1,-2,0,0,0,10));
            }
            for(String id:order){
                String goalTitle=prefs.getString("exam_goal_title_"+id,""),goalDate=prefs.getString("exam_goal_date_"+id,"");
                if(goalTitle.isEmpty()||goalDate.isEmpty())continue;
                long remain=daysUntil(goalDate);boolean isMain=id.equals(selectedMain);
                LinearLayout item=new LinearLayout(this);item.setOrientation(LinearLayout.VERTICAL);
                item.setPadding(dp(14),dp(11),dp(14),dp(10));
                if(isMain){
                    ThemePalette cardPalette=ThemePalette.resolve(MainActivity.this,prefs);
                    GradientDrawable mainCardBg=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{blendColors(cardPalette.surface,cardPalette.accent,cardPalette.dark?0.18f:0.10f),blendColors(cardPalette.surface,cardPalette.soft,cardPalette.dark?0.12f:0.32f)});
                    mainCardBg.setCornerRadius(dp(22));mainCardBg.setStroke(dp(1),blendColors(cardPalette.border,cardPalette.accent,0.24f));item.setBackground(mainCardBg);
                }else{item.setBackground(shape(blendColors(BG,themeSurfaceColor(0xFFF0ECFA),0.18f),22,0));}
                LinearLayout top=new LinearLayout(this);top.setGravity(Gravity.CENTER_VERTICAL);
                LinearLayout words=new LinearLayout(this);words.setOrientation(LinearLayout.VERTICAL);
                addText(words,isMain?"★ ГЛАВНАЯ ЦЕЛЬ":"ТВОЯ ЦЕЛЬ",10,isMain?PINK:MUTED,true);
                TextView goalName=text(goalTitle,16,DARK,true);goalName.setMaxLines(2);words.addView(goalName);
                String goalDateShown=goalDate.length()==10?goalDate.substring(8,10)+"."+goalDate.substring(5,7)+"."+goalDate.substring(0,4):goalDate;
                addText(words,"Экзамен: "+goalDateShown,11,DARK,false);
                String created=prefs.getString("exam_goal_created_"+id,"—");
                if(created.length()==10)created=created.substring(8,10)+"."+created.substring(5,7)+"."+created.substring(0,4);
                addText(words,"Добавлена: "+created,11,DARK,false);
                top.addView(words,new LinearLayout.LayoutParams(0,-2,1f));
                LinearLayout number=new LinearLayout(this);number.setOrientation(LinearLayout.VERTICAL);number.setGravity(Gravity.CENTER);
                TextView big=text(remain<0?"—":String.valueOf(remain),28,PINK,true);big.setGravity(Gravity.CENTER);
                TextView unit=text(remain==0?"сегодня":"дней",10,DARK,false);unit.setGravity(Gravity.CENTER);
                number.addView(big);number.addView(unit);top.addView(number,lp(66,68,5,0,0,0));item.addView(top);

                LinearLayout bottom=new LinearLayout(this);bottom.setGravity(Gravity.CENTER_VERTICAL);
                LinearLayout actions=new LinearLayout(this);actions.setOrientation(LinearLayout.HORIZONTAL);actions.setGravity(Gravity.CENTER_VERTICAL);
                ImageView main=examGoalIconButton("exam_star.svg","Сделать цель главной");
                ImageView edit=examGoalIconButton("exam_pencil.svg","Редактировать цель");
                ImageView delete=examGoalIconButton("exam_delete.svg","Удалить цель");
                main.setOnClickListener(v->animateExamMainGoalSelection(main,()->{prefs.edit().putString("exam_main_goal_id",id).apply();render[0].run();}));
                edit.setOnClickListener(v->showExamGoalForm(id));
                delete.setOnClickListener(v->showExamDeleteConfirmation(goalTitle,()->{Set<String> updated=new TreeSet<>(prefs.getStringSet("exam_goal_ids",new TreeSet<String>()));updated.remove(id);SharedPreferences.Editor e=prefs.edit().remove("exam_goal_title_"+id).remove("exam_goal_date_"+id).remove("exam_goal_created_"+id).putStringSet("exam_goal_ids",updated);if(id.equals(prefs.getString("exam_main_goal_id","")))e.remove("exam_main_goal_id");e.apply();render[0].run();}));
                actions.addView(main,lp(32,32,0,5,6,0));actions.addView(edit,lp(32,32,0,5,6,0));
                actions.addView(delete,lp(32,32,0,5,0,0));
                bottom.addView(actions,new LinearLayout.LayoutParams(0,dp(38),1f));
                if(isMain){
                    View miniProgress=new View(this){
                        private final android.graphics.Paint p=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
                        @Override protected void onDraw(android.graphics.Canvas c){float h=getHeight(),w=getWidth(),r=h/2f;p.setColor(blendColors(PINK,BG,.7f));c.drawRoundRect(0,0,w,h,r,r,p);p.setShader(new android.graphics.LinearGradient(0,0,w*progressValue[0],0,0xFF8068B4,0xFFD8B45E,android.graphics.Shader.TileMode.CLAMP));c.drawRoundRect(0,0,w*progressValue[0],h,r,r,p);p.setShader(null);}
                    };
                    bottom.addView(miniProgress,lp(82,8,7,0,0,0));
                }
                item.addView(bottom);
                item.setOnLongClickListener(v->{showExamDeleteConfirmation(goalTitle,()->{Set<String> updated=new TreeSet<>(prefs.getStringSet("exam_goal_ids",new TreeSet<String>()));updated.remove(id);SharedPreferences.Editor e=prefs.edit().remove("exam_goal_title_"+id).remove("exam_goal_date_"+id).remove("exam_goal_created_"+id).putStringSet("exam_goal_ids",updated);if(id.equals(prefs.getString("exam_main_goal_id","")))e.remove("exam_main_goal_id");e.apply();render[0].run();});return true;});
                goals.addView(item,lp(-1,-2,0,0,0,10));
            }
        };
        render[0].run();
    }
    private ImageView examGoalIconButton(String assetName,String description){
        ImageView icon=new ImageView(this);
        try{com.caverock.androidsvg.SVG svg=com.caverock.androidsvg.SVG.getFromAsset(getAssets(),assetName);icon.setImageDrawable(new android.graphics.drawable.PictureDrawable(svg.renderToPicture()));}
        catch(Exception error){android.util.Log.e("StudyWithLove","Unable to load exam icon: "+assetName,error);}
        icon.setScaleType(ImageView.ScaleType.FIT_CENTER);icon.setAdjustViewBounds(true);icon.setLayerType(View.LAYER_TYPE_SOFTWARE,null);
        icon.setContentDescription(description);icon.setBackgroundColor(Color.TRANSPARENT);icon.setPadding(0,0,0,0);
        icon.setClickable(true);icon.setFocusable(true);return icon;
    }

    private void animateExamMainGoalSelection(View star,Runnable onSelected){
        star.animate().cancel();
        
        star.setScaleX(0.72f);star.setScaleY(0.72f);star.setRotation(-28f);star.setAlpha(0.72f);
        star.animate().scaleX(1.28f).scaleY(1.28f).rotation(14f).alpha(1f).setDuration(175)
            .setInterpolator(new android.view.animation.OvershootInterpolator(1.25f))
            .withEndAction(()->star.animate().scaleX(1f).scaleY(1f).rotation(0f).setDuration(170)
                .setInterpolator(new android.view.animation.BounceInterpolator())
                .withEndAction(()->{if(onSelected!=null)onSelected.run();}).start()).start();
    }

    private void showExamDeleteConfirmation(String goalTitle,Runnable onConfirm){
        android.app.Dialog dialog=new android.app.Dialog(dialogContext());
        LinearLayout panel=new LinearLayout(this);panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(22),dp(22),dp(22),dp(18));panel.setGravity(Gravity.CENTER_HORIZONTAL);
        panel.setBackground(shape(themeSurfaceColor(0xFFFFFFFF),26,0));
        TextView icon=text("🗑",27,0xFFB84B5A,true);icon.setGravity(Gravity.CENTER);
        icon.setBackground(shape(themeSurfaceColor(0xFFFCECEF),22,0));panel.addView(icon,lp(58,58,0,0,0,13));
        TextView title=text("Удалить цель?",19,DARK,true);title.setGravity(Gravity.CENTER);panel.addView(title,lp(-1,-2,0,0,0,7));
        TextView message=text("«"+goalTitle+"» будет удалена из списка целей. Это действие нельзя отменить.",13,MUTED,false);
        message.setGravity(Gravity.CENTER);message.setLineSpacing(dp(3),1f);panel.addView(message,lp(-1,-2,0,0,0,20));
        LinearLayout buttons=new LinearLayout(this);buttons.setOrientation(LinearLayout.HORIZONTAL);
        Button cancel=button("Отмена",false);Button confirm=button("Удалить",true);
        cancel.setOnClickListener(v->dialog.dismiss());confirm.setOnClickListener(v->{dialog.dismiss();if(onConfirm!=null)onConfirm.run();});
        buttons.addView(cancel,new LinearLayout.LayoutParams(0,dp(44),1f));
        LinearLayout.LayoutParams confirmLp=new LinearLayout.LayoutParams(0,dp(44),1f);confirmLp.setMargins(dp(8),0,0,0);
        buttons.addView(confirm,confirmLp);panel.addView(buttons);
        dialog.setContentView(panel);dialog.setCancelable(true);
        if(dialog.getWindow()!=null){dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);dialog.getWindow().addFlags(android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND);android.view.WindowManager.LayoutParams w=dialog.getWindow().getAttributes();w.dimAmount=0.42f;dialog.getWindow().setAttributes(w);}
        dialog.show();
        if(dialog.getWindow()!=null){dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);dialog.getWindow().setLayout(getResources().getDisplayMetrics().widthPixels-dp(44),-2);}
        panel.setAlpha(0f);panel.setScaleX(0.96f);panel.setScaleY(0.96f);
        panel.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(190).setInterpolator(new android.view.animation.DecelerateInterpolator()).start();
    }

    private void showExamGoalForm(String editId) {
        boolean isEdit=editId!=null;
        LinearLayout form=new LinearLayout(this);form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(dp(18),dp(16),dp(18),dp(14));
        form.setBackground(shape(themeSurfaceColor(0xFFFFFFFF),22,0));
        addText(form,isEdit?"✎  ИЗМЕНИТЬ ЦЕЛЬ":"✨  НОВАЯ ЦЕЛЬ",12,PINK,true);
        EditText title=new EditText(this);title.setSingleLine(true);title.setTextSize(15);title.setTextColor(DARK);title.setHint("Например, экзамен по математике");title.setPadding(dp(13),dp(8),dp(13),dp(8));title.setBackground(shape(0xFFFFFFFF,14,0xFFEADDE2));
        if(isEdit)title.setText(prefs.getString("exam_goal_title_"+editId,""));
        form.addView(title,lp(-1,48,0,7,0,10));
        addText(form,"ДАТА ЭКЗАМЕНА",11,PINK,true);
        EditText date=new EditText(this);date.setSingleLine(true);date.setFocusable(false);date.setClickable(true);date.setTextSize(14);date.setTextColor(DARK);date.setHint("Выбери дату");date.setPadding(dp(13),dp(8),dp(13),dp(8));date.setBackground(shape(0xFFFFFFFF,14,0xFFEADDE2));
        if(isEdit)date.setText(prefs.getString("exam_goal_date_"+editId,""));
        form.addView(date,lp(-1,48,0,6,0,10));
        date.setOnClickListener(v->{Calendar now=Calendar.getInstance(AppTime.zone());Calendar min=(Calendar)now.clone();min.set(Calendar.HOUR_OF_DAY,0);min.set(Calendar.MINUTE,0);min.set(Calendar.SECOND,0);min.set(Calendar.MILLISECOND,0);android.app.DatePickerDialog picker=new android.app.DatePickerDialog(dialogContext(),(p,y,m,d)->date.setText(String.format(Locale.US,"%04d-%02d-%02d",y,m+1,d)),now.get(Calendar.YEAR),now.get(Calendar.MONTH),now.get(Calendar.DAY_OF_MONTH));picker.getDatePicker().setMinDate(min.getTimeInMillis());picker.show();});
        LinearLayout actions=new LinearLayout(this);actions.setOrientation(LinearLayout.HORIZONTAL);
        Button cancel=button("Отмена",false),save=button(isEdit?"Сохранить изменения":"＋  Добавить цель",true);
        actions.addView(cancel,new LinearLayout.LayoutParams(0,dp(44),.72f));
        LinearLayout.LayoutParams saveLp=new LinearLayout.LayoutParams(0,dp(44),1.28f);saveLp.setMargins(dp(6),0,0,0);actions.addView(save,saveLp);
        form.addView(actions,lp(-1,44,0,3,0,0));
        android.app.Dialog dialog=new android.app.Dialog(dialogContext());dialog.setContentView(form);
        android.view.Window window=dialog.getWindow();if(window!=null){window.setBackgroundDrawableResource(android.R.color.transparent);window.setLayout((int)(getResources().getDisplayMetrics().widthPixels-dp(36)), -2);window.addFlags(android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND);android.view.WindowManager.LayoutParams attrs=window.getAttributes();attrs.dimAmount=0.38f;window.setAttributes(attrs);}
        cancel.setOnClickListener(v->dialog.dismiss());
        save.setOnClickListener(v->{String n=title.getText().toString().trim(),d=date.getText().toString().trim();if(n.isEmpty()){title.setError("Введи название цели");return;}if(d.isEmpty()){showSavedBanner("Выбери дату","Укажи день экзамена ♡");return;}if(daysUntil(d)<0){showSavedBanner("Неверная дата","Выбери сегодняшнюю или будущую дату");return;}String id=isEdit?editId:String.valueOf(System.currentTimeMillis());Set<String> ids=new TreeSet<>(prefs.getStringSet("exam_goal_ids",new TreeSet<String>()));ids.add(id);SharedPreferences.Editor e=prefs.edit().putString("exam_goal_title_"+id,n).putString("exam_goal_date_"+id,d).putStringSet("exam_goal_ids",ids);if(!isEdit)e.putString("exam_goal_created_"+id,todayKey());if(prefs.getString("exam_main_goal_id","").isEmpty())e.putString("exam_main_goal_id",id);e.apply();StudyWidgetProvider.updateAll(this);dialog.dismiss();showSavedBanner("Цель сохранена","Она появилась в твоём списке ♡");showExam();});
        dialog.show();if(dialog.getWindow()!=null){dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);dialog.getWindow().setLayout((int)(getResources().getDisplayMetrics().widthPixels-dp(36)),-2);}
        form.setAlpha(0f);form.setTranslationY(dp(10));form.animate().alpha(1f).translationY(0f).setDuration(220).setInterpolator(new android.view.animation.DecelerateInterpolator()).start();
    }
    private void showExamTopics(){
        currentScreen="exam_topics";
        base("Темы для экзамена","Выбери темы, которые входят в твой экзамен");
        Button back=button("←  Назад к экзамену",false);
        back.setOnClickListener(v->showExam());
        root.addView(back,lp(-1,46,0,0,0,10));
        addExamTopicSelector();
    }
    private String examTopicKey(String chapter,String topic){return topicStorageSuffix(chapter,topic);}
    private boolean isTopicInExamScope(String chapter,String topic){
        if(!prefs.getBoolean("exam_topic_filter_enabled",false))return true;
        return prefs.getStringSet("exam_topic_ids",new TreeSet<String>()).contains(examTopicKey(chapter,topic));
    }
    private void addExamTopicSelector(){
        LinearLayout section=card();addText(section,"📚  ТЕМЫ ДЛЯ ЭКЗАМЕНА",12,PINK,true);
        addText(section,"Отметь только те темы, которые входят в твой экзамен. При включённом фильтре общий прогресс и планировщик будут учитывать именно их.",12,MUTED,false);
        boolean filterEnabled=prefs.getBoolean("exam_topic_filter_enabled",false);
        addSettingsToggle(section,"Считать прогресс и план только по отмеченным темам","exam_topic_filter_enabled",false,()->showAppMessage(prefs.getBoolean("exam_topic_filter_enabled",false)?"Фильтр тем экзамена включён":"Весь учебный план снова учитывается"));
        LinearLayout actions=new LinearLayout(this);Button all=button("Выбрать все",false),none=button("Снять выбор",false);actions.addView(all,new LinearLayout.LayoutParams(0,dp(48),1f));actions.addView(none,new LinearLayout.LayoutParams(0,dp(48),1f));section.addView(actions,lp(-1, 48,0,0,0,6));
        all.setOnClickListener(v->{Set<String> ids=new TreeSet<>();for(Map.Entry<String,List<String>> e:chapters.entrySet())for(String topic:e.getValue())ids.add(examTopicKey(e.getKey(),topic));prefs.edit().putStringSet("exam_topic_ids",ids).apply();showExam();});
        none.setOnClickListener(v->{prefs.edit().putStringSet("exam_topic_ids",new TreeSet<String>()).apply();showExam();});
        Set<String> selected=new TreeSet<>(prefs.getStringSet("exam_topic_ids",new TreeSet<String>()));
        int allTopicCount=0;for(List<String> topics:chapters.values())allTopicCount+=topics.size();final int totalTopicCount=allTopicCount;
        TextView selectionSummary=text("Отмечено тем: "+selected.size()+" из "+totalTopicCount,12,MUTED,false);section.addView(selectionSummary,lp(-1,24,0,0,0,4));
        if(filterEnabled&&selected.isEmpty())addText(section,"Сначала отметь хотя бы одну тему — иначе экзаменационный прогресс будет равен 0%.",12,PINK,true);
        for(Map.Entry<String,List<String>> entry:chapters.entrySet()){
            addText(section,entry.getKey().replaceFirst("^[^ ]+\\s*",""),13,DARK,true);
            for(String topic:entry.getValue()){
                String key=examTopicKey(entry.getKey(),topic);CheckBox check=new CheckBox(this);check.setText(topic);check.setTextSize(12);check.setTextColor(DARK);check.setButtonTintList(android.content.res.ColorStateList.valueOf(PINK));check.setChecked(selected.contains(key));section.addView(check,lp(-1,-2,0,0,0,1));
                check.setOnCheckedChangeListener((v,checked)->{Set<String> ids=new TreeSet<>(prefs.getStringSet("exam_topic_ids",new TreeSet<String>()));if(checked)ids.add(key);else ids.remove(key);prefs.edit().putStringSet("exam_topic_ids",ids).apply();selectionSummary.setText("Отмечено тем: "+ids.size()+" из "+totalTopicCount);});
            }
        }
        root.addView(section,lp(-1,-2,0,0,0,14));
    }
    private String createBuddyCode(String sticker){
        try{org.json.JSONObject o=new org.json.JSONObject();o.put("version",1);o.put("alias",prefs.getString("buddy_alias",prefs.getString("display_name","Напарник")));o.put("weekly_goal",prefs.getInt("weekly_goal_minutes",300));o.put("weekly_done",weeklyMinutesLast7Days());o.put("sticker",sticker==null?"🌷":sticker);o.put("message","Рада учиться рядом, даже если мы занимаемся в разное время ♡");o.put("date",todayKey());return "SWL_BUDDY_V1:"+android.util.Base64.encodeToString(o.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8),android.util.Base64.URL_SAFE|android.util.Base64.NO_WRAP|android.util.Base64.NO_PADDING);}catch(Exception e){return "";}}
    private boolean importBuddyCode(String raw){
        try{String code=raw.trim();if(code.startsWith("SWL_BUDDY_V1:"))code=code.substring("SWL_BUDDY_V1:".length());byte[] bytes=android.util.Base64.decode(code,android.util.Base64.URL_SAFE|android.util.Base64.NO_WRAP);org.json.JSONObject o=new org.json.JSONObject(new String(bytes,java.nio.charset.StandardCharsets.UTF_8));if(o.optInt("version",0)!=1)return false;String alias=o.optString("alias","Напарник").trim();int goal=o.optInt("weekly_goal",0),done=o.optInt("weekly_done",0);if(alias.isEmpty()||alias.length()>30||goal<30||goal>10080||done<0||done>10080)return false;prefs.edit().putString("buddy_partner_alias",alias).putInt("buddy_partner_goal",goal).putInt("buddy_partner_done",done).putString("buddy_partner_sticker",o.optString("sticker","🌷")).putString("buddy_partner_message",o.optString("message","")).putString("buddy_partner_date",o.optString("date","")).apply();return true;}catch(Exception e){return false;}}
    private void showStudyBuddy(){
        currentScreen="study_buddy";base("Напарник по учёбе ♡","Поддерживайте друг друга без соревнования и спешки");
        LinearLayout own=card();addText(own,"ТВОЯ НЕДЕЛЯ",11,PINK,true);int ownGoal=prefs.getInt("weekly_goal_minutes",300),ownDone=weeklyMinutesLast7Days();addText(own,ownDone+" из "+ownGoal+" минут",22,DARK,true);addProgressLine(own,"Твой вклад в общую цель",ownGoal<=0?0:Math.min(100,ownDone*100/ownGoal));EditText alias=new EditText(this);alias.setSingleLine(true);alias.setText(prefs.getString("buddy_alias",prefs.getString("display_name","")));alias.setHint("Как тебя называть напарнику");alias.setTextColor(DARK);alias.setBackground(shape(0xFFFFFFFF,14,0xFFEADDE2));own.addView(alias,lp(-1,48,0,7,0,6));Button saveAlias=button("Сохранить имя для обмена",false);saveAlias.setOnClickListener(v->{String n=alias.getText().toString().trim();if(n.isEmpty()||n.length()>30){alias.setError("До 30 символов");return;}prefs.edit().putString("buddy_alias",n).apply();showAppMessage("Имя сохранено");});own.addView(saveAlias,lp(-1, 48,0,0,0,0));root.addView(own,lp(-1,-2,0,0,0,10));
        String partner=prefs.getString("buddy_partner_alias","");if(!partner.isEmpty()){LinearLayout shared=card();addText(shared,"ВАШ ОБЩИЙ РИТМ",11,PINK,true);int partnerDone=prefs.getInt("buddy_partner_done",0),partnerGoal=prefs.getInt("buddy_partner_goal",300),combinedGoal=ownGoal+partnerGoal,combinedDone=ownDone+partnerDone;addText(shared,"Ты + "+partner,18,DARK,true);addText(shared,combinedDone+" из "+combinedGoal+" минут за неделю",15,DARK,true);addProgressLine(shared,"Общая цель",combinedGoal<=0?0:Math.min(100,combinedDone*100/combinedGoal));String sticker=prefs.getString("buddy_partner_sticker","🌷");addText(shared,"Стикер от напарника: "+sticker,14,PINK,true);addText(shared,prefs.getString("buddy_partner_message",""),12,MUTED,false);addText(shared,"Последнее обновление: "+prefs.getString("buddy_partner_date","—"),11,MUTED,false);root.addView(shared,lp(-1,-2,0,0,0,10));}
        LinearLayout exchange=card();addText(exchange,"ОБМЕН ОБНОВЛЕНИЯМИ",11,PINK,true);addText(exchange,"Создай короткий код и отправь его напарнику любым удобным способом. Он сможет прислать ответный код — синхронизация асинхронная, без аккаунтов и публичного профиля.",12,MUTED,false);
        Button share=button("↗  Отправить недельное обновление",true);exchange.addView(share,lp(-1,48,0,7,0,6));share.setOnClickListener(v->{String code=createBuddyCode("🌷");if(code.isEmpty())return;Intent send=new Intent(Intent.ACTION_SEND);send.setType("text/plain");send.putExtra(Intent.EXTRA_SUBJECT,"Недельное обновление");send.putExtra(Intent.EXTRA_TEXT,code);startActivity(Intent.createChooser(send,"Отправить напарнику"));});
        Button sticker=button("♡  Отправить тёплый стикер",false);exchange.addView(sticker,lp(-1, 48,0,0,0,8));sticker.setOnClickListener(v->{String[] options={"🌷 Поддерживаю!","✨ У тебя получится!","☕ Время маленького перерыва","💗 Спасибо за совместную учёбу"};new android.app.AlertDialog.Builder(dialogContext()).setTitle("Выбери стикер").setItems(options,(d,w)->{String code=createBuddyCode(options[w].substring(0,2));Intent send=new Intent(Intent.ACTION_SEND);send.setType("text/plain");send.putExtra(Intent.EXTRA_TEXT,code);startActivity(Intent.createChooser(send,"Отправить стикер"));}).show();});
        EditText incoming=new EditText(this);incoming.setHint("Вставь код, который прислал напарник");incoming.setMinLines(2);incoming.setGravity(Gravity.TOP);incoming.setTextSize(12);incoming.setTextColor(DARK);incoming.setBackground(shape(0xFFFFFFFF,14,0xFFEADDE2));exchange.addView(incoming,lp(-1,76,0,0,0,6));Button accept=button("Получить обновление",false);exchange.addView(accept,lp(-1, 48,0,0,0,0));accept.setOnClickListener(v->{if(importBuddyCode(incoming.getText().toString())){showAppMessage("Обновление напарника принято ♡");showStudyBuddy();}else incoming.setError("Код не распознан. Проверь, что скопирован весь текст.");});root.addView(exchange,lp(-1,-2,0,0,0,10));
    }

    private long daysUntil(String isoDate) {
        try {SimpleDateFormat f=new SimpleDateFormat("yyyy-MM-dd",Locale.US);f.setLenient(false);f.setTimeZone(AppTime.zone());Date target=f.parse(isoDate);Calendar a=Calendar.getInstance(AppTime.zone());a.set(Calendar.HOUR_OF_DAY,0);a.set(Calendar.MINUTE,0);a.set(Calendar.SECOND,0);a.set(Calendar.MILLISECOND,0);Calendar b=Calendar.getInstance(AppTime.zone());b.setTime(target);b.set(Calendar.HOUR_OF_DAY,0);b.set(Calendar.MINUTE,0);b.set(Calendar.SECOND,0);b.set(Calendar.MILLISECOND,0);return (b.getTimeInMillis()-a.getTimeInMillis())/86400000L;}catch(Exception e){return -1;}
    }

    // Supports legacy timestamp IDs and semantic IDs such as quote-2026-11-24.
    private long diaryTimestamp(String id) {
        if (id == null) return 0L;
        try {
            return Long.parseLong(id);
        } catch (NumberFormatException ignored) {
            try {
                java.util.regex.Matcher matcher = java.util.regex.Pattern
                        .compile("(\\d{4}-\\d{2}-\\d{2})").matcher(id);
                if (!matcher.find()) return 0L;
                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                format.setLenient(false);
                Date parsed = format.parse(matcher.group(1));
                return parsed == null ? 0L : parsed.getTime();
            } catch (Exception invalidDate) {
                return 0L;
            }
        }
    }

    private void showDiary() {
        currentScreen="diary";
        base("","");
        android.graphics.drawable.GradientDrawable diaryBackdrop=new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TL_BR,new int[]{0xFFFFFFFF,0xFFFFFFFF,0xFFFFFFFF});diaryBackdrop.setCornerRadius(0f);root.setBackground(diaryBackdrop);
        LinearLayout diaryTitleRow=new LinearLayout(this);diaryTitleRow.setGravity(Gravity.CENTER_VERTICAL);
        TextView diaryBack=createStandardBackButton(()->showHome());diaryBack.setBackground(shape(0xFFFDFBFF,14,0xFFE2D7F5));diaryBack.setElevation(dp(1));diaryBack.setMinimumWidth(dp(34));diaryBack.setMinimumHeight(dp(34));diaryTitleRow.addView(diaryBack,lp(34,34,0,0,7,0));
        TextView diaryTitle=text("Дневник успехов ♡",23,DARK,true);diaryTitle.setLetterSpacing(-0.02f);diaryTitleRow.addView(diaryTitle,new LinearLayout.LayoutParams(0,dp(42),1f));
        HeaderActionIconView diaryTopSearch=new HeaderActionIconView(this,1,PINK);diaryTopSearch.setBackground(shape(0xFFFDFBFF,14,0xFFE2D7F5));diaryTopSearch.setElevation(dp(1));diaryTopSearch.setContentDescription("Поиск по дневнику");diaryTopSearch.setMinimumWidth(dp(34));diaryTopSearch.setMinimumHeight(dp(34));diaryTitleRow.addView(diaryTopSearch,lp(34,34,0,0,0,0));root.addView(diaryTitleRow,lp(-1,44,0,0,0,1));
        addText(root,"МАЛЕНЬКАЯ ПОБЕДА СЕГОДНЯ",11,PINK,true);
        EditText note=new EditText(this);note.setHint("Сегодня у меня получилось...");
        String savedDiaryDraft=prefs.getString("diary_draft","");
        if(!savedDiaryDraft.isEmpty())note.setText(savedDiaryDraft);
        else if(prefs.getBoolean("diary_prefill_timer_win",false)){note.setText(g("Я завершила фокус-сессию и уделила время своей цели. ♡","Я завершил фокус-сессию и уделил время своей цели. ♡"));prefs.edit().remove("diary_prefill_timer_win").apply();}
        note.setTextSize(15);note.setTextColor(DARK);note.setHintTextColor(MUTED);note.setGravity(Gravity.TOP);note.setMinLines(2);note.setMaxLines(4);note.setMinHeight(dp(58));note.setPadding(dp(5),dp(5),dp(5),dp(5));note.setBackgroundColor(android.graphics.Color.TRANSPARENT);
        note.addTextChangedListener(new android.text.TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int count,int after){}public void onTextChanged(CharSequence s,int st,int before,int count){prefs.edit().putString("diary_draft",s.toString()).apply();}public void afterTextChanged(android.text.Editable e){}});
        LinearLayout noteContainer=new LinearLayout(this);noteContainer.setOrientation(LinearLayout.VERTICAL);noteContainer.setPadding(dp(12),dp(7),dp(12),dp(7));noteContainer.setBackground(shape(0xFFFFFFFF,18,0xFFE5DDF0));noteContainer.setElevation(dp(1));noteContainer.addView(note,lp(-1,-2,0,0,0,2));
        final String[] selectedTag={"Учёба"}, editingId={null}, activeFilter={"Все"}, queryValue={""};
        Set<String> customTags=new TreeSet<>(prefs.getStringSet("diary_custom_tags",new TreeSet<String>()));
        customTags.removeIf(t->t!=null && t.trim().equalsIgnoreCase("хуй"));
        prefs.edit().putStringSet("diary_custom_tags",customTags).apply();
        LinearLayout tags=new LinearLayout(this);tags.setOrientation(LinearLayout.HORIZONTAL);tags.setGravity(Gravity.CENTER_VERTICAL);
        HorizontalScrollView tagScroll=new HorizontalScrollView(this);tagScroll.setHorizontalScrollBarEnabled(false);tagScroll.addView(tags);noteContainer.addView(tagScroll,lp(-1,30,0,0,0,0));root.addView(noteContainer,lp(-1,-2,0,0,0,4));
        Runnable[] render={null};
        Runnable[] refreshTags=new Runnable[1];
        refreshTags[0]=()->{
            tags.removeAllViews();
            List<String> names=new ArrayList<>();names.add("Учёба");names.add("Дисциплина");names.add("Отдых");names.add("Прогресс");for(String t:customTags)if(!names.contains(t))names.add(t);
            for(String tag:names){TextView chip=text("#"+tag,9,tag.equals(selectedTag[0])?PINK:MUTED,true);chip.setGravity(Gravity.CENTER);chip.setPadding(dp(6),dp(2),dp(6),dp(2));chip.setBackground(shape(tag.equals(selectedTag[0])?0xFFE9DFFF:0xFFF7F7FA,12,tag.equals(selectedTag[0])?0xFF8D69D5:0xFFE7E3ED));chip.setElevation(0f);chip.setMinHeight(dp(25));tags.addView(chip,lp(-2,25,0,0,4,0));chip.setOnTouchListener((view,event)->{if(event.getAction()==android.view.MotionEvent.ACTION_DOWN)view.animate().scaleX(0.96f).scaleY(0.96f).setDuration(75).start();else if(event.getAction()==android.view.MotionEvent.ACTION_UP||event.getAction()==android.view.MotionEvent.ACTION_CANCEL)view.animate().scaleX(1f).scaleY(1f).setDuration(110).start();return false;});chip.setOnClickListener(v->{selectedTag[0]=tag;for(int k=0;k<tags.getChildCount();k++){TextView q=(TextView)tags.getChildAt(k);boolean on=q.getText().toString().equals("#"+tag);q.setTextColor(on?PINK:MUTED);q.setBackground(shape(themeSurfaceColor(on?0xFFFFE8EF:0xFFF7F3F4),18,on?PINK:blendColors(PINK,BG,0.55f)));}});if(!java.util.Arrays.asList("Учёба","Дисциплина","Отдых","Прогресс").contains(tag)){chip.setOnLongClickListener(v->{new android.app.AlertDialog.Builder(dialogContext()).setTitle("Удалить тег #"+tag+"?").setMessage("Тег исчезнет из списка, а записи останутся в дневнике.").setNegativeButton("Отмена",null).setPositiveButton("Удалить",(dialog,which)->{customTags.remove(tag);prefs.edit().putStringSet("diary_custom_tags",customTags).apply();if(tag.equals(selectedTag[0]))selectedTag[0]="Учёба";if(tag.equals(activeFilter[0]))activeFilter[0]="Все";refreshTags[0].run();if(render[0]!=null)render[0].run();showAppMessage("Тег удалён");}).show();return true;});}}
            TextView addTag=text("＋ Тег",9,PINK,true);addTag.setGravity(Gravity.CENTER);addTag.setPadding(dp(6),dp(2),dp(6),dp(2));addTag.setBackground(shape(0xFFF8F6FC,12,0xFFD8C9EF));addTag.setElevation(0f);addTag.setMinHeight(dp(25));tags.addView(addTag,lp(-2,25,0,0,0,0));
            addTag.setOnClickListener(v->{EditText input=new EditText(this);input.setSingleLine(true);input.setTextSize(15);input.setTextColor(DARK);input.setHint("Например: Книги");input.setPadding(dp(12),dp(8),dp(12),dp(8));input.setBackground(shape(themeSurfaceColor(0xFFFFFFFF),14,blendColors(PINK,BG,0.55f)));LinearLayout wrap=new LinearLayout(this);wrap.setPadding(dp(20),dp(8),dp(20),0);wrap.addView(input,lp(-1,48,0,0,0,0));new android.app.AlertDialog.Builder(dialogContext()).setTitle("Новый хэштег").setView(wrap).setNegativeButton("Отмена",null).setPositiveButton("Добавить",(d,w)->{String tag=input.getText().toString().trim().replace("#","").replaceAll("\\s+","");if(tag.isEmpty()){showAppMessage("Введи название тега");return;}customTags.add(tag);prefs.edit().putStringSet("diary_custom_tags",customTags).apply();selectedTag[0]=tag;refreshTags[0].run();if(render[0]!=null)render[0].run();}).show();});
        };
        refreshTags[0].run();
        Button save=button("✦  Сохранить победу",true);save.setTextSize(15);save.setTextColor(0xFFFFFFFF);save.setAllCaps(false);android.graphics.drawable.GradientDrawable saveGradient=new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.LEFT_RIGHT,new int[]{0xFF9B72D8,0xFF7652C7});saveGradient.setCornerRadius(dp(19));saveGradient.setStroke(dp(1),0x55FFFFFF);save.setBackground(saveGradient);save.setElevation(dp(4));root.addView(save,lp(-1,45,0,1,0,7));
        TextView memoryTitle=text("Вспомнить успех ✨",16,DARK,true);root.addView(memoryTitle,lp(-1,-2,0,0,0,4));
        Set<String> all=new TreeSet<>(prefs.getStringSet("diary_ids",new TreeSet<String>()));List<String> old=new ArrayList<>(all);java.util.Collections.sort(old,java.util.Collections.reverseOrder());
        if(old.size()>1){String pick=old.get(1);LinearLayout memory=new LinearLayout(this);memory.setOrientation(LinearLayout.HORIZONTAL);memory.setGravity(Gravity.CENTER_VERTICAL);memory.setPadding(dp(11),dp(8),dp(10),dp(8));memory.setBackground(shape(0xFFFDFBFF,21,0xFFE2D7F2));memory.setElevation(dp(3));TextView trophy=text("🏆",28,PINK,true);trophy.setGravity(Gravity.CENTER);memory.addView(trophy,lp(48,48,0,0,8,0));LinearLayout memoryWords=new LinearLayout(this);memoryWords.setOrientation(LinearLayout.VERTICAL);TextView memoryText=text(prefs.getString("diary_"+pick,""),12,DARK,true);memoryText.setMaxLines(2);memoryText.setEllipsize(android.text.TextUtils.TruncateAt.END);memoryWords.addView(memoryText);memoryWords.addView(text("Твоя прошлая маленькая победа",10,0xFF795DAE,true));memory.addView(memoryWords,new LinearLayout.LayoutParams(0,-2,1f));TextView memoryArrow=text("›",27,0xFF795DAE,true);memory.addView(memoryArrow,lp(22,42,0,0,0,0));root.addView(memory,lp(-1,-2,0,0,0,9));}
        else {LinearLayout memoryEmpty=new LinearLayout(this);memoryEmpty.setGravity(Gravity.CENTER_VERTICAL);memoryEmpty.setPadding(dp(11),dp(8),dp(11),dp(8));memoryEmpty.setBackground(shape(0xFFFDFBFF,20,0xFFE2D7F2));TextView trophyEmpty=text("🏆",26,PINK,true);memoryEmpty.addView(trophyEmpty,lp(44,44,0,0,8,0));memoryEmpty.addView(text("Сохрани первую победу — и она останется здесь как напоминание о твоём успехе",12,MUTED,false),new LinearLayout.LayoutParams(0,-2,1f));root.addView(memoryEmpty,lp(-1,-2,0,0,0,9));}
        LinearLayout heading=new LinearLayout(this);heading.setGravity(Gravity.CENTER_VERTICAL);
        TextView title=text("ТВОИ ЗАПИСИ",11,PINK,true);heading.addView(title,new LinearLayout.LayoutParams(0,dp(36),1f));
        TextView counter=text("",10,MUTED,true);heading.addView(counter,lp(-2,36,0,0,5,0));
        TextView searchToggle=text("⌕",25,PINK,true);searchToggle.setGravity(Gravity.CENTER);searchToggle.setContentDescription("Поиск по победам");heading.addView(searchToggle,lp(40,40,0,0,0,0));
        root.addView(heading,lp(-1,34,0,0,0,0));
        LinearLayout searchWrap=new LinearLayout(this);searchWrap.setVisibility(View.GONE);searchWrap.setGravity(Gravity.CENTER_VERTICAL);searchWrap.setPadding(dp(11),0,dp(8),0);searchWrap.setBackground(shape(themeSurfaceColor(0xFFFFFFFF),15,blendColors(PINK,BG,0.55f)));
        TextView magnify=text("⌕",23,PINK,true);magnify.setGravity(Gravity.CENTER);searchWrap.addView(magnify,lp(27,42,0,0,5,0));
        EditText search=new EditText(this);search.setSingleLine(true);search.setTextSize(13);search.setTextColor(DARK);search.setHintTextColor(MUTED);search.setHint("Поиск по победам...");search.setPadding(0,0,0,0);search.setBackgroundColor(0x00000000);searchWrap.addView(search,new LinearLayout.LayoutParams(0,dp(48),1f));
        TextView clear=text("×",22,MUTED,true);clear.setContentDescription(translate("Очистить поиск"));clear.setGravity(Gravity.CENTER);clear.setVisibility(View.GONE);searchWrap.addView(clear,lp(40,48,0,0,0,0));
        TextView closeSearchButton=text("×",25,PINK,true);closeSearchButton.setGravity(Gravity.CENTER);closeSearchButton.setContentDescription("Закрыть поиск");searchWrap.addView(closeSearchButton,lp(38,48,0,0,0,0));root.addView(searchWrap,lp(-1, 48,0,0,0,7));
        searchWrap.setVisibility(View.GONE);searchWrap.setAlpha(0f);searchWrap.setTranslationY(-dp(7));
        LinearLayout filterRow=new LinearLayout(this);filterRow.setGravity(Gravity.CENTER_VERTICAL);
        HorizontalScrollView filterScroll=new HorizontalScrollView(this);filterScroll.setHorizontalScrollBarEnabled(false);filterScroll.addView(filterRow);root.addView(filterScroll,lp(-1, 30,0,0,0,1));
        LinearLayout entries=new LinearLayout(this);entries.setOrientation(LinearLayout.VERTICAL);root.addView(entries,lp(-1,-2,0,0,0,0));
        render[0]=()->{
            entries.removeAllViews();filterRow.removeAllViews();if(heading.getChildCount()>2)heading.removeViews(2,heading.getChildCount()-2);
            List<String> filters=new ArrayList<>();filters.add("Все");filters.add("Учёба");filters.add("Дисциплина");filters.add("Отдых");filters.add("Прогресс");for(String t:customTags)if(!filters.contains(t))filters.add(t);
            for(String filter:filters){TextView chip=text(filter.equals("Все")?"Все":"#"+filter,11,activeFilter[0].equals(filter)?PINK:MUTED,true);chip.setGravity(Gravity.CENTER);chip.setPadding(dp(8),dp(4),dp(8),dp(4));chip.setBackground(shape(activeFilter[0].equals(filter)?0xFFE7DAFF:0xFFFDFBFF,17,activeFilter[0].equals(filter)?0xFF8D69D5:0xFFE2D7F1));chip.setElevation(dp(2));filterRow.addView(chip,lp(-2,32,0,0,4,0));chip.setOnTouchListener((view,event)->{if(event.getAction()==android.view.MotionEvent.ACTION_DOWN)view.animate().scaleX(0.96f).scaleY(0.96f).setDuration(75).start();else if(event.getAction()==android.view.MotionEvent.ACTION_UP||event.getAction()==android.view.MotionEvent.ACTION_CANCEL)view.animate().scaleX(1f).scaleY(1f).setDuration(110).start();return false;});chip.setOnClickListener(v->{activeFilter[0]=filter;render[0].run();});}
            String q=queryValue[0].trim().toLowerCase(new Locale("ru"));
            Set<String> ids=new TreeSet<>(prefs.getStringSet("diary_ids",new TreeSet<String>()));List<String> sorted=new ArrayList<>(ids);java.util.Collections.sort(sorted,java.util.Collections.reverseOrder());
            List<String> matches=new ArrayList<>();
            for(String id:sorted){String value=prefs.getString("diary_"+id,"");if(value.isEmpty())continue;String tag=prefs.getString("diary_tag_"+id,"Учёба");String date=new SimpleDateFormat("d MMMM yyyy · HH:mm",new Locale("ru")).format(new Date(diaryTimestamp(id)));String iso=new SimpleDateFormat("yyyy-MM-dd",Locale.US).format(new Date(diaryTimestamp(id)));if(!activeFilter[0].equals("Все")&&!activeFilter[0].equals(tag))continue;if(!q.isEmpty()&&!value.toLowerCase(new Locale("ru")).contains(q)&&!date.toLowerCase(new Locale("ru")).contains(q)&&!iso.contains(q))continue;matches.add(id);}
            boolean filtering=!q.isEmpty()||!activeFilter[0].equals("Все");
            counter.setText(filtering?"Найдено: "+matches.size():"Всего: "+ids.size());
            if(filtering){TextView reset=text("Сбросить",12,PINK,true);reset.setGravity(Gravity.CENTER);reset.setPadding(dp(8),0,0,0);heading.addView(reset,lp(-2,48,5,0,0,0));reset.setOnClickListener(v->{queryValue[0]="";search.setText("");activeFilter[0]="Все";render[0].run();});}
            if(matches.isEmpty()){
                if(filtering) addEmptyState(entries, "⌕", "Ничего не найдено", "Попробуй изменить запрос или фильтр.", "Сбросить поиск", () -> { queryValue[0]=""; search.setText(""); activeFilter[0]="Все"; render[0].run(); });
                else {
                    LinearLayout empty=new LinearLayout(this);empty.setOrientation(LinearLayout.VERTICAL);empty.setGravity(Gravity.CENTER_HORIZONTAL);empty.setPadding(dp(10),dp(12),dp(10),dp(12));empty.setBackgroundColor(android.graphics.Color.TRANSPARENT);empty.setElevation(0f);
                    TextView art=text("🌷",38,PINK,true);art.setGravity(Gravity.CENTER);empty.addView(art,lp(-1,52,0,0,0,5));
                    TextView emptyTitle=text("Здесь будут твои победы",16,DARK,true);emptyTitle.setGravity(Gravity.CENTER);empty.addView(emptyTitle,lp(-1,-2,0,0,0,5));
                    TextView emptyText=text("Сохрани первую запись — и возвращайся к ней, чтобы вспомнить, как много уже получилось.",12,MUTED,false);emptyText.setGravity(Gravity.CENTER);empty.addView(emptyText,lp(-1,-2,0,0,0,7));
                    TextView addFirst=text("＋  Написать первую запись",12,PINK,true);addFirst.setGravity(Gravity.CENTER);empty.addView(addFirst,lp(-1,38,0,0,0,0));
                    addFirst.setOnClickListener(v->{note.requestFocus();((android.view.inputmethod.InputMethodManager)getSystemService(INPUT_METHOD_SERVICE)).showSoftInput(note,android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT);});
                    entries.addView(empty,lp(-1,-2,0,0,0,8));
                }
                return;
            }
            String currentMonth="";
            Set<String> collapsed=new TreeSet<>(prefs.getStringSet("diary_collapsed_months",new TreeSet<String>()));
            for(String id:matches){long stamp=diaryTimestamp(id);Calendar cal=Calendar.getInstance();cal.setTimeInMillis(stamp);String monthKey=new SimpleDateFormat("yyyy-MM",Locale.US).format(new Date(stamp));
                if(!monthKey.equals(currentMonth)){currentMonth=monthKey;String monthTitle=new SimpleDateFormat("LLLL yyyy",new Locale("ru")).format(new Date(stamp));monthTitle=monthTitle.substring(0,1).toUpperCase(new Locale("ru"))+monthTitle.substring(1);LinearLayout monthHead=new LinearLayout(this);monthHead.setGravity(Gravity.CENTER_VERTICAL);TextView month=text(monthTitle,12,PINK,true);monthHead.addView(month,new LinearLayout.LayoutParams(0,dp(36),1f));TextView arrow=text(collapsed.contains(monthKey)?"＋":"−",17,MUTED,true);arrow.setGravity(Gravity.CENTER);monthHead.addView(arrow,lp(48,48,0,0,0,0));entries.addView(monthHead,lp(-1,38,0,5,0,2));monthHead.setOnClickListener(v->{Set<String> state=new TreeSet<>(prefs.getStringSet("diary_collapsed_months",new TreeSet<String>()));if(state.contains(monthKey))state.remove(monthKey);else state.add(monthKey);prefs.edit().putStringSet("diary_collapsed_months",state).apply();render[0].run();});}
                if(collapsed.contains(monthKey))continue;
                String value=prefs.getString("diary_"+id,""),tag=prefs.getString("diary_tag_"+id,"Учёба");
                LinearLayout entry=new LinearLayout(this);entry.setOrientation(LinearLayout.HORIZONTAL);entry.setGravity(Gravity.CENTER_VERTICAL);entry.setPadding(dp(9),tag.equals("Самочувствие")?dp(5):dp(7),dp(5),tag.equals("Самочувствие")?dp(5):dp(7));entry.setBackground(shape(0xFFFFFFFF,17,0xFFE9E5EF));entry.setElevation(0f);LinearLayout entryContent=new LinearLayout(this);entryContent.setOrientation(LinearLayout.VERTICAL);entryContent.setPadding(0,0,0,0);entry.addView(entryContent,new LinearLayout.LayoutParams(0,-2,1f));
                LinearLayout top=new LinearLayout(this);top.setGravity(Gravity.CENTER_VERTICAL);TextView date=text("✿  "+new SimpleDateFormat("d MMMM yyyy · HH:mm",new Locale("ru")).format(new Date(stamp)),10,PINK,true);top.addView(date,new LinearLayout.LayoutParams(0,dp(28),1f));
                TextView edit=text("✎",19,MUTED,true);edit.setGravity(Gravity.CENTER);edit.setContentDescription("Редактировать запись");top.addView(edit,lp(28,28,0,0,1,0));TextView del=text("⌫",18,MUTED,true);del.setGravity(Gravity.CENTER);del.setContentDescription("Удалить запись");top.addView(del,lp(28,28,0,0,0,0));entryContent.addView(top,lp(-1,28,0,0,0,0));
                TextView tagView=text("#"+tag,10,0xFF7956BC,true);tagView.setPadding(dp(6),dp(1),dp(6),dp(1));tagView.setBackground(shape(0xFFF1ECFA,10,0x00FFFFFF));entryContent.addView(tagView,lp(-2,20,0,0,0,1));TextView body=text(value,14,DARK,false);body.setGravity(Gravity.TOP);body.setPadding(0,0,0,dp(1));if(tag.equals("Самочувствие")){body.setMaxLines(2);body.setEllipsize(android.text.TextUtils.TruncateAt.END);}entryContent.addView(body,lp(-1,-2,0,0,0,0));
                LinearLayout editArea=new LinearLayout(this);editArea.setOrientation(LinearLayout.VERTICAL);editArea.setVisibility(View.GONE);EditText editText=new EditText(this);editText.setText(value);editText.setTextSize(14);editText.setTextColor(DARK);editText.setGravity(Gravity.TOP);editText.setMinLines(3);editText.setBackground(shape(0xFFFFF9F7,14,0xFFEADDE2));editArea.addView(editText,lp(-1,92,0,0,0,6));
                Button saveInline=button("Сохранить",true),cancel=button("Отмена",false);editArea.addView(saveInline,lp(-1, 48,0,0,0,3));editArea.addView(cancel,lp(-1,38,0,0,0,0));entryContent.addView(editArea,lp(-1,-2,0,0,0,0));
                edit.setOnClickListener(v->{body.setVisibility(View.GONE);tagView.setVisibility(View.GONE);editArea.setVisibility(View.VISIBLE);});cancel.setOnClickListener(v->{editArea.setVisibility(View.GONE);body.setVisibility(View.VISIBLE);tagView.setVisibility(View.VISIBLE);});saveInline.setOnClickListener(v->{String updated=editText.getText().toString().trim();if(updated.isEmpty()){editText.setError("Напиши пару слов");return;}prefs.edit().putString("diary_"+id,updated).apply();render[0].run();});
                del.setOnClickListener(v->new android.app.AlertDialog.Builder(dialogContext()).setMessage("Удалить эту запись?").setNegativeButton("Отмена",null).setPositiveButton("Удалить",(d,w)->{Set<String> latest=new TreeSet<>(prefs.getStringSet("diary_ids",new TreeSet<String>()));latest.remove(id);prefs.edit().remove("diary_"+id).remove("diary_tag_"+id).putStringSet("diary_ids",latest).apply();render[0].run();}).show());
                View line=new View(this);line.setBackgroundColor(blendColors(PINK,BG,isDarkAppearance()?0.42f:0.84f));entryContent.addView(line,lp(-1,1,0,5,0,0));entries.addView(entry,lp(-1,-2,0,0,0,4));
            }
        };
        searchToggle.setVisibility(View.GONE);
        Runnable closeDiarySearch=()->{
            android.view.inputmethod.InputMethodManager imm=(android.view.inputmethod.InputMethodManager)getSystemService(INPUT_METHOD_SERVICE);
            if(imm!=null)imm.hideSoftInputFromWindow(search.getWindowToken(),0);
            search.setText("");
            searchWrap.animate().alpha(0f).translationY(-dp(5)).setDuration(120).withEndAction(()->{
                searchWrap.setVisibility(View.GONE);
                searchWrap.setAlpha(1f);searchWrap.setTranslationY(0f);
            }).start();
        };
        diaryTopSearch.setOnClickListener(v->{
            if(searchWrap.getVisibility()==View.VISIBLE){closeDiarySearch.run();return;}
            searchWrap.setVisibility(View.VISIBLE);searchWrap.setAlpha(0f);searchWrap.setTranslationY(-dp(5));
            searchWrap.animate().alpha(1f).translationY(0f).setDuration(150).setInterpolator(new android.view.animation.DecelerateInterpolator()).start();
            search.requestFocus();
            search.post(()->{android.view.inputmethod.InputMethodManager imm=(android.view.inputmethod.InputMethodManager)getSystemService(INPUT_METHOD_SERVICE);if(imm!=null)imm.showSoftInput(search,android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT);});
        });
        closeSearchButton.setOnClickListener(v->closeDiarySearch.run());
        search.addTextChangedListener(new android.text.TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int c,int a){}public void onTextChanged(CharSequence s,int st,int before,int count){queryValue[0]=s.toString();clear.setVisibility(s.length()>0?View.VISIBLE:View.GONE);render[0].run();}public void afterTextChanged(android.text.Editable e){}});
        clear.setOnClickListener(v->search.setText(""));
        save.setOnClickListener(v->{String value=note.getText().toString().trim();if(value.isEmpty()){note.setError("Напиши хотя бы пару слов");return;}Set<String> ids=new TreeSet<>(prefs.getStringSet("diary_ids",new TreeSet<String>()));String id=editingId[0]==null?String.valueOf(System.currentTimeMillis()):editingId[0];ids.add(id);prefs.edit().putString("diary_"+id,value).putString("diary_tag_"+id,selectedTag[0]).putStringSet("diary_ids",ids).remove("diary_draft").apply();editingId[0]=null;note.setText("");save.setText("✦  Сохранить победу");render[0].run();showSavedBanner("Запись сохранена","Твоя маленькая победа осталась в дневнике ♡");});
        render[0].run();
    }

    private void showAppMessage(String message) {
        if (message == null || message.trim().isEmpty()) return;
        showSavedBanner("Study with Love", message);
    }

    private void showAppWarning(String message) {
        if (message == null || message.trim().isEmpty()) return;
        showSavedBanner("Обрати внимание", message);
    }

    public static boolean showForegroundReminder(String message) {
        MainActivity activity=foregroundActivity;
        if(activity==null||!activityVisible||activity.isFinishing())return false;
        activity.runOnUiThread(()->activity.showBottomReminderBanner(message));
        return true;
    }
    private void showBottomReminderBanner(String message) {
        android.view.View decorView=getWindow().getDecorView();
        if(!(decorView instanceof android.view.ViewGroup))return;
        android.view.ViewGroup decor=(android.view.ViewGroup)decorView;
        android.widget.FrameLayout overlay=new android.widget.FrameLayout(this);
        LinearLayout banner=new LinearLayout(this);
        banner.setOrientation(LinearLayout.HORIZONTAL);banner.setGravity(Gravity.CENTER_VERTICAL);
        banner.setPadding(dp(16),dp(12),dp(18),dp(12));
        banner.setBackground(shape(PALE,18,blendColors(PINK,BG,0.45f)));banner.setElevation(dp(10));
        TextView icon=text("✉",23,PINK,true);icon.setGravity(Gravity.CENTER);
        banner.addView(icon,lp(34,36,0,0,10,0));
        LinearLayout words=new LinearLayout(this);words.setOrientation(LinearLayout.VERTICAL);
        addText(words,"Study with Love",14,DARK,true);
        addText(words,message==null?"Твоё письмо себе уже можно открыть ✉":message,12,MUTED,false);
        banner.addView(words,new LinearLayout.LayoutParams(0,-2,1f));
        overlay.addView(banner,new android.widget.FrameLayout.LayoutParams(-1,-2));
        android.widget.FrameLayout.LayoutParams params=new android.widget.FrameLayout.LayoutParams(
                Math.min(getResources().getDisplayMetrics().widthPixels-dp(32),dp(420)),-2,
                Gravity.BOTTOM|Gravity.CENTER_HORIZONTAL);
        params.setMargins(dp(16),0,dp(16),dp(112));decor.addView(overlay,params);
        overlay.setAlpha(0f);overlay.setTranslationY(dp(18));
        overlay.animate().alpha(1f).translationY(0).setDuration(240).start();
        overlay.postDelayed(()->{if(overlay.getParent()!=null)overlay.animate().alpha(0f).translationY(dp(12)).setDuration(180).withEndAction(()->{if(overlay.getParent()!=null)decor.removeView(overlay);}).start();},4000);
    }

    private void showSavedBanner(String title, String subtitle) {
        android.widget.FrameLayout overlay = new android.widget.FrameLayout(this);
        LinearLayout banner = new LinearLayout(this);
        banner.setOrientation(LinearLayout.HORIZONTAL);
        banner.setGravity(Gravity.CENTER_VERTICAL);
        banner.setPadding(dp(16), dp(11), dp(18), dp(11));
        banner.setBackground(shape(PALE, 20, 0));
        banner.setElevation(dp(8));
        TextView icon = text("♡", 25, PINK, true);
        icon.setGravity(Gravity.CENTER);
        banner.addView(icon, lp(34, 36, 0, 0, 10, 0));
        LinearLayout words = new LinearLayout(this);
        words.setOrientation(LinearLayout.VERTICAL);
        addText(words, title, 14, DARK, true);
        addText(words, subtitle, 12, MUTED, false);
        banner.addView(words, new LinearLayout.LayoutParams(0, -2, 1f));
        overlay.addView(banner, new android.widget.FrameLayout.LayoutParams(-1, -2));
        android.view.ViewGroup decor = (android.view.ViewGroup) getWindow().getDecorView();
        android.widget.FrameLayout.LayoutParams params = new android.widget.FrameLayout.LayoutParams(
                Math.min(getResources().getDisplayMetrics().widthPixels - dp(32), dp(420)), -2,
                Gravity.TOP | Gravity.CENTER_HORIZONTAL);
        params.setMargins(dp(16), dp(12), dp(16), 0);
        if(Build.VERSION.SDK_INT>=21){overlay.setOnApplyWindowInsetsListener((view,insets)->{int safeTop;if(Build.VERSION.SDK_INT>=30){android.graphics.Insets bars=insets.getInsets(android.view.WindowInsets.Type.statusBars()|android.view.WindowInsets.Type.displayCutout());safeTop=bars.top;}else safeTop=insets.getSystemWindowInsetTop();android.widget.FrameLayout.LayoutParams safe=(android.widget.FrameLayout.LayoutParams)view.getLayoutParams();safe.topMargin=dp(12)+safeTop;view.setLayoutParams(safe);return insets;});}
        decor.addView(overlay, params);
        if(Build.VERSION.SDK_INT>=21)overlay.requestApplyInsets();
        overlay.setAlpha(0f);
        overlay.setTranslationY(dp(18));
        overlay.animate().alpha(1f).translationY(0).setDuration(220).start();
        overlay.postDelayed(() -> {
            if (overlay.getParent() != null) {
                overlay.animate().alpha(0f).translationY(dp(12)).setDuration(180)
                        .withEndAction(() -> { if (overlay.getParent() != null) decor.removeView(overlay); }).start();
            }
        }, 2400);
    }
    private void renderDiaryEntries(LinearLayout entries,EditText note,Button save,String[] editingId){
        entries.removeAllViews();Set<String> ids=new TreeSet<>(prefs.getStringSet("diary_ids",new TreeSet<String>()));List<String> sorted=new ArrayList<>(ids);java.util.Collections.sort(sorted,java.util.Collections.reverseOrder());
        if(sorted.isEmpty()){addText(entries,"🌷 Здесь появятся твои маленькие победы. Сохрани первую запись — и возвращайся к ней в трудные дни.",14,MUTED,false);}
        for(String id:sorted){String value=prefs.getString("diary_"+id,"");if(value.isEmpty())continue;
            LinearLayout entry=new LinearLayout(this);entry.setOrientation(LinearLayout.VERTICAL);entry.setPadding(dp(2),dp(9),dp(2),dp(12));
            LinearLayout top=new LinearLayout(this);top.setGravity(Gravity.CENTER_VERTICAL);
            TextView date=text("✿  "+new SimpleDateFormat("d MMMM yyyy · HH:mm",new Locale("ru")).format(new Date(diaryTimestamp(id))),11,PINK,true);top.addView(date,new LinearLayout.LayoutParams(0,dp(34),1f));
            TextView edit=text("✎",21,MUTED,true);edit.setGravity(Gravity.CENTER);edit.setContentDescription("Редактировать запись");top.addView(edit,lp(48,48,0,0,2,0));
            TextView del=text("⌫",20,MUTED,true);del.setGravity(Gravity.CENTER);del.setContentDescription("Удалить запись");top.addView(del,lp(48,48,0,0,0,0));
            entry.addView(top,lp(-1,36,0,0,0,3));
            String tag=prefs.getString("diary_tag_"+id,"Учёба");TextView tagView=text("#"+tag,11,PINK,true);entry.addView(tagView,lp(-1,22,0,0,0,4));
            TextView body=text(value,15,DARK,false);body.setGravity(Gravity.TOP);body.setPadding(0,dp(3),0,dp(8));entry.addView(body,lp(-1,-2,0,0,0,0));
            LinearLayout editArea=new LinearLayout(this);editArea.setOrientation(LinearLayout.VERTICAL);editArea.setVisibility(View.GONE);EditText editText=new EditText(this);editText.setText(value);editText.setTextSize(15);editText.setTextColor(DARK);editText.setGravity(Gravity.TOP);editText.setMinLines(3);editText.setBackground(shape(0xFFFFF9F7,14,0xFFEADDE2));editArea.addView(editText,lp(-1,100,0,0,0,7));Button saveInline=button("Сохранить",true),cancel=button("Отмена",false);editArea.addView(saveInline,lp(-1, 48,0,0,0,4));editArea.addView(cancel,lp(-1, 48,0,0,0,0));entry.addView(editArea,lp(-1,-2,0,0,0,0));
            edit.setOnClickListener(v->{body.setVisibility(View.GONE);tagView.setVisibility(View.GONE);editArea.setVisibility(View.VISIBLE);});cancel.setOnClickListener(v->{editArea.setVisibility(View.GONE);body.setVisibility(View.VISIBLE);tagView.setVisibility(View.VISIBLE);});saveInline.setOnClickListener(v->{String updated=editText.getText().toString().trim();if(updated.isEmpty()){editText.setError("Напиши пару слов");return;}prefs.edit().putString("diary_"+id,updated).apply();renderDiaryEntries(entries,note,save,editingId);});
            del.setOnClickListener(v->new android.app.AlertDialog.Builder(dialogContext()).setMessage("Удалить эту запись?").setNegativeButton("Отмена",null).setPositiveButton("Удалить",(d,w)->{Set<String> latest=new TreeSet<>(prefs.getStringSet("diary_ids",new TreeSet<String>()));latest.remove(id);prefs.edit().remove("diary_"+id).remove("diary_tag_"+id).putStringSet("diary_ids",latest).apply();renderDiaryEntries(entries,note,save,editingId);}).show());
            View line=new View(this);line.setBackgroundColor(blendColors(PINK,BG,isDarkAppearance()?0.42f:0.84f));entry.addView(line,lp(-1,1,0,5,0,0));entries.addView(entry,lp(-1,-2,0,0,0,7));
        }
    }


    private String mascotMessage(){
        int hour=Calendar.getInstance(AppTime.zone()).get(Calendar.HOUR_OF_DAY);
        if(currentStreak()>=3)return "🐰 Я горжусь твоей серией! Каждый шаг важен.";
        if(hour<12)return "🐰 Доброе утро! Начнём день с маленькой победы?";
        if(hour<18)return "🐰 Я рядом, если захочешь немного позаниматься.";
        return "🐰 Вечер — хорошее время спокойно повторить пройденное.";
    }
    private void showKnowledgeGarden(){
        currentScreen="garden";base("Сад знаний","Каждая тема — отдельное растение. Повторение помогает ему расцветать.");
        int total=0,done=0;
        for(Map.Entry<String,List<String>> e:chapters.entrySet())for(String topic:e.getValue()){total++;if(topicProgressForChapter(e.getKey(),topic)==100)done++;}
        LinearLayout summary=card();summary.setGravity(Gravity.CENTER);addText(summary,"🌼  "+done+" из "+total+" растений расцвели",18,PINK,true);addText(summary,"Продолжай учиться в своём темпе — сад будет расти.",13,MUTED,false);root.addView(summary,lp(-1,-2,0,0,0,12));
        for(Map.Entry<String,List<String>> e:chapters.entrySet()){
            LinearLayout group=card();addText(group,e.getKey(),15,DARK,true);
            for(String topic:e.getValue()){
                int p=topicProgressForChapter(e.getKey(),topic);LinearLayout line=new LinearLayout(this);line.setGravity(Gravity.CENTER_VERTICAL);
                TextView plant=text(p==100?"🌸":p>0?"🌿":"🌱",25,PINK,true);line.addView(plant,lp(42,42,0,0,8,0));
                LinearLayout words=new LinearLayout(this);words.setOrientation(LinearLayout.VERTICAL);words.addView(text(topic,13,DARK,true));words.addView(text(p==100?"Цветёт · тема завершена":p>0?"Растёт · прогресс "+p+"%":"Росток · начни изучение",11,MUTED,false));line.addView(words,new LinearLayout.LayoutParams(0,-2,1f));group.addView(line,lp(-1,-2,0,3,0,3));
            }root.addView(group,lp(-1,-2,0,0,0,9));
        }
        Button water=button("💧  Полить сад повторением",true);water.setOnClickListener(v->{prefs.edit().putInt("garden_water_count",prefs.getInt("garden_water_count",0)+1).putLong("garden_last_water",System.currentTimeMillis()).apply();showAppMessage("Сад полит! Повторение помогает знаниям 🌿");});root.addView(water,lp(-1,50,0,4,0,10));
    }
    private void showPostcards(){
        currentScreen="postcards";base("Коллекция открыток","Открытки сохраняют важные учебные моменты.");
        int days=prefs.getStringSet("study_days",new TreeSet<String>()).size(),completed=prefs.getInt("done_count",0),sessions=prefs.getInt("postcard_focus_count",0);
        String[][] cards={{"🌱","Первый шаг","За первый учебный день",days>=1?"1":"0"},{"🌷","Неделя заботы","За 7 дней занятий",days>=7?"1":"0"},{"🌸","Цветущий сад","За первую завершённую тему",completed>=1?"1":"0"},{"✨","Сила фокуса","За первую завершённую фокус-сессию",sessions>=1?"1":"0"},{"💐","Постоянство","За 30 дней занятий",days>=30?"1":"0"}};
        for(String[] item:cards){boolean unlocked="1".equals(item[3]);LinearLayout c=card();c.setGravity(Gravity.CENTER);c.setPadding(dp(18),dp(20),dp(18),dp(20));c.setBackground(shape(unlocked?0xFFFFF0F4:0xFFF1ECEE,22,0));addText(c,item[0],34,PINK,true);addText(c,item[1],18,DARK,true);addText(c,item[2],12,MUTED,false);addText(c,unlocked?"Открытка открыта ♡":"Пока закрыта",12,unlocked?PINK:MUTED,true);
            if(unlocked){Button share=button("Поделиться открыткой",false);share.setOnClickListener(v->{Intent send=new Intent(Intent.ACTION_SEND);send.setType("text/plain");send.putExtra(Intent.EXTRA_TEXT,item[0]+" "+item[1]+" — "+item[2]+" ♡");startActivity(Intent.createChooser(send,"Поделиться открыткой"));});c.addView(share,lp(-1, 48,0,8,0,0));}root.addView(c,lp(-1,-2,0,0,0,10));
        }
    }


    @Override public void onUserLeaveHint(){super.onUserLeaveHint();if(timerRunning&&!timerIsBreak)prefs.edit().putBoolean("focus_left_app",true).apply();}
    private void showFlower() {
        currentScreen="flower";
        Set<String> days=new TreeSet<>(prefs.getStringSet("study_days",new TreeSet<String>()));
        int count=days.size(),waterCount=prefs.getInt("flower_water_count",0),petals=prefs.getInt("flower_petals",0);
        int flowerIndex=Math.floorMod(prefs.getInt("flower_type",0),5);int streak=currentStreak();
        String stage=count>=30?"Пышное цветение":count>=14?"Цветочек окреп":count>=7?"Появились бутоны":count>=3?"Первые листочки":"Маленький росток";
        base("Мой цветочек","Он растёт вместе с твоими учебными победами");
        LinearLayout c=card();c.setGravity(Gravity.CENTER);
        android.widget.FrameLayout garden=new android.widget.FrameLayout(this);garden.setClipChildren(false);garden.setClipToPadding(false);
        FlowerPotView pot=new FlowerPotView(this);android.widget.FrameLayout.LayoutParams potLp=new android.widget.FrameLayout.LayoutParams(dp(142),dp(112),Gravity.CENTER);potLp.topMargin=dp(70);garden.addView(pot,potLp);
        FlowerArtView art=new FlowerArtView(this,flowerIndex,count,streak);android.widget.FrameLayout.LayoutParams flowerLp=new android.widget.FrameLayout.LayoutParams(dp(150),dp(150),Gravity.CENTER);flowerLp.topMargin=-dp(27);garden.addView(art,flowerLp);
        // Draw the pot rim and soil in front of the lower stem so the flower visibly grows from inside the pot.
        android.widget.FrameLayout.LayoutParams frontPotLp=new android.widget.FrameLayout.LayoutParams(dp(142),dp(112),Gravity.CENTER);frontPotLp.topMargin=dp(70);garden.addView(new FlowerPotView(this),frontPotLp);
        WaterCanView can=new WaterCanView(this);can.setVisibility(View.GONE);android.widget.FrameLayout.LayoutParams canLp=new android.widget.FrameLayout.LayoutParams(dp(66),dp(58),Gravity.RIGHT|Gravity.TOP);canLp.setMargins(0,dp(20),dp(12),0);garden.addView(can,canLp);
        WaterStreamView stream=new WaterStreamView(this);stream.setVisibility(View.GONE);android.widget.FrameLayout.LayoutParams streamLp=new android.widget.FrameLayout.LayoutParams(dp(74),dp(92),Gravity.RIGHT|Gravity.TOP);streamLp.setMargins(0,dp(65),dp(57),0);garden.addView(stream,streamLp);
        if(flowerBreatheAnimator!=null){flowerBreatheAnimator.cancel();flowerBreatheAnimator=null;}
        if(!prefs.getBoolean("reduce_motion",false)){flowerBreatheAnimator=android.animation.ObjectAnimator.ofFloat(art,View.SCALE_Y,.985f,1.025f,.985f);flowerBreatheAnimator.setDuration(2400);flowerBreatheAnimator.setRepeatCount(android.animation.ValueAnimator.INFINITE);flowerBreatheAnimator.start();}
        c.addView(garden,lp(-1,230,0,0,0,8));addText(c,stage,21,DARK,true);addText(c,count+" дней занятий · "+totalStudyMinutes()+" минут вместе",13,MUTED,false);addText(c,"✿  "+petals+" лепестков заботы",14,PINK,true);root.addView(c,lp(-1,-2,0,0,0,12));
        LinearLayout care=card();addText(care,"УХОД ЗА ЦВЕТОЧКОМ",12,PINK,true);addText(care,"Поливай цветочек раз в день. Вода появится только после нажатия.",13,MUTED,false);
        boolean watered=prefs.getString("flower_water_date","").equals(todayKey());Button waterButton=button(watered?"Уже полит сегодня ✓":"Полить цветочек",true);waterButton.setEnabled(!watered);
        waterButton.setOnClickListener(v->{
            haptic(waterButton,true);
            waterButton.setEnabled(false);waterButton.setText("Цветочек пьёт воду…");
            if(!prefs.getBoolean("reduce_motion",false)){
                can.setVisibility(View.VISIBLE);stream.setVisibility(View.VISIBLE);
                can.setPivotX(dp(55));can.setPivotY(dp(45));
                android.animation.ObjectAnimator pour=android.animation.ObjectAnimator.ofFloat(can,"rotation",0f,-28f,-18f,0f);pour.setDuration(550);
                android.animation.ObjectAnimator streamMove=android.animation.ObjectAnimator.ofFloat(stream,View.TRANSLATION_Y,0f,dp(24));streamMove.setDuration(500);
                android.animation.ObjectAnimator streamFade=android.animation.ObjectAnimator.ofFloat(stream,View.ALPHA,0f,1f,.9f,0f);streamFade.setDuration(500);
                android.animation.ObjectAnimator bloom=android.animation.ObjectAnimator.ofFloat(art,View.SCALE_X,1f,1.06f,1f);bloom.setDuration(500);
                pour.start();streamMove.start();streamFade.start();bloom.start();
            }
            prefs.edit().putString("flower_water_date",todayKey()).putInt("flower_water_count",waterCount+1).putInt("flower_petals",petals+1).apply();
            new Handler(Looper.getMainLooper()).postDelayed(()->{if(!isFinishing()&&"flower".equals(currentScreen))showFlower();},1450);
        });
        care.addView(waterButton,lp(-1,48,0,8,0,8));
        Button change=button("Сменить вид цветка",false);change.setOnClickListener(v->{prefs.edit().putInt("flower_type",(flowerIndex+1)%5).apply();showFlower();});care.addView(change,lp(-1,48,0,0,0,0));root.addView(care,lp(-1,-2,0,0,0,12));
        addText(root,"Твой цветочек растёт в своём горшочке — так же, как твои маленькие победы ♡",14,MUTED,false);backHome();
    }

    private class FlowerPotView extends View {
        private final android.graphics.Paint p=new android.graphics.Paint(3);
        FlowerPotView(android.content.Context c){super(c);}
        @Override protected void onDraw(android.graphics.Canvas canvas){super.onDraw(canvas);float w=getWidth(),h=getHeight();p.setShader(new android.graphics.LinearGradient(0,0,w,h,0xFFD58A68,0xFF9D5948,android.graphics.Shader.TileMode.CLAMP));android.graphics.Path pot=new android.graphics.Path();pot.moveTo(w*.12f,h*.12f);pot.lineTo(w*.88f,h*.12f);pot.lineTo(w*.76f,h*.94f);pot.quadTo(w*.5f,h*1.04f,w*.24f,h*.94f);pot.close();canvas.drawPath(pot,p);p.setShader(null);p.setColor(0xFFE8B08D);canvas.drawRoundRect(w*.08f,h*.08f,w*.92f,h*.24f,h*.08f,h*.08f,p);p.setColor(0xFF704638);canvas.drawOval(w*.18f,h*.13f,w*.82f,h*.23f,p);p.setColor(0xFF5D4933);canvas.drawOval(w*.19f,h*.145f,w*.81f,h*.225f,p);p.setColor(0xFF6D9B4C);for(int i=0;i<13;i++){float x=w*(.22f+i*.047f);float y=h*(.17f+(i%3)*.018f);canvas.drawLine(x,y,x-3,y-8,p);canvas.drawLine(x,y,x+4,y-7,p);}}
    }
    private class FlowerArtView extends View {
        private final android.graphics.Paint p=new android.graphics.Paint(3);private final int type,days,streak;
        FlowerArtView(android.content.Context c,int t,int d,int st){super(c);type=t;days=d;streak=st;}
        private void petal(android.graphics.Canvas c,float x,float y,float rx,float ry,int light,int mid,int dark){
            p.setStyle(android.graphics.Paint.Style.FILL);p.setShader(new android.graphics.LinearGradient(x-rx,y-ry,x+rx,y+ry,light,mid,android.graphics.Shader.TileMode.CLAMP));c.drawOval(x-rx,y-ry,x+rx,y+ry,p);p.setShader(null);p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(dp(1));p.setColor(dark);c.drawLine(x,y-ry*.65f,x,y+ry*.55f,p);p.setStyle(android.graphics.Paint.Style.FILL);
        }
        @Override protected void onDraw(android.graphics.Canvas c){super.onDraw(c);float w=getWidth(),h=getHeight(),stemX=w*.5f,baseY=h*.91f,headY=h*.29f;int[][] palettes={{0xFFFFD6E1,0xFFE879A0,0xFFB94B70},{0xFFFFE4EE,0xFFF3A9C1,0xFFC86C8A},{0xFFFFF1B8,0xFFEABF45,0xFFB77C20},{0xFFF3D9F4,0xFFC78BCB,0xFF89558F},{0xFFFFDCCB,0xFFEB9875,0xFFB95F48}};int[] col=palettes[type%palettes.length];
            p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(dp(5));p.setStrokeCap(android.graphics.Paint.Cap.ROUND);p.setColor(0xFF397A45);android.graphics.Path stem=new android.graphics.Path();stem.moveTo(stemX,baseY);stem.cubicTo(stemX-4,baseY-55,stemX+8,headY+55,stemX,headY+8);c.drawPath(stem,p);p.setStyle(android.graphics.Paint.Style.FILL);
            android.graphics.Path left=new android.graphics.Path();left.moveTo(stemX,baseY*.79f);left.cubicTo(stemX-42,baseY*.69f,stemX-48,baseY*.59f,stemX-12,baseY*.64f);left.cubicTo(stemX-4,baseY*.67f,stemX-1,baseY*.73f,stemX,baseY*.79f);p.setShader(new android.graphics.LinearGradient(stemX-45,baseY*.6f,stemX+3,baseY*.8f,0xFF9BCB70,0xFF347A43,android.graphics.Shader.TileMode.CLAMP));c.drawPath(left,p);p.setShader(null);p.setColor(0xFFDBE9A4);p.setStrokeWidth(dp(1));c.drawLine(stemX-5,baseY*.73f,stemX-37,baseY*.65f,p);
            android.graphics.Path right=new android.graphics.Path();right.moveTo(stemX,baseY*.69f);right.cubicTo(stemX+40,baseY*.56f,stemX+49,baseY*.49f,stemX+13,baseY*.55f);right.cubicTo(stemX+4,baseY*.59f,stemX+1,baseY*.64f,stemX,baseY*.69f);p.setShader(new android.graphics.LinearGradient(stemX,baseY*.5f,stemX+45,baseY*.7f,0xFFB5D77C,0xFF397D48,android.graphics.Shader.TileMode.CLAMP));c.drawPath(right,p);p.setShader(null);p.setColor(0xFFDDEBA7);c.drawLine(stemX+5,baseY*.63f,stemX+38,baseY*.55f,p);
            float fx=stemX,fy=headY;float openness=.58f+.42f*Math.min(7,Math.max(0,streak))/7f;c.save();c.scale(openness,openness,fx,fy);for(int ring=0;ring<2;ring++){int count=ring==0?12:10;for(int j=0;j<count;j++){c.save();c.rotate(j*360f/count+(ring==0?0:18),fx,fy);float yy=ring==0?-23:-18;petal(c,fx,fy+yy,ring==0?8.5f:7f,ring==0?27:21,ring==0?col[0]:col[1],col[1],col[2]);c.restore();}}
            p.setShader(new android.graphics.RadialGradient(fx-3,fy-4,14,new int[]{0xFFFFF4B2,0xFFFFC84D,0xFFB66A22},null,android.graphics.Shader.TileMode.CLAMP));c.drawCircle(fx,fy,13,p);p.setShader(null);p.setColor(0xFF8F5523);for(int k=0;k<18;k++){double a=k*2.399;float r=3+(k%4)*2;c.drawCircle(fx+(float)Math.cos(a)*r,fy+(float)Math.sin(a)*r,1.15f,p);}
            c.restore();if(days<3){p.setColor(0xFF6C9D4F);c.drawOval(fx-8,fy+20,fx+8,fy+43,p);}
        }
    }

    private class WaterCanView extends View {
        private final android.graphics.Paint p=new android.graphics.Paint(3);
        WaterCanView(android.content.Context c){super(c);}
        @Override protected void onDraw(android.graphics.Canvas c){super.onDraw(c);float w=getWidth(),h=getHeight();p.setColor(0xFF9AB9C8);p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(5);c.drawArc(w*.02f,h*.15f,w*.55f,h*.92f,80,200,false,p);p.setStyle(android.graphics.Paint.Style.FILL);p.setColor(0xFF82AFC0);c.drawRoundRect(w*.2f,h*.35f,w*.82f,h*.85f,10,10,p);p.setColor(0xFFAED0DA);c.drawRoundRect(w*.17f,h*.27f,w*.83f,h*.42f,8,8,p);p.setColor(0xFF82AFC0);android.graphics.Path spout=new android.graphics.Path();spout.moveTo(w*.72f,h*.42f);spout.lineTo(w*.98f,h*.16f);spout.lineTo(w*.88f,h*.12f);spout.lineTo(w*.62f,h*.36f);spout.close();c.drawPath(spout,p);}
    }
    private class WaterStreamView extends View {
        private final android.graphics.Paint p=new android.graphics.Paint(3);
        WaterStreamView(android.content.Context c){super(c);}
        @Override protected void onDraw(android.graphics.Canvas c){super.onDraw(c);p.setColor(0xFF70BDE0);p.setStrokeWidth(4);p.setStrokeCap(android.graphics.Paint.Cap.ROUND);for(int i=0;i<5;i++){float x=dp(10+i*11);c.drawLine(x,dp(i%2*8),x-5,dp(48+i%3*9),p);p.setStyle(android.graphics.Paint.Style.FILL);c.drawCircle(x-5,dp(53+i%3*9),dp(3),p);p.setStyle(android.graphics.Paint.Style.STROKE);}}
    }

    private void updateAchievementDates(){
        int days=prefs.getStringSet("study_days",new TreeSet<String>()).size(),minutes=totalStudyMinutes(),completed=0;for(List<String> topics:chapters.values())completed+=countCompleted(topics);int sessions=prefs.getInt("done_count",0);
        String[][] values={{"Первые шаги",String.valueOf(days>=1)},{"Неделя стараний",String.valueOf(days>=7)},{"Две недели",String.valueOf(days>=14)},{"Месяц успеха",String.valueOf(days>=30)},{"Два месяца",String.valueOf(days>=60)},{"Сто дней",String.valueOf(days>=100)},{"Маленький математик",String.valueOf(completed>=1)},{"Счёт — это просто",String.valueOf(completed>=5)},{"Знаток математики",String.valueOf(completed>=10)},{"Мастер знаний",String.valueOf(completed>=41)},{"Первый час",String.valueOf(minutes>=60)},{"10 часов учёбы",String.valueOf(minutes>=600)},{"Настойчивость",String.valueOf(sessions>=25)},{"Пятьдесят побед",String.valueOf(completed+sessions>=50)},{"Возвращаюсь к цели",String.valueOf(days>=3)},{"Ритм учёбы",String.valueOf(days>=5)}};
        SharedPreferences.Editor e=prefs.edit();String date=new SimpleDateFormat("d MMMM yyyy",new Locale("ru")).format(new Date());boolean changed=false;
        for(String[] v:values)if(Boolean.parseBoolean(v[1])&&!prefs.contains("achievement_date_"+v[0])){e.putString("achievement_date_"+v[0],date);changed=true;}if(changed)e.apply();
    }

    private android.graphics.drawable.Drawable roundedAchievementProgress(int trackColor,int fillColor){
        GradientDrawable track=new GradientDrawable();track.setColor(trackColor);track.setCornerRadius(dp(5));
        GradientDrawable fill=new GradientDrawable();fill.setColor(fillColor);fill.setCornerRadius(dp(5));
        android.graphics.drawable.LayerDrawable layers=new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[]{track,new android.graphics.drawable.ClipDrawable(fill,Gravity.LEFT,android.graphics.drawable.ClipDrawable.HORIZONTAL)});
        layers.setId(0,android.R.id.background);layers.setId(1,android.R.id.progress);
        return new android.graphics.drawable.InsetDrawable(layers,dp(2),0,dp(2),0);
    }

    private void showAchievements() {
        currentScreen="achievements";
        base("Мои достижения","Каждый маленький шаг — часть большого результата");
        int days=prefs.getStringSet("study_days",new TreeSet<String>()).size();
        int minutes=totalStudyMinutes(),completed=0,sessions=prefs.getInt("done_count",0);
        for(List<String> topics:chapters.values())completed+=countCompleted(topics);
        String[][] a={
            {"🌱","Первые шаги","Первый день занятий",String.valueOf(days>=1),"1"},
            {"🌷","Неделя стараний","7 дней занятий",String.valueOf(days>=7),"7"},
            {"🌸","Две недели","14 дней занятий",String.valueOf(days>=14),"14"},
            {"💐","Месяц успеха","30 дней занятий",String.valueOf(days>=30),"30"},
            {"🏵️","Два месяца","60 дней занятий",String.valueOf(days>=60),"60"},
            {"🌻","Сто дней","100 дней занятий",String.valueOf(days>=100),"100"},
            {"📚","Маленький математик","Завершена первая тема",String.valueOf(completed>=1),"1"},
            {"🧮","Счёт — это просто","Завершено 5 тем",String.valueOf(completed>=5),"5"},
            {"🎓","Знаток математики","Завершено 10 тем",String.valueOf(completed>=10),"10"},
            {"🌟","Мастер знаний","Завершены все 41 темы",String.valueOf(completed>=41),"41"},
            {"⏳","Первый час","60 минут занятий",String.valueOf(minutes>=60),"60"},
            {"⌛","10 часов учёбы","600 минут занятий",String.valueOf(minutes>=600),"600"},
            {"🚀","Настойчивость","25 учебных занятий",String.valueOf(sessions>=25),"25"},
            {"💎","Пятьдесят побед","50 тем или занятий",String.valueOf(completed+sessions>=50),"50"},
            {"💗","Возвращаюсь к цели","Занятия в 3 разных дня",String.valueOf(days>=3),"3"},
            {"✨","Ритм учёбы","Занятия в 5 разных дней",String.valueOf(days>=5),"5"}
        };
        int unlocked=0;
        for(String[] x:a)if(Boolean.parseBoolean(x[3]))unlocked++;
        int xp=minutes*10,level=xp/1000+1,levelProgress=xp%1000;
        int surface=isDarkAppearance()?0xFF292431:0xFFFFF7FA;
        int softSurface=isDarkAppearance()?0xFF342D39:0xFFFFF0F4;
        int border=isDarkAppearance()?0xFF514454:0xFFF0DCE4;

        LinearLayout hero=new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(dp(16),dp(15),dp(16),dp(14));
        hero.setBackground(shape(surface,22,border));
        LinearLayout heroTop=new LinearLayout(this);
        heroTop.setGravity(Gravity.CENTER_VERTICAL);
        TextView levelBadge=text("✦",20,0xFFFFFFFF,true);
        levelBadge.setGravity(Gravity.CENTER);
        levelBadge.setBackground(shape(PINK,30,0));
        heroTop.addView(levelBadge,lp(42,42,0,0,11,0));
        LinearLayout levelWords=new LinearLayout(this);
        levelWords.setOrientation(LinearLayout.VERTICAL);
        addText(levelWords,"ТВОЙ УРОВЕНЬ · "+levelName(level).toUpperCase(Locale.getDefault()),10,PINK,true);
        addText(levelWords,"Уровень "+level,22,DARK,true);
        heroTop.addView(levelWords,new LinearLayout.LayoutParams(0,-2,1f));
        TextView xpPill=text(xp+" XP",12,PINK,true);
        xpPill.setGravity(Gravity.CENTER);
        xpPill.setPadding(dp(10),dp(7),dp(10),dp(7));
        xpPill.setBackground(shape(softSurface,18,0));
        heroTop.addView(xpPill,lp(-2,34,5,0,0,0));
        hero.addView(heroTop,lp(-1,-2,0,0,0,11));
        LinearLayout xpLabels=new LinearLayout(this);
        xpLabels.setGravity(Gravity.CENTER_VERTICAL);
        TextView xpCaption=text("ПРОГРЕСС ДО СЛЕДУЮЩЕГО УРОВНЯ",9,MUTED,true);
        xpLabels.addView(xpCaption,new LinearLayout.LayoutParams(0,-2,1f));
        xpLabels.addView(text(levelProgress+"/1000 XP",10,PINK,true));
        hero.addView(xpLabels,lp(-1,-2,0,0,0,5));
        ProgressBar xpBar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);
        xpBar.setMax(1000);xpBar.setProgress(levelProgress);
        xpBar.setProgressDrawable(roundedAchievementProgress(isDarkAppearance()?0xFF514650:0xFFEEDFE5,PINK));
        hero.addView(xpBar,lp(-1,9,0,0,0,10));
        LinearLayout stats=new LinearLayout(this);
        stats.setGravity(Gravity.CENTER);
        String[] statValues={String.valueOf(days),String.valueOf(completed),String.valueOf(sessions)};
        String[] statLabels={"дней учёбы","тем завершено","занятий"};
        for(int i=0;i<3;i++){
            LinearLayout stat=new LinearLayout(this);stat.setOrientation(LinearLayout.VERTICAL);stat.setGravity(Gravity.CENTER);
            addText(stat,statValues[i],17,DARK,true);
            addText(stat,statLabels[i],9,MUTED,false);
            LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(0,-2,1f);
            if(i>0)sp.leftMargin=dp(4);
            stats.addView(stat,sp);
            if(i<2){View divider=new View(this);divider.setBackgroundColor(border);stats.addView(divider,lp(1,28,2,0,2,0));}
        }
        hero.addView(stats,lp(-1,-2,0,0,0,0));
        root.addView(hero,lp(-1,-2,0,0,0,13));

        LinearLayout collection=new LinearLayout(this);
        collection.setGravity(Gravity.CENTER_VERTICAL);
        addText(collection,"КОЛЛЕКЦИЯ НАГРАД",11,PINK,true);
        TextView count=text(unlocked+" из "+a.length,12,DARK,true);
        count.setGravity(Gravity.CENTER);
        count.setPadding(dp(10),dp(5),dp(10),dp(5));
        count.setBackground(shape(softSurface,16,0));
        collection.addView(new View(this),new LinearLayout.LayoutParams(0,1,1f));
        collection.addView(count,lp(-2,29,0,0,0,0));
        root.addView(collection,lp(-1,-2,0,0,0,3));
        ProgressBar overall=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);
        overall.setMax(a.length);overall.setProgress(unlocked);
        overall.setProgressDrawable(roundedAchievementProgress(isDarkAppearance()?0xFF514650:0xFFE9D4DE,PINK));
        root.addView(overall,lp(-1,8,0,0,0,9));
        int nextIndex=-1;
        for(int i=0;i<a.length;i++)if(!Boolean.parseBoolean(a[i][3])){nextIndex=i;break;}
        if(nextIndex<0){
            TextView complete=text("✧  Все достижения открыты!",13,PINK,true);
            complete.setGravity(Gravity.CENTER);complete.setBackground(shape(softSurface,16,0));
            root.addView(complete,lp(-1,42,0,0,0,10));
        }else{
            String[] next=a[nextIndex];int target=Integer.parseInt(next[4]);
            int current=achievementCurrent(nextIndex,days,minutes,completed,sessions);
            LinearLayout nextCard=new LinearLayout(this);nextCard.setGravity(Gravity.CENTER_VERTICAL);
            nextCard.setPadding(dp(12),dp(9),dp(12),dp(9));nextCard.setBackground(shape(softSurface,17,0));
            TextView nextIcon=text(next[0],25,PINK,true);nextIcon.setGravity(Gravity.CENTER);
            nextCard.addView(nextIcon,lp(42,42,0,0,10,0));
            LinearLayout nextWords=new LinearLayout(this);nextWords.setOrientation(LinearLayout.VERTICAL);
            addText(nextWords,"СЛЕДУЮЩАЯ НАГРАДА",9,PINK,true);
            addText(nextWords,next[1],13,DARK,true);
            addText(nextWords,"Осталось: "+Math.max(0,target-current)+(nextIndex>=10&&nextIndex<=11?" мин":(nextIndex<=5||nextIndex>=14)?" дней":" шагов"),10,MUTED,false);
            nextCard.addView(nextWords,new LinearLayout.LayoutParams(0,-2,1f));
            root.addView(nextCard,lp(-1,-2,0,0,0,9));
        }

        addText(root,"ТВОИ НАГРАДЫ",11,PINK,true);
        android.widget.GridLayout grid=new android.widget.GridLayout(this);
        grid.setColumnCount(2);grid.setUseDefaultMargins(false);
        for(int ai=0;ai<a.length;ai++){
            String[] x=a[ai];boolean open=Boolean.parseBoolean(x[3]);
            int target=Integer.parseInt(x[4]);
            int current=achievementCurrent(ai,days,minutes,completed,sessions);
            LinearLayout tile=new LinearLayout(this);tile.setOrientation(LinearLayout.VERTICAL);
            tile.setGravity(Gravity.CENTER);tile.setPadding(dp(11),dp(10),dp(11),dp(10));
            tile.setBackground(shape(open?softSurface:surface,18,open?blendColors(PINK,BG,0.35f):border));
            TextView icon=text(x[0],29,open?PINK:MUTED,true);icon.setGravity(Gravity.CENTER);
            tile.addView(icon,lp(-1,39,0,0,0,5));
            TextView name=text(x[1],13,DARK,true);name.setGravity(Gravity.CENTER);
            name.setMaxLines(2);name.setMinHeight(dp(34));
            tile.addView(name,lp(-1,-2,0,0,0,2));
            TextView desc=text(x[2],10,MUTED,false);desc.setGravity(Gravity.CENTER);
            desc.setMaxLines(2);desc.setMinHeight(dp(29));
            tile.addView(desc,lp(-1,-2,0,0,0,4));
            if(open){
                TextView status=text("✓  ОТКРЫТО",9,PINK,true);status.setGravity(Gravity.CENTER);
                status.setBackground(shape(isDarkAppearance()?0xFF493344:0xFFFFE8F0,14,0));
                tile.addView(status,lp(-1,25,0,2,0,0));
            }else{
                String progress=target>=100?String.format(Locale.US,"%.0f%%",Math.min(100,current*100f/target)):Math.min(current,target)+"/"+target;
                TextView status=text(progress,10,MUTED,true);status.setGravity(Gravity.CENTER);
                tile.addView(status,lp(-1,19,0,0,0,1));
                ProgressBar bar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);
                bar.setIndeterminate(false);bar.setMax(Math.max(1,target));
                bar.setProgressDrawable(roundedAchievementProgress(isDarkAppearance()?0xFF514650:0xFFECE1E5,PINK));
                bar.setProgress(Math.max(0,Math.min(current,target)));
                tile.addView(bar,lp(-1,6,0,4,0,0));
            }
            android.widget.GridLayout.LayoutParams gp=new android.widget.GridLayout.LayoutParams();
            gp.width=0;gp.height=dp(151);
            gp.columnSpec=android.widget.GridLayout.spec(android.widget.GridLayout.UNDEFINED,1f);
            gp.setMargins(dp(4),dp(4),dp(4),dp(4));grid.addView(tile,gp);
            tile.setOnClickListener(v->animateLessonTap(tile,()->showAchievementDetail(x[0],x[1],x[2],open,current,target)));
        }
        root.addView(grid,lp(-1,-2,0,5,0,8));
        backHome();
    }

    private void showAchievementDetail(String emoji,String name,String description,boolean unlocked,int current,int target){
        LinearLayout panel=new LinearLayout(this);panel.setOrientation(LinearLayout.VERTICAL);panel.setGravity(Gravity.CENTER_HORIZONTAL);panel.setPadding(dp(22),dp(18),dp(22),dp(18));
        panel.setBackground(shape(isDarkAppearance()?0xFF292431:0xFFFFF7FA,24,isDarkAppearance()?0xFF514454:0xFFF0D7E1));
        TextView icon=text(emoji,54,PINK,true);icon.setGravity(Gravity.CENTER);icon.setBackground(shape(isDarkAppearance()?0xFF3B3040:0xFFFFE8F0,48,0));panel.addView(icon,lp(104,104,0,0,0,12));
        TextView title=text(name,20,DARK,true);title.setGravity(Gravity.CENTER);panel.addView(title,lp(-1,-2,0,0,0,7));
        TextView desc=text(description,14,MUTED,false);desc.setGravity(Gravity.CENTER);panel.addView(desc,lp(-1,-2,0,0,0,12));
        if(unlocked){String date=prefs.getString("achievement_date_"+name,"Дата получения не сохранена");TextView status=text("✦  ДОСТИЖЕНИЕ ОТКРЫТО",11,PINK,true);status.setGravity(Gravity.CENTER);status.setBackground(shape(isDarkAppearance()?0xFF493344:0xFFFFE8F0,18,0));panel.addView(status,lp(-1,38,0,0,0,7));TextView when=text("Получено: "+date,12,MUTED,true);when.setGravity(Gravity.CENTER);panel.addView(when,lp(-1,26,0,0,0,0));}
        else{TextView progress=text("Прогресс · "+Math.min(current,target)+" из "+target,13,PINK,true);progress.setGravity(Gravity.CENTER);panel.addView(progress,lp(-1,30,0,0,0,5));ProgressBar bar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);bar.setMax(Math.max(1,target));bar.setIndeterminate(false);bar.setProgressDrawable(roundedAchievementProgress(0xFFEADDE4,PINK));bar.setProgress(0);LinearLayout.LayoutParams barLp=lp(-1,9,0,0,0,0);barLp.leftMargin=dp(8);barLp.rightMargin=dp(8);panel.addView(bar,barLp);final int detailProgress=Math.max(0,Math.min(current,target));bar.post(()->{bar.setMax(Math.max(1,target));android.animation.ObjectAnimator fillAnimator=android.animation.ObjectAnimator.ofInt(bar,"progress",detailProgress);fillAnimator.setDuration(650);fillAnimator.setInterpolator(new android.view.animation.DecelerateInterpolator());fillAnimator.start();});}
        android.app.AlertDialog dialog=new android.app.AlertDialog.Builder(dialogContext()).setView(panel).setPositiveButton("Понятно",null).create();
        dialog.setOnShowListener(d->{if(dialog.getWindow()!=null){android.view.Window window=dialog.getWindow();window.setBackgroundDrawableResource(android.R.color.transparent);window.setDimAmount(0.24f);window.setLayout(Math.min(getResources().getDisplayMetrics().widthPixels-dp(40),dp(360)),-2);View decor=window.getDecorView();decor.setAlpha(0f);decor.setScaleX(0.92f);decor.setScaleY(0.92f);decor.setPivotX(decor.getWidth()/2f);decor.setPivotY(decor.getHeight()/2f);decor.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(280).setInterpolator(new android.view.animation.DecelerateInterpolator()).start();}});
        dialog.show();
    }

    private void styleFormField(EditText field){
        if(field==null)return;
        boolean dark=isDarkAppearance();
        int fill=dark?0xFF342D39:0xFFFFF7F9;
        int stroke=dark?0xFF665260:0xFFEAD5DE;
        int ink=dark?0xFFF5EAF0:DARK;
        int hint=dark?0xFFBDAEB9:MUTED;
        field.setTextColor(ink);
        field.setHintTextColor(hint);
        field.setPadding(dp(14),dp(10),dp(14),dp(10));
        field.setBackground(shape(fill,15,stroke));
        field.setHighlightColor(dark?0xFF80566B:0x66C97891);
        field.setIncludeFontPadding(false);
    }

    private android.content.Context dialogContext(){
        android.view.ContextThemeWrapper themed=new android.view.ContextThemeWrapper(this,isDarkAppearance()?R.style.AppDialogDark:R.style.AppDialogLight);
        themed.getTheme().applyStyle(accentStyleForColor(ThemePalette.resolve(this,prefs).accent),true);
        return themed;
    }

    private void polishDialog(android.app.AlertDialog dialog){
        if(dialog==null||dialog.getWindow()==null)return;
        android.view.Window window=dialog.getWindow();
        ThemePalette palette=ThemePalette.resolve(this,prefs);
        int surface=palette.surface;
        int outline=palette.border;
        window.setBackgroundDrawable(shape(surface,24,outline));
        window.setDimAmount(0.30f);
        int width=Math.min(getResources().getDisplayMetrics().widthPixels-dp(36),dp(420));
        window.setLayout(Math.max(dp(280),width),-2);
        View decor=window.getDecorView();
        if(prefs==null||!prefs.getBoolean("reduce_motion",false)){
            decor.setAlpha(0f);decor.setScaleX(0.96f);decor.setScaleY(0.96f);decor.setTranslationY(dp(8));
            decor.animate().alpha(1f).scaleX(1f).scaleY(1f).translationY(0f).setDuration(220).setInterpolator(new android.view.animation.DecelerateInterpolator(1.6f)).start();
        }
        android.widget.Button positive=dialog.getButton(-1),negative=dialog.getButton(-2),neutral=dialog.getButton(-3);
        if(positive!=null){positive.setTextColor(PINK);positive.setAllCaps(false);positive.setTypeface(android.graphics.Typeface.DEFAULT,android.graphics.Typeface.BOLD);}
        if(negative!=null){negative.setTextColor(MUTED);negative.setAllCaps(false);}
        if(neutral!=null){neutral.setTextColor(PINK);neutral.setAllCaps(false);}
    }

    private int achievementCurrent(int index,int days,int minutes,int completed,int sessions){if(index<=5||index>=14)return days;if(index<=9)return completed;if(index<=11)return minutes;if(index==12)return sessions;if(index==13)return completed+sessions;return 0;}

    private void scheduleFutureLetterReminder(String id,String date) {
        try {
            java.text.SimpleDateFormat f=new java.text.SimpleDateFormat("yyyy-MM-dd",Locale.US);
            f.setTimeZone(AppTime.zone());
            Date parsed=f.parse(date);if(parsed==null)return;
            Calendar when=Calendar.getInstance(AppTime.zone());when.setTime(parsed);when.set(Calendar.HOUR_OF_DAY,9);when.set(Calendar.MINUTE,0);when.set(Calendar.SECOND,0);when.set(Calendar.MILLISECOND,0);
            if(when.getTimeInMillis()<=System.currentTimeMillis())return;
            Intent intent=new Intent(this,ReminderReceiver.class).setAction("future_letter_"+id)
                    .putExtra("message","Твоё письмо себе уже можно открыть ✉").putExtra("id",Math.abs(id.hashCode())+10000);
            PendingIntent pi=PendingIntent.getBroadcast(this,Math.abs(id.hashCode())+10000,intent,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
            AlarmManager am=(AlarmManager)getSystemService(ALARM_SERVICE);
            if(Build.VERSION.SDK_INT>=31&&!am.canScheduleExactAlarms())am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,when.getTimeInMillis(),pi);else if(Build.VERSION.SDK_INT>=23)am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,when.getTimeInMillis(),pi);else am.setExact(AlarmManager.RTC_WAKEUP,when.getTimeInMillis(),pi);
        } catch(Exception ignored) { }
    }

    public static void rescheduleFutureLetterReminders(Context context){
        SharedPreferences p=context.getSharedPreferences(PREFS,MODE_PRIVATE);Set<String> ids=p.getStringSet("future_letter_ids",new TreeSet<String>());AlarmManager am=(AlarmManager)context.getSystemService(ALARM_SERVICE);
        if(!p.getBoolean("future_letters_enabled",true)){for(String id:ids){int code=Math.abs(id.hashCode())+10000;Intent old=new Intent(context,ReminderReceiver.class).setAction("future_letter_"+id);PendingIntent pi=PendingIntent.getBroadcast(context,code,old,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);am.cancel(pi);pi.cancel();}return;}
        for(String id:ids){if(!p.getBoolean("future_remind_"+id,false))continue;String date=p.getString("future_date_"+id,"");try{SimpleDateFormat f=new SimpleDateFormat("yyyy-MM-dd",Locale.US);f.setTimeZone(AppTime.zone());Date parsed=f.parse(date);if(parsed==null)continue;Calendar when=Calendar.getInstance(AppTime.zone());when.setTime(parsed);when.set(Calendar.HOUR_OF_DAY,9);when.set(Calendar.MINUTE,0);when.set(Calendar.SECOND,0);when.set(Calendar.MILLISECOND,0);if(when.getTimeInMillis()<=System.currentTimeMillis())continue;int code=Math.abs(id.hashCode())+10000;Intent intent=new Intent(context,ReminderReceiver.class).setAction("future_letter_"+id).putExtra("message","Твоё письмо себе уже можно открыть ✉").putExtra("id",code);PendingIntent pi=PendingIntent.getBroadcast(context,code,intent,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);if(Build.VERSION.SDK_INT>=31&&!am.canScheduleExactAlarms())am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,when.getTimeInMillis(),pi);else if(Build.VERSION.SDK_INT>=23)am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,when.getTimeInMillis(),pi);else am.setExact(AlarmManager.RTC_WAKEUP,when.getTimeInMillis(),pi);}catch(Exception ignored){}}
    }

    private void showFutureLetters() {
        currentScreen="letters";base("✉ Письмо себе в будущее",g("Запечатай важные мысли для себя будущей","Запечатай важные мысли для себя будущего"));
        LinearLayout steps=new LinearLayout(this);steps.setOrientation(LinearLayout.HORIZONTAL);String[] stepLabels={"1. Напиши","2. Выбери дату","3. Отправь"};for(int i=0;i<3;i++){TextView st=text(stepLabels[i],10,i==0?PINK:MUTED,true);st.setGravity(Gravity.CENTER);st.setPadding(dp(5),dp(9),dp(5),dp(9));st.setBackground(shape(i==0?0xFFFFE8EF:0xFFF7F3F4,14,0));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,dp(38),1f);p.setMargins(dp(2),0,dp(2),0);steps.addView(st,p);}root.addView(steps,lp(-1, 48,0,0,0,18));
        TextView prompt=text("✒  Напиши письмо",17,DARK,true);root.addView(prompt,lp(-1,-2,0,0,0,5));
        EditText body=new EditText(this);body.setHint("Дорогая я, хочу сказать тебе...");body.setMinLines(5);body.setGravity(Gravity.TOP);body.setTextSize(16);body.setTextColor(DARK);body.setHintTextColor(MUTED);body.setPadding(dp(2),dp(12),dp(2),dp(12));body.setBackgroundColor(0x00000000);root.addView(body,lp(-1,145,0,0,0,18));
        TextView dateLabel=text("📅  Когда открыть письмо?",15,DARK,true);root.addView(dateLabel,lp(-1,-2,0,0,0,7));
        EditText date=new EditText(this);date.setHint("Например, 14 июня 2027");date.setSingleLine(true);date.setFocusable(false);date.setClickable(true);date.setTextSize(15);date.setTextColor(DARK);date.setPadding(dp(14),dp(8),dp(14),dp(8));date.setBackground(shape(0xFFFFFFFF,16,0xFFEADDE2));root.addView(date,lp(-1,50,0,0,0,5));
        TextView countdown=text("Выбери дату — я посчитаю, сколько осталось дней",12,MUTED,false);root.addView(countdown,lp(-1,26,0,0,0,8));
        final Calendar[] chosen={null};Runnable updateCountdown=()->{if(chosen[0]==null)return;Calendar now=Calendar.getInstance(AppTime.zone());Calendar target=(Calendar)chosen[0].clone();long daysLeft=Math.max(0,(target.getTimeInMillis()-now.getTimeInMillis())/86400000L);countdown.setText("До открытия: через "+daysLeft+" дней");date.setText(new SimpleDateFormat("d MMMM yyyy",new Locale("ru")).format(target.getTime()));};
        date.setOnClickListener(v->{Calendar now=Calendar.getInstance(AppTime.zone());Calendar initial=chosen[0]==null?(Calendar)now.clone():(Calendar)chosen[0].clone();android.app.DatePickerDialog picker=new android.app.DatePickerDialog(dialogContext(),(p,y,m,d)->{Calendar c=Calendar.getInstance(AppTime.zone());c.set(y,m,d,9,0,0);c.set(Calendar.MILLISECOND,0);chosen[0]=c;updateCountdown.run();},initial.get(Calendar.YEAR),initial.get(Calendar.MONTH),initial.get(Calendar.DAY_OF_MONTH));picker.getDatePicker().setMinDate(now.getTimeInMillis());picker.show();});
        LinearLayout quick=new LinearLayout(this);quick.setOrientation(LinearLayout.HORIZONTAL);String[] quickNames={"Через месяц","Через полгода","Через год","В конце уч. года"};int[] months={1,6,12,7};for(int i=0;i<quickNames.length;i++){final int index=i;TextView chip=text(quickNames[i],12,PINK,true);chip.setGravity(Gravity.CENTER);chip.setPadding(dp(7),dp(8),dp(7),dp(8));chip.setBackground(shape(0xFFFFF0F4,14,0));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,dp(48),1f);p.setMargins(dp(2),0,dp(2),0);p.height=dp(48);quick.addView(chip,p);chip.setOnClickListener(v->{Calendar c=Calendar.getInstance(AppTime.zone());if(index==3){int y=c.get(Calendar.YEAR);int m=c.get(Calendar.MONTH);c.set(y,m<=5?Calendar.JUNE:Calendar.JUNE,m<=5?30:30);if(m>5)c.add(Calendar.YEAR,1);}else c.add(Calendar.MONTH,months[index]);chosen[0]=c;updateCountdown.run();});}root.addView(quick,lp(-1,48,0,0,0,15));
        CheckBox hidden=new CheckBox(this);hidden.setText("🔒  Скрыть письмо до даты открытия");hidden.setTextColor(DARK);hidden.setButtonTintList(android.content.res.ColorStateList.valueOf(PINK));hidden.setChecked(true);root.addView(hidden,lp(-1, 48,0,0,0,2));
        CheckBox remind=new CheckBox(this);remind.setText("🔔  Напомнить, когда придёт время");remind.setTextColor(DARK);remind.setButtonTintList(android.content.res.ColorStateList.valueOf(PINK));root.addView(remind,lp(-1, 48,0,0,0,14));
        Button save=button("✉  Запечатать письмо",true);save.setTextSize(15);root.addView(save,lp(-1,54,0,0,0,18));
        save.setOnClickListener(v->{String msg=body.getText().toString().trim();if(msg.isEmpty()||chosen[0]==null){showAppMessage("Напиши письмо и выбери дату");return;}String id=String.valueOf(System.currentTimeMillis());String d=new SimpleDateFormat("yyyy-MM-dd",Locale.US).format(chosen[0].getTime());Set<String> ids=new TreeSet<>(prefs.getStringSet("future_letter_ids",new TreeSet<String>()));ids.add(id);prefs.edit().putString("future_letter_"+id,msg).putString("future_date_"+id,d).putBoolean("future_hidden_"+id,hidden.isChecked()).putBoolean("future_remind_"+id,remind.isChecked()).putStringSet("future_letter_ids",ids).apply();if(remind.isChecked())scheduleFutureLetterReminder(id,d);body.setText("");chosen[0]=null;date.setText("");countdown.setText("Выбери дату — я посчитаю, сколько осталось дней");showSavedBanner("Письмо запечатано","Оно будет ждать тебя в назначенный день ✉");showFutureLetters();});
        Set<String> ids=new TreeSet<>(prefs.getStringSet("future_letter_ids",new TreeSet<String>()));List<String> sorted=new ArrayList<>(ids);java.util.Collections.sort(sorted,java.util.Collections.reverseOrder());addText(root,"📬 ТВОИ ЗАПЕЧАТАННЫЕ ПИСЬМА",11,PINK,true);
        for(String id:sorted){String d=prefs.getString("future_date_"+id,"");String msg=prefs.getString("future_letter_"+id,"");boolean open=d.compareTo(todayKey())<=0;boolean concealed=prefs.getBoolean("future_hidden_"+id,true)&&!open;LinearLayout item=new LinearLayout(this);item.setOrientation(LinearLayout.VERTICAL);item.setPadding(dp(13),dp(12),dp(13),dp(12));item.setBackground(shape(0xFFFFF5F8,18,0));addText(item,(open?"✉️  Можно открыть":"🔒  Открывается "+d),13,PINK,true);if(!concealed)addText(item,msg,14,DARK,false);else addText(item,"Твоё письмо ждёт назначенного дня ♡",12,MUTED,false);root.addView(item,lp(-1,-2,0,0,0,8));}
        addText(root,"📬 У тебя уже есть "+ids.size()+" запечатанное письмо"+(ids.size()==1?"":"(а)")+".",12,MUTED,false);backHome();
    }

    
    
    private String createBackupJson() throws Exception {
        org.json.JSONObject json=new org.json.JSONObject();json.put("app","Study with Love");json.put("version",2);org.json.JSONObject data=new org.json.JSONObject(),photos=new org.json.JSONObject();
        Map<String,?> all=prefs.getAll();
        for(Map.Entry<String,?> entry:all.entrySet()){
            String key=entry.getKey();if(key.startsWith("timer_service_")||key.startsWith("topic_photo_"))continue;
            Object value=entry.getValue();if(value instanceof Set){org.json.JSONArray arr=new org.json.JSONArray();for(Object item:(Set<?>)value)arr.put(String.valueOf(item));data.put(key,arr);}else data.put(key,value);
        }
        Set<String> suffixes=new TreeSet<>();for(String key:all.keySet()){if(key.startsWith("topic_photo_file_"))suffixes.add(key.substring("topic_photo_file_".length()));else if(key.startsWith("topic_photo_"))suffixes.add(key.substring("topic_photo_".length()));}
        for(String suffix:suffixes){
            String path=(String)all.get("topic_photo_file_"+suffix),uri=(String)all.get("topic_photo_"+suffix);java.io.InputStream in=null;
            try{if(path!=null&&!path.isEmpty())in=new java.io.FileInputStream(path);else if(uri!=null&&!uri.isEmpty())in=getContentResolver().openInputStream(android.net.Uri.parse(uri));
                if(in==null)throw new Exception("Фото темы недоступно: "+suffix);java.io.ByteArrayOutputStream bytes=new java.io.ByteArrayOutputStream();byte[] buffer=new byte[8192];int n;while((n=in.read(buffer))!=-1)bytes.write(buffer,0,n);photos.put(suffix,android.util.Base64.encodeToString(bytes.toByteArray(),android.util.Base64.NO_WRAP));
            }finally{if(in!=null)try{in.close();}catch(Exception ignored){}}
        }
        json.put("data",data);json.put("topic_photos",photos);return json.toString(2);
    }
    private void restoreBackupJson(String raw) throws Exception {
        org.json.JSONObject json=new org.json.JSONObject(raw);if(!"Study with Love".equals(json.optString("app")))throw new Exception("Wrong backup");
        org.json.JSONObject data=json.getJSONObject("data"),photos=json.optJSONObject("topic_photos");SharedPreferences.Editor editor=prefs.edit().clear();
        java.util.Iterator<String> keys=data.keys();while(keys.hasNext()){
            String key=keys.next();Object value=data.get(key);
            if(value instanceof org.json.JSONArray){org.json.JSONArray arr=(org.json.JSONArray)value;Set<String> set=new TreeSet<>();for(int i=0;i<arr.length();i++)set.add(arr.getString(i));editor.putStringSet(key,set);}
            else if(value instanceof Boolean)editor.putBoolean(key,(Boolean)value);
            else if(value instanceof Number){Number n=(Number)value;if(key.startsWith("app_usage_remainder_")||key.startsWith("focus_remainder_ms_")||key.endsWith("_elapsed_ms")||key.endsWith("_time_ms"))editor.putLong(key,n.longValue());else if(value instanceof Integer)editor.putInt(key,n.intValue());else if(value instanceof Long)editor.putLong(key,n.longValue());else editor.putFloat(key,n.floatValue());}
            else if(value instanceof String)editor.putString(key,(String)value);
        }
        if(photos!=null){java.util.Iterator<String> photoKeys=photos.keys();while(photoKeys.hasNext()){String suffix=photoKeys.next();byte[] bytes=android.util.Base64.decode(photos.getString(suffix),android.util.Base64.DEFAULT);java.io.File file=new java.io.File(getFilesDir(),"topic_photo_"+Math.abs(suffix.hashCode())+".jpg");try(java.io.FileOutputStream out=new java.io.FileOutputStream(file)){out.write(bytes);out.flush();}editor.putString("topic_photo_file_"+suffix,file.getAbsolutePath()).remove("topic_photo_"+suffix);}}
        editor.commit();scheduleReminders(this);
    }
    private void showSearchDialog() {
        LinearLayout body=new LinearLayout(this);body.setOrientation(LinearLayout.VERTICAL);body.setPadding(dp(18),dp(10),dp(18),dp(6));
        LinearLayout field=new LinearLayout(this);field.setGravity(Gravity.CENTER_VERTICAL);field.setPadding(dp(12),0,dp(8),0);field.setBackground(shape(0xFFFFF5F7,17,0xFFF0DCE4));
        TextView icon=text("⌕",23,PINK,true);field.addView(icon,lp(28,48,0,0,7,0));
        EditText query=new EditText(this);query.setSingleLine(true);query.setTextSize(15);query.setTextColor(DARK);query.setHintTextColor(MUTED);query.setHint("Найти предмет или тему");query.setBackgroundColor(0x00000000);query.setPadding(0,0,0,0);field.addView(query,new LinearLayout.LayoutParams(0,dp(48),1f));
        TextView clear=text("×",22,MUTED,true);clear.setGravity(Gravity.CENTER);clear.setVisibility(View.GONE);field.addView(clear,lp(48,48,0,0,0,0));clear.setOnClickListener(v->query.setText(""));
        body.addView(field,lp(-1,50,0,0,0,8));addText(body,"Поиск по названию предмета или любой теме",11,MUTED,false);
        android.app.AlertDialog dialog=new android.app.AlertDialog.Builder(dialogContext()).setTitle("Поиск уроков").setView(body).setNegativeButton("Закрыть",null).setPositiveButton("Найти",(d,w)->{
            String q=query.getText().toString().trim().toLowerCase(Locale.ROOT);if(q.isEmpty())return;List<String> matches=new ArrayList<>();
            for(Map.Entry<String,List<String>> e:chapters.entrySet()){
                String ch=e.getKey();String display=ch.startsWith("CUSTOM:")?ch.split(":",3)[2]:ch.replaceFirst("^[^ ]+\\s*","");
                if(display.toLowerCase(Locale.ROOT).contains(q))matches.add(display+"\t"+ch);
                for(String topic:e.getValue())if(topic.toLowerCase(Locale.ROOT).contains(q))matches.add(display+"  •  "+topic+"\t"+ch+"\n"+topic);
            }
            if(matches.isEmpty()){new android.app.AlertDialog.Builder(MainActivity.this).setTitle("Ничего не найдено").setMessage("Попробуй изменить запрос ♡").setPositiveButton("Понятно",null).show();return;}
            String[] rawItems=matches.toArray(new String[0]);String[] items=rawItems.clone();
            for(int i=0;i<items.length;i++){String raw=items[i];int tab=raw.indexOf("\t");int nl=raw.indexOf("\n");items[i]=raw.substring(0,tab>=0?tab:(nl>=0?nl:raw.length()));}
            new android.app.AlertDialog.Builder(MainActivity.this).setTitle("Результаты поиска").setItems(items,(dlg,which)->{
                String[] parts=rawItems[which].split("\\t",2);if(parts.length<2)return;selectedChapter=parts[1];
                if(rawItems[which].contains("\n")){selectedTopic=rawItems[which].substring(rawItems[which].indexOf("\n")+1);showTopic(selectedTopic);}else showTopics(selectedChapter);
            }).show();
        }).create();
        query.addTextChangedListener(new android.text.TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int count,int after){}public void onTextChanged(CharSequence s,int st,int before,int count){clear.setVisibility(s.length()>0?View.VISIBLE:View.GONE);}public void afterTextChanged(android.text.Editable e){}});
        dialog.show();polishDialog(dialog);
    }
    private String mainExamDate(){
        String id=prefs.getString("exam_main_goal_id","");Set<String> ids=prefs.getStringSet("exam_goal_ids",new TreeSet<String>());if(!ids.contains(id)){id="";for(String candidate:ids){if(id.isEmpty()||candidate.compareTo(id)>0)id=candidate;}}
        return id.isEmpty()?"":prefs.getString("exam_goal_date_"+id,"");
    }
    private int ensureExamPlan(){
        String examDate=mainExamDate();long daysUntilExam=examDate.isEmpty()?-1:daysUntil(examDate);if(examDate.isEmpty()||daysUntilExam<0){SharedPreferences.Editor cleanup=prefs.edit();for(String key:prefs.getAll().keySet())if(key.startsWith("planner_tasks_")){Set<String> old=new TreeSet<>(prefs.getStringSet(key,new TreeSet<String>()));boolean changed=false;java.util.Iterator<String> taskIt=old.iterator();while(taskIt.hasNext())if(taskIt.next().startsWith("📘 Экзамен:")){taskIt.remove();changed=true;}if(changed)cleanup.putStringSet(key,old);}cleanup.apply();return 0;}int days=(int)Math.min(3650L,Math.max(1L,daysUntilExam+1));
        List<String> pending=new ArrayList<>();for(Map.Entry<String,List<String>> entry:chapters.entrySet())for(String topic:entry.getValue())if(isTopicInExamScope(entry.getKey(),topic)&&topicProgressForChapter(entry.getKey(),topic)<100)pending.add(topic);
        Map<String,Set<String>> planned=new LinkedHashMap<>();Calendar start=Calendar.getInstance(AppTime.zone());
        for(int i=0;i<pending.size();i++){int offset=Math.min(days-1,(int)(((long)i*days)/Math.max(1,pending.size())));Calendar day=(Calendar)start.clone();day.add(Calendar.DAY_OF_YEAR,offset);String date=new SimpleDateFormat("yyyy-MM-dd",Locale.US).format(day.getTime());Set<String> tasks=planned.get(date);if(tasks==null){tasks=new TreeSet<>();planned.put(date,tasks);}tasks.add("📘 Экзамен: "+pending.get(i)+" · 20 мин · Повторить правило и решить задачи");}
        SharedPreferences.Editor edit=prefs.edit();for(String key:prefs.getAll().keySet())if(key.startsWith("planner_tasks_")){Set<String> old=new TreeSet<>(prefs.getStringSet(key,new TreeSet<String>()));boolean changed=false;java.util.Iterator<String> it=old.iterator();while(it.hasNext())if(it.next().startsWith("📘 Экзамен:")){it.remove();changed=true;}if(changed)edit.putStringSet(key,old);}
        for(Map.Entry<String,Set<String>> e:planned.entrySet()){String key="planner_tasks_"+e.getKey();Set<String> merged=new TreeSet<>(prefs.getStringSet(key,new TreeSet<String>()));merged.addAll(e.getValue());edit.putStringSet(key,merged);}
        edit.putString("exam_plan_last_built",todayKey()).apply();return pending.size();
    }
    private void showPlanner() {
        currentScreen="planner";base("Умный планировщик","Небольшой план — уже хороший шаг");
        String[] selectedDate={todayKey()},duration={""},action={""};
        String[] durations={"15 мин","30 мин","1 час"},actions={"Повторить тему","Решить 5 задач","Сделать конспект"};
        LinearLayout switcher=new LinearLayout(this);switcher.setGravity(Gravity.CENTER);switcher.setBackgroundColor(android.graphics.Color.TRANSPARENT);
        TextView todayChip=text("Сегодня",13,PINK,true),tomorrowChip=text("Завтра",13,MUTED,true);todayChip.setGravity(Gravity.CENTER);tomorrowChip.setGravity(Gravity.CENTER);
        switcher.addView(todayChip,new LinearLayout.LayoutParams(0,dp(48),1f));switcher.addView(tomorrowChip,new LinearLayout.LayoutParams(0,dp(48),1f));root.addView(switcher,lp(-1, 48,0,0,0,10));
        LinearLayout overview=card();overview.setBackground(shape(themeSurfaceColor(0xFFFFF7FA),20,0));overview.setElevation(0f);overview.setPadding(dp(16),dp(14),dp(16),dp(14));
        addText(overview,"ТВОЙ ПЛАН НА ДЕНЬ",10,PINK,true);
        TextView overviewDate=text("Сегодня",18,DARK,true);overview.addView(overviewDate,lp(-1,28,0,3,0,2));
        TextView overviewStats=text("0 выполнено · 0 осталось",12,MUTED,false);overview.addView(overviewStats,lp(-1,22,0,0,0,0));
        android.widget.ProgressBar dayProgress=new android.widget.ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);dayProgress.setMax(100);dayProgress.setProgress(0);dayProgress.setProgressTintList(android.content.res.ColorStateList.valueOf(PINK));dayProgress.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFFEEDFE5));dayProgress.setIndeterminate(false);overview.addView(dayProgress,lp(-1,7,0,8,0,0));
        root.addView(overview,lp(-1,-2,0,0,0,12));
        addSpacedRepetitionSection();
        int examPlanTopics=ensureExamPlan();if(!mainExamDate().isEmpty()){boolean noExamTopics=prefs.getBoolean("exam_topic_filter_enabled",false)&&prefs.getStringSet("exam_topic_ids",new TreeSet<String>()).isEmpty();String planMessage=daysUntil(mainExamDate())<0?"Дата экзамена уже прошла.":noExamTopics?"Отметь темы для экзамена в разделе «Мой экзамен» — тогда появится план.":examPlanTopics==0?"Все выбранные темы уже завершены.":"План автоматически распределил "+examPlanTopics+" незавершённых тем до "+mainExamDate()+". При пропуске план пересчитывается при следующем открытии.";LinearLayout planCard=card();planCard.setBackgroundColor(android.graphics.Color.TRANSPARENT);planCard.setElevation(0);planCard.setPadding(0,dp(4),0,dp(4));addText(planCard,"🎯  ПЛАН ДО ЭКЗАМЕНА",11,PINK,true);addText(planCard,planMessage,13,DARK,false);root.addView(planCard,lp(-1,-2,0,0,0,10));}
        LinearLayout form=card();form.setBackground(shape(themeSurfaceColor(0xFFFFFFFF),18,0));form.setElevation(0f);form.setPadding(dp(14),dp(12),dp(14),dp(12));addText(form,"НОВАЯ ЗАДАЧА",12,PINK,true);TextView counter=text("0 задач на день",11,MUTED,true);form.addView(counter,lp(-1,22,0,2,0,0));
        EditText task=new EditText(this);task.setSingleLine(true);task.setHint("Например: Дроби");task.setTextColor(DARK);task.setHintTextColor(MUTED);task.setTextSize(16);task.setInputType(android.text.InputType.TYPE_CLASS_TEXT|android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);task.setImeOptions(android.view.inputmethod.EditorInfo.IME_ACTION_DONE);task.setPadding(dp(15),dp(11),dp(15),dp(11));task.setIncludeFontPadding(false);task.setMinHeight(dp(52));task.setBackground(shape(0xFFFFF8FA,16,0xFFEAD5DE));form.addView(task,lp(-1,52,0,7,0,8));
        addText(form,"СКОЛЬКО ВРЕМЕНИ?",10,MUTED,true);
        LinearLayout durationRow=new LinearLayout(this);durationRow.setGravity(Gravity.CENTER_VERTICAL);form.addView(durationRow,lp(-1,48,0,3,0,7));
        TextView[] durationViews=new TextView[durations.length];
        Runnable refreshDuration=()->{for(int i=0;i<durations.length;i++){boolean on=duration[0].equals(durations[i]);durationViews[i].setTextColor(on?0xFFFFFFFF:DARK);durationViews[i].setBackground(shape(on?PINK:PALE,12,on?PINK:0));durationViews[i].setElevation(0);}};
        for(int i=0;i<durations.length;i++){final String value=durations[i];TextView chip=text(value,12,DARK,true);chip.setGravity(Gravity.CENTER);chip.setBackground(shape(PALE,12,0));durationViews[i]=chip;LinearLayout.LayoutParams durationLp=new LinearLayout.LayoutParams(0,dp(48),1f);durationLp.setMargins(0,0,dp(6),0);durationRow.addView(chip,durationLp);chip.setOnClickListener(v->{duration[0]=value;refreshDuration.run();});}
        addText(form,"ЧТО ДЕЛАЕМ?",10,MUTED,true);
        LinearLayout actionRow=new LinearLayout(this);actionRow.setGravity(Gravity.CENTER_VERTICAL);form.addView(actionRow,lp(-1,48,0,3,0,7));
        TextView[] actionViews=new TextView[actions.length];
        Runnable refreshAction=()->{for(int i=0;i<actions.length;i++){boolean on=action[0].equals(actions[i]);actionViews[i].setTextColor(on?0xFFFFFFFF:DARK);actionViews[i].setBackground(shape(on?PINK:PALE,12,on?PINK:0));actionViews[i].setElevation(0);}};
        for(int i=0;i<actions.length;i++){final String value=actions[i];TextView chip=text(value,11,DARK,true);chip.setGravity(Gravity.CENTER);chip.setPadding(dp(3),0,dp(3),0);chip.setBackground(shape(PALE,12,0));actionViews[i]=chip;actionRow.addView(chip,new LinearLayout.LayoutParams(0,dp(48),1f));chip.setOnClickListener(v->{action[0]=value;refreshAction.run();});}
        Button add=button("＋  Добавить в план",true);add.setEnabled(false);add.setAlpha(.45f);form.addView(add,lp(-1,48,0,4,0,0));root.addView(form,lp(-1,-2,0,0,0,10));
        task.addTextChangedListener(new android.text.TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int count,int after){}public void onTextChanged(CharSequence s,int st,int before,int count){boolean valid=s.toString().trim().length()>0;add.setEnabled(valid);add.setAlpha(valid?1f:.45f);}public void afterTextChanged(android.text.Editable e){}});
        TextView overload=text("",11,PINK,true);root.addView(overload,lp(-1,-2,0,0,0,5));LinearLayout list=new LinearLayout(this);list.setOrientation(LinearLayout.VERTICAL);root.addView(list,lp(-1,-2,0,0,0,8));
        Button move=button("↗  Перенести незавершённое на завтра",false);root.addView(move,lp(-1, 48,0,4,0,8));Runnable[] render=new Runnable[1];
        Runnable updateDate=()->{boolean isToday=selectedDate[0].equals(todayKey());overviewDate.setText(isToday?"Сегодня":"Завтра");todayChip.setTextColor(isToday?PINK:MUTED);tomorrowChip.setTextColor(isToday?MUTED:PINK);todayChip.setBackground(shape(isToday?0xFFFFFFFF:PALE,13,isToday?PINK:0));tomorrowChip.setBackground(shape(isToday?PALE:0xFFFFFFFF,13,isToday?0:PINK));};
        todayChip.setOnClickListener(v->{selectedDate[0]=todayKey();updateDate.run();render[0].run();});
        tomorrowChip.setOnClickListener(v->{Calendar cal=Calendar.getInstance(AppTime.zone());cal.add(Calendar.DAY_OF_YEAR,1);selectedDate[0]=new SimpleDateFormat("yyyy-MM-dd",Locale.US).format(cal.getTime());updateDate.run();render[0].run();});
        render[0]=()->{list.removeAllViews();String key="planner_tasks_"+selectedDate[0];Set<String> tasks=new TreeSet<>(prefs.getStringSet(key,new TreeSet<String>()));int completed=prefs.getInt("planner_completed_"+selectedDate[0],0);int total=tasks.size()+completed;int percent=total==0?0:Math.min(100,Math.round(completed*100f/total));counter.setText(tasks.size()+" задач на день");overviewStats.setText(completed+" выполнено · "+tasks.size()+" осталось");dayProgress.setProgress(percent);overload.setText(tasks.size()>=3?"Уже "+tasks.size()+" задач — можно оставить часть на потом ♡":"");
            move.setVisibility(tasks.isEmpty()||!selectedDate[0].equals(todayKey())?View.GONE:View.VISIBLE);
            if(tasks.isEmpty()){LinearLayout empty=card();empty.setBackground(shape(0xFFFFFAFC,15,0xFFF1E5EA));empty.setElevation(0);empty.setPadding(dp(14),dp(14),dp(14),dp(14));addText(empty,"♡  Пока план свободен",14,DARK,true);addText(empty,"Добавь небольшую задачу — и начни в своём темпе",12,MUTED,false);list.addView(empty,lp(-1,-2,0,0,0,8));}
            for(String item:tasks){LinearLayout row=card();row.setBackground(shape(0xFFFFFFFF,15,0xFFEFE5E9));row.setElevation(0);row.setPadding(dp(8),dp(3),dp(6),dp(3));row.setOrientation(LinearLayout.HORIZONTAL);row.setGravity(Gravity.CENTER_VERTICAL);CheckBox done=new CheckBox(this);done.setButtonTintList(android.content.res.ColorStateList.valueOf(PINK));done.setText(item);done.setTextColor(DARK);row.addView(done,new LinearLayout.LayoutParams(0,dp(48),1f));Button del=button("×",false);del.setMinWidth(dp(38));row.addView(del);
                done.setOnCheckedChangeListener((b,on)->{if(on){Set<String> latest=new TreeSet<>(prefs.getStringSet(key,new TreeSet<String>()));latest.remove(item);prefs.edit().putStringSet(key,latest).putInt("planner_completed_"+selectedDate[0],prefs.getInt("planner_completed_"+selectedDate[0],0)+1).apply();row.animate().alpha(0).setDuration(180).withEndAction(render[0]::run).start();}});
                del.setOnClickListener(v->{Set<String> latest=new TreeSet<>(prefs.getStringSet(key,new TreeSet<String>()));latest.remove(item);prefs.edit().putStringSet(key,latest).apply();render[0].run();});
                final float[] down={0};row.setOnTouchListener((v,event)->{if(event.getAction()==android.view.MotionEvent.ACTION_DOWN){down[0]=event.getX();return true;}if(event.getAction()==android.view.MotionEvent.ACTION_UP){float dx=event.getX()-down[0];if(Math.abs(dx)>dp(55)){Set<String> latest=new TreeSet<>(prefs.getStringSet(key,new TreeSet<String>()));latest.remove(item);if(dx>0)prefs.edit().putInt("planner_completed_"+selectedDate[0],prefs.getInt("planner_completed_"+selectedDate[0],0)+1).apply();prefs.edit().putStringSet(key,latest).apply();row.animate().alpha(0).setDuration(160).withEndAction(render[0]::run).start();return true;}return false;}return true;});
                list.addView(row,lp(-1,-2,0,0,0,7));}
        };
        move.setOnClickListener(v->{if(selectedDate[0].equals(todayKey())){Set<String> pending=new TreeSet<>(prefs.getStringSet("planner_tasks_"+selectedDate[0],new TreeSet<String>()));if(pending.isEmpty())return;Calendar cal=Calendar.getInstance(AppTime.zone());cal.add(Calendar.DAY_OF_YEAR,1);String tomorrow=new SimpleDateFormat("yyyy-MM-dd",Locale.US).format(cal.getTime());Set<String> next=new TreeSet<>(prefs.getStringSet("planner_tasks_"+tomorrow,new TreeSet<String>()));next.addAll(pending);prefs.edit().putStringSet("planner_tasks_"+tomorrow,next).putStringSet("planner_tasks_"+selectedDate[0],new TreeSet<String>()).apply();showSavedBanner("План обновлён","Незавершённые задачи перенесены на завтра ♡");render[0].run();}});
        add.setOnClickListener(v->{String value=task.getText().toString().trim();if(value.isEmpty())return;StringBuilder entry=new StringBuilder(value);if(!action[0].isEmpty())entry.append(" · ").append(action[0]);if(!duration[0].isEmpty())entry.append(" · ").append(duration[0]);Set<String> tasks=new TreeSet<>(prefs.getStringSet("planner_tasks_"+selectedDate[0],new TreeSet<String>()));tasks.add(entry.toString());prefs.edit().putStringSet("planner_tasks_"+selectedDate[0],tasks).apply();task.setText("");duration[0]="";action[0]="";refreshDuration.run();refreshAction.run();render[0].run();});
        updateDate.run();render[0].run();
    }
    private int weeklyMinutesLast7Days(){int total=0;Calendar c=Calendar.getInstance(AppTime.zone());for(int i=0;i<7;i++){String key=new SimpleDateFormat("yyyy-MM-dd",Locale.US).format(c.getTime());total+=studyMinutesForDate(key);c.add(Calendar.DAY_OF_YEAR,-1);}return total;}
    private class WeeklyGoalRing extends View{private final android.graphics.Paint paint=new android.graphics.Paint(3);private final int done,goal;WeeklyGoalRing(Context c,int d,int g){super(c);done=d;goal=Math.max(1,g);}@Override protected void onDraw(android.graphics.Canvas canvas){super.onDraw(canvas);float cx=getWidth()/2f,cy=getHeight()/2f,r=Math.min(getWidth(),getHeight())*.38f;paint.setStyle(android.graphics.Paint.Style.STROKE);paint.setStrokeWidth(dp(8));paint.setStrokeCap(android.graphics.Paint.Cap.ROUND);paint.setColor(isDarkAppearance()?0xFF49404B:PALE);canvas.drawCircle(cx,cy,r,paint);paint.setColor(PINK);canvas.drawArc(new android.graphics.RectF(cx-r,cy-r,cx+r,cy+r),-90,360f*Math.min(1f,(float)done/goal),false,paint);paint.setStyle(android.graphics.Paint.Style.FILL);paint.setColor(DARK);paint.setTextAlign(android.graphics.Paint.Align.CENTER);paint.setTextSize(dp(15));canvas.drawText(Math.min(100,done*100/goal)+"%",cx,cy+dp(5),paint);}}
    private void exportWeeklySummaryImage(){int minutes=weeklyMinutesLast7Days(),goal=prefs.getInt("weekly_goal_minutes",300);android.graphics.Bitmap bmp=android.graphics.Bitmap.createBitmap(1080,1350,android.graphics.Bitmap.Config.ARGB_8888);android.graphics.Canvas c=new android.graphics.Canvas(bmp);c.drawColor(BG);android.graphics.Paint p=new android.graphics.Paint(3);p.setColor(PINK);p.setTextSize(54);p.setTypeface(android.graphics.Typeface.create(selectedFontFamily(),android.graphics.Typeface.BOLD));c.drawText("Моя учебная неделя",72,150,p);p.setColor(DARK);p.setTextSize(42);c.drawText("Моя неделя учёбы",72,245,p);p.setTextSize(32);c.drawText("Фокус-время: "+minutes+" минут",72,360,p);c.drawText("Цель: "+goal+" минут",72,420,p);c.drawText("Выполнено: "+Math.min(100,minutes*100/Math.max(1,goal))+"%",72,480,p);p.setColor(PALE);c.drawRoundRect(72,540,1008,580,20,20,p);p.setColor(PINK);c.drawRoundRect(72,540,72+936*Math.min(1f,(float)minutes/Math.max(1,goal)),580,20,20,p);int y=700;Calendar day=Calendar.getInstance(AppTime.zone());for(int i=0;i<7;i++){String date=new SimpleDateFormat("yyyy-MM-dd",Locale.US).format(day.getTime());int m=studyMinutesForDate(date);p.setColor(DARK);p.setTextSize(28);c.drawText(new SimpleDateFormat("EEE, d MMM",new Locale("ru")).format(day.getTime())+"  ·  "+m+" мин",90,y,p);y+=68;day.add(Calendar.DAY_OF_YEAR,-1);}p.setColor(PINK);p.setTextSize(25);c.drawText("Маленькие шаги складываются в большой результат ♡",72,1240,p);pendingWeeklyBitmap=bmp;Intent intent=new Intent(Intent.ACTION_CREATE_DOCUMENT);intent.addCategory(Intent.CATEGORY_OPENABLE);intent.setType("image/png");intent.putExtra(Intent.EXTRA_TITLE,"study_with_love_week.png");startActivityForResult(intent,WEEKLY_IMAGE_EXPORT);}
    private void exportProgressPdf(){Intent intent=new Intent(Intent.ACTION_CREATE_DOCUMENT);intent.addCategory(Intent.CATEGORY_OPENABLE);intent.setType("application/pdf");intent.putExtra(Intent.EXTRA_TITLE,"study_with_love_report.pdf");startActivityForResult(intent,PDF_REPORT_EXPORT);}
    private void exportStatsCsv(){Intent intent=new Intent(Intent.ACTION_CREATE_DOCUMENT);intent.addCategory(Intent.CATEGORY_OPENABLE);intent.setType("text/csv");intent.putExtra(Intent.EXTRA_TITLE,"study_with_love_statistics.csv");startActivityForResult(intent,STATS_CSV_EXPORT);}
    private String csvField(String value){String safe=value==null?"":value;return "\""+safe.replace("\"","\"\"")+"\"";}
    private String createStatsCsv(){
        StringBuilder csv=new StringBuilder("\uFEFFТип;Дата;Тема;Минуты фокуса;Верных ответов;Всего вопросов;Точность (%);Попыток\r\n");
        java.util.TreeSet<String> dates=new java.util.TreeSet<>();
        Set<String> studyDays=prefs.getStringSet("study_days",new TreeSet<String>());
        if(studyDays!=null)dates.addAll(studyDays);
        for(String key:prefs.getAll().keySet())if(key.startsWith("focus_minutes_"))dates.add(key.substring("focus_minutes_".length()));
        for(String date:dates){
            int minutes=Math.max(0,studyMinutesForDate(date));
            csv.append("Учебный день;").append(csvField(date)).append(";;").append(minutes).append(";;;;\r\n");
        }
        List<String> keys=new ArrayList<>();
        for(String key:prefs.getAll().keySet())if(key.startsWith("test_result_"))keys.add(key);
        java.util.Collections.sort(keys);
        java.util.TreeMap<String,int[]> topicSummary=new java.util.TreeMap<>();
        int allCorrect=0,allQuestions=0,allAttempts=0;
        for(String key:keys){
            try{
                org.json.JSONObject attempt=new org.json.JSONObject(prefs.getString(key,"{}"));
                int total=Math.max(0,attempt.optInt("total",0));
                if(total<=0)continue;
                int score=Math.max(0,Math.min(total,attempt.optInt("score",0)));
                String date=attempt.optString("date","");
                if(date.isEmpty()){
                    try{long timestamp=Long.parseLong(key.substring("test_result_".length()));SimpleDateFormat format=new SimpleDateFormat("yyyy-MM-dd HH:mm",Locale.US);format.setTimeZone(AppTime.zone());date=format.format(new Date(timestamp));}
                    catch(Exception ignored){date=key.substring("test_result_".length());}
                }
                String topic=attempt.optString("topic","Тест").trim();if(topic.isEmpty())topic="Тест";
                csv.append("Мини-тест;").append(csvField(date)).append(';').append(csvField(topic)).append(";;").append(score).append(';').append(total).append(';').append(Math.round(score*100f/total)).append(";1\r\n");
                int[] aggregate=topicSummary.get(topic);if(aggregate==null){aggregate=new int[3];topicSummary.put(topic,aggregate);}
                aggregate[0]+=score;aggregate[1]+=total;aggregate[2]++;
                allCorrect+=score;allQuestions+=total;allAttempts++;
            }catch(Exception ignored){}
        }
        if(allAttempts>0){
            csv.append("Итого по тестам;;;").append(';').append(allCorrect).append(';').append(allQuestions).append(';').append(Math.round(allCorrect*100f/allQuestions)).append(';').append(allAttempts).append("\r\n");
            for(Map.Entry<String,int[]> entry:topicSummary.entrySet()){
                int[] values=entry.getValue();
                csv.append("Сводка по теме;;").append(csvField(entry.getKey())).append(";;").append(values[0]).append(';').append(values[1]).append(';').append(Math.round(values[0]*100f/values[1])).append(';').append(values[2]).append("\r\n");
            }
        }
        return csv.toString();
    }
    private String createDiaryExportText(){List<String> ids=new ArrayList<>(prefs.getStringSet("diary_ids",new TreeSet<String>()));java.util.Collections.sort(ids);StringBuilder out=new StringBuilder("ДНЕВНИК STUDY WITH LOVE\\n\\n");for(String id:ids){String entry=prefs.getString("diary_"+id,"");if(!entry.isEmpty())out.append(entry).append("\\n\\n————————————\\n\\n");}return out.toString();}
    private void writeDiaryPdf(android.net.Uri uri)throws Exception{android.graphics.pdf.PdfDocument pdf=new android.graphics.pdf.PdfDocument();android.graphics.Paint paint=new android.graphics.Paint(3);paint.setTextSize(11);paint.setColor(Color.BLACK);String[] lines=createDiaryExportText().split("\\n");int pageNo=1,y=50;android.graphics.pdf.PdfDocument.Page page=pdf.startPage(new android.graphics.pdf.PdfDocument.PageInfo.Builder(595,842,pageNo).create());android.graphics.Canvas canvas=page.getCanvas();for(String line:lines){if(y>800){pdf.finishPage(page);page=pdf.startPage(new android.graphics.pdf.PdfDocument.PageInfo.Builder(595,842,++pageNo).create());canvas=page.getCanvas();y=50;}String textLine=line;while(paint.measureText(textLine)>530&&textLine.length()>4){int cut=Math.max(4,(int)(textLine.length()*530/paint.measureText(textLine)));canvas.drawText(textLine.substring(0,cut),32,y,paint);textLine=textLine.substring(cut);y+=17;if(y>800){pdf.finishPage(page);page=pdf.startPage(new android.graphics.pdf.PdfDocument.PageInfo.Builder(595,842,++pageNo).create());canvas=page.getCanvas();y=50;}}canvas.drawText(textLine,32,y,paint);y+=17;}pdf.finishPage(page);java.io.OutputStream out=getContentResolver().openOutputStream(uri);if(out==null)throw new Exception("No output stream");pdf.writeTo(out);out.close();pdf.close();}

    private void writeProgressPdf(android.net.Uri uri)throws Exception{
        android.graphics.pdf.PdfDocument doc=new android.graphics.pdf.PdfDocument();
        android.graphics.Paint titlePaint=new android.graphics.Paint(3);
        titlePaint.setColor(0xFF3A3036);
        titlePaint.setTextSize(22);
        titlePaint.setTypeface(android.graphics.Typeface.create("sans-serif-medium",android.graphics.Typeface.BOLD));
        android.graphics.Paint bodyPaint=new android.graphics.Paint(3);
        bodyPaint.setColor(0xFF514A55);
        bodyPaint.setTextSize(11);
        List<String> lines=new ArrayList<>();
        Set<String> studyDays=new TreeSet<>(prefs.getStringSet("study_days",new TreeSet<String>()));
        Calendar today=Calendar.getInstance(AppTime.zone());
        SimpleDateFormat keyFormat=new SimpleDateFormat("yyyy-MM-dd",Locale.US);
        keyFormat.setTimeZone(AppTime.zone());
        String todayDate=keyFormat.format(today.getTime());
        int weeklyMinutes=weeklyMinutesLast7Days();
        int weeklyGoal=Math.max(1,prefs.getInt("weekly_goal_minutes",300));
        int previousWeekMinutes=0;
        Calendar previousWeek= (Calendar) today.clone();
        previousWeek.add(Calendar.DAY_OF_YEAR,-13);
        for(int i=0;i<7;i++){
            previousWeekMinutes+=studyMinutesForDate(keyFormat.format(previousWeek.getTime()));
            previousWeek.add(Calendar.DAY_OF_YEAR,1);
        }
        int difference=weeklyMinutes-previousWeekMinutes;
        lines.add("Дата отчёта: "+todayDate);
        lines.add("Учебных дней за всё время: "+studyDays.size());
        lines.add("Всего времени фокуса: "+totalStudyMinutes()+" мин");
        lines.add("Среднее за учебный день: "+(studyDays.isEmpty()?0:totalStudyMinutes()/studyDays.size())+" мин");
        lines.add("");
        lines.add("РЕГУЛЯРНОСТЬ И СЕРИИ");
        int activeLast30=0;
        Calendar periodDay=(Calendar)today.clone();
        periodDay.add(Calendar.DAY_OF_YEAR,-29);
        for(int i=0;i<30;i++){
            if(studyDays.contains(keyFormat.format(periodDay.getTime())))activeLast30++;
            periodDay.add(Calendar.DAY_OF_YEAR,1);
        }
        lines.add("Активных дней за последние 30 дней: "+activeLast30+" из 30 ("+(activeLast30*100/30)+"%)");
        List<String> sortedDays=new ArrayList<>();
        for(String day:studyDays)if(day!=null&&day.matches("\\d{4}-\\d{2}-\\d{2}"))sortedDays.add(day);
        java.util.Collections.sort(sortedDays);
        int longestStreak=0,runStreak=0;
        Calendar previous=null;
        for(String day:sortedDays){
            try{
                Date parsed=keyFormat.parse(day);
                Calendar current=Calendar.getInstance(AppTime.zone());
                current.setTime(parsed);
                if(previous!=null){
                    Calendar expected=(Calendar)previous.clone();
                    expected.add(Calendar.DAY_OF_YEAR,1);
                    if(keyFormat.format(expected.getTime()).equals(day))runStreak++;
                    else runStreak=1;
                }else runStreak=1;
                longestStreak=Math.max(longestStreak,runStreak);
                previous=current;
            }catch(Exception ignored){}
        }
        Calendar streakCursor=(Calendar)today.clone();
        if(!studyDays.contains(todayDate))streakCursor.add(Calendar.DAY_OF_YEAR,-1);
        int currentStreak=0;
        while(studyDays.contains(keyFormat.format(streakCursor.getTime()))&&currentStreak<10000){
            currentStreak++;
            streakCursor.add(Calendar.DAY_OF_YEAR,-1);
        }
        lines.add("Текущая серия: "+currentStreak+" дн.");
        lines.add("Самая длинная серия: "+longestStreak+" дн.");
        lines.add("");
        int current30Minutes=0,previous30Minutes=0,current30Active=0,previous30Active=0;
        Calendar current30Day=(Calendar)today.clone();
        current30Day.add(Calendar.DAY_OF_YEAR,-29);
        Calendar previous30Day=(Calendar)today.clone();
        previous30Day.add(Calendar.DAY_OF_YEAR,-59);
        for(int i=0;i<30;i++){
            String currentKey=keyFormat.format(current30Day.getTime());
            String previousKey=keyFormat.format(previous30Day.getTime());
            current30Minutes+=Math.max(0,studyMinutesForDate(currentKey));
            previous30Minutes+=Math.max(0,studyMinutesForDate(previousKey));
            if(studyDays.contains(currentKey))current30Active++;
            if(studyDays.contains(previousKey))previous30Active++;
            current30Day.add(Calendar.DAY_OF_YEAR,1);
            previous30Day.add(Calendar.DAY_OF_YEAR,1);
        }
        int monthlyDifference=current30Minutes-previous30Minutes;
        int monthlyActiveDifference=current30Active-previous30Active;
        lines.add("");
        lines.add("СРАВНЕНИЕ ЗА 30 ДНЕЙ");
        lines.add("Последние 30 дней: "+current30Minutes+" мин · "+current30Active+" активных дней");
        lines.add("Предыдущие 30 дней: "+previous30Minutes+" мин · "+previous30Active+" активных дней");
        lines.add("Изменение времени: "+(monthlyDifference>0?"+":"")+monthlyDifference+" мин"+(previous30Minutes>0?" ("+(monthlyDifference>0?"+":"")+(monthlyDifference*100/previous30Minutes)+"%)":""));
        lines.add("Изменение активных дней: "+(monthlyActiveDifference>0?"+":"")+monthlyActiveDifference+" дн.");
        lines.add("СРАВНЕНИЕ УЧЕБНОГО ВРЕМЕНИ");
        lines.add("Последние 7 дней: "+weeklyMinutes+" мин · цель "+weeklyGoal+" мин ("+Math.min(100,weeklyMinutes*100/weeklyGoal)+"%)");
        lines.add("Предыдущие 7 дней: "+previousWeekMinutes+" мин");
        lines.add("Изменение: "+(difference>0?"+":"")+difference+" мин"+(previousWeekMinutes>0?" ("+(difference>0?"+":"")+(difference*100/previousWeekMinutes)+"%)":""));
        lines.add("");
        lines.add("АКТИВНОСТЬ ЗА ПОСЛЕДНИЕ 7 ДНЕЙ");
        Calendar reportDay=(Calendar)today.clone();
        SimpleDateFormat reportLabel=new SimpleDateFormat("EEE, d MMM",new Locale("ru"));
        reportLabel.setTimeZone(AppTime.zone());
        for(int i=6;i>=0;i--){
            Calendar day=(Calendar)reportDay.clone();
            day.add(Calendar.DAY_OF_YEAR,-i);
            String key=keyFormat.format(day.getTime());
            lines.add(reportLabel.format(day.getTime())+" — "+Math.max(0,studyMinutesForDate(key))+" мин");
        }
        lines.add("");
        lines.add("ЗАВЕРШЁННЫЕ ТЕМЫ");
        int completedTopics=0;
        for(Map.Entry<String,List<String>> entry:chapters.entrySet()){
            for(String topic:entry.getValue()){
                if(topicProgressForChapter(entry.getKey(),topic)==100){
                    lines.add("• "+topic);
                    completedTopics++;
                }
            }
        }
        if(completedTopics==0)lines.add("Пока нет завершённых тем.");
        lines.add("");
        lines.add("РЕЗУЛЬТАТЫ МИНИ-ТЕСТОВ");
        List<String> results=new ArrayList<>();
        for(String key:prefs.getAll().keySet())if(key.startsWith("test_result_"))results.add(key);
        java.util.Collections.sort(results,java.util.Collections.reverseOrder());
        int testCount=0,correct=0,questions=0,bestPercent=-1,bestScore=0,bestTotal=0;
        String bestTopic="—";
        Map<String,int[]> topicTotals=new HashMap<>();
        for(String key:results){
            try{
                org.json.JSONObject o=new org.json.JSONObject(prefs.getString(key,"{}"));
                int total=Math.max(0,o.optInt("total",0));
                if(total<=0)continue;
                int score=Math.max(0,Math.min(total,o.optInt("score",0)));
                String topic=o.optString("topic","Тест").trim();
                if(topic.isEmpty())topic="Тест";
                testCount++;correct+=score;questions+=total;
                int percent=Math.round(score*100f/total);
                if(percent>bestPercent){bestPercent=percent;bestScore=score;bestTotal=total;bestTopic=topic;}
                int[] aggregate=topicTotals.get(topic);
                if(aggregate==null){aggregate=new int[]{0,0,0};topicTotals.put(topic,aggregate);}
                aggregate[0]+=score;aggregate[1]+=total;aggregate[2]++;
            }catch(Exception ignored){}
        }
        lines.add("Корректных попыток: "+testCount+" · Верных ответов: "+correct+" из "+questions);
        lines.add("Общая точность: "+(questions==0?0:Math.round(correct*100f/questions))+"%");
        if(bestPercent>=0)lines.add("Лучший результат: "+bestTopic+" — "+bestScore+"/"+bestTotal+" ("+bestPercent+"%)");
        else lines.add("Сохранённых результатов пока нет.");
        lines.add("");
        lines.add("ТОЧНОСТЬ ПО ТЕМАМ");
        List<Map.Entry<String,int[]>> topicRows=new ArrayList<>(topicTotals.entrySet());
        java.util.Collections.sort(topicRows,(a,b)->Float.compare(b.getValue()[0]*100f/b.getValue()[1],a.getValue()[0]*100f/a.getValue()[1]));
        if(topicRows.isEmpty())lines.add("Пока недостаточно данных по темам.");
        for(Map.Entry<String,int[]> entry:topicRows){
            int[] value=entry.getValue();
            lines.add(entry.getKey()+" — "+Math.round(value[0]*100f/value[1])+"% · "+value[2]+" попыток ("+value[0]+"/"+value[1]+")");
        }
        lines.add("");
        lines.add("ПОСЛЕДНИЕ ПОПЫТКИ");
        int limit=Math.min(15,results.size());
        int printed=0;
        for(int i=0;i<results.size()&&printed<limit;i++){
            try{
                org.json.JSONObject o=new org.json.JSONObject(prefs.getString(results.get(i),"{}"));
                if(o.optInt("total",0)<=0)continue;
                lines.add(o.optString("date","")+" · "+o.optString("topic","Тест")+" — "+o.optInt("score",0)+"/"+o.optInt("total",0)+", ошибок: "+o.optInt("wrong",0));
                printed++;
            }catch(Exception ignored){}
        }
        if(printed==0)lines.add("Попыток пока нет.");

        int pageNo=1;
        android.graphics.pdf.PdfDocument.Page page=doc.startPage(new android.graphics.pdf.PdfDocument.PageInfo.Builder(595,842,pageNo).create());
        android.graphics.Canvas canvas=page.getCanvas();
        canvas.drawText("Мой учебный отчёт",40,55,titlePaint);
        int y=88;
        try{
            for(String originalLine:lines){
                if(originalLine.isEmpty()){y+=9;continue;}
                String remaining=originalLine;
                while(!remaining.isEmpty()){
                    int cut=remaining.length();
                    while(cut>1&&bodyPaint.measureText(remaining.substring(0,cut))>515)cut--;
                    if(cut<remaining.length()){
                        int space=remaining.lastIndexOf(' ',cut);
                        if(space>0)cut=space;
                    }
                    if(y>790){
                        doc.finishPage(page);
                        pageNo++;
                        page=doc.startPage(new android.graphics.pdf.PdfDocument.PageInfo.Builder(595,842,pageNo).create());
                        canvas=page.getCanvas();
                        y=50;
                    }
                    String part=remaining.substring(0,cut).trim();
                    if(!part.isEmpty()){canvas.drawText(part,40,y,bodyPaint);y+=18;}
                    remaining=remaining.substring(cut).trim();
                }
            }
            doc.finishPage(page);
            java.io.OutputStream out=getContentResolver().openOutputStream(uri,"wt");
            if(out==null)throw new Exception("Не удалось открыть файл для записи");
            try{doc.writeTo(out);}finally{out.close();}
        }finally{doc.close();}
    }
    private void showDetailedStats() {
        currentScreen="stats";saveForegroundUsage();base("Подробная статистика","Посмотри, как растёт твой учебный путь");int completed=0,total=0;
        for(Map.Entry<String,List<String>> entry:chapters.entrySet())for(String topic:entry.getValue()){if(!isTopicInExamScope(entry.getKey(),topic))continue;total++;if(topicProgressForChapter(entry.getKey(),topic)==100)completed++;}LinearLayout summary=card();addText(summary,"📚  ИЗУЧЕНИЕ",12,PINK,true);addText(summary,completed+" из "+total+" тем завершено",22,DARK,true);
        addProgressLine(summary,"Общий прогресс",total==0?0:completed*100/total);Set<String> days=prefs.getStringSet("study_days",new TreeSet<String>());TextView studyDays=text("Учебных дней: 0",14,MUTED,false);summary.addView(studyDays);animateNumber(studyDays,days.size()," учебных дней");
        TextView totalTime=text("Всего времени: 0 мин",14,MUTED,false);summary.addView(totalTime);animateNumber(totalTime,totalStudyMinutes()," мин всего");addText(summary,"Завершённых занятий: "+(prefs.getBoolean("exam_topic_filter_enabled",false)?completed:prefs.getInt("done_count",0)),14,MUTED,false);root.addView(summary,lp(-1,-2,0,0,0,12));
        statsCalendarHost=new LinearLayout(this);statsCalendarHost.setOrientation(LinearLayout.VERTICAL);root.addView(statsCalendarHost,lp(-1,-2,0,0,0,10));renderStudyHeatmapCalendar();
        LinearLayout weeklyActivity = card();
        addWeeklyStudyChart(weeklyActivity);
        root.addView(weeklyActivity, lp(-1, -2, 0, 0, 0, 12));
        int tests=0,correctAnswers=0,totalAnswers=0,validTests=0,sumTestPercent=0,bestTestPercent=-1,bestTestScore=0,bestTestTotal=0;
        String bestTestTopic="—";
        List<String> testKeys=new ArrayList<>();
        for(String key:prefs.getAll().keySet())if(key.startsWith("test_result_"))testKeys.add(key);
        java.util.Collections.sort(testKeys,java.util.Collections.reverseOrder());
        for(String key:testKeys){
            try{
                org.json.JSONObject o=new org.json.JSONObject(prefs.getString(key,"{}"));
                int testTotal=Math.max(0,o.optInt("total",0));
                if(testTotal<=0)continue;
                int score=Math.max(0,Math.min(testTotal,o.optInt("score",0)));
                tests++;correctAnswers+=score;totalAnswers+=testTotal;
                int percent=Math.max(0,Math.min(100,Math.round(score*100f/testTotal)));
                validTests++;sumTestPercent+=percent;
                if(percent>bestTestPercent){bestTestPercent=percent;bestTestScore=score;bestTestTotal=testTotal;bestTestTopic=o.optString("topic","Тест").trim();if(bestTestTopic.isEmpty())bestTestTopic="Тест";}
            }catch(Exception ignored){}
        }
        LinearLayout testStats=card();addText(testStats,"📝  РЕЗУЛЬТАТЫ МИНИ-ТЕСТОВ",11,PINK,true);addText(testStats,"Пройдено: "+tests+" · Верных ответов: "+correctAnswers+" из "+totalAnswers,14,DARK,true);addProgressLine(testStats,"Точность ответов",totalAnswers==0?0:correctAnswers*100/totalAnswers);
        if(validTests>0){
            addText(testStats,"Средний результат попытки: "+(sumTestPercent/validTests)+"%",11,MUTED,false);
            addText(testStats,"Лучший тест: "+bestTestTopic+" · "+bestTestScore+"/"+bestTestTotal+" ("+bestTestPercent+"%)",11,MUTED,false);
        }
        java.util.LinkedHashMap<String,int[]> topicTotals=new java.util.LinkedHashMap<>();
        for(String key:testKeys){
            try{
                org.json.JSONObject o=new org.json.JSONObject(prefs.getString(key,"{}"));
                String topic=o.optString("topic","Тест").trim();if(topic.isEmpty())topic="Тест";
                int attemptTotal=Math.max(0,o.optInt("total",0));
                if(attemptTotal<=0)continue;
                int attemptScore=Math.max(0,Math.min(attemptTotal,o.optInt("score",0)));
                int[] values=topicTotals.get(topic);
                if(values==null){values=new int[3];topicTotals.put(topic,values);}
                values[0]+=attemptScore;values[1]+=attemptTotal;values[2]++;
            }catch(Exception ignored){}
        }
        addText(testStats,"Тем с результатами: "+topicTotals.size(),11,MUTED,false);
        // A compact chronological chart shows whether recent mini-test results are improving.
        List<BarEntry> testTrendEntries=new ArrayList<>();
        List<String> testTrendLabels=new ArrayList<>();
        int trendStart=Math.max(0,testKeys.size()-10);
        for(int i=testKeys.size()-1;i>=trendStart;i--){
            String trendKey=testKeys.get(i);
            try{
                org.json.JSONObject attempt=new org.json.JSONObject(prefs.getString(trendKey,"{}"));
                int attemptTotal=Math.max(0,attempt.optInt("total",0));
                if(attemptTotal<=0)continue;
                int attemptScore=Math.max(0,Math.min(attemptTotal,attempt.optInt("score",0)));
                String attemptDate=attempt.optString("date","");
                if(attemptDate.length()>=10)attemptDate=attemptDate.substring(8,10)+"."+attemptDate.substring(5,7);
                else{
                    long timestamp=Long.parseLong(trendKey.substring("test_result_".length()));
                    SimpleDateFormat shortDate=new SimpleDateFormat("d.M",Locale.US);
                    shortDate.setTimeZone(AppTime.zone());
                    attemptDate=shortDate.format(new Date(timestamp));
                }
                testTrendEntries.add(new BarEntry(testTrendEntries.size(),attemptScore*100f/attemptTotal));
                testTrendLabels.add(attemptDate);
            }catch(Exception ignored){}
        }
        if(testTrendEntries.size()>=2){
            addText(testStats,"ДИНАМИКА ПОСЛЕДНИХ ТЕСТОВ",10,MUTED,true);
            BarChart testTrendChart=new BarChart(this);
            testTrendChart.setBackgroundColor(Color.TRANSPARENT);
            testTrendChart.setDrawGridBackground(false);
            testTrendChart.setDrawBorders(false);
            testTrendChart.getDescription().setEnabled(false);
            testTrendChart.getLegend().setEnabled(false);
            testTrendChart.setTouchEnabled(false);
            testTrendChart.setScaleEnabled(false);
            testTrendChart.setPinchZoom(false);
            testTrendChart.setViewPortOffsets(dp(2),dp(3),dp(2),dp(20));
            BarDataSet trendSet=new BarDataSet(testTrendEntries,"");
            trendSet.setColor(PINK);
            trendSet.setDrawValues(false);
            trendSet.setHighLightAlpha(0);
            BarData trendData=new BarData(trendSet);
            trendData.setBarWidth(0.52f);
            testTrendChart.setData(trendData);
            XAxis trendAxis=testTrendChart.getXAxis();
            trendAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
            trendAxis.setDrawAxisLine(false);
            trendAxis.setDrawGridLines(false);
            trendAxis.setGranularity(1f);
            trendAxis.setLabelCount(Math.min(5,testTrendLabels.size()),false);
            trendAxis.setTextSize(8f);
            trendAxis.setTextColor(MUTED);
            trendAxis.setValueFormatter(new com.github.mikephil.charting.formatter.ValueFormatter(){
                @Override public String getFormattedValue(float value){
                    int index=Math.round(value);
                    return index>=0&&index<testTrendLabels.size()?testTrendLabels.get(index):"";
                }
            });
            testTrendChart.getAxisLeft().setAxisMinimum(0f);
            testTrendChart.getAxisLeft().setAxisMaximum(100f);
            testTrendChart.getAxisLeft().setDrawLabels(false);
            testTrendChart.getAxisLeft().setDrawAxisLine(false);
            testTrendChart.getAxisLeft().setDrawGridLines(true);
            testTrendChart.getAxisLeft().setGridColor(blendColors(BG, PINK, isDarkAppearance() ? 0.22f : 0.12f));
            testTrendChart.getAxisLeft().setGridLineWidth(0.7f);
            testTrendChart.getAxisRight().setEnabled(false);
            testTrendChart.animateY(350);
            testStats.addView(testTrendChart,lp(-1,112,0,3,0,5));
        }
        List<Map.Entry<String,int[]>> rankedTopics=new ArrayList<>(topicTotals.entrySet());
        java.util.Collections.sort(rankedTopics,(left,right)->{
            float leftRate=left.getValue()[1]==0?0f:left.getValue()[0]*100f/left.getValue()[1];
            float rightRate=right.getValue()[1]==0?0f:right.getValue()[0]*100f/right.getValue()[1];
            return Float.compare(rightRate,leftRate);
        });
        if(!rankedTopics.isEmpty()){
            Map.Entry<String,int[]> strongest=rankedTopics.get(0);int[] result=strongest.getValue();
            addText(testStats,"Сильная тема: "+strongest.getKey()+" · "+(result[1]==0?0:Math.round(result[0]*100f/result[1]))+"%",11,MUTED,false);
            if(rankedTopics.size()>1){
                Map.Entry<String,int[]> weakest=rankedTopics.get(rankedTopics.size()-1);result=weakest.getValue();
                addText(testStats,"Повторить: "+weakest.getKey()+" · "+(result[1]==0?0:Math.round(result[0]*100f/result[1]))+"%",11,MUTED,false);
            }
            addText(testStats,"СРАВНЕНИЕ РЕЗУЛЬТАТОВ ПО ТЕМАМ",10,MUTED,true);
            int shownTopics=Math.min(8,rankedTopics.size());
            for(int i=0;i<shownTopics;i++){
                Map.Entry<String,int[]> item=rankedTopics.get(i);int[] values=item.getValue();
                int accuracy=values[1]==0?0:Math.max(0,Math.min(100,Math.round(values[0]*100f/values[1])));
                addProgressLine(testStats,item.getKey()+" · "+accuracy+"% · "+values[2]+" "+(values[2]==1?"попытка":values[2]<5?"попытки":"попыток"),accuracy);
            }
            if(rankedTopics.size()>shownTopics)addText(testStats,"И ещё тем: "+(rankedTopics.size()-shownTopics),10,MUTED,false);
        }
        for(int i=0;i<Math.min(3,testKeys.size());i++){try{org.json.JSONObject o=new org.json.JSONObject(prefs.getString(testKeys.get(i),"{}"));addText(testStats,o.optString("topic","Тест")+" · "+o.optInt("score",0)+"/"+o.optInt("total",0),11,MUTED,false);}catch(Exception ignored){}}
        root.addView(testStats,lp(-1,-2,0,0,0,12));
        Calendar c=Calendar.getInstance(AppTime.zone());LinearLayout week=card();addText(week,"ПОСЛЕДНИЕ 7 ДНЕЙ",12,PINK,true);
        SimpleDateFormat statsDateKey=new SimpleDateFormat("yyyy-MM-dd",Locale.US);statsDateKey.setTimeZone(AppTime.zone());SimpleDateFormat statsDayLabel=new SimpleDateFormat("EEE, d MMM",new Locale("ru"));statsDayLabel.setTimeZone(AppTime.zone());for(int i=6;i>=0;i--){Calendar day=(Calendar)c.clone();day.add(Calendar.DAY_OF_YEAR,-i);String date=statsDateKey.format(day.getTime());int mins=studyMinutesForDate(date);addProgressLine(week,statsDayLabel.format(day.getTime())+" · "+mins+" мин",Math.min(100,mins*2));}
        root.addView(week,lp(-1,-2,0,0,0,12));
        int goal=prefs.getInt("weekly_goal_minutes",300),doneMinutes=weeklyMinutesLast7Days();LinearLayout target=card();addText(target,"🎯  НЕДЕЛЬНАЯ ЦЕЛЬ",11,PINK,true);addText(target,doneMinutes+" из "+goal+" минут",20,DARK,true);addProgressLine(target,"Выполнение цели",goal<=0?0:Math.min(100,doneMinutes*100/goal));root.addView(target,lp(-1,-2,0,0,0,10));Button image=button("🖼  Итоги недели картинкой",true);image.setOnClickListener(v->exportWeeklySummaryImage());root.addView(image,lp(-1,48,0,0,0,7));Button pdf=button("📄  Создать PDF-отчёт",false);pdf.setOnClickListener(v->exportProgressPdf());root.addView(pdf,lp(-1,48,0,0,0,7));Button csv=button("📊  Экспортировать таблицу CSV",false);csv.setOnClickListener(v->exportStatsCsv());root.addView(csv,lp(-1,48,0,0,0,7));backHome();
    }

    private String levelName(int level){if(level<3)return "Начинающий";if(level<6)return "Ученик";if(level<10)return "Знаток";if(level<15)return "Мастер";return "Легенда знаний";}
    private void renderStudyHeatmapCalendar(){
        Calendar today=Calendar.getInstance(AppTime.zone());
        Calendar month=(Calendar)today.clone();month.add(Calendar.MONTH,progressMonthOffset);
        Calendar first=(Calendar)month.clone();first.set(Calendar.DAY_OF_MONTH,1);
        LinearLayout box=card();addText(box,"КАЛЕНДАРЬ АКТИВНОСТИ",11,PINK,true);
        LinearLayout header=new LinearLayout(this);header.setGravity(Gravity.CENTER_VERTICAL);
        TextView previous=text("‹",27,PINK,true);previous.setGravity(Gravity.CENTER);header.addView(previous,lp(38,34,0,0,0,0));
        TextView monthName=text(new SimpleDateFormat("LLLL yyyy",new Locale("ru")).format(month.getTime()),15,DARK,true);monthName.setGravity(Gravity.CENTER);header.addView(monthName,new LinearLayout.LayoutParams(0,dp(34),1f));
        TextView next=text("›",27,PINK,true);next.setGravity(Gravity.CENTER);next.setAlpha(progressMonthOffset>=0?0.35f:1f);header.addView(next,lp(38,34,0,0,0,0));
        previous.setBackground(shape(0x00FFFFFF,12,0));next.setBackground(shape(0x00FFFFFF,12,0));
        previous.setOnClickListener(v->{progressMonthOffset--;renderStudyHeatmapCalendar();});
        next.setOnClickListener(v->{if(progressMonthOffset<0){progressMonthOffset++;renderStudyHeatmapCalendar();}});
        box.addView(header,lp(-1,36,0,2,0,3));
        Set<String> days=prefs.getStringSet("study_days",new TreeSet<String>());
        int total=days.size();TextView active=text(total+" учебных дней всего",10,MUTED,false);box.addView(active,lp(-1,-2,0,0,0,5));
        String[] weekdays={"ПН","ВТ","СР","ЧТ","ПТ","СБ","ВС"};android.widget.GridLayout grid=new android.widget.GridLayout(this);grid.setColumnCount(7);
        for(String day:weekdays){TextView label=text(day,9,MUTED,true);label.setGravity(Gravity.CENTER);android.widget.GridLayout.LayoutParams p=new android.widget.GridLayout.LayoutParams();p.width=0;p.height=dp(22);p.columnSpec=android.widget.GridLayout.spec(android.widget.GridLayout.UNDEFINED,1f);grid.addView(label,p);}
        int offset=(first.get(Calendar.DAY_OF_WEEK)+5)%7,count=month.getActualMaximum(Calendar.DAY_OF_MONTH);
        for(int i=0;i<offset;i++){View blank=new View(this);android.widget.GridLayout.LayoutParams p=new android.widget.GridLayout.LayoutParams();p.width=0;p.height=dp(34);p.columnSpec=android.widget.GridLayout.spec(android.widget.GridLayout.UNDEFINED,1f);grid.addView(blank,p);}
        for(int day=1;day<=count;day++){
            Calendar date=(Calendar)first.clone();date.set(Calendar.DAY_OF_MONTH,day);
            SimpleDateFormat heatmapDateKey=new SimpleDateFormat("yyyy-MM-dd",Locale.US);heatmapDateKey.setTimeZone(AppTime.zone());String key=heatmapDateKey.format(date.getTime());
            int mins=studyMinutesForDate(key);boolean studied=days.contains(key)||mins>0;
            boolean isToday=key.equals(todayKey());boolean future=date.after(today);
            int fill=studied?PINK:themeSurfaceColor(isToday?PALE:blendColors(PALE,BG,0.45f));
            int stroke=isToday?PINK:0;
            TextView cell=text(String.valueOf(day),11,studied?onAccentTextColor(PINK):(future?MUTED:MUTED),true);
            cell.setGravity(Gravity.CENTER);cell.setBackground(shape(fill,11,stroke));
            android.widget.GridLayout.LayoutParams p=new android.widget.GridLayout.LayoutParams();p.width=0;p.height=dp(34);p.columnSpec=android.widget.GridLayout.spec(android.widget.GridLayout.UNDEFINED,1f);p.setMargins(dp(2),dp(2),dp(2),dp(2));grid.addView(cell,p);
            cell.setContentDescription(new SimpleDateFormat("d MMMM",new Locale("ru")).format(date.getTime())+(studied?", учёба "+mins+" минут":", без отметок"));
            cell.setOnClickListener(v->showAppMessage(new SimpleDateFormat("d MMMM",new Locale("ru")).format(date.getTime())+": "+mins+" мин учёбы"));
        }
        box.addView(grid,lp(-1,-2,0,3,0,5));
        LinearLayout legend=new LinearLayout(this);legend.setGravity(Gravity.CENTER_VERTICAL);
        View dot=new View(this);dot.setBackground(shape(PINK,20,0));legend.addView(dot,lp(9,9,0,0,6,0));
        TextView studiedLabel=text("Занимался(ась)",10,MUTED,false);legend.addView(studiedLabel);
        View todayDot=new View(this);todayDot.setBackground(shape(PALE,20,PINK));legend.addView(todayDot,lp(9,9,0,0,6,0));
        TextView todayLabel=text("Сегодня",10,MUTED,false);legend.addView(todayLabel,lp(-2,-2,0,0,0,0));
        box.addView(legend,lp(-1,18,0,2,0,0));
        if(statsCalendarHost!=null){statsCalendarHost.removeAllViews();statsCalendarHost.addView(box,lp(-1,-2,0,0,0,0));}
    }
    private void showFocusMode(){
        currentScreen="focus_mode";base("Режим концентрации","Подготовь спокойное место и начни короткий фокус-сеанс");
        LinearLayout hero=card();hero.setGravity(Gravity.CENTER);hero.setPadding(dp(18),dp(22),dp(18),dp(22));
        TextView icon=text("◉",48,PINK,true);icon.setGravity(Gravity.CENTER);hero.addView(icon,lp(-1,66,0,0,0,5));
        addText(hero,"ТВОЁ ВРЕМЯ ДЛЯ СЕБЯ",11,PINK,true);addText(hero,"Один экран. Одна задача. Один шаг.",18,DARK,true);
        addText(hero,"Включи таймер, убери лишние вкладки и выбери одну понятную цель на занятие.",12,MUTED,false);root.addView(hero,lp(-1,-2,0,0,0,10));
        String[] tips={"Отключи лишние уведомления на время занятия","Положи телефон экраном вниз, если он отвлекает","Открой только материалы по выбранному предмету","После занятия сделай короткий перерыв"};
        LinearLayout tipsCard=card();addText(tipsCard,"НЕБОЛЬШАЯ ПОДГОТОВКА",11,PINK,true);
        for(int i=0;i<tips.length;i++){LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.CENTER_VERTICAL);TextView num=text((i+1)+".",14,PINK,true);row.addView(num,lp(28,34,0,0,5,0));TextView label=text(tips[i],12,DARK,false);row.addView(label,new LinearLayout.LayoutParams(0,-2,1f));tipsCard.addView(row,lp(-1,-2,0,4,0,4));}
        root.addView(tipsCard,lp(-1,-2,0,0,0,10));
        addText(root,"Автоматическая блокировка других приложений пока не включена: для неё нужны отдельные системные разрешения. Этот режим не ограничивает доступ к телефону.",10,MUTED,false);
        Button start=button("▶  Начать 25 минут фокуса",true);start.setOnClickListener(v->{selectedStudyMinutes=25;timerIsBreak=false;timerRemainingMs=25*60000L;showPomodoro();startTimer();});root.addView(start,lp(-1,48,0,8,0,8));
        Button stats=button("Открыть календарь и статистику",false);stats.setOnClickListener(v->showDetailedStats());root.addView(stats,lp(-1,44,0,0,0,4));backHome();
    }
    private void startAmbience() {
        stopAmbience();
        String mode=prefs.getString("study_atmosphere","🌧️  Дождь за окном");
        ambienceAudioManager=(android.media.AudioManager)getSystemService(AUDIO_SERVICE);
        if(Build.VERSION.SDK_INT>=26){android.media.AudioAttributes attrs=new android.media.AudioAttributes.Builder().setUsage(android.media.AudioAttributes.USAGE_MEDIA).setContentType(android.media.AudioAttributes.CONTENT_TYPE_MUSIC).build();android.media.AudioFocusRequest request=new android.media.AudioFocusRequest.Builder(android.media.AudioManager.AUDIOFOCUS_GAIN).setAudioAttributes(attrs).setOnAudioFocusChangeListener(ambienceFocusListener).setWillPauseWhenDucked(true).build();ambienceFocusRequest=request;if(ambienceAudioManager.requestAudioFocus(request)!=android.media.AudioManager.AUDIOFOCUS_REQUEST_GRANTED){showAppMessage("Звук сейчас недоступен: занят аудиофокус");return;}}else if(ambienceAudioManager.requestAudioFocus(ambienceFocusListener,android.media.AudioManager.STREAM_MUSIC,android.media.AudioManager.AUDIOFOCUS_GAIN)!=android.media.AudioManager.AUDIOFOCUS_REQUEST_GRANTED)return;
        ambienceLoading=true;ambiencePlaying=false;
        String url=mode.contains("Дождь")?"https://upload.wikimedia.org/wikipedia/commons/3/3d/Rain.ogg":
                mode.contains("кафе")?"https://upload.wikimedia.org/wikipedia/commons/5/54/Cafe_ambiance.ogg":
                mode.contains("природы")?"https://upload.wikimedia.org/wikipedia/commons/3/38/Birds_forest.ogg":
                "https://upload.wikimedia.org/wikipedia/commons/f/fb/20121112_TU_Delft_Library%2C_quiet_study_room_-_general_ambience_-_SoundCloud_-_el_mar.ogg";
        try{
            android.media.MediaPlayer player=new android.media.MediaPlayer();ambiencePlayer=player;
            float volume=prefs.getInt("ambience_volume",35)/100f;player.setVolume(volume,volume);player.setLooping(true);if(Build.VERSION.SDK_INT>=21)player.setAudioAttributes(new android.media.AudioAttributes.Builder().setUsage(android.media.AudioAttributes.USAGE_MEDIA).setContentType(android.media.AudioAttributes.CONTENT_TYPE_MUSIC).build());
            player.setOnPreparedListener(mp->{if(ambiencePlayer==mp){ambienceLoading=false;mp.start();ambiencePlaying=true;int auto=prefs.getInt("ambience_auto_stop",0);if(auto>0){if(ambienceAutoStopTick!=null)settingsHandler.removeCallbacks(ambienceAutoStopTick);ambienceAutoStopTick=()->{if(ambiencePlaying){stopAmbience();if("atmosphere".equals(currentScreen))showAtmosphere();showAppMessage("Звук атмосферы автоматически остановлен");}};settingsHandler.postDelayed(ambienceAutoStopTick,auto*60000L);}}});
            player.setOnErrorListener((mp,what,extra)->{if(ambiencePlayer==mp)stopAmbience();runOnUiThread(()->showAppWarning("Не удалось загрузить звук. Проверь интернет."));return true;});
            java.util.Map<String,String> headers=new java.util.HashMap<>();headers.put("User-Agent","StudyWithLove/4.1 (Android; ambience player)");player.setDataSource(this,android.net.Uri.parse(url),headers);player.prepareAsync();
        }catch(Exception e){stopAmbience();showAppWarning("Не удалось загрузить звук атмосферы");}
    }
    private void stopAmbience(){if(ambienceAutoStopTick!=null){settingsHandler.removeCallbacks(ambienceAutoStopTick);ambienceAutoStopTick=null;}ambiencePlaying=false;ambienceLoading=false;android.media.MediaPlayer player=ambiencePlayer;ambiencePlayer=null;if(player!=null){try{if(player.isPlaying())player.stop();}catch(Exception ignored){}try{player.release();}catch(Exception ignored){}}if(ambienceAudioManager!=null){try{if(Build.VERSION.SDK_INT>=26&&ambienceFocusRequest!=null)ambienceAudioManager.abandonAudioFocusRequest((android.media.AudioFocusRequest)ambienceFocusRequest);else ambienceAudioManager.abandonAudioFocus(ambienceFocusListener);}catch(Exception ignored){}}}
    @Override protected void onDestroy(){AppUpdater.setDownloadObserver(null);if(flowerBreatheAnimator!=null){flowerBreatheAnimator.cancel();flowerBreatheAnimator=null;}if(timerPulseAnimator!=null){timerPulseAnimator.cancel();timerPulseAnimator=null;}stopAmbience();super.onDestroy();}

    private void showAtmosphere() {
        currentScreen = "atmosphere";
        if(prefs.getBoolean("ambience_autostart",false)&&!ambiencePlaying&&!ambienceLoading)startAmbience();
        base("Атмосфера учёбы", "");
        String[] names={"🌧️  Дождь за окном","☕  Уютное кафе","🌿  Звуки природы","📚  Тихая библиотека"};
        String[] descriptions={"Мягкий дождливый настрой","Тёплая атмосфера кофейни","Спокойствие и свежесть","Минимум отвлечений"};
        String chosen=prefs.getString("study_atmosphere",names[0]);
        int themeAccent=PINK;
        for(int i=0;i<names.length;i++){
            final String n=names[i];
            final boolean selected=chosen.equals(n);
            final boolean active=selected&&(ambiencePlaying||ambienceLoading);
            int split=n.indexOf("  ");
            String symbol=split>0?n.substring(0,split):"♫";
            String label=split>0?n.substring(split+2):n;
            LinearLayout row=card();
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(dp(10),dp(8),dp(10),dp(8));
            row.setMinimumHeight(dp(66));
            int selectedSurface=isDarkAppearance()?blendColors(PALE,BG,0.18f):blendColors(PALE,BG,0.12f);
            int idleSurface=isDarkAppearance()?blendColors(BG,PALE,0.30f):blendColors(BG,PALE,0.035f);
            int outline=blendColors(themeAccent,BG,isDarkAppearance()?0.34f:0.58f);
            row.setBackground(shape(selected?selectedSurface:idleSurface,17,selected?themeAccent:0));
            if(Build.VERSION.SDK_INT>=21){row.setElevation(0f);row.setTranslationZ(0f);}
            
            TextView icon=text(symbol,17,selected?themeAccent:MUTED,true);
            icon.setGravity(Gravity.CENTER);
            icon.setIncludeFontPadding(false);
            icon.setBackground(shape(selected?blendColors(themeAccent,BG,isDarkAppearance()?0.78f:0.88f):blendColors(PALE,BG,isDarkAppearance()?0.22f:0.18f),12,0));
            row.addView(icon,lp(38,38,0,0,10,0));
            
            LinearLayout words=new LinearLayout(this);
            words.setOrientation(LinearLayout.VERTICAL);
            words.setGravity(Gravity.CENTER_VERTICAL);
            TextView title=text(label,15,selected?themeAccent:DARK,selected);
            title.setMaxLines(1);
            words.addView(title,lp(-1,-2,0,0,0,1));
            words.addView(text(descriptions[i],10,MUTED,false),lp(-1,-2,0,0,0,0));
            if(active){
                TextView playing=text(ambienceLoading?"ЗАГРУЗКА…":"СЕЙЧАС ИГРАЕТ",9,themeAccent,true);
                playing.setLetterSpacing(0.045f);
                words.addView(playing,lp(-1,-2,0,2,0,0));
            }
            row.addView(words,new LinearLayout.LayoutParams(0,-2,1f));
            TextView control=text(active?"Ⅱ":"▶",active?15:14,selected?ON_ACCENT:themeAccent,true);
            control.setGravity(Gravity.CENTER);
            control.setIncludeFontPadding(false);
            control.setBackground(shape(selected?themeAccent:blendColors(PALE,BG,isDarkAppearance()?0.20f:0.15f),18,selected?themeAccent:outline));
            control.setContentDescription(active?"Пауза":"Воспроизвести");
            row.addView(control,lp(34,34,8,0,0,0));
            row.setContentDescription(n+". "+descriptions[i]+(active?", играет сейчас":", нажми для воспроизведения"));
            row.setOnClickListener(v->{
                boolean same=prefs.getString("study_atmosphere",names[0]).equals(n);
                if(same&&(ambiencePlaying||ambienceLoading)){stopAmbience();}
                else{
                    if(ambiencePlaying||ambienceLoading)stopAmbience();
                    prefs.edit().putString("study_atmosphere",n).apply();
                    startAmbience();
                }
                showAtmosphere();
            });
            root.addView(row,lp(-1,66,0,0,0,5));
        }
        LinearLayout volumeControl=new LinearLayout(this);
        volumeControl.setOrientation(LinearLayout.VERTICAL);
        volumeControl.setPadding(dp(2),dp(4),dp(2),dp(2));
        LinearLayout volumeHeading=new LinearLayout(this);
        volumeHeading.setGravity(Gravity.CENTER_VERTICAL);
        TextView volumeTitle=text("Громкость",13,DARK,true);
        volumeHeading.addView(volumeTitle,new LinearLayout.LayoutParams(0,-2,1f));
        int savedVolume=Math.max(0,Math.min(100,prefs.getInt("ambience_volume",35)));
        TextView volumeValue=text(savedVolume+"%",13,PINK,true);
        volumeValue.setGravity(Gravity.CENTER);
        volumeHeading.addView(volumeValue,lp(-2,28,0,0,0,0));
        volumeControl.addView(volumeHeading,lp(-1,-2,0,0,0,0));
        android.widget.SeekBar volume=new android.widget.SeekBar(this);
        volume.setMax(100);
        volume.setProgress(savedVolume);
        volume.setPadding(0,0,0,0);
        if(Build.VERSION.SDK_INT>=21){
            volume.setProgressTintList(android.content.res.ColorStateList.valueOf(PINK));
            volume.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(isDarkAppearance()?0xFF514650:0xFFEADDE4));
            volume.setThumbTintList(android.content.res.ColorStateList.valueOf(PINK));
        }
        volumeControl.addView(volume,lp(-1,34,0,0,0,0));
        root.addView(volumeControl,lp(-1,-2,0,5,0,5));
        volume.setOnSeekBarChangeListener(new android.widget.SeekBar.OnSeekBarChangeListener(){
            public void onProgressChanged(android.widget.SeekBar b,int value,boolean user){
                volumeValue.setText(value+"%");
                if(user){
                    prefs.edit().putInt("ambience_volume",value).apply();
                    if(ambiencePlayer!=null)try{ambiencePlayer.setVolume(value/100f,value/100f);}catch(Exception ignored){}
                }
            }
            public void onStartTrackingTouch(android.widget.SeekBar b){}
            public void onStopTrackingTouch(android.widget.SeekBar b){}
        });
        LinearLayout autoStopCard=card();autoStopCard.setPadding(dp(13),dp(10),dp(13),dp(10));addText(autoStopCard,"АВТООСТАНОВКА АТМОСФЕРЫ",11,PINK,true);int[] autoStops={0,15,30,60,120};String[] autoLabels={"Не останавливать","15 минут","30 минут","1 час","2 часа"};int currentStop=prefs.getInt("ambience_auto_stop",0),stopIndex=0;for(int i=0;i<autoStops.length;i++)if(autoStops[i]==currentStop)stopIndex=i;final int[] selectedStop={stopIndex};Button autoStop=button("Остановить через · "+autoLabels[stopIndex],false);autoStop.setOnClickListener(v->{selectedStop[0]=(selectedStop[0]+1)%autoStops.length;prefs.edit().putInt("ambience_auto_stop",autoStops[selectedStop[0]]).apply();autoStop.setText("Остановить через · "+autoLabels[selectedStop[0]]);});autoStopCard.addView(autoStop,lp(-1,44,0,5,0,0));root.addView(autoStopCard,lp(-1,-2,0,7,0,3));
        backHome();
    }
    private void showAudioCredits(){new android.app.AlertDialog.Builder(dialogContext()).setTitle("Источники звуков").setMessage("Дождь — ジダネ, Wikimedia Commons, общественное достояние.\n\nКафе — Marble Toast, Wikimedia Commons, CC0 1.0.\n\nПрирода — Barracuda1983, Wikimedia Commons, общественное достояние.\n\nТихая библиотека — “Quiet study room ambience”, el_mar, Wikimedia Commons, CC BY 3.0. Запись используется без изменений.\n\nПодробности: AUDIO_CREDITS.md в репозитории проекта.").setPositiveButton("Понятно",null).show();}

    private int countStudyDaysThisMonth(Set<String> days, int year, int month) {
        int count = 0;
        String prefix = String.format(Locale.US, "%04d-%02d-", year, month + 1);
        for (String day : days) if (day.startsWith(prefix)) count++;
        return count;
    }

    private void showComposeSettings() {
        currentScreen = "settings_compose";
        SettingsViewModel viewModel = new ViewModelProvider(this).get(SettingsViewModel.class);
        ComposeView composeView = new ComposeView(this);
        com.studywithlove.app.presentation.settings.SettingsScreenKt.setSettingsContent(
            composeView,
            viewModel,
            () -> {
                currentScreen = "settings";
                showSettings();
            },
            themeKey -> {
                applySavedTheme();
                updateSystemBarIcons();
            },
            action -> {
                switch (action) {
                    case "reminder_schedule":
                        showReminderSettings();
                        break;
                    case "reminders_changed":
                        scheduleReminders(this);
                        break;
                    case "weekly_report_changed":
                        WeeklyReportReceiver.schedule(this);
                        break;
                    case "future_letters_changed":
                        rescheduleFutureLetterReminders(this);
                        break;
                    case "choose_background": {
                        Intent pick = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                        pick.addCategory(Intent.CATEGORY_OPENABLE);
                        pick.setType("image/*");
                        pick.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
                        startActivityForResult(pick, PICK_BACKGROUND);
                        break;
                    }
                    case "clear_background":
                        prefs.edit().remove("custom_background_uri").apply();
                        break;
                    case "backup_export": {
                        Intent export = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                        export.addCategory(Intent.CATEGORY_OPENABLE);
                        export.setType("application/json");
                        export.putExtra(Intent.EXTRA_TITLE, "study_with_love_backup.json");
                        startActivityForResult(export, BACKUP_EXPORT);
                        break;
                    }
                    case "diary_txt": {
                        Intent export = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                        export.addCategory(Intent.CATEGORY_OPENABLE);
                        export.setType("text/plain");
                        export.putExtra(Intent.EXTRA_TITLE, "study_with_love_diary.txt");
                        startActivityForResult(export, DIARY_EXPORT);
                        break;
                    }
                    case "diary_pdf": {
                        Intent export = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                        export.addCategory(Intent.CATEGORY_OPENABLE);
                        export.setType("application/pdf");
                        export.putExtra(Intent.EXTRA_TITLE, "study_with_love_diary.pdf");
                        startActivityForResult(export, DIARY_PDF_EXPORT);
                        break;
                    }
                    case "about_updates":
                        currentScreen = "settings_about";
                        showSettings();
                        break;
                }
            }
        );
        setContentView(composeView);
    }

    private void handleBackNavigation() {
        if ("settings_compose".equals(currentScreen)) { currentScreen = "settings"; showSettings(); return; }
        if ("exam_topics".equals(currentScreen)) { showExam(); return; }
        if ("chapters".equals(currentScreen) && lessonsSearchOpen) {
            lessonsSearchOpen=false;
            android.view.inputmethod.InputMethodManager imm=(android.view.inputmethod.InputMethodManager)getSystemService(INPUT_METHOD_SERVICE);
            if(imm!=null)imm.hideSoftInputFromWindow(root.getWindowToken(),0);
            showChapters();
            return;
        }
        if ("exam_goal_form".equals(currentScreen)) { showExam(); return; }
        if (!screenHistory.isEmpty()) {
            String target = screenHistory.remove(screenHistory.size() - 1);
            navigatingBack = true;
            if (currentScreen.startsWith("math_quiz")) { quizActive = false; stopQuizTimer(); }
            showScreenByKey(target);
            return;
        }
        if (!"home".equals(currentScreen)) { showHome(); return; }
        long now=SystemClock.elapsedRealtime();
        if(now-lastBackPressedAt<2000L){finish();return;}
        lastBackPressedAt=now;
        showAppMessage("Нажми ещё раз, чтобы выйти");
    }

    @Override
    @SuppressLint("MissingSuperCall")
    @SuppressWarnings("deprecation")
    public void onBackPressed() { handleBackNavigation(); }

    private void showScreenByKey(String key) {
        switch (key) {
            case "home": showHome(); break;
            case "chapters": showChapters(); break;
            case "math_chapters": showMathChapters(); break;
            case "topics": if(selectedChapter!=null)showTopics(selectedChapter);else showChapters(); break;
            case "topic": if(selectedTopic!=null)showTopic(selectedTopic);else if(selectedChapter!=null)showTopics(selectedChapter);else showChapters(); break;
            case "settings": currentScreen="settings"; showSettings(); break;
            case "settings_appearance": case "settings_reminders": case "settings_goals": case "settings_data": case "settings_about": currentScreen=key; showSettings(); break;
            case "progress": showProgress(); break;
            case "pomodoro": showPomodoro(); break;
            case "focus_mode": showFocusMode(); break;
            case "exam": showExam(); break;
            case "diary": showDiary(); break;
            case "flower": showFlower(); break;
            case "garden": showKnowledgeGarden(); break;
            case "postcards": showPostcards(); break;
            case "achievements": showAchievements(); break;
            case "letters": showFutureLetters(); break;
            case "planner": showPlanner(); break;
            case "stats": showDetailedStats(); break;
            case "atmosphere": showAtmosphere(); break;
            case "reminders": showReminderSettings(); break;
            case "message": showMessage(); break;
            case "math_quiz": showQuizHub(); break;
            case "math_quiz_game": quizActive=true; showMathQuizQuestion(); break;
            case "math_quiz_result": showQuizHub(); break;
            case "english_quiz": showEnglishQuiz(); break;
            case "english_quiz_game": showEnglishQuizQuestion(); break;
            case "english_quiz_result": showEnglishQuiz(); break;
            case "english_quiz_awards": showEnglishQuizAchievements(); break;
            case "english_review": showEnglishReview(); break;
            case "math_quiz_awards": showMathQuizAchievements(); break;
            default: showHome(); break;
        }
    }

    private int countCompleted(List<String> topics){return countCompleted(selectedChapter,topics);}
    private int countCompleted(String chapter,List<String> topics){int count=0;for(String topic:topics)if(topicProgressForChapter(chapter,topic)==100)count++;return count;}

    private void addProgressLine(LinearLayout parent, String label, int percent) {
        boolean sliderMode=prefs!=null&&"slider".equals(prefs.getString("progress_display","percent"));
        TextView caption = text(sliderMode?label:label+"  ·  "+Math.max(0,Math.min(100,percent))+"%", 12, MUTED, false);
        parent.addView(caption, lp(-1, -2, 0, 5, 0, 3));
        if(!sliderMode)return;
        ProgressBar bar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        bar.setMax(100);
        bar.setProgress(Math.max(0, Math.min(100, percent)));
        GradientDrawable track=new GradientDrawable();track.setColor(themeSurfaceColor(0xFFFFE6ED));track.setCornerRadius(dp(5));
        GradientDrawable fill=new GradientDrawable();fill.setColor(PINK);fill.setCornerRadius(dp(5));
        android.graphics.drawable.ClipDrawable clipped=new android.graphics.drawable.ClipDrawable(fill,Gravity.LEFT,android.graphics.drawable.ClipDrawable.HORIZONTAL);
        bar.setProgressDrawable(new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[]{track,clipped}){{setId(0,android.R.id.background);setId(1,android.R.id.progress);}});
        parent.addView(bar, lp(-1, 9, 0, 0, 0, 6));
    }

    private boolean isYesterday(String date) {
        if (date == null || date.isEmpty()) return false;
        try {
            java.text.SimpleDateFormat f = new java.text.SimpleDateFormat("yyyy-MM-dd", Locale.US);
            f.setTimeZone(AppTime.zone());
            java.util.Date d = f.parse(date);
            Calendar c = Calendar.getInstance(AppTime.zone());
            c.add(Calendar.DAY_OF_YEAR, -1);
            return d != null && f.format(c.getTime()).equals(f.format(d));
        } catch (Exception e) { return false; }
    }

    private int currentStreak() {
        String last = prefs.getString("last_study_date", "");
        if (todayKey().equals(last) || isYesterday(last) || (isOneDayGap(last)&&!weekKey().equals(prefs.getString("streak_freeze_week","")))) return prefs.getInt("current_streak", 0);
        return 0;
    }

    private boolean isOneDayGap(String date){try{SimpleDateFormat f=new SimpleDateFormat("yyyy-MM-dd",Locale.US);f.setTimeZone(AppTime.zone());Date d=f.parse(date);Calendar c=Calendar.getInstance(AppTime.zone());c.setTime(d);c.add(Calendar.DAY_OF_YEAR,2);return todayKey().equals(f.format(c.getTime()));}catch(Exception e){return false;}}
    private String weekKey(){Calendar c=Calendar.getInstance(AppTime.zone());c.setFirstDayOfWeek(Calendar.MONDAY);c.setMinimalDaysInFirstWeek(4);int week=c.get(Calendar.WEEK_OF_YEAR),year=c.get(Calendar.YEAR),month=c.get(Calendar.MONTH);if(week==1&&month==Calendar.DECEMBER)year++;else if(week>=52&&month==Calendar.JANUARY)year--;return year+"-"+week;}
    private String dayWord(int n) {
        int x = Math.abs(n) % 10, y = Math.abs(n) % 100;
        if (x == 1 && y != 11) return "день";
        if (x >= 2 && x <= 4 && (y < 12 || y > 14)) return "дня";
        return "дней";
    }

    private Set<String> selectedDays() {
        Set<String> saved = prefs.getStringSet("reminder_days", null);
        if (saved != null) return new TreeSet<>(saved);
        Set<String> result = new TreeSet<>();
        for (int d = 1; d <= 7; d++) if (prefs.getBoolean("day_" + d, true)) result.add(String.valueOf(d));
        return result;
    }

    private List<String> getSavedTimes() {
        Set<String> saved = prefs.getStringSet("reminder_times", null);
        Set<String> values = saved == null ? new TreeSet<>(java.util.Arrays.asList("10:00", "15:00", "19:00", "21:00")) : new TreeSet<>(saved);
        return new ArrayList<>(values);
    }

    private String reminderSummary() {
        Set<String> days = selectedDays();
        List<String> times = getSavedTimes();
        if (times.isEmpty() || days.isEmpty()) return "Напоминания выключены. Открой настройки, чтобы включить.";
        List<String> labels = new ArrayList<>();
        for (String day : days) { int index = Integer.parseInt(day) - 1; labels.add(translate(new String[]{"Вс", "Пн", "Вт", "Ср", "Чт", "Пт", "Сб"}[index])); }
        return android.text.TextUtils.join(", ", labels) + "  ·  " + android.text.TextUtils.join(", ", times) + " (" + translate("местное время") + ")";
    }

    private void showReminderSettings() {
        currentScreen = "reminders";
        base("Уведомления", "");

        final int accent=PINK, surface=PALE, ink=DARK, muted=MUTED;
        final int separator=0x33777777;

        TextView daily=text("ЕЖЕДНЕВНОЕ НАПОМИНАНИЕ",12,muted,true);
        daily.setLetterSpacing(0.07f);
        root.addView(daily,lp(-1,24,4,0,0,8));

        LinearLayout dailyCard=new LinearLayout(this);
        dailyCard.setOrientation(LinearLayout.VERTICAL);
        dailyCard.setPadding(dp(17),dp(12),dp(17),dp(12));
        dailyCard.setBackground(shape(themeSurfaceColor(surface),24,0));
        dailyCard.setElevation(0f);

        TextView enabled=text("Напоминания об учёбе",16,ink,true);
        TextView enabledSub=text("Напоминание каждый день в выбранное время",12,muted,false);
        android.widget.Switch dailySwitch=new android.widget.Switch(this);
        dailySwitch.setShowText(false);
        dailySwitch.setChecked(prefs.getBoolean("notifications_enabled",true));
        if(Build.VERSION.SDK_INT>=21){
            int offThumb=blendColors(DARK,BG,0.22f);
            int offTrack=blendColors(DARK,BG,0.68f);
            int onTrack=blendColors(accent,BG,0.48f);
            dailySwitch.setThumbTintList(new android.content.res.ColorStateList(
                new int[][]{new int[]{android.R.attr.state_checked},new int[]{}},
                new int[]{accent,offThumb}));
            dailySwitch.setTrackTintList(new android.content.res.ColorStateList(
                new int[][]{new int[]{android.R.attr.state_checked},new int[]{}},
                new int[]{(onTrack&0x00FFFFFF)|0x99000000,(offTrack&0x00FFFFFF)|0x55000000}));
        }
        LinearLayout firstRow=new LinearLayout(this);
        firstRow.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout firstText=new LinearLayout(this);
        firstText.setOrientation(LinearLayout.VERTICAL);
        firstText.addView(enabled,lp(-1,-2,0,0,0,3));
        firstText.addView(enabledSub,lp(-1,-2,0,0,0,0));
        firstRow.addView(firstText,new LinearLayout.LayoutParams(0,-2,1f));
        firstRow.addView(dailySwitch,lp(58,42,8,0,0,0));
        dailyCard.addView(firstRow,lp(-1,-2,0,4,0,12));

        View sep1=new View(this);
        sep1.setBackgroundColor(separator);
        dailyCard.addView(sep1,lp(-1,1,0,0,0,10));

        reminderTimes.clear();
        reminderTimes.addAll(getSavedTimes());
        if(reminderTimes.isEmpty())reminderTimes.add("20:00");
        TextView timeTitle=text("Время напоминания",16,ink,true);
        TextView timeSub=text("Когда присылать ежедневное напоминание",12,muted,false);
        LinearLayout timeText=new LinearLayout(this);
        timeText.setOrientation(LinearLayout.VERTICAL);
        timeText.addView(timeTitle);
        timeText.addView(timeSub);
        TextView timeValue=text(reminderTimes.get(0),20,accent,true);
        timeValue.setGravity(Gravity.CENTER);
        TextView chevron=text("›",30,muted,false);
        chevron.setGravity(Gravity.CENTER);
        LinearLayout timeRow=new LinearLayout(this);
        timeRow.setGravity(Gravity.CENTER_VERTICAL);
        timeRow.addView(timeText,new LinearLayout.LayoutParams(0,-2,1f));
        timeRow.addView(timeValue,lp(76,48,0,0,0,0));
        timeRow.addView(chevron,lp(24,48,0,0,0,0));

        String initialBannerText="Мы напомним о занятии в "+reminderTimes.get(0)+".";
        LinearLayout hintRow=new LinearLayout(this);
        hintRow.setGravity(Gravity.CENTER_VERTICAL);
        TextView hintIcon=text("✦",21,accent,true);
        hintIcon.setGravity(Gravity.CENTER);
        hintRow.addView(hintIcon,lp(30,34,2,0,9,0));
        TextView hintText=text(initialBannerText,13,muted,false);
        hintText.setMaxLines(2);
        hintRow.addView(hintText,new LinearLayout.LayoutParams(0,-2,1f));

        View.OnClickListener chooseTime=v->{
            Calendar now=Calendar.getInstance(AppTime.zone());
            int h=20,m=0;
            try{String[] p=reminderTimes.get(0).split(":");h=Integer.parseInt(p[0]);m=Integer.parseInt(p[1]);}catch(Exception ignored){}
            new TimePickerDialog(dialogContext(),(picker,hour,minute)->{
                String value=String.format(Locale.US,"%02d:%02d",hour,minute);
                reminderTimes.clear();
                reminderTimes.add(value);
                timeValue.setText(value);
                hintText.setText("Мы напомним о занятии в "+value+".");
            },h,m,true).show();
        };
        timeRow.setOnClickListener(chooseTime);
        timeValue.setOnClickListener(chooseTime);
        chevron.setOnClickListener(chooseTime);
        dailyCard.addView(timeRow,lp(-1,-2,0,0,0,12));
        View sep2=new View(this);
        sep2.setBackgroundColor(separator);
        dailyCard.addView(sep2,lp(-1,1,0,0,0,10));

        TextView repeatTitle=text("Повтор",16,ink,true);
        TextView repeatSub=text("Дни, в которые приходит напоминание",12,muted,false);
        dailyCard.addView(repeatTitle,lp(-1,-2,0,0,0,2));
        dailyCard.addView(repeatSub,lp(-1,-2,0,0,0,9));
        Set<String> selected=new TreeSet<>(selectedDays());
        final Runnable[] refreshDaysRef=new Runnable[1];
        LinearLayout presets=new LinearLayout(this);
        presets.setGravity(Gravity.CENTER_VERTICAL);
        presets.setOrientation(LinearLayout.HORIZONTAL);
        List<TextView> presetViews=new ArrayList<>();
        String[] presetNames={"Каждый день","Будни","Выходные"};
        Runnable refreshPresets=()->{
            for(int p=0;p<presetViews.size();p++){
                boolean active=p==0?selected.size()==7:p==1?selected.equals(new TreeSet<>(Arrays.asList("2","3","4","5","6"))):selected.equals(new TreeSet<>(Arrays.asList("1","7")));
                TextView chip=presetViews.get(p);
                chip.setTextColor(active?0xFFFFFFFF:accent);
                chip.setBackground(shape(active?accent:themeSurfaceColor(PALE),14,active?accent:blendColors(PALE,BG,0.22f)));
            }
        };
        for(int p=0;p<3;p++){
            final int preset=p;
            TextView chip=text(presetNames[p],11,accent,true);
            chip.setGravity(Gravity.CENTER);
            chip.setSingleLine(true);
            chip.setIncludeFontPadding(false);
            chip.setPadding(dp(4),0,dp(4),0);
            chip.setOnClickListener(v->{
                selected.clear();
                if(preset==0){for(int d=1;d<=7;d++)selected.add(String.valueOf(d));}
                else if(preset==1){for(int d=2;d<=6;d++)selected.add(String.valueOf(d));}
                else {selected.add("1");selected.add("7");}
                if(refreshDaysRef[0]!=null)refreshDaysRef[0].run();
                refreshPresets.run();
            });
            presetViews.add(chip);
            LinearLayout.LayoutParams pp=new LinearLayout.LayoutParams(0,dp(38),1f);
            pp.setMargins(dp(3),0,dp(3),0);
            presets.addView(chip,pp);
        }
        TextView quickTitle=text("БЫСТРЫЙ ВЫБОР",10,muted,true);
        quickTitle.setLetterSpacing(0.08f);
        quickTitle.setPadding(dp(2),0,0,0);
        String[] labels={"Пн","Вт","Ср","Чт","Пт","Сб","Вс"};
        int[] dayIds={2,3,4,5,6,7,1};
        LinearLayout days=new LinearLayout(this);
        days.setGravity(Gravity.CENTER);
        days.setOrientation(LinearLayout.HORIZONTAL);
        List<TextView> dayViews=new ArrayList<>();
        Runnable refreshDays=()->{
            for(int i=0;i<dayViews.size();i++){
                boolean on=selected.contains(String.valueOf(dayIds[i]));
                TextView b=dayViews.get(i);
                b.setTextColor(on?0xFFFFFFFF:accent);
                b.setBackground(shape(on?accent:themeSurfaceColor(PALE),40,on?accent:blendColors(PALE,BG,0.22f)));
            }
        };
        refreshDaysRef[0]=refreshDays;
        for(int i=0;i<7;i++){
            final int index=i;
            TextView day=text(labels[i],12,accent,true);
            day.setGravity(Gravity.CENTER);
            day.setIncludeFontPadding(false);
            day.setOnClickListener(v->{
                String key=String.valueOf(dayIds[index]);
                if(selected.contains(key))selected.remove(key);else selected.add(key);
                refreshDays.run();
            });
            dayViews.add(day);
            LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,dp(42),1f);
            p.setMargins(dp(2),0,dp(2),0);
            days.addView(day,p);
        }
        refreshDays.run();
        refreshPresets.run();
        dailyCard.addView(days,lp(-1,44,0,0,0,10));
        dailyCard.addView(quickTitle,lp(-1,-2,0,0,0,6));
        dailyCard.addView(presets,lp(-1,38,0,0,0,2));
        root.addView(dailyCard,lp(-1,-2,0,0,0,15));
        root.addView(hintRow,lp(-1,-2,3,0,0,18));

        Runnable updateReminderControls=()->{
            boolean active=dailySwitch.isChecked();
            float alpha=active?1f:0.38f;
            timeRow.setAlpha(alpha);
            timeRow.setEnabled(active);
            timeValue.setEnabled(active);
            chevron.setEnabled(active);
            repeatTitle.setAlpha(alpha);
            repeatSub.setAlpha(alpha);
            presets.setAlpha(alpha);
            presets.setEnabled(active);
            for(int i=0;i<presetViews.size();i++)presetViews.get(i).setEnabled(active);
            days.setAlpha(alpha);
            days.setEnabled(active);
            for(int i=0;i<dayViews.size();i++)dayViews.get(i).setEnabled(active);
            hintRow.setAlpha(active?1f:0.45f);
            hintText.setText(active?"Мы напомним о занятии в "+reminderTimes.get(0)+".":"Напоминания об учёбе отключены.");
        };
        dailySwitch.setOnCheckedChangeListener((button,checked)->{
            prefs.edit().putBoolean("notifications_enabled",checked).apply();
            scheduleReminders(this);
            updateReminderControls.run();
        });
        updateReminderControls.run();

        Button save=button("Сохранить",true);
        save.setBackground(shape(accent,18,0));
        save.setTextColor(0xFFFFFFFF);
        save.setOnClickListener(v->{
            Set<String> times=new TreeSet<>(reminderTimes);
            Set<String> daysSaved=new TreeSet<>(selected);
            SharedPreferences.Editor e=prefs.edit()
                .putStringSet("reminder_days",daysSaved)
                .putStringSet("reminder_times",times);
            for(int d=1;d<=7;d++)e.putBoolean("day_"+d,daysSaved.contains(String.valueOf(d)));
            e.apply();
            scheduleReminders(this);
            showAppMessage("Настройки уведомлений сохранены");
        });
        root.addView(save,lp(-1,50,0,0,0,12));
    }

    private void addNotificationOption(LinearLayout host,String title,String subtitle,String key,boolean defaultValue,int blue,int muted,int ink,int line){
        LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.CENTER_VERTICAL);row.setPadding(0,dp(11),0,dp(11));
        LinearLayout copy=new LinearLayout(this);copy.setOrientation(LinearLayout.VERTICAL);
        TextView heading=text(title,16,ink,true);TextView detail=text(subtitle,12,muted,false);detail.setMaxLines(2);
        copy.addView(heading,lp(-1,-2,0,0,0,4));copy.addView(detail,lp(-1,-2,0,0,0,0));
        android.widget.Switch toggle=new android.widget.Switch(this);toggle.setChecked(prefs.getBoolean(key,defaultValue));
        if(Build.VERSION.SDK_INT>=21){toggle.setThumbTintList(new android.content.res.ColorStateList(new int[][]{new int[]{android.R.attr.state_checked},new int[]{}},new int[]{blue,0xFFE3E7EE}));toggle.setTrackTintList(new android.content.res.ColorStateList(new int[][]{new int[]{android.R.attr.state_checked},new int[]{}},new int[]{0xFF9CC7FF,0xFFD7DCE5}));}
        toggle.setOnCheckedChangeListener((button,checked)->prefs.edit().putBoolean(key,checked).apply());
        row.addView(copy,new LinearLayout.LayoutParams(0,-2,1f));row.addView(toggle,lp(58,42,8,0,0,0));host.addView(row,lp(-1,-2,0,0,0,0));
    }

    private void editReminderTime(String oldTime,Runnable refresh){
        try{String[] p=oldTime.split(":");int h=Integer.parseInt(p[0]),m=Integer.parseInt(p[1]);
            new TimePickerDialog(dialogContext(),(picker,hour,minute)->{String value=String.format(Locale.US,"%02d:%02d",hour,minute);
                if(!oldTime.equals(value)&&reminderTimes.contains(value)){showAppMessage("Такое время уже добавлено");return;}
                int index=reminderTimes.indexOf(oldTime);if(index>=0){reminderTimes.set(index,value);java.util.Collections.sort(reminderTimes);refresh.run();}
            },h,m,true).show();
        }catch(Exception ignored){showAppWarning("Не удалось изменить время");}
    }

    private void backHome() { /* Нижние кнопки возврата убраны по запросу. */ }
    private void ritualTile(LinearLayout row, String icon, String title, String subtitle, OnAction run) {
            LinearLayout tile = card();
            tile.setOrientation(LinearLayout.VERTICAL);
            tile.setGravity(Gravity.CENTER_VERTICAL);
            tile.setPadding(dp(9), dp(8), dp(8), dp(7));
            TextView symbol = text(icon, 24, PINK, true);
            symbol.setGravity(Gravity.CENTER);
            symbol.setIncludeFontPadding(false);
            symbol.setBackground(shape(PALE, 15, 0));
            tile.addView(symbol, lp(32, 32, 0, 0, 0, 5));
            TextView heading = text(title, 15, DARK, true);
            heading.setMaxLines(2);
            tile.addView(heading, lp(-1, -2, 0, 0, 0, 4));
            TextView detail = text(subtitle, 12, MUTED, false);
            detail.setMaxLines(2);
            tile.addView(detail, lp(-1, -2, 0, 0, 0, 0));
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, dp(106), 1f);
            p.setMargins(dp(3), 0, dp(3), 0);
            row.addView(tile, p);
            tile.setContentDescription(title + ". " + subtitle);
            tile.setFocusable(true);
            tile.setOnClickListener(v -> {
                symbol.animate().scaleX(1.08f).scaleY(1.08f).setDuration(140)
                    .withEndAction(() -> symbol.animate().scaleX(1f).scaleY(1f).setDuration(140).start()).start();
                tile.animate().scaleX(0.97f).scaleY(0.97f).alpha(0.88f).setDuration(110)
                    .withEndAction(() -> { tile.animate().scaleX(1f).scaleY(1f).alpha(1f).setDuration(160).start(); run.go(); }).start();
            });
        }

    private void animateLessonTap(View view,Runnable action) {
        if(prefs!=null&&prefs.getBoolean("reduce_motion",false)){action.run();return;}
        view.animate().cancel();
        view.setLayerType(View.LAYER_TYPE_HARDWARE,null);
        view.animate().scaleX(0.965f).scaleY(0.965f).alpha(0.72f).setDuration(90).setInterpolator(new android.view.animation.DecelerateInterpolator()).withEndAction(()->
            view.animate().scaleX(1f).scaleY(1f).alpha(1f).setDuration(150).setInterpolator(new android.view.animation.OvershootInterpolator(1.15f)).withEndAction(()->{view.setLayerType(View.LAYER_TYPE_NONE,null);action.run();}).start()
        ).start();
    }
    /** Spring-based press feedback dedicated to the compact home quick-access tiles. */
    private void animateQuickAccessTap(View tile,Runnable action) {
        // Start a tiny spring press feedback, but never wait for it before navigation.
        if(prefs!=null&&prefs.getBoolean("reduce_motion",false)){action.run();return;}
        tile.animate().cancel();
        tile.setLayerType(View.LAYER_TYPE_HARDWARE,null);
        tile.setScaleX(0.95f);
        tile.setScaleY(0.95f);
        SpringAnimation scaleX=new SpringAnimation(tile,DynamicAnimation.SCALE_X,1f);
        SpringAnimation scaleY=new SpringAnimation(tile,DynamicAnimation.SCALE_Y,1f);
        scaleX.getSpring().setStiffness(SpringForce.STIFFNESS_HIGH)
            .setDampingRatio(SpringForce.DAMPING_RATIO_NO_BOUNCY);
        scaleY.getSpring().setStiffness(SpringForce.STIFFNESS_HIGH)
            .setDampingRatio(SpringForce.DAMPING_RATIO_NO_BOUNCY);
        scaleX.addEndListener((animation,canceled,value,velocity)->tile.setLayerType(View.LAYER_TYPE_NONE,null));
        scaleX.start();
        scaleY.start();
        action.run();
    }

    private void actionRegular(String title, String sub, OnAction run) {
        LinearLayout c = new LinearLayout(this); c.setOrientation(LinearLayout.HORIZONTAL); c.setGravity(Gravity.CENTER_VERTICAL); c.setPadding(dp(16), dp(14), dp(14), dp(14));
        ThemePalette actionPalette = ThemePalette.resolve(this,prefs);
        GradientDrawable actionGlass = (GradientDrawable) homePanel(actionPalette.accent,24,
                actionPalette.dark ? 0.10f : 0.045f);
        if (Build.VERSION.SDK_INT >= 21) {
            c.setBackground(new android.graphics.drawable.RippleDrawable(
                    android.content.res.ColorStateList.valueOf(0x1E000000 | (actionPalette.accent & 0x00FFFFFF)),
                    actionGlass, shape(actionPalette.surface,24,0)));
            c.setElevation(dp(2));
            c.setClipToOutline(true);
        } else {
            c.setBackground(actionGlass);
        }
        LinearLayout words = new LinearLayout(this); words.setOrientation(LinearLayout.VERTICAL);
        TextView heading = text(title, 17, DARK, false);
        if (title.startsWith("РАЗДЕЛ ")) {
            android.text.SpannableString styled = new android.text.SpannableString(title);
            styled.setSpan(new android.text.style.StyleSpan(Typeface.BOLD), 0, 6, android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            heading.setText(styled);
        }
        words.addView(heading, lp(-1, -2, 0, 0, 0, 4));
        TextView detail = text(sub, 13, MUTED, false); words.addView(detail, lp(-1, -2, 0, 0, 0, 0));
        c.addView(words, new LinearLayout.LayoutParams(0, -2, 1f));
        TextView arrow = text("›", 28, actionPalette.accent, false); arrow.setGravity(Gravity.CENTER); c.addView(arrow, lp(24, 34, 8, 0, 0, 0));
        c.setOnClickListener(v -> animateLessonTap(c,run::go));
        root.addView(c, lp(-1, -2, 0, 0, 0, 9));
    }

    private LinearLayout action(String title, String sub, OnAction run) {
        LinearLayout c = new LinearLayout(this); c.setOrientation(LinearLayout.HORIZONTAL); c.setGravity(Gravity.CENTER_VERTICAL); c.setPadding(dp(16), dp(14), dp(14), dp(14));
        c.setBackground(homePanel(ThemePalette.resolve(this,prefs).accent, 24,
                isDarkAppearance() ? 0.085f : 0.045f));
        c.setElevation(dp(1));
        LinearLayout words = new LinearLayout(this); words.setOrientation(LinearLayout.VERTICAL); words.setGravity(Gravity.CENTER_VERTICAL);
        TextView heading = text(title, 17, DARK, true); heading.setMaxLines(2); words.addView(heading, lp(-1, -2, 0, 0, 0, 4));
        TextView detail = text(sub, 13, MUTED, false); detail.setMaxLines(2); words.addView(detail, lp(-1, -2, 0, 0, 0, 0));
        c.addView(words, new LinearLayout.LayoutParams(0, -2, 1f));
        TextView arrow = text("›", 28, PINK, false); arrow.setGravity(Gravity.CENTER); c.addView(arrow, lp(24, 34, 8, 0, 0, 0));
        c.setOnClickListener(v -> { c.animate().scaleX(0.985f).scaleY(0.985f).setDuration(100).withEndAction(() -> { c.animate().scaleX(1f).scaleY(1f).setDuration(150).start(); run.go(); }).start(); });
        c.setContentDescription(title + ". " + sub);
        c.setFocusable(true);
        c.setMinimumHeight(dp(48));
        root.addView(c, lp(-1, -2, 0, 0, 0, 9));
        return c;
    }
    private String selectedFontFamily(){
        String key=prefs==null?"sans":prefs.getString("app_font","sans");
        if("rounded".equals(key))return "sans-serif-rounded";
        if("serif".equals(key))return "serif";
        if("mono".equals(key))return "monospace";
        if("condensed".equals(key))return "sans-serif-condensed";
        if("medium".equals(key))return "sans-serif-medium";
        return "sans-serif";
    }
    private void installThemeFontListener(android.view.ViewGroup group){
        group.setOnHierarchyChangeListener(new android.view.ViewGroup.OnHierarchyChangeListener(){
            public void onChildViewAdded(android.view.View parent,android.view.View child){applyThemeFont(child);}
            public void onChildViewRemoved(android.view.View parent,android.view.View child){}
        });
        for(int i=0;i<group.getChildCount();i++)applyThemeFont(group.getChildAt(i));
    }
    private int themeSurfaceColor(int color){
        double luminance=(0.2126*Color.red(color)+0.7152*Color.green(color)+0.0722*Color.blue(color))/255.0;
        if(color==Color.WHITE||luminance>0.78)return blendColors(PALE,BG,0.28f);
        return color;
    }
    private void applyThemeFont(View view){
        android.graphics.drawable.Drawable background=view.getBackground();
        if(Build.VERSION.SDK_INT>=24 && background instanceof android.graphics.drawable.GradientDrawable){
            android.graphics.drawable.GradientDrawable gd=(android.graphics.drawable.GradientDrawable)background;
            android.content.res.ColorStateList fill=gd.getColor();
            if(fill!=null){int old=fill.getDefaultColor();int mapped=themeSurfaceColor(old);if(mapped!=old)gd.setColor(mapped);else if(isThemeAccentColor(old))gd.setColor(PINK);}
        }
        if(view instanceof TextView){
            TextView t=(TextView)view;boolean bold=t.getTypeface()!=null&&t.getTypeface().isBold();
            t.setTypeface(Typeface.create(selectedFontFamily(),bold?Typeface.BOLD:Typeface.NORMAL));
            int c=t.getCurrentTextColor();
            if(isThemeAccentColor(c))t.setTextColor(PINK);
            else if(isThemeTextColor(c))t.setTextColor(DARK);
            else if(isThemeMutedColor(c))t.setTextColor(MUTED);
        }
        if(view instanceof android.widget.ProgressBar&&Build.VERSION.SDK_INT>=21){
            android.widget.ProgressBar bar=(android.widget.ProgressBar)view;
            bar.setProgressTintList(android.content.res.ColorStateList.valueOf(PINK));
            bar.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(isDarkAppearance()?0xFF49404B:PALE));
            if(view instanceof android.widget.SeekBar)((android.widget.SeekBar)view).setThumbTintList(android.content.res.ColorStateList.valueOf(PINK));
        }
        if(view instanceof CheckBox&&Build.VERSION.SDK_INT>=21&&!("round_checkbox".equals(view.getTag())))((CheckBox)view).setButtonTintList(android.content.res.ColorStateList.valueOf(PINK));
        if(view instanceof android.view.ViewGroup)installThemeFontListener((android.view.ViewGroup)view);
    }
    private boolean isThemeAccentColor(int c){
        return c==0xFFC97891||c==0xFFD96C91||c==0xFF397DB5||c==0xFF245B91||
                c==0xFF8979B8||c==0xFF659B86||c==0xFF5D91B5||c==0xFFD88968||
                c==0xFFC49318||c==0xFF8B6046||c==0xFFD6B36A||c==0xFFB32635||
                c==0xFF76502F||c==0xFFD9C19A||c==0xFFE39AB5;
    }
    private boolean isThemeTextColor(int c){
        return c==0xFF3F3439||c==0xFF3A3036||c==0xFF382F34||c==0xFF49382E||
                c==0xFF303844||c==0xFF34443D||c==0xFF393448||c==0xFF304656||
                c==0xFF513D34||c==0xFF4B2026||c==0xFF3B281C||c==0xFF49340B;
    }
    private boolean isThemeMutedColor(int c){
        return c==0xFF75666D||c==0xFF6F6684||c==0xFF796657||c==0xFF87919E||
                c==0xFF84958C||c==0xFF8E879E||c==0xFF8199A8||c==0xFFA88D80||
                c==0xFF9D777B||c==0xFF60786B||c==0xFF5E788A||c==0xFF856C60||
                c==0xFF81595E||c==0xFF76604A||c==0xFF795B1E;
    }
    private boolean isDarkAppearance(){return ThemePalette.resolve(this,prefs).dark;}
    private LinearLayout card() {
        LinearLayout l=new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(dp(18),dp(16),dp(18),dp(16));
        ThemePalette palette=ThemePalette.resolve(this,prefs);
        GradientDrawable bg=(GradientDrawable)homePanel(palette.accent,24,palette.dark?0.105f:0.052f);
        if(Build.VERSION.SDK_INT>=21)l.setBackground(new android.graphics.drawable.RippleDrawable(
                android.content.res.ColorStateList.valueOf(0x1E000000|(palette.accent&0x00FFFFFF)),
                bg,shape(palette.surface,24,0)));
        else l.setBackground(bg);
        l.setElevation(dp(4));l.setClipToOutline(Build.VERSION.SDK_INT>=21);
        if (Build.VERSION.SDK_INT >= 28) {
            l.setOutlineAmbientShadowColor(0x332E2448);
            l.setOutlineSpotShadowColor(0x442E2448);
        }l.setFocusable(false);
        return l;
    }
    private void addText(LinearLayout parent, String value, int size, int color, boolean bold) { TextView t = text(value, size, color, bold); parent.addView(t, lp(-1, -2, 0, 0, 0, 5)); }
    private TextView text(String value, int size, int color, boolean bold) {
        if(isThemeAccentColor(color))color=PINK;
        else if(isThemeTextColor(color))color=DARK;
        else if(isThemeMutedColor(color))color=MUTED;
        if(color==PINK||color==MUTED)color=accessibleTextColor(color,BG,4.5);
        value=profileDecorations(translate(value)); TextView t = new TextView(this); t.setText(value); float scale=effectiveTextScale(); t.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,Math.max(8f,size*scale)*getResources().getDisplayMetrics().density); t.setTextColor(color); t.setTypeface(Typeface.create(selectedFontFamily(),bold?Typeface.BOLD:Typeface.NORMAL)); t.setGravity(Gravity.CENTER_VERTICAL); t.setIncludeFontPadding(false); return t; }
    private void applyPressFeedback(View view) {
        if(prefs!=null&&prefs.getBoolean("reduce_motion",false))return;
        view.setOnTouchListener((v,event)->{
            if(event.getAction()==android.view.MotionEvent.ACTION_DOWN){
                if(prefs==null||prefs.getBoolean("haptics_enabled",true))v.performHapticFeedback(android.view.HapticFeedbackConstants.VIRTUAL_KEY);
                v.animate().scaleX(.97f).scaleY(.97f).setDuration(85).setInterpolator(new android.view.animation.DecelerateInterpolator()).start();
            }else if(event.getAction()==android.view.MotionEvent.ACTION_UP||event.getAction()==android.view.MotionEvent.ACTION_CANCEL){
                v.animate().scaleX(1f).scaleY(1f).setDuration(145).setInterpolator(new android.view.animation.OvershootInterpolator(1.15f)).start();
            }
            return false;
        });
    }
    private void animateNumber(TextView view,int target,String suffix) {
        if(prefs.getBoolean("reduce_motion",false)){view.setText(Math.max(0,target)+suffix);return;}
        android.animation.ValueAnimator animator=android.animation.ValueAnimator.ofInt(0,Math.max(0,target));
        animator.setDuration(720);animator.setInterpolator(new android.view.animation.DecelerateInterpolator());
        animator.addUpdateListener(a->view.setText(a.getAnimatedValue()+suffix));animator.start();
    }
    private void animateProgress(ProgressBar bar,int target) {
        if(prefs.getBoolean("reduce_motion",false)){bar.setProgress(Math.max(0,target));return;}
        bar.setProgress(0);android.animation.ObjectAnimator.ofInt(bar,"progress",0,Math.max(0,target)).setDuration(850).start();
    }
    private void animateHomeCascade() {
        if(root==null||prefs.getBoolean("reduce_motion",false))return;
        for(int i=0;i<root.getChildCount();i++){View child=root.getChildAt(i);child.setAlpha(0f);child.setTranslationY(dp(12));child.animate().alpha(1f).translationY(0f).setStartDelay(i*40L).setDuration(300).setInterpolator(new android.view.animation.DecelerateInterpolator()).start();}
    }
    private void haptic(View view, boolean success) {
        if(view!=null && prefs!=null && prefs.getBoolean("haptics_enabled",true)) view.performHapticFeedback(success?android.view.HapticFeedbackConstants.CONFIRM:android.view.HapticFeedbackConstants.REJECT);
    }
    private void celebrate() {
        if(root==null||prefs.getBoolean("reduce_motion",false)||!prefs.getBoolean("celebrations_enabled",true))return;
        final CelebrationView fx=new CelebrationView(this);
        root.getOverlay().add(fx);fx.layout(0,0,root.getWidth(),root.getHeight());
        android.animation.ValueAnimator animator=android.animation.ValueAnimator.ofFloat(0f,1f);
        animator.setDuration(1250);
        animator.addUpdateListener(a->{fx.progress=(float)a.getAnimatedValue();fx.invalidate();});
        animator.addListener(new android.animation.AnimatorListenerAdapter(){@Override public void onAnimationEnd(android.animation.Animator a){if(root!=null)root.getOverlay().remove(fx);}});
        animator.start();
    }
    private class CelebrationView extends View {
        float progress=0f; final android.graphics.Paint paint=new android.graphics.Paint(3);
        final float[] x=new float[34],y=new float[34],speed=new float[34],size=new float[34],rotation=new float[34];
        final int[] colors={0xFFFF8FB1,0xFFFFC66D,0xFFB7DCA5,0xFFC7A4E8,0xFFFFD9E4};
        CelebrationView(android.content.Context c){super(c);java.util.Random r=new java.util.Random();for(int i=0;i<x.length;i++){x[i]=r.nextFloat();y[i]=-.12f-r.nextFloat()*.7f;speed[i]=.55f+r.nextFloat()*.9f;size[i]=dp(3+r.nextInt(4));rotation[i]=r.nextFloat()*360f;}}
        @Override protected void onDraw(android.graphics.Canvas canvas){super.onDraw(canvas);float w=getWidth(),h=getHeight();for(int i=0;i<x.length;i++){float yy=(y[i]+progress*speed[i]*1.5f)*h;if(yy<0||yy>h)continue;canvas.save();canvas.rotate(rotation[i]+progress*360f,x[i]*w,yy);paint.setColor(colors[i%colors.length]);paint.setStyle(android.graphics.Paint.Style.FILL);canvas.drawOval(x[i]*w-size[i],yy-size[i]*1.5f,x[i]*w+size[i],yy+size[i]*1.5f,paint);canvas.restore();}}
    }
    private TextView textFixed(String value,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(profileDecorations(translate(value)));t.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,size*effectiveTextScale()*getResources().getDisplayMetrics().density);if(isThemeAccentColor(color))color=PINK;else if(isThemeTextColor(color))color=DARK;else if(isThemeMutedColor(color))color=MUTED;t.setTextColor(color);t.setTypeface(Typeface.create(selectedFontFamily(),bold?Typeface.BOLD:Typeface.NORMAL));t.setGravity(Gravity.CENTER_VERTICAL);return t;}
    private Button button(String label, boolean primary) {
        label=profileDecorations(translate(label));
        Button b = new Button(this);
        float scale=effectiveTextScale();
        float density=getResources().getDisplayMetrics().density;
        b.setText(label);
        b.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,13.5f*scale*density);
        b.setTypeface(Typeface.create(selectedFontFamily(), Typeface.BOLD));
        b.setAllCaps(false);
        b.setLetterSpacing(0.005f);
        b.setMinWidth(0);
        b.setMinimumWidth(0);
        b.setMinHeight(dp(42));
        b.setPadding(dp(8), dp(5), dp(8), dp(5));
        b.setGravity(Gravity.CENTER);
        b.setIncludeFontPadding(false);
        b.setMaxLines(2);
        b.setEllipsize(android.text.TextUtils.TruncateAt.END);
        if (Build.VERSION.SDK_INT >= 26) {
            float minSize = Math.max(10f, 10.5f*scale)*density;
            float maxSize = Math.max(minSize, 14f*scale*density);
            b.setAutoSizeTextTypeUniformWithConfiguration(
                    Math.round(minSize), Math.round(maxSize), 1,
                    android.util.TypedValue.COMPLEX_UNIT_PX);
        }
        int accent=PINK;
        int accentDeep=adjustColor(accent,0.78f);
        int outline=blendColors(accent,BG,isDarkAppearance()?0.38f:0.62f);
        b.setElevation(primary ? dp(2) : 0);
        b.setTextColor(primary ? onAccentTextColorForGradient(isDarkAppearance()?0xFF3A3343:adjustColor(accent,0.92f),isDarkAppearance()?0xFF292530:accentDeep) : (isDarkAppearance()?DARK:accentDeep));
        android.graphics.drawable.Drawable bg;
        if(primary){
            GradientDrawable gradient=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                    isDarkAppearance()?new int[]{0xFF3A3343,0xFF292530}:new int[]{adjustColor(accent,0.92f),accentDeep});
            gradient.setCornerRadius(dp(14));
            gradient.setStroke(isDarkAppearance()?dp(1):dp(0),isDarkAppearance()?blendColors(accent,0xFF292530,0.55f):accentDeep);
            bg=gradient;
        }else{
            GradientDrawable inactive=new GradientDrawable();
            inactive.setColor(isDarkAppearance()?0xFF25212B:0xBFFFFFFF);
            inactive.setCornerRadius(dp(14));
            inactive.setStroke(dp(1),isDarkAppearance()?0xFF4B4558:0xFFE7E3F0);
            bg=inactive;
        }
        if(Build.VERSION.SDK_INT>=21){
            GradientDrawable mask=shape(0xFFFFFFFF,14,0);
            b.setBackground(new android.graphics.drawable.RippleDrawable(
                    android.content.res.ColorStateList.valueOf((0x33000000 | (PINK & 0x00FFFFFF))),bg,mask));
        } else b.setBackground(bg);
        applyPressFeedback(b);
        return b;
    }
    private int onAccentTextColor(){return ON_ACCENT;}
    private int onAccentTextColor(int background){
        return ThemePalette.contrastRatio(0xFFFFFFFF,background)>=ThemePalette.contrastRatio(0xFF111111,background)?0xFFFFFFFF:0xFF111111;
    }
    private int onAccentTextColorForGradient(int first,int second){
        int white=0xFFFFFFFF,black=0xFF111111;
        double whiteMin=Math.min(contrastRatio(white,first),contrastRatio(white,second));
        double blackMin=Math.min(contrastRatio(black,first),contrastRatio(black,second));
        return whiteMin>=blackMin?white:black;
    }
    private int accessibleTextColor(int foreground,int background,double minimum){
        if(contrastRatio(foreground,background)>=minimum)return foreground;
        int black=0xFF111111,white=0xFFFFFFFF;
        int target=contrastRatio(black,background)>=contrastRatio(white,background)?black:white;
        int low=0,high=100;
        for(int i=0;i<8;i++){int mid=(low+high)/2;int candidate=blendColors(foreground,target,mid/100f);if(contrastRatio(candidate,background)>=minimum)high=mid;else low=mid+1;}
        return blendColors(foreground,target,high/100f);
    }
    private double contrastRatio(int first,int second){
        double a=relativeLuminance(first),b=relativeLuminance(second);
        return (Math.max(a,b)+0.05)/(Math.min(a,b)+0.05);
    }
    private double relativeLuminance(int color){
        double r=Color.red(color)/255.0,g=Color.green(color)/255.0,b=Color.blue(color)/255.0;
        r=r<=0.04045?r/12.92:Math.pow((r+0.055)/1.055,2.4);
        g=g<=0.04045?g/12.92:Math.pow((g+0.055)/1.055,2.4);
        b=b<=0.04045?b/12.92:Math.pow((b+0.055)/1.055,2.4);
        return 0.2126*r+0.7152*g+0.0722*b;
    }
    private int adjustColor(int color,float factor){
        return Color.rgb(Math.min(255,Math.round(Color.red(color)*factor)),
                Math.min(255,Math.round(Color.green(color)*factor)),
                Math.min(255,Math.round(Color.blue(color)*factor)));
    }
    private int blendColors(int foreground,int background,float backgroundWeight){
        float w=Math.max(0f,Math.min(1f,backgroundWeight));
        return Color.rgb(Math.round(Color.red(foreground)*(1-w)+Color.red(background)*w),
                Math.round(Color.green(foreground)*(1-w)+Color.green(background)*w),
                Math.round(Color.blue(foreground)*(1-w)+Color.blue(background)*w));
    }
    private android.graphics.drawable.Drawable settingsIcon(int type) {
        final int color=PINK;
        return new android.graphics.drawable.Drawable() {
            private final android.graphics.Paint paint=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
            @Override public void draw(android.graphics.Canvas canvas) {
                android.graphics.Rect b=getBounds();
                canvas.save();
                canvas.translate(b.left,b.top);
                float sx=b.width()/24f, sy=b.height()/24f;
                canvas.scale(sx,sy);
                paint.setColor(color);paint.setStyle(android.graphics.Paint.Style.STROKE);
                paint.setStrokeWidth(1.8f);paint.setStrokeCap(android.graphics.Paint.Cap.ROUND);
                paint.setStrokeJoin(android.graphics.Paint.Join.ROUND);
                android.graphics.Path path=new android.graphics.Path();
                if(type==0){
                    path.moveTo(12,3.2f);path.cubicTo(6.8f,3.2f,3,7.1f,3,12);
                    path.cubicTo(3,17.2f,6.8f,21,12,21);
                    path.cubicTo(14.1f,21,15.2f,19.4f,14.1f,17.8f);
                    path.cubicTo(13.1f,16.3f,14.2f,14.8f,16,14.8f);
                    path.lineTo(18.1f,14.8f);path.cubicTo(20,14.8f,21,13.5f,21,11.7f);
                    path.cubicTo(21,6.8f,17,3.2f,12,3.2f);canvas.drawPath(path,paint);
                    paint.setStyle(android.graphics.Paint.Style.FILL);
                    canvas.drawCircle(8,9,1.15f,paint);canvas.drawCircle(12,7.2f,1.15f,paint);
                    canvas.drawCircle(16,9,1.15f,paint);
                }else if(type==1){
                    path.moveTo(3,5);path.lineTo(21,5);path.lineTo(21,19);path.lineTo(3,19);path.close();
                    canvas.drawPath(path,paint);path.reset();path.moveTo(7,15);path.lineTo(10,11.5f);path.lineTo(13,14);path.lineTo(15,12);path.lineTo(18,15);canvas.drawPath(path,paint);
                    path.reset();path.moveTo(17,2);path.lineTo(17,8);path.moveTo(14,5);path.lineTo(20,5);canvas.drawPath(path,paint);
                }else{
                    path.moveTo(4,6);path.lineTo(20,6);path.moveTo(9,6);path.lineTo(9,3.5f);path.lineTo(15,3.5f);path.lineTo(15,6);
                    path.moveTo(6.5f,6);path.lineTo(7.5f,20);path.lineTo(16.5f,20);path.lineTo(17.5f,6);
                    path.moveTo(10,9);path.lineTo(10.5f,17);path.moveTo(14,9);path.lineTo(13.5f,17);canvas.drawPath(path,paint);
                }
                canvas.restore();
            }
            @Override public void setAlpha(int alpha) {}
            @Override public void setColorFilter(android.graphics.ColorFilter filter) {}
            @Override public int getOpacity(){return android.graphics.PixelFormat.TRANSLUCENT;}
        };
    }

    private String applyAddressStyle(String value){if(value==null||prefs==null||!"formal".equals(prefs.getString("address_style","you")))return value;String[][] pairs={{"Ты справляешься","Вы справляетесь"},{"ты справляешься","вы справляетесь"},{"Продолжай","Продолжайте"},{"продолжай","продолжайте"},{"Начни","Начните"},{"начни","начните"},{"Выбери","Выберите"},{"выбери","выберите"},{"Нажми","Нажмите"},{"нажми","нажмите"},{"Сохрани","Сохраните"},{"сохрани","сохраните"},{"Попробуй","Попробуйте"},{"попробуй","попробуйте"},{"Открой","Откройте"},{"открой","откройте"},{"Хочешь","Хотите"},{"хочешь","хотите"},{"Можешь","Можете"},{"можешь","можете"},{"Тебе","Вам"},{"тебе","вам"},{"Тебя","Вас"},{"тебя","вас"},{"Твой","Ваш"},{"твой","ваш"},{"Твоя","Ваша"},{"твоя","ваша"},{"Твоё","Ваше"},{"твоё","ваше"},{"Твои","Ваши"},{"твои","ваши"},{"готова","готовы"},{"готов","готовы"},{"рада","рады"},{"позанималась","позанимались"},{"позанимался","позанимались"}};for(String[] pair:pairs)value=value.replace(pair[0],pair[1]);value=value.replaceAll("(?<![\\p{L}])Ты(?![\\p{L}])","Вы").replaceAll("(?<![\\p{L}])ты(?![\\p{L}])","вы");return value;}
    private String translate(String value){
        String lang=prefs==null?"ru":prefs.getString("app_language","ru");if(value==null)return null;if("ru".equals(lang))return applyAddressStyle(value);
        String[][] pairs={
            {"ОБНОВЛЕНИЕ ПРИЛОЖЕНИЯ","APP UPDATES","YENİLƏNMƏLƏR"},
            {"Установленная версия: ","Installed version: ","Quraşdırılmış versiya: "},
            {"Проверяй наличие новых возможностей и исправлений.","Check for new features and fixes.","Yeni funksiyaları və düzəlişləri yoxla."},
            {"Проверить обновления","Check for updates","Yeniləmələri yoxla"},
            {"Сортировка предметов","Sort subjects","Fənləri çeşidlə"},
            {"Предыдущий месяц","Previous month","Əvvəlki ay"},
            {"Следующий месяц","Next month","Növbəti ay"},
            {"Уменьшить время учёбы","Decrease study time","Dərs vaxtını azalt"},
            {"Увеличить время учёбы","Increase study time","Dərs vaxtını artır"},
            {"Уменьшить время перерыва","Decrease break time","Fasilə vaxtını azalt"},
            {"Увеличить время перерыва","Increase break time","Fasilə vaxtını artır"},
            {"Очистить поиск","Clear search","Axtarışı təmizlə"},
            {"Добавить эмодзи к теме","Add an emoji to the topic","Mövzuya emoji əlavə et"},
            {"Изменить время напоминания","Edit reminder time","Xatırlatma vaxtını dəyiş"},
            {"Удалить время напоминания","Remove reminder time","Xatırlatma vaxtını sil"},
            {"Настройки ⚙","Settings ⚙","Parametrlər ⚙"},{"Настрой приложение под себя","Make the app yours","Tətbiqi özünə uyğunlaşdır"},
            {"Главная","Home","Ana səhifə"},{"Уроки","Lessons","Dərslər"},{"Прогресс","Progress","İrəliləyiş"},{"Экзамен","Exam","İmtahan"},{"Дневник","Diary","Gündəlik"},{"Таймер","Timer","Taymer"},
            {"Таймер фокуса","Focus timer","Fokus taymeri"},{"Настрой время и занимайся в своём ритме","Set your time and study at your own pace","Vaxtı seç və öz ritmində oxu"},
            {"ВРЕМЯ УЧЁБЫ","STUDY TIME","DƏRS VAXTI"},{"ВРЕМЯ ПЕРЕРЫВА","BREAK TIME","FASİLƏ VAXTI"},{"минут","minutes","dəqiqə"},{"Начать","Start","Başla"},{"Продолжить","Resume","Davam et"},{"Пауза","Pause","Fasilə"},{"Сброс","Reset","Sıfırla"},
            {"Мой цветочек","My flower","Mənim çiçəyim"},{"Мой экзамен ✨","My exam ✨","Mənim imtahanım ✨"},{"Главная цель","Main goal","Əsas məqsəd"},{"ТВОЯ ЦЕЛЬ","YOUR GOAL","SƏNİN MƏQSƏDİN"},{"ГЛАВНАЯ ЦЕЛЬ","MAIN GOAL","ƏSAS MƏQSƏD"},{"ДНЕЙ ОСТАЛОСЬ","DAYS LEFT","QALAN GÜN"},{"СЕГОДНЯ","TODAY","BU GÜN"},{"Добавить цель","Add goal","Məqsəd əlavə et"},{"Изменить","Edit","Dəyiş"},{"Удалить","Delete","Sil"},{"Сохранить изменения","Save changes","Dəyişiklikləri saxla"},
            {"Добавить свой урок","Add a custom lesson","Öz dərsini əlavə et"},{"Добавить тему","Add topic","Mövzu əlavə et"},{"Новая тема","New topic","Yeni mövzu"},{"Название темы","Topic title","Mövzunun adı"},{"Создать урок","Create lesson","Dərs yarat"},{"Отмена","Cancel","Ləğv et"},{"Сохранить","Save","Yadda saxla"},
            {"Напоминания 🔔","Reminders 🔔","Xatırlatmalar 🔔"},{"Сохранить расписание","Save schedule","Cədvəli saxla"},{"Настроить дни и время","Set days and time","Günləri və vaxtı seç"},{"УВЕДОМЛЕНИЯ","NOTIFICATIONS","BİLDİRİŞLƏR"},
            {"Дневник успехов ♡","Success diary ♡","Uğur gündəliyi ♡"},{"Сохранить запись","Save entry","Qeydi saxla"},{"Сохранить имя","Save name","Adı yadda saxla"},{"ТЕМА ОФОРМЛЕНИЯ","APP THEME","TƏRTİBAT MÖVZUSU"},{"ЯЗЫК ПРИЛОЖЕНИЯ","APP LANGUAGE","TƏTBİQİN DİLİ"},
            {"Русский","Russian","Rus dili"},{"Выбери тему, которую хочешь изучить:","Choose a topic to study:","Öyrənmək istədiyin mövzunu seç:"},{"← К урокам","← Lessons","← Dərslərə"},{"← К разделам","← Sections","← Bölmələr"},{"← Главное меню","← Home","← Ana səhifə"},
            {"Полить цветочек","Water the flower","Çiçəyi sulamaq"},{"Уже полит сегодня ✓","Watered today ✓","Bu gün sulanıb ✓"},{"Сменить вид цветка","Change flower","Çiçəyi dəyiş"},{"УХОД ЗА ЦВЕТОЧКОМ","FLOWER CARE","ÇİÇƏYƏ QULLUQ"},
            {"СВОЙ ФОН","CUSTOM BACKGROUND","ÖZ FONUN"},{"Выбрать своё фото","Choose a photo","Şəkil seç"},{"Убрать своё фото","Remove photo","Şəkli sil"},{"ТВОЁ ИМЯ","YOUR NAME","SƏNİN ADIN"},
            {"Выбери настроение приложения","Choose your app mood","Tətbiqin görünüşünü seç"},
            {"КАК К ТЕБЕ ОБРАЩАТЬСЯ?","WHAT SHOULD WE CALL YOU?","SƏNƏ NECƏ MÜRACİƏT EDƏK?"},{"Выбери обращение","Choose how to address you","Müraciət formasını seç"},{"Установи любимое фото как нежный фон приложения","Set your favorite photo as the app background","Sevdiyin şəkli tətbiqin fonu et"},{"Выбери язык интерфейса","Choose interface language","İnterfeys dilini seç"},
            {"НАПОМИНАНИЯ","REMINDERS","XATIRLATMALAR"},{"ОТМЕТИТЬ ПРОГРЕСС","TRACK PROGRESS","İRƏLİLƏYİŞİ QEYD ET"},{"ГЛАВНЫЙ ЭКЗАМЕН","MAIN EXAM","ƏSAS İMTAHAN"},{"НАЗВАНИЕ ЦЕЛИ","GOAL NAME","MƏQSƏDİN ADI"},{"ДАТА","DATE","TARİX"},{"Пока нет целей","No goals yet","Hələ məqsəd yoxdur"},{"Добавь первую дату экзамена или важную цель.","Add your first exam date or goal.","İlk imtahan tarixini və ya məqsədini əlavə et."},
            {"МАЛЕНЬКАЯ ПОБЕДА СЕГОДНЯ","TODAY'S LITTLE WIN","BU GÜNÜN KİÇİK QƏLƏBƏSİ"},{"Здесь появятся твои маленькие победы","Your little wins will appear here","Kiçik qələbələrin burada görünəcək"},{"Сохрани первую запись — тебе будет приятно перечитать её позже.","Save your first entry — you'll enjoy reading it later.","İlk qeydi saxla — sonra oxumaq xoş olacaq."},
            {"Поливай цветочек раз в день. Вода появится только после нажатия.","Water your flower once a day. Water appears when you tap.","Çiçəyini gündə bir dəfə sulа. Su yalnız toxunduqda görünəcək."},{"Твой цветочек растёт в своём горшочке — так же, как твои маленькие победы ♡","Your flower grows in its pot, just like your little wins ♡","Çiçəyin dibçəkdə böyüyür, kiçik uğurların kimi ♡"},
            {"ДНИ НЕДЕЛИ","DAYS OF THE WEEK","HƏFTƏNİN GÜNLƏRİ"},{"ВРЕМЯ НАПОМИНАНИЙ","REMINDER TIMES","XATIRLATMA VAXTLARI"},{"Время не выбрано — напоминания выключены","No times selected — reminders are off","Vaxt seçilməyib — xatırlatmalar sönülüdür"},
            {"Сохраняй моменты, которыми ты гордишься","Save the moments you're proud of","Qürur duyduğun anları saxla"},{"Выбери главную цель и следи за оставшимися днями","Choose your main goal and track the days remaining","Əsas məqsədini seç və qalan günləri izlə"},{"Он растёт вместе с твоими учебными победами","It grows with your study achievements","O, dərs uğurlarınla birlikdə böyüyür"},
            {"Привет, ","Hello, ","Salam, "},{"Сегодня — хороший день, чтобы сделать маленький шаг к своей цели.","Today is a good day to take a small step toward your goal.","Bu gün məqsədinə doğru kiçik addım atmaq üçün yaxşı gündür."},
            {"ТВОЙ ПРОГРЕСС","YOUR PROGRESS","SƏNİN İRƏLİLƏYİŞİN"},{"Ты справляешься.\nПродолжай в своём темпе.","You're doing great.\nKeep going at your own pace.","Sən bacarırsan.\nÖz tempində davam et."},{"Каждое занятие — это забота о себе будущей.","Every study session is care for your future self.","Hər dərs gələcək özünə qayğıdır."},
            {"Выбери дни и время. Часовой пояс устройства.","Choose days and times. Time zone — Baku.","Günləri və vaxtı seç. Saat qurşağı — Bakı."},{"Сохраняй моменты, которыми ты гордишься","Save moments you're proud of","Qürur duyduğun anları saxla"},
            {"Как к тебе обращаться?","What should we call you?","Sənə necə müraciət edək?"},{"Например: Английский, История, Биология","For example: English, History, Biology","Məsələn: İngilis dili, Tarix, Biologiya"},{"Название урока","Lesson name","Dərsin adı"},{"Название темы","Topic name","Mövzunun adı"},{"Сегодня у меня получилось...","Today I managed to...","Bu gün bacardım ki..."},{"Например, экзамен по математике","For example, math exam","Məsələn, riyaziyyat imtahanı"},
            {"Всё нужное — в одном месте","Everything you need in one place","Lazım olan hər şey bir yerdə"},
            {"ПРОФИЛЬ","PROFILE","PROFİL"},{"ВНЕШНИЙ ВИД","APPEARANCE","GÖRÜNÜŞ"},{"Тема приложения","App theme","Tətbiqin mövzusu"},{"Нажми на палитру, чтобы сразу применить оформление.","Tap a palette to apply a look instantly.","Görünüşü tətbiq etmək üçün palitraya toxun."},
            {"Язык приложения","App language","Tətbiqin dili"},{"После выбора язык применяется ко всем экранам приложения.","The selected language is used throughout the app.","Seçilmiş dil tətbiqin bütün ekranlarında istifadə olunur."},
            {"ОТОБРАЖЕНИЕ ПРОГРЕССА","PROGRESS DISPLAY","İRƏLİLƏYİŞİN GÖRÜNÜŞÜ"},{"Выбери удобный формат отображения учебных результатов.","Choose how your study results are displayed.","Nəticələrin göstərilmə formasını seç."},{"С процентами","With percentages","Faizlərlə"},{"Полосы прогресса","Progress bars","İrəliləyiş zolaqları"},
            {"НАПОМИНАНИЯ","REMINDERS","XATIRLATMALAR"},{"Включить напоминания о занятиях","Enable study reminders","Dərs xatırlatmalarını aktiv et"},{"РЕЖИМ ФОКУСА","FOCUS MODE","FOKUS REJİMİ"},{"Временно отключает учебные напоминания.","Temporarily disables study reminders.","Dərs xatırlatmalarını müvəqqəti söndürür."},
            {"РЕЗЕРВНАЯ КОПИЯ","BACKUP","EHTİYAT NÜSXƏSİ"},{"Сохрани уроки, цели, дневник и прогресс в один файл.","Save lessons, goals, diary and progress in one file.","Dərsləri, məqsədləri, gündəliyi və irəliləyişi bir faylda saxla."},
            {"Атмосфера учёбы","Study atmosphere","Dərs atmosferi"},{"Выбери настроение — звук включится сразу","Choose a mood — sound starts immediately","Əhval seç — səs dərhal başlayacaq"},{"Мягкий дождливый настрой","Soft rainy ambience","Yumşaq yağış atmosferi"},{"Тёплая атмосфера кофейни","Cozy café ambience","Rahat kafe atmosferi"},{"Спокойствие и свежесть","Calm and freshness","Sakitlik və təravət"},{"Минимум отвлечений","Fewer distractions","Daha az diqqət yayındıran amil"},{"Нажми, чтобы включить","Tap to play","Başlatmaq üçün toxun"},{"Играет сейчас  •  ✓","Playing now  •  ✓","İndi səslənir  •  ✓"},{"Остановить звук","Stop sound","Səsi dayandır"},
            {"ДНИ НЕДЕЛИ","DAYS OF THE WEEK","HƏFTƏNİN GÜNLƏRİ"},{"ВРЕМЯ НАПОМИНАНИЙ","REMINDER TIMES","XATIRLATMA VAXTLARI"},{"Время не выбрано — напоминания выключены","No time selected — reminders are off","Vaxt seçilməyib — xatırlatmalar sönülüdür"},{"Сохранить расписание","Save schedule","Cədvəli yadda saxla"},
            {"Поиск уроков и тем","Search lessons and topics","Dərs və mövzu axtarışı"},
            {"Математика 📐","Mathematics 📐","Riyaziyyat 📐"},{"Все разделы и темы по математике","All math sections and topics","Riyaziyyatın bütün bölmələri və mövzuları"},
            {"Добавить свой урок","Add your own lesson","Öz dərsini əlavə et"},{"Создать урок","Create lesson","Dərs yarat"},{"Выбери предмет или создай свой урок","Choose a subject or create your own lesson","Fənn seç və ya öz dərsini yarat"},
            {"Как тебя называть?","What should we call you?","Sənə necə müraciət edək?"},
            {"Можно просто ник — имя можно изменить позже в настройках.","A nickname is fine — you can change it later in Settings.","Ləqəb də yaza bilərsən — sonra Parametrlərdə dəyişə bilərsən."},
            {"Выбери один вариант.","Choose one option.","Bir variant seç."},
            {"Выбери аватарку","Choose an avatar","Avatar seç"},
            {"Её можно будет поменять позже.","You can change it later.","Onu sonra dəyişə bilərsən."},
            {"Выбери тему приложения","Choose an app theme","Tətbiqin mövzusunu seç"},
            {"Можно выбрать светлое или тёмное оформление.","Choose a light or dark appearance.","Açıq və ya tünd görünüş seçə bilərsən."},
            {"Выбери цвет акцента","Choose an accent color","Vurğu rəngini seç"},
            {"Он сразу применяется к кнопкам и деталям.","It is applied to buttons and details immediately.","Düymələrə və detallara dərhal tətbiq olunur."},
            {"Предпросмотр","Preview","Önizləmə"},
            {"Рада познакомиться, ","Nice to meet you, ","Tanış olduğumuza şadam, "},
            {"Твой первый цветочек уже ждёт тебя в приложении 🌷","Your first little flower is waiting for you in the app 🌷","İlk çiçəyin tətbiqdə səni gözləyir 🌷"},
            {"Первый маленький успех — сделай 1 минуту фокуса.","Your first small win — try one minute of focus.","İlk kiçik uğurun — 1 dəqiqə fokus et."},
            {"ФОРМА ОБРАЩЕНИЯ","FORM OF ADDRESS","MÜRACİƏT FORMASI"},
            {"ОБРАЩЕНИЕ","ADDRESS STYLE","MÜRACİƏT TƏRZİ"},
            {"На ты","Informal","Səmimi"},
            {"На вы","Formal","Rəsmi"},
            {"АВАТАР","AVATAR","AVATAR"},
            {"Другие аватары","More avatars","Daha çox avatar"},
            {"Закрыть","Close","Bağla"},
            {"Тема приложения","App theme","Tətbiqin mövzusu"},
            {"Дополнительная настройка вида","ADDITIONAL APPEARANCE SETTINGS","ƏLAVƏ GÖRÜNÜŞ AYARLARI"},
            {"Автоматическая тёмная тема по расписанию","Automatic dark theme by schedule","Cədvələ uyğun avtomatik tünd tema"},
            {"Начало ночной темы","Dark theme starts","Tünd tema başlayır"},
            {"Конец ночной темы","Dark theme ends","Tünd tema bitir"},
            {"Начало тёмной темы","Dark theme start","Tünd temanın başlanğıcı"},
            {"Конец тёмной темы","Dark theme end","Tünd temanın sonu"},
            {"СКРУГЛЕНИЕ УГЛОВ","CORNER ROUNDING","KÜNC YUMRULAQLIĞI"},
            {"Острые","Sharp","Kəskin"},
            {"Обычные","Normal","Normal"},
            {"Круглые","Rounded","Yumru"},
            {"Изменить порядок блоков","Reorder sections","Bölmələrin sırasını dəyiş"},
            {"БЛОКИ ГЛАВНОГО ЭКРАНА","HOME SCREEN SECTIONS","ƏSAS EKRAN BÖLMƏLƏRİ"},
            {"Настроение","Mood","Əhval"},
            {"Статистика","Statistics","Statistika"},
            {"Недельная цель","Weekly goal","Həftəlik hədəf"},
            {"Карточка ИИ","AI card","Süni intellekt kartı"},
            {"Плитки эмоций","Mood tiles","Əhval seçimləri"},
            {"Цвета и тёмная тема — как в системе","Colors and dark theme — follow system","Rənglər və tünd tema — sistem kimi"},
            {"Выбрать фото фона","Choose background photo","Fon şəklini seç"},
            {"Убрать фото фона","Remove background photo","Fon şəklini sil"},
            {"ОТОБРАЖЕНИЕ ПРОГРЕССА","PROGRESS DISPLAY","İRƏLİLƏYİŞİN GÖRÜNÜŞÜ"},
            {"С процентами","With percentages","Faizlərlə"},
            {"Полосы прогресса","Progress bars","İrəliləyiş zolaqları"},
            {"Сохранить цель недели","Save weekly goal","Həftəlik hədəfi yadda saxla"},
            {"Например, 300","For example, 300","Məsələn, 300"},
            {"Недельная цель обновлена ♡","Weekly goal updated ♡","Həftəlik hədəf yeniləndi ♡"},
            {"Укажи от 30 до 10080 минут","Enter between 30 and 10080 minutes","30–10080 dəqiqə arasında daxil et"},
            {"НАСТРОЙКИ ТЕСТОВ","QUIZ SETTINGS","TEST AYARLARI"},
            {"Показывать правильный ответ сразу","Show the correct answer immediately","Düzgün cavabı dərhal göstər"},
            {"Интервал повторения ошибок","Mistake review interval","Səhvlərin təkrar intervalı"},
            {"1 день","1 day","1 gün"},
            {"3 дня","3 days","3 gün"},
            {"7 дней","7 days","7 gün"},
            {"14 дней","14 days","14 gün"},
            {"Тихие часы для уведомлений","Quiet hours for notifications","Bildirişlər üçün səssiz saatlar"},
            {"ГРОМКОСТЬ СИГНАЛОВ","ALERT VOLUME","XƏBƏRDARLIQ SƏSİNİN GÜCÜ"},
            {"АВТООСТАНОВКА АТМОСФЕРЫ","AUTO-STOP AMBIENCE","ATMOSFERİN AVTOMATİK DAYANMASI"},
            {"Не останавливать","Do not stop","Dayandırma"},
            {"15 минут","15 minutes","15 dəqiqə"},
            {"30 минут","30 minutes","30 dəqiqə"},
            {"1 час","1 hour","1 saat"},
            {"2 часа","2 hours","2 saat"},
            {"Остановить через","Stop after","Sonra dayandır"},
            {"КАК ТЫ СЕБЯ ЧУВСТВУЕШЬ?","HOW ARE YOU FEELING?","ÖZÜNÜ NECƏ HİSS EDİRSƏN?"},
            {"ЦЕЛЬ НЕДЕЛИ","WEEKLY GOAL","HƏFTƏLİK HƏDƏF"},
            {"Есть вопросы по теме?","Questions about this topic?","Bu mövzu ilə bağlı sualın var?"},
            {"Спроси ИИ-помощника","Ask the AI assistant","Süni intellekt köməkçisinə soruş"},
            {"ТВОЙ МАТЕМАТИЧЕСКИЙ ЧЕЛЛЕНДЖ","YOUR MATH CHALLENGE","SƏNİN RİYAZİYYAT ÇƏLLENCİN"},
            {"Сколько примеров ты решишь подряд?","How many problems can you solve in a row?","Ardıcıl neçə misal həll edə bilərsən?"},
            {"Выбери режим и сложность. Набирай очки, проходи уровни и собирай достижения. Ошибка завершит забег.","Choose a mode and difficulty. Earn points, level up and collect achievements. One mistake ends the run.","Rejim və çətinlik seç. Xal topla, səviyyələri keç və nailiyyətlər qazan. Bir səhv oyunu bitirir."},
            {"РЕЖИМ ИГРЫ","GAME MODE","OYUN REJİMİ"},
            {"ВЫБЕРИ СЛОЖНОСТЬ","CHOOSE DIFFICULTY","ÇƏTİNLİK SEÇ"},
            {"ТВОЙ РЕКОРД","YOUR RECORD","SƏNİN REKORDUN"},
            {"очков","points","xal"},
            {"правильных ответов за всё время","correct answers overall","ümumi düzgün cavab"},
            {"Время не ограничено","No time limit","Vaxt məhdudiyyəti yoxdur"},
            {"СКОЛЬКО БУДЕТ?","WHAT IS THE ANSWER?","CAVAB NEÇƏDİR?"},
            {"ТВОЙ РЕЗУЛЬТАТ","YOUR RESULT","SƏNİN NƏTİCƏN"},
            {"Правильных ответов:","Correct answers:","Düzgün cavablar:"},
            {"Достигнутый уровень:","Level reached:","Çatılmış səviyyə:"},
            {"Лучшая серия:","Best streak:","Ən yaxşı ardıcıllıq:"},
            {"ОТКРЫТО","UNLOCKED","AÇILIB"},
            {"Все ответы верные — отлично!","All answers are correct — excellent!","Bütün cavablar düzdür — əla!"},
            {"Ошибок:","Mistakes:","Səhvlər:"},
            {"Они сохранены в журнале.","They have been saved in the log.","Onlar jurnalda saxlanılıb."},
            {"РАЗБОР ОТВЕТОВ","ANSWER REVIEW","CAVABLARIN TƏHLİLİ"},
            {"ЗАПИСЕЙ В ЖУРНАЛЕ","LOG ENTRIES","JURNAL QEYDLƏRİ"},
            {"Сохраняются неверные ответы и тип затруднения.","Incorrect answers and difficulty types are saved.","Səhv cavablar və çətinlik növləri saxlanılır."},
            {"ПОРА ПОВТОРИТЬ","TIME TO REVIEW","TƏKRAR VAXTIDIR"},
            {"Пока всё повторено. Следующая проверка появится через 3, 7 и 14 дней после завершения темы ♡","Everything is reviewed for now. The next review will appear 3, 7 and 14 days after completing a topic ♡","Hələlik hər şey təkrarlanıb. Növbəti yoxlama mövzunu bitirdikdən 3, 7 və 14 gün sonra görünəcək ♡"},
            {"ДНИ ЗАНЯТИЙ","STUDY DAYS","DƏRS GÜNLƏRİ"},
            {"Учебные дни:","Study days:","Dərs günləri:"},
            {"Заходила:","Visited:","Daxil olub:"},
            {"ОБЩИЙ РЕЗУЛЬТАТ","OVERALL RESULT","ÜMUMİ NƏTİCƏ"},
            {"изучено","completed","öyrənilib"},
            {"Сегодня:","Today:","Bu gün:"},
            {"Всего:","Total:","Cəmi:"},
            {"тем завершено","topics completed","mövzu tamamlanıb"},
            {"полностью изучено","fully studied","tam öyrənilib"},
            {"ГЛАВНЫЙ ЭКЗАМЕН","MAIN EXAM","ƏSAS İMTAHAN"},
            {"Пока нет целей","No goals yet","Hələ hədəf yoxdur"},
            {"Добавь первую дату экзамена или важную цель.","Add your first exam date or an important goal.","İlk imtahan tarixini və ya vacib hədəfi əlavə et."},
            {"ГЛАВНАЯ ЦЕЛЬ","MAIN GOAL","ƏSAS HƏDƏF"},
            {"ТВОЯ ЦЕЛЬ","YOUR GOAL","SƏNİN HƏDƏFİN"},
            {"Экзамен:","Exam:","İmtahan:"},
            {"Добавлена:","Added:","Əlavə edilib:"},
            {"ИЗМЕНИТЬ ЦЕЛЬ","EDIT GOAL","HƏDƏFİ DƏYİŞ"},
            {"НОВАЯ ЦЕЛЬ","NEW GOAL","YENİ HƏDƏF"},
            {"ДАТА ЭКЗАМЕНА","EXAM DATE","İMTAHAN TARİXİ"},
            {"ТЕМЫ ДЛЯ ЭКЗАМЕНА","EXAM TOPICS","İMTAHAN MÖVZULARI"},
            {"Отметь только те темы, которые входят в твой экзамен. При включённом фильтре общий прогресс и планировщик будут учитывать именно их.","Select only the topics included in your exam. When the filter is enabled, overall progress and the planner will use only these topics.","İmtahana daxil olan mövzuları seç. Filtr aktiv olduqda ümumi irəliləyiş və planlayıcı yalnız bu mövzuları nəzərə alacaq."},
            {"Сначала отметь хотя бы одну тему — иначе экзаменационный прогресс будет равен 0%.","Select at least one topic first — otherwise exam progress will be 0%.","Əvvəlcə ən azı bir mövzu seç — əks halda imtahan irəliləyişi 0% olacaq."},
            {"ТВОЯ НЕДЕЛЯ","YOUR WEEK","SƏNİN HƏFTƏN"},
            {"Твой вклад в общую цель","Your contribution to the shared goal","Ümumi hədəfə töhfən"},
            {"Сохранить имя для обмена","Save sharing name","Paylaşım adını yadda saxla"},
            {"Имя сохранено","Name saved","Ad yadda saxlanıldı"},
            {"ВАШ ОБЩИЙ РИТМ","YOUR SHARED RHYTHM","ORTAQ RİTMİNİZ"},
            {"Общая цель","Shared goal","Ortaq hədəf"},
            {"Стикер от напарника:","Sticker from your partner:","Yoldaşından stiker:"},
            {"Последнее обновление:","Last updated:","Son yenilənmə:"},
            {"ОБМЕН ОБНОВЛЕНИЯМИ","SHARE UPDATES","YENİLƏNMƏLƏRİ PAYLAŞ"},
            {"Создай короткий код и отправь его напарнику любым удобным способом. Он сможет прислать ответный код — синхронизация асинхронная, без аккаунтов и публичного профиля.","Create a short code and send it to your partner. They can send a reply code — syncing is asynchronous, with no accounts or public profile.","Qısa kod yarat və yoldaşına göndər. O, cavab kodu göndərə bilər — sinxronizasiya hesabsız və açıq profilsiz aparılır."},
            {"ТВОИ ЗАПЕЧАТАННЫЕ ПИСЬМА","YOUR SEALED LETTERS","SƏNİN MÖHÜRLƏNMİŞ MƏKTUBLARIN"},
            {"Можно открыть","Ready to open","Açmaq olar"},
            {"Открывается","Opens","Açılır"},
            {"Твоё письмо ждёт назначенного дня ♡","Your letter is waiting for its date ♡","Məktubun təyin olunmuş günü gözləyir ♡"},
            {"запечатанное письмо","sealed letter","möhürlənmiş məktub"},
            {"Поиск по названию предмета или любой теме","Search by subject name or any topic","Fənnin və ya mövzunun adına görə axtar"},
            {"Дата экзамена уже прошла.","The exam date has passed.","İmtahan tarixi artıq keçib."},
            {"Все выбранные темы уже завершены.","All selected topics are already completed.","Seçilmiş bütün mövzular artıq tamamlanıb."},
            {"НОВАЯ ЗАДАЧА","NEW TASK","YENİ TAPŞIRIQ"},
            {"важных дела","important tasks","vacib iş"},
            {"СКОЛЬКО ВРЕМЕНИ?","HOW MUCH TIME?","NƏ QƏDƏR VAXT?"},
            {"ЧТО ДЕЛАЕМ?","WHAT ARE WE DOING?","NƏ EDİRİK?"},
            {"Можно добавить одно важное дело, если есть силы ♡","You can add one important task if you have the energy ♡","Gücün varsa, bir vacib iş əlavə edə bilərsən ♡"},
            {"ИЗУЧЕНИЕ","STUDY","ÖYRƏNMƏ"},
            {"ЗАВЕРШЁННЫХ ЗАНЯТИЙ:","COMPLETED SESSIONS:","TAMAMLANMIŞ MƏŞĞƏLƏLƏR:"},
            {"РЕЗУЛЬТАТЫ МИНИ-ТЕСТОВ","MINI-TEST RESULTS","MİNİ-TEST NƏTİCƏLƏRİ"},
            {"Пройдено:","Completed:","Keçilib:"},
            {"Верных ответов:","Correct answers:","Düzgün cavablar:"},
            {"Точность ответов","Answer accuracy","Cavab dəqiqliyi"},
            {"ПОСЛЕДНИЕ 7 ДНЕЙ","LAST 7 DAYS","SON 7 GÜN"},
            {"Выполнение цели","Goal completion","Hədəfin yerinə yetirilməsi"},
            {"Итоги недели картинкой","Weekly summary image","Həftəlik nəticə şəkli"},
            {"Создать PDF-отчёт","Create PDF report","PDF hesabatı yarat"},
            {"КАЛЕНДАРЬ АКТИВНОСТИ","ACTIVITY CALENDAR","FƏALLIĞIN TƏQVİMİ"},
            {"ТВОЁ ВРЕМЯ ДЛЯ СЕБЯ","YOUR TIME FOR YOURSELF","ÖZÜNƏ AYIRDIĞIN VAXT"},
            {"Один экран. Одна задача. Один шаг.","One screen. One task. One step.","Bir ekran. Bir tapşırıq. Bir addım."},
            {"Включи таймер, убери лишние вкладки и выбери одну понятную цель на занятие.","Start the timer, close extra tabs and choose one clear goal for this session.","Taymeri başlat, artıq bölmələri bağla və məşğələ üçün bir aydın məqsəd seç."},
            {"НЕБОЛЬШАЯ ПОДГОТОВКА","A LITTLE PREPARATION","QISA HAZIRLIQ"},
            {"ГРОМКОСТЬ","VOLUME","SƏS GÜCÜ"},
            {"ДНИ НЕДЕЛИ","DAYS OF THE WEEK","HƏFTƏNİN GÜNLƏRİ"},
            {"ВРЕМЯ НАПОМИНАНИЙ","REMINDER TIMES","XATIRLATMA VAXTLARI"},
            {"Добавить время","Add a time","Vaxt əlavə et"},
            {"Каждый день","Every day","Hər gün"},
            {"Будни","Weekdays","Həftəiçi"},
            {"Выходные","Weekends","Həftəsonu"},
            {"Сохранить расписание","Save schedule","Cədvəli yadda saxla"},
            {"Пожалуйста, введи имя или ник.","Please enter a name or nickname.","Zəhmət olmasa, ad və ya ləqəb daxil et."},
            {"Имя или ник","Name or nickname","Ad və ya ləqəb"},
            {"Выбери день","Choose a day","Gün seç"},
            {"Утро","Morning","Səhər"},
            {"День","Afternoon","Gündüz"},
            {"Вечер","Evening","Axşam"},
            {"Перед сном","Before bed","Yatmazdan əvvəl"},
            {"Напоминание","Reminder","Xatırlatma"},
            {"Готово","Done","Hazırdır"},
            {"Хорошо","Okay","Yaxşı"},
            {"Позже","Later","Sonra"},
            {"Обновить","Update","Yenilə"},
            {"Доступно обновление","Update available","Yeniləmə mövcuddur"},
            {"Проверяем наличие обновлений…","Checking for updates…","Yeniləmələr yoxlanılır…"},
            {"Обновлений пока нет","No updates yet","Hələ yeniləmə yoxdur"},
            {"Установлена последняя версия","The latest version is installed","Ən son versiya quraşdırılıb"},
            {"Мои слабые места","My weak areas","Çətinlik çəkdiyim mövzular"},
            {"Письмо себе","Letter to myself","Özümə məktub"},
            {"Не удалось открыть ИИ-помощника","Could not open the AI assistant","Süni intellekt köməkçisini açmaq mümkün olmadı"},
            {"Не удалось открыть ИИ-помощника. Попробуй ещё раз.","Could not open the AI assistant. Please try again.","Süni intellekt köməkçisini açmaq mümkün olmadı. Yenidən cəhd et."},
            {"На сегодня достаточно. Пора отдохнуть и восстановить силы 🌙","That's enough for today. Time to rest and recharge 🌙","Bu gün üçün kifayətdir. Dincəlmək və güc toplamaq vaxtıdır 🌙"},
            {"Пора немного позаниматься! Ты сможешь!","Time for a little study session! You can do it!","Bir az dərs vaxtıdır! Bacararsan!"},
            {"Настроение сегодня","Today's mood","Bugünkü əhval"},
            {"Открыть настройки","Open settings","Parametrləri aç"},
            {"Не удалось сохранить фото","Couldn't save the photo","Şəkli saxlamaq mümkün olmadı"},
            {"Папка резервных копий сохранена ♡","Backup folder saved ♡","Ehtiyat nüsxə qovluğu saxlanıldı ♡"},
            {"Не удалось сохранить доступ к папке","Couldn't save folder access","Qovluğa girişi saxlamaq mümkün olmadı"},
            {"Фото установлено как фон ♡","Photo set as background ♡","Şəkil fon kimi təyin edildi ♡"},
            {"Итоги недели сохранены ♡","Weekly summary saved ♡","Həftəlik nəticə saxlanıldı ♡"},
            {"Не удалось сохранить изображение","Couldn't save the image","Şəkli saxlamaq mümkün olmadı"},
            {"PDF-отчёт сохранён ♡","PDF report saved ♡","PDF hesabatı saxlanıldı ♡"},
            {"Не удалось создать PDF-отчёт","Couldn't create the PDF report","PDF hesabatı yaratmaq mümkün olmadı"},
            {"Дневник экспортирован в TXT ♡","Diary exported as TXT ♡","Gündəlik TXT kimi ixrac edildi ♡"},
            {"Не удалось экспортировать дневник","Couldn't export the diary","Gündəlik ixrac edilə bilmədi"},
            {"Дневник экспортирован в PDF ♡","Diary exported as PDF ♡","Gündəlik PDF kimi ixrac edildi ♡"},
            {"Не удалось создать PDF дневника","Couldn't create the diary PDF","Gündəlik PDF-i yaratmaq mümkün olmadı"},
            {"Резервная копия сохранена ♡","Backup saved ♡","Ehtiyat nüsxə saxlanıldı ♡"},
            {"Не удалось сохранить копию","Couldn't save the backup","Ehtiyat nüsxəni saxlamaq mümkün olmadı"},
            {"Данные восстановлены ♡","Data restored ♡","Məlumatlar bərpa edildi ♡"},
            {"Файл копии не удалось прочитать","Couldn't read the backup file","Ehtiyat nüsxə faylını oxumaq mümkün olmadı"},
            {"Новый PIN · 4–8 цифр","New PIN · 4–8 digits","Yeni PIN · 4–8 rəqəm"},
            {"Повтори PIN","Repeat PIN","PIN-i təkrar daxil et"},
            {"Защита приложения","App lock","Tətbiqin qorunması"},
            {"Отключить PIN","Disable PIN","PIN-i söndür"},
            {"Сохранить PIN","Save PIN","PIN-i yadda saxla"},
            {"Нужно от 4 до 8 цифр","Use 4 to 8 digits","4–8 rəqəm daxil et"},
            {"PIN-коды не совпадают","PINs don't match","PIN kodları uyğun gəlmir"},
            {"PIN-код установлен","PIN set","PIN kodu təyin edildi"},
            {"Введи PIN-код","Enter your PIN","PIN kodunu daxil et"},
            {"Приложение защищено","App is protected","Tətbiq qorunur"},
            {"Введи свой PIN, чтобы продолжить.","Enter your PIN to continue.","Davam etmək üçün PIN kodunu daxil et."},
            {"Разблокировать","Unlock","Kilidi aç"},
            {"Неверный PIN","Incorrect PIN","Yanlış PIN"},
            {"Внешний вид","Appearance","Görünüş"},
            {"Уведомления и звук","Notifications and sound","Bildirişlər və səs"},
            {"Профиль и ИИ","Profile and AI","Profil və süni intellekt"},
            {"Данные и безопасность","Data and security","Məlumatlar və təhlükəsizlik"},
            {"О приложении","About the app","Tətbiq haqqında"},
            {"Показывать талисман и эмодзи","Show mascot and emoji","Maskotu və emojiləri göstər"},
            {"Введи имя","Enter a name","Ad daxil et"},
            {"Имя сохранено ♡","Name saved ♡","Ad saxlanıldı ♡"},
            {"ПРЕДПРОСМОТР ТЕМЫ","THEME PREVIEW","MÖVZUYA ÖN BAXIŞ"},
            {"Твой прогресс  ·  65%","Your progress  ·  65%","İrəliləyişin  ·  65%"},
            {"ШРИФТ ПРИЛОЖЕНИЯ","APP FONT","TƏTBİQ ŞRİFTİ"},
            {"Округлый","Rounded","Yumru"},
            {"С засечками","Serif","Serif"},
            {"Моноширинный","Monospace","Monospace"},
            {"Узкий","Narrow","Dar"},
            {"Средний","Medium","Orta"},
            {"РАЗМЕР ТЕКСТА","TEXT SIZE","MƏTN ÖLÇÜSÜ"},
            {"Обычный","Regular","Adi"},
            {"Крупный","Large","Böyük"},
            {"Очень крупный","Extra large","Çox böyük"},
            {"Сиреневая","Lilac","Yasəmən"},
            {"Мятная","Mint","Nanə"},
            {"Ночная","Night","Gecə"},
            {"Белая","White","Ağ"},
            {"Кофейная","Coffee","Qəhvə"},
            {"Золотая","Gold","Qızılı"},
            {"Люкс","Luxury","Lüks"},
            {"Небесная","Sky","Göy"},
            {"Персиковая","Peach","Şaftalı"},
            {"Красная","Red","Qırmızı"},
            {"НЕДЕЛЬНАЯ ЦЕЛЬ","WEEKLY GOAL","HƏFTƏLİK HƏDƏF"},
            {"Начало тишины","Quiet hours start","Səssiz vaxtın başlanğıcı"},
            {"Конец тишины","Quiet hours end","Səssiz vaxtın sonu"},
            {"Недельный отчёт","Weekly report","Həftəlik hesabat"},
            {"Повтор напоминания","Reminder repeat","Xatırlatmanın təkrarı"},
            {"Нейтральный","Neutral","Neytral"},
            {"Строгий","Strict","Ciddi"},
            {"Тон напоминаний","Reminder tone","Xatırlatma tonu"},
            {"Напоминания о письмах себе","Letters-to-self reminders","Özünə məktub xatırlatmaları"},
            {"Вечернее напоминание об отдыхе","Evening rest reminder","Axşam istirahət xatırlatması"},
            {"Не отвлекать","Do not disturb","Narahat etmə"},
            {"ЗВУК И ОТКЛИК","SOUND AND FEEDBACK","SƏS VƏ GERİBİLDİRİM"},
            {"Вибрация при действиях","Vibrate on actions","Hərəkətlər zamanı vibrasiya"},
            {"Звук завершения темы","Topic completion sound","Mövzu bitdikdə səs"},
            {"Звук окончания Pomodoro","Pomodoro completion sound","Pomodoro bitdikdə səs"},
            {"Звук правильного ответа","Correct answer sound","Düzgün cavab səsi"},
            {"Уведомление об окончании таймера","Timer completion notification","Taymer bitmə bildirişi"},
            {"Конфетти и праздничные эффекты","Confetti and celebration effects","Konfeti və bayram effektləri"},
            {"Автовключение выбранной атмосферы при открытии","Auto-start selected ambience on launch","Açılışda seçilmiş atmosferi avtomatik başlat"},
            {"Экспортировать копию","Export backup","Ehtiyat nüsxəni ixrac et"},
            {"Сбросить только учебный прогресс","Reset study progress only","Yalnız dərs irəliləyişini sıfırla"},
            {"Сбросить прогресс?","Reset progress?","İrəliləyiş sıfırlansın?"},
            {"Будут удалены учебные отметки, серии и статистика. Дневник, письма, настройки и резервные копии останутся.","Study marks, streaks and statistics will be deleted. Your diary, letters, settings and backups will remain.","Dərs qeydləri, seriyalar və statistika silinəcək. Gündəlik, məktublar, parametrlər və ehtiyat nüsxələr qalacaq."},
            {"Учебный прогресс сброшен. Дневник сохранён.","Study progress reset. Diary preserved.","Dərs irəliləyişi sıfırlandı. Gündəlik saxlanıldı."},
            {"Восстановить из копии","Restore from backup","Ehtiyat nüsxədən bərpa et"},
            {"Восстановить данные?","Restore data?","Məlumatlar bərpa edilsin?"},
            {"Автоматическая копия каждое воскресенье","Automatic backup every Sunday","Hər bazar günü avtomatik ehtiyat nüsxə"},
            {"Выбрать папку для копий","Choose backup folder","Ehtiyat nüsxə qovluğunu seç"},
            {"Изменить папку для копий","Change backup folder","Ehtiyat nüsxə qovluğunu dəyiş"},
            {"Скрывать содержимое в списке недавних приложений","Hide content in recent apps","Son tətbiqlərdə məzmunu gizlət"},
            {"Установить PIN-код","Set PIN","PIN kodu təyin et"},
            {"Изменить или отключить PIN-код","Change or disable PIN","PIN kodunu dəyiş və ya söndür"},
            {"Меньше анимации","Reduce animations","Animasiyaları azalt"},
            {"Версия приложения","App version","Tətbiq versiyası"},
            {"Выбери настроение — подскажу, с чего начать.","Choose a mood and I'll suggest where to start.","Əhvalını seç, haradan başlayacağını təklif edim."},
            {"Усталость","Tired","Yorğun"},
            {"Спокойно","Calm","Sakit"},
            {"Нормально","Okay","Normal"},
            {"Радостно","Happy","Sevincli"},
            {"Много энергии","Full of energy","Çox enerjili"},
            {"Предлагаю короткую сессию на 5 минут.","I suggest a short 5-minute session.","5 dəqiqəlik qısa məşğələ təklif edirəm."},
            {"Можно спокойно повторить знакомую тему.","You can calmly review a familiar topic.","Tanış mövzunu sakitcə təkrarlaya bilərsən."},
            {"Выбери одну небольшую задачу.","Choose one small task.","Bir kiçik tapşırıq seç."},
            {"Хороший момент для новой темы.","A good time for a new topic.","Yeni mövzu üçün yaxşı vaxtdır."},
            {"Попробуй сложную задачу или длинную сессию.","Try a challenging task or a longer session.","Çətin tapşırıq və ya uzun məşğələ sınaya bilərsən."},
            {"Самочувствие","Well-being","Özünü hiss etmə"},
            {"Настроение сохранено в дневнике ♡","Mood saved in your diary ♡","Əhval gündəliyində saxlanıldı ♡"},
            {"Рада тебя видеть. Давай начнём с малого.","Good to see you. Let's start small.","Səni görmək xoşdur. Kiçik addımla başlayaq."},
            {"Начни новую серию сегодня","Start a new streak today","Bu gün yeni seriyaya başla"},
            {"Учебный план","Study plan","Dərs planı"},
            {"Твой недельный результат","Your weekly result","Həftəlik nəticən"},
            {"ЭМОЦИИ И МОТИВАЦИЯ","EMOTIONS AND MOTIVATION","EMOSİYALAR VƏ MOTİVASİYA"},
            {"Цветочек","Little flower","Balaca çiçək"},
            {"Растёт с тобой","Growing with you","Səninlə böyüyür"},
            {"Звуки для учёбы","Study sounds","Dərs səsləri"},
            {"Планировщик","Planner","Planlayıcı"},
            {"План на день","Daily plan","Günlük plan"},
            {"Достижения","Achievements","Nailiyyətlər"},
            {"Твои награды","Your rewards","Mükafatların"},
            {"Напарник","Study partner","Dərs yoldaşı"},
            {"Сделано с любовью ♡","Made with love ♡","Sevgi ilə hazırlanıb ♡"},
            {"Порядок главной страницы","Home screen order","Əsas səhifənin sırası"},
            {"Лёгкая","Easy","Asan"},
            {"Средняя","Medium","Orta"},
            {"Тяжёлая","Hard","Çətin"},
            {"С таймером","Timed","Vaxtla"},
            {"Без времени","Untimed","Vaxtsız"},
            {"Математическая викторина 🧮","Math quiz 🧮","Riyaziyyat viktorinası 🧮"},
            {"Бесконечная практика в твоём темпе","Endless practice at your own pace","Öz tempində sonsuz məşq"},
            {"Рада учиться рядом, даже если мы занимаемся в разное время ♡","Glad to study alongside you, even if we study at different times ♡","Fərqli vaxtlarda oxusaq da, birlikdə öyrənməyimiz xoşdur ♡"},
            {"Напарник по учёбе ♡","Study partner ♡","Dərs yoldaşı ♡"},
            {"Поддерживайте друг друга без соревнования и спешки","Support each other without competition or rushing","Rəqabətsiz və tələsmədən bir-birinizi dəstəkləyin"},
            {"Отправить напарнику","Send to partner","Yoldaşa göndər"},
            {"Недельное обновление","Weekly update","Həftəlik yeniləmə"},
            {"Получить обновление","Receive update","Yeniləməni qəbul et"},
            {"Код не распознан. Проверь, что скопирован весь текст.","Code not recognized. Check that the entire text was copied.","Kod tanınmadı. Bütün mətnin köçürüldüyünü yoxla."},
            {"Поиск по дневнику","Search diary","Gündəlikdə axtar"},
            {"Поиск по победам","Search wins","Qələbələrdə axtar"},
            {"Ничего не найдено","Nothing found","Heç nə tapılmadı"},
            {"Попробуй изменить запрос или фильтр.","Try changing your search or filter.","Axtarışı və ya filtri dəyişməyə çalış."},
            {"Сбросить поиск","Clear search","Axtarışı sıfırla"},
            {"Редактировать запись","Edit entry","Qeydi redaktə et"},
            {"Удалить запись","Delete entry","Qeydi sil"},
            {"Напиши пару слов","Write a few words","Bir neçə söz yaz"},
            {"Напиши хотя бы пару слов","Write at least a few words","Ən azı bir neçə söz yaz"},
            {"Запись сохранена","Entry saved","Qeyd saxlanıldı"},
            {"Сад знаний","Knowledge garden","Bilik bağı"},
            {"Каждая тема — отдельное растение. Повторение помогает ему расцветать.","Each topic is a separate plant. Review helps it bloom.","Hər mövzu ayrı bitkidir. Təkrar onun çiçəklənməsinə kömək edir."},
            {"Продолжай учиться в своём темпе — сад будет расти.","Keep learning at your own pace — the garden will grow.","Öz tempində öyrənməyə davam et — bağ böyüyəcək."},
            {"Цветёт · тема завершена","Blooming · topic completed","Çiçəkləyir · mövzu tamamlandı"},
            {"Росток · начни изучение","Sprout · start learning","Cücərti · öyrənməyə başla"},
            {"💧  Полить сад повторением","💧  Water the garden with review","💧  Təkrar ilə bağı sulamaq"},
            {"Коллекция открыток","Postcard collection","Açıqca kolleksiyası"},
            {"Я понял(а), что...","I understood that...","Mən başa düşdüm ki..."},
            {"Вопрос или формулировка правила","Question or rule statement","Sual və ya qaydanın ifadəsi"},
            {"Краткий правильный ответ","Short correct answer","Qısa düzgün cavab"},
            {"Пояснение или заметка (необязательно)","Explanation or note (optional)","İzah və ya qeyd (vacib deyil)"},
            {"Новая карточка","New flashcard","Yeni kart"},
            {"Твой ответ","Your answer","Cavabın"},
            {"Фокус-сессия завершена 🌸","Focus session finished 🌸","Fokus sessiyası bitdi 🌸"},
            {"Хочешь записать эту маленькую победу в дневник?","Would you like to save this little win in your diary?","Bu kiçik uğuru gündəliyinə yazmaq istəyirsən?"},
            {"Считать прогресс и план только по отмеченным темам","Count progress and plan only for selected topics","İrəliləyişi və planı yalnız seçilmiş mövzular üzrə hesabla"},
            {"Вставь код, который прислал напарник","Paste the code sent by your study partner","Dərs yoldaşının göndərdiyi kodu daxil et"},
            {"Например: Книги","For example: Books","Məsələn: Kitablar"},
            {"Поиск по победам...","Search wins...","Qələbələrdə axtar..."},
            {"Моя цель на эту сессию","My goal for this session","Bu sessiya üçün məqsədim"},
            {"Ритуал начала занятия","Study session starting ritual","Dərsə başlama ritualı"},
            {"Дорогая я, хочу сказать тебе...","Dear me, I want to tell you...","Əziz özüm, sənə demək istəyirəm..."},
            {"🔒  Скрыть письмо до даты открытия","🔒  Hide letter until its opening date","🔒  Məktubu açılma tarixinədək gizlət"},
            {"🔔  Напомнить, когда придёт время","🔔  Remind me when the time comes","🔔  Vaxtı çatanda xatırlat"},
            {"Источники звуков","Sound sources","Səs mənbələri"},
            {"Воскресенье","Sunday","Bazar"},
            {"Понедельник","Monday","Bazar ertəsi"},
            {"Вторник","Tuesday","Çərşənbə axşamı"},
            {"Среда","Wednesday","Çərşənbə"},
            {"Четверг","Thursday","Cümə axşamı"},
            {"Пятница","Friday","Cümə"},
            {"Суббота","Saturday","Şənbə"},
            {"Ты отлично справляешься! ❤️","You're doing great! ❤️","Əla bacarırsan! ❤️"},
            {"Я верю в тебя, у тебя всё получится! 🌸","I believe in you. You can do it! 🌸","Sənə inanıram, hər şey alınacaq! 🌸"},
            {"Не сдавайся: маленькие шаги приводят к большим результатам! 💗","Don't give up: small steps lead to big results! 💗","Təslim olma: kiçik addımlar böyük nəticələrə aparır! 💗"},
            {"Ты справишься! И не забывай улыбаться ❤️","You can do it! And don't forget to smile ❤️","Bacara bilərsən! Gülümsəməyi unutma ❤️"},
            {"Например, Аня или Sunny","For example, Anna or Sunny","Məsələn, Aysel və ya Sunny"},
            {"Пропустить","Skip","Keç"},
            {"Друг","Friend","Dost"},
            {"Парень","Boy","Oğlan"},
            {"Не указывать","Prefer not to say","Bildirmək istəmirəm"},
            {"☀  Светлая","☀  Light","☀  Açıq"},
            {"☾  Тёмная","☾  Dark","☾  Tünd"},
            {"Лиловый","Lilac","Yasəmən"},
            {"Мятный","Mint","Nanə"},
            {"Голубой","Sky blue","Açıq mavi"},
            {"Персик","Peach","Şaftalı"},
            {"Золотой","Gold","Qızılı"},
            {"Моя первая цель  ·  1 минута","My first goal  ·  1 minute","İlk məqsədim  ·  1 dəqiqə"},
            {"друг","friend","dost"},
            {"🎁  Подарок за регистрацию: первая наклейка-цветок","🎁  Sign-up gift: your first flower sticker","🎁  Qeydiyyat hədiyyəsi: ilk çiçək stikerin"},
            {"Начать 1 минуту фокуса","Start 1 minute of focus","1 dəqiqəlik fokusa başla"},
            {"Мой урок","My lesson","Mənim dərsim"},
            {"Учёба","Study","Dərs"},
            {"ДОПОЛНИТЕЛЬНАЯ НАСТРОЙКА ВИДА","ADDITIONAL APPEARANCE SETTINGS","ƏLAVƏ GÖRÜNÜŞ AYARLARI"},
            {"Напоминания","Reminders","Xatırlatmalar"},
            {"Сбросить","Reset","Sıfırla"},
            {"Текущие данные приложения будут заменены содержимым выбранной копии. Перед продолжением убедись, что у тебя есть актуальная резервная копия.","Current app data will be replaced by the selected backup. Make sure you have an up-to-date backup before continuing.","Tətbiqin cari məlumatları seçilmiş ehtiyat nüsxə ilə əvəz olunacaq. Davam etməzdən əvvəl aktual ehtiyat nüsxənin olduğuna əmin ol."},
            {"Доброе утро, ","Good morning, ","Sabahın xeyir, "},
            {"Добрый день, ","Good afternoon, ","Günortan xeyir, "},
            {"Как прошёл день, ","How was your day, ","Günün necə keçdi, "},
            {"Рада тебя видеть. Давай начнём с малого. · До цели ","Good to see you. Let's start small. · Until your goal ","Səni görmək xoşdur. Kiçik addımla başlayaq. · Məqsədə qədər "},
            {"🔥 Серия: ","🔥 Streak: ","🔥 Seriya: "},
            {" · Осталось "," · Remaining "," · Qalıb "},
            {" мин. до цели дня"," min. to today's goal"," dəq. günlük məqsədə"},
            {" из "," of "," / "},
            {" тем завершено"," topics completed"," mövzu tamamlanıb"},
            {"дней подряд","days in a row","ardıcıl gün"},
            {"уроков","lessons","dərs"},
            {"личный рекорд","personal best","şəxsi rekord"},
            {" минут"," minutes"," dəqiqə"},
            {"ВТ","TUE","ÇA"},
            {"СР","WED","ÇƏ"},
            {"ЧТ","THU","CA"},
            {"ПТ","FRI","CÜ"},
            {"СБ","SAT","ŞƏ"},
            {"ВС","SUN","BA"},
            {"Атмосфера","Ambience","Atmosfer"},
            {"⚡  Средняя","⚡  Medium","⚡  Orta"},
            {"🔥  Тяжёлая","🔥  Hard","🔥  Çətin"},
            {"🏅  Посмотреть достижения","🏅  View achievements","🏅  Nailiyyətlərə bax"},
            {"Уровень ","Level ","Səviyyə "},
            {"Режим: ","Mode: ","Rejim: "},
            {" · реши до окончания времени"," · solve before time runs out"," · vaxt bitənədək həll et"},
            {" · решай в своём темпе"," · solve at your own pace"," · öz tempində həll et"},
            {"УРОВЕНЬ ","LEVEL ","SƏVİYYƏ "},
            {"☁  Время не ограничено","☁  No time limit","☁  Vaxt məhdudiyyəti yoxdur"},
            {"🔥 Серия правильных ответов: ","🔥 Correct answer streak: ","🔥 Düzgün cavab seriyası: "},
            {"Время вышло! ⏰","Time's up! ⏰","Vaxt bitdi! ⏰"},
            {"Игра окончена","Game over","Oyun bitdi"},
            {"Нужно отвечать чуть быстрее — попробуешь ещё раз?","Try answering a little faster. Want to try again?","Bir az daha sürətli cavab verməyə çalış — yenidən sınamaq istəyirsən?"},
            {"Ничего страшного! Ошибки помогают учиться.","That's okay! Mistakes help us learn.","Heç nə olmaz! Səhvlər öyrənməyə kömək edir."},
            {"Лучшая серия: ","Best streak: ","Ən yaxşı seriya: "},
            {"Рекорд: ","Record: ","Rekord: "},
            {"↻  Играть ещё раз","↻  Play again","↻  Yenidən oyna"},
            {"🏅  Мои достижения","🏅  My achievements","🏅  Nailiyyətlərim"},
            {"Награды викторины 🏅","Quiz rewards 🏅","Viktorina mükafatları 🏅"},
            {"Каждая открытая награда — твоя маленькая победа","Every unlocked reward is a little victory","Hər açılmış mükafat kiçik qələbəndir"},
            {"Первый шаг","First step","İlk addım"},
            {"Решить первый пример","Solve the first problem","İlk misalı həll et"},
            {"Пять побед","Five wins","Beş qələbə"},
            {"Дать 5 правильных ответов","Give 5 correct answers","5 düzgün cavab ver"},
            {"Разминка окончена","Warm-up complete","İsinmə tamamlandı"},
            {"Дать 10 правильных ответов","Give 10 correct answers","10 düzgün cavab ver"},
            {"Двадцать пять","Twenty-five","İyirmi beş"},
            {"Дать 25 правильных ответов","Give 25 correct answers","25 düzgün cavab ver"},
            {"Полсотни","Fifty","Əlli"},
            {"Дать 50 правильных ответов","Give 50 correct answers","50 düzgün cavab ver"},
            {"Сотня ответов","One hundred answers","Yüz cavab"},
            {"Дать 100 правильных ответов","Give 100 correct answers","100 düzgün cavab ver"},
            {"На одном дыхании","In one go","Birnəfəsə"},
            {"Серия из 5 верных ответов","A streak of 5 correct answers","5 düzgün cavab seriyası"},
            {"Без остановки","Non-stop","Dayanmadan"},
            {"Серия из 10 верных ответов","A streak of 10 correct answers","10 düzgün cavab seriyası"},
            {"Сотня очков","One hundred points","Yüz xal"},
            {"Набрать 100 очков за забег","Earn 100 points in one run","Bir oyunda 100 xal qazan"},
            {"Большая победа","Big win","Böyük qələbə"},
            {"Набрать 250 очков за забег","Earn 250 points in one run","Bir oyunda 250 xal qazan"},
            {"Эксперт","Expert","Ekspert"},
            {"Набрать 100 очков на тяжёлой сложности","Earn 100 points on hard difficulty","Çətin səviyyədə 100 xal qazan"},
            {"Найти предмет или тему","Find a subject or topic","Fənn və ya mövzu tap"},
            {"Закрыть поиск","Close search","Axtarışı bağla"},
            {"МОИ ПРЕДМЕТЫ","MY SUBJECTS","FƏNNLƏRİM"},
            {"По названию А—Я","Name A–Z","Ada görə A–Z"},
            {"Сначала новые","Newest first","Əvvəlcə yenilər"},
            {"По прогрессу","By progress","İrəliləyişə görə"},
            {"СОРТИРОВКА ПРЕДМЕТОВ","SUBJECT SORTING","FƏNNLƏRİN SIRALANMASI"},
            {"＋  Добавить свой урок","＋  Add your own lesson","＋  Öz dərsini əlavə et"},
            {"Продолжай в своём темпе — каждый пройденный раздел приближает к цели ♡","Keep going at your own pace — every completed section brings you closer to your goal ♡","Öz tempində davam et — tamamlanan hər bölmə səni məqsədinə yaxınlaşdırır ♡"},
            {"Выбери раздел и продолжай обучение","Choose a section and continue learning","Bölmə seç və öyrənməyə davam et"},
            {"Создай отдельный предмет и добавляй в него свои темы. Например: английский, история или биология.","Create a separate subject and add your own topics. For example: English, history or biology.","Ayrı fənn yarat və ona öz mövzularını əlavə et. Məsələn: ingilis dili, tarix və ya biologiya."},
            {"Эмодзи выбрано","Emoji selected","Emoji seçildi"},
            {"Выбери эмодзи","Choose an emoji","Emoji seç"},
            {"Как назовём урок?","What shall we name the lesson?","Dərsin adını nə qoyaq?"},
            {"Введи название урока","Enter a lesson name","Dərsin adını daxil et"},
            {"Название и материал темы можно будет изменить позже.","You can change the topic title and material later.","Mövzunun adını və materialını sonra dəyişə bilərsən."},
            {"Добавь конспект, объяснение или заметки…","Add notes, an explanation or study summary…","Konspekt, izah və ya qeydlər əlavə et…"},
            {"♡  Новая тема","♡  New topic","♡  Yeni mövzu"},
            {"✎  Изменить тему","✎  Edit topic","✎  Mövzunu dəyiş"},
            {"Такая тема уже существует","This topic already exists","Belə mövzu artıq mövcuddur"},
            {"Удалить предмет?","Delete subject?","Fənn silinsin?"},
            {"Предмет удалён","Subject deleted","Fənn silindi"},
            {"Удалить тему?","Delete topic?","Mövzu silinsin?"},
            {"Тема удалена","Topic deleted","Mövzu silindi"},
            {"Твоя тема 📖","Your topic 📖","Sənin mövzun 📖"},
            {"Учись в своём темпе — каждый шаг важен","Learn at your own pace — every step matters","Öz tempində öyrən — hər addım vacibdir"},
            {"Открой соответствующий урок в учебнике, изучи материал и реши задания. Отмечай свой прогресс — он сохранится автоматически.","Open the relevant lesson in your textbook, study the material and solve the exercises. Mark your progress — it will be saved automatically.","Dərslikdə uyğun dərsi aç, materialı öyrən və tapşırıqları həll et. İrəliləyişini qeyd et — avtomatik saxlanacaq."},
            {"✎  Изменить содержание","✎  Edit content","✎  Məzmunu dəyiş"},
            {"Тема и её содержание будут удалены.","The topic and its content will be deleted.","Mövzu və onun məzmunu silinəcək."},
            {"Я позанималась сегодня","I studied today","Bu gün dərs oxudum"},
            {"Я позанимался сегодня","I studied today","Bu gün dərs oxudum"},
            {"Математика","Mathematics","Riyaziyyat"},
            {"1️⃣ Натуральные числа и действия с ними","1️⃣ Natural numbers and operations","1️⃣ Natural ədədlər və əməllər"},
            {"1.1. Натуральные числа","1.1. Natural numbers","1.1. Natural ədədlər"},
            {"1.2. Сравнение и упорядочивание","1.2. Comparing and ordering","1.2. Müqayisə və sıralama"},
            {"1.3. Округление натуральных чисел","1.3. Rounding natural numbers","1.3. Natural ədədlərin yuvarlaqlaşdırılması"},
            {"1.4. Сложение и вычитание натуральных чисел","1.4. Adding and subtracting natural numbers","1.4. Natural ədədlərin toplanması və çıxılması"},
            {"1.5. Квадрат и куб натурального числа","1.5. Squares and cubes of natural numbers","1.5. Natural ədədin kvadratı və kubu"},
            {"1.6. Умножение и деление натуральных чисел","1.6. Multiplying and dividing natural numbers","1.6. Natural ədədlərin vurulması və bölünməsi"},
            {"1.7. Числовые выражения","1.7. Numerical expressions","1.7. Ədədi ifadələr"},
            {"1.8. Делители и кратные числа","1.8. Factors and multiples","1.8. Bölənlər və qatlar"},
            {"1.9. Простые и составные числа","1.9. Prime and composite numbers","1.9. Sadə və mürəkkəb ədədlər"},
            {"1.10. Признаки делимости","1.10. Divisibility rules","1.10. Bölünmə əlamətləri"},
            {"2️⃣ Обыкновенные дроби","2️⃣ Common fractions","2️⃣ Adi kəsrlər"},
            {"2.1. Правильные и неправильные дроби","2.1. Proper and improper fractions","2.1. Düzgün və düzgün olmayan kəsrlər"},
            {"2.2. Сравнение и упорядочивание","2.2. Comparing and ordering","2.2. Müqayisə və sıralama"},
            {"2.3. Сложение и вычитание дробей с разными знаменателями","2.3. Adding and subtracting fractions with unlike denominators","2.3. Müxtəlif məxrəcli kəsrlərin toplanması və çıxılması"},
            {"2.4. Сложение смешанных чисел","2.4. Adding mixed numbers","2.4. Qarışıq ədədlərin toplanması"},
            {"2.5. Вычитание смешанных чисел","2.5. Subtracting mixed numbers","2.5. Qarışıq ədədlərin çıxılması"},
            {"2.6. Умножение обыкновенных дробей","2.6. Multiplying common fractions","2.6. Adi kəsrlərin vurulması"},
            {"2.7. Умножение смешанных чисел","2.7. Multiplying mixed numbers","2.7. Qarışıq ədədlərin vurulması"},
            {"2.8. Деление обыкновенных дробей","2.8. Dividing common fractions","2.8. Adi kəsrlərin bölünməsi"},
            {"2.9. Деление смешанных чисел","2.9. Dividing mixed numbers","2.9. Qarışıq ədədlərin bölünməsi"},
            {"2.10. Нахождение части числа и числа по его части","2.10. Finding a fraction of a number and the whole from a part","2.10. Ədədin hissəsinin və hissəyə görə tamın tapılması"},
            {"2.11. Сокращение дробей","2.11. Simplifying fractions","2.11. Kəsrlərin ixtisarı"},
            {"2.12. Приведение дробей к общему знаменателю","2.12. Finding a common denominator","2.12. Kəsrlərin ortaq məxrəcə gətirilməsi"},
            {"3️⃣ Десятичные дроби","3️⃣ Decimal fractions","3️⃣ Onluq kəsrlər"},
            {"3.1. Десятичные дроби","3.1. Decimal fractions","3.1. Onluq kəsrlər"},
            {"3.2. Сравнение и упорядочивание","3.2. Comparing and ordering","3.2. Müqayisə və sıralama"},
            {"3.3. Округление десятичных дробей","3.3. Rounding decimals","3.3. Onluq kəsrlərin yuvarlaqlaşdırılması"},
            {"3.4. Перевод обыкновенной дроби в десятичную и наоборот","3.4. Converting common fractions to decimals and vice versa","3.4. Adi kəsrin onluq kəsrə və əksinə çevrilməsi"},
            {"3.5. Сложение и вычитание десятичных дробей","3.5. Adding and subtracting decimals","3.5. Onluq kəsrlərin toplanması və çıxılması"},
            {"3.6. Умножение и деление десятичных дробей на степени числа 10","3.6. Multiplying and dividing decimals by powers of 10","3.6. Onluq kəsrlərin 10-un qüvvətlərinə vurulması və bölünməsi"},
            {"3.7. Умножение десятичной дроби на натуральное число","3.7. Multiplying a decimal by a whole number","3.7. Onluq kəsrin natural ədədə vurulması"},
            {"3.8. Умножение десятичных дробей","3.8. Multiplying decimals","3.8. Onluq kəsrlərin vurulması"},
            {"3.9. Деление десятичной дроби на натуральное число","3.9. Dividing a decimal by a whole number","3.9. Onluq kəsrin natural ədədə bölünməsi"},
            {"3.10. Деление числа на десятичную дробь","3.10. Dividing a number by a decimal","3.10. Ədədin onluq kəsrə bölünməsi"},
            {"3.11. Действия над обыкновенными и десятичными дробями","3.11. Operations with common and decimal fractions","3.11. Adi və onluq kəsrlər üzərində əməllər"},
            {"3.12. Среднее арифметическое десятичных дробей","3.12. The arithmetic mean of decimals","3.12. Onluq kəsrlərin ədədi ortası"},
            {"3.13. Задачи на десятичные дроби","3.13. Decimal word problems","3.13. Onluq kəsrlərə aid məsələlər"},
            {"4️⃣ Процент","4️⃣ Percentages","4️⃣ Faiz"},
            {"4.1. Процент, обыкновенная дробь, десятичная дробь","4.1. Percent, common fraction and decimal","4.1. Faiz, adi kəsr və onluq kəsr"},
            {"4.2. Процент от числа","4.2. Finding a percentage of a number","4.2. Ədədin faizinin tapılması"},
            {"4.3. Нахождение числа по проценту","4.3. Finding a number from its percentage","4.3. Faizə görə ədədin tapılması"},
            {"4.4. Увеличение и уменьшение величины на определённый процент","4.4. Increasing and decreasing a value by a percentage","4.4. Kəmiyyətin müəyyən faiz qədər artırılması və azaldılması"},
            {"4.5. Отношение и пропорция","4.5. Ratios and proportions","4.5. Nisbət və tənasüb"},
            {"4.6. Решение задач на проценты","4.6. Solving percentage problems","4.6. Faiz məsələlərinin həlli"},
            {"Главное правило","Key rule","Əsas qayda"},
            {"Пример решения","Worked example","Həll nümunəsi"},
            {"ШАГИ РЕШЕНИЯ","SOLUTION STEPS","HƏLL ADDIMLARI"},
            {"Сокращение","Simplification","İxtisar"},
            {"Общий знаменатель","Common denominator","Ortaq məxrəc"},
            {"Запятая или разряд","Decimal point or place value","Vergül və ya mərtəbə"},
            {"Знак действия","Operation sign","Əməl işarəsi"},
            {"Деление","Division","Bölmə"},
            {"Вычисление","Calculation","Hesablama"},
            {"Правильный ответ: ","Correct answer: ","Düzgün cavab: "},
            {"Ответ сохранён. Разбор появится в конце теста.","Answer saved. The explanation will appear at the end of the test.","Cavab saxlanıldı. İzah testin sonunda görünəcək."},
            {"Мини-тест","Mini quiz","Mini test"},
            {"Отвечай в своём темпе — после ответа будет короткое объяснение","Answer at your own pace — a short explanation follows each answer","Öz tempində cavab ver — hər cavabdan sonra qısa izah göstəriləcək"},
            {"Проверить ответ","Check answer","Cavabı yoxla"},
            {"Введи ответ","Enter your answer","Cavabını daxil et"},
            {"Завершить тест","Finish quiz","Testi bitir"},
            {"Результат мини-теста","Mini quiz result","Mini testin nəticəsi"},
            {"Ошибки — это подсказка, что повторить","Mistakes show you what to review","Səhvlər nəyi təkrarlamalı olduğunu göstərir"},
            {"↻  Повторить ошибки","↻  Retry mistakes","↻  Səhvləri təkrar et"},
            {"Пройти тренажёр ещё раз","Try the practice again","Məşqi yenidən keç"},
            {"Пройти тест заново","Retake the quiz","Testi yenidən keç"},
            {"Пока всё получается!","Everything is going well so far!","Hələlik hər şey yaxşı gedir!"},
            {"Перейти к урокам","Go to lessons","Dərslərə keç"},
            {"📅  ДНИ ЗАНЯТИЙ","📅  STUDY DAYS","📅  DƏRS GÜNLƏRİ"},
            {"🌸  ОБЩИЙ РЕЗУЛЬТАТ","🌸  OVERALL RESULT","🌸  ÜMUMİ NƏTİCƏ"},
            {"Весь учебный план","Full study plan","Bütün dərs planı"},
            {"◷  Моя статистика  ›","◷  My statistics  ›","◷  Statistikam  ›"},
            {"Прогресс раздела","Section progress","Bölmənin irəliləyişi"},
            {"Фокус","Focus","Fokus"},
            {"Время для себя и своих целей","Time for yourself and your goals","Özünə və məqsədlərinə ayırdığın vaxt"},
            {"ПЕРЕРЫВ","BREAK","FASİLƏ"},
            {"ВРЕМЯ ФОКУСА","FOCUS TIME","FOKUS VAXTI"},
            {"Ты в потоке","You're in the zone","Axına düşmüsən"},
            {"Нажми, чтобы начать","Tap to start","Başlamaq üçün toxun"},
            {"Отдых тоже часть успеха","Rest is part of success too","İstirahət də uğurun bir hissəsidir"},
            {"Один шаг за раз","One step at a time","Hər dəfə bir addım"},
            {"ДЛИТЕЛЬНОСТЬ ФОКУСА","FOCUS DURATION","FOKUS MÜDDƏTİ"},
            {"КОРОТКИЙ И ДЛИННЫЙ ПЕРЕРЫВ","SHORT AND LONG BREAK","QISA VƏ UZUN FASİLƏ"},
            {"Короткий ","Short ","Qısa "},
            {"Длинный ","Long ","Uzun "},
            {"Сегодня: ","Today: ","Bu gün: "},
            {" полных сессий   ·   7 дней: "," completed sessions   ·   7 days: "," tamamlanmış sessiya   ·   7 gün: "},
            {"Продолжается","In progress","Davam edir"},
            {"Начать фокус","Start focus","Fokusa başla"},
            {"▶  Продолжить","▶  Resume","▶  Davam et"},
            {"Окончание таймера","Timer finished","Taymer bitdi"},
            {"Уведомления о завершении учёбы и перерыва","Study and break completion notifications","Dərs və fasilənin bitməsi barədə bildirişlər"},
            {"Послание для тебя 💌","A message for you 💌","Sənin üçün mesaj 💌"},
            {"Маленькое напоминание с любовью:","A little reminder with love:","Sevgi ilə kiçik xatırlatma:"},
            {"✨  Сгенерировать ещё послание","✨  Generate another message","✨  Başqa mesaj yarat"},
            {"Главная цель пока не выбрана","Main goal not selected yet","Əsas məqsəd hələ seçilməyib"},
            {"Выбери её в списке ниже","Choose it from the list below","Aşağıdakı siyahıdan seç"},
            {"＋  Новая цель","＋  New goal","＋  Yeni məqsəd"},
            {"📚  Темы для экзамена   ›","📚  Exam topics   ›","📚  İmtahan mövzuları   ›"},
            {"Дата экзамена: ","Exam date: ","İmtahan tarixi: "},
            {"ДАТА ПРОШЛА","DATE HAS PASSED","TARİX KEÇİB"},
            {"ДО ЭКЗАМЕНА","UNTIL THE EXAM","İMTAHANA QƏDƏR"},
            {"Добавь цель и отметь её главной","Add a goal and mark it as your main goal","Məqsəd əlavə et və onu əsas məqsəd kimi seç"},
            {"Добавь цель, чтобы отслеживать подготовку","Add a goal to track your preparation","Hazırlığını izləmək üçün məqsəd əlavə et"},
            {"★  Главная цель","★  Main goal","★  Əsas məqsəd"},
            {"☆  Сделать главной","☆  Set as main","☆  Əsas et"},
            {"✨  НОВАЯ ЦЕЛЬ","✨  NEW GOAL","✨  YENİ MƏQSƏD"},
            {"Выбери дату","Choose a date","Tarix seç"},
            {"Введи название цели","Enter a goal name","Məqsədin adını daxil et"},
            {"Укажи день экзамена ♡","Set the exam date ♡","İmtahan tarixini qeyd et ♡"},
            {"Неверная дата","Invalid date","Yanlış tarix"},
            {"Выбери сегодняшнюю или будущую дату","Choose today or a future date","Bu günü və ya gələcək tarixi seç"},
            {"Цель сохранена","Goal saved","Məqsəd saxlanıldı"},
            {"Она появилась в твоём списке ♡","It has been added to your list ♡","Siyahına əlavə edildi ♡"},
            {"Темы для экзамена","Exam topics","İmtahan mövzuları"},
            {"Выбери темы, которые входят в твой экзамен","Choose the topics included in your exam","İmtahana daxil olan mövzuları seç"},
            {"←  Назад к экзамену","←  Back to exam","←  İmtahana qayıt"},
            {"📚  ТЕМЫ ДЛЯ ЭКЗАМЕНА","📚  EXAM TOPICS","📚  İMTAHAN MÖVZULARI"},
            {"Выбрать все","Select all","Hamısını seç"},
            {"Снять выбор","Clear selection","Seçimi ləğv et"},
            {"Обновлений пока нет","No updates yet","Hələ yeniləmə yoxdur"},
            {"Установлена последняя версия","You're on the latest version","Ən son versiya quraşdırılıb"},
            {"АКТУАЛЬНО","UP TO DATE","GÜNCƏL"},
            {"Версия · ","Version · ","Versiya · "},
            {"Своя тема","Custom theme","Öz teman"},
            {"Настрой цвета — результат сразу виден в превью выше","Adjust the colors — see the preview above update instantly","Rəngləri dəyiş — nəticəni yuxarıdakı önizləmədə dərhal gör"},
            {"ЦВЕТ АКЦЕНТА","ACCENT COLOR","VURĞU RƏNGİ"},
            {"ЦВЕТ ФОНА","BACKGROUND COLOR","FON RƏNGİ"},
            {"Розовый","Pink","Çəhrayı"},{"Лавандовый","Lavender","Lavanda"},{"Мятный","Mint","Nanə"},{"Голубой","Blue","Mavi"},{"Персиковый","Peach","Şaftalı"},{"Красный","Red","Qırmızı"},{"Золотой","Gold","Qızılı"},{"Графитовый","Graphite","Qrafit"},
            {"Светлый","Light","Açıq"},{"Тёмно-серый","Dark gray","Tünd boz"},{"Чёрный","Black","Qara"},
            {"ТИХИЕ ЧАСЫ","QUIET HOURS","SƏSSİZ SAATLAR"},
            {"Уведомления будут отключены в выбранный период","Notifications will be muted during this period","Bildirişlər seçilmiş müddətdə susdurulacaq"},
            {"НАЧАЛО","START","BAŞLANĞIC"},{"КОНЕЦ","END","SON"},
            {"Современный","Modern","Müasir"},{"Округлый","Rounded","Dairəvi"},{"С засечками","Serif","Serif"},{"Моноширинный","Monospace","Monospace"},{"Узкий","Condensed","Dar"},{"Средний","Medium","Orta"},
            {"Твой прогресс","Your progress","Sənin irəliləyişin"},{"БЫСТРЫЙ ДОСТУП","QUICK ACCESS","SÜRƏTLİ KEÇİD"},{"Каждый шаг приближает к цели","Every step brings you closer to your goal","Hər addım səni məqsədinə yaxınlaşdırır"},
            {"Своя тема","Custom theme","Öz teman"},
            {"Выбери акцент и цвет фона","Choose an accent and background","Vurğu və fon rəngini seç"},
            {"Цвет акцента","Accent color","Vurğu rəngi"},
            {"Цвет фона","Background color","Fon rəngi"},
            {"Розовый","Pink","Çəhrayı"}, {"Лавандовый","Lavender","Lavanda"}, {"Мятный","Mint","Nanə"}, {"Голубой","Blue","Mavi"}, {"Персиковый","Peach","Şaftalı"}, {"Красный","Red","Qırmızı"}, {"Золотой","Gold","Qızılı"}, {"Графитовый","Graphite","Qrafit"},
            {"Светлый","Light","Açıq"}, {"Тёмно-серый","Dark gray","Tünd boz"}, {"Чёрный","Black","Qara"},
            {"ВРЕМЕННОЙ ДИАПАЗОН","TIME RANGE","VAXT ARALIĞI"},
            {"Начало","Start","Başlanğıc"}, {"Конец","End","Son"},
            {"Версия · ","Version · ","Versiya · "},
            {"Каждый шаг приближает к цели","Every step brings you closer to your goal","Hər addım səni məqsədinə yaxınlaşdırır"},
            {"Сделано с любовью ♡","Made with love ♡","Sevgi ilə hazırlanıb ♡"},
            {"местное время","local time","yerli vaxt"},
            {"Вс","Sun","Baz"}, {"Пн","Mon","B.e."}, {"Вт","Tue","Ç.a."}, {"Ср","Wed","Ç."}, {"Чт","Thu","C.a."}, {"Пт","Fri","C."}, {"Сб","Sat","Ş."},
            {"ЦЕЛЬ НЕДЕЛИ","WEEKLY GOAL","HƏFTƏLİK HƏDƏF"},
            {"Твой недельный результат","Your weekly result","Həftəlik nəticən"},
            {"Есть вопросы по теме?","Questions about a topic?","Mövzu ilə bağlı sualın var?"},
            {"Спроси ИИ-помощника","Ask the AI assistant","Süni intellekt köməkçisinə soruş"},
            {"ЭМОЦИИ И МОТИВАЦИЯ","MOOD & MOTIVATION","ƏHVAL VƏ MOTİVASİYA"},
            {"Цветочек","Little flower","Balaca çiçək"}, {"Растёт с тобой","Growing with you","Səninlə böyüyür"},
            {"Атмосфера","Study atmosphere","Dərs atmosferi"}, {"Звуки для учёбы","Study sounds","Dərs səsləri"},
            {"Планировщик","Planner","Planlayıcı"}, {"План на день","Daily plan","Günlük plan"},
            {"Достижения","Achievements","Nailiyyətlər"}, {"Твои награды","Your rewards","Mükafatların"},
            {"Напарник","Study buddy","Təhsil yoldaşı"}, {"Общая цель","Shared goal","Ortaq məqsəd"},
            {"Напоминания выключены. Открой настройки, чтобы включить.","Reminders are off. Open settings to turn them on.","Xatırlatmalar sönülüdür. Aktivləşdirmək üçün parametrləri aç."}
        };
        for(String[] p:pairs){String from=p[0],to="en".equals(lang)?p[1]:p[2];if(value.equals(from))return to;if(value.startsWith(from+" "))return to+value.substring(from.length());}
        return value;
    }

    private FrameLayout settingsSegmentedSelector(String[] labels,int selectedIndex,OnAction[] actions){
        FrameLayout track=new FrameLayout(this);
        track.setBackground(shape(PALE,20,0));
        track.setClipToOutline(true);
        View indicator=new View(this);
        indicator.setBackground(shape(PINK,17,0));
        FrameLayout.LayoutParams indicatorLp=new FrameLayout.LayoutParams(0,dp(36),Gravity.START|Gravity.CENTER_VERTICAL);
        indicatorLp.leftMargin=dp(3);
        track.addView(indicator,indicatorLp);
        LinearLayout row=new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        TextView[] options=new TextView[labels.length];
        final int[] current={Math.max(0,Math.min(selectedIndex,labels.length-1))};
        for(int i=0;i<labels.length;i++){
            final int index=i;
            TextView option=text(labels[i],labels.length>2?11:13,i==current[0]?Color.WHITE:DARK,true);
            option.setGravity(Gravity.CENTER);
            option.setMaxLines(1);
            option.setSingleLine(true);
            option.setIncludeFontPadding(false);
            option.setPadding(dp(2),0,dp(2),0);
            options[i]=option;
            row.addView(option,new LinearLayout.LayoutParams(0,dp(42),1f));
            option.setOnClickListener(v->{
                if(index==current[0])return;
                current[0]=index;
                int width=Math.max(0,(track.getWidth()-dp(6))/labels.length);
                android.animation.ObjectAnimator slide=android.animation.ObjectAnimator.ofFloat(indicator,View.TRANSLATION_X,indicator.getTranslationX(),index*width);
                slide.setDuration(260);
                slide.setInterpolator(new android.view.animation.PathInterpolator(0.2f,0.8f,0.2f,1f));
                slide.start();
                for(int j=0;j<options.length;j++){
                    TextView item=options[j];
                    item.animate().alpha(j==index?1f:0.78f).setDuration(160).start();
                    item.setTextColor(j==index?Color.WHITE:DARK);
                }
                if(actions!=null&&index<actions.length&&actions[index]!=null)actions[index].go();
            });
        }
        track.addView(row,new FrameLayout.LayoutParams(-1,-1));
        track.post(()->{
            int segmentWidth=Math.max(0,(track.getWidth()-dp(6))/labels.length);
            FrameLayout.LayoutParams p=(FrameLayout.LayoutParams)indicator.getLayoutParams();
            p.width=segmentWidth;
            indicator.setLayoutParams(p);
            indicator.setTranslationX(current[0]*segmentWidth);
        });
        return track;
    }

    private void refreshSettingsWithFade(){
        final View previous=root;
        if(previous==null){showSettings();return;}
        previous.animate().alpha(0f).setDuration(110).withEndAction(()->{
            showSettings();
            if(root!=null){root.setAlpha(0f);root.animate().alpha(1f).setDuration(220).setInterpolator(new android.view.animation.DecelerateInterpolator()).start();}
        }).start();
    }

    private interface OnAction { void go(); }
    private GradientDrawable shape(int color, int radius, int stroke) {
        radius=Math.max(10,Math.min(radius,28));
        ThemePalette palette=ThemePalette.resolve(this,prefs);
        if(isThemeAccentColor(color))color=palette.accent;
        if(isThemeAccentColor(stroke))stroke=palette.accent;
        boolean baseBackground=color==0xFFFFF9F7||color==0xFFF8F7FC||color==0xFFF7F6FC;
        boolean white=color==0xFFFFFFFF||baseBackground||color==0xFFFFFBFC||color==0xFFFFF5F8||color==0xFFFFF4F7||color==0xFFFFF5F7||color==0xFFFFF8F6||color==0xFFF7F4F2||color==0xFFFFFCF7||color==0xFFFFFCFC||color==0xFFFFF9EF;
        boolean soft=color==0xFFFCEEF2||color==0xFFF0EDFA||color==0xFFFFF0F4||color==0xFFFFF0F5||color==0xFFFFEEF3||color==0xFFFFF1F5||color==0xFFF8E8EE||color==0xFFFFF4F7||color==0xFFFFF5F8||color==0xFFFFF5F7||color==0xFFFFF5F4;
        boolean pale=color==0xFFF3F0FF||color==0xFFF1F0FF||color==0xFFEFF7F1||color==0xFFF5F2F1||color==0xFFF0E4E8||color==0xFFF1F0F2||color==0xFFF7F4F2||color==0xFFF7F4F5||color==0xFFEAF2F9||color==0xFFEAF1F7||color==0xFFD8E4ED;
        boolean border=stroke==0xFFF3E9EC||stroke==0xFFF0E4E8||stroke==0xFFEADDE2||stroke==0xFFFFD5E1||stroke==0xFFF4DCE5||stroke==0xFFF2DDE4||stroke==0xFFEEDFE4||stroke==0xFFD8E4ED||stroke==0xFFE0D8DF||stroke==0xFFE5E1EF||stroke==0xFFDCEBE2||stroke==0xFFDCE1E8||stroke==0xFFE6D8C9||stroke==0xFFE9D79A||stroke==0xFF78613D||stroke==0xFFD5E6F0||stroke==0xFFF0D8CA||stroke==0xFFEED1D4||stroke==0xFFDCC8A8;
        if(white)color=baseBackground?palette.background:palette.surface;
        else if(soft||pale)color=palette.soft;
        if(border)stroke=palette.border;
        GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));if(stroke!=0)d.setStroke(dp(1),stroke);return d;
    }
    private float effectiveTextScale(){
        float systemScale=getResources().getDisplayMetrics().scaledDensity/Math.max(0.1f,getResources().getDisplayMetrics().density);
        float appScale=prefs==null?1f:prefs.getFloat("app_text_scale",1f);
        return Math.max(0.75f,Math.min(2f,appScale+systemScale-1f));
    }
    private float accessibilityLayoutScale(){
        return Math.max(1f,Math.min(1.8f,effectiveTextScale()));
    }
    private LinearLayout.LayoutParams lp(int w, int h, int l, int t, int r, int b) {
        int resolvedHeight=h<0?h:dp(h>=32?Math.round(h*accessibilityLayoutScale()):h);
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(w<0?w:dp(w),resolvedHeight);
        p.setMargins(dp(l),dp(t),dp(r),dp(b));
        return p;
    }
    private int dp(int x) { return (int)(x * getResources().getDisplayMetrics().density + 0.5f); }
}
