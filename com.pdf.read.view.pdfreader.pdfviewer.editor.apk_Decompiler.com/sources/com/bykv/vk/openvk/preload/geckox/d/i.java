package com.bykv.vk.openvk.preload.geckox.d;

import android.util.Pair;
import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;

public class i extends d<Pair<String, Long>, Pair<String, Long>> {
    public final /* synthetic */ Object a(b bVar, Object obj) throws Throwable {
        Pair pair = (Pair) obj;
        GeckoLogger.d("gecko-debug-tag", "update success:", pair);
        return bVar.a(pair);
    }
}
