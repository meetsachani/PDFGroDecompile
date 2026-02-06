package oOOO0O0O.o0oO0O0o;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import oOOO0O0O.o0O00O0.HISPj7KHQ7;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0O00OOO.OooO0O0;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0oO0O0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4802DxDJysLV5r implements HISPj7KHQ7 {
    @Nullable
    private final Wja3o2vx62 arrayPool;
    private final DxDJysLV5r bitmapPool;

    public C4802DxDJysLV5r(DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62) {
        this.bitmapPool = dxDJysLV5r;
        this.arrayPool = wja3o2vx62;
    }

    public final void BsUTWEAMAI(byte[] bArr) {
        Wja3o2vx62 wja3o2vx62 = this.arrayPool;
        if (wja3o2vx62 != null) {
            ((OooO0O0) wja3o2vx62).SJowARcXwM(bArr);
        }
    }

    public final void DxDJysLV5r(Bitmap bitmap) {
        this.bitmapPool.DxDJysLV5r(bitmap);
    }

    public final Bitmap HISPj7KHQ7(int i, int i2, Bitmap.Config config) {
        return this.bitmapPool.OooO0O0(i, i2, config);
    }

    public final void R7N8DF4OVS(int[] iArr) {
        Wja3o2vx62 wja3o2vx62 = this.arrayPool;
        if (wja3o2vx62 != null) {
            ((OooO0O0) wja3o2vx62).SJowARcXwM(iArr);
        }
    }

    public final byte[] Wja3o2vx62(int i) {
        Wja3o2vx62 wja3o2vx62 = this.arrayPool;
        if (wja3o2vx62 == null) {
            return new byte[i];
        }
        return (byte[]) ((OooO0O0) wja3o2vx62).eyd3OXAZgV(byte[].class, i);
    }

    public final int[] eyd3OXAZgV(int i) {
        Wja3o2vx62 wja3o2vx62 = this.arrayPool;
        if (wja3o2vx62 == null) {
            return new int[i];
        }
        return (int[]) ((OooO0O0) wja3o2vx62).eyd3OXAZgV(int[].class, i);
    }
}
