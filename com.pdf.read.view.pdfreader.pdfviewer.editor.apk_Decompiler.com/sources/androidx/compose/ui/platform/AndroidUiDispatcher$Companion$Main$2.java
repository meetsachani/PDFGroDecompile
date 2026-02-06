package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class AndroidUiDispatcher$Companion$Main$2 extends Lambda implements Function0<C9869SJowARcXwM> {
    public static final AndroidUiDispatcher$Companion$Main$2 INSTANCE = new AndroidUiDispatcher$Companion$Main$2();

    public AndroidUiDispatcher$Companion$Main$2() {
        super(0);
    }

    public final C9869SJowARcXwM invoke() {
        Choreographer choreographer;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            choreographer = Choreographer.getInstance();
        } else {
            int i = C8374OooOooO.HISPj7KHQ7;
            choreographer = (Choreographer) HISPj7KHQ7.OyIbF7L6XB(C8562OooO0oo.HISPj7KHQ7, new AndroidUiDispatcher$Companion$Main$2$dispatcher$1((C9872eyd3OXAZgV<? super AndroidUiDispatcher$Companion$Main$2$dispatcher$1>) null));
        }
        C8255OooO0o0.OooOO0o(choreographer, "if (isMainThread()) Chor…eographer.getInstance() }");
        Handler createAsync = Handler.createAsync(Looper.getMainLooper());
        C8255OooO0o0.OooOO0o(createAsync, "createAsync(Looper.getMainLooper())");
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(choreographer, createAsync);
        return cwbn6pumkk.plus(cwbn6pumkk.o0000oO());
    }
}
