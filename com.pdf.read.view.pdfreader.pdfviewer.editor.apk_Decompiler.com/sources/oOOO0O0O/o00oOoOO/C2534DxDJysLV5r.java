package oOOO0O0O.o00OoOoo;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0O;

/* renamed from: oOOO0O0O.o00OoOoo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2534DxDJysLV5r {
    public final List BsUTWEAMAI;
    public final List DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final String eyd3OXAZgV;

    public C2534DxDJysLV5r(String str, String str2, String str3, List list, List list2) {
        C8255OooO0o0.OooOOO0(str, "referenceTable");
        C8255OooO0o0.OooOOO0(str2, "onDelete");
        C8255OooO0o0.OooOOO0(str3, "onUpdate");
        C8255OooO0o0.OooOOO0(list, "columnNames");
        C8255OooO0o0.OooOOO0(list2, "referenceColumnNames");
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
        this.eyd3OXAZgV = str3;
        this.DxDJysLV5r = list;
        this.BsUTWEAMAI = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2534DxDJysLV5r) {
            C2534DxDJysLV5r dxDJysLV5r = (C2534DxDJysLV5r) obj;
            if (C8255OooO0o0.OooO0o(this.HISPj7KHQ7, dxDJysLV5r.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, dxDJysLV5r.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, dxDJysLV5r.eyd3OXAZgV) && C8255OooO0o0.OooO0o(this.DxDJysLV5r, dxDJysLV5r.DxDJysLV5r)) {
                return C8255OooO0o0.OooO0o(this.BsUTWEAMAI, dxDJysLV5r.BsUTWEAMAI);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.BsUTWEAMAI.hashCode() + C0810OooO0o.BsUTWEAMAI(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.HISPj7KHQ7.hashCode() * 31, 31, this.Wja3o2vx62), 31, this.eyd3OXAZgV), 31, this.DxDJysLV5r);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |ForeignKey {\n            |   referenceTable = '");
        sb.append(this.HISPj7KHQ7);
        sb.append("',\n            |   onDelete = '");
        sb.append(this.Wja3o2vx62);
        sb.append("',\n            |   onUpdate = '");
        sb.append(this.eyd3OXAZgV);
        sb.append("',\n            |   columnNames = {");
        OooOO0O.OooooOo(OooOO0.o0000O0O(OooOO0.o0000o0O(this.DxDJysLV5r), ",", (String) null, (String) null, (Function1) null, 62));
        OooOO0O.OooooOo("},");
        Unit unit = Unit.INSTANCE;
        sb.append(unit);
        sb.append("\n            |   referenceColumnNames = {");
        OooOO0O.OooooOo(OooOO0.o0000O0O(OooOO0.o0000o0O(this.BsUTWEAMAI), ",", (String) null, (String) null, (Function1) null, 62));
        OooOO0O.OooooOo(" }");
        sb.append(unit);
        sb.append("\n            |}\n        ");
        return OooOO0O.OooooOo(OooOO0O.Oooooo(sb.toString()));
    }
}
