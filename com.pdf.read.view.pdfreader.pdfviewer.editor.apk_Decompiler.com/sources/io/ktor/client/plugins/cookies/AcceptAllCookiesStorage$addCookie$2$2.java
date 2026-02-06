package io.ktor.client.plugins.cookies;

import io.ktor.http.SJowARcXwM;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0O0O.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class AcceptAllCookiesStorage$addCookie$2$2 extends Lambda implements Function1<BsUTWEAMAI, Boolean> {
    final /* synthetic */ BsUTWEAMAI $cookie;
    final /* synthetic */ SJowARcXwM $requestUrl;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AcceptAllCookiesStorage$addCookie$2$2(BsUTWEAMAI bsUTWEAMAI, SJowARcXwM sJowARcXwM) {
        super(1);
        this.$cookie = bsUTWEAMAI;
        this.$requestUrl = sJowARcXwM;
    }

    @NotNull
    public final Boolean invoke(@NotNull BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "it");
        return Boolean.valueOf(C8255OooO0o0.OooO0o(bsUTWEAMAI.BsUTWEAMAI(), this.$cookie.BsUTWEAMAI()) && OooO0O0.OooOOoo(bsUTWEAMAI, this.$requestUrl));
    }
}
