package oOOO0O0O.o0Oo0;

import androidx.annotation.Nullable;
import oOOO0O0O.o0OOo0O.C4182OoooOOo;
import oOOO0O0O.o0Oo0Oo0.C4663OooOOo0;
import oOOO0O0O.o0Oo0Oo0.C4666OooOo0O;
import oOOO0O0O.o0Oo0Oo0.OooO0OO;

/* renamed from: oOOO0O0O.o0Oo0.Oooooo0  reason: case insensitive filesystem */
public final class C4550Oooooo0 {
    private final OooO0OO dataSourceFactory;
    private C4666OooOo0O loadErrorHandlingPolicy = new C4663OooOOo0();
    @Nullable
    private Object tag;
    @Nullable
    private String trackId;
    private boolean treatLoadErrorsAsEndOfStream = true;

    public C4550Oooooo0(OooO0OO oooO0OO) {
        oooO0OO.getClass();
        this.dataSourceFactory = oooO0OO;
    }

    public final C4549Oooooo HISPj7KHQ7(C4182OoooOOo ooooOOo) {
        return new C4549Oooooo(this.trackId, ooooOOo, this.dataSourceFactory, this.loadErrorHandlingPolicy, this.treatLoadErrorsAsEndOfStream, this.tag);
    }

    public final void Wja3o2vx62(C4666OooOo0O oooOo0O) {
        if (oooOo0O == null) {
            oooOo0O = new C4663OooOOo0();
        }
        this.loadErrorHandlingPolicy = oooOo0O;
    }
}
