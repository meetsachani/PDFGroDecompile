package com.moloco.sdk.internal.publisher.nativead.parser;

import android.content.Context;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt", f = "PrepareNativeAssets.kt", l = {37, 58}, m = "prepareNativeAssets-exY8QGI")
public final class c$b extends ContinuationImpl {
    public long a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6336b;
    public Object c;
    public /* synthetic */ Object d;
    public int e;

    public c$b(C9872eyd3OXAZgV<? super c$b> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.d = obj;
        this.e |= Integer.MIN_VALUE;
        return C5505OooOOO0.OooOoO0((Context) null, (List) null, 0, this);
    }
}
