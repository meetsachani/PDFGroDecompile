package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0O00o0o.C3718BsUTWEAMAI;
import oOOO0O0O.o0O00o0o.C3729OooO0oo;
import oOOO0O0O.o0O00o0o.C3744OooOooo;
import oOOO0O0O.o0O00o0o.C3746Oooo00o;
import oOOO0O0O.o0O00o0o.Oooo0;
import oOOO0O0O.o0O00o0o.Oooo000;
import oOOO0O0O.o0OoO00O.C4729OyIbF7L6XB;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0OoO00O.C4733cWbN6pumKk;

public final class Wja3o2vx62 implements C4729OyIbF7L6XB {
    private static final Oooo0 DEFAULT_FACTORY = new Object();
    public static final C4733cWbN6pumKk HISPj7KHQ7 = new C4733cWbN6pumKk("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new C3744OooOooo());
    private static final List<String> PIXEL_T_BUILD_ID_PREFIXES_REQUIRING_HDR_180_ROTATION_FIX = Collections.unmodifiableList(Arrays.asList(new String[]{"TP1A", "TD1A.220804.031"}));
    private static final String TAG = "VideoDecoder";
    private static final String WEBM_MIME_TYPE = "video/webm";
    public static final C4733cWbN6pumKk Wja3o2vx62 = new C4733cWbN6pumKk("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new Oooo000());
    private final DxDJysLV5r bitmapPool;
    private final Oooo0 factory;
    private final C3746Oooo00o initializer;

    public Wja3o2vx62(DxDJysLV5r dxDJysLV5r, C3746Oooo00o oooo00o) {
        Oooo0 oooo0 = DEFAULT_FACTORY;
        this.bitmapPool = dxDJysLV5r;
        this.initializer = oooo00o;
        this.factory = oooo0;
    }

    public final C3627OooOoo HISPj7KHQ7(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        int i3;
        long longValue = ((Long) sJowARcXwM.eyd3OXAZgV(HISPj7KHQ7)).longValue();
        if (longValue >= 0 || longValue == -1) {
            Integer num = (Integer) sJowARcXwM.eyd3OXAZgV(Wja3o2vx62);
            if (num == null) {
                num = 2;
            }
            C3729OooO0oo oooO0oo = (C3729OooO0oo) sJowARcXwM.eyd3OXAZgV(C3729OooO0oo.R7N8DF4OVS);
            if (oooO0oo == null) {
                oooO0oo = C3729OooO0oo.BsUTWEAMAI;
            }
            C3729OooO0oo oooO0oo2 = oooO0oo;
            this.factory.getClass();
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                this.initializer.OooOO0(mediaMetadataRetriever, obj);
                Bitmap eyd3OXAZgV = eyd3OXAZgV(obj, mediaMetadataRetriever, longValue, num.intValue(), i, i2, oooO0oo2);
                if (i3 < 29) {
                    mediaMetadataRetriever.release();
                }
                return C3718BsUTWEAMAI.Wja3o2vx62(eyd3OXAZgV, this.bitmapPool);
            } finally {
                if (Build.VERSION.SDK_INT >= 29) {
                    mediaMetadataRetriever.release();
                } else {
                    mediaMetadataRetriever.release();
                }
            }
        } else {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(longValue, "Requested frame must be non-negative, or DEFAULT_FRAME, given: "));
        }
    }

