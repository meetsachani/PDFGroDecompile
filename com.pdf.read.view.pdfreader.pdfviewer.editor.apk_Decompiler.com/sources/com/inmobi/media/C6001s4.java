package com.inmobi.media;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.Regex;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.s4  reason: case insensitive filesystem */
public abstract class C6001s4 {
    public static final /* synthetic */ int a = 0;

    public static final ArrayList a(Context context) {
        File databasePath;
        C8255OooO0o0.OooOOO0(context, "context");
        ArrayList arrayList = new ArrayList();
        String[] databaseList = context.databaseList();
        if (!(databaseList == null || databaseList.length == 0)) {
            for (String str : databaseList) {
                C8255OooO0o0.OooOO0(str);
                if (new Regex("com\\.im_([0-9]+\\.){3}db").matches(str)) {
                    int i = C6028u3.a;
                    if (!str.equals("com.im_10.8.3.db") && (databasePath = context.getDatabasePath(str)) != null && databasePath.exists() && !context.deleteDatabase(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    public static final boolean b(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        for (String deleteSharedPreferences : OooOO0O.o00Ooo("com.im.keyValueStore.carb_store", "com.im.keyValueStore.aes_key_store", "com.im.keyValueStore.mraid_js_store", "com.im.keyValueStore.omid_js_store", "com.im.keyValueStore.user_info_store", "com.im.keyValueStore.coppa_store", "com.im.keyValueStore.gesture_info_store", "com.im.keyValueStore.display_info_store", "com.im.keyValueStore.unified_id_info_store", "com.im.keyValueStore.app_bundle_store", "com.im.keyValueStore.pub_signals_store", "com.im.keyValueStore.CrashSession-store")) {
            context.deleteSharedPreferences(deleteSharedPreferences);
        }
        return !a(context).isEmpty();
    }

    public static final void a(File file) {
        C8255OooO0o0.OooOOO0(file, "path");
        try {
            if (file.exists()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    for (File file2 : listFiles) {
                        if (file2.isDirectory()) {
                            a(file2);
                        } else if (file2.delete()) {
                            file2.getName();
                        }
                    }
                }
                if (file.delete()) {
                    file.getName();
                }
            }
        } catch (Exception unused) {
        }
    }
}
