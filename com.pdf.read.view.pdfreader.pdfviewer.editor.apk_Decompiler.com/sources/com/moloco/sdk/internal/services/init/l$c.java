package com.moloco.sdk.internal.services.init;

import com.moloco.sdk.publisher.MediationInfo;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.init.InitServiceImpl", f = "InitService.kt", l = {133, 142, 144, 181, 194}, m = "fetchServerInitResponse$moloco_sdk_release")
public final class l$c extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6400b;
    public Object c;
    public Object d;
    public Object e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public /* synthetic */ Object j;
    public final /* synthetic */ SJowARcXwM k;
    public int l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l$c(SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super l$c> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.k = sJowARcXwM;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.k.Wja3o2vx62((String) null, (MediationInfo) null, false, this);
    }
}
