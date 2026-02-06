package oOOO0O0O.oO0oooOO;

import java.io.IOException;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOO0o  reason: case insensitive filesystem */
public abstract class C8779OooOO0o implements Oooo000 {
    @NotNull
    private final Oooo000 delegate;

    public C8779OooOO0o(Oooo000 oooo000) {
        C8255OooO0o0.OooOOO0(oooo000, "delegate");
        this.delegate = oooo000;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_delegate  reason: not valid java name */
    public final Oooo000 m4429deprecated_delegate() {
        return this.delegate;
    }

    public void close() throws IOException {
        this.delegate.close();
    }

    @NotNull
    public final Oooo000 delegate() {
        return this.delegate;
    }

    public long read(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j) throws IOException {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
        return this.delegate.read(oyIbF7L6XB, j);
    }

    @NotNull
    public Oooo0 timeout() {
        return this.delegate.timeout();
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
