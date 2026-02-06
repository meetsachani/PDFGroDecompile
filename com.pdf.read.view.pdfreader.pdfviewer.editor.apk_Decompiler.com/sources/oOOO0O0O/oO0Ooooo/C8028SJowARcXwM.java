package oOOO0O0O.oO0OooOO;

import oOOO0O0O.oO0OOoOo.C7886HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;

/* renamed from: oOOO0O0O.oO0OooOO.SJowARcXwM  reason: case insensitive filesystem */
public class C8028SJowARcXwM extends C8030cWbN6pumKk {
    public static final String o0000OO = "Table";
    protected static final String o0000OOO = "RowSpan";
    protected static final String o0000OOo = "ColSpan";
    protected static final String o0000Oo = "Scope";
    protected static final String o0000Oo0 = "Headers";
    protected static final String o0000OoO = "Summary";
    public static final String o0000o0 = "Both";
    public static final String o0000o0O = "Column";
    public static final String o0000o0o = "Row";

    public C8028SJowARcXwM() {
        OooO0OO("Table");
    }

    public String[] OooOoo() {
        return OooO0o0(o0000Oo0);
    }

    public int OooOoo0() {
        return OooO0oo(o0000OOo, 1);
    }

    public int OooOooO() {
        return OooO0oo(o0000OOO, 1);
    }

    public String OooOooo() {
        return OooO(o0000Oo);
    }

    public void Oooo0(int i) {
        OooOo0o(o0000OOO, i);
    }

    public String Oooo000() {
        return OooOOOo(o0000OoO);
    }

    public void Oooo00O(int i) {
        OooOo0o(o0000OOo, i);
    }

    public void Oooo00o(String[] strArr) {
        OooOo00(o0000Oo0, strArr);
    }

    public void Oooo0O0(String str) {
        OooOo(o0000Oo, str);
    }

    public void Oooo0OO(String str) {
        OooOoOO(o0000OoO, str);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (OooOOo0(o0000OOO)) {
            sb.append(", RowSpan=");
            sb.append(OooOooO());
        }
        if (OooOOo0(o0000OOo)) {
            sb.append(", ColSpan=");
            sb.append(OooOoo0());
        }
        if (OooOOo0(o0000Oo0)) {
            sb.append(", Headers=");
            sb.append(C7886HISPj7KHQ7.eyd3OXAZgV(OooOoo()));
        }
        if (OooOOo0(o0000Oo)) {
            sb.append(", Scope=");
            sb.append(OooOooo());
        }
        if (OooOOo0(o0000OoO)) {
            sb.append(", Summary=");
            sb.append(Oooo000());
        }
        return sb.toString();
    }

    public C8028SJowARcXwM(C9556DxDJysLV5r dxDJysLV5r) {
        super(dxDJysLV5r);
    }
}
