package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.core.uQ;
import java.util.HashMap;
import java.util.Map;

public class PLq {
    private static final Map<String, Pair<? extends Drawable, Integer>> Is = new HashMap();
    private static Integer vDE = null;

    public static Drawable Is(Context context, String str) {
        return Is(context, str, true);
    }

    public static Drawable Is(Context context, String str, boolean z) {
        Pair pair;
        vDE = Integer.valueOf(uQ.EM().yy());
        "drawable name is: ".concat(String.valueOf(str));
        Map<String, Pair<? extends Drawable, Integer>> map = Is;
        map.size();
        if (!map.containsKey(str) || (pair = map.get(str)) == null) {
            Is();
            return Is(str, context, z);
        }
        Drawable drawable = (Drawable) pair.first;
        map.put(str, new Pair(drawable, Integer.valueOf(((Integer) pair.second).intValue() + 1)));
        return drawable;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v163, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v156, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v166, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v167, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v168, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v169, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v170, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v170, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v171, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v173, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v174, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v175, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v176, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v177, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v178, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v179, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v180, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v181, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v182, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v183, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v184, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v185, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v186, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v187, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v171, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v188, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v189, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v190, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v172, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v191, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v173, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v192, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v193, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v194, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v195, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v196, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v197, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v198, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v199, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v200, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v201, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v174, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v202, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v175, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v203, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v176, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v204, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v205, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v206, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v207, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v208, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v209, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v210, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v211, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v212, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v213, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v177, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v214, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v215, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v216, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v217, resolved type: android.graphics.drawable.StateListDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v178, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v218, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v219, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static android.graphics.drawable.Drawable Is(java.lang.String r28, android.content.Context r29, boolean r30) {
        /*
            r0 = r28
            r1 = r29
            java.lang.String r2 = "tt_2a90d7"
            java.lang.String r4 = "tt_new_play_video"
            r28.getClass()
            java.lang.String r8 = "tt_00000000"
            java.lang.String r9 = "#1A73E8"
            r10 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            java.lang.String r11 = "#99333333"
            java.lang.String r13 = "#ABACB0"
            java.lang.String r14 = "tt_fde6e6e6"
            java.lang.String r15 = "tt_fdffffff"
            r5 = 1097859072(0x41700000, float:15.0)
            r12 = 1099956224(0x41900000, float:18.0)
            r6 = 1084227584(0x40a00000, float:5.0)
            r7 = -1
            java.lang.Integer r26 = java.lang.Integer.valueOf(r7)
            r7 = 0
            java.lang.Integer r27 = java.lang.Integer.valueOf(r7)
            int r20 = r28.hashCode()
            switch(r20) {
                case -2137782317: goto L_0x0381;
                case -2023672829: goto L_0x0375;
                case -2010340681: goto L_0x0369;
                case -1888785259: goto L_0x035d;
                case -1883903877: goto L_0x0351;
                case -1881901373: goto L_0x0345;
                case -1818605128: goto L_0x0339;
                case -1724866088: goto L_0x032d;
                case -1698792361: goto L_0x031f;
                case -1500492368: goto L_0x0311;
                case -1308443384: goto L_0x0303;
                case -1222892514: goto L_0x02f5;
                case -1163545839: goto L_0x02e7;
                case -1150582740: goto L_0x02d9;
                case -1147412691: goto L_0x02cb;
                case -1107858393: goto L_0x02bd;
                case -876774215: goto L_0x02af;
                case -875200849: goto L_0x02a1;
                case -847552402: goto L_0x0293;
                case -561153052: goto L_0x0285;
                case -508263579: goto L_0x0277;
                case -473198695: goto L_0x0269;
                case -404284879: goto L_0x025b;
                case -292612462: goto L_0x024d;
                case -226695937: goto L_0x023f;
                case -154809169: goto L_0x0231;
                case -97103333: goto L_0x0223;
                case 16094728: goto L_0x0215;
                case 27541452: goto L_0x0207;
                case 57270120: goto L_0x01f9;
                case 106179457: goto L_0x01eb;
                case 242455215: goto L_0x01dd;
                case 247520514: goto L_0x01cf;
                case 310787585: goto L_0x01c1;
                case 314734139: goto L_0x01b3;
                case 410262782: goto L_0x01a5;
                case 484030064: goto L_0x0197;
                case 494589792: goto L_0x0189;
                case 504597563: goto L_0x017b;
                case 507305701: goto L_0x016d;
                case 708409173: goto L_0x015f;
                case 991946046: goto L_0x0151;
                case 1054661938: goto L_0x0143;
                case 1094767909: goto L_0x0135;
                case 1115144587: goto L_0x0127;
                case 1193160467: goto L_0x0119;
                case 1234814491: goto L_0x010b;
                case 1241312517: goto L_0x00fd;
                case 1360033453: goto L_0x00ef;
                case 1391934389: goto L_0x00e1;
                case 1459143575: goto L_0x00d3;
                case 1473061455: goto L_0x00c5;
                case 1562327088: goto L_0x00b7;
                case 1635801742: goto L_0x00a9;
                case 1733712735: goto L_0x009c;
                case 1859118378: goto L_0x008f;
                case 1908435428: goto L_0x0082;
                case 1967077738: goto L_0x0075;
                case 1986221289: goto L_0x0068;
                case 1987199879: goto L_0x005b;
                case 1995246663: goto L_0x004e;
                case 2051103617: goto L_0x0041;
                case 2091139328: goto L_0x0034;
                default: goto L_0x0031;
            }
        L_0x0031:
            r3 = -1
            goto L_0x038c
        L_0x0034:
            java.lang.String r3 = "tt_titlebar_close_seletor"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x003d
            goto L_0x0031
        L_0x003d:
            r3 = 62
            goto L_0x038c
        L_0x0041:
            java.lang.String r3 = "tt_privacy_webview_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x004a
            goto L_0x0031
        L_0x004a:
            r3 = 61
            goto L_0x038c
        L_0x004e:
            java.lang.String r3 = "tt_ad_skip_btn_bg2"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0057
            goto L_0x0031
        L_0x0057:
            r3 = 60
            goto L_0x038c
        L_0x005b:
            java.lang.String r3 = "tt_video_loading_progress_bar"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0064
            goto L_0x0031
        L_0x0064:
            r3 = 59
            goto L_0x038c
        L_0x0068:
            java.lang.String r3 = "tt_dislike_top_seletor"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0071
            goto L_0x0031
        L_0x0071:
            r3 = 58
            goto L_0x038c
        L_0x0075:
            java.lang.String r3 = "tt_shadow_btn_back"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x007e
            goto L_0x0031
        L_0x007e:
            r3 = 57
            goto L_0x038c
        L_0x0082:
            java.lang.String r3 = "tt_ad_loading_rect"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x008b
            goto L_0x0031
        L_0x008b:
            r3 = 56
            goto L_0x038c
        L_0x008f:
            java.lang.String r3 = "tt_reward_video_download_btn_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0098
            goto L_0x0031
        L_0x0098:
            r3 = 55
            goto L_0x038c
        L_0x009c:
            java.lang.String r3 = "tt_lefterbackicon_titlebar_press_wrapper"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x00a5
            goto L_0x0031
        L_0x00a5:
            r3 = 54
            goto L_0x038c
        L_0x00a9:
            java.lang.String r3 = "tt_pangle_ad_close_btn_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x00b3
            goto L_0x0031
        L_0x00b3:
            r3 = 53
            goto L_0x038c
        L_0x00b7:
            java.lang.String r3 = "tt_ad_landing_loading_three_left"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x00c1
            goto L_0x0031
        L_0x00c1:
            r3 = 52
            goto L_0x038c
        L_0x00c5:
            java.lang.String r3 = "tt_ad_report_info_button_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x00cf
            goto L_0x0031
        L_0x00cf:
            r3 = 51
            goto L_0x038c
        L_0x00d3:
            java.lang.String r3 = "tt_download_corner_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x00dd
            goto L_0x0031
        L_0x00dd:
            r3 = 50
            goto L_0x038c
        L_0x00e1:
            java.lang.String r3 = "tt_browser_progress_style"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x00eb
            goto L_0x0031
        L_0x00eb:
            r3 = 49
            goto L_0x038c
        L_0x00ef:
            java.lang.String r3 = "tt_circle_solid_mian"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x00f9
            goto L_0x0031
        L_0x00f9:
            r3 = 48
            goto L_0x038c
        L_0x00fd:
            java.lang.String r3 = "tt_shadow_btn_back_withoutnight"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0107
            goto L_0x0031
        L_0x0107:
            r3 = 47
            goto L_0x038c
        L_0x010b:
            java.lang.String r3 = "tt_landingpage_loading_text_rect"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0115
            goto L_0x0031
        L_0x0115:
            r3 = 46
            goto L_0x038c
        L_0x0119:
            java.lang.String r3 = "tt_ad_landing_loading_three_right"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0123
            goto L_0x0031
        L_0x0123:
            r3 = 45
            goto L_0x038c
        L_0x0127:
            java.lang.String r3 = "tt_titlebar_close_seletor_for_dark"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0131
            goto L_0x0031
        L_0x0131:
            r3 = 44
            goto L_0x038c
        L_0x0135:
            java.lang.String r3 = "tt_unmute_wrapper"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x013f
            goto L_0x0031
        L_0x013f:
            r3 = 43
            goto L_0x038c
        L_0x0143:
            java.lang.String r3 = "tt_seek_thumb_press"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x014d
            goto L_0x0031
        L_0x014d:
            r3 = 42
            goto L_0x038c
        L_0x0151:
            java.lang.String r3 = "tt_privacy_btn_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x015b
            goto L_0x0031
        L_0x015b:
            r3 = 41
            goto L_0x038c
        L_0x015f:
            java.lang.String r3 = "tt_privacy_progress_style"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0169
            goto L_0x0031
        L_0x0169:
            r3 = 40
            goto L_0x038c
        L_0x016d:
            java.lang.String r3 = "tt_pangle_btn_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0177
            goto L_0x0031
        L_0x0177:
            r3 = 39
            goto L_0x038c
        L_0x017b:
            java.lang.String r3 = "tt_ad_loading_three_right"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0185
            goto L_0x0031
        L_0x0185:
            r3 = 38
            goto L_0x038c
        L_0x0189:
            java.lang.String r3 = "tt_browser_download_selector"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0193
            goto L_0x0031
        L_0x0193:
            r3 = 37
            goto L_0x038c
        L_0x0197:
            java.lang.String r3 = "tt_seek_thumb_fullscreen_press"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x01a1
            goto L_0x0031
        L_0x01a1:
            r3 = 36
            goto L_0x038c
        L_0x01a5:
            java.lang.String r3 = "tt_pangle_banner_btn_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x01af
            goto L_0x0031
        L_0x01af:
            r3 = 35
            goto L_0x038c
        L_0x01b3:
            java.lang.String r3 = "tt_detail_video_btn_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x01bd
            goto L_0x0031
        L_0x01bd:
            r3 = 34
            goto L_0x038c
        L_0x01c1:
            java.lang.String r3 = "tt_full_reward_loading_progress_style"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x01cb
            goto L_0x0031
        L_0x01cb:
            r3 = 33
            goto L_0x038c
        L_0x01cf:
            java.lang.String r3 = "tt_reward_full_video_backup_btn_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x01d9
            goto L_0x0031
        L_0x01d9:
            r3 = 32
            goto L_0x038c
        L_0x01dd:
            java.lang.String r3 = "tt_reward_full_new_bar_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x01e7
            goto L_0x0031
        L_0x01e7:
            r3 = 31
            goto L_0x038c
        L_0x01eb:
            java.lang.String r3 = "tt_comment_tv"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x01f5
            goto L_0x0031
        L_0x01f5:
            r3 = 30
            goto L_0x038c
        L_0x01f9:
            java.lang.String r3 = "tt_dislike_top_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0203
            goto L_0x0031
        L_0x0203:
            r3 = 29
            goto L_0x038c
        L_0x0207:
            java.lang.String r3 = "tt_mute_wrapper"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0211
            goto L_0x0031
        L_0x0211:
            r3 = 28
            goto L_0x038c
        L_0x0215:
            java.lang.String r3 = "tt_ad_loading_three_left"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x021f
            goto L_0x0031
        L_0x021f:
            r3 = 27
            goto L_0x038c
        L_0x0223:
            java.lang.String r3 = "tt_video_black_desc_gradient"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x022d
            goto L_0x0031
        L_0x022d:
            r3 = 26
            goto L_0x038c
        L_0x0231:
            java.lang.String r3 = "tt_pangle_ad_mute_btn_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x023b
            goto L_0x0031
        L_0x023b:
            r3 = 25
            goto L_0x038c
        L_0x023f:
            java.lang.String r3 = "tt_ad_landing_loading_three_mid"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0249
            goto L_0x0031
        L_0x0249:
            r3 = 24
            goto L_0x038c
        L_0x024d:
            java.lang.String r3 = "tt_seek_thumb_fullscreen_selector"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0257
            goto L_0x0031
        L_0x0257:
            r3 = 23
            goto L_0x038c
        L_0x025b:
            java.lang.String r3 = "tt_playable_progress_style"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0265
            goto L_0x0031
        L_0x0265:
            r3 = 22
            goto L_0x038c
        L_0x0269:
            java.lang.String r3 = "tt_refreshing_video_textpage"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0273
            goto L_0x0031
        L_0x0273:
            r3 = 21
            goto L_0x038c
        L_0x0277:
            java.lang.String r3 = "tt_play_movebar_textpage"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0281
            goto L_0x0031
        L_0x0281:
            r3 = 20
            goto L_0x038c
        L_0x0285:
            java.lang.String r3 = "tt_reward_countdown_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x028f
            goto L_0x0031
        L_0x028f:
            r3 = 19
            goto L_0x038c
        L_0x0293:
            java.lang.String r3 = "tt_seek_thumb"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x029d
            goto L_0x0031
        L_0x029d:
            r3 = 18
            goto L_0x038c
        L_0x02a1:
            java.lang.String r3 = "tt_mute_btn_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x02ab
            goto L_0x0031
        L_0x02ab:
            r3 = 17
            goto L_0x038c
        L_0x02af:
            java.lang.String r3 = "tt_close_move_detail"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x02b9
            goto L_0x0031
        L_0x02b9:
            r3 = 16
            goto L_0x038c
        L_0x02bd:
            java.lang.String r3 = "tt_ad_loading_three_mid"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x02c7
            goto L_0x0031
        L_0x02c7:
            r3 = 15
            goto L_0x038c
        L_0x02cb:
            java.lang.String r3 = "tt_custom_dialog_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x02d5
            goto L_0x0031
        L_0x02d5:
            r3 = 14
            goto L_0x038c
        L_0x02d9:
            java.lang.String r3 = "tt_seek_thumb_fullscreen"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x02e3
            goto L_0x0031
        L_0x02e3:
            r3 = 13
            goto L_0x038c
        L_0x02e7:
            java.lang.String r3 = "tt_dislike_bottom_seletor"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x02f1
            goto L_0x0031
        L_0x02f1:
            r3 = 12
            goto L_0x038c
        L_0x02f5:
            java.lang.String r3 = "tt_playable_btn_bk"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x02ff
            goto L_0x0031
        L_0x02ff:
            r3 = 11
            goto L_0x038c
        L_0x0303:
            java.lang.String r3 = "tt_ad_report_info_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x030d
            goto L_0x0031
        L_0x030d:
            r3 = 10
            goto L_0x038c
        L_0x0311:
            java.lang.String r3 = "tt_backup_btn_1"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x031b
            goto L_0x0031
        L_0x031b:
            r3 = 9
            goto L_0x038c
        L_0x031f:
            java.lang.String r3 = "tt_stop_movebar_textpage"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0329
            goto L_0x0031
        L_0x0329:
            r3 = 8
            goto L_0x038c
        L_0x032d:
            java.lang.String r3 = "tt_seek_thumb_normal"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0337
            goto L_0x0031
        L_0x0337:
            r3 = 7
            goto L_0x038c
        L_0x0339:
            java.lang.String r3 = "tt_leftbackicon_selector"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0343
            goto L_0x0031
        L_0x0343:
            r3 = 6
            goto L_0x038c
        L_0x0345:
            java.lang.String r3 = "tt_ad_cover_btn_begin_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x034f
            goto L_0x0031
        L_0x034f:
            r3 = 5
            goto L_0x038c
        L_0x0351:
            java.lang.String r3 = "tt_dislike_middle_seletor"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x035b
            goto L_0x0031
        L_0x035b:
            r3 = 4
            goto L_0x038c
        L_0x035d:
            java.lang.String r3 = "tt_seek_progress"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0367
            goto L_0x0031
        L_0x0367:
            r3 = 3
            goto L_0x038c
        L_0x0369:
            java.lang.String r3 = "tt_leftbackbutton_titlebar_photo_preview"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0373
            goto L_0x0031
        L_0x0373:
            r3 = 2
            goto L_0x038c
        L_0x0375:
            java.lang.String r3 = "tt_dislike_dialog_bg"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x037f
            goto L_0x0031
        L_0x037f:
            r3 = 1
            goto L_0x038c
        L_0x0381:
            java.lang.String r3 = "tt_leftbackicon_selector_for_dark"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x038b
            goto L_0x0031
        L_0x038b:
            r3 = r7
        L_0x038c:
            switch(r3) {
                case 0: goto L_0x0d12;
                case 1: goto L_0x0cf9;
                case 2: goto L_0x0ce8;
                case 3: goto L_0x0c5b;
                case 4: goto L_0x0c38;
                case 5: goto L_0x0bdc;
                case 6: goto L_0x0bd4;
                case 7: goto L_0x0bb0;
                case 8: goto L_0x0b9e;
                case 9: goto L_0x0b62;
                case 10: goto L_0x0b44;
                case 11: goto L_0x0b1c;
                case 12: goto L_0x0ae2;
                case 13: goto L_0x0ac6;
                case 14: goto L_0x0aa3;
                case 15: goto L_0x0a89;
                case 16: goto L_0x0a77;
                case 17: goto L_0x0a57;
                case 18: goto L_0x0a13;
                case 19: goto L_0x09f3;
                case 20: goto L_0x09e5;
                case 21: goto L_0x09d3;
                case 22: goto L_0x0988;
                case 23: goto L_0x0946;
                case 24: goto L_0x092a;
                case 25: goto L_0x090a;
                case 26: goto L_0x08e7;
                case 27: goto L_0x08c1;
                case 28: goto L_0x08ab;
                case 29: goto L_0x088d;
                case 30: goto L_0x0863;
                case 31: goto L_0x0847;
                case 32: goto L_0x0829;
                case 33: goto L_0x07c9;
                case 34: goto L_0x07ab;
                case 35: goto L_0x077e;
                case 36: goto L_0x075a;
                case 37: goto L_0x0731;
                case 38: goto L_0x070b;
                case 39: goto L_0x06c9;
                case 40: goto L_0x0691;
                case 41: goto L_0x0658;
                case 42: goto L_0x0632;
                case 43: goto L_0x061c;
                case 44: goto L_0x060a;
                case 45: goto L_0x05e0;
                case 46: goto L_0x05c4;
                case 47: goto L_0x05ab;
                case 48: goto L_0x0596;
                case 49: goto L_0x055b;
                case 50: goto L_0x053d;
                case 51: goto L_0x04e1;
                case 52: goto L_0x04b7;
                case 53: goto L_0x0495;
                case 54: goto L_0x047f;
                case 55: goto L_0x0463;
                case 56: goto L_0x0447;
                case 57: goto L_0x042e;
                case 58: goto L_0x03f4;
                case 59: goto L_0x03d2;
                case 60: goto L_0x03b4;
                case 61: goto L_0x039a;
                case 62: goto L_0x0392;
                default: goto L_0x038f;
            }
        L_0x038f:
            r1 = 0
            goto L_0x0d22
        L_0x0392:
            java.lang.String r2 = "tt_titlebar_close_drawable"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r2)
            goto L_0x0d22
        L_0x039a:
            r2 = 1097334784(0x41680000, float:14.5)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r22 = new int[]{r1}
            r24 = 0
            r25 = 0
            r20 = 0
            r23 = 0
            r21 = r26
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            goto L_0x0d22
        L_0x03b4:
            java.lang.String r2 = "#66161823"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r2 = 1096810496(0x41600000, float:14.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r5 = new int[]{r1}
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r3, r4, r5, r6, r7, r8)
            goto L_0x0d22
        L_0x03d2:
            android.graphics.drawable.RotateDrawable r2 = new android.graphics.drawable.RotateDrawable
            r2.<init>()
            java.lang.String r3 = "tt_normalscreen_loading"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r3)
            r2.setDrawable(r1)
            r1 = 0
            r2.setFromDegrees(r1)
            r1 = 1135869952(0x43b40000, float:360.0)
            r2.setToDegrees(r1)
            r1 = 1056964608(0x3f000000, float:0.5)
            r2.setPivotX(r1)
            r2.setPivotY(r1)
        L_0x03f1:
            r1 = r2
            goto L_0x0d22
        L_0x03f4:
            int r2 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r14)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r6)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r6)
            int[] r10 = new int[]{r2, r3, r7, r7}
            r12 = 0
            r13 = 0
            r8 = 0
            r11 = 0
            android.graphics.drawable.GradientDrawable r2 = Is(r8, r9, r10, r11, r12, r13)
            int r3 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r15)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r6)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r6)
            int[] r10 = new int[]{r3, r1, r7, r7}
            android.graphics.drawable.GradientDrawable r1 = Is(r8, r9, r10, r11, r12, r13)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
            goto L_0x0d22
        L_0x042e:
            java.lang.String r2 = "tt_shadow_lefterback_titlebar_press"
            android.graphics.drawable.Drawable r2 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r2)
            java.lang.String r3 = "tt_shadow_lefterback_titlebar"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r3)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
            int[] r3 = new int[]{r10}
            r1.addState(r3, r2)
            goto L_0x0d22
        L_0x0447:
            java.lang.String r2 = "#33FFFFFF"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r5)
            int[] r8 = new int[]{r1}
            r10 = 0
            r11 = 0
            r6 = 0
            r9 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r6, r7, r8, r9, r10, r11)
            goto L_0x0d22
        L_0x0463:
            java.lang.String r2 = "#ff007aff"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r12)
            int[] r5 = new int[]{r1}
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r3, r4, r5, r6, r7, r8)
            goto L_0x0d22
        L_0x047f:
            java.lang.String r2 = "tt_lefterbackicon_titlebar_press"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r2)
            android.graphics.drawable.StateListDrawable r2 = new android.graphics.drawable.StateListDrawable
            r2.<init>()
            int[] r3 = new int[r7]
            r2.addState(r3, r1)
            r1 = 1
            r2.setAutoMirrored(r1)
            goto L_0x03f1
        L_0x0495:
            java.lang.String r2 = "#30333333"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r2 = 1105199104(0x41e00000, float:28.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r6 = new int[]{r3, r1}
            r7 = 0
            r8 = 0
            r3 = 1
            r5 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r3, r4, r5, r6, r7, r8)
            goto L_0x0d22
        L_0x04b7:
            r2 = 1086324736(0x40c00000, float:6.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r16 = new int[]{r3, r7, r7, r2}
            r2 = 1069547520(0x3fc00000, float:1.5)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r18 = java.lang.Integer.valueOf(r1)
            int r1 = android.graphics.Color.parseColor(r13)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r1)
            r14 = 0
            r15 = 0
            r17 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r14, r15, r16, r17, r18, r19)
            goto L_0x0d22
        L_0x04e1:
            java.lang.String r2 = "#0D000000"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r2 = 1073741824(0x40000000, float:2.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r5 = new int[]{r3}
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            java.lang.String r2 = "#1F000000"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            r3 = 0
            r6 = 0
            android.graphics.drawable.GradientDrawable r2 = Is(r3, r4, r5, r6, r7, r8)
            r3 = 1073741824(0x40000000, float:2.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            int[] r22 = new int[]{r3}
            r3 = 1065353216(0x3f800000, float:1.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r1)
            java.lang.String r1 = "#1618231F"
            int r1 = android.graphics.Color.parseColor(r1)
            java.lang.Integer r25 = java.lang.Integer.valueOf(r1)
            r20 = 0
            r23 = 0
            r21 = r26
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
            goto L_0x0d22
        L_0x053d:
            java.lang.String r2 = "tt_4a90e2"
            int r2 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r2 = 1082130432(0x40800000, float:4.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r5 = new int[]{r1}
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r3, r4, r5, r6, r7, r8)
            goto L_0x0d22
        L_0x055b:
            int[] r22 = new int[]{r7}
            r24 = 0
            r25 = 0
            r20 = 0
            r23 = 0
            r21 = r26
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            int r2 = android.graphics.Color.parseColor(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            int[] r10 = new int[]{r7}
            r12 = 0
            r13 = 0
            r8 = 0
            r11 = 0
            android.graphics.drawable.GradientDrawable r2 = Is(r8, r9, r10, r11, r12, r13)
            android.graphics.drawable.ClipDrawable r3 = new android.graphics.drawable.ClipDrawable
            r4 = 1
            r5 = 3
            r3.<init>(r2, r5, r4)
            r2 = 2
            android.graphics.drawable.Drawable[] r2 = new android.graphics.drawable.Drawable[r2]
            r2[r7] = r1
            r2[r4] = r3
            android.graphics.drawable.LayerDrawable r1 = new android.graphics.drawable.LayerDrawable
            r1.<init>(r2)
            goto L_0x0d22
        L_0x0596:
            java.lang.String r2 = "tt_e0e0e0"
            int r1 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r6 = 0
            r7 = 0
            r2 = 1
            r4 = 0
            r5 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r2, r3, r4, r5, r6, r7)
            goto L_0x0d22
        L_0x05ab:
            java.lang.String r2 = "tt_shadow_lefterback_titlebar_press_withoutnight"
            android.graphics.drawable.Drawable r2 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r2)
            java.lang.String r3 = "tt_shadow_lefterback_titlebar_withoutnight"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r3)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
            int[] r3 = new int[]{r10}
            r1.addState(r3, r2)
            goto L_0x0d22
        L_0x05c4:
            java.lang.String r2 = "#141A73E8"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r6)
            int[] r9 = new int[]{r1}
            r11 = 0
            r12 = 0
            r7 = 0
            r10 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r7, r8, r9, r10, r11, r12)
            goto L_0x0d22
        L_0x05e0:
            r2 = 1086324736(0x40c00000, float:6.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r16 = new int[]{r7, r3, r2, r7}
            r2 = 1069547520(0x3fc00000, float:1.5)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r18 = java.lang.Integer.valueOf(r1)
            int r1 = android.graphics.Color.parseColor(r13)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r1)
            r14 = 0
            r15 = 0
            r17 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r14, r15, r16, r17, r18, r19)
            goto L_0x0d22
        L_0x060a:
            java.lang.String r2 = "tt_titlebar_close_press_for_dark"
            android.graphics.drawable.Drawable r2 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r2)
            java.lang.String r3 = "tt_titlebar_close_for_dark"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r3)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
            goto L_0x0d22
        L_0x061c:
            java.lang.String r2 = "tt_unmute"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r2)
            android.graphics.drawable.StateListDrawable r2 = new android.graphics.drawable.StateListDrawable
            r2.<init>()
            int[] r3 = new int[r7]
            r2.addState(r3, r1)
            r1 = 1
            r2.setAutoMirrored(r1)
            goto L_0x03f1
        L_0x0632:
            r2 = 1102053376(0x41b00000, float:22.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r23 = new int[]{r3, r2}
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r1)
            r20 = 1
            r22 = 0
            r21 = r26
            r25 = r27
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            goto L_0x0d22
        L_0x0658:
            android.graphics.drawable.GradientDrawable r2 = new android.graphics.drawable.GradientDrawable
            r2.<init>()
            r2.setShape(r7)
            r3 = 1132527616(0x43810000, float:258.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            r4 = 1110179840(0x422c0000, float:43.0)
            int r4 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r4)
            r2.setSize(r3, r4)
            r3 = 1102053376(0x41b00000, float:22.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            float r1 = (float) r1
            r2.setCornerRadius(r1)
            java.lang.String r1 = "#73CBFC"
            int r1 = android.graphics.Color.parseColor(r1)
            java.lang.String r3 = "#3F9CF7"
            int r3 = android.graphics.Color.parseColor(r3)
            int[] r1 = new int[]{r1, r3}
            r2.setColors(r1)
            r2.setGradientType(r7)
            goto L_0x03f1
        L_0x0691:
            java.lang.String r1 = "#33007AFF"
            int r1 = android.graphics.Color.parseColor(r1)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            r12 = 0
            r13 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r8, r9, r10, r11, r12, r13)
            java.lang.String r2 = "#007AFF"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            android.graphics.drawable.GradientDrawable r2 = Is(r8, r9, r10, r11, r12, r13)
            android.graphics.drawable.ClipDrawable r3 = new android.graphics.drawable.ClipDrawable
            r4 = 8388611(0x800003, float:1.1754948E-38)
            r5 = 1
            r3.<init>(r2, r4, r5)
            r2 = 2
            android.graphics.drawable.Drawable[] r2 = new android.graphics.drawable.Drawable[r2]
            r2[r7] = r1
            r2[r5] = r3
            android.graphics.drawable.LayerDrawable r1 = new android.graphics.drawable.LayerDrawable
            r1.<init>(r2)
            goto L_0x0d22
        L_0x06c9:
            android.graphics.drawable.GradientDrawable r2 = new android.graphics.drawable.GradientDrawable
            r2.<init>()
            r2.setShape(r7)
            r3 = 1133248512(0x438c0000, float:280.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            r4 = 1108869120(0x42180000, float:38.0)
            int r4 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r4)
            r2.setSize(r3, r4)
            r3 = 1100480512(0x41980000, float:19.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            float r1 = (float) r1
            r2.setCornerRadius(r1)
            android.graphics.drawable.GradientDrawable$Orientation r1 = android.graphics.drawable.GradientDrawable.Orientation.LEFT_RIGHT
            r2.setOrientation(r1)
            java.lang.String r1 = "#fff02d42"
            int r1 = android.graphics.Color.parseColor(r1)
            java.lang.String r3 = "#fffc4b3c"
            int r3 = android.graphics.Color.parseColor(r3)
            int[] r1 = new int[]{r1, r3}
            r2.setColors(r1)
            r2.setGradientType(r7)
            r1 = 1
            r2.setUseLevel(r1)
            goto L_0x03f1
        L_0x070b:
            r2 = 1086324736(0x40c00000, float:6.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r22 = new int[]{r7, r3, r2, r7}
            r2 = 1069547520(0x3fc00000, float:1.5)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r1)
            r20 = 0
            r21 = 0
            r23 = 0
            r25 = r26
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            goto L_0x0d22
        L_0x0731:
            java.lang.String r1 = "#2582c3"
            int r1 = android.graphics.Color.parseColor(r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r6 = 0
            r7 = 0
            r2 = 0
            r4 = 0
            r5 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r2, r3, r4, r5, r6, r7)
            java.lang.String r2 = "#2a90d7"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r8 = 0
            r3 = 0
            android.graphics.drawable.GradientDrawable r2 = Is(r3, r4, r5, r6, r7, r8)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r1, (android.graphics.drawable.Drawable) r2)
            goto L_0x0d22
        L_0x075a:
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r12)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r12)
            int[] r23 = new int[]{r2, r3}
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r1)
            r20 = 1
            r22 = 0
            r21 = r26
            r25 = r27
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            goto L_0x0d22
        L_0x077e:
            java.lang.String r2 = "#ff2f87f8"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r2 = 1073741824(0x40000000, float:2.0)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r5 = new int[]{r2}
            r2 = 1120141312(0x42c40000, float:98.0)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            r3 = 1103626240(0x41c80000, float:25.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            int[] r6 = new int[]{r2, r1}
            r7 = 0
            r8 = 0
            r3 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r3, r4, r5, r6, r7, r8)
            goto L_0x0d22
        L_0x07ab:
            java.lang.String r2 = "#26000000"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r2 = 1082130432(0x40800000, float:4.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r5 = new int[]{r1}
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r3, r4, r5, r6, r7, r8)
            goto L_0x0d22
        L_0x07c9:
            java.lang.String r2 = "#EAEAEA"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r2)
            r2 = 1112014848(0x42480000, float:50.0)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r12 = new int[]{r2}
            r14 = 0
            r15 = 0
            r10 = 0
            r13 = 0
            android.graphics.drawable.GradientDrawable r2 = Is(r10, r11, r12, r13, r14, r15)
            android.graphics.drawable.GradientDrawable r3 = new android.graphics.drawable.GradientDrawable
            r3.<init>()
            r3.setShape(r7)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r5)
            float r1 = (float) r1
            r3.setCornerRadius(r1)
            int r1 = android.graphics.Color.parseColor(r9)
            java.lang.String r4 = "#569FFF"
            int r4 = android.graphics.Color.parseColor(r4)
            int[] r1 = new int[]{r1, r4}
            r3.setColors(r1)
            r3.setGradientType(r7)
            android.graphics.drawable.GradientDrawable$Orientation r1 = android.graphics.drawable.GradientDrawable.Orientation.BOTTOM_TOP
            r3.setOrientation(r1)
            android.graphics.drawable.ScaleDrawable r1 = new android.graphics.drawable.ScaleDrawable
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r5 = 8388611(0x800003, float:1.1754948E-38)
            r6 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r3, r5, r6, r4)
            r3 = 2
            android.graphics.drawable.Drawable[] r3 = new android.graphics.drawable.Drawable[r3]
            r3[r7] = r2
            r2 = 1
            r3[r2] = r1
            android.graphics.drawable.LayerDrawable r1 = new android.graphics.drawable.LayerDrawable
            r1.<init>(r3)
            goto L_0x0d22
        L_0x0829:
            java.lang.String r2 = "#ff0088ff"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r2 = 1086324736(0x40c00000, float:6.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r5 = new int[]{r1}
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r3, r4, r5, r6, r7, r8)
            goto L_0x0d22
        L_0x0847:
            java.lang.String r2 = "#ccffffff"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r12)
            int[] r5 = new int[]{r1}
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r3, r4, r5, r6, r7, r8)
            goto L_0x0d22
        L_0x0863:
            r2 = 1082130432(0x40800000, float:4.0)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r22 = new int[]{r2}
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r1)
            java.lang.String r1 = "#0F161823"
            int r1 = android.graphics.Color.parseColor(r1)
            java.lang.Integer r25 = java.lang.Integer.valueOf(r1)
            r20 = 0
            r23 = 0
            r21 = r26
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            goto L_0x0d22
        L_0x088d:
            int r2 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r15)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r6)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r6)
            int[] r10 = new int[]{r2, r1, r7, r7}
            r12 = 0
            r13 = 0
            r8 = 0
            r11 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r8, r9, r10, r11, r12, r13)
            goto L_0x0d22
        L_0x08ab:
            java.lang.String r2 = "tt_mute"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r2)
            android.graphics.drawable.StateListDrawable r2 = new android.graphics.drawable.StateListDrawable
            r2.<init>()
            int[] r3 = new int[r7]
            r2.addState(r3, r1)
            r1 = 1
            r2.setAutoMirrored(r1)
            goto L_0x03f1
        L_0x08c1:
            r2 = 1086324736(0x40c00000, float:6.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r22 = new int[]{r3, r7, r7, r2}
            r2 = 1069547520(0x3fc00000, float:1.5)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r1)
            r20 = 0
            r21 = 0
            r23 = 0
            r25 = r26
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            goto L_0x0d22
        L_0x08e7:
            android.graphics.drawable.GradientDrawable r2 = new android.graphics.drawable.GradientDrawable
            r2.<init>()
            r2.setShape(r7)
            r2.setGradientType(r7)
            java.lang.String r3 = "tt_ff1a1a1a"
            int r3 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r3)
            int r1 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r8)
            int[] r1 = new int[]{r3, r1}
            r2.setColors(r1)
            android.graphics.drawable.GradientDrawable$Orientation r1 = android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM
            r2.setOrientation(r1)
            goto L_0x03f1
        L_0x090a:
            int r2 = android.graphics.Color.parseColor(r11)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r2 = 1105199104(0x41e00000, float:28.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r6 = new int[]{r3, r1}
            r7 = 0
            r8 = 0
            r3 = 1
            r5 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r3, r4, r5, r6, r7, r8)
            goto L_0x0d22
        L_0x092a:
            r2 = 1069547520(0x3fc00000, float:1.5)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            int r1 = android.graphics.Color.parseColor(r13)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r2, r3, r4, r5, r6, r7)
            goto L_0x0d22
        L_0x0946:
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r12)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r12)
            int[] r23 = new int[]{r2, r3}
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r3)
            r20 = 1
            r22 = 0
            r21 = r26
            r25 = r27
            android.graphics.drawable.GradientDrawable r2 = Is(r20, r21, r22, r23, r24, r25)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r12)
            int r4 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r12)
            int[] r23 = new int[]{r3, r4}
            r3 = 1065353216(0x3f800000, float:1.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r1)
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r1, (android.graphics.drawable.Drawable) r2)
            goto L_0x0d22
        L_0x0988:
            java.lang.String r2 = "#4DFC625C"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            r2 = 1077936128(0x40400000, float:3.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r10 = new int[]{r3}
            r12 = 0
            r13 = 0
            r8 = 0
            r11 = 0
            android.graphics.drawable.GradientDrawable r2 = Is(r8, r9, r10, r11, r12, r13)
            java.lang.String r3 = "#FC625C"
            int r3 = android.graphics.Color.parseColor(r3)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            r3 = 1077936128(0x40400000, float:3.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            int[] r10 = new int[]{r1}
            android.graphics.drawable.GradientDrawable r1 = Is(r8, r9, r10, r11, r12, r13)
            android.graphics.drawable.ClipDrawable r3 = new android.graphics.drawable.ClipDrawable
            r4 = 8388611(0x800003, float:1.1754948E-38)
            r5 = 1
            r3.<init>(r1, r4, r5)
            r1 = 2
            android.graphics.drawable.Drawable[] r1 = new android.graphics.drawable.Drawable[r1]
            r1[r7] = r2
            r1[r5] = r3
            android.graphics.drawable.LayerDrawable r2 = new android.graphics.drawable.LayerDrawable
            r2.<init>(r1)
            goto L_0x03f1
        L_0x09d3:
            java.lang.String r2 = "tt_refreshing_video_textpage_pressed"
            android.graphics.drawable.Drawable r2 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r2)
            java.lang.String r3 = "tt_refreshing_video_textpage_normal"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r3)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
            goto L_0x0d22
        L_0x09e5:
            android.graphics.drawable.Drawable r2 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r4)
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r4)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
            goto L_0x0d22
        L_0x09f3:
            int r2 = android.graphics.Color.parseColor(r11)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r2 = 1105199104(0x41e00000, float:28.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r6 = new int[]{r3, r1}
            r7 = 0
            r8 = 0
            r3 = 1
            r5 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r3, r4, r5, r6, r7, r8)
            goto L_0x0d22
        L_0x0a13:
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r5)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r5)
            int[] r23 = new int[]{r2, r3}
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r3)
            r20 = 1
            r22 = 0
            r21 = r26
            r25 = r27
            android.graphics.drawable.GradientDrawable r2 = Is(r20, r21, r22, r23, r24, r25)
            r3 = 1102053376(0x41b00000, float:22.0)
            int r4 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            int[] r23 = new int[]{r4, r3}
            r3 = 1065353216(0x3f800000, float:1.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r1)
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r1, (android.graphics.drawable.Drawable) r2)
            goto L_0x0d22
        L_0x0a57:
            int r2 = android.graphics.Color.parseColor(r11)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r2 = 1105199104(0x41e00000, float:28.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r6 = new int[]{r3, r1}
            r7 = 0
            r8 = 0
            r3 = 1
            r5 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r3, r4, r5, r6, r7, r8)
            goto L_0x0d22
        L_0x0a77:
            java.lang.String r2 = "tt_close_move_details_pressed"
            android.graphics.drawable.Drawable r2 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r2)
            java.lang.String r3 = "tt_close_move_details_normal"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r3)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
            goto L_0x0d22
        L_0x0a89:
            r2 = 1069547520(0x3fc00000, float:1.5)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r1)
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = r26
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            goto L_0x0d22
        L_0x0aa3:
            r2 = 1086324736(0x40c00000, float:6.0)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r22 = new int[]{r2}
            r2 = 1061997773(0x3f4ccccd, float:0.8)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r1)
            r20 = 0
            r23 = 0
            r21 = r26
            r25 = r26
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            goto L_0x0d22
        L_0x0ac6:
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r12)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r12)
            int[] r23 = new int[]{r2, r1}
            r24 = 0
            r25 = 0
            r20 = 1
            r22 = 0
            r21 = r26
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            goto L_0x0d22
        L_0x0ae2:
            int r2 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r14)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r6)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r6)
            int[] r10 = new int[]{r7, r7, r2, r3}
            r12 = 0
            r13 = 0
            r8 = 0
            r11 = 0
            android.graphics.drawable.GradientDrawable r2 = Is(r8, r9, r10, r11, r12, r13)
            int r3 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r15)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r6)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r6)
            int[] r10 = new int[]{r7, r7, r3, r1}
            android.graphics.drawable.GradientDrawable r1 = Is(r8, r9, r10, r11, r12, r13)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
            goto L_0x0d22
        L_0x0b1c:
            int r2 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r8)
            java.lang.Integer r21 = java.lang.Integer.valueOf(r2)
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r22 = new int[]{r2}
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r1)
            r20 = 0
            r23 = 0
            r25 = r26
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            goto L_0x0d22
        L_0x0b44:
            r2 = 1094713344(0x41400000, float:12.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r22 = new int[]{r3, r1, r7, r7}
            r24 = 0
            r25 = 0
            r20 = 0
            r23 = 0
            r21 = r26
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            goto L_0x0d22
        L_0x0b62:
            java.lang.String r2 = "#33f32830"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r2 = 1082130432(0x40800000, float:4.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r5 = new int[]{r3}
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.graphics.drawable.GradientDrawable r2 = Is(r3, r4, r5, r6, r7, r8)
            java.lang.String r3 = "#f32830"
            int r3 = android.graphics.Color.parseColor(r3)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            r3 = 1082130432(0x40800000, float:4.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            int[] r6 = new int[]{r1}
            r9 = 0
            r4 = 0
            android.graphics.drawable.GradientDrawable r1 = Is(r4, r5, r6, r7, r8, r9)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
            goto L_0x0d22
        L_0x0b9e:
            java.lang.String r2 = "tt_new_pause_video_press"
            android.graphics.drawable.Drawable r2 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r2)
            java.lang.String r3 = "tt_new_pause_video"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r3)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
            goto L_0x0d22
        L_0x0bb0:
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r5)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r5)
            int[] r23 = new int[]{r2, r3}
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r1)
            r20 = 1
            r22 = 0
            r21 = r26
            r25 = r27
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            goto L_0x0d22
        L_0x0bd4:
            java.lang.String r2 = "tt_lefterbackicon_titlebar"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r2)
            goto L_0x0d22
        L_0x0bdc:
            int r3 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r2)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            r3 = 1086324736(0x40c00000, float:6.0)
            int r4 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            int[] r6 = new int[]{r4}
            r3 = 1065353216(0x3f800000, float:1.0)
            int r4 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            java.lang.String r3 = "@color/tt_7f2a90d7"
            int r3 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r3)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            r4 = 0
            r7 = 0
            android.graphics.drawable.GradientDrawable r3 = Is(r4, r5, r6, r7, r8, r9)
            int r2 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r2)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            r2 = 1086324736(0x40c00000, float:6.0)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r6 = new int[]{r2}
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            java.lang.String r2 = "@color/tt_2a90d7"
            int r1 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r2)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            android.graphics.drawable.GradientDrawable r1 = Is(r4, r5, r6, r7, r8, r9)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r3, (android.graphics.drawable.Drawable) r1)
            goto L_0x0d22
        L_0x0c38:
            int r2 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r14)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r7 = 0
            r8 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            android.graphics.drawable.GradientDrawable r2 = Is(r3, r4, r5, r6, r7, r8)
            int r1 = com.bytedance.sdk.component.utils.iEF.bTR(r1, r15)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            android.graphics.drawable.GradientDrawable r1 = Is(r3, r4, r5, r6, r7, r8)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
            goto L_0x0d22
        L_0x0c5b:
            java.lang.String r2 = "#A5FFFFFF"
            int r2 = android.graphics.Color.parseColor(r2)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            r2 = 1069547520(0x3fc00000, float:1.5)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r10 = new int[]{r3}
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            r2 = -1
            int[] r11 = new int[]{r2, r3}
            r12 = 0
            r13 = 0
            r8 = 0
            android.graphics.drawable.GradientDrawable r2 = Is(r8, r9, r10, r11, r12, r13)
            r3 = 1069547520(0x3fc00000, float:1.5)
            int r4 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            int[] r22 = new int[]{r4}
            r3 = 1065353216(0x3f800000, float:1.0)
            int r4 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            r3 = -1
            int[] r23 = new int[]{r3, r4}
            r24 = 0
            r25 = 0
            r20 = 0
            r21 = r26
            android.graphics.drawable.GradientDrawable r3 = Is(r20, r21, r22, r23, r24, r25)
            android.graphics.drawable.ClipDrawable r4 = new android.graphics.drawable.ClipDrawable
            r5 = 8388611(0x800003, float:1.1754948E-38)
            r6 = 1
            r4.<init>(r3, r5, r6)
            java.lang.String r3 = "#fff85959"
            int r3 = android.graphics.Color.parseColor(r3)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            r3 = 1069547520(0x3fc00000, float:1.5)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            int[] r10 = new int[]{r3}
            r3 = 1065353216(0x3f800000, float:1.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            r3 = -1
            int[] r11 = new int[]{r3, r1}
            android.graphics.drawable.GradientDrawable r1 = Is(r8, r9, r10, r11, r12, r13)
            android.graphics.drawable.ClipDrawable r3 = new android.graphics.drawable.ClipDrawable
            r5 = 8388611(0x800003, float:1.1754948E-38)
            r6 = 1
            r3.<init>(r1, r5, r6)
            r1 = 3
            android.graphics.drawable.Drawable[] r1 = new android.graphics.drawable.Drawable[r1]
            r1[r7] = r2
            r1[r6] = r4
            r2 = 2
            r1[r2] = r3
            android.graphics.drawable.LayerDrawable r2 = new android.graphics.drawable.LayerDrawable
            r2.<init>(r1)
            goto L_0x03f1
        L_0x0ce8:
            java.lang.String r2 = "tt_white_lefterbackicon_titlebar_press"
            android.graphics.drawable.Drawable r2 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r2)
            java.lang.String r3 = "tt_white_lefterbackicon_titlebar"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r3)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
            goto L_0x0d22
        L_0x0cf9:
            r2 = 1090519040(0x41000000, float:8.0)
            int r1 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int[] r22 = new int[]{r1}
            r24 = 0
            r25 = 0
            r20 = 0
            r23 = 0
            r21 = r26
            android.graphics.drawable.GradientDrawable r1 = Is(r20, r21, r22, r23, r24, r25)
            goto L_0x0d22
        L_0x0d12:
            java.lang.String r2 = "tt_lefterbackicon_titlebar_press_for_dark"
            android.graphics.drawable.Drawable r2 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r2)
            java.lang.String r3 = "tt_lefterbackicon_titlebar_for_dark"
            android.graphics.drawable.Drawable r1 = com.bytedance.sdk.component.utils.iEF.Eq(r1, r3)
            android.graphics.drawable.StateListDrawable r1 = Is((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1)
        L_0x0d22:
            if (r30 == 0) goto L_0x0d33
            java.util.Map<java.lang.String, android.util.Pair<? extends android.graphics.drawable.Drawable, java.lang.Integer>> r2 = Is
            android.util.Pair r3 = new android.util.Pair
            r4 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.<init>(r1, r4)
            r2.put(r0, r3)
        L_0x0d33:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.PLq.Is(java.lang.String, android.content.Context, boolean):android.graphics.drawable.Drawable");
    }

    private static void Is() {
        Map<String, Pair<? extends Drawable, Integer>> map = Is;
        if (map.size() >= vDE.intValue()) {
            String str = null;
            int i = Integer.MAX_VALUE;
            for (Map.Entry next : map.entrySet()) {
                if (((Integer) ((Pair) next.getValue()).second).intValue() < i) {
                    str = (String) next.getKey();
                    i = ((Integer) ((Pair) next.getValue()).second).intValue();
                    if (i == 1) {
                        break;
                    }
                }
            }
            Is.remove(str);
        }
    }

    private static GradientDrawable Is(int i, Integer num, int[] iArr, int[] iArr2, Integer num2, Integer num3) {
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(i);
        if (num != null) {
            gradientDrawable.setColor(num.intValue());
        }
        int length = iArr3 != null ? iArr3.length : 0;
        if (length == 1) {
            gradientDrawable.setCornerRadius((float) iArr3[0]);
        } else if (length == 4) {
            int i2 = iArr3[0];
            int i3 = iArr3[1];
            int i4 = iArr3[2];
            int i5 = iArr3[3];
            gradientDrawable.setCornerRadii(new float[]{(float) i2, (float) i2, (float) i3, (float) i3, (float) i4, (float) i4, (float) i5, (float) i5});
        }
        if (iArr4 != null && iArr4.length == 2) {
            gradientDrawable.setSize(iArr4[0], iArr4[1]);
        }
        if (!(num2 == null || num3 == null)) {
            gradientDrawable.setStroke(num2.intValue(), num3.intValue());
        }
        return gradientDrawable;
    }

    private static StateListDrawable Is(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (drawable != null) {
            stateListDrawable.addState(new int[]{16842919}, drawable);
        }
        if (drawable2 != null) {
            stateListDrawable.addState(new int[0], drawable2);
        }
        return stateListDrawable;
    }

    public static Drawable Is(Context context, int i) {
        return Is(context, Color.parseColor("#1A73E8"), i);
    }

    public static Drawable Is(Context context, int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius((float) Ayh.vDE(context, (float) i2));
        return gradientDrawable;
    }
}