    public final boolean Wja3o2vx62(Object obj, C4731SJowARcXwM sJowARcXwM) {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0072, code lost:
        if (r4 == null) goto L_0x007b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006a A[Catch:{ all -> 0x0070 }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0187 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0188  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap eyd3OXAZgV(java.lang.Object r15, android.media.MediaMetadataRetriever r16, long r17, int r19, int r20, int r21, oOOO0O0O.o0O00o0o.C3729OooO0oo r22) {
        /*
            r14 = this;
            r7 = r16
            r1 = r20
            r2 = r21
            r3 = r22
            java.lang.String r0 = android.os.Build.DEVICE
            r8 = 3
            r9 = 0
            java.lang.String r10 = "VideoDecoder"
            if (r0 == 0) goto L_0x0026
            java.lang.String r4 = ".+_cheets|cheets_.+"
            boolean r0 = r0.matches(r4)
            if (r0 == 0) goto L_0x0026
            r0 = 12
            java.lang.String r0 = r7.extractMetadata(r0)     // Catch:{ all -> 0x0061 }
            java.lang.String r4 = "video/webm"
            boolean r0 = r4.equals(r0)     // Catch:{ all -> 0x0061 }
            if (r0 != 0) goto L_0x0028
        L_0x0026:
            r11 = r14
            goto L_0x007b
        L_0x0028:
            android.media.MediaExtractor r4 = new android.media.MediaExtractor     // Catch:{ all -> 0x0061 }
            r4.<init>()     // Catch:{ all -> 0x0061 }
            r11 = r14
            oOOO0O0O.o0O00o0o.Oooo00o r0 = r11.initializer     // Catch:{ all -> 0x005b }
            r5 = r15
            r0.OooO0o(r4, r15)     // Catch:{ all -> 0x005b }
            int r0 = r4.getTrackCount()     // Catch:{ all -> 0x005b }
            r5 = 0
        L_0x0039:
            if (r5 >= r0) goto L_0x005d
            android.media.MediaFormat r6 = r4.getTrackFormat(r5)     // Catch:{ all -> 0x005b }
            java.lang.String r12 = "mime"
            java.lang.String r6 = r6.getString(r12)     // Catch:{ all -> 0x005b }
            java.lang.String r12 = "video/x-vnd.on2.vp8"
            boolean r6 = r12.equals(r6)     // Catch:{ all -> 0x005b }
            if (r6 != 0) goto L_0x0050
            int r5 = r5 + 1
            goto L_0x0039
        L_0x0050:
            r4.release()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot decode VP8 video on CrOS."
            r0.<init>(r1)
            throw r0
        L_0x005b:
            r0 = move-exception
            goto L_0x0064
        L_0x005d:
            r4.release()
            goto L_0x007b
        L_0x0061:
            r0 = move-exception
            r11 = r14
            r4 = r9
        L_0x0064:
            boolean r5 = android.util.Log.isLoggable(r10, r8)     // Catch:{ all -> 0x0070 }
            if (r5 == 0) goto L_0x0072
            java.lang.String r5 = "Exception trying to extract track info for a webm video on CrOS."
            android.util.Log.d(r10, r5, r0)     // Catch:{ all -> 0x0070 }
            goto L_0x0072
        L_0x0070:
            r0 = move-exception
            goto L_0x0075
        L_0x0072:
            if (r4 == 0) goto L_0x007b
            goto L_0x005d
        L_0x0075:
            if (r4 == 0) goto L_0x007a
            r4.release()
        L_0x007a:
            throw r0
        L_0x007b:
            r12 = 24
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r0) goto L_0x00d5
            if (r2 == r0) goto L_0x00d5
            oOOO0O0O.o0O00o0o.OooO0oO r0 = oOOO0O0O.o0O00o0o.C3729OooO0oo.DxDJysLV5r
            if (r3 == r0) goto L_0x00d5
            r0 = 18
            java.lang.String r0 = r7.extractMetadata(r0)     // Catch:{ all -> 0x00c9 }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ all -> 0x00c9 }
            r4 = 19
            java.lang.String r4 = r7.extractMetadata(r4)     // Catch:{ all -> 0x00c9 }
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ all -> 0x00c9 }
            java.lang.String r5 = r7.extractMetadata(r12)     // Catch:{ all -> 0x00c9 }
            int r5 = java.lang.Integer.parseInt(r5)     // Catch:{ all -> 0x00c9 }
            r6 = 90
            if (r5 == r6) goto L_0x00ab
            r6 = 270(0x10e, float:3.78E-43)
            if (r5 != r6) goto L_0x00ae
        L_0x00ab:
            r13 = r4
            r4 = r0
            r0 = r13
        L_0x00ae:
            float r1 = r3.Wja3o2vx62(r0, r4, r1, r2)     // Catch:{ all -> 0x00c9 }
            float r0 = (float) r0     // Catch:{ all -> 0x00c9 }
            float r0 = r0 * r1
            int r5 = java.lang.Math.round(r0)     // Catch:{ all -> 0x00c9 }
            float r0 = (float) r4     // Catch:{ all -> 0x00c9 }
            float r1 = r1 * r0
            int r6 = java.lang.Math.round(r1)     // Catch:{ all -> 0x00c9 }
            r1 = r16
            r2 = r17
            r4 = r19
            android.graphics.Bitmap r9 = r1.getScaledFrameAtTime(r2, r4, r5, r6)     // Catch:{ all -> 0x00c9 }
            goto L_0x00d5
        L_0x00c9:
            r0 = move-exception
            boolean r1 = android.util.Log.isLoggable(r10, r8)
            if (r1 == 0) goto L_0x00d5
            java.lang.String r1 = "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame"
            android.util.Log.d(r10, r1, r0)
        L_0x00d5:
            if (r9 != 0) goto L_0x00db
            android.graphics.Bitmap r9 = r16.getFrameAtTime(r17, r19)
        L_0x00db:
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r1 = "Pixel"
            boolean r0 = r0.startsWith(r1)
            r1 = 33
            if (r0 == 0) goto L_0x0106
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 != r1) goto L_0x0106
            java.util.List<java.lang.String> r0 = PIXEL_T_BUILD_ID_PREFIXES_REQUIRING_HDR_180_ROTATION_FIX
            java.util.Iterator r0 = r0.iterator()
        L_0x00f1:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0185
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = android.os.Build.ID
            boolean r1 = r2.startsWith(r1)
            if (r1 == 0) goto L_0x00f1
            goto L_0x010e
        L_0x0106:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r0 < r2) goto L_0x0185
            if (r0 >= r1) goto L_0x0185
        L_0x010e:
            r0 = 36
            java.lang.String r0 = r7.extractMetadata(r0)     // Catch:{ NumberFormatException -> 0x017a }
            r1 = 35
            java.lang.String r1 = r7.extractMetadata(r1)     // Catch:{ NumberFormatException -> 0x017a }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x017a }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x017a }
            r2 = 7
            r3 = 6
            if (r0 == r2) goto L_0x0128
            if (r0 != r3) goto L_0x0185
        L_0x0128:
            if (r1 != r3) goto L_0x0185
            java.lang.String r0 = r7.extractMetadata(r12)     // Catch:{ NumberFormatException -> 0x017a }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x017a }
            int r0 = java.lang.Math.abs(r0)     // Catch:{ NumberFormatException -> 0x017a }
            r1 = 180(0xb4, float:2.52E-43)
            if (r0 != r1) goto L_0x0185
            boolean r0 = android.util.Log.isLoggable(r10, r8)
            if (r0 == 0) goto L_0x0145
            java.lang.String r0 = "Applying HDR 180 deg thumbnail correction"
            android.util.Log.d(r10, r0)
        L_0x0145:
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            int r1 = r9.getWidth()
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            int r3 = r9.getHeight()
            float r3 = (float) r3
            float r3 = r3 / r2
            r2 = 1127481344(0x43340000, float:180.0)
            r0.postRotate(r2, r1, r3)
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            r3 = 0
            r4 = 1
            r5 = 0
            r15 = r9
            r16 = r5
            r17 = r3
            r18 = r1
            r19 = r2
            r20 = r0
            r21 = r4
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r15, r16, r17, r18, r19, r20, r21)
            goto L_0x0185
        L_0x017a:
            boolean r0 = android.util.Log.isLoggable(r10, r8)
            if (r0 == 0) goto L_0x0185
            java.lang.String r0 = "Exception trying to extract HDR transfer function or rotation"
            android.util.Log.d(r10, r0)
        L_0x0185:
            if (r9 == 0) goto L_0x0188
            return r9
        L_0x0188:
            com.bumptech.glide.load.resource.bitmap.VideoDecoder$VideoDecoderException r0 = new com.bumptech.glide.load.resource.bitmap.VideoDecoder$VideoDecoderException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.Wja3o2vx62.eyd3OXAZgV(java.lang.Object, android.media.MediaMetadataRetriever, long, int, int, int, oOOO0O0O.o0O00o0o.OooO0oo):android.graphics.Bitmap");
    }
}
