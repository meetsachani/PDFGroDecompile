package okhttp3;

import com.applovin.sdk.AppLovinEventParameters;
import com.ironsource.dc;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

public final class Credentials {
    @NotNull
    public static final Credentials INSTANCE = new Credentials();

    private Credentials() {
    }

    @NotNull
    public static final String basic(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        C8255OooO0o0.OooOOO0(str2, "password");
        return basic$default(str, str2, (Charset) null, 4, (Object) null);
    }

    public static /* synthetic */ String basic$default(String str, String str2, Charset charset, int i, Object obj) {
        if ((i & 4) != 0) {
            charset = StandardCharsets.ISO_8859_1;
            C8255OooO0o0.OooOO0o(charset, "ISO_8859_1");
        }
        return basic(str, str2, charset);
    }

    @NotNull
    public static final String basic(@NotNull String str, @NotNull String str2, @NotNull Charset charset) {
        C8255OooO0o0.OooOOO0(str, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        C8255OooO0o0.OooOOO0(str2, "password");
        C8255OooO0o0.OooOOO0(charset, dc.M);
        String str3 = str + ':' + str2;
        ByteString.Companion.getClass();
        C8255OooO0o0.OooOOO0(str3, "<this>");
        byte[] bytes = str3.getBytes(charset);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        return C8255OooO0o0.OoooOoO(new ByteString(bytes).base64(), "Basic ");
    }
}
