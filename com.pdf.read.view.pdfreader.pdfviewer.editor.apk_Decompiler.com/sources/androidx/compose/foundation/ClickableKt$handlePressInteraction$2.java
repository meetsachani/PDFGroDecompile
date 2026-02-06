package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0915OooO0oO;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.ClickableKt$handlePressInteraction$2", f = "Clickable.kt", l = {412, 414, 421, 422, 431}, m = "invokeSuspend")
final class ClickableKt$handlePressInteraction$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ o00000O $delayPressInteraction;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ long $pressPoint;
    final /* synthetic */ C3036Oooo0oO $pressedInteraction;
    final /* synthetic */ C0915OooO0oO $this_handlePressInteraction;
    private /* synthetic */ Object L$0;
    boolean Z$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickableKt$handlePressInteraction$2(C0915OooO0oO oooO0oO, long j, C0933OooO0OO oooO0OO, C3036Oooo0oO oooo0oO, o00000O o00000o, C9872eyd3OXAZgV<? super ClickableKt$handlePressInteraction$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_handlePressInteraction = oooO0oO;
        this.$pressPoint = j;
        this.$interactionSource = oooO0OO;
        this.$pressedInteraction = oooo0oO;
        this.$delayPressInteraction = o00000o;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ClickableKt$handlePressInteraction$2 clickableKt$handlePressInteraction$2 = new ClickableKt$handlePressInteraction$2(this.$this_handlePressInteraction, this.$pressPoint, this.$interactionSource, this.$pressedInteraction, this.$delayPressInteraction, eyd3oxazgv);
        clickableKt$handlePressInteraction$2.L$0 = obj;
        return clickableKt$handlePressInteraction$2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b0 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 0
            r5 = 5
            r6 = 4
            r7 = 2
            r8 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 == r8) goto L_0x0035
            if (r2 == r7) goto L_0x002f
            if (r2 == r3) goto L_0x0026
            if (r2 == r6) goto L_0x0021
            if (r2 != r5) goto L_0x0019
            goto L_0x0021
        L_0x0019:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0021:
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            goto L_0x00d8
        L_0x0026:
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.OooooOO.OooO0oO r2 = (oOOO0O0O.OooooOO.C0937OooO0oO) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            goto L_0x00a2
        L_0x002f:
            boolean r2 = r0.Z$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            goto L_0x0084
        L_0x0035:
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0oOoO0.OoooOoO r2 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            r5 = r18
            goto L_0x006a
        L_0x003f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r2 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r2
            androidx.compose.foundation.ClickableKt$handlePressInteraction$2$delayJob$1 r15 = new androidx.compose.foundation.ClickableKt$handlePressInteraction$2$delayJob$1
            oOOO0O0O.o00oO0o.o00000O r10 = r0.$delayPressInteraction
            long r11 = r0.$pressPoint
            oOOO0O0O.OooooOO.OooO0OO r13 = r0.$interactionSource
            oOOO0O0O.o00oO0o.Oooo0oO r14 = r0.$pressedInteraction
            r16 = 0
            r9 = r15
            r5 = r15
            r15 = r16
            r9.<init>(r10, r11, r13, r14, r15)
            oOOO0O0O.oO0oOoO0.o0ooOOo r2 = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r2, r4, r4, r5, r3)
            oOOO0O0O.OooooO0.OooO0oO r5 = r0.$this_handlePressInteraction
            r0.L$0 = r2
            r0.label = r8
            java.lang.Object r5 = r5.OooOoo(r0)
            if (r5 != r1) goto L_0x006a
            return r1
        L_0x006a:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            boolean r8 = r2.isActive()
            if (r8 == 0) goto L_0x00b1
            r0.L$0 = r4
            r0.Z$0 = r5
            r0.label = r7
            java.lang.Object r2 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0oO(r2, r0)
            if (r2 != r1) goto L_0x0083
            return r1
        L_0x0083:
            r2 = r5
        L_0x0084:
            if (r2 == 0) goto L_0x00d8
            oOOO0O0O.OooooOO.OooO0o r2 = new oOOO0O0O.OooooOO.OooO0o
            long r7 = r0.$pressPoint
            r2.<init>(r7)
            oOOO0O0O.OooooOO.OooO0oO r5 = new oOOO0O0O.OooooOO.OooO0oO
            r5.<init>(r2)
            oOOO0O0O.OooooOO.OooO0OO r7 = r0.$interactionSource
            r0.L$0 = r5
            r0.label = r3
            oOOO0O0O.OooooOO.OooO0Oo r7 = (oOOO0O0O.OooooOO.C0934OooO0Oo) r7
            java.lang.Object r2 = r7.HISPj7KHQ7(r2, r0)
            if (r2 != r1) goto L_0x00a1
            return r1
        L_0x00a1:
            r2 = r5
        L_0x00a2:
            oOOO0O0O.OooooOO.OooO0OO r3 = r0.$interactionSource
            r0.L$0 = r4
            r0.label = r6
            oOOO0O0O.OooooOO.OooO0Oo r3 = (oOOO0O0O.OooooOO.C0934OooO0Oo) r3
            java.lang.Object r2 = r3.HISPj7KHQ7(r2, r0)
            if (r2 != r1) goto L_0x00d8
            return r1
        L_0x00b1:
            oOOO0O0O.o00oO0o.Oooo0oO r2 = r0.$pressedInteraction
            java.lang.Object r2 = r2.getValue()
            oOOO0O0O.OooooOO.OooO0o r2 = (oOOO0O0O.OooooOO.C0935OooO0o) r2
            if (r2 == 0) goto L_0x00d8
            oOOO0O0O.OooooOO.OooO0OO r3 = r0.$interactionSource
            if (r5 == 0) goto L_0x00c5
            oOOO0O0O.OooooOO.OooO0oO r5 = new oOOO0O0O.OooooOO.OooO0oO
            r5.<init>(r2)
            goto L_0x00ca
        L_0x00c5:
            oOOO0O0O.OooooOO.OooO0o0 r5 = new oOOO0O0O.OooooOO.OooO0o0
            r5.<init>(r2)
        L_0x00ca:
            r0.L$0 = r4
            r2 = 5
            r0.label = r2
            oOOO0O0O.OooooOO.OooO0Oo r3 = (oOOO0O0O.OooooOO.C0934OooO0Oo) r3
            java.lang.Object r2 = r3.HISPj7KHQ7(r5, r0)
            if (r2 != r1) goto L_0x00d8
            return r1
        L_0x00d8:
            oOOO0O0O.o00oO0o.Oooo0oO r1 = r0.$pressedInteraction
            r1.setValue(r4)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.ClickableKt$handlePressInteraction$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ClickableKt$handlePressInteraction$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
