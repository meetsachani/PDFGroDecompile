package oOOO0O0O.oOOOo00;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oOOOOoo.C9448o00Ooo;

/* renamed from: oOOO0O0O.oOOOo00.OooO0O0  reason: case insensitive filesystem */
public final class C5666OooO0O0 {
    private static final Comparator<C5662DxDJysLV5r> REQUEST_INFO_COMPARATOR = new C9448o00Ooo(1);

    public static ArrayList HISPj7KHQ7(List list, List list2) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C5662DxDJysLV5r dxDJysLV5r = (C5662DxDJysLV5r) it2.next();
            String cWbN6pumKk = dxDJysLV5r.cWbN6pumKk();
            if (C7545DxDJysLV5r.HISPj7KHQ7(cWbN6pumKk)) {
                hashMap.put(cWbN6pumKk, dxDJysLV5r);
            } else {
                arrayList.add(dxDJysLV5r);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            C5662DxDJysLV5r dxDJysLV5r2 = (C5662DxDJysLV5r) it3.next();
            String cWbN6pumKk2 = dxDJysLV5r2.cWbN6pumKk();
            if (hashMap.containsKey(cWbN6pumKk2)) {
                C5662DxDJysLV5r dxDJysLV5r3 = (C5662DxDJysLV5r) hashMap.get(cWbN6pumKk2);
                Date BsUTWEAMAI = dxDJysLV5r3.BsUTWEAMAI();
                Date BsUTWEAMAI2 = dxDJysLV5r2.BsUTWEAMAI();
                Date date = BsUTWEAMAI.after(BsUTWEAMAI2) ? BsUTWEAMAI : BsUTWEAMAI2;
                C5687eyd3OXAZgV DxDJysLV5r = dxDJysLV5r3.DxDJysLV5r();
                C5687eyd3OXAZgV DxDJysLV5r2 = dxDJysLV5r2.DxDJysLV5r();
                arrayList2.add(new C5662DxDJysLV5r(dxDJysLV5r3.R7N8DF4OVS(), dxDJysLV5r2.cWbN6pumKk(), dxDJysLV5r2.SJowARcXwM(), dxDJysLV5r2.OooO00o(), date, dxDJysLV5r2.HISPj7KHQ7(), dxDJysLV5r2.eyd3OXAZgV(), DxDJysLV5r.Wja3o2vx62().after(DxDJysLV5r2.Wja3o2vx62()) ? DxDJysLV5r : DxDJysLV5r2, dxDJysLV5r3.Wja3o2vx62()));
                hashMap.remove(cWbN6pumKk2);
            } else {
                arrayList2.add(dxDJysLV5r2);
            }
        }
        Collections.sort(arrayList2, REQUEST_INFO_COMPARATOR);
        return arrayList2;
    }
}
