package zendesk.support.request;

import java.util.List;
import oOOO0O0O.oO00ooOO.C7546HISPj7KHQ7;
import oOOO0O0O.oOOOOoo0.C9462HISPj7KHQ7;
import zendesk.commonui.i;
import zendesk.support.RequestStatus;

public class RequestUiConfig implements i {
    private final List<StateRequestAttachment> files;
    private final boolean hasAgentReplies;
    private final String localRequestId;
    private final String requestId;
    private final RequestStatus requestStatus;
    private final String requestSubject;
    private final List<String> tags;
    private final StateRequestTicketForm ticketForm;
    private final List<i> uiConfigs;

    public RequestUiConfig(String str, List<String> list, String str2, String str3, RequestStatus requestStatus2, StateRequestTicketForm stateRequestTicketForm, List<StateRequestAttachment> list2, boolean z, List<i> list3) {
        this.requestSubject = str;
        this.tags = C7546HISPj7KHQ7.eyd3OXAZgV(list);
        this.requestId = str2;
        this.localRequestId = str3;
        this.requestStatus = requestStatus2;
        this.hasAgentReplies = z;
        this.ticketForm = stateRequestTicketForm;
        this.files = list2;
        this.uiConfigs = list3;
    }

    public List<StateRequestAttachment> getFiles() {
        return this.files;
    }

    public String getLocalRequestId() {
        return this.localRequestId;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    public String getRequestSubject() {
        return this.requestSubject;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public StateRequestTicketForm getTicketForm() {
        return this.ticketForm;
    }

    public List<i> getUiConfigs() {
        return C9462HISPj7KHQ7.HISPj7KHQ7(this.uiConfigs, this);
    }

    public boolean hasAgentReplies() {
        return this.hasAgentReplies;
    }
}
