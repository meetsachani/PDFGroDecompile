package oOOO0O0O.o0Oo0OOO;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0Oo0O0.OyIbF7L6XB;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0Oo0OOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4584HISPj7KHQ7 extends OyIbF7L6XB {
    private static final char BOM_UTF16_BE = '﻿';
    private static final char BOM_UTF16_LE = '￾';
    private static final int DEFAULT_COLOR = -1;
    private static final int DEFAULT_FONT_FACE = 0;
    private static final String DEFAULT_FONT_FAMILY = "sans-serif";
    private static final float DEFAULT_VERTICAL_PLACEMENT = 0.85f;
    private static final int FONT_FACE_BOLD = 1;
    private static final int FONT_FACE_ITALIC = 2;
    private static final int FONT_FACE_UNDERLINE = 4;
    private static final int SIZE_ATOM_HEADER = 8;
    private static final int SIZE_BOM_UTF16 = 2;
    private static final int SIZE_SHORT = 2;
    private static final int SIZE_STYLE_RECORD = 12;
    private static final int SPAN_PRIORITY_HIGH = 0;
    private static final int SPAN_PRIORITY_LOW = 16711680;
    private static final String TAG = "Tx3gDecoder";
    private static final String TX3G_SERIF = "Serif";
    private static final int TYPE_STYL = 1937013100;
    private static final int TYPE_TBOX = 1952608120;
    private final int calculatedVideoTrackHeight;
    private final boolean customVerticalPlacement;
    private final int defaultColorRgba;
    private final int defaultFontFace;
    private final String defaultFontFamily;
    private final float defaultVerticalPlacement;
    private final C4643OooOoo0 parsableByteArray = new C4643OooOoo0();

    public C4584HISPj7KHQ7(List list) {
        super(TAG);
        String str = "sans-serif";
        boolean z = false;
        if (list.size() == 1 && (((byte[]) list.get(0)).length == 48 || ((byte[]) list.get(0)).length == 53)) {
            byte[] bArr = (byte[]) list.get(0);
            this.defaultFontFace = bArr[24];
            this.defaultColorRgba = ((bArr[26] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[27] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[28] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[29] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.defaultFontFamily = TX3G_SERIF.equals(new String(bArr, 43, bArr.length - 43, C5391OyIbF7L6XB.eyd3OXAZgV)) ? C.SERIF_NAME : str;
            int i = bArr[25] * 20;
            this.calculatedVideoTrackHeight = i;
            z = (bArr[0] & 32) != 0 ? true : z;
            this.customVerticalPlacement = z;
            if (z) {
                this.defaultVerticalPlacement = C4650Oooo0o0.SJowARcXwM(((float) ((bArr[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8))) / ((float) i), 0.0f, 0.95f);
            } else {
                this.defaultVerticalPlacement = DEFAULT_VERTICAL_PLACEMENT;
            }
        } else {
            this.defaultFontFace = 0;
            this.defaultColorRgba = -1;
            this.defaultFontFamily = str;
            this.customVerticalPlacement = false;
            this.defaultVerticalPlacement = DEFAULT_VERTICAL_PLACEMENT;
            this.calculatedVideoTrackHeight = -1;
        }
    }

    public static void SJowARcXwM(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = true;
            boolean z2 = (i & 1) != 0;
            boolean z3 = (i & 2) != 0;
            if (z2) {
                if (z3) {
                    OooOOO0.OooOO0(3, spannableStringBuilder, i3, i4, i6);
                } else {
                    OooOOO0.OooOO0(1, spannableStringBuilder, i3, i4, i6);
                }
            } else if (z3) {
                OooOOO0.OooOO0(2, spannableStringBuilder, i3, i4, i6);
            }
            if ((i & 4) == 0) {
                z = false;
            }
            if (z) {
                OooOOO0.OooOOO0(spannableStringBuilder, i3, i4, i6);
            }
            if (!z && !z2 && !z3) {
                OooOOO0.OooOO0(0, spannableStringBuilder, i3, i4, i6);
            }
        }
    }

    public static void cWbN6pumKk(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0025, code lost:
        r5 = r1.cWbN6pumKk();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0Oo0O0.OooO00o R7N8DF4OVS(byte[] r20, int r21, boolean r22) {
        /*
            r19 = this;
            r0 = r19
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.parsableByteArray
            r2 = r20
            r3 = r21
            r1.OooOoO0(r2, r3)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.parsableByteArray
            int r2 = r1.HISPj7KHQ7()
            java.lang.String r3 = "Unexpected subtitle format."
            r4 = 2
            if (r2 < r4) goto L_0x0180
            int r2 = r1.OooOo0O()
            if (r2 != 0) goto L_0x001f
            java.lang.String r1 = ""
            goto L_0x0040
        L_0x001f:
            int r5 = r1.HISPj7KHQ7()
            if (r5 < r4) goto L_0x003a
            char r5 = r1.cWbN6pumKk()
            r6 = 65279(0xfeff, float:9.1475E-41)
            if (r5 == r6) goto L_0x0033
            r6 = 65534(0xfffe, float:9.1833E-41)
            if (r5 != r6) goto L_0x003a
        L_0x0033:
            java.nio.charset.Charset r5 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.R7N8DF4OVS
            java.lang.String r1 = r1.OooOOO(r2, r5)
            goto L_0x0040
        L_0x003a:
            java.nio.charset.Charset r5 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            java.lang.String r1 = r1.OooOOO(r2, r5)
        L_0x0040:
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L_0x0049
            oOOO0O0O.o0Oo0OOO.Wja3o2vx62 r1 = oOOO0O0O.o0Oo0OOO.C4585Wja3o2vx62.o0000OO0
            return r1
        L_0x0049:
            android.text.SpannableStringBuilder r2 = new android.text.SpannableStringBuilder
            r2.<init>(r1)
            int r6 = r0.defaultFontFace
            int r9 = r2.length()
            r7 = 0
            r8 = 0
            r10 = 16711680(0xff0000, float:2.3418052E-38)
            r5 = r2
            SJowARcXwM(r5, r6, r7, r8, r9, r10)
            int r6 = r0.defaultColorRgba
            int r9 = r2.length()
            r7 = -1
            cWbN6pumKk(r5, r6, r7, r8, r9, r10)
            java.lang.String r1 = r0.defaultFontFamily
            int r5 = r2.length()
            java.lang.String r6 = "sans-serif"
            r11 = 0
            if (r1 == r6) goto L_0x007c
            android.text.style.TypefaceSpan r6 = new android.text.style.TypefaceSpan
            r6.<init>(r1)
            r1 = 16711713(0xff0021, float:2.3418098E-38)
            r2.setSpan(r6, r11, r5, r1)
        L_0x007c:
            float r1 = r0.defaultVerticalPlacement
        L_0x007e:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.parsableByteArray
            int r5 = r5.HISPj7KHQ7()
            r6 = 8
            if (r5 < r6) goto L_0x0167
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.parsableByteArray
            int r12 = r5.BsUTWEAMAI()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.parsableByteArray
            int r13 = r5.OooO00o()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.parsableByteArray
            int r5 = r5.OooO00o()
            r6 = 1937013100(0x7374796c, float:1.936925E31)
            if (r5 != r6) goto L_0x0133
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.parsableByteArray
            int r5 = r5.HISPj7KHQ7()
            if (r5 < r4) goto L_0x012d
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.parsableByteArray
            int r14 = r5.OooOo0O()
            r15 = r11
        L_0x00ae:
            if (r15 >= r14) goto L_0x015e
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.parsableByteArray
            int r6 = r5.HISPj7KHQ7()
            r7 = 12
            if (r6 < r7) goto L_0x0127
            int r10 = r5.OooOo0O()
            int r6 = r5.OooOo0O()
            r5.OooOoo0(r4)
            int r7 = r5.OooOOOo()
            r8 = 1
            r5.OooOoo0(r8)
            int r16 = r5.OooO00o()
            int r5 = r2.length()
            java.lang.String r8 = ")."
            java.lang.String r9 = "Tx3gDecoder"
            if (r6 <= r5) goto L_0x00fa
            java.lang.String r5 = "Truncating styl end ("
            java.lang.String r11 = ") to cueText.length() ("
            java.lang.StringBuilder r5 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0(r6, r5, r11)
            int r6 = r2.length()
            r5.append(r6)
            r5.append(r8)
            java.lang.String r5 = r5.toString()
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r5)
            int r5 = r2.length()
            r11 = r5
            goto L_0x00fb
        L_0x00fa:
            r11 = r6
        L_0x00fb:
            if (r10 < r11) goto L_0x0109
            java.lang.String r5 = "Ignoring styl with start ("
            java.lang.String r6 = ") >= end ("
            java.lang.String r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.BsUTWEAMAI(r10, r11, r5, r6, r8)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r5)
            goto L_0x0123
        L_0x0109:
            int r8 = r0.defaultFontFace
            r17 = 0
            r5 = r2
            r6 = r7
            r7 = r8
            r8 = r10
            r9 = r11
            r18 = r10
            r10 = r17
            SJowARcXwM(r5, r6, r7, r8, r9, r10)
            int r7 = r0.defaultColorRgba
            r10 = 0
            r6 = r16
            r8 = r18
            cWbN6pumKk(r5, r6, r7, r8, r9, r10)
        L_0x0123:
            int r15 = r15 + 1
            r11 = 0
            goto L_0x00ae
        L_0x0127:
            com.google.android.exoplayer2.text.SubtitleDecoderException r1 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            r1.<init>((java.lang.String) r3)
            throw r1
        L_0x012d:
            com.google.android.exoplayer2.text.SubtitleDecoderException r1 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            r1.<init>((java.lang.String) r3)
            throw r1
        L_0x0133:
            r6 = 1952608120(0x74626f78, float:7.176025E31)
            if (r5 != r6) goto L_0x015e
            boolean r5 = r0.customVerticalPlacement
            if (r5 == 0) goto L_0x015e
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.parsableByteArray
            int r1 = r1.HISPj7KHQ7()
            if (r1 < r4) goto L_0x0158
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.parsableByteArray
            int r1 = r1.OooOo0O()
            float r1 = (float) r1
            int r5 = r0.calculatedVideoTrackHeight
            float r5 = (float) r5
            float r1 = r1 / r5
            r5 = 0
            r6 = 1064514355(0x3f733333, float:0.95)
            float r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.SJowARcXwM(r1, r5, r6)
            goto L_0x015e
        L_0x0158:
            com.google.android.exoplayer2.text.SubtitleDecoderException r1 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            r1.<init>((java.lang.String) r3)
            throw r1
        L_0x015e:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r0.parsableByteArray
            int r12 = r12 + r13
            r5.OooOoOO(r12)
            r11 = 0
            goto L_0x007e
        L_0x0167:
            oOOO0O0O.o0Oo0OOO.Wja3o2vx62 r3 = new oOOO0O0O.o0Oo0OOO.Wja3o2vx62
            oOOO0O0O.o0Oo0O0.HISPj7KHQ7 r4 = new oOOO0O0O.o0Oo0O0.HISPj7KHQ7
            r4.<init>()
            r4.OooO0o(r2)
            r2 = 0
            r4.SJowARcXwM(r1, r2)
            r4.OyIbF7L6XB(r2)
            oOOO0O0O.o0Oo0O0.Wja3o2vx62 r1 = r4.HISPj7KHQ7()
            r3.<init>(r1)
            return r3
        L_0x0180:
            com.google.android.exoplayer2.text.SubtitleDecoderException r1 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            r1.<init>((java.lang.String) r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0OOO.C4584HISPj7KHQ7.R7N8DF4OVS(byte[], int, boolean):oOOO0O0O.o0Oo0O0.OooO00o");
    }
}
