package androidx.lifecycle;

import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class MethodCallsLogger {
    private final Map<String, Integer> calledMethods = new HashMap();

    public boolean approveCall(String str, int i) {
        C8255OooO0o0.OooOOO0(str, "name");
        Integer num = this.calledMethods.get(str);
        boolean z = false;
        int intValue = num != null ? num.intValue() : 0;
        if ((intValue & i) != 0) {
            z = true;
        }
        this.calledMethods.put(str, Integer.valueOf(i | intValue));
        return !z;
    }
}
