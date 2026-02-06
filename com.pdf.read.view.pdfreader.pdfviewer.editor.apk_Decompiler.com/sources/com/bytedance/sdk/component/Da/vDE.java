package com.bytedance.sdk.component.Da;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.sWS;
import com.ironsource.d9;

class vDE implements Comparable, Runnable {
    private Thread EM = null;
    private long Eq = 0;
    private Da Is;
    private Is vDE;

    public vDE(Da da, Is is) {
        this.Is = da;
        this.vDE = is;
        this.Eq = SystemClock.uptimeMillis();
    }

    private void Is(String str, String str2, long j) {
    }

    public int compareTo(Object obj) {
        if (obj instanceof vDE) {
            return this.Is.compareTo(((vDE) obj).Is());
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.Is;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r2) {
        /*
            r1 = this;
            boolean r0 = r2 instanceof com.bytedance.sdk.component.Da.vDE
            if (r0 == 0) goto L_0x0016
            com.bytedance.sdk.component.Da.Da r0 = r1.Is
            if (r0 == 0) goto L_0x0016
            com.bytedance.sdk.component.Da.vDE r2 = (com.bytedance.sdk.component.Da.vDE) r2
            com.bytedance.sdk.component.Da.Da r2 = r2.Is()
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0016
            r2 = 1
            return r2
        L_0x0016:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.Da.vDE.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        return this.Is.hashCode();
    }

    public void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        this.EM = Thread.currentThread();
        Da da = this.Is;
        if (da != null) {
            da.run();
        }
        long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
        if (this.vDE != null) {
            EM.Is();
        }
        if (sWS.Is()) {
            Is is = this.vDE;
            if (is != null) {
                is.Is();
            }
            Da da2 = this.Is;
            if (da2 != null) {
                da2.getName();
            }
            String Is2 = this.vDE.Is();
            Is2.getClass();
            String str = "null";
            char c = 65535;
            switch (Is2.hashCode()) {
                case 3107:
                    if (Is2.equals("ad")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3366:
                    if (Is2.equals("io")) {
                        c = 1;
                        break;
                    }
                    break;
                case 107332:
                    if (Is2.equals("log")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3237136:
                    if (Is2.equals(d9.a.f)) {
                        c = 3;
                        break;
                    }
                    break;
                case 212371911:
                    if (Is2.equals("computation")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 3:
                    if (uptimeMillis2 > 2000) {
                        Is is2 = this.vDE;
                        String Is3 = is2 != null ? is2.Is() : str;
                        Da da3 = this.Is;
                        if (da3 != null) {
                            str = da3.getName();
                        }
                        Is(Is3, str, uptimeMillis2);
                        return;
                    }
                    return;
                case 1:
                    if (uptimeMillis2 > 5000) {
                        Is is3 = this.vDE;
                        String Is4 = is3 != null ? is3.Is() : str;
                        Da da4 = this.Is;
                        if (da4 != null) {
                            str = da4.getName();
                        }
                        Is(Is4, str, uptimeMillis2);
                        return;
                    }
                    return;
                case 2:
                    if (uptimeMillis2 > 3000) {
                        Is is4 = this.vDE;
                        String Is5 = is4 != null ? is4.Is() : str;
                        Da da5 = this.Is;
                        if (da5 != null) {
                            str = da5.getName();
                        }
                        Is(Is5, str, uptimeMillis2);
                        return;
                    }
                    return;
                case 4:
                    if (uptimeMillis2 > 1000) {
                        Is is5 = this.vDE;
                        String Is6 = is5 != null ? is5.Is() : str;
                        Da da6 = this.Is;
                        if (da6 != null) {
                            str = da6.getName();
                        }
                        Is(Is6, str, uptimeMillis2);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public Da Is() {
        return this.Is;
    }
}
