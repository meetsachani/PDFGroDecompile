package com.mbridge.msdk.foundation.download.download;

import android.webkit.URLUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.same.task.a;
import com.mbridge.msdk.foundation.tools.y0;

public class DownLoadUtils {
    private static final int DOWNLOAD_CONNECTION_TIME_OUT = 20000;
    private static final int DOWNLOAD_READ_TIME_OUT = 30000;
    public static final String END_TAG = "<mbridgeloadend></mbridgeloadend>";
    private static final String TAG = "DownLoadUtils";

    public static void getSourceCodeFromNetUrl(final String str, final H5DownLoadManager.IOnDownLoadH5Source iOnDownLoadH5Source, final boolean z) {
        try {
            if (!y0.a(str)) {
                if (URLUtil.isNetworkUrl(str)) {
                    DownloadTask.getInstance().runTask(new a() {
                        public void cancelTask() {
                        }

                        public void pauseTask(boolean z) {
                        }

                        /* JADX WARNING: Code restructure failed: missing block: B:105:?, code lost:
                            r1.close();
                         */
                        /* JADX WARNING: Code restructure failed: missing block: B:106:0x0177, code lost:
                            r1 = move-exception;
                         */
                        /* JADX WARNING: Code restructure failed: missing block: B:109:0x017b, code lost:
                            r6.close();
                         */
                        /* JADX WARNING: Code restructure failed: missing block: B:110:0x017f, code lost:
                            r1.printStackTrace();
                            r1.getMessage();
                         */
                        /* JADX WARNING: Code restructure failed: missing block: B:19:0x006b, code lost:
                            r0 = th;
                         */
                        /* JADX WARNING: Code restructure failed: missing block: B:30:0x0085, code lost:
                            r5 = move-exception;
                         */
                        /* JADX WARNING: Code restructure failed: missing block: B:31:0x0086, code lost:
                            r11 = r5;
                            r5 = r2;
                            r2 = r11;
                         */
                        /* JADX WARNING: Failed to process nested try/catch */
                        /* JADX WARNING: Removed duplicated region for block: B:104:0x0173 A[SYNTHETIC, Splitter:B:104:0x0173] */
                        /* JADX WARNING: Removed duplicated region for block: B:109:0x017b A[Catch:{ Exception -> 0x0177 }] */
                        /* JADX WARNING: Removed duplicated region for block: B:19:0x006b A[Catch:{ Exception -> 0x006e, all -> 0x006b }, ExcHandler: all (th java.lang.Throwable), Splitter:B:15:0x0060] */
                        /* JADX WARNING: Removed duplicated region for block: B:62:0x00f6 A[SYNTHETIC, Splitter:B:62:0x00f6] */
                        /* JADX WARNING: Removed duplicated region for block: B:67:0x00fe A[Catch:{ Exception -> 0x00fa }] */
                        /* JADX WARNING: Removed duplicated region for block: B:71:0x010c A[SYNTHETIC, Splitter:B:71:0x010c] */
                        /* JADX WARNING: Removed duplicated region for block: B:87:0x0135 A[Catch:{ all -> 0x011d }] */
                        /* JADX WARNING: Removed duplicated region for block: B:90:0x013f A[Catch:{ all -> 0x011d }] */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public void runTask() {
                            /*
                                r12 = this;
                                java.lang.String r0 = "DownLoadUtils"
                                java.lang.String r1 = "responseCode is "
                                java.lang.String r2 = "response code "
                                r3 = 0
                                r4 = 0
                                com.mbridge.msdk.foundation.download.download.H5DownLoadManager$IOnDownLoadH5Source r5 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.IOnDownLoadH5Source.this     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                if (r5 == 0) goto L_0x001b
                                r5.onStart()     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                goto L_0x001b
                            L_0x0010:
                                r0 = move-exception
                                r6 = r3
                                goto L_0x0170
                            L_0x0014:
                                r1 = move-exception
                                r2 = r3
                                r5 = r2
                                r6 = r5
                                r7 = r6
                                goto L_0x00d5
                            L_0x001b:
                                java.net.URL r5 = new java.net.URL     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                java.lang.String r6 = r2     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                r5.<init>(r6)     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                java.net.URLConnection r5 = r5.openConnection()     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                javax.net.ssl.HttpsURLConnection r5 = (javax.net.ssl.HttpsURLConnection) r5     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier r6 = new com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                java.lang.String r7 = r2     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                r6.<init>((java.lang.String) r7)     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                r5.setHostnameVerifier(r6)     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                r6 = 30000(0x7530, float:4.2039E-41)
                                r5.setReadTimeout(r6)     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                r6 = 20000(0x4e20, float:2.8026E-41)
                                r5.setConnectTimeout(r6)     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                int r6 = r5.getResponseCode()     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                r7.<init>(r2)     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                r7.append(r6)     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                java.lang.String r2 = r7.toString()     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r0, (java.lang.String) r2)     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                r2 = 200(0xc8, float:2.8E-43)
                                if (r6 != r2) goto L_0x00a2
                                java.io.InputStream r1 = r5.getInputStream()     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                r2 = 6144(0x1800, float:8.61E-42)
                                byte[] r2 = new byte[r2]     // Catch:{ Exception -> 0x009a, all -> 0x0095 }
                                java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x009a, all -> 0x0095 }
                                r6.<init>()     // Catch:{ Exception -> 0x009a, all -> 0x0095 }
                            L_0x0060:
                                int r7 = r1.read(r2)     // Catch:{ Exception -> 0x006e, all -> 0x006b }
                                r8 = -1
                                if (r7 == r8) goto L_0x0071
                                r6.write(r2, r4, r7)     // Catch:{ Exception -> 0x006e, all -> 0x006b }
                                goto L_0x0060
                            L_0x006b:
                                r0 = move-exception
                                goto L_0x0171
                            L_0x006e:
                                r2 = move-exception
                                r5 = r3
                                goto L_0x0092
                            L_0x0071:
                                byte[] r2 = r6.toByteArray()     // Catch:{ Exception -> 0x006e, all -> 0x006b }
                                if (r2 == 0) goto L_0x008c
                                byte[] r2 = r6.toByteArray()     // Catch:{ Exception -> 0x006e, all -> 0x006b }
                                boolean r7 = r4     // Catch:{ Exception -> 0x0085, all -> 0x006b }
                                if (r7 != 0) goto L_0x008a
                                java.lang.String r7 = new java.lang.String     // Catch:{ Exception -> 0x0085, all -> 0x006b }
                                r7.<init>(r2)     // Catch:{ Exception -> 0x0085, all -> 0x006b }
                                goto L_0x008e
                            L_0x0085:
                                r5 = move-exception
                                r11 = r5
                                r5 = r2
                                r2 = r11
                                goto L_0x0092
                            L_0x008a:
                                r7 = r3
                                goto L_0x008e
                            L_0x008c:
                                r2 = r3
                                r7 = r2
                            L_0x008e:
                                java.lang.String r8 = ""
                                r9 = 1
                                goto L_0x00b3
                            L_0x0092:
                                r7 = r3
                                goto L_0x00d8
                            L_0x0095:
                                r0 = move-exception
                                r6 = r3
                            L_0x0097:
                                r3 = r1
                                goto L_0x0170
                            L_0x009a:
                                r2 = move-exception
                                r5 = r3
                                r6 = r5
                                r7 = r6
                                r11 = r2
                                r2 = r1
                                r1 = r11
                                goto L_0x00d5
                            L_0x00a2:
                                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                r2.<init>(r1)     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                r2.append(r6)     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                java.lang.String r8 = r2.toString()     // Catch:{ Exception -> 0x0014, all -> 0x0010 }
                                r1 = r3
                                r2 = r1
                                r6 = r2
                                r7 = r6
                                r9 = r4
                            L_0x00b3:
                                r5.disconnect()     // Catch:{ Exception -> 0x00d0 }
                                if (r1 == 0) goto L_0x00be
                                r1.close()     // Catch:{ Exception -> 0x00bc }
                                goto L_0x00be
                            L_0x00bc:
                                r0 = move-exception
                                goto L_0x00c4
                            L_0x00be:
                                if (r6 == 0) goto L_0x00cc
                                r6.close()     // Catch:{ Exception -> 0x00bc }
                                goto L_0x00cc
                            L_0x00c4:
                                r0.printStackTrace()
                                java.lang.String r8 = r0.getMessage()
                                goto L_0x010a
                            L_0x00cc:
                                r4 = r9
                                goto L_0x010a
                            L_0x00ce:
                                r0 = move-exception
                                goto L_0x0097
                            L_0x00d0:
                                r5 = move-exception
                                r11 = r2
                                r2 = r1
                                r1 = r5
                                r5 = r11
                            L_0x00d5:
                                r11 = r2
                                r2 = r1
                                r1 = r11
                            L_0x00d8:
                                java.lang.String r8 = r2.getMessage()     // Catch:{ all -> 0x00ce }
                                java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ce }
                                r9.<init>()     // Catch:{ all -> 0x00ce }
                                java.lang.String r10 = "getStringFromUrl failed "
                                r9.append(r10)     // Catch:{ all -> 0x00ce }
                                java.lang.String r2 = r2.getLocalizedMessage()     // Catch:{ all -> 0x00ce }
                                r9.append(r2)     // Catch:{ all -> 0x00ce }
                                java.lang.String r2 = r9.toString()     // Catch:{ all -> 0x00ce }
                                com.mbridge.msdk.foundation.tools.o0.b(r0, r2)     // Catch:{ all -> 0x00ce }
                                if (r1 == 0) goto L_0x00fc
                                r1.close()     // Catch:{ Exception -> 0x00fa }
                                goto L_0x00fc
                            L_0x00fa:
                                r0 = move-exception
                                goto L_0x0102
                            L_0x00fc:
                                if (r6 == 0) goto L_0x0109
                                r6.close()     // Catch:{ Exception -> 0x00fa }
                                goto L_0x0109
                            L_0x0102:
                                r0.printStackTrace()
                                java.lang.String r8 = r0.getMessage()
                            L_0x0109:
                                r2 = r5
                            L_0x010a:
                                if (r4 == 0) goto L_0x011f
                                boolean r0 = r4     // Catch:{ all -> 0x011d }
                                if (r0 == 0) goto L_0x011f
                                if (r2 == 0) goto L_0x011f
                                int r0 = r2.length     // Catch:{ all -> 0x011d }
                                if (r0 <= 0) goto L_0x011f
                                com.mbridge.msdk.foundation.download.download.H5DownLoadManager$IOnDownLoadH5Source r0 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.IOnDownLoadH5Source.this     // Catch:{ all -> 0x011d }
                                java.lang.String r1 = r2     // Catch:{ all -> 0x011d }
                                r0.onSuccess(r3, r2, r1)     // Catch:{ all -> 0x011d }
                                goto L_0x016f
                            L_0x011d:
                                r0 = move-exception
                                goto L_0x0158
                            L_0x011f:
                                if (r4 == 0) goto L_0x013f
                                boolean r0 = com.mbridge.msdk.foundation.tools.y0.b(r7)     // Catch:{ all -> 0x011d }
                                if (r0 == 0) goto L_0x013f
                                int r0 = r7.length()     // Catch:{ all -> 0x011d }
                                if (r0 <= 0) goto L_0x013f
                                java.lang.String r0 = "<mbridgeloadend></mbridgeloadend>"
                                boolean r0 = r7.contains(r0)     // Catch:{ all -> 0x011d }
                                if (r0 == 0) goto L_0x013f
                                com.mbridge.msdk.foundation.download.download.H5DownLoadManager$IOnDownLoadH5Source r0 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.IOnDownLoadH5Source.this     // Catch:{ all -> 0x011d }
                                if (r0 == 0) goto L_0x016f
                                java.lang.String r1 = r2     // Catch:{ all -> 0x011d }
                                r0.onSuccess(r7, r2, r1)     // Catch:{ all -> 0x011d }
                                goto L_0x016f
                            L_0x013f:
                                com.mbridge.msdk.foundation.download.download.H5DownLoadManager$IOnDownLoadH5Source r0 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.IOnDownLoadH5Source.this     // Catch:{ all -> 0x011d }
                                if (r0 == 0) goto L_0x016f
                                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x011d }
                                r1.<init>()     // Catch:{ all -> 0x011d }
                                java.lang.String r2 = "content write failed:"
                                r1.append(r2)     // Catch:{ all -> 0x011d }
                                r1.append(r8)     // Catch:{ all -> 0x011d }
                                java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x011d }
                                r0.onFailed(r1)     // Catch:{ all -> 0x011d }
                                goto L_0x016f
                            L_0x0158:
                                boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
                                if (r1 == 0) goto L_0x015f
                                r0.printStackTrace()
                            L_0x015f:
                                com.mbridge.msdk.foundation.download.download.H5DownLoadManager$IOnDownLoadH5Source r1 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.IOnDownLoadH5Source.this
                                if (r1 == 0) goto L_0x016f
                                java.lang.String r0 = r0.getMessage()     // Catch:{ Exception -> 0x016b }
                                r1.onFailed(r0)     // Catch:{ Exception -> 0x016b }
                                goto L_0x016f
                            L_0x016b:
                                r0 = move-exception
                                r0.printStackTrace()
                            L_0x016f:
                                return
                            L_0x0170:
                                r1 = r3
                            L_0x0171:
                                if (r1 == 0) goto L_0x0179
                                r1.close()     // Catch:{ Exception -> 0x0177 }
                                goto L_0x0179
                            L_0x0177:
                                r1 = move-exception
                                goto L_0x017f
                            L_0x0179:
                                if (r6 == 0) goto L_0x0185
                                r6.close()     // Catch:{ Exception -> 0x0177 }
                                goto L_0x0185
                            L_0x017f:
                                r1.printStackTrace()
                                r1.getMessage()
                            L_0x0185:
                                throw r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.download.download.DownLoadUtils.AnonymousClass1.runTask():void");
                        }
                    });
                    return;
                }
            }
            if (iOnDownLoadH5Source != null) {
                iOnDownLoadH5Source.onFailed("url is error");
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }
}
