package com.inmobi.media;

import com.inmobi.ads.rendering.InMobiAdActivity;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Na extends Lambda implements Function2 {
    public static final Na a = new Na();

    public Na() {
        super(2);
    }

    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        Map map = (Map) obj2;
        C8255OooO0o0.OooOOO0(str, "trackerName");
        C8255OooO0o0.OooOOO0(map, "macros");
        Ya ya = InMobiAdActivity.l;
        if (ya != null) {
            ya.a(str, map);
        }
        return Unit.INSTANCE;
    }
}
