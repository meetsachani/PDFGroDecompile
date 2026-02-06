package androidx.core.view;

import android.view.View;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {410, 412}, m = "invokeSuspend")
final class ViewKt$allViews$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ View $this_allViews;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, C9872eyd3OXAZgV<? super ViewKt$allViews$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_allViews = view;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.$this_allViews, eyd3oxazgv);
        viewKt$allViews$1.L$0 = obj;
        return viewKt$allViews$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: oOOO0O0O.oO0oOOoo.OooO0OO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0020
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            goto L_0x005d
        L_0x0010:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0018:
            java.lang.Object r1 = r4.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r1 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            goto L_0x0035
        L_0x0020:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            java.lang.Object r5 = r4.L$0
            r1 = r5
            oOOO0O0O.oO0oOOoo.OooO0OO r1 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r1
            android.view.View r5 = r4.$this_allViews
            r4.L$0 = r1
            r4.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = r1.HISPj7KHQ7(r5, r4)
            if (r5 != r0) goto L_0x0035
            return r0
        L_0x0035:
            android.view.View r5 = r4.$this_allViews
            boolean r3 = r5 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x005d
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r3 = 0
            r4.L$0 = r3
            r4.label = r2
            r1.getClass()
            oOOO0O0O.o000Oooo.Oooo00o r2 = new oOOO0O0O.o000Oooo.Oooo00o
            oOOO0O0O.o000Oooo.OoooOoO r3 = new oOOO0O0O.o000Oooo.OoooOoO
            r3.<init>(r5)
            androidx.core.view.ViewGroupKt$descendants$1$1 r5 = androidx.core.view.ViewGroupKt$descendants$1$1.INSTANCE
            r2.<init>(r3, r5)
            java.lang.Object r5 = r1.BsUTWEAMAI(r2, r4)
            if (r5 != r0) goto L_0x0058
            goto L_0x005a
        L_0x0058:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L_0x005a:
            if (r5 != r0) goto L_0x005d
            return r0
        L_0x005d:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewKt$allViews$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ViewKt$allViews$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
