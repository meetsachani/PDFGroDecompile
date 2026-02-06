package kotlinx.coroutines.selects;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.selects.WhileSelectKt", f = "WhileSelect.kt", l = {37}, m = "whileSelect")
final class WhileSelectKt$whileSelect$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public WhileSelectKt$whileSelect$1(C9872eyd3OXAZgV<? super WhileSelectKt$whileSelect$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            r5.result = r6
            int r6 = r5.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r6 | r0
            r5.label = r6
            r1 = r6 & r0
            if (r1 == 0) goto L_0x0012
            int r6 = r6 - r0
            r5.label = r6
            r6 = r5
            goto L_0x0017
        L_0x0012:
            kotlinx.coroutines.selects.WhileSelectKt$whileSelect$1 r6 = new kotlinx.coroutines.selects.WhileSelectKt$whileSelect$1
            r6.<init>(r5)
        L_0x0017:
            java.lang.Object r0 = r6.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r6.label
            r3 = 1
            if (r2 == 0) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            java.lang.Object r2 = r6.L$0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x004e
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0032:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r0 = 0
            r2 = r0
        L_0x0037:
            kotlinx.coroutines.selects.Wja3o2vx62 r0 = new kotlinx.coroutines.selects.Wja3o2vx62
            oOOO0O0O.oOo00OoO.SJowARcXwM r4 = r6.getContext()
            r0.<init>(r4)
            r2.invoke(r0)
            r6.L$0 = r2
            r6.label = r3
            java.lang.Object r0 = r0.SJowARcXwM(r6)
            if (r0 != r1) goto L_0x004e
            goto L_0x0058
        L_0x004e:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x0037
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0058:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.WhileSelectKt$whileSelect$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
