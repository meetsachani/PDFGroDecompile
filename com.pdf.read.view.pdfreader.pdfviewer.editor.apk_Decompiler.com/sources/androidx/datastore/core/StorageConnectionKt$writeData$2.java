package androidx.datastore.core;

import androidx.datastore.core.okio.DxDJysLV5r;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000o0OO.C1620OooOOoo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.StorageConnectionKt$writeData$2", f = "StorageConnection.kt", l = {77}, m = "invokeSuspend")
final class StorageConnectionKt$writeData$2 extends SuspendLambda implements Function2<C1620OooOOoo, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Object $value;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public StorageConnectionKt$writeData$2(Object obj, C9872eyd3OXAZgV<? super StorageConnectionKt$writeData$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$value = obj;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        StorageConnectionKt$writeData$2 storageConnectionKt$writeData$2 = new StorageConnectionKt$writeData$2(this.$value, eyd3oxazgv);
        storageConnectionKt$writeData$2.L$0 = obj;
        return storageConnectionKt$writeData$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Object obj2 = this.$value;
            this.label = 1;
            if (((DxDJysLV5r) ((C1620OooOOoo) this.L$0)).R7N8DF4OVS(obj2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C1620OooOOoo oooOOoo, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((StorageConnectionKt$writeData$2) create(oooOOoo, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
