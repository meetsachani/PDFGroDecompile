package androidx.navigation;

import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;

public final class NavGraphViewModelLazyKt$navGraphViewModels$3 extends Lambda implements Function0<CreationExtras> {
    final /* synthetic */ C8218SJowARcXwM $backStackEntry$delegate;
    final /* synthetic */ Function0<CreationExtras> $extrasProducer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavGraphViewModelLazyKt$navGraphViewModels$3(Function0<? extends CreationExtras> function0, C8218SJowARcXwM sJowARcXwM) {
        super(0);
        this.$extrasProducer = function0;
        this.$backStackEntry$delegate = sJowARcXwM;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.invoke();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.lifecycle.viewmodel.CreationExtras invoke() {
        /*
            r1 = this;
            kotlin.jvm.functions.Function0<androidx.lifecycle.viewmodel.CreationExtras> r0 = r1.$extrasProducer
            if (r0 == 0) goto L_0x000c
            java.lang.Object r0 = r0.invoke()
            androidx.lifecycle.viewmodel.CreationExtras r0 = (androidx.lifecycle.viewmodel.CreationExtras) r0
            if (r0 != 0) goto L_0x0018
        L_0x000c:
            oOOO0O0O.oO0oO00o.SJowARcXwM r0 = r1.$backStackEntry$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.navigation.eyd3OXAZgV r0 = (androidx.navigation.eyd3OXAZgV) r0
            androidx.lifecycle.viewmodel.CreationExtras r0 = r0.getDefaultViewModelCreationExtras()
        L_0x0018:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$3.invoke():androidx.lifecycle.viewmodel.CreationExtras");
    }
}
