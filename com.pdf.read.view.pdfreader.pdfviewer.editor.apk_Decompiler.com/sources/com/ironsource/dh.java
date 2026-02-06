package com.ironsource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

public class dh extends FrameLayout implements di {

    /* renamed from: b  reason: collision with root package name */
    private static final String f4701b = "IronSourceAdContainer";
    /* access modifiers changed from: private */
    public ih a;

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f4702b;

        public a(String str, String str2) {
            this.a = str;
            this.f4702b = str2;
        }

        public void run() {
            dh dhVar = dh.this;
            dhVar.removeView(dhVar.a.getPresentingView());
            dh.this.a.a(this.a, this.f4702b);
            ih unused = dh.this.a = null;
        }
    }

    public dh(Context context) {
        super(context);
    }

    private void b() throws Exception {
        JSONObject jSONObject;
        try {
            jSONObject = this.a.c().a().getJSONObject(ch.p).getJSONObject(ch.s);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            jSONObject = new JSONObject();
        }
        jSONObject.put("adViewId", this.a.b());
        this.a.c().a(d9.g.S, jSONObject);
    }

    public void c(JSONObject jSONObject, String str, String str2) throws JSONException {
        this.a.c(jSONObject, str, str2);
    }

    public WebView getPresentingView() {
        return this.a.getPresentingView();
    }

    public bh getSize() {
        ih ihVar = this.a;
        return ihVar != null ? ihVar.d() : new bh();
    }

    public void onVisibilityChanged(View view, int i) {
        Logger.i(f4701b, "onVisibilityChanged: " + i);
        ih ihVar = this.a;
        if (ihVar != null) {
            try {
                ihVar.c().a(ch.k, i, isShown());
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public void onWindowVisibilityChanged(int i) {
        Logger.i(f4701b, "onWindowVisibilityChanged: " + i);
        ih ihVar = this.a;
        if (ihVar != null) {
            try {
                ihVar.c().a(ch.l, i, isShown());
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public dh(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void b(JSONObject jSONObject, String str, String str2) {
        this.a.b(jSONObject, str, str2);
    }

    public dh(ih ihVar, Context context) {
        super(context);
        setLayoutParams(new FrameLayout.LayoutParams(ihVar.d().c(), ihVar.d().a()));
        this.a = ihVar;
        addView(ihVar.getPresentingView());
    }

    public void a() throws Exception {
        ih ihVar = this.a;
        if (ihVar == null || ihVar.c() == null) {
            throw new Exception("mAdPresenter or mAdPresenter.getAdViewLogic() are null");
        }
        b();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            com.ironsource.ih r0 = r2.a     // Catch:{ all -> 0x0029 }
            if (r0 == 0) goto L_0x002b
            com.ironsource.gh r0 = r0.c()     // Catch:{ all -> 0x0029 }
            if (r0 == 0) goto L_0x002b
            com.ironsource.ih r0 = r2.a     // Catch:{ all -> 0x0029 }
            android.webkit.WebView r0 = r0.getPresentingView()     // Catch:{ all -> 0x0029 }
            if (r0 != 0) goto L_0x0014
            goto L_0x002b
        L_0x0014:
            com.ironsource.ih r0 = r2.a     // Catch:{ all -> 0x0029 }
            com.ironsource.gh r0 = r0.c()     // Catch:{ all -> 0x0029 }
            r0.e()     // Catch:{ all -> 0x0029 }
            com.ironsource.pg r0 = com.ironsource.pg.a     // Catch:{ all -> 0x0029 }
            com.ironsource.dh$a r1 = new com.ironsource.dh$a     // Catch:{ all -> 0x0029 }
            r1.<init>(r3, r4)     // Catch:{ all -> 0x0029 }
            r0.d(r1)     // Catch:{ all -> 0x0029 }
            monitor-exit(r2)
            return
        L_0x0029:
            r3 = move-exception
            goto L_0x002d
        L_0x002b:
            monitor-exit(r2)
            return
        L_0x002d:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.dh.a(java.lang.String, java.lang.String):void");
    }

    public void a(String str, String str2, String str3) {
        ih ihVar = this.a;
        if (ihVar != null) {
            ihVar.a(str, str2, str3);
        }
    }

    public void a(JSONObject jSONObject, String str, String str2) {
        this.a.a(jSONObject, str, str2);
    }
}
