package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0O.OoooOoO  reason: case insensitive filesystem */
public final class C4184OoooOoO implements C4143OooO0O0 {
    private static final int FIELD_CLIPPING_PROPERTIES = 3;
    private static final int FIELD_LIVE_CONFIGURATION = 1;
    private static final int FIELD_MEDIA_ID = 0;
    private static final int FIELD_MEDIA_METADATA = 2;
    private static final int FIELD_REQUEST_METADATA = 4;
    public static final C3962HISPj7KHQ7 o0000OoO = new C3962HISPj7KHQ7(13);
    public final C4180OoooOO0 o0000OO;
    public final String o0000OO0;
    public final C4179OoooO0O o0000OOO;
    public final C4186Ooooo00 o0000OOo;
    public final C4181OoooOOO o0000Oo;
    public final C4175Oooo0oo o0000Oo0;

    static {
        new C4173Oooo0o0().HISPj7KHQ7();
    }

    public C4184OoooOoO(String str, C4175Oooo0oo oooo0oo, C4180OoooOO0 ooooOO0, C4179OoooO0O ooooO0O, C4186Ooooo00 ooooo00, C4181OoooOOO ooooOOO) {
        this.o0000OO0 = str;
        this.o0000OO = ooooOO0;
        this.o0000OOO = ooooO0O;
        this.o0000OOo = ooooo00;
        this.o0000Oo0 = oooo0oo;
        this.o0000Oo = ooooOOO;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4184OoooOoO)) {
            return false;
        }
        C4184OoooOoO ooooOoO = (C4184OoooOoO) obj;
        return C4650Oooo0o0.HISPj7KHQ7(this.o0000OO0, ooooOoO.o0000OO0) && this.o0000Oo0.equals(ooooOoO.o0000Oo0) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OO, ooooOoO.o0000OO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OOO, ooooOoO.o0000OOO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OOo, ooooOoO.o0000OOo) && C4650Oooo0o0.HISPj7KHQ7(this.o0000Oo, ooooOoO.o0000Oo);
    }

    public final int hashCode() {
        int hashCode = this.o0000OO0.hashCode() * 31;
        C4180OoooOO0 ooooOO0 = this.o0000OO;
        int hashCode2 = ooooOO0 != null ? ooooOO0.hashCode() : 0;
        int hashCode3 = this.o0000OOO.hashCode();
        int hashCode4 = this.o0000Oo0.hashCode();
        return this.o0000Oo.hashCode() + ((this.o0000OOo.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode + hashCode2) * 31)) * 31)) * 31)) * 31);
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(Integer.toString(0, 36), this.o0000OO0);
        bundle.putBundle(Integer.toString(1, 36), this.o0000OOO.toBundle());
        bundle.putBundle(Integer.toString(2, 36), this.o0000OOo.toBundle());
        bundle.putBundle(Integer.toString(3, 36), this.o0000Oo0.toBundle());
        bundle.putBundle(Integer.toString(4, 36), this.o0000Oo.toBundle());
        return bundle;
    }
}
