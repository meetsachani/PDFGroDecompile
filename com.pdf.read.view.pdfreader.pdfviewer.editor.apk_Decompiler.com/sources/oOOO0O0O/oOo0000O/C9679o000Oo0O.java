package oOOO0O0O.oOo0000O;

import com.google.common.base.BsUTWEAMAI;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.HISPj7KHQ7;
import io.grpc.ConnectivityState;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7569OooOOo0;
import oOOO0O0O.oO00ooOo.C7578OooOoOO;
import oOOO0O0O.oO00ooOo.C7599OoooOo0;
import oOOO0O0O.oO00ooOo.C7603Ooooo0o;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7605OooooOO;
import oOOO0O0O.oO00ooOo.C7607Oooooo;
import oOOO0O0O.oO00ooOo.C7609OoooooO;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.C7629ooOO;
import oOOO0O0O.oO00ooOo.o0000O;
import oOOO0O0O.oO00ooOo.o00oO0O;
import oOOO0O0O.oO0O000.C7670OooOO0o;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOo0000O.o000Oo0O  reason: case insensitive filesystem */
public final class C9679o000Oo0O extends C7629ooOO {
    /* access modifiers changed from: private */
    public static final Logger log = Logger.getLogger(C9679o000Oo0O.class.getName());
    /* access modifiers changed from: private */
    public o000OOO addressIndex;
    private ConnectivityState concludedState;
    private final boolean enableHappyEyeballs;
    private boolean firstPass;
    /* access modifiers changed from: private */
    public final C7604OooooO0 helper;
    private int numTf;
    private ConnectivityState rawConnectivityState;
    /* access modifiers changed from: private */
    public o0000O scheduleConnectionTask;
    /* access modifiers changed from: private */
    public final Map<SocketAddress, C9678o000Oo00> subchannels = new HashMap();

    public C9679o000Oo0O(C7604OooooO0 oooooO0) {
        boolean z = false;
        this.numTf = 0;
        this.firstPass = true;
        ConnectivityState connectivityState = ConnectivityState.IDLE;
        this.rawConnectivityState = connectivityState;
        this.concludedState = connectivityState;
        o00oO0O o00oo0o = oo000o.HISPj7KHQ7;
        String str = System.getenv("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS");
        str = str == null ? System.getProperty("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS") : str;
        if (!BsUTWEAMAI.eyd3OXAZgV(str) && Boolean.parseBoolean(str)) {
            z = true;
        }
        this.enableHappyEyeballs = z;
        C5505OooOOO0.OoooO0O(oooooO0, "helper");
        this.helper = oooooO0;
    }

