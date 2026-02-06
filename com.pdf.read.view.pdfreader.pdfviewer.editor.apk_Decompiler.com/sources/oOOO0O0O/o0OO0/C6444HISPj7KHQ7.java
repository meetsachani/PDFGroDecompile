package oOOO0O0O.o0oo0;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.OooO0OO;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00OoO.C2446o00000Oo;
import oOOO0O0O.o00oO0o.C3038OoooO;

/* renamed from: oOOO0O0O.o0oo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6444HISPj7KHQ7 {
    @NonNull
    private final List<C6446Wja3o2vx62> mSegments = new ArrayList();

    public final List BsUTWEAMAI() {
        return this.mSegments;
    }

    public final C6446Wja3o2vx62 DxDJysLV5r() {
        if (!this.mSegments.isEmpty()) {
            return (C6446Wja3o2vx62) C3038OoooO.OooO00o(1, this.mSegments);
        }
        return null;
    }

    public final void HISPj7KHQ7(C2446o00000Oo o00000oo) {
        this.mSegments.add(new C6446Wja3o2vx62((OooO0OO) o00000oo.o0000OO));
    }

    public final void Wja3o2vx62(C6446Wja3o2vx62 wja3o2vx62) {
        this.mSegments.add(wja3o2vx62);
    }

    public final void eyd3OXAZgV() {
        this.mSegments.clear();
    }
}
