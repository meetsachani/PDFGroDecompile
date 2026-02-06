package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import javax.security.auth.x500.X500Principal;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oooOo.C8815OooO0OO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8863OoooOoo;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oo.C8898HISPj7KHQ7;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO000oo.OyIbF7L6XB;
import oOOO0O0O.oOO0OO0O.HISPj7KHQ7;
import oOOO0O0O.oOO0OO0O.eyd3OXAZgV;
import oOOO0O0O.oOOO0O0.C9201HISPj7KHQ7;
import oOOO0O0O.oOOO0O0.C9202Wja3o2vx62;

public class PKIXCertPath extends CertPath {
    static final List certPathEncodings;
    private List certificates;
    private final eyd3OXAZgV helper;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("PkiPath");
        arrayList.add("PEM");
        arrayList.add("PKCS7");
        certPathEncodings = Collections.unmodifiableList(arrayList);
    }

    public PKIXCertPath(InputStream inputStream, String str) throws CertificateException {
        super("X.509");
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
        this.helper = hISPj7KHQ7;
        try {
            boolean equalsIgnoreCase = str.equalsIgnoreCase("PkiPath");
            Provider provider = hISPj7KHQ7.o0000OO0;
            if (!equalsIgnoreCase) {
                if (!str.equalsIgnoreCase("PKCS7")) {
                    if (!str.equalsIgnoreCase("PEM")) {
                        throw new CertificateException("unsupported encoding: ".concat(str));
                    }
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                this.certificates = new ArrayList();
                CertificateFactory instance = CertificateFactory.getInstance("X.509", provider);
                while (true) {
                    Certificate generateCertificate = instance.generateCertificate(bufferedInputStream);
                    if (generateCertificate == null) {
                        break;
                    }
                    this.certificates.add(generateCertificate);
                }
            } else {
                C8825OooOOO0 OooO0oo = new C8815OooO0OO(inputStream, C3595DxDJysLV5r.OooOo0o(inputStream), false).OooO0oo();
                if (OooO0oo instanceof C8827OooOOOo) {
                    Enumeration OooOOOo = ((C8827OooOOOo) OooO0oo).OooOOOo();
                    this.certificates = new ArrayList();
                    CertificateFactory instance2 = CertificateFactory.getInstance("X.509", provider);
                    while (OooOOOo.hasMoreElements()) {
                        this.certificates.add(0, instance2.generateCertificate(new ByteArrayInputStream(((C8877cWbN6pumKk) OooOOOo.nextElement()).BsUTWEAMAI().SJowARcXwM())));
                    }
                } else {
                    throw new CertificateException("input stream does not contain a ASN1 SEQUENCE while reading PkiPath encoded data to load CertPath");
                }
            }
            this.certificates = sortCerts(this.certificates);
        } catch (IOException e) {
            throw new CertificateException("IOException throw while decoding CertPath:\n" + e.toString());
        } catch (NoSuchProviderException e2) {
            throw new CertificateException("BouncyCastle provider not found while trying to get a CertificateFactory:\n" + e2.toString());
        }
    }

    private List sortCerts(List list) {
        if (list.size() < 2) {
            return list;
        }
        X500Principal issuerX500Principal = ((X509Certificate) list.get(0)).getIssuerX500Principal();
        int i = 1;
        while (i != list.size()) {
            if (issuerX500Principal.equals(((X509Certificate) list.get(i)).getSubjectX500Principal())) {
                issuerX500Principal = ((X509Certificate) list.get(i)).getIssuerX500Principal();
                i++;
            } else {
                ArrayList arrayList = new ArrayList(list.size());
                ArrayList arrayList2 = new ArrayList(list);
                for (int i2 = 0; i2 < list.size(); i2++) {
                    X509Certificate x509Certificate = (X509Certificate) list.get(i2);
                    X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
                    int i3 = 0;
                    while (true) {
                        if (i3 == list.size()) {
                            arrayList.add(x509Certificate);
                            list.remove(i2);
                            break;
                        } else if (((X509Certificate) list.get(i3)).getIssuerX500Principal().equals(subjectX500Principal)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                if (arrayList.size() > 1) {
                    return arrayList2;
                }
                for (int i4 = 0; i4 != arrayList.size(); i4++) {
                    X500Principal issuerX500Principal2 = ((X509Certificate) arrayList.get(i4)).getIssuerX500Principal();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= list.size()) {
                            break;
                        }
                        X509Certificate x509Certificate2 = (X509Certificate) list.get(i5);
                        if (issuerX500Principal2.equals(x509Certificate2.getSubjectX500Principal())) {
                            arrayList.add(x509Certificate2);
                            list.remove(i5);
                            break;
                        }
                        i5++;
                    }
                }
                return list.size() > 0 ? arrayList2 : arrayList;
            }
        }
        return list;
    }

    private C8825OooOOO0 toASN1Object(X509Certificate x509Certificate) throws CertificateEncodingException {
        try {
            return new C8815OooO0OO(x509Certificate.getEncoded()).OooO0oo();
        } catch (Exception e) {
            throw new CertificateEncodingException("Exception while encoding certificate: " + e.toString());
        }
    }

    private byte[] toDEREncoded(C8877cWbN6pumKk cwbn6pumkk) throws CertificateEncodingException {
        try {
            return cwbn6pumkk.BsUTWEAMAI().SJowARcXwM();
        } catch (IOException e) {
            throw new CertificateEncodingException("Exception thrown: " + e);
        }
    }

    public List getCertificates() {
        return Collections.unmodifiableList(new ArrayList(this.certificates));
    }

    public byte[] getEncoded() throws CertificateEncodingException {
        Iterator encodings = getEncodings();
        if (!encodings.hasNext()) {
            return null;
        }
        Object next = encodings.next();
        if (next instanceof String) {
            return getEncoded((String) next);
        }
        return null;
    }

    public Iterator getEncodings() {
        return certPathEncodings.iterator();
    }

    public byte[] getEncoded(String str) throws CertificateEncodingException {
        if (str.equalsIgnoreCase("PkiPath")) {
            C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
            List list = this.certificates;
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                sJowARcXwM.HISPj7KHQ7(toASN1Object((X509Certificate) listIterator.previous()));
            }
            return toDEREncoded(new C8862OoooOoO(sJowARcXwM));
        }
        int i = 0;
        if (str.equalsIgnoreCase("PKCS7")) {
            C8898HISPj7KHQ7 hISPj7KHQ7 = new C8898HISPj7KHQ7(DxDJysLV5r.OoooO0O, (OyIbF7L6XB) null);
            C8875SJowARcXwM sJowARcXwM2 = new C8875SJowARcXwM();
            while (i != this.certificates.size()) {
                sJowARcXwM2.HISPj7KHQ7(toASN1Object((X509Certificate) this.certificates.get(i)));
                i++;
            }
            return toDEREncoded(new C8898HISPj7KHQ7(DxDJysLV5r.OoooO, new OyIbF7L6XB(new C8816OooO0Oo(1), new C8863OoooOoo(), hISPj7KHQ7, new C8863OoooOoo(sJowARcXwM2), new C8863OoooOoo())));
        } else if (str.equalsIgnoreCase("PEM")) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C9202Wja3o2vx62 wja3o2vx62 = new C9202Wja3o2vx62(new OutputStreamWriter(byteArrayOutputStream));
            while (i != this.certificates.size()) {
                try {
                    wja3o2vx62.Wja3o2vx62(new C9201HISPj7KHQ7(((X509Certificate) this.certificates.get(i)).getEncoded()));
                    i++;
                } catch (Exception unused) {
                    throw new CertificateEncodingException("can't encode certificate for PEM encoded path");
                }
            }
            wja3o2vx62.close();
            return byteArrayOutputStream.toByteArray();
        } else {
            throw new CertificateEncodingException("unsupported encoding: ".concat(str));
        }
    }

    public PKIXCertPath(List list) {
        super("X.509");
        this.helper = new HISPj7KHQ7();
        this.certificates = sortCerts(new ArrayList(list));
    }
}
