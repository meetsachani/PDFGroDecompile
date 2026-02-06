package androidx.work;

import android.net.Network;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.o00o0Oo0.C2836OooOOOO;
import oOOO0O0O.o00o0Oo0.C2840OooOOoo;
import oOOO0O0O.o00o0Oo0.C2841OooOo0;
import oOOO0O0O.o00o0Oo0.C2842OooOo00;
import oOOO0O0O.o00o0Oo0.C2843OyIbF7L6XB;
import oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk;
import oOOO0O0O.o00o0oOO.C2930OooOOO;
import oOOO0O0O.o00o0oOO.C2931OooOOO0;
import oOOO0O0O.o00o0oo0.C2950HISPj7KHQ7;

public final class WorkerParameters {
    private Executor mBackgroundExecutor;
    private C2843OyIbF7L6XB mForegroundUpdater;
    private int mGeneration;
    private UUID mId;
    private C2847cWbN6pumKk mInputData;
    private C2836OooOOOO mProgressUpdater;
    private int mRunAttemptCount;
    private C2841OooOo0 mRuntimeExtras;
    private Set<String> mTags;
    private C2950HISPj7KHQ7 mWorkTaskExecutor;
    private C2842OooOo00 mWorkerFactory;

    public WorkerParameters(UUID uuid, C2847cWbN6pumKk cwbn6pumkk, Collection collection, C2841OooOo0 oooOo0, int i, int i2, ExecutorService executorService, C2950HISPj7KHQ7 hISPj7KHQ7, C2840OooOOoo oooOOoo, C2930OooOOO oooOOO, C2931OooOOO0 oooOOO0) {
        this.mId = uuid;
        this.mInputData = cwbn6pumkk;
        this.mTags = new HashSet(collection);
        this.mRuntimeExtras = oooOo0;
        this.mRunAttemptCount = i;
        this.mGeneration = i2;
        this.mBackgroundExecutor = executorService;
        this.mWorkTaskExecutor = hISPj7KHQ7;
        this.mWorkerFactory = oooOOoo;
        this.mProgressUpdater = oooOOO;
        this.mForegroundUpdater = oooOOO0;
    }

    public final Network BsUTWEAMAI() {
        return this.mRuntimeExtras.eyd3OXAZgV;
    }

    public final C2847cWbN6pumKk DxDJysLV5r() {
        return this.mInputData;
    }

    public final Executor HISPj7KHQ7() {
        return this.mBackgroundExecutor;
    }

    public final List OooO00o() {
        return this.mRuntimeExtras.HISPj7KHQ7;
    }

    public final List OooO0O0() {
        return this.mRuntimeExtras.Wja3o2vx62;
    }

    public final C2842OooOo00 OooO0OO() {
        return this.mWorkerFactory;
    }

    public final C2950HISPj7KHQ7 OyIbF7L6XB() {
        return this.mWorkTaskExecutor;
    }

    public final C2836OooOOOO R7N8DF4OVS() {
        return this.mProgressUpdater;
    }

    public final Set SJowARcXwM() {
        return this.mTags;
    }

    public final C2843OyIbF7L6XB Wja3o2vx62() {
        return this.mForegroundUpdater;
    }

    public final int cWbN6pumKk() {
        return this.mRunAttemptCount;
    }

    public final UUID eyd3OXAZgV() {
        return this.mId;
    }
}
