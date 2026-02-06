package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public interface Dns {
    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;
    @NotNull
    public static final Dns SYSTEM = new Companion.DnsSystem();

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static final class DnsSystem implements Dns {
            @NotNull
            public List<InetAddress> lookup(@NotNull String str) {
                C8255OooO0o0.OooOOO0(str, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    C8255OooO0o0.OooOO0o(allByName, "getAllByName(hostname)");
                    return C8179OooO0oO.o000000(allByName);
                } catch (NullPointerException e) {
                    UnknownHostException unknownHostException = new UnknownHostException(C8255OooO0o0.OoooOoO(str, "Broken system behaviour for dns lookup of "));
                    unknownHostException.initCause(e);
                    throw unknownHostException;
                }
            }
        }

        private Companion() {
        }
    }

    @NotNull
    List<InetAddress> lookup(@NotNull String str) throws UnknownHostException;
}
