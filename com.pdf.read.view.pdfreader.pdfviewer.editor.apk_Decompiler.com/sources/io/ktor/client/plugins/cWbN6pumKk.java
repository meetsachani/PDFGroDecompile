package io.ktor.client.plugins;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import io.ktor.client.request.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O00o0.OooOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class cWbN6pumKk {
    public Function3 HISPj7KHQ7;
    public Function3 Wja3o2vx62;
    @NotNull
    private Function2<? super Long, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> delay = new HttpRequestRetry$Configuration$delay$1((C9872eyd3OXAZgV<? super HttpRequestRetry$Configuration$delay$1>) null);
    public Function2 eyd3OXAZgV;
    private int maxRetries;
    @NotNull
    private Function2<? super OooOOO, ? super Wja3o2vx62, Unit> modifyRequest = HttpRequestRetry$Configuration$modifyRequest$1.INSTANCE;

    public cWbN6pumKk() {
        cWbN6pumKk(3);
        R7N8DF4OVS(3, false);
        this.eyd3OXAZgV = new HttpRequestRetry$Configuration$delayMillis$1(true, new HttpRequestRetry$Configuration$exponentialDelay$1(2.0d, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, this, 1000));
    }

    public static void HISPj7KHQ7(cWbN6pumKk cwbn6pumkk, Function2 function2) {
        cwbn6pumkk.getClass();
        C8255OooO0o0.OooOOO0(function2, "block");
        cwbn6pumkk.eyd3OXAZgV = new HttpRequestRetry$Configuration$delayMillis$1(true, function2);
    }

    public final void BsUTWEAMAI(Function2 function2) {
        this.modifyRequest = function2;
    }

    public final Function2 DxDJysLV5r() {
        return this.modifyRequest;
    }

    public final void R7N8DF4OVS(int i, boolean z) {
        HttpRequestRetry$Configuration$retryOnException$1 httpRequestRetry$Configuration$retryOnException$1 = new HttpRequestRetry$Configuration$retryOnException$1(z);
        if (i != -1) {
            this.maxRetries = i;
        }
        this.Wja3o2vx62 = httpRequestRetry$Configuration$retryOnException$1;
    }

    public final void SJowARcXwM() {
        this.maxRetries = 10;
    }

    public final Function2 Wja3o2vx62() {
        return this.delay;
    }

    public final void cWbN6pumKk(int i) {
        HttpRequestRetry$Configuration$retryOnServerErrors$1 httpRequestRetry$Configuration$retryOnServerErrors$1 = HttpRequestRetry$Configuration$retryOnServerErrors$1.INSTANCE;
        C8255OooO0o0.OooOOO0(httpRequestRetry$Configuration$retryOnServerErrors$1, "block");
        if (i != -1) {
            this.maxRetries = i;
        }
        this.HISPj7KHQ7 = httpRequestRetry$Configuration$retryOnServerErrors$1;
    }

    public final int eyd3OXAZgV() {
        return this.maxRetries;
    }
}
