package org.junit.internal;

import java.io.Serializable;
import oOOO0O0O.oOOO0OOo.BsUTWEAMAI;
import oOOO0O0O.oOOO0OOo.C9219HISPj7KHQ7;
import oOOO0O0O.oOOO0OOo.C9220Wja3o2vx62;
import oOOO0O0O.oOOO0OOo.C9221eyd3OXAZgV;

class SerializableMatcherDescription<T> extends C9219HISPj7KHQ7 implements Serializable {
    private final String matcherDescription;

    private SerializableMatcherDescription(C9221eyd3OXAZgV eyd3oxazgv) {
        this.matcherDescription = BsUTWEAMAI.R7N8DF4OVS(eyd3oxazgv);
    }

    public static <T> C9221eyd3OXAZgV asSerializableMatcher(C9221eyd3OXAZgV eyd3oxazgv) {
        return (eyd3oxazgv == null || (eyd3oxazgv instanceof Serializable)) ? eyd3oxazgv : new SerializableMatcherDescription(eyd3oxazgv);
    }

    public void describeTo(C9220Wja3o2vx62 wja3o2vx62) {
        ((BsUTWEAMAI) wja3o2vx62).Wja3o2vx62(this.matcherDescription);
    }

    public boolean matches(Object obj) {
        throw new UnsupportedOperationException("This Matcher implementation only captures the description");
    }
}
