package io.ktor.client.plugins.cache.storage;

import io.ktor.http.SJowARcXwM;
import io.ktor.util.collections.HISPj7KHQ7;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import oOOO0O0O.oO0O00oo.C7696HISPj7KHQ7;
import oOOO0O0O.oO0O00oo.C7697Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public final class BsUTWEAMAI implements C7696HISPj7KHQ7 {
    @NotNull
    private final HISPj7KHQ7 store = new HISPj7KHQ7();

    public final Unit HISPj7KHQ7(SJowARcXwM sJowARcXwM, C7697Wja3o2vx62 wja3o2vx62) {
        Set set = (Set) this.store.HISPj7KHQ7(UnlimitedStorage$store$cache$1.INSTANCE, sJowARcXwM);
        if (!set.add(wja3o2vx62)) {
            set.remove(wja3o2vx62);
            set.add(wja3o2vx62);
        }
        return Unit.INSTANCE;
    }

    public final Object Wja3o2vx62(SJowARcXwM sJowARcXwM) {
        Set set = (Set) this.store.get(sJowARcXwM);
        return set == null ? EmptySet.INSTANCE : set;
    }
}
