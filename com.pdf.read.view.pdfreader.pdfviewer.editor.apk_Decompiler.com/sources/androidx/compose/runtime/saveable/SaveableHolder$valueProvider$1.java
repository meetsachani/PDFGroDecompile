package androidx.compose.runtime.saveable;

import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;

final class SaveableHolder$valueProvider$1 extends Lambda implements Function0<Object> {
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SaveableHolder$valueProvider$1(eyd3OXAZgV eyd3oxazgv) {
        super(0);
        this.this$0 = eyd3oxazgv;
    }

    public final Object invoke() {
        C1439BsUTWEAMAI eyd3OXAZgV = this.this$0.saver;
        eyd3OXAZgV eyd3oxazgv = this.this$0;
        Object BsUTWEAMAI = eyd3oxazgv.value;
        if (BsUTWEAMAI != null) {
            return ((Function2) ((Wja3o2vx62) eyd3OXAZgV).o0000OO).invoke(eyd3oxazgv, BsUTWEAMAI);
        }
        throw new IllegalArgumentException("Value should be initialized".toString());
    }
}
