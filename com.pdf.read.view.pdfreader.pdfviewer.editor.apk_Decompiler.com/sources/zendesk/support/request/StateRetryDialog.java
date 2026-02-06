package zendesk.support.request;

import java.io.Serializable;
import java.util.List;
import oOOO0O0O.oOOOo000.OyIbF7L6XB;

class StateRetryDialog implements Serializable, OyIbF7L6XB {
    private final List<StateMessage> message;
    private final boolean visible;

    public StateRetryDialog(List<StateMessage> list) {
        this(list, false);
    }

    public List<StateMessage> getMessage() {
        return this.message;
    }

    private StateRetryDialog(List<StateMessage> list, boolean z) {
        this.message = list;
        this.visible = z;
    }
}
