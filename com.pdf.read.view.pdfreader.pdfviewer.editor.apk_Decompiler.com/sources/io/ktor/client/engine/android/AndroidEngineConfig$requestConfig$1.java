package io.ktor.client.engine.android;

import java.net.HttpURLConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class AndroidEngineConfig$requestConfig$1 extends Lambda implements Function1<HttpURLConnection, Unit> {
    public static final AndroidEngineConfig$requestConfig$1 INSTANCE = new AndroidEngineConfig$requestConfig$1();

    public AndroidEngineConfig$requestConfig$1() {
        super(1);
    }

    public final void invoke(@NotNull HttpURLConnection httpURLConnection) {
        C8255OooO0o0.OooOOO0(httpURLConnection, "$this$null");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((HttpURLConnection) obj);
        return Unit.INSTANCE;
    }
}
