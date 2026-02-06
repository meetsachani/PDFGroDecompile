package oOOO0O0O.o00O0OO0;

import oOOO0O0O.o00O000.C1882OooOoo0;
import oOOO0O0O.o00O00OO.BsUTWEAMAI;
import oOOO0O0O.o00O0Oo0.C2151OooO0OO;
import oOOO0O0O.o00O0Oo0.C2152OooO0Oo;

public final class o0OoOo0 {
    private final BsUTWEAMAI dataSourceFactory;
    private C2152OooO0Oo loadErrorHandlingPolicy = new C2151OooO0OO();
    private Object tag;
    private String trackId;
    private boolean treatLoadErrorsAsEndOfStream = true;

    public o0OoOo0(BsUTWEAMAI bsUTWEAMAI) {
        bsUTWEAMAI.getClass();
        this.dataSourceFactory = bsUTWEAMAI;
    }

    public final C2127ooOO HISPj7KHQ7(C1882OooOoo0 oooOoo0) {
        return new C2127ooOO(this.trackId, oooOoo0, this.dataSourceFactory, this.loadErrorHandlingPolicy, this.treatLoadErrorsAsEndOfStream, this.tag);
    }

    public final void Wja3o2vx62(C2152OooO0Oo oooO0Oo) {
        if (oooO0Oo == null) {
            oooO0Oo = new C2151OooO0OO();
        }
        this.loadErrorHandlingPolicy = oooO0Oo;
    }
}
