package io.ktor.client.plugins;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.random.HISPj7KHQ7;
import oOOO0O0O.oO0O00o0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class HttpRequestRetry$Configuration$exponentialDelay$1 extends Lambda implements Function2<OooOOO0, Integer, Long> {
    final /* synthetic */ double $base;
    final /* synthetic */ long $maxDelayMs;
    final /* synthetic */ long $randomizationMs;
    final /* synthetic */ cWbN6pumKk this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpRequestRetry$Configuration$exponentialDelay$1(double d, long j, cWbN6pumKk cwbn6pumkk, long j2) {
        super(2);
        this.$base = d;
        this.$maxDelayMs = j;
        this.this$0 = cwbn6pumkk;
        this.$randomizationMs = j2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((OooOOO0) obj, ((Number) obj2).intValue());
    }

    @NotNull
    public final Long invoke(@NotNull OooOOO0 oooOOO0, int i) {
        C8255OooO0o0.OooOOO0(oooOOO0, "$this$delayMillis");
        long min = Math.min(((long) Math.pow(this.$base, (double) i)) * 1000, this.$maxDelayMs);
        cWbN6pumKk cwbn6pumkk = this.this$0;
        long j = this.$randomizationMs;
        cwbn6pumkk.getClass();
        long j2 = 0;
        if (j != 0) {
            j2 = HISPj7KHQ7.Default.nextLong(j);
        }
        return Long.valueOf(j2 + min);
    }
}
