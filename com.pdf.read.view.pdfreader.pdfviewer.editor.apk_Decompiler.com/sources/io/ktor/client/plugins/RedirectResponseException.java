package io.ktor.client.plugins;

import com.ironsource.qt;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class RedirectResponseException extends ResponseException {
    @NotNull
    private final String message;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RedirectResponseException(@NotNull C9972eyd3OXAZgV eyd3oxazgv, @NotNull String str) {
        super(eyd3oxazgv, str);
        C8255OooO0o0.OooOOO0(eyd3oxazgv, qt.n);
        C8255OooO0o0.OooOOO0(str, "cachedResponseText");
        StringBuilder sb = new StringBuilder("Unhandled redirect: ");
        sb.append(eyd3oxazgv.o0OOO0o().BsUTWEAMAI().o00ooo().DxDJysLV5r());
        sb.append(' ');
        sb.append(eyd3oxazgv.o0OOO0o().BsUTWEAMAI().getUrl());
        sb.append(". Status: ");
        sb.append(eyd3oxazgv.R7N8DF4OVS());
        sb.append(". Text: \"");
        this.message = OooOOO0.OooO0OO(sb, str, '\"');
    }

    @NotNull
    public String getMessage() {
        return this.message;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @C8197BsUTWEAMAI
    public RedirectResponseException(@NotNull C9972eyd3OXAZgV eyd3oxazgv) {
        this(eyd3oxazgv, "<no response text provided>");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, qt.n);
    }
}
