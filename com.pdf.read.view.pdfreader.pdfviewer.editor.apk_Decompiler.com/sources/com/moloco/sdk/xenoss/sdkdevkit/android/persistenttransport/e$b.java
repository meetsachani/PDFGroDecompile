package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import com.moloco.sdk.xenoss.sdkdevkit.android.core.a$a;
import io.ktor.client.HISPj7KHQ7;
import io.ktor.client.request.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O00o0.OooOo;
import oOOO0O0O.oO0O0O.OooOOO0;
import oOOO0O0O.oO0O0O.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.HttpRequestClientKt$sendGetRequest$2", f = "HttpRequestClient.kt", l = {72}, m = "invokeSuspend")
public final class e$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Boolean>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HISPj7KHQ7 f6812b;
    public final /* synthetic */ String c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$b(HISPj7KHQ7 hISPj7KHQ7, String str, C9872eyd3OXAZgV<? super e$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6812b = hISPj7KHQ7;
        this.c = str;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
        return ((e$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new e$b(this.f6812b, this.c, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        boolean z = true;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 hISPj7KHQ7 = this.f6812b;
            String str = this.c;
            io.ktor.client.request.Wja3o2vx62 wja3o2vx62 = new io.ktor.client.request.Wja3o2vx62();
            eyd3OXAZgV.Wja3o2vx62(wja3o2vx62, str);
            OooOo.eyd3OXAZgV(wja3o2vx62, new a$a(5000));
            int i2 = OooOOO0.HISPj7KHQ7;
            wja3o2vx62.OooO0o0(OooOOO0.Get);
            io.ktor.client.statement.Wja3o2vx62 wja3o2vx622 = new io.ktor.client.statement.Wja3o2vx62(wja3o2vx62, hISPj7KHQ7);
            this.a = 1;
            obj = wja3o2vx622.eyd3OXAZgV(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OooOOOO R7N8DF4OVS = ((C9972eyd3OXAZgV) obj).R7N8DF4OVS();
        int i3 = OooOOOO.o0000OO0;
        if (!C8255OooO0o0.OooO0o(R7N8DF4OVS, OooOOOO.OK) && !C8255OooO0o0.OooO0o(R7N8DF4OVS, OooOOOO.NoContent)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
