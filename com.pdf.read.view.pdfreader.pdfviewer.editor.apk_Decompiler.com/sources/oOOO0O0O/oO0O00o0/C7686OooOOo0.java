package oOOO0O0O.oO0O00o0;

import io.ktor.client.plugins.HISPj7KHQ7;
import io.ktor.client.plugins.cWbN6pumKk;
import io.ktor.client.request.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0o.C7719HISPj7KHQ7;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O00o0.OooOOo0  reason: case insensitive filesystem */
public final class C7686OooOOo0 {
    public static final HISPj7KHQ7 HISPj7KHQ7 = new HISPj7KHQ7(5);
    /* access modifiers changed from: private */
    @NotNull
    public static final C7719HISPj7KHQ7 HttpRequestRetryEvent = new Object();
    /* access modifiers changed from: private */
    @NotNull
    public static final C7721HISPj7KHQ7 key = new C7721HISPj7KHQ7("RetryFeature");
    /* access modifiers changed from: private */
    @NotNull
    public final Function2<Long, C9872eyd3OXAZgV<? super Unit>, Object> delay;
    /* access modifiers changed from: private */
    @NotNull
    public final Function2<OooOOO0, Integer, Long> delayMillis;
    /* access modifiers changed from: private */
    public final int maxRetries;
    /* access modifiers changed from: private */
    @NotNull
    public final Function2<OooOOO, Wja3o2vx62, Unit> modifyRequest;
    /* access modifiers changed from: private */
    @NotNull
    public final Function3<C7684OooOOOo, oOOO0O0O.oO0O0O0.Wja3o2vx62, C9972eyd3OXAZgV, Boolean> shouldRetry;
    /* access modifiers changed from: private */
    @NotNull
    public final Function3<C7684OooOOOo, Wja3o2vx62, Throwable, Boolean> shouldRetryOnException;

    public C7686OooOOo0(cWbN6pumKk cwbn6pumkk) {
        Function3<C7684OooOOOo, oOOO0O0O.oO0O0O0.Wja3o2vx62, C9972eyd3OXAZgV, Boolean> function3 = cwbn6pumkk.HISPj7KHQ7;
        if (function3 != null) {
            this.shouldRetry = function3;
            Function3<C7684OooOOOo, Wja3o2vx62, Throwable, Boolean> function32 = cwbn6pumkk.Wja3o2vx62;
            if (function32 != null) {
                this.shouldRetryOnException = function32;
                Function2<OooOOO0, Integer, Long> function2 = cwbn6pumkk.eyd3OXAZgV;
                if (function2 != null) {
                    this.delayMillis = function2;
                    this.delay = cwbn6pumkk.Wja3o2vx62();
                    this.maxRetries = cwbn6pumkk.eyd3OXAZgV();
                    this.modifyRequest = cwbn6pumkk.DxDJysLV5r();
                    return;
                }
                C8255OooO0o0.Ooooo00("delayMillis");
                throw null;
            }
            C8255OooO0o0.Ooooo00("shouldRetryOnException");
            throw null;
        }
        C8255OooO0o0.Ooooo00("shouldRetry");
        throw null;
    }
}
