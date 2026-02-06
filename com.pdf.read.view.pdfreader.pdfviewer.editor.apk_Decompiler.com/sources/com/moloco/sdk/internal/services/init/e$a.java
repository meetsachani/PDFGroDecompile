package com.moloco.sdk.internal.services.init;

import com.moloco.sdk.publisher.MediationInfo;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.init.InitApiImpl", f = "InitApi.kt", l = {65, 141, 93}, m = "invoke")
public final class e$a extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6391b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public /* synthetic */ Object g;
    public final /* synthetic */ eyd3OXAZgV h;
    public int i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$a(eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super e$a> eyd3oxazgv2) {
        super(eyd3oxazgv2);
        this.h = eyd3oxazgv;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return this.h.HISPj7KHQ7((String) null, (MediationInfo) null, this);
    }
}
