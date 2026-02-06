package com.bytedance.sdk.component.adexpress.vDE;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.vDE.nO;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class eAq implements nO.Is {
    private AtomicBoolean EM = new AtomicBoolean(false);
    private VH Eq;
    sWS Is;
    @NonNull
    private List<nO> vDE;

    public eAq(List<nO> list, VH vh) {
        this.vDE = list;
        this.Eq = vh;
    }

    public boolean Eq() {
        return this.EM.get();
    }

    /* JADX WARNING: Removed duplicated region for block: B:1:0x000b A[LOOP:0: B:1:0x000b->B:4:0x001b, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is() {
        /*
            r2 = this;
            com.bytedance.sdk.component.adexpress.vDE.VH r0 = r2.Eq
            r0.EM()
            java.util.List<com.bytedance.sdk.component.adexpress.vDE.nO> r0 = r2.vDE
            java.util.Iterator r0 = r0.iterator()
        L_0x000b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x001d
            java.lang.Object r1 = r0.next()
            com.bytedance.sdk.component.adexpress.vDE.nO r1 = (com.bytedance.sdk.component.adexpress.vDE.nO) r1
            boolean r1 = r1.Is(r2)
            if (r1 == 0) goto L_0x000b
        L_0x001d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.vDE.eAq.Is():void");
    }

    public boolean vDE(nO nOVar) {
        int indexOf = this.vDE.indexOf(nOVar);
        return indexOf < this.vDE.size() - 1 && indexOf >= 0;
    }

    public sWS vDE() {
        return this.Is;
    }

    public void Is(nO nOVar) {
        int indexOf = this.vDE.indexOf(nOVar);
        if (indexOf >= 0) {
            do {
                indexOf++;
                if (indexOf >= this.vDE.size() || this.vDE.get(indexOf).Is(this)) {
                }
                indexOf++;
                return;
            } while (this.vDE.get(indexOf).Is(this));
        }
    }

    public void Is(sWS sws) {
        this.Is = sws;
    }

    public void Is(boolean z) {
        this.EM.getAndSet(z);
    }
}
