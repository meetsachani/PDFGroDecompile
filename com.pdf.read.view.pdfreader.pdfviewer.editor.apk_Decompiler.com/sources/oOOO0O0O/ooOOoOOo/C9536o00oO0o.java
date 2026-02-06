package oOOO0O0O.oOOOOooO;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.oOOOo00.C5661BsUTWEAMAI;
import oOOO0O0O.oOOOo00.C5683R7N8DF4OVS;

/* renamed from: oOOO0O0O.oOOOOooO.o00oO0o  reason: case insensitive filesystem */
public final class C9536o00oO0o implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 backgroundThreadExecutorProvider;
    private final C2954HISPj7KHQ7 mainThreadExecutorProvider;
    private final C9515OoooooO module;
    private final C2954HISPj7KHQ7 supportUiStorageProvider;

    public C9536o00oO0o(C9515OoooooO ooooooO, C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73) {
        this.module = ooooooO;
        this.supportUiStorageProvider = hISPj7KHQ7;
        this.mainThreadExecutorProvider = hISPj7KHQ72;
        this.backgroundThreadExecutorProvider = hISPj7KHQ73;
    }

    public final Object get() {
        C9515OoooooO ooooooO = this.module;
        Executor executor = (Executor) this.mainThreadExecutorProvider.get();
        ExecutorService executorService = (ExecutorService) this.backgroundThreadExecutorProvider.get();
        ooooooO.getClass();
        return new C5683R7N8DF4OVS(new C5661BsUTWEAMAI(executor, executorService, (o0OOO0o) this.supportUiStorageProvider.get(), "local_request_infos"));
    }
}
