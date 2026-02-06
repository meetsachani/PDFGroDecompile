package zendesk.support.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.OooOo0.C0444OooO0o0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oOo000Oo.C9738HISPj7KHQ7;

class StateMessage implements Serializable {
    private final List<StateRequestAttachment> attachments;
    private final Date date;
    private final String htmlBody;
    private final long id;
    private final String plainBody;
    private final StateMessageStatus state;
    private final long userId;

    public StateMessage(String str, String str2, Date date2, long j, long j2, StateMessageStatus stateMessageStatus, List<StateRequestAttachment> list) {
        this.htmlBody = str;
        this.plainBody = str2;
        this.date = date2;
        this.id = j;
        this.userId = j2;
        this.state = stateMessageStatus;
        this.attachments = list;
    }

    public static C0444OooO0o0 convert(List<Object> list, StateIdMapper stateIdMapper, Map<Long, StateRequestAttachment> map) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Object> it2 = list.iterator();
        if (!it2.hasNext()) {
            return new C0444OooO0o0(arrayList, stateIdMapper.copy());
        }
        C2371HISPj7KHQ7.OooOo00(it2.next());
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        StateMessage stateMessage = (StateMessage) obj;
        if (this.id != stateMessage.id || this.userId != stateMessage.userId) {
            return false;
        }
        String str = this.htmlBody;
        if (str == null ? stateMessage.htmlBody != null : !str.equals(stateMessage.htmlBody)) {
            return false;
        }
        String str2 = this.plainBody;
        if (str2 == null ? stateMessage.plainBody != null : !str2.equals(stateMessage.plainBody)) {
            return false;
        }
        Date date2 = this.date;
        if (date2 == null ? stateMessage.date != null : !date2.equals(stateMessage.date)) {
            return false;
        }
        StateMessageStatus stateMessageStatus = this.state;
        if (stateMessageStatus == null ? stateMessage.state != null : !stateMessageStatus.equals(stateMessage.state)) {
            return false;
        }
        List<StateRequestAttachment> list = this.attachments;
        List<StateRequestAttachment> list2 = stateMessage.attachments;
        return list != null ? list.equals(list2) : list2 == null;
    }

    public List<StateRequestAttachment> getAttachments() {
        return this.attachments;
    }

    public String getBody() {
        return C7545DxDJysLV5r.HISPj7KHQ7(this.plainBody) ? this.plainBody : cWbN6pumKk.HISPj7KHQ7(getAttachments());
    }

    public Date getDate() {
        return this.date;
    }

    public String getHtmlBody() {
        return this.htmlBody;
    }

    public long getId() {
        return this.id;
    }

    public String getPlainBody() {
        return this.plainBody;
    }

    public StateMessageStatus getState() {
        return this.state;
    }

    public long getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.htmlBody, this.plainBody, this.date, Long.valueOf(this.id), Long.valueOf(this.userId), this.state, this.attachments});
    }

    public String toString() {
        return "Message{htmlBody='" + this.htmlBody + "', plainBody='" + this.plainBody + "', date=" + this.date + ", id=" + this.id + ", userId=" + this.userId + ", state=" + this.state + '}';
    }

    public StateMessage withAttachments(List<StateRequestAttachment> list) {
        return new StateMessage(this.htmlBody, this.plainBody, this.date, this.id, this.userId, this.state, list);
    }

    public StateMessage withDelivered() {
        return new StateMessage(this.htmlBody, this.plainBody, this.date, this.id, this.userId, StateMessageStatus.delivered(), this.attachments);
    }

    public StateMessage withError(C9738HISPj7KHQ7 hISPj7KHQ7) {
        return new StateMessage(this.htmlBody, this.plainBody, this.date, this.id, this.userId, StateMessageStatus.error(hISPj7KHQ7.getReason()), this.attachments);
    }

    public StateMessage withPending() {
        return new StateMessage(this.htmlBody, this.plainBody, this.date, this.id, this.userId, StateMessageStatus.pending(), this.attachments);
    }

    public StateMessage withUpdatedAttachment(StateRequestAttachment stateRequestAttachment) {
        ArrayList arrayList = new ArrayList(this.attachments.size());
        for (StateRequestAttachment next : this.attachments) {
            if (next.getId() == stateRequestAttachment.getId()) {
                next = stateRequestAttachment;
            }
            arrayList.add(next);
        }
        return new StateMessage(this.htmlBody, this.plainBody, this.date, this.id, this.userId, this.state, arrayList);
    }

    public StateMessage(String str, List<StateRequestAttachment> list) {
        this.htmlBody = null;
        this.plainBody = str;
        this.date = new Date();
        this.id = UUID.randomUUID().getMostSignificantBits() & Long.MAX_VALUE;
        this.userId = -1;
        this.state = StateMessageStatus.pending();
        this.attachments = list;
    }
}
