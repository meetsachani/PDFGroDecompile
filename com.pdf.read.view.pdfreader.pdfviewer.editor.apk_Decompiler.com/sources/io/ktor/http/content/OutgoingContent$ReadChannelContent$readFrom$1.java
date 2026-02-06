package io.ktor.http.content;

import io.ktor.utils.io.DxDJysLV5r;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.OooO00o;
import oOOO0O0O.oO0O0oo0.OooOO0;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoO.C8299OooO0O0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOo0oooO.C9930DxDJysLV5r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.http.content.OutgoingContent$ReadChannelContent$readFrom$1", f = "OutgoingContent.kt", l = {93, 95}, m = "invokeSuspend")
final class OutgoingContent$ReadChannelContent$readFrom$1 extends SuspendLambda implements Function2<OooOO0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8299OooO0O0 $range;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ C9930DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OutgoingContent$ReadChannelContent$readFrom$1(C9930DxDJysLV5r dxDJysLV5r, C8299OooO0O0 oooO0O0, C9872eyd3OXAZgV<? super OutgoingContent$ReadChannelContent$readFrom$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = dxDJysLV5r;
        this.$range = oooO0O0;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        OutgoingContent$ReadChannelContent$readFrom$1 outgoingContent$ReadChannelContent$readFrom$1 = new OutgoingContent$ReadChannelContent$readFrom$1(this.this$0, this.$range, eyd3oxazgv);
        outgoingContent$ReadChannelContent$readFrom$1.L$0 = obj;
        return outgoingContent$ReadChannelContent$readFrom$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        OooOO0 oooOO0;
        R7N8DF4OVS r7n8df4ovs;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooOO0 oooOO02 = (OooOO0) this.L$0;
            r7n8df4ovs = this.this$0.DxDJysLV5r();
            long HISPj7KHQ7 = this.$range.HISPj7KHQ7();
            this.L$0 = oooOO02;
            this.L$1 = r7n8df4ovs;
            this.label = 1;
            if (r7n8df4ovs.OooO0O0(HISPj7KHQ7, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            oooOO0 = oooOO02;
        } else if (i == 1) {
            r7n8df4ovs = (R7N8DF4OVS) this.L$1;
            oooOO0 = (OooOO0) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else if (i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C7736Wja3o2vx62 HISPj7KHQ72 = ((OooO00o) oooOO0).HISPj7KHQ7();
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (DxDJysLV5r.BsUTWEAMAI(r7n8df4ovs, HISPj7KHQ72, (this.$range.DxDJysLV5r() - this.$range.HISPj7KHQ7()) + 1, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull OooOO0 oooOO0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((OutgoingContent$ReadChannelContent$readFrom$1) create(oooOO0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
