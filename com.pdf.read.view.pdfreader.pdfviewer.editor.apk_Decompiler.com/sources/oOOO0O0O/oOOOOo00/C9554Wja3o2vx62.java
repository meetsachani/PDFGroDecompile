package oOOO0O0O.oOOOoo00;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO00o.eyd3OXAZgV;
import oOOO0O0O.oOOOO0O.C9244HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOOOoo00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9554Wja3o2vx62 {
    @NotNull
    private final eyd3OXAZgV factory;
    @NotNull
    private final C9244HISPj7KHQ7 module;

    public C9554Wja3o2vx62(C9244HISPj7KHQ7 hISPj7KHQ7, eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "module");
        this.module = hISPj7KHQ7;
        this.factory = eyd3oxazgv;
    }

    public final eyd3OXAZgV HISPj7KHQ7() {
        return this.factory;
    }

    public final C9244HISPj7KHQ7 Wja3o2vx62() {
        return this.module;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9554Wja3o2vx62)) {
            return false;
        }
        C9554Wja3o2vx62 wja3o2vx62 = (C9554Wja3o2vx62) obj;
        return C8255OooO0o0.OooO0o(this.module, wja3o2vx62.module) && C8255OooO0o0.OooO0o(this.factory, wja3o2vx62.factory);
    }

    public final int hashCode() {
        return this.factory.hashCode() + (this.module.hashCode() * 31);
    }

    public final String toString() {
        return "KoinDefinition(module=" + this.module + ", factory=" + this.factory + ')';
    }
}
