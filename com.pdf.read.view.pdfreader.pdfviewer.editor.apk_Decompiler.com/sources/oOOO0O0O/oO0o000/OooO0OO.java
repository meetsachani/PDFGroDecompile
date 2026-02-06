package oOOO0O0O.oO0O000;

import com.google.common.collect.ImmutableList;
import io.grpc.ConnectivityState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7551HISPj7KHQ7;
import oOOO0O0O.oO00ooOo.C7578OooOoOO;
import oOOO0O0O.oO00ooOo.C7603Ooooo0o;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7605OooooOO;
import oOOO0O0O.oO00ooOo.C7607Oooooo;
import oOOO0O0O.oO00ooOo.C7608Oooooo0;
import oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.C7629ooOO;
import oOOO0O0O.oOo0000O.C9686o000OooO;

public abstract class OooO0OO extends C7629ooOO {
    /* access modifiers changed from: private */
    public static final Logger logger = Logger.getLogger(OooO0OO.class.getName());
    public boolean BsUTWEAMAI;
    public final C9686o000OooO R7N8DF4OVS = new C9686o000OooO();
    public ConnectivityState cWbN6pumKk;
    /* access modifiers changed from: private */
    public final Map<Object, OooO00o> childLbStates = new LinkedHashMap();
    /* access modifiers changed from: private */
    public final C7604OooooO0 helper;

    public OooO0OO(C7604OooooO0 oooooO0) {
        C5505OooOOO0.OoooO0O(oooooO0, "helper");
        this.helper = oooooO0;
        logger.log(Level.FINE, "Created");
    }

    /* JADX INFO: finally extract failed */
    public final C7622o0000oO HISPj7KHQ7(C7607Oooooo oooooo) {
        try {
            this.BsUTWEAMAI = true;
            C4022HISPj7KHQ7 cWbN6pumKk2 = cWbN6pumKk(oooooo);
            C7622o0000oO o0000oo = (C7622o0000oO) cWbN6pumKk2.o0000OO;
            if (!o0000oo.OooO00o()) {
                this.BsUTWEAMAI = false;
                return o0000oo;
            }
            OooO0o0();
            for (OooO00o OooO0Oo : (List) cWbN6pumKk2.o0000OOO) {
                OooO0Oo.OooO0Oo();
            }
            this.BsUTWEAMAI = false;
            return o0000oo;
        } catch (Throwable th) {
            this.BsUTWEAMAI = false;
            throw th;
        }
    }

    public final Collection OooO0O0() {
        return this.childLbStates.values();
    }

    public final C7604OooooO0 OooO0OO() {
        return this.helper;
    }

    public final ArrayList OooO0Oo() {
        ArrayList arrayList = new ArrayList();
        for (OooO00o next : this.childLbStates.values()) {
            if (!next.OooO00o() && next.OyIbF7L6XB() == ConnectivityState.READY) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public abstract void OooO0o0();

    public final void R7N8DF4OVS() {
        logger.log(Level.FINE, "Shutdown");
        for (OooO00o OooO0Oo : this.childLbStates.values()) {
            OooO0Oo.OooO0Oo();
        }
        this.childLbStates.clear();
    }

    public final C4022HISPj7KHQ7 cWbN6pumKk(C7607Oooooo oooooo) {
        OooO0O0 oooO0O0;
        C7578OooOoOO oooOoOO;
        logger.log(Level.FINE, "Received resolution result: {0}", oooooo);
        HashMap hashMap = new HashMap();
        for (C7578OooOoOO oooO0O02 : oooooo.HISPj7KHQ7()) {
            OooO0O0 oooO0O03 = new OooO0O0(oooO0O02);
            OooO00o oooO00o = this.childLbStates.get(oooO0O03);
            if (oooO00o != null) {
                hashMap.put(oooO0O03, oooO00o);
            } else {
                hashMap.put(oooO0O03, new OooO00o(this, oooO0O03, this.R7N8DF4OVS, new C7603Ooooo0o(C7605OooooOO.R7N8DF4OVS())));
            }
        }
        if (hashMap.isEmpty()) {
            C7622o0000oO OooO0OO = C7622o0000oO.OooO00o.OooO0OO("NameResolver returned no usable address. " + oooooo);
            eyd3OXAZgV(OooO0OO);
            return new C4022HISPj7KHQ7(8, OooO0OO, (Object) null);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            Object key = entry.getKey();
            ((OooO00o) entry.getValue()).getClass();
            Object cWbN6pumKk2 = ((OooO00o) entry.getValue()).cWbN6pumKk();
            if (!this.childLbStates.containsKey(key)) {
                this.childLbStates.put(key, (OooO00o) entry.getValue());
            } else {
                OooO00o oooO00o2 = this.childLbStates.get(key);
                if (oooO00o2.OooO00o()) {
                    oooO00o2.OooO0O0();
                }
            }
            OooO00o oooO00o3 = this.childLbStates.get(key);
            if (key instanceof C7578OooOoOO) {
                oooO0O0 = new OooO0O0((C7578OooOoOO) key);
            } else {
                C5505OooOOO0.Oooo0oO(key instanceof OooO0O0, "key is wrong type");
                oooO0O0 = (OooO0O0) key;
            }
            Iterator it2 = oooooo.HISPj7KHQ7().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    oooOoOO = null;
                    break;
                }
                oooOoOO = (C7578OooOoOO) it2.next();
                if (oooO0O0.equals(new OooO0O0(oooOoOO))) {
                    break;
                }
            }
            C5505OooOOO0.OoooO0O(oooOoOO, key + " no longer present in load balancer children");
            C7608Oooooo0 DxDJysLV5r = oooooo.DxDJysLV5r();
            DxDJysLV5r.Wja3o2vx62(Collections.singletonList(oooOoOO));
            C7551HISPj7KHQ7 hISPj7KHQ7 = new C7551HISPj7KHQ7(C7616eyd3OXAZgV.HISPj7KHQ7);
            hISPj7KHQ7.eyd3OXAZgV(C7629ooOO.DxDJysLV5r, Boolean.TRUE);
            DxDJysLV5r.eyd3OXAZgV(hISPj7KHQ7.HISPj7KHQ7());
            DxDJysLV5r.DxDJysLV5r(cWbN6pumKk2);
            C7607Oooooo HISPj7KHQ7 = DxDJysLV5r.HISPj7KHQ7();
            this.childLbStates.get(key).OooO0OO(HISPj7KHQ7);
            if (!oooO00o3.deactivated) {
                oooO00o3.lb.DxDJysLV5r(HISPj7KHQ7);
            }
        }
        ArrayList arrayList = new ArrayList();
        oOO00O it3 = ImmutableList.copyOf(this.childLbStates.keySet()).iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            if (!hashMap.containsKey(next)) {
                OooO00o oooO00o4 = this.childLbStates.get(next);
                oooO00o4.R7N8DF4OVS();
                arrayList.add(oooO00o4);
            }
        }
        return new C4022HISPj7KHQ7(8, C7622o0000oO.HISPj7KHQ7, arrayList);
    }

    public final void eyd3OXAZgV(C7622o0000oO o0000oo) {
        if (this.cWbN6pumKk != ConnectivityState.READY) {
            this.helper.R7N8DF4OVS(ConnectivityState.TRANSIENT_FAILURE, new C7603Ooooo0o(C7605OooooOO.BsUTWEAMAI(o0000oo)));
        }
    }
}
