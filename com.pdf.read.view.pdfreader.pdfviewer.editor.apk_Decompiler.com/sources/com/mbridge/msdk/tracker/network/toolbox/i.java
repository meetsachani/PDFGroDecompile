package com.mbridge.msdk.tracker.network.toolbox;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.same.directory.e;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class i {
    private static final String f = "i";
    private static volatile i g;
    private final ConcurrentHashMap<String, InetAddress> a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f6027b = new AtomicBoolean(false);
    private final com.mbridge.msdk.foundation.buffer.sharedperference.a c = com.mbridge.msdk.foundation.buffer.sharedperference.a.b();
    private String d = "";
    private String e = "";

    public static class a implements OnDownloadStateListener<Object> {
        private final String a;

        /* renamed from: b  reason: collision with root package name */
        private final String f6028b;
        private final String c;

        public a(String str, String str2, String str3) {
            this.a = str;
            this.f6028b = str2;
            this.c = str3;
        }

        public void onCancelDownload(DownloadMessage<Object> downloadMessage) {
            i.b().c();
        }

        public void onDownloadComplete(DownloadMessage<Object> downloadMessage) {
            i.b().b(this.a, this.f6028b, this.c);
        }

        public void onDownloadError(DownloadMessage<Object> downloadMessage, DownloadError downloadError) {
            i.b().c();
        }

        public void onDownloadStart(DownloadMessage<Object> downloadMessage) {
        }
    }

    private i() {
    }

    public static i b() {
        if (g == null) {
            synchronized (i.class) {
                try {
                    if (g == null) {
                        g = new i();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return g;
    }

    private void d(String str) {
        try {
            this.e = e(d.h().y);
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(i0.a(str));
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!TextUtils.isEmpty(next)) {
                        if (next.contains(this.e)) {
                            String string = jSONObject.getString(next);
                            if (!TextUtils.isEmpty(string)) {
                                try {
                                    this.a.put(next, InetAddress.getByAddress(next, c.b(string)));
                                } catch (UnknownHostException e2) {
                                    this.d = "create InetAddress failed for " + next + " with ip " + string;
                                    o0.b(f, "init: local dns cache error", e2);
                                }
                            }
                        }
                    }
                }
                this.f6027b.set(true);
            }
        } catch (Exception e3) {
            o0.b(f, "init: local dns cache json parse error", e3);
            this.d = "parse local dns config error";
            this.a.clear();
            this.f6027b.set(false);
        }
    }

    private static String e(String str) {
        return str.replace("https://{}", "").replace("http://{}", "");
    }

    public boolean c(String str) {
        return TextUtils.equals(str, d.h().e.replace("https://", ""));
    }

    public void f(String str) {
        if (!TextUtils.isEmpty(str) && e()) {
            this.f6027b.set(false);
            this.a.clear();
            a();
        }
    }

    /* access modifiers changed from: private */
    public void c() {
        this.f6027b.set(false);
        this.d = "download local dns config error";
    }

    public boolean e() {
        return q0.a().b("local_dns", false, false);
    }

    private void a() {
        String a2 = this.c.a("cache");
        String a3 = this.c.a("url");
        String b2 = q0.a().b("local_dns_config_url", "", false);
        if (TextUtils.isEmpty(b2)) {
            this.c.a("cache", "");
        } else if (TextUtils.isEmpty(a2) || TextUtils.isEmpty(a3) || !TextUtils.equals(b2, a3)) {
            a(b2);
        } else {
            d(a2);
        }
    }

    public boolean c(String str, String str2, String str3) {
        return e() && d() && TextUtils.equals(str, "campaign") && !c(str3) && (TextUtils.equals(str2, String.valueOf(94)) || TextUtils.equals(str2, String.valueOf(MBSupportMuteAdType.INTERSTITIAL_VIDEO)));
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String path = new URL(str).getPath();
            return path.substring(path.lastIndexOf(47) + 1);
        } catch (Exception unused) {
            return str;
        }
    }

    private void a(String str) {
        String b2 = b(str);
        a(str, e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_OTHER) + File.separator, b2);
    }

    /* access modifiers changed from: private */
    public void b(String str, String str2, String str3) {
        try {
            String a2 = c.a((InputStream) new FileInputStream(new File(str2, str3)));
            if (!TextUtils.isEmpty(a2)) {
                this.c.a("cache", a2);
                this.c.a("url", str);
                d(a2);
            }
        } catch (Exception e2) {
            o0.b(f, "downloadLocalDNSConfig: onDownloadComplete: file not found", e2);
            this.d = "find local dns config file error";
        }
    }

    private void a(String str, String str2, String str3) {
        MBDownloadManager.getInstance().download(new DownloadMessage(new Object(), str, str3, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_OTHER)).withConnectTimeout((long) CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL).withReadTimeout((long) CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL).withWriteTimeout(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL).withTimeout(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL).withHttpRetryCounter(5).withDirectoryPathInternal(str2).withDownloadPriority(DownloadPriority.HIGH).withDownloadStateListener(new a(str, str2, str3)).build().start();
    }

    public boolean d() {
        return this.f6027b.get() && !this.a.isEmpty();
    }

    public List<InetAddress> a(@NonNull String str, UnknownHostException unknownHostException) throws UnknownHostException {
        InetAddress inetAddress;
        try {
            inetAddress = this.a.get(str);
        } catch (Exception e2) {
            o0.b(f, "lookup: local dns cache error", e2);
            inetAddress = null;
        }
        if (inetAddress != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(inetAddress);
            return arrayList;
        }
        throw unknownHostException;
    }
}
