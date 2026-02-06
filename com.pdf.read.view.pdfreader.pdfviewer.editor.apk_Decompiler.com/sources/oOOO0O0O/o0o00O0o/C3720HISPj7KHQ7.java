package oOOO0O0O.o0O00o0o;

import android.content.res.Resources;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0OoO00O.C4729OyIbF7L6XB;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00o0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3720HISPj7KHQ7 implements C4729OyIbF7L6XB {
    private final C4729OyIbF7L6XB decoder;
    private final Resources resources;

    public C3720HISPj7KHQ7(Resources resources2, C4729OyIbF7L6XB oyIbF7L6XB) {
        this.resources = resources2;
        this.decoder = oyIbF7L6XB;
    }

    public final C3627OooOoo HISPj7KHQ7(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        C3627OooOoo HISPj7KHQ7 = this.decoder.HISPj7KHQ7(obj, i, i2, sJowARcXwM);
        Resources resources2 = this.resources;
        if (HISPj7KHQ7 == null) {
            return null;
        }
        return new C3736OooOo0O(resources2, HISPj7KHQ7);
    }

    public final boolean Wja3o2vx62(Object obj, C4731SJowARcXwM sJowARcXwM) {
        return this.decoder.Wja3o2vx62(obj, sJowARcXwM);
    }
}
