package coil.decode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import coil.size.Scale;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.o000ooO.C1804cWbN6pumKk;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oOO.C3072BsUTWEAMAI;
import oOOO0O0O.o00oOO.C3075OooO00o;
import oOOO0O0O.o00oOO.C3077OooO0OO;
import oOOO0O0O.o00oOO.C3079OooO0o;
import oOOO0O0O.o00oOO.C3080OooO0o0;
import oOOO0O0O.o00oOO.C3081OooO0oO;
import oOOO0O0O.o00oOO.C3083OyIbF7L6XB;
import oOOO0O0O.o00oOO.C3084R7N8DF4OVS;
import oOOO0O0O.o00oOO.C3085SJowARcXwM;
import oOOO0O0O.o00oOO.C3086Wja3o2vx62;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.o00oOo0o.C3153cWbN6pumKk;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.o00oo000.C3244eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8592DxDJysLV5r;
import oOOO0O0O.oO0oooOO.C8779OooOO0o;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;

public final class HISPj7KHQ7 {
    private final ExifOrientationPolicy exifOrientationPolicy;
    private final OooO0OO options;
    private final C8592DxDJysLV5r parallelismLock;
    private final C3079OooO0o source;

    public HISPj7KHQ7(C3079OooO0o oooO0o, OooO0OO oooO0OO, C8592DxDJysLV5r dxDJysLV5r, ExifOrientationPolicy exifOrientationPolicy2) {
        this.source = oooO0o;
        this.options = oooO0OO;
        this.parallelismLock = dxDJysLV5r;
        this.exifOrientationPolicy = exifOrientationPolicy2;
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [oOOO0O0O.oO0oooOO.OooOO0o, oOOO0O0O.oO0oooOO.Oooo000, oOOO0O0O.o00oOO.Wja3o2vx62] */
    public static final C3072BsUTWEAMAI HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, BitmapFactory.Options options2) {
        C3085SJowARcXwM sJowARcXwM;
        C3086Wja3o2vx62 wja3o2vx62;
        boolean z;
        Throwable th;
        int i;
        double d;
        int i2;
        HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        BitmapFactory.Options options3 = options2;
        ? oooOO0o = new C8779OooOO0o(hISPj7KHQ72.source.eyd3OXAZgV());
        C8794OooOoOO OooO0Oo = SJowARcXwM.OooO0Oo(oooOO0o);
        boolean z2 = true;
        options3.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(new C3244eyd3OXAZgV(OooO0Oo.peek(), 3), (Rect) null, options3);
        Exception Wja3o2vx62 = oooOO0o.Wja3o2vx62();
        if (Wja3o2vx62 == null) {
            options3.inJustDecodeBounds = false;
            int i3 = C3075OooO00o.HISPj7KHQ7;
            if (C3077OooO0OO.Wja3o2vx62(hISPj7KHQ72.exifOrientationPolicy, options3.outMimeType)) {
                C1804cWbN6pumKk cwbn6pumkk = new C1804cWbN6pumKk(new C3083OyIbF7L6XB(new C3244eyd3OXAZgV(OooO0Oo.peek(), 3)));
                int eyd3OXAZgV = cwbn6pumkk.eyd3OXAZgV();
                boolean z3 = eyd3OXAZgV == 2 || eyd3OXAZgV == 7 || eyd3OXAZgV == 4 || eyd3OXAZgV == 5;
                switch (cwbn6pumkk.eyd3OXAZgV()) {
                    case 3:
                    case 4:
                        i2 = 180;
                        break;
                    case 5:
                    case 8:
                        i2 = 270;
                        break;
                    case 6:
                    case 7:
                        i2 = 90;
                        break;
                    default:
                        i2 = 0;
                        break;
                }
                sJowARcXwM = new C3085SJowARcXwM(z3, i2);
            } else {
                sJowARcXwM = C3085SJowARcXwM.HISPj7KHQ7;
            }
            Exception Wja3o2vx622 = oooOO0o.Wja3o2vx62();
            if (Wja3o2vx622 == null) {
                options3.inMutable = false;
                if (hISPj7KHQ72.options.DxDJysLV5r() != null) {
                    options3.inPreferredColorSpace = hISPj7KHQ72.options.DxDJysLV5r();
                }
                options3.inPremultiplied = hISPj7KHQ72.options.OooO0O0();
                Bitmap.Config BsUTWEAMAI = hISPj7KHQ72.options.BsUTWEAMAI();
                if ((sJowARcXwM.Wja3o2vx62() || sJowARcXwM.HISPj7KHQ7() > 0) && (BsUTWEAMAI == null || BsUTWEAMAI == Bitmap.Config.HARDWARE)) {
                    BsUTWEAMAI = Bitmap.Config.ARGB_8888;
                }
                if (hISPj7KHQ72.options.eyd3OXAZgV() && BsUTWEAMAI == Bitmap.Config.ARGB_8888 && C8255OooO0o0.OooO0o(options3.outMimeType, "image/jpeg")) {
                    BsUTWEAMAI = Bitmap.Config.RGB_565;
                }
                Bitmap.Config config = options3.outConfig;
                Bitmap.Config config2 = Bitmap.Config.RGBA_F16;
                if (config == config2 && BsUTWEAMAI != Bitmap.Config.HARDWARE) {
                    BsUTWEAMAI = config2;
                }
                options3.inPreferredConfig = BsUTWEAMAI;
                C3080OooO0o0 Wja3o2vx623 = hISPj7KHQ72.source.Wja3o2vx62();
                if ((Wja3o2vx623 instanceof C3081OooO0oO) && C8255OooO0o0.OooO0o(hISPj7KHQ72.options.OooO0Oo(), C3153cWbN6pumKk.HISPj7KHQ7)) {
                    options3.inSampleSize = 1;
                    options3.inScaled = true;
                    options3.inDensity = ((C3081OooO0oO) Wja3o2vx623).HISPj7KHQ7();
                    options3.inTargetDensity = hISPj7KHQ72.options.R7N8DF4OVS().getResources().getDisplayMetrics().densityDpi;
                    wja3o2vx62 = oooOO0o;
                    z = false;
                } else if (options3.outWidth <= 0 || options3.outHeight <= 0) {
                    wja3o2vx62 = oooOO0o;
                    options3.inSampleSize = 1;
                    z = false;
                    options3.inScaled = false;
                } else {
                    int i4 = C3077OooO0OO.HISPj7KHQ7(sJowARcXwM) ? options3.outHeight : options3.outWidth;
                    int i5 = C3077OooO0OO.HISPj7KHQ7(sJowARcXwM) ? options3.outWidth : options3.outHeight;
                    C3153cWbN6pumKk OooO0Oo2 = hISPj7KHQ72.options.OooO0Oo();
                    Scale OooO0OO = hISPj7KHQ72.options.OooO0OO();
                    C3153cWbN6pumKk cwbn6pumkk2 = C3153cWbN6pumKk.HISPj7KHQ7;
                    int cWbN6pumKk = C8255OooO0o0.OooO0o(OooO0Oo2, cwbn6pumkk2) ? i4 : C3167R7N8DF4OVS.cWbN6pumKk(OooO0Oo2.Wja3o2vx62(), OooO0OO);
                    C3153cWbN6pumKk OooO0Oo3 = hISPj7KHQ72.options.OooO0Oo();
                    int cWbN6pumKk2 = C8255OooO0o0.OooO0o(OooO0Oo3, cwbn6pumkk2) ? i5 : C3167R7N8DF4OVS.cWbN6pumKk(OooO0Oo3.HISPj7KHQ7(), hISPj7KHQ72.options.OooO0OO());
                    Scale OooO0OO2 = hISPj7KHQ72.options.OooO0OO();
                    int highestOneBit = Integer.highestOneBit(i4 / cWbN6pumKk);
                    int highestOneBit2 = Integer.highestOneBit(i5 / cWbN6pumKk2);
                    int[] iArr = C3084R7N8DF4OVS.HISPj7KHQ7;
                    int i6 = iArr[OooO0OO2.ordinal()];
                    if (i6 == 1) {
                        i = Math.min(highestOneBit, highestOneBit2);
                    } else if (i6 == 2) {
                        i = Math.max(highestOneBit, highestOneBit2);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (i < 1) {
                        i = 1;
                    }
                    options3.inSampleSize = i;
                    wja3o2vx62 = oooOO0o;
                    double d2 = (double) i;
                    double d3 = ((double) i5) / d2;
                    double d4 = ((double) cWbN6pumKk) / (((double) i4) / d2);
                    double d5 = ((double) cWbN6pumKk2) / d3;
                    int i7 = iArr[hISPj7KHQ72.options.OooO0OO().ordinal()];
                    if (i7 == 1) {
                        d = Math.max(d4, d5);
                    } else if (i7 == 2) {
                        d = Math.min(d4, d5);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (hISPj7KHQ72.options.Wja3o2vx62() && d > 1.0d) {
                        d = 1.0d;
                    }
                    boolean z4 = !(d == 1.0d);
                    options3.inScaled = z4;
                    if (z4) {
                        if (d > 1.0d) {
                            options3.inDensity = C8275HISPj7KHQ7.OoooO(((double) Integer.MAX_VALUE) / d);
                            options3.inTargetDensity = Integer.MAX_VALUE;
                        } else {
                            options3.inDensity = Integer.MAX_VALUE;
                            options3.inTargetDensity = C8275HISPj7KHQ7.OoooO(((double) Integer.MAX_VALUE) * d);
                        }
                    }
                    z = false;
                }
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(new C3244eyd3OXAZgV(OooO0Oo, 3), (Rect) null, options3);
                    C8255OooO0o0.OooOOo0(OooO0Oo, (Throwable) null);
                    Exception Wja3o2vx624 = wja3o2vx62.Wja3o2vx62();
                    if (Wja3o2vx624 != null) {
                        throw Wja3o2vx624;
                    } else if (decodeStream != null) {
                        decodeStream.setDensity(hISPj7KHQ72.options.R7N8DF4OVS().getResources().getDisplayMetrics().densityDpi);
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(hISPj7KHQ72.options.R7N8DF4OVS().getResources(), C3075OooO00o.HISPj7KHQ7(decodeStream, sJowARcXwM));
                        if (options3.inSampleSize <= 1 && !options3.inScaled) {
                            z2 = z;
                        }
                        return new C3072BsUTWEAMAI(bitmapDrawable, z2);
                    } else {
                        throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.".toString());
                    }
                } catch (Throwable th2) {
                    Throwable th3 = th2;
                    C8255OooO0o0.OooOOo0(OooO0Oo, th);
                    throw th3;
                }
            } else {
                throw Wja3o2vx622;
            }
        } else {
            throw Wja3o2vx62;
        }
    }

    /* JADX WARNING: type inference failed for: r2v4, types: [oOOO0O0O.oO0oo0OO.DxDJysLV5r] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof coil.decode.BitmapFactoryDecoder$decode$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            coil.decode.BitmapFactoryDecoder$decode$1 r0 = (coil.decode.BitmapFactoryDecoder$decode$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            coil.decode.BitmapFactoryDecoder$decode$1 r0 = new coil.decode.BitmapFactoryDecoder$decode$1
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 == r4) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            java.lang.Object r0 = r0.L$0
            oOOO0O0O.oO0oo0OO.DxDJysLV5r r0 = (oOOO0O0O.oO0oo0OO.C8592DxDJysLV5r) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ all -> 0x002e }
            goto L_0x0070
        L_0x002e:
            r7 = move-exception
            goto L_0x007c
        L_0x0030:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0038:
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.oO0oo0OO.DxDJysLV5r r2 = (oOOO0O0O.oO0oo0OO.C8592DxDJysLV5r) r2
            java.lang.Object r4 = r0.L$0
            coil.decode.HISPj7KHQ7 r4 = (coil.decode.HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r7 = r2
            goto L_0x005a
        L_0x0045:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            oOOO0O0O.oO0oo0OO.DxDJysLV5r r7 = r6.parallelismLock
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            kotlinx.coroutines.sync.eyd3OXAZgV r7 = (kotlinx.coroutines.sync.eyd3OXAZgV) r7
            java.lang.Object r2 = r7.HISPj7KHQ7(r0)
            if (r2 != r1) goto L_0x0059
            return r1
        L_0x0059:
            r4 = r6
        L_0x005a:
            coil.decode.BitmapFactoryDecoder$decode$2$1 r2 = new coil.decode.BitmapFactoryDecoder$decode$2$1     // Catch:{ all -> 0x0078 }
            r2.<init>(r4)     // Catch:{ all -> 0x0078 }
            r0.L$0 = r7     // Catch:{ all -> 0x0078 }
            r4 = 0
            r0.L$1 = r4     // Catch:{ all -> 0x0078 }
            r0.label = r3     // Catch:{ all -> 0x0078 }
            java.lang.Object r0 = kotlinx.coroutines.SJowARcXwM.HISPj7KHQ7(r2, r0)     // Catch:{ all -> 0x0078 }
            if (r0 != r1) goto L_0x006d
            return r1
        L_0x006d:
            r5 = r0
            r0 = r7
            r7 = r5
        L_0x0070:
            oOOO0O0O.o00oOO.BsUTWEAMAI r7 = (oOOO0O0O.o00oOO.C3072BsUTWEAMAI) r7     // Catch:{ all -> 0x002e }
            kotlinx.coroutines.sync.eyd3OXAZgV r0 = (kotlinx.coroutines.sync.eyd3OXAZgV) r0
            r0.OooO00o()
            return r7
        L_0x0078:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L_0x007c:
            kotlinx.coroutines.sync.eyd3OXAZgV r0 = (kotlinx.coroutines.sync.eyd3OXAZgV) r0
            r0.OooO00o()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.decode.HISPj7KHQ7.Wja3o2vx62(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
