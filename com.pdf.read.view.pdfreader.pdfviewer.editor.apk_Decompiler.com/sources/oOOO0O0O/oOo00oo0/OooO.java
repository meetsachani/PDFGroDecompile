package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6972OooOo0;
import com.ping.comed.collect.C6997OoooOOo;
import com.ping.comed.collect.C7011o00oO0o;
import com.ping.comed.collect.HashBiMap;
import com.ping.comed.collect.o000oOoO;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0O0o0.Wja3o2vx62;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oO00OOoo.C7321DxDJysLV5r;

public final class OooO extends C9822o0000Oo {
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ Map o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OooO(Map map, int i) {
        super(0);
        this.o0000OOO = i;
        this.o0000OOo = map;
    }

    public final Map HISPj7KHQ7() {
        switch (this.o0000OOO) {
            case 0:
                return (OooOO0) this.o0000OOo;
            case 1:
                return (HashBiMap) this.o0000OOo;
            case 2:
                return (C9828o0000o0O) this.o0000OOo;
            case 3:
                return (C9833o0000oOo) this.o0000OOo;
            case 4:
                return (C7011o00oO0o) this.o0000OOo;
            default:
                return (C9854o000o000) this.o0000OOo;
        }
    }

    public final Iterator iterator() {
        Map map = this.o0000OOo;
        switch (this.o0000OOO) {
            case 0:
                return new C9769OooO0oO((Object) this, size(), 1);
            case 1:
                return new C6972OooOo0(this);
            case 2:
                C9828o0000o0O o0000o0o = (C9828o0000o0O) map;
                Iterator it2 = o0000o0o.o0000OO0.entrySet().iterator();
                C7321DxDJysLV5r dxDJysLV5r = o0000o0o.o0000OO;
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                dxDJysLV5r.getClass();
                return new o0ooOOo(it2, (OooO0OO) new C3471R7N8DF4OVS(dxDJysLV5r, 23));
            case 3:
                Set keySet = ((C9833o0000oOo) map).multimap.keySet();
                C3471R7N8DF4OVS r7n8df4ovs = new C3471R7N8DF4OVS(this, 24);
                OooO0o oooO0o2 = C6997OoooOOo.HISPj7KHQ7;
                return new o000oOoO(keySet.iterator(), r7n8df4ovs);
            case 4:
                Map R7N8DF4OVS = ((C7011o00oO0o) map).R7N8DF4OVS();
                return R7N8DF4OVS == null ? o0OOO0o.DxDJysLV5r() : new Wja3o2vx62(this, R7N8DF4OVS.entrySet().iterator(), 2);
            default:
                return new o0ooOOo(this, (Iterator) ((C9854o000o000) map).keySet().iterator());
        }
    }

    public boolean remove(Object obj) {
        switch (this.o0000OOO) {
            case 3:
                if (!contains(obj)) {
                    return false;
                }
                ((C9833o0000oOo) this.o0000OOo).cWbN6pumKk(((Map.Entry) obj).getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    public int size() {
        switch (this.o0000OOO) {
            case 4:
                Map R7N8DF4OVS = ((C7011o00oO0o) this.o0000OOo).R7N8DF4OVS();
                if (R7N8DF4OVS == null) {
                    return 0;
                }
                return R7N8DF4OVS.size();
            default:
                return super.size();
        }
    }
}
