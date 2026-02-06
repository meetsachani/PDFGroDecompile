package com.inmobi.commons.core.configs;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C6010t;
import com.inmobi.media.C6022tb;
import com.inmobi.media.C6024u;
import com.inmobi.media.C6036ub;
import com.inmobi.media.C6038v;
import com.inmobi.media.C6045v6;
import com.inmobi.media.Q6;
import com.inmobi.media.U5;

public final class b {
    public static U5 a() {
        Class<String> cls = String.class;
        return new U5().a(new C6036ub("cache", AdConfig.class), (C6022tb) new Q6(new a(), AdConfig.CacheConfig.class)).a(new C6036ub("allowedContentType", AdConfig.VastVideoConfig.class), (C6022tb) new C6045v6(new C6010t(), cls)).a(new C6036ub("gestures", AdConfig.RenderingConfig.class), (C6022tb) new C6045v6(new C6024u(), Integer.TYPE)).a(new C6036ub("skipFields", AdConfig.ContextualDataConfig.class), (C6022tb) new C6045v6(new C6038v(), cls));
    }
}
