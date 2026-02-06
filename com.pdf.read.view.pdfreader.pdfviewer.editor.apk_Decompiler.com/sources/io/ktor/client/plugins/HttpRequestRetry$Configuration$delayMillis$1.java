package io.ktor.client.plugins;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00o0.OooOOO0;

final class HttpRequestRetry$Configuration$delayMillis$1 extends Lambda implements Function2<OooOOO0, Integer, Long> {
    final /* synthetic */ Function2<OooOOO0, Integer, Long> $block;
    final /* synthetic */ boolean $respectRetryAfterHeader;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpRequestRetry$Configuration$delayMillis$1(boolean z, Function2<? super OooOOO0, ? super Integer, Long> function2) {
        super(2);
        this.$respectRetryAfterHeader = z;
        this.$block = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((OooOOO0) obj, ((Number) obj2).intValue());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001f, code lost:
        r0 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0OOO0o((r0 = (r0 = r0.HISPj7KHQ7()).eyd3OXAZgV(oOOO0O0O.oO0O0O.OooOO0.OooOO0o())));
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Long invoke(@org.jetbrains.annotations.NotNull oOOO0O0O.oO0O00o0.OooOOO0 r5, int r6) {
        /*
            r4 = this;
            java.lang.String r0 = "$this$null"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            boolean r0 = r4.$respectRetryAfterHeader
            if (r0 == 0) goto L_0x0051
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r0 = r5.HISPj7KHQ7()
            if (r0 == 0) goto L_0x0032
            oOOO0O0O.oO0O0O.OooO0oO r0 = r0.HISPj7KHQ7()
            if (r0 == 0) goto L_0x0032
            java.lang.String r1 = oOOO0O0O.oO0O0O.OooOO0.OooOO0o()
            java.lang.String r0 = r0.eyd3OXAZgV(r1)
            if (r0 == 0) goto L_0x0032
            java.lang.Long r0 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0OOO0o(r0)
            if (r0 == 0) goto L_0x0032
            long r0 = r0.longValue()
            r2 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r2
            long r0 = r0 * r2
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            goto L_0x0033
        L_0x0032:
            r0 = 0
        L_0x0033:
            kotlin.jvm.functions.Function2<oOOO0O0O.oO0O00o0.OooOOO0, java.lang.Integer, java.lang.Long> r1 = r4.$block
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r5 = r1.invoke(r5, r6)
            java.lang.Number r5 = (java.lang.Number) r5
            long r5 = r5.longValue()
            if (r0 == 0) goto L_0x004a
            long r0 = r0.longValue()
            goto L_0x004c
        L_0x004a:
            r0 = 0
        L_0x004c:
            long r5 = java.lang.Math.max(r5, r0)
            goto L_0x0061
        L_0x0051:
            kotlin.jvm.functions.Function2<oOOO0O0O.oO0O00o0.OooOOO0, java.lang.Integer, java.lang.Long> r0 = r4.$block
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r5 = r0.invoke(r5, r6)
            java.lang.Number r5 = (java.lang.Number) r5
            long r5 = r5.longValue()
        L_0x0061:
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpRequestRetry$Configuration$delayMillis$1.invoke(oOOO0O0O.oO0O00o0.OooOOO0, int):java.lang.Long");
    }
}
