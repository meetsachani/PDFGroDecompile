package oOOO0O0O.o00oOoOO;

import android.content.Context;
import android.graphics.drawable.Drawable;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB;
import oOOO0O0O.o00oOo0O.C3142Wja3o2vx62;
import oOOO0O0O.o00oOo0o.C3146DxDJysLV5r;

/* renamed from: oOOO0O0O.o00oOoOO.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C3159DxDJysLV5r {
    private static final C3142Wja3o2vx62 DEFAULT_REQUEST_OPTIONS = new C3142Wja3o2vx62();

    public static final boolean HISPj7KHQ7(C3139OyIbF7L6XB oyIbF7L6XB) {
        int i = C3171eyd3OXAZgV.HISPj7KHQ7[oyIbF7L6XB.OooOoO0().ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            } else if (oyIbF7L6XB.OooO0oo().OooO0Oo() != null || !(oyIbF7L6XB.OooOoo0() instanceof C3146DxDJysLV5r)) {
                return false;
            }
        }
        return true;
    }

    public static final C3142Wja3o2vx62 Wja3o2vx62() {
        return DEFAULT_REQUEST_OPTIONS;
    }

    public static final Drawable eyd3OXAZgV(C3139OyIbF7L6XB oyIbF7L6XB, Drawable drawable, Integer num, Drawable drawable2) {
        if (drawable != null) {
            return drawable;
        }
        if (num == null) {
            return drawable2;
        }
        if (num.intValue() == 0) {
            return null;
        }
        Context OooO0OO = oyIbF7L6XB.OooO0OO();
        int intValue = num.intValue();
        Drawable OooOoo0 = Wja3o2vx62.OooOoo0(OooO0OO, intValue);
        if (OooOoo0 != null) {
            return OooOoo0;
        }
        throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(intValue, "Invalid resource ID: ").toString());
    }
}
