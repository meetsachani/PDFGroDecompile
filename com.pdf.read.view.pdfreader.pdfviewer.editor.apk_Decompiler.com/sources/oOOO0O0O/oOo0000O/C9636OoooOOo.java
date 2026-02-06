package oOOO0O0O.oOo0000O;

/* renamed from: oOOO0O0O.oOo0000O.OoooOOo  reason: case insensitive filesystem */
public final class C9636OoooOOo implements Runnable {
    public final /* synthetic */ C9639OoooOoo o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C9636OoooOOo(C9639OoooOoo ooooOoo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = ooooOoo;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.realStream.request();
                return;
            case 1:
                this.o0000OO.realStream.OooO0O0();
                return;
            case 2:
                this.o0000OO.eyd3OXAZgV();
                return;
            case 3:
                this.o0000OO.realStream.flush();
                return;
            default:
                this.o0000OO.realStream.OooOO0O();
                return;
        }
    }
}
