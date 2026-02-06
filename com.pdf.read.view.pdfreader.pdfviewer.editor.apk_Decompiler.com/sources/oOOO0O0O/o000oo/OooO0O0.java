package oOOO0O0O.o000OO;

import android.view.MotionEvent;
import java.util.List;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0O0 {
    private final int buttons;
    private final List<C1415OooO0oO> changes;
    private final R7N8DF4OVS internalPointerEvent;
    private final int keyboardModifiers;
    private int type;

    public OooO0O0(List list, R7N8DF4OVS r7n8df4ovs) {
        int i;
        C8255OooO0o0.OooOOO0(list, "changes");
        this.changes = list;
        this.internalPointerEvent = r7n8df4ovs;
        MotionEvent DxDJysLV5r = DxDJysLV5r();
        int i2 = 0;
        this.buttons = DxDJysLV5r != null ? DxDJysLV5r.getButtonState() : 0;
        MotionEvent DxDJysLV5r2 = DxDJysLV5r();
        this.keyboardModifiers = DxDJysLV5r2 != null ? DxDJysLV5r2.getMetaState() : 0;
        MotionEvent DxDJysLV5r3 = DxDJysLV5r();
        if (DxDJysLV5r3 == null) {
            int size = list.size();
            while (true) {
                if (i2 >= size) {
                    i = OooO0OO.Move;
                    break;
                }
                C1415OooO0oO oooO0oO = (C1415OooO0oO) list.get(i2);
                if (C4651Wja3o2vx62.OooO(oooO0oO)) {
                    i = OooO0OO.Release;
                    break;
                } else if (C4651Wja3o2vx62.OooO0oO(oooO0oO)) {
                    i = OooO0OO.Press;
                    break;
                } else {
                    i2++;
                }
            }
        } else {
            int actionMasked = DxDJysLV5r3.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        switch (actionMasked) {
                            case 5:
                                break;
                            case 6:
                                break;
                            case 7:
                                break;
                            case 8:
                                i = OooO0OO.Scroll;
                                break;
                            case 9:
                                i = OooO0OO.Enter;
                                break;
                            case 10:
                                i = OooO0OO.Exit;
                                break;
                            default:
                                i = OooO0OO.Unknown;
                                break;
                        }
                    }
                    i = OooO0OO.Move;
                }
                i = OooO0OO.Release;
            }
            i = OooO0OO.Press;
        }
        this.type = i;
    }

    public final int BsUTWEAMAI() {
        return this.type;
    }

    public final MotionEvent DxDJysLV5r() {
        R7N8DF4OVS r7n8df4ovs = this.internalPointerEvent;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.Wja3o2vx62();
        }
        return null;
    }

    public final int HISPj7KHQ7() {
        return this.buttons;
    }

    public final void R7N8DF4OVS(int i) {
        this.type = i;
    }

    public final List Wja3o2vx62() {
        return this.changes;
    }

    public final R7N8DF4OVS eyd3OXAZgV() {
        return this.internalPointerEvent;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public OooO0O0(List list) {
        this(list, (R7N8DF4OVS) null);
        C8255OooO0o0.OooOOO0(list, "changes");
    }
}
