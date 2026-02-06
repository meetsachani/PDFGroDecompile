package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8783OooOOOo;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import okhttp3.internal.http2.Settings;
import org.jetbrains.annotations.NotNull;

public final class MessageInflater implements Closeable {
    @NotNull
    private final C8803OyIbF7L6XB deflatedBytes;
    @NotNull
    private final Inflater inflater;
    @NotNull
    private final C8783OooOOOo inflaterSource;
    private final boolean noContextTakeover;

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object, oOOO0O0O.oO0oooOO.Oooo000] */
    public MessageInflater(boolean z) {
        this.noContextTakeover = z;
        ? obj = new Object();
        this.deflatedBytes = obj;
        Inflater inflater2 = new Inflater(true);
        this.inflater = inflater2;
        this.inflaterSource = new C8783OooOOOo(SJowARcXwM.OooO0Oo(obj), inflater2);
    }

    public void close() throws IOException {
        this.inflaterSource.close();
    }

    public final void inflate(@NotNull C8803OyIbF7L6XB oyIbF7L6XB) throws IOException {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "buffer");
        if (this.deflatedBytes.o000oOoO() == 0) {
            if (this.noContextTakeover) {
                this.inflater.reset();
            }
            this.deflatedBytes.Ooooo0o(oyIbF7L6XB);
            this.deflatedBytes.o0000O0O(Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            long o000oOoO = this.deflatedBytes.o000oOoO() + this.inflater.getBytesRead();
            do {
                this.inflaterSource.Wja3o2vx62(oyIbF7L6XB, Long.MAX_VALUE);
            } while (this.inflater.getBytesRead() < o000oOoO);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
