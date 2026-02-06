package oOOO0O0O.oO00ooo0;

import com.ironsource.ne;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooo.C7635OooO0OO;
import oOOO0O0O.oOo0000O.oo000o;

/* renamed from: oOOO0O0O.oO00ooo0.OooO0oo  reason: case insensitive filesystem */
public class C7650OooO0oo {
    private static final C7635OooO0OO DEFAULT_PLATFORM = C7635OooO0OO.DxDJysLV5r();
    private static C7650OooO0oo NEGOTIATOR;
    /* access modifiers changed from: private */
    public static final Logger logger;
    public final C7635OooO0OO HISPj7KHQ7;

    static {
        C7650OooO0oo oooO0oo;
        Class<C7650OooO0oo> cls = C7650OooO0oo.class;
        logger = Logger.getLogger(cls.getName());
        ClassLoader classLoader = cls.getClassLoader();
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e) {
            logger.log(Level.FINE, "Unable to find Conscrypt. Skipping", e);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e2) {
                logger.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", e2);
                oooO0oo = new C7650OooO0oo(DEFAULT_PLATFORM);
            }
        }
        oooO0oo = new C7650OooO0oo(DEFAULT_PLATFORM);
        NEGOTIATOR = oooO0oo;
    }

    public C7650OooO0oo(C7635OooO0OO oooO0OO) {
        C5505OooOOO0.OoooO0O(oooO0OO, ne.G);
        this.HISPj7KHQ7 = oooO0OO;
    }

    public static boolean BsUTWEAMAI(String str) {
        if (str.contains("_")) {
            return false;
        }
        try {
            C5505OooOOO0.Oooo0o0(str, "Userinfo must not be present on authority: '%s'", oo000o.Wja3o2vx62(str).getAuthority().indexOf(64) == -1);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public static C7650OooO0oo eyd3OXAZgV() {
        return NEGOTIATOR;
    }

    public String DxDJysLV5r(SSLSocket sSLSocket) {
        return this.HISPj7KHQ7.R7N8DF4OVS(sSLSocket);
    }

    public String R7N8DF4OVS(SSLSocket sSLSocket, String str, List list) {
        C7635OooO0OO oooO0OO = this.HISPj7KHQ7;
        if (list != null) {
            Wja3o2vx62(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String DxDJysLV5r = DxDJysLV5r(sSLSocket);
            if (DxDJysLV5r != null) {
                return DxDJysLV5r;
            }
            throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + list);
        } finally {
            oooO0OO.HISPj7KHQ7(sSLSocket);
        }
    }

    public void Wja3o2vx62(SSLSocket sSLSocket, String str, List list) {
        this.HISPj7KHQ7.eyd3OXAZgV(sSLSocket, str, list);
    }
}
