package androidx.compose.material;

import androidx.compose.foundation.gestures.cWbN6pumKk;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.ExposedDropdownMenuKt$expandable$1", f = "ExposedDropdownMenu.kt", l = {516}, m = "invokeSuspend")
final class ExposedDropdownMenuKt$expandable$1 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onExpandedChange;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.compose.material.ExposedDropdownMenuKt$expandable$1$1", f = "ExposedDropdownMenu.kt", l = {517}, m = "invokeSuspend")
    /* renamed from: androidx.compose.material.ExposedDropdownMenuKt$expandable$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(function0, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                final OooOOOO oooOOOO = (OooOOOO) this.L$0;
                final Function0<Unit> function0 = function0;
                AnonymousClass1 r1 = new Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object>((C9872eyd3OXAZgV<? super AnonymousClass1>) null) {
                    int label;

                    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                        return 

                        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                        public ExposedDropdownMenuKt$expandable$1(Function0<Unit> function0, C9872eyd3OXAZgV<? super ExposedDropdownMenuKt$expandable$1> eyd3oxazgv) {
                            super(2, eyd3oxazgv);
                            this.$onExpandedChange = function0;
                        }

                        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                            ExposedDropdownMenuKt$expandable$1 exposedDropdownMenuKt$expandable$1 = new ExposedDropdownMenuKt$expandable$1(this.$onExpandedChange, eyd3oxazgv);
                            exposedDropdownMenuKt$expandable$1.L$0 = obj;
                            return exposedDropdownMenuKt$expandable$1;
                        }

                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i = this.label;
                            if (i == 0) {
                                Wja3o2vx62.Wja3o2vx62(obj);
                                final Function0<Unit> function0 = this.$onExpandedChange;
                                AnonymousClass1 r1 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
                                this.label = 1;
                                if (cWbN6pumKk.OooO00o((OooOOOO) this.L$0, r1, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else if (i == 1) {
                                Wja3o2vx62.Wja3o2vx62(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            return Unit.INSTANCE;
                        }

                        public final Object invoke(OooOOOO oooOOOO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
                            return ((ExposedDropdownMenuKt$expandable$1) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
                        }
                    }
