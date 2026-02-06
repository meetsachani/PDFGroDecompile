package com.bytedance.sdk.component.vDE.Is.Is.Is;

import android.text.TextUtils;
import com.bytedance.sdk.component.vDE.Is.Bm;
import com.bytedance.sdk.component.vDE.Is.eAq;
import com.bytedance.sdk.component.vDE.Is.nO;
import com.bytedance.sdk.component.vDE.Is.rJU;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Da extends Bm {
    public static int Is = -1;
    int EM;
    eAq Eq;
    String eV;
    HttpURLConnection vDE;

    public Da(HttpURLConnection httpURLConnection, eAq eaq) {
        this.EM = Is;
        this.vDE = httpURLConnection;
        this.Eq = eaq;
    }

    public nO Da() {
        if (VH() == null || VH().vDE == null) {
            return null;
        }
        return new nO(VH().vDE);
    }

    public boolean EM() {
        return Eq() >= 200 && Eq() < 300;
    }

    public int Eq() {
        try {
            return this.vDE.getResponseCode();
        } catch (Exception unused) {
            return this.EM;
        }
    }

    public long Is() {
        return 0;
    }

    public eAq VH() {
        return this.Eq;
    }

    public rJU bTR() {
        if (this.vDE == null) {
            return new rJU(new String[0]);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.vDE.getHeaderFields().entrySet()) {
            for (String str : (List) next.getValue()) {
                if (!"Content-Range".equalsIgnoreCase((String) next.getKey()) || Eq() != 206) {
                    arrayList.add(next.getKey());
                    arrayList.add(str);
                }
            }
        }
        return new rJU((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public void close() {
        try {
            rJU().close();
        } catch (Exception unused) {
        }
    }

    public String eV() throws IOException {
        return !TextUtils.isEmpty(this.eV) ? this.eV : this.vDE.getResponseMessage();
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0013 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.bytedance.sdk.component.vDE.Is.sWS rJU() {
        /*
            r3 = this;
            com.bytedance.sdk.component.vDE.Is.eAq r0 = r3.Eq
            if (r0 == 0) goto L_0x000b
            com.bytedance.sdk.component.Eq.Is.Is r0 = r0.vDE
            if (r0 == 0) goto L_0x000b
            r0.PLq()
        L_0x000b:
            com.bytedance.sdk.component.vDE.Is.Is.Is.VH r0 = new com.bytedance.sdk.component.vDE.Is.Is.Is.VH     // Catch:{ Exception -> 0x0013 }
            java.net.HttpURLConnection r1 = r3.vDE     // Catch:{ Exception -> 0x0013 }
            r0.<init>(r1)     // Catch:{ Exception -> 0x0013 }
            goto L_0x0024
        L_0x0013:
            com.bytedance.sdk.component.vDE.Is.Is.Is.VH r0 = new com.bytedance.sdk.component.vDE.Is.Is.Is.VH     // Catch:{ all -> 0x001f }
            java.net.HttpURLConnection r1 = r3.vDE     // Catch:{ all -> 0x001f }
            java.io.InputStream r2 = r1.getErrorStream()     // Catch:{ all -> 0x001f }
            r0.<init>(r1, r2)     // Catch:{ all -> 0x001f }
            goto L_0x0024
        L_0x001f:
            r0 = move-exception
            r0.getMessage()
            r0 = 0
        L_0x0024:
            com.bytedance.sdk.component.vDE.Is.eAq r1 = r3.Eq
            if (r1 == 0) goto L_0x002f
            com.bytedance.sdk.component.Eq.Is.Is r1 = r1.vDE
            if (r1 == 0) goto L_0x002f
            r1.vZ()
        L_0x002f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.vDE.Is.Is.Is.Da.rJU():com.bytedance.sdk.component.vDE.Is.sWS");
    }

    public String toString() {
        return "";
    }

    public long vDE() {
        return 0;
    }

    public Da(int i, String str, eAq eaq) {
        this.eV = str;
        this.Eq = eaq;
        this.EM = i;
    }
}
