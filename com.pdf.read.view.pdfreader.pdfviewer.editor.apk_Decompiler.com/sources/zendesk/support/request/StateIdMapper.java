package zendesk.support.request;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO00ooOO.C7546HISPj7KHQ7;

class StateIdMapper implements Serializable {
    private final Map<Long, Long> localToRemote;
    private final Map<Long, Long> remoteToLocal;

    public StateIdMapper() {
        this.localToRemote = new HashMap();
        this.remoteToLocal = new HashMap();
    }

    public StateIdMapper addIdMapping(Long l, Long l2) {
        this.remoteToLocal.put(l, l2);
        this.localToRemote.put(l2, l);
        return copy();
    }

    public StateIdMapper copy() {
        return new StateIdMapper(C7546HISPj7KHQ7.Wja3o2vx62(this.remoteToLocal), C7546HISPj7KHQ7.Wja3o2vx62(this.localToRemote));
    }

    public Long getLocalId(Long l) {
        return this.remoteToLocal.get(l);
    }

    public Long getRemoteId(Long l) {
        return this.localToRemote.get(l);
    }

    public Set<Long> getRemoteIds() {
        return this.remoteToLocal.keySet();
    }

    public boolean hasLocalId(Long l) {
        return this.remoteToLocal.containsKey(l) && this.localToRemote.containsValue(l);
    }

    public boolean hasRemoteId(Long l) {
        return this.localToRemote.containsKey(l) && this.remoteToLocal.containsValue(l);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdMapper{ remoteToLocal=");
        sb.append(this.remoteToLocal);
        sb.append(" localToRemote=");
        return C3038OoooO.OooO0oO(sb, this.localToRemote, '}');
    }

    private StateIdMapper(Map<Long, Long> map, Map<Long, Long> map2) {
        this.remoteToLocal = map;
        this.localToRemote = map2;
    }
}
