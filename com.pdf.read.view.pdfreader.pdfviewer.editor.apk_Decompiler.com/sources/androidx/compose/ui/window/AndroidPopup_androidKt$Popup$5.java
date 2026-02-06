package androidx.compose.ui.window;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5", f = "AndroidPopup.android.kt", l = {299}, m = "invokeSuspend")
final class AndroidPopup_androidKt$Popup$5 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ SJowARcXwM $popupLayout;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidPopup_androidKt$Popup$5(SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super AndroidPopup_androidKt$Popup$5> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$popupLayout = sJowARcXwM;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        AndroidPopup_androidKt$Popup$5 androidPopup_androidKt$Popup$5 = new AndroidPopup_androidKt$Popup$5(this.$popupLayout, eyd3oxazgv);
        androidPopup_androidKt$Popup$5.L$0 = obj;
        return androidPopup_androidKt$Popup$5;
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L_0x0019
            if (r1 != r2) goto L_0x0011
            java.lang.Object r1 = r5.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r1 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0049
        L_0x0011:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0019:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            java.lang.Object r6 = r5.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r6 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r6
            r1 = r6
        L_0x0021:
            boolean r6 = com.moloco.sdk.internal.publisher.C6887OooO0oo.Oooo0O0(r1)
            if (r6 == 0) goto L_0x004f
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1 r6 = androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5.AnonymousClass1.INSTANCE
            r5.L$0 = r1
            r5.label = r2
            oOOO0O0O.oOo00OoO.SJowARcXwM r3 = r5.getContext()
            oOOO0O0O.o0000Oo0.Oooo0o0 r4 = oOOO0O0O.o0000Oo0.C1245Oooo0o0.o0000OO0
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r3 = r3.get(r4)
            oOOO0O0O.OoooOoo.C0810OooO0o.OooOo0(r3)
            oOOO0O0O.oOo00OoO.SJowARcXwM r3 = r5.getContext()
            oOOO0O0O.o00oO0o.Oooo0 r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOOOo(r3)
            java.lang.Object r6 = r3.o0Oo0oo(r6, r5)
            if (r6 != r0) goto L_0x0049
            return r0
        L_0x0049:
            androidx.compose.ui.window.SJowARcXwM r6 = r5.$popupLayout
            r6.OooO0OO()
            goto L_0x0021
        L_0x004f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AndroidPopup_androidKt$Popup$5) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
