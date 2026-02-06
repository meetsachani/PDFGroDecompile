package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.animation.core.InfiniteTransition$run$1", f = "InfiniteTransition.kt", l = {147, 169}, m = "invokeSuspend")
final class InfiniteTransition$run$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InfiniteTransition$run$1(DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super InfiniteTransition$run$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = dxDJysLV5r;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        InfiniteTransition$run$1 infiniteTransition$run$1 = new InfiniteTransition$run$1(this.this$0, eyd3oxazgv);
        infiniteTransition$run$1.L$0 = obj;
        return infiniteTransition$run$1;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0066 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x006e  */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x002e
            if (r1 == r3) goto L_0x0021
            if (r1 != r2) goto L_0x0019
            java.lang.Object r1 = r7.L$1
            kotlin.jvm.internal.Ref$FloatRef r1 = (kotlin.jvm.internal.Ref$FloatRef) r1
            java.lang.Object r4 = r7.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r4 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r8 = r4
            goto L_0x003e
        L_0x0019:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0021:
            java.lang.Object r1 = r7.L$1
            kotlin.jvm.internal.Ref$FloatRef r1 = (kotlin.jvm.internal.Ref$FloatRef) r1
            java.lang.Object r4 = r7.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r4 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r8 = r4
            goto L_0x0067
        L_0x002e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.Object r8 = r7.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r8 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r8
            kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
            r1.<init>()
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.element = r4
        L_0x003e:
            androidx.compose.animation.core.InfiniteTransition$run$1$1 r4 = new androidx.compose.animation.core.InfiniteTransition$run$1$1
            androidx.compose.animation.core.DxDJysLV5r r5 = r7.this$0
            r4.<init>(r5, r1, r8)
            r7.L$0 = r8
            r7.L$1 = r1
            r7.label = r3
            oOOO0O0O.oOo00OoO.SJowARcXwM r5 = r7.getContext()
            oOOO0O0O.o0000Oo0.Oooo0o0 r6 = oOOO0O0O.o0000Oo0.C1245Oooo0o0.o0000OO0
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r5 = r5.get(r6)
            oOOO0O0O.OoooOoo.C0810OooO0o.OooOo0(r5)
            oOOO0O0O.oOo00OoO.SJowARcXwM r5 = r7.getContext()
            oOOO0O0O.o00oO0o.Oooo0 r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOOOo(r5)
            java.lang.Object r4 = r5.o0Oo0oo(r4, r7)
            if (r4 != r0) goto L_0x0067
            return r0
        L_0x0067:
            float r4 = r1.element
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L_0x003e
            androidx.compose.animation.core.InfiniteTransition$run$1$2 r4 = new androidx.compose.animation.core.InfiniteTransition$run$1$2
            r4.<init>(r8)
            oOOO0O0O.oO0oOoo0.OoooOOo r4 = androidx.compose.runtime.BsUTWEAMAI.OooO0O0(r4)
            androidx.compose.animation.core.InfiniteTransition$run$1$3 r5 = new androidx.compose.animation.core.InfiniteTransition$run$1$3
            r6 = 0
            r5.<init>(r6)
            r7.L$0 = r8
            r7.L$1 = r1
            r7.label = r2
            java.lang.Object r4 = kotlinx.coroutines.flow.BsUTWEAMAI.OooO00o(r4, r5, r7)
            if (r4 != r0) goto L_0x003e
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.InfiniteTransition$run$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((InfiniteTransition$run$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
