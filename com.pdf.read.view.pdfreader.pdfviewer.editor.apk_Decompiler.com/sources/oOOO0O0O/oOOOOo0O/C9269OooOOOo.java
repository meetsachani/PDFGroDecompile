package oOOO0O0O.oOOOOo0o;

import java.lang.reflect.Array;

/* renamed from: oOOO0O0O.oOOOOo0o.OooOOOo  reason: case insensitive filesystem */
public final class C9269OooOOOo extends Oooo000 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Oooo000 Wja3o2vx62;

    public /* synthetic */ C9269OooOOOo(Oooo000 oooo000, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = oooo000;
    }

    public final void HISPj7KHQ7(C9287Oooo0OO oooo0OO, Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                Iterable<Object> iterable = (Iterable) obj;
                if (iterable != null) {
                    for (Object HISPj7KHQ72 : iterable) {
                        this.Wja3o2vx62.HISPj7KHQ7(oooo0OO, HISPj7KHQ72);
                    }
                    return;
                }
                return;
            default:
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i = 0; i < length; i++) {
                        this.Wja3o2vx62.HISPj7KHQ7(oooo0OO, Array.get(obj, i));
                    }
                    return;
                }
                return;
        }
    }
}
