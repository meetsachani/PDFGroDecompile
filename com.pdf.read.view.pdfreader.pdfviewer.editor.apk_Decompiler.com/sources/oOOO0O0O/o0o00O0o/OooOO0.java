package oOOO0O0O.o0O00o0o;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.PreferredColorSpace;
import com.ironsource.d9;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0O00OOO.OooO0O0;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0O0OO0O.OooO0OO;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0OoO00O.C4733cWbN6pumKk;
import oOOO0O0O.o0OoO00O.C4734eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class OooOO0 {
    public static final C4733cWbN6pumKk DxDJysLV5r;
    private static final C3721OooO EMPTY_CALLBACKS = new C3711cWbN6pumKk(11);
    public static final C4733cWbN6pumKk HISPj7KHQ7 = C4733cWbN6pumKk.Wja3o2vx62(DecodeFormat.DEFAULT, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");
    private static final String ICO_MIME_TYPE = "image/x-ico";
    private static final Set<String> NO_DOWNSAMPLE_PRE_N_MIME_TYPES = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{WBMP_MIME_TYPE, ICO_MIME_TYPE})));
    private static final Queue<BitmapFactory.Options> OPTIONS_QUEUE = new ArrayDeque(0);
    private static final Set<ImageHeaderParser$ImageType> TYPES_THAT_USE_POOL_PRE_KITKAT = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
    private static final String WBMP_MIME_TYPE = "image/vnd.wap.wbmp";
    public static final C4733cWbN6pumKk Wja3o2vx62 = C4733cWbN6pumKk.eyd3OXAZgV("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
    public static final C4733cWbN6pumKk eyd3OXAZgV;
    private final DxDJysLV5r bitmapPool;
    private final Wja3o2vx62 byteArrayPool;
    private final DisplayMetrics displayMetrics;
    private final C3731OooOOOo hardwareConfigState = C3731OooOOOo.HISPj7KHQ7();
    private final List<C4734eyd3OXAZgV> parsers;

    static {
        C3728OooO0oO oooO0oO = C3729OooO0oo.HISPj7KHQ7;
        Boolean bool = Boolean.FALSE;
        eyd3OXAZgV = C4733cWbN6pumKk.Wja3o2vx62(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        DxDJysLV5r = C4733cWbN6pumKk.Wja3o2vx62(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        int i = OooO0o.HISPj7KHQ7;
    }

    public OooOO0(List list, DisplayMetrics displayMetrics2, DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62) {
        this.parsers = list;
        C8368OooOo0o.OooOOo0(displayMetrics2, "Argument must not be null");
        this.displayMetrics = displayMetrics2;
        C8368OooOo0o.OooOOo0(dxDJysLV5r, "Argument must not be null");
        this.bitmapPool = dxDJysLV5r;
        C8368OooOo0o.OooOOo0(wja3o2vx62, "Argument must not be null");
        this.byteArrayPool = wja3o2vx62;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:20|21) */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        throw r5;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x006e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap R7N8DF4OVS(oOOO0O0O.o0O00o0o.OooOo00 r9, android.graphics.BitmapFactory.Options r10, oOOO0O0O.o0O00o0o.C3721OooO r11, oOOO0O0O.o0O00OOO.DxDJysLV5r r12) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r10.inJustDecodeBounds
            if (r1 != 0) goto L_0x000c
            r11.OooO0oo()
            r9.Wja3o2vx62()
        L_0x000c:
            int r1 = r10.outWidth
            int r2 = r10.outHeight
            java.lang.String r3 = r10.outMimeType
            java.util.concurrent.locks.Lock r4 = oOOO0O0O.o0O00o0o.C3742OooOoo0.eyd3OXAZgV()
            r4.lock()
            android.graphics.Bitmap r9 = r9.HISPj7KHQ7(r10)     // Catch:{ IllegalArgumentException -> 0x0027 }
            java.util.concurrent.locks.Lock r10 = oOOO0O0O.o0O00o0o.C3742OooOoo0.eyd3OXAZgV()
            r10.unlock()
            return r9
        L_0x0025:
            r9 = move-exception
            goto L_0x0070
        L_0x0027:
            r4 = move-exception
            java.io.IOException r5 = new java.io.IOException     // Catch:{ all -> 0x0025 }
            java.lang.String r6 = "Exception decoding bitmap, outWidth: "
            java.lang.String r7 = ", outHeight: "
            java.lang.String r8 = ", outMimeType: "
            java.lang.StringBuilder r1 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.BsUTWEAMAI(r1, r2, r6, r7, r8)     // Catch:{ all -> 0x0025 }
            r1.append(r3)     // Catch:{ all -> 0x0025 }
            java.lang.String r2 = ", inBitmap: "
            r1.append(r2)     // Catch:{ all -> 0x0025 }
            android.graphics.Bitmap r2 = r10.inBitmap     // Catch:{ all -> 0x0025 }
            java.lang.String r2 = cWbN6pumKk(r2)     // Catch:{ all -> 0x0025 }
            r1.append(r2)     // Catch:{ all -> 0x0025 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0025 }
            r5.<init>(r1, r4)     // Catch:{ all -> 0x0025 }
            r1 = 3
            boolean r1 = android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x0025 }
            if (r1 == 0) goto L_0x0058
            java.lang.String r1 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r1, r5)     // Catch:{ all -> 0x0025 }
        L_0x0058:
            android.graphics.Bitmap r0 = r10.inBitmap     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x006f
            r12.DxDJysLV5r(r0)     // Catch:{ IOException -> 0x006e }
            r0 = 0
            r10.inBitmap = r0     // Catch:{ IOException -> 0x006e }
            android.graphics.Bitmap r9 = R7N8DF4OVS(r9, r10, r11, r12)     // Catch:{ IOException -> 0x006e }
            java.util.concurrent.locks.Lock r10 = oOOO0O0O.o0O00o0o.C3742OooOoo0.eyd3OXAZgV()
            r10.unlock()
            return r9
        L_0x006e:
            throw r5     // Catch:{ all -> 0x0025 }
        L_0x006f:
            throw r5     // Catch:{ all -> 0x0025 }
        L_0x0070:
            java.util.concurrent.locks.Lock r10 = oOOO0O0O.o0O00o0o.C3742OooOoo0.eyd3OXAZgV()
            r10.unlock()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00o0o.OooOO0.R7N8DF4OVS(oOOO0O0O.o0O00o0o.OooOo00, android.graphics.BitmapFactory$Options, oOOO0O0O.o0O00o0o.OooO, oOOO0O0O.o0O00OOO.DxDJysLV5r):android.graphics.Bitmap");
    }

    public static void SJowARcXwM(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static String cWbN6pumKk(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return d9.i.d + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* JADX WARNING: Removed duplicated region for block: B:103:0x0292  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x0328  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x032f  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x0357  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x0397  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x03a7  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x03db  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0457  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x04f5 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0193  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0196  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01ba  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01e2  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0233  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap BsUTWEAMAI(oOOO0O0O.o0O00o0o.OooOo00 r39, android.graphics.BitmapFactory.Options r40, oOOO0O0O.o0O00o0o.C3729OooO0oo r41, com.bumptech.glide.load.DecodeFormat r42, com.bumptech.glide.load.PreferredColorSpace r43, boolean r44, int r45, int r46, boolean r47, oOOO0O0O.o0O00o0o.C3721OooO r48) {
        /*
            r38 = this;
            r1 = r38
            r2 = r39
            r3 = r40
            r0 = r41
            r4 = r42
            r5 = r43
            r6 = r45
            r7 = r46
            r8 = r48
            r10 = 1
            int r11 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7
            long r11 = android.os.SystemClock.elapsedRealtimeNanos()
            oOOO0O0O.o0O00OOO.DxDJysLV5r r13 = r1.bitmapPool
            r3.inJustDecodeBounds = r10
            R7N8DF4OVS(r2, r3, r8, r13)
            r13 = 0
            r3.inJustDecodeBounds = r13
            int r14 = r3.outWidth
            int r15 = r3.outHeight
            int[] r14 = new int[]{r14, r15}
            r15 = r14[r13]
            r14 = r14[r10]
            java.lang.String r13 = r3.outMimeType
            r9 = -1
            if (r15 == r9) goto L_0x003a
            if (r14 != r9) goto L_0x0037
            goto L_0x003a
        L_0x0037:
            r9 = r44
            goto L_0x003b
        L_0x003a:
            r9 = 0
        L_0x003b:
            int r16 = r39.eyd3OXAZgV()
            switch(r16) {
                case 3: goto L_0x004a;
                case 4: goto L_0x004a;
                case 5: goto L_0x0047;
                case 6: goto L_0x0047;
                case 7: goto L_0x0044;
                case 8: goto L_0x0044;
                default: goto L_0x0042;
            }
        L_0x0042:
            r10 = 0
            goto L_0x004e
        L_0x0044:
            r10 = 270(0x10e, float:3.78E-43)
            goto L_0x004e
        L_0x0047:
            r10 = 90
            goto L_0x004e
        L_0x004a:
            r18 = 180(0xb4, float:2.52E-43)
            r10 = r18
        L_0x004e:
            switch(r16) {
                case 2: goto L_0x0055;
                case 3: goto L_0x0055;
                case 4: goto L_0x0055;
                case 5: goto L_0x0055;
                case 6: goto L_0x0055;
                case 7: goto L_0x0055;
                case 8: goto L_0x0055;
                default: goto L_0x0051;
            }
        L_0x0051:
            r20 = r11
            r11 = 0
            goto L_0x0058
        L_0x0055:
            r20 = r11
            r11 = 1
        L_0x0058:
            r12 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r6 != r12) goto L_0x006d
            r12 = 90
            if (r10 == r12) goto L_0x0069
            r12 = 270(0x10e, float:3.78E-43)
            if (r10 != r12) goto L_0x0065
            goto L_0x006b
        L_0x0065:
            r6 = r15
        L_0x0066:
            r12 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x006d
        L_0x0069:
            r12 = 270(0x10e, float:3.78E-43)
        L_0x006b:
            r6 = r14
            goto L_0x0066
        L_0x006d:
            if (r7 != r12) goto L_0x007c
            r12 = 90
            if (r10 == r12) goto L_0x007a
            r12 = 270(0x10e, float:3.78E-43)
            if (r10 != r12) goto L_0x0078
            goto L_0x007a
        L_0x0078:
            r12 = r14
            goto L_0x007d
        L_0x007a:
            r12 = r15
            goto L_0x007d
        L_0x007c:
            r12 = r7
        L_0x007d:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r7 = r39.DxDJysLV5r()
            r18 = r13
            oOOO0O0O.o0O00OOO.DxDJysLV5r r13 = r1.bitmapPool
            java.lang.String r5 = ", target density: "
            java.lang.String r4 = ", density: "
            r23 = r9
            java.lang.String r9 = "x"
            r24 = r11
            java.lang.String r11 = "Downsampler"
            java.lang.String r1 = "]"
            if (r15 <= 0) goto L_0x0281
            if (r14 > 0) goto L_0x00a4
            r0 = r1
            r2 = r4
            r1 = r5
            r8 = r11
            r13 = r14
            r4 = 3
            r22 = 0
            r14 = r12
            r12 = r15
            r15 = r9
            goto L_0x028c
        L_0x00a4:
            r44 = r1
            r1 = 90
            if (r10 == r1) goto L_0x00b6
            r1 = 270(0x10e, float:3.78E-43)
            if (r10 != r1) goto L_0x00af
            goto L_0x00b6
        L_0x00af:
            r19 = r4
            r25 = r5
            r4 = r14
            r1 = r15
            goto L_0x00bc
        L_0x00b6:
            r19 = r4
            r25 = r5
            r1 = r14
            r4 = r15
        L_0x00bc:
            float r5 = r0.Wja3o2vx62(r1, r4, r6, r12)
            r22 = 0
            int r26 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r26 <= 0) goto L_0x0249
            r26 = r10
            com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$SampleSizeRounding r10 = r0.HISPj7KHQ7(r1, r4, r6, r12)
            if (r10 == 0) goto L_0x0241
            r27 = r9
            float r9 = (float) r1
            r28 = r14
            float r14 = r5 * r9
            r29 = r15
            double r14 = (double) r14
            r30 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r14 = r14 + r30
            int r14 = (int) r14
            float r15 = (float) r4
            r32 = r11
            float r11 = r5 * r15
            r33 = r12
            double r11 = (double) r11
            double r11 = r11 + r30
            int r11 = (int) r11
            int r12 = r1 / r14
            int r11 = r4 / r11
            com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$SampleSizeRounding r14 = com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$SampleSizeRounding.MEMORY
            if (r10 != r14) goto L_0x00f5
            int r11 = java.lang.Math.max(r12, r11)
            goto L_0x00f9
        L_0x00f5:
            int r11 = java.lang.Math.min(r12, r11)
        L_0x00f9:
            int r11 = java.lang.Integer.highestOneBit(r11)
            r12 = 1
            int r11 = java.lang.Math.max(r12, r11)
            if (r10 != r14) goto L_0x010e
            float r10 = (float) r11
            r14 = 1065353216(0x3f800000, float:1.0)
            float r17 = r14 / r5
            int r10 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r10 >= 0) goto L_0x010e
            int r11 = r11 << r12
        L_0x010e:
            r3.inSampleSize = r11
            com.bumptech.glide.load.ImageHeaderParser$ImageType r10 = com.bumptech.glide.load.ImageHeaderParser$ImageType.JPEG
            if (r7 != r10) goto L_0x0132
            r10 = 8
            int r1 = java.lang.Math.min(r11, r10)
            float r1 = (float) r1
            float r9 = r9 / r1
            double r12 = (double) r9
            double r12 = java.lang.Math.ceil(r12)
            int r4 = (int) r12
            float r15 = r15 / r1
            double r12 = (double) r15
            double r12 = java.lang.Math.ceil(r12)
            int r1 = (int) r12
            int r7 = r11 / 8
            if (r7 <= 0) goto L_0x012f
            int r4 = r4 / r7
            int r1 = r1 / r7
        L_0x012f:
            r14 = r33
            goto L_0x0188
        L_0x0132:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r10 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG
            if (r7 == r10) goto L_0x0178
            com.bumptech.glide.load.ImageHeaderParser$ImageType r10 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG_A
            if (r7 != r10) goto L_0x013b
            goto L_0x0178
        L_0x013b:
            boolean r7 = r7.isWebp()
            if (r7 == 0) goto L_0x014d
            float r1 = (float) r11
            float r9 = r9 / r1
            int r4 = java.lang.Math.round(r9)
            float r15 = r15 / r1
            int r1 = java.lang.Math.round(r15)
            goto L_0x012f
        L_0x014d:
            int r7 = r1 % r11
            if (r7 != 0) goto L_0x0155
            int r7 = r4 % r11
            if (r7 == 0) goto L_0x0157
        L_0x0155:
            r1 = 1
            goto L_0x0161
        L_0x0157:
            int r1 = r1 / r11
            int r4 = r4 / r11
            r14 = r33
            r37 = r4
            r4 = r1
            r1 = r37
            goto L_0x0188
        L_0x0161:
            r3.inJustDecodeBounds = r1
            R7N8DF4OVS(r2, r3, r8, r13)
            r4 = 0
            r3.inJustDecodeBounds = r4
            int r7 = r3.outWidth
            int r9 = r3.outHeight
            int[] r7 = new int[]{r7, r9}
            r9 = r7[r4]
            r4 = r7[r1]
            r1 = r4
            r4 = r9
            goto L_0x012f
        L_0x0178:
            float r1 = (float) r11
            float r9 = r9 / r1
            double r9 = (double) r9
            double r9 = java.lang.Math.floor(r9)
            int r4 = (int) r9
            float r15 = r15 / r1
            double r9 = (double) r15
            double r9 = java.lang.Math.floor(r9)
            int r1 = (int) r9
            goto L_0x012f
        L_0x0188:
            float r0 = r0.Wja3o2vx62(r4, r1, r6, r14)
            double r9 = (double) r0
            r12 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r0 > 0) goto L_0x0196
            r33 = r9
            goto L_0x0198
        L_0x0196:
            double r33 = r12 / r9
        L_0x0198:
            r35 = 4746794007244308480(0x41dfffffffc00000, double:2.147483647E9)
            double r33 = r33 * r35
            long r12 = java.lang.Math.round(r33)
            int r7 = (int) r12
            double r12 = (double) r7
            double r12 = r12 * r9
            double r12 = r12 + r30
            int r12 = (int) r12
            float r13 = (float) r12
            float r7 = (float) r7
            float r13 = r13 / r7
            double r7 = (double) r13
            double r7 = r9 / r7
            double r12 = (double) r12
            double r7 = r7 * r12
            double r7 = r7 + r30
            int r7 = (int) r7
            r3.inTargetDensity = r7
            if (r0 > 0) goto L_0x01ba
            r12 = r9
            goto L_0x01be
        L_0x01ba:
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r12 = r7 / r9
        L_0x01be:
            double r12 = r12 * r35
            long r7 = java.lang.Math.round(r12)
            int r0 = (int) r7
            r3.inDensity = r0
            int r7 = r3.inTargetDensity
            if (r7 <= 0) goto L_0x01d6
            if (r0 <= 0) goto L_0x01d6
            if (r7 == r0) goto L_0x01d6
            r7 = 1
            r3.inScaled = r7
        L_0x01d2:
            r8 = r32
            r7 = 2
            goto L_0x01dc
        L_0x01d6:
            r7 = 0
            r3.inTargetDensity = r7
            r3.inDensity = r7
            goto L_0x01d2
        L_0x01dc:
            boolean r0 = android.util.Log.isLoggable(r8, r7)
            if (r0 == 0) goto L_0x0233
            java.lang.String r0 = "Calculate scaling, source: ["
            java.lang.String r7 = "], degreesToRotate: "
            r15 = r27
            r13 = r28
            r12 = r29
            java.lang.StringBuilder r0 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.BsUTWEAMAI(r12, r13, r0, r15, r7)
            java.lang.String r7 = ", target: ["
            r2 = r26
            oOOO0O0O.o000ooo0.OooOOO0.OooOOOo(r0, r2, r7, r6, r15)
            java.lang.String r2 = "], power of two scaled: ["
            oOOO0O0O.o000ooo0.OooOOO0.OooOOOo(r0, r14, r2, r4, r15)
            r0.append(r1)
            java.lang.String r1 = "], exact scale factor: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = ", power of 2 sample size: "
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = ", adjusted scale factor: "
            r0.append(r1)
            r0.append(r9)
            r1 = r25
            r0.append(r1)
            int r2 = r3.inTargetDensity
            r0.append(r2)
            r2 = r19
            r0.append(r2)
            int r4 = r3.inDensity
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            android.util.Log.v(r8, r0)
            goto L_0x023d
        L_0x0233:
            r2 = r19
            r1 = r25
            r15 = r27
            r13 = r28
            r12 = r29
        L_0x023d:
            r4 = r38
            goto L_0x02b5
        L_0x0241:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot round with null rounding"
            r0.<init>(r1)
            throw r0
        L_0x0249:
            r13 = r14
            r14 = r12
            r12 = r15
            r15 = r9
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Cannot scale with factor: "
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r3 = " from: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = ", source: ["
            r2.append(r0)
            java.lang.String r0 = "], target: ["
            oOOO0O0O.o000ooo0.OooOOO0.OooOOOo(r2, r12, r15, r13, r0)
            r2.append(r6)
            r2.append(r15)
            r2.append(r14)
            r0 = r44
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0281:
            r0 = r1
            r2 = r4
            r1 = r5
            r8 = r11
            r13 = r14
            r22 = 0
            r14 = r12
            r12 = r15
            r15 = r9
            r4 = 3
        L_0x028c:
            boolean r5 = android.util.Log.isLoggable(r8, r4)
            if (r5 == 0) goto L_0x023d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Unable to determine dimensions for: "
            r4.<init>(r5)
            r4.append(r7)
            java.lang.String r5 = " with target ["
            r4.append(r5)
            r4.append(r6)
            r4.append(r15)
            r4.append(r14)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            android.util.Log.d(r8, r0)
            goto L_0x023d
        L_0x02b5:
            oOOO0O0O.o0O00o0o.OooOOOo r0 = r4.hardwareConfigState
            r5 = r23
            r7 = r24
            boolean r0 = r0.eyd3OXAZgV(r6, r14, r5, r7)
            if (r0 == 0) goto L_0x02c9
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.HARDWARE
            r3.inPreferredConfig = r5
            r5 = 0
            r3.inMutable = r5
            goto L_0x02ca
        L_0x02c9:
            r5 = 0
        L_0x02ca:
            if (r0 == 0) goto L_0x02d0
            r9 = r22
        L_0x02ce:
            r7 = 1
            goto L_0x0311
        L_0x02d0:
            com.bumptech.glide.load.DecodeFormat r0 = com.bumptech.glide.load.DecodeFormat.PREFER_ARGB_8888
            r7 = r42
            r9 = r22
            if (r7 == r0) goto L_0x030c
            com.bumptech.glide.load.ImageHeaderParser$ImageType r0 = r39.DxDJysLV5r()     // Catch:{ IOException -> 0x02e1 }
            boolean r0 = r0.hasAlpha()     // Catch:{ IOException -> 0x02e1 }
            goto L_0x02fb
        L_0x02e1:
            r0 = move-exception
            r10 = 3
            boolean r10 = android.util.Log.isLoggable(r8, r10)
            if (r10 == 0) goto L_0x02fa
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Cannot determine whether the image has alpha or not from header, format "
            r10.<init>(r11)
            r10.append(r7)
            java.lang.String r7 = r10.toString()
            android.util.Log.d(r8, r7, r0)
        L_0x02fa:
            r0 = r5
        L_0x02fb:
            if (r0 == 0) goto L_0x0300
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            goto L_0x0302
        L_0x0300:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565
        L_0x0302:
            r3.inPreferredConfig = r0
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.RGB_565
            if (r0 != r7) goto L_0x02ce
            r7 = 1
            r3.inDither = r7
            goto L_0x0311
        L_0x030c:
            r7 = 1
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r3.inPreferredConfig = r0
        L_0x0311:
            if (r12 < 0) goto L_0x0319
            if (r13 < 0) goto L_0x0319
            if (r47 == 0) goto L_0x0319
            goto L_0x038a
        L_0x0319:
            int r0 = r3.inTargetDensity
            if (r0 <= 0) goto L_0x0325
            int r6 = r3.inDensity
            if (r6 <= 0) goto L_0x0325
            if (r0 == r6) goto L_0x0325
            r6 = r7
            goto L_0x0326
        L_0x0325:
            r6 = r5
        L_0x0326:
            if (r6 == 0) goto L_0x032f
            float r0 = (float) r0
            int r6 = r3.inDensity
            float r6 = (float) r6
            float r14 = r0 / r6
            goto L_0x0331
        L_0x032f:
            r14 = 1065353216(0x3f800000, float:1.0)
        L_0x0331:
            int r0 = r3.inSampleSize
            float r6 = (float) r12
            float r10 = (float) r0
            float r6 = r6 / r10
            double r5 = (double) r6
            double r5 = java.lang.Math.ceil(r5)
            int r5 = (int) r5
            float r6 = (float) r13
            float r6 = r6 / r10
            double r10 = (double) r6
            double r10 = java.lang.Math.ceil(r10)
            int r6 = (int) r10
            float r5 = (float) r5
            float r5 = r5 * r14
            int r5 = java.lang.Math.round(r5)
            float r6 = (float) r6
            float r6 = r6 * r14
            int r6 = java.lang.Math.round(r6)
            r10 = 2
            boolean r11 = android.util.Log.isLoggable(r8, r10)
            if (r11 == 0) goto L_0x0388
            java.lang.String r10 = "Calculated target ["
            java.lang.String r11 = "] for source ["
            java.lang.StringBuilder r10 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.BsUTWEAMAI(r5, r6, r10, r15, r11)
            java.lang.String r11 = "], sampleSize: "
            oOOO0O0O.o000ooo0.OooOOO0.OooOOOo(r10, r12, r15, r13, r11)
            r10.append(r0)
            java.lang.String r0 = ", targetDensity: "
            r10.append(r0)
            int r0 = r3.inTargetDensity
            r10.append(r0)
            r10.append(r2)
            int r0 = r3.inDensity
            r10.append(r0)
            java.lang.String r0 = ", density multiplier: "
            r10.append(r0)
            r10.append(r14)
            java.lang.String r0 = r10.toString()
            android.util.Log.v(r8, r0)
        L_0x0388:
            r14 = r6
            r6 = r5
        L_0x038a:
            if (r6 <= 0) goto L_0x03a3
            if (r14 <= 0) goto L_0x03a3
            oOOO0O0O.o0O00OOO.DxDJysLV5r r0 = r4.bitmapPool
            android.graphics.Bitmap$Config r5 = r3.inPreferredConfig
            android.graphics.Bitmap$Config r10 = android.graphics.Bitmap.Config.HARDWARE
            if (r5 != r10) goto L_0x0397
            goto L_0x03a3
        L_0x0397:
            android.graphics.Bitmap$Config r10 = r3.outConfig
            if (r10 != 0) goto L_0x039c
            goto L_0x039d
        L_0x039c:
            r5 = r10
        L_0x039d:
            android.graphics.Bitmap r0 = r0.OooO0O0(r6, r14, r5)
            r3.inBitmap = r0
        L_0x03a3:
            r5 = r43
            if (r5 == 0) goto L_0x03c5
            com.bumptech.glide.load.PreferredColorSpace r0 = com.bumptech.glide.load.PreferredColorSpace.DISPLAY_P3
            if (r5 != r0) goto L_0x03b7
            android.graphics.ColorSpace r0 = r3.outColorSpace
            if (r0 == 0) goto L_0x03b7
            boolean r0 = r0.isWideGamut()
            if (r0 == 0) goto L_0x03b7
            r10 = r7
            goto L_0x03b8
        L_0x03b7:
            r10 = 0
        L_0x03b8:
            if (r10 == 0) goto L_0x03bd
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.DISPLAY_P3
            goto L_0x03bf
        L_0x03bd:
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.SRGB
        L_0x03bf:
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            r3.inPreferredColorSpace = r0
        L_0x03c5:
            oOOO0O0O.o0O00OOO.DxDJysLV5r r0 = r4.bitmapPool
            r5 = r39
            r6 = r48
            android.graphics.Bitmap r0 = R7N8DF4OVS(r5, r3, r6, r0)
            oOOO0O0O.o0O00OOO.DxDJysLV5r r5 = r4.bitmapPool
            r6.OooO0oO(r0, r5)
            r5 = 2
            boolean r5 = android.util.Log.isLoggable(r8, r5)
            if (r5 == 0) goto L_0x0455
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Decoded "
            r5.<init>(r6)
            java.lang.String r6 = cWbN6pumKk(r0)
            r5.append(r6)
            java.lang.String r6 = " from ["
            r5.append(r6)
            r5.append(r12)
            r5.append(r15)
            java.lang.String r6 = "] "
            java.lang.String r7 = " with inBitmap "
            r10 = r18
            oOOO0O0O.o000ooo0.OooOOO0.OooOOo0(r5, r13, r6, r10, r7)
            android.graphics.Bitmap r6 = r3.inBitmap
            java.lang.String r6 = cWbN6pumKk(r6)
            r5.append(r6)
            java.lang.String r6 = " for ["
            r5.append(r6)
            r6 = r45
            r5.append(r6)
            r5.append(r15)
            r6 = r46
            r5.append(r6)
            java.lang.String r6 = "], sample size: "
            r5.append(r6)
            int r6 = r3.inSampleSize
            r5.append(r6)
            r5.append(r2)
            int r2 = r3.inDensity
            r5.append(r2)
            r5.append(r1)
            int r1 = r3.inTargetDensity
            r5.append(r1)
            java.lang.String r1 = ", thread: "
            r5.append(r1)
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.lang.String r1 = r1.getName()
            r5.append(r1)
            java.lang.String r1 = ", duration: "
            r5.append(r1)
            double r1 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7(r20)
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            android.util.Log.v(r8, r1)
        L_0x0455:
            if (r0 == 0) goto L_0x04f5
            android.util.DisplayMetrics r1 = r4.displayMetrics
            int r1 = r1.densityDpi
            r0.setDensity(r1)
            oOOO0O0O.o0O00OOO.DxDJysLV5r r1 = r4.bitmapPool
            switch(r16) {
                case 2: goto L_0x0466;
                case 3: goto L_0x0466;
                case 4: goto L_0x0466;
                case 5: goto L_0x0466;
                case 6: goto L_0x0466;
                case 7: goto L_0x0466;
                case 8: goto L_0x0466;
                default: goto L_0x0463;
            }
        L_0x0463:
            r1 = r0
            goto L_0x04e9
        L_0x0466:
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>()
            r3 = 1127481344(0x43340000, float:180.0)
            r5 = 1119092736(0x42b40000, float:90.0)
            r6 = -1028390912(0xffffffffc2b40000, float:-90.0)
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            switch(r16) {
                case 2: goto L_0x049e;
                case 3: goto L_0x049a;
                case 4: goto L_0x0491;
                case 5: goto L_0x0488;
                case 6: goto L_0x0484;
                case 7: goto L_0x047b;
                case 8: goto L_0x0477;
                default: goto L_0x0476;
            }
        L_0x0476:
            goto L_0x04a3
        L_0x0477:
            r2.setRotate(r6)
            goto L_0x04a3
        L_0x047b:
            r2.setRotate(r6)
            r6 = 1065353216(0x3f800000, float:1.0)
            r2.postScale(r7, r6)
            goto L_0x04a3
        L_0x0484:
            r2.setRotate(r5)
            goto L_0x04a3
        L_0x0488:
            r6 = 1065353216(0x3f800000, float:1.0)
            r2.setRotate(r5)
            r2.postScale(r7, r6)
            goto L_0x04a3
        L_0x0491:
            r6 = 1065353216(0x3f800000, float:1.0)
            r2.setRotate(r3)
            r2.postScale(r7, r6)
            goto L_0x04a3
        L_0x049a:
            r2.setRotate(r3)
            goto L_0x04a3
        L_0x049e:
            r6 = 1065353216(0x3f800000, float:1.0)
            r2.setScale(r7, r6)
        L_0x04a3:
            android.graphics.RectF r3 = new android.graphics.RectF
            int r5 = r0.getWidth()
            float r5 = (float) r5
            int r6 = r0.getHeight()
            float r6 = (float) r6
            r3.<init>(r9, r9, r5, r6)
            r2.mapRect(r3)
            float r5 = r3.width()
            int r5 = java.lang.Math.round(r5)
            float r6 = r3.height()
            int r6 = java.lang.Math.round(r6)
            android.graphics.Bitmap$Config r7 = r0.getConfig()
            if (r7 == 0) goto L_0x04d0
            android.graphics.Bitmap$Config r7 = r0.getConfig()
            goto L_0x04d2
        L_0x04d0:
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888
        L_0x04d2:
            android.graphics.Bitmap r1 = r1.R7N8DF4OVS(r5, r6, r7)
            float r5 = r3.left
            float r5 = -r5
            float r3 = r3.top
            float r3 = -r3
            r2.postTranslate(r5, r3)
            boolean r3 = r0.hasAlpha()
            r1.setHasAlpha(r3)
            oOOO0O0O.o0O00o0o.C3742OooOoo0.HISPj7KHQ7(r0, r1, r2)
        L_0x04e9:
            boolean r2 = r0.equals(r1)
            if (r2 != 0) goto L_0x04f6
            oOOO0O0O.o0O00OOO.DxDJysLV5r r2 = r4.bitmapPool
            r2.DxDJysLV5r(r0)
            goto L_0x04f6
        L_0x04f5:
            r1 = 0
        L_0x04f6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00o0o.OooOO0.BsUTWEAMAI(oOOO0O0O.o0O00o0o.OooOo00, android.graphics.BitmapFactory$Options, oOOO0O0O.o0O00o0o.OooO0oo, com.bumptech.glide.load.DecodeFormat, com.bumptech.glide.load.PreferredColorSpace, boolean, int, int, boolean, oOOO0O0O.o0O00o0o.OooO):android.graphics.Bitmap");
    }

    public final C3718BsUTWEAMAI DxDJysLV5r(OooO0OO oooO0OO, int i, int i2, C4731SJowARcXwM sJowARcXwM, C3739OooOoO0 oooOoO0) {
        return eyd3OXAZgV(new C3732OooOOo(oooO0OO, this.parsers, this.byteArrayPool), i, i2, sJowARcXwM, oooOoO0);
    }

    public final C3718BsUTWEAMAI HISPj7KHQ7(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        return eyd3OXAZgV(new C3734OooOOoo(parcelFileDescriptor, this.parsers, this.byteArrayPool), i, i2, sJowARcXwM, EMPTY_CALLBACKS);
    }

    public final C3718BsUTWEAMAI Wja3o2vx62(ByteBuffer byteBuffer, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        return eyd3OXAZgV(new C3733OooOOo0(byteBuffer, this.parsers, this.byteArrayPool), i, i2, sJowARcXwM, EMPTY_CALLBACKS);
    }

    public final C3718BsUTWEAMAI eyd3OXAZgV(OooOo00 oooOo00, int i, int i2, C4731SJowARcXwM sJowARcXwM, C3721OooO oooO) {
        Queue<BitmapFactory.Options> queue;
        BitmapFactory.Options poll;
        BitmapFactory.Options options;
        C4731SJowARcXwM sJowARcXwM2 = sJowARcXwM;
        byte[] bArr = (byte[]) ((OooO0O0) this.byteArrayPool).eyd3OXAZgV(byte[].class, 65536);
        synchronized (OooOO0.class) {
            queue = OPTIONS_QUEUE;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                SJowARcXwM(poll);
            }
            options = poll;
        }
        options.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) sJowARcXwM2.eyd3OXAZgV(HISPj7KHQ7);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) sJowARcXwM2.eyd3OXAZgV(Wja3o2vx62);
        C3729OooO0oo oooO0oo = (C3729OooO0oo) sJowARcXwM2.eyd3OXAZgV(C3729OooO0oo.R7N8DF4OVS);
        boolean booleanValue = ((Boolean) sJowARcXwM2.eyd3OXAZgV(eyd3OXAZgV)).booleanValue();
        C4733cWbN6pumKk cwbn6pumkk = DxDJysLV5r;
        try {
            C3718BsUTWEAMAI Wja3o2vx622 = C3718BsUTWEAMAI.Wja3o2vx62(BsUTWEAMAI(oooOo00, options, oooO0oo, decodeFormat, preferredColorSpace, sJowARcXwM2.eyd3OXAZgV(cwbn6pumkk) != null && ((Boolean) sJowARcXwM2.eyd3OXAZgV(cwbn6pumkk)).booleanValue(), i, i2, booleanValue, oooO), this.bitmapPool);
            SJowARcXwM(options);
            synchronized (queue) {
                queue.offer(options);
            }
            ((OooO0O0) this.byteArrayPool).SJowARcXwM(bArr);
            return Wja3o2vx622;
        } catch (Throwable th) {
            SJowARcXwM(options);
            Queue<BitmapFactory.Options> queue2 = OPTIONS_QUEUE;
            synchronized (queue2) {
                queue2.offer(options);
                ((OooO0O0) this.byteArrayPool).SJowARcXwM(bArr);
                throw th;
            }
        }
    }
}
