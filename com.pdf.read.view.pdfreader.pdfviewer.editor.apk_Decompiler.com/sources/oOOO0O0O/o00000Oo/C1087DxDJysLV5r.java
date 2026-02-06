package oOOO0O0O.o00000Oo;

import android.graphics.Bitmap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00000Oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1087DxDJysLV5r implements C1096OooOOo0 {
    private final Bitmap bitmap;

    public C1087DxDJysLV5r(Bitmap bitmap2) {
        C8255OooO0o0.OooOOO0(bitmap2, "bitmap");
        this.bitmap = bitmap2;
    }

    public final void BsUTWEAMAI() {
        this.bitmap.prepareToDraw();
    }

    public final int DxDJysLV5r() {
        return this.bitmap.getWidth();
    }

    public final Bitmap HISPj7KHQ7() {
        return this.bitmap;
    }

    public final int Wja3o2vx62() {
        Bitmap.Config config = this.bitmap.getConfig();
        C8255OooO0o0.OooOO0o(config, "bitmap.config");
        return config == Bitmap.Config.ALPHA_8 ? C1095OooOOo.Alpha8 : config == Bitmap.Config.RGB_565 ? C1095OooOOo.Rgb565 : config == Bitmap.Config.ARGB_4444 ? C1095OooOOo.Argb8888 : config == Bitmap.Config.RGBA_F16 ? C1095OooOOo.F16 : config == Bitmap.Config.HARDWARE ? C1095OooOOo.Gpu : C1095OooOOo.Argb8888;
    }

    public final int eyd3OXAZgV() {
        return this.bitmap.getHeight();
    }
}
