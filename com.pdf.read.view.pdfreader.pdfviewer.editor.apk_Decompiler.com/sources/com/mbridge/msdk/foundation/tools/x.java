package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.directory.e;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class x {
    static final List<String> a;

    public class a implements OnDownloadStateListener {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5650b;
        final /* synthetic */ c c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        public a(String str, String str2, c cVar, String str3, String str4) {
            this.a = str;
            this.f5650b = str2;
            this.c = cVar;
            this.d = str3;
            this.e = str4;
        }

        public void onCancelDownload(DownloadMessage downloadMessage) {
        }

        public void onDownloadComplete(DownloadMessage downloadMessage) {
            String str;
            try {
                String str2 = this.a;
                MBResourceManager.getInstance().unZip(this.a + File.separator + this.f5650b, str2);
                if (this.c != null) {
                    if (downloadMessage != null) {
                        try {
                            str = (String) downloadMessage.getExtra("responseHeaders");
                        } catch (Throwable th) {
                            o0.b("DynamicViewResourceManager", th.getMessage());
                        }
                        this.c.a(this.d, str2, this.e, str, false);
                    }
                    str = "";
                    try {
                        this.c.a(this.d, str2, this.e, str, false);
                    } catch (Exception e2) {
                        o0.b("DynamicViewResourceManager", e2.getMessage());
                    }
                }
            } catch (Exception unused) {
            }
        }

        public void onDownloadError(DownloadMessage downloadMessage, DownloadError downloadError) {
            c cVar = this.c;
            if (cVar != null) {
                try {
                    cVar.a(this.d, downloadError);
                } catch (Exception e2) {
                    o0.b("DynamicViewResourceManager", e2.getMessage());
                }
            }
        }

        public void onDownloadStart(DownloadMessage downloadMessage) {
        }
    }

    public class b implements OnDownloadStateListener {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5651b;

        public b(String str, String str2) {
            this.a = str;
            this.f5651b = str2;
        }

        public void onCancelDownload(DownloadMessage downloadMessage) {
        }

        public void onDownloadComplete(DownloadMessage downloadMessage) {
            try {
                MBResourceManager.getInstance().unZip(this.a + File.separator + this.f5651b, this.a);
            } catch (Exception unused) {
            }
        }

        public void onDownloadError(DownloadMessage downloadMessage, DownloadError downloadError) {
        }

        public void onDownloadStart(DownloadMessage downloadMessage) {
        }
    }

    public interface c {
        void a(String str, DownloadError downloadError);

        void a(String str, String str2, String str3, String str4, boolean z);
    }

    static {
        ArrayList arrayList = new ArrayList(4);
        a = arrayList;
        arrayList.add("mbridge_splash_native_template_v_v1.xml");
        arrayList.add("mbridge_splash_native_template_h_v1.xml");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x007e, code lost:
        if (r0 != 5) goto L_0x0099;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005c A[Catch:{ Exception -> 0x0061 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0092 A[Catch:{ Exception -> 0x0099 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00d1 A[SYNTHETIC, Splitter:B:49:0x00d1] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(int r14, java.lang.String r15, java.lang.String r16, com.mbridge.msdk.foundation.tools.x.c r17, com.mbridge.msdk.foundation.entity.CampaignEx r18) {
        /*
            r0 = r14
            r1 = r16
            r8 = r18
            java.lang.String r2 = ""
            boolean r3 = android.text.TextUtils.isEmpty(r16)
            if (r3 == 0) goto L_0x000e
            return
        L_0x000e:
            java.lang.String r3 = b(r14, r15, r16)     // Catch:{ Exception -> 0x0013 }
            goto L_0x0014
        L_0x0013:
            r3 = r2
        L_0x0014:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            com.mbridge.msdk.foundation.same.directory.c r5 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_XML
            java.lang.String r5 = com.mbridge.msdk.foundation.same.directory.e.b(r5)
            r4.append(r5)
            java.lang.String r5 = java.io.File.separator
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            boolean r5 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0037 }
            if (r5 != 0) goto L_0x0037
            java.io.File r5 = new java.io.File     // Catch:{ Exception -> 0x0037 }
            r5.<init>(r4, r3)     // Catch:{ Exception -> 0x0037 }
            goto L_0x0038
        L_0x0037:
            r5 = 0
        L_0x0038:
            if (r5 == 0) goto L_0x0040
            boolean r6 = r5.exists()
            if (r6 != 0) goto L_0x0056
        L_0x0040:
            java.lang.String r5 = ".xml"
            java.lang.String r5 = r3.replace(r5, r2)
            java.io.File r6 = new java.io.File
            java.lang.StringBuilder r7 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r4)
            java.lang.String r9 = java.io.File.separator
            java.lang.String r5 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r7, r9, r5)
            r6.<init>(r5, r3)
            r5 = r6
        L_0x0056:
            boolean r6 = r5.exists()     // Catch:{ Exception -> 0x0061 }
            if (r6 == 0) goto L_0x0061
            java.lang.String r5 = r5.getPath()     // Catch:{ Exception -> 0x0061 }
            goto L_0x0062
        L_0x0061:
            r5 = r2
        L_0x0062:
            com.mbridge.msdk.foundation.same.report.metrics.e r9 = new com.mbridge.msdk.foundation.same.report.metrics.e
            r9.<init>()
            java.lang.String r6 = "scenes"
            java.lang.String r7 = "1"
            r9.a(r6, r7)
            java.lang.String r6 = "url"
            r9.a(r6, r1)
            java.lang.String r6 = "resource_type"
            r10 = 2
            r7 = 1
            if (r0 == 0) goto L_0x0092
            if (r0 == r7) goto L_0x008a
            if (r0 == r10) goto L_0x0081
            r11 = 5
            if (r0 == r11) goto L_0x008a
            goto L_0x0099
        L_0x0081:
            r11 = 3
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ Exception -> 0x0099 }
            r9.a(r6, r11)     // Catch:{ Exception -> 0x0099 }
            goto L_0x0099
        L_0x008a:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)     // Catch:{ Exception -> 0x0099 }
            r9.a(r6, r11)     // Catch:{ Exception -> 0x0099 }
            goto L_0x0099
        L_0x0092:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r7)     // Catch:{ Exception -> 0x0099 }
            r9.a(r6, r11)     // Catch:{ Exception -> 0x0099 }
        L_0x0099:
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            java.lang.String r11 = "m_download_start"
            java.lang.String r12 = "cache"
            java.lang.String r13 = "DynamicViewResourceManager"
            if (r6 != 0) goto L_0x00d1
            boolean r6 = android.text.TextUtils.isEmpty(r3)
            if (r6 != 0) goto L_0x00d1
            if (r17 == 0) goto L_0x00d0
            r4 = 0
            r6 = 1
            r0 = r17
            r1 = r16
            r2 = r5
            r5 = r6
            r0.a(r1, r2, r3, r4, r5)     // Catch:{ Exception -> 0x00b9 }
            goto L_0x00c2
        L_0x00b9:
            r0 = move-exception
            r1 = r0
            java.lang.String r0 = r1.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r13, r0)
        L_0x00c2:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)     // Catch:{ Exception -> 0x00d0 }
            r9.a(r12, r0)     // Catch:{ Exception -> 0x00d0 }
            com.mbridge.msdk.foundation.same.report.metrics.d r0 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x00d0 }
            r0.a((java.lang.String) r11, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (com.mbridge.msdk.foundation.same.report.metrics.e) r9)     // Catch:{ Exception -> 0x00d0 }
        L_0x00d0:
            return
        L_0x00d1:
            java.net.URL r3 = new java.net.URL     // Catch:{ Exception -> 0x00f9 }
            r3.<init>(r1)     // Catch:{ Exception -> 0x00f9 }
            java.lang.String r3 = r3.getPath()     // Catch:{ Exception -> 0x00f9 }
            r5 = 47
            int r5 = r3.lastIndexOf(r5)     // Catch:{ Exception -> 0x00f9 }
            int r5 = r5 + r7
            java.lang.String r3 = r3.substring(r5)     // Catch:{ Exception -> 0x00f9 }
            java.lang.String r5 = ".zip"
            java.lang.String r5 = r3.replace(r5, r2)     // Catch:{ Exception -> 0x00f9 }
            r1 = r16
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r17
            r6 = r18
            r7 = r14
            a(r1, r2, r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x00f9 }
            goto L_0x0101
        L_0x00f9:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r13, r0)
        L_0x0101:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)     // Catch:{ Exception -> 0x010f }
            r9.a(r12, r0)     // Catch:{ Exception -> 0x010f }
            com.mbridge.msdk.foundation.same.report.metrics.d r0 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x010f }
            r0.a((java.lang.String) r11, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (com.mbridge.msdk.foundation.same.report.metrics.e) r9)     // Catch:{ Exception -> 0x010f }
        L_0x010f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.x.a(int, java.lang.String, java.lang.String, com.mbridge.msdk.foundation.tools.x$c, com.mbridge.msdk.foundation.entity.CampaignEx):void");
    }

    private static String b(int i, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            String path = new URL(str2).getPath();
            String substring = path.substring(path.lastIndexOf(47) + 1);
            if (!TextUtils.isEmpty(substring)) {
                return substring.replace(".zip", "");
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    private static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String path = new URL(str).getPath();
            String substring = path.substring(path.lastIndexOf(47) + 1);
            if (TextUtils.isEmpty(substring)) {
                return "";
            }
            String replace = substring.replace(".zip", "");
            List<String> list = a;
            if (list == null || list.contains(replace)) {
                return "";
            }
            return replace;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String a(int i, String str, String str2) {
        String str3;
        File file;
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            str3 = b(i, str, str2);
        } catch (Exception unused) {
            str3 = "";
        }
        String str4 = e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_XML) + File.separator;
        try {
            if (!TextUtils.isEmpty(str3)) {
                file = new File(str4, str3);
                if (file == null || !file.exists()) {
                    file = new File(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(str4), File.separator, str3.replace(".xml", "")), str3);
                }
                return file.getPath();
            }
        } catch (Exception unused2) {
        }
        file = null;
        file = new File(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(str4), File.separator, str3.replace(".xml", "")), str3);
        return file.getPath();
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0022 */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x002f A[SYNTHETIC, Splitter:B:16:0x002f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(java.lang.String r5) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x0009
            return r1
        L_0x0009:
            android.net.Uri r0 = android.net.Uri.parse(r5)     // Catch:{ all -> 0x0022 }
            java.lang.String r2 = "natmp"
            java.lang.String r0 = r0.getQueryParameter(r2)     // Catch:{ all -> 0x0022 }
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x0022 }
            if (r2 != 0) goto L_0x0022
            java.lang.String r2 = "1"
            boolean r0 = r0.equals(r2)     // Catch:{ all -> 0x0022 }
            if (r0 != 0) goto L_0x0022
            return r1
        L_0x0022:
            java.lang.String r0 = b(r5)     // Catch:{ Exception -> 0x0027 }
            goto L_0x0028
        L_0x0027:
            r0 = r1
        L_0x0028:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 == 0) goto L_0x002f
            return r1
        L_0x002f:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0074 }
            r2.<init>()     // Catch:{ Exception -> 0x0074 }
            com.mbridge.msdk.foundation.same.directory.c r3 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_XML     // Catch:{ Exception -> 0x0074 }
            java.lang.String r3 = com.mbridge.msdk.foundation.same.directory.e.b(r3)     // Catch:{ Exception -> 0x0074 }
            r2.append(r3)     // Catch:{ Exception -> 0x0074 }
            java.lang.String r3 = java.io.File.separator     // Catch:{ Exception -> 0x0074 }
            r2.append(r3)     // Catch:{ Exception -> 0x0074 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0074 }
            java.io.File r3 = new java.io.File     // Catch:{ Exception -> 0x0074 }
            r3.<init>(r2, r0)     // Catch:{ Exception -> 0x0074 }
            boolean r4 = r3.isFile()     // Catch:{ Exception -> 0x0074 }
            if (r4 == 0) goto L_0x005c
            boolean r4 = r3.exists()     // Catch:{ Exception -> 0x0074 }
            if (r4 == 0) goto L_0x005c
            java.lang.String r5 = r3.getPath()     // Catch:{ Exception -> 0x0074 }
            return r5
        L_0x005c:
            java.net.URL r3 = new java.net.URL     // Catch:{ Exception -> 0x0074 }
            r3.<init>(r5)     // Catch:{ Exception -> 0x0074 }
            java.lang.String r3 = r3.getPath()     // Catch:{ Exception -> 0x0074 }
            r4 = 47
            int r4 = r3.lastIndexOf(r4)     // Catch:{ Exception -> 0x0074 }
            int r4 = r4 + 1
            java.lang.String r3 = r3.substring(r4)     // Catch:{ Exception -> 0x0074 }
            a(r5, r3, r2, r0)     // Catch:{ Exception -> 0x0074 }
        L_0x0074:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.x.a(java.lang.String):java.lang.String");
    }

    private static final void a(String str, String str2, String str3, String str4, c cVar, CampaignEx campaignEx, int i) throws Exception {
        o0.a("test_zip_download ", "start download path： " + str3 + str2);
        String str5 = str;
        DownloadMessage downloadMessage = new DownloadMessage(campaignEx, str5, str2, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_OTHER);
        downloadMessage.addExtra("resource_type", Integer.valueOf(i));
        MBDownloadManager.getInstance().download(downloadMessage).withReadTimeout((long) com.mbridge.msdk.foundation.same.a.u).withConnectTimeout((long) com.mbridge.msdk.foundation.same.a.t).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS).withWriteTimeout((long) com.mbridge.msdk.foundation.same.a.s).with("download_scene", "download_dynamic_view").withDownloadPriority(DownloadPriority.MEDIUM).withHttpRetryCounter(1).withDirectoryPathInternal(str3).withDownloadStateListener(new a(str3, str2, cVar, str5, str4)).build().start();
    }

    private static final void a(String str, String str2, String str3, String str4) throws Exception {
        MBDownloadManager.getInstance().download(new DownloadMessage(new Object(), str, str2, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_OTHER)).withReadTimeout((long) com.mbridge.msdk.foundation.same.a.u).withConnectTimeout((long) com.mbridge.msdk.foundation.same.a.o).with("download_scene", "download_dynamic_view").withWriteTimeout((long) com.mbridge.msdk.foundation.same.a.s).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS).withDownloadPriority(DownloadPriority.MEDIUM).withHttpRetryCounter(1).withDirectoryPathInternal(str3).withDownloadStateListener(new b(str3, str2)).build().start();
    }
}
