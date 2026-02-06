package oOOO0O0O.o00o00o0;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000OooO.C1506eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00o00o0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2761cWbN6pumKk {
    private String mDomain = "appassets.androidplatform.net";
    private final List<C1506eyd3OXAZgV> mHandlerList = new ArrayList();
    private boolean mHttpAllowed;

    public final void HISPj7KHQ7(C2758R7N8DF4OVS r7n8df4ovs) {
        this.mHandlerList.add(new C1506eyd3OXAZgV(RemoteSettings.FORWARD_SLASH_STRING, r7n8df4ovs));
    }

    public final C2757OyIbF7L6XB Wja3o2vx62() {
        ArrayList arrayList = new ArrayList();
        for (C1506eyd3OXAZgV next : this.mHandlerList) {
            arrayList.add(new C2759SJowARcXwM(this.mDomain, (String) next.HISPj7KHQ7, this.mHttpAllowed, (C2758R7N8DF4OVS) next.Wja3o2vx62));
        }
        return new C2757OyIbF7L6XB(arrayList);
    }
}
