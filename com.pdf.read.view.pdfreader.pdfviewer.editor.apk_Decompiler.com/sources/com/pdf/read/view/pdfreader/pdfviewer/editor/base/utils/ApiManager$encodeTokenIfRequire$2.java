package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils;

import android.content.Context;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$encodeTokenIfRequire$2", f = "ApiManager.kt", l = {90, 92, 101, 127}, m = "invokeSuspend")
final class ApiManager$encodeTokenIfRequire$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function1<Result<String>, Unit> $callback;
    final /* synthetic */ Context $mContext;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ApiManager$encodeTokenIfRequire$2(Context context, Function1<? super Result<String>, Unit> function1, C9872eyd3OXAZgV<? super ApiManager$encodeTokenIfRequire$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$mContext = context;
        this.$callback = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ApiManager$encodeTokenIfRequire$2(this.$mContext, this.$callback, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b1 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 0
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L_0x002e
            if (r1 == r6) goto L_0x002a
            if (r1 == r5) goto L_0x0025
            if (r1 == r4) goto L_0x0020
            if (r1 != r3) goto L_0x0018
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0097
        L_0x0018:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0020:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0099
        L_0x0025:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x00b2
        L_0x002a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x004d
        L_0x002e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            android.content.Context r9 = r8.$mContext
            boolean r9 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(r9)
            if (r9 == 0) goto L_0x009c
            android.content.Context r9 = r8.$mContext
            r8.label = r6
            kotlinx.coroutines.eyd3OXAZgV r1 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$allowToReloadToken$2 r7 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$allowToReloadToken$2
            r7.<init>(r9, r2)
            java.lang.Object r9 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r1, r7, r8)
            if (r9 != r0) goto L_0x004d
            return r0
        L_0x004d:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L_0x0056
            goto L_0x009c
        L_0x0056:
            boolean r9 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.HISPj7KHQ7.isEncodeInProgress
            if (r9 != 0) goto L_0x0081
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.HISPj7KHQ7.isEncodeInProgress = r6
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.Wja3o2vx62 r9 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.Wja3o2vx62
            android.content.Context r1 = r8.$mContext
            r9.<init>(r1)
            android.content.Context r1 = r8.$mContext
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$encodeTokenIfRequire$2$2 r3 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$encodeTokenIfRequire$2$2
            kotlin.jvm.functions.Function1<kotlin.Result<java.lang.String>, kotlin.Unit> r5 = r8.$callback
            r3.<init>(r1, r9, r5, r2)
            r8.label = r4
            kotlinx.coroutines.eyd3OXAZgV r9 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$getCurrentTimeFromServer$2 r4 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$getCurrentTimeFromServer$2
            r4.<init>(r1, r3, r2)
            java.lang.Object r9 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r9, r4, r8)
            if (r9 != r0) goto L_0x0099
            return r0
        L_0x0081:
            kotlinx.coroutines.eyd3OXAZgV r9 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$encodeTokenIfRequire$2$3 r1 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$encodeTokenIfRequire$2$3
            android.content.Context r4 = r8.$mContext
            kotlin.jvm.functions.Function1<kotlin.Result<java.lang.String>, kotlin.Unit> r5 = r8.$callback
            r1.<init>(r4, r5, r2)
            r8.label = r3
            java.lang.Object r9 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r9, r1, r8)
            if (r9 != r0) goto L_0x0097
            return r0
        L_0x0097:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
        L_0x0099:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x009c:
            int r9 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7
            oOOO0O0O.oO0oOoO0.o00O0O r9 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$encodeTokenIfRequire$2$1 r1 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$encodeTokenIfRequire$2$1
            kotlin.jvm.functions.Function1<kotlin.Result<java.lang.String>, kotlin.Unit> r3 = r8.$callback
            android.content.Context r4 = r8.$mContext
            r1.<init>(r3, r4, r2)
            r8.label = r5
            java.lang.Object r9 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r9, r1, r8)
            if (r9 != r0) goto L_0x00b2
            return r0
        L_0x00b2:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$encodeTokenIfRequire$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ApiManager$encodeTokenIfRequire$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
