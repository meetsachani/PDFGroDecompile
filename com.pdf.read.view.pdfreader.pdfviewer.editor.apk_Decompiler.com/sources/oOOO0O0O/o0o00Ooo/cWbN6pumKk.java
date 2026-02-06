package oOOO0O0O.o0O00OOO;

import java.util.HashMap;
import java.util.Map;

public final class cWbN6pumKk {
    private final R7N8DF4OVS head = new R7N8DF4OVS((Object) null);
    private final Map<OooO0o, R7N8DF4OVS> keyToEntry = new HashMap();

    public final Object HISPj7KHQ7(OooO0o oooO0o) {
        R7N8DF4OVS r7n8df4ovs = this.keyToEntry.get(oooO0o);
        if (r7n8df4ovs == null) {
            r7n8df4ovs = new R7N8DF4OVS(oooO0o);
            this.keyToEntry.put(oooO0o, r7n8df4ovs);
        } else {
            oooO0o.HISPj7KHQ7();
        }
        R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs.eyd3OXAZgV;
        r7n8df4ovs2.Wja3o2vx62 = r7n8df4ovs.Wja3o2vx62;
        r7n8df4ovs.Wja3o2vx62.eyd3OXAZgV = r7n8df4ovs2;
        R7N8DF4OVS r7n8df4ovs3 = this.head;
        r7n8df4ovs.eyd3OXAZgV = r7n8df4ovs3;
        R7N8DF4OVS r7n8df4ovs4 = r7n8df4ovs3.Wja3o2vx62;
        r7n8df4ovs.Wja3o2vx62 = r7n8df4ovs4;
        r7n8df4ovs4.eyd3OXAZgV = r7n8df4ovs;
        r7n8df4ovs.eyd3OXAZgV.Wja3o2vx62 = r7n8df4ovs;
        return r7n8df4ovs.Wja3o2vx62();
    }

    public final void Wja3o2vx62(OooO0o oooO0o, Object obj) {
        R7N8DF4OVS r7n8df4ovs = this.keyToEntry.get(oooO0o);
        if (r7n8df4ovs == null) {
            r7n8df4ovs = new R7N8DF4OVS(oooO0o);
            r7n8df4ovs.Wja3o2vx62 = r7n8df4ovs;
            r7n8df4ovs.eyd3OXAZgV = r7n8df4ovs;
            R7N8DF4OVS r7n8df4ovs2 = this.head;
            r7n8df4ovs.eyd3OXAZgV = r7n8df4ovs2.eyd3OXAZgV;
            r7n8df4ovs.Wja3o2vx62 = r7n8df4ovs2;
            r7n8df4ovs2.eyd3OXAZgV = r7n8df4ovs;
            r7n8df4ovs.eyd3OXAZgV.Wja3o2vx62 = r7n8df4ovs;
            this.keyToEntry.put(oooO0o, r7n8df4ovs);
        } else {
            oooO0o.HISPj7KHQ7();
        }
        r7n8df4ovs.HISPj7KHQ7(obj);
    }

    public final Object eyd3OXAZgV() {
        for (R7N8DF4OVS r7n8df4ovs = this.head.eyd3OXAZgV; !r7n8df4ovs.equals(this.head); r7n8df4ovs = r7n8df4ovs.eyd3OXAZgV) {
            Object Wja3o2vx62 = r7n8df4ovs.Wja3o2vx62();
            if (Wja3o2vx62 != null) {
                return Wja3o2vx62;
            }
            R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs.eyd3OXAZgV;
            r7n8df4ovs2.Wja3o2vx62 = r7n8df4ovs.Wja3o2vx62;
            r7n8df4ovs.Wja3o2vx62.eyd3OXAZgV = r7n8df4ovs2;
            Map<OooO0o, R7N8DF4OVS> map = this.keyToEntry;
            Object obj = r7n8df4ovs.HISPj7KHQ7;
            map.remove(obj);
            ((OooO0o) obj).HISPj7KHQ7();
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        R7N8DF4OVS r7n8df4ovs = this.head.Wja3o2vx62;
        boolean z = false;
        while (!r7n8df4ovs.equals(this.head)) {
            sb.append('{');
            sb.append(r7n8df4ovs.HISPj7KHQ7);
            sb.append(':');
            sb.append(r7n8df4ovs.eyd3OXAZgV());
            sb.append("}, ");
            r7n8df4ovs = r7n8df4ovs.Wja3o2vx62;
            z = true;
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
