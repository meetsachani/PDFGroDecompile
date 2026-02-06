package com.bykv.vk.openvk.preload.geckox.d.a.a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.buffer.a;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class b extends d<Pair<Uri, UpdatePackage>, Pair<a, UpdatePackage>> {
    private com.bykv.vk.openvk.preload.geckox.b d;
    private File e;

    public static String a(UpdatePackage updatePackage, String str) {
        if (!TextUtils.isEmpty(str)) {
            int lastIndexOf = str.lastIndexOf(RemoteSettings.FORWARD_SLASH_STRING);
            if (lastIndexOf != -1) {
                String substring = str.substring(lastIndexOf + 1);
                if (!TextUtils.isEmpty(substring)) {
                    return substring;
                }
                throw new RuntimeException("url path illegal, url:".concat(str));
            }
            throw new RuntimeException("url path illegal, url:".concat(str));
        }
        throw new RuntimeException("url empty, channel:" + updatePackage.getChannel());
    }

    public final void a(Object... objArr) {
        super.a(objArr);
        this.d = objArr[0];
        this.e = objArr[1];
    }

    /* access modifiers changed from: private */
    public Object a(com.bykv.vk.openvk.preload.b.b<Pair<a, UpdatePackage>> bVar, Pair<Uri, UpdatePackage> pair) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", "start download full single file channel:", ((UpdatePackage) pair.second).getChannel());
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        String uri = ((Uri) pair.first).toString();
        long length = updatePackage.getFullPackage().getLength();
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
        File file3 = new File(file2, "res" + str + a(updatePackage, uri));
        this.d.a();
        a a = com.bykv.vk.openvk.preload.geckox.buffer.a.a.a(file3, length);
        try {
            this.d.i().downloadFile(uri, length, new BufferOutputStream(a));
            try {
                Object a2 = bVar.a(new Pair(a, updatePackage));
                try {
                    a.e();
                } catch (Exception e2) {
                    GeckoLogger.w("gecko-debug-tag", "DownloadFullSingleFile-release:", e2);
                }
                return a2;
            } catch (Exception e3) {
                throw e3;
            } catch (Throwable th) {
                try {
                    a.e();
                } catch (Exception e4) {
                    GeckoLogger.w("gecko-debug-tag", "DownloadFullSingleFile-release:", e4);
                }
                throw th;
            }
        } catch (Throwable th2) {
            a.e();
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("download full single file failed! url:", uri, ", channel:");
            OooOOO0.append(updatePackage.getChannel());
            OooOOO0.append(", pkg id:");
            OooOOO0.append(updatePackage.getFullPackage().getId());
            OooOOO0.append(", caused by:");
            OooOOO0.append(th2.getMessage());
            throw new com.bykv.vk.openvk.preload.geckox.b.a(OooOOO0.toString(), th2);
        }
    }
}
