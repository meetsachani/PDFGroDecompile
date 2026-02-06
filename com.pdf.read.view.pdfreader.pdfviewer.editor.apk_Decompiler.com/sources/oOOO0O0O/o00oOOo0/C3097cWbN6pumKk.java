package oOOO0O0O.o00oOOO0;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oooOO.C8778OooOO0O;
import oOOO0O0O.oO0oooOO.C8797OooOooO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00oOOO0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3097cWbN6pumKk extends C8778OooOO0O {
    private boolean hasErrors;
    private final Function1<IOException, Unit> onException;

    public C3097cWbN6pumKk(C8797OooOooO oooOooO, Function1 function1) {
        super(oooOooO);
        this.onException = function1;
    }

    public final void close() {
        try {
            super.close();
        } catch (IOException e) {
            this.hasErrors = true;
            this.onException.invoke(e);
        }
    }

    public final void flush() {
        try {
            super.flush();
        } catch (IOException e) {
            this.hasErrors = true;
            this.onException.invoke(e);
        }
    }

    public final void write(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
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
