package oOOO0O0O.ooOOOoo0;

import io.ktor.client.call.HISPj7KHQ7;
import io.ktor.utils.io.eyd3OXAZgV;
import oOOO0O0O.oO0O0O.C7701OooO0oO;
import oOOO0O0O.oO0O0O.OooOOO;
import oOOO0O0O.oO0O0O.OooOOOO;
import oOOO0O0O.oO0O0O0.BsUTWEAMAI;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.ooOOOoo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9970HISPj7KHQ7 extends C9972eyd3OXAZgV {
    @NotNull
    private final HISPj7KHQ7 call;
    @NotNull
    private final R7N8DF4OVS content;
    @NotNull
    private final C9869SJowARcXwM coroutineContext;
    @NotNull
    private final C7701OooO0oO headers;
    @NotNull
    private final C9927Wja3o2vx62 requestTime;
    @NotNull
    private final C9927Wja3o2vx62 responseTime;
    @NotNull
    private final OooOOOO status;
    @NotNull
    private final OooOOO version;

    public C9970HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "responseData");
        this.call = hISPj7KHQ7;
        this.coroutineContext = bsUTWEAMAI.Wja3o2vx62();
        this.status = bsUTWEAMAI.R7N8DF4OVS();
        this.version = bsUTWEAMAI.cWbN6pumKk();
        this.requestTime = bsUTWEAMAI.DxDJysLV5r();
        this.responseTime = bsUTWEAMAI.BsUTWEAMAI();
        Object HISPj7KHQ7 = bsUTWEAMAI.HISPj7KHQ7();
        R7N8DF4OVS r7n8df4ovs = HISPj7KHQ7 instanceof R7N8DF4OVS ? (R7N8DF4OVS) HISPj7KHQ7 : null;
        if (r7n8df4ovs == null) {
            R7N8DF4OVS.HISPj7KHQ7.getClass();
            r7n8df4ovs = eyd3OXAZgV.HISPj7KHQ7();
        }
        this.content = r7n8df4ovs;
        this.headers = bsUTWEAMAI.eyd3OXAZgV();
    }

    public final C9927Wja3o2vx62 BsUTWEAMAI() {
        return this.responseTime;
    }

    public final C9927Wja3o2vx62 DxDJysLV5r() {
        return this.requestTime;
    }

    public final C7701OooO0oO HISPj7KHQ7() {
        return this.headers;
    }

    public final OooOOOO R7N8DF4OVS() {
        return this.status;
    }

    public final R7N8DF4OVS Wja3o2vx62() {
        return this.content;
    }

    public final OooOOO cWbN6pumKk() {
        return this.version;
    }

    public final C9869SJowARcXwM getCoroutineContext() {
        return this.coroutineContext;
    }

    public final HISPj7KHQ7 o0OOO0o() {
        return this.call;
    }
}
