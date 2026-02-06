package oOOO0O0O.o0OOo0O;

import android.net.Uri;
import android.os.Bundle;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0O.OoooOOO  reason: case insensitive filesystem */
public final class C4181OoooOOO implements C4143OooO0O0 {
    private static final int FIELD_EXTRAS = 2;
    private static final int FIELD_MEDIA_URI = 0;
    private static final int FIELD_SEARCH_QUERY = 1;
    public static final C4181OoooOOO o0000OOo = new C4181OoooOOO(new Object());
    public static final C3962HISPj7KHQ7 o0000Oo0 = new C3962HISPj7KHQ7(16);
    public final String o0000OO;
    public final Uri o0000OO0;
    public final Bundle o0000OOO;

    public C4181OoooOOO(o000oOoO o000oooo) {
        this.o0000OO0 = o000oooo.mediaUri;
        this.o0000OO = o000oooo.searchQuery;
        this.o0000OOO = o000oooo.extras;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4181OoooOOO)) {
            return false;
        }
        C4181OoooOOO ooooOOO = (C4181OoooOOO) obj;
        return C4650Oooo0o0.HISPj7KHQ7(this.o0000OO0, ooooOOO.o0000OO0) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OO, ooooOOO.o0000OO);
    }

    public final int hashCode() {
        int i = 0;
        Uri uri = this.o0000OO0;
        int hashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        String str = this.o0000OO;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        Uri uri = this.o0000OO0;
        if (uri != null) {
            bundle.putParcelable(Integer.toString(0, 36), uri);
        }
        String str = this.o0000OO;
        if (str != null) {
            bundle.putString(Integer.toString(1, 36), str);
        }
        Bundle bundle2 = this.o0000OOO;
        if (bundle2 != null) {
            bundle.putBundle(Integer.toString(2, 36), bundle2);
        }
        return bundle;
    }
}
