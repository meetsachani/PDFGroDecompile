package androidx.compose.material;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.o00Ooo.C2567OooOoO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class DrawerKt$ModalDrawer$1$2$6 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ C2567OooOoO0 $drawerState;
    final /* synthetic */ String $navigationMenu;
    final /* synthetic */ C8365OooOo0 $scope;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawerKt$ModalDrawer$1$2$6(String str, C2567OooOoO0 oooOoO0, C8365OooOo0 oooOo0) {
        super(1);
        this.$navigationMenu = str;
        this.$drawerState = oooOoO0;
        this.$scope = oooOo0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        OooO0OO.OooO0oO(oooO0Oo, this.$navigationMenu);
        if (this.$drawerState.Wja3o2vx62() == DrawerValue.Open) {
            final C2567OooOoO0 oooOoO0 = this.$drawerState;
            final C8365OooOo0 oooOo0 = this.$scope;
            OooO0OO.eyd3OXAZgV(oooO0Oo, new Function0<Boolean>() {

                @C8241eyd3OXAZgV(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1", f = "Drawer.kt", l = {450}, m = "invokeSuspend")
                /* renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1  reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
                    int label;

                    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                        return new AnonymousClass1(oooOoO0, eyd3oxazgv);
                    }

                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            Wja3o2vx62.Wja3o2vx62(obj);
                            C2567OooOoO0 oooOoO0 = oooOoO0;
                            this.label = 1;
                            if (oooOoO0.HISPj7KHQ7(this) == coroutineSingletons) {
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

                public final Boolean invoke() {
                    if (((Boolean) oooOoO0.DxDJysLV5r().OooO0OO().invoke(DrawerValue.Closed)).booleanValue()) {
                        C8365OooOo0 oooOo0 = oooOo0;
                        final C2567OooOoO0 oooOoO0 = oooOoO0;
                        HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
                    }
                    return Boolean.TRUE;
                }
            });
        }
    }
}
