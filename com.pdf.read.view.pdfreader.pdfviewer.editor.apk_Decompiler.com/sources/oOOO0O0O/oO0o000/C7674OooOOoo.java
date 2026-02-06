package oOOO0O0O.oO0O000;

import java.util.List;
import java.util.Map;
import oOOO0O0O.o000oOoO.C1667Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7617o000000o;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.C7629ooOO;
import oOOO0O0O.oO00ooOo.o00O0O;
import oOOO0O0O.oO00ooOo.o00Oo0;
import oOOO0O0O.oOo0000O.C9659o0000Ooo;
import oOOO0O0O.oOo0000O.o00O0;
import oOOO0O0O.oOo0000O.o00O0O00;
import okhttp3.internal.connection.RealConnection;

/* renamed from: oOOO0O0O.oO0O000.OooOOoo  reason: case insensitive filesystem */
public final class C7674OooOOoo extends o00O0O {
    public static C7617o000000o R7N8DF4OVS(Map map) {
        C1667Wja3o2vx62 wja3o2vx62;
        C1667Wja3o2vx62 wja3o2vx622;
        List list;
        Integer num;
        Integer num2;
        Map map2 = map;
        Long OyIbF7L6XB = C9659o0000Ooo.OyIbF7L6XB("interval", map2);
        Long OyIbF7L6XB2 = C9659o0000Ooo.OyIbF7L6XB("baseEjectionTime", map2);
        Long OyIbF7L6XB3 = C9659o0000Ooo.OyIbF7L6XB("maxEjectionTime", map2);
        Integer R7N8DF4OVS = C9659o0000Ooo.R7N8DF4OVS("maxEjectionPercentage", map2);
        Long valueOf = OyIbF7L6XB != null ? OyIbF7L6XB : Long.valueOf(RealConnection.IDLE_CONNECTION_HEALTHY_NS);
        Long l = OyIbF7L6XB2 != null ? OyIbF7L6XB2 : 30000000000L;
        Long l2 = OyIbF7L6XB3 != null ? OyIbF7L6XB3 : 300000000000L;
        Integer num3 = R7N8DF4OVS != null ? R7N8DF4OVS : 10;
        Map cWbN6pumKk = C9659o0000Ooo.cWbN6pumKk("successRateEjection", map2);
        if (cWbN6pumKk != null) {
            int i = 1900;
            int i2 = 100;
            Integer R7N8DF4OVS2 = C9659o0000Ooo.R7N8DF4OVS("stdevFactor", cWbN6pumKk);
            Integer R7N8DF4OVS3 = C9659o0000Ooo.R7N8DF4OVS("enforcementPercentage", cWbN6pumKk);
            Integer R7N8DF4OVS4 = C9659o0000Ooo.R7N8DF4OVS("minimumHosts", cWbN6pumKk);
            Integer R7N8DF4OVS5 = C9659o0000Ooo.R7N8DF4OVS("requestVolume", cWbN6pumKk);
            if (R7N8DF4OVS2 != null) {
                i = R7N8DF4OVS2;
            }
            if (R7N8DF4OVS3 != null) {
                C5505OooOOO0.Oooo0o(R7N8DF4OVS3.intValue() >= 0 && R7N8DF4OVS3.intValue() <= 100);
                num = R7N8DF4OVS3;
            } else {
                num = 100;
            }
            if (R7N8DF4OVS4 != null) {
                C5505OooOOO0.Oooo0o(R7N8DF4OVS4.intValue() >= 0);
                num2 = R7N8DF4OVS4;
            } else {
                num2 = 5;
            }
            if (R7N8DF4OVS5 != null) {
                C5505OooOOO0.Oooo0o(R7N8DF4OVS5.intValue() >= 0);
                i2 = R7N8DF4OVS5;
            }
            wja3o2vx62 = new C1667Wja3o2vx62(i, num, num2, i2);
        } else {
            wja3o2vx62 = null;
        }
        Map cWbN6pumKk2 = C9659o0000Ooo.cWbN6pumKk("failurePercentageEjection", map2);
        if (cWbN6pumKk2 != null) {
            int i3 = 85;
            int i4 = 100;
            int i5 = 5;
            int i6 = 50;
            Integer R7N8DF4OVS6 = C9659o0000Ooo.R7N8DF4OVS("threshold", cWbN6pumKk2);
            Integer R7N8DF4OVS7 = C9659o0000Ooo.R7N8DF4OVS("enforcementPercentage", cWbN6pumKk2);
            Integer R7N8DF4OVS8 = C9659o0000Ooo.R7N8DF4OVS("minimumHosts", cWbN6pumKk2);
            Integer R7N8DF4OVS9 = C9659o0000Ooo.R7N8DF4OVS("requestVolume", cWbN6pumKk2);
            if (R7N8DF4OVS6 != null) {
                C5505OooOOO0.Oooo0o(R7N8DF4OVS6.intValue() >= 0 && R7N8DF4OVS6.intValue() <= 100);
                i3 = R7N8DF4OVS6;
            }
            if (R7N8DF4OVS7 != null) {
                C5505OooOOO0.Oooo0o(R7N8DF4OVS7.intValue() >= 0 && R7N8DF4OVS7.intValue() <= 100);
                i4 = R7N8DF4OVS7;
            }
            if (R7N8DF4OVS8 != null) {
                C5505OooOOO0.Oooo0o(R7N8DF4OVS8.intValue() >= 0);
                i5 = R7N8DF4OVS8;
            }
            if (R7N8DF4OVS9 != null) {
                C5505OooOOO0.Oooo0o(R7N8DF4OVS9.intValue() >= 0);
                i6 = R7N8DF4OVS9;
            }
            wja3o2vx622 = new C1667Wja3o2vx62(i3, i4, i5, i6);
        } else {
            wja3o2vx622 = null;
        }
        List eyd3OXAZgV = C9659o0000Ooo.eyd3OXAZgV("childPolicy", map2);
        if (eyd3OXAZgV == null) {
            list = null;
        } else {
            C9659o0000Ooo.HISPj7KHQ7(eyd3OXAZgV);
            list = eyd3OXAZgV;
        }
        List OooO0o = o00O0O00.OooO0o(list);
        if (OooO0o == null || OooO0o.isEmpty()) {
            return new C7617o000000o(C7622o0000oO.OyIbF7L6XB.OooO0OO("No child policy in outlier_detection_experimental LB policy: " + map2));
        }
        C7617o000000o OooO0Oo = o00O0O00.OooO0Oo(OooO0o, o00Oo0.HISPj7KHQ7());
        if (OooO0Oo.Wja3o2vx62() != null) {
            return OooO0Oo;
        }
        o00O0 o00o0 = (o00O0) OooO0Oo.HISPj7KHQ7();
        C5505OooOOO0.OoooOo0(o00o0 != null);
        C5505OooOOO0.OoooOo0(o00o0 != null);
        return new C7617o000000o((Object) new OooO(valueOf, l, l2, num3, wja3o2vx62, wja3o2vx622, o00o0));
    }

    public C7617o000000o BsUTWEAMAI(Map map) {
        try {
            return R7N8DF4OVS(map);
        } catch (RuntimeException e) {
            C7622o0000oO OooO0O0 = C7622o0000oO.OooO00o.OooO0O0(e);
            return new C7617o000000o(OooO0O0.OooO0OO("Failed parsing configuration for " + Wja3o2vx62()));
        }
    }

    public boolean DxDJysLV5r() {
        return true;
    }

    public final C7629ooOO HISPj7KHQ7(C7604OooooO0 oooooO0) {
        return new C7672OooOOo(oooooO0);
    }

    public String Wja3o2vx62() {
        return "outlier_detection_experimental";
    }

    public int eyd3OXAZgV() {
        return 5;
    }
}
