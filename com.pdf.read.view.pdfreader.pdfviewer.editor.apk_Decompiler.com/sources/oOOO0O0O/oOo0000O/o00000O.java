package oOOO0O0O.oOo0000O;

import com.ironsource.d9;
import io.grpc.ChannelLogger$ChannelLogLevel;
import io.grpc.ConnectivityState;
import io.grpc.HttpConnectProxiedSocketAddress;
import io.grpc.internal.eyd3OXAZgV;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.o0Ooo0oO.C5386OooOo0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7555OooO0OO;
import oOOO0O0O.oO00ooOo.C7569OooOOo0;
import oOOO0O0O.oO00ooOo.C7578OooOoOO;
import oOOO0O0O.oO00ooOo.C7590Oooo0oO;
import oOOO0O0O.oO00ooOo.C7593OoooO0;
import oOOO0O0O.oO00ooOo.C7595OoooO0O;
import oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0000O;
import oOOO0O0O.oO00ooOo.o0000OO0;
import oOOO0O0O.oO00ooOo.o0OoOo0;
import oOOO0O0O.oO00ooo0.C7647OooO0Oo;

public final class o00000O implements C7593OoooO0 {
    /* access modifiers changed from: private */
    public volatile o000O0O activeTransport;
    /* access modifiers changed from: private */
    public volatile List<C7578OooOoOO> addressGroups;
    /* access modifiers changed from: private */
    public final C9650o000000o addressIndex;
    private final String authority;
    private final OooOO0O backoffPolicyProvider;
    /* access modifiers changed from: private */
    public final o000000O callback;
    private final C9608OooOOo callsTracer;
    /* access modifiers changed from: private */
    public final C7555OooO0OO channelLogger;
    private final eyd3OXAZgV channelTracer;
    /* access modifiers changed from: private */
    public final C7590Oooo0oO channelz;
    private final C5386OooOo0o connectingTimer;
    /* access modifiers changed from: private */
    public final o0OOO0o inUseStateAggregator = new C7647OooO0Oo(this, 1);
    private final C7595OoooO0O logId;
    /* access modifiers changed from: private */
    public C9627Oooo0o0 pendingTransport;
    /* access modifiers changed from: private */
    public C9606OooOO0o reconnectPolicy;
    /* access modifiers changed from: private */
    public o0000O reconnectTask;
    /* access modifiers changed from: private */
    public final ScheduledExecutorService scheduledExecutor;
    /* access modifiers changed from: private */
    public o0000O shutdownDueToUpdateTask;
    /* access modifiers changed from: private */
    public o000O0O shutdownDueToUpdateTransport;
    /* access modifiers changed from: private */
    public C7622o0000oO shutdownReason;
    /* access modifiers changed from: private */
    public volatile C7569OooOOo0 state = C7569OooOOo0.HISPj7KHQ7(ConnectivityState.IDLE);
    /* access modifiers changed from: private */
    public final o0000OO0 syncContext;
    private final C9623Oooo00o transportFactory;
    /* access modifiers changed from: private */
    public final List<Object> transportFilters;
    /* access modifiers changed from: private */
    public final Collection<C9627Oooo0o0> transports = new ArrayList();
    private final String userAgent;

    public o00000O(List list, String str, String str2, OooOO0O oooOO0O, C9623Oooo00o oooo00o, ScheduledExecutorService scheduledExecutorService, C5382OooOo oooOo, o0000OO0 o0000oo0, C9663o0000o0o o0000o0o, C7590Oooo0oO oooo0oO, C9608OooOOo oooOOo, eyd3OXAZgV eyd3oxazgv, C7595OoooO0O ooooO0O, C7555OooO0OO oooO0OO, List list2) {
        List list3 = list;
        eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
        C7595OoooO0O ooooO0O2 = ooooO0O;
        C7555OooO0OO oooO0OO2 = oooO0OO;
        C5505OooOOO0.OoooO0O(list, "addressGroups");
        C5505OooOOO0.Oooo0oO(!list.isEmpty(), "addressGroups is empty");
        for (Object OoooO0O : list) {
            C5505OooOOO0.OoooO0O(OoooO0O, "addressGroups contains null entry");
        }
        List<C7578OooOoOO> unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.addressGroups = unmodifiableList;
        this.addressIndex = new C9650o000000o(unmodifiableList);
        this.authority = str;
        this.userAgent = str2;
        this.backoffPolicyProvider = oooOO0O;
        this.transportFactory = oooo00o;
        this.scheduledExecutor = scheduledExecutorService;
        this.connectingTimer = (C5386OooOo0o) oooOo.get();
        this.syncContext = o0000oo0;
        this.callback = o0000o0o;
        this.channelz = oooo0oO;
        this.callsTracer = oooOOo;
        C5505OooOOO0.OoooO0O(eyd3oxazgv2, "channelTracer");
        this.channelTracer = eyd3oxazgv2;
        C5505OooOOO0.OoooO0O(ooooO0O2, "logId");
        this.logId = ooooO0O2;
        C5505OooOOO0.OoooO0O(oooO0OO2, "channelLogger");
        this.channelLogger = oooO0OO2;
        this.transportFilters = list2;
    }

