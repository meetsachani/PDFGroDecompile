package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils;

import android.util.Base64;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.EncryptionHelper$getEncryptedToken$2", f = "EncryptionHelper.kt", l = {39}, m = "invokeSuspend")
final class EncryptionHelper$getEncryptedToken$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super String>, Object> {
    final /* synthetic */ String $salt;
    final /* synthetic */ String $timestamp;
    int label;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EncryptionHelper$getEncryptedToken$2(Wja3o2vx62 wja3o2vx62, String str, String str2, C9872eyd3OXAZgV<? super EncryptionHelper$getEncryptedToken$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = wja3o2vx62;
        this.$timestamp = str;
        this.$salt = str2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new EncryptionHelper$getEncryptedToken$2(this.this$0, this.$timestamp, this.$salt, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Wja3o2vx62 wja3o2vx62 = this.this$0;
            String str = this.$timestamp;
            this.label = 1;
            wja3o2vx62.getClass();
            obj = HISPj7KHQ7.OooO0Oo(C8374OooOooO.Wja3o2vx62(), new EncryptionHelper$createCustomizedToken$2(wja3o2vx62, str, (C9872eyd3OXAZgV<? super EncryptionHelper$createCustomizedToken$2>) null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str2 = this.$salt;
        Charset charset = eyd3OXAZgV.HISPj7KHQ7;
        byte[] bytes = str2.getBytes(charset);
        C8255OooO0o0.OooOO0o(bytes, "getBytes(...)");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher instance = Cipher.getInstance("AES/ECB/PKCS5Padding");
        instance.init(1, secretKeySpec);
        byte[] bytes2 = ((String) obj).getBytes(charset);
        C8255OooO0o0.OooOO0o(bytes2, "getBytes(...)");
        return Base64.encodeToString(instance.doFinal(bytes2), 2);
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super String> eyd3oxazgv) {
        return ((EncryptionHelper$getEncryptedToken$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
