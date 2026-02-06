package oOOO0O0O.o0O0o0oO;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.ArrayList;
import oOOO0O0O.o0O0o0O.C3827OyIbF7L6XB;
import oOOO0O0O.o0O0o0O.C3828R7N8DF4OVS;
import oOOO0O0O.o0O0o0O.C3829SJowARcXwM;
import oOOO0O0O.o0O0o0OO.C3835HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0O0o0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3860HISPj7KHQ7 extends C3863cWbN6pumKk {
    private final String a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C3860HISPj7KHQ7(C3829SJowARcXwM sJowARcXwM, String str) {
        super(sJowARcXwM);
        C3828R7N8DF4OVS r7n8df4ovs = C3828R7N8DF4OVS.HISPj7KHQ7;
        if (str != null) {
            this.a = str;
            return;
        }
        throw new NullPointerException(SDKConstants.PARAM_ACCESS_TOKEN);
    }

    public final void cWbN6pumKk(ArrayList arrayList) {
        String str = this.a;
        int i = C3827OyIbF7L6XB.HISPj7KHQ7;
        if (str != null) {
            arrayList.add(new C3835HISPj7KHQ7("Authorization", "Bearer ".concat(str)));
            return;
        }
        throw new NullPointerException(SDKConstants.PARAM_ACCESS_TOKEN);
    }
}
