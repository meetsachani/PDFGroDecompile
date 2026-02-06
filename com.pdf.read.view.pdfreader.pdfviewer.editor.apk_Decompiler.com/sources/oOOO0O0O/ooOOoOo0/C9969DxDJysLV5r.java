package oOOO0O0O.ooOOOoo0;

import com.ironsource.qt;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.ooOOOoo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C9969DxDJysLV5r {
    @NotNull
    private final C9764HISPj7KHQ7 expectedType;
    @NotNull
    private final Object response;

    public C9969DxDJysLV5r(C9764HISPj7KHQ7 hISPj7KHQ7, Object obj) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "expectedType");
        C8255OooO0o0.OooOOO0(obj, qt.n);
        this.expectedType = hISPj7KHQ7;
        this.response = obj;
    }

    public final C9764HISPj7KHQ7 HISPj7KHQ7() {
        return this.expectedType;
    }

    public final Object Wja3o2vx62() {
        return this.response;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9969DxDJysLV5r)) {
            return false;
        }
        C9969DxDJysLV5r dxDJysLV5r = (C9969DxDJysLV5r) obj;
        return C8255OooO0o0.OooO0o(this.expectedType, dxDJysLV5r.expectedType) && C8255OooO0o0.OooO0o(this.response, dxDJysLV5r.response);
    }

    public final Object eyd3OXAZgV() {
        return this.response;
    }

    public final int hashCode() {
        return this.response.hashCode() + (this.expectedType.hashCode() * 31);
    }

    public final String toString() {
        return "HttpResponseContainer(expectedType=" + this.expectedType + ", response=" + this.response + ')';
    }
}
