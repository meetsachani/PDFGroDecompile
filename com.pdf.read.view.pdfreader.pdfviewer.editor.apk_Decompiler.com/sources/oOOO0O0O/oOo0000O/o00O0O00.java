package oOOO0O0O.oOo0000O;

import com.google.common.base.VerifyException;
import io.grpc.Status$Code;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.oO00ooOo.C7566OooOOOO;
import oOOO0O0O.oO00ooOo.C7614Wja3o2vx62;
import oOOO0O0O.oO00ooOo.C7617o000000o;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o00O0O;
import oOOO0O0O.oO00ooOo.o00Oo0;
import oOOO0O0O.oO00ooo0.OooO0O0;
import oOOO0O0O.oO00oooo.C7661HISPj7KHQ7;
import oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

public abstract class o00O0O00 implements C9718o00O0OOo {
    public static final C7614Wja3o2vx62 o0000OO = new C7614Wja3o2vx62("io.grpc.internal.GrpcAttributes.clientEagAttrs");
    public static final C7614Wja3o2vx62 o0000OO0 = new C7614Wja3o2vx62("io.grpc.internal.GrpcAttributes.securityLevel");

    public static C9668o0000oo HISPj7KHQ7() {
        return C9692o000o0O.Wja3o2vx62() ? new C9692o000o0O() : new OooO0o();
    }

    public static C7617o000000o OooO0Oo(List list, o00Oo0 o00oo0) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            oo00o oo00o = (oo00o) it2.next();
            String HISPj7KHQ7 = oo00o.HISPj7KHQ7();
            o00O0O Wja3o2vx62 = o00oo0.Wja3o2vx62(HISPj7KHQ7);
            if (Wja3o2vx62 == null) {
                arrayList.add(HISPj7KHQ7);
            } else {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(o00O0O00.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                C7617o000000o BsUTWEAMAI = Wja3o2vx62.BsUTWEAMAI(oo00o.Wja3o2vx62());
                return BsUTWEAMAI.Wja3o2vx62() != null ? BsUTWEAMAI : new C7617o000000o((Object) new o00O0(Wja3o2vx62, BsUTWEAMAI.HISPj7KHQ7()));
            }
        }
        C7622o0000oO o0000oo = C7622o0000oO.eyd3OXAZgV;
        return new C7617o000000o(o0000oo.OooO0OO("None of " + arrayList + " specified by Service Config are available."));
    }

    public static List OooO0o(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Map map = (Map) it2.next();
            if (map.size() == 1) {
                String str = (String) ((Map.Entry) map.entrySet().iterator().next()).getKey();
                arrayList.add(new oo00o(str, C9659o0000Ooo.cWbN6pumKk(str, map)));
            } else {
                throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static List OyIbF7L6XB(Map map) {
        String SJowARcXwM;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            List eyd3OXAZgV = C9659o0000Ooo.eyd3OXAZgV("loadBalancingConfig", map);
            if (eyd3OXAZgV == null) {
                eyd3OXAZgV = null;
            } else {
                C9659o0000Ooo.HISPj7KHQ7(eyd3OXAZgV);
            }
            arrayList.addAll(eyd3OXAZgV);
        }
        if (arrayList.isEmpty() && (SJowARcXwM = C9659o0000Ooo.SJowARcXwM("loadBalancingPolicy", map)) != null) {
            arrayList.add(Collections.singletonMap(SJowARcXwM.toLowerCase(Locale.ROOT), Collections.emptyMap()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static Set eyd3OXAZgV(String str, Map map) {
        Status$Code status$Code;
        List eyd3OXAZgV = C9659o0000Ooo.eyd3OXAZgV(str, map);
        if (eyd3OXAZgV == null) {
            return null;
        }
        EnumSet<E> noneOf = EnumSet.noneOf(Status$Code.class);
        for (Object next : eyd3OXAZgV) {
            if (next instanceof Double) {
                Double d = (Double) next;
                int intValue = d.intValue();
                boolean z = false;
                C8252OooO0OO.OooOoOO(next, "Status code %s is not integral", ((double) intValue) == d.doubleValue());
                status$Code = C7622o0000oO.BsUTWEAMAI(intValue).SJowARcXwM();
                if (status$Code.value() == d.intValue()) {
                    z = true;
                }
                C8252OooO0OO.OooOoOO(next, "Status code %s is not valid", z);
            } else if (next instanceof String) {
                try {
                    status$Code = Status$Code.valueOf((String) next);
                } catch (IllegalArgumentException e) {
                    throw new VerifyException("Status code " + next + " is not valid", e);
                }
            } else {
                throw new VerifyException("Can not convert status code " + next + " to Status.Code, because its type is " + next.getClass());
            }
            noneOf.add(status$Code);
        }
        return Collections.unmodifiableSet(noneOf);
    }

    public void BsUTWEAMAI(C7566OooOOOO oooOOOO) {
        Wja3o2vx62().BsUTWEAMAI(oooOOOO);
    }

    public void OooO0O0() {
        OooO0o0().OooO0o();
    }

    public abstract OooO0O0 OooO0o0();

    public void OooOOO(C7661HISPj7KHQ7 hISPj7KHQ7) {
        try {
            if (!Wja3o2vx62().isClosed()) {
                Wja3o2vx62().cWbN6pumKk(hISPj7KHQ7);
            }
        } finally {
            oo000o.eyd3OXAZgV(hISPj7KHQ7);
        }
    }

    public abstract o00O0O Wja3o2vx62();

    public void flush() {
        if (!Wja3o2vx62().isClosed()) {
            Wja3o2vx62().flush();
        }
    }

    public void request() {
        OooO0O0 OooO0o0 = OooO0o0();
        OooO0o0.getClass();
        C7767Wja3o2vx62.R7N8DF4OVS();
        OooO0o0.Oooo000(new Wja3o2vx62(OooO0o0, 13));
    }
}
