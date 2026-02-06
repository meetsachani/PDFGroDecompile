package io.ktor.client.plugins.cookies;

import com.ironsource.dc;
import io.ktor.http.CookieEncoding;
import io.ktor.http.HISPj7KHQ7;
import io.ktor.http.eyd3OXAZgV;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0O0O.BsUTWEAMAI;
import oOOO0O0O.oO0O0O.cWbN6pumKk;
import oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI;
import oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class HttpCookiesKt$renderClientCookies$1 extends FunctionReferenceImpl implements Function1<BsUTWEAMAI, String> {
    public static final HttpCookiesKt$renderClientCookies$1 INSTANCE = new HttpCookiesKt$renderClientCookies$1();

    public HttpCookiesKt$renderClientCookies$1() {
        super(1, eyd3OXAZgV.class, "renderCookieHeader", "renderCookieHeader(Lio/ktor/http/Cookie;)Ljava/lang/String;", 1);
    }

    @NotNull
    public final String invoke(@NotNull BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "p0");
        int i = eyd3OXAZgV.HISPj7KHQ7;
        StringBuilder sb = new StringBuilder();
        sb.append(bsUTWEAMAI.BsUTWEAMAI());
        sb.append(dc.T);
        String SJowARcXwM = bsUTWEAMAI.SJowARcXwM();
        CookieEncoding eyd3OXAZgV = bsUTWEAMAI.eyd3OXAZgV();
        C8255OooO0o0.OooOOO0(SJowARcXwM, "value");
        C8255OooO0o0.OooOOO0(eyd3OXAZgV, "encoding");
        int i2 = cWbN6pumKk.HISPj7KHQ7[eyd3OXAZgV.ordinal()];
        int i3 = 0;
        if (i2 == 1) {
            while (i3 < SJowARcXwM.length()) {
                if (!eyd3OXAZgV.eyd3OXAZgV(SJowARcXwM.charAt(i3))) {
                    i3++;
                } else {
                    throw new IllegalArgumentException("The cookie value contains characters that cannot be encoded in RAW format.  Consider URL_ENCODING mode");
                }
            }
        } else if (i2 != 2) {
            if (i2 == 3) {
                int i4 = oOOO0O0O.oO0O0o0O.eyd3OXAZgV.HISPj7KHQ7;
                C7738DxDJysLV5r dxDJysLV5r = new C7738DxDJysLV5r();
                try {
                    C9591OooOO0o.OoooO0O(dxDJysLV5r, SJowARcXwM, 0, SJowARcXwM.length(), oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7);
                    C7737BsUTWEAMAI o000000 = dxDJysLV5r.o000000();
                    C8255OooO0o0.OooOOO0(o000000, "<this>");
                    SJowARcXwM = oOOO0O0O.oO0O0o0O.eyd3OXAZgV.Wja3o2vx62(C9591OooOO0o.Oooo0(o000000));
                } catch (Throwable th) {
                    dxDJysLV5r.close();
                    throw th;
                }
            } else if (i2 == 4) {
                SJowARcXwM = HISPj7KHQ7.OyIbF7L6XB(SJowARcXwM, true);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else if (!OooOO0.o0OO00O(SJowARcXwM, '\"')) {
            while (true) {
                if (i3 >= SJowARcXwM.length()) {
                    break;
                } else if (eyd3OXAZgV.eyd3OXAZgV(SJowARcXwM.charAt(i3))) {
                    SJowARcXwM = OooOOO0.eyd3OXAZgV('\"', "\"", SJowARcXwM);
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            throw new IllegalArgumentException("The cookie value contains characters that cannot be encoded in DQUOTES format. Consider URL_ENCODING mode");
        }
        sb.append(SJowARcXwM);
        return sb.toString();
    }
}
