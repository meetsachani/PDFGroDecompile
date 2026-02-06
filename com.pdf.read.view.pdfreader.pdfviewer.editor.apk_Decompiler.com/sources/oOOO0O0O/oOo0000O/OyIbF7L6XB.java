package oOOO0O0O.oOo0000O;

import java.io.InputStream;

public class OyIbF7L6XB implements C9720o00O0Oo0 {
    private boolean initialized = false;
    public final /* synthetic */ OooO00o o0000OO0;
    private final Runnable runnable;

    public OyIbF7L6XB(OooO00o oooO00o, Runnable runnable2) {
        this.o0000OO0 = oooO00o;
        this.runnable = runnable2;
    }

    public final InputStream next() {
        if (!this.initialized) {
            this.runnable.run();
            this.initialized = true;
        }
        return this.o0000OO0.appListener.R7N8DF4OVS();
    }
}
