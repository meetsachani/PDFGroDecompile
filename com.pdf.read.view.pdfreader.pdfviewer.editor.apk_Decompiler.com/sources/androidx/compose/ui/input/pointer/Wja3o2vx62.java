package androidx.compose.ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.ui.node.R7N8DF4OVS;
import java.util.List;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.o000OO.C1418OooOOOo;
import oOOO0O0O.o000OO.OooO0O0;
import oOOO0O0O.o000OO.OooOOO0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 extends OooOOO0 {
    public final /* synthetic */ C1418OooOOOo o0000OO0;
    /* access modifiers changed from: private */
    public PointerInteropFilter$DispatchToViewState state = PointerInteropFilter$DispatchToViewState.Unknown;

    public Wja3o2vx62(C1418OooOOOo oooOOOo) {
        this.o0000OO0 = oooOOOo;
    }

    public final void Oooooo(OooO0O0 oooO0O0, PointerEventPass pointerEventPass, long j) {
        boolean z;
        C8255OooO0o0.OooOOO0(oooO0O0, "pointerEvent");
        C8255OooO0o0.OooOOO0(pointerEventPass, "pass");
        List Wja3o2vx62 = oooO0O0.Wja3o2vx62();
        int i = 0;
        if (!this.o0000OO0.R7N8DF4OVS()) {
            int size = Wja3o2vx62.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    z = false;
                    break;
                }
                C1415OooO0oO oooO0oO = (C1415OooO0oO) Wja3o2vx62.get(i2);
                if (C4651Wja3o2vx62.OooO0oO(oooO0oO) || C4651Wja3o2vx62.OooO(oooO0oO)) {
                    break;
                }
                i2++;
            }
        }
        z = true;
        if (this.state != PointerInteropFilter$DispatchToViewState.NotDispatching) {
            if (pointerEventPass == PointerEventPass.Initial && z) {
                ooOO(oooO0O0);
            }
            if (pointerEventPass == PointerEventPass.Final && !z) {
                ooOO(oooO0O0);
            }
        }
        if (pointerEventPass == PointerEventPass.Final) {
            int size2 = Wja3o2vx62.size();
            while (i < size2) {
                if (C4651Wja3o2vx62.OooO((C1415OooO0oO) Wja3o2vx62.get(i))) {
                    i++;
                } else {
                    return;
                }
            }
            o00O0O();
        }
    }

    public final void Oooooo0() {
        if (this.state == PointerInteropFilter$DispatchToViewState.Dispatching) {
            long uptimeMillis = SystemClock.uptimeMillis();
            PointerInteropFilter$pointerInputFilter$1$onCancel$1 pointerInteropFilter$pointerInputFilter$1$onCancel$1 = new PointerInteropFilter$pointerInputFilter$1$onCancel$1(this.o0000OO0);
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            obtain.setSource(0);
            pointerInteropFilter$pointerInputFilter$1$onCancel$1.invoke(obtain);
            obtain.recycle();
            o00O0O();
        }
    }

    public final void o00O0O() {
        this.state = PointerInteropFilter$DispatchToViewState.Unknown;
        this.o0000OO0.SJowARcXwM(false);
    }

    public final void ooOO(OooO0O0 oooO0O0) {
        List Wja3o2vx62 = oooO0O0.Wja3o2vx62();
        int size = Wja3o2vx62.size();
        int i = 0;
        while (true) {
            C1418OooOOOo oooOOOo = this.o0000OO0;
            if (i >= size) {
                C1174OooO0Oo OooooO0 = OooooO0();
                if (OooooO0 != null) {
                    int i2 = eyd3OXAZgV.HISPj7KHQ7;
                    C5505OooOOO0.o0000OO(oooO0O0, ((R7N8DF4OVS) OooooO0).o0000(eyd3OXAZgV.Zero), new PointerInteropFilter$pointerInputFilter$1$dispatchToView$3(this, oooOOOo), false);
                    if (this.state == PointerInteropFilter$DispatchToViewState.Dispatching) {
                        int size2 = Wja3o2vx62.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            ((C1415OooO0oO) Wja3o2vx62.get(i3)).HISPj7KHQ7();
                        }
                        oOOO0O0O.o000OO.R7N8DF4OVS eyd3OXAZgV = oooO0O0.eyd3OXAZgV();
                        if (eyd3OXAZgV != null) {
                            eyd3OXAZgV.BsUTWEAMAI(true ^ oooOOOo.R7N8DF4OVS());
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("layoutCoordinates not set".toString());
            } else if (((C1415OooO0oO) Wja3o2vx62.get(i)).OooO0OO()) {
                if (this.state == PointerInteropFilter$DispatchToViewState.Dispatching) {
                    C1174OooO0Oo OooooO02 = OooooO0();
                    if (OooooO02 != null) {
                        int i4 = eyd3OXAZgV.HISPj7KHQ7;
                        C5505OooOOO0.o0000OO(oooO0O0, ((R7N8DF4OVS) OooooO02).o0000(eyd3OXAZgV.Zero), new PointerInteropFilter$pointerInputFilter$1$dispatchToView$2(oooOOOo), true);
                    } else {
                        throw new IllegalStateException("layoutCoordinates not set".toString());
                    }
                }
                this.state = PointerInteropFilter$DispatchToViewState.NotDispatching;
                return;
            } else {
                i++;
            }
        }
    }
}
