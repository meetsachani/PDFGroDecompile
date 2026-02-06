package io.ktor.util;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

final class CryptoKt__CryptoJvmKt$getDigestFunction$1 extends Lambda implements Function1<String, byte[]> {
    final /* synthetic */ String $algorithm;
    final /* synthetic */ Function1<String, String> $salt;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CryptoKt__CryptoJvmKt$getDigestFunction$1(String str, Function1<? super String, String> function1) {
        super(1);
        this.$algorithm = str;
        this.$salt = function1;
    }

    @NotNull
    public final byte[] invoke(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "e");
        String str2 = this.$algorithm;
        Function1<String, String> function1 = this.$salt;
        MessageDigest instance = MessageDigest.getInstance(str2);
        Charset charset = eyd3OXAZgV.HISPj7KHQ7;
        byte[] bytes = function1.invoke(str).getBytes(charset);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        instance.update(bytes);
        byte[] bytes2 = str.getBytes(charset);
        C8255OooO0o0.OooOO0o(bytes2, "this as java.lang.String).getBytes(charset)");
        byte[] digest = instance.digest(bytes2);
        C8255OooO0o0.OooOO0o(digest, "with(MessageDigest.getIn…text.toByteArray())\n    }");
        return digest;
    }
}
