package oOOO0O0O.o0O00o0o;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.EncodeStrategy;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0OoO00O.C4727OooO00o;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0OoO00O.C4733cWbN6pumKk;

/* renamed from: oOOO0O0O.o0O00o0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3752eyd3OXAZgV implements C4727OooO00o {
    public static final C4733cWbN6pumKk HISPj7KHQ7 = C4733cWbN6pumKk.Wja3o2vx62(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");
    private static final String TAG = "BitmapEncoder";
    public static final C4733cWbN6pumKk Wja3o2vx62 = C4733cWbN6pumKk.eyd3OXAZgV("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");
    @Nullable
    private final Wja3o2vx62 arrayPool;

    public C3752eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        this.arrayPool = wja3o2vx62;
    }

    public final EncodeStrategy HISPj7KHQ7(C4731SJowARcXwM sJowARcXwM) {
        return EncodeStrategy.TRANSFORMED;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006d A[Catch:{ all -> 0x0063 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0074 A[SYNTHETIC, Splitter:B:34:0x0074] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00c3 A[SYNTHETIC, Splitter:B:43:0x00c3] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean Wja3o2vx62(java.lang.Object r9, java.io.File r10, oOOO0O0O.o0OoO00O.C4731SJowARcXwM r11) {
        /*
            r8 = this;
            oOOO0O0O.o0O00OO.OooOoo r9 = (oOOO0O0O.o0O00OO.C3627OooOoo) r9
            java.lang.String r0 = "BitmapEncoder"
            java.lang.Object r9 = r9.get()
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            oOOO0O0O.o0OoO00O.cWbN6pumKk r1 = Wja3o2vx62
            java.lang.Object r2 = r11.eyd3OXAZgV(r1)
            android.graphics.Bitmap$CompressFormat r2 = (android.graphics.Bitmap.CompressFormat) r2
            if (r2 == 0) goto L_0x0015
            goto L_0x0020
        L_0x0015:
            boolean r2 = r9.hasAlpha()
            if (r2 == 0) goto L_0x001e
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.PNG
            goto L_0x0020
        L_0x001e:
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG
        L_0x0020:
            r9.getWidth()
            r9.getHeight()
            int r3 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7
            long r3 = android.os.SystemClock.elapsedRealtimeNanos()
            oOOO0O0O.o0OoO00O.cWbN6pumKk r5 = HISPj7KHQ7
            java.lang.Object r5 = r11.eyd3OXAZgV(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r6 = 0
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x0065 }
            r7.<init>(r10)     // Catch:{ IOException -> 0x0065 }
            oOOO0O0O.o0O00OOO.Wja3o2vx62 r10 = r8.arrayPool     // Catch:{ IOException -> 0x0052, all -> 0x0050 }
            if (r10 == 0) goto L_0x0054
            oOOO0O0O.o0O00O0o.eyd3OXAZgV r10 = new oOOO0O0O.o0O00O0o.eyd3OXAZgV     // Catch:{ IOException -> 0x0052, all -> 0x0050 }
            oOOO0O0O.o0O00OOO.Wja3o2vx62 r6 = r8.arrayPool     // Catch:{ IOException -> 0x0052, all -> 0x0050 }
            r10.<init>(r7, r6)     // Catch:{ IOException -> 0x0052, all -> 0x0050 }
            r6 = r10
            goto L_0x0055
        L_0x004b:
            r6 = r7
            goto L_0x00c1
        L_0x004e:
            r6 = r7
            goto L_0x0066
        L_0x0050:
            r9 = move-exception
            goto L_0x004b
        L_0x0052:
            r10 = move-exception
            goto L_0x004e
        L_0x0054:
            r6 = r7
        L_0x0055:
            r9.compress(r2, r5, r6)     // Catch:{ IOException -> 0x0065 }
            r6.close()     // Catch:{ IOException -> 0x0065 }
            r6.close()     // Catch:{ IOException -> 0x0061, all -> 0x005f }
            goto L_0x0061
        L_0x005f:
            r9 = move-exception
            goto L_0x00c7
        L_0x0061:
            r10 = 1
            goto L_0x0078
        L_0x0063:
            r9 = move-exception
            goto L_0x00c1
        L_0x0065:
            r10 = move-exception
        L_0x0066:
            r5 = 3
            boolean r5 = android.util.Log.isLoggable(r0, r5)     // Catch:{ all -> 0x0063 }
            if (r5 == 0) goto L_0x0072
            java.lang.String r5 = "Failed to encode Bitmap"
            android.util.Log.d(r0, r5, r10)     // Catch:{ all -> 0x0063 }
        L_0x0072:
            if (r6 == 0) goto L_0x0077
            r6.close()     // Catch:{ IOException -> 0x0077, all -> 0x005f }
        L_0x0077:
            r10 = 0
        L_0x0078:
            r5 = 2
            boolean r5 = android.util.Log.isLoggable(r0, r5)
            if (r5 == 0) goto L_0x00c0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Compressed with type: "
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r2 = " of size "
            r5.append(r2)
            int r2 = oOOO0O0O.o0O0OO0O.OooO0o.eyd3OXAZgV(r9)
            r5.append(r2)
            java.lang.String r2 = " in "
            r5.append(r2)
            double r2 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7(r3)
            r5.append(r2)
            java.lang.String r2 = ", options format: "
            r5.append(r2)
            java.lang.Object r11 = r11.eyd3OXAZgV(r1)
            r5.append(r11)
            java.lang.String r11 = ", hasAlpha: "
            r5.append(r11)
            boolean r9 = r9.hasAlpha()
            r5.append(r9)
            java.lang.String r9 = r5.toString()
            android.util.Log.v(r0, r9)
        L_0x00c0:
            return r10
        L_0x00c1:
            if (r6 == 0) goto L_0x00c8
            r6.close()     // Catch:{ IOException -> 0x00c8, all -> 0x005f }
            goto L_0x00c8
        L_0x00c7:
            throw r9
        L_0x00c8:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00o0o.C3752eyd3OXAZgV.Wja3o2vx62(java.lang.Object, java.io.File, oOOO0O0O.o0OoO00O.SJowARcXwM):boolean");
    }
}
