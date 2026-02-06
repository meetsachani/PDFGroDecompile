package oOOO0O0O.oOOOo00;

import android.content.Context;
import java.util.Map;
import oOOO0O0O.oOOOOoo.C9381R7N8DF4OVS;

/* renamed from: oOOO0O0O.oOOOo00.OooOOO  reason: case insensitive filesystem */
public final class C5676OooOOO implements C9381R7N8DF4OVS {
    private boolean outdated = false;
    private final C5677OooOOO0 presenter;
    private boolean running = false;

    public C5676OooOOO(C5677OooOOO0 oooOOO0) {
        this.presenter = oooOOO0;
    }

    public final boolean HISPj7KHQ7(String str) {
        return "request_list_refresh".equals(str);
    }

    public final void Wja3o2vx62(Map map, Context context) {
        boolean z;
        if (this.running) {
            this.presenter.R7N8DF4OVS();
            z = false;
        } else {
            z = true;
        }
        this.outdated = z;
    }

    public final void eyd3OXAZgV(boolean z) {
        this.running = z;
        if (this.outdated) {
            this.presenter.R7N8DF4OVS();
            this.outdated = false;
        }
    }
}
