package oOOO0O0O.o00OoO;

import java.util.concurrent.Executor;

/* renamed from: oOOO0O0O.o00OoO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2376DxDJysLV5r {
    private final Executor mBackgroundThreadExecutor;
    private final C2394OooOOo mDiffCallback;
    private final Executor mMainThreadExecutor;

    public C2376DxDJysLV5r(Executor executor, Executor executor2, C2394OooOOo oooOOo) {
        this.mMainThreadExecutor = executor;
        this.mBackgroundThreadExecutor = executor2;
        this.mDiffCallback = oooOOo;
    }

    public final Executor HISPj7KHQ7() {
        return this.mBackgroundThreadExecutor;
    }

    public final C2394OooOOo Wja3o2vx62() {
        return this.mDiffCallback;
    }

    public final Executor eyd3OXAZgV() {
        return this.mMainThreadExecutor;
    }
}
