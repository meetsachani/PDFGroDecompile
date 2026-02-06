package oOOO0O0O.oO0O0O0;

import com.facebook.internal.ServerProtocol;
import oOOO0O0O.oO0O0O.C7701OooO0oO;
import oOOO0O0O.oO0O0O.OooOOO;
import oOOO0O0O.oO0O0O.OooOOOO;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo0o0oO.C9925HISPj7KHQ7;
import oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public final class BsUTWEAMAI {
    @NotNull
    private final Object body;
    @NotNull
    private final C9869SJowARcXwM callContext;
    @NotNull
    private final C7701OooO0oO headers;
    @NotNull
    private final C9927Wja3o2vx62 requestTime;
    @NotNull
    private final C9927Wja3o2vx62 responseTime = C9925HISPj7KHQ7.Wja3o2vx62((Long) null);
    @NotNull
    private final OooOOOO statusCode;
    @NotNull
    private final OooOOO version;

    public BsUTWEAMAI(OooOOOO oooOOOO, C9927Wja3o2vx62 wja3o2vx62, C7701OooO0oO oooO0oO, OooOOO oooOOO, R7N8DF4OVS r7n8df4ovs, C9869SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(oooOOOO, "statusCode");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "requestTime");
        C8255OooO0o0.OooOOO0(oooO0oO, "headers");
        C8255OooO0o0.OooOOO0(oooOOO, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "body");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "callContext");
        this.statusCode = oooOOOO;
        this.requestTime = wja3o2vx62;
        this.headers = oooO0oO;
        this.version = oooOOO;
        this.body = r7n8df4ovs;
        this.callContext = sJowARcXwM;
    }

    public final C9927Wja3o2vx62 BsUTWEAMAI() {
        return this.responseTime;
    }

    public final C9927Wja3o2vx62 DxDJysLV5r() {
        return this.requestTime;
    }

    public final Object HISPj7KHQ7() {
        return this.body;
    }

    public final OooOOOO R7N8DF4OVS() {
        return this.statusCode;
    }

    public final C9869SJowARcXwM Wja3o2vx62() {
        return this.callContext;
    }

    public final OooOOO cWbN6pumKk() {
        return this.version;
    }

    public final C7701OooO0oO eyd3OXAZgV() {
        return this.headers;
    }

    public final String toString() {
        return "HttpResponseData=(statusCode=" + this.statusCode + ')';
    }
}
