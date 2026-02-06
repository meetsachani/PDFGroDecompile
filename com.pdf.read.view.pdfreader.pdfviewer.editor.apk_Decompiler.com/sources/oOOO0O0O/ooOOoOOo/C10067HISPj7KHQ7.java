package oOOO0O0O.ooooOoOo;

import java.security.PrivateKey;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.oO.HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO00O00.BsUTWEAMAI;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* renamed from: oOOO0O0O.ooooOoOo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C10067HISPj7KHQ7 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Set ecAlgs;
    private static final Set gostAlgs;
    private static final Set mqvAlgs;

    static {
        HashSet hashSet = new HashSet();
        mqvAlgs = hashSet;
        HashSet hashSet2 = new HashSet();
        ecAlgs = hashSet2;
        HashSet hashSet3 = new HashSet();
        gostAlgs = hashSet3;
        hashSet.add(C8922OooO0o.o0000Ooo);
        hashSet.add(BsUTWEAMAI.Oooo00O);
        hashSet.add(BsUTWEAMAI.Oooo00o);
        hashSet.add(BsUTWEAMAI.Oooo0);
        hashSet.add(BsUTWEAMAI.Oooo0O0);
        hashSet2.add(C8922OooO0o.o00000o0);
        hashSet2.add(C8922OooO0o.o00000Oo);
        hashSet2.add(BsUTWEAMAI.OooOoo);
        hashSet2.add(BsUTWEAMAI.OooOoO0);
        hashSet2.add(BsUTWEAMAI.OooOooO);
        hashSet2.add(BsUTWEAMAI.OooOoO);
        hashSet2.add(BsUTWEAMAI.OooOooo);
        hashSet2.add(BsUTWEAMAI.OooOoOO);
        hashSet2.add(BsUTWEAMAI.Oooo000);
        hashSet2.add(BsUTWEAMAI.OooOoo0);
        hashSet3.add(HISPj7KHQ7.OooOOO0);
        hashSet3.add(HISPj7KHQ7.OooO00o);
        hashSet3.add(oOOO0O0O.oOO00.HISPj7KHQ7.cWbN6pumKk);
        hashSet3.add(oOOO0O0O.oOO00.HISPj7KHQ7.SJowARcXwM);
        hashSet3.add(oOOO0O0O.oOO00.HISPj7KHQ7.eyd3OXAZgV);
        hashSet3.add(oOOO0O0O.oOO00.HISPj7KHQ7.DxDJysLV5r);
    }

    public static PrivateKey HISPj7KHQ7(PrivateKey privateKey) {
        return privateKey instanceof AnnotatedPrivateKey ? HISPj7KHQ7(((AnnotatedPrivateKey) privateKey).getKey()) : privateKey;
    }

    public static boolean Wja3o2vx62(C8812OooO oooO) {
        return gostAlgs.contains(oooO);
    }
}
