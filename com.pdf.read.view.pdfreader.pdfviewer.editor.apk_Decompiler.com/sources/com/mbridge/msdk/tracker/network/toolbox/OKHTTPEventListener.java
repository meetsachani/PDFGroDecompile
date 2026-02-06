package com.mbridge.msdk.tracker.network.toolbox;

import com.mbridge.msdk.system.NoProGuard;
import com.mbridge.msdk.thrid.okhttp.d;
import com.mbridge.msdk.thrid.okhttp.g;
import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.o;
import com.mbridge.msdk.thrid.okhttp.u;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.tracker.network.p;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;

public class OKHTTPEventListener extends n implements NoProGuard {
    private static String TAG = "OKHTTPEventListener";
    private final p monitor;

    public OKHTTPEventListener(p pVar) {
        this.monitor = pVar;
    }

    public void callEnd(d dVar) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.a((IOException) null);
        }
    }

    public void callFailed(d dVar, IOException iOException) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.a(iOException);
        }
    }

    public void callStart(d dVar) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.a(dVar);
        }
    }

    public void connectEnd(d dVar, InetSocketAddress inetSocketAddress, Proxy proxy, u uVar) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("connection_end");
            this.monitor.a(uVar, (IOException) null);
        }
    }

    public void connectFailed(d dVar, InetSocketAddress inetSocketAddress, Proxy proxy, u uVar, IOException iOException) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.a(uVar, iOException);
        }
    }

    public void connectStart(d dVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("connection_start");
            this.monitor.a(inetSocketAddress, proxy);
        }
    }

    public void connectionAcquired(d dVar, g gVar) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.a(gVar);
        }
    }

    public void connectionReleased(d dVar, g gVar) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.b(gVar);
        }
    }

    public void dnsEnd(d dVar, String str, List<InetAddress> list) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("dns_end");
            this.monitor.a(list);
        }
    }

    public void dnsStart(d dVar, String str) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("dns_start");
            this.monitor.a();
        }
    }

    public void requestBodyEnd(d dVar, long j) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("request_body_end");
            this.monitor.b(j);
            this.monitor.d("transmission_start");
        }
    }

    public void requestBodyStart(d dVar) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("request_body_start");
            this.monitor.R();
        }
    }

    public void requestHeadersEnd(d dVar, w wVar) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("request_header_end");
            this.monitor.a(wVar);
        }
    }

    public void requestHeadersStart(d dVar) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("request_header_start");
            this.monitor.S();
        }
    }

    public void responseBodyEnd(d dVar, long j) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("response_body_end");
            this.monitor.h(j);
            this.monitor.d(j);
        }
    }

    public void responseBodyStart(d dVar) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("response_body_start");
            this.monitor.U();
        }
    }

    public void responseHeadersEnd(d dVar, y yVar) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("response_header_end");
            this.monitor.a(yVar);
        }
    }

    public void responseHeadersStart(d dVar) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("response_header_start");
            this.monitor.V();
            this.monitor.d("transmission_end");
        }
    }

    public void secureConnectEnd(d dVar, o oVar) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("secure_connect_end");
            this.monitor.a(oVar);
        }
    }

    public void secureConnectStart(d dVar) {
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("secure_connect_start");
            this.monitor.W();
        }
    }
}
