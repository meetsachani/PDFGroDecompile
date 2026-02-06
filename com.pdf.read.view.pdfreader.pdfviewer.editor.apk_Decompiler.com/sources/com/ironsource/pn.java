package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

public final class pn {
    public final void a(@Nullable Map<String, String> map, boolean z) {
        if (z && TextUtils.isEmpty(p.j().n()) && map != null && !map.isEmpty()) {
            for (String next : map.keySet()) {
                if (IronSourceUtils.doesClassExist(next)) {
                    String str = map.get(next);
                    if (!TextUtils.isEmpty(str)) {
                        next = str;
                    }
                    p.j().setMediationType(next);
                    return;
                }
            }
        }
    }
}
