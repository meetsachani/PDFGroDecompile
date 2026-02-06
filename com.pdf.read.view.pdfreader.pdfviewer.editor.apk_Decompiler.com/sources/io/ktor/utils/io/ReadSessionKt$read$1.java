package io.ktor.utils.io;

import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ReadSessionKt", f = "ReadSession.kt", l = {24, 28, 31}, m = "read")
final class ReadSessionKt$read$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ReadSessionKt$read$1(C9872eyd3OXAZgV<? super ReadSessionKt$read$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        R7N8DF4OVS r7n8df4ovs;
        C7739HISPj7KHQ7 hISPj7KHQ7;
        int i;
        Function3 function3;
        this.result = obj;
        int i2 = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            obj = DxDJysLV5r.SJowARcXwM((R7N8DF4OVS) null, 0, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            function3 = null;
            r7n8df4ovs = null;
        } else if (i2 == 1) {
            function3 = (Function3) this.L$1;
            r7n8df4ovs = (R7N8DF4OVS) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else if (i2 == 2) {
            i = this.I$0;
            hISPj7KHQ7 = (C7739HISPj7KHQ7) this.L$1;
            r7n8df4ovs = (R7N8DF4OVS) this.L$0;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
                return new Integer(i);
            } catch (Throwable th) {
                th = th;
            }
        } else if (i2 != 3) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            th = (Throwable) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            throw th;
        }
        C7739HISPj7KHQ7 hISPj7KHQ72 = (C7739HISPj7KHQ7) obj;
        if (hISPj7KHQ72 == null) {
            hISPj7KHQ72 = C7750eyd3OXAZgV.Empty;
        }
        try {
            i = ((Number) function3.invoke(new C9763eyd3OXAZgV(hISPj7KHQ72.SJowARcXwM()), new Long((long) hISPj7KHQ72.OyIbF7L6XB()), new Long((long) hISPj7KHQ72.OooO0O0()))).intValue();
            this.L$0 = r7n8df4ovs;
            this.L$1 = hISPj7KHQ72;
            this.I$0 = i;
            this.label = 2;
            if (DxDJysLV5r.HISPj7KHQ7(r7n8df4ovs, hISPj7KHQ72, i, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            hISPj7KHQ7 = hISPj7KHQ72;
            return new Integer(i);
        } catch (Throwable th2) {
            th = th2;
            hISPj7KHQ7 = hISPj7KHQ72;
            this.L$0 = th;
            this.L$1 = null;
            this.label = 3;
            if (DxDJysLV5r.HISPj7KHQ7(r7n8df4ovs, hISPj7KHQ7, 0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            throw th;
        }
    }
}
