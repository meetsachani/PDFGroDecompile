package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions;

import androidx.appcompat.widget.AppCompatEditText;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.ViewExtKt$showAnimatedHint$1$1", f = "ViewExt.kt", l = {269}, m = "invokeSuspend")
final class ViewExtKt$showAnimatedHint$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ AppCompatEditText $appCompatEditText;
    final /* synthetic */ String $hintText;
    final /* synthetic */ long $interval;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewExtKt$showAnimatedHint$1$1(String str, long j, AppCompatEditText appCompatEditText, C9872eyd3OXAZgV<? super ViewExtKt$showAnimatedHint$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$hintText = str;
        this.$interval = j;
        this.$appCompatEditText = appCompatEditText;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ViewExtKt$showAnimatedHint$1$1(this.$hintText, this.$interval, this.$appCompatEditText, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0026
            if (r1 != r3) goto L_0x001e
            int r1 = r10.I$2
            int r4 = r10.I$1
            long r5 = r10.J$0
            int r7 = r10.I$0
            java.lang.Object r8 = r10.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r10.L$0
            androidx.appcompat.widget.AppCompatEditText r9 = (androidx.appcompat.widget.AppCompatEditText) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x0052
        L_0x001e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0026:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            java.lang.String r11 = r10.$hintText
            int r11 = r11.length()
            long r4 = r10.$interval
            androidx.appcompat.widget.AppCompatEditText r1 = r10.$appCompatEditText
            java.lang.String r6 = r10.$hintText
            r7 = r11
            r9 = r1
            r1 = r2
            r8 = r6
            r5 = r4
        L_0x003a:
            if (r1 >= r7) goto L_0x0062
            r10.L$0 = r9
            r10.L$1 = r8
            r10.I$0 = r7
            r10.J$0 = r5
            r10.I$1 = r1
            r10.I$2 = r1
            r10.label = r3
            java.lang.Object r11 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r5, r10)
            if (r11 != r0) goto L_0x0051
            return r0
        L_0x0051:
            r4 = r1
        L_0x0052:
            int r1 = r1 + r3
            java.lang.String r11 = r8.substring(r2, r1)
            java.lang.String r1 = "substring(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r1)
            r9.setHint(r11)
            int r1 = r4 + 1
            goto L_0x003a
        L_0x0062:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.ViewExtKt$showAnimatedHint$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ViewExtKt$showAnimatedHint$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
