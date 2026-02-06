package zendesk.support.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oOOOOooO.C9466OooO00o;

class StateRequestTicketForm implements Serializable {
    private final long id;
    private final Map<Long, String> ticketFields;

    public StateRequestTicketForm(long j, List<C9466OooO00o> list) {
        this.id = j;
        this.ticketFields = fieldsToMap(list);
    }

    private static Map<Long, String> fieldsToMap(List<C9466OooO00o> list) {
        HashMap hashMap = new HashMap(list.size());
        for (C9466OooO00o next : list) {
            if (next != null && C7545DxDJysLV5r.HISPj7KHQ7(next.Wja3o2vx62())) {
                hashMap.put(next.HISPj7KHQ7(), next.Wja3o2vx62());
            }
        }
        return hashMap;
    }

    private static List<C9466OooO00o> mapToFields(Map<Long, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry next : map.entrySet()) {
            arrayList.add(new C9466OooO00o((Long) next.getKey(), next.getValue()));
        }
        return arrayList;
    }

    public long getId() {
        return this.id;
    }

    public List<C9466OooO00o> getTicketFieldsForApi() {
        return mapToFields(this.ticketFields);
    }

    public StateRequestTicketForm(List<C9466OooO00o> list) {
        this(-1, list);
    }
}
