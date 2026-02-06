package oOOO0O0O.o0O0O0o;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class cWbN6pumKk {
    private final List<String> bucketPriorityList = new ArrayList();
    private final Map<String, List<R7N8DF4OVS>> decoders = new HashMap();

    public final synchronized void DxDJysLV5r(ArrayList arrayList) {
        try {
            ArrayList arrayList2 = new ArrayList(this.bucketPriorityList);
            this.bucketPriorityList.clear();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                this.bucketPriorityList.add((String) it2.next());
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                if (!arrayList.contains(str)) {
                    this.bucketPriorityList.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ArrayList HISPj7KHQ7(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.bucketPriorityList) {
            List<R7N8DF4OVS> list = this.decoders.get(str);
            if (list != null) {
                for (R7N8DF4OVS r7n8df4ovs : list) {
                    if (r7n8df4ovs.HISPj7KHQ7(cls, cls2)) {
                        arrayList.add(r7n8df4ovs.Wja3o2vx62);
                    }
                }
            }
        }
        return arrayList;
    }

    public final synchronized List Wja3o2vx62(String str) {
        List list;
        try {
            if (!this.bucketPriorityList.contains(str)) {
                this.bucketPriorityList.add(str);
            }
            list = this.decoders.get(str);
            if (list == null) {
                list = new ArrayList();
                this.decoders.put(str, list);
            }
        } catch (Throwable th) {
            throw th;
        }
        return list;
    }

    public final synchronized ArrayList eyd3OXAZgV(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.bucketPriorityList) {
            List<R7N8DF4OVS> list = this.decoders.get(str);
            if (list != null) {
                for (R7N8DF4OVS r7n8df4ovs : list) {
                    if (r7n8df4ovs.HISPj7KHQ7(cls, cls2) && !arrayList.contains(r7n8df4ovs.HISPj7KHQ7)) {
                        arrayList.add(r7n8df4ovs.HISPj7KHQ7);
                    }
                }
            }
        }
        return arrayList;
    }
}
