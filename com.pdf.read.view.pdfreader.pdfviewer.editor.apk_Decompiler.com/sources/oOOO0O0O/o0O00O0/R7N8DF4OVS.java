package oOOO0O0O.o0O00O0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import oOOO0O0O.o0oO0O0o.C4802DxDJysLV5r;

public final class R7N8DF4OVS implements Wja3o2vx62 {
    private static final int BYTES_PER_INTEGER = 4;
    private static final int COLOR_TRANSPARENT_BLACK = 0;
    private static final int INITIAL_FRAME_POINTER = -1;
    private static final int MASK_INT_LOWEST_BYTE = 255;
    private static final int MAX_STACK_SIZE = 4096;
    private static final int NULL_CODE = -1;
    private static final String TAG = "R7N8DF4OVS";
    private int[] act;
    @NonNull
    private Bitmap.Config bitmapConfig = Bitmap.Config.ARGB_8888;
    private final HISPj7KHQ7 bitmapProvider;
    private byte[] block;
    private int downsampledHeight;
    private int downsampledWidth;
    private int framePointer;
    private DxDJysLV5r header;
    @Nullable
    private Boolean isFirstFrameTransparent;
    private byte[] mainPixels;
    private int[] mainScratch;
    private BsUTWEAMAI parser;
    private final int[] pct = new int[256];
    private byte[] pixelStack;
    private short[] prefix;
    private Bitmap previousImage;
    private ByteBuffer rawData;
    private int sampleSize;
    private boolean savePrevious;
    private int status;
    private byte[] suffix;

