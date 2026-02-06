package oOOO0O0O.oOo0000O;

import io.grpc.internal.ClientStreamListener$RpcProgress;
import oOOO0O0O.oO00ooOo.C7556OooO0Oo;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62;
import oOOO0O0O.oO0OO0Oo.eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOo0000O.OooOoO0  reason: case insensitive filesystem */
public final class C9615OooOoO0 implements C9620OooOooo {
    /* access modifiers changed from: private */
    public C7622o0000oO exceptionStatus;
    public final /* synthetic */ C9617OooOoo o0000OO0;
    /* access modifiers changed from: private */
    public final C7556OooO0Oo observer;

    public C9615OooOoO0(C9617OooOoo oooOoo, C7556OooO0Oo oooO0Oo) {
        this.o0000OO0 = oooOoo;
        this.observer = oooO0Oo;
    }

    public static void BsUTWEAMAI(C9615OooOoO0 oooOoO0, C7622o0000oO o0000oo) {
        oooOoO0.exceptionStatus = o0000oo;
        oooOoO0.o0000OO0.stream.SJowARcXwM(o0000oo);
    }

    public final void HISPj7KHQ7(C9720o00O0Oo0 o00o0oo0) {
        C9617OooOoo oooOoo = this.o0000OO0;
        C7767Wja3o2vx62.SJowARcXwM();
        try {
            eyd3OXAZgV unused = oooOoo.tag;
            C7767Wja3o2vx62.HISPj7KHQ7();
            C7767Wja3o2vx62.R7N8DF4OVS();
            oooOoo.callExecutor.execute(new C9613OooOo0o(this, o00o0oo0));
            C7767Wja3o2vx62.cWbN6pumKk();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void OooO0Oo(C7622o0000oO o0000oo, ClientStreamListener$RpcProgress clientStreamListener$RpcProgress, o0OO00O o0oo00o) {
        C7767Wja3o2vx62.SJowARcXwM();
        try {
            eyd3OXAZgV unused = this.o0000OO0.tag;
            C7767Wja3o2vx62.HISPj7KHQ7();
            R7N8DF4OVS(o0000oo, o0oo00o);
            C7767Wja3o2vx62.cWbN6pumKk();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void OooOOO0() {
        C9617OooOoo oooOoo = this.o0000OO0;
        if (!oooOoo.method.DxDJysLV5r().clientSendsOneMessage()) {
            C7767Wja3o2vx62.SJowARcXwM();
            try {
                eyd3OXAZgV unused = oooOoo.tag;
                C7767Wja3o2vx62.HISPj7KHQ7();
                C7767Wja3o2vx62.R7N8DF4OVS();
                oooOoo.callExecutor.execute(new OooOo(this));
                C7767Wja3o2vx62.cWbN6pumKk();
                return;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        } else {
            return;
        }
        throw th;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: oOOO0O0O.oO00ooOo.o0OO00O} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: oOOO0O0O.oO00ooOo.o0OO00O} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: oOOO0O0O.oO00ooOo.o0OO00O} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: oOOO0O0O.oO00ooOo.o0OO00O} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: oOOO0O0O.oO00ooOo.o0OO00O} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void R7N8DF4OVS(oOOO0O0O.oO00ooOo.C7622o0000oO r5, oOOO0O0O.oO00ooOo.o0OO00O r6) {
        /*
            r4 = this;
            oOOO0O0O.oOo0000O.OooOoo r0 = r4.o0000OO0
            oOOO0O0O.oO00ooOo.OooOo0o r1 = r0.OooO0oO()
            io.grpc.Status$Code r2 = r5.SJowARcXwM()
            io.grpc.Status$Code r3 = io.grpc.Status$Code.CANCELLED
            if (r2 != r3) goto L_0x003b
            if (r1 == 0) goto L_0x003b
            boolean r1 = r1.BsUTWEAMAI()
            if (r1 == 0) goto L_0x003b
            oOOO0O0O.oOo0000O.o0Oo0oo r5 = new oOOO0O0O.oOo0000O.o0Oo0oo
            r5.<init>()
            oOOO0O0O.oOo0000O.OooOooO r6 = r0.stream
            r6.OooO00o(r5)
            oOOO0O0O.oO00ooOo.o0000oO r6 = oOOO0O0O.oO00ooOo.C7622o0000oO.DxDJysLV5r
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ClientCall was cancelled at or after deadline. "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            oOOO0O0O.oO00ooOo.o0000oO r5 = r6.eyd3OXAZgV(r5)
            oOOO0O0O.oO00ooOo.o0OO00O r6 = new oOOO0O0O.oO00ooOo.o0OO00O
            r6.<init>()
        L_0x003b:
            oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62.R7N8DF4OVS()
            java.util.concurrent.Executor r0 = r0.callExecutor
            oOOO0O0O.oOo0000O.OooOo0O r1 = new oOOO0O0O.oOo0000O.OooOo0O
            r1.<init>((oOOO0O0O.oOo0000O.C9615OooOoO0) r4, (oOOO0O0O.oO00ooOo.C7622o0000oO) r5, (oOOO0O0O.oO00ooOo.o0OO00O) r6)
            r0.execute(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9615OooOoO0.R7N8DF4OVS(oOOO0O0O.oO00ooOo.o0000oO, oOOO0O0O.oO00ooOo.o0OO00O):void");
    }

    public final void Wja3o2vx62(o0OO00O o0oo00o) {
        C9617OooOoo oooOoo = this.o0000OO0;
        C7767Wja3o2vx62.SJowARcXwM();
        try {
            eyd3OXAZgV unused = oooOoo.tag;
            C7767Wja3o2vx62.HISPj7KHQ7();
            C7767Wja3o2vx62.R7N8DF4OVS();
            oooOoo.callExecutor.execute(new C9613OooOo0o(this, o0oo00o));
            C7767Wja3o2vx62.cWbN6pumKk();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }
}
