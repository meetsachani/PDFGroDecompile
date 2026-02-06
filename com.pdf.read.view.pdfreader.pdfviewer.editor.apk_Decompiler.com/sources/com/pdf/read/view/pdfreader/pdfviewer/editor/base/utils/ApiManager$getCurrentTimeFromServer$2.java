package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils;

import android.content.Context;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.ItemUtcTime;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$getCurrentTimeFromServer$2", f = "ApiManager.kt", l = {162, 166, 168, 172, 176}, m = "invokeSuspend")
final class ApiManager$getCurrentTimeFromServer$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Object>, Object> {
    final /* synthetic */ Function2<ItemUtcTime, C9872eyd3OXAZgV<? super Unit>, Object> $callback;
    final /* synthetic */ Context $mContext;
    long J$0;
    Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ApiManager$getCurrentTimeFromServer$2(Context context, Function2<? super ItemUtcTime, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, C9872eyd3OXAZgV<? super ApiManager$getCurrentTimeFromServer$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$mContext = context;
        this.$callback = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ApiManager$getCurrentTimeFromServer$2(this.$mContext, this.$callback, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00be  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r13.label
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L_0x003b
            if (r1 == r6) goto L_0x0033
            if (r1 == r5) goto L_0x002a
            if (r1 == r4) goto L_0x002a
            if (r1 == r3) goto L_0x0023
            if (r1 != r2) goto L_0x001b
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x00e5
        L_0x001b:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0023:
            java.lang.Object r0 = r13.L$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x00d4
        L_0x002a:
            long r1 = r13.J$0
            java.lang.Object r4 = r13.L$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x00b5
        L_0x0033:
            long r1 = r13.J$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)     // Catch:{ all -> 0x0039 }
            goto L_0x006b
        L_0x0039:
            r14 = move-exception
            goto L_0x0074
        L_0x003b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            android.content.Context r14 = r13.$mContext
            boolean r14 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(r14)
            if (r14 == 0) goto L_0x00da
            long r1 = java.lang.System.nanoTime()
            android.content.Context r14 = r13.$mContext
            r8 = 2131953194(0x7f13062a, float:1.9542852E38)
            java.lang.String r14 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r8, r14)
            java.lang.String r14 = oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOo0(r14)
            oOOO0O0O.oO000.HISPj7KHQ7 r8 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.HISPj7KHQ7.HISPj7KHQ7()     // Catch:{ all -> 0x0039 }
            if (r8 == 0) goto L_0x006e
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r14)     // Catch:{ all -> 0x0039 }
            r13.J$0 = r1     // Catch:{ all -> 0x0039 }
            r13.label = r6     // Catch:{ all -> 0x0039 }
            java.lang.Object r14 = r8.Wja3o2vx62(r14, r13)     // Catch:{ all -> 0x0039 }
            if (r14 != r0) goto L_0x006b
            return r0
        L_0x006b:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.ItemUtcTime r14 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.ItemUtcTime) r14     // Catch:{ all -> 0x0039 }
            goto L_0x006f
        L_0x006e:
            r14 = r7
        L_0x006f:
            java.lang.Object r14 = kotlin.Result.m4391constructorimpl(r14)     // Catch:{ all -> 0x0039 }
            goto L_0x007c
        L_0x0074:
            kotlin.Result$Failure r14 = kotlin.Wja3o2vx62.HISPj7KHQ7(r14)
            java.lang.Object r14 = kotlin.Result.m4391constructorimpl(r14)
        L_0x007c:
            kotlin.jvm.functions.Function2<com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.ItemUtcTime, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r8 = r13.$callback
            boolean r9 = kotlin.Result.m4398isSuccessimpl(r14)
            if (r9 == 0) goto L_0x00b6
            r9 = r14
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.ItemUtcTime r9 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.ItemUtcTime) r9
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r11 = java.lang.System.nanoTime()
            long r11 = r11 - r1
            r10.toMillis(r11)
            if (r9 == 0) goto L_0x00a8
            boolean r10 = r9.getStatus()
            if (r10 != r6) goto L_0x00a8
            r13.L$0 = r14
            r13.J$0 = r1
            r13.label = r5
            java.lang.Object r4 = r8.invoke(r9, r13)
            if (r4 != r0) goto L_0x00a6
            return r0
        L_0x00a6:
            r4 = r14
            goto L_0x00b5
        L_0x00a8:
            r13.L$0 = r14
            r13.J$0 = r1
            r13.label = r4
            java.lang.Object r4 = r8.invoke(r7, r13)
            if (r4 != r0) goto L_0x00a6
            return r0
        L_0x00b5:
            r14 = r4
        L_0x00b6:
            kotlin.jvm.functions.Function2<com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.ItemUtcTime, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r4 = r13.$callback
            java.lang.Throwable r5 = kotlin.Result.m4394exceptionOrNullimpl(r14)
            if (r5 == 0) goto L_0x00d5
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r8 = java.lang.System.nanoTime()
            long r8 = r8 - r1
            r5.toMillis(r8)
            r13.L$0 = r14
            r13.label = r3
            java.lang.Object r1 = r4.invoke(r7, r13)
            if (r1 != r0) goto L_0x00d3
            return r0
        L_0x00d3:
            r0 = r14
        L_0x00d4:
            r14 = r0
        L_0x00d5:
            kotlin.Result r14 = kotlin.Result.m4390boximpl(r14)
            goto L_0x00e7
        L_0x00da:
            kotlin.jvm.functions.Function2<com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.ItemUtcTime, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r14 = r13.$callback
            r13.label = r2
            java.lang.Object r14 = r14.invoke(r7, r13)
            if (r14 != r0) goto L_0x00e5
            return r0
        L_0x00e5:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
        L_0x00e7:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$getCurrentTimeFromServer$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((ApiManager$getCurrentTimeFromServer$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
