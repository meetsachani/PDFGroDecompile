package oOOO0O0O.oO0OooOO;

import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;

/* renamed from: oOOO0O0O.oO0OooOO.R7N8DF4OVS  reason: case insensitive filesystem */
public class C8027R7N8DF4OVS extends C8030cWbN6pumKk {
    private static final String CHECKED = "checked";
    private static final String DESC = "Desc";
    private static final String ROLE = "Role";
    public static final String o0000OO = "PrintField";
    public static final String o0000OOO = "rb";
    public static final String o0000OOo = "cb";
    public static final String o0000Oo = "tv";
    public static final String o0000Oo0 = "pb";
    public static final String o0000OoO = "on";
    public static final String o0000o0 = "off";
    public static final String o0000o0O = "neutral";

    public C8027R7N8DF4OVS() {
        OooO0OO(o0000OO);
    }

    public String OooOoo() {
        return OooOO0(CHECKED, o0000o0);
    }

    public String OooOoo0() {
        return OooOOOo(DESC);
    }

    public String OooOooO() {
        return OooO(ROLE);
    }

    public void OooOooo(String str) {
        OooOoOO(DESC, str);
    }

    public void Oooo000(String str) {
        OooOo(CHECKED, str);
    }

    public void Oooo00O(String str) {
        OooOo(ROLE, str);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (OooOOo0(ROLE)) {
            sb.append(", Role=");
            sb.append(OooOooO());
        }
        if (OooOOo0(CHECKED)) {
            sb.append(", Checked=");
            sb.append(OooOoo());
        }
        if (OooOOo0(DESC)) {
            sb.append(", Desc=");
            sb.append(OooOoo0());
        }
        return sb.toString();
    }

    public C8027R7N8DF4OVS(C9556DxDJysLV5r dxDJysLV5r) {
        super(dxDJysLV5r);
    }
}
