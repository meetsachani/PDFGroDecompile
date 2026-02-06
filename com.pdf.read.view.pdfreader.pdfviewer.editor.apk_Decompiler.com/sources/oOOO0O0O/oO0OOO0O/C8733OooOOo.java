package oOOO0O0O.oO0ooO0O;

import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.BsUTWEAMAI;
import kotlinx.serialization.json.DxDJysLV5r;
import kotlinx.serialization.json.HISPj7KHQ7;
import kotlinx.serialization.json.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0.C8620DxDJysLV5r;
import oOOO0O0O.oO0ooO0.C8633OooOO0o;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOOo  reason: case insensitive filesystem */
public final class C8733OooOOo extends C8729OooOOO {
    private boolean isKey = true;
    private String tag;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8733OooOOo(C8639Wja3o2vx62 wja3o2vx62, Function1 function1) {
        super(wja3o2vx62, function1);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        C8255OooO0o0.OooOOO0(function1, "nodeConsumer");
    }

    public final Wja3o2vx62 Oooo00o() {
        return new DxDJysLV5r(Oooo0OO());
    }

    public final void Oooo0O0(String str, Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "element");
        if (!this.isKey) {
            Map Oooo0OO = Oooo0OO();
            String str2 = this.tag;
            if (str2 != null) {
                Oooo0OO.put(str2, wja3o2vx62);
                this.isKey = true;
                return;
            }
            C8255OooO0o0.Ooooo00("tag");
            throw null;
        } else if (wja3o2vx62 instanceof BsUTWEAMAI) {
            this.tag = ((BsUTWEAMAI) wja3o2vx62).HISPj7KHQ7();
            this.isKey = false;
        } else if (wja3o2vx62 instanceof DxDJysLV5r) {
            throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Wja3o2vx62(C8633OooOO0o.HISPj7KHQ7.getDescriptor());
        } else if (wja3o2vx62 instanceof HISPj7KHQ7) {
            throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Wja3o2vx62(C8620DxDJysLV5r.HISPj7KHQ7.getDescriptor());
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }
}
