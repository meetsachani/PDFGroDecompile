package zendesk.support.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oOOOOooO.o000OOo;

class StateRequestUser implements Serializable {
    private final String avatar;
    private final long id;
    private final boolean isAgent;
    private final String name;

    public StateRequestUser(String str, String str2, boolean z, long j) {
        this.name = str;
        this.avatar = str2;
        this.isAgent = z;
        this.id = j;
    }

    public static boolean containsAgent(List<StateRequestUser> list) {
        for (StateRequestUser isAgent2 : list) {
            if (isAgent2.isAgent()) {
                return true;
            }
        }
        return false;
    }

    public static List<StateRequestUser> convert(List<o000OOo> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (o000OOo next : list) {
            if (next.HISPj7KHQ7() != null) {
                arrayList.add(new StateRequestUser(next.Wja3o2vx62(), "", next.eyd3OXAZgV(), next.HISPj7KHQ7().longValue()));
            }
        }
        return arrayList;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public boolean isAgent() {
        return this.isAgent;
    }
}
