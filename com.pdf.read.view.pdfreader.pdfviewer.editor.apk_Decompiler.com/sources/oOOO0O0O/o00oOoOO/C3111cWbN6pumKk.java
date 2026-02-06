package oOOO0O0O.o00oOOOO;

import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOOOO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3111cWbN6pumKk extends C3109SJowARcXwM {
    private final DataSource dataSource;
    private final Drawable drawable;
    private final boolean isSampled;

    public C3111cWbN6pumKk(Drawable drawable2, boolean z, DataSource dataSource2) {
        this.drawable = drawable2;
        this.isSampled = z;
        this.dataSource = dataSource2;
    }

    public final DataSource HISPj7KHQ7() {
        return this.dataSource;
    }

    public final Drawable Wja3o2vx62() {
        return this.drawable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3111cWbN6pumKk) {
            C3111cWbN6pumKk cwbn6pumkk = (C3111cWbN6pumKk) obj;
            return C8255OooO0o0.OooO0o(this.drawable, cwbn6pumkk.drawable) && this.isSampled == cwbn6pumkk.isSampled && this.dataSource == cwbn6pumkk.dataSource;
        }
    }

    public final boolean eyd3OXAZgV() {
        return this.isSampled;
    }

    public final int hashCode() {
        return this.dataSource.hashCode() + C0810OooO0o.R7N8DF4OVS(this.drawable.hashCode() * 31, 31, this.isSampled);
    }
}
