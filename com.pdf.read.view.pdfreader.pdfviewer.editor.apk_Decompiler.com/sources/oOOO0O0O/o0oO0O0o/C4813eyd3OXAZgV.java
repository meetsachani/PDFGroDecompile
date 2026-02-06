package oOOO0O0O.o0oO0O0o;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.ironsource.d9;
import java.nio.ByteBuffer;
import java.util.List;
import oOOO0O0O.o0O00O0.BsUTWEAMAI;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0OoO00O.C4725DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4729OyIbF7L6XB;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0OoO00O.C4734eyd3OXAZgV;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0oO0O0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4813eyd3OXAZgV implements C4729OyIbF7L6XB {
    private static final C4803HISPj7KHQ7 GIF_DECODER_FACTORY = new Object();
    private static final C4811Wja3o2vx62 PARSER_POOL = new C4811Wja3o2vx62();
    private static final String TAG = "BufferGifDecoder";
    private final Context context;
    private final C4803HISPj7KHQ7 gifDecoderFactory;
    private final C4811Wja3o2vx62 parserPool;
    private final List<C4734eyd3OXAZgV> parsers;
    private final C4802DxDJysLV5r provider;

    public C4813eyd3OXAZgV(Context context2, List list, DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62) {
        C4811Wja3o2vx62 wja3o2vx622 = PARSER_POOL;
        C4803HISPj7KHQ7 hISPj7KHQ7 = GIF_DECODER_FACTORY;
        this.context = context2.getApplicationContext();
        this.parsers = list;
        this.gifDecoderFactory = hISPj7KHQ7;
        this.provider = new C4802DxDJysLV5r(dxDJysLV5r, wja3o2vx62);
        this.parserPool = wja3o2vx622;
    }

    public static int DxDJysLV5r(oOOO0O0O.o0O00O0.DxDJysLV5r dxDJysLV5r, int i, int i2) {
        int min = Math.min(dxDJysLV5r.cWbN6pumKk / i2, dxDJysLV5r.R7N8DF4OVS / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable(TAG, 2) && max > 1) {
            StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(max, i, "Downsampling GIF, sampleSize: ", ", target dimens: [", "x");
            BsUTWEAMAI.append(i2);
            BsUTWEAMAI.append("], actual dimens: [");
            BsUTWEAMAI.append(dxDJysLV5r.R7N8DF4OVS);
            BsUTWEAMAI.append("x");
            BsUTWEAMAI.append(dxDJysLV5r.cWbN6pumKk);
            BsUTWEAMAI.append(d9.i.e);
            Log.v(TAG, BsUTWEAMAI.toString());
        }
        return max;
    }

    public final C3627OooOoo HISPj7KHQ7(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        BsUTWEAMAI HISPj7KHQ7 = this.parserPool.HISPj7KHQ7(byteBuffer);
        try {
            return eyd3OXAZgV(byteBuffer, i, i2, HISPj7KHQ7, sJowARcXwM);
        } finally {
            this.parserPool.Wja3o2vx62(HISPj7KHQ7);
        }
    }

    public final boolean Wja3o2vx62(Object obj, C4731SJowARcXwM sJowARcXwM) {
        return !((Boolean) sJowARcXwM.eyd3OXAZgV(C4807OooO0o0.Wja3o2vx62)).booleanValue() && C4725DxDJysLV5r.eyd3OXAZgV(this.parsers, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00d5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0O00oO0.R7N8DF4OVS eyd3OXAZgV(java.nio.ByteBuffer r17, int r18, int r19, oOOO0O0O.o0O00O0.BsUTWEAMAI r20, oOOO0O0O.o0OoO00O.C4731SJowARcXwM r21) {
        /*
            r16 = this;
            r1 = r16
            java.lang.String r2 = "Decoded GIF from stream in "
            java.lang.String r3 = "BufferGifDecoder"
            int r0 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7
            long r4 = android.os.SystemClock.elapsedRealtimeNanos()
            r6 = 2
            oOOO0O0O.o0O00O0.DxDJysLV5r r0 = r20.eyd3OXAZgV()     // Catch:{ all -> 0x00b3 }
            int r7 = r0.eyd3OXAZgV     // Catch:{ all -> 0x00b3 }
            r8 = 0
            if (r7 <= 0) goto L_0x00b5
            int r7 = r0.Wja3o2vx62     // Catch:{ all -> 0x00b3 }
            if (r7 == 0) goto L_0x001c
            goto L_0x00b5
        L_0x001c:
            oOOO0O0O.o0OoO00O.cWbN6pumKk r7 = oOOO0O0O.o0oO0O0o.C4807OooO0o0.HISPj7KHQ7     // Catch:{ all -> 0x00b3 }
            r9 = r21
            java.lang.Object r7 = r9.eyd3OXAZgV(r7)     // Catch:{ all -> 0x00b3 }
            com.bumptech.glide.load.DecodeFormat r9 = com.bumptech.glide.load.DecodeFormat.PREFER_RGB_565     // Catch:{ all -> 0x00b3 }
            if (r7 != r9) goto L_0x0032
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.RGB_565     // Catch:{ all -> 0x002f }
        L_0x002a:
            r12 = r18
            r13 = r19
            goto L_0x0035
        L_0x002f:
            r0 = move-exception
            goto L_0x00cf
        L_0x0032:
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ all -> 0x00b3 }
            goto L_0x002a
        L_0x0035:
            int r9 = DxDJysLV5r(r0, r12, r13)     // Catch:{ all -> 0x00b3 }
            oOOO0O0O.o0oO0O0o.HISPj7KHQ7 r10 = r1.gifDecoderFactory     // Catch:{ all -> 0x00b3 }
            oOOO0O0O.o0oO0O0o.DxDJysLV5r r11 = r1.provider     // Catch:{ all -> 0x00b3 }
            r10.getClass()     // Catch:{ all -> 0x00b3 }
            oOOO0O0O.o0O00O0.R7N8DF4OVS r14 = new oOOO0O0O.o0O00O0.R7N8DF4OVS     // Catch:{ all -> 0x00b3 }
            r10 = r17
            r14.<init>(r11, r0, r10, r9)     // Catch:{ all -> 0x00b3 }
            r14.OooO0O0(r7)     // Catch:{ all -> 0x00b3 }
            r14.HISPj7KHQ7()     // Catch:{ all -> 0x00b3 }
            android.graphics.Bitmap r15 = r14.OyIbF7L6XB()     // Catch:{ all -> 0x00b3 }
            if (r15 != 0) goto L_0x006d
            boolean r0 = android.util.Log.isLoggable(r3, r6)
            if (r0 == 0) goto L_0x006c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            double r4 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7(r4)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            android.util.Log.v(r3, r0)
        L_0x006c:
            return r8
        L_0x006d:
            oOOO0O0O.o0O00o0O.eyd3OXAZgV r0 = oOOO0O0O.o0O00o0O.C3717eyd3OXAZgV.eyd3OXAZgV()     // Catch:{ all -> 0x00b3 }
            oOOO0O0O.o0oO0O0o.R7N8DF4OVS r7 = new oOOO0O0O.o0oO0O0o.R7N8DF4OVS     // Catch:{ all -> 0x00b3 }
            android.content.Context r8 = r1.context     // Catch:{ all -> 0x00b3 }
            oOOO0O0O.o0oO0O0o.BsUTWEAMAI r11 = new oOOO0O0O.o0oO0O0o.BsUTWEAMAI     // Catch:{ all -> 0x00b3 }
            oOOO0O0O.o0oO0O0o.OooO0OO r10 = new oOOO0O0O.o0oO0O0o.OooO0OO     // Catch:{ all -> 0x00b3 }
            com.bumptech.glide.HISPj7KHQ7 r8 = com.bumptech.glide.HISPj7KHQ7.HISPj7KHQ7(r8)     // Catch:{ all -> 0x00b3 }
            r9 = r10
            r6 = r10
            r10 = r8
            r8 = r11
            r11 = r14
            r12 = r18
            r13 = r19
            r14 = r0
            r9.<init>(r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x00b3 }
            r8.<init>(r6)     // Catch:{ all -> 0x00b3 }
            r7.<init>(r8)     // Catch:{ all -> 0x00b3 }
            oOOO0O0O.o0O00oO0.R7N8DF4OVS r0 = new oOOO0O0O.o0O00oO0.R7N8DF4OVS     // Catch:{ all -> 0x00b3 }
            r6 = 1
            r0.<init>(r7, r6)     // Catch:{ all -> 0x00b3 }
            r6 = 2
            boolean r6 = android.util.Log.isLoggable(r3, r6)
            if (r6 == 0) goto L_0x00b0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r2)
            double r4 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7(r4)
            r6.append(r4)
            java.lang.String r2 = r6.toString()
            android.util.Log.v(r3, r2)
        L_0x00b0:
            return r0
        L_0x00b1:
            r6 = 2
            goto L_0x00cf
        L_0x00b3:
            r0 = move-exception
            goto L_0x00b1
        L_0x00b5:
            boolean r0 = android.util.Log.isLoggable(r3, r6)
            if (r0 == 0) goto L_0x00ce
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            double r4 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7(r4)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            android.util.Log.v(r3, r0)
        L_0x00ce:
            return r8
        L_0x00cf:
            boolean r6 = android.util.Log.isLoggable(r3, r6)
            if (r6 == 0) goto L_0x00e8
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r2)
            double r4 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7(r4)
            r6.append(r4)
            java.lang.String r2 = r6.toString()
            android.util.Log.v(r3, r2)
        L_0x00e8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oO0O0o.C4813eyd3OXAZgV.eyd3OXAZgV(java.nio.ByteBuffer, int, int, oOOO0O0O.o0O00O0.BsUTWEAMAI, oOOO0O0O.o0OoO00O.SJowARcXwM):oOOO0O0O.o0O00oO0.R7N8DF4OVS");
    }
}
