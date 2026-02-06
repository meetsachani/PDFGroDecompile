package oOOO0O0O.oO0oooOO;

import java.io.IOException;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOO0O  reason: case insensitive filesystem */
public abstract class C8778OooOO0O implements C8797OooOooO {
    @NotNull
    private final C8797OooOooO delegate;

    public C8778OooOO0O(C8797OooOooO oooOooO) {
        C8255OooO0o0.OooOOO0(oooOooO, "delegate");
        this.delegate = oooOooO;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_delegate  reason: not valid java name */
    public final C8797OooOooO m4428deprecated_delegate() {
        return this.delegate;
    }

    public void close() {
        this.delegate.close();
    }

    @NotNull
    public final C8797OooOooO delegate() {
        return this.delegate;
    }

    public void flush() throws IOException {
        this.delegate.flush();
    }

    @NotNull
    public Oooo0 timeout() {
        return this.delegate.timeout();
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    public void write(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j) throws IOException {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "source");
        this.delegate.write(oyIbF7L6XB, j);
    }
}
