package oOOO0O0O.oO00ooOo;

import java.security.cert.Certificate;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* renamed from: oOOO0O0O.oO00ooOo.Oooo0o  reason: case insensitive filesystem */
public final class C7588Oooo0o implements C7627o0ooOO0, o0Oo0oo {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7588Oooo0o(int i) {
        this.o0000OO0 = i;
    }

    public String HISPj7KHQ7(Object obj) {
        return (String) obj;
    }

    public Object OooO0o0(byte[] bArr) {
        return C7622o0000oO.Wja3o2vx62(bArr);
    }

    public Object OyIbF7L6XB(String str) {
        return str;
    }

    public int Wja3o2vx62(Object obj) {
        switch (this.o0000OO0) {
            case 2:
                return ((o00O0O) obj).eyd3OXAZgV();
            case 3:
                return ((C7626o00ooo) obj).eyd3OXAZgV();
            default:
                return ((o0000Ooo) obj).DxDJysLV5r();
        }
    }

    public boolean eyd3OXAZgV(Object obj) {
        switch (this.o0000OO0) {
            case 2:
                return ((o00O0O) obj).DxDJysLV5r();
            case 3:
                return ((C7626o00ooo) obj).Wja3o2vx62();
            default:
                return ((o0000Ooo) obj).eyd3OXAZgV();
        }
    }

    public String toString() {
        switch (this.o0000OO0) {
            case 1:
                return "service config is unused";
            default:
                return super.toString();
        }
    }

    public C7588Oooo0o(SSLSession sSLSession) {
        this.o0000OO0 = 0;
        sSLSession.getCipherSuite();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            Certificate certificate = localCertificates[0];
        }
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            if (peerCertificates != null) {
                Certificate certificate2 = peerCertificates[0];
            }
        } catch (SSLPeerUnverifiedException e) {
            Logger HISPj7KHQ7 = C7590Oooo0oO.log;
            Level level = Level.FINE;
            String peerHost = sSLSession.getPeerHost();
            HISPj7KHQ7.log(level, "Peer cert not available for peerHost=" + peerHost, e);
        }
    }

    /* renamed from: HISPj7KHQ7  reason: collision with other method in class */
    public byte[] m4412HISPj7KHQ7(Object obj) {
        return ((C7622o0000oO) obj).SJowARcXwM().valueAscii();
    }
}
