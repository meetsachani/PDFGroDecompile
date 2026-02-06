package oOOO0O0O.o0O00o0o;

import android.graphics.Bitmap;
import oOOO0O0O.o0O00OO.C3625OooOoO0;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O00o0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3718BsUTWEAMAI implements C3627OooOoo, C3625OooOoO0 {
    private final Bitmap bitmap;
    private final DxDJysLV5r bitmapPool;

    public C3718BsUTWEAMAI(Bitmap bitmap2, DxDJysLV5r dxDJysLV5r) {
        C8368OooOo0o.OooOOo0(bitmap2, "Bitmap must not be null");
        this.bitmap = bitmap2;
        C8368OooOo0o.OooOOo0(dxDJysLV5r, "BitmapPool must not be null");
        this.bitmapPool = dxDJysLV5r;
    }

    public static C3718BsUTWEAMAI Wja3o2vx62(Bitmap bitmap2, DxDJysLV5r dxDJysLV5r) {
        if (bitmap2 == null) {
            return null;
        }
        return new C3718BsUTWEAMAI(bitmap2, dxDJysLV5r);
    }

    public final void HISPj7KHQ7() {
        this.bitmapPool.DxDJysLV5r(this.bitmap);
    }

    public final Class eyd3OXAZgV() {
        return Bitmap.class;
    }

    public final Object get() {
        return this.bitmap;
    }

    public final int getSize() {
        return OooO0o.eyd3OXAZgV(this.bitmap);
    }

    public final void initialize() {
        this.bitmap.prepareToDraw();
    }
}
