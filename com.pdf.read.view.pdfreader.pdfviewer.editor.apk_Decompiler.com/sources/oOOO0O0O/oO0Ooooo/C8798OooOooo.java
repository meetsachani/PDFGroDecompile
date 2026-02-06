package oOOO0O0O.oO0oooOO;

import com.ironsource.e4;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOooo  reason: case insensitive filesystem */
public final class C8798OooOooo extends C8804R7N8DF4OVS {
    @NotNull
    private final Socket socket;

    public C8798OooOooo(Socket socket2) {
        C8255OooO0o0.OooOOO0(socket2, "socket");
        this.socket = socket2;
    }

    public final IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(e4.f);
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    public final void timedOut() {
        try {
            this.socket.close();
        } catch (Exception e) {
            Logger HISPj7KHQ7 = C8788OooOo0.logger;
            Level level = Level.WARNING;
            HISPj7KHQ7.log(level, "Failed to close timed out socket " + this.socket, e);
        } catch (AssertionError e2) {
            if (SJowARcXwM.OooOo0(e2)) {
                Logger HISPj7KHQ72 = C8788OooOo0.logger;
                Level level2 = Level.WARNING;
                HISPj7KHQ72.log(level2, "Failed to close timed out socket " + this.socket, e2);
                return;
            }
            throw e2;
        }
    }
}
