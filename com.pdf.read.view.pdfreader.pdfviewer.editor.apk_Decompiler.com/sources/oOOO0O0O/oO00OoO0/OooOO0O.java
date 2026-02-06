package oOOO0O0O.oO00ooo0;

import com.ironsource.d9;
import io.grpc.okhttp.internal.Protocol;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooo.C7630BsUTWEAMAI;
import oOOO0O0O.oO00ooo.C7632HISPj7KHQ7;

public abstract class OooOO0O {
    public static final List HISPj7KHQ7 = Collections.unmodifiableList(Arrays.asList(new Protocol[]{Protocol.HTTP_2}));

    public static SSLSocket HISPj7KHQ7(SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, Socket socket, String str, int i, C7632HISPj7KHQ7 hISPj7KHQ7) {
        C5505OooOOO0.OoooO0O(sSLSocketFactory, "sslSocketFactory");
        C5505OooOOO0.OoooO0O(socket, "socket");
        C5505OooOOO0.OoooO0O(hISPj7KHQ7, "spec");
        SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, str, i, true);
        hISPj7KHQ7.eyd3OXAZgV(sSLSocket);
        C7650OooO0oo eyd3OXAZgV = C7650OooO0oo.eyd3OXAZgV();
        boolean z = hISPj7KHQ7.Wja3o2vx62;
        List list = HISPj7KHQ7;
        String R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(sSLSocket, str, z ? list : null);
        boolean contains = list.contains(Protocol.get(R7N8DF4OVS));
        C5505OooOOO0.OoooOOo(R7N8DF4OVS, "Only " + list + " are supported, but negotiated protocol is %s", contains);
        if (hostnameVerifier == null) {
            hostnameVerifier = C7630BsUTWEAMAI.o0000OO0;
        }
        if (hostnameVerifier.verify((!str.startsWith(d9.i.d) || !str.endsWith(d9.i.e)) ? str : C0810OooO0o.SJowARcXwM(1, 1, str), sSLSocket.getSession())) {
            return sSLSocket;
        }
        throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(str));
    }
}
