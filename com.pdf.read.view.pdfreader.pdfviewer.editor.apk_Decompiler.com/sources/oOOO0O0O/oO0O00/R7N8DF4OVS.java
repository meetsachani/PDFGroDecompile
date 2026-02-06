package oOOO0O0O.oO0O00;

import io.ktor.client.engine.UtilsKt$attachToUserJob$2;
import io.ktor.client.engine.UtilsKt$attachToUserJob$cleanupHandler$1;
import io.ktor.client.engine.Wja3o2vx62;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8366OooOo00;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public abstract class R7N8DF4OVS {
    @NotNull
    private static final C8366OooOo00 CALL_COROUTINE = new C8366OooOo00("call-context");
    @NotNull
    private static final C7721HISPj7KHQ7 CLIENT_CONFIG = new C7721HISPj7KHQ7("client-config");

    public static final C9869SJowARcXwM HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, C8395OoooOoO ooooOoO, C9872eyd3OXAZgV eyd3oxazgv) {
        C8397Ooooo00 ooooo00 = new C8397Ooooo00(ooooOoO);
        C9869SJowARcXwM plus = ((Wja3o2vx62) hISPj7KHQ7).getCoroutineContext().plus(ooooo00).plus(CALL_COROUTINE);
        C8395OoooOoO ooooOoO2 = (C8395OoooOoO) eyd3oxazgv.getContext().get(C8362OooOOo0.o0000OO);
        if (ooooOoO2 != null) {
            ooooo00.Oooo000(new UtilsKt$attachToUserJob$2(HISPj7KHQ7.OooOo00(ooooOoO2, true, new UtilsKt$attachToUserJob$cleanupHandler$1(ooooo00), 2)));
        }
        return plus;
    }

    public static final C7721HISPj7KHQ7 Wja3o2vx62() {
        return CLIENT_CONFIG;
    }
}
