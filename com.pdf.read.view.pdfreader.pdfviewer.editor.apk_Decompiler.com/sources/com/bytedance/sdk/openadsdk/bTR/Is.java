package com.bytedance.sdk.openadsdk.bTR;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bytedance.sdk.component.vDE.Is.Bm;
import com.bytedance.sdk.component.vDE.Is.Eq;
import com.bytedance.sdk.component.vDE.Is.PLq;
import com.bytedance.sdk.component.vDE.Is.VH;
import com.bytedance.sdk.component.vDE.Is.eAq;
import com.bytedance.sdk.component.vDE.Is.eV;
import com.bytedance.sdk.component.vDE.Is.rJU;
import com.bytedance.sdk.component.vDE.Is.vDE;
import com.bytedance.sdk.component.vDE.Is.vZ;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class Is implements INetWork {
    protected PLq Is;
    protected PLq vDE;

    public Is() {
        PLq.Is is = new PLq.Is();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.Is = is.Is(10, timeUnit).vDE(10, timeUnit).Eq(10, timeUnit).Is();
        this.vDE = new PLq.Is().Is(10, timeUnit).vDE(30, timeUnit).Eq(30, timeUnit).Is();
    }

    private Map<String, String> Is(rJU rju) {
        if (rju == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < rju.Is(); i++) {
            hashMap.put(rju.Is(i), rju.vDE(i));
        }
        return hashMap;
    }

    public Response doGet(String str) throws Exception {
        Bm vDE2 = this.Is.Is(new eAq.Is().Is().vDE(str).Is("gecko").vDE()).vDE();
        return new Response(Is(vDE2.bTR()), vDE2.Eq() == 200 ? vDE2.rJU().vDE() : null, vDE2.Eq(), vDE2.eV());
    }

    public Response doPost(String str, List<Pair<String, String>> list) throws Exception {
        eV.Is is = new eV.Is();
        if (list != null) {
            for (Pair next : list) {
                is.Is((String) next.first, (String) next.second);
            }
        }
        Bm vDE2 = this.Is.Is(new eAq.Is().vDE(str).Is((vZ) is.Is()).Is("gecko").vDE()).vDE();
        return new Response(Is(vDE2.bTR()), vDE2.Eq() == 200 ? vDE2.rJU().vDE() : null, vDE2.Eq(), vDE2.eV());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004d, code lost:
        r6 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0053, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0054, code lost:
        r2 = null;
        r7 = r9;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004d A[ExcHandler: all (th java.lang.Throwable), Splitter:B:1:0x0002] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void downloadFile(java.lang.String r6, long r7, com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream r9) throws java.lang.Exception {
        /*
            r5 = this;
            r7 = 0
            r8 = 0
            com.bytedance.sdk.component.vDE.Is.eAq$Is r0 = new com.bytedance.sdk.component.vDE.Is.eAq$Is     // Catch:{ Exception -> 0x0053, all -> 0x004d }
            r0.<init>()     // Catch:{ Exception -> 0x0053, all -> 0x004d }
            com.bytedance.sdk.component.vDE.Is.eAq$Is r0 = r0.Is()     // Catch:{ Exception -> 0x0053, all -> 0x004d }
            java.lang.String r1 = "gecko"
            com.bytedance.sdk.component.vDE.Is.eAq$Is r0 = r0.Is((java.lang.String) r1)     // Catch:{ Exception -> 0x0053, all -> 0x004d }
            com.bytedance.sdk.component.vDE.Is.eAq$Is r0 = r0.vDE(r6)     // Catch:{ Exception -> 0x0053, all -> 0x004d }
            com.bytedance.sdk.component.vDE.Is.eAq r0 = r0.vDE()     // Catch:{ Exception -> 0x0053, all -> 0x004d }
            com.bytedance.sdk.component.vDE.Is.PLq r1 = r5.vDE     // Catch:{ Exception -> 0x0053, all -> 0x004d }
            com.bytedance.sdk.component.vDE.Is.vDE r0 = r1.Is(r0)     // Catch:{ Exception -> 0x0053, all -> 0x004d }
            com.bytedance.sdk.component.vDE.Is.Bm r0 = r0.vDE()     // Catch:{ Exception -> 0x0053, all -> 0x004d }
            int r1 = r0.Eq()     // Catch:{ Exception -> 0x0053, all -> 0x004d }
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch:{ Exception -> 0x004f, all -> 0x004d }
            com.bytedance.sdk.component.vDE.Is.sWS r0 = r0.rJU()     // Catch:{ Exception -> 0x004f, all -> 0x004d }
            java.io.InputStream r0 = r0.Eq()     // Catch:{ Exception -> 0x004f, all -> 0x004d }
            r2.<init>(r0)     // Catch:{ Exception -> 0x004f, all -> 0x004d }
            r7 = 2048(0x800, float:2.87E-42)
            byte[] r0 = new byte[r7]     // Catch:{ Exception -> 0x0046 }
        L_0x0038:
            int r3 = r2.read(r0, r8, r7)     // Catch:{ Exception -> 0x0046 }
            r4 = -1
            if (r3 == r4) goto L_0x0049
            r9.write(r0, r8, r3)     // Catch:{ Exception -> 0x0046 }
            goto L_0x0038
        L_0x0043:
            r6 = move-exception
            r7 = r2
            goto L_0x007e
        L_0x0046:
            r7 = move-exception
        L_0x0047:
            r8 = r1
            goto L_0x0056
        L_0x0049:
            com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils.close((java.io.Closeable) r2)
            return
        L_0x004d:
            r6 = move-exception
            goto L_0x007e
        L_0x004f:
            r8 = move-exception
            r2 = r7
            r7 = r8
            goto L_0x0047
        L_0x0053:
            r9 = move-exception
            r2 = r7
            r7 = r9
        L_0x0056:
            java.lang.RuntimeException r9 = new java.lang.RuntimeException     // Catch:{ all -> 0x0043 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0043 }
            java.lang.String r1 = "downloadFile failed, code: "
            r0.<init>(r1)     // Catch:{ all -> 0x0043 }
            r0.append(r8)     // Catch:{ all -> 0x0043 }
            java.lang.String r8 = ", url:"
            r0.append(r8)     // Catch:{ all -> 0x0043 }
            r0.append(r6)     // Catch:{ all -> 0x0043 }
            java.lang.String r6 = ", caused by:"
            r0.append(r6)     // Catch:{ all -> 0x0043 }
            java.lang.String r6 = r7.getMessage()     // Catch:{ all -> 0x0043 }
            r0.append(r6)     // Catch:{ all -> 0x0043 }
            java.lang.String r6 = r0.toString()     // Catch:{ all -> 0x0043 }
            r9.<init>(r6, r7)     // Catch:{ all -> 0x0043 }
            throw r9     // Catch:{ all -> 0x0043 }
        L_0x007e:
            com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils.close((java.io.Closeable) r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.bTR.Is.downloadFile(java.lang.String, long, com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream):void");
    }

    public void syncDoGet(final String str) {
        this.Is.Is(new eAq.Is().Is().vDE(str).Is("gecko").vDE()).Is(new Eq() {
            public void Is(vDE vde, Bm bm) throws IOException {
            }

            public void Is(vDE vde, IOException iOException) {
            }
        });
    }

    public Response doPost(String str, String str2) throws Exception {
        Bm vDE2 = this.Is.Is(new eAq.Is().vDE(str).Is(vZ.Is(VH.Is("application/json; charset=utf-8"), str2)).Is("gecko").vDE()).vDE();
        return new Response(Is(vDE2.bTR()), vDE2.Eq() == 200 ? vDE2.rJU().vDE() : null, vDE2.Eq(), vDE2.eV());
    }
}
