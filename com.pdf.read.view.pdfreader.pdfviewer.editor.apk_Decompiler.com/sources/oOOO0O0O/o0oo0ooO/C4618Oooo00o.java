package oOOO0O0O.o0Oo0OOo;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0OOOOo.C4024BsUTWEAMAI;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0OOo.Oooo00o  reason: case insensitive filesystem */
public final class C4618Oooo00o extends FrameLayout implements C4612OooOoOO {
    private static final float CSS_LINE_HEIGHT = 1.2f;
    private static final String DEFAULT_BACKGROUND_CSS_CLASS = "default_bg";
    private float bottomPaddingFraction = 0.08f;
    private final C4587DxDJysLV5r canvasSubtitleOutput;
    private float defaultTextSize = 0.0533f;
    private int defaultTextSizeType = 0;
    private C4586BsUTWEAMAI style = C4586BsUTWEAMAI.cWbN6pumKk;
    private List<C4567Wja3o2vx62> textCues = Collections.emptyList();
    private final WebView webView;

    public C4618Oooo00o(Context context) {
        super(context, (AttributeSet) null);
        C4587DxDJysLV5r dxDJysLV5r = new C4587DxDJysLV5r(context);
        this.canvasSubtitleOutput = dxDJysLV5r;
        C4024BsUTWEAMAI bsUTWEAMAI = new C4024BsUTWEAMAI(context, (AttributeSet) null);
        this.webView = bsUTWEAMAI;
        bsUTWEAMAI.setBackgroundColor(0);
        addView(dxDJysLV5r);
        addView(bsUTWEAMAI);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01f5, code lost:
        if (r1 != false) goto L_0x01f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01f7, code lost:
        r5 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01fa, code lost:
        r5 = "left";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01fc, code lost:
        r25 = r5;
        r23 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0201, code lost:
        if (r1 != false) goto L_0x01fa;
     */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x05f4  */
    /* JADX WARNING: Removed duplicated region for block: B:261:0x0632  */
    /* JADX WARNING: Removed duplicated region for block: B:268:0x0655  */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x0677  */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x06ab  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r() {
        /*
            r45 = this;
            r0 = r45
            r1 = 1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            oOOO0O0O.o0Oo0OOo.BsUTWEAMAI r3 = r0.style
            int r3 = r3.HISPj7KHQ7
            java.lang.String r3 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo0O0(r3)
            int r4 = r0.defaultTextSizeType
            float r5 = r0.defaultTextSize
            java.lang.String r4 = r0.Wja3o2vx62(r5, r4)
            r5 = 1067030938(0x3f99999a, float:1.2)
            java.lang.Float r6 = java.lang.Float.valueOf(r5)
            oOOO0O0O.o0Oo0OOo.BsUTWEAMAI r7 = r0.style
            int r8 = r7.DxDJysLV5r
            r9 = 2
            java.lang.String r10 = "unset"
            r11 = 3
            int r7 = r7.BsUTWEAMAI
            if (r8 == r1) goto L_0x0061
            if (r8 == r9) goto L_0x0052
            if (r8 == r11) goto L_0x0043
            r12 = 4
            if (r8 == r12) goto L_0x0034
            r7 = r10
            goto L_0x0073
        L_0x0034:
            java.lang.String r7 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo0O0(r7)
            int r8 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r8 = java.util.Locale.US
            java.lang.String r8 = "-0.05em -0.05em 0.15em "
            java.lang.String r7 = r8.concat(r7)
            goto L_0x0073
        L_0x0043:
            java.lang.String r7 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo0O0(r7)
            int r8 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r8 = java.util.Locale.US
            java.lang.String r8 = "0.06em 0.08em 0.15em "
            java.lang.String r7 = r8.concat(r7)
            goto L_0x0073
        L_0x0052:
            java.lang.String r7 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo0O0(r7)
            int r8 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r8 = java.util.Locale.US
            java.lang.String r8 = "0.1em 0.12em 0.15em "
            java.lang.String r7 = r8.concat(r7)
            goto L_0x0073
        L_0x0061:
            java.lang.String r7 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo0O0(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            int r8 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r8 = java.util.Locale.US
            java.lang.String r12 = "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s"
            java.lang.String r7 = java.lang.String.format(r8, r12, r7)
        L_0x0073:
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r6, r7}
            int r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r6 = "<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>"
            java.lang.String r3 = java.lang.String.format(r4, r6, r3)
            r2.append(r3)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            oOOO0O0O.o0Oo0OOo.BsUTWEAMAI r4 = r0.style
            int r4 = r4.Wja3o2vx62
            java.lang.String r4 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo0O0(r4)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "background-color:"
            r6.<init>(r7)
            r6.append(r4)
            java.lang.String r4 = ";"
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            java.lang.String r8 = ".default_bg,.default_bg *"
            r3.put(r8, r6)
            r8 = 0
        L_0x00aa:
            java.util.List<oOOO0O0O.o0Oo0O0.Wja3o2vx62> r12 = r0.textCues
            int r12 = r12.size()
            if (r8 >= r12) goto L_0x06c4
            java.util.List<oOOO0O0O.o0Oo0O0.Wja3o2vx62> r12 = r0.textCues
            java.lang.Object r12 = r12.get(r8)
            oOOO0O0O.o0Oo0O0.Wja3o2vx62 r12 = (oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62) r12
            float r13 = r12.o0000o0
            r14 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r15 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            r16 = 1120403456(0x42c80000, float:100.0)
            if (r15 == 0) goto L_0x00c8
            float r13 = r13 * r16
            goto L_0x00ca
        L_0x00c8:
            r13 = 1112014848(0x42480000, float:50.0)
        L_0x00ca:
            r17 = -100
            int r15 = r12.o0000o0O
            if (r15 == r1) goto L_0x00d7
            if (r15 == r9) goto L_0x00d4
            r15 = 0
            goto L_0x00d9
        L_0x00d4:
            r15 = r17
            goto L_0x00d9
        L_0x00d7:
            r15 = -50
        L_0x00d9:
            float r11 = r12.o0000Oo0
            int r18 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            r19 = 1065353216(0x3f800000, float:1.0)
            r20 = 0
            java.lang.String r6 = "%.2f%%"
            int r14 = r12.o0000ooO
            if (r18 == 0) goto L_0x0155
            int r5 = r12.o0000Oo
            if (r5 == r1) goto L_0x011e
            float r11 = r11 * r16
            java.lang.Float r5 = java.lang.Float.valueOf(r11)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.util.Locale r11 = java.util.Locale.US
            java.lang.String r5 = java.lang.String.format(r11, r6, r5)
            int r11 = r12.o0000OoO
            if (r14 != r1) goto L_0x010e
            if (r11 == r1) goto L_0x0108
            if (r11 == r9) goto L_0x0105
            r11 = 0
            goto L_0x010a
        L_0x0105:
            r11 = r17
            goto L_0x010a
        L_0x0108:
            r11 = -50
        L_0x010a:
            int r11 = -r11
            r17 = r11
            goto L_0x0117
        L_0x010e:
            if (r11 == r1) goto L_0x0115
            if (r11 == r9) goto L_0x0117
            r17 = 0
            goto L_0x0117
        L_0x0115:
            r17 = -50
        L_0x0117:
            r26 = r5
            r1 = 0
            r5 = 1067030938(0x3f99999a, float:1.2)
            goto L_0x016c
        L_0x011e:
            int r5 = (r11 > r20 ? 1 : (r11 == r20 ? 0 : -1))
            java.lang.String r9 = "%.2fem"
            if (r5 < 0) goto L_0x013c
            r5 = 1067030938(0x3f99999a, float:1.2)
            float r11 = r11 * r5
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.util.Locale r1 = java.util.Locale.US
            java.lang.String r1 = java.lang.String.format(r1, r9, r11)
            r26 = r1
            r1 = 0
        L_0x0139:
            r17 = 0
            goto L_0x016c
        L_0x013c:
            r5 = 1067030938(0x3f99999a, float:1.2)
            float r1 = -r11
            float r1 = r1 - r19
            float r1 = r1 * r5
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.util.Locale r11 = java.util.Locale.US
            java.lang.String r1 = java.lang.String.format(r11, r9, r1)
            r26 = r1
            r1 = 1
            goto L_0x0139
        L_0x0155:
            float r1 = r0.bottomPaddingFraction
            float r19 = r19 - r1
            float r19 = r19 * r16
            java.lang.Float r1 = java.lang.Float.valueOf(r19)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.util.Locale r9 = java.util.Locale.US
            java.lang.String r1 = java.lang.String.format(r9, r6, r1)
            r26 = r1
            r1 = 0
        L_0x016c:
            float r9 = r12.o0000o0o
            r11 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r11 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r11 == 0) goto L_0x0188
            float r9 = r9 * r16
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.util.Locale r11 = java.util.Locale.US
            java.lang.String r6 = java.lang.String.format(r11, r6, r9)
        L_0x0185:
            r28 = r6
            goto L_0x018b
        L_0x0188:
            java.lang.String r6 = "fit-content"
            goto L_0x0185
        L_0x018b:
            java.lang.String r6 = "start"
            java.lang.String r9 = "end"
            java.lang.String r11 = "center"
            android.text.Layout$Alignment r5 = r12.o0000OO
            if (r5 != 0) goto L_0x019c
            r21 = r6
            r29 = r11
            r5 = 1
            r6 = 2
            goto L_0x01b7
        L_0x019c:
            int[] r21 = oOOO0O0O.o0Oo0OOo.C4617Oooo00O.HISPj7KHQ7
            int r5 = r5.ordinal()
            r5 = r21[r5]
            r21 = r6
            r6 = 1
            if (r5 == r6) goto L_0x01b3
            r6 = 2
            if (r5 == r6) goto L_0x01b0
            r29 = r11
        L_0x01ae:
            r5 = 1
            goto L_0x01b7
        L_0x01b0:
            r29 = r9
            goto L_0x01ae
        L_0x01b3:
            r6 = 2
            r29 = r21
            goto L_0x01ae
        L_0x01b7:
            if (r14 == r5) goto L_0x01c3
            if (r14 == r6) goto L_0x01c0
            java.lang.String r5 = "horizontal-tb"
        L_0x01bd:
            r30 = r5
            goto L_0x01c6
        L_0x01c0:
            java.lang.String r5 = "vertical-lr"
            goto L_0x01bd
        L_0x01c3:
            java.lang.String r5 = "vertical-rl"
            goto L_0x01bd
        L_0x01c6:
            int r5 = r12.o0000oOo
            float r6 = r12.o0000oo0
            java.lang.String r31 = r0.Wja3o2vx62(r6, r5)
            boolean r5 = r12.o0000oO0
            if (r5 == 0) goto L_0x01d5
            int r5 = r12.o0000oOO
            goto L_0x01d9
        L_0x01d5:
            oOOO0O0O.o0Oo0OOo.BsUTWEAMAI r5 = r0.style
            int r5 = r5.eyd3OXAZgV
        L_0x01d9:
            java.lang.String r32 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo0O0(r5)
            java.lang.String r5 = "right"
            java.lang.String r6 = "top"
            java.lang.String r22 = "left"
            r23 = r5
            r5 = 1
            if (r14 == r5) goto L_0x0201
            r5 = 2
            if (r14 == r5) goto L_0x01f5
            if (r1 == 0) goto L_0x01ef
            java.lang.String r6 = "bottom"
        L_0x01ef:
            r25 = r6
            r23 = r22
        L_0x01f3:
            r1 = 2
            goto L_0x0204
        L_0x01f5:
            if (r1 == 0) goto L_0x01fa
        L_0x01f7:
            r5 = r23
            goto L_0x01fc
        L_0x01fa:
            r5 = r22
        L_0x01fc:
            r25 = r5
            r23 = r6
            goto L_0x01f3
        L_0x0201:
            if (r1 == 0) goto L_0x01f7
            goto L_0x01fa
        L_0x0204:
            if (r14 == r1) goto L_0x020f
            r1 = 1
            if (r14 != r1) goto L_0x020a
            goto L_0x020f
        L_0x020a:
            java.lang.String r1 = "width"
            r27 = r1
            goto L_0x0219
        L_0x020f:
            java.lang.String r1 = "height"
            r27 = r1
            r44 = r17
            r17 = r15
            r15 = r44
        L_0x0219:
            android.content.Context r1 = r45.getContext()
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            int r5 = oOOO0O0O.o0Oo0OOo.C4591OooO0O0.HISPj7KHQ7
            java.lang.String r5 = "</span>"
            java.lang.String r6 = ";'>"
            r36 = r9
            java.lang.String r9 = ""
            r37 = r11
            java.lang.CharSequence r11 = r12.o0000OO0
            if (r11 != 0) goto L_0x0250
            oOOO0O0O.o00O0OoO.OooOOO0 r1 = new oOOO0O0O.o00O0OoO.OooOOO0
            com.google.common.collect.ImmutableMap.of()
            r1.<init>(r9)
            r39 = r2
            r41 = r4
            r38 = r5
            r43 = r7
            r22 = r9
        L_0x0249:
            r40 = r12
            r33 = r14
            r4 = 3
            goto L_0x05e6
        L_0x0250:
            r22 = r9
            boolean r9 = r11 instanceof android.text.Spanned
            if (r9 != 0) goto L_0x026b
            oOOO0O0O.o00O0OoO.OooOOO0 r1 = new oOOO0O0O.o00O0OoO.OooOOO0
            java.lang.String r9 = oOOO0O0O.o0Oo0OOo.C4591OooO0O0.HISPj7KHQ7(r11)
            com.google.common.collect.ImmutableMap.of()
            r1.<init>(r9)
            r39 = r2
            r41 = r4
            r38 = r5
            r43 = r7
            goto L_0x0249
        L_0x026b:
            android.text.Spanned r11 = (android.text.Spanned) r11
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>()
            int r0 = r11.length()
            r38 = r5
            java.lang.Class<android.text.style.BackgroundColorSpan> r5 = android.text.style.BackgroundColorSpan.class
            r39 = r2
            r2 = 0
            java.lang.Object[] r0 = r11.getSpans(r2, r0, r5)
            android.text.style.BackgroundColorSpan[] r0 = (android.text.style.BackgroundColorSpan[]) r0
            int r2 = r0.length
            r5 = 0
        L_0x0285:
            if (r5 >= r2) goto L_0x029b
            r24 = r0[r5]
            int r24 = r24.getBackgroundColor()
            r33 = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r24)
            r9.add(r0)
            r0 = 1
            int r5 = r5 + r0
            r0 = r33
            goto L_0x0285
        L_0x029b:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Iterator r2 = r9.iterator()
        L_0x02a4:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x02eb
            java.lang.Object r5 = r2.next()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            java.lang.String r9 = "bg_"
            java.lang.String r9 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r5, r9)
            r24 = r2
            java.lang.String r2 = "."
            r33 = r14
            java.lang.String r14 = ",."
            r40 = r12
            java.lang.String r12 = " *"
            java.lang.String r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO00o(r2, r9, r14, r9, r12)
            java.lang.String r5 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo0O0(r5)
            int r9 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r9 = java.util.Locale.US
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r7)
            r9.append(r5)
            r9.append(r4)
            java.lang.String r5 = r9.toString()
            r0.put(r2, r5)
            r2 = r24
            r14 = r33
            r12 = r40
            goto L_0x02a4
        L_0x02eb:
            r40 = r12
            r33 = r14
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            int r2 = r11.length()
            java.lang.Class<java.lang.Object> r5 = java.lang.Object.class
            r9 = 0
            java.lang.Object[] r2 = r11.getSpans(r9, r2, r5)
            int r5 = r2.length
            r9 = 0
        L_0x0301:
            if (r9 >= r5) goto L_0x0554
            r12 = r2[r9]
            boolean r14 = r12 instanceof android.text.style.StrikethroughSpan
            r24 = 0
            if (r14 == 0) goto L_0x031d
            java.lang.String r34 = "<span style='text-decoration:line-through;'>"
            r42 = r1
            r41 = r4
            r35 = r5
            r43 = r7
            r44 = r34
            r34 = r2
            r2 = r44
            goto L_0x048a
        L_0x031d:
            r34 = r2
            boolean r2 = r12 instanceof android.text.style.ForegroundColorSpan
            if (r2 == 0) goto L_0x0342
            r2 = r12
            android.text.style.ForegroundColorSpan r2 = (android.text.style.ForegroundColorSpan) r2
            int r2 = r2.getForegroundColor()
            java.lang.String r2 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo0O0(r2)
            int r35 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r35 = java.util.Locale.US
            r41 = r4
            java.lang.String r4 = "<span style='color:"
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r4, r2, r6)
            r42 = r1
            r35 = r5
        L_0x033e:
            r43 = r7
            goto L_0x048a
        L_0x0342:
            r41 = r4
            boolean r2 = r12 instanceof android.text.style.BackgroundColorSpan
            if (r2 == 0) goto L_0x0360
            r2 = r12
            android.text.style.BackgroundColorSpan r2 = (android.text.style.BackgroundColorSpan) r2
            int r2 = r2.getBackgroundColor()
            int r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r4 = "<span class='bg_"
            r35 = r5
            java.lang.String r5 = "'>"
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r4, r2, r5)
        L_0x035d:
            r42 = r1
            goto L_0x033e
        L_0x0360:
            r35 = r5
            boolean r2 = r12 instanceof oOOO0O0O.o0Oo0OO.C4580HISPj7KHQ7
            if (r2 == 0) goto L_0x0369
            java.lang.String r2 = "<span style='text-combine-upright:all;'>"
            goto L_0x035d
        L_0x0369:
            boolean r2 = r12 instanceof android.text.style.AbsoluteSizeSpan
            if (r2 == 0) goto L_0x0395
            r2 = r12
            android.text.style.AbsoluteSizeSpan r2 = (android.text.style.AbsoluteSizeSpan) r2
            boolean r4 = r2.getDip()
            if (r4 == 0) goto L_0x037c
            int r2 = r2.getSize()
            float r2 = (float) r2
            goto L_0x0382
        L_0x037c:
            int r2 = r2.getSize()
            float r2 = (float) r2
            float r2 = r2 / r1
        L_0x0382:
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            int r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r5 = "<span style='font-size:%.2fpx;'>"
            java.lang.String r2 = java.lang.String.format(r4, r5, r2)
            goto L_0x035d
        L_0x0395:
            boolean r2 = r12 instanceof android.text.style.RelativeSizeSpan
            if (r2 == 0) goto L_0x03b5
            r2 = r12
            android.text.style.RelativeSizeSpan r2 = (android.text.style.RelativeSizeSpan) r2
            float r2 = r2.getSizeChange()
            float r2 = r2 * r16
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            int r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r5 = "<span style='font-size:%.2f%%;'>"
            java.lang.String r2 = java.lang.String.format(r4, r5, r2)
            goto L_0x035d
        L_0x03b5:
            boolean r2 = r12 instanceof android.text.style.TypefaceSpan
            if (r2 == 0) goto L_0x03d2
            r2 = r12
            android.text.style.TypefaceSpan r2 = (android.text.style.TypefaceSpan) r2
            java.lang.String r2 = r2.getFamily()
            if (r2 == 0) goto L_0x03cf
            int r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r4 = "<span style='font-family:\""
            java.lang.String r5 = "\";'>"
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r4, r2, r5)
            goto L_0x035d
        L_0x03cf:
            r2 = r24
            goto L_0x035d
        L_0x03d2:
            boolean r2 = r12 instanceof android.text.style.StyleSpan
            if (r2 == 0) goto L_0x03fa
            r2 = r12
            android.text.style.StyleSpan r2 = (android.text.style.StyleSpan) r2
            int r2 = r2.getStyle()
            r4 = 1
            if (r2 == r4) goto L_0x03f6
            r4 = 2
            if (r2 == r4) goto L_0x03f2
            r4 = 3
            if (r2 == r4) goto L_0x03ee
        L_0x03e6:
            r42 = r1
            r43 = r7
            r2 = r24
            goto L_0x048a
        L_0x03ee:
            java.lang.String r2 = "<b><i>"
            goto L_0x035d
        L_0x03f2:
            java.lang.String r2 = "<i>"
            goto L_0x035d
        L_0x03f6:
            java.lang.String r2 = "<b>"
            goto L_0x035d
        L_0x03fa:
            boolean r2 = r12 instanceof oOOO0O0O.o0Oo0OO.eyd3OXAZgV
            if (r2 == 0) goto L_0x0419
            r2 = r12
            oOOO0O0O.o0Oo0OO.eyd3OXAZgV r2 = (oOOO0O0O.o0Oo0OO.eyd3OXAZgV) r2
            int r2 = r2.Wja3o2vx62
            r4 = -1
            if (r2 == r4) goto L_0x0415
            r4 = 1
            if (r2 == r4) goto L_0x0411
            r4 = 2
            if (r2 == r4) goto L_0x040d
            goto L_0x03e6
        L_0x040d:
            java.lang.String r2 = "<ruby style='ruby-position:under;'>"
            goto L_0x035d
        L_0x0411:
            java.lang.String r2 = "<ruby style='ruby-position:over;'>"
            goto L_0x035d
        L_0x0415:
            java.lang.String r2 = "<ruby style='ruby-position:unset;'>"
            goto L_0x035d
        L_0x0419:
            boolean r2 = r12 instanceof android.text.style.UnderlineSpan
            if (r2 == 0) goto L_0x0421
            java.lang.String r2 = "<u>"
            goto L_0x035d
        L_0x0421:
            boolean r2 = r12 instanceof oOOO0O0O.o0Oo0OO.DxDJysLV5r
            if (r2 == 0) goto L_0x03e6
            r2 = r12
            oOOO0O0O.o0Oo0OO.DxDJysLV5r r2 = (oOOO0O0O.o0Oo0OO.DxDJysLV5r) r2
            int r4 = r2.HISPj7KHQ7
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r42 = r1
            int r1 = r2.Wja3o2vx62
            r43 = r7
            r7 = 1
            if (r1 == r7) goto L_0x0442
            r7 = 2
            if (r1 == r7) goto L_0x043c
            goto L_0x0448
        L_0x043c:
            java.lang.String r1 = "open "
            r5.append(r1)
            goto L_0x0448
        L_0x0442:
            r7 = 2
            java.lang.String r1 = "filled "
            r5.append(r1)
        L_0x0448:
            if (r4 == 0) goto L_0x0468
            r1 = 1
            if (r4 == r1) goto L_0x0462
            if (r4 == r7) goto L_0x045c
            r1 = 3
            if (r4 == r1) goto L_0x0456
            r5.append(r10)
            goto L_0x046d
        L_0x0456:
            java.lang.String r1 = "sesame"
            r5.append(r1)
            goto L_0x046d
        L_0x045c:
            java.lang.String r1 = "dot"
            r5.append(r1)
            goto L_0x046d
        L_0x0462:
            java.lang.String r1 = "circle"
            r5.append(r1)
            goto L_0x046d
        L_0x0468:
            java.lang.String r1 = "none"
            r5.append(r1)
        L_0x046d:
            java.lang.String r1 = r5.toString()
            int r2 = r2.eyd3OXAZgV
            r4 = 2
            if (r2 == r4) goto L_0x0479
            java.lang.String r2 = "over right"
            goto L_0x047b
        L_0x0479:
            java.lang.String r2 = "under left"
        L_0x047b:
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r2 = java.util.Locale.US
            java.lang.String r4 = "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>"
            java.lang.String r1 = java.lang.String.format(r2, r4, r1)
            r2 = r1
        L_0x048a:
            if (r14 != 0) goto L_0x04a4
            boolean r1 = r12 instanceof android.text.style.ForegroundColorSpan
            if (r1 != 0) goto L_0x04a4
            boolean r1 = r12 instanceof android.text.style.BackgroundColorSpan
            if (r1 != 0) goto L_0x04a4
            boolean r1 = r12 instanceof oOOO0O0O.o0Oo0OO.C4580HISPj7KHQ7
            if (r1 != 0) goto L_0x04a4
            boolean r1 = r12 instanceof android.text.style.AbsoluteSizeSpan
            if (r1 != 0) goto L_0x04a4
            boolean r1 = r12 instanceof android.text.style.RelativeSizeSpan
            if (r1 != 0) goto L_0x04a4
            boolean r1 = r12 instanceof oOOO0O0O.o0Oo0OO.DxDJysLV5r
            if (r1 == 0) goto L_0x04a6
        L_0x04a4:
            r4 = 3
            goto L_0x0504
        L_0x04a6:
            boolean r1 = r12 instanceof android.text.style.TypefaceSpan
            if (r1 == 0) goto L_0x04b9
            r1 = r12
            android.text.style.TypefaceSpan r1 = (android.text.style.TypefaceSpan) r1
            java.lang.String r1 = r1.getFamily()
            if (r1 == 0) goto L_0x04b5
            r24 = r38
        L_0x04b5:
            r1 = r24
            r4 = 3
            goto L_0x0506
        L_0x04b9:
            boolean r1 = r12 instanceof android.text.style.StyleSpan
            if (r1 == 0) goto L_0x04db
            r1 = r12
            android.text.style.StyleSpan r1 = (android.text.style.StyleSpan) r1
            int r1 = r1.getStyle()
            r4 = 1
            if (r1 == r4) goto L_0x04d7
            r4 = 2
            if (r1 == r4) goto L_0x04d3
            r4 = 3
            if (r1 == r4) goto L_0x04ce
            goto L_0x04d0
        L_0x04ce:
            java.lang.String r24 = "</i></b>"
        L_0x04d0:
            r1 = r24
            goto L_0x0506
        L_0x04d3:
            r4 = 3
            java.lang.String r24 = "</i>"
            goto L_0x04d0
        L_0x04d7:
            r4 = 3
            java.lang.String r24 = "</b>"
            goto L_0x04d0
        L_0x04db:
            r4 = 3
            boolean r1 = r12 instanceof oOOO0O0O.o0Oo0OO.eyd3OXAZgV
            if (r1 == 0) goto L_0x04fd
            r1 = r12
            oOOO0O0O.o0Oo0OO.eyd3OXAZgV r1 = (oOOO0O0O.o0Oo0OO.eyd3OXAZgV) r1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "<rt>"
            r5.<init>(r7)
            java.lang.String r1 = r1.HISPj7KHQ7
            java.lang.String r1 = oOOO0O0O.o0Oo0OOo.C4591OooO0O0.HISPj7KHQ7(r1)
            r5.append(r1)
            java.lang.String r1 = "</rt></ruby>"
            r5.append(r1)
            java.lang.String r24 = r5.toString()
            goto L_0x04d0
        L_0x04fd:
            boolean r1 = r12 instanceof android.text.style.UnderlineSpan
            if (r1 == 0) goto L_0x04d0
            java.lang.String r24 = "</u>"
            goto L_0x04d0
        L_0x0504:
            r1 = r38
        L_0x0506:
            int r5 = r11.getSpanStart(r12)
            int r7 = r11.getSpanEnd(r12)
            if (r2 == 0) goto L_0x0546
            r1.getClass()
            oOOO0O0O.o0Oo0OOo.OyIbF7L6XB r12 = new oOOO0O0O.o0Oo0OOo.OyIbF7L6XB
            r12.<init>(r5, r7, r2, r1)
            java.lang.Object r1 = r0.get(r5)
            oOOO0O0O.o0Oo0OOo.OooO00o r1 = (oOOO0O0O.o0Oo0OOo.C4590OooO00o) r1
            if (r1 != 0) goto L_0x0528
            oOOO0O0O.o0Oo0OOo.OooO00o r1 = new oOOO0O0O.o0Oo0OOo.OooO00o
            r1.<init>()
            r0.put(r5, r1)
        L_0x0528:
            java.util.List r1 = r1.spansAdded
            r1.add(r12)
            java.lang.Object r1 = r0.get(r7)
            oOOO0O0O.o0Oo0OOo.OooO00o r1 = (oOOO0O0O.o0Oo0OOo.C4590OooO00o) r1
            if (r1 != 0) goto L_0x053f
            oOOO0O0O.o0Oo0OOo.OooO00o r1 = new oOOO0O0O.o0Oo0OOo.OooO00o
            r1.<init>()
            r0.put(r7, r1)
        L_0x053f:
            java.util.List r1 = r1.spansRemoved
            r1.add(r12)
        L_0x0546:
            r1 = 1
            int r9 = r9 + r1
            r2 = r34
            r5 = r35
            r4 = r41
            r1 = r42
            r7 = r43
            goto L_0x0301
        L_0x0554:
            r41 = r4
            r43 = r7
            r4 = 3
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r2 = r11.length()
            r1.<init>(r2)
            r2 = 0
            r5 = 0
        L_0x0564:
            int r7 = r0.size()
            if (r2 >= r7) goto L_0x05cd
            int r7 = r0.keyAt(r2)
            java.lang.CharSequence r5 = r11.subSequence(r5, r7)
            java.lang.String r5 = oOOO0O0O.o0Oo0OOo.C4591OooO0O0.HISPj7KHQ7(r5)
            r1.append(r5)
            java.lang.Object r5 = r0.get(r7)
            oOOO0O0O.o0Oo0OOo.OooO00o r5 = (oOOO0O0O.o0Oo0OOo.C4590OooO00o) r5
            java.util.List r9 = r5.spansRemoved
            java.util.Comparator r12 = oOOO0O0O.o0Oo0OOo.C4619OyIbF7L6XB.FOR_CLOSING_TAGS
            java.util.Collections.sort(r9, r12)
            java.util.List r9 = r5.spansRemoved
            java.util.Iterator r9 = r9.iterator()
        L_0x0592:
            boolean r12 = r9.hasNext()
            if (r12 == 0) goto L_0x05a4
            java.lang.Object r12 = r9.next()
            oOOO0O0O.o0Oo0OOo.OyIbF7L6XB r12 = (oOOO0O0O.o0Oo0OOo.C4619OyIbF7L6XB) r12
            java.lang.String r12 = r12.DxDJysLV5r
            r1.append(r12)
            goto L_0x0592
        L_0x05a4:
            java.util.List r9 = r5.spansAdded
            java.util.Comparator r12 = oOOO0O0O.o0Oo0OOo.C4619OyIbF7L6XB.FOR_OPENING_TAGS
            java.util.Collections.sort(r9, r12)
            java.util.List r5 = r5.spansAdded
            java.util.Iterator r5 = r5.iterator()
        L_0x05b7:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L_0x05c9
            java.lang.Object r9 = r5.next()
            oOOO0O0O.o0Oo0OOo.OyIbF7L6XB r9 = (oOOO0O0O.o0Oo0OOo.C4619OyIbF7L6XB) r9
            java.lang.String r9 = r9.eyd3OXAZgV
            r1.append(r9)
            goto L_0x05b7
        L_0x05c9:
            r9 = 1
            int r2 = r2 + r9
            r5 = r7
            goto L_0x0564
        L_0x05cd:
            int r0 = r11.length()
            java.lang.CharSequence r0 = r11.subSequence(r5, r0)
            java.lang.String r0 = oOOO0O0O.o0Oo0OOo.C4591OooO0O0.HISPj7KHQ7(r0)
            r1.append(r0)
            oOOO0O0O.o00O0OoO.OooOOO0 r0 = new oOOO0O0O.o00O0OoO.OooOOO0
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            r1 = r0
        L_0x05e6:
            java.util.Set r0 = r3.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x05ee:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x061a
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r3.get(r2)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r3.put(r2, r5)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L_0x0615
            java.lang.Object r2 = r3.get(r2)
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L_0x0613
            goto L_0x0615
        L_0x0613:
            r2 = 0
            goto L_0x0616
        L_0x0615:
            r2 = 1
        L_0x0616:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r2)
            goto L_0x05ee
        L_0x061a:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            java.lang.Float r24 = java.lang.Float.valueOf(r13)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r15)
            java.lang.Integer r34 = java.lang.Integer.valueOf(r17)
            r12 = r40
            float r5 = r12.o000
            int r7 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
            if (r7 == 0) goto L_0x0655
            r9 = r33
            r7 = 2
            if (r9 == r7) goto L_0x063e
            r7 = 1
            if (r9 != r7) goto L_0x063b
            goto L_0x063e
        L_0x063b:
            java.lang.String r7 = "skewX"
            goto L_0x0640
        L_0x063e:
            java.lang.String r7 = "skewY"
        L_0x0640:
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r7, r5}
            int r7 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r7 = java.util.Locale.US
            java.lang.String r9 = "%s(%.2fdeg)"
            java.lang.String r5 = java.lang.String.format(r7, r9, r5)
            r35 = r5
            goto L_0x0657
        L_0x0655:
            r35 = r22
        L_0x0657:
            r22 = r0
            r33 = r2
            java.lang.Object[] r0 = new java.lang.Object[]{r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35}
            java.util.Locale r2 = java.util.Locale.US
            java.lang.String r5 = "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>"
            java.lang.String r0 = java.lang.String.format(r2, r5, r0)
            r2 = r39
            r2.append(r0)
            java.lang.String r0 = "<span class='default_bg'>"
            r2.append(r0)
            java.lang.String r0 = r1.o0000OO0
            android.text.Layout$Alignment r1 = r12.o0000OOO
            if (r1 == 0) goto L_0x06ab
            int[] r5 = oOOO0O0O.o0Oo0OOo.C4617Oooo00O.HISPj7KHQ7
            int r1 = r1.ordinal()
            r1 = r5[r1]
            r5 = 1
            if (r1 == r5) goto L_0x068b
            r5 = 2
            if (r1 == r5) goto L_0x0688
            r1 = r37
            goto L_0x068e
        L_0x0688:
            r1 = r36
            goto L_0x068e
        L_0x068b:
            r5 = 2
            r1 = r21
        L_0x068e:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "<span style='display:inline-block; text-align:"
            r7.<init>(r9)
            r7.append(r1)
            r7.append(r6)
            java.lang.String r1 = r7.toString()
            r2.append(r1)
            r2.append(r0)
            r0 = r38
            r2.append(r0)
            goto L_0x06af
        L_0x06ab:
            r5 = 2
            r2.append(r0)
        L_0x06af:
            java.lang.String r0 = "</span></div>"
            r2.append(r0)
            r0 = 1
            int r8 = r8 + r0
            r1 = r0
            r11 = r4
            r9 = r5
            r4 = r41
            r7 = r43
            r5 = 1067030938(0x3f99999a, float:1.2)
            r0 = r45
            goto L_0x00aa
        L_0x06c4:
            java.lang.String r0 = "</div></body></html>"
            r2.append(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "<html><head><style>"
            r0.<init>(r1)
            java.util.Set r1 = r3.keySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x06d8:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x06fb
            java.lang.Object r4 = r1.next()
            java.lang.String r4 = (java.lang.String) r4
            r0.append(r4)
            java.lang.String r5 = "{"
            r0.append(r5)
            java.lang.Object r4 = r3.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            r0.append(r4)
            java.lang.String r4 = "}"
            r0.append(r4)
            goto L_0x06d8
        L_0x06fb:
            java.lang.String r1 = "</style></head>"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            r2.insert(r1, r0)
            r0 = r45
            android.webkit.WebView r1 = r0.webView
            java.lang.String r2 = r2.toString()
            java.nio.charset.Charset r3 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            byte[] r2 = r2.getBytes(r3)
            r3 = 1
            java.lang.String r2 = android.util.Base64.encodeToString(r2, r3)
            java.lang.String r3 = "text/html"
            java.lang.String r4 = "base64"
            r1.loadData(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0OOo.C4618Oooo00o.DxDJysLV5r():void");
    }

    public final void HISPj7KHQ7(List list, C4586BsUTWEAMAI bsUTWEAMAI, float f, int i, float f2) {
        this.style = bsUTWEAMAI;
        this.defaultTextSize = f;
        this.defaultTextSizeType = i;
        this.bottomPaddingFraction = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C4567Wja3o2vx62 wja3o2vx62 = (C4567Wja3o2vx62) list.get(i2);
            if (wja3o2vx62.o0000OOo != null) {
                arrayList.add(wja3o2vx62);
            } else {
                arrayList2.add(wja3o2vx62);
            }
        }
        if (!this.textCues.isEmpty() || !arrayList2.isEmpty()) {
            this.textCues = arrayList2;
            DxDJysLV5r();
        }
        this.canvasSubtitleOutput.HISPj7KHQ7(arrayList, bsUTWEAMAI, f, i, f2);
        invalidate();
    }

    public final String Wja3o2vx62(float f, int i) {
        float OooOoO = OooO0O0.OooOoO(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (OooOoO == -3.4028235E38f) {
            return "unset";
        }
        int i2 = C4650Oooo0o0.HISPj7KHQ7;
        return String.format(Locale.US, "%.2fpx", new Object[]{Float.valueOf(OooOoO / getContext().getResources().getDisplayMetrics().density)});
    }

    public final void eyd3OXAZgV() {
        this.webView.destroy();
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && !this.textCues.isEmpty()) {
            DxDJysLV5r();
        }
    }
}
