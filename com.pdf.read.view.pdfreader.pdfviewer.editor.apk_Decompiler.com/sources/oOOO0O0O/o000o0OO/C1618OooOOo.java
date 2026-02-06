package oOOO0O0O.o000o0OO;

import androidx.datastore.core.R7N8DF4OVS;
import com.ironsource.m5;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;

/* renamed from: oOOO0O0O.o000o0OO.OooOOo  reason: case insensitive filesystem */
public final class C1618OooOOo implements C9868R7N8DF4OVS {
    private static final String NESTED_UPDATE_ERROR_MESSAGE = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";
    private final R7N8DF4OVS instance;
    private final C1618OooOOo parent;

    public C1618OooOOo(C1618OooOOo oooOOo, R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, m5.p);
        this.parent = oooOOo;
        this.instance = r7n8df4ovs;
    }

    public final void HISPj7KHQ7(C1625cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "candidate");
        if (this.instance != cwbn6pumkk) {
            C1618OooOOo oooOOo = this.parent;
            if (oooOOo != null) {
                oooOOo.HISPj7KHQ7(cwbn6pumkk);
                return;
            }
            return;
        }
        throw new IllegalStateException(NESTED_UPDATE_ERROR_MESSAGE.toString());
    }

    public final Object fold(Object obj, Function2 function2) {
        return HISPj7KHQ7.OooOOO0(this, obj, function2);
    }

    public final C9868R7N8DF4OVS get(C9871cWbN6pumKk cwbn6pumkk) {
        return HISPj7KHQ7.OooOOO(this, cwbn6pumkk);
    }

    public final C9871cWbN6pumKk getKey() {
        return C1619OooOOo0.o0000OO0;
    }

    public final C9869SJowARcXwM minusKey(C9871cWbN6pumKk cwbn6pumkk) {
        return HISPj7KHQ7.OooOo0O(this, cwbn6pumkk);
    }

    public final C9869SJowARcXwM plus(C9869SJowARcXwM sJowARcXwM) {
        return HISPj7KHQ7.OooOo0o(sJowARcXwM, this);
    }
}
