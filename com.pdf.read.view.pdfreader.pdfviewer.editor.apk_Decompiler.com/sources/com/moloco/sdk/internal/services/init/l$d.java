package com.moloco.sdk.internal.services.init;

import com.moloco.sdk.publisher.MediationInfo;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.init.InitServiceImpl", f = "InitService.kt", l = {67}, m = "performInit")
public final class l$d extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6401b;
    public final /* synthetic */ SJowARcXwM c;
    public int d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l$d(SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super l$d> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.c = sJowARcXwM;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f6401b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.HISPj7KHQ7((String) null, (MediationInfo) null, this);
    }
}
