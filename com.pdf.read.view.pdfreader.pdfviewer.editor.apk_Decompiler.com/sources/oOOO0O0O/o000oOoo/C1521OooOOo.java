package oOOO0O0O.o000Oooo;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* renamed from: oOOO0O0O.o000Oooo.OooOOo  reason: case insensitive filesystem */
public final class C1521OooOOo {
    private boolean mIsNestedScrollingEnabled;
    private ViewParent mNestedScrollingParentNonTouch;
    private ViewParent mNestedScrollingParentTouch;
    private int[] mTempNestedScrollConsumed;
    private final View mView;

    public C1521OooOOo(View view) {
        this.mView = view;
    }

    public final boolean BsUTWEAMAI(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent R7N8DF4OVS;
        int i6;
        int i7;
        int[] iArr3;
        int[] iArr4 = iArr;
        int i8 = i5;
        if (!this.mIsNestedScrollingEnabled || (R7N8DF4OVS = R7N8DF4OVS(i8)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr4 != null) {
                iArr4[0] = 0;
                iArr4[1] = 0;
            }
            return false;
        }
        if (iArr4 != null) {
            this.mView.getLocationInWindow(iArr4);
            i7 = iArr4[0];
            i6 = iArr4[1];
        } else {
            i7 = 0;
            i6 = 0;
        }
        if (iArr2 == null) {
            if (this.mTempNestedScrollConsumed == null) {
                this.mTempNestedScrollConsumed = new int[2];
            }
            int[] iArr5 = this.mTempNestedScrollConsumed;
            iArr5[0] = 0;
            iArr5[1] = 0;
            iArr3 = iArr5;
        } else {
            iArr3 = iArr2;
        }
        View view = this.mView;
        if (R7N8DF4OVS instanceof OooOo00) {
            ((OooOo00) R7N8DF4OVS).DxDJysLV5r(view, i, i2, i3, i4, i5, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i3;
            iArr3[1] = iArr3[1] + i4;
            if (R7N8DF4OVS instanceof C1523OooOOoo) {
                ((C1523OooOOoo) R7N8DF4OVS).BsUTWEAMAI(view, i, i2, i3, i4, i5);
            } else if (i8 == 0) {
                try {
                    R7N8DF4OVS.onNestedScroll(view, i, i2, i3, i4);
                } catch (AbstractMethodError e) {
                    Log.e("ViewParentCompat", "ViewParent " + R7N8DF4OVS + " does not implement interface method onNestedScroll", e);
                }
            }
        }
        if (iArr4 != null) {
            this.mView.getLocationInWindow(iArr4);
            iArr4[0] = iArr4[0] - i7;
            iArr4[1] = iArr4[1] - i6;
        }
        return true;
    }

    public final void DxDJysLV5r(int[] iArr, int i, int i2, int i3) {
        BsUTWEAMAI(0, i, 0, i2, (int[]) null, i3, iArr);
    }

    public final boolean HISPj7KHQ7(float f, float f2, boolean z) {
        ViewParent R7N8DF4OVS;
        if (!this.mIsNestedScrollingEnabled || (R7N8DF4OVS = R7N8DF4OVS(0)) == null) {
            return false;
        }
        try {
            return R7N8DF4OVS.onNestedFling(this.mView, f, f2, z);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", "ViewParent " + R7N8DF4OVS + " does not implement interface method onNestedFling", e);
            return false;
        }
    }

    public final boolean OooO00o(int i, int i2) {
        boolean z;
        if (cWbN6pumKk(i2)) {
            return true;
        }
        if (this.mIsNestedScrollingEnabled) {
            View view = this.mView;
            for (ViewParent parent = this.mView.getParent(); parent != null; parent = parent.getParent()) {
                View view2 = this.mView;
                boolean z2 = parent instanceof C1523OooOOoo;
                if (z2) {
                    z = ((C1523OooOOoo) parent).R7N8DF4OVS(view, view2, i, i2);
                } else {
                    if (i2 == 0) {
                        try {
                            z = parent.onStartNestedScroll(view, view2, i);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e);
                        }
                    }
                    z = false;
                }
                if (z) {
                    if (i2 == 0) {
                        this.mNestedScrollingParentTouch = parent;
                    } else if (i2 == 1) {
                        this.mNestedScrollingParentNonTouch = parent;
                    }
                    View view3 = this.mView;
                    if (z2) {
                        ((C1523OooOOoo) parent).Wja3o2vx62(view, view3, i, i2);
                    } else if (i2 == 0) {
                        try {
                            parent.onNestedScrollAccepted(view, view3, i);
                        } catch (AbstractMethodError e2) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e2);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
        }
        return false;
    }

    public final void OooO0O0(int i) {
        ViewParent R7N8DF4OVS = R7N8DF4OVS(i);
        if (R7N8DF4OVS != null) {
            View view = this.mView;
            if (R7N8DF4OVS instanceof C1523OooOOoo) {
                ((C1523OooOOoo) R7N8DF4OVS).HISPj7KHQ7(i, view);
            } else if (i == 0) {
                try {
                    R7N8DF4OVS.onStopNestedScroll(view);
                } catch (AbstractMethodError e) {
                    Log.e("ViewParentCompat", "ViewParent " + R7N8DF4OVS + " does not implement interface method onStopNestedScroll", e);
                }
            }
            if (i == 0) {
                this.mNestedScrollingParentTouch = null;
            } else if (i == 1) {
                this.mNestedScrollingParentNonTouch = null;
            }
        }
    }

    public final void OyIbF7L6XB(boolean z) {
        if (this.mIsNestedScrollingEnabled) {
            View view = this.mView;
            int i = C1550OoooOo0.HISPj7KHQ7;
            C1545OoooO00.OooO0oO(view);
        }
        this.mIsNestedScrollingEnabled = z;
    }

    public final ViewParent R7N8DF4OVS(int i) {
        if (i == 0) {
            return this.mNestedScrollingParentTouch;
        }
        if (i != 1) {
            return null;
        }
        return this.mNestedScrollingParentNonTouch;
    }

    public final boolean SJowARcXwM() {
        return this.mIsNestedScrollingEnabled;
    }

    public final boolean Wja3o2vx62(float f, float f2) {
        ViewParent R7N8DF4OVS;
        if (!this.mIsNestedScrollingEnabled || (R7N8DF4OVS = R7N8DF4OVS(0)) == null) {
            return false;
        }
        try {
            return R7N8DF4OVS.onNestedPreFling(this.mView, f, f2);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", "ViewParent " + R7N8DF4OVS + " does not implement interface method onNestedPreFling", e);
            return false;
        }
    }

    public final boolean cWbN6pumKk(int i) {
        return R7N8DF4OVS(i) != null;
    }

    public final boolean eyd3OXAZgV(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent R7N8DF4OVS;
        int i4;
        int i5;
        int[] iArr3;
        int i6 = i;
        int i7 = i2;
        int[] iArr4 = iArr2;
        int i8 = i3;
        if (!this.mIsNestedScrollingEnabled || (R7N8DF4OVS = R7N8DF4OVS(i8)) == null) {
            return false;
        }
        if (i6 != 0 || i7 != 0) {
            if (iArr4 != null) {
                this.mView.getLocationInWindow(iArr4);
                i5 = iArr4[0];
                i4 = iArr4[1];
            } else {
                i5 = 0;
                i4 = 0;
            }
            if (iArr == null) {
                if (this.mTempNestedScrollConsumed == null) {
                    this.mTempNestedScrollConsumed = new int[2];
                }
                iArr3 = this.mTempNestedScrollConsumed;
            } else {
                iArr3 = iArr;
            }
            iArr3[0] = 0;
            iArr3[1] = 0;
            View view = this.mView;
            if (R7N8DF4OVS instanceof C1523OooOOoo) {
                ((C1523OooOOoo) R7N8DF4OVS).eyd3OXAZgV(view, i, i2, iArr3, i3);
            } else if (i8 == 0) {
                try {
                    R7N8DF4OVS.onNestedPreScroll(view, i, i7, iArr3);
                } catch (AbstractMethodError e) {
                    Log.e("ViewParentCompat", "ViewParent " + R7N8DF4OVS + " does not implement interface method onNestedPreScroll", e);
                }
            }
            if (iArr4 != null) {
                this.mView.getLocationInWindow(iArr4);
                iArr4[0] = iArr4[0] - i5;
                iArr4[1] = iArr4[1] - i4;
            }
            return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
        } else if (iArr4 == null) {
            return false;
        } else {
            iArr4[0] = 0;
            iArr4[1] = 0;
            return false;
        }
    }
}
