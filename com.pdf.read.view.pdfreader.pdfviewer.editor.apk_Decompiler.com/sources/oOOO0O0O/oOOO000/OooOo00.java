package oOOO0O0O.Oooo000;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class OooOo00 {
    private final CopyOnWriteArrayList<eyd3OXAZgV> cancellables = new CopyOnWriteArrayList<>();
    private Function0<Unit> enabledChangedCallback;
    private boolean isEnabled;

    public OooOo00(boolean z) {
        this.isEnabled = z;
    }

    public void BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "backEvent");
    }

    public abstract void DxDJysLV5r();

    public final void HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv) {
        this.cancellables.add(eyd3oxazgv);
    }

    public final void OooO00o(boolean z) {
        this.isEnabled = z;
        Function0<Unit> function0 = this.enabledChangedCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void OooO0O0(Function0 function0) {
        this.enabledChangedCallback = function0;
    }

    public final void OyIbF7L6XB(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "cancellable");
        this.cancellables.remove(eyd3oxazgv);
    }

    public void R7N8DF4OVS(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "backEvent");
    }

    public final void SJowARcXwM() {
        for (eyd3OXAZgV cancel : this.cancellables) {
            cancel.cancel();
        }
    }

    public final Function0 Wja3o2vx62() {
        return this.enabledChangedCallback;
    }

    public final boolean cWbN6pumKk() {
        return this.isEnabled;
    }

    public void eyd3OXAZgV() {
    }
}
