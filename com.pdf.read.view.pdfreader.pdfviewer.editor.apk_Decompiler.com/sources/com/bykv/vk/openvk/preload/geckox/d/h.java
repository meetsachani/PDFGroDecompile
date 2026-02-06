package com.bykv.vk.openvk.preload.geckox.d;

import android.net.Uri;
import android.util.Pair;
import com.bykv.vk.openvk.preload.b.k;
import com.bykv.vk.openvk.preload.geckox.b.a;
import com.bykv.vk.openvk.preload.geckox.b.b;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.util.List;

public class h extends k<UpdatePackage, Pair<Uri, UpdatePackage>> {
    private int d = 0;

    public final boolean a(Throwable th) {
        GeckoLogger.w("gecko-debug-tag", "patch update failed", th);
        if (this.d >= ((UpdatePackage) g()).getPatch().getUrlList().size()) {
            return false;
        }
        if ((th instanceof a) || (th instanceof b)) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ Object a() {
        UpdatePackage updatePackage = (UpdatePackage) g();
        List<String> urlList = updatePackage.getPatch().getUrlList();
        int i = this.d;
        this.d = i + 1;
        return new Pair(Uri.parse(urlList.get(i)), updatePackage);
    }
}
