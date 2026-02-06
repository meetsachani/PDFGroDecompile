package oOOO0O0O.oO0OO0oO;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class DxDJysLV5r implements ThreadFactory {
    @NotNull
    private final AtomicInteger atomicInteger = new AtomicInteger(0);
    @NotNull
    private final String name;
    private final ThreadFactory threadFactory = Executors.defaultThreadFactory();

    public DxDJysLV5r(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        this.name = str;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public Thread newThread(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, CampaignEx.JSON_KEY_AD_R);
        Thread newThread = this.threadFactory.newThread(runnable);
        newThread.setName(this.name + "-th-" + this.atomicInteger.incrementAndGet());
        return newThread;
    }
}
