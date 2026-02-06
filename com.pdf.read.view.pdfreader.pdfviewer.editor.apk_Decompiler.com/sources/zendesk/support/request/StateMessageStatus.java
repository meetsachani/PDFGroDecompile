package zendesk.support.request;

import java.io.Serializable;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

class StateMessageStatus implements Serializable {
    private final String errorResponse;
    private final int status;

    private StateMessageStatus(int i, String str) {
        this.status = i;
        this.errorResponse = str;
    }

    public static StateMessageStatus delivered() {
        return new StateMessageStatus(2, (String) null);
    }

    public static StateMessageStatus error(String str) {
        return new StateMessageStatus(1, str);
    }

    public static StateMessageStatus pending() {
        return new StateMessageStatus(3, (String) null);
    }

    public int getStatus() {
        return this.status;
    }

    public String toString() {
        int i = this.status;
        return OooOOO0.OooO0OO(C2371HISPj7KHQ7.OooOOO0("MessageState{status=", i != 1 ? i != 2 ? i != 3 ? "Unknown" : "Pending" : "Delivered" : "Error", ", errorResponse="), this.errorResponse, '}');
    }
}
