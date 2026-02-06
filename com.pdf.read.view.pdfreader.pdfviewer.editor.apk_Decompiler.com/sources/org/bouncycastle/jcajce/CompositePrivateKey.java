package org.bouncycastle.jcajce;

import java.io.IOException;
import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oOO000Oo.C8894HISPj7KHQ7;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;

public class CompositePrivateKey implements PrivateKey {
    private final List<PrivateKey> keys;

    public CompositePrivateKey(PrivateKey... privateKeyArr) {
        if (privateKeyArr == null || privateKeyArr.length == 0) {
            throw new IllegalArgumentException("at least one public key must be provided");
        }
        ArrayList arrayList = new ArrayList(privateKeyArr.length);
        for (int i = 0; i != privateKeyArr.length; i++) {
            arrayList.add(privateKeyArr[i]);
        }
        this.keys = Collections.unmodifiableList(arrayList);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CompositePrivateKey) {
            return this.keys.equals(((CompositePrivateKey) obj).keys);
        }
        return false;
    }

    public String getAlgorithm() {
        return "Composite";
    }

    public byte[] getEncoded() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        for (int i = 0; i != this.keys.size(); i++) {
            sJowARcXwM.HISPj7KHQ7(BsUTWEAMAI.OooO0O0(this.keys.get(i).getEncoded()));
        }
        try {
            return new BsUTWEAMAI(new HISPj7KHQ7(C8894HISPj7KHQ7.OooO0OO), new C8862OoooOoO(sJowARcXwM), (C8829OooOOo0) null, (byte[]) null).SJowARcXwM();
        } catch (IOException e) {
            throw new IllegalStateException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("unable to encode composite key: ")));
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public List<PrivateKey> getPrivateKeys() {
        return this.keys;
    }

    public int hashCode() {
        return this.keys.hashCode();
    }
}
