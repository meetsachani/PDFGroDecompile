package kotlinx.coroutines.sync;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final /* synthetic */ class MutexImpl$onLock$2 extends FunctionReferenceImpl implements Function3<Wja3o2vx62, Object, Object, Object> {
    public static final MutexImpl$onLock$2 INSTANCE = new MutexImpl$onLock$2();

    public MutexImpl$onLock$2() {
        super(3, Wja3o2vx62.class, "onLockProcessResult", "onLockProcessResult(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Nullable
    public final Object invoke(@NotNull Wja3o2vx62 wja3o2vx62, @Nullable Object obj, @Nullable Object obj2) {
        wja3o2vx62.getClass();
        if (!C8255OooO0o0.OooO0o(obj2, C8596eyd3OXAZgV.ON_LOCK_ALREADY_LOCKED_BY_OWNER)) {
            return wja3o2vx62;
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }
}
