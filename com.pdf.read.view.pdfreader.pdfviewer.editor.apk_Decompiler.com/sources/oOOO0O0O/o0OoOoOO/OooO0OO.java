package oOOO0O0O.o0OOOoOo;

import oOOO0O0O.o0OOOo.C4041DxDJysLV5r;
import oOOO0O0O.o0OOOo.C4048cWbN6pumKk;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;

public final class OooO0OO {
    private final C4049eyd3OXAZgV encoding;
    private final C4041DxDJysLV5r event;
    private final C4048cWbN6pumKk transformer;
    private final C4099OooOOOo transportContext;
    private final String transportName;

    public OooO0OO(C4099OooOOOo oooOOOo, String str, C4041DxDJysLV5r dxDJysLV5r, C4048cWbN6pumKk cwbn6pumkk, C4049eyd3OXAZgV eyd3oxazgv) {
        this.transportContext = oooOOOo;
        this.transportName = str;
        this.event = dxDJysLV5r;
        this.transformer = cwbn6pumkk;
        this.encoding = eyd3oxazgv;
    }

    public final String BsUTWEAMAI() {
        return this.transportName;
    }

    public final C4099OooOOOo DxDJysLV5r() {
        return this.transportContext;
    }

    public final C4049eyd3OXAZgV HISPj7KHQ7() {
        return this.encoding;
    }

    public final C4041DxDJysLV5r Wja3o2vx62() {
        return this.event;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OooO0OO)) {
            return false;
        }
        OooO0OO oooO0OO = (OooO0OO) obj;
        return this.transportContext.equals(oooO0OO.transportContext) && this.transportName.equals(oooO0OO.transportName) && this.event.equals(oooO0OO.event) && this.transformer.equals(oooO0OO.transformer) && this.encoding.equals(oooO0OO.encoding);
    }

    public final byte[] eyd3OXAZgV() {
        return (byte[]) this.transformer.apply(this.event.Wja3o2vx62());
    }

    public final int hashCode() {
        return ((((((((this.transportContext.hashCode() ^ 1000003) * 1000003) ^ this.transportName.hashCode()) * 1000003) ^ this.event.hashCode()) * 1000003) ^ this.transformer.hashCode()) * 1000003) ^ this.encoding.hashCode();
    }

    public final String toString() {
        return "SendRequest{transportContext=" + this.transportContext + ", transportName=" + this.transportName + ", event=" + this.event + ", transformer=" + this.transformer + ", encoding=" + this.encoding + "}";
    }
}
