package coil.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.runtime.BsUTWEAMAI;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.internal.DxDJysLV5r;
import oOOO0O0O.o00oOo0O.C3132DxDJysLV5r;
import oOOO0O0O.o00oOo0O.C3134OooO00o;
import oOOO0O0O.o00oOo0O.C3137OooO0oO;
import oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB;
import oOOO0O0O.o0oOOo.cWbN6pumKk;
import oOOO0O0O.o0ooOO.C3467BsUTWEAMAI;
import oOOO0O0O.o0ooOO.C3468DxDJysLV5r;
import oOOO0O0O.o0ooOO.C3473Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8493OoooOOo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "coil.compose.AsyncImagePainter$onRemembered$1", f = "AsyncImagePainter.kt", l = {246}, m = "invokeSuspend")
final class AsyncImagePainter$onRemembered$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ BsUTWEAMAI this$0;

    @C8241eyd3OXAZgV(c = "coil.compose.AsyncImagePainter$onRemembered$1$2", f = "AsyncImagePainter.kt", l = {245}, m = "invokeSuspend")
    /* renamed from: coil.compose.AsyncImagePainter$onRemembered$1$2  reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<C3139OyIbF7L6XB, C9872eyd3OXAZgV<? super C3467BsUTWEAMAI>, Object> {
        Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass2(bsUTWEAMAI2, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            BsUTWEAMAI bsUTWEAMAI;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI2;
                cWbN6pumKk OooO0Oo = bsUTWEAMAI2.OooO0Oo();
                BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI2;
                C3139OyIbF7L6XB OooO0OO = BsUTWEAMAI.OooO0OO(bsUTWEAMAI3, bsUTWEAMAI3.OooO0o0());
                this.L$0 = bsUTWEAMAI2;
                this.label = 1;
                Object eyd3OXAZgV = ((coil.Wja3o2vx62) OooO0Oo).eyd3OXAZgV(OooO0OO, this);
                if (eyd3OXAZgV == coroutineSingletons) {
                    return coroutineSingletons;
                }
                bsUTWEAMAI = bsUTWEAMAI2;
                obj = eyd3OXAZgV;
            } else if (i == 1) {
                bsUTWEAMAI = (BsUTWEAMAI) this.L$0;
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C3134OooO00o oooO00o = (C3134OooO00o) obj;
            int i2 = BsUTWEAMAI.o0000OO0;
            bsUTWEAMAI.getClass();
            if (oooO00o instanceof C3137OooO0oO) {
                C3137OooO0oO oooO0oO = (C3137OooO0oO) oooO00o;
                return new C3468DxDJysLV5r(bsUTWEAMAI.OooOOO(oooO0oO.HISPj7KHQ7()), oooO0oO);
            } else if (oooO00o instanceof C3132DxDJysLV5r) {
                Drawable HISPj7KHQ7 = oooO00o.HISPj7KHQ7();
                return new C3473Wja3o2vx62(HISPj7KHQ7 != null ? bsUTWEAMAI.OooOOO(HISPj7KHQ7) : null, (C3132DxDJysLV5r) oooO00o);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }

        public final Object invoke(C3139OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super C3467BsUTWEAMAI> eyd3oxazgv) {
            return ((AnonymousClass2) create(oyIbF7L6XB, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AsyncImagePainter$onRemembered$1(BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super AsyncImagePainter$onRemembered$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = bsUTWEAMAI;
    }

    /* access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$updateState(BsUTWEAMAI bsUTWEAMAI, C3467BsUTWEAMAI bsUTWEAMAI2, C9872eyd3OXAZgV eyd3oxazgv) {
        int i = BsUTWEAMAI.o0000OO0;
        bsUTWEAMAI.OooOOOO(bsUTWEAMAI2);
        return Unit.INSTANCE;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AsyncImagePainter$onRemembered$1(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final BsUTWEAMAI bsUTWEAMAI = this.this$0;
            C8493OoooOOo OooO0O0 = BsUTWEAMAI.OooO0O0(new Function0<C3139OyIbF7L6XB>() {
                public final C3139OyIbF7L6XB invoke() {
                    return bsUTWEAMAI.OooO0o0();
                }
            });
            final BsUTWEAMAI bsUTWEAMAI2 = this.this$0;
            DxDJysLV5r OooO0oO = kotlinx.coroutines.flow.BsUTWEAMAI.OooO0oO(OooO0O0, new AnonymousClass2((C9872eyd3OXAZgV<? super AnonymousClass2>) null));
            eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this.this$0);
            this.label = 1;
            if (OooO0oO.collect(eyd3oxazgv, this) == coroutineSingletons) {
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
        return ((AsyncImagePainter$onRemembered$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
