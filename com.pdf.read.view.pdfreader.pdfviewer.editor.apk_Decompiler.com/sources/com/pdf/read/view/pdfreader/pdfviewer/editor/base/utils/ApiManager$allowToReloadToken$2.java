package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$allowToReloadToken$2", f = "ApiManager.kt", l = {}, m = "invokeSuspend")
final class ApiManager$allowToReloadToken$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Boolean>, Object> {
    final /* synthetic */ Context $this_allowToReloadToken;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ApiManager$allowToReloadToken$2(Context context, C9872eyd3OXAZgV<? super ApiManager$allowToReloadToken$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_allowToReloadToken = context;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ApiManager$allowToReloadToken$2(this.$this_allowToReloadToken, eyd3oxazgv);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:11|12|13|14|15) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x0078 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.String r0 = "<this>"
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            if (r1 != 0) goto L_0x00ac
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r10 = 1
            android.content.Context r1 = r9.$this_allowToReloadToken     // Catch:{ Exception -> 0x007c }
            java.lang.String r1 = oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOo00(r1)     // Catch:{ Exception -> 0x007c }
            boolean r1 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r1)     // Catch:{ Exception -> 0x007c }
            if (r1 == 0) goto L_0x00a7
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x007c }
            java.lang.String r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.eyd3OXAZgV(r1)     // Catch:{ Exception -> 0x007c }
            android.content.Context r2 = r9.$this_allowToReloadToken     // Catch:{ Exception -> 0x007c }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)     // Catch:{ Exception -> 0x007c }
            int r3 = oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.HISPj7KHQ7     // Catch:{ Exception -> 0x007c }
            r3 = 2131952984(0x7f130558, float:1.9542426E38)
            java.lang.String r2 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r3, r2)     // Catch:{ Exception -> 0x007c }
            r3 = 0
            java.lang.Long r5 = java.lang.Long.valueOf(r3)     // Catch:{ Exception -> 0x007c }
            java.lang.Object r2 = oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.Wja3o2vx62(r5, r2)     // Catch:{ Exception -> 0x007c }
            java.lang.Number r2 = (java.lang.Number) r2     // Catch:{ Exception -> 0x007c }
            long r5 = r2.longValue()     // Catch:{ Exception -> 0x007c }
            java.lang.String r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.eyd3OXAZgV(r5)     // Catch:{ Exception -> 0x007c }
            android.content.Context r5 = r9.$this_allowToReloadToken     // Catch:{ Exception -> 0x007c }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)     // Catch:{ Exception -> 0x007c }
            r6 = 2131952983(0x7f130557, float:1.9542424E38)
            java.lang.String r5 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r6, r5)     // Catch:{ Exception -> 0x007c }
            java.lang.Long r7 = java.lang.Long.valueOf(r3)     // Catch:{ Exception -> 0x007c }
            java.lang.Object r5 = oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.Wja3o2vx62(r7, r5)     // Catch:{ Exception -> 0x007c }
            java.lang.Number r5 = (java.lang.Number) r5     // Catch:{ Exception -> 0x007c }
            long r7 = r5.longValue()     // Catch:{ Exception -> 0x007c }
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 > 0) goto L_0x0061
            goto L_0x00a7
        L_0x0061:
            boolean r1 = r1.equals(r2)     // Catch:{ Exception -> 0x007c }
            if (r1 != 0) goto L_0x007e
            android.content.Context r0 = r9.$this_allowToReloadToken     // Catch:{ Exception -> 0x007c }
            java.util.Calendar r1 = java.util.Calendar.getInstance()     // Catch:{ Exception -> 0x0078 }
            r2 = 13
            r5 = 120(0x78, float:1.68E-43)
            r1.add(r2, r5)     // Catch:{ Exception -> 0x0078 }
            long r3 = r1.getTimeInMillis()     // Catch:{ Exception -> 0x0078 }
        L_0x0078:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.Oooo00O(r0, r3)     // Catch:{ Exception -> 0x007c }
            goto L_0x00a7
        L_0x007c:
            r0 = move-exception
            goto L_0x00a4
        L_0x007e:
            android.content.Context r1 = r9.$this_allowToReloadToken     // Catch:{ Exception -> 0x007c }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)     // Catch:{ Exception -> 0x007c }
            java.lang.String r0 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r6, r1)     // Catch:{ Exception -> 0x007c }
            java.lang.Long r1 = java.lang.Long.valueOf(r3)     // Catch:{ Exception -> 0x007c }
            java.lang.Object r0 = oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.Wja3o2vx62(r1, r0)     // Catch:{ Exception -> 0x007c }
            java.lang.Number r0 = (java.lang.Number) r0     // Catch:{ Exception -> 0x007c }
            long r0 = r0.longValue()     // Catch:{ Exception -> 0x007c }
            java.util.Calendar r2 = java.util.Calendar.getInstance()     // Catch:{ Exception -> 0x007c }
            long r2 = r2.getTimeInMillis()     // Catch:{ Exception -> 0x007c }
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x00a2
            goto L_0x00a7
        L_0x00a2:
            r10 = 0
            goto L_0x00a7
        L_0x00a4:
            r0.getMessage()
        L_0x00a7:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            return r10
        L_0x00ac:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$allowToReloadToken$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
        return ((ApiManager$allowToReloadToken$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
