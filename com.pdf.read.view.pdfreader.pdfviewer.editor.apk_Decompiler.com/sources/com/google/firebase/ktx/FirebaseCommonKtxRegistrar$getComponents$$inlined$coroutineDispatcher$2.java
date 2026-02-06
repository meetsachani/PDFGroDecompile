package com.google.firebase.ktx;

import com.google.firebase.annotations.concurrent.Lightweight;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Qualified;
import java.util.concurrent.Executor;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$2<T> implements ComponentFactory {
    public static final FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$2<T> INSTANCE = new FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$2<>();

    public final eyd3OXAZgV create(ComponentContainer componentContainer) {
        Object obj = componentContainer.get(Qualified.qualified(Lightweight.class, Executor.class));
        C8255OooO0o0.OooOO0o(obj, "c.get(Qualified.qualifie…a, Executor::class.java))");
        return DxDJysLV5r.OooO0o((Executor) obj);
    }
}