    public R7N8DF4OVS(HISPj7KHQ7 hISPj7KHQ7, DxDJysLV5r dxDJysLV5r, ByteBuffer byteBuffer, int i) {
        this.bitmapProvider = hISPj7KHQ7;
        this.header = new DxDJysLV5r();
        synchronized (this) {
            if (i > 0) {
                try {
                    int highestOneBit = Integer.highestOneBit(i);
                    this.status = 0;
                    this.header = dxDJysLV5r;
                    this.framePointer = -1;
                    ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                    this.rawData = asReadOnlyBuffer;
                    asReadOnlyBuffer.position(0);
                    this.rawData.order(ByteOrder.LITTLE_ENDIAN);
                    this.savePrevious = false;
                    Iterator it2 = dxDJysLV5r.BsUTWEAMAI.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((eyd3OXAZgV) it2.next()).cWbN6pumKk == 3) {
                                this.savePrevious = true;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    this.sampleSize = highestOneBit;
                    int i2 = dxDJysLV5r.R7N8DF4OVS;
                    this.downsampledWidth = i2 / highestOneBit;
                    int i3 = dxDJysLV5r.cWbN6pumKk;
                    this.downsampledHeight = i3 / highestOneBit;
                    this.mainPixels = ((C4802DxDJysLV5r) this.bitmapProvider).Wja3o2vx62(i2 * i3);
                    this.mainScratch = ((C4802DxDJysLV5r) this.bitmapProvider).eyd3OXAZgV(this.downsampledWidth * this.downsampledHeight);
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
        }
    }

    public final ByteBuffer BsUTWEAMAI() {
        return this.rawData;
    }

    public final int DxDJysLV5r() {
        return this.framePointer;
    }

    public final void HISPj7KHQ7() {
        this.framePointer = (this.framePointer + 1) % this.header.eyd3OXAZgV;
    }

    public final void OooO00o() {
        this.framePointer = -1;
    }

    public final void OooO0O0(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.bitmapConfig = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v30, resolved type: byte} */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0043, code lost:
        if (r3.OooO00o == r1.SJowARcXwM) goto L_0x0045;
     */
    /* JADX WARNING: Incorrect type for immutable var: ssa=short, code=int, for r5v29, types: [short] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap OooO0OO(oOOO0O0O.o0O00O0.eyd3OXAZgV r34, oOOO0O0O.o0O00O0.eyd3OXAZgV r35) {
        /*
            r33 = this;
            r0 = r33
            r1 = r34
            r2 = r35
            int[] r10 = r0.mainScratch
            r11 = 0
            if (r2 != 0) goto L_0x001c
            android.graphics.Bitmap r3 = r0.previousImage
            if (r3 == 0) goto L_0x0016
            oOOO0O0O.o0O00O0.HISPj7KHQ7 r4 = r0.bitmapProvider
            oOOO0O0O.o0oO0O0o.DxDJysLV5r r4 = (oOOO0O0O.o0oO0O0o.C4802DxDJysLV5r) r4
            r4.DxDJysLV5r(r3)
        L_0x0016:
            r3 = 0
            r0.previousImage = r3
            java.util.Arrays.fill(r10, r11)
        L_0x001c:
            r12 = 3
            if (r2 == 0) goto L_0x002a
            int r3 = r2.cWbN6pumKk
            if (r3 != r12) goto L_0x002a
            android.graphics.Bitmap r3 = r0.previousImage
            if (r3 != 0) goto L_0x002a
            java.util.Arrays.fill(r10, r11)
        L_0x002a:
            r13 = 2
            if (r2 == 0) goto L_0x007c
            int r3 = r2.cWbN6pumKk
            if (r3 <= 0) goto L_0x007c
            if (r3 != r13) goto L_0x006a
            boolean r3 = r1.R7N8DF4OVS
            if (r3 != 0) goto L_0x0045
            oOOO0O0O.o0O00O0.DxDJysLV5r r3 = r0.header
            int r4 = r3.OooO0O0
            int[] r5 = r1.OooO0O0
            if (r5 == 0) goto L_0x0046
            int r3 = r3.OooO00o
            int r5 = r1.SJowARcXwM
            if (r3 != r5) goto L_0x0046
        L_0x0045:
            r4 = r11
        L_0x0046:
            int r3 = r2.DxDJysLV5r
            int r5 = r0.sampleSize
            int r3 = r3 / r5
            int r6 = r2.Wja3o2vx62
            int r6 = r6 / r5
            int r7 = r2.eyd3OXAZgV
            int r7 = r7 / r5
            int r2 = r2.HISPj7KHQ7
            int r2 = r2 / r5
            int r5 = r0.downsampledWidth
            int r6 = r6 * r5
            int r6 = r6 + r2
            int r3 = r3 * r5
            int r3 = r3 + r6
        L_0x005a:
            if (r6 >= r3) goto L_0x007c
            int r2 = r6 + r7
            r5 = r6
        L_0x005f:
            if (r5 >= r2) goto L_0x0066
            r10[r5] = r4
            int r5 = r5 + 1
            goto L_0x005f
        L_0x0066:
            int r2 = r0.downsampledWidth
            int r6 = r6 + r2
            goto L_0x005a
        L_0x006a:
            if (r3 != r12) goto L_0x007c
            android.graphics.Bitmap r2 = r0.previousImage
            if (r2 == 0) goto L_0x007c
            int r8 = r0.downsampledWidth
            int r9 = r0.downsampledHeight
            r4 = 0
            r6 = 0
            r7 = 0
            r3 = r10
            r5 = r8
            r2.getPixels(r3, r4, r5, r6, r7, r8, r9)
        L_0x007c:
            java.nio.ByteBuffer r2 = r0.rawData
            int r3 = r1.OooO00o
            r2.position(r3)
            int r2 = r1.eyd3OXAZgV
            int r3 = r1.DxDJysLV5r
            int r2 = r2 * r3
            byte[] r3 = r0.mainPixels
            if (r3 == 0) goto L_0x008f
            int r3 = r3.length
            if (r3 >= r2) goto L_0x0099
        L_0x008f:
            oOOO0O0O.o0O00O0.HISPj7KHQ7 r3 = r0.bitmapProvider
            oOOO0O0O.o0oO0O0o.DxDJysLV5r r3 = (oOOO0O0O.o0oO0O0o.C4802DxDJysLV5r) r3
            byte[] r3 = r3.Wja3o2vx62(r2)
            r0.mainPixels = r3
        L_0x0099:
            byte[] r3 = r0.mainPixels
            short[] r4 = r0.prefix
            r5 = 4096(0x1000, float:5.74E-42)
            if (r4 != 0) goto L_0x00a5
            short[] r4 = new short[r5]
            r0.prefix = r4
        L_0x00a5:
            short[] r4 = r0.prefix
            byte[] r6 = r0.suffix
            if (r6 != 0) goto L_0x00af
            byte[] r6 = new byte[r5]
            r0.suffix = r6
        L_0x00af:
            byte[] r6 = r0.suffix
            byte[] r7 = r0.pixelStack
            if (r7 != 0) goto L_0x00bb
            r7 = 4097(0x1001, float:5.741E-42)
            byte[] r7 = new byte[r7]
            r0.pixelStack = r7
        L_0x00bb:
            byte[] r7 = r0.pixelStack
            java.nio.ByteBuffer r8 = r0.rawData
            byte r8 = r8.get()
            r8 = r8 & 255(0xff, float:3.57E-43)
            r9 = 1
            int r14 = r9 << r8
            int r15 = r14 + 1
            int r16 = r14 + 2
            int r8 = r8 + r9
            int r17 = r9 << r8
            int r17 = r17 + -1
            r13 = r11
        L_0x00d2:
            if (r13 >= r14) goto L_0x00de
            r4[r13] = r11
            byte r5 = (byte) r13
            r6[r13] = r5
            int r13 = r13 + 1
            r5 = 4096(0x1000, float:5.74E-42)
            goto L_0x00d2
        L_0x00de:
            byte[] r5 = r0.block
            r27 = r8
            r13 = r11
            r20 = r13
            r21 = r20
            r22 = r21
            r23 = r22
            r24 = r23
            r28 = r24
            r29 = r28
            r25 = r16
            r26 = r17
            r19 = -1
        L_0x00f7:
            r30 = 8
            if (r13 >= r2) goto L_0x01ef
            if (r20 != 0) goto L_0x0131
            java.nio.ByteBuffer r9 = r0.rawData
            byte r9 = r9.get()
            r9 = r9 & 255(0xff, float:3.57E-43)
            if (r9 > 0) goto L_0x010c
            r31 = r8
            r32 = r13
            goto L_0x0120
        L_0x010c:
            java.nio.ByteBuffer r12 = r0.rawData
            byte[] r11 = r0.block
            r31 = r8
            int r8 = r12.remaining()
            int r8 = java.lang.Math.min(r9, r8)
            r32 = r13
            r13 = 0
            r12.get(r11, r13, r8)
        L_0x0120:
            if (r9 > 0) goto L_0x012c
            r8 = 3
            r0.status = r8
            r22 = r10
            r11 = r24
            r13 = 0
            goto L_0x01f4
        L_0x012c:
            r20 = r9
            r21 = 0
            goto L_0x0135
        L_0x0131:
            r31 = r8
            r32 = r13
        L_0x0135:
            byte r8 = r5[r21]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << r22
            int r23 = r23 + r8
            int r22 = r22 + 8
            r8 = 1
            int r21 = r21 + 1
            r8 = -1
            int r20 = r20 + -1
            r9 = r19
            r11 = r22
            r12 = r25
            r8 = r27
            r13 = r32
            r19 = r5
            r5 = r28
        L_0x0153:
            if (r11 < r8) goto L_0x01dc
            r22 = r10
            r10 = r23 & r26
            int r23 = r23 >> r8
            int r11 = r11 - r8
            if (r10 != r14) goto L_0x0168
            r12 = r16
            r26 = r17
            r10 = r22
            r8 = r31
            r9 = -1
            goto L_0x0153
        L_0x0168:
            if (r10 != r15) goto L_0x017f
            r28 = r5
            r27 = r8
            r25 = r12
            r5 = r19
            r10 = r22
            r8 = r31
            r12 = 3
            r19 = r9
            r22 = r11
            r9 = 1
            r11 = 0
            goto L_0x00f7
        L_0x017f:
            r25 = r11
            r11 = -1
            if (r9 != r11) goto L_0x0193
            byte r5 = r6[r10]
            r3[r24] = r5
            int r24 = r24 + 1
            int r13 = r13 + 1
            r5 = r10
            r9 = r5
            r10 = r22
            r11 = r25
            goto L_0x0153
        L_0x0193:
            if (r10 < r12) goto L_0x019c
            byte r5 = (byte) r5
            r7[r29] = r5
            int r29 = r29 + 1
            r5 = r9
            goto L_0x019d
        L_0x019c:
            r5 = r10
        L_0x019d:
            if (r5 < r14) goto L_0x01a8
            byte r11 = r6[r5]
            r7[r29] = r11
            int r29 = r29 + 1
            short r5 = r4[r5]
            goto L_0x019d
        L_0x01a8:
            byte r5 = r6[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r11 = (byte) r5
            r3[r24] = r11
        L_0x01af:
            int r24 = r24 + 1
            int r13 = r13 + 1
            if (r29 <= 0) goto L_0x01bc
            int r29 = r29 + -1
            byte r27 = r7[r29]
            r3[r24] = r27
            goto L_0x01af
        L_0x01bc:
            r27 = r5
            r5 = 4096(0x1000, float:5.74E-42)
            if (r12 >= r5) goto L_0x01d3
            short r9 = (short) r9
            r4[r12] = r9
            r6[r12] = r11
            int r12 = r12 + 1
            r9 = r12 & r26
            if (r9 != 0) goto L_0x01d3
            if (r12 >= r5) goto L_0x01d3
            int r8 = r8 + 1
            int r26 = r26 + r12
        L_0x01d3:
            r9 = r10
            r10 = r22
            r11 = r25
            r5 = r27
            goto L_0x0153
        L_0x01dc:
            r28 = r5
            r27 = r8
            r22 = r11
            r25 = r12
            r5 = r19
            r8 = r31
            r11 = 0
            r12 = 3
            r19 = r9
            r9 = 1
            goto L_0x00f7
        L_0x01ef:
            r22 = r10
            r13 = r11
            r11 = r24
        L_0x01f4:
            java.util.Arrays.fill(r3, r11, r2, r13)
            boolean r2 = r1.BsUTWEAMAI
            if (r2 != 0) goto L_0x026e
            int r2 = r0.sampleSize
            r3 = 1
            if (r2 == r3) goto L_0x0202
            goto L_0x026e
        L_0x0202:
            int[] r2 = r0.mainScratch
            int r3 = r1.DxDJysLV5r
            int r4 = r1.Wja3o2vx62
            int r5 = r1.eyd3OXAZgV
            int r6 = r1.HISPj7KHQ7
            int r7 = r0.framePointer
            if (r7 != 0) goto L_0x0212
            r7 = 1
            goto L_0x0213
        L_0x0212:
            r7 = r13
        L_0x0213:
            int r8 = r0.downsampledWidth
            byte[] r9 = r0.mainPixels
            int[] r10 = r0.act
            r12 = r13
            r11 = -1
        L_0x021b:
            if (r12 >= r3) goto L_0x0250
            int r14 = r12 + r4
            int r14 = r14 * r8
            int r15 = r14 + r6
            int r13 = r15 + r5
            int r14 = r14 + r8
            if (r14 >= r13) goto L_0x0228
            r13 = r14
        L_0x0228:
            int r14 = r1.eyd3OXAZgV
            int r14 = r14 * r12
        L_0x022b:
            if (r15 >= r13) goto L_0x0248
            r16 = r3
            byte r3 = r9[r14]
            r17 = r4
            r4 = r3 & 255(0xff, float:3.57E-43)
            if (r4 == r11) goto L_0x023f
            r4 = r10[r4]
            if (r4 == 0) goto L_0x023e
            r2[r15] = r4
            goto L_0x023f
        L_0x023e:
            r11 = r3
        L_0x023f:
            int r14 = r14 + 1
            int r15 = r15 + 1
            r3 = r16
            r4 = r17
            goto L_0x022b
        L_0x0248:
            r16 = r3
            r17 = r4
            int r12 = r12 + 1
            r13 = 0
            goto L_0x021b
        L_0x0250:
            java.lang.Boolean r2 = r0.isFirstFrameTransparent
            if (r2 == 0) goto L_0x025a
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L_0x0263
        L_0x025a:
            java.lang.Boolean r2 = r0.isFirstFrameTransparent
            if (r2 != 0) goto L_0x0265
            if (r7 == 0) goto L_0x0265
            r2 = -1
            if (r11 == r2) goto L_0x0265
        L_0x0263:
            r11 = 1
            goto L_0x0266
        L_0x0265:
            r11 = 0
        L_0x0266:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r11)
            r0.isFirstFrameTransparent = r2
            goto L_0x03fb
        L_0x026e:
            int[] r2 = r0.mainScratch
            int r3 = r1.DxDJysLV5r
            int r4 = r0.sampleSize
            int r3 = r3 / r4
            int r5 = r1.Wja3o2vx62
            int r5 = r5 / r4
            int r6 = r1.eyd3OXAZgV
            int r6 = r6 / r4
            int r7 = r1.HISPj7KHQ7
            int r7 = r7 / r4
            int r8 = r0.framePointer
            if (r8 != 0) goto L_0x0284
            r13 = 1
            goto L_0x0285
        L_0x0284:
            r13 = 0
        L_0x0285:
            int r8 = r0.downsampledWidth
            int r9 = r0.downsampledHeight
            byte[] r10 = r0.mainPixels
            int[] r11 = r0.act
            java.lang.Boolean r12 = r0.isFirstFrameTransparent
            r17 = r30
            r14 = 0
            r15 = 0
            r16 = 1
        L_0x0295:
            if (r14 >= r3) goto L_0x03e7
            r35 = r12
            boolean r12 = r1.BsUTWEAMAI
            if (r12 == 0) goto L_0x02c4
            if (r15 < r3) goto L_0x02bf
            int r12 = r16 + 1
            r18 = r3
            r3 = 2
            if (r12 == r3) goto L_0x02bc
            r3 = 3
            if (r12 == r3) goto L_0x02b5
            r3 = 4
            if (r12 == r3) goto L_0x02af
        L_0x02ac:
            r16 = r12
            goto L_0x02c1
        L_0x02af:
            r16 = r12
            r15 = 1
            r17 = 2
            goto L_0x02c1
        L_0x02b5:
            r3 = 4
            r17 = r3
            r16 = r12
            r15 = 2
            goto L_0x02c1
        L_0x02bc:
            r3 = 4
            r15 = r3
            goto L_0x02ac
        L_0x02bf:
            r18 = r3
        L_0x02c1:
            int r3 = r15 + r17
            goto L_0x02c8
        L_0x02c4:
            r18 = r3
            r3 = r15
            r15 = r14
        L_0x02c8:
            int r15 = r15 + r5
            r12 = 1
            if (r4 != r12) goto L_0x02ce
            r12 = 1
            goto L_0x02cf
        L_0x02ce:
            r12 = 0
        L_0x02cf:
            if (r15 >= r9) goto L_0x03c7
            int r15 = r15 * r8
            int r19 = r15 + r7
            r20 = r3
            int r3 = r19 + r6
            int r15 = r15 + r8
            if (r15 >= r3) goto L_0x02dc
            r3 = r15
        L_0x02dc:
            int r15 = r14 * r4
            r21 = r5
            int r5 = r1.eyd3OXAZgV
            int r15 = r15 * r5
            if (r12 == 0) goto L_0x030f
            r12 = r35
            r5 = r19
        L_0x02e9:
            if (r5 >= r3) goto L_0x0305
            r23 = r6
            byte r6 = r10[r15]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r11[r6]
            if (r6 == 0) goto L_0x02f8
            r2[r5] = r6
            goto L_0x02ff
        L_0x02f8:
            if (r13 == 0) goto L_0x02ff
            if (r12 != 0) goto L_0x02ff
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r12 = r6
        L_0x02ff:
            int r15 = r15 + r4
            int r5 = r5 + 1
            r6 = r23
            goto L_0x02e9
        L_0x0305:
            r23 = r6
        L_0x0307:
            r29 = r7
            r31 = r8
            r32 = r9
            goto L_0x03d5
        L_0x030f:
            r23 = r6
            int r5 = r3 - r19
            int r5 = r5 * r4
            int r5 = r5 + r15
            r12 = r35
            r6 = r19
        L_0x0319:
            if (r6 >= r3) goto L_0x0307
            r19 = r3
            int r3 = r1.eyd3OXAZgV
            r29 = r7
            r31 = r8
            r7 = r15
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
        L_0x032e:
            int r8 = r0.sampleSize
            int r8 = r8 + r15
            if (r7 >= r8) goto L_0x0363
            byte[] r8 = r0.mainPixels
            r32 = r9
            int r9 = r8.length
            if (r7 >= r9) goto L_0x0365
            if (r7 >= r5) goto L_0x0365
            byte r8 = r8[r7]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int[] r9 = r0.act
            r8 = r9[r8]
            if (r8 == 0) goto L_0x035e
            int r9 = r8 >> 24
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r24 = r24 + r9
            int r9 = r8 >> 16
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r25 = r25 + r9
            int r9 = r8 >> 8
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r26 = r26 + r9
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r27 = r27 + r8
            int r28 = r28 + 1
        L_0x035e:
            int r7 = r7 + 1
            r9 = r32
            goto L_0x032e
        L_0x0363:
            r32 = r9
        L_0x0365:
            int r3 = r3 + r15
            r7 = r3
        L_0x0367:
            int r8 = r0.sampleSize
            int r8 = r8 + r3
            if (r7 >= r8) goto L_0x0398
            byte[] r8 = r0.mainPixels
            int r9 = r8.length
            if (r7 >= r9) goto L_0x0398
            if (r7 >= r5) goto L_0x0398
            byte r8 = r8[r7]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int[] r9 = r0.act
            r8 = r9[r8]
            if (r8 == 0) goto L_0x0395
            int r9 = r8 >> 24
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r24 = r24 + r9
            int r9 = r8 >> 16
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r25 = r25 + r9
            int r9 = r8 >> 8
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r26 = r26 + r9
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r27 = r27 + r8
            int r28 = r28 + 1
        L_0x0395:
            int r7 = r7 + 1
            goto L_0x0367
        L_0x0398:
            if (r28 != 0) goto L_0x039c
            r3 = 0
            goto L_0x03ae
        L_0x039c:
            int r24 = r24 / r28
            int r3 = r24 << 24
            int r25 = r25 / r28
            int r7 = r25 << 16
            r3 = r3 | r7
            int r26 = r26 / r28
            int r7 = r26 << 8
            r3 = r3 | r7
            int r27 = r27 / r28
            r3 = r3 | r27
        L_0x03ae:
            if (r3 == 0) goto L_0x03b3
            r2[r6] = r3
            goto L_0x03ba
        L_0x03b3:
            if (r13 == 0) goto L_0x03ba
            if (r12 != 0) goto L_0x03ba
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r12 = r3
        L_0x03ba:
            int r15 = r15 + r4
            int r6 = r6 + 1
            r3 = r19
            r7 = r29
            r8 = r31
            r9 = r32
            goto L_0x0319
        L_0x03c7:
            r20 = r3
            r21 = r5
            r23 = r6
            r29 = r7
            r31 = r8
            r32 = r9
            r12 = r35
        L_0x03d5:
            int r14 = r14 + 1
            r3 = r18
            r15 = r20
            r5 = r21
            r6 = r23
            r7 = r29
            r8 = r31
            r9 = r32
            goto L_0x0295
        L_0x03e7:
            r35 = r12
            java.lang.Boolean r2 = r0.isFirstFrameTransparent
            if (r2 != 0) goto L_0x03fb
            if (r35 != 0) goto L_0x03f1
            r11 = 0
            goto L_0x03f5
        L_0x03f1:
            boolean r11 = r35.booleanValue()
        L_0x03f5:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r11)
            r0.isFirstFrameTransparent = r2
        L_0x03fb:
            boolean r2 = r0.savePrevious
            if (r2 == 0) goto L_0x041f
            int r1 = r1.cWbN6pumKk
            if (r1 == 0) goto L_0x0406
            r2 = 1
            if (r1 != r2) goto L_0x041f
        L_0x0406:
            android.graphics.Bitmap r1 = r0.previousImage
            if (r1 != 0) goto L_0x0410
            android.graphics.Bitmap r1 = r33.cWbN6pumKk()
            r0.previousImage = r1
        L_0x0410:
            android.graphics.Bitmap r1 = r0.previousImage
            int r7 = r0.downsampledWidth
            int r8 = r0.downsampledHeight
            r3 = 0
            r5 = 0
            r6 = 0
            r2 = r22
            r4 = r7
            r1.setPixels(r2, r3, r4, r5, r6, r7, r8)
        L_0x041f:
            android.graphics.Bitmap r9 = r33.cWbN6pumKk()
            int r7 = r0.downsampledWidth
            int r8 = r0.downsampledHeight
            r3 = 0
            r5 = 0
            r6 = 0
            r1 = r9
            r2 = r22
            r4 = r7
            r1.setPixels(r2, r3, r4, r5, r6, r7, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00O0.R7N8DF4OVS.OooO0OO(oOOO0O0O.o0O00O0.eyd3OXAZgV, oOOO0O0O.o0O00O0.eyd3OXAZgV):android.graphics.Bitmap");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00e0, code lost:
        return null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0043 A[Catch:{ all -> 0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00ce A[Catch:{ all -> 0x0014 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized android.graphics.Bitmap OyIbF7L6XB() {
        /*
            r9 = this;
            java.lang.String r0 = "Unable to decode frame, status="
            java.lang.String r1 = "No valid color table found for frame #"
            java.lang.String r2 = "Unable to decode frame, frameCount="
            monitor-enter(r9)
            oOOO0O0O.o0O00O0.DxDJysLV5r r3 = r9.header     // Catch:{ all -> 0x0014 }
            int r3 = r3.eyd3OXAZgV     // Catch:{ all -> 0x0014 }
            r4 = 3
            r5 = 1
            if (r3 <= 0) goto L_0x0017
            int r3 = r9.framePointer     // Catch:{ all -> 0x0014 }
            if (r3 >= 0) goto L_0x003e
            goto L_0x0017
        L_0x0014:
            r0 = move-exception
            goto L_0x00e1
        L_0x0017:
            java.lang.String r3 = TAG     // Catch:{ all -> 0x0014 }
            boolean r6 = android.util.Log.isLoggable(r3, r4)     // Catch:{ all -> 0x0014 }
            if (r6 == 0) goto L_0x003c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0014 }
            r6.<init>(r2)     // Catch:{ all -> 0x0014 }
            oOOO0O0O.o0O00O0.DxDJysLV5r r2 = r9.header     // Catch:{ all -> 0x0014 }
            int r2 = r2.eyd3OXAZgV     // Catch:{ all -> 0x0014 }
            r6.append(r2)     // Catch:{ all -> 0x0014 }
            java.lang.String r2 = ", framePointer="
            r6.append(r2)     // Catch:{ all -> 0x0014 }
            int r2 = r9.framePointer     // Catch:{ all -> 0x0014 }
            r6.append(r2)     // Catch:{ all -> 0x0014 }
            java.lang.String r2 = r6.toString()     // Catch:{ all -> 0x0014 }
            android.util.Log.d(r3, r2)     // Catch:{ all -> 0x0014 }
        L_0x003c:
            r9.status = r5     // Catch:{ all -> 0x0014 }
        L_0x003e:
            int r2 = r9.status     // Catch:{ all -> 0x0014 }
            r3 = 0
            if (r2 == r5) goto L_0x00c6
            r6 = 2
            if (r2 != r6) goto L_0x0048
            goto L_0x00c6
        L_0x0048:
            r0 = 0
            r9.status = r0     // Catch:{ all -> 0x0014 }
            byte[] r2 = r9.block     // Catch:{ all -> 0x0014 }
            if (r2 != 0) goto L_0x005b
            oOOO0O0O.o0O00O0.HISPj7KHQ7 r2 = r9.bitmapProvider     // Catch:{ all -> 0x0014 }
            oOOO0O0O.o0oO0O0o.DxDJysLV5r r2 = (oOOO0O0O.o0oO0O0o.C4802DxDJysLV5r) r2     // Catch:{ all -> 0x0014 }
            r7 = 255(0xff, float:3.57E-43)
            byte[] r2 = r2.Wja3o2vx62(r7)     // Catch:{ all -> 0x0014 }
            r9.block = r2     // Catch:{ all -> 0x0014 }
        L_0x005b:
            oOOO0O0O.o0O00O0.DxDJysLV5r r2 = r9.header     // Catch:{ all -> 0x0014 }
            java.util.ArrayList r2 = r2.BsUTWEAMAI     // Catch:{ all -> 0x0014 }
            int r7 = r9.framePointer     // Catch:{ all -> 0x0014 }
            java.lang.Object r2 = r2.get(r7)     // Catch:{ all -> 0x0014 }
            oOOO0O0O.o0O00O0.eyd3OXAZgV r2 = (oOOO0O0O.o0O00O0.eyd3OXAZgV) r2     // Catch:{ all -> 0x0014 }
            int r7 = r9.framePointer     // Catch:{ all -> 0x0014 }
            int r7 = r7 - r5
            if (r7 < 0) goto L_0x0077
            oOOO0O0O.o0O00O0.DxDJysLV5r r8 = r9.header     // Catch:{ all -> 0x0014 }
            java.util.ArrayList r8 = r8.BsUTWEAMAI     // Catch:{ all -> 0x0014 }
            java.lang.Object r7 = r8.get(r7)     // Catch:{ all -> 0x0014 }
            oOOO0O0O.o0O00O0.eyd3OXAZgV r7 = (oOOO0O0O.o0O00O0.eyd3OXAZgV) r7     // Catch:{ all -> 0x0014 }
            goto L_0x0078
        L_0x0077:
            r7 = r3
        L_0x0078:
            int[] r8 = r2.OooO0O0     // Catch:{ all -> 0x0014 }
            if (r8 == 0) goto L_0x007d
            goto L_0x0081
        L_0x007d:
            oOOO0O0O.o0O00O0.DxDJysLV5r r8 = r9.header     // Catch:{ all -> 0x0014 }
            int[] r8 = r8.HISPj7KHQ7     // Catch:{ all -> 0x0014 }
        L_0x0081:
            r9.act = r8     // Catch:{ all -> 0x0014 }
            if (r8 != 0) goto L_0x00a2
            java.lang.String r0 = TAG     // Catch:{ all -> 0x0014 }
            boolean r2 = android.util.Log.isLoggable(r0, r4)     // Catch:{ all -> 0x0014 }
            if (r2 == 0) goto L_0x009e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0014 }
            r2.<init>(r1)     // Catch:{ all -> 0x0014 }
            int r1 = r9.framePointer     // Catch:{ all -> 0x0014 }
            r2.append(r1)     // Catch:{ all -> 0x0014 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x0014 }
            android.util.Log.d(r0, r1)     // Catch:{ all -> 0x0014 }
        L_0x009e:
            r9.status = r5     // Catch:{ all -> 0x0014 }
            monitor-exit(r9)
            return r3
        L_0x00a2:
            boolean r1 = r2.R7N8DF4OVS     // Catch:{ all -> 0x0014 }
            if (r1 == 0) goto L_0x00c0
            int[] r1 = r9.pct     // Catch:{ all -> 0x0014 }
            int r3 = r8.length     // Catch:{ all -> 0x0014 }
            java.lang.System.arraycopy(r8, r0, r1, r0, r3)     // Catch:{ all -> 0x0014 }
            int[] r1 = r9.pct     // Catch:{ all -> 0x0014 }
            r9.act = r1     // Catch:{ all -> 0x0014 }
            int r3 = r2.SJowARcXwM     // Catch:{ all -> 0x0014 }
            r1[r3] = r0     // Catch:{ all -> 0x0014 }
            int r0 = r2.cWbN6pumKk     // Catch:{ all -> 0x0014 }
            if (r0 != r6) goto L_0x00c0
            int r0 = r9.framePointer     // Catch:{ all -> 0x0014 }
            if (r0 != 0) goto L_0x00c0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0014 }
            r9.isFirstFrameTransparent = r0     // Catch:{ all -> 0x0014 }
        L_0x00c0:
            android.graphics.Bitmap r0 = r9.OooO0OO(r2, r7)     // Catch:{ all -> 0x0014 }
            monitor-exit(r9)
            return r0
        L_0x00c6:
            java.lang.String r1 = TAG     // Catch:{ all -> 0x0014 }
            boolean r2 = android.util.Log.isLoggable(r1, r4)     // Catch:{ all -> 0x0014 }
            if (r2 == 0) goto L_0x00df
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0014 }
            r2.<init>(r0)     // Catch:{ all -> 0x0014 }
            int r0 = r9.status     // Catch:{ all -> 0x0014 }
            r2.append(r0)     // Catch:{ all -> 0x0014 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0014 }
            android.util.Log.d(r1, r0)     // Catch:{ all -> 0x0014 }
        L_0x00df:
            monitor-exit(r9)
            return r3
        L_0x00e1:
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00O0.R7N8DF4OVS.OyIbF7L6XB():android.graphics.Bitmap");
    }

    public final int R7N8DF4OVS() {
        return this.header.eyd3OXAZgV;
    }

    public final int SJowARcXwM() {
        int i;
        DxDJysLV5r dxDJysLV5r = this.header;
        int i2 = dxDJysLV5r.eyd3OXAZgV;
        if (i2 <= 0 || (i = this.framePointer) < 0) {
            return 0;
        }
        if (i < 0 || i >= i2) {
            return -1;
        }
        return ((eyd3OXAZgV) dxDJysLV5r.BsUTWEAMAI.get(i)).OyIbF7L6XB;
    }

    public final void Wja3o2vx62() {
        this.header = null;
        byte[] bArr = this.mainPixels;
        if (bArr != null) {
            ((C4802DxDJysLV5r) this.bitmapProvider).BsUTWEAMAI(bArr);
        }
        int[] iArr = this.mainScratch;
        if (iArr != null) {
            ((C4802DxDJysLV5r) this.bitmapProvider).R7N8DF4OVS(iArr);
        }
        Bitmap bitmap = this.previousImage;
        if (bitmap != null) {
            ((C4802DxDJysLV5r) this.bitmapProvider).DxDJysLV5r(bitmap);
        }
        this.previousImage = null;
        this.rawData = null;
        this.isFirstFrameTransparent = null;
        byte[] bArr2 = this.block;
        if (bArr2 != null) {
            ((C4802DxDJysLV5r) this.bitmapProvider).BsUTWEAMAI(bArr2);
        }
    }

    public final Bitmap cWbN6pumKk() {
        Boolean bool = this.isFirstFrameTransparent;
        Bitmap HISPj7KHQ7 = ((C4802DxDJysLV5r) this.bitmapProvider).HISPj7KHQ7(this.downsampledWidth, this.downsampledHeight, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.bitmapConfig);
        HISPj7KHQ7.setHasAlpha(true);
        return HISPj7KHQ7;
    }

    public final int eyd3OXAZgV() {
        return (this.mainScratch.length * 4) + this.rawData.limit() + this.mainPixels.length;
    }
}
