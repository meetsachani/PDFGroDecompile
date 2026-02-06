package oOOO0O0O.oOooo0o;

import android.os.Bundle;
import java.io.Serializable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOooo0o.OooOo0  reason: case insensitive filesystem */
public class C3505OooOo0 extends C3507OooOo0O {
    private final Class<Serializable> type;

    public C3505OooOo0(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        } else if (true ^ cls.isEnum()) {
            this.type = cls;
        } else {
            throw new IllegalArgumentException((cls + " is an Enum. You should use EnumType instead.").toString());
        }
    }

    public final Object HISPj7KHQ7(Bundle bundle, String str) {
        return (Serializable) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
    }

    /* renamed from: OyIbF7L6XB */
    public Serializable BsUTWEAMAI(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        throw new UnsupportedOperationException("Serializables don't support default values.");
    }

    public final void R7N8DF4OVS(Bundle bundle, String str, Object obj) {
        Serializable serializable = (Serializable) obj;
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(serializable, "value");
        this.type.cast(serializable);
        bundle.putSerializable(str, serializable);
    }

    public String Wja3o2vx62() {
        return this.type.getName();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3505OooOo0)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.type, ((C3505OooOo0) obj).type);
    }

    public final int hashCode() {
        return this.type.hashCode();
    }

    public C3505OooOo0(Class cls, int i) {
        super(false);
        if (Serializable.class.isAssignableFrom(cls)) {
            this.type = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
    }
}
