package oOOO0O0O.oOo0000O;

import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOo0000O.o000oooo  reason: case insensitive filesystem */
public final class C9713o000oooo implements Runnable {
    public final /* synthetic */ C4022HISPj7KHQ7 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C9713o000oooo(C4022HISPj7KHQ7 hISPj7KHQ7, int i) {
        this.o0000OO0 = i;
        this.o0000OO = hISPj7KHQ7;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C4022HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO;
                ((o0O0ooO) hISPj7KHQ7.o0000OOO).isClosed = true;
                o0O0ooO o0o0ooo = (o0O0ooO) hISPj7KHQ7.o0000OOO;
                o0o0ooo.masterListener.OooO0Oo(o0o0ooo.savedCloseMasterListenerReason.status, o0o0ooo.savedCloseMasterListenerReason.progress, o0o0ooo.savedCloseMasterListenerReason.metadata);
                return;
            default:
                C4022HISPj7KHQ7 hISPj7KHQ72 = this.o0000OO;
                if (!((o0O0ooO) hISPj7KHQ72.o0000OOO).isClosed) {
                    ((o0O0ooO) hISPj7KHQ72.o0000OOO).masterListener.OooOOO0();
                    return;
                }
                return;
        }
    }
}
