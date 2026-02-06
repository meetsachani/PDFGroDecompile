package oOOO0O0O.oOOO0OOO;

import android.util.Log;
import java.util.logging.Level;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOOO0OO.C9215SJowARcXwM;

public final class eyd3OXAZgV implements C9215SJowARcXwM {
    private final String tag = "EventBus";

    public static int HISPj7KHQ7(Level level) {
        int intValue = level.intValue();
        if (intValue < 800) {
            return intValue < 500 ? 2 : 3;
        }
        if (intValue < 900) {
            return 4;
        }
        return intValue < 1000 ? 5 : 6;
    }

    public final void SJowARcXwM(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(HISPj7KHQ7(level), this.tag, str);
        }
    }

    public final void cWbN6pumKk(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            int HISPj7KHQ7 = HISPj7KHQ7(level);
            String str2 = this.tag;
            StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "\n");
            OooOO0o.append(Log.getStackTraceString(th));
            Log.println(HISPj7KHQ7, str2, OooOO0o.toString());
        }
    }
}
