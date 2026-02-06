package io.ktor.client.plugins.cache;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOOo00.HISPj7KHQ7;
import oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public abstract class eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private static final HISPj7KHQ7 LOGGER = DxDJysLV5r.HISPj7KHQ7("io.ktor.client.plugins.HttpCache");

    public static final HISPj7KHQ7 HISPj7KHQ7() {
        return LOGGER;
    }

    public static final Function1 Wja3o2vx62(C9935R7N8DF4OVS r7n8df4ovs, Function1 function1, Function1 function12) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "content");
        return new HttpCacheKt$mergedHeadersLookup$1(r7n8df4ovs, function1, function12);
    }
}