    public static void cWbN6pumKk(C9679o000Oo0O o000oo0o, C7609OoooooO ooooooO, C7569OooOOo0 oooOOo0) {
        o000oo0o.getClass();
        ConnectivityState Wja3o2vx62 = oooOOo0.Wja3o2vx62();
        C9678o000Oo00 o000oo00 = o000oo0o.subchannels.get((SocketAddress) ooooooO.HISPj7KHQ7().HISPj7KHQ7().get(0));
        if (o000oo00 != null && o000oo00.cWbN6pumKk() == ooooooO && Wja3o2vx62 != ConnectivityState.SHUTDOWN) {
            ConnectivityState connectivityState = ConnectivityState.IDLE;
            if (Wja3o2vx62 == connectivityState) {
                o000oo0o.helper.BsUTWEAMAI();
            }
            C9678o000Oo00.HISPj7KHQ7(o000oo00, Wja3o2vx62);
            ConnectivityState connectivityState2 = o000oo0o.rawConnectivityState;
            ConnectivityState connectivityState3 = ConnectivityState.TRANSIENT_FAILURE;
            if (connectivityState2 == connectivityState3 || o000oo0o.concludedState == connectivityState3) {
                if (Wja3o2vx62 != ConnectivityState.CONNECTING) {
                    if (Wja3o2vx62 == connectivityState) {
                        o000oo0o.BsUTWEAMAI();
                        return;
                    }
                } else {
                    return;
                }
            }
            int i = C9729o0OoO0o.HISPj7KHQ7[Wja3o2vx62.ordinal()];
            if (i == 1) {
                o000oo0o.addressIndex.DxDJysLV5r();
                o000oo0o.rawConnectivityState = connectivityState;
                o000oo0o.OooO0o(connectivityState, new o000OOoO(o000oo0o, o000oo0o));
            } else if (i == 2) {
                ConnectivityState connectivityState4 = ConnectivityState.CONNECTING;
                o000oo0o.rawConnectivityState = connectivityState4;
                o000oo0o.OooO0o(connectivityState4, new o000OOo0(C7605OooooOO.R7N8DF4OVS()));
            } else if (i == 3) {
                o000oo0o.OooO0Oo();
                for (C9678o000Oo00 next : o000oo0o.subchannels.values()) {
                    if (!next.cWbN6pumKk().equals(o000oo00.subchannel)) {
                        next.cWbN6pumKk().cWbN6pumKk();
                    }
                }
                o000oo0o.subchannels.clear();
                ConnectivityState connectivityState5 = ConnectivityState.READY;
                C9678o000Oo00.HISPj7KHQ7(o000oo00, connectivityState5);
                o000oo0o.subchannels.put((SocketAddress) o000oo00.subchannel.HISPj7KHQ7().HISPj7KHQ7().get(0), o000oo00);
                o000oo0o.addressIndex.BsUTWEAMAI((SocketAddress) ooooooO.HISPj7KHQ7().HISPj7KHQ7().get(0));
                o000oo0o.rawConnectivityState = connectivityState5;
                o000oo0o.OooO0oO(o000oo00);
            } else if (i == 4) {
                if (o000oo0o.addressIndex.eyd3OXAZgV() && o000oo0o.subchannels.get(o000oo0o.addressIndex.HISPj7KHQ7()).cWbN6pumKk() == ooooooO && o000oo0o.addressIndex.Wja3o2vx62()) {
                    o000oo0o.OooO0Oo();
                    o000oo0o.BsUTWEAMAI();
                }
                o000OOO o000ooo = o000oo0o.addressIndex;
                if (o000ooo != null && !o000ooo.eyd3OXAZgV() && o000oo0o.subchannels.size() >= o000oo0o.addressIndex.R7N8DF4OVS()) {
                    for (C9678o000Oo00 SJowARcXwM : o000oo0o.subchannels.values()) {
                        if (!SJowARcXwM.SJowARcXwM()) {
                            return;
                        }
                    }
                    ConnectivityState connectivityState6 = ConnectivityState.TRANSIENT_FAILURE;
                    o000oo0o.rawConnectivityState = connectivityState6;
                    o000oo0o.OooO0o(connectivityState6, new o000OOo0(C7605OooooOO.BsUTWEAMAI(oooOOo0.eyd3OXAZgV())));
                    int i2 = o000oo0o.numTf + 1;
                    o000oo0o.numTf = i2;
                    if (i2 >= o000oo0o.addressIndex.R7N8DF4OVS() || o000oo0o.firstPass) {
                        o000oo0o.firstPass = false;
                        o000oo0o.numTf = 0;
                        o000oo0o.helper.BsUTWEAMAI();
                    }
                }
            } else {
                throw new IllegalArgumentException("Unsupported state:" + Wja3o2vx62);
            }
        }
    }

