package com.moloco.sdk.internal.ortb;

import com.moloco.sdk.internal.ortb.model.C6879OooOoO0;
import com.moloco.sdk.internal.ortb.model.OooO00o;
import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Regex;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class eyd3OXAZgV {
    public static final Regex HISPj7KHQ7 = new Regex("\\$\\{AUCTION_PRICE\\}");

    public static final OooO00o HISPj7KHQ7(OooO00o oooO00o) {
        String str;
        C8255OooO0o0.OooOOO0(oooO00o, "<this>");
        List<C6879OooOoO0> list = oooO00o.HISPj7KHQ7;
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(list, 10));
        for (C6879OooOoO0 oooOoO0 : list) {
            List<R7N8DF4OVS> list2 = oooOoO0.HISPj7KHQ7;
            ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(list2, 10));
            for (R7N8DF4OVS r7n8df4ovs : list2) {
                float f = r7n8df4ovs.Wja3o2vx62;
                Float valueOf = Float.valueOf(f);
                String str2 = r7n8df4ovs.HISPj7KHQ7;
                C8255OooO0o0.OooOOO0(str2, "<this>");
                String f2 = valueOf.toString();
                String str3 = "";
                if (f2 == null) {
                    f2 = str3;
                }
                Regex regex = HISPj7KHQ7;
                String replace = regex.replace((CharSequence) str2, f2);
                String str4 = r7n8df4ovs.eyd3OXAZgV;
                if (str4 != null) {
                    String f3 = Float.valueOf(f).toString();
                    if (f3 != null) {
                        str3 = f3;
                    }
                    str = regex.replace((CharSequence) str4, str3);
                } else {
                    str = null;
                }
                arrayList2.add(new R7N8DF4OVS(replace, f, str, r7n8df4ovs.DxDJysLV5r));
            }
            arrayList.add(new C6879OooOoO0(arrayList2));
        }
        return new OooO00o(arrayList);
    }
}
