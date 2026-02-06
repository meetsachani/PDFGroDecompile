package okhttp3.internal.http1;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okhttp3.Headers;
import org.jetbrains.annotations.NotNull;

public final class HeadersReader {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final int HEADER_LIMIT = 262144;
    private long headerLimit = 262144;
    @NotNull
    private final C8770OooO0O0 source;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public HeadersReader(@NotNull C8770OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "source");
        this.source = oooO0O0;
    }

    @NotNull
    public final C8770OooO0O0 getSource() {
        return this.source;
    }

    @NotNull
    public final Headers readHeaders() {
        Headers.Builder builder = new Headers.Builder();
        while (true) {
            String readLine = readLine();
            if (readLine.length() == 0) {
                return builder.build();
            }
            builder.addLenient$okhttp(readLine);
        }
    }

    @NotNull
    public final String readLine() {
        String OooOo0 = this.source.OooOo0(this.headerLimit);
        this.headerLimit -= (long) OooOo0.length();
        return OooOo0;
    }
}
