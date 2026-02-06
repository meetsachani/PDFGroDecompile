package oOOO0O0O.o00o00o;

import android.os.Build;

/* renamed from: oOOO0O0O.o00o00o.Wja3o2vx62  reason: case insensitive filesystem */
public class C2748Wja3o2vx62 extends C2750eyd3OXAZgV {
    public final /* synthetic */ int HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2748Wja3o2vx62(String str, String str2, int i) {
        super(str, str2);
        this.HISPj7KHQ7 = i;
    }

    public final boolean Wja3o2vx62() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return true;
            case 1:
                return true;
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                return true;
            case 5:
                return true;
            default:
                return Build.VERSION.SDK_INT >= 29;
        }
    }
}
