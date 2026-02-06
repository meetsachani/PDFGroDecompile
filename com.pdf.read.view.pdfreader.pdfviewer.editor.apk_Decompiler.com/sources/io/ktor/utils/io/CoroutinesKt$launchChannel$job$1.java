package io.ktor.utils.io;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.OooO00o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.CoroutinesKt$launchChannel$job$1", f = "Coroutines.kt", l = {147}, m = "invokeSuspend")
final class CoroutinesKt$launchChannel$job$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ boolean $attachJob;
    final /* synthetic */ Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> $block;
    final /* synthetic */ C7736Wja3o2vx62 $channel;
    final /* synthetic */ eyd3OXAZgV $dispatcher;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoroutinesKt$launchChannel$job$1(boolean z, C7736Wja3o2vx62 wja3o2vx62, Function2<C8365OooOo0, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super CoroutinesKt$launchChannel$job$1> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.$attachJob = z;
        this.$channel = wja3o2vx62;
        this.$block = function2;
        this.$dispatcher = eyd3oxazgv;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        CoroutinesKt$launchChannel$job$1 coroutinesKt$launchChannel$job$1 = new CoroutinesKt$launchChannel$job$1(this.$attachJob, this.$channel, this.$block, this.$dispatcher, eyd3oxazgv);
        coroutinesKt$launchChannel$job$1.L$0 = obj;
        return coroutinesKt$launchChannel$job$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8365OooOo0 oooOo0 = (C8365OooOo0) this.L$0;
            if (this.$attachJob) {
                C7736Wja3o2vx62 wja3o2vx62 = this.$channel;
                C9868R7N8DF4OVS r7n8df4ovs = oooOo0.getCoroutineContext().get(C8362OooOOo0.o0000OO);
                C8255OooO0o0.OooOO0(r7n8df4ovs);
                ((HISPj7KHQ7) wja3o2vx62).OooOoo((C8395OoooOoO) r7n8df4ovs);
            }
            OooO00o oooO00o = new OooO00o(oooOo0, this.$channel);
            Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> function2 = this.$block;
            this.label = 1;
            if (function2.invoke(oooO00o, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th) {
                if (C8255OooO0o0.OooO0o(this.$dispatcher, C8374OooOooO.eyd3OXAZgV()) || this.$dispatcher == null) {
                    this.$channel.DxDJysLV5r(th);
                } else {
                    throw th;
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((CoroutinesKt$launchChannel$job$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
