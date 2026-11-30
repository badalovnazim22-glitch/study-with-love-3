package com.studywithlove.app;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;

/** Single source of truth for application theme colors and effective day/night state. */
public final class ThemePalette {
    public final String theme;
    public final int background, accent, soft, text, muted, surface, border;
    public final boolean dark;

    private ThemePalette(String theme,int background,int accent,int soft,int text,int muted,int surface,int border,boolean dark) {
        this.theme=theme;this.background=background;this.accent=accent;this.soft=soft;
        this.text=text;this.muted=muted;this.surface=surface;this.border=border;this.dark=dark;
    }

    public static String effectiveTheme(Context context,SharedPreferences prefs) {
        String theme=prefs==null?"lavender":prefs.getString("app_theme","lavender");
        if(prefs!=null&&prefs.getBoolean("scheduled_dark_enabled",false)) {
            java.util.Calendar now=java.util.Calendar.getInstance(AppTime.zone());
            int current=now.get(java.util.Calendar.HOUR_OF_DAY)*60+now.get(java.util.Calendar.MINUTE);
            int start=parseClock(prefs.getString("scheduled_dark_start","21:00"),1260);
            int end=parseClock(prefs.getString("scheduled_dark_end","07:00"),420);
            if(start<=end?(current>=start&&current<end):(current>=start||current<end))return "night";
        }
        return theme==null?"lavender":theme;
    }

    private static int parseClock(String value,int fallback) {
        try {String[] p=value.split(":");return Math.max(0,Math.min(1439,Integer.parseInt(p[0])*60+Integer.parseInt(p[1])));}
        catch(Exception ignored){return fallback;}
    }

    public static ThemePalette resolve(Context context,SharedPreferences prefs) {
        return resolveTheme(context,prefs,effectiveTheme(context,prefs));
    }

    public static ThemePalette resolveTheme(Context context,SharedPreferences prefs,String requestedTheme) {
        String theme=requestedTheme==null?"lavender":requestedTheme;
        boolean systemDark=(context.getResources().getConfiguration().uiMode&Configuration.UI_MODE_NIGHT_MASK)==Configuration.UI_MODE_NIGHT_YES;
        int bg=0xFFF8F7FC,accent=0xFF8070A8,soft=0xFFF0EDFA,ink=0xFF292638,muted=0xFF858096,surface=0xFFFFFFFF,border=0xFFE5E1EF;
        switch(theme) {
            case "pink": bg=0xFFFFF9F7;accent=0xFFC97891;soft=0xFFFCEEF2;ink=0xFF3F3439;muted=0xFF75666D;surface=0xFFFFFFFF;border=0xFFF0DCE4;break;
            case "lavender": bg=0xFFF8F7FC;accent=0xFF8070A8;soft=0xFFF0EDFA;ink=0xFF292638;muted=0xFF858096;surface=0xFFFFFFFF;border=0xFFE5E1EF;break;
            case "lilac": bg=0xFFF7F6FC;accent=0xFF8979B8;soft=0xFFF0EDFA;ink=0xFF302B40;muted=0xFF858096;surface=0xFFFFFFFF;border=0xFFE5E1EF;break;
            case "mint": bg=0xFFF5FAF7;accent=0xFF659B86;soft=0xFFEAF5EF;ink=0xFF34443D;muted=0xFF60786B;surface=0xFFFEFFFE;border=0xFFDCEBE2;break;
            case "night": bg=0xFF17151D;accent=0xFFE39AB5;soft=0xFF302735;ink=0xFFF4EAF0;muted=0xFFC8BDC8;surface=0xFF25212B;border=0xFF403541;break;
            case "white": bg=0xFFF7F8FA;accent=0xFF65758B;soft=0xFFE9EDF2;ink=0xFF303844;muted=0xFF65717F;surface=0xFFFFFFFF;border=0xFFDCE1E8;break;
            case "brown": bg=0xFFF7F1EA;accent=0xFF8B6046;soft=0xFFEDE0D2;ink=0xFF49382E;muted=0xFF796657;surface=0xFFFFFCF7;border=0xFFE6D8C9;break;
            case "gold": bg=0xFFFFF8DF;accent=0xFFC49318;soft=0xFFF5E2A6;ink=0xFF49340B;muted=0xFF795B1E;surface=0xFFFFFBEA;border=0xFFE9D79A;break;
            case "luxury": bg=0xFF211B18;accent=0xFFD6B36A;soft=0xFF3A3028;ink=0xFFF3E7D0;muted=0xFFC5B598;surface=0xFF30251F;border=0xFF78613D;break;
            case "sky": bg=0xFFF1F8FC;accent=0xFF5D91B5;soft=0xFFE1EFF8;ink=0xFF304656;muted=0xFF5E788A;surface=0xFFFFFFFF;border=0xFFD5E6F0;break;
            case "peach": bg=0xFFFFF5EF;accent=0xFFD88968;soft=0xFFFBE5D9;ink=0xFF513D34;muted=0xFF856C60;surface=0xFFFFFCF9;border=0xFFF0D8CA;break;
            case "red": bg=0xFFFFF5F4;accent=0xFFB32635;soft=0xFFF8E2E3;ink=0xFF4B2026;muted=0xFF81595E;surface=0xFFFFFCFC;border=0xFFEED1D4;break;
            case "lv": bg=0xFFF4E8D5;accent=0xFF76502F;soft=0xFFE7D2B3;ink=0xFF3B281C;muted=0xFF76604A;surface=0xFFFFF9EF;border=0xFFDCC8A8;break;
            case "custom":
                String customBg=prefs==null?"light":prefs.getString("custom_theme_background","light");
                if("black".equals(customBg)){bg=0xFF101114;soft=0xFF202226;ink=0xFFF2F2F4;muted=0xFFAAAAB2;surface=0xFF181A1E;border=0xFF383A40;}
                else if("dark".equals(customBg)){bg=0xFF292B30;soft=0xFF383B42;ink=0xFFF3F4F6;muted=0xFFB8BBC3;surface=0xFF30333A;border=0xFF484B53;}
                else{bg=0xFFF7F8FA;soft=0xFFE9EDF2;ink=0xFF303844;muted=0xFF65717F;surface=0xFFFFFFFF;border=0xFFDCE1E8;}
                accent=prefs==null?0xFF8070A8:prefs.getInt("app_accent_color",0xFF8070A8);break;
            case "system":
                if(systemDark){bg=0xFF17151D;accent=0xFFE39AB5;soft=0xFF302735;ink=0xFFF4EAF0;muted=0xFFC8BDC8;surface=0xFF25212B;border=0xFF403541;}
                if(Build.VERSION.SDK_INT>=31){try{
                    int a=context.getResources().getIdentifier("system_accent1_600","color","android");
                    int b=context.getResources().getIdentifier(systemDark?"system_neutral1_900":"system_neutral1_10","color","android");
                    int c=context.getResources().getIdentifier(systemDark?"system_neutral1_800":"system_neutral1_50","color","android");
                    int d=context.getResources().getIdentifier(systemDark?"system_neutral1_50":"system_neutral1_900","color","android");
                    if(a!=0)accent=context.getResources().getColor(a,context.getTheme());
                    if(b!=0)bg=context.getResources().getColor(b,context.getTheme());
                    if(c!=0)soft=context.getResources().getColor(c,context.getTheme());
                    if(d!=0)ink=context.getResources().getColor(d,context.getTheme());
                    surface=soft;border=systemDark?0xFF45414B:0xFFE2DFE8;muted=systemDark?0xFFBDB5C1:0xFF827A83;
                }catch(Exception ignored){}}
                break;
            default:
                theme="lavender";bg=0xFFF8F7FC;accent=0xFF8070A8;soft=0xFFF0EDFA;ink=0xFF292638;muted=0xFF858096;surface=0xFFFFFFFF;border=0xFFE5E1EF;break;
        }
        boolean dark=isDark(bg);
        if(prefs!=null&&prefs.contains("app_accent_color")&&!"custom".equals(theme)&&!"system".equals(theme))accent=prefs.getInt("app_accent_color",accent);
        return new ThemePalette(theme,bg,accent,soft,ink,muted,surface,border,dark);
    }

