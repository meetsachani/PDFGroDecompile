package zendesk.support.request;

import java.io.Serializable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import zendesk.a.o;

class StateAndroidLifecycle implements Serializable {
    private final int state;

    public StateAndroidLifecycle() {
        this.state = 1;
    }

    public static StateAndroidLifecycle fromState(o oVar) {
        StateAndroidLifecycle stateAndroidLifecycle = (StateAndroidLifecycle) oVar.b(StateAndroidLifecycle.class);
        return stateAndroidLifecycle != null ? stateAndroidLifecycle : new StateAndroidLifecycle();
    }

    public int getState() {
        return this.state;
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("AndroidLifeCycle{state="), this.state, '}');
    }

    public StateAndroidLifecycle(int i) {
        this.state = i;
    }
}
