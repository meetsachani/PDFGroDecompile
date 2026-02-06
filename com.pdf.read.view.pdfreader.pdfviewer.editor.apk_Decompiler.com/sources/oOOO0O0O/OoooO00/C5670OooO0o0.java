package oOOO0O0O.oOOOo00;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO00ooO0.C7544HISPj7KHQ7;
import oOOO0O0O.oOOOOoo.o0000;
import oOOO0O0O.oOOOOooO.C9538o0ooOO0;
import oOOO0O0O.oOOOOooo.C9547SJowARcXwM;
import oOOO0O0O.oOo000Oo.C9738HISPj7KHQ7;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;

/* renamed from: oOOO0O0O.oOOOo00.OooO0o0  reason: case insensitive filesystem */
public final class C5670OooO0o0 extends C9741cWbN6pumKk {
    public final /* synthetic */ C5669OooO0o HISPj7KHQ7;
    public final /* synthetic */ C9741cWbN6pumKk Wja3o2vx62;
    public final /* synthetic */ C9538o0ooOO0 eyd3OXAZgV;

    public C5670OooO0o0(C5669OooO0o oooO0o, C9538o0ooOO0 o0oooo0, C9547SJowARcXwM sJowARcXwM) {
        this.HISPj7KHQ7 = oooO0o;
        this.eyd3OXAZgV = o0oooo0;
        this.Wja3o2vx62 = sJowARcXwM;
    }

    public final void HISPj7KHQ7(C9738HISPj7KHQ7 hISPj7KHQ7) {
        this.Wja3o2vx62.HISPj7KHQ7(hISPj7KHQ7);
    }

    public final void Wja3o2vx62(Object obj) {
        ArrayList arrayList;
        List list = (List) obj;
        boolean OooO0O0 = this.eyd3OXAZgV.OooO0O0();
        C5669OooO0o oooO0o = this.HISPj7KHQ7;
        oooO0o.getClass();
        if (!OooO0O0) {
            if (list == null) {
                list = new ArrayList(0);
            } else {
                ArrayList arrayList2 = new ArrayList(list.size());
                for (Object next : list) {
                    if (!((C5662DxDJysLV5r) next).OyIbF7L6XB()) {
                        arrayList2.add(next);
                    }
                }
                list = arrayList2;
            }
        }
        C7544HISPj7KHQ7 HISPj7KHQ72 = oooO0o.mapper;
        List<Object> list2 = list;
        if (list2 == null) {
            arrayList = new ArrayList(0);
        } else {
            ArrayList arrayList3 = new ArrayList(list2.size());
            for (Object apply : list2) {
                arrayList3.add(HISPj7KHQ72.apply(apply));
            }
            arrayList = arrayList3;
        }
        ((o0000) oooO0o.cache).Wja3o2vx62(arrayList, "request_list_items");
        this.Wja3o2vx62.Wja3o2vx62(arrayList);
    }
}
