package zendesk.support.request;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oOOOOoo0.C9462HISPj7KHQ7;
import zendesk.commonui.i;
import zendesk.support.RequestStatus;

public final class HISPj7KHQ7 {
    private List<StateRequestAttachment> files = new ArrayList(0);
    private boolean hasAgentReplies = false;
    private String localRequestId = "";
    private String requestId = "";
    private RequestStatus requestStatus = null;
    private String requestSubject = "";
    private List<String> tags = new ArrayList(0);
    private StateRequestTicketForm ticketForm = null;
    private List<i> uiConfigs = new ArrayList();

    public final Intent HISPj7KHQ7(Context context, List list) {
        this.uiConfigs = list;
        RequestUiConfig requestUiConfig = (RequestUiConfig) C9462HISPj7KHQ7.eyd3OXAZgV(RequestUiConfig.class, list);
        if (requestUiConfig != null) {
            this.requestSubject = requestUiConfig.getRequestSubject();
            this.tags = requestUiConfig.getTags();
            this.ticketForm = requestUiConfig.getTicketForm();
            this.files = requestUiConfig.getFiles();
        }
        RequestUiConfig requestUiConfig2 = new RequestUiConfig(this.requestSubject, this.tags, this.requestId, this.localRequestId, this.requestStatus, this.ticketForm, this.files, this.hasAgentReplies, this.uiConfigs);
        Intent intent = new Intent(context, RequestActivity.class);
        C9462HISPj7KHQ7.BsUTWEAMAI(intent, requestUiConfig2);
        return intent;
    }

    public final void Wja3o2vx62(List list) {
        this.ticketForm = new StateRequestTicketForm(list);
    }
}
