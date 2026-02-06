package oOOO0O0O.oO0O0O00;

import io.ktor.client.plugins.websocket.HISPj7KHQ7;
import io.ktor.client.request.Wja3o2vx62;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0O0Oo.C7717eyd3OXAZgV;
import oOOO0O0O.oO0O0o0O.BsUTWEAMAI;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0OO0O.C7765OooOO0o;
import oOOO0O0O.oO0OO0O.DxDJysLV5r;
import oOOO0O0O.oO0OO0O.OooOO0;
import oOOO0O0O.oO0OO0O.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class R7N8DF4OVS {
    public static final HISPj7KHQ7 HISPj7KHQ7 = new Object();
    /* access modifiers changed from: private */
    @NotNull
    public static final C7721HISPj7KHQ7 key = new C7721HISPj7KHQ7("Websocket");
    @Nullable
    private final C7717eyd3OXAZgV contentConverter;
    @NotNull
    private final OooOO0 extensionsConfig;
    private final long maxFrameSize;
    private final long pingInterval;

    public R7N8DF4OVS(long j, long j2, OooOO0 oooOO0) {
        C8255OooO0o0.OooOOO0(oooOO0, "extensionsConfig");
        this.pingInterval = j;
        this.maxFrameSize = j2;
        this.extensionsConfig = oooOO0;
    }

    public static final void Wja3o2vx62(R7N8DF4OVS r7n8df4ovs, Wja3o2vx62 wja3o2vx62) {
        ArrayList HISPj7KHQ72 = r7n8df4ovs.extensionsConfig.HISPj7KHQ7();
        ((BsUTWEAMAI) wja3o2vx62.eyd3OXAZgV()).BsUTWEAMAI(cWbN6pumKk.REQUEST_EXTENSIONS_KEY, HISPj7KHQ72);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = HISPj7KHQ72.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        } else if (!arrayList.isEmpty()) {
            C8275HISPj7KHQ7.Oooo0O0(wja3o2vx62, oOOO0O0O.oO0O0O.OooOO0.OooOOO0(), oOOO0O0O.oO0oO0.OooOO0.o0000O0O(arrayList, ";", (String) null, (String) null, (Function1) null, 62));
        }
    }

    public final eyd3OXAZgV eyd3OXAZgV(C7765OooOO0o oooOO0o) {
        C8255OooO0o0.OooOOO0(oooOO0o, "session");
        boolean z = oooOO0o instanceof eyd3OXAZgV;
        if (z) {
            return (eyd3OXAZgV) oooOO0o;
        }
        long j = this.pingInterval;
        long j2 = ((long) 2) * j;
        int i = DxDJysLV5r.HISPj7KHQ7;
        if (!z) {
            io.ktor.websocket.HISPj7KHQ7 hISPj7KHQ7 = new io.ktor.websocket.HISPj7KHQ7(oooOO0o, j, j2);
            hISPj7KHQ7.OoooO00(this.maxFrameSize);
            return hISPj7KHQ7;
        }
        throw new IllegalArgumentException("Cannot wrap other DefaultWebSocketSession".toString());
    }
}
