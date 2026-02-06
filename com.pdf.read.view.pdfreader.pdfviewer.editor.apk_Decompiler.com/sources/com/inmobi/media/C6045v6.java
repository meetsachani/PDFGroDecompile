package com.inmobi.media;

import com.inmobi.commons.utils.json.Constructor;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.inmobi.media.v6  reason: case insensitive filesystem */
public final class C6045v6 extends C6022tb {

    /* renamed from: b  reason: collision with root package name */
    public final Class f4582b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6045v6(@NotNull Constructor<List<Object>> constructor, @NotNull Class<Object> cls) {
        super(constructor);
        C8255OooO0o0.OooOOO0(constructor, "constructor");
        C8255OooO0o0.OooOOO0(cls, "valueClass");
        this.f4582b = cls;
    }

    @NotNull
    public final List<Object> b() {
        return (List) a().construct();
    }

    @NotNull
    public final Class<Object> c() {
        return this.f4582b;
    }
}
