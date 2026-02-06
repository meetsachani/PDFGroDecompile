package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class j$c extends Lambda implements Function1<File, Long> {
    public static final j$c a = new j$c();

    public j$c() {
        super(1);
    }

    @NotNull
    /* renamed from: a */
    public final Long invoke(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "it");
        return Long.valueOf(file.length());
    }
}
