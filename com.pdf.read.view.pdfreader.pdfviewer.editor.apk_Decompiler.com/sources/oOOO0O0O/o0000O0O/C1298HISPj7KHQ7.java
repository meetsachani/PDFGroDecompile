package oOOO0O0O.o0000o0O;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000o0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1298HISPj7KHQ7 {
    private int end;
    private final Object item;
    private final int start;
    private final String tag;

    public /* synthetic */ C1298HISPj7KHQ7(Object obj, int i, int i2) {
        this("", i, i2, obj);
    }

    public final eyd3OXAZgV HISPj7KHQ7(int i) {
        int i2 = this.end;
        if (i2 != Integer.MIN_VALUE) {
            i = i2;
        }
        if (i != Integer.MIN_VALUE) {
            Object obj = this.item;
            return new eyd3OXAZgV(this.tag, this.start, i, obj);
        }
        throw new IllegalStateException("Item.end should be set first".toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1298HISPj7KHQ7)) {
            return false;
        }
        C1298HISPj7KHQ7 hISPj7KHQ7 = (C1298HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.item, hISPj7KHQ7.item) && this.start == hISPj7KHQ7.start && this.end == hISPj7KHQ7.end && C8255OooO0o0.OooO0o(this.tag, hISPj7KHQ7.tag);
    }

    public final int hashCode() {
        Object obj = this.item;
        return this.tag.hashCode() + C0810OooO0o.Wja3o2vx62(this.end, C0810OooO0o.Wja3o2vx62(this.start, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MutableRange(item=");
        sb.append(this.item);
        sb.append(", start=");
        sb.append(this.start);
        sb.append(", end=");
        sb.append(this.end);
        sb.append(", tag=");
        return OooOOO0.OooO0OO(sb, this.tag, ')');
    }

    public C1298HISPj7KHQ7(String str, int i, int i2, Object obj) {
        C8255OooO0o0.OooOOO0(str, "tag");
        this.item = obj;
        this.start = i;
        this.end = i2;
        this.tag = str;
    }
}
