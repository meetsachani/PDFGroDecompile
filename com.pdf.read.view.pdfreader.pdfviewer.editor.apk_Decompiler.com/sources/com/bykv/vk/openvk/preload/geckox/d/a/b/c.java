package com.bykv.vk.openvk.preload.geckox.d.a.b;

import android.net.Uri;
import android.util.Pair;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.b;
import com.bykv.vk.openvk.preload.geckox.buffer.a;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.io.File;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class c extends d<Pair<Uri, UpdatePackage>, Pair<a, UpdatePackage>> {
    private b d;
    private File e;

    public final void a(Object... objArr) {
        super.a(objArr);
        this.d = objArr[0];
        this.e = objArr[1];
    }

    /* access modifiers changed from: private */
    public Object a(com.bykv.vk.openvk.preload.b.b<Pair<a, UpdatePackage>> bVar, Pair<Uri, UpdatePackage> pair) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", "start download patch single file, channel:", ((UpdatePackage) pair.second).getChannel());
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        String uri = ((Uri) pair.first).toString();
        long length = updatePackage.getPatch().getLength();
        File file = this.e;
        StringBuilder sb = new StringBuilder();
        sb.append(updatePackage.getAccessKey());
        String str = File.separator;
        sb.append(str);
        sb.append(updatePackage.getChannel());
        sb.append(str);
        sb.append(updatePackage.getVersion());
        sb.append("--updating");
        File file2 = new File(file, sb.toString());
        file2.mkdirs();
        File file3 = new File(file2, "patch.tmp");
        this.d.a();
        a a = com.bykv.vk.openvk.preload.geckox.buffer.a.a.a(file3, length);
        try {
            this.d.i().downloadFile(uri, length, new BufferOutputStream(a));
            try {
                return bVar.a(new Pair(a, updatePackage));
            } finally {
                a.e();
            }
        } catch (Throwable th) {
            a.e();
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("download patch single file failed, url:", uri, ", channel:");
            OooOOO0.append(updatePackage.getChannel());
            OooOOO0.append(", pkg id:");
            OooOOO0.append(updatePackage.getPatch().getId());
            OooOOO0.append(", caused by:");
            OooOOO0.append(th.getMessage());
            throw new com.bykv.vk.openvk.preload.geckox.b.a(OooOOO0.toString(), th);
        }
    }
}
