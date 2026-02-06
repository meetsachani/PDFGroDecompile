package oOOO0O0O.oO;

import java.math.BigInteger;
import java.util.Hashtable;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO00.HISPj7KHQ7;
import oOOO0O0O.oOO00OOo.C8918OooO00o;
import oOOO0O0O.oOO00OOo.C8919OooO0O0;
import oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB;
import oOOO0O0O.oOO0OOo.C8987OooOOOo;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

public abstract class eyd3OXAZgV {
    public static final Hashtable HISPj7KHQ7 = new Hashtable();
    public static final Hashtable Wja3o2vx62 = new Hashtable();
    public static final Hashtable eyd3OXAZgV = new Hashtable();

    static {
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(0);
        Wja3o2vx62 wja3o2vx622 = new Wja3o2vx62(1);
        Wja3o2vx62 wja3o2vx623 = new Wja3o2vx62(2);
        Wja3o2vx62 wja3o2vx624 = new Wja3o2vx62(3);
        Wja3o2vx62 wja3o2vx625 = new Wja3o2vx62(4);
        Wja3o2vx62 wja3o2vx626 = new Wja3o2vx62(5);
        Wja3o2vx62 wja3o2vx627 = new Wja3o2vx62(6);
        Wja3o2vx62 wja3o2vx628 = new Wja3o2vx62(7);
        eyd3OXAZgV("GostR3410-2001-CryptoPro-A", HISPj7KHQ7.OooO0oo, wja3o2vx62);
        eyd3OXAZgV("GostR3410-2001-CryptoPro-B", HISPj7KHQ7.OooO, wja3o2vx622);
        eyd3OXAZgV("GostR3410-2001-CryptoPro-C", HISPj7KHQ7.OooOO0, wja3o2vx623);
        eyd3OXAZgV("GostR3410-2001-CryptoPro-XchA", HISPj7KHQ7.OooOO0O, wja3o2vx62);
        eyd3OXAZgV("GostR3410-2001-CryptoPro-XchB", HISPj7KHQ7.OooOO0o, wja3o2vx624);
        eyd3OXAZgV("Tc26-Gost-3410-12-256-paramSetA", HISPj7KHQ7.OyIbF7L6XB, wja3o2vx625);
        eyd3OXAZgV("Tc26-Gost-3410-12-512-paramSetA", HISPj7KHQ7.OooO00o, wja3o2vx626);
        eyd3OXAZgV("Tc26-Gost-3410-12-512-paramSetB", HISPj7KHQ7.OooO0O0, wja3o2vx627);
        eyd3OXAZgV("Tc26-Gost-3410-12-512-paramSetC", HISPj7KHQ7.OooO0OO, wja3o2vx628);
    }

    public static String BsUTWEAMAI(C8812OooO oooO) {
        return (String) eyd3OXAZgV.get(oooO);
    }

    public static C8924OyIbF7L6XB DxDJysLV5r(C8812OooO oooO) {
        C8918OooO00o oooO00o = (C8918OooO00o) Wja3o2vx62.get(oooO);
        if (oooO00o == null) {
            return null;
        }
        return oooO00o.DxDJysLV5r();
    }

    public static BigInteger HISPj7KHQ7(String str) {
        return new BigInteger(1, C9200eyd3OXAZgV.eyd3OXAZgV(str));
    }

    public static C8812OooO R7N8DF4OVS(String str) {
        return (C8812OooO) HISPj7KHQ7.get(str);
    }

    public static C8919OooO0O0 Wja3o2vx62(SJowARcXwM sJowARcXwM, BigInteger bigInteger, BigInteger bigInteger2) {
        OooO eyd3OXAZgV2 = sJowARcXwM.eyd3OXAZgV(bigInteger, bigInteger2);
        C8987OooOOOo.HISPj7KHQ7(eyd3OXAZgV2);
        return new C8919OooO0O0(eyd3OXAZgV2, false);
    }

    public static void eyd3OXAZgV(String str, C8812OooO oooO, C8918OooO00o oooO00o) {
        HISPj7KHQ7.put(str, oooO);
        eyd3OXAZgV.put(oooO, str);
        Wja3o2vx62.put(oooO, oooO00o);
    }
}
