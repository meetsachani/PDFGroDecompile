package com.iab.omid.library.vungle.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

public abstract class b extends AsyncTask<Object, Void, String> {
    private a a;

    /* renamed from: b  reason: collision with root package name */
    protected final C0124b f4310b;

    public interface a {
        void a(b bVar);
    }

    /* renamed from: com.iab.omid.library.vungle.walking.async.b$b  reason: collision with other inner class name */
    public interface C0124b {
        JSONObject a();

        void a(JSONObject jSONObject);
    }

    public b(C0124b bVar) {
        this.f4310b = bVar;
    }

    public void a(a aVar) {
        this.a = aVar;
    }

    /* renamed from: a */
    public void onPostExecute(String str) {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public void a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
