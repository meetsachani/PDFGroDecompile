package oOOO0O0O.oO0OO0oO;

import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00oO0.C9893OooO00o;
import org.jetbrains.annotations.NotNull;

public final class SJowARcXwM extends C9893OooO00o {
    final /* synthetic */ Runnable $command;
    final /* synthetic */ Runnable $fail;

    public SJowARcXwM(Runnable runnable, Runnable runnable2) {
        this.$command = runnable;
        this.$fail = runnable2;
    }

    public int compareTo(@NotNull Object obj) {
        C8255OooO0o0.OooOOO0(obj, "other");
        if (!(obj instanceof C9893OooO00o)) {
            return 0;
        }
        return C8255OooO0o0.OooOOo(((C9893OooO00o) obj).getPriority(), getPriority());
    }

    public int getPriority() {
        return ((C9893OooO00o) this.$command).getPriority();
    }

    public void run() {
        VungleThreadPoolExecutor.Companion.wrapRunnableWithFail(this.$command, this.$fail);
    }
}
