package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oooOO.C8771OooO0OO;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.tls.CertificateChainCleaner;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;

public final class CertificatePinner {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final CertificatePinner DEFAULT = new Builder().build();
    @Nullable
    private final CertificateChainCleaner certificateChainCleaner;
    @NotNull
    private final Set<Pin> pins;

    public static final class Builder {
        @NotNull
        private final List<Pin> pins = new ArrayList();

        @NotNull
        public final Builder add(@NotNull String str, @NotNull String... strArr) {
            C8255OooO0o0.OooOOO0(str, "pattern");
            C8255OooO0o0.OooOOO0(strArr, "pins");
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                String str2 = strArr[i];
                i++;
                getPins().add(new Pin(str, str2));
            }
            return this;
        }

        @NotNull
        public final CertificatePinner build() {
            return new CertificatePinner(OooOO0.o000OoO(this.pins), (CertificateChainCleaner) null, 2, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final List<Pin> getPins() {
            return this.pins;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String pin(@NotNull Certificate certificate) {
            C8255OooO0o0.OooOOO0(certificate, "certificate");
            if (certificate instanceof X509Certificate) {
                return C8255OooO0o0.OoooOoO(sha256Hash((X509Certificate) certificate).base64(), "sha256/");
            }
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
        }

        @NotNull
        public final ByteString sha1Hash(@NotNull X509Certificate x509Certificate) {
            C8255OooO0o0.OooOOO0(x509Certificate, "<this>");
            C8771OooO0OO oooO0OO = ByteString.Companion;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            C8255OooO0o0.OooOO0o(encoded, "publicKey.encoded");
            return C8771OooO0OO.DxDJysLV5r(oooO0OO, encoded).sha1();
        }

        @NotNull
        public final ByteString sha256Hash(@NotNull X509Certificate x509Certificate) {
            C8255OooO0o0.OooOOO0(x509Certificate, "<this>");
            C8771OooO0OO oooO0OO = ByteString.Companion;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            C8255OooO0o0.OooOO0o(encoded, "publicKey.encoded");
            return C8771OooO0OO.DxDJysLV5r(oooO0OO, encoded).sha256();
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class Pin {
        @NotNull
        private final ByteString hash;
        @NotNull
        private final String hashAlgorithm;
        @NotNull
        private final String pattern;

        public Pin(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "pattern");
            C8255OooO0o0.OooOOO0(str2, "pin");
            if ((!C8337OooOOo0.o0ooOOo(str, "*.", false) || oOOO0O0O.oO0oOo00.OooOO0.o00000Oo(str, Marker.ANY_MARKER, 1, false, 4) != -1) && ((!C8337OooOOo0.o0ooOOo(str, "**.", false) || oOOO0O0O.oO0oOo00.OooOO0.o00000Oo(str, Marker.ANY_MARKER, 2, false, 4) != -1) && oOOO0O0O.oO0oOo00.OooOO0.o00000Oo(str, Marker.ANY_MARKER, 0, false, 6) != -1)) {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(str, "Unexpected pattern: ").toString());
            }
            String canonicalHost = HostnamesKt.toCanonicalHost(str);
            if (canonicalHost != null) {
                this.pattern = canonicalHost;
                if (C8337OooOOo0.o0ooOOo(str2, "sha1/", false)) {
                    this.hashAlgorithm = "sha1";
                    C8771OooO0OO oooO0OO = ByteString.Companion;
                    String substring = str2.substring(5);
                    C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
                    oooO0OO.getClass();
                    ByteString HISPj7KHQ7 = C8771OooO0OO.HISPj7KHQ7(substring);
                    if (HISPj7KHQ7 != null) {
                        this.hash = HISPj7KHQ7;
                        return;
                    }
                    throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(str2, "Invalid pin hash: "));
                } else if (C8337OooOOo0.o0ooOOo(str2, "sha256/", false)) {
                    this.hashAlgorithm = "sha256";
                    C8771OooO0OO oooO0OO2 = ByteString.Companion;
                    String substring2 = str2.substring(7);
                    C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String).substring(startIndex)");
                    oooO0OO2.getClass();
                    ByteString HISPj7KHQ72 = C8771OooO0OO.HISPj7KHQ7(substring2);
                    if (HISPj7KHQ72 != null) {
                        this.hash = HISPj7KHQ72;
                        return;
                    }
                    throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(str2, "Invalid pin hash: "));
                } else {
                    throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(str2, "pins must start with 'sha256/' or 'sha1/': "));
                }
            } else {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(str, "Invalid pattern: "));
            }
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pin)) {
                return false;
            }
            Pin pin = (Pin) obj;
            return C8255OooO0o0.OooO0o(this.pattern, pin.pattern) && C8255OooO0o0.OooO0o(this.hashAlgorithm, pin.hashAlgorithm) && C8255OooO0o0.OooO0o(this.hash, pin.hash);
        }

        @NotNull
        public final ByteString getHash() {
            return this.hash;
        }

        @NotNull
        public final String getHashAlgorithm() {
            return this.hashAlgorithm;
        }

        @NotNull
        public final String getPattern() {
            return this.pattern;
        }

        public int hashCode() {
            return this.hash.hashCode() + OooOOO0.HISPj7KHQ7(this.pattern.hashCode() * 31, 31, this.hashAlgorithm);
        }

        public final boolean matchesCertificate(@NotNull X509Certificate x509Certificate) {
            C8255OooO0o0.OooOOO0(x509Certificate, "certificate");
            String str = this.hashAlgorithm;
            if (C8255OooO0o0.OooO0o(str, "sha256")) {
                return C8255OooO0o0.OooO0o(this.hash, CertificatePinner.Companion.sha256Hash(x509Certificate));
            }
            if (C8255OooO0o0.OooO0o(str, "sha1")) {
                return C8255OooO0o0.OooO0o(this.hash, CertificatePinner.Companion.sha1Hash(x509Certificate));
            }
            return false;
        }

        public final boolean matchesHostname(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "hostname");
            if (C8337OooOOo0.o0ooOOo(this.pattern, "**.", false)) {
                int length = this.pattern.length() - 3;
                int length2 = str.length() - length;
                if (!C8337OooOOo0.o00ooo(str, str.length() - length, this.pattern, 3, length, false)) {
                    return false;
                }
                if (!(length2 == 0 || str.charAt(length2 - 1) == '.')) {
                    return false;
                }
            } else if (!C8337OooOOo0.o0ooOOo(this.pattern, "*.", false)) {
                return str.equals(this.pattern);
            } else {
                int length3 = this.pattern.length() - 1;
                int length4 = str.length() - length3;
                if (!C8337OooOOo0.o00ooo(str, str.length() - length3, this.pattern, 1, length3, false) || oOOO0O0O.oO0oOo00.OooOO0.o00000oo(str, '.', length4 - 1, 4) != -1) {
                    return false;
                }
            }
            return true;
        }

        @NotNull
        public String toString() {
            return this.hashAlgorithm + '/' + this.hash.base64();
        }
    }

    public CertificatePinner(@NotNull Set<Pin> set, @Nullable CertificateChainCleaner certificateChainCleaner2) {
        C8255OooO0o0.OooOOO0(set, "pins");
        this.pins = set;
        this.certificateChainCleaner = certificateChainCleaner2;
    }

    @NotNull
    public static final String pin(@NotNull Certificate certificate) {
        return Companion.pin(certificate);
    }

    @NotNull
    public static final ByteString sha1Hash(@NotNull X509Certificate x509Certificate) {
        return Companion.sha1Hash(x509Certificate);
    }

    @NotNull
    public static final ByteString sha256Hash(@NotNull X509Certificate x509Certificate) {
        return Companion.sha256Hash(x509Certificate);
    }

    public final void check(@NotNull String str, @NotNull List<? extends Certificate> list) throws SSLPeerUnverifiedException {
        C8255OooO0o0.OooOOO0(str, "hostname");
        C8255OooO0o0.OooOOO0(list, "peerCertificates");
        check$okhttp(str, new CertificatePinner$check$1(this, list, str));
    }

    public final void check$okhttp(@NotNull String str, @NotNull Function0<? extends List<? extends X509Certificate>> function0) {
        C8255OooO0o0.OooOOO0(str, "hostname");
        C8255OooO0o0.OooOOO0(function0, "cleanedPeerCertificatesFn");
        List<Pin> findMatchingPins = findMatchingPins(str);
        if (!findMatchingPins.isEmpty()) {
            List<X509Certificate> list = (List) function0.invoke();
            for (X509Certificate x509Certificate : list) {
                Iterator<Pin> it2 = findMatchingPins.iterator();
                ByteString byteString = null;
                ByteString byteString2 = null;
                while (true) {
                    if (it2.hasNext()) {
                        Pin next = it2.next();
                        String hashAlgorithm = next.getHashAlgorithm();
                        if (C8255OooO0o0.OooO0o(hashAlgorithm, "sha256")) {
                            if (byteString == null) {
                                byteString = Companion.sha256Hash(x509Certificate);
                            }
                            if (C8255OooO0o0.OooO0o(next.getHash(), byteString)) {
                                return;
                            }
                        } else if (C8255OooO0o0.OooO0o(hashAlgorithm, "sha1")) {
                            if (byteString2 == null) {
                                byteString2 = Companion.sha1Hash(x509Certificate);
                            }
                            if (C8255OooO0o0.OooO0o(next.getHash(), byteString2)) {
                                return;
                            }
                        } else {
                            throw new AssertionError(C8255OooO0o0.OoooOoO(next.getHashAlgorithm(), "unsupported hashAlgorithm: "));
                        }
                    }
                }
            }
            StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
            for (X509Certificate x509Certificate2 : list) {
                sb.append("\n    ");
                sb.append(Companion.pin(x509Certificate2));
                sb.append(": ");
                sb.append(x509Certificate2.getSubjectDN().getName());
            }
            sb.append("\n  Pinned certificates for ");
            sb.append(str);
            sb.append(":");
            for (Pin append : findMatchingPins) {
                sb.append("\n    ");
                sb.append(append);
            }
            String sb2 = sb.toString();
            C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
            throw new SSLPeerUnverifiedException(sb2);
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof CertificatePinner) {
            CertificatePinner certificatePinner = (CertificatePinner) obj;
            return C8255OooO0o0.OooO0o(certificatePinner.pins, this.pins) && C8255OooO0o0.OooO0o(certificatePinner.certificateChainCleaner, this.certificateChainCleaner);
        }
    }

    @NotNull
    public final List<Pin> findMatchingPins(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "hostname");
        List list = EmptyList.INSTANCE;
        for (Object next : this.pins) {
            if (((Pin) next).matchesHostname(str)) {
                if (list.isEmpty()) {
                    list = new ArrayList();
                }
                C8259OooOO0O.OooO00o(list).add(next);
            }
        }
        return list;
    }

    @Nullable
    public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
        return this.certificateChainCleaner;
    }

    @NotNull
    public final Set<Pin> getPins() {
        return this.pins;
    }

    public int hashCode() {
        int hashCode = (this.pins.hashCode() + 1517) * 41;
        CertificateChainCleaner certificateChainCleaner2 = this.certificateChainCleaner;
        return hashCode + (certificateChainCleaner2 != null ? certificateChainCleaner2.hashCode() : 0);
    }

    @NotNull
    public final CertificatePinner withCertificateChainCleaner$okhttp(@NotNull CertificateChainCleaner certificateChainCleaner2) {
        C8255OooO0o0.OooOOO0(certificateChainCleaner2, "certificateChainCleaner");
        return C8255OooO0o0.OooO0o(this.certificateChainCleaner, certificateChainCleaner2) ? this : new CertificatePinner(this.pins, certificateChainCleaner2);
    }

    @C8197BsUTWEAMAI
    public final void check(@NotNull String str, @NotNull Certificate... certificateArr) throws SSLPeerUnverifiedException {
        C8255OooO0o0.OooOOO0(str, "hostname");
        C8255OooO0o0.OooOOO0(certificateArr, "peerCertificates");
        check(str, (List<? extends Certificate>) C8179OooO0oO.o000000(certificateArr));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CertificatePinner(Set set, CertificateChainCleaner certificateChainCleaner2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(set, (i & 2) != 0 ? null : certificateChainCleaner2);
    }
}
