package oOOO0O0O.o0000o0O;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class eyd3OXAZgV {
    private final int end;
    private final Object item;
    private final int start;
    private final String tag;

    public eyd3OXAZgV(String str, int i, int i2, Object obj) {
        C8255OooO0o0.OooOOO0(str, "tag");
        this.item = obj;
        this.start = i;
        this.end = i2;
        this.tag = str;
        if (i > i2) {
            throw new IllegalArgumentException("Reversed range is not supported".toString());
        }
    }

    public final Object BsUTWEAMAI() {
        return this.item;
    }

    public final int DxDJysLV5r() {
        return this.end;
    }

    public final Object HISPj7KHQ7() {
        return this.item;
    }

    public final int R7N8DF4OVS() {
        return this.start;
    }

    public final int Wja3o2vx62() {
        return this.start;
    }

    public final String cWbN6pumKk() {
        return this.tag;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        return C8255OooO0o0.OooO0o(this.item, eyd3oxazgv.item) && this.start == eyd3oxazgv.start && this.end == eyd3oxazgv.end && C8255OooO0o0.OooO0o(this.tag, eyd3oxazgv.tag);
    }

    public final int eyd3OXAZgV() {
        return this.end;
    }

    public final int hashCode() {
        Object obj = this.item;
        return this.tag.hashCode() + C0810OooO0o.Wja3o2vx62(this.end, C0810OooO0o.Wja3o2vx62(this.start, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Range(item=");
        sb.append(this.item);
        sb.append(", start=");
        sb.append(this.start);
        sb.append(", end=");
        sb.append(this.end);
        sb.append(", tag=");
        return OooOOO0.OooO0OO(sb, this.tag, ')');
    }

    public eyd3OXAZgV(Object obj, int i, int i2) {
        this("", i, i2, obj);
    }
}
