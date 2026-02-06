package oOOO0O0O.o0OOOooO;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: oOOO0O0O.o0OOOooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4116HISPj7KHQ7 {
    private String app_namespace_ = "";
    private C4115DxDJysLV5r global_metrics_ = null;
    private List<C4122SJowARcXwM> log_source_metrics_ = new ArrayList();
    private C4119OooO0OO window_ = null;

    public final void BsUTWEAMAI(C4119OooO0OO oooO0OO) {
        this.window_ = oooO0OO;
    }

    public final void DxDJysLV5r(C4115DxDJysLV5r dxDJysLV5r) {
        this.global_metrics_ = dxDJysLV5r;
    }

    public final void HISPj7KHQ7(C4122SJowARcXwM sJowARcXwM) {
        this.log_source_metrics_.add(sJowARcXwM);
    }

    public final C4123Wja3o2vx62 Wja3o2vx62() {
        return new C4123Wja3o2vx62(this.window_, Collections.unmodifiableList(this.log_source_metrics_), this.global_metrics_, this.app_namespace_);
    }

    public final void eyd3OXAZgV(String str) {
        this.app_namespace_ = str;
    }
}
