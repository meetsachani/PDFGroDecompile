package io.ktor.client;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00.HISPj7KHQ7;
import org.jetbrains.annotations.Nullable;

final class HttpClientKt$HttpClient$2 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ HISPj7KHQ7 $engine;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpClientKt$HttpClient$2(HISPj7KHQ7 hISPj7KHQ7) {
        super(1);
        this.$engine = hISPj7KHQ7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        this.$engine.close();
    }
}
