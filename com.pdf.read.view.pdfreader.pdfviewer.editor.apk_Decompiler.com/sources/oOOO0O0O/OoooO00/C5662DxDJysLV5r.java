package oOOO0O0O.oOOOo00;

import java.util.Date;
import java.util.List;
import java.util.Set;
import zendesk.support.RequestStatus;

/* renamed from: oOOO0O0O.oOOOo00.DxDJysLV5r  reason: case insensitive filesystem */
public final class C5662DxDJysLV5r {
    private final List<C5685Wja3o2vx62> agentInfos;
    private final Set<String> failedMessageIds;
    private final C5687eyd3OXAZgV firstMessageInfo;
    private final C5687eyd3OXAZgV lastMessageInfo;
    private final Date lastUpdated;
    private final String localId;
    private final String remoteId;
    private final RequestStatus requestStatus;
    private final boolean unread;

    public C5662DxDJysLV5r(String str, String str2, RequestStatus requestStatus2, boolean z, Date date, List list, C5687eyd3OXAZgV eyd3oxazgv, C5687eyd3OXAZgV eyd3oxazgv2, Set set) {
        this.localId = str;
        this.remoteId = str2;
        this.requestStatus = requestStatus2;
        this.unread = z;
        this.lastUpdated = date;
        this.agentInfos = list;
        this.failedMessageIds = set;
    }

    public final Date BsUTWEAMAI() {
        return this.lastUpdated;
    }

    public final C5687eyd3OXAZgV DxDJysLV5r() {
        return this.lastMessageInfo;
    }

    public final List HISPj7KHQ7() {
        return this.agentInfos;
    }

    public final boolean OooO00o() {
        return this.unread;
    }

    public final boolean OyIbF7L6XB() {
        return RequestStatus.Closed.equals(this.requestStatus);
    }

    public final String R7N8DF4OVS() {
        return this.localId;
    }

    public final RequestStatus SJowARcXwM() {
        return this.requestStatus;
    }

    public final Set Wja3o2vx62() {
        return this.failedMessageIds;
    }

    public final String cWbN6pumKk() {
        return this.remoteId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5662DxDJysLV5r.class != obj.getClass()) {
            return false;
        }
        C5662DxDJysLV5r dxDJysLV5r = (C5662DxDJysLV5r) obj;
        if (this.unread != dxDJysLV5r.unread) {
            return false;
        }
        String str = this.localId;
        if (str == null ? dxDJysLV5r.localId != null : !str.equals(dxDJysLV5r.localId)) {
            return false;
        }
        String str2 = this.remoteId;
        if (str2 == null ? dxDJysLV5r.remoteId != null : !str2.equals(dxDJysLV5r.remoteId)) {
            return false;
        }
        if (this.requestStatus != dxDJysLV5r.requestStatus) {
            return false;
        }
        Date date = this.lastUpdated;
        if (date == null ? dxDJysLV5r.lastUpdated != null : !date.equals(dxDJysLV5r.lastUpdated)) {
            return false;
        }
        List<C5685Wja3o2vx62> list = this.agentInfos;
        if (list == null ? dxDJysLV5r.agentInfos != null : !list.equals(dxDJysLV5r.agentInfos)) {
            return false;
        }
        C5687eyd3OXAZgV eyd3oxazgv = dxDJysLV5r.firstMessageInfo;
        C5687eyd3OXAZgV eyd3oxazgv2 = dxDJysLV5r.lastMessageInfo;
        Set<String> set = this.failedMessageIds;
        Set<String> set2 = dxDJysLV5r.failedMessageIds;
        return set != null ? set.equals(set2) : set2 == null;
    }

    public final C5687eyd3OXAZgV eyd3OXAZgV() {
        return this.firstMessageInfo;
    }

    public final int hashCode() {
        String str = this.localId;
        int hashCode = str != null ? str.hashCode() : 0;
        String str2 = this.remoteId;
        int hashCode2 = str2 != null ? str2.hashCode() : 0;
        RequestStatus requestStatus2 = this.requestStatus;
        int hashCode3 = requestStatus2 != null ? requestStatus2.hashCode() : 0;
        boolean z = this.unread;
        Date date = this.lastUpdated;
        int hashCode4 = date != null ? date.hashCode() : 0;
        List<C5685Wja3o2vx62> list = this.agentInfos;
        int hashCode5 = list != null ? list.hashCode() : 0;
        Set<String> set = this.failedMessageIds;
        return (((((((((((((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + (z ? 1 : 0)) * 31) + hashCode4) * 31) + hashCode5) * 31) + 0) * 31) + 0) * 31) + (set != null ? set.hashCode() : 0);
    }
}
