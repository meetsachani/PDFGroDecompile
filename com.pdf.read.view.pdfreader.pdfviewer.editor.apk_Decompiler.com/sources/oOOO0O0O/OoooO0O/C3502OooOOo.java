package oOOO0O0O.oOooo0o;

import android.os.Bundle;
import android.os.Parcelable;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOooo0o.OooOOo  reason: case insensitive filesystem */
public final class C3502OooOOo extends C3507OooOo0O {
    private final Class<Parcelable[]> arrayType;

    public C3502OooOOo(Class cls) {
        super(true);
        if (Parcelable.class.isAssignableFrom(cls)) {
            try {
                this.arrayType = Class.forName("[L" + cls.getName() + ';');
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        } else {
            throw new IllegalArgumentException((cls + " does not implement Parcelable.").toString());
        }
    }

    public final Object BsUTWEAMAI(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    public final Object HISPj7KHQ7(Bundle bundle, String str) {
        return (Parcelable[]) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
    }

    public final void R7N8DF4OVS(Bundle bundle, String str, Object obj) {
        Parcelable[] parcelableArr = (Parcelable[]) obj;
        C8255OooO0o0.OooOOO0(str, "key");
        this.arrayType.cast(parcelableArr);
        bundle.putParcelableArray(str, parcelableArr);
    }

    public final boolean SJowARcXwM(Object obj, Object obj2) {
        return C8179OooO0oO.Ooooo0o((Parcelable[]) obj, (Parcelable[]) obj2);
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
        if (!C3502OooOOo.class.equals(obj.getClass())) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.arrayType, ((C3502OooOOo) obj).arrayType);
    }

    public final int hashCode() {
        return this.arrayType.hashCode();
    }
}
