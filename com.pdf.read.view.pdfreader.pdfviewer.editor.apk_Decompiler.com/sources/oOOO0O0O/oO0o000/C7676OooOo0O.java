package oOOO0O0O.oO0O000;

import io.grpc.ConnectivityState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;

/* renamed from: oOOO0O0O.oO0O000.OooOo0O  reason: case insensitive filesystem */
public final class C7676OooOo0O extends OooO0OO {
    public C7610Ooooooo SJowARcXwM = new Object();
    private final AtomicInteger sequence = new AtomicInteger(new Random().nextInt());

    /* JADX WARNING: type inference failed for: r2v2, types: [java.lang.Object, oOOO0O0O.oO00ooOo.Ooooooo] */
    public C7676OooOo0O(C7604OooooO0 oooooO0) {
        super(oooooO0);
    }

    public final C7675OooOo0 OooO0o(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(((OooO00o) it2.next()).SJowARcXwM());
        }
        return new C7675OooOo0(arrayList, this.sequence);
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, oOOO0O0O.oO00ooOo.Ooooooo] */
    /* JADX WARNING: Removed duplicated region for block: B:5:0x0018  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0o0() {
        /*
            r4 = this;
            java.util.ArrayList r0 = r4.OooO0Oo()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0041
            java.util.Collection r0 = r4.OooO0O0()
            java.util.Iterator r0 = r0.iterator()
        L_0x0012:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0033
            java.lang.Object r1 = r0.next()
            oOOO0O0O.oO0O000.OooO00o r1 = (oOOO0O0O.oO0O000.OooO00o) r1
            io.grpc.ConnectivityState r1 = r1.OyIbF7L6XB()
            io.grpc.ConnectivityState r2 = io.grpc.ConnectivityState.CONNECTING
            if (r1 == r2) goto L_0x002a
            io.grpc.ConnectivityState r3 = io.grpc.ConnectivityState.IDLE
            if (r1 != r3) goto L_0x0012
        L_0x002a:
            oOOO0O0O.oO0O000.OooOo00 r0 = new oOOO0O0O.oO0O000.OooOo00
            r0.<init>()
            r4.OooO0oO(r2, r0)
            goto L_0x004a
        L_0x0033:
            io.grpc.ConnectivityState r0 = io.grpc.ConnectivityState.TRANSIENT_FAILURE
            java.util.Collection r1 = r4.OooO0O0()
            oOOO0O0O.oO0O000.OooOo0 r1 = r4.OooO0o(r1)
            r4.OooO0oO(r0, r1)
            goto L_0x004a
        L_0x0041:
            io.grpc.ConnectivityState r1 = io.grpc.ConnectivityState.READY
            oOOO0O0O.oO0O000.OooOo0 r0 = r4.OooO0o(r0)
            r4.OooO0oO(r1, r0)
        L_0x004a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0O000.C7676OooOo0O.OooO0o0():void");
    }

    public final void OooO0oO(ConnectivityState connectivityState, C7610Ooooooo ooooooo) {
        if (connectivityState != this.cWbN6pumKk || !ooooooo.equals(this.SJowARcXwM)) {
            OooO0OO().R7N8DF4OVS(connectivityState, ooooooo);
            this.cWbN6pumKk = connectivityState;
            this.SJowARcXwM = ooooooo;
        }
    }
}
