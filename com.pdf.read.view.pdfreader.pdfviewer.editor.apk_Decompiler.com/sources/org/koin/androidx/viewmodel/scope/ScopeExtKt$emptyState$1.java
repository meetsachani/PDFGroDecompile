package org.koin.androidx.viewmodel.scope;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class ScopeExtKt$emptyState$1 extends Lambda implements Function0<Bundle> {
    public static final ScopeExtKt$emptyState$1 INSTANCE = new ScopeExtKt$emptyState$1();

    public ScopeExtKt$emptyState$1() {
        super(0);
    }

    @NotNull
    public final Bundle invoke() {
        return new Bundle();
    }
}
