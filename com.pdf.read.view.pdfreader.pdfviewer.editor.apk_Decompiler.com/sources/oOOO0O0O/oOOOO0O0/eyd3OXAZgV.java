package oOOO0O0O.oOOOO0O0;

import com.ironsource.d9;
import java.io.PrintStream;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.koin.core.logger.Level;

public final class eyd3OXAZgV extends Wja3o2vx62 {
    private final PrintStream printer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public eyd3OXAZgV(Level level) {
        super(level);
        C8255OooO0o0.OooOOO0(level, "level");
        this.printer = level.compareTo(Level.WARNING) >= 0 ? System.err : System.out;
    }

    public final void Wja3o2vx62(Level level, String str) {
        C8255OooO0o0.OooOOO0(level, "level");
        C8255OooO0o0.OooOOO0(str, "msg");
        PrintStream printStream = this.printer;
        printStream.println(d9.i.d + level + "] [Koin] " + str);
    }
}
