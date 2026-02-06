package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.net.HttpURLConnection;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.m  reason: case insensitive filesystem */
public final class C5909m {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f4530b = 0;
    public final C5896l1 a;

    public C5909m(C5896l1 l1Var) {
        C8255OooO0o0.OooOOO0(l1Var, "mResultListener");
        this.a = l1Var;
    }

    public static void a(File file, HttpURLConnection httpURLConnection, BufferedOutputStream bufferedOutputStream) {
        try {
            if (file.exists()) {
                file.delete();
            }
            httpURLConnection.disconnect();
            C5964p9.a((Closeable) bufferedOutputStream);
        } catch (Exception e) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
        }
    }
}
