package org.junit.internal;

import java.io.IOException;
import java.io.ObjectOutputStream;
import oOOO0O0O.oOOO0OOo.BsUTWEAMAI;
import oOOO0O0O.oOOO0OOo.C9220Wja3o2vx62;
import oOOO0O0O.oOOO0OOo.C9221eyd3OXAZgV;
import oOOO0O0O.oOOO0OOo.DxDJysLV5r;

public class AssumptionViolatedException extends RuntimeException implements DxDJysLV5r {
    private static final long serialVersionUID = 2;
    private final String fAssumption;
    private final C9221eyd3OXAZgV fMatcher;
    private final Object fValue;
    private final boolean fValueMatcher;

    @Deprecated
    public AssumptionViolatedException(String str, boolean z, Object obj, C9221eyd3OXAZgV eyd3oxazgv) {
        this.fAssumption = str;
        this.fValue = obj;
        this.fMatcher = eyd3oxazgv;
        this.fValueMatcher = z;
        if (obj instanceof Throwable) {
            initCause((Throwable) obj);
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        ObjectOutputStream.PutField putFields = objectOutputStream.putFields();
        putFields.put("fAssumption", this.fAssumption);
        putFields.put("fValueMatcher", this.fValueMatcher);
        putFields.put("fMatcher", SerializableMatcherDescription.asSerializableMatcher(this.fMatcher));
        putFields.put("fValue", SerializableValueDescription.asSerializableValue(this.fValue));
        objectOutputStream.writeFields();
    }

    public void describeTo(C9220Wja3o2vx62 wja3o2vx62) {
        String str = this.fAssumption;
        if (str != null) {
            ((BsUTWEAMAI) wja3o2vx62).Wja3o2vx62(str);
        }
        if (this.fValueMatcher) {
            if (this.fAssumption != null) {
                ((BsUTWEAMAI) wja3o2vx62).Wja3o2vx62(": ");
            }
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) wja3o2vx62;
            bsUTWEAMAI.Wja3o2vx62("got: ");
            bsUTWEAMAI.eyd3OXAZgV(this.fValue);
            if (this.fMatcher != null) {
                bsUTWEAMAI.Wja3o2vx62(", expected: ");
                this.fMatcher.describeTo(bsUTWEAMAI);
            }
        }
    }

    public String getMessage() {
        return BsUTWEAMAI.R7N8DF4OVS(this);
    }

    @Deprecated
    public AssumptionViolatedException(Object obj, C9221eyd3OXAZgV eyd3oxazgv) {
        this((String) null, true, obj, eyd3oxazgv);
    }

    @Deprecated
    public AssumptionViolatedException(String str, Object obj, C9221eyd3OXAZgV eyd3oxazgv) {
        this(str, true, obj, eyd3oxazgv);
    }

    @Deprecated
    public AssumptionViolatedException(String str) {
        this(str, false, (Object) null, (C9221eyd3OXAZgV) null);
    }

    @Deprecated
    public AssumptionViolatedException(String str, Throwable th) {
        this(str, false, (Object) null, (C9221eyd3OXAZgV) null);
        initCause(th);
    }
}
