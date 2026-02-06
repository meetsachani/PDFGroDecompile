package com.mbridge.msdk.foundation.same;

import android.text.TextUtils;
import com.iab.omid.library.mmadbridge.ScriptInjector;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.omsdk.b;
import java.io.File;
import java.util.LinkedList;
import java.util.List;

public class d {
    private static final List<String> a = new LinkedList();

    public static int a(CampaignEx campaignEx, String str) {
        int b2;
        if (campaignEx == null) {
            return -1;
        }
        try {
            if (!TextUtils.isEmpty(campaignEx.getMof_template_url())) {
                b2 = t0.b(campaignEx.getMof_template_url());
            } else {
                b2 = t0.b(str);
            }
            return b2;
        } catch (Exception e) {
            o0.b("SameTools", e.getMessage());
            return -1;
        }
    }

    public static boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.equals(str2, com.mbridge.msdk.foundation.same.net.utils.d.h().d) || TextUtils.equals(str2, com.mbridge.msdk.foundation.same.net.utils.d.h().O)) {
            return false;
        }
        if ((TextUtils.equals(str, "download_video") || TextUtils.equals(str, "download_image") || TextUtils.equals(str, "download_template") || TextUtils.equals(str, "") || TextUtils.equals(str, "download_other") || TextUtils.equals(str, "download_html") || TextUtils.equals(str, "applets_model") || TextUtils.equals(str, "campaign") || TextUtils.equals(str, "bid_request") || TextUtils.equals(str, "more_offer") || TextUtils.equals(str, "mraid_js") || TextUtils.equals(str, "om_sdk") || TextUtils.equals(str, "roas") || TextUtils.equals(str, "web_env_check_js") || TextUtils.equals(str, "setting")) && q0.a().a("request_track", true)) {
            return true;
        }
        return false;
    }

    public static String a(DownloadRequest<?> downloadRequest) {
        if (downloadRequest == null) {
            return "un_known";
        }
        String str = downloadRequest.get("download_scene", "");
        if (TextUtils.isEmpty(str)) {
            return "un_known";
        }
        return str;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String[] split = str.split(";");
            if (split.length > 0) {
                return split[0].trim();
            }
            return str.trim();
        } catch (Exception unused) {
            return "";
        }
    }

    public static void a(String str, File file) {
        Runtime runtime;
        if (file != null && file.exists()) {
            try {
                List<String> list = a;
                if (list.contains(str)) {
                    try {
                        list.add(str);
                        System.gc();
                        Runtime.getRuntime().gc();
                    } catch (Throwable unused) {
                    }
                } else {
                    m0.a(b.a(ScriptInjector.injectScriptContentIntoHtml(MBridgeConstans.OMID_JS_SERVICE_CONTENT, m0.e(file))).getBytes(), file);
                    list.add(str);
                    System.gc();
                    runtime = Runtime.getRuntime();
                    runtime.gc();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public static void a(File file) {
        boolean z;
        if (file != null) {
            try {
                if (file.exists()) {
                    try {
                        z = file.delete();
                    } catch (Throwable unused) {
                        z = false;
                    }
                    if (!z) {
                        file.deleteOnExit();
                    }
                }
            } catch (Throwable unused2) {
            }
        }
    }
}
