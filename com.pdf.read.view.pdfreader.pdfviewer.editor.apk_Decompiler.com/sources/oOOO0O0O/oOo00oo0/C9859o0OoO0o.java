package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6979OooOoo0;
import com.ping.comed.collect.C6983Oooo00O;
import com.ping.comed.collect.C6997OoooOOo;
import com.ping.comed.collect.C7008OoooooO;
import com.ping.comed.collect.ImmutableList;
import com.ping.comed.collect.ImmutableMap;
import com.ping.comed.collect.ImmutableSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.oOo00Oo0.o0OoO0o  reason: case insensitive filesystem */
public final class C9859o0OoO0o extends C7008OoooooO {
    private final ImmutableMap<Object, Map<Object, Object>> columnMap;
    private final int[] iterationOrderColumn;
    private final int[] iterationOrderRow;
    private final ImmutableMap<Object, Map<Object, Object>> rowMap;

    public C9859o0OoO0o(ImmutableList immutableList, ImmutableSet immutableSet, ImmutableSet immutableSet2) {
        HashMap DxDJysLV5r = C6997OoooOOo.DxDJysLV5r();
        LinkedHashMap R7N8DF4OVS = C6997OoooOOo.R7N8DF4OVS();
        Iterator it2 = immutableSet.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            DxDJysLV5r.put(next, Integer.valueOf(R7N8DF4OVS.size()));
            R7N8DF4OVS.put(next, new LinkedHashMap());
        }
        LinkedHashMap R7N8DF4OVS2 = C6997OoooOOo.R7N8DF4OVS();
        Iterator it3 = immutableSet2.iterator();
        while (it3.hasNext()) {
            R7N8DF4OVS2.put(it3.next(), new LinkedHashMap());
        }
        int[] iArr = new int[immutableList.size()];
        int[] iArr2 = new int[immutableList.size()];
        int i = 0;
        while (i < immutableList.size()) {
            o000OOo0 o000ooo0 = (o000OOo0) immutableList.get(i);
            Object rowKey = o000ooo0.getRowKey();
            Object columnKey = o000ooo0.getColumnKey();
            Object value = o000ooo0.getValue();
            iArr[i] = ((Integer) DxDJysLV5r.get(rowKey)).intValue();
            Map map = (Map) R7N8DF4OVS.get(rowKey);
            iArr2[i] = map.size();
            Object put = map.put(columnKey, value);
            if (put == null) {
                ((Map) R7N8DF4OVS2.get(columnKey)).put(rowKey, value);
                i++;
            } else {
                throw new IllegalArgumentException("Duplicate value for row=" + rowKey + ", column=" + columnKey + ": " + value + ", " + put);
            }
        }
        this.iterationOrderRow = iArr;
        this.iterationOrderColumn = iArr2;
        C6979OooOoo0 builder = ImmutableMap.builder();
        for (Map.Entry entry : R7N8DF4OVS.entrySet()) {
            builder.Wja3o2vx62(entry.getKey(), ImmutableMap.copyOf((Map) entry.getValue()));
        }
        this.rowMap = builder.HISPj7KHQ7();
        C6979OooOoo0 builder2 = ImmutableMap.builder();
        for (Map.Entry entry2 : R7N8DF4OVS2.entrySet()) {
            builder2.Wja3o2vx62(entry2.getKey(), ImmutableMap.copyOf((Map) entry2.getValue()));
        }
        this.columnMap = builder2.HISPj7KHQ7();
    }

    public final Object BsUTWEAMAI(int i) {
        int i2 = this.iterationOrderRow[i];
        return ((ImmutableMap) this.rowMap.values().asList().get(i2)).values().asList().get(this.iterationOrderColumn[i]);
    }

    public final o000OOo0 DxDJysLV5r(int i) {
        Map.Entry entry = this.rowMap.entrySet().asList().get(this.iterationOrderRow[i]);
        Map.Entry entry2 = (Map.Entry) ((ImmutableMap) entry.getValue()).entrySet().asList().get(this.iterationOrderColumn[i]);
        return C6983Oooo00O.HISPj7KHQ7(entry.getKey(), entry2.getKey(), entry2.getValue());
    }

    public final ImmutableMap Wja3o2vx62() {
        return this.columnMap;
    }

    public final Map columnMap() {
        return this.columnMap;
    }

    public final ImmutableMap eyd3OXAZgV() {
        return this.rowMap;
    }

    public final Map rowMap() {
        return this.rowMap;
    }

    public final int size() {
        return this.iterationOrderRow.length;
    }
}
