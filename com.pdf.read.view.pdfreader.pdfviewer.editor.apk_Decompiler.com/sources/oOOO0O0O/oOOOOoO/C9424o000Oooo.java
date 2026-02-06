package oOOO0O0O.oOOOOoo;

import java.io.File;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import okhttp3.Cache;

/* renamed from: oOOO0O0O.oOOOOoo.o000Oooo  reason: case insensitive filesystem */
public final class C9424o000Oooo implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 fileProvider;

    public C9424o000Oooo(C2954HISPj7KHQ7 hISPj7KHQ7) {
        this.fileProvider = hISPj7KHQ7;
    }

    public final Object get() {
        int i = C9420o000OoOo.HISPj7KHQ7;
        return new Cache(new File((File) this.fileProvider.get(), C9420o000OoOo.Wja3o2vx62("response_cache")), 20971520);
    }
}
