package com.google.firebase.inappmessaging.internal.injection.modules;

import androidx.annotation.NonNull;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.annotations.concurrent.Lightweight;
import com.google.firebase.inappmessaging.dagger.Module;
import com.google.firebase.inappmessaging.dagger.Provides;
import java.util.concurrent.Executor;

@Module
public class ExecutorsModule {
    private final Executor backgroundExecutor;
    private final Executor blockingExecutor;
    private final Executor lightWeightExecutor;

    public ExecutorsModule(@Lightweight @NonNull Executor executor, @Background @NonNull Executor executor2, @NonNull @Blocking Executor executor3) {
        this.lightWeightExecutor = executor;
        this.backgroundExecutor = executor2;
        this.blockingExecutor = executor3;
    }

    @Background
    @NonNull
    @Provides
    public Executor providesBackgroundExecutor() {
        return this.backgroundExecutor;
    }

    @NonNull
    @Blocking
    @Provides
    public Executor providesBlockingExecutor() {
        return this.blockingExecutor;
    }

    @Lightweight
    @NonNull
    @Provides
    public Executor providesLightWeightExecutor() {
        return this.lightWeightExecutor;
    }
}
