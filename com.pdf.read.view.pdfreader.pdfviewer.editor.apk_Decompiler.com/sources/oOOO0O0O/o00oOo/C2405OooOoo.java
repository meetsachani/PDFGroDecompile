package oOOO0O0O.o00OoO;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.o0oo0O0o.OooOO0O;

/* renamed from: oOOO0O0O.o00OoO.OooOoo  reason: case insensitive filesystem */
public final class C2405OooOoo implements o0OoOo0 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C2405OooOoo(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void BsUTWEAMAI(boolean z) {
        switch (this.HISPj7KHQ7) {
            case 0:
                if (z) {
                    ((C2410Oooo0) this.Wja3o2vx62).OooO0oo((C0372OooOO0o) null, 0);
                    return;
                }
                return;
            default:
                OooOO0O oooOO0O = (OooOO0O) this.Wja3o2vx62;
                if (z) {
                    oooOO0O.eyd3OXAZgV(true);
                    return;
                } else {
                    oooOO0O.getClass();
                    return;
                }
        }
    }

    public final void HISPj7KHQ7(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C2410Oooo0 oooo0 = (C2410Oooo0) this.Wja3o2vx62;
                oooo0.OooO0o.HISPj7KHQ7(motionEvent);
                VelocityTracker velocityTracker = oooo0.OooO0Oo;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (oooo0.cWbN6pumKk != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(oooo0.cWbN6pumKk);
                    if (findPointerIndex >= 0) {
                        oooo0.SJowARcXwM(actionMasked);
                    }
                    C0372OooOO0o oooOO0o = oooo0.Wja3o2vx62;
                    if (oooOO0o != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked == 3) {
                                    VelocityTracker velocityTracker2 = oooo0.OooO0Oo;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.clear();
                                    }
                                } else if (actionMasked == 6) {
                                    int actionIndex = motionEvent.getActionIndex();
                                    if (motionEvent.getPointerId(actionIndex) == oooo0.cWbN6pumKk) {
                                        if (actionIndex == 0) {
                                            i = 1;
                                        }
                                        oooo0.cWbN6pumKk = motionEvent.getPointerId(i);
                                        oooo0.OooO(motionEvent, oooo0.OyIbF7L6XB, actionIndex);
                                        return;
                                    }
                                    return;
                                } else {
                                    return;
                                }
                            } else if (findPointerIndex >= 0) {
                                oooo0.OooO(motionEvent, oooo0.OyIbF7L6XB, findPointerIndex);
                                oooo0.OooO0o0(oooOO0o);
                                RecyclerView recyclerView2 = oooo0.OooO0O0;
                                C0404OooO0Oo oooO0Oo = oooo0.OooO0OO;
                                recyclerView2.removeCallbacks(oooO0Oo);
                                oooO0Oo.run();
                                oooo0.OooO0O0.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        oooo0.OooO0oo((C0372OooOO0o) null, 0);
                        oooo0.cWbN6pumKk = -1;
                        return;
                    }
                    return;
                }
                return;
            default:
                OooOO0O oooOO0O = (OooOO0O) this.Wja3o2vx62;
                oooOO0O.getClass();
                int actionMasked2 = motionEvent.getActionMasked();
                if (oooOO0O.OooOO0()) {
                    if (actionMasked2 != 1) {
                        if (actionMasked2 == 2) {
                            oooOO0O.OooO0o0(recyclerView, motionEvent);
                            return;
                        } else if (actionMasked2 != 3) {
                            return;
                        }
                    }
                    oooOO0O.OooO0o(actionMasked2, true);
                    return;
                }
                return;
        }
    }

    public final boolean eyd3OXAZgV(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C2410Oooo0 oooo0 = (C2410Oooo0) this.Wja3o2vx62;
                oooo0.OooO0o.HISPj7KHQ7(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                C2412Oooo00O oooo00O = null;
                if (actionMasked == 0) {
                    oooo0.cWbN6pumKk = motionEvent.getPointerId(0);
                    oooo0.eyd3OXAZgV = motionEvent.getX();
                    oooo0.DxDJysLV5r = motionEvent.getY();
                    VelocityTracker velocityTracker = oooo0.OooO0Oo;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                    }
                    oooo0.OooO0Oo = VelocityTracker.obtain();
                    if (oooo0.Wja3o2vx62 == null) {
                        ArrayList arrayList = oooo0.OooO00o;
                        if (!arrayList.isEmpty()) {
                            View OooO0O0 = oooo0.OooO0O0(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    C2412Oooo00O oooo00O2 = (C2412Oooo00O) arrayList.get(size);
                                    if (oooo00O2.o0000Oo0.itemView == OooO0O0) {
                                        oooo00O = oooo00O2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (oooo00O != null) {
                            oooo0.eyd3OXAZgV -= oooo00O.o0000o0O;
                            oooo0.DxDJysLV5r -= oooo00O.o0000o0o;
                            C0372OooOO0o oooOO0o = oooo00O.o0000Oo0;
                            oooo0.OooO00o(oooOO0o, true);
                            if (oooo0.HISPj7KHQ7.remove(oooOO0o.itemView)) {
                                oooo0.SJowARcXwM.HISPj7KHQ7(oooo0.OooO0O0, oooOO0o);
                            }
                            oooo0.OooO0oo(oooOO0o, oooo00O.o0000Oo);
                            oooo0.OooO(motionEvent, oooo0.OyIbF7L6XB, 0);
                        }
                    }
                } else if (actionMasked == 3 || actionMasked == 1) {
                    oooo0.cWbN6pumKk = -1;
                    oooo0.OooO0oo((C0372OooOO0o) null, 0);
                } else {
                    int i = oooo0.cWbN6pumKk;
                    if (i != -1 && motionEvent.findPointerIndex(i) >= 0) {
                        oooo0.SJowARcXwM(actionMasked);
                    }
                }
                VelocityTracker velocityTracker2 = oooo0.OooO0Oo;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
                return oooo0.Wja3o2vx62 != null;
            default:
                return ((OooOO0O) this.Wja3o2vx62).OooOO0O(recyclerView, motionEvent);
        }
    }
}
