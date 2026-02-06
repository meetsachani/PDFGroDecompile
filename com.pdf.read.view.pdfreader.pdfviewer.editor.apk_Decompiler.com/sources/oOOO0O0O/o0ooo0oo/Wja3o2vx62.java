package oOOO0O0O.o0OOO0oO;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import com.five_corp.ad.internal.layouter.d;
import com.five_corp.ad.internal.layouter.i;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO0o0o.C3991HISPj7KHQ7;
import oOOO0O0O.o0OO0o0o.C3993Wja3o2vx62;
import oOOO0O0O.o0OO0oo0.R7N8DF4OVS;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOOOo.C4029OooO0oO;
import oOOO0O0O.o0OOOOo.C4032R7N8DF4OVS;
import oOOO0O0O.o0OOOOo.OooO00o;
import oOOO0O0O.o0OOOOoo.C4039HISPj7KHQ7;

public final class Wja3o2vx62 implements i {
    public final HashMap BsUTWEAMAI = new HashMap();
    public final C4017HISPj7KHQ7 DxDJysLV5r;
    public final C4018HISPj7KHQ7 HISPj7KHQ7;
    public int OooO00o;
    public final DxDJysLV5r OooO0O0;
    public final C4039HISPj7KHQ7 OooO0OO;
    public DxDJysLV5r OooO0Oo;
    public int OyIbF7L6XB;
    public final C4029OooO0oO R7N8DF4OVS;
    public final d SJowARcXwM;
    public final Context Wja3o2vx62;
    public C3993Wja3o2vx62 cWbN6pumKk;
    public final Handler eyd3OXAZgV;

