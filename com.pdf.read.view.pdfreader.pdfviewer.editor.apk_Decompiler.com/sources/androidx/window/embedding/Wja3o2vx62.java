package androidx.window.embedding;

import android.content.Context;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00o0O0.SJowARcXwM;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 {
    public static final /* synthetic */ Wja3o2vx62 HISPj7KHQ7 = new Object();
    private static Function1<? super SJowARcXwM, ? extends SJowARcXwM> decorator = EmbeddingBackend$Companion$decorator$1.INSTANCE;

    public static SJowARcXwM HISPj7KHQ7(Context context) {
        Function1<? super SJowARcXwM, ? extends SJowARcXwM> function1 = decorator;
        if (DxDJysLV5r.globalInstance == null) {
            ReentrantLock DxDJysLV5r = DxDJysLV5r.globalLock;
            DxDJysLV5r.lock();
            try {
                if (DxDJysLV5r.globalInstance == null) {
                    Context applicationContext = context.getApplicationContext();
                    C8255OooO0o0.OooOO0o(applicationContext, "applicationContext");
                    DxDJysLV5r.globalInstance = new DxDJysLV5r(applicationContext, C3607eyd3OXAZgV.Oooo00O(applicationContext));
                }
                Unit unit = Unit.INSTANCE;
                DxDJysLV5r.unlock();
            } catch (Throwable th) {
                DxDJysLV5r.unlock();
                throw th;
            }
        }
        DxDJysLV5r eyd3OXAZgV = DxDJysLV5r.globalInstance;
        C8255OooO0o0.OooOO0(eyd3OXAZgV);
        return (SJowARcXwM) function1.invoke(eyd3OXAZgV);
    }
}