    public final void BsUTWEAMAI() {
        C7609OoooooO ooooooO;
        o000OOO o000ooo = this.addressIndex;
        if (o000ooo != null && o000ooo.eyd3OXAZgV() && this.rawConnectivityState != ConnectivityState.SHUTDOWN) {
            SocketAddress HISPj7KHQ7 = this.addressIndex.HISPj7KHQ7();
            if (this.subchannels.containsKey(HISPj7KHQ7)) {
                ooooooO = this.subchannels.get(HISPj7KHQ7).cWbN6pumKk();
            } else {
                C9675o000OO0o o000oo0o = new C9675o000OO0o(this);
                C7604OooooO0 oooooO0 = this.helper;
                C7599OoooOo0 ooooOo0 = new C7599OoooOo0();
                C8275HISPj7KHQ7.OooO(1, "arraySize");
                ArrayList arrayList = new ArrayList(HISPj7KHQ7.DxDJysLV5r(((long) 1) + 5 + ((long) 0)));
                Collections.addAll(arrayList, new C7578OooOoOO[]{new C7578OooOoOO(HISPj7KHQ7)});
                ooooOo0.DxDJysLV5r(arrayList);
                ooooOo0.Wja3o2vx62(o000oo0o);
                C7609OoooooO HISPj7KHQ72 = oooooO0.HISPj7KHQ7(ooooOo0.eyd3OXAZgV());
                if (HISPj7KHQ72 != null) {
                    C9678o000Oo00 o000oo00 = new C9678o000Oo00(HISPj7KHQ72, ConnectivityState.IDLE, o000oo0o);
                    o000oo0o.subchannelData = o000oo00;
                    this.subchannels.put(HISPj7KHQ7, o000oo00);
                    if (HISPj7KHQ72.eyd3OXAZgV().Wja3o2vx62(C7629ooOO.eyd3OXAZgV) == null) {
                        o000oo0o.healthStateInfo = C7569OooOOo0.HISPj7KHQ7(ConnectivityState.READY);
                    }
                    HISPj7KHQ72.SJowARcXwM(new o000OO00(this, HISPj7KHQ72));
                    ooooooO = HISPj7KHQ72;
                } else {
                    Logger logger = log;
                    logger.warning("Was not able to create subchannel for " + HISPj7KHQ7);
                    throw new IllegalStateException("Can't create subchannel");
                }
            }
            int i = C9729o0OoO0o.HISPj7KHQ7[this.subchannels.get(HISPj7KHQ7).R7N8DF4OVS().ordinal()];
            if (i == 1) {
                ooooooO.R7N8DF4OVS();
                C9678o000Oo00.HISPj7KHQ7(this.subchannels.get(HISPj7KHQ7), ConnectivityState.CONNECTING);
                OooO0o0();
            } else if (i != 2) {
                if (i == 3) {
                    log.warning("Requesting a connection even though we have a READY subchannel");
                } else if (i == 4) {
                    this.addressIndex.Wja3o2vx62();
                    BsUTWEAMAI();
                }
            } else if (this.enableHappyEyeballs) {
                OooO0o0();
            } else {
                ooooooO.R7N8DF4OVS();
            }
        }
    }

