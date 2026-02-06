package io.ktor.client.call;

import com.ironsource.qt;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import oOOO0O0O.oO0O0O0.BsUTWEAMAI;
import oOOO0O0O.oO0O0O0.C7711HISPj7KHQ7;
import oOOO0O0O.oO0O0O0.Wja3o2vx62;
import oOOO0O0O.oO0O0O0.eyd3OXAZgV;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0O0o0O.C7724Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.ooOOOoo0.C9970HISPj7KHQ7;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public class HISPj7KHQ7 implements C8365OooOo0 {
    @NotNull
    private static final C7721HISPj7KHQ7 CustomResponse = new C7721HISPj7KHQ7("CustomResponse");
    private static final /* synthetic */ AtomicIntegerFieldUpdater received$FU = AtomicIntegerFieldUpdater.newUpdater(HISPj7KHQ7.class, "received");
    private final boolean allowDoubleReceive;
    @NotNull
    private final io.ktor.client.HISPj7KHQ7 client;
    public C9972eyd3OXAZgV o0000OO;
    public Wja3o2vx62 o0000OO0;
    @NotNull
    private volatile /* synthetic */ int received;

    public HISPj7KHQ7(io.ktor.client.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "client");
        this.client = hISPj7KHQ7;
        this.received = 0;
    }

    public final Wja3o2vx62 BsUTWEAMAI() {
        Wja3o2vx62 wja3o2vx62 = this.o0000OO0;
        if (wja3o2vx62 != null) {
            return wja3o2vx62;
        }
        C8255OooO0o0.Ooooo00("request");
        throw null;
    }

    public final io.ktor.client.HISPj7KHQ7 DxDJysLV5r() {
        return this.client;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00c1 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00d2 A[Catch:{ all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00d3 A[Catch:{ all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00d6 A[Catch:{ all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7 r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.ktor.client.call.HttpClientCall$bodyNullable$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            io.ktor.client.call.HttpClientCall$bodyNullable$1 r0 = (io.ktor.client.call.HttpClientCall$bodyNullable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.client.call.HttpClientCall$bodyNullable$1 r0 = new io.ktor.client.call.HttpClientCall$bodyNullable$1
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            java.lang.String r3 = "type"
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0050
            if (r2 == r5) goto L_0x0040
            if (r2 != r4) goto L_0x0038
            java.lang.Object r8 = r0.L$1
            oOOO0O0O.oOo00OOo.HISPj7KHQ7 r8 = (oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7) r8
            java.lang.Object r0 = r0.L$0
            io.ktor.client.call.HISPj7KHQ7 r0 = (io.ktor.client.call.HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x0035 }
            goto L_0x00c3
        L_0x0035:
            r8 = move-exception
            goto L_0x0106
        L_0x0038:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0040:
            java.lang.Object r8 = r0.L$1
            oOOO0O0O.oOo00OOo.HISPj7KHQ7 r8 = (oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7) r8
            java.lang.Object r2 = r0.L$0
            io.ktor.client.call.HISPj7KHQ7 r2 = (io.ktor.client.call.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x004c }
            goto L_0x00aa
        L_0x004c:
            r8 = move-exception
            r0 = r2
            goto L_0x0106
        L_0x0050:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r9 = r7.R7N8DF4OVS()     // Catch:{ all -> 0x0074 }
            kotlin.reflect.KClass r2 = r8.Wja3o2vx62()     // Catch:{ all -> 0x0074 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)     // Catch:{ all -> 0x0074 }
            java.lang.Class r2 = oOOO0O0O.o00oo000.OooO0O0.OooOO0o(r2)     // Catch:{ all -> 0x0074 }
            boolean r9 = r2.isInstance(r9)     // Catch:{ all -> 0x0074 }
            if (r9 == 0) goto L_0x0078
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r8 = r7.R7N8DF4OVS()     // Catch:{ all -> 0x0074 }
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r9 = r7.R7N8DF4OVS()
            io.ktor.client.statement.HISPj7KHQ7.eyd3OXAZgV(r9)
            return r8
        L_0x0074:
            r8 = move-exception
            r0 = r7
            goto L_0x0106
        L_0x0078:
            boolean r9 = r7.Wja3o2vx62()     // Catch:{ all -> 0x0074 }
            if (r9 != 0) goto L_0x008e
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r9 = received$FU     // Catch:{ all -> 0x0074 }
            r2 = 0
            boolean r9 = r9.compareAndSet(r7, r2, r5)     // Catch:{ all -> 0x0074 }
            if (r9 == 0) goto L_0x0088
            goto L_0x008e
        L_0x0088:
            io.ktor.client.call.DoubleReceiveException r8 = new io.ktor.client.call.DoubleReceiveException     // Catch:{ all -> 0x0074 }
            r8.<init>(r7)     // Catch:{ all -> 0x0074 }
            throw r8     // Catch:{ all -> 0x0074 }
        L_0x008e:
            oOOO0O0O.oO0O0o0O.Wja3o2vx62 r9 = r7.eyd3OXAZgV()     // Catch:{ all -> 0x0074 }
            oOOO0O0O.oO0O0o0O.HISPj7KHQ7 r2 = CustomResponse     // Catch:{ all -> 0x0074 }
            oOOO0O0O.oO0O0o0O.BsUTWEAMAI r9 = (oOOO0O0O.oO0O0o0O.BsUTWEAMAI) r9     // Catch:{ all -> 0x0074 }
            java.lang.Object r9 = r9.DxDJysLV5r(r2)     // Catch:{ all -> 0x0074 }
            if (r9 != 0) goto L_0x00a9
            r0.L$0 = r7     // Catch:{ all -> 0x0074 }
            r0.L$1 = r8     // Catch:{ all -> 0x0074 }
            r0.label = r5     // Catch:{ all -> 0x0074 }
            java.lang.Object r9 = r7.cWbN6pumKk()     // Catch:{ all -> 0x0074 }
            if (r9 != r1) goto L_0x00a9
            return r1
        L_0x00a9:
            r2 = r7
        L_0x00aa:
            oOOO0O0O.ooOOOoo0.DxDJysLV5r r6 = new oOOO0O0O.ooOOOoo0.DxDJysLV5r     // Catch:{ all -> 0x004c }
            r6.<init>(r8, r9)     // Catch:{ all -> 0x004c }
            io.ktor.client.HISPj7KHQ7 r9 = r2.client     // Catch:{ all -> 0x004c }
            oOOO0O0O.ooOOOoo0.BsUTWEAMAI r9 = r9.OooOOoo()     // Catch:{ all -> 0x004c }
            r0.L$0 = r2     // Catch:{ all -> 0x004c }
            r0.L$1 = r8     // Catch:{ all -> 0x004c }
            r0.label = r4     // Catch:{ all -> 0x004c }
            java.lang.Object r9 = r9.HISPj7KHQ7(r2, r6, r0)     // Catch:{ all -> 0x004c }
            if (r9 != r1) goto L_0x00c2
            return r1
        L_0x00c2:
            r0 = r2
        L_0x00c3:
            oOOO0O0O.ooOOOoo0.DxDJysLV5r r9 = (oOOO0O0O.ooOOOoo0.C9969DxDJysLV5r) r9     // Catch:{ all -> 0x0035 }
            java.lang.Object r9 = r9.eyd3OXAZgV()     // Catch:{ all -> 0x0035 }
            oOOO0O0O.oOo0oooO.HISPj7KHQ7 r1 = oOOO0O0O.oOo0oooO.C9931HISPj7KHQ7.HISPj7KHQ7     // Catch:{ all -> 0x0035 }
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r9, r1)     // Catch:{ all -> 0x0035 }
            r1 = r1 ^ r5
            if (r1 == 0) goto L_0x00d3
            goto L_0x00d4
        L_0x00d3:
            r9 = 0
        L_0x00d4:
            if (r9 == 0) goto L_0x00fe
            kotlin.reflect.KClass r1 = r8.Wja3o2vx62()     // Catch:{ all -> 0x0035 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)     // Catch:{ all -> 0x0035 }
            java.lang.Class r1 = oOOO0O0O.o00oo000.OooO0O0.OooOO0o(r1)     // Catch:{ all -> 0x0035 }
            boolean r1 = r1.isInstance(r9)     // Catch:{ all -> 0x0035 }
            if (r1 == 0) goto L_0x00e8
            goto L_0x00fe
        L_0x00e8:
            java.lang.Class r9 = r9.getClass()     // Catch:{ all -> 0x0035 }
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r9 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r9)     // Catch:{ all -> 0x0035 }
            kotlin.reflect.KClass r8 = r8.Wja3o2vx62()     // Catch:{ all -> 0x0035 }
            io.ktor.client.call.NoTransformationFoundException r1 = new io.ktor.client.call.NoTransformationFoundException     // Catch:{ all -> 0x0035 }
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r2 = r0.R7N8DF4OVS()     // Catch:{ all -> 0x0035 }
            r1.<init>(r2, r9, r8)     // Catch:{ all -> 0x0035 }
            throw r1     // Catch:{ all -> 0x0035 }
        L_0x00fe:
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r8 = r0.R7N8DF4OVS()
            io.ktor.client.statement.HISPj7KHQ7.eyd3OXAZgV(r8)
            return r9
        L_0x0106:
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r9 = r0.R7N8DF4OVS()     // Catch:{ all -> 0x0114 }
            java.lang.String r1 = "Receive failed"
            java.util.concurrent.CancellationException r1 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.HISPj7KHQ7(r1, r8)     // Catch:{ all -> 0x0114 }
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0oo(r9, r1)     // Catch:{ all -> 0x0114 }
            throw r8     // Catch:{ all -> 0x0114 }
        L_0x0114:
            r8 = move-exception
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r9 = r0.R7N8DF4OVS()
            io.ktor.client.statement.HISPj7KHQ7.eyd3OXAZgV(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.call.HISPj7KHQ7.HISPj7KHQ7(oOOO0O0O.oOo00OOo.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C9972eyd3OXAZgV R7N8DF4OVS() {
        C9972eyd3OXAZgV eyd3oxazgv = this.o0000OO;
        if (eyd3oxazgv != null) {
            return eyd3oxazgv;
        }
        C8255OooO0o0.Ooooo00(qt.n);
        throw null;
    }

    public boolean Wja3o2vx62() {
        return this.allowDoubleReceive;
    }

    public Object cWbN6pumKk() {
        return R7N8DF4OVS().Wja3o2vx62();
    }

    public final C7724Wja3o2vx62 eyd3OXAZgV() {
        return BsUTWEAMAI().eyd3OXAZgV();
    }

    public final C9869SJowARcXwM getCoroutineContext() {
        return R7N8DF4OVS().getCoroutineContext();
    }

    public final String toString() {
        return "HttpClientCall[" + BsUTWEAMAI().getUrl() + ", " + R7N8DF4OVS().R7N8DF4OVS() + ']';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(io.ktor.client.HISPj7KHQ7 hISPj7KHQ7, eyd3OXAZgV eyd3oxazgv, BsUTWEAMAI bsUTWEAMAI) {
        this(hISPj7KHQ7);
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "client");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "requestData");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "responseData");
        this.o0000OO0 = new C7711HISPj7KHQ7(this, eyd3oxazgv);
        this.o0000OO = new C9970HISPj7KHQ7(this, bsUTWEAMAI);
        if (!(bsUTWEAMAI.HISPj7KHQ7() instanceof R7N8DF4OVS)) {
            ((oOOO0O0O.oO0O0o0O.BsUTWEAMAI) eyd3OXAZgV()).BsUTWEAMAI(CustomResponse, bsUTWEAMAI.HISPj7KHQ7());
        }
    }
}
