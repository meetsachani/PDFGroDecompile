package oOOO0O0O.oOo0000O;

import io.grpc.internal.ClientStreamListener$RpcProgress;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7562OooOO0O;
import oOOO0O0O.oO00ooOo.C7595OoooO0O;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o000OOo;
import oOOO0O0O.oO00ooOo.o0OO00O;

/* renamed from: oOOO0O0O.oOo0000O.OoooooO  reason: case insensitive filesystem */
public final class C9647OoooooO implements Oooo000 {
    public final C7622o0000oO HISPj7KHQ7;
    private final ClientStreamListener$RpcProgress rpcProgress;

    public C9647OoooooO(C7622o0000oO o0000oo, ClientStreamListener$RpcProgress clientStreamListener$RpcProgress) {
        C5505OooOOO0.Oooo0oO(!o0000oo.OooO00o(), "error must not be OK");
        this.HISPj7KHQ7 = o0000oo;
        this.rpcProgress = clientStreamListener$RpcProgress;
    }

    public final C9619OooOooO R7N8DF4OVS(o000OOo o000ooo, o0OO00O o0oo00o, C7611OyIbF7L6XB oyIbF7L6XB, C7562OooOO0O[] oooOO0OArr) {
        return new C9645Oooooo(this.HISPj7KHQ7, this.rpcProgress, oooOO0OArr);
    }

    public final C7595OoooO0O Wja3o2vx62() {
        throw new UnsupportedOperationException("Not a real transport");
    }
}
