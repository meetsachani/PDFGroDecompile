package okhttp3.internal.cache;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8778OooOO0O;
import oOOO0O0O.oO0oooOO.C8797OooOooO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public class FaultHidingSink extends C8778OooOO0O {
    private boolean hasErrors;
    @NotNull
    private final Function1<IOException, Unit> onException;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FaultHidingSink(@NotNull C8797OooOooO oooOooO, @NotNull Function1<? super IOException, Unit> function1) {
        super(oooOooO);
        C8255OooO0o0.OooOOO0(oooOooO, "delegate");
        C8255OooO0o0.OooOOO0(function1, "onException");
        this.onException = function1;
    }

    public void close() {
        if (!this.hasErrors) {
            try {
                super.close();
            } catch (IOException e) {
                this.hasErrors = true;
                this.onException.invoke(e);
            }
        }
    }

    public void flush() {
        if (!this.hasErrors) {
            try {
                super.flush();
            } catch (IOException e) {
                this.hasErrors = true;
                this.onException.invoke(e);
            }
        }
    }

    @NotNull
    public final Function1<IOException, Unit> getOnException() {
        return this.onException;
    }

    public void write(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "source");
        if (this.hasErrors) {
            oyIbF7L6XB.skip(j);
            return;
        }
        try {
            super.write(oyIbF7L6XB, j);
        } catch (IOException e) {
            this.hasErrors = true;
            this.onException.invoke(e);
        }
    }
}
