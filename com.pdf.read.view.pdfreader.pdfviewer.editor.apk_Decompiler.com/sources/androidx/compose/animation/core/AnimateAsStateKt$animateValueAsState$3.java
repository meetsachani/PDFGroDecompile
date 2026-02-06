package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3", f = "AnimateAsState.kt", l = {368}, m = "invokeSuspend")
final class AnimateAsStateKt$animateValueAsState$3 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ o00000O $animSpec$delegate;
    final /* synthetic */ HISPj7KHQ7 $animatable;
    final /* synthetic */ C8515BsUTWEAMAI $channel;
    final /* synthetic */ o00000O $listener$delegate;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnimateAsStateKt$animateValueAsState$3(C8515BsUTWEAMAI bsUTWEAMAI, HISPj7KHQ7 hISPj7KHQ7, o00000O o00000o, o00000O o00000o2, C9872eyd3OXAZgV<? super AnimateAsStateKt$animateValueAsState$3> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$channel = bsUTWEAMAI;
        this.$animatable = hISPj7KHQ7;
        this.$animSpec$delegate = o00000o;
        this.$listener$delegate = o00000o2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        AnimateAsStateKt$animateValueAsState$3 animateAsStateKt$animateValueAsState$3 = new AnimateAsStateKt$animateValueAsState$3(this.$channel, this.$animatable, this.$animSpec$delegate, this.$listener$delegate, eyd3oxazgv);
        animateAsStateKt$animateValueAsState$3.L$0 = obj;
        return animateAsStateKt$animateValueAsState$3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0040  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L_0x001d
            if (r1 != r2) goto L_0x0015
            java.lang.Object r1 = r11.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r3 = r11.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r3 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x0038
        L_0x0015:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x001d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            java.lang.Object r12 = r11.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r12 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r12
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r1 = r11.$channel
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = r1.iterator()
            r3 = r12
        L_0x002b:
            r11.L$0 = r3
            r11.L$1 = r1
            r11.label = r2
            java.lang.Object r12 = r1.Wja3o2vx62(r11)
            if (r12 != r0) goto L_0x0038
            return r0
        L_0x0038:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L_0x0066
            java.lang.Object r12 = r1.eyd3OXAZgV()
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r4 = r11.$channel
            java.lang.Object r4 = r4.OooO()
            java.lang.Object r4 = oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB.eyd3OXAZgV(r4)
            if (r4 != 0) goto L_0x0052
            r6 = r12
            goto L_0x0053
        L_0x0052:
            r6 = r4
        L_0x0053:
            androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1 r12 = new androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1
            androidx.compose.animation.core.HISPj7KHQ7 r7 = r11.$animatable
            oOOO0O0O.o00oO0o.o00000O r8 = r11.$animSpec$delegate
            oOOO0O0O.o00oO0o.o00000O r9 = r11.$listener$delegate
            r10 = 0
            r5 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r4 = 3
            r5 = 0
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r3, r5, r5, r12, r4)
            goto L_0x002b
        L_0x0066:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AnimateAsStateKt$animateValueAsState$3) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