    public Wja3o2vx62(OooO00o oooO00o, Context context, C4017HISPj7KHQ7 hISPj7KHQ7, C4029OooO0oO oooO0oO, d dVar, DxDJysLV5r dxDJysLV5r, String str, C4039HISPj7KHQ7 hISPj7KHQ72, C3993Wja3o2vx62 wja3o2vx62, com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx622) {
        C4018HISPj7KHQ7 hISPj7KHQ73 = new C4018HISPj7KHQ7(this, context);
        this.HISPj7KHQ7 = hISPj7KHQ73;
        this.Wja3o2vx62 = context;
        this.eyd3OXAZgV = new Handler(Looper.getMainLooper());
        this.DxDJysLV5r = hISPj7KHQ7;
        this.R7N8DF4OVS = oooO0oO;
        this.SJowARcXwM = dVar;
        this.OooO0O0 = dxDJysLV5r;
        this.OooO0OO = hISPj7KHQ72;
        this.cWbN6pumKk = wja3o2vx62;
        ((R7N8DF4OVS) wja3o2vx622.o0000OO).HISPj7KHQ7.add(new WeakReference(this));
        this.OooO0Oo = (DxDJysLV5r) wja3o2vx622.o0000OOO;
        oooO00o.addView(hISPj7KHQ73);
        BitmapDrawable Wja3o2vx622 = C3595DxDJysLV5r.Wja3o2vx62(str, context.getResources(), hISPj7KHQ7);
        if (Wja3o2vx622 != null) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClickable(false);
            frameLayout.setFocusable(false);
            frameLayout.setBackground(Wja3o2vx622);
            oooO00o.addView(frameLayout);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0066  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean DxDJysLV5r(oOOO0O0O.o0OOO0oO.DxDJysLV5r r7, oOOO0O0O.o000O.SJowARcXwM r8) {
        /*
            r0 = 1
            if (r8 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.Object r1 = r8.o0000OOO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB) r1
            int r2 = r1.o0000OO
            int r2 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r2)
            r3 = 2
            r4 = 0
            if (r2 == 0) goto L_0x0063
            if (r2 == r0) goto L_0x0060
            if (r2 == r3) goto L_0x005c
            r5 = 3
            java.lang.Object r6 = r1.o0000OOO
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r2 == r5) goto L_0x0031
            r1 = 4
            if (r2 == r1) goto L_0x0021
            goto L_0x005a
        L_0x0021:
            if (r6 != 0) goto L_0x0024
            goto L_0x005a
        L_0x0024:
            int r1 = r6.intValue()
            int r2 = r7.HISPj7KHQ7
            if (r1 > r2) goto L_0x005a
            boolean r1 = r7.BsUTWEAMAI
            if (r1 != 0) goto L_0x005a
            goto L_0x0063
        L_0x0031:
            if (r6 != 0) goto L_0x0034
            goto L_0x005a
        L_0x0034:
            java.lang.Object r1 = r1.o0000OOo
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L_0x004d
            int r2 = r6.intValue()
            int r5 = r7.HISPj7KHQ7
            if (r2 > r5) goto L_0x005a
            int r1 = r1.intValue()
            if (r5 >= r1) goto L_0x005a
            boolean r1 = r7.BsUTWEAMAI
            if (r1 != 0) goto L_0x005a
            goto L_0x0063
        L_0x004d:
            int r1 = r6.intValue()
            int r2 = r7.HISPj7KHQ7
            if (r1 <= r2) goto L_0x0063
            boolean r1 = r7.BsUTWEAMAI
            if (r1 == 0) goto L_0x005a
            goto L_0x0063
        L_0x005a:
            r1 = r4
            goto L_0x0064
        L_0x005c:
            boolean r1 = r7.BsUTWEAMAI
            r1 = r1 ^ r0
            goto L_0x0064
        L_0x0060:
            boolean r1 = r7.BsUTWEAMAI
            goto L_0x0064
        L_0x0063:
            r1 = r0
        L_0x0064:
            if (r1 == 0) goto L_0x0097
            int r1 = r8.o0000OO0
            int r1 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r1)
            if (r1 == 0) goto L_0x007b
            if (r1 == r0) goto L_0x0078
            if (r1 == r3) goto L_0x0074
            r1 = r4
            goto L_0x007c
        L_0x0074:
            boolean r1 = r7.R7N8DF4OVS
            r1 = r1 ^ r0
            goto L_0x007c
        L_0x0078:
            boolean r1 = r7.R7N8DF4OVS
            goto L_0x007c
        L_0x007b:
            r1 = r0
        L_0x007c:
            if (r1 == 0) goto L_0x0097
            int r8 = r8.o0000OO
            int r8 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r8)
            if (r8 == 0) goto L_0x0093
            if (r8 == r0) goto L_0x0090
            if (r8 == r3) goto L_0x008c
            r7 = r4
            goto L_0x0094
        L_0x008c:
            boolean r7 = r7.cWbN6pumKk
            r7 = r7 ^ r0
            goto L_0x0094
        L_0x0090:
            boolean r7 = r7.cWbN6pumKk
            goto L_0x0094
        L_0x0093:
            r7 = r0
        L_0x0094:
            if (r7 == 0) goto L_0x0097
            goto L_0x0098
        L_0x0097:
            r0 = r4
        L_0x0098:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOO0oO.Wja3o2vx62.DxDJysLV5r(oOOO0O0O.o0OOO0oO.DxDJysLV5r, oOOO0O0O.o000O.SJowARcXwM):boolean");
    }

    public final C3991HISPj7KHQ7 HISPj7KHQ7(float f, float f2) {
        C4018HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        double width = ((double) hISPj7KHQ7.getWidth()) / ((double) this.cWbN6pumKk.HISPj7KHQ7);
        double height = (double) hISPj7KHQ7.getHeight();
        C3993Wja3o2vx62 wja3o2vx62 = this.cWbN6pumKk;
        double d = height / ((double) wja3o2vx62.Wja3o2vx62);
        Iterator it2 = wja3o2vx62.DxDJysLV5r.iterator();
        C3991HISPj7KHQ7 hISPj7KHQ72 = null;
        while (it2.hasNext()) {
            C3991HISPj7KHQ7 hISPj7KHQ73 = (C3991HISPj7KHQ7) it2.next();
            if (DxDJysLV5r(this.OooO0Oo, hISPj7KHQ73.cWbN6pumKk)) {
                int i = hISPj7KHQ73.Wja3o2vx62;
                double d2 = (double) f;
                if (((double) i) * width <= d2 && d2 <= ((double) (i + hISPj7KHQ73.BsUTWEAMAI)) * width) {
                    int i2 = hISPj7KHQ73.eyd3OXAZgV;
                    double d3 = (double) f2;
                    if (((double) i2) * d <= d3 && d3 <= ((double) (i2 + hISPj7KHQ73.R7N8DF4OVS)) * d) {
                        if (hISPj7KHQ72 == null || hISPj7KHQ72.DxDJysLV5r < hISPj7KHQ73.DxDJysLV5r) {
                            hISPj7KHQ72 = hISPj7KHQ73;
                        }
                    }
                }
            }
        }
        return hISPj7KHQ72;
    }

    public final void Wja3o2vx62() {
        C4018HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        hISPj7KHQ7.getParent();
        hISPj7KHQ7.setClickable(true);
        hISPj7KHQ7.setOnTouchListener(new C4032R7N8DF4OVS(this.Wja3o2vx62, new oOOO0O0O.o0OO.R7N8DF4OVS(this, 9), this.DxDJysLV5r));
        hISPj7KHQ7.setBackgroundColor(0);
        C4029OooO0oO oooO0oO = this.R7N8DF4OVS;
        if (oooO0oO.getParent() != hISPj7KHQ7) {
            oOOO0O0O.oOOO0OO0.Wja3o2vx62.cWbN6pumKk(oooO0oO);
            hISPj7KHQ7.addView(oooO0oO);
            eyd3OXAZgV(hISPj7KHQ7.getWidth(), hISPj7KHQ7.getHeight());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: android.widget.TextView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v9, resolved type: android.widget.TextView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: android.widget.TextView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: android.widget.TextView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v19, resolved type: android.widget.TextView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v37, resolved type: oOOO0O0O.o0OO0ooo.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v38, resolved type: oOOO0O0O.o0OOOOo.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v39, resolved type: android.webkit.WebView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v40, resolved type: android.widget.FrameLayout} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v41, resolved type: oOOO0O0O.o0OOOOo.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v42, resolved type: oOOO0O0O.o0OOOOo.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v43, resolved type: android.widget.HorizontalScrollView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v45, resolved type: oOOO0O0O.o0OO0ooo.Wja3o2vx62} */
    /* JADX WARNING: type inference failed for: r9v36, types: [android.view.View$OnLongClickListener, java.lang.Object] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x02e6, code lost:
        if (r8 == null) goto L_0x032b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x02ed, code lost:
        if (r7.HISPj7KHQ7.HISPj7KHQ7 == 3) goto L_0x032b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x02ef, code lost:
        r1.BsUTWEAMAI.put(r7, r8);
        r9 = r1.OooO0OO;
        r10 = r7.SJowARcXwM;
        r11 = r9.cWbN6pumKk;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x02fa, code lost:
        monitor-enter(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:?, code lost:
        r12 = r9.OyIbF7L6XB;
        r12.getClass();
        r13 = new java.util.HashSet();
        r12.Wja3o2vx62(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x030c, code lost:
        if (r13.contains(r8) == false) goto L_0x0312;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x030e, code lost:
        monitor-exit(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0310, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0315, code lost:
        if (r9.Wja3o2vx62 != 2) goto L_0x031a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0317, code lost:
        if (r10 != 0) goto L_0x031a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x031a, code lost:
        r9.OyIbF7L6XB.HISPj7KHQ7.add(new java.lang.ref.WeakReference(r8));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0326, code lost:
        monitor-exit(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x0329, code lost:
        throw r0;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0390  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0394  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(int r24, int r25) {
        /*
            r23 = this;
            r1 = r23
            r0 = r24
            if (r0 == 0) goto L_0x03cc
            if (r25 != 0) goto L_0x000a
            goto L_0x03cc
        L_0x000a:
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r2 = r1.cWbN6pumKk
            java.util.ArrayList r3 = r2.eyd3OXAZgV
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB
            r5 = 16
            r4.<init>(r5)
            java.util.Collections.sort(r3, r4)
            java.util.ArrayList r3 = r2.eyd3OXAZgV
            java.util.Iterator r3 = r3.iterator()
            r4 = 0
            r5 = r4
            r6 = r5
        L_0x0021:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L_0x03cc
            java.lang.Object r7 = r3.next()
            oOOO0O0O.o0OO0o0o.BsUTWEAMAI r7 = (oOOO0O0O.o0OO0o0o.C3989BsUTWEAMAI) r7
            java.util.HashMap r8 = r1.BsUTWEAMAI
            java.lang.Object r8 = r8.get(r7)
            android.view.View r8 = (android.view.View) r8
            oOOO0O0O.o0OOO0oO.DxDJysLV5r r9 = r1.OooO0Oo
            oOOO0O0O.o000O.SJowARcXwM r10 = r7.cWbN6pumKk
            boolean r9 = DxDJysLV5r(r9, r10)
            if (r9 != 0) goto L_0x0045
            oOOO0O0O.oOOO0OO0.Wja3o2vx62.cWbN6pumKk(r8)
            r10 = r4
            goto L_0x03c9
        L_0x0045:
            r9 = 1
            if (r8 != 0) goto L_0x032a
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r12 = r7.HISPj7KHQ7
            int r12 = r12.HISPj7KHQ7
            int r12 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r12)
            r14 = -1
            switch(r12) {
                case 0: goto L_0x0259;
                case 1: goto L_0x023f;
                case 2: goto L_0x0230;
                case 3: goto L_0x0132;
                case 4: goto L_0x010d;
                case 5: goto L_0x00f4;
                case 6: goto L_0x00d4;
                case 7: goto L_0x0069;
                case 8: goto L_0x0055;
                default: goto L_0x0054;
            }
        L_0x0054:
            goto L_0x0066
        L_0x0055:
            oOOO0O0O.o0OO.DxDJysLV5r r12 = r1.OooO0O0
            oOOO0O0O.o0OO0o0.HISPj7KHQ7 r14 = r12.HISPj7KHQ7
            oOOO0O0O.o0OO0o0.cWbN6pumKk r14 = r14.OooO0Oo
            if (r14 != 0) goto L_0x005e
            goto L_0x0066
        L_0x005e:
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r8 = r12.cWbN6pumKk
            android.content.Context r12 = r1.Wja3o2vx62
            oOOO0O0O.o0OO0ooo.Wja3o2vx62 r8 = r8.OooO0O0(r12, r14)
        L_0x0066:
            r4 = 0
            goto L_0x02e6
        L_0x0069:
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r12 = r7.HISPj7KHQ7
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r12 = r12.SJowARcXwM
            if (r12 != 0) goto L_0x0070
            goto L_0x0066
        L_0x0070:
            android.widget.HorizontalScrollView r8 = new android.widget.HorizontalScrollView
            android.content.Context r15 = r1.Wja3o2vx62
            r8.<init>(r15)
            java.lang.Object r15 = r12.o0000OOO
            java.lang.String r15 = (java.lang.String) r15
            if (r15 == 0) goto L_0x0084
            int r15 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.eyd3OXAZgV(r15)
            r8.setBackgroundColor(r15)
        L_0x0084:
            android.widget.LinearLayout r15 = new android.widget.LinearLayout
            android.content.Context r10 = r1.Wja3o2vx62
            r15.<init>(r10)
            r15.setOrientation(r4)
            android.view.ViewGroup$LayoutParams r10 = new android.view.ViewGroup$LayoutParams
            r13 = -2
            r10.<init>(r13, r14)
            r8.addView(r15, r10)
            java.lang.Object r10 = r12.o0000OO
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            java.util.Iterator r10 = r10.iterator()
            r12 = r9
        L_0x00a0:
            boolean r16 = r10.hasNext()
            if (r16 == 0) goto L_0x0066
            java.lang.Object r16 = r10.next()
            r11 = r16
            oOOO0O0O.o0OO0o0.cWbN6pumKk r11 = (oOOO0O0O.o0OO0o0.C3979cWbN6pumKk) r11
            oOOO0O0O.o0OO.DxDJysLV5r r4 = r1.OooO0O0
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r4 = r4.cWbN6pumKk
            android.content.Context r13 = r1.Wja3o2vx62
            oOOO0O0O.o0OO0ooo.Wja3o2vx62 r4 = r4.OooO0O0(r13, r11)
            android.widget.ImageView$ScaleType r11 = android.widget.ImageView.ScaleType.FIT_CENTER
            r4.setScaleType(r11)
            r4.setAdjustViewBounds(r9)
            android.widget.LinearLayout$LayoutParams r11 = new android.widget.LinearLayout$LayoutParams
            r13 = -2
            r11.<init>(r13, r14)
            if (r12 == 0) goto L_0x00ca
            r12 = 0
            goto L_0x00ce
        L_0x00ca:
            r13 = 16
            r11.leftMargin = r13
        L_0x00ce:
            r15.addView(r4, r11)
            r4 = 0
            r13 = -2
            goto L_0x00a0
        L_0x00d4:
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r4 = r7.HISPj7KHQ7
            com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI r4 = r4.cWbN6pumKk
            if (r4 != 0) goto L_0x00db
            goto L_0x0066
        L_0x00db:
            oOOO0O0O.o0OOOOo.cWbN6pumKk r8 = new oOOO0O0O.o0OOOOo.cWbN6pumKk
            android.content.Context r4 = r1.Wja3o2vx62
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r10 = r7.HISPj7KHQ7
            com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI r10 = r10.cWbN6pumKk
            oOOO0O0O.o0OO.DxDJysLV5r r11 = r1.OooO0O0
            oOOO0O0O.o0OO0o0.HISPj7KHQ7 r11 = r11.HISPj7KHQ7
            java.lang.Integer r11 = r11.BsUTWEAMAI
            int r11 = r11.intValue()
            oOOO0O0O.o0OOO0Oo.HISPj7KHQ7 r12 = r1.DxDJysLV5r
            r8.<init>(r4, r10, r11, r12)
            goto L_0x0066
        L_0x00f4:
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r4 = r7.HISPj7KHQ7
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r4 = r4.R7N8DF4OVS
            if (r4 != 0) goto L_0x00fc
            goto L_0x0066
        L_0x00fc:
            oOOO0O0O.o0OOOOo.OyIbF7L6XB r8 = new oOOO0O0O.o0OOOOo.OyIbF7L6XB
            android.content.Context r4 = r1.Wja3o2vx62
            oOOO0O0O.o0OO.DxDJysLV5r r10 = r1.OooO0O0
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r10 = r10.cWbN6pumKk
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r11 = r7.HISPj7KHQ7
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r11 = r11.R7N8DF4OVS
            r8.<init>(r4, r10, r11)
            goto L_0x0066
        L_0x010d:
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r4 = r7.HISPj7KHQ7
            oOOO0O0O.o0OO0o0o.DxDJysLV5r r4 = r4.BsUTWEAMAI
            if (r4 != 0) goto L_0x0115
            goto L_0x0066
        L_0x0115:
            java.util.ArrayList r8 = r4.Wja3o2vx62
            int r8 = r8.size()
            if (r8 != 0) goto L_0x0121
            r4 = 0
            r8 = 0
            goto L_0x02e6
        L_0x0121:
            android.widget.FrameLayout r8 = new android.widget.FrameLayout
            android.content.Context r10 = r1.Wja3o2vx62
            r8.<init>(r10)
            oOOO0O0O.o00OoO.R7N8DF4OVS r10 = new oOOO0O0O.o00OoO.R7N8DF4OVS
            r10.<init>(r1, r4, r8)
            r10.run()
            goto L_0x0066
        L_0x0132:
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r4 = r7.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r4 = r4.DxDJysLV5r
            if (r4 != 0) goto L_0x013a
            goto L_0x0066
        L_0x013a:
            android.webkit.WebView r8 = new android.webkit.WebView
            android.content.Context r10 = r1.Wja3o2vx62
            r8.<init>(r10)
            oOOO0O0O.o0OO.DxDJysLV5r r10 = r1.OooO0O0
            oOOO0O0O.o0OO0ooo.R7N8DF4OVS r10 = r10.R7N8DF4OVS
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "<html><head><meta charset='utf-8' />"
            r11.<init>(r12)
            int r12 = r4.o0000OO
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            java.lang.String r13 = "<meta name='viewport' content='width=%dpx' />"
            java.lang.String r12 = java.lang.String.format(r13, r12)
            r11.append(r12)
            java.lang.String r12 = "</head><body style='margin:0;padding:0'>"
            r11.append(r12)
            java.lang.Object r12 = r4.o0000OOo
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r4 = r4.o0000OOO
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 == 0) goto L_0x01db
            java.util.Iterator r4 = r4.iterator()
        L_0x0172:
            boolean r13 = r4.hasNext()
            if (r13 == 0) goto L_0x01db
            java.lang.Object r13 = r4.next()
            oOOO0O0O.o0OO0o0.cWbN6pumKk r13 = (oOOO0O0O.o0OO0o0.C3979cWbN6pumKk) r13
            java.util.HashMap r15 = r10.HISPj7KHQ7
            java.lang.Object r15 = r15.get(r13)
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r15 = (oOOO0O0O.o0OO0ooo.C4007BsUTWEAMAI) r15
            if (r15 == 0) goto L_0x01d6
            java.lang.Object r14 = r15.HISPj7KHQ7
            monitor-enter(r14)
            boolean r9 = r15.BsUTWEAMAI     // Catch:{ all -> 0x0195 }
            if (r9 != 0) goto L_0x0197
            boolean r9 = r15.DxDJysLV5r     // Catch:{ all -> 0x0195 }
            if (r9 == 0) goto L_0x0197
            r9 = 1
            goto L_0x0198
        L_0x0195:
            r0 = move-exception
            goto L_0x01d9
        L_0x0197:
            r9 = 0
        L_0x0198:
            monitor-exit(r14)     // Catch:{ all -> 0x0195 }
            if (r9 == 0) goto L_0x01d6
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r9 = r15.eyd3OXAZgV
            java.lang.Object r14 = r9.o0000OO
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r14 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) r14
            r14.getClass()
            java.io.File r15 = new java.io.File
            java.lang.Object r14 = r14.o0000OO
            java.io.File r14 = (java.io.File) r14
            java.lang.Object r9 = r9.o0000OOO
            java.lang.String r9 = (java.lang.String) r9
            r15.<init>(r14, r9)
            java.lang.String r9 = r15.getAbsolutePath()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "{{resource:"
            r14.<init>(r15)
            java.lang.String r13 = r13.Wja3o2vx62
            java.lang.String r15 = "}}"
            java.lang.String r13 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r14, r13, r15)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "file://"
            r14.<init>(r15)
            r14.append(r9)
            java.lang.String r9 = r14.toString()
            java.lang.String r12 = r12.replace(r13, r9)
        L_0x01d6:
            r9 = 1
            r14 = -1
            goto L_0x0172
        L_0x01d9:
            monitor-exit(r14)     // Catch:{ all -> 0x0195 }
            throw r0
        L_0x01db:
            java.lang.String r4 = "</body></html>"
            java.lang.String r19 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r11, r12, r4)
            android.webkit.WebSettings r4 = r8.getSettings()
            r9 = 1
            r4.setJavaScriptEnabled(r9)
            r4.setUseWideViewPort(r9)
            r4.setLoadWithOverviewMode(r9)
            r10 = 0
            r4.setSupportZoom(r10)
            r4 = -1
            r8.setBackgroundColor(r4)
            r8.setScrollBarStyle(r10)
            r4 = 8
            r8.setVisibility(r4)
            r4 = 0
            r8.setLayerType(r9, r4)
            oOOO0O0O.o0OOOOo.OooO0OO r9 = new oOOO0O0O.o0OOOOo.OooO0OO
            r9.<init>()
            r8.setOnLongClickListener(r9)
            com.facebook.internal.OooOOoo r9 = new com.facebook.internal.OooOOoo
            r10 = 1
            r9.<init>(r1, r10)
            r8.setWebViewClient(r9)
            java.lang.String r21 = "UTF-8"
            java.lang.String r22 = ""
            java.lang.String r18 = ""
            java.lang.String r20 = "text/html"
            r17 = r8
            r17.loadDataWithBaseURL(r18, r19, r20, r21, r22)
            r9 = 0
            r8.setVerticalScrollBarEnabled(r9)
            r8.setHorizontalScrollBarEnabled(r9)
            r8.setBackgroundColor(r9)
            r8.setVisibility(r9)
            goto L_0x02e6
        L_0x0230:
            r4 = 0
            oOOO0O0O.o0OOOOo.OooO0oO r9 = r1.R7N8DF4OVS
            android.view.ViewParent r9 = r9.getParent()
            oOOO0O0O.o0OOO0oO.HISPj7KHQ7 r10 = r1.HISPj7KHQ7
            if (r9 != r10) goto L_0x02e6
            oOOO0O0O.o0OOOOo.OooO0oO r8 = r1.R7N8DF4OVS
            goto L_0x02e6
        L_0x023f:
            r4 = 0
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r9 = r7.HISPj7KHQ7
            oOOO0O0O.o0OO0o0.cWbN6pumKk r9 = r9.eyd3OXAZgV
            if (r9 != 0) goto L_0x0248
            goto L_0x02e6
        L_0x0248:
            oOOO0O0O.o0OO.DxDJysLV5r r8 = r1.OooO0O0
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r8 = r8.cWbN6pumKk
            android.content.Context r10 = r1.Wja3o2vx62
            oOOO0O0O.o0OO0ooo.Wja3o2vx62 r8 = r8.OooO0O0(r10, r9)
            android.widget.ImageView$ScaleType r9 = android.widget.ImageView.ScaleType.FIT_XY
            r8.setScaleType(r9)
            goto L_0x02e6
        L_0x0259:
            r4 = 0
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r9 = r7.HISPj7KHQ7
            oOOO0O0O.o0OO0o0o.R7N8DF4OVS r9 = r9.Wja3o2vx62
            if (r9 != 0) goto L_0x0262
            goto L_0x02e6
        L_0x0262:
            java.lang.String r8 = r9.HISPj7KHQ7
            java.lang.String r10 = "<br>"
            java.lang.String r11 = "\n"
            java.lang.String r8 = r8.replace(r10, r11)
            int r10 = r9.DxDJysLV5r
            int r10 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r10)
            if (r10 == 0) goto L_0x02a2
            r11 = 1
            if (r10 == r11) goto L_0x029e
            r12 = 2
            if (r10 != r12) goto L_0x027e
            r10 = 8388613(0x800005, float:1.175495E-38)
            goto L_0x02a4
        L_0x027e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            int r2 = r9.DxDJysLV5r
            if (r2 == r11) goto L_0x0292
            if (r2 == r12) goto L_0x028f
            r3 = 3
            if (r2 == r3) goto L_0x028c
            java.lang.String r2 = "null"
            goto L_0x0294
        L_0x028c:
            java.lang.String r2 = "END"
            goto L_0x0294
        L_0x028f:
            java.lang.String r2 = "START"
            goto L_0x0294
        L_0x0292:
            java.lang.String r2 = "CENTER"
        L_0x0294:
            java.lang.String r3 = "Unsupported gravity "
            java.lang.String r2 = r3.concat(r2)
            r0.<init>(r2)
            throw r0
        L_0x029e:
            r10 = 8388611(0x800003, float:1.1754948E-38)
            goto L_0x02a4
        L_0x02a2:
            r10 = 17
        L_0x02a4:
            android.content.Context r11 = r1.Wja3o2vx62
            java.lang.String r12 = r9.Wja3o2vx62
            java.lang.String r13 = r9.eyd3OXAZgV
            boolean r14 = r9.BsUTWEAMAI
            boolean r9 = r9.R7N8DF4OVS
            android.widget.TextView r15 = new android.widget.TextView
            r15.<init>(r11)
            r15.setText(r8)
            int r8 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.eyd3OXAZgV(r12)
            r15.setTextColor(r8)
            if (r9 == 0) goto L_0x02c4
            android.graphics.Typeface r8 = android.graphics.Typeface.DEFAULT_BOLD
            r15.setTypeface(r8)
        L_0x02c4:
            android.graphics.drawable.GradientDrawable r8 = new android.graphics.drawable.GradientDrawable
            r8.<init>()
            int r9 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.eyd3OXAZgV(r13)
            r8.setColor(r9)
            r9 = 1084227584(0x40a00000, float:5.0)
            r8.setCornerRadius(r9)
            if (r14 == 0) goto L_0x02df
            int r9 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.eyd3OXAZgV(r12)
            r11 = 1
            r8.setStroke(r11, r9)
        L_0x02df:
            r15.setBackground(r8)
            r15.setGravity(r10)
            r8 = r15
        L_0x02e6:
            if (r8 == 0) goto L_0x032b
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r9 = r7.HISPj7KHQ7
            int r9 = r9.HISPj7KHQ7
            r10 = 3
            if (r9 == r10) goto L_0x032b
            java.util.HashMap r9 = r1.BsUTWEAMAI
            r9.put(r7, r8)
            oOOO0O0O.o0OOOOoo.HISPj7KHQ7 r9 = r1.OooO0OO
            int r10 = r7.SJowARcXwM
            java.lang.Object r11 = r9.cWbN6pumKk
            monitor-enter(r11)
            oOOO0O0O.o0OO0oo0.R7N8DF4OVS r12 = r9.OyIbF7L6XB     // Catch:{ all -> 0x0310 }
            r12.getClass()     // Catch:{ all -> 0x0310 }
            java.util.HashSet r13 = new java.util.HashSet     // Catch:{ all -> 0x0310 }
            r13.<init>()     // Catch:{ all -> 0x0310 }
            r12.Wja3o2vx62(r13)     // Catch:{ all -> 0x0310 }
            boolean r12 = r13.contains(r8)     // Catch:{ all -> 0x0310 }
            if (r12 == 0) goto L_0x0312
        L_0x030e:
            monitor-exit(r11)     // Catch:{ all -> 0x0310 }
            goto L_0x032b
        L_0x0310:
            r0 = move-exception
            goto L_0x0328
        L_0x0312:
            int r12 = r9.Wja3o2vx62     // Catch:{ all -> 0x0310 }
            r13 = 2
            if (r12 != r13) goto L_0x031a
            if (r10 != 0) goto L_0x031a
            goto L_0x030e
        L_0x031a:
            oOOO0O0O.o0OO0oo0.R7N8DF4OVS r9 = r9.OyIbF7L6XB     // Catch:{ all -> 0x0310 }
            java.util.ArrayList r9 = r9.HISPj7KHQ7     // Catch:{ all -> 0x0310 }
            java.lang.ref.WeakReference r10 = new java.lang.ref.WeakReference     // Catch:{ all -> 0x0310 }
            r10.<init>(r8)     // Catch:{ all -> 0x0310 }
            r9.add(r10)     // Catch:{ all -> 0x0310 }
            monitor-exit(r11)     // Catch:{ all -> 0x0310 }
            goto L_0x032b
        L_0x0328:
            monitor-exit(r11)     // Catch:{ all -> 0x0310 }
            throw r0
        L_0x032a:
            r4 = 0
        L_0x032b:
            if (r8 == 0) goto L_0x0341
            int r9 = r7.BsUTWEAMAI
            int r9 = r9 * r0
            int r10 = r2.HISPj7KHQ7
            int r9 = r9 / r10
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r10 = r7.HISPj7KHQ7
            int r11 = r10.HISPj7KHQ7
            r12 = 1
            if (r11 != r12) goto L_0x0362
            r11 = r8
            android.widget.TextView r11 = (android.widget.TextView) r11
            oOOO0O0O.o0OO0o0o.R7N8DF4OVS r10 = r10.Wja3o2vx62
            if (r10 != 0) goto L_0x0344
        L_0x0341:
            r10 = 0
            goto L_0x03c9
        L_0x0344:
            java.lang.Integer r10 = r10.cWbN6pumKk
            if (r10 == 0) goto L_0x0357
            int r4 = r10.intValue()
            float r4 = (float) r4
            float r10 = (float) r0
            float r4 = r4 * r10
            int r10 = r2.HISPj7KHQ7
            float r10 = (float) r10
            float r4 = r4 / r10
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
        L_0x0357:
            if (r4 == 0) goto L_0x0362
            float r4 = r4.floatValue()
            r10 = 0
            r11.setTextSize(r10, r4)
            goto L_0x0363
        L_0x0362:
            r10 = 0
        L_0x0363:
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            int r11 = r7.R7N8DF4OVS
            int r11 = r11 * r25
            int r13 = r2.Wja3o2vx62
            int r11 = r11 / r13
            r4.<init>(r9, r11)
            int r9 = r7.Wja3o2vx62
            int r9 = r9 * r0
            int r11 = r2.HISPj7KHQ7
            int r9 = r9 / r11
            r4.leftMargin = r9
            int r9 = r7.eyd3OXAZgV
            int r9 = r9 * r25
            int r11 = r2.Wja3o2vx62
            int r9 = r9 / r11
            r4.topMargin = r9
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r7 = r7.HISPj7KHQ7
            int r7 = r7.HISPj7KHQ7
            r9 = 3
            if (r7 == r9) goto L_0x0394
            android.view.ViewParent r7 = r8.getParent()
            oOOO0O0O.o0OOO0oO.HISPj7KHQ7 r9 = r1.HISPj7KHQ7
            if (r7 != r9) goto L_0x0390
            goto L_0x0394
        L_0x0390:
            r9.addView(r8, r4)
            goto L_0x03c7
        L_0x0394:
            android.view.ViewGroup$LayoutParams r7 = r8.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r7 = (android.widget.FrameLayout.LayoutParams) r7
            int r9 = r4.width
            int r11 = r7.width
            if (r9 != r11) goto L_0x03b2
            int r9 = r4.height
            int r11 = r7.height
            if (r9 != r11) goto L_0x03b2
            int r9 = r4.leftMargin
            int r11 = r7.leftMargin
            if (r9 != r11) goto L_0x03b2
            int r9 = r4.topMargin
            int r7 = r7.topMargin
            if (r9 == r7) goto L_0x03b5
        L_0x03b2:
            r8.setLayoutParams(r4)
        L_0x03b5:
            if (r6 != 0) goto L_0x03c0
            oOOO0O0O.o0OOO0oO.HISPj7KHQ7 r4 = r1.HISPj7KHQ7
            int r4 = r4.indexOfChild(r8)
            if (r4 == r5) goto L_0x03c0
            r6 = r12
        L_0x03c0:
            if (r6 == 0) goto L_0x03c7
            oOOO0O0O.o0OOO0oO.HISPj7KHQ7 r4 = r1.HISPj7KHQ7
            r4.bringChildToFront(r8)
        L_0x03c7:
            int r5 = r5 + 1
        L_0x03c9:
            r4 = r10
            goto L_0x0021
        L_0x03cc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOO0oO.Wja3o2vx62.eyd3OXAZgV(int, int):void");
    }
}
