package oOOO0O0O.oO00ooo;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import org.slf4j.Marker;

/* renamed from: oOOO0O0O.oO00ooo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7630BsUTWEAMAI implements HostnameVerifier {
    private static final int ALT_DNS_NAME = 2;
    private static final int ALT_IPA_NAME = 7;
    private static final Pattern VERIFY_AS_IP_ADDRESS = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    public static final C7630BsUTWEAMAI o0000OO0 = new Object();

    public static List HISPj7KHQ7(X509Certificate x509Certificate, int i) {
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List next : subjectAlternativeNames) {
                if (next != null) {
                    if (next.size() >= 2) {
                        Integer num = (Integer) next.get(0);
                        if (num != null) {
                            if (num.intValue() == i && (str = (String) next.get(1)) != null) {
                                arrayList.add(str);
                            }
                        }
                    }
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    public static boolean Wja3o2vx62(String str, X509Certificate x509Certificate) {
        String HISPj7KHQ7;
        if (VERIFY_AS_IP_ADDRESS.matcher(str).matches()) {
            List HISPj7KHQ72 = HISPj7KHQ7(x509Certificate, 7);
            int size = HISPj7KHQ72.size();
            for (int i = 0; i < size; i++) {
                if (str.equalsIgnoreCase((String) HISPj7KHQ72.get(i))) {
                    return true;
                }
            }
        } else {
            String lowerCase = str.toLowerCase(Locale.US);
            List HISPj7KHQ73 = HISPj7KHQ7(x509Certificate, 2);
            int size2 = HISPj7KHQ73.size();
            int i2 = 0;
            boolean z = false;
            while (i2 < size2) {
                if (eyd3OXAZgV(lowerCase, (String) HISPj7KHQ73.get(i2))) {
                    return true;
                }
                i2++;
                z = true;
            }
            if (!z && (HISPj7KHQ7 = new C7640Wja3o2vx62(x509Certificate.getSubjectX500Principal()).HISPj7KHQ7()) != null) {
                return eyd3OXAZgV(lowerCase, HISPj7KHQ7);
            }
        }
        return false;
    }

    public static boolean eyd3OXAZgV(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                str = str.concat(".");
            }
            if (!str2.endsWith(".")) {
                str2 = str2.concat(".");
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains(Marker.ANY_MARKER)) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String substring = lowerCase.substring(1);
            if (!str.endsWith(substring)) {
                return false;
            }
            int length = str.length() - substring.length();
            return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
        }
        return false;
    }

    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            return Wja3o2vx62(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }
}
