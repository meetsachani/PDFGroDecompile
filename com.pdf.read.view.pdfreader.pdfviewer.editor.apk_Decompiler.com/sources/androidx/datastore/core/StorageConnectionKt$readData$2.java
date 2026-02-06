package androidx.datastore.core;

import androidx.datastore.core.okio.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o000o0OO.OooOO0O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.StorageConnectionKt$readData$2", f = "StorageConnection.kt", l = {74}, m = "invokeSuspend")
final class StorageConnectionKt$readData$2 extends SuspendLambda implements Function3<OooOO0O, Boolean, C9872eyd3OXAZgV<Object>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public StorageConnectionKt$readData$2(C9872eyd3OXAZgV<? super StorageConnectionKt$readData$2> eyd3oxazgv) {
        super(3, eyd3oxazgv);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooOO0O) obj, ((Boolean) obj2).booleanValue(), (C9872eyd3OXAZgV<Object>) (C9872eyd3OXAZgV) obj3);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.label = 1;
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) ((OooOO0O) this.L$0);
            hISPj7KHQ7.getClass();
            obj = HISPj7KHQ7.BsUTWEAMAI(hISPj7KHQ7, this);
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

    public final Object invoke(OooOO0O oooOO0O, boolean z, C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        StorageConnectionKt$readData$2 storageConnectionKt$readData$2 = new StorageConnectionKt$readData$2(eyd3oxazgv);
        storageConnectionKt$readData$2.L$0 = oooOO0O;
        return storageConnectionKt$readData$2.invokeSuspend(Unit.INSTANCE);
    }
}
