package oOOO0O0O.o0O0o0OO;

import com.dropbox.core.a.b$b;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0O0o0OO.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C3842cWbN6pumKk {
    private static final X509TrustManager a;

    /* renamed from: b  reason: collision with root package name */
    private static final SSLSocketFactory f4115b;
    private static final String[] c = {"TLSv1.2"};
    private static final String[] d = {"TLSv1.0"};
    private static final String[] e = {"TLSv1"};
    private static C3833BsUTWEAMAI f;
    private static final HashSet<String> g = new HashSet<>(Arrays.asList(new String[]{"SSL_ECDHE_RSA_WITH_AES_256_GCM_SHA384", "SSL_ECDHE_RSA_WITH_AES_256_CBC_SHA384", "SSL_ECDHE_RSA_WITH_AES_256_CBC_SHA", "SSL_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "SSL_ECDHE_RSA_WITH_AES_128_CBC_SHA256", "SSL_ECDHE_RSA_WITH_AES_128_CBC_SHA", "SSL_ECDHE_RSA_WITH_RC4_128_SHA", "SSL_DHE_RSA_WITH_AES_256_GCM_SHA384", "SSL_DHE_RSA_WITH_AES_256_CBC_SHA256", "SSL_DHE_RSA_WITH_AES_256_CBC_SHA", "SSL_DHE_RSA_WITH_AES_128_GCM_SHA256", "SSL_DHE_RSA_WITH_AES_128_CBC_SHA256", "SSL_DHE_RSA_WITH_AES_128_CBC_SHA", "SSL_RSA_WITH_AES_256_GCM_SHA384", "SSL_RSA_WITH_AES_256_CBC_SHA256", "SSL_RSA_WITH_AES_256_CBC_SHA", "SSL_RSA_WITH_AES_128_GCM_SHA256", "SSL_RSA_WITH_AES_128_CBC_SHA256", "SSL_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_RSA_WITH_RC4_128_SHA", "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", "TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", "TLS_DHE_RSA_WITH_AES_256_CBC_SHA", "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", "TLS_DHE_RSA_WITH_AES_128_CBC_SHA", "TLS_RSA_WITH_AES_256_GCM_SHA384", "TLS_RSA_WITH_AES_256_CBC_SHA256", "TLS_RSA_WITH_AES_256_CBC_SHA", "TLS_RSA_WITH_AES_128_GCM_SHA256", "TLS_RSA_WITH_AES_128_CBC_SHA256", "TLS_RSA_WITH_AES_128_CBC_SHA", "ECDHE-RSA-AES256-GCM-SHA384", "ECDHE-RSA-AES256-SHA384", "ECDHE-RSA-AES256-SHA", "ECDHE-RSA-AES128-GCM-SHA256", "ECDHE-RSA-AES128-SHA256", "ECDHE-RSA-AES128-SHA", "ECDHE-RSA-RC4-SHA", "DHE-RSA-AES256-GCM-SHA384", "DHE-RSA-AES256-SHA256", "DHE-RSA-AES256-SHA", "DHE-RSA-AES128-GCM-SHA256", "DHE-RSA-AES128-SHA256", "DHE-RSA-AES128-SHA", "AES256-GCM-SHA384", "AES256-SHA256", "AES256-SHA", "AES128-GCM-SHA256", "AES128-SHA256", "AES128-SHA"}));

    static {
        try {
            KeyStore instance = KeyStore.getInstance(KeyStore.getDefaultType());
            instance.load((InputStream) null, new char[0]);
            InputStream resourceAsStream = C3842cWbN6pumKk.class.getResourceAsStream("/com/dropbox/core/trusted-certs.raw");
            if (resourceAsStream != null) {
                try {
                    Wja3o2vx62(instance, resourceAsStream);
                    try {
                        resourceAsStream.close();
                    } catch (IOException unused) {
                    }
                    try {
                        TrustManagerFactory instance2 = TrustManagerFactory.getInstance("X509");
                        try {
                            instance2.init(instance);
                            TrustManager[] trustManagers = instance2.getTrustManagers();
                            if (trustManagers.length == 1) {
                                TrustManager trustManager = trustManagers[0];
                                if (trustManager instanceof X509TrustManager) {
                                    X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                                    a = x509TrustManager;
                                    TrustManager[] trustManagerArr = {x509TrustManager};
                                    try {
                                        SSLContext instance3 = SSLContext.getInstance("TLS");
                                        try {
                                            instance3.init((KeyManager[]) null, trustManagerArr, (SecureRandom) null);
                                            f4115b = new C3839R7N8DF4OVS(instance3.getSocketFactory());
                                        } catch (KeyManagementException e2) {
                                            throw SJowARcXwM.R7N8DF4OVS(e2, "Couldn't initialize SSLContext");
                                        }
                                    } catch (NoSuchAlgorithmException e3) {
                                        throw SJowARcXwM.R7N8DF4OVS(e3, "Couldn't create SSLContext");
                                    }
                                } else {
                                    throw new AssertionError("TrustManager not of type X509: " + trustManagers[0].getClass());
                                }
                            } else {
                                throw new AssertionError("More than 1 TrustManager created.");
                            }
                        } catch (KeyStoreException e4) {
                            throw SJowARcXwM.R7N8DF4OVS(e4, "Unable to initialize TrustManagerFactory with key store");
                        }
                    } catch (NoSuchAlgorithmException e5) {
                        throw SJowARcXwM.R7N8DF4OVS(e5, "Unable to create TrustManagerFactory");
                    }
                } catch (KeyStoreException e6) {
                    throw SJowARcXwM.R7N8DF4OVS(e6, "Error loading from \"/com/dropbox/core/trusted-certs.raw\"");
                } catch (b$b e7) {
                    throw SJowARcXwM.R7N8DF4OVS(e7, "Error loading from \"/com/dropbox/core/trusted-certs.raw\"");
                } catch (IOException e8) {
                    throw SJowARcXwM.R7N8DF4OVS(e8, "Error loading from \"/com/dropbox/core/trusted-certs.raw\"");
                } catch (Throwable th) {
                    try {
                        resourceAsStream.close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            } else {
                throw new AssertionError("Couldn't find resource \"/com/dropbox/core/trusted-certs.raw\"");
            }
        } catch (KeyStoreException e9) {
            throw SJowARcXwM.R7N8DF4OVS(e9, "Couldn't initialize KeyStore");
        } catch (CertificateException e10) {
            throw SJowARcXwM.R7N8DF4OVS(e10, "Couldn't initialize KeyStore");
        } catch (NoSuchAlgorithmException e11) {
            throw SJowARcXwM.R7N8DF4OVS(e11, "Couldn't initialize KeyStore");
        } catch (IOException e12) {
            throw SJowARcXwM.R7N8DF4OVS(e12, "Couldn't initialize KeyStore");
        }
    }

    public static void DxDJysLV5r(SSLSocket sSLSocket) {
        String[] strArr;
        String[] supportedProtocols = sSLSocket.getSupportedProtocols();
        int length = supportedProtocols.length;
        int i = 0;
        while (i < length) {
            String str = supportedProtocols[i];
            if (str.equals("TLSv1.2")) {
                sSLSocket.setEnabledProtocols(c);
            } else if (str.equals("TLSv1.0")) {
                sSLSocket.setEnabledProtocols(d);
            } else if (str.equals("TLSv1")) {
                sSLSocket.setEnabledProtocols(e);
            } else {
                i++;
            }
            String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
            C3833BsUTWEAMAI bsUTWEAMAI = f;
            if (bsUTWEAMAI == null || !Arrays.equals(bsUTWEAMAI.a, supportedCipherSuites)) {
                ArrayList arrayList = new ArrayList(g.size());
                for (String str2 : supportedCipherSuites) {
                    if (g.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
                String[] strArr2 = (String[]) arrayList.toArray(new String[arrayList.size()]);
                f = new C3833BsUTWEAMAI(supportedCipherSuites, strArr2);
                strArr = strArr2;
            } else {
                strArr = bsUTWEAMAI.f4110b;
            }
            sSLSocket.setEnabledCipherSuites(strArr);
            return;
        }
        throw new SSLException("Socket doesn't support protocols \"TLSv1.2\", \"TLSv1.0\" or \"TLSv1\".");
    }

    public static ArrayList HISPj7KHQ7(CertificateFactory certificateFactory, InputStream inputStream) {
        ArrayList arrayList = new ArrayList();
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        byte[] bArr = new byte[10240];
        while (true) {
            int readUnsignedShort = dataInputStream.readUnsignedShort();
            if (readUnsignedShort == 0) {
                if (dataInputStream.read() < 0) {
                    return arrayList;
                }
                throw new b$b("Found data after after zero-length header.", (Throwable) null);
            } else if (readUnsignedShort <= 10240) {
                dataInputStream.readFully(bArr, 0, readUnsignedShort);
                arrayList.add((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArr, 0, readUnsignedShort)));
            } else {
                throw new b$b(C2371HISPj7KHQ7.OooO(readUnsignedShort, "Invalid length for certificate entry: ").toString(), (Throwable) null);
            }
        }
    }

    public static void Wja3o2vx62(KeyStore keyStore, InputStream inputStream) {
        try {
            try {
                Iterator it2 = HISPj7KHQ7(CertificateFactory.getInstance("X.509"), inputStream).iterator();
                while (it2.hasNext()) {
                    X509Certificate x509Certificate = (X509Certificate) it2.next();
                    try {
                        keyStore.setCertificateEntry(x509Certificate.getSubjectX500Principal().getName(), x509Certificate);
                    } catch (KeyStoreException e2) {
                        throw new b$b("Error loading certificate: " + e2.getMessage(), e2);
                    }
                }
            } catch (CertificateException e3) {
                throw new b$b("Error loading certificate: " + e3.getMessage(), e3);
            }
        } catch (CertificateException e4) {
            throw SJowARcXwM.R7N8DF4OVS(e4, "Couldn't initialize X.509 CertificateFactory");
        }
    }

    public static void eyd3OXAZgV(HttpsURLConnection httpsURLConnection) {
        httpsURLConnection.setSSLSocketFactory(f4115b);
    }
}
