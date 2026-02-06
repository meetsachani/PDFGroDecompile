package oOOO0O0O.oOOOOoo;

import java.io.File;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOoo.o000oo  reason: case insensitive filesystem */
public final class C9439o000oo implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 fileProvider;
    private final C2954HISPj7KHQ7 serializerProvider;

    public C9439o000oo(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72) {
        this.fileProvider = hISPj7KHQ7;
        this.serializerProvider = hISPj7KHQ72;
    }

    public final Object get() {
        int i = C9420o000OoOo.HISPj7KHQ7;
        return new C9387o00000Oo(new File((File) this.fileProvider.get(), C9420o000OoOo.Wja3o2vx62("media_cache")), (C9369OoooOoO) this.serializerProvider.get());
    }
}
