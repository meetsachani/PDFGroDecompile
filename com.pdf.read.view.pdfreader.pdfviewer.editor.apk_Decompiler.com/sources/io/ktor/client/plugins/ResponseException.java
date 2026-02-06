package io.ktor.client.plugins;

import com.ironsource.qt;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public class ResponseException extends IllegalStateException {
    @NotNull
    private final transient C9972eyd3OXAZgV response;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ResponseException(@NotNull C9972eyd3OXAZgV eyd3oxazgv, @NotNull String str) {
        super("Bad response: " + eyd3oxazgv + ". Text: \"" + str + '\"');
        C8255OooO0o0.OooOOO0(eyd3oxazgv, qt.n);
        C8255OooO0o0.OooOOO0(str, "cachedResponseText");
        this.response = eyd3oxazgv;
    }

    @NotNull
    public final C9972eyd3OXAZgV getResponse() {
        return this.response;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @C8197BsUTWEAMAI
    public ResponseException(@NotNull C9972eyd3OXAZgV eyd3oxazgv) {
        this(eyd3oxazgv, "<no response text provided>");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, qt.n);
    }
}
