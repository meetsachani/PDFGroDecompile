package io.ktor.utils.io;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

final class ByteBufferChannel$attachJob$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteBufferChannel$attachJob$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(1);
        this.this$0 = hISPj7KHQ7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        this.this$0.attachedJob = null;
        if (th != null) {
            HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
            Throwable th2 = th;
            while (true) {
                if (th2 instanceof CancellationException) {
                    if (th2.equals(th2.getCause())) {
                        break;
                    }
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        break;
                    }
                    th2 = cause;
                } else {
                    break;
                }
            }
            th = th2;
            hISPj7KHQ7.BsUTWEAMAI(th);
        }
    }
}
