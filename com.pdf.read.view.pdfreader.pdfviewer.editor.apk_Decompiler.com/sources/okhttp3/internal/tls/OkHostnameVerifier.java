package okhttp3.internal.tls;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.collections.EmptyList;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Marker;

public final class OkHostnameVerifier implements HostnameVerifier {
    private static final int ALT_DNS_NAME = 2;
    private static final int ALT_IPA_NAME = 7;
    @NotNull
    public static final OkHostnameVerifier INSTANCE = new OkHostnameVerifier();

    private OkHostnameVerifier() {
    }

    private final String asciiToLowercase(String str) {
        if (!isAscii(str)) {
            return str;
        }
        Locale locale = Locale.US;
        return OooOOO0.OooO0o(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
    }

    private final List<String> getSubjectAltNames(X509Certificate x509Certificate, int i) {
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return EmptyList.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            for (List next : subjectAlternativeNames) {
                if (next != null) {
                    if (next.size() >= 2) {
                        if (C8255OooO0o0.OooO0o(next.get(0), Integer.valueOf(i))) {
                            Object obj = next.get(1);
                            if (obj != null) {
                                arrayList.add((String) obj);
                            }
                        }
                    }
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return EmptyList.INSTANCE;
        }
    }

    private final boolean isAscii(String str) {
        int i;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(length2, 0, "endIndex < beginIndex: ", " < ").toString());
        } else if (length2 <= str.length()) {
            long j = 0;
            int i2 = 0;
            while (i2 < length2) {
                char charAt = str.charAt(i2);
                if (charAt < 128) {
                    j++;
                } else {
                    if (charAt < 2048) {
                        i = 2;
                    } else if (charAt < 55296 || charAt > 57343) {
                        i = 3;
                    } else {
                        int i3 = i2 + 1;
                        char charAt2 = i3 < length2 ? str.charAt(i3) : 0;
                        if (charAt > 56319 || charAt2 < 56320 || charAt2 > 57343) {
                            j++;
                            i2 = i3;
                        } else {
                            j += (long) 4;
                            i2 += 2;
                        }
                    }
                    j += (long) i;
                }
                i2++;
            }
            return length == ((int) j);
        } else {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(length2, "endIndex > string.length: ", " > ");
            OooOO0.append(str.length());
            throw new IllegalArgumentException(OooOO0.toString().toString());
        }
    }

    private final boolean verifyHostname(String str, X509Certificate x509Certificate) {
        String asciiToLowercase = asciiToLowercase(str);
        Iterable<String> subjectAltNames = getSubjectAltNames(x509Certificate, 2);
        if ((subjectAltNames instanceof Collection) && ((Collection) subjectAltNames).isEmpty()) {
            return false;
        }
        for (String verifyHostname : subjectAltNames) {
            if (INSTANCE.verifyHostname(asciiToLowercase, verifyHostname)) {
                return true;
            }
        }
        return false;
    }

    private final boolean verifyIpAddress(String str, X509Certificate x509Certificate) {
        String canonicalHost = HostnamesKt.toCanonicalHost(str);
        Iterable<String> subjectAltNames = getSubjectAltNames(x509Certificate, 7);
        if ((subjectAltNames instanceof Collection) && ((Collection) subjectAltNames).isEmpty()) {
            return false;
        }
        for (String canonicalHost2 : subjectAltNames) {
            if (C8255OooO0o0.OooO0o(canonicalHost, HostnamesKt.toCanonicalHost(canonicalHost2))) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final List<String> allSubjectAltNames(@NotNull X509Certificate x509Certificate) {
        C8255OooO0o0.OooOOO0(x509Certificate, "certificate");
        List<String> subjectAltNames = getSubjectAltNames(x509Certificate, 7);
        return OooOO0.o0000OOo(getSubjectAltNames(x509Certificate, 2), subjectAltNames);
    }

    public boolean verify(@NotNull String str, @NotNull SSLSession sSLSession) {
        C8255OooO0o0.OooOOO0(str, "host");
        C8255OooO0o0.OooOOO0(sSLSession, "session");
        if (!isAscii(str)) {
            return false;
        }
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            if (certificate != null) {
                return verify(str, (X509Certificate) certificate);
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
        } catch (SSLException unused) {
            return false;
        }
    }

    public final boolean verify(@NotNull String str, @NotNull X509Certificate x509Certificate) {
        C8255OooO0o0.OooOOO0(str, "host");
        C8255OooO0o0.OooOOO0(x509Certificate, "certificate");
        if (Util.canParseAsIpAddress(str)) {
            return verifyIpAddress(str, x509Certificate);
        }
        return verifyHostname(str, x509Certificate);
    }

    private final boolean verifyHostname(String str, String str2) {
        if (str != null && str.length() != 0 && !C8337OooOOo0.o0ooOOo(str, ".", false) && !C8337OooOOo0.o00O0O(str, "..", false) && str2 != null && str2.length() != 0 && !C8337OooOOo0.o0ooOOo(str2, ".", false) && !C8337OooOOo0.o00O0O(str2, "..", false)) {
            if (!C8337OooOOo0.o00O0O(str, ".", false)) {
                str = C8255OooO0o0.OoooOoO(".", str);
            }
            if (!C8337OooOOo0.o00O0O(str2, ".", false)) {
                str2 = C8255OooO0o0.OoooOoO(".", str2);
            }
            String asciiToLowercase = asciiToLowercase(str2);
            if (!oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(asciiToLowercase, Marker.ANY_MARKER, false)) {
                return C8255OooO0o0.OooO0o(str, asciiToLowercase);
            }
            if (!C8337OooOOo0.o0ooOOo(asciiToLowercase, "*.", false) || oOOO0O0O.oO0oOo00.OooOO0.o00000OO(asciiToLowercase, '*', 1, false, 4) != -1 || str.length() < asciiToLowercase.length() || "*.".equals(asciiToLowercase)) {
                return false;
            }
            String substring = asciiToLowercase.substring(1);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
            if (!C8337OooOOo0.o00O0O(str, substring, false)) {
                return false;
            }
            int length = str.length() - substring.length();
            if (length <= 0 || oOOO0O0O.oO0oOo00.OooOO0.o00000oo(str, '.', length - 1, 4) == -1) {
                return true;
            }
            return false;
        }
        return false;
    }
}
