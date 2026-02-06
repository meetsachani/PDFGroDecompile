package oOOO0O0O.ooOOoOo0;

import androidx.core.app.NotificationCompat;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0O0O.C7701OooO0oO;
import oOOO0O0O.oO0O0O.OooOOO;
import oOOO0O0O.oO0O0O.OooOOOO;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.ooOOoOo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9990eyd3OXAZgV extends C9972eyd3OXAZgV {
    @NotNull
    private final C9988HISPj7KHQ7 call;
    @NotNull
    private final R7N8DF4OVS content;
    @NotNull
    private final C8355OooOO0O context;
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

    public C9990eyd3OXAZgV(C9988HISPj7KHQ7 hISPj7KHQ7, byte[] bArr, C9972eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(bArr, "body");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "origin");
        this.call = hISPj7KHQ7;
        C8397Ooooo00 eyd3OXAZgV = SJowARcXwM.eyd3OXAZgV();
        this.context = eyd3OXAZgV;
        this.status = eyd3oxazgv.R7N8DF4OVS();
        this.version = eyd3oxazgv.cWbN6pumKk();
        this.requestTime = eyd3oxazgv.DxDJysLV5r();
        this.responseTime = eyd3oxazgv.BsUTWEAMAI();
        this.headers = eyd3oxazgv.HISPj7KHQ7();
        this.coroutineContext = eyd3oxazgv.getCoroutineContext().plus(eyd3OXAZgV);
        this.content = HISPj7KHQ7.Wja3o2vx62(bArr);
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

    public final io.ktor.client.call.HISPj7KHQ7 o0OOO0o() {
        return this.call;
    }
}
