package oOOO0O0O.oOooo0o;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOooo0o.OooOOoo  reason: case insensitive filesystem */
public final class C3504OooOOoo extends C3507OooOo0O {
    private final Class<Object> type;

    public C3504OooOOoo(Class cls) {
        super(true);
        if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
            this.type = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " does not implement Parcelable or Serializable.").toString());
    }

    public final Object BsUTWEAMAI(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        throw new UnsupportedOperationException("Parcelables don't support default values.");
    }

    public final Object HISPj7KHQ7(Bundle bundle, String str) {
        return C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
    }

    public final void R7N8DF4OVS(Bundle bundle, String str, Object obj) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.type.cast(obj);
        if (obj == null || (obj instanceof Parcelable)) {
            bundle.putParcelable(str, (Parcelable) obj);
        } else if (obj instanceof Serializable) {
            bundle.putSerializable(str, (Serializable) obj);
        }
    }

    public final String Wja3o2vx62() {
        return this.type.getName();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!C3504OooOOoo.class.equals(obj.getClass())) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.type, ((C3504OooOOoo) obj).type);
    }

    public final int hashCode() {
        return this.type.hashCode();
    }
}
