package coil.intercept;

import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import coil.memory.MemoryCache$Key;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oOOOo.C3113HISPj7KHQ7;
import oOOO0O0O.o00oOOOo.C3114Wja3o2vx62;
import oOOO0O0O.o00oOo0O.C3137OooO0oO;
import oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.o0oOOo.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "coil.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", l = {75}, m = "invokeSuspend")
final class EngineInterceptor$intercept$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super C3137OooO0oO>, Object> {
    final /* synthetic */ MemoryCache$Key $cacheKey;
    final /* synthetic */ C3114Wja3o2vx62 $chain;
    final /* synthetic */ R7N8DF4OVS $eventListener;
    final /* synthetic */ Object $mappedData;
    final /* synthetic */ OooO0OO $options;
    final /* synthetic */ C3139OyIbF7L6XB $request;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$intercept$2(HISPj7KHQ7 hISPj7KHQ7, C3139OyIbF7L6XB oyIbF7L6XB, Object obj, OooO0OO oooO0OO, R7N8DF4OVS r7n8df4ovs, MemoryCache$Key memoryCache$Key, C3114Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super EngineInterceptor$intercept$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
        this.$request = oyIbF7L6XB;
        this.$mappedData = obj;
        this.$options = oooO0OO;
        this.$eventListener = r7n8df4ovs;
        this.$cacheKey = memoryCache$Key;
        this.$chain = wja3o2vx62;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new EngineInterceptor$intercept$2(this.this$0, this.$request, this.$mappedData, this.$options, this.$eventListener, this.$cacheKey, this.$chain, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
            C3139OyIbF7L6XB oyIbF7L6XB = this.$request;
            Object obj2 = this.$mappedData;
            OooO0OO oooO0OO = this.$options;
            R7N8DF4OVS r7n8df4ovs = this.$eventListener;
            this.label = 1;
            obj = HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oyIbF7L6XB, obj2, oooO0OO, r7n8df4ovs, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C3113HISPj7KHQ7 hISPj7KHQ72 = (C3113HISPj7KHQ7) obj;
        boolean DxDJysLV5r = this.this$0.memoryCacheService.DxDJysLV5r(this.$cacheKey, this.$request, hISPj7KHQ72);
        Drawable DxDJysLV5r2 = hISPj7KHQ72.DxDJysLV5r();
        C3139OyIbF7L6XB oyIbF7L6XB2 = this.$request;
        DataSource Wja3o2vx62 = hISPj7KHQ72.Wja3o2vx62();
        MemoryCache$Key memoryCache$Key = DxDJysLV5r ? this.$cacheKey : null;
        String eyd3OXAZgV = hISPj7KHQ72.eyd3OXAZgV();
        boolean BsUTWEAMAI = hISPj7KHQ72.BsUTWEAMAI();
        C3114Wja3o2vx62 wja3o2vx62 = this.$chain;
        int i2 = C3167R7N8DF4OVS.HISPj7KHQ7;
        if (!(wja3o2vx62 instanceof Wja3o2vx62) || !((Wja3o2vx62) wja3o2vx62).BsUTWEAMAI()) {
            z = false;
        }
        return new C3137OooO0oO(DxDJysLV5r2, oyIbF7L6XB2, Wja3o2vx62, memoryCache$Key, eyd3OXAZgV, BsUTWEAMAI, z);
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super C3137OooO0oO> eyd3oxazgv) {
        return ((EngineInterceptor$intercept$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
