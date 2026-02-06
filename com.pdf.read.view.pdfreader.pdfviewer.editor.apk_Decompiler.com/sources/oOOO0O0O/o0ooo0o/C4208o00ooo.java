package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import java.util.ArrayList;
import oOOO0O0O.o0Oo0Oo.C4628OooO0o0;

/* renamed from: oOOO0O0O.o0OOo0O.o00ooo  reason: case insensitive filesystem */
public final class C4208o00ooo implements C4143OooO0O0 {
    private static final int FIELD_COMMANDS = 0;
    /* access modifiers changed from: private */
    public final C4628OooO0o0 flags;

    static {
        new C4206o00o0O().BsUTWEAMAI();
    }

    public C4208o00ooo(C4628OooO0o0 oooO0o0) {
        this.flags = oooO0o0;
    }

    public final boolean Wja3o2vx62(int i) {
        return this.flags.HISPj7KHQ7(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4208o00ooo)) {
            return false;
        }
        return this.flags.equals(((C4208o00ooo) obj).flags);
    }

    public final int hashCode() {
        return this.flags.hashCode();
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.flags.DxDJysLV5r(); i++) {
            arrayList.add(Integer.valueOf(this.flags.eyd3OXAZgV(i)));
        }
        bundle.putIntegerArrayList(Integer.toString(0, 36), arrayList);
        return bundle;
    }
}
