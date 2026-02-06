package oOOO0O0O.ooooO000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class OooOOO implements Iterable {
    private final List all;
    private final Map table = new HashMap();

    public OooOOO(ArrayList arrayList) {
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            OooOOO0 oooOOO0 = (OooOOO0) it2.next();
            C10016OooOO0o oooOO0o = oooOOO0.HISPj7KHQ7;
            ArrayList arrayList2 = (ArrayList) this.table.get(oooOO0o);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList(1);
                this.table.put(oooOO0o, arrayList2);
            }
            arrayList2.add(oooOOO0);
        }
        this.all = new ArrayList(arrayList);
    }

    public final ArrayList HISPj7KHQ7() {
        return new ArrayList(this.all);
    }

    public final Iterator iterator() {
        return HISPj7KHQ7().iterator();
    }
}
