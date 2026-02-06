package com.bykv.vk.openvk.preload.geckox.d.a.b;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.b;
import com.bykv.vk.openvk.preload.geckox.buffer.a;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.utils.BsPatch;
import java.io.File;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class d extends com.bykv.vk.openvk.preload.b.d<Pair<a, UpdatePackage>, Pair<a, UpdatePackage>> {
    private b d;

    public final void a(Object... objArr) {
        super.a(objArr);
        this.d = objArr[0];
    }

    /* access modifiers changed from: private */
    public Object a(com.bykv.vk.openvk.preload.b.b<Pair<a, UpdatePackage>> bVar, Pair<a, UpdatePackage> pair) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", "start merge patch single file, channel:", ((UpdatePackage) pair.second).getChannel());
        a aVar = (a) pair.first;
        File f = aVar.f();
        aVar.a();
        aVar.e();
        File parentFile = f.getParentFile().getParentFile();
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        StringBuilder sb = new StringBuilder();
        sb.append(updatePackage.getLocalVersion());
        String str = File.separator;
        File file = new File(parentFile, C2371HISPj7KHQ7.OooO0oO(sb, str, "res"));
        File[] listFiles = file.listFiles();
        if (listFiles == null || listFiles.length == 0) {
            throw new RuntimeException("can not found old full single file,:" + file.getAbsolutePath());
        }
        File file2 = listFiles[0];
        File parentFile2 = f.getParentFile();
        File file3 = new File(parentFile2, "res" + str + com.bykv.vk.openvk.preload.geckox.d.a.a.b.a(updatePackage, updatePackage.getFullPackage().getUrlList().get(0)));
        com.bykv.vk.openvk.preload.geckox.utils.b.a(file3);
        try {
            BsPatch.a(file2, f, file3.getParentFile(), file3.getName());
            com.bykv.vk.openvk.preload.geckox.utils.b.a(f);
            this.d.a();
            a a = com.bykv.vk.openvk.preload.geckox.buffer.a.a.a(file3, file3.length());
            try {
                return bVar.a(new Pair(a, updatePackage));
            } finally {
                a.e();
            }
        } catch (Exception e) {
            throw new RuntimeException("merge patch single file failed, channel：" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getPatch().getId() + ", caused by:" + e.getMessage(), e);
        } catch (Throwable th) {
            com.bykv.vk.openvk.preload.geckox.utils.b.a(f);
            throw th;
        }
    }
}
