package oOOO0O0O.oOOOOoo;

import java.io.File;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import okhttp3.Cache;

/* renamed from: oOOO0O0O.oOOOOoo.o000o0oo  reason: case insensitive filesystem */
public final class C9436o000o0oo implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 additionalSdkStorageProvider;
    private final C2954HISPj7KHQ7 belvedereDirProvider;
    private final C2954HISPj7KHQ7 cacheDirProvider;
    private final C2954HISPj7KHQ7 cacheProvider;
    private final C2954HISPj7KHQ7 dataDirProvider;
    private final C2954HISPj7KHQ7 identityStorageProvider;
    private final C2954HISPj7KHQ7 mediaCacheProvider;

    public C9436o000o0oo(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74, C2954HISPj7KHQ7 hISPj7KHQ75, C2954HISPj7KHQ7 hISPj7KHQ76, C2954HISPj7KHQ7 hISPj7KHQ77) {
        this.identityStorageProvider = hISPj7KHQ7;
        this.additionalSdkStorageProvider = hISPj7KHQ72;
        this.mediaCacheProvider = hISPj7KHQ73;
        this.cacheProvider = hISPj7KHQ74;
        this.cacheDirProvider = hISPj7KHQ75;
        this.dataDirProvider = hISPj7KHQ76;
        this.belvedereDirProvider = hISPj7KHQ77;
    }

    public final Object get() {
        Object obj = this.identityStorageProvider.get();
        Cache cache = (Cache) this.cacheProvider.get();
        C9351Oooo0 oooo0 = (C9351Oooo0) obj;
        int i = C9420o000OoOo.HISPj7KHQ7;
        return new o000OOo0(oooo0, (C9325OooO0o0) this.additionalSdkStorageProvider.get(), cache, (C9325OooO0o0) this.mediaCacheProvider.get(), (File) this.cacheDirProvider.get(), (File) this.dataDirProvider.get(), (File) this.belvedereDirProvider.get());
    }
}
