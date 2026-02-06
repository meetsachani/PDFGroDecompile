package oOOO0O0O.o0Oo0O;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00OO0oo.C2288DxDJysLV5r;
import oOOO0O0O.o0Oo0O0.C4560HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class OyIbF7L6XB {
    private static final int DATA_TYPE_24_TABLE_DATA = 32;
    private static final int DATA_TYPE_28_TABLE_DATA = 33;
    private static final int DATA_TYPE_2BP_CODE_STRING = 16;
    private static final int DATA_TYPE_48_TABLE_DATA = 34;
    private static final int DATA_TYPE_4BP_CODE_STRING = 17;
    private static final int DATA_TYPE_8BP_CODE_STRING = 18;
    private static final int DATA_TYPE_END_LINE = 240;
    private static final int OBJECT_CODING_PIXELS = 0;
    private static final int OBJECT_CODING_STRING = 1;
    private static final int PAGE_STATE_NORMAL = 0;
    private static final int REGION_DEPTH_4_BIT = 2;
    private static final int REGION_DEPTH_8_BIT = 3;
    private static final int SEGMENT_TYPE_CLUT_DEFINITION = 18;
    private static final int SEGMENT_TYPE_DISPLAY_DEFINITION = 20;
    private static final int SEGMENT_TYPE_OBJECT_DATA = 19;
    private static final int SEGMENT_TYPE_PAGE_COMPOSITION = 16;
    private static final int SEGMENT_TYPE_REGION_COMPOSITION = 17;
    private static final String TAG = "DvbParser";
    private static final byte[] defaultMap2To4 = {0, 7, 8, 15};
    private static final byte[] defaultMap2To8 = {0, 119, -120, -1};
    private static final byte[] defaultMap4To8 = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    private Bitmap bitmap;
    private final Canvas canvas = new Canvas();
    private final Wja3o2vx62 defaultClutDefinition = new Wja3o2vx62(0, new int[]{0, -1, -16777216, -8421505}, eyd3OXAZgV(), DxDJysLV5r());
    private final eyd3OXAZgV defaultDisplayDefinition = new eyd3OXAZgV(719, 575, 0, 719, 0, 575);
    private final Paint defaultPaint;
    private final Paint fillRegionPaint;
    private final SJowARcXwM subtitleService;

    public OyIbF7L6XB(int i, int i2) {
        Paint paint = new Paint();
        this.defaultPaint = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect((PathEffect) null);
        Paint paint2 = new Paint();
        this.fillRegionPaint = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect((PathEffect) null);
        this.subtitleService = new SJowARcXwM(i, i2);
    }

    public static int BsUTWEAMAI(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static int[] DxDJysLV5r() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            int i2 = 255;
            if (i < 8) {
                int i3 = (i & 1) != 0 ? 255 : 0;
                int i4 = (i & 2) != 0 ? 255 : 0;
                if ((i & 4) == 0) {
                    i2 = 0;
                }
                iArr[i] = BsUTWEAMAI(63, i3, i4, i2);
            } else {
                int i5 = i & Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                int i6 = 170;
                int i7 = 85;
                if (i5 == 0) {
                    int i8 = ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0);
                    int i9 = ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0);
                    if ((i & 4) == 0) {
                        i7 = 0;
                    }
                    if ((i & 64) == 0) {
                        i6 = 0;
                    }
                    iArr[i] = BsUTWEAMAI(255, i8, i9, i7 + i6);
                } else if (i5 != 8) {
                    int i10 = 43;
                    if (i5 == 128) {
                        int i11 = ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0);
                        int i12 = ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        int i13 = i10 + 127;
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = BsUTWEAMAI(255, i11, i12, i13 + i7);
                    } else if (i5 == 136) {
                        int i14 = ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0);
                        int i15 = ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = BsUTWEAMAI(255, i14, i15, i10 + i7);
                    }
                } else {
                    int i16 = ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0);
                    int i17 = ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0);
                    if ((i & 4) == 0) {
                        i7 = 0;
                    }
                    if ((i & 64) == 0) {
                        i6 = 0;
                    }
                    iArr[i] = BsUTWEAMAI(127, i16, i17, i7 + i6);
                }
            }
        }
        return iArr;
    }

    public static byte[] HISPj7KHQ7(int i, int i2, C4641OooOoOO oooOoOO) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) oooOoOO.SJowARcXwM(i2);
        }
        return bArr;
    }

    /* JADX WARNING: Incorrect type for immutable var: ssa=byte, code=int, for r3v31, types: [byte] */
    /* JADX WARNING: Incorrect type for immutable var: ssa=byte, code=int, for r3v6, types: [byte] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01f6 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0229 A[LOOP:3: B:84:0x0178->B:113:0x0229, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0224 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0187  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void R7N8DF4OVS(byte[] r23, int[] r24, int r25, int r26, int r27, android.graphics.Paint r28, android.graphics.Canvas r29) {
        /*
            r0 = r23
            r1 = r25
            r8 = r28
            oOOO0O0O.o0Oo0Oo.OooOoOO r9 = new oOOO0O0O.o0Oo0Oo.OooOoOO
            int r2 = r0.length
            r9.<init>(r0, r2)
            r2 = r26
            r10 = r27
            r11 = 0
            r12 = 0
            r13 = 0
        L_0x0013:
            int r3 = r9.Wja3o2vx62()
            if (r3 == 0) goto L_0x0234
            r14 = 8
            int r3 = r9.SJowARcXwM(r14)
            r4 = 240(0xf0, float:3.36E-43)
            if (r3 == r4) goto L_0x022e
            r15 = 1
            r16 = 0
            r7 = 3
            r6 = 4
            r5 = 2
            switch(r3) {
                case 16: goto L_0x015d;
                case 17: goto L_0x009e;
                case 18: goto L_0x0041;
                default: goto L_0x002c;
            }
        L_0x002c:
            switch(r3) {
                case 32: goto L_0x003c;
                case 33: goto L_0x0037;
                case 34: goto L_0x0030;
                default: goto L_0x002f;
            }
        L_0x002f:
            goto L_0x0013
        L_0x0030:
            r3 = 16
            byte[] r12 = HISPj7KHQ7(r3, r14, r9)
            goto L_0x0013
        L_0x0037:
            byte[] r11 = HISPj7KHQ7(r6, r14, r9)
            goto L_0x0013
        L_0x003c:
            byte[] r13 = HISPj7KHQ7(r6, r6, r9)
            goto L_0x0013
        L_0x0041:
            r7 = r2
            r2 = r16
        L_0x0044:
            int r3 = r9.SJowARcXwM(r14)
            if (r3 == 0) goto L_0x004f
            r17 = r2
            r18 = r15
            goto L_0x0077
        L_0x004f:
            boolean r3 = r9.cWbN6pumKk()
            r4 = 7
            if (r3 != 0) goto L_0x006a
            int r3 = r9.SJowARcXwM(r4)
            if (r3 == 0) goto L_0x0063
            r17 = r2
            r18 = r3
            r3 = r16
            goto L_0x0077
        L_0x0063:
            r17 = r15
            r3 = r16
            r18 = r3
            goto L_0x0077
        L_0x006a:
            int r3 = r9.SJowARcXwM(r4)
            int r4 = r9.SJowARcXwM(r14)
            r17 = r2
            r18 = r3
            r3 = r4
        L_0x0077:
            if (r18 == 0) goto L_0x0092
            if (r8 == 0) goto L_0x0092
            r2 = r24[r3]
            r8.setColor(r2)
            float r3 = (float) r7
            float r4 = (float) r10
            int r2 = r7 + r18
            float r5 = (float) r2
            int r2 = r10 + 1
            float r6 = (float) r2
            r2 = r29
            r19 = r7
            r7 = r28
            r2.drawRect(r3, r4, r5, r6, r7)
            goto L_0x0094
        L_0x0092:
            r19 = r7
        L_0x0094:
            int r7 = r19 + r18
            if (r17 == 0) goto L_0x009b
        L_0x0098:
            r2 = r7
            goto L_0x0013
        L_0x009b:
            r2 = r17
            goto L_0x0044
        L_0x009e:
            if (r1 != r7) goto L_0x00a9
            if (r12 != 0) goto L_0x00a5
            byte[] r3 = defaultMap4To8
            goto L_0x00a6
        L_0x00a5:
            r3 = r12
        L_0x00a6:
            r17 = r3
            goto L_0x00ab
        L_0x00a9:
            r17 = 0
        L_0x00ab:
            r4 = r2
            r2 = r16
        L_0x00ae:
            int r3 = r9.SJowARcXwM(r6)
            if (r3 == 0) goto L_0x00ba
            r18 = r2
            r19 = r15
            goto L_0x011b
        L_0x00ba:
            boolean r3 = r9.cWbN6pumKk()
            if (r3 != 0) goto L_0x00d6
            int r3 = r9.SJowARcXwM(r7)
            if (r3 == 0) goto L_0x00cf
            int r3 = r3 + 2
            r18 = r2
            r19 = r3
        L_0x00cc:
            r3 = r16
            goto L_0x011b
        L_0x00cf:
            r18 = r15
        L_0x00d1:
            r3 = r16
            r19 = r3
            goto L_0x011b
        L_0x00d6:
            boolean r3 = r9.cWbN6pumKk()
            if (r3 != 0) goto L_0x00ec
            int r3 = r9.SJowARcXwM(r5)
            int r3 = r3 + r6
            int r18 = r9.SJowARcXwM(r6)
        L_0x00e5:
            r19 = r3
            r3 = r18
            r18 = r2
            goto L_0x011b
        L_0x00ec:
            int r3 = r9.SJowARcXwM(r5)
            if (r3 == 0) goto L_0x0116
            if (r3 == r15) goto L_0x0111
            if (r3 == r5) goto L_0x0106
            if (r3 == r7) goto L_0x00fb
            r18 = r2
            goto L_0x00d1
        L_0x00fb:
            int r3 = r9.SJowARcXwM(r14)
            int r3 = r3 + 25
            int r18 = r9.SJowARcXwM(r6)
            goto L_0x00e5
        L_0x0106:
            int r3 = r9.SJowARcXwM(r6)
            int r3 = r3 + 9
            int r18 = r9.SJowARcXwM(r6)
            goto L_0x00e5
        L_0x0111:
            r18 = r2
            r19 = r5
            goto L_0x00cc
        L_0x0116:
            r18 = r2
            r19 = r15
            goto L_0x00cc
        L_0x011b:
            if (r19 == 0) goto L_0x0146
            if (r8 == 0) goto L_0x0146
            if (r17 == 0) goto L_0x0123
            byte r3 = r17[r3]
        L_0x0123:
            r2 = r24[r3]
            r8.setColor(r2)
            float r3 = (float) r4
            float r2 = (float) r10
            int r0 = r4 + r19
            float r0 = (float) r0
            int r5 = r10 + 1
            float r5 = (float) r5
            r20 = r2
            r2 = r29
            r21 = r4
            r4 = r20
            r22 = r5
            r14 = 2
            r5 = r0
            r0 = r6
            r6 = r22
            r0 = r7
            r7 = r28
            r2.drawRect(r3, r4, r5, r6, r7)
            goto L_0x014a
        L_0x0146:
            r21 = r4
            r14 = r5
            r0 = r7
        L_0x014a:
            int r4 = r21 + r19
            if (r18 == 0) goto L_0x0154
            r9.eyd3OXAZgV()
            r2 = r4
            goto L_0x0013
        L_0x0154:
            r7 = r0
            r5 = r14
            r2 = r18
            r6 = 4
            r14 = 8
            goto L_0x00ae
        L_0x015d:
            r14 = r5
            r0 = r7
            if (r1 != r0) goto L_0x016a
            if (r11 != 0) goto L_0x0166
            byte[] r3 = defaultMap2To8
            goto L_0x0167
        L_0x0166:
            r3 = r11
        L_0x0167:
            r17 = r3
            goto L_0x0175
        L_0x016a:
            if (r1 != r14) goto L_0x0173
            if (r13 != 0) goto L_0x0171
            byte[] r3 = defaultMap2To4
            goto L_0x0167
        L_0x0171:
            r3 = r13
            goto L_0x0167
        L_0x0173:
            r17 = 0
        L_0x0175:
            r7 = r2
            r2 = r16
        L_0x0178:
            int r3 = r9.SJowARcXwM(r14)
            if (r3 == 0) goto L_0x0187
            r18 = r2
            r19 = r15
        L_0x0182:
            r5 = 4
            r6 = 8
            goto L_0x01f4
        L_0x0187:
            boolean r3 = r9.cWbN6pumKk()
            if (r3 == 0) goto L_0x019c
            int r3 = r9.SJowARcXwM(r0)
            int r5 = r3 + 3
            int r3 = r9.SJowARcXwM(r14)
            r18 = r2
            r19 = r5
            goto L_0x0182
        L_0x019c:
            boolean r3 = r9.cWbN6pumKk()
            if (r3 == 0) goto L_0x01a9
            r18 = r2
            r19 = r15
            r3 = r16
            goto L_0x0182
        L_0x01a9:
            int r3 = r9.SJowARcXwM(r14)
            if (r3 == 0) goto L_0x01eb
            if (r3 == r15) goto L_0x01e1
            if (r3 == r14) goto L_0x01ce
            if (r3 == r0) goto L_0x01bc
            r18 = r2
            r3 = r16
            r19 = r3
            goto L_0x0182
        L_0x01bc:
            r6 = 8
            int r3 = r9.SJowARcXwM(r6)
            int r5 = r3 + 29
            int r3 = r9.SJowARcXwM(r14)
            r18 = r2
            r19 = r5
            r5 = 4
            goto L_0x01f4
        L_0x01ce:
            r5 = 4
            r6 = 8
            int r3 = r9.SJowARcXwM(r5)
            int r3 = r3 + 12
            int r4 = r9.SJowARcXwM(r14)
            r18 = r2
            r19 = r3
            r3 = r4
            goto L_0x01f4
        L_0x01e1:
            r5 = 4
            r6 = 8
            r18 = r2
            r19 = r14
            r3 = r16
            goto L_0x01f4
        L_0x01eb:
            r5 = 4
            r6 = 8
            r18 = r15
            r3 = r16
            r19 = r3
        L_0x01f4:
            if (r19 == 0) goto L_0x021b
            if (r8 == 0) goto L_0x021b
            if (r17 == 0) goto L_0x01fc
            byte r3 = r17[r3]
        L_0x01fc:
            r2 = r24[r3]
            r8.setColor(r2)
            float r3 = (float) r7
            float r4 = (float) r10
            int r2 = r7 + r19
            float r2 = (float) r2
            int r0 = r10 + 1
            float r0 = (float) r0
            r21 = r2
            r2 = r29
            r22 = r5
            r5 = r21
            r21 = r6
            r6 = r0
            r0 = r7
            r7 = r28
            r2.drawRect(r3, r4, r5, r6, r7)
            goto L_0x0220
        L_0x021b:
            r22 = r5
            r21 = r6
            r0 = r7
        L_0x0220:
            int r7 = r0 + r19
            if (r18 == 0) goto L_0x0229
            r9.eyd3OXAZgV()
            goto L_0x0098
        L_0x0229:
            r2 = r18
            r0 = 3
            goto L_0x0178
        L_0x022e:
            int r10 = r10 + 2
            r2 = r26
            goto L_0x0013
        L_0x0234:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0O.OyIbF7L6XB.R7N8DF4OVS(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    public static DxDJysLV5r SJowARcXwM(C4641OooOoOO oooOoOO) {
        byte[] bArr;
        int SJowARcXwM = oooOoOO.SJowARcXwM(16);
        oooOoOO.OooO0o0(4);
        int SJowARcXwM2 = oooOoOO.SJowARcXwM(2);
        boolean cWbN6pumKk = oooOoOO.cWbN6pumKk();
        oooOoOO.OooO0o0(1);
        byte[] bArr2 = C4650Oooo0o0.R7N8DF4OVS;
        if (SJowARcXwM2 == 1) {
            oooOoOO.OooO0o0(oooOoOO.SJowARcXwM(8) * 16);
        } else if (SJowARcXwM2 == 0) {
            int SJowARcXwM3 = oooOoOO.SJowARcXwM(16);
            int SJowARcXwM4 = oooOoOO.SJowARcXwM(16);
            if (SJowARcXwM3 > 0) {
                bArr2 = new byte[SJowARcXwM3];
                oooOoOO.OooO00o(SJowARcXwM3, bArr2);
            }
            if (SJowARcXwM4 > 0) {
                bArr = new byte[SJowARcXwM4];
                oooOoOO.OooO00o(SJowARcXwM4, bArr);
                return new DxDJysLV5r(SJowARcXwM, cWbN6pumKk, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new DxDJysLV5r(SJowARcXwM, cWbN6pumKk, bArr2, bArr);
    }

    public static Wja3o2vx62 cWbN6pumKk(C4641OooOoOO oooOoOO, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        C4641OooOoOO oooOoOO2 = oooOoOO;
        int i7 = 8;
        int SJowARcXwM = oooOoOO2.SJowARcXwM(8);
        oooOoOO2.OooO0o0(8);
        int i8 = 2;
        int i9 = i - 2;
        int i10 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] eyd3OXAZgV = eyd3OXAZgV();
        int[] DxDJysLV5r = DxDJysLV5r();
        while (i9 > 0) {
            int SJowARcXwM2 = oooOoOO2.SJowARcXwM(i7);
            int SJowARcXwM3 = oooOoOO2.SJowARcXwM(i7);
            int[] iArr2 = (SJowARcXwM3 & 128) != 0 ? iArr : (SJowARcXwM3 & 64) != 0 ? eyd3OXAZgV : DxDJysLV5r;
            if ((SJowARcXwM3 & 1) != 0) {
                i5 = oooOoOO2.SJowARcXwM(i7);
                i4 = oooOoOO2.SJowARcXwM(i7);
                i3 = oooOoOO2.SJowARcXwM(i7);
                i2 = oooOoOO2.SJowARcXwM(i7);
                i6 = i9 - 6;
            } else {
                i3 = oooOoOO2.SJowARcXwM(4) << 4;
                i6 = i9 - 4;
                int SJowARcXwM4 = oooOoOO2.SJowARcXwM(4) << 4;
                i2 = oooOoOO2.SJowARcXwM(i8) << 6;
                i5 = oooOoOO2.SJowARcXwM(6) << i8;
                i4 = SJowARcXwM4;
            }
            if (i5 == 0) {
                i4 = i10;
                i3 = i4;
                i2 = 255;
            }
            double d = (double) i5;
            double d2 = (double) (i4 - 128);
            double d3 = (double) (i3 - 128);
            iArr2[SJowARcXwM2] = BsUTWEAMAI((byte) (255 - (i2 & 255)), C4650Oooo0o0.OyIbF7L6XB((int) ((1.402d * d2) + d), 0, 255), C4650Oooo0o0.OyIbF7L6XB((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), C4650Oooo0o0.OyIbF7L6XB((int) ((d3 * 1.772d) + d), 0, 255));
            i9 = i6;
            i10 = 0;
            SJowARcXwM = SJowARcXwM;
            DxDJysLV5r = DxDJysLV5r;
            i7 = 8;
            i8 = 2;
        }
        return new Wja3o2vx62(SJowARcXwM, iArr, eyd3OXAZgV, DxDJysLV5r);
    }

    public static int[] eyd3OXAZgV() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = BsUTWEAMAI(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = 127;
                int i3 = (i & 1) != 0 ? 127 : 0;
                int i4 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i2 = 0;
                }
                iArr[i] = BsUTWEAMAI(255, i3, i4, i2);
            }
        }
        return iArr;
    }

    public final void OyIbF7L6XB() {
        SJowARcXwM sJowARcXwM = this.subtitleService;
        sJowARcXwM.eyd3OXAZgV.clear();
        sJowARcXwM.DxDJysLV5r.clear();
        sJowARcXwM.BsUTWEAMAI.clear();
        sJowARcXwM.R7N8DF4OVS.clear();
        sJowARcXwM.cWbN6pumKk.clear();
        sJowARcXwM.SJowARcXwM = null;
        sJowARcXwM.OyIbF7L6XB = null;
    }

    public final List Wja3o2vx62(byte[] bArr, int i) {
        char c;
        char c2;
        int i2;
        eyd3OXAZgV eyd3oxazgv;
        ArrayList arrayList;
        int i3;
        C2288DxDJysLV5r dxDJysLV5r;
        boolean z;
        R7N8DF4OVS r7n8df4ovs;
        int i4;
        int i5;
        int i6;
        int i7;
        C4641OooOoOO oooOoOO = new C4641OooOoOO(bArr, i);
        while (oooOoOO.Wja3o2vx62() >= 48 && oooOoOO.SJowARcXwM(8) == 15) {
            SJowARcXwM sJowARcXwM = this.subtitleService;
            int SJowARcXwM = oooOoOO.SJowARcXwM(8);
            int i8 = 16;
            int SJowARcXwM2 = oooOoOO.SJowARcXwM(16);
            int SJowARcXwM3 = oooOoOO.SJowARcXwM(16);
            int DxDJysLV5r = oooOoOO.DxDJysLV5r() + SJowARcXwM3;
            if (SJowARcXwM3 * 8 > oooOoOO.Wja3o2vx62()) {
                C4632OooOOOo.R7N8DF4OVS(TAG, "Data field length exceeds limit");
                oooOoOO.OooO0o0(oooOoOO.Wja3o2vx62());
            } else {
                switch (SJowARcXwM) {
                    case 16:
                        if (SJowARcXwM2 == sJowARcXwM.HISPj7KHQ7) {
                            C2288DxDJysLV5r dxDJysLV5r2 = sJowARcXwM.OyIbF7L6XB;
                            oooOoOO.SJowARcXwM(8);
                            int SJowARcXwM4 = oooOoOO.SJowARcXwM(4);
                            int SJowARcXwM5 = oooOoOO.SJowARcXwM(2);
                            oooOoOO.OooO0o0(2);
                            int i9 = SJowARcXwM3 - 2;
                            SparseArray sparseArray = new SparseArray();
                            while (i9 > 0) {
                                int SJowARcXwM6 = oooOoOO.SJowARcXwM(8);
                                oooOoOO.OooO0o0(8);
                                i9 -= 6;
                                sparseArray.put(SJowARcXwM6, new BsUTWEAMAI(oooOoOO.SJowARcXwM(16), oooOoOO.SJowARcXwM(16)));
                            }
                            C2288DxDJysLV5r dxDJysLV5r3 = new C2288DxDJysLV5r(SJowARcXwM4, SJowARcXwM5, sparseArray);
                            if (SJowARcXwM5 == 0) {
                                if (!(dxDJysLV5r2 == null || dxDJysLV5r2.HISPj7KHQ7 == SJowARcXwM4)) {
                                    sJowARcXwM.OyIbF7L6XB = dxDJysLV5r3;
                                    break;
                                }
                            } else {
                                sJowARcXwM.OyIbF7L6XB = dxDJysLV5r3;
                                sJowARcXwM.eyd3OXAZgV.clear();
                                sJowARcXwM.DxDJysLV5r.clear();
                                sJowARcXwM.BsUTWEAMAI.clear();
                                break;
                            }
                        }
                        break;
                    case 17:
                        C2288DxDJysLV5r dxDJysLV5r4 = sJowARcXwM.OyIbF7L6XB;
                        if (SJowARcXwM2 == sJowARcXwM.HISPj7KHQ7 && dxDJysLV5r4 != null) {
                            int SJowARcXwM7 = oooOoOO.SJowARcXwM(8);
                            oooOoOO.OooO0o0(4);
                            boolean cWbN6pumKk = oooOoOO.cWbN6pumKk();
                            oooOoOO.OooO0o0(3);
                            int SJowARcXwM8 = oooOoOO.SJowARcXwM(16);
                            int SJowARcXwM9 = oooOoOO.SJowARcXwM(16);
                            oooOoOO.SJowARcXwM(3);
                            int SJowARcXwM10 = oooOoOO.SJowARcXwM(3);
                            oooOoOO.OooO0o0(2);
                            int SJowARcXwM11 = oooOoOO.SJowARcXwM(8);
                            int SJowARcXwM12 = oooOoOO.SJowARcXwM(8);
                            int SJowARcXwM13 = oooOoOO.SJowARcXwM(4);
                            int SJowARcXwM14 = oooOoOO.SJowARcXwM(2);
                            oooOoOO.OooO0o0(2);
                            int i10 = SJowARcXwM3 - 10;
                            SparseArray sparseArray2 = new SparseArray();
                            while (i10 > 0) {
                                int SJowARcXwM15 = oooOoOO.SJowARcXwM(i8);
                                int SJowARcXwM16 = oooOoOO.SJowARcXwM(2);
                                oooOoOO.SJowARcXwM(2);
                                int SJowARcXwM17 = oooOoOO.SJowARcXwM(12);
                                oooOoOO.OooO0o0(4);
                                int SJowARcXwM18 = oooOoOO.SJowARcXwM(12);
                                int i11 = i10 - 6;
                                if (SJowARcXwM16 == 1 || SJowARcXwM16 == 2) {
                                    oooOoOO.SJowARcXwM(8);
                                    oooOoOO.SJowARcXwM(8);
                                    i10 -= 8;
                                } else {
                                    i10 = i11;
                                }
                                sparseArray2.put(SJowARcXwM15, new cWbN6pumKk(SJowARcXwM17, SJowARcXwM18));
                                i8 = 16;
                            }
                            R7N8DF4OVS r7n8df4ovs2 = new R7N8DF4OVS(SJowARcXwM7, cWbN6pumKk, SJowARcXwM8, SJowARcXwM9, SJowARcXwM10, SJowARcXwM11, SJowARcXwM12, SJowARcXwM13, SJowARcXwM14, sparseArray2);
                            SparseArray sparseArray3 = sJowARcXwM.eyd3OXAZgV;
                            if (dxDJysLV5r4.Wja3o2vx62 == 0 && (r7n8df4ovs = (R7N8DF4OVS) sparseArray3.get(SJowARcXwM7)) != null) {
                                int i12 = 0;
                                while (true) {
                                    SparseArray sparseArray4 = r7n8df4ovs.OooO00o;
                                    if (i12 < sparseArray4.size()) {
                                        r7n8df4ovs2.OooO00o.put(sparseArray4.keyAt(i12), (cWbN6pumKk) sparseArray4.valueAt(i12));
                                        i12++;
                                    }
                                }
                            }
                            sparseArray3.put(r7n8df4ovs2.HISPj7KHQ7, r7n8df4ovs2);
                            break;
                        }
                    case 18:
                        if (SJowARcXwM2 != sJowARcXwM.HISPj7KHQ7) {
                            if (SJowARcXwM2 == sJowARcXwM.Wja3o2vx62) {
                                Wja3o2vx62 cWbN6pumKk2 = cWbN6pumKk(oooOoOO, SJowARcXwM3);
                                sJowARcXwM.R7N8DF4OVS.put(cWbN6pumKk2.HISPj7KHQ7, cWbN6pumKk2);
                                break;
                            }
                        } else {
                            Wja3o2vx62 cWbN6pumKk3 = cWbN6pumKk(oooOoOO, SJowARcXwM3);
                            sJowARcXwM.DxDJysLV5r.put(cWbN6pumKk3.HISPj7KHQ7, cWbN6pumKk3);
                            break;
                        }
                        break;
                    case 19:
                        if (SJowARcXwM2 != sJowARcXwM.HISPj7KHQ7) {
                            if (SJowARcXwM2 == sJowARcXwM.Wja3o2vx62) {
                                DxDJysLV5r SJowARcXwM19 = SJowARcXwM(oooOoOO);
                                sJowARcXwM.cWbN6pumKk.put(SJowARcXwM19.HISPj7KHQ7, SJowARcXwM19);
                                break;
                            }
                        } else {
                            DxDJysLV5r SJowARcXwM20 = SJowARcXwM(oooOoOO);
                            sJowARcXwM.BsUTWEAMAI.put(SJowARcXwM20.HISPj7KHQ7, SJowARcXwM20);
                            break;
                        }
                        break;
                    case 20:
                        if (SJowARcXwM2 == sJowARcXwM.HISPj7KHQ7) {
                            oooOoOO.OooO0o0(4);
                            boolean cWbN6pumKk4 = oooOoOO.cWbN6pumKk();
                            oooOoOO.OooO0o0(3);
                            int SJowARcXwM21 = oooOoOO.SJowARcXwM(16);
                            int SJowARcXwM22 = oooOoOO.SJowARcXwM(16);
                            if (cWbN6pumKk4) {
                                int SJowARcXwM23 = oooOoOO.SJowARcXwM(16);
                                i6 = oooOoOO.SJowARcXwM(16);
                                i5 = oooOoOO.SJowARcXwM(16);
                                i4 = oooOoOO.SJowARcXwM(16);
                                i7 = SJowARcXwM23;
                            } else {
                                i6 = SJowARcXwM21;
                                i4 = SJowARcXwM22;
                                i7 = 0;
                                i5 = 0;
                            }
                            sJowARcXwM.SJowARcXwM = new eyd3OXAZgV(SJowARcXwM21, SJowARcXwM22, i7, i6, i5, i4);
                            break;
                        }
                        break;
                }
                oooOoOO.OooO0o(DxDJysLV5r - oooOoOO.DxDJysLV5r());
            }
        }
        SJowARcXwM sJowARcXwM2 = this.subtitleService;
        C2288DxDJysLV5r dxDJysLV5r5 = sJowARcXwM2.OyIbF7L6XB;
        if (dxDJysLV5r5 == null) {
            return Collections.emptyList();
        }
        eyd3OXAZgV eyd3oxazgv2 = sJowARcXwM2.SJowARcXwM;
        if (eyd3oxazgv2 == null) {
            eyd3oxazgv2 = this.defaultDisplayDefinition;
        }
        Bitmap bitmap2 = this.bitmap;
        if (!(bitmap2 != null && eyd3oxazgv2.HISPj7KHQ7 + 1 == bitmap2.getWidth() && eyd3oxazgv2.Wja3o2vx62 + 1 == this.bitmap.getHeight())) {
            Bitmap createBitmap = Bitmap.createBitmap(eyd3oxazgv2.HISPj7KHQ7 + 1, eyd3oxazgv2.Wja3o2vx62 + 1, Bitmap.Config.ARGB_8888);
            this.bitmap = createBitmap;
            this.canvas.setBitmap(createBitmap);
        }
        ArrayList arrayList2 = new ArrayList();
        int i13 = 0;
        while (true) {
            SparseArray sparseArray5 = dxDJysLV5r5.eyd3OXAZgV;
            if (i13 >= sparseArray5.size()) {
                return Collections.unmodifiableList(arrayList2);
            }
            this.canvas.save();
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) sparseArray5.valueAt(i13);
            R7N8DF4OVS r7n8df4ovs3 = (R7N8DF4OVS) this.subtitleService.eyd3OXAZgV.get(sparseArray5.keyAt(i13));
            int i14 = bsUTWEAMAI.HISPj7KHQ7 + eyd3oxazgv2.eyd3OXAZgV;
            int i15 = bsUTWEAMAI.Wja3o2vx62 + eyd3oxazgv2.BsUTWEAMAI;
            int min = Math.min(r7n8df4ovs3.eyd3OXAZgV + i14, eyd3oxazgv2.DxDJysLV5r);
            int i16 = r7n8df4ovs3.DxDJysLV5r;
            int i17 = i15 + i16;
            this.canvas.clipRect(i14, i15, min, Math.min(i17, eyd3oxazgv2.R7N8DF4OVS));
            SparseArray sparseArray6 = this.subtitleService.DxDJysLV5r;
            int i18 = r7n8df4ovs3.R7N8DF4OVS;
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) sparseArray6.get(i18);
            if (wja3o2vx62 == null && (wja3o2vx62 = (Wja3o2vx62) this.subtitleService.R7N8DF4OVS.get(i18)) == null) {
                wja3o2vx62 = this.defaultClutDefinition;
            }
            int i19 = 0;
            while (true) {
                SparseArray sparseArray7 = r7n8df4ovs3.OooO00o;
                if (i19 < sparseArray7.size()) {
                    int keyAt = sparseArray7.keyAt(i19);
                    cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) sparseArray7.valueAt(i19);
                    DxDJysLV5r dxDJysLV5r6 = (DxDJysLV5r) this.subtitleService.BsUTWEAMAI.get(keyAt);
                    if (dxDJysLV5r6 == null) {
                        dxDJysLV5r6 = (DxDJysLV5r) this.subtitleService.cWbN6pumKk.get(keyAt);
                    }
                    if (dxDJysLV5r6 != null) {
                        Paint paint = dxDJysLV5r6.Wja3o2vx62 ? null : this.defaultPaint;
                        int i20 = cwbn6pumkk.HISPj7KHQ7 + i14;
                        int i21 = cwbn6pumkk.Wja3o2vx62 + i15;
                        dxDJysLV5r = dxDJysLV5r5;
                        Canvas canvas2 = this.canvas;
                        i3 = i13;
                        int i22 = r7n8df4ovs3.BsUTWEAMAI;
                        arrayList = arrayList2;
                        eyd3oxazgv = eyd3oxazgv2;
                        int[] iArr = i22 == 3 ? wja3o2vx62.DxDJysLV5r : i22 == 2 ? wja3o2vx62.eyd3OXAZgV : wja3o2vx62.Wja3o2vx62;
                        int i23 = i22;
                        int i24 = i20;
                        Paint paint2 = paint;
                        Canvas canvas3 = canvas2;
                        R7N8DF4OVS(dxDJysLV5r6.eyd3OXAZgV, iArr, i23, i24, i21, paint2, canvas3);
                        z = true;
                        R7N8DF4OVS(dxDJysLV5r6.DxDJysLV5r, iArr, i23, i24, i21 + 1, paint2, canvas3);
                    } else {
                        eyd3oxazgv = eyd3oxazgv2;
                        dxDJysLV5r = dxDJysLV5r5;
                        arrayList = arrayList2;
                        i3 = i13;
                        z = true;
                    }
                    i19++;
                    boolean z2 = z;
                    dxDJysLV5r5 = dxDJysLV5r;
                    i13 = i3;
                    arrayList2 = arrayList;
                    eyd3oxazgv2 = eyd3oxazgv;
                } else {
                    eyd3OXAZgV eyd3oxazgv3 = eyd3oxazgv2;
                    C2288DxDJysLV5r dxDJysLV5r7 = dxDJysLV5r5;
                    ArrayList arrayList3 = arrayList2;
                    int i25 = i13;
                    boolean z3 = r7n8df4ovs3.Wja3o2vx62;
                    int i26 = r7n8df4ovs3.eyd3OXAZgV;
                    if (z3) {
                        int i27 = r7n8df4ovs3.BsUTWEAMAI;
                        c2 = 3;
                        if (i27 == 3) {
                            i2 = wja3o2vx62.DxDJysLV5r[r7n8df4ovs3.cWbN6pumKk];
                            c = 2;
                        } else {
                            c = 2;
                            i2 = i27 == 2 ? wja3o2vx62.eyd3OXAZgV[r7n8df4ovs3.SJowARcXwM] : wja3o2vx62.Wja3o2vx62[r7n8df4ovs3.OyIbF7L6XB];
                        }
                        this.fillRegionPaint.setColor(i2);
                        this.canvas.drawRect((float) i14, (float) i15, (float) (i14 + i26), (float) i17, this.fillRegionPaint);
                    } else {
                        c2 = 3;
                        c = 2;
                    }
                    C4560HISPj7KHQ7 hISPj7KHQ7 = new C4560HISPj7KHQ7();
                    hISPj7KHQ7.R7N8DF4OVS(Bitmap.createBitmap(this.bitmap, i14, i15, i26, i16));
                    eyd3OXAZgV eyd3oxazgv4 = eyd3oxazgv3;
                    float f = (float) eyd3oxazgv4.HISPj7KHQ7;
                    hISPj7KHQ7.OooO0O0(((float) i14) / f);
                    hISPj7KHQ7.OooO0OO(0);
                    float f2 = (float) eyd3oxazgv4.Wja3o2vx62;
                    hISPj7KHQ7.SJowARcXwM(((float) i15) / f2, 0);
                    hISPj7KHQ7.OyIbF7L6XB(0);
                    hISPj7KHQ7.OooO0o0(((float) i26) / f);
                    hISPj7KHQ7.cWbN6pumKk(((float) i16) / f2);
                    ArrayList arrayList4 = arrayList3;
                    arrayList4.add(hISPj7KHQ7.HISPj7KHQ7());
                    this.canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    this.canvas.restore();
                    char c3 = c2;
                    eyd3oxazgv2 = eyd3oxazgv4;
                    i13 = i25 + 1;
                    dxDJysLV5r5 = dxDJysLV5r7;
                    char c4 = c;
                    arrayList2 = arrayList4;
                    char c5 = c4;
                }
            }
        }
    }
}
