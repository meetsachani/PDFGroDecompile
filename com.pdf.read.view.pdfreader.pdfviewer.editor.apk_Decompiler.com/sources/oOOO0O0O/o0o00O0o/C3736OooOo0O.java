package oOOO0O0O.o0O00o0o;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import oOOO0O0O.o0O00OO.C3625OooOoO0;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O00o0o.OooOo0O  reason: case insensitive filesystem */
public final class C3736OooOo0O implements C3627OooOoo, C3625OooOoO0 {
    private final C3627OooOoo bitmapResource;
    private final Resources resources;

    public C3736OooOo0O(Resources resources2, C3627OooOoo oooOoo) {
        C8368OooOo0o.OooOOo0(resources2, "Argument must not be null");
        this.resources = resources2;
        C8368OooOo0o.OooOOo0(oooOoo, "Argument must not be null");
        this.bitmapResource = oooOoo;
    }

    public final void HISPj7KHQ7() {
        this.bitmapResource.HISPj7KHQ7();
    }

    public final Class eyd3OXAZgV() {
        return BitmapDrawable.class;
    }

    public final Object get() {
        return new BitmapDrawable(this.resources, (Bitmap) this.bitmapResource.get());
    }

    public final int getSize() {
        return this.bitmapResource.getSize();
    }

    public final void initialize() {
        C3627OooOoo oooOoo = this.bitmapResource;
        if (oooOoo instanceof C3625OooOoO0) {
            ((C3625OooOoO0) oooOoo).initialize();
        }
    }
}