    public final C7622o0000oO HISPj7KHQ7(C7607Oooooo oooooo) {
        ConnectivityState connectivityState;
        if (this.rawConnectivityState == ConnectivityState.SHUTDOWN) {
            return C7622o0000oO.SJowARcXwM.OooO0OO("Already shut down");
        }
        List<C7578OooOoOO> HISPj7KHQ7 = oooooo.HISPj7KHQ7();
        if (HISPj7KHQ7.isEmpty()) {
            C7622o0000oO o0000oo = C7622o0000oO.OooO00o;
            C7622o0000oO OooO0OO = o0000oo.OooO0OO("NameResolver returned no usable address. addrs=" + oooooo.HISPj7KHQ7() + ", attrs=" + oooooo.Wja3o2vx62());
            eyd3OXAZgV(OooO0OO);
            return OooO0OO;
        }
        for (C7578OooOoOO oooOoOO : HISPj7KHQ7) {
            if (oooOoOO == null) {
                C7622o0000oO o0000oo2 = C7622o0000oO.OooO00o;
                C7622o0000oO OooO0OO2 = o0000oo2.OooO0OO("NameResolver returned address list with null endpoint. addrs=" + oooooo.HISPj7KHQ7() + ", attrs=" + oooooo.Wja3o2vx62());
                eyd3OXAZgV(OooO0OO2);
                return OooO0OO2;
            }
        }
        this.firstPass = true;
        o00O0O builder = ImmutableList.builder();
        builder.OooooOo(HISPj7KHQ7);
        ImmutableList OoooooO = builder.OoooooO();
        o000OOO o000ooo = this.addressIndex;
        if (o000ooo == null) {
            this.addressIndex = new o000OOO(OoooooO);
        } else if (this.rawConnectivityState == ConnectivityState.READY) {
            SocketAddress HISPj7KHQ72 = o000ooo.HISPj7KHQ7();
            this.addressIndex.cWbN6pumKk(OoooooO);
            if (this.addressIndex.BsUTWEAMAI(HISPj7KHQ72)) {
                return C7622o0000oO.HISPj7KHQ7;
            }
            this.addressIndex.DxDJysLV5r();
        } else {
            o000ooo.cWbN6pumKk(OoooooO);
        }
        HashSet hashSet = new HashSet(this.subchannels.keySet());
        HashSet hashSet2 = new HashSet();
        oOO00O it2 = OoooooO.iterator();
        while (it2.hasNext()) {
            hashSet2.addAll(((C7578OooOoOO) it2.next()).HISPj7KHQ7());
        }
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            SocketAddress socketAddress = (SocketAddress) it3.next();
            if (!hashSet2.contains(socketAddress)) {
                this.subchannels.remove(socketAddress).cWbN6pumKk().cWbN6pumKk();
            }
        }
        if (hashSet.size() == 0 || (connectivityState = this.rawConnectivityState) == ConnectivityState.CONNECTING || connectivityState == ConnectivityState.READY) {
            ConnectivityState connectivityState2 = ConnectivityState.CONNECTING;
            this.rawConnectivityState = connectivityState2;
            OooO0o(connectivityState2, new o000OOo0(C7605OooooOO.R7N8DF4OVS()));
            OooO0Oo();
            BsUTWEAMAI();
        } else {
            ConnectivityState connectivityState3 = ConnectivityState.IDLE;
            if (connectivityState == connectivityState3) {
                OooO0o(connectivityState3, new o000OOoO(this, this));
            } else if (connectivityState == ConnectivityState.TRANSIENT_FAILURE) {
                OooO0Oo();
                BsUTWEAMAI();
            }
        }
        return C7622o0000oO.HISPj7KHQ7;
    }

    public final void OooO0Oo() {
        o0000O o0000o = this.scheduleConnectionTask;
        if (o0000o != null) {
            o0000o.HISPj7KHQ7();
            this.scheduleConnectionTask = null;
        }
    }

    public final void OooO0o(ConnectivityState connectivityState, C7610Ooooooo ooooooo) {
        if (connectivityState != this.concludedState || (connectivityState != ConnectivityState.IDLE && connectivityState != ConnectivityState.CONNECTING)) {
            this.concludedState = connectivityState;
            this.helper.R7N8DF4OVS(connectivityState, ooooooo);
        }
    }

    public final void OooO0o0() {
        if (this.enableHappyEyeballs) {
            o0000O o0000o = this.scheduleConnectionTask;
            if (o0000o == null || !o0000o.Wja3o2vx62()) {
                this.scheduleConnectionTask = this.helper.DxDJysLV5r().eyd3OXAZgV(new Wja3o2vx62(this, 23), 250, TimeUnit.MILLISECONDS, this.helper.eyd3OXAZgV());
            }
        }
    }

    public final void OooO0oO(C9678o000Oo00 o000oo00) {
        ConnectivityState Wja3o2vx62 = o000oo00.state;
        ConnectivityState connectivityState = ConnectivityState.READY;
        if (Wja3o2vx62 == connectivityState) {
            if (C9678o000Oo00.eyd3OXAZgV(o000oo00) == connectivityState) {
                OooO0o(connectivityState, new C7603Ooooo0o(C7605OooooOO.cWbN6pumKk(o000oo00.subchannel, (C7670OooOO0o) null)));
                return;
            }
            ConnectivityState eyd3OXAZgV = C9678o000Oo00.eyd3OXAZgV(o000oo00);
            ConnectivityState connectivityState2 = ConnectivityState.TRANSIENT_FAILURE;
            if (eyd3OXAZgV == connectivityState2) {
                OooO0o(connectivityState2, new o000OOo0(C7605OooooOO.BsUTWEAMAI(o000oo00.healthListener.healthStateInfo.eyd3OXAZgV())));
            } else if (this.concludedState != connectivityState2) {
                OooO0o(C9678o000Oo00.eyd3OXAZgV(o000oo00), new o000OOo0(C7605OooooOO.R7N8DF4OVS()));
            }
        }
    }

    public final void R7N8DF4OVS() {
        log.log(Level.FINE, "Shutting down, currently have {} subchannels created", Integer.valueOf(this.subchannels.size()));
        ConnectivityState connectivityState = ConnectivityState.SHUTDOWN;
        this.rawConnectivityState = connectivityState;
        this.concludedState = connectivityState;
        OooO0Oo();
        for (C9678o000Oo00 cWbN6pumKk : this.subchannels.values()) {
            cWbN6pumKk.cWbN6pumKk().cWbN6pumKk();
        }
        this.subchannels.clear();
    }

    public final void eyd3OXAZgV(C7622o0000oO o0000oo) {
        for (C9678o000Oo00 cWbN6pumKk : this.subchannels.values()) {
            cWbN6pumKk.cWbN6pumKk().cWbN6pumKk();
        }
        this.subchannels.clear();
        OooO0o(ConnectivityState.TRANSIENT_FAILURE, new o000OOo0(C7605OooooOO.BsUTWEAMAI(o0000oo)));
    }
}
