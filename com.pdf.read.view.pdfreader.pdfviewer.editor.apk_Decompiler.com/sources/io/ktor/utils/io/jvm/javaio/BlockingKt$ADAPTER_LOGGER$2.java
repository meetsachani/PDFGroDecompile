package io.ktor.utils.io.jvm.javaio;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oOOOOo00.HISPj7KHQ7;
import oOOO0O0O.oOOOOo00.Wja3o2vx62;
import oOOO0O0O.oOOOOo0O.eyd3OXAZgV;

final class BlockingKt$ADAPTER_LOGGER$2 extends Lambda implements Function0<HISPj7KHQ7> {
    public static final BlockingKt$ADAPTER_LOGGER$2 INSTANCE = new BlockingKt$ADAPTER_LOGGER$2();

    public BlockingKt$ADAPTER_LOGGER$2() {
        super(0);
    }

    public final HISPj7KHQ7 invoke() {
        Class HISPj7KHQ7;
        int i = Wja3o2vx62.HISPj7KHQ7;
        Class<Wja3o2vx62> cls = Wja3o2vx62.class;
        HISPj7KHQ7 DxDJysLV5r = Wja3o2vx62.DxDJysLV5r(cls.getName());
        if (Wja3o2vx62.DxDJysLV5r && (HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7()) != null && (!HISPj7KHQ7.isAssignableFrom(cls))) {
            String name = DxDJysLV5r.getName();
            String name2 = HISPj7KHQ7.getName();
            eyd3OXAZgV.Wja3o2vx62("Detected logger name mismatch. Given name: \"" + name + "\"; computed name: \"" + name2 + "\".");
            eyd3OXAZgV.Wja3o2vx62("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return DxDJysLV5r;
    }
}
