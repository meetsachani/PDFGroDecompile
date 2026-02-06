package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import java.io.File;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.ChunkedMediaDownloaderImpl", f = "ChunkedMediaDownloader.kt", l = {275, 277}, m = "writeChunkToFile")
public final class b$e extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6480b;
    public Object c;
    public /* synthetic */ Object d;
    public final /* synthetic */ HISPj7KHQ7 e;
    public int f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$e(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super b$e> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.e = hISPj7KHQ7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return HISPj7KHQ7.R7N8DF4OVS(this.e, (File) null, (C9972eyd3OXAZgV) null, this);
    }
}
