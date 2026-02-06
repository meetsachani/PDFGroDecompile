package zendesk.support.request;

import java.io.Serializable;
import oOOO0O0O.oOOOo000.OyIbF7L6XB;

class StateUi implements Serializable {
    private final OyIbF7L6XB dialogState;

    public StateUi() {
        this.dialogState = null;
    }

    public OyIbF7L6XB getDialogState() {
        return this.dialogState;
    }

    public StateUi setDialogState(OyIbF7L6XB oyIbF7L6XB) {
        return new StateUi(oyIbF7L6XB);
    }

    public String toString() {
        return "UiState{dialogState=" + this.dialogState + '}';
    }

    public StateUi(OyIbF7L6XB oyIbF7L6XB) {
        this.dialogState = oyIbF7L6XB;
    }
}
