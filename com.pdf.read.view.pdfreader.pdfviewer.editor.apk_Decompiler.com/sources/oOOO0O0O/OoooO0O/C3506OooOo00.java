package oOOO0O0O.oOooo0o;

import android.os.Bundle;
import java.io.Serializable;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOooo0o.OooOo00  reason: case insensitive filesystem */
public final class C3506OooOo00 extends C3507OooOo0O {
    private final Class<Serializable[]> arrayType;

    public C3506OooOo00(Class cls) {
        super(true);
        if (Serializable.class.isAssignableFrom(cls)) {
            try {
                this.arrayType = Class.forName("[L" + cls.getName() + ';');
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        } else {
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
    }

    public final Object BsUTWEAMAI(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    public final Object HISPj7KHQ7(Bundle bundle, String str) {
        return (Serializable[]) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, java.io.Serializable[], java.io.Serializable] */
    public final void R7N8DF4OVS(Bundle bundle, String str, Object obj) {
        ? r4 = (Serializable[]) obj;
        C8255OooO0o0.OooOOO0(str, "key");
        this.arrayType.cast(r4);
        bundle.putSerializable(str, r4);
    }

    public final boolean SJowARcXwM(Object obj, Object obj2) {
        return C8179OooO0oO.Ooooo0o((Serializable[]) obj, (Serializable[]) obj2);
    }

    public final String Wja3o2vx62() {
        return this.arrayType.getName();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!C3506OooOo00.class.equals(obj.getClass())) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.arrayType, ((C3506OooOo00) obj).arrayType);
    }

    public final int hashCode() {
        return this.arrayType.hashCode();
    }
}