    private static boolean isDark(int color) {
        double r=linear((color>>16)&255),g=linear((color>>8)&255),b=linear(color&255);
        return 0.2126*r+0.7152*g+0.0722*b<0.45;
    }
    private static double linear(int c){double x=c/255.0;return x<=0.04045?x/12.92:Math.pow((x+0.055)/1.055,2.4);}
    public static int accentStyleForColor(int color) {
        int[] colors={0xFFC97891,0xFF8070A8,0xFF8979B8,0xFF659B86,0xFFE39AB5,0xFF65758B,0xFF8B6046,0xFFC49318,0xFFD6B36A,0xFF5D91B5,0xFFD88968,0xFFB32635,0xFF76502F};
        int[] styles={R.style.AppAccentPink,R.style.AppAccentLavender,R.style.AppAccentLilac,R.style.AppAccentMint,R.style.AppAccentNight,R.style.AppAccentWhite,R.style.AppAccentBrown,R.style.AppAccentGold,R.style.AppAccentLuxury,R.style.AppAccentSky,R.style.AppAccentPeach,R.style.AppAccentRed,R.style.AppAccentLv};
        int best=0;long distance=Long.MAX_VALUE;
        for(int i=0;i<colors.length;i++){
            int dr=android.graphics.Color.red(color)-android.graphics.Color.red(colors[i]);
            int dg=android.graphics.Color.green(color)-android.graphics.Color.green(colors[i]);
            int db=android.graphics.Color.blue(color)-android.graphics.Color.blue(colors[i]);
            long d=(long)dr*dr+(long)dg*dg+(long)db*db;
            if(d<distance){distance=d;best=i;}
        }
        return styles[best];
    }

    public static int swatch(String key) {
        switch(key){
            case "pink":return 0xFFC97891;
            case "lavender":return 0xFF8070A8;
            case "lilac":return 0xFF8979B8;
            case "mint":return 0xFF659B86;
            case "night":return 0xFFE39AB5;
            case "white":return 0xFF65758B;
            case "brown":return 0xFF8B6046;
            case "gold":return 0xFFC49318;
            case "luxury":return 0xFFD6B36A;
            case "sky":return 0xFF5D91B5;
            case "peach":return 0xFFD88968;
            case "red":return 0xFFB32635;
            case "lv":return 0xFF76502F;
            default:return 0xFF8070A8;
        }
    }
}
