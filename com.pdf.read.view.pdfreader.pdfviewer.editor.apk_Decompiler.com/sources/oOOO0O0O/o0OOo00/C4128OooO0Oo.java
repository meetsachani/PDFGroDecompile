package oOOO0O0O.o0OOo00;

import java.util.concurrent.Executor;
import oOOO0O0O.o0OOOoo.C4108Wja3o2vx62;
import oOOO0O0O.o0OOo00O.BsUTWEAMAI;
import oOOO0O0O.o0OOo00o.C4137Wja3o2vx62;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOo00.OooO0Oo  reason: case insensitive filesystem */
public final class C4128OooO0Oo implements C4108Wja3o2vx62 {
    private final C8196HISPj7KHQ7 executorProvider;
    private final C8196HISPj7KHQ7 guardProvider;
    private final C8196HISPj7KHQ7 schedulerProvider;
    private final C8196HISPj7KHQ7 storeProvider;

    public C4128OooO0Oo(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74) {
        this.executorProvider = hISPj7KHQ7;
        this.storeProvider = hISPj7KHQ72;
        this.schedulerProvider = hISPj7KHQ73;
        this.guardProvider = hISPj7KHQ74;
    }

    public final Object get() {
        return new OooO0OO((Executor) this.executorProvider.get(), (BsUTWEAMAI) this.storeProvider.get(), (C4129OooO0o0) this.schedulerProvider.get(), (C4137Wja3o2vx62) this.guardProvider.get());
    }
}
