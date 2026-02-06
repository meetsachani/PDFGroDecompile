package okhttp3;

import com.ironsource.d9;
import java.io.IOException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");
    
    @NotNull
    public static final Companion Companion = null;
    /* access modifiers changed from: private */
    @NotNull
    public final String protocol;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Protocol get(@NotNull String str) throws IOException {
            C8255OooO0o0.OooOOO0(str, d9.i.C);
            Protocol protocol = Protocol.HTTP_1_0;
            if (!str.equals(protocol.protocol)) {
                protocol = Protocol.HTTP_1_1;
                if (!str.equals(protocol.protocol)) {
                    protocol = Protocol.H2_PRIOR_KNOWLEDGE;
                    if (!str.equals(protocol.protocol)) {
                        protocol = Protocol.HTTP_2;
                        if (!str.equals(protocol.protocol)) {
                            protocol = Protocol.SPDY_3;
                            if (!str.equals(protocol.protocol)) {
                                protocol = Protocol.QUIC;
                                if (!str.equals(protocol.protocol)) {
                                    throw new IOException(C8255OooO0o0.OoooOoO(str, "Unexpected protocol: "));
                                }
                            }
                        }
                    }
                }
            }
            return protocol;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    static {
        Companion = new Companion((C8263OyIbF7L6XB) null);
    }

    private Protocol(String str) {
        this.protocol = str;
    }

    @NotNull
    public static final Protocol get(@NotNull String str) throws IOException {
        return Companion.get(str);
    }

    @NotNull
    public String toString() {
        return this.protocol;
    }
}
