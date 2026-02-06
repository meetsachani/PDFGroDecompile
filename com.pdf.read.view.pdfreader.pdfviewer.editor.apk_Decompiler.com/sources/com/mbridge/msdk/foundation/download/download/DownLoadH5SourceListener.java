package com.mbridge.msdk.foundation.download.download;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.tools.o0;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class DownLoadH5SourceListener implements H5DownLoadManager.IOnDownLoadH5Source {
    private static String TAG = "DownLoadH5SourceListener";
    private CopyOnWriteArrayList<H5DownLoadManager.ZipDownloadListener> listeners;
    private ConcurrentMap<String, DownLoadH5SourceListener> mResDownloadingMap;
    private String mUrl;
    private ResourceManager resourceManager;

    public DownLoadH5SourceListener(ConcurrentMap<String, DownLoadH5SourceListener> concurrentMap, ResourceManager resourceManager2, H5DownLoadManager.ZipDownloadListener zipDownloadListener, String str) {
        CopyOnWriteArrayList<H5DownLoadManager.ZipDownloadListener> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.listeners = copyOnWriteArrayList;
        this.mResDownloadingMap = concurrentMap;
        this.resourceManager = resourceManager2;
        copyOnWriteArrayList.add(zipDownloadListener);
        this.mUrl = str;
    }

    public void onFailed(String str) {
        try {
            ConcurrentMap<String, DownLoadH5SourceListener> concurrentMap = this.mResDownloadingMap;
            if (concurrentMap == null) {
                Iterator<H5DownLoadManager.ZipDownloadListener> it2 = this.listeners.iterator();
                while (it2.hasNext()) {
                    H5DownLoadManager.ZipDownloadListener next = it2.next();
                    if (next != null) {
                        next.onFailed(this.mUrl, "mResDownloadingMap  is null");
                        this.listeners.remove(next);
                    }
                }
                return;
            }
            if (concurrentMap.containsKey(this.mUrl)) {
                this.mResDownloadingMap.remove(this.mUrl);
            }
            Iterator<H5DownLoadManager.ZipDownloadListener> it3 = this.listeners.iterator();
            while (it3.hasNext()) {
                H5DownLoadManager.ZipDownloadListener next2 = it3.next();
                if (next2 != null) {
                    next2.onFailed(this.mUrl, str);
                    this.listeners.remove(next2);
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            str = e.getMessage();
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage(), th);
        }
    }

    public void onStart() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x0098  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onSuccess(java.lang.String r3, byte[] r4, java.lang.String r5) {
        /*
            r2 = this;
            java.lang.String r3 = "data save failed:"
            java.lang.String r0 = ""
            java.util.concurrent.ConcurrentMap<java.lang.String, com.mbridge.msdk.foundation.download.download.DownLoadH5SourceListener> r1 = r2.mResDownloadingMap     // Catch:{ Exception -> 0x0027 }
            if (r1 != 0) goto L_0x002a
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.download.download.H5DownLoadManager$ZipDownloadListener> r3 = r2.listeners     // Catch:{ Exception -> 0x0027 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ Exception -> 0x0027 }
        L_0x000e:
            boolean r4 = r3.hasNext()     // Catch:{ Exception -> 0x0027 }
            if (r4 == 0) goto L_0x0029
            java.lang.Object r4 = r3.next()     // Catch:{ Exception -> 0x0027 }
            com.mbridge.msdk.foundation.download.download.H5DownLoadManager$ZipDownloadListener r4 = (com.mbridge.msdk.foundation.download.download.H5DownLoadManager.ZipDownloadListener) r4     // Catch:{ Exception -> 0x0027 }
            if (r4 == 0) goto L_0x000e
            java.lang.String r1 = "mResDownloadingMap  is null"
            r4.onFailed(r5, r1)     // Catch:{ Exception -> 0x0027 }
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.download.download.H5DownLoadManager$ZipDownloadListener> r1 = r2.listeners     // Catch:{ Exception -> 0x0027 }
            r1.remove(r4)     // Catch:{ Exception -> 0x0027 }
            goto L_0x000e
        L_0x0027:
            r3 = move-exception
            goto L_0x0076
        L_0x0029:
            return
        L_0x002a:
            boolean r1 = r1.containsKey(r5)     // Catch:{ Exception -> 0x0027 }
            if (r1 == 0) goto L_0x0035
            java.util.concurrent.ConcurrentMap<java.lang.String, com.mbridge.msdk.foundation.download.download.DownLoadH5SourceListener> r1 = r2.mResDownloadingMap     // Catch:{ Exception -> 0x0027 }
            r1.remove(r5)     // Catch:{ Exception -> 0x0027 }
        L_0x0035:
            if (r4 == 0) goto L_0x0073
            int r1 = r4.length     // Catch:{ Exception -> 0x0027 }
            if (r1 <= 0) goto L_0x0073
            com.mbridge.msdk.foundation.download.download.ResourceManager r1 = r2.resourceManager     // Catch:{ Exception -> 0x0027 }
            java.lang.String r4 = r1.saveResFile(r5, r4)     // Catch:{ Exception -> 0x0027 }
            boolean r1 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x0027 }
            if (r1 == 0) goto L_0x0065
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.download.download.H5DownLoadManager$ZipDownloadListener> r3 = r2.listeners     // Catch:{ Exception -> 0x0027 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ Exception -> 0x0027 }
        L_0x004c:
            boolean r4 = r3.hasNext()     // Catch:{ Exception -> 0x0027 }
            if (r4 == 0) goto L_0x0064
            java.lang.Object r4 = r3.next()     // Catch:{ Exception -> 0x0027 }
            com.mbridge.msdk.foundation.download.download.H5DownLoadManager$ZipDownloadListener r4 = (com.mbridge.msdk.foundation.download.download.H5DownLoadManager.ZipDownloadListener) r4     // Catch:{ Exception -> 0x0027 }
            if (r4 == 0) goto L_0x004c
            r1 = 0
            r4.onSuccess(r5, r0, r1)     // Catch:{ Exception -> 0x0027 }
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.download.download.H5DownLoadManager$ZipDownloadListener> r1 = r2.listeners     // Catch:{ Exception -> 0x0027 }
            r1.remove(r4)     // Catch:{ Exception -> 0x0027 }
            goto L_0x004c
        L_0x0064:
            return
        L_0x0065:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0027 }
            r1.<init>(r3)     // Catch:{ Exception -> 0x0027 }
            r1.append(r4)     // Catch:{ Exception -> 0x0027 }
            java.lang.String r3 = r1.toString()     // Catch:{ Exception -> 0x0027 }
        L_0x0071:
            r0 = r3
            goto L_0x008c
        L_0x0073:
            java.lang.String r3 = "response data is error"
            goto L_0x0071
        L_0x0076:
            boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r4 == 0) goto L_0x007d
            r3.printStackTrace()
        L_0x007d:
            java.lang.String r3 = r3.getMessage()     // Catch:{ all -> 0x0082 }
            goto L_0x0071
        L_0x0082:
            r3 = move-exception
            java.lang.String r4 = TAG
            java.lang.String r1 = r3.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r4, r1, r3)
        L_0x008c:
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.download.download.H5DownLoadManager$ZipDownloadListener> r3 = r2.listeners
            java.util.Iterator r3 = r3.iterator()
        L_0x0092:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x00a4
            java.lang.Object r4 = r3.next()
            com.mbridge.msdk.foundation.download.download.H5DownLoadManager$ZipDownloadListener r4 = (com.mbridge.msdk.foundation.download.download.H5DownLoadManager.ZipDownloadListener) r4
            if (r4 == 0) goto L_0x0092
            r4.onFailed(r5, r0)
            goto L_0x0092
        L_0x00a4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.download.download.DownLoadH5SourceListener.onSuccess(java.lang.String, byte[], java.lang.String):void");
    }

    public void setZipDownloadListener(H5DownLoadManager.ZipDownloadListener zipDownloadListener) {
        this.listeners.add(zipDownloadListener);
    }
}
