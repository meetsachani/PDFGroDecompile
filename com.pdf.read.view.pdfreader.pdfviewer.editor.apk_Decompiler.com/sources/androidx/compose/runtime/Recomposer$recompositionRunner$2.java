package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o000000.BsUTWEAMAI;
import oOOO0O0O.o000000.cWbN6pumKk;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3005OooO0oO;
import oOOO0O0O.o00oO0o.C3013OooOOOo;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3051OooooOO;
import oOOO0O0O.o00oO0o.Oooo0;
import oOOO0O0O.o0OO00O.Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", f = "Recomposer.kt", l = {1054}, m = "invokeSuspend")
final class Recomposer$recompositionRunner$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function3<C8365OooOo0, Oooo0, C9872eyd3OXAZgV<? super Unit>, Object> $block;
    final /* synthetic */ Oooo0 $parentFrameClock;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ C0347OooO0o0 this$0;

    @C8241eyd3OXAZgV(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$3", f = "Recomposer.kt", l = {1055}, m = "invokeSuspend")
    /* renamed from: androidx.compose.runtime.Recomposer$recompositionRunner$2$3  reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass3 r0 = new AnonymousClass3(function3, oooo0, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                kotlin.Wja3o2vx62.Wja3o2vx62(obj);
                Function3<C8365OooOo0, Oooo0, C9872eyd3OXAZgV<? super Unit>, Object> function3 = function3;
                Oooo0 oooo0 = oooo0;
                this.label = 1;
                if (function3.invoke((C8365OooOo0) this.L$0, oooo0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass3) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Recomposer$recompositionRunner$2(C0347OooO0o0 oooO0o0, Function3<? super C8365OooOo0, ? super Oooo0, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function3, Oooo0 oooo0, C9872eyd3OXAZgV<? super Recomposer$recompositionRunner$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooO0o0;
        this.$block = function3;
        this.$parentFrameClock = oooo0;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        Recomposer$recompositionRunner$2 recomposer$recompositionRunner$2 = new Recomposer$recompositionRunner$2(this.this$0, this.$block, this.$parentFrameClock, eyd3oxazgv);
        recomposer$recompositionRunner$2.L$0 = obj;
        return recomposer$recompositionRunner$2;
    }

    public final Object invokeSuspend(Object obj) {
        Throwable th;
        C8395OoooOoO ooooOoO;
        BsUTWEAMAI bsUTWEAMAI;
        Wja3o2vx62 wja3o2vx62;
        Wja3o2vx62 DxDJysLV5r;
        List OoooOO0;
        C7031OooOo0o oooOo0o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            C8395OoooOoO OooOOOO = SJowARcXwM.OooOOOO(((C8365OooOo0) this.L$0).getCoroutineContext());
            C0347OooO0o0.OooOooO(this.this$0, OooOOOO);
            Recomposer$recompositionRunner$2$unregisterApplyObserver$1 recomposer$recompositionRunner$2$unregisterApplyObserver$1 = new Recomposer$recompositionRunner$2$unregisterApplyObserver$1(this.this$0);
            eyd3OXAZgV.OooO0oo(eyd3OXAZgV.emptyLambda);
            synchronized (eyd3OXAZgV.OooOOO()) {
                eyd3OXAZgV.applyObservers = OooOO0.o0000Oo0(recomposer$recompositionRunner$2$unregisterApplyObserver$1, eyd3OXAZgV.applyObservers);
                Unit unit = Unit.INSTANCE;
            }
            cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(recomposer$recompositionRunner$2$unregisterApplyObserver$1);
            C3051OooooOO OooOOoo = this.this$0.recomposerInfo;
            do {
                wja3o2vx62 = (Wja3o2vx62) ((oOOO0O0O.o0ooOOo.cWbN6pumKk) ((C7031OooOo0o) C0347OooO0o0._runningRecomposers).getValue());
                DxDJysLV5r = wja3o2vx62.DxDJysLV5r(OooOOoo);
                if (wja3o2vx62 != DxDJysLV5r) {
                    oooOo0o = (C7031OooOo0o) C0347OooO0o0._runningRecomposers;
                    oooOo0o.getClass();
                }
                break;
            } while (!oooOo0o.OooO0o0(wja3o2vx62, DxDJysLV5r));
            try {
                break;
                Object OooOo0o = this.this$0.stateLock;
                C0347OooO0o0 oooO0o0 = this.this$0;
                synchronized (OooOo0o) {
                    OoooOO0 = oooO0o0.OoooOO0();
                }
                int size = OoooOO0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((C3005OooO0oO) ((C3013OooOOOo) OoooOO0.get(i2))).OooOOO0();
                }
                final Function3<C8365OooOo0, Oooo0, C9872eyd3OXAZgV<? super Unit>, Object> function3 = this.$block;
                final Oooo0 oooo0 = this.$parentFrameClock;
                AnonymousClass3 r2 = new AnonymousClass3((C9872eyd3OXAZgV<? super AnonymousClass3>) null);
                this.L$0 = OooOOOO;
                this.L$1 = cwbn6pumkk;
                this.label = 1;
                if (C6887OooO0oo.OooOo0O(r2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                ooooOoO = OooOOOO;
                bsUTWEAMAI = cwbn6pumkk;
            } catch (Throwable th2) {
                ooooOoO = OooOOOO;
                th = th2;
                bsUTWEAMAI = cwbn6pumkk;
                bsUTWEAMAI.dispose();
                Object OooOo0o2 = this.this$0.stateLock;
                C0347OooO0o0 oooO0o02 = this.this$0;
                synchronized (OooOo0o2) {
                    try {
                        if (oooO0o02.runnerJob == ooooOoO) {
                            oooO0o02.runnerJob = null;
                        }
                        oooO0o02.Oooo();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                C3031Oooo00o.Wja3o2vx62(this.this$0.recomposerInfo);
                throw th;
            }
        } else if (i == 1) {
            bsUTWEAMAI = (BsUTWEAMAI) this.L$1;
            ooooOoO = (C8395OoooOoO) this.L$0;
            try {
                kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        bsUTWEAMAI.dispose();
        Object OooOo0o3 = this.this$0.stateLock;
        C0347OooO0o0 oooO0o03 = this.this$0;
        synchronized (OooOo0o3) {
            try {
                if (oooO0o03.runnerJob == ooooOoO) {
                    oooO0o03.runnerJob = null;
                }
                oooO0o03.Oooo();
            } catch (Throwable th5) {
                throw th5;
            }
        }
        C3031Oooo00o.Wja3o2vx62(this.this$0.recomposerInfo);
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((Recomposer$recompositionRunner$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
