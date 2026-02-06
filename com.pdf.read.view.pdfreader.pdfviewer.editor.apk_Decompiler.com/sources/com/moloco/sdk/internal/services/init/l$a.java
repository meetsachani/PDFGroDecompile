package com.moloco.sdk.internal.services.init;

import com.moloco.sdk.publisher.MediationInfo;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.init.InitServiceImpl", f = "InitService.kt", l = {93, 106}, m = "fetchInitResponse")
public final class l$a extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6398b;
    public Object c;
    public /* synthetic */ Object d;
    public final /* synthetic */ SJowARcXwM e;
    public int f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l$a(SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super l$a> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.e = sJowARcXwM;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.eyd3OXAZgV((String) null, (MediationInfo) null, this);
    }
}
