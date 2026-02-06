package oOOO0O0O.oO0O0oO;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7726Wja3o2vx62 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater current$FU = AtomicReferenceFieldUpdater.newUpdater(C7726Wja3o2vx62.class, Object.class, "current");
    @NotNull
    private volatile /* synthetic */ Object current = HISPj7KHQ7.BsUTWEAMAI();

    public final Object HISPj7KHQ7(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "key");
        return ((Map) this.current).get(obj);
    }
}
