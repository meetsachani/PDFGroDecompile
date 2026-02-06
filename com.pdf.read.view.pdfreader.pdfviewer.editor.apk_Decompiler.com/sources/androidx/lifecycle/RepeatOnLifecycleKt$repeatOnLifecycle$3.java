package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o00O0O;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", l = {84}, m = "invokeSuspend")
public final class RepeatOnLifecycleKt$repeatOnLifecycle$3 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> $block;
    final /* synthetic */ Lifecycle.State $state;
    final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", l = {166}, m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(lifecycle, state, oooOo0, function2, eyd3oxazgv);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: kotlin.jvm.internal.Ref$ObjectRef} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v19, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: kotlin.jvm.internal.Ref$ObjectRef} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                r16 = this;
                r1 = r16
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r1.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L_0x0035
                if (r2 != r4) goto L_0x002d
                java.lang.Object r0 = r1.L$5
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                java.lang.Object r0 = r1.L$4
                oOOO0O0O.oO0oOoO0.OooOo0 r0 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r0
                java.lang.Object r0 = r1.L$3
                androidx.lifecycle.Lifecycle r0 = (androidx.lifecycle.Lifecycle) r0
                java.lang.Object r0 = r1.L$2
                androidx.lifecycle.Lifecycle$State r0 = (androidx.lifecycle.Lifecycle.State) r0
                java.lang.Object r0 = r1.L$1
                r2 = r0
                kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
                java.lang.Object r0 = r1.L$0
                r4 = r0
                kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref$ObjectRef) r4
                kotlin.Wja3o2vx62.Wja3o2vx62(r17)     // Catch:{ all -> 0x002a }
                goto L_0x0096
            L_0x002a:
                r0 = move-exception
                goto L_0x00b0
            L_0x002d:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r2)
                throw r0
            L_0x0035:
                kotlin.Wja3o2vx62.Wja3o2vx62(r17)
                androidx.lifecycle.Lifecycle r2 = r4
                androidx.lifecycle.Lifecycle$State r2 = r2.getCurrentState()
                androidx.lifecycle.Lifecycle$State r5 = androidx.lifecycle.Lifecycle.State.DESTROYED
                if (r2 != r5) goto L_0x0045
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L_0x0045:
                kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
                r2.<init>()
                kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
                r12.<init>()
                androidx.lifecycle.Lifecycle$State r5 = r5     // Catch:{ all -> 0x00ad }
                androidx.lifecycle.Lifecycle r13 = r4     // Catch:{ all -> 0x00ad }
                oOOO0O0O.oO0oOoO0.OooOo0 r7 = r6     // Catch:{ all -> 0x00ad }
                kotlin.jvm.functions.Function2<oOOO0O0O.oO0oOoO0.OooOo0, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r11 = r7     // Catch:{ all -> 0x00ad }
                r1.L$0 = r2     // Catch:{ all -> 0x00ad }
                r1.L$1 = r12     // Catch:{ all -> 0x00ad }
                r1.L$2 = r5     // Catch:{ all -> 0x00ad }
                r1.L$3 = r13     // Catch:{ all -> 0x00ad }
                r1.L$4 = r7     // Catch:{ all -> 0x00ad }
                r1.L$5 = r11     // Catch:{ all -> 0x00ad }
                r1.label = r4     // Catch:{ all -> 0x00ad }
                oOOO0O0O.oO0oOoO0.OooO0O0 r14 = new oOOO0O0O.oO0oOoO0.OooO0O0     // Catch:{ all -> 0x00ad }
                oOOO0O0O.oOo00OoO.eyd3OXAZgV r6 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r16)     // Catch:{ all -> 0x00ad }
                r14.<init>(r4, r6)     // Catch:{ all -> 0x00ad }
                r14.OooOO0()     // Catch:{ all -> 0x00ad }
                androidx.lifecycle.Lifecycle$Event$Companion r4 = androidx.lifecycle.Lifecycle.Event.Companion     // Catch:{ all -> 0x00ad }
                androidx.lifecycle.Lifecycle$Event r6 = r4.upTo(r5)     // Catch:{ all -> 0x00ad }
                androidx.lifecycle.Lifecycle$Event r8 = r4.downFrom(r5)     // Catch:{ all -> 0x00ad }
                kotlinx.coroutines.sync.Wja3o2vx62 r10 = oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV.HISPj7KHQ7()     // Catch:{ all -> 0x00ad }
                androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 r15 = new androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1     // Catch:{ all -> 0x00ad }
                r4 = r15
                r5 = r6
                r6 = r2
                r9 = r14
                r4.<init>(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x00ad }
                r12.element = r15     // Catch:{ all -> 0x00ad }
                r13.addObserver(r15)     // Catch:{ all -> 0x00ad }
                java.lang.Object r4 = r14.OooO()     // Catch:{ all -> 0x00ad }
                if (r4 != r0) goto L_0x0094
                return r0
            L_0x0094:
                r4 = r2
                r2 = r12
            L_0x0096:
                T r0 = r4.element
                oOOO0O0O.oO0oOoO0.OoooOoO r0 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r0
                if (r0 == 0) goto L_0x009f
                r0.Wja3o2vx62(r3)
            L_0x009f:
                T r0 = r2.element
                androidx.lifecycle.LifecycleEventObserver r0 = (androidx.lifecycle.LifecycleEventObserver) r0
                if (r0 == 0) goto L_0x00aa
                androidx.lifecycle.Lifecycle r2 = r4
                r2.removeObserver(r0)
            L_0x00aa:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L_0x00ad:
                r0 = move-exception
                r4 = r2
                r2 = r12
            L_0x00b0:
                T r4 = r4.element
                oOOO0O0O.oO0oOoO0.OoooOoO r4 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r4
                if (r4 == 0) goto L_0x00b9
                r4.Wja3o2vx62(r3)
            L_0x00b9:
                T r2 = r2.element
                androidx.lifecycle.LifecycleEventObserver r2 = (androidx.lifecycle.LifecycleEventObserver) r2
                if (r2 == 0) goto L_0x00c4
                androidx.lifecycle.Lifecycle r3 = r4
                r3.removeObserver(r2)
            L_0x00c4:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RepeatOnLifecycleKt$repeatOnLifecycle$3(Lifecycle lifecycle, Lifecycle.State state, Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, C9872eyd3OXAZgV<? super RepeatOnLifecycleKt$repeatOnLifecycle$3> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_repeatOnLifecycle = lifecycle;
        this.$state = state;
        this.$block = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        RepeatOnLifecycleKt$repeatOnLifecycle$3 repeatOnLifecycleKt$repeatOnLifecycle$3 = new RepeatOnLifecycleKt$repeatOnLifecycle$3(this.$this_repeatOnLifecycle, this.$state, this.$block, eyd3oxazgv);
        repeatOnLifecycleKt$repeatOnLifecycle$3.L$0 = obj;
        return repeatOnLifecycleKt$repeatOnLifecycle$3;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final C8365OooOo0 oooOo0 = (C8365OooOo0) this.L$0;
            int i2 = C8374OooOooO.HISPj7KHQ7;
            o00O0O OooO0O0 = C8562OooO0oo.HISPj7KHQ7.OooO0O0();
            final Lifecycle lifecycle = this.$this_repeatOnLifecycle;
            final Lifecycle.State state = this.$state;
            final Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> function2 = this.$block;
            AnonymousClass1 r3 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.label = 1;
            if (HISPj7KHQ7.OooO0Oo(OooO0O0, r3, this) == coroutineSingletons) {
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
        return ((RepeatOnLifecycleKt$repeatOnLifecycle$3) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
