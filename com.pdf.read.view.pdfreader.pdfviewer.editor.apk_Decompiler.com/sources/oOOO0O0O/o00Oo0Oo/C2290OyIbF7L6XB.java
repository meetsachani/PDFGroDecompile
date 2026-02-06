package oOOO0O0O.o00OO0oo;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00O00.HISPj7KHQ7;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O00O.R7N8DF4OVS;
import oOOO0O0O.o00OO0o.C2265OooO0oO;
import oOOO0O0O.o00OO0o.C2266OooO0oo;
import oOOO0O0O.o00OO0o.C2274eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00OO0oo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C2290OyIbF7L6XB implements C2266OooO0oo {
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
    private final C2289HISPj7KHQ7 defaultClutDefinition = new C2289HISPj7KHQ7(0, new int[]{0, -1, -16777216, -8421505}, BsUTWEAMAI(), R7N8DF4OVS());
    private final C2293Wja3o2vx62 defaultDisplayDefinition = new C2293Wja3o2vx62(719, 575, 0, 719, 0, 575);
    private final Paint defaultPaint;
    private final Paint fillRegionPaint;
    private final C2292SJowARcXwM subtitleService;

    public C2290OyIbF7L6XB(List list) {
        C1913OooOOOo oooOOOo = new C1913OooOOOo((byte[]) list.get(0));
        int OooOo = oooOOOo.OooOo();
        int OooOo2 = oooOOOo.OooOo();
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
        this.subtitleService = new C2292SJowARcXwM(OooOo, OooOo2);
    }

    public static int[] BsUTWEAMAI() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = cWbN6pumKk(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = 127;
                int i3 = (i & 1) != 0 ? 127 : 0;
                int i4 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i2 = 0;
                }
                iArr[i] = cWbN6pumKk(255, i3, i4, i2);
            }
        }
        return iArr;
    }

    public static byte[] DxDJysLV5r(int i, int i2, OooOOOO oooOOOO) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) oooOOOO.SJowARcXwM(i2);
        }
        return bArr;
    }

    public static C2295eyd3OXAZgV OooO00o(OooOOOO oooOOOO) {
        byte[] bArr;
        int SJowARcXwM = oooOOOO.SJowARcXwM(16);
        oooOOOO.OooO0oO(4);
        int SJowARcXwM2 = oooOOOO.SJowARcXwM(2);
        boolean cWbN6pumKk = oooOOOO.cWbN6pumKk();
        oooOOOO.OooO0oO(1);
        byte[] bArr2 = C1919OooOo0o.R7N8DF4OVS;
        if (SJowARcXwM2 == 1) {
            oooOOOO.OooO0oO(oooOOOO.SJowARcXwM(8) * 16);
        } else if (SJowARcXwM2 == 0) {
            int SJowARcXwM3 = oooOOOO.SJowARcXwM(16);
            int SJowARcXwM4 = oooOOOO.SJowARcXwM(16);
            if (SJowARcXwM3 > 0) {
                bArr2 = new byte[SJowARcXwM3];
                oooOOOO.OooO0O0(SJowARcXwM3, bArr2);
            }
            if (SJowARcXwM4 > 0) {
                bArr = new byte[SJowARcXwM4];
                oooOOOO.OooO0O0(SJowARcXwM4, bArr);
                return new C2295eyd3OXAZgV(SJowARcXwM, cWbN6pumKk, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new C2295eyd3OXAZgV(SJowARcXwM, cWbN6pumKk, bArr2, bArr);
    }

    public static C2289HISPj7KHQ7 OyIbF7L6XB(OooOOOO oooOOOO, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        OooOOOO oooOOOO2 = oooOOOO;
        int i7 = 8;
        int SJowARcXwM = oooOOOO2.SJowARcXwM(8);
        oooOOOO2.OooO0oO(8);
        int i8 = 2;
        int i9 = i - 2;
        int i10 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] BsUTWEAMAI = BsUTWEAMAI();
        int[] R7N8DF4OVS = R7N8DF4OVS();
        while (i9 > 0) {
            int SJowARcXwM2 = oooOOOO2.SJowARcXwM(i7);
            int SJowARcXwM3 = oooOOOO2.SJowARcXwM(i7);
            int[] iArr2 = (SJowARcXwM3 & 128) != 0 ? iArr : (SJowARcXwM3 & 64) != 0 ? BsUTWEAMAI : R7N8DF4OVS;
            if ((SJowARcXwM3 & 1) != 0) {
                i5 = oooOOOO2.SJowARcXwM(i7);
                i4 = oooOOOO2.SJowARcXwM(i7);
                i3 = oooOOOO2.SJowARcXwM(i7);
                i2 = oooOOOO2.SJowARcXwM(i7);
                i6 = i9 - 6;
            } else {
                i3 = oooOOOO2.SJowARcXwM(4) << 4;
                i6 = i9 - 4;
                int SJowARcXwM4 = oooOOOO2.SJowARcXwM(4) << 4;
                i2 = oooOOOO2.SJowARcXwM(i8) << 6;
                i5 = oooOOOO2.SJowARcXwM(6) << i8;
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
            iArr2[SJowARcXwM2] = cWbN6pumKk((byte) (255 - (i2 & 255)), C1919OooOo0o.SJowARcXwM((int) ((1.402d * d2) + d), 0, 255), C1919OooOo0o.SJowARcXwM((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), C1919OooOo0o.SJowARcXwM((int) ((d3 * 1.772d) + d), 0, 255));
            i9 = i6;
            i10 = 0;
            SJowARcXwM = SJowARcXwM;
            R7N8DF4OVS = R7N8DF4OVS;
            i7 = 8;
            i8 = 2;
        }
        return new C2289HISPj7KHQ7(SJowARcXwM, iArr, BsUTWEAMAI, R7N8DF4OVS);
    }

    public static int[] R7N8DF4OVS() {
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
                iArr[i] = cWbN6pumKk(63, i3, i4, i2);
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
                    iArr[i] = cWbN6pumKk(255, i8, i9, i7 + i6);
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
                        iArr[i] = cWbN6pumKk(255, i11, i12, i13 + i7);
                    } else if (i5 == 136) {
                        int i14 = ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0);
                        int i15 = ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = cWbN6pumKk(255, i14, i15, i10 + i7);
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
                    iArr[i] = cWbN6pumKk(127, i16, i17, i7 + i6);
                }
            }
        }
        return iArr;
    }

    /* JADX WARNING: Incorrect type for immutable var: ssa=byte, code=int, for r3v31, types: [byte] */
    /* JADX WARNING: Incorrect type for immutable var: ssa=byte, code=int, for r3v6, types: [byte] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01f6 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0229 A[LOOP:3: B:84:0x0178->B:113:0x0229, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0224 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0187  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void SJowARcXwM(byte[] r23, int[] r24, int r25, int r26, int r27, android.graphics.Paint r28, android.graphics.Canvas r29) {
        /*
            r0 = r23
            r1 = r25
            r8 = r28
            oOOO0O0O.o00O00O.OooOOOO r9 = new oOOO0O0O.o00O00O.OooOOOO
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
            byte[] r12 = DxDJysLV5r(r3, r14, r9)
            goto L_0x0013
        L_0x0037:
            byte[] r11 = DxDJysLV5r(r6, r14, r9)
            goto L_0x0013
        L_0x003c:
            byte[] r13 = DxDJysLV5r(r6, r6, r9)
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OO0oo.C2290OyIbF7L6XB.SJowARcXwM(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    public static int cWbN6pumKk(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public final void HISPj7KHQ7(byte[] bArr, int i, int i2, C2265OooO0oO oooO0oO, R7N8DF4OVS r7n8df4ovs) {
        C2274eyd3OXAZgV eyd3oxazgv;
        char c;
        char c2;
        int i3;
        C2293Wja3o2vx62 wja3o2vx62;
        ArrayList arrayList;
        int i4;
        C2288DxDJysLV5r dxDJysLV5r;
        boolean z;
        C2291R7N8DF4OVS r7n8df4ovs2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = i;
        OooOOOO oooOOOO = new OooOOOO(bArr, i9 + i2);
        oooOOOO.OooO0o0(i9);
        while (oooOOOO.Wja3o2vx62() >= 48 && oooOOOO.SJowARcXwM(8) == 15) {
            C2292SJowARcXwM sJowARcXwM = this.subtitleService;
            int SJowARcXwM = oooOOOO.SJowARcXwM(8);
            int i10 = 16;
            int SJowARcXwM2 = oooOOOO.SJowARcXwM(16);
            int SJowARcXwM3 = oooOOOO.SJowARcXwM(16);
            int DxDJysLV5r = oooOOOO.DxDJysLV5r() + SJowARcXwM3;
            if (SJowARcXwM3 * 8 > oooOOOO.Wja3o2vx62()) {
                OooO.R7N8DF4OVS(TAG, "Data field length exceeds limit");
                oooOOOO.OooO0oO(oooOOOO.Wja3o2vx62());
            } else {
                switch (SJowARcXwM) {
                    case 16:
                        if (SJowARcXwM2 == sJowARcXwM.HISPj7KHQ7) {
                            C2288DxDJysLV5r dxDJysLV5r2 = sJowARcXwM.OyIbF7L6XB;
                            oooOOOO.SJowARcXwM(8);
                            int SJowARcXwM4 = oooOOOO.SJowARcXwM(4);
                            int SJowARcXwM5 = oooOOOO.SJowARcXwM(2);
                            oooOOOO.OooO0oO(2);
                            int i11 = SJowARcXwM3 - 2;
                            SparseArray sparseArray = new SparseArray();
                            while (i11 > 0) {
                                int SJowARcXwM6 = oooOOOO.SJowARcXwM(8);
                                oooOOOO.OooO0oO(8);
                                i11 -= 6;
                                sparseArray.put(SJowARcXwM6, new C2287BsUTWEAMAI(oooOOOO.SJowARcXwM(16), oooOOOO.SJowARcXwM(16)));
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
                            int SJowARcXwM7 = oooOOOO.SJowARcXwM(8);
                            oooOOOO.OooO0oO(4);
                            boolean cWbN6pumKk = oooOOOO.cWbN6pumKk();
                            oooOOOO.OooO0oO(3);
                            int SJowARcXwM8 = oooOOOO.SJowARcXwM(16);
                            int SJowARcXwM9 = oooOOOO.SJowARcXwM(16);
                            oooOOOO.SJowARcXwM(3);
                            int SJowARcXwM10 = oooOOOO.SJowARcXwM(3);
                            oooOOOO.OooO0oO(2);
                            int SJowARcXwM11 = oooOOOO.SJowARcXwM(8);
                            int SJowARcXwM12 = oooOOOO.SJowARcXwM(8);
                            int SJowARcXwM13 = oooOOOO.SJowARcXwM(4);
                            int SJowARcXwM14 = oooOOOO.SJowARcXwM(2);
                            oooOOOO.OooO0oO(2);
                            int i12 = SJowARcXwM3 - 10;
                            SparseArray sparseArray2 = new SparseArray();
                            while (i12 > 0) {
                                int SJowARcXwM15 = oooOOOO.SJowARcXwM(i10);
                                int SJowARcXwM16 = oooOOOO.SJowARcXwM(2);
                                oooOOOO.SJowARcXwM(2);
                                int SJowARcXwM17 = oooOOOO.SJowARcXwM(12);
                                oooOOOO.OooO0oO(4);
                                int SJowARcXwM18 = oooOOOO.SJowARcXwM(12);
                                int i13 = i12 - 6;
                                if (SJowARcXwM16 == 1 || SJowARcXwM16 == 2) {
                                    oooOOOO.SJowARcXwM(8);
                                    oooOOOO.SJowARcXwM(8);
                                    i12 -= 8;
                                } else {
                                    i12 = i13;
                                }
                                sparseArray2.put(SJowARcXwM15, new C2294cWbN6pumKk(SJowARcXwM17, SJowARcXwM18));
                                i10 = 16;
                            }
                            C2291R7N8DF4OVS r7n8df4ovs3 = new C2291R7N8DF4OVS(SJowARcXwM7, cWbN6pumKk, SJowARcXwM8, SJowARcXwM9, SJowARcXwM10, SJowARcXwM11, SJowARcXwM12, SJowARcXwM13, SJowARcXwM14, sparseArray2);
                            SparseArray sparseArray3 = sJowARcXwM.eyd3OXAZgV;
                            if (dxDJysLV5r4.Wja3o2vx62 == 0 && (r7n8df4ovs2 = (C2291R7N8DF4OVS) sparseArray3.get(SJowARcXwM7)) != null) {
                                int i14 = 0;
                                while (true) {
                                    SparseArray sparseArray4 = r7n8df4ovs2.OooO00o;
                                    if (i14 < sparseArray4.size()) {
                                        r7n8df4ovs3.OooO00o.put(sparseArray4.keyAt(i14), (C2294cWbN6pumKk) sparseArray4.valueAt(i14));
                                        i14++;
                                    }
                                }
                            }
                            sparseArray3.put(r7n8df4ovs3.HISPj7KHQ7, r7n8df4ovs3);
                            break;
                        }
                    case 18:
                        if (SJowARcXwM2 != sJowARcXwM.HISPj7KHQ7) {
                            if (SJowARcXwM2 == sJowARcXwM.Wja3o2vx62) {
                                C2289HISPj7KHQ7 OyIbF7L6XB = OyIbF7L6XB(oooOOOO, SJowARcXwM3);
                                sJowARcXwM.R7N8DF4OVS.put(OyIbF7L6XB.HISPj7KHQ7, OyIbF7L6XB);
                                break;
                            }
                        } else {
                            C2289HISPj7KHQ7 OyIbF7L6XB2 = OyIbF7L6XB(oooOOOO, SJowARcXwM3);
                            sJowARcXwM.DxDJysLV5r.put(OyIbF7L6XB2.HISPj7KHQ7, OyIbF7L6XB2);
                            break;
                        }
                        break;
                    case 19:
                        if (SJowARcXwM2 != sJowARcXwM.HISPj7KHQ7) {
                            if (SJowARcXwM2 == sJowARcXwM.Wja3o2vx62) {
                                C2295eyd3OXAZgV OooO00o = OooO00o(oooOOOO);
                                sJowARcXwM.cWbN6pumKk.put(OooO00o.HISPj7KHQ7, OooO00o);
                                break;
                            }
                        } else {
                            C2295eyd3OXAZgV OooO00o2 = OooO00o(oooOOOO);
                            sJowARcXwM.BsUTWEAMAI.put(OooO00o2.HISPj7KHQ7, OooO00o2);
                            break;
                        }
                        break;
                    case 20:
                        if (SJowARcXwM2 == sJowARcXwM.HISPj7KHQ7) {
                            oooOOOO.OooO0oO(4);
                            boolean cWbN6pumKk2 = oooOOOO.cWbN6pumKk();
                            oooOOOO.OooO0oO(3);
                            int SJowARcXwM19 = oooOOOO.SJowARcXwM(16);
                            int SJowARcXwM20 = oooOOOO.SJowARcXwM(16);
                            if (cWbN6pumKk2) {
                                int SJowARcXwM21 = oooOOOO.SJowARcXwM(16);
                                i7 = oooOOOO.SJowARcXwM(16);
                                i6 = oooOOOO.SJowARcXwM(16);
                                i5 = oooOOOO.SJowARcXwM(16);
                                i8 = SJowARcXwM21;
                            } else {
                                i7 = SJowARcXwM19;
                                i5 = SJowARcXwM20;
                                i8 = 0;
                                i6 = 0;
                            }
                            sJowARcXwM.SJowARcXwM = new C2293Wja3o2vx62(SJowARcXwM19, SJowARcXwM20, i8, i7, i6, i5);
                            break;
                        }
                        break;
                }
                oooOOOO.OooO0oo(DxDJysLV5r - oooOOOO.DxDJysLV5r());
            }
        }
        C2292SJowARcXwM sJowARcXwM2 = this.subtitleService;
        C2288DxDJysLV5r dxDJysLV5r5 = sJowARcXwM2.OyIbF7L6XB;
        if (dxDJysLV5r5 == null) {
            eyd3oxazgv = new C2274eyd3OXAZgV(ImmutableList.of(), C.TIME_UNSET, C.TIME_UNSET);
        } else {
            C2293Wja3o2vx62 wja3o2vx622 = sJowARcXwM2.SJowARcXwM;
            if (wja3o2vx622 == null) {
                wja3o2vx622 = this.defaultDisplayDefinition;
            }
            Bitmap bitmap2 = this.bitmap;
            if (!(bitmap2 != null && wja3o2vx622.HISPj7KHQ7 + 1 == bitmap2.getWidth() && wja3o2vx622.Wja3o2vx62 + 1 == this.bitmap.getHeight())) {
                Bitmap createBitmap = Bitmap.createBitmap(wja3o2vx622.HISPj7KHQ7 + 1, wja3o2vx622.Wja3o2vx62 + 1, Bitmap.Config.ARGB_8888);
                this.bitmap = createBitmap;
                this.canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            int i15 = 0;
            while (true) {
                SparseArray sparseArray5 = dxDJysLV5r5.eyd3OXAZgV;
                if (i15 < sparseArray5.size()) {
                    this.canvas.save();
                    C2287BsUTWEAMAI bsUTWEAMAI = (C2287BsUTWEAMAI) sparseArray5.valueAt(i15);
                    C2291R7N8DF4OVS r7n8df4ovs4 = (C2291R7N8DF4OVS) this.subtitleService.eyd3OXAZgV.get(sparseArray5.keyAt(i15));
                    int i16 = bsUTWEAMAI.HISPj7KHQ7 + wja3o2vx622.eyd3OXAZgV;
                    int i17 = bsUTWEAMAI.Wja3o2vx62 + wja3o2vx622.BsUTWEAMAI;
                    int min = Math.min(r7n8df4ovs4.eyd3OXAZgV + i16, wja3o2vx622.DxDJysLV5r);
                    int i18 = r7n8df4ovs4.DxDJysLV5r;
                    int i19 = i17 + i18;
                    this.canvas.clipRect(i16, i17, min, Math.min(i19, wja3o2vx622.R7N8DF4OVS));
                    SparseArray sparseArray6 = this.subtitleService.DxDJysLV5r;
                    int i20 = r7n8df4ovs4.R7N8DF4OVS;
                    C2289HISPj7KHQ7 hISPj7KHQ7 = (C2289HISPj7KHQ7) sparseArray6.get(i20);
                    if (hISPj7KHQ7 == null && (hISPj7KHQ7 = (C2289HISPj7KHQ7) this.subtitleService.R7N8DF4OVS.get(i20)) == null) {
                        hISPj7KHQ7 = this.defaultClutDefinition;
                    }
                    int i21 = 0;
                    while (true) {
                        SparseArray sparseArray7 = r7n8df4ovs4.OooO00o;
                        if (i21 < sparseArray7.size()) {
                            int keyAt = sparseArray7.keyAt(i21);
                            C2294cWbN6pumKk cwbn6pumkk = (C2294cWbN6pumKk) sparseArray7.valueAt(i21);
                            C2295eyd3OXAZgV eyd3oxazgv2 = (C2295eyd3OXAZgV) this.subtitleService.BsUTWEAMAI.get(keyAt);
                            if (eyd3oxazgv2 == null) {
                                eyd3oxazgv2 = (C2295eyd3OXAZgV) this.subtitleService.cWbN6pumKk.get(keyAt);
                            }
                            if (eyd3oxazgv2 != null) {
                                Paint paint = eyd3oxazgv2.Wja3o2vx62 ? null : this.defaultPaint;
                                int i22 = cwbn6pumkk.HISPj7KHQ7 + i16;
                                int i23 = cwbn6pumkk.Wja3o2vx62 + i17;
                                dxDJysLV5r = dxDJysLV5r5;
                                Canvas canvas2 = this.canvas;
                                i4 = i15;
                                int i24 = r7n8df4ovs4.BsUTWEAMAI;
                                arrayList = arrayList2;
                                wja3o2vx62 = wja3o2vx622;
                                int[] iArr = i24 == 3 ? hISPj7KHQ7.DxDJysLV5r : i24 == 2 ? hISPj7KHQ7.eyd3OXAZgV : hISPj7KHQ7.Wja3o2vx62;
                                int i25 = i24;
                                int i26 = i22;
                                Paint paint2 = paint;
                                Canvas canvas3 = canvas2;
                                SJowARcXwM(eyd3oxazgv2.eyd3OXAZgV, iArr, i25, i26, i23, paint2, canvas3);
                                z = true;
                                SJowARcXwM(eyd3oxazgv2.DxDJysLV5r, iArr, i25, i26, i23 + 1, paint2, canvas3);
                            } else {
                                wja3o2vx62 = wja3o2vx622;
                                dxDJysLV5r = dxDJysLV5r5;
                                i4 = i15;
                                arrayList = arrayList2;
                                z = true;
                            }
                            i21++;
                            boolean z2 = z;
                            dxDJysLV5r5 = dxDJysLV5r;
                            i15 = i4;
                            arrayList2 = arrayList;
                            wja3o2vx622 = wja3o2vx62;
                        } else {
                            C2293Wja3o2vx62 wja3o2vx623 = wja3o2vx622;
                            C2288DxDJysLV5r dxDJysLV5r6 = dxDJysLV5r5;
                            int i27 = i15;
                            ArrayList arrayList3 = arrayList2;
                            boolean z3 = r7n8df4ovs4.Wja3o2vx62;
                            int i28 = r7n8df4ovs4.eyd3OXAZgV;
                            if (z3) {
                                int i29 = r7n8df4ovs4.BsUTWEAMAI;
                                c2 = 3;
                                if (i29 == 3) {
                                    i3 = hISPj7KHQ7.DxDJysLV5r[r7n8df4ovs4.cWbN6pumKk];
                                    c = 2;
                                } else {
                                    c = 2;
                                    i3 = i29 == 2 ? hISPj7KHQ7.eyd3OXAZgV[r7n8df4ovs4.SJowARcXwM] : hISPj7KHQ7.Wja3o2vx62[r7n8df4ovs4.OyIbF7L6XB];
                                }
                                this.fillRegionPaint.setColor(i3);
                                this.canvas.drawRect((float) i16, (float) i17, (float) (i16 + i28), (float) i19, this.fillRegionPaint);
                            } else {
                                c2 = 3;
                                c = 2;
                            }
                            HISPj7KHQ7 hISPj7KHQ72 = new HISPj7KHQ7();
                            hISPj7KHQ72.R7N8DF4OVS(Bitmap.createBitmap(this.bitmap, i16, i17, i28, i18));
                            C2293Wja3o2vx62 wja3o2vx624 = wja3o2vx623;
                            float f = (float) wja3o2vx624.HISPj7KHQ7;
                            hISPj7KHQ72.OooO0O0(((float) i16) / f);
                            hISPj7KHQ72.OooO0OO(0);
                            float f2 = (float) wja3o2vx624.Wja3o2vx62;
                            hISPj7KHQ72.SJowARcXwM(((float) i17) / f2, 0);
                            hISPj7KHQ72.OyIbF7L6XB(0);
                            hISPj7KHQ72.OooO0o0(((float) i28) / f);
                            hISPj7KHQ72.cWbN6pumKk(((float) i18) / f2);
                            ArrayList arrayList4 = arrayList3;
                            arrayList4.add(hISPj7KHQ72.HISPj7KHQ7());
                            this.canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                            this.canvas.restore();
                            arrayList2 = arrayList4;
                            char c3 = c2;
                            char c4 = c;
                            i15 = i27 + 1;
                            wja3o2vx622 = wja3o2vx624;
                            dxDJysLV5r5 = dxDJysLV5r6;
                        }
                    }
                } else {
                    ArrayList arrayList5 = arrayList2;
                    eyd3oxazgv = new C2274eyd3OXAZgV(arrayList2, C.TIME_UNSET, C.TIME_UNSET);
                }
            }
        }
        r7n8df4ovs.accept(eyd3oxazgv);
    }

    public final int eyd3OXAZgV() {
        return 2;
    }

    public final void reset() {
        C2292SJowARcXwM sJowARcXwM = this.subtitleService;
        sJowARcXwM.eyd3OXAZgV.clear();
        sJowARcXwM.DxDJysLV5r.clear();
        sJowARcXwM.BsUTWEAMAI.clear();
        sJowARcXwM.R7N8DF4OVS.clear();
        sJowARcXwM.cWbN6pumKk.clear();
        sJowARcXwM.SJowARcXwM = null;
        sJowARcXwM.OyIbF7L6XB = null;
    }
}
