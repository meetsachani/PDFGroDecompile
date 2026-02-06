package io.ktor.client;

import io.ktor.client.plugins.eyd3OXAZgV;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import oOOO0O0O.oO0O00.DxDJysLV5r;
import oOOO0O0O.oO0O00o0.C7679OooO0Oo;
import oOOO0O0O.oO0O00o0.C7688OooOo0;
import oOOO0O0O.oO0O00o0.OooO;
import oOOO0O0O.oO0O00o0.OooO0o;
import oOOO0O0O.oO0O00o0.OooOO0O;
import oOOO0O0O.oO0O0O0.R7N8DF4OVS;
import oOOO0O0O.oO0O0o.C7720Wja3o2vx62;
import oOOO0O0O.oO0O0o0O.BsUTWEAMAI;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0O0o0O.C7724Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9968BsUTWEAMAI;
import oOOO0O0O.ooOOOoo0.C9971Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 implements C8365OooOo0, Closeable {
    private static final /* synthetic */ AtomicIntegerFieldUpdater closed$FU = AtomicIntegerFieldUpdater.newUpdater(HISPj7KHQ7.class, "closed");
    @NotNull
    private final C7724Wja3o2vx62 attributes;
    @NotNull
    private final C8355OooOO0O clientJob;
    @NotNull
    private volatile /* synthetic */ int closed = 0;
    @NotNull
    private final Wja3o2vx62 config;
    @NotNull
    private final C9869SJowARcXwM coroutineContext;
    @NotNull
    private final oOOO0O0O.oO0O00.HISPj7KHQ7 engine;
    @NotNull
    private final DxDJysLV5r engineConfig;
    private boolean manageEngine;
    @NotNull
    private final C7720Wja3o2vx62 monitor;
    @NotNull
    private final C9971Wja3o2vx62 receivePipeline;
    @NotNull
    private final oOOO0O0O.oO0O0O0.DxDJysLV5r requestPipeline;
    @NotNull
    private final C9968BsUTWEAMAI responsePipeline;
    @NotNull
    private final R7N8DF4OVS sendPipeline;
    @NotNull
    private final Wja3o2vx62 userConfig;

    public HISPj7KHQ7(io.ktor.client.engine.android.HISPj7KHQ7 hISPj7KHQ7, Wja3o2vx62 wja3o2vx62) {
        this.engine = hISPj7KHQ7;
        this.userConfig = wja3o2vx62;
        C8397Ooooo00 ooooo00 = new C8397Ooooo00((C8395OoooOoO) hISPj7KHQ7.getCoroutineContext().get(C8362OooOOo0.o0000OO));
        this.clientJob = ooooo00;
        this.coroutineContext = hISPj7KHQ7.getCoroutineContext().plus(ooooo00);
        this.requestPipeline = new oOOO0O0O.oO0O0O0.DxDJysLV5r(wja3o2vx62.Wja3o2vx62());
        C9968BsUTWEAMAI bsUTWEAMAI = new C9968BsUTWEAMAI(wja3o2vx62.Wja3o2vx62());
        this.responsePipeline = bsUTWEAMAI;
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(wja3o2vx62.Wja3o2vx62());
        this.sendPipeline = r7n8df4ovs;
        this.receivePipeline = new C9971Wja3o2vx62(wja3o2vx62.Wja3o2vx62());
        this.attributes = new BsUTWEAMAI();
        this.engineConfig = hISPj7KHQ7.OooOOO();
        this.monitor = new C7720Wja3o2vx62();
        Wja3o2vx62 wja3o2vx622 = new Wja3o2vx62();
        this.config = wja3o2vx622;
        if (this.manageEngine) {
            ooooo00.Oooo000(new HttpClient$1(this));
        }
        hISPj7KHQ7.OyIbF7L6XB(this);
        r7n8df4ovs.SJowARcXwM(R7N8DF4OVS.Receive, new HttpClient$2(this, (C9872eyd3OXAZgV<? super HttpClient$2>) null));
        io.ktor.client.plugins.HISPj7KHQ7 hISPj7KHQ72 = OooOO0O.HISPj7KHQ7;
        HttpClientConfig$install$1 httpClientConfig$install$1 = HttpClientConfig$install$1.INSTANCE;
        wja3o2vx622.OyIbF7L6XB(hISPj7KHQ72, httpClientConfig$install$1);
        wja3o2vx622.OyIbF7L6XB(oOOO0O0O.oO0O00o0.HISPj7KHQ7.HISPj7KHQ7, httpClientConfig$install$1);
        if (wja3o2vx62.R7N8DF4OVS()) {
            wja3o2vx622.SJowARcXwM(HttpClient$3$1.INSTANCE);
        }
        wja3o2vx622.OyIbF7L6XB(C7688OooOo0.HISPj7KHQ7, httpClientConfig$install$1);
        wja3o2vx622.OyIbF7L6XB(io.ktor.client.plugins.BsUTWEAMAI.HISPj7KHQ7, httpClientConfig$install$1);
        if (wja3o2vx62.BsUTWEAMAI()) {
            wja3o2vx622.OyIbF7L6XB(OooO.HISPj7KHQ7, httpClientConfig$install$1);
        }
        wja3o2vx622.OooO0O0(wja3o2vx62);
        if (wja3o2vx62.R7N8DF4OVS()) {
            wja3o2vx622.OyIbF7L6XB(OooO0o.HISPj7KHQ7, httpClientConfig$install$1);
        }
        eyd3OXAZgV.eyd3OXAZgV(wja3o2vx622);
        wja3o2vx622.cWbN6pumKk(this);
        bsUTWEAMAI.SJowARcXwM(C9968BsUTWEAMAI.Receive, new HttpClient$4(this, (C9872eyd3OXAZgV<? super HttpClient$4>) null));
        this.manageEngine = true;
    }

    public final Wja3o2vx62 DxDJysLV5r() {
        return this.config;
    }

    public final C7720Wja3o2vx62 OooO0oo() {
        return this.monitor;
    }

    public final C9971Wja3o2vx62 OooOOO() {
        return this.receivePipeline;
    }

    public final oOOO0O0O.oO0O0O0.DxDJysLV5r OooOOOo() {
        return this.requestPipeline;
    }

    public final C9968BsUTWEAMAI OooOOoo() {
        return this.responsePipeline;
    }

    public final R7N8DF4OVS OooOo0o() {
        return this.sendPipeline;
    }

    public final oOOO0O0O.oO0O00.HISPj7KHQ7 OyIbF7L6XB() {
        return this.engine;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(io.ktor.client.request.Wja3o2vx62 r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.client.HttpClient$execute$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.client.HttpClient$execute$1 r0 = (io.ktor.client.HttpClient$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.client.HttpClient$execute$1 r0 = new io.ktor.client.HttpClient$execute$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x004a
        L_0x0027:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            oOOO0O0O.oO0O0o.Wja3o2vx62 r6 = r4.monitor
            oOOO0O0O.oO0O0o.HISPj7KHQ7 r2 = oOOO0O0O.oO0O0O0o.HISPj7KHQ7.HISPj7KHQ7()
            r6.HISPj7KHQ7(r2)
            oOOO0O0O.oO0O0O0.DxDJysLV5r r6 = r4.requestPipeline
            java.lang.Object r2 = r5.DxDJysLV5r()
            r0.label = r3
            java.lang.Object r6 = r6.HISPj7KHQ7(r5, r2, r0)
            if (r6 != r1) goto L_0x004a
            return r1
        L_0x004a:
            java.lang.String r5 = "null cannot be cast to non-null type io.ktor.client.call.HttpClientCall"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r6, r5)
            io.ktor.client.call.HISPj7KHQ7 r6 = (io.ktor.client.call.HISPj7KHQ7) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.HISPj7KHQ7.Wja3o2vx62(io.ktor.client.request.Wja3o2vx62, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void close() {
        if (closed$FU.compareAndSet(this, 0, 1)) {
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) ((C7724Wja3o2vx62) ((BsUTWEAMAI) this.attributes).Wja3o2vx62(C7679OooO0Oo.HISPj7KHQ7()));
            for (C7721HISPj7KHQ7 hISPj7KHQ7 : OooOO0.o0000oo0(bsUTWEAMAI.eyd3OXAZgV().keySet())) {
                C8255OooO0o0.OooOO0O(hISPj7KHQ7, "null cannot be cast to non-null type io.ktor.util.AttributeKey<kotlin.Any>");
                Object Wja3o2vx62 = bsUTWEAMAI.Wja3o2vx62(hISPj7KHQ7);
                if (Wja3o2vx62 instanceof Closeable) {
                    ((Closeable) Wja3o2vx62).close();
                }
            }
            ((C8397Ooooo00) this.clientJob).Ooooooo();
            if (this.manageEngine) {
                this.engine.close();
            }
        }
    }

    public final C7724Wja3o2vx62 eyd3OXAZgV() {
        return this.attributes;
    }

    public final C9869SJowARcXwM getCoroutineContext() {
        return this.coroutineContext;
    }

    public final String toString() {
        return "HttpClient[" + this.engine + ']';
    }
}
