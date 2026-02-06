package androidx.compose.ui.text.platform;

import androidx.compose.ui.text.android.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000.BsUTWEAMAI;
import oOOO0O0O.o0000o0O.OooO00o;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000o0O.eyd3OXAZgV;
import oOOO0O0O.o0000oOo.C1358OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;

public final class Wja3o2vx62 implements OooO00o {
    private final CharSequence charSequence;
    private final C1491Wja3o2vx62 density;
    private final C1358OyIbF7L6XB fontFamilyResolver;
    private final HISPj7KHQ7 layoutIntrinsics;
    private final List<eyd3OXAZgV> placeholders;
    /* access modifiers changed from: private */
    public final List<BsUTWEAMAI> resolvedTypefaces = new ArrayList();
    private final List<eyd3OXAZgV> spanStyles;
    private final OooOOO style;
    private final String text;
    private final int textDirectionHeuristic;
    private final oOOO0O0O.o000.Wja3o2vx62 textPaint;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: android.text.SpannableString} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: java.lang.String} */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00b9, code lost:
        if (r3 == 1) goto L_0x0079;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Wja3o2vx62(java.lang.String r36, oOOO0O0O.o0000o0O.OooOOO r37, java.util.List r38, java.util.List r39, oOOO0O0O.o0000oOo.C1358OyIbF7L6XB r40, oOOO0O0O.o000Ooo.C1491Wja3o2vx62 r41) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            java.lang.String r7 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r7)
            java.lang.String r8 = "style"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r8)
            java.lang.String r9 = "spanStyles"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r9)
            java.lang.String r9 = "placeholders"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r9)
            java.lang.String r10 = "fontFamilyResolver"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r10)
            java.lang.String r10 = "density"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r10)
            r35.<init>()
            r0.text = r1
            r0.style = r2
            r0.spanStyles = r3
            r0.placeholders = r4
            r0.fontFamilyResolver = r5
            r0.density = r6
            oOOO0O0O.o000.Wja3o2vx62 r1 = new oOOO0O0O.o000.Wja3o2vx62
            float r3 = r41.R7N8DF4OVS()
            r1.<init>(r3)
            r0.textPaint = r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r0.resolvedTypefaces = r3
            oOOO0O0O.o000O0o.OyIbF7L6XB r3 = r37.OooO()
            oOOO0O0O.o0000ooO.eyd3OXAZgV r4 = r37.OooO0O0()
            if (r3 == 0) goto L_0x005c
            int r3 = r3.cWbN6pumKk()
            goto L_0x0060
        L_0x005c:
            int r3 = oOOO0O0O.o000O0o.OyIbF7L6XB.Content
        L_0x0060:
            int r5 = oOOO0O0O.o000O0o.OyIbF7L6XB.ContentOrLtr
            boolean r5 = oOOO0O0O.o000O0o.OyIbF7L6XB.R7N8DF4OVS(r3, r5)
            r11 = 1
            r12 = 0
            r13 = 2
            if (r5 == 0) goto L_0x006e
            goto L_0x00bb
        L_0x006e:
            int r5 = oOOO0O0O.o000O0o.OyIbF7L6XB.ContentOrRtl
            boolean r5 = oOOO0O0O.o000O0o.OyIbF7L6XB.R7N8DF4OVS(r3, r5)
            r14 = 3
            if (r5 == 0) goto L_0x007b
        L_0x0079:
            r13 = r14
            goto L_0x00bb
        L_0x007b:
            int r5 = oOOO0O0O.o000O0o.OyIbF7L6XB.Ltr
            boolean r5 = oOOO0O0O.o000O0o.OyIbF7L6XB.R7N8DF4OVS(r3, r5)
            if (r5 == 0) goto L_0x0087
            r13 = r12
            goto L_0x00bb
        L_0x0087:
            int r5 = oOOO0O0O.o000O0o.OyIbF7L6XB.Rtl
            boolean r5 = oOOO0O0O.o000O0o.OyIbF7L6XB.R7N8DF4OVS(r3, r5)
            if (r5 == 0) goto L_0x0093
            r13 = r11
            goto L_0x00bb
        L_0x0093:
            int r5 = oOOO0O0O.o000O0o.OyIbF7L6XB.Content
            boolean r3 = oOOO0O0O.o000O0o.OyIbF7L6XB.R7N8DF4OVS(r3, r5)
            if (r3 == 0) goto L_0x045c
            if (r4 == 0) goto L_0x00af
            oOOO0O0O.o0000ooO.Wja3o2vx62 r3 = r4.HISPj7KHQ7()
            oOOO0O0O.o0000ooO.DxDJysLV5r r3 = r3.HISPj7KHQ7()
            oOOO0O0O.o0000ooO.HISPj7KHQ7 r3 = (oOOO0O0O.o0000ooO.C1396HISPj7KHQ7) r3
            java.util.Locale r3 = r3.HISPj7KHQ7()
            if (r3 != 0) goto L_0x00b3
        L_0x00af:
            java.util.Locale r3 = java.util.Locale.getDefault()
        L_0x00b3:
            int r3 = android.text.TextUtils.getLayoutDirectionFromLocale(r3)
            if (r3 == 0) goto L_0x00bb
            if (r3 == r11) goto L_0x0079
        L_0x00bb:
            r0.textDirectionHeuristic = r13
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics$resolveTypeface$1 r3 = new androidx.compose.ui.text.platform.AndroidParagraphIntrinsics$resolveTypeface$1
            r3.<init>(r0)
            oOOO0O0O.o0000o0O.OooO0oo r2 = r37.OooOOOO()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r8)
            long r4 = r2.SJowARcXwM()
            long r4 = oOOO0O0O.o000Ooo.C1484OooO00o.eyd3OXAZgV(r4)
            long r13 = oOOO0O0O.o000Ooo.C1486OooO0OO.Sp
            boolean r8 = oOOO0O0O.o000Ooo.C1486OooO0OO.DxDJysLV5r(r4, r13)
            if (r8 == 0) goto L_0x00e7
            long r4 = r2.SJowARcXwM()
            float r4 = r6.OooOoO0(r4)
            r1.setTextSize(r4)
            goto L_0x0101
        L_0x00e7:
            long r13 = oOOO0O0O.o000Ooo.C1486OooO0OO.Em
            boolean r4 = oOOO0O0O.o000Ooo.C1486OooO0OO.DxDJysLV5r(r4, r13)
            if (r4 == 0) goto L_0x0101
            float r4 = r1.getTextSize()
            long r5 = r2.SJowARcXwM()
            float r5 = oOOO0O0O.o000Ooo.C1484OooO00o.DxDJysLV5r(r5)
            float r5 = r5 * r4
            r1.setTextSize(r5)
        L_0x0101:
            boolean r4 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOoO0(r2)
            if (r4 == 0) goto L_0x0146
            oOOO0O0O.o0000oOo.OooO00o r4 = r2.R7N8DF4OVS()
            oOOO0O0O.o0000oOo.OooO0oo r5 = r2.OooO0O0()
            if (r5 != 0) goto L_0x0115
            oOOO0O0O.o0000oOo.OooO0oo r5 = oOOO0O0O.o0000oOo.C1345OooO0oo.Normal
        L_0x0115:
            oOOO0O0O.o0000oOo.OooO0o r6 = r2.OyIbF7L6XB()
            if (r6 == 0) goto L_0x0120
            int r6 = r6.BsUTWEAMAI()
            goto L_0x0124
        L_0x0120:
            int r6 = oOOO0O0O.o0000oOo.C1342OooO0o.Normal
        L_0x0124:
            oOOO0O0O.o0000oOo.OooO0o r8 = new oOOO0O0O.o0000oOo.OooO0o
            r8.<init>(r6)
            oOOO0O0O.o0000oOo.OooO0oO r6 = r2.OooO00o()
            if (r6 == 0) goto L_0x0134
            int r6 = r6.cWbN6pumKk()
            goto L_0x0138
        L_0x0134:
            int r6 = oOOO0O0O.o0000oOo.C1344OooO0oO.All
        L_0x0138:
            oOOO0O0O.o0000oOo.OooO0oO r13 = new oOOO0O0O.o0000oOo.OooO0oO
            r13.<init>(r6)
            java.lang.Object r4 = r3.invoke(r4, r5, r8, r13)
            android.graphics.Typeface r4 = (android.graphics.Typeface) r4
            r1.setTypeface(r4)
        L_0x0146:
            oOOO0O0O.o0000ooO.eyd3OXAZgV r4 = r2.OooO0Oo()
            if (r4 == 0) goto L_0x018d
            oOOO0O0O.o0000ooO.eyd3OXAZgV r4 = r2.OooO0Oo()
            oOOO0O0O.o0000ooO.BsUTWEAMAI r5 = oOOO0O0O.o0000ooO.C1397R7N8DF4OVS.HISPj7KHQ7()
            java.util.List r5 = r5.Wja3o2vx62()
            java.util.ArrayList r6 = new java.util.ArrayList
            int r8 = r5.size()
            r6.<init>(r8)
            int r8 = r5.size()
            r13 = r12
        L_0x0166:
            if (r13 >= r8) goto L_0x0179
            java.lang.Object r14 = r5.get(r13)
            oOOO0O0O.o0000ooO.DxDJysLV5r r14 = (oOOO0O0O.o0000ooO.C1395DxDJysLV5r) r14
            oOOO0O0O.o0000ooO.Wja3o2vx62 r15 = new oOOO0O0O.o0000ooO.Wja3o2vx62
            r15.<init>(r14)
            r6.add(r15)
            int r13 = r13 + 1
            goto L_0x0166
        L_0x0179:
            oOOO0O0O.o0000ooO.eyd3OXAZgV r5 = new oOOO0O0O.o0000ooO.eyd3OXAZgV
            r5.<init>(r6)
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 != 0) goto L_0x018d
            oOOO0O0O.o000O000.HISPj7KHQ7 r4 = oOOO0O0O.o000O000.HISPj7KHQ7.HISPj7KHQ7
            oOOO0O0O.o0000ooO.eyd3OXAZgV r5 = r2.OooO0Oo()
            r4.Wja3o2vx62(r1, r5)
        L_0x018d:
            long r4 = r2.OooO0OO()
            long r4 = oOOO0O0O.o000Ooo.C1484OooO00o.eyd3OXAZgV(r4)
            long r13 = oOOO0O0O.o000Ooo.C1486OooO0OO.Em
            boolean r4 = oOOO0O0O.o000Ooo.C1486OooO0OO.DxDJysLV5r(r4, r13)
            if (r4 == 0) goto L_0x01aa
            long r4 = r2.OooO0OO()
            float r4 = oOOO0O0O.o000Ooo.C1484OooO00o.DxDJysLV5r(r4)
            r1.setLetterSpacing(r4)
        L_0x01aa:
            java.lang.String r4 = r2.cWbN6pumKk()
            if (r4 == 0) goto L_0x01c3
            java.lang.String r4 = r2.cWbN6pumKk()
            java.lang.String r5 = ""
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 != 0) goto L_0x01c3
            java.lang.String r4 = r2.cWbN6pumKk()
            r1.setFontFeatureSettings(r4)
        L_0x01c3:
            oOOO0O0O.o000O0o.OooO0O0 r4 = r2.OooO()
            if (r4 == 0) goto L_0x01f7
            oOOO0O0O.o000O0o.OooO0O0 r4 = r2.OooO()
            oOOO0O0O.o000O0o.OooO0O0 r5 = oOOO0O0O.o000O0o.OooO0O0.None
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 != 0) goto L_0x01f7
            float r4 = r1.getTextScaleX()
            oOOO0O0O.o000O0o.OooO0O0 r5 = r2.OooO()
            float r5 = r5.Wja3o2vx62()
            float r5 = r5 * r4
            r1.setTextScaleX(r5)
            float r4 = r1.getTextSkewX()
            oOOO0O0O.o000O0o.OooO0O0 r5 = r2.OooO()
            float r5 = r5.eyd3OXAZgV()
            float r5 = r5 + r4
            r1.setTextSkewX(r5)
        L_0x01f7:
            long r4 = r2.BsUTWEAMAI()
            r1.Wja3o2vx62(r4)
            r2.DxDJysLV5r()
            long r4 = oOOO0O0O.o00000OO.R7N8DF4OVS.Unspecified
            r6 = 0
            r1.HISPj7KHQ7(r6, r4)
            oOOO0O0O.o00000Oo.Oooo0o0 r4 = r2.OooO0o()
            r1.eyd3OXAZgV(r4)
            oOOO0O0O.o000O0o.SJowARcXwM r4 = r2.OooO0oO()
            r1.DxDJysLV5r(r4)
            long r4 = r2.OooO0OO()
            long r4 = oOOO0O0O.o000Ooo.C1484OooO00o.eyd3OXAZgV(r4)
            long r13 = oOOO0O0O.o000Ooo.C1486OooO0OO.Sp
            boolean r1 = oOOO0O0O.o000Ooo.C1486OooO0OO.DxDJysLV5r(r4, r13)
            r4 = 0
            if (r1 == 0) goto L_0x023e
            long r13 = r2.OooO0OO()
            float r1 = oOOO0O0O.o000Ooo.C1484OooO00o.DxDJysLV5r(r13)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L_0x0237
            goto L_0x023e
        L_0x0237:
            long r13 = r2.OooO0OO()
        L_0x023b:
            r25 = r13
            goto L_0x0243
        L_0x023e:
            long r13 = oOOO0O0O.o000Ooo.C1484OooO00o.Unspecified
            goto L_0x023b
        L_0x0243:
            long r13 = r2.Wja3o2vx62()
            long r4 = oOOO0O0O.o00000Oo.OooOO0O.Transparent
            boolean r1 = oOOO0O0O.o00000Oo.OooOO0O.OooO00o(r13, r4)
            if (r1 == 0) goto L_0x0258
            long r4 = oOOO0O0O.o00000Oo.OooOO0O.Unspecified
        L_0x0255:
            r30 = r4
            goto L_0x025d
        L_0x0258:
            long r4 = r2.Wja3o2vx62()
            goto L_0x0255
        L_0x025d:
            oOOO0O0O.o000O0o.Wja3o2vx62 r1 = r2.eyd3OXAZgV()
            float r4 = oOOO0O0O.o000O0o.Wja3o2vx62.None
            if (r1 != 0) goto L_0x0269
            r1 = r12
            goto L_0x0279
        L_0x0269:
            float r1 = r1.Wja3o2vx62()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            boolean r1 = r1.equals(r4)
        L_0x0279:
            if (r1 == 0) goto L_0x027e
            r27 = r6
            goto L_0x0284
        L_0x027e:
            oOOO0O0O.o000O0o.Wja3o2vx62 r1 = r2.eyd3OXAZgV()
            r27 = r1
        L_0x0284:
            oOOO0O0O.o0000o0O.OooO0oo r1 = new oOOO0O0O.o0000o0O.OooO0oo
            r15 = r1
            r29 = 0
            r34 = 13951(0x367f, float:1.955E-41)
            r16 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r28 = 0
            r32 = 0
            r33 = 0
            r15.<init>((long) r16, (long) r18, (oOOO0O0O.o0000oOo.C1345OooO0oo) r20, (oOOO0O0O.o0000oOo.C1342OooO0o) r21, (oOOO0O0O.o0000oOo.C1344OooO0oO) r22, (oOOO0O0O.o0000oOo.C1338OooO00o) r23, (java.lang.String) r24, (long) r25, (oOOO0O0O.o000O0o.Wja3o2vx62) r27, (oOOO0O0O.o000O0o.OooO0O0) r28, (oOOO0O0O.o0000ooO.C1399eyd3OXAZgV) r29, (long) r30, (oOOO0O0O.o000O0o.SJowARcXwM) r32, (oOOO0O0O.o00000Oo.C1114Oooo0o0) r33, (int) r34)
            java.lang.String r2 = r0.text
            oOOO0O0O.o000.Wja3o2vx62 r4 = r0.textPaint
            float r4 = r4.getTextSize()
            oOOO0O0O.o0000o0O.OooOOO r5 = r0.style
            oOOO0O0O.o0000o0O.eyd3OXAZgV r8 = new oOOO0O0O.o0000o0O.eyd3OXAZgV
            java.lang.String r13 = r0.text
            int r13 = r13.length()
            r8.<init>(r1, r12, r13)
            java.util.List r1 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0o0(r8)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.List<oOOO0O0O.o0000o0O.eyd3OXAZgV> r8 = r0.spanStyles
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r1 = oOOO0O0O.oO0oO0.OooOO0.o0000OOo(r8, r1)
            java.util.List<oOOO0O0O.o0000o0O.eyd3OXAZgV> r8 = r0.placeholders
            oOOO0O0O.o000Ooo.Wja3o2vx62 r13 = r0.density
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r7)
            java.lang.String r7 = "contextTextStyle"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r7)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r9)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r10)
            boolean r7 = r1.isEmpty()
            if (r7 == 0) goto L_0x02fd
            boolean r7 = r8.isEmpty()
            if (r7 == 0) goto L_0x02fd
            oOOO0O0O.o000O0o.OooO0OO r7 = r5.OooOO0()
            oOOO0O0O.o000O0o.OooO0OO r9 = oOOO0O0O.o000O0o.OooO0OO.None
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r9)
            if (r7 == 0) goto L_0x02fd
            long r9 = r5.OyIbF7L6XB()
            boolean r7 = oOOO0O0O.o000Ooo.C1485OooO0O0.DxDJysLV5r(r9)
            if (r7 == 0) goto L_0x02fd
            goto L_0x043e
        L_0x02fd:
            android.text.SpannableString r7 = new android.text.SpannableString
            r7.<init>(r2)
            oOOO0O0O.o0000o0O.OooO0oO r2 = r5.OooO0Oo()
            if (r2 == 0) goto L_0x0313
            oOOO0O0O.o0000o0O.OooO0Oo r2 = r2.HISPj7KHQ7()
            if (r2 == 0) goto L_0x0313
            boolean r2 = r2.Wja3o2vx62()
            goto L_0x0314
        L_0x0313:
            r2 = r11
        L_0x0314:
            if (r2 == 0) goto L_0x0337
            oOOO0O0O.o000O0o.R7N8DF4OVS r2 = r5.OooO00o()
            if (r2 != 0) goto L_0x0337
            long r9 = r5.OyIbF7L6XB()
            float r2 = androidx.compose.ui.text.platform.extensions.HISPj7KHQ7.HISPj7KHQ7(r9, r4, r13)
            boolean r9 = java.lang.Float.isNaN(r2)
            if (r9 != 0) goto L_0x0382
            oOOO0O0O.o0000oO0.BsUTWEAMAI r9 = new oOOO0O0O.o0000oO0.BsUTWEAMAI
            r9.<init>(r2)
            int r2 = r7.length()
            androidx.compose.ui.text.platform.extensions.HISPj7KHQ7.DxDJysLV5r(r7, r9, r12, r2)
            goto L_0x0382
        L_0x0337:
            oOOO0O0O.o000O0o.R7N8DF4OVS r2 = r5.OooO00o()
            if (r2 != 0) goto L_0x0341
            oOOO0O0O.o000O0o.R7N8DF4OVS r2 = oOOO0O0O.o000O0o.R7N8DF4OVS.Default
        L_0x0341:
            long r9 = r5.OyIbF7L6XB()
            java.lang.String r14 = "lineHeightStyle"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r14)
            float r16 = androidx.compose.ui.text.platform.extensions.HISPj7KHQ7.HISPj7KHQ7(r9, r4, r13)
            boolean r9 = java.lang.Float.isNaN(r16)
            if (r9 != 0) goto L_0x0382
            oOOO0O0O.o0000oO0.R7N8DF4OVS r9 = new oOOO0O0O.o0000oO0.R7N8DF4OVS
            int r17 = r7.length()
            int r10 = r2.eyd3OXAZgV()
            r10 = r10 & r11
            if (r10 <= 0) goto L_0x0364
            r18 = r11
            goto L_0x0366
        L_0x0364:
            r18 = r12
        L_0x0366:
            int r10 = r2.eyd3OXAZgV()
            r10 = r10 & 16
            if (r10 <= 0) goto L_0x0371
            r19 = r11
            goto L_0x0373
        L_0x0371:
            r19 = r12
        L_0x0373:
            int r20 = r2.Wja3o2vx62()
            r15 = r9
            r15.<init>(r16, r17, r18, r19, r20)
            int r2 = r7.length()
            androidx.compose.ui.text.platform.extensions.HISPj7KHQ7.DxDJysLV5r(r7, r9, r12, r2)
        L_0x0382:
            oOOO0O0O.o000O0o.OooO0OO r2 = r5.OooOO0()
            if (r2 == 0) goto L_0x0434
            long r9 = r2.Wja3o2vx62()
            long r14 = oOOO0O0O.o000Ooo.C1485OooO0O0.eyd3OXAZgV(r12)
            boolean r9 = oOOO0O0O.o000Ooo.C1484OooO00o.Wja3o2vx62(r9, r14)
            if (r9 == 0) goto L_0x03a4
            long r9 = r2.eyd3OXAZgV()
            long r14 = oOOO0O0O.o000Ooo.C1485OooO0O0.eyd3OXAZgV(r12)
            boolean r9 = oOOO0O0O.o000Ooo.C1484OooO00o.Wja3o2vx62(r9, r14)
            if (r9 != 0) goto L_0x0434
        L_0x03a4:
            long r9 = r2.Wja3o2vx62()
            boolean r9 = oOOO0O0O.o000Ooo.C1485OooO0O0.DxDJysLV5r(r9)
            if (r9 != 0) goto L_0x0434
            long r9 = r2.eyd3OXAZgV()
            boolean r9 = oOOO0O0O.o000Ooo.C1485OooO0O0.DxDJysLV5r(r9)
            if (r9 == 0) goto L_0x03ba
            goto L_0x0434
        L_0x03ba:
            long r9 = r2.Wja3o2vx62()
            long r9 = oOOO0O0O.o000Ooo.C1484OooO00o.eyd3OXAZgV(r9)
            long r14 = oOOO0O0O.o000Ooo.C1486OooO0OO.Sp
            boolean r11 = oOOO0O0O.o000Ooo.C1486OooO0OO.DxDJysLV5r(r9, r14)
            if (r11 == 0) goto L_0x03d5
            long r9 = r2.Wja3o2vx62()
            float r9 = r13.OooOoO0(r9)
            goto L_0x03ea
        L_0x03d5:
            long r14 = oOOO0O0O.o000Ooo.C1486OooO0OO.Em
            boolean r9 = oOOO0O0O.o000Ooo.C1486OooO0OO.DxDJysLV5r(r9, r14)
            if (r9 == 0) goto L_0x03e9
            long r9 = r2.Wja3o2vx62()
            float r9 = oOOO0O0O.o000Ooo.C1484OooO00o.DxDJysLV5r(r9)
            float r9 = r9 * r4
            goto L_0x03ea
        L_0x03e9:
            r9 = 0
        L_0x03ea:
            long r10 = r2.eyd3OXAZgV()
            long r10 = oOOO0O0O.o000Ooo.C1484OooO00o.eyd3OXAZgV(r10)
            long r14 = oOOO0O0O.o000Ooo.C1486OooO0OO.Sp
            boolean r14 = oOOO0O0O.o000Ooo.C1486OooO0OO.DxDJysLV5r(r10, r14)
            if (r14 == 0) goto L_0x0405
            long r10 = r2.eyd3OXAZgV()
            float r4 = r13.OooOoO0(r10)
            goto L_0x041a
        L_0x0405:
            long r14 = oOOO0O0O.o000Ooo.C1486OooO0OO.Em
            boolean r10 = oOOO0O0O.o000Ooo.C1486OooO0OO.DxDJysLV5r(r10, r14)
            if (r10 == 0) goto L_0x0419
            long r10 = r2.eyd3OXAZgV()
            float r2 = oOOO0O0O.o000Ooo.C1484OooO00o.DxDJysLV5r(r10)
            float r4 = r4 * r2
            goto L_0x041a
        L_0x0419:
            r4 = 0
        L_0x041a:
            android.text.style.LeadingMarginSpan$Standard r2 = new android.text.style.LeadingMarginSpan$Standard
            double r9 = (double) r9
            double r9 = java.lang.Math.ceil(r9)
            float r9 = (float) r9
            int r9 = (int) r9
            double r10 = (double) r4
            double r10 = java.lang.Math.ceil(r10)
            float r4 = (float) r10
            int r4 = (int) r4
            r2.<init>(r9, r4)
            int r4 = r7.length()
            androidx.compose.ui.text.platform.extensions.HISPj7KHQ7.DxDJysLV5r(r7, r2, r12, r4)
        L_0x0434:
            androidx.compose.ui.text.platform.extensions.HISPj7KHQ7.BsUTWEAMAI(r7, r5, r1, r13, r3)
            int r1 = r8.size()
            if (r1 > 0) goto L_0x044c
            r2 = r7
        L_0x043e:
            r0.charSequence = r2
            androidx.compose.ui.text.android.HISPj7KHQ7 r1 = new androidx.compose.ui.text.android.HISPj7KHQ7
            oOOO0O0O.o000.Wja3o2vx62 r3 = r0.textPaint
            int r4 = r0.textDirectionHeuristic
            r1.<init>(r4, r2, r3)
            r0.layoutIntrinsics = r1
            return
        L_0x044c:
            java.lang.Object r1 = r8.get(r12)
            oOOO0O0O.o0000o0O.eyd3OXAZgV r1 = (oOOO0O0O.o0000o0O.eyd3OXAZgV) r1
            java.lang.Object r1 = r1.HISPj7KHQ7()
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r1)
            oOOO0O0O.o0000oO0.cWbN6pumKk r1 = new oOOO0O0O.o0000oO0.cWbN6pumKk
            throw r6
        L_0x045c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Invalid TextDirection."
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.Wja3o2vx62.<init>(java.lang.String, oOOO0O0O.o0000o0O.OooOOO, java.util.List, java.util.List, oOOO0O0O.o0000oOo.OyIbF7L6XB, oOOO0O0O.o000Ooo.Wja3o2vx62):void");
    }

    public final CharSequence BsUTWEAMAI() {
        return this.charSequence;
    }

    public final boolean HISPj7KHQ7() {
        List<BsUTWEAMAI> list = this.resolvedTypefaces;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).Wja3o2vx62()) {
                return true;
            }
        }
        return false;
    }

    public final oOOO0O0O.o000.Wja3o2vx62 OooO00o() {
        return this.textPaint;
    }

    public final int OyIbF7L6XB() {
        return this.textDirectionHeuristic;
    }

    public final C1358OyIbF7L6XB R7N8DF4OVS() {
        return this.fontFamilyResolver;
    }

    public final OooOOO SJowARcXwM() {
        return this.style;
    }

    public final float Wja3o2vx62() {
        return this.layoutIntrinsics.Wja3o2vx62();
    }

    public final HISPj7KHQ7 cWbN6pumKk() {
        return this.layoutIntrinsics;
    }

    public final float eyd3OXAZgV() {
        return this.layoutIntrinsics.eyd3OXAZgV();
    }
}
