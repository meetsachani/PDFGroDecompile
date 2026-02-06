package io.ktor.websocket;

import com.ironsource.d9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OO0O.C7761OooO0Oo;
import oOOO0O0O.oO0OO0O.C7763OooO0oO;
import oOOO0O0O.oO0OO0O.C7765OooOO0o;
import oOOO0O0O.oO0OO0O.DxDJysLV5r;
import oOOO0O0O.oO0OO0O.OooO0O0;
import oOOO0O0O.oO0OO0O.OyIbF7L6XB;
import oOOO0O0O.oO0OO0O.R7N8DF4OVS;
import oOOO0O0O.oO0OO0O.eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8345OooO;
import oOOO0O0O.oO0oOoO0.C8354OooOO0;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8366OooOo00;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oOoO0.C8370OooOoO0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oO0oOooo.C8526OooO0oo;
import oOOO0O0O.oO0oOooo.C8530SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 implements eyd3OXAZgV, C7765OooOO0o {
    @NotNull
    private static final OyIbF7L6XB EmptyPong = new OyIbF7L6XB(new byte[0], C7761OooO0Oo.o0000OO0);
    private static final /* synthetic */ AtomicIntegerFieldUpdater closed$FU;
    public static final /* synthetic */ AtomicReferenceFieldUpdater o0000OO0;
    private static final /* synthetic */ AtomicIntegerFieldUpdater started$FU;
    @NotNull
    private final List<C7763OooO0oO> _extensions;
    @NotNull
    private final C8370OooOoO0 closeReason;
    @NotNull
    private final C8345OooO closeReasonRef;
    @NotNull
    private volatile /* synthetic */ int closed;
    @NotNull
    private final C8355OooOO0O context;
    @NotNull
    private final C9869SJowARcXwM coroutineContext;
    /* access modifiers changed from: private */
    @NotNull
    public final C8515BsUTWEAMAI filtered;
    /* access modifiers changed from: private */
    @NotNull
    public final C8515BsUTWEAMAI outgoingToBeProcessed;
    private long pingIntervalMillis;
    @NotNull
    volatile /* synthetic */ Object pinger = null;
    /* access modifiers changed from: private */
    @NotNull
    public final C7765OooOO0o raw;
    @NotNull
    private volatile /* synthetic */ int started;
    private long timeoutMillis;

    static {
        Class<HISPj7KHQ7> cls = HISPj7KHQ7.class;
        o0000OO0 = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "pinger");
        closed$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "closed");
        started$FU = AtomicIntegerFieldUpdater.newUpdater(cls, d9.h.d0);
    }

    public HISPj7KHQ7(C7765OooOO0o oooOO0o, long j, long j2) {
        C8255OooO0o0.OooOOO0(oooOO0o, "raw");
        this.raw = oooOO0o;
        C8354OooOO0 OyIbF7L6XB = C8368OooOo0o.OyIbF7L6XB();
        this.closeReasonRef = OyIbF7L6XB;
        int i = 8;
        this.filtered = C4651Wja3o2vx62.HISPj7KHQ7(8, 6, (BufferOverflow) null);
        String property = System.getProperty("io.ktor.websocket.outgoingChannelCapacity");
        this.outgoingToBeProcessed = C4651Wja3o2vx62.HISPj7KHQ7(property != null ? Integer.parseInt(property) : i, 6, (BufferOverflow) null);
        this.closed = 0;
        C8397Ooooo00 ooooo00 = new C8397Ooooo00((C8395OoooOoO) oooOO0o.getCoroutineContext().get(C8362OooOOo0.o0000OO));
        this.context = ooooo00;
        this._extensions = new ArrayList();
        this.started = 0;
        this.coroutineContext = oooOO0o.getCoroutineContext().plus(ooooo00).plus(new C8366OooOo00("ws-default"));
        this.pingIntervalMillis = j;
        this.timeoutMillis = j2;
        this.closeReason = OyIbF7L6XB;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(io.ktor.websocket.HISPj7KHQ7 r8, oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r r9, oOOO0O0O.oO0OO0O.OooO0O0 r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r8.getClass()
            boolean r0 = r11 instanceof io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1
            if (r0 == 0) goto L_0x0016
            r0 = r11
            io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1 r0 = (io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1 r0 = new io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1
            r0.<init>(r8, r11)
        L_0x001b:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 == r3) goto L_0x002e
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x002e:
            int r8 = r0.I$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x007d
        L_0x0034:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            byte[] r10 = r10.HISPj7KHQ7()
            int r10 = r10.length
            if (r9 == 0) goto L_0x0043
            int r11 = r9.OooOoOO()
            goto L_0x0044
        L_0x0043:
            r11 = 0
        L_0x0044:
            int r10 = r10 + r11
            long r4 = (long) r10
            oOOO0O0O.oO0OO0O.OooOO0o r11 = r8.raw
            long r6 = r11.o000oOoO()
            int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r11 <= 0) goto L_0x0084
            if (r9 == 0) goto L_0x0055
            r9.close()
        L_0x0055:
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r9 = new oOOO0O0O.oO0OO0O.Wja3o2vx62
            io.ktor.websocket.CloseReason$Codes r11 = io.ktor.websocket.CloseReason$Codes.TOO_BIG
            java.lang.String r2 = "Frame is too big: "
            java.lang.String r4 = ". Max size is "
            java.lang.StringBuilder r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0(r10, r2, r4)
            oOOO0O0O.oO0OO0O.OooOO0o r4 = r8.raw
            long r4 = r4.o000oOoO()
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r9.<init>((io.ktor.websocket.CloseReason$Codes) r11, (java.lang.String) r2)
            r0.I$0 = r10
            r0.label = r3
            java.lang.Object r8 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r8, r9, r0)
            if (r8 != r1) goto L_0x007c
            goto L_0x0086
        L_0x007c:
            r8 = r10
        L_0x007d:
            io.ktor.websocket.FrameTooBigException r9 = new io.ktor.websocket.FrameTooBigException
            long r10 = (long) r8
            r9.<init>(r10)
            throw r9
        L_0x0084:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0086:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.HISPj7KHQ7.HISPj7KHQ7(io.ktor.websocket.HISPj7KHQ7, oOOO0O0O.oO0O0ooO.DxDJysLV5r, oOOO0O0O.oO0OO0O.OooO0O0, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object R7N8DF4OVS(io.ktor.websocket.HISPj7KHQ7 r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r10.getClass()
            boolean r0 = r11 instanceof io.ktor.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1
            if (r0 == 0) goto L_0x0016
            r0 = r11
            io.ktor.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1 r0 = (io.ktor.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            io.ktor.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1 r0 = new io.ktor.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1
            r0.<init>(r10, r11)
        L_0x001b:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0053
            if (r2 == r5) goto L_0x0047
            if (r2 == r4) goto L_0x0042
            if (r2 != r3) goto L_0x003a
            java.lang.Object r10 = r0.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r10 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r10
            java.lang.Object r2 = r0.L$0
            io.ktor.websocket.HISPj7KHQ7 r2 = (io.ktor.websocket.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
        L_0x0037:
            r11 = r10
            r10 = r2
            goto L_0x005c
        L_0x003a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x00e5
        L_0x0047:
            java.lang.Object r10 = r0.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r10 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r10
            java.lang.Object r2 = r0.L$0
            io.ktor.websocket.HISPj7KHQ7 r2 = (io.ktor.websocket.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x006e
        L_0x0053:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r11 = r10.outgoingToBeProcessed
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r11 = r11.iterator()
        L_0x005c:
            r0.L$0 = r10
            r0.L$1 = r11
            r0.label = r5
            java.lang.Object r2 = r11.Wja3o2vx62(r0)
            if (r2 != r1) goto L_0x006a
            goto L_0x00e7
        L_0x006a:
            r9 = r2
            r2 = r10
            r10 = r11
            r11 = r9
        L_0x006e:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x00e5
            java.lang.Object r11 = r10.eyd3OXAZgV()
            oOOO0O0O.oO0OO0O.OooO0O0 r11 = (oOOO0O0O.oO0OO0O.OooO0O0) r11
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r6 = oOOO0O0O.oO0OO0O.DxDJysLV5r.DxDJysLV5r()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Sending "
            r7.<init>(r8)
            r7.append(r11)
            java.lang.String r8 = " from session "
            r7.append(r8)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            r6.trace(r7)
            boolean r6 = r11 instanceof oOOO0O0O.oO0OO0O.R7N8DF4OVS
            r7 = 0
            if (r6 == 0) goto L_0x00b1
            oOOO0O0O.oO0OO0O.R7N8DF4OVS r11 = (oOOO0O0O.oO0OO0O.R7N8DF4OVS) r11
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r10 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooO(r11)
            r0.L$0 = r7
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r10 = r2.OyIbF7L6XB(r10, r7, r0)
            if (r10 != r1) goto L_0x00e5
            goto L_0x00e7
        L_0x00b1:
            boolean r6 = r11 instanceof oOOO0O0O.oO0OO0O.OooO00o
            if (r6 == 0) goto L_0x00b7
            r6 = r5
            goto L_0x00b9
        L_0x00b7:
            boolean r6 = r11 instanceof oOOO0O0O.oO0OO0O.BsUTWEAMAI
        L_0x00b9:
            if (r6 == 0) goto L_0x00d2
            java.util.List<oOOO0O0O.oO0OO0O.OooO0oO> r6 = r2._extensions
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            boolean r8 = r6.hasNext()
            if (r8 != 0) goto L_0x00ca
            goto L_0x00d2
        L_0x00ca:
            java.lang.Object r10 = r6.next()
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r10)
            throw r7
        L_0x00d2:
            oOOO0O0O.oO0OO0O.OooOO0o r6 = r2.raw
            oOOO0O0O.oO0oOooo.OooO0oo r6 = r6.OooOoOO()
            r0.L$0 = r2
            r0.L$1 = r10
            r0.label = r3
            java.lang.Object r11 = r6.OooO0Oo(r11, r0)
            if (r11 != r1) goto L_0x0037
            goto L_0x00e7
        L_0x00e5:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x00e7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.HISPj7KHQ7.R7N8DF4OVS(io.ktor.websocket.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final void cWbN6pumKk(HISPj7KHQ7 hISPj7KHQ7, OooO0O0 oooO0O0) {
        Iterator it2 = hISPj7KHQ7._extensions.iterator();
        if (it2.hasNext()) {
            C2371HISPj7KHQ7.OooOo00(it2.next());
            throw null;
        }
    }

    public final C8525OooO0oO OooO0O0() {
        return this.filtered;
    }

    public final C8526OooO0oo OooOoOO() {
        return this.outgoingToBeProcessed;
    }

    public final Object Oooo0o(R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooO0Oo = this.outgoingToBeProcessed.OooO0Oo(r7n8df4ovs, eyd3oxazgv);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (OooO0Oo != coroutineSingletons) {
            OooO0Oo = Unit.INSTANCE;
        }
        return OooO0Oo == coroutineSingletons ? OooO0Oo : Unit.INSTANCE;
    }

    public final void OoooO00(long j) {
        this.raw.OoooO00(j);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OyIbF7L6XB(oOOO0O0O.oO0OO0O.Wja3o2vx62 r6, java.lang.Throwable r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.ktor.websocket.DefaultWebSocketSessionImpl$sendCloseSequence$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.websocket.DefaultWebSocketSessionImpl$sendCloseSequence$1 r0 = (io.ktor.websocket.DefaultWebSocketSessionImpl$sendCloseSequence$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.websocket.DefaultWebSocketSessionImpl$sendCloseSequence$1 r0 = new io.ktor.websocket.DefaultWebSocketSessionImpl$sendCloseSequence$1
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r6 = r0.L$2
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r6 = (oOOO0O0O.oO0OO0O.Wja3o2vx62) r6
            java.lang.Object r7 = r0.L$1
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.Object r0 = r0.L$0
            io.ktor.websocket.HISPj7KHQ7 r0 = (io.ktor.websocket.HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ all -> 0x0034 }
            goto L_0x00b2
        L_0x0034:
            r8 = move-exception
            goto L_0x00c8
        L_0x0037:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r8 = closed$FU
            r2 = 0
            boolean r8 = r8.compareAndSet(r5, r2, r3)
            if (r8 != 0) goto L_0x004e
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x004e:
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r8 = oOOO0O0O.oO0OO0O.DxDJysLV5r.DxDJysLV5r()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Sending Close Sequence for session "
            r2.<init>(r4)
            r2.append(r5)
            java.lang.String r4 = " with reason "
            r2.append(r4)
            r2.append(r6)
            java.lang.String r4 = " and exception "
            r2.append(r4)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            r8.trace(r2)
            oOOO0O0O.oO0oOoO0.OooOO0O r8 = r5.context
            oOOO0O0O.oO0oOoO0.Ooooo00 r8 = (oOOO0O0O.oO0oOoO0.C8397Ooooo00) r8
            r8.Ooooooo()
            if (r6 != 0) goto L_0x0085
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r6 = new oOOO0O0O.oO0OO0O.Wja3o2vx62
            io.ktor.websocket.CloseReason$Codes r8 = io.ktor.websocket.CloseReason$Codes.NORMAL
            java.lang.String r2 = ""
            r6.<init>((io.ktor.websocket.CloseReason$Codes) r8, (java.lang.String) r2)
        L_0x0085:
            r5.SJowARcXwM()     // Catch:{ all -> 0x00ae }
            short r8 = r6.HISPj7KHQ7()     // Catch:{ all -> 0x00ae }
            io.ktor.websocket.CloseReason$Codes r2 = io.ktor.websocket.CloseReason$Codes.CLOSED_ABNORMALLY     // Catch:{ all -> 0x00ae }
            short r2 = r2.getCode()     // Catch:{ all -> 0x00ae }
            if (r8 == r2) goto L_0x00b1
            oOOO0O0O.oO0OO0O.OooOO0o r8 = r5.raw     // Catch:{ all -> 0x00ae }
            oOOO0O0O.oO0oOooo.OooO0oo r8 = r8.OooOoOO()     // Catch:{ all -> 0x00ae }
            oOOO0O0O.oO0OO0O.R7N8DF4OVS r2 = new oOOO0O0O.oO0OO0O.R7N8DF4OVS     // Catch:{ all -> 0x00ae }
            r2.<init>((oOOO0O0O.oO0OO0O.Wja3o2vx62) r6)     // Catch:{ all -> 0x00ae }
            r0.L$0 = r5     // Catch:{ all -> 0x00ae }
            r0.L$1 = r7     // Catch:{ all -> 0x00ae }
            r0.L$2 = r6     // Catch:{ all -> 0x00ae }
            r0.label = r3     // Catch:{ all -> 0x00ae }
            java.lang.Object r8 = r8.OooO0Oo(r2, r0)     // Catch:{ all -> 0x00ae }
            if (r8 != r1) goto L_0x00b1
            return r1
        L_0x00ae:
            r8 = move-exception
            r0 = r5
            goto L_0x00c8
        L_0x00b1:
            r0 = r5
        L_0x00b2:
            oOOO0O0O.oO0oOoO0.OooO r8 = r0.closeReasonRef
            oOOO0O0O.oO0oOoO0.OooOO0 r8 = (oOOO0O0O.oO0oOoO0.C8354OooOO0) r8
            r8.OoooOOO(r6)
            if (r7 == 0) goto L_0x00c5
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r6 = r0.outgoingToBeProcessed
            r6.BsUTWEAMAI(r7)
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r6 = r0.filtered
            r6.BsUTWEAMAI(r7)
        L_0x00c5:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x00c8:
            oOOO0O0O.oO0oOoO0.OooO r1 = r0.closeReasonRef
            oOOO0O0O.oO0oOoO0.OooOO0 r1 = (oOOO0O0O.oO0oOoO0.C8354OooOO0) r1
            r1.OoooOOO(r6)
            if (r7 == 0) goto L_0x00db
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r6 = r0.outgoingToBeProcessed
            r6.BsUTWEAMAI(r7)
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r6 = r0.filtered
            r6.BsUTWEAMAI(r7)
        L_0x00db:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.HISPj7KHQ7.OyIbF7L6XB(oOOO0O0O.oO0OO0O.Wja3o2vx62, java.lang.Throwable, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void SJowARcXwM() {
        kotlinx.coroutines.channels.HISPj7KHQ7 hISPj7KHQ7;
        long j = this.pingIntervalMillis;
        if (this.closed == 0 && j > 0) {
            hISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7(this, this.raw.OooOoOO(), j, this.timeoutMillis, new DefaultWebSocketSessionImpl$runOrCancelPinger$newPinger$1(this, (C9872eyd3OXAZgV<? super DefaultWebSocketSessionImpl$runOrCancelPinger$newPinger$1>) null));
        } else {
            hISPj7KHQ7 = null;
        }
        C8526OooO0oo oooO0oo = (C8526OooO0oo) o0000OO0.getAndSet(this, hISPj7KHQ7);
        if (oooO0oo != null) {
            oooO0oo.BsUTWEAMAI((Throwable) null);
        }
        if (hISPj7KHQ7 != null) {
            boolean z = hISPj7KHQ7.SJowARcXwM(EmptyPong) instanceof C8530SJowARcXwM;
        }
        if (this.closed != 0 && hISPj7KHQ7 != null) {
            SJowARcXwM();
        }
    }

    public final C9869SJowARcXwM getCoroutineContext() {
        return this.coroutineContext;
    }

    public final Object o000000(C9872eyd3OXAZgV eyd3oxazgv) {
        Object o000000 = this.raw.o000000(eyd3oxazgv);
        return o000000 == CoroutineSingletons.COROUTINE_SUSPENDED ? o000000 : Unit.INSTANCE;
    }

    public final long o000oOoO() {
        return this.raw.o000oOoO();
    }

    public final void o0O0O00(List list) {
        C8255OooO0o0.OooOOO0(list, "negotiatedExtensions");
        if (started$FU.compareAndSet(this, 0, 1)) {
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 DxDJysLV5r = DxDJysLV5r.DxDJysLV5r();
            DxDJysLV5r.trace("Starting default WebSocketSession(" + this + ") with negotiated extensions: " + OooOO0.o0000O0O(list, (CharSequence) null, (String) null, (String) null, (Function1) null, 63));
            this._extensions.addAll(list);
            SJowARcXwM();
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this, DxDJysLV5r.IncomingProcessorCoroutineName.plus(C8374OooOooO.eyd3OXAZgV()), (CoroutineStart) null, new DefaultWebSocketSessionImpl$runIncomingProcessor$1(this, Wja3o2vx62.Wja3o2vx62(this, this.outgoingToBeProcessed), (C9872eyd3OXAZgV<? super DefaultWebSocketSessionImpl$runIncomingProcessor$1>) null), 2);
            kotlinx.coroutines.HISPj7KHQ7.cWbN6pumKk(this, DxDJysLV5r.OutgoingProcessorCoroutineName.plus(C8374OooOooO.eyd3OXAZgV()), CoroutineStart.UNDISPATCHED, new DefaultWebSocketSessionImpl$runOutgoingProcessor$1(this, (C9872eyd3OXAZgV<? super DefaultWebSocketSessionImpl$runOutgoingProcessor$1>) null));
            return;
        }
        throw new IllegalStateException(("WebSocket session " + this + " is already started.").toString());
    }
}
