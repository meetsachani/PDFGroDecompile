package zendesk.support.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import zendesk.a.o;
import zendesk.support.RequestStatus;

class StateConversation implements Serializable {
    private final StateIdMapper attachmentIdMapper;
    private final boolean hasAgentReplies;
    private final String localId;
    private final StateIdMapper messageIdMapper;
    private final List<StateMessage> messages;
    private final String remoteId;
    private final RequestStatus status;
    private final List<StateRequestUser> users;

    public StateConversation() {
        this.localId = "";
        this.remoteId = "";
        this.status = null;
        this.hasAgentReplies = false;
        this.messages = new ArrayList();
        this.users = new ArrayList();
        this.attachmentIdMapper = new StateIdMapper();
        this.messageIdMapper = new StateIdMapper();
    }

    public static StateConversation fromState(o oVar) {
        StateConversation stateConversation = (StateConversation) oVar.b(StateConversation.class);
        return stateConversation != null ? stateConversation : new StateConversation();
    }

    public StateIdMapper getAttachmentIdMapper() {
        return this.attachmentIdMapper;
    }

    public String getLocalId() {
        return this.localId;
    }

    public StateIdMapper getMessageIdMapper() {
        return this.messageIdMapper;
    }

    public List<StateMessage> getMessages() {
        return this.messages;
    }

    public String getRemoteId() {
        return this.remoteId;
    }

    public RequestStatus getStatus() {
        return this.status;
    }

    public List<StateRequestUser> getUsers() {
        return this.users;
    }

    public boolean hasAgentReplies() {
        return this.hasAgentReplies;
    }

    public DxDJysLV5r newBuilder() {
        return new DxDJysLV5r(this.localId, this.remoteId, this.status, this.hasAgentReplies, this.messages, this.users, this.attachmentIdMapper, this.messageIdMapper);
    }

    public String toString() {
        return "Conversation{localId='" + this.localId + "', remoteId='" + this.remoteId + "', messages=" + this.messages + ", users=" + this.users + ", attachmentIdMapper=" + this.attachmentIdMapper + ", messageIdMapper=" + this.messageIdMapper + '}';
    }

    private StateConversation(String str, String str2, RequestStatus requestStatus, boolean z, List<StateMessage> list, List<StateRequestUser> list2, StateIdMapper stateIdMapper, StateIdMapper stateIdMapper2) {
        this.localId = str;
        this.remoteId = str2;
        this.status = requestStatus;
        this.hasAgentReplies = z;
        this.messages = list;
        this.users = list2;
        this.attachmentIdMapper = stateIdMapper;
        this.messageIdMapper = stateIdMapper2;
    }
}
