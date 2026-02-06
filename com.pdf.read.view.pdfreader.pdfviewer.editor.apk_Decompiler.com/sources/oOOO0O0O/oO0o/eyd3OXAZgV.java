package oOOO0O0O.oO0O;

import io.ktor.utils.io.jvm.javaio.BsUTWEAMAI;
import java.io.IOException;
import java.io.OutputStream;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class eyd3OXAZgV extends OutputStream {
    /* access modifiers changed from: private */
    @NotNull
    public final cWbN6pumKk channel;
    @NotNull
    private final BsUTWEAMAI loop;
    @Nullable
    private byte[] single;

    public eyd3OXAZgV(C8395OoooOoO ooooOoO, cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "channel");
        this.channel = cwbn6pumkk;
        this.loop = new BsUTWEAMAI(ooooOoO, this);
    }

    public final synchronized void close() {
        try {
            this.loop.OooO00o(io.ktor.utils.io.jvm.javaio.eyd3OXAZgV.CloseToken);
            this.loop.SJowARcXwM();
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    public final synchronized void flush() {
        this.loop.OooO00o(io.ktor.utils.io.jvm.javaio.eyd3OXAZgV.FlushToken);
    }

    public final synchronized void write(int i) {
        try {
            byte[] bArr = this.single;
            if (bArr == null) {
                bArr = new byte[1];
                this.single = bArr;
            }
            bArr[0] = (byte) i;
            this.loop.OyIbF7L6XB(0, 1, bArr);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void write(byte[] bArr, int i, int i2) {
        BsUTWEAMAI bsUTWEAMAI = this.loop;
        C8255OooO0o0.OooOO0(bArr);
        bsUTWEAMAI.OyIbF7L6XB(i, i2, bArr);
    }
}
