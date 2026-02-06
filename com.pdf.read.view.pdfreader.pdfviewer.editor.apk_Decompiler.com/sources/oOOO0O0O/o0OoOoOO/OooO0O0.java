package oOOO0O0O.o0OOOoOo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOOo.C4041DxDJysLV5r;
import oOOO0O0O.o0OOOo.C4042HISPj7KHQ7;
import oOOO0O0O.o0OOOo.C4048cWbN6pumKk;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;

public final class OooO0O0 {
    private C4049eyd3OXAZgV encoding;
    private C4041DxDJysLV5r event;
    private C4048cWbN6pumKk transformer;
    private C4099OooOOOo transportContext;
    private String transportName;

    public final void BsUTWEAMAI(C4099OooOOOo oooOOOo) {
        if (oooOOOo != null) {
            this.transportContext = oooOOOo;
            return;
        }
        throw new NullPointerException("Null transportContext");
    }

    public final void DxDJysLV5r(C4048cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk != null) {
            this.transformer = cwbn6pumkk;
            return;
        }
        throw new NullPointerException("Null transformer");
    }

    public final OooO0OO HISPj7KHQ7() {
        String str = this.transportContext == null ? " transportContext" : "";
        if (this.transportName == null) {
            str = str.concat(" transportName");
        }
        if (this.event == null) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(str, " event");
        }
        if (this.transformer == null) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(str, " transformer");
        }
        if (this.encoding == null) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(str, " encoding");
        }
        if (str.isEmpty()) {
            return new OooO0OO(this.transportContext, this.transportName, this.event, this.transformer, this.encoding);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public final void R7N8DF4OVS(String str) {
        if (str != null) {
            this.transportName = str;
            return;
        }
        throw new NullPointerException("Null transportName");
    }

    public final void Wja3o2vx62(C4049eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv != null) {
            this.encoding = eyd3oxazgv;
            return;
        }
        throw new NullPointerException("Null encoding");
    }

    public final void eyd3OXAZgV(C4042HISPj7KHQ7 hISPj7KHQ7) {
        this.event = hISPj7KHQ7;
    }
}
