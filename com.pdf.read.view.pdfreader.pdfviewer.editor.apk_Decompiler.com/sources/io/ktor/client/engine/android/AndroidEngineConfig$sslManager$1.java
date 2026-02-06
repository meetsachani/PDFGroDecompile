package io.ktor.client.engine.android;

import javax.net.ssl.HttpsURLConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class AndroidEngineConfig$sslManager$1 extends Lambda implements Function1<HttpsURLConnection, Unit> {
    public static final AndroidEngineConfig$sslManager$1 INSTANCE = new AndroidEngineConfig$sslManager$1();

    public AndroidEngineConfig$sslManager$1() {
        super(1);
    }

    public final void invoke(@NotNull HttpsURLConnection httpsURLConnection) {
        C8255OooO0o0.OooOOO0(httpsURLConnection, "it");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((HttpsURLConnection) obj);
        return Unit.INSTANCE;
    }
}
