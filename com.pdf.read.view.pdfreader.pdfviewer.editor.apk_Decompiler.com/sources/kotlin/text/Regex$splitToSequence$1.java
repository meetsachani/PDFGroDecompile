package kotlin.text;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlin.text.Regex$splitToSequence$1", f = "Regex.kt", l = {275, 283, 287}, m = "invokeSuspend")
public final class Regex$splitToSequence$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ CharSequence $input;
    final /* synthetic */ int $limit;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ Regex this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Regex$splitToSequence$1(Regex regex, CharSequence charSequence, int i, C9872eyd3OXAZgV<? super Regex$splitToSequence$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = regex;
        this.$input = charSequence;
        this.$limit = i;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        Regex$splitToSequence$1 regex$splitToSequence$1 = new Regex$splitToSequence$1(this.this$0, this.$input, this.$limit, eyd3oxazgv);
        regex$splitToSequence$1.L$0 = obj;
        return regex$splitToSequence$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x009a A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0030
            if (r1 == r4) goto L_0x002b
            if (r1 == r3) goto L_0x001c
            if (r1 != r2) goto L_0x0014
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x009b
        L_0x0014:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x001c:
            int r1 = r9.I$0
            java.lang.Object r5 = r9.L$1
            java.util.regex.Matcher r5 = (java.util.regex.Matcher) r5
            java.lang.Object r6 = r9.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r6 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r10 = r5
            goto L_0x006f
        L_0x002b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x00ad
        L_0x0030:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            java.lang.Object r10 = r9.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r10 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r10
            kotlin.text.Regex r1 = r9.this$0
            java.util.regex.Pattern r1 = r1.nativePattern
            java.lang.CharSequence r5 = r9.$input
            java.util.regex.Matcher r1 = r1.matcher(r5)
            int r5 = r9.$limit
            if (r5 == r4) goto L_0x009e
            boolean r5 = r1.find()
            if (r5 != 0) goto L_0x004e
            goto L_0x009e
        L_0x004e:
            r5 = 0
            r6 = r10
            r10 = r1
            r1 = r5
        L_0x0052:
            java.lang.CharSequence r7 = r9.$input
            int r8 = r10.start()
            java.lang.CharSequence r5 = r7.subSequence(r5, r8)
            java.lang.String r5 = r5.toString()
            r9.L$0 = r6
            r9.L$1 = r10
            r9.I$0 = r1
            r9.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = r6.HISPj7KHQ7(r5, r9)
            if (r5 != r0) goto L_0x006f
            return r0
        L_0x006f:
            int r5 = r10.end()
            int r1 = r1 + r4
            int r7 = r9.$limit
            int r7 = r7 - r4
            if (r1 == r7) goto L_0x007f
            boolean r7 = r10.find()
            if (r7 != 0) goto L_0x0052
        L_0x007f:
            java.lang.CharSequence r10 = r9.$input
            int r1 = r10.length()
            java.lang.CharSequence r10 = r10.subSequence(r5, r1)
            java.lang.String r10 = r10.toString()
            r1 = 0
            r9.L$0 = r1
            r9.L$1 = r1
            r9.label = r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = r6.HISPj7KHQ7(r10, r9)
            if (r10 != r0) goto L_0x009b
            return r0
        L_0x009b:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L_0x009e:
            java.lang.CharSequence r1 = r9.$input
            java.lang.String r1 = r1.toString()
            r9.label = r4
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = r10.HISPj7KHQ7(r1, r9)
            if (r10 != r0) goto L_0x00ad
            return r0
        L_0x00ad:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex$splitToSequence$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((Regex$splitToSequence$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
