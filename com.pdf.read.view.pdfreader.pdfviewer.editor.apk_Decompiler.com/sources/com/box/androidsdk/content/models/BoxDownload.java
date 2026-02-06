package com.box.androidsdk.content.models;

import com.box.androidsdk.content.utils.HISPj7KHQ7;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import java.io.File;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class BoxDownload extends BoxJsonObject {
    public BoxDownload(String str, long j, String str2, String str3, String str4, String str5) {
        if (!HISPj7KHQ7.BsUTWEAMAI(str)) {
            a(str);
        }
        a("content_length", Long.valueOf(j));
        if (!HISPj7KHQ7.BsUTWEAMAI(str2)) {
            a(FirebaseAnalytics.Param.CONTENT_TYPE, str2);
        }
        if (!HISPj7KHQ7.BsUTWEAMAI(str3)) {
            b(str3);
        }
        if (!HISPj7KHQ7.BsUTWEAMAI(str4)) {
            a("date", str4);
        }
        if (!HISPj7KHQ7.BsUTWEAMAI(str5)) {
            a("expiration", str5);
        }
    }

    public String a() {
        return g(DownloadModel.FILE_NAME);
    }

    public File b() {
        return null;
    }

    public void a(String str) {
        String str2;
        for (String trim : str.split(";")) {
            String trim2 = trim.trim();
            if (trim2.startsWith("filename=")) {
                if (trim2.endsWith("\"")) {
                    str2 = C0810OooO0o.SJowARcXwM(1, trim2.indexOf("\"") + 1, trim2);
                } else {
                    str2 = trim2.substring(9);
                }
                a(DownloadModel.FILE_NAME, str2);
            }
        }
    }

    public void b(String str) {
        int lastIndexOf = str.lastIndexOf(RemoteSettings.FORWARD_SLASH_STRING);
        int indexOf = str.indexOf("-");
        a("start_range", Long.valueOf(Long.parseLong(str.substring(str.indexOf("bytes") + 6, indexOf))));
        a("end_range", Long.valueOf(Long.parseLong(str.substring(indexOf + 1, lastIndexOf))));
        a("total_range", Long.valueOf(Long.parseLong(str.substring(lastIndexOf + 1))));
    }
}
