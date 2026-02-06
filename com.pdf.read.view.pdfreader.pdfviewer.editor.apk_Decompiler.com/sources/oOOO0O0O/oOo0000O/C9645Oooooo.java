package oOOO0O0O.oOo0000O;

import androidx.core.app.NotificationCompat;
import io.grpc.internal.ClientStreamListener$RpcProgress;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7562OooOO0O;
import oOOO0O0O.oO00ooOo.C7622o0000oO;

/* renamed from: oOOO0O0O.oOo0000O.Oooooo  reason: case insensitive filesystem */
public final class C9645Oooooo extends C9674o000O0oo {
    private final C7622o0000oO error;
    private final ClientStreamListener$RpcProgress rpcProgress;
    private boolean started;
    private final C7562OooOO0O[] tracers;

    public C9645Oooooo(C7622o0000oO o0000oo, ClientStreamListener$RpcProgress clientStreamListener$RpcProgress, C7562OooOO0O[] oooOO0OArr) {
        super(0);
        C5505OooOOO0.Oooo0oO(!o0000oo.OooO00o(), "error must not be OK");
        this.error = o0000oo;
        this.rpcProgress = clientStreamListener$RpcProgress;
        this.tracers = oooOO0OArr;
    }

    public final void OooO00o(o0Oo0oo o0oo0oo) {
        o0oo0oo.Wja3o2vx62("error", this.error);
        o0oo0oo.Wja3o2vx62(NotificationCompat.CATEGORY_PROGRESS, this.rpcProgress);
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    public final void cWbN6pumKk(C9620OooOooo oooOooo) {
        C5505OooOOO0.OoooOoO(!this.started, "already started");
        this.started = true;
        for (C7562OooOO0O OyIbF7L6XB : this.tracers) {
            OyIbF7L6XB.OyIbF7L6XB(this.error);
        }
        oooOooo.OooO0Oo(this.error, this.rpcProgress, new Object());
    }

    public C9645Oooooo(C7622o0000oO o0000oo, C7562OooOO0O[] oooOO0OArr) {
        this(o0000oo, ClientStreamListener$RpcProgress.PROCESSED, oooOO0OArr);
    }
}
