package oOOO0O0O.o0OO0oo0;

import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o0OO0o0O.C3986HISPj7KHQ7;

public final class R7N8DF4OVS {
    public ArrayList HISPj7KHQ7 = new ArrayList();

    public void HISPj7KHQ7() {
        Iterator it2 = this.HISPj7KHQ7.iterator();
        while (it2.hasNext()) {
            C3997DxDJysLV5r dxDJysLV5r = (C3997DxDJysLV5r) it2.next();
            if (!dxDJysLV5r.R7N8DF4OVS) {
                C3986HISPj7KHQ7 hISPj7KHQ7 = dxDJysLV5r.Wja3o2vx62;
                if (hISPj7KHQ7.HISPj7KHQ7 == 1 && dxDJysLV5r.BsUTWEAMAI) {
                    if (hISPj7KHQ7.Wja3o2vx62 == 2) {
                        dxDJysLV5r.DxDJysLV5r = 0;
                    }
                    dxDJysLV5r.BsUTWEAMAI = false;
                }
            }
        }
    }

    public void Wja3o2vx62(AbstractCollection abstractCollection) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.HISPj7KHQ7.iterator();
        while (it2.hasNext()) {
            WeakReference weakReference = (WeakReference) it2.next();
            Object obj = weakReference.get();
            if (obj != null) {
                arrayList.add(weakReference);
                abstractCollection.add(obj);
            }
        }
        this.HISPj7KHQ7 = arrayList;
    }
}
