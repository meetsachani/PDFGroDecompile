package oOOO0O0O.o00OoOoo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0O;

/* renamed from: oOOO0O0O.o00OoOoo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C2533BsUTWEAMAI {
    public final List DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final boolean Wja3o2vx62;
    public final List eyd3OXAZgV;

    public C2533BsUTWEAMAI(String str, List list, List list2, boolean z) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(list, "columns");
        C8255OooO0o0.OooOOO0(list2, "orders");
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = z;
        this.eyd3OXAZgV = list;
        this.DxDJysLV5r = list2;
        Collection collection = list2;
        boolean isEmpty = collection.isEmpty();
        ArrayList arrayList = collection;
        if (isEmpty) {
            int size = list.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList2.add("ASC");
            }
            arrayList = arrayList2;
        }
        this.DxDJysLV5r = (List) arrayList;
    }

    public final boolean equals(Object obj) {
        C2533BsUTWEAMAI bsUTWEAMAI;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2533BsUTWEAMAI) || this.Wja3o2vx62 != (bsUTWEAMAI = (C2533BsUTWEAMAI) obj).Wja3o2vx62 || !C8255OooO0o0.OooO0o(this.eyd3OXAZgV, bsUTWEAMAI.eyd3OXAZgV) || !C8255OooO0o0.OooO0o(this.DxDJysLV5r, bsUTWEAMAI.DxDJysLV5r)) {
            return false;
        }
        String str = this.HISPj7KHQ7;
        boolean o0ooOOo = C8337OooOOo0.o0ooOOo(str, "index_", false);
        String str2 = bsUTWEAMAI.HISPj7KHQ7;
        return o0ooOOo ? C8337OooOOo0.o0ooOOo(str2, "index_", false) : str.equals(str2);
    }

    public final int hashCode() {
        String str = this.HISPj7KHQ7;
        return this.DxDJysLV5r.hashCode() + C0810OooO0o.BsUTWEAMAI((((C8337OooOOo0.o0ooOOo(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.Wja3o2vx62 ? 1 : 0)) * 31, 31, this.eyd3OXAZgV);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Index {\n            |   name = '");
        sb.append(this.HISPj7KHQ7);
        sb.append("',\n            |   unique = '");
        sb.append(this.Wja3o2vx62);
        sb.append("',\n            |   columns = {");
        OooOO0O.OooooOo(OooOO0.o0000O0O(this.eyd3OXAZgV, ",", (String) null, (String) null, (Function1) null, 62));
        OooOO0O.OooooOo("},");
        Unit unit = Unit.INSTANCE;
        sb.append(unit);
        sb.append("\n            |   orders = {");
        OooOO0O.OooooOo(OooOO0.o0000O0O(this.DxDJysLV5r, ",", (String) null, (String) null, (Function1) null, 62));
        OooOO0O.OooooOo(" }");
        sb.append(unit);
        sb.append("\n            |}\n        ");
        return OooOO0O.OooooOo(OooOO0O.Oooooo(sb.toString()));
    }
}
