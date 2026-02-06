package com.mbridge.msdk.dycreator.utils;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.itextpdf.text.pdf.PdfBoolean;
import com.mbridge.msdk.dycreator.baseview.MBHorizontalScrollView;
import com.mbridge.msdk.dycreator.engine.b;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.playercommon.PlayerView;
import java.util.HashMap;

public class a {

    /* renamed from: com.mbridge.msdk.dycreator.utils.a$a  reason: collision with other inner class name */
    public static /* synthetic */ class C0165a {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(74:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|74) */
        /* JADX WARNING: Code restructure failed: missing block: B:75:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00d8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00e4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00f0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00fc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x0108 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x0114 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x0120 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x012c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x0138 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x0144 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x0150 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x015c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x0168 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x0174 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x0180 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x018c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x0198 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x01a4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.mbridge.msdk.dycreator.engine.c[] r0 = com.mbridge.msdk.dycreator.engine.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.id     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.background     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.P     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.contentDescription     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.padding     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.paddingTop     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.paddingBottom     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.paddingLeft     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.paddingRight     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.paddingStart     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.paddingEnd     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.d     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.text     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.ellipsize     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.fadingEdge     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.scrollHorizontally     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.textColor     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.textSize     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.textStyle     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.style     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.tag     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.gravity     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.verticalSpacing     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0120 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.numColumns     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x012c }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.splitMotionEvents     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0138 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.cacheColorHint     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0144 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.horizontalSpacing     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0150 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.singleLine     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x015c }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.lines     // Catch:{ NoSuchFieldError -> 0x015c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x015c }
                r2 = 29
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x015c }
            L_0x015c:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0168 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.drawableLeft     // Catch:{ NoSuchFieldError -> 0x0168 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0168 }
                r2 = 30
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0168 }
            L_0x0168:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0174 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.drawablePadding     // Catch:{ NoSuchFieldError -> 0x0174 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0174 }
                r2 = 31
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0174 }
            L_0x0174:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0180 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.src     // Catch:{ NoSuchFieldError -> 0x0180 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0180 }
                r2 = 32
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0180 }
            L_0x0180:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x018c }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.scaleType     // Catch:{ NoSuchFieldError -> 0x018c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x018c }
                r2 = 33
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x018c }
            L_0x018c:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0198 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.divider     // Catch:{ NoSuchFieldError -> 0x0198 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0198 }
                r2 = 34
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0198 }
            L_0x0198:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x01a4 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.scrollbars     // Catch:{ NoSuchFieldError -> 0x01a4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01a4 }
                r2 = 35
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01a4 }
            L_0x01a4:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x01b0 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.listSelector     // Catch:{ NoSuchFieldError -> 0x01b0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01b0 }
                r2 = 36
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01b0 }
            L_0x01b0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.utils.a.C0165a.<clinit>():void");
        }
    }

    private static void a() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0027 A[Catch:{ Exception -> 0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void b(android.view.View r2, java.lang.String r3) {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "@+id/"
            boolean r1 = r3.startsWith(r1)     // Catch:{ Exception -> 0x0011 }
            if (r1 == 0) goto L_0x0013
            r0 = 5
            java.lang.String r3 = r3.substring(r0)     // Catch:{ Exception -> 0x0011 }
        L_0x000f:
            r0 = r3
            goto L_0x0021
        L_0x0011:
            r2 = move-exception
            goto L_0x002f
        L_0x0013:
            java.lang.String r1 = "@id/"
            boolean r1 = r3.startsWith(r1)     // Catch:{ Exception -> 0x0011 }
            if (r1 == 0) goto L_0x0021
            r0 = 4
            java.lang.String r3 = r3.substring(r0)     // Catch:{ Exception -> 0x0011 }
            goto L_0x000f
        L_0x0021:
            boolean r3 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x0011 }
            if (r3 != 0) goto L_0x0038
            int r3 = r0.hashCode()     // Catch:{ Exception -> 0x0011 }
            r2.setId(r3)     // Catch:{ Exception -> 0x0011 }
            goto L_0x0038
        L_0x002f:
            java.lang.String r2 = r2.getMessage()
            java.lang.String r3 = "AttributeUtil"
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2)
        L_0x0038:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.utils.a.b(android.view.View, java.lang.String):void");
    }

    private static void c(View view, String str) {
        String[] strArr;
        try {
            if (str.startsWith("#")) {
                try {
                    strArr = str.split("-");
                } catch (Exception unused) {
                    strArr = null;
                }
                if (strArr != null) {
                    if (strArr.length <= 2) {
                        view.setBackgroundColor(b.a().d(str));
                        return;
                    }
                }
                if (strArr != null && strArr.length == 3) {
                    GradientDrawable a = b.a().a(strArr);
                    if (a != null) {
                        view.setBackground(a);
                    } else {
                        view.setBackgroundColor(b.a().d(str));
                    }
                }
            } else if (str.startsWith("@color/")) {
                view.setBackgroundColor(b.a().d(str));
            } else if (str.startsWith("@drawable/")) {
                view.setBackgroundResource(c.m().d().getResources().getIdentifier(str.substring(10), "drawable", c.m().d().getPackageName()));
            }
        } catch (Exception e) {
            o0.b("AttributeUtil", e.getMessage());
        }
    }

    private static void d(View view, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.equals("invisible")) {
                view.setVisibility(4);
            } else if (str.equalsIgnoreCase("gone")) {
                view.setVisibility(8);
            }
        } catch (Exception e) {
            o0.b("AttributeUtil", e.getMessage());
        }
    }

    private static void a(FrameLayout frameLayout, com.mbridge.msdk.dycreator.engine.c cVar, AttributeSet attributeSet, int i) {
    }

    private static void a(ScrollView scrollView, com.mbridge.msdk.dycreator.engine.c cVar, AttributeSet attributeSet, int i) {
    }

    private static void a(MBHorizontalScrollView mBHorizontalScrollView, com.mbridge.msdk.dycreator.engine.c cVar, AttributeSet attributeSet, int i) {
    }

    public static void a(View view, AttributeSet attributeSet) {
        if (view != null && attributeSet != null) {
            try {
                HashMap<String, com.mbridge.msdk.dycreator.engine.c> c = b.a().c();
                if (c == null) {
                    return;
                }
                if (!c.isEmpty()) {
                    int attributeCount = attributeSet.getAttributeCount();
                    int i = 0;
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < attributeCount; i5++) {
                        com.mbridge.msdk.dycreator.engine.c cVar = c.get(attributeSet.getAttributeName(i5));
                        if (cVar != null) {
                            switch (C0165a.a[cVar.ordinal()]) {
                                case 1:
                                    b(view, attributeSet.getAttributeValue(i5));
                                    break;
                                case 2:
                                    c(view, attributeSet.getAttributeValue(i5));
                                    break;
                                case 3:
                                    d(view, attributeSet.getAttributeValue(i5));
                                    break;
                                case 4:
                                    a(view, attributeSet.getAttributeValue(i5));
                                    break;
                                case 5:
                                    int a = b.a().a(attributeSet.getAttributeValue(i5));
                                    view.setPadding(a, a, a, a);
                                    break;
                                case 6:
                                    i2 = b.a().a(attributeSet.getAttributeValue(i5));
                                    view.setPadding(i, i2, i3, i4);
                                    break;
                                case 7:
                                    i4 = b.a().a(attributeSet.getAttributeValue(i5));
                                    view.setPadding(i, i2, i3, i4);
                                    break;
                                case 8:
                                    i = b.a().a(attributeSet.getAttributeValue(i5));
                                    view.setPadding(i, i2, i3, i4);
                                    break;
                                case 9:
                                    i3 = b.a().a(attributeSet.getAttributeValue(i5));
                                    view.setPadding(i, i2, i3, i4);
                                    break;
                                case 10:
                                    view.setPadding(b.a().a(attributeSet.getAttributeValue(i5)), i2, i3, i4);
                                    break;
                                case 11:
                                    view.setPadding(i, i2, b.a().a(attributeSet.getAttributeValue(i5)), i4);
                                    break;
                            }
                            if (view instanceof EditText) {
                                a();
                            } else if (view instanceof Button) {
                                a((Button) view, cVar, attributeSet, i5);
                            } else if (view instanceof TextView) {
                                a((TextView) view, cVar, attributeSet, i5);
                            } else if (view instanceof ImageView) {
                                a((ImageView) view, cVar, attributeSet, i5);
                            } else if (view instanceof ListView) {
                                a((ListView) view, cVar, attributeSet, i5);
                            } else if (view instanceof GridView) {
                                a((GridView) view, cVar, attributeSet, i5);
                            } else if (view instanceof ScrollView) {
                                a((ScrollView) view, cVar, attributeSet, i5);
                            } else if (view instanceof PlayerView) {
                                a((PlayerView) view, cVar, attributeSet, i5);
                            } else if (view instanceof MBHorizontalScrollView) {
                                a((MBHorizontalScrollView) view, cVar, attributeSet, i5);
                            } else if (view instanceof LinearLayout) {
                                a((LinearLayout) view, cVar, attributeSet, i5);
                            } else if (view instanceof RelativeLayout) {
                                a((RelativeLayout) view, cVar, attributeSet, i5);
                            } else if (view instanceof FrameLayout) {
                                a((FrameLayout) view, cVar, attributeSet, i5);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                o0.b("AttributeUtil", e.getMessage());
            }
        }
    }

    private static void a(PlayerView playerView, com.mbridge.msdk.dycreator.engine.c cVar, AttributeSet attributeSet, int i) {
        try {
            if (C0165a.a[cVar.ordinal()] == 12) {
                if ("horizontal".equalsIgnoreCase(attributeSet.getAttributeValue(i))) {
                    playerView.setOrientation(0);
                } else {
                    playerView.setOrientation(1);
                }
            }
        } catch (Exception e) {
            o0.b("AttributeUtil", e.getMessage());
        }
    }

    private static void a(Button button, com.mbridge.msdk.dycreator.engine.c cVar, AttributeSet attributeSet, int i) {
        try {
            switch (C0165a.a[cVar.ordinal()]) {
                case 13:
                    button.setText(b.a().f(attributeSet.getAttributeValue(i)));
                    return;
                case 14:
                    if (attributeSet.getAttributeBooleanValue(i, false)) {
                        button.setFocusable(true);
                        button.setFocusableInTouchMode(true);
                        button.setSingleLine(true);
                        button.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                        button.setMarqueeRepeatLimit(1000);
                        button.setSingleLine();
                        button.setHorizontallyScrolling(true);
                        button.requestFocus();
                        return;
                    }
                    return;
                case 15:
                    button.setHorizontalFadingEdgeEnabled(attributeSet.getAttributeBooleanValue(i, false));
                    return;
                case 16:
                    button.setHorizontallyScrolling(attributeSet.getAttributeBooleanValue(i, false));
                    return;
                case 17:
                    button.setTextColor(b.a().d(attributeSet.getAttributeValue(i)));
                    return;
                case 18:
                    String attributeValue = attributeSet.getAttributeValue(i);
                    if (!TextUtils.isEmpty(attributeValue)) {
                        button.setTextSize((float) b.a().a(attributeValue));
                        return;
                    }
                    return;
                case 19:
                    if (TtmlNode.BOLD.equalsIgnoreCase(attributeSet.getAttributeValue(i))) {
                        button.setTypeface(Typeface.defaultFromStyle(1));
                        return;
                    }
                    return;
                case 20:
                    String attributeValue2 = attributeSet.getAttributeValue(i);
                    String substring = attributeValue2.substring(attributeValue2.indexOf(RemoteSettings.FORWARD_SLASH_STRING) + 1);
                    b a = b.a();
                    button.setTextAppearance(c.m().d(), a.c("R.style." + substring));
                    return;
                case 21:
                    String attributeValue3 = attributeSet.getAttributeValue(i);
                    if (!TextUtils.isEmpty(attributeValue3)) {
                        String str = b.a.get(attributeValue3.substring(8));
                        if (!TextUtils.isEmpty(str)) {
                            button.setTag(str);
                            return;
                        }
                        return;
                    }
                    return;
                case 22:
                    button.setGravity(1);
                    return;
                default:
                    return;
            }
        } catch (Exception e) {
            o0.b("AttributeUtil", e.getMessage());
        }
    }

    private static void a(GridView gridView, com.mbridge.msdk.dycreator.engine.c cVar, AttributeSet attributeSet, int i) {
        try {
            int i2 = C0165a.a[cVar.ordinal()];
            if (i2 != 1) {
                switch (i2) {
                    case 23:
                        gridView.setVerticalSpacing(e.a(c.m().d(), (float) b.a().a(attributeSet.getAttributeValue(i))));
                        return;
                    case 24:
                        gridView.setNumColumns(attributeSet.getAttributeIntValue(i, 2));
                        return;
                    case 25:
                        gridView.setMotionEventSplittingEnabled(!attributeSet.getAttributeValue(i).equals(PdfBoolean.FALSE));
                        return;
                    case 26:
                        gridView.setCacheColorHint(b.a().d(attributeSet.getAttributeValue(i)));
                        return;
                    case 27:
                        gridView.setHorizontalSpacing(e.a(c.m().d(), (float) b.a().a(attributeSet.getAttributeValue(i))));
                        return;
                    default:
                        return;
                }
            } else {
                String attributeValue = attributeSet.getAttributeValue(i);
                if (attributeValue.startsWith("@+id/")) {
                    gridView.setId(attributeValue.substring(5).hashCode());
                }
            }
        } catch (Exception e) {
            o0.b("AttributeUtil", e.getMessage());
        }
    }

    private static void a(View view, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String str2 = b.a.get(str.substring(8));
                if (!TextUtils.isEmpty(str2)) {
                    view.setContentDescription(str2);
                }
            }
        } catch (Exception e) {
            o0.b("AttributeUtil", e.getMessage());
        }
    }

    private static void a(LinearLayout linearLayout, com.mbridge.msdk.dycreator.engine.c cVar, AttributeSet attributeSet, int i) {
        try {
            if (C0165a.a[cVar.ordinal()] == 12) {
                if ("horizontal".equalsIgnoreCase(attributeSet.getAttributeValue(i))) {
                    linearLayout.setOrientation(0);
                } else {
                    linearLayout.setOrientation(1);
                }
            }
        } catch (Exception e) {
            o0.b("AttributeUtil", e.getMessage());
        }
    }

    private static void a(RelativeLayout relativeLayout, com.mbridge.msdk.dycreator.engine.c cVar, AttributeSet attributeSet, int i) {
        try {
            if (C0165a.a[cVar.ordinal()] == 22) {
                relativeLayout.setGravity(b.a().b(attributeSet.getAttributeValue(i)));
            }
        } catch (Exception e) {
            o0.b("AttributeUtil", e.getMessage());
        }
    }

    private static void a(TextView textView, com.mbridge.msdk.dycreator.engine.c cVar, AttributeSet attributeSet, int i) {
        try {
            int i2 = C0165a.a[cVar.ordinal()];
            switch (i2) {
                case 13:
                    String attributeValue = attributeSet.getAttributeValue(i);
                    if (TextUtils.isEmpty(attributeValue)) {
                        return;
                    }
                    if (attributeValue.startsWith("@string/")) {
                        textView.setText(b.a().f(attributeSet.getAttributeValue(i)));
                        return;
                    } else {
                        textView.setText(attributeValue);
                        return;
                    }
                case 14:
                    String attributeValue2 = attributeSet.getAttributeValue(i);
                    if (!TextUtils.isEmpty(attributeValue2)) {
                        if (attributeValue2.equals(TtmlNode.END)) {
                            textView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                        if (attributeValue2.equals("start")) {
                            textView.setEllipsize(TextUtils.TruncateAt.START);
                        }
                        if (attributeValue2.equals("middle")) {
                            textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                        }
                        if (attributeValue2.equals("marquee")) {
                            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                            return;
                        }
                        return;
                    }
                    return;
                case 15:
                    textView.setHorizontalFadingEdgeEnabled(attributeSet.getAttributeBooleanValue(i, false));
                    return;
                case 16:
                    textView.setHorizontallyScrolling(attributeSet.getAttributeBooleanValue(i, false));
                    return;
                case 17:
                    textView.setTextColor(b.a().d(attributeSet.getAttributeValue(i)));
                    return;
                case 18:
                    String attributeValue3 = attributeSet.getAttributeValue(i);
                    if (!TextUtils.isEmpty(attributeValue3)) {
                        textView.setTextSize((float) b.a().a(attributeValue3));
                        return;
                    }
                    return;
                case 19:
                    if (TtmlNode.BOLD.equalsIgnoreCase(attributeSet.getAttributeValue(i))) {
                        textView.setTypeface(Typeface.defaultFromStyle(1));
                        return;
                    }
                    return;
                case 20:
                    String attributeValue4 = attributeSet.getAttributeValue(i);
                    String substring = attributeValue4.substring(attributeValue4.indexOf(RemoteSettings.FORWARD_SLASH_STRING) + 1);
                    b a = b.a();
                    a.c("R.style." + substring);
                    return;
                case 21:
                    String attributeValue5 = attributeSet.getAttributeValue(i);
                    if (!TextUtils.isEmpty(attributeValue5)) {
                        String str = b.a.get(attributeValue5.substring(8));
                        if (!TextUtils.isEmpty(str)) {
                            textView.setTag(str);
                            return;
                        }
                        return;
                    }
                    return;
                case 22:
                    textView.setGravity(b.a().b(attributeSet.getAttributeValue(i)));
                    return;
                default:
                    switch (i2) {
                        case 28:
                            textView.setSingleLine(attributeSet.getAttributeBooleanValue(i, false));
                            return;
                        case 29:
                            textView.setLines(attributeSet.getAttributeIntValue(i, 1));
                            return;
                        case 30:
                            String attributeValue6 = attributeSet.getAttributeValue(i);
                            String str2 = "";
                            if (attributeValue6.startsWith("@drawable/")) {
                                str2 = attributeValue6.substring(10);
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                textView.setCompoundDrawables(textView.getResources().getDrawable(g0.a(c.m().d(), str2, "drawable")), (Drawable) null, (Drawable) null, (Drawable) null);
                                return;
                            }
                            return;
                        case 31:
                            textView.setCompoundDrawablePadding(b.a().a(attributeSet.getAttributeValue(i)));
                            return;
                        default:
                            return;
                    }
            }
        } catch (Exception e) {
            o0.b("AttributeUtil", e.getMessage());
        }
    }

    private static void a(ImageView imageView, com.mbridge.msdk.dycreator.engine.c cVar, AttributeSet attributeSet, int i) {
        try {
            int i2 = C0165a.a[cVar.ordinal()];
            if (i2 == 32) {
                b.a().a(attributeSet.getAttributeValue(i), imageView);
            } else if (i2 == 33) {
                String attributeValue = attributeSet.getAttributeValue(i);
                if (TextUtils.isEmpty(attributeValue)) {
                    return;
                }
                if (attributeValue.equals("fitXY")) {
                    imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                } else if (attributeValue.equals("centerInside")) {
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                } else if (attributeValue.equals("centerCrop")) {
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                } else if (attributeValue.equals("fitStart")) {
                    imageView.setScaleType(ImageView.ScaleType.FIT_START);
                }
            }
        } catch (Exception e) {
            o0.b("AttributeUtil", e.getMessage());
        }
    }

    private static void a(ListView listView, com.mbridge.msdk.dycreator.engine.c cVar, AttributeSet attributeSet, int i) {
        try {
            int i2 = C0165a.a[cVar.ordinal()];
            if (i2 == 25) {
                listView.setMotionEventSplittingEnabled(!attributeSet.getAttributeValue(i).equals(PdfBoolean.FALSE));
            } else if (i2 != 26) {
                switch (i2) {
                    case 34:
                        String attributeValue = attributeSet.getAttributeValue(i);
                        if (!TextUtils.isEmpty(attributeValue) && attributeValue.startsWith("@null")) {
                            listView.setDivider((Drawable) null);
                            return;
                        }
                        return;
                    case 35:
                        String attributeValue2 = attributeSet.getAttributeValue(i);
                        if (!TextUtils.isEmpty(attributeValue2)) {
                            if (attributeValue2.equals("none")) {
                                listView.setVerticalScrollBarEnabled(false);
                            }
                            if (attributeValue2.equals(PdfBoolean.FALSE)) {
                                listView.setScrollbarFadingEnabled(false);
                                return;
                            }
                            return;
                        }
                        return;
                    case 36:
                        String attributeValue3 = attributeSet.getAttributeValue(i);
                        if (!TextUtils.isEmpty(attributeValue3)) {
                            listView.setSelector(b.a().d(attributeValue3));
                            return;
                        }
                        return;
                    default:
                        return;
                }
                o0.b("AttributeUtil", e.getMessage());
            } else {
                listView.setCacheColorHint(b.a().d(attributeSet.getAttributeValue(i)));
            }
        } catch (Exception e) {
            o0.b("AttributeUtil", e.getMessage());
        }
    }
}
