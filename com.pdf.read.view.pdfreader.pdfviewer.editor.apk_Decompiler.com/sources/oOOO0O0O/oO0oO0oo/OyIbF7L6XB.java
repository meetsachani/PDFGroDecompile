package oOOO0O0O.oO0OO0oO;

import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00oO0.C9893OooO00o;
import org.jetbrains.annotations.NotNull;

public final class OyIbF7L6XB implements OooO0O0 {
    final /* synthetic */ Runnable $command;
    final /* synthetic */ Runnable $fail;

    public OyIbF7L6XB(Runnable runnable, Runnable runnable2) {
        this.$command = runnable;
        this.$fail = runnable2;
    }

    public int compareTo(@NotNull Object obj) {
        C8255OooO0o0.OooOOO0(obj, "other");
        Runnable runnable = this.$command;
        if (runnable instanceof C9893OooO00o) {
            return ((C9893OooO00o) runnable).compareTo(obj);
        }
        return 0;
    }

    public void run() {
        VungleThreadPoolExecutor.Companion.wrapRunnableWithFail(this.$command, this.$fail);
    }
}
