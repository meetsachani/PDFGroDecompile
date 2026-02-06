package androidx.compose.runtime.saveable;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.o000OOo.C1444eyd3OXAZgV;

final class RememberSaveableKt$rememberSaveable$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $finalKey;
    final /* synthetic */ eyd3OXAZgV $holder;
    final /* synthetic */ Object[] $inputs;
    final /* synthetic */ C1444eyd3OXAZgV $registry;
    final /* synthetic */ C1439BsUTWEAMAI $saver;
    final /* synthetic */ Object $value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RememberSaveableKt$rememberSaveable$1$1(eyd3OXAZgV eyd3oxazgv, C1439BsUTWEAMAI bsUTWEAMAI, C1444eyd3OXAZgV eyd3oxazgv2, String str, Object obj, Object[] objArr) {
        super(0);
        this.$holder = eyd3oxazgv;
        this.$saver = bsUTWEAMAI;
        this.$registry = eyd3oxazgv2;
        this.$finalKey = str;
        this.$value = obj;
        this.$inputs = objArr;
    }

    public final void invoke() {
        this.$holder.OyIbF7L6XB(this.$saver, this.$registry, this.$finalKey, this.$value, this.$inputs);
    }
}
