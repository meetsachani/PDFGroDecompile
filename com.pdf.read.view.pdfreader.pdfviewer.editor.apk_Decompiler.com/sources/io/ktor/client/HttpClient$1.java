package io.ktor.client;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

final class HttpClient$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpClient$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(1);
        this.this$0 = hISPj7KHQ7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        if (th != null) {
            C6887OooO0oo.OooO0oo(this.this$0.OyIbF7L6XB(), (CancellationException) null);
        }
    }
}
