package oOOO0O0O.oO00ooOo;

import java.util.logging.Level;
import java.util.logging.Logger;

public final class o0000OO extends C7570OooOOoo {
    public static final ThreadLocal HISPj7KHQ7 = new ThreadLocal();
    private static final Logger log = Logger.getLogger(o0000OO.class.getName());

    public final void HISPj7KHQ7(C7573OooOo00 oooOo00, C7573OooOo00 oooOo002) {
        ThreadLocal threadLocal = HISPj7KHQ7;
        C7573OooOo00 oooOo003 = (C7573OooOo00) threadLocal.get();
        if (oooOo003 == null) {
            oooOo003 = C7573OooOo00.Wja3o2vx62;
        }
        if (oooOo003 != oooOo00) {
            log.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (oooOo002 != C7573OooOo00.Wja3o2vx62) {
            threadLocal.set(oooOo002);
        } else {
            threadLocal.set((Object) null);
        }
    }
}
