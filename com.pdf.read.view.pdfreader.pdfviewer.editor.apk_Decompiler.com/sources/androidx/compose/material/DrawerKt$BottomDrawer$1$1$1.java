package androidx.compose.material;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2539BsUTWEAMAI;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class DrawerKt$BottomDrawer$1$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ C2539BsUTWEAMAI $drawerState;
    final /* synthetic */ boolean $gesturesEnabled;
    final /* synthetic */ C8365OooOo0 $scope;

    @C8241eyd3OXAZgV(c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1", f = "Drawer.kt", l = {562}, m = "invokeSuspend")
    /* renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(bsUTWEAMAI, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                C2539BsUTWEAMAI bsUTWEAMAI = bsUTWEAMAI;
                this.label = 1;
                bsUTWEAMAI.getClass();
                Object SJowARcXwM = bsUTWEAMAI.cWbN6pumKk(BottomDrawerValue.Closed, bsUTWEAMAI.animationSpec, this);
                if (SJowARcXwM != coroutineSingletons) {
                    SJowARcXwM = Unit.INSTANCE;
                }
                if (SJowARcXwM == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawerKt$BottomDrawer$1$1$1(boolean z, C2539BsUTWEAMAI bsUTWEAMAI, C8365OooOo0 oooOo0) {
        super(0);
        this.$gesturesEnabled = z;
        this.$drawerState = bsUTWEAMAI;
        this.$scope = oooOo0;
    }

    public final void invoke() {
        if (this.$gesturesEnabled && ((Boolean) this.$drawerState.OooO0OO().invoke(BottomDrawerValue.Closed)).booleanValue()) {
            C8365OooOo0 oooOo0 = this.$scope;
            final C2539BsUTWEAMAI bsUTWEAMAI = this.$drawerState;
            HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
        }
    }
}
