package zendesk.support.request;

import java.io.Serializable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import zendesk.a.o;

class StateProgress implements Serializable {
    private final int runningRequests;

    public StateProgress() {
        this.runningRequests = 0;
    }

    public static StateProgress fomState(o oVar) {
        StateProgress stateProgress = (StateProgress) oVar.b(StateProgress.class);
        return stateProgress != null ? stateProgress : new StateProgress();
    }

    public StateProgress decrement() {
        int i = this.runningRequests;
        return i > 0 ? new StateProgress(i - 1) : new StateProgress(0);
    }

    public int getRunningRequests() {
        return this.runningRequests;
    }

    public StateProgress increment() {
        return new StateProgress(this.runningRequests + 1);
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("Progress{runningRequests="), this.runningRequests, '}');
    }

    public StateProgress(int i) {
        this.runningRequests = i;
    }
}
