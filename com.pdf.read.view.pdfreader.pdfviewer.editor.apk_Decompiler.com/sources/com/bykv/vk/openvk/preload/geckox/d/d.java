package com.bykv.vk.openvk.preload.geckox.d;

import android.util.Pair;
import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.utils.g;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class d extends com.bykv.vk.openvk.preload.b.d<List<String>, List<Pair<String, Long>>> {
    private File d;
    private String e;

    public final /* synthetic */ Object a(b bVar, Object obj) throws Throwable {
        List<String> list = (List) obj;
        GeckoLogger.d("gecko-debug-tag", "get local channel version:", list);
        File file = new File(this.d, this.e);
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            Long a = g.a(new File(file, str));
            arrayList.add(new Pair(str, Long.valueOf(a == null ? 0 : a.longValue())));
        }
        return bVar.a(arrayList);
    }

    public final void a(Object... objArr) {
        super.a(objArr);
        this.d = objArr[0];
        this.e = objArr[1];
    }
}
