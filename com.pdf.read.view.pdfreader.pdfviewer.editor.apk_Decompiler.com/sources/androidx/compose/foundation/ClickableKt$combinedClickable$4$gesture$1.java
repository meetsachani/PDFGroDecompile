package androidx.compose.foundation;

import androidx.compose.foundation.gestures.C0293OooO0o0;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.OooooO0.C0915OooO0oO;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.ClickableKt$combinedClickable$4$gesture$1", f = "Clickable.kt", l = {318}, m = "invokeSuspend")
public final class ClickableKt$combinedClickable$4$gesture$1 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ o00000O $delayPressInteraction;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ boolean $hasDoubleClick;
    final /* synthetic */ boolean $hasLongClick;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ o00000O $onClickState;
    final /* synthetic */ o00000O $onDoubleClickState;
    final /* synthetic */ o00000O $onLongClickState;
    final /* synthetic */ C3036Oooo0oO $pressedInteraction;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.ClickableKt$combinedClickable$4$gesture$1$3", f = "Clickable.kt", l = {331}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.ClickableKt$combinedClickable$4$gesture$1$3  reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<C0915OooO0oO, eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> {
        /* synthetic */ long J$0;
        private /* synthetic */ Object L$0;
        int label;

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m46invoked4ec7I((C0915OooO0oO) obj, ((eyd3OXAZgV) obj2).OooO0OO(), (C9872eyd3OXAZgV) obj3);
        }

        /* renamed from: invoke-d-4ec7I  reason: not valid java name */
        public final Object m46invoked4ec7I(C0915OooO0oO oooO0oO, long j, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            AnonymousClass3 r0 = new AnonymousClass3(z, oooO0OO, oooo0oO, o00000o3, eyd3oxazgv);
            r0.L$0 = oooO0oO;
            r0.J$0 = j;
            return r0.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                C0915OooO0oO oooO0oO = (C0915OooO0oO) this.L$0;
                long j = this.J$0;
                if (z) {
                    C0933OooO0OO oooO0OO = oooO0OO;
                    C3036Oooo0oO oooo0oO = oooo0oO;
                    o00000O o00000o = o00000o3;
                    this.label = 1;
                    if (eyd3OXAZgV.SJowARcXwM(oooO0oO, j, oooO0OO, oooo0oO, o00000o, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickableKt$combinedClickable$4$gesture$1(boolean z, boolean z2, boolean z3, o00000O o00000o, o00000O o00000o2, C0933OooO0OO oooO0OO, C3036Oooo0oO oooo0oO, o00000O o00000o3, o00000O o00000o4, C9872eyd3OXAZgV<? super ClickableKt$combinedClickable$4$gesture$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$hasDoubleClick = z;
        this.$enabled = z2;
        this.$hasLongClick = z3;
        this.$onDoubleClickState = o00000o;
        this.$onLongClickState = o00000o2;
        this.$interactionSource = oooO0OO;
        this.$pressedInteraction = oooo0oO;
        this.$delayPressInteraction = o00000o3;
        this.$onClickState = o00000o4;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ClickableKt$combinedClickable$4$gesture$1 clickableKt$combinedClickable$4$gesture$1 = new ClickableKt$combinedClickable$4$gesture$1(this.$hasDoubleClick, this.$enabled, this.$hasLongClick, this.$onDoubleClickState, this.$onLongClickState, this.$interactionSource, this.$pressedInteraction, this.$delayPressInteraction, this.$onClickState, eyd3oxazgv);
        clickableKt$combinedClickable$4$gesture$1.L$0 = obj;
        return clickableKt$combinedClickable$4$gesture$1;
    }

    public final Object invokeSuspend(Object obj) {
        AnonymousClass1 r5;
        AnonymousClass2 r6;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooOOOO oooOOOO = (OooOOOO) this.L$0;
            if (!this.$hasDoubleClick || !this.$enabled) {
                r5 = null;
            } else {
                final o00000O o00000o = this.$onDoubleClickState;
                r5 = new Function1<eyd3OXAZgV, Unit>() {
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m44invokek4lQ0M(((eyd3OXAZgV) obj).OooO0OO());
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke-k-4lQ0M  reason: not valid java name */
                    public final void m44invokek4lQ0M(long j) {
                        Function0 function0 = (Function0) o00000o.getValue();
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                };
            }
            if (!this.$hasLongClick || !this.$enabled) {
                r6 = null;
            } else {
                final o00000O o00000o2 = this.$onLongClickState;
                r6 = new Function1<eyd3OXAZgV, Unit>() {
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m45invokek4lQ0M(((eyd3OXAZgV) obj).OooO0OO());
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke-k-4lQ0M  reason: not valid java name */
                    public final void m45invokek4lQ0M(long j) {
                        Function0 function0 = (Function0) o00000o2.getValue();
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                };
            }
            final boolean z = this.$enabled;
            final C0933OooO0OO oooO0OO = this.$interactionSource;
            final C3036Oooo0oO oooo0oO = this.$pressedInteraction;
            final o00000O o00000o3 = this.$delayPressInteraction;
            AnonymousClass3 r7 = new AnonymousClass3((C9872eyd3OXAZgV<? super AnonymousClass3>) null);
            final boolean z2 = this.$enabled;
            final o00000O o00000o4 = this.$onClickState;
            AnonymousClass4 r72 = new Function1<eyd3OXAZgV, Unit>() {
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m47invokek4lQ0M(((eyd3OXAZgV) obj).OooO0OO());
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke-k-4lQ0M  reason: not valid java name */
                public final void m47invokek4lQ0M(long j) {
                    if (z2) {
                        ((Function0) o00000o4.getValue()).invoke();
                    }
                }
            };
            this.label = 1;
            if (C0293OooO0o0.R7N8DF4OVS(oooOOOO, r7, r5, r6, r72, this) == coroutineSingletons) {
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
        return ((ClickableKt$combinedClickable$4$gesture$1) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
