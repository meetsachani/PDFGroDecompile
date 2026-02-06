package com.inmobi.commons.core.configs;

import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.media.C6022tb;
import com.inmobi.media.C6036ub;
import com.inmobi.media.C6045v6;
import com.inmobi.media.Q6;
import com.inmobi.media.Rb;
import com.inmobi.media.Sb;
import com.inmobi.media.Tb;
import com.inmobi.media.U5;
import com.inmobi.media.Ub;
import com.inmobi.media.Vb;

public final class f {
    public static U5 a() {
        Class<String> cls = String.class;
        Class<SignalsConfig.PublisherConfig> cls2 = SignalsConfig.PublisherConfig.class;
        return new U5().a(new C6036ub("carrierNames", SignalsConfig.NovatiqConfig.class), (C6022tb) new C6045v6(new Rb(), cls)).a(new C6036ub("control", SignalsConfig.SessionConfig.class), (C6022tb) new C6045v6(new Sb(), Integer.TYPE)).a(new C6036ub("generalKeys", cls2), (C6022tb) new Q6(new Tb(), cls)).a(new C6036ub("adSpecificKeys", cls2), (C6022tb) new Q6(new Ub(), cls)).a(new C6036ub("versionList", SignalsConfig.Purchases.class), (C6022tb) new C6045v6(new Vb(), cls));
    }
}
