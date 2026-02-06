package oOOO0O0O.o0000OoO;

import android.content.res.Resources;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000OoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1275Wja3o2vx62 {
    private final int id;
    private final Resources.Theme theme;

    public C1275Wja3o2vx62(Resources.Theme theme2, int i) {
        this.theme = theme2;
        this.id = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1275Wja3o2vx62)) {
            return false;
        }
        C1275Wja3o2vx62 wja3o2vx62 = (C1275Wja3o2vx62) obj;
        return C8255OooO0o0.OooO0o(this.theme, wja3o2vx62.theme) && this.id == wja3o2vx62.id;
    }

    public final int hashCode() {
        return Integer.hashCode(this.id) + (this.theme.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key(theme=");
        sb.append(this.theme);
        sb.append(", id=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.id, ')');
    }
}
