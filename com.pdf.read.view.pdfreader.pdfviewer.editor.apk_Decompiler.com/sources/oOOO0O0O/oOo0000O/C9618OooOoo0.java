package oOOO0O0O.oOo0000O;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO00ooOo.C7562OooOO0O;
import oOOO0O0O.oO00ooOo.C7622o0000oO;

/* renamed from: oOOO0O0O.oOo0000O.OooOoo0  reason: case insensitive filesystem */
public final class C9618OooOoo0 implements Runnable {
    public final /* synthetic */ C9617OooOoo o0000OO0;
    private final long remainingNanos;

    public C9618OooOoo0(C9617OooOoo oooOoo, long j) {
        this.o0000OO0 = oooOoo;
        this.remainingNanos = j;
    }

    public final void run() {
        o0Oo0oo o0oo0oo = new o0Oo0oo();
        C9617OooOoo oooOoo = this.o0000OO0;
        oooOoo.stream.OooO00o(o0oo0oo);
        long abs = Math.abs(this.remainingNanos);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long nanos = abs / timeUnit.toNanos(1);
        long abs2 = Math.abs(this.remainingNanos) % timeUnit.toNanos(1);
        StringBuilder sb = new StringBuilder("deadline exceeded after ");
        if (this.remainingNanos < 0) {
            sb.append('-');
        }
        sb.append(nanos);
        Locale locale = Locale.US;
        sb.append(String.format(locale, ".%09d", new Object[]{Long.valueOf(abs2)}));
        sb.append("s. ");
        Long l = (Long) oooOoo.callOptions.SJowARcXwM(C7562OooOO0O.HISPj7KHQ7);
        sb.append(String.format(locale, "Name resolution delay %.9f seconds. ", new Object[]{Double.valueOf(l == null ? 0.0d : ((double) l.longValue()) / C9617OooOoo.NANO_TO_SECS)}));
        sb.append(o0oo0oo);
        oooOoo.stream.SJowARcXwM(C7622o0000oO.DxDJysLV5r.eyd3OXAZgV(sb.toString()));
    }
}
