package io.ktor.client.engine.android;

import java.net.HttpURLConnection;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0O00.DxDJysLV5r;
import org.jetbrains.annotations.NotNull;

public final class eyd3OXAZgV extends DxDJysLV5r {
    private int connectTimeout = DefaultOggSeeker.MATCH_BYTE_RANGE;
    @NotNull
    private Function1<? super HttpURLConnection, Unit> requestConfig = AndroidEngineConfig$requestConfig$1.INSTANCE;
    private int socketTimeout = DefaultOggSeeker.MATCH_BYTE_RANGE;
    @NotNull
    private Function1<? super HttpsURLConnection, Unit> sslManager = AndroidEngineConfig$sslManager$1.INSTANCE;

    public final Function1 BsUTWEAMAI() {
        return this.sslManager;
    }

    public final int DxDJysLV5r() {
        return this.socketTimeout;
    }

    public final int Wja3o2vx62() {
        return this.connectTimeout;
    }

    public final Function1 eyd3OXAZgV() {
        return this.requestConfig;
    }
}