    public static void OooOOO(o00000O o00000o) {
        o00000o.syncContext.execute(new o0OO00O(o00000o, 2));
    }

    public static void OooOOoo(o00000O o00000o, o000000 o000000, boolean z) {
        o00000o.syncContext.execute(new C9676o000OOo(o00000o, o000000, z));
    }

    public static void OooOo00(o00000O o00000o, C7622o0000oO o0000oo) {
        o00000o.syncContext.DxDJysLV5r();
        boolean z = true;
        C5505OooOOO0.Oooo0oO(!o0000oo.OooO00o(), "The error status must not be OK");
        o00000o.OooOoo0(new C7569OooOOo0(ConnectivityState.TRANSIENT_FAILURE, o0000oo));
        if (o00000o.reconnectPolicy == null) {
            ((C9674o000O0oo) o00000o.backoffPolicyProvider).getClass();
            o00000o.reconnectPolicy = new C9646Oooooo0();
        }
        long HISPj7KHQ7 = ((C9646Oooooo0) o00000o.reconnectPolicy).HISPj7KHQ7();
        C5386OooOo0o oooOo0o = o00000o.connectingTimer;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long HISPj7KHQ72 = HISPj7KHQ7 - oooOo0o.HISPj7KHQ7(timeUnit);
        o00000o.channelLogger.Wja3o2vx62(ChannelLogger$ChannelLogLevel.INFO, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", OooOooO(o0000oo), Long.valueOf(HISPj7KHQ72));
        if (o00000o.reconnectTask != null) {
            z = false;
        }
        C5505OooOOO0.OoooOoO(z, "previous reconnectTask is not done");
        o00000o.reconnectTask = o00000o.syncContext.eyd3OXAZgV(new o0OO00O(o00000o, 0), HISPj7KHQ72, timeUnit, o00000o.scheduledExecutor);
    }

    public static void OooOo0O(o00000O o00000o, ConnectivityState connectivityState) {
        o00000o.syncContext.DxDJysLV5r();
        o00000o.OooOoo0(C7569OooOOo0.HISPj7KHQ7(connectivityState));
    }

    /* JADX WARNING: type inference failed for: r0v8, types: [oOOO0O0O.oOo0000O.o00000O0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v7, types: [java.lang.Object, oOOO0O0O.o0OOOOOo.Wja3o2vx62, oOOO0O0O.oOo0000O.o000Ooo] */
    public static void OooOo0o(o00000O o00000o) {
        SocketAddress socketAddress;
        HttpConnectProxiedSocketAddress httpConnectProxiedSocketAddress;
        o00000o.syncContext.DxDJysLV5r();
        C5505OooOOO0.OoooOoO(o00000o.reconnectTask == null, "Should have no reconnectTask scheduled");
        if (o00000o.addressIndex.DxDJysLV5r()) {
            C5386OooOo0o oooOo0o = o00000o.connectingTimer;
            oooOo0o.Wja3o2vx62();
            oooOo0o.eyd3OXAZgV();
        }
        SocketAddress HISPj7KHQ7 = o00000o.addressIndex.HISPj7KHQ7();
        if (HISPj7KHQ7 instanceof HttpConnectProxiedSocketAddress) {
            httpConnectProxiedSocketAddress = (HttpConnectProxiedSocketAddress) HISPj7KHQ7;
            socketAddress = httpConnectProxiedSocketAddress.getTargetAddress();
        } else {
            socketAddress = HISPj7KHQ7;
            httpConnectProxiedSocketAddress = null;
        }
        C7616eyd3OXAZgV Wja3o2vx62 = o00000o.addressIndex.Wja3o2vx62();
        String str = (String) Wja3o2vx62.Wja3o2vx62(C7578OooOoOO.HISPj7KHQ7);
        C9622Oooo00O oooo00O = new C9622Oooo00O();
        if (str == null) {
            str = o00000o.authority;
        }
        oooo00O.BsUTWEAMAI(str);
        oooo00O.R7N8DF4OVS(Wja3o2vx62);
        oooo00O.SJowARcXwM(o00000o.userAgent);
        oooo00O.cWbN6pumKk(httpConnectProxiedSocketAddress);
        ? obj = new Object();
        obj.HISPj7KHQ7 = o00000o.logId;
        o000000 o000000 = new o000000(o00000o.transportFactory.Ooooo00(socketAddress, oooo00O, obj), o00000o.callsTracer);
        obj.HISPj7KHQ7 = o000000.Wja3o2vx62();
        o00000o.channelz.Wja3o2vx62(o000000);
        o00000o.pendingTransport = o000000;
        o00000o.transports.add(o000000);
        ? obj2 = new Object();
        obj2.o0000OOO = o00000o;
        obj2.o0000OO0 = false;
        obj2.o0000OO = o000000;
        Runnable cWbN6pumKk = o000000.cWbN6pumKk(obj2);
        if (cWbN6pumKk != null) {
            o00000o.syncContext.Wja3o2vx62(cWbN6pumKk);
        }
        o00000o.channelLogger.Wja3o2vx62(ChannelLogger$ChannelLogLevel.INFO, "Started transport {0}", obj.HISPj7KHQ7);
    }

    public static void OooOoO0(o00000O o00000o) {
        o00000o.syncContext.DxDJysLV5r();
        o0000O o0000o = o00000o.reconnectTask;
        if (o0000o != null) {
            o0000o.HISPj7KHQ7();
            o00000o.reconnectTask = null;
            o00000o.reconnectPolicy = null;
        }
    }

    public static String OooOooO(C7622o0000oO o0000oo) {
        StringBuilder sb = new StringBuilder();
        sb.append(o0000oo.SJowARcXwM());
        if (o0000oo.OyIbF7L6XB() != null) {
            sb.append("(");
            sb.append(o0000oo.OyIbF7L6XB());
            sb.append(")");
        }
        if (o0000oo.cWbN6pumKk() != null) {
            sb.append(d9.i.d);
            sb.append(o0000oo.cWbN6pumKk());
            sb.append(d9.i.e);
        }
        return sb.toString();
    }

    public final void BsUTWEAMAI(C7622o0000oO o0000oo) {
        DxDJysLV5r(o0000oo);
        this.syncContext.execute(new o0O0O00(this, o0000oo, 1));
    }

    public final void DxDJysLV5r(C7622o0000oO o0000oo) {
        this.syncContext.execute(new o0O0O00(this, o0000oo, 0));
    }

    public final o000O0O OooOoo() {
        o000O0O o000o0o = this.activeTransport;
        if (o000o0o != null) {
            return o000o0o;
        }
        this.syncContext.execute(new o0OO00O(this, 1));
        return null;
    }

    public final void OooOoo0(C7569OooOOo0 oooOOo0) {
        this.syncContext.DxDJysLV5r();
        if (this.state.Wja3o2vx62() != oooOOo0.Wja3o2vx62()) {
            boolean z = false;
            C5505OooOOO0.OoooOoO(this.state.Wja3o2vx62() != ConnectivityState.SHUTDOWN, "Cannot transition out of SHUTDOWN to " + oooOOo0);
            this.state = oooOOo0;
            o0OoOo0 o0oooo0 = ((C9663o0000o0o) this.callback).HISPj7KHQ7;
            if (o0oooo0 != null) {
                z = true;
            }
            C5505OooOOO0.OoooOoO(z, "listener is null");
            o0oooo0.HISPj7KHQ7(oooOOo0);
        }
    }

    public final void OooOooo(List list) {
        C5505OooOOO0.OoooO0O(list, "newAddressGroups");
        for (Object OoooO0O : list) {
            C5505OooOOO0.OoooO0O(OoooO0O, "newAddressGroups contains null entry");
        }
        C5505OooOOO0.Oooo0oO(!list.isEmpty(), "newAddressGroups is empty");
        this.syncContext.execute(new oo0o0Oo(0, this, Collections.unmodifiableList(new ArrayList(list))));
    }

    public final C7595OoooO0O Wja3o2vx62() {
        return this.logId;
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.Wja3o2vx62(this.logId.eyd3OXAZgV(), "logId");
        o000oOoO.eyd3OXAZgV(this.addressGroups, "addressGroups");
        return o000oOoO.toString();
    }
}
