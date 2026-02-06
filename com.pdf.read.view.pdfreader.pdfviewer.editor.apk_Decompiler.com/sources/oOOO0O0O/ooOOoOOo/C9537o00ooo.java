package oOOO0O0O.oOOOOooO;

import java.io.File;
import java.io.IOException;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.o0O0oOOO.BsUTWEAMAI;
import oOOO0O0O.oOOOOoo.C9344OooOoO0;
import oOOO0O0O.oOOOOoo.C9370OoooOoo;
import oOOO0O0O.oOOOOoo.o000OOo0;

/* renamed from: oOOO0O0O.oOOOOooO.o00ooo  reason: case insensitive filesystem */
public final class C9537o00ooo implements C2954HISPj7KHQ7 {
    private final C9515OoooooO module;
    private final C2954HISPj7KHQ7 sessionStorageProvider;

    public C9537o00ooo(C9515OoooooO ooooooO, C9344OooOoO0 oooOoO0) {
        this.module = ooooooO;
        this.sessionStorageProvider = oooOoO0;
    }

    public final Object get() {
        BsUTWEAMAI bsUTWEAMAI;
        C9515OoooooO ooooooO = this.module;
        C9370OoooOoo ooooOoo = (C9370OoooOoo) this.sessionStorageProvider.get();
        ooooooO.getClass();
        try {
            bsUTWEAMAI = BsUTWEAMAI.OyIbF7L6XB(new File(((o000OOo0) ooooOoo).DxDJysLV5r(), "request"), 20971520);
        } catch (IOException e) {
            e.printStackTrace();
            bsUTWEAMAI = null;
        }
        HISPj7KHQ7.OooO0Oo(bsUTWEAMAI);
        return bsUTWEAMAI;
    }
}
