package androidx.work;

import androidx.work.impl.utils.futures.Wja3o2vx62;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class JobListenableFuture$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public JobListenableFuture$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(1);
        this.this$0 = hISPj7KHQ7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        if (th == null) {
            if (!this.this$0.underlying.isDone()) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } else if (th instanceof CancellationException) {
            this.this$0.underlying.cancel(true);
        } else {
            Wja3o2vx62 Wja3o2vx62 = this.this$0.underlying;
            Throwable cause = th.getCause();
            if (cause != null) {
                th = cause;
            }
            Wja3o2vx62.OooO0O0(th);
        }
    }
}
