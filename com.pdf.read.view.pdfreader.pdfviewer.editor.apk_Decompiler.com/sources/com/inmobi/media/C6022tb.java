package com.inmobi.media;

import com.inmobi.commons.utils.json.Constructor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.inmobi.media.tb  reason: case insensitive filesystem */
public abstract class C6022tb {
    public Constructor a;

    public C6022tb(Constructor constructor) {
        C8255OooO0o0.OooOOO0(constructor, "constructor");
        this.a = constructor;
    }

    @NotNull
    public final Constructor<Object> a() {
        return this.a;
    }

    public final void a(@NotNull Constructor<Object> constructor) {
        C8255OooO0o0.OooOOO0(constructor, "<set-?>");
        this.a = constructor;
    }
}
