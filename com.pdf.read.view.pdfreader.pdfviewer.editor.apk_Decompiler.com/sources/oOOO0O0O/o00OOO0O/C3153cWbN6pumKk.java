package oOOO0O0O.o00oOo0o;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOo0o.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3153cWbN6pumKk {
    public static final C3153cWbN6pumKk HISPj7KHQ7;
    private final C3154eyd3OXAZgV height;
    private final C3154eyd3OXAZgV width;

    static {
        C3152Wja3o2vx62 wja3o2vx62 = C3152Wja3o2vx62.HISPj7KHQ7;
        HISPj7KHQ7 = new C3153cWbN6pumKk(wja3o2vx62, wja3o2vx62);
    }

    public C3153cWbN6pumKk(C3154eyd3OXAZgV eyd3oxazgv, C3154eyd3OXAZgV eyd3oxazgv2) {
        this.width = eyd3oxazgv;
        this.height = eyd3oxazgv2;
    }

    public final C3154eyd3OXAZgV HISPj7KHQ7() {
        return this.height;
    }

    public final C3154eyd3OXAZgV Wja3o2vx62() {
        return this.width;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3153cWbN6pumKk)) {
            return false;
        }
        C3153cWbN6pumKk cwbn6pumkk = (C3153cWbN6pumKk) obj;
        return C8255OooO0o0.OooO0o(this.width, cwbn6pumkk.width) && C8255OooO0o0.OooO0o(this.height, cwbn6pumkk.height);
    }

    public final int hashCode() {
        return this.height.hashCode() + (this.width.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.width + ", height=" + this.height + ')';
    }
}
