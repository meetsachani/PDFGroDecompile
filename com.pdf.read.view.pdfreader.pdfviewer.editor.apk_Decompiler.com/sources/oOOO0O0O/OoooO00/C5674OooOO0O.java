package oOOO0O0O.oOOOo00;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.oOOOOooO.C9485OooOoo;
import oOOO0O0O.oOOOOooO.o0OOO0o;

/* renamed from: oOOO0O0O.oOOOo00.OooOO0O  reason: case insensitive filesystem */
public final class C5674OooOO0O implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 backgroundThreadExecutorProvider;
    private final C2954HISPj7KHQ7 localDataSourceProvider;
    private final C2954HISPj7KHQ7 mainThreadExecutorProvider;
    private final C2954HISPj7KHQ7 requestProvider;
    private final C2954HISPj7KHQ7 supportUiStorageProvider;

    public C5674OooOO0O(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74, C2954HISPj7KHQ7 hISPj7KHQ75) {
        this.localDataSourceProvider = hISPj7KHQ7;
        this.supportUiStorageProvider = hISPj7KHQ72;
        this.requestProvider = hISPj7KHQ73;
        this.mainThreadExecutorProvider = hISPj7KHQ74;
        this.backgroundThreadExecutorProvider = hISPj7KHQ75;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.oOOOo00.OooO0O0, java.lang.Object] */
    public final Object get() {
        return new C5682OyIbF7L6XB((C5683R7N8DF4OVS) this.localDataSourceProvider.get(), new C5684SJowARcXwM(new C5686cWbN6pumKk((C9485OooOoo) this.requestProvider.get()), new C5661BsUTWEAMAI((Executor) this.mainThreadExecutorProvider.get(), (ExecutorService) this.backgroundThreadExecutorProvider.get(), (o0OOO0o) this.supportUiStorageProvider.get(), "remote_request_infos")), new Object());
    }
}
