package oOOO0O0O.oOOOOoo;

import android.content.Context;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOoo.o000Ooo0  reason: case insensitive filesystem */
public final class C9422o000Ooo0 implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 contextProvider;
    private final C2954HISPj7KHQ7 serializerProvider;

    public C9422o000Ooo0(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72) {
        this.contextProvider = hISPj7KHQ7;
        this.serializerProvider = hISPj7KHQ72;
    }

    public final Object get() {
        return new C9375OooooOo(((Context) this.contextProvider.get()).getSharedPreferences(C9420o000OoOo.Wja3o2vx62("additional_sdk"), 0), (C9369OoooOoO) this.serializerProvider.get());
    }
}
