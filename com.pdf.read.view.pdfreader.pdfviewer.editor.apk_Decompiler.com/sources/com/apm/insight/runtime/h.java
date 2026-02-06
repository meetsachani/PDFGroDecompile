package com.apm.insight.runtime;

import android.text.TextUtils;
import com.apm.insight.a;
import com.apm.insight.b.h;
import com.apm.insight.c;
import com.apm.insight.e;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.json.JSONArray;

public final class h {
    private static h.a a;

    public static void a(h.a aVar) {
        a = aVar;
    }

    private static JSONArray b(String str) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            bufferedReader = new BufferedReader(new FileReader(str));
            try {
                File file = new File(str);
                if (file.length() > 512000) {
                    bufferedReader.skip(file.length() - 512000);
                }
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        jSONArray.put(readLine);
                    } else {
                        a.a((Closeable) bufferedReader);
                        return jSONArray;
                    }
                }
            } catch (IOException e) {
                e = e;
                try {
                    e.printStackTrace();
                    a.a((Closeable) bufferedReader);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    a.a((Closeable) bufferedReader2);
                    throw th;
                }
            }
        } catch (IOException e2) {
            e = e2;
            bufferedReader = null;
            e.printStackTrace();
            a.a((Closeable) bufferedReader);
            return null;
        } catch (Throwable th2) {
            th = th2;
            a.a((Closeable) bufferedReader2);
            throw th;
        }
    }

    public static JSONArray a(String str) {
        if (!e.v()) {
            return null;
        }
        if (a != null && e.f().equals(str)) {
            try {
                return b(a.b());
            } catch (Throwable th) {
                c.a();
                j.a(th, "NPTH_CATCH");
            }
        }
        try {
            return b(a.a(str, e.i().getLogcatDumpCount(), e.i().getLogcatLevel()).getAbsolutePath());
        } catch (Throwable th2) {
            c.a();
            j.a(th2, "NPTH_CATCH");
            return null;
        }
    }
}
