package oOOO0O0O.oO0OooOO;

import oOOO0O0O.oO0OOoOo.C7886HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;

/* renamed from: oOOO0O0O.oO0OooOO.Wja3o2vx62  reason: case insensitive filesystem */
public class C8029Wja3o2vx62 extends C8024DxDJysLV5r {
    public static final String o000o0Oo = "XML-1.00";
    public static final String o000o0o = "HTML-4.01";
    public static final String o000o0o0 = "HTML-3.2";
    public static final String o000o0oO = "OEB-1.00";
    public static final String o000o0oo = "RTF-1.05";
    public static final String o000oOoo = "CSS-1.00";
    public static final String o000oo00 = "CSS-2.00";

    public C8029Wja3o2vx62(String str) {
        OooO0OO(str);
    }

    public void o000O0(String str) {
        OooOo("ListNumbering", str);
    }

    public void o000O00(int i) {
        OooOo0o("ColSpan", i);
    }

    public int o000O000() {
        return OooO0oo("ColSpan", 1);
    }

    public void o000O00O(String[] strArr) {
        OooOo00("Headers", strArr);
    }

    public String o000O0O() {
        return OooO("Scope");
    }

    public void o000O0O0(String str) {
        OooOoOO("Summary", str);
    }

    public void o000O0Oo(int i) {
        OooOo0o("RowSpan", i);
    }

    public String o000O0o() {
        return OooOO0("ListNumbering", "None");
    }

    public void o000OO0O(String str) {
        OooOo("Scope", str);
    }

    public String o000Oo0() {
        return OooOOOo("Summary");
    }

    public String[] o000OoO() {
        return OooO0o0("Headers");
    }

    public int o000Ooo() {
        return OooO0oo("RowSpan", 1);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (OooOOo0("ListNumbering")) {
            sb.append(", ListNumbering=");
            sb.append(o000O0o());
        }
        if (OooOOo0("RowSpan")) {
            sb.append(", RowSpan=");
            sb.append(o000Ooo());
        }
        if (OooOOo0("ColSpan")) {
            sb.append(", ColSpan=");
            sb.append(o000O000());
        }
        if (OooOOo0("Headers")) {
            sb.append(", Headers=");
            sb.append(C7886HISPj7KHQ7.eyd3OXAZgV(o000OoO()));
        }
        if (OooOOo0("Scope")) {
            sb.append(", Scope=");
            sb.append(o000O0O());
        }
        if (OooOOo0("Summary")) {
            sb.append(", Summary=");
            sb.append(o000Oo0());
        }
        return sb.toString();
    }

    public C8029Wja3o2vx62(C9556DxDJysLV5r dxDJysLV5r) {
        super(dxDJysLV5r);
    }
}
