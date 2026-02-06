package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils;

import android.util.Base64;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.EncryptionHelper$encodeToBase64$2", f = "EncryptionHelper.kt", l = {}, m = "invokeSuspend")
final class EncryptionHelper$encodeToBase64$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super String>, Object> {
    final /* synthetic */ String $input;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EncryptionHelper$encodeToBase64$2(String str, C9872eyd3OXAZgV<? super EncryptionHelper$encodeToBase64$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$input = str;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new EncryptionHelper$encodeToBase64$2(this.$input, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            byte[] bytes = this.$input.getBytes(eyd3OXAZgV.HISPj7KHQ7);
            C8255OooO0o0.OooOO0o(bytes, "getBytes(...)");
            return Base64.encodeToString(bytes, 2);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super String> eyd3oxazgv) {
        return ((EncryptionHelper$encodeToBase64$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
