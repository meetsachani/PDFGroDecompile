package com.mbridge.msdk.tracker.network.toolbox;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ImagesContract;
import com.mbridge.msdk.thrid.okhttp.m;
import com.mbridge.msdk.tracker.network.p;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

public class j implements m {

    /* renamed from: b  reason: collision with root package name */
    private final String f6029b;
    private final String c;
    private final p d;

    public j(String str, String str2, p pVar) {
        this.f6029b = str;
        this.c = str2;
        this.d = pVar;
    }

    @NonNull
    public List<InetAddress> a(@NonNull String str) throws UnknownHostException {
        try {
            List<InetAddress> a = m.a.a(str);
            return (!a.isEmpty() || !i.b().c(this.f6029b, this.c, str)) ? a : a(str, new UnknownHostException("DNS result is empty"));
        } catch (UnknownHostException e) {
            if (i.b().c(this.f6029b, this.c, str)) {
                return a(str, new UnknownHostException(e.getMessage()));
            }
            throw e;
        }
    }

    private List<InetAddress> a(String str, UnknownHostException unknownHostException) throws UnknownHostException {
        p pVar = this.d;
        if (pVar != null) {
            pVar.c(ImagesContract.LOCAL);
        }
        return i.b().a(str, unknownHostException);
    }
}
