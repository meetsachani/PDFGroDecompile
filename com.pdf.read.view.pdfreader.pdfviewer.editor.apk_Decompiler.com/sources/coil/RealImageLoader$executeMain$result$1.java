package coil;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oOo0O.C3134OooO00o;
import oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB;
import oOOO0O0O.o00oOo0o.C3153cWbN6pumKk;
import oOOO0O0O.o0oOOo.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "coil.RealImageLoader$executeMain$result$1", f = "RealImageLoader.kt", l = {193}, m = "invokeSuspend")
final class RealImageLoader$executeMain$result$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super C3134OooO00o>, Object> {
    final /* synthetic */ R7N8DF4OVS $eventListener;
    final /* synthetic */ Bitmap $placeholderBitmap;
    final /* synthetic */ C3139OyIbF7L6XB $request;
    final /* synthetic */ C3153cWbN6pumKk $size;
    int label;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RealImageLoader$executeMain$result$1(C3139OyIbF7L6XB oyIbF7L6XB, Wja3o2vx62 wja3o2vx62, C3153cWbN6pumKk cwbn6pumkk, R7N8DF4OVS r7n8df4ovs, Bitmap bitmap, C9872eyd3OXAZgV<? super RealImageLoader$executeMain$result$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$request = oyIbF7L6XB;
        this.this$0 = wja3o2vx62;
        this.$size = cwbn6pumkk;
        this.$eventListener = r7n8df4ovs;
        this.$placeholderBitmap = bitmap;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new RealImageLoader$executeMain$result$1(this.$request, this.this$0, this.$size, this.$eventListener, this.$placeholderBitmap, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C3139OyIbF7L6XB oyIbF7L6XB = this.$request;
            List Wja3o2vx62 = this.this$0.interceptors;
            C3139OyIbF7L6XB oyIbF7L6XB2 = this.$request;
            coil.intercept.Wja3o2vx62 wja3o2vx62 = new coil.intercept.Wja3o2vx62(oyIbF7L6XB, Wja3o2vx62, 0, oyIbF7L6XB2, this.$size, this.$eventListener, this.$placeholderBitmap != null);
            this.label = 1;
            obj = wja3o2vx62.R7N8DF4OVS(oyIbF7L6XB2, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super C3134OooO00o> eyd3oxazgv) {
        return ((RealImageLoader$executeMain$result$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
