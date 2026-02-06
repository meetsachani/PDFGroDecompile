package com.bykv.vk.openvk.preload.geckox.d;

import android.net.Uri;
import android.util.Pair;
import com.bykv.vk.openvk.preload.b.k;
import com.bykv.vk.openvk.preload.geckox.b.a;
import com.bykv.vk.openvk.preload.geckox.b.b;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.util.List;

public class g extends k<UpdatePackage, Pair<Uri, UpdatePackage>> {
    private int d = 0;

    public final boolean a(Throwable th) {
        GeckoLogger.w("gecko-debug-tag", "full update failed and retry", th);
        if (this.d >= ((UpdatePackage) g()).getFullPackage().getUrlList().size()) {
            return false;
        }
        if ((th instanceof a) || (th instanceof b)) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ Object a() {
        UpdatePackage updatePackage = (UpdatePackage) g();
        List<String> urlList = updatePackage.getFullPackage().getUrlList();
        int i = this.d;
        this.d = i + 1;
        return new Pair(Uri.parse(urlList.get(i)), updatePackage);
    }
}
