package oOOO0O0O.oO0OO0oO;

import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class R7N8DF4OVS implements C7768HISPj7KHQ7 {
    @NotNull
    public static final BsUTWEAMAI Companion = new BsUTWEAMAI((C8263OyIbF7L6XB) null);
    private static final int IO_KEEP_ALIVE_TIME_SECONDS = 5;
    private static final int JOBS_KEEP_ALIVE_TIME_SECONDS = 5;
    private static final int SINGLE_CORE_POOL_SIZE = 1;
    private static final int VUNGLE_KEEP_ALIVE_TIME_SECONDS = 10;
    @NotNull
    private VungleThreadPoolExecutor API_EXECUTOR;
    @NotNull
    private VungleThreadPoolExecutor BACKGROUND_EXECUTOR;
    @NotNull
    private VungleThreadPoolExecutor DOWNLOADER_EXECUTOR;
    @NotNull
    private VungleThreadPoolExecutor IO_EXECUTOR;
    @NotNull
    private VungleThreadPoolExecutor JOB_EXECUTOR;
    @NotNull
    private VungleThreadPoolExecutor LOGGER_EXECUTOR;
    private final int NUMBER_OF_CORES;
    @NotNull
    private VungleThreadPoolExecutor OFFLOAD_EXECUTOR;
    @NotNull
    private VungleThreadPoolExecutor UA_EXECUTOR;

    public R7N8DF4OVS() {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.NUMBER_OF_CORES = availableProcessors;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.JOB_EXECUTOR = new VungleThreadPoolExecutor(availableProcessors, availableProcessors, 5, timeUnit, new LinkedBlockingQueue(), new DxDJysLV5r("vng_jr"));
        TimeUnit timeUnit2 = timeUnit;
        this.IO_EXECUTOR = new VungleThreadPoolExecutor(1, 1, 5, timeUnit2, new LinkedBlockingQueue(), new DxDJysLV5r("vng_io"));
        this.API_EXECUTOR = new VungleThreadPoolExecutor(1, 1, 10, timeUnit2, new LinkedBlockingQueue(), new DxDJysLV5r("vng_api"));
        this.LOGGER_EXECUTOR = new VungleThreadPoolExecutor(1, 1, 10, timeUnit2, new LinkedBlockingQueue(), new DxDJysLV5r("vng_logger"));
        this.BACKGROUND_EXECUTOR = new VungleThreadPoolExecutor(1, 1, 10, timeUnit2, new LinkedBlockingQueue(), new DxDJysLV5r("vng_background"));
        this.UA_EXECUTOR = new VungleThreadPoolExecutor(1, 1, 10, timeUnit2, new LinkedBlockingQueue(), new DxDJysLV5r("vng_ua"));
        this.DOWNLOADER_EXECUTOR = new VungleThreadPoolExecutor(4, 4, 1, timeUnit2, new PriorityBlockingQueue(), new DxDJysLV5r("vng_down"));
        this.OFFLOAD_EXECUTOR = new VungleThreadPoolExecutor(1, 1, 10, timeUnit2, new LinkedBlockingQueue(), new DxDJysLV5r("vng_ol"));
    }

    @NotNull
    public VungleThreadPoolExecutor getApiExecutor() {
        return this.API_EXECUTOR;
    }

    @NotNull
    public VungleThreadPoolExecutor getBackgroundExecutor() {
        return this.BACKGROUND_EXECUTOR;
    }

    @NotNull
    public VungleThreadPoolExecutor getDownloaderExecutor() {
        return this.DOWNLOADER_EXECUTOR;
    }

    @NotNull
    public VungleThreadPoolExecutor getIoExecutor() {
        return this.IO_EXECUTOR;
    }

    @NotNull
    public VungleThreadPoolExecutor getJobExecutor() {
        return this.JOB_EXECUTOR;
    }

    @NotNull
    public VungleThreadPoolExecutor getLoggerExecutor() {
        return this.LOGGER_EXECUTOR;
    }

    @NotNull
    public VungleThreadPoolExecutor getOffloadExecutor() {
        return this.OFFLOAD_EXECUTOR;
    }

    @NotNull
    public VungleThreadPoolExecutor getUaExecutor() {
        return this.UA_EXECUTOR;
    }
}
