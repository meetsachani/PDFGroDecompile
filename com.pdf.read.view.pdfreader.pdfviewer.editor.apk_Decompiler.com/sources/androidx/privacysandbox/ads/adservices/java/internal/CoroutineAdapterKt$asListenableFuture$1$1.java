package androidx.privacysandbox.ads.adservices.java.internal;

import androidx.concurrent.futures.Wja3o2vx62;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.C8370OooOoO0;

final class CoroutineAdapterKt$asListenableFuture$1$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ Wja3o2vx62 $completer;
    final /* synthetic */ C8370OooOoO0 $this_asListenableFuture;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoroutineAdapterKt$asListenableFuture$1$1(Wja3o2vx62 wja3o2vx62, C8370OooOoO0 oooOoO0) {
        super(1);
        this.$completer = wja3o2vx62;
        this.$this_asListenableFuture = oooOoO0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        if (th == null) {
            this.$completer.Wja3o2vx62(this.$this_asListenableFuture.OyIbF7L6XB());
        } else if (th instanceof CancellationException) {
            this.$completer.eyd3OXAZgV();
        } else {
            this.$completer.DxDJysLV5r(th);
        }
    }
}
