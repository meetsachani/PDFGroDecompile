package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2380OooO0O0;
import oOOO0O0O.o00OoO.o000oOoO;

public final class Wja3o2vx62 {
    private static final boolean DEBUG = false;
    private static final int REMOVE_STATUS_IN_REMOVE = 1;
    private static final int REMOVE_STATUS_IN_REMOVE_IF_HIDDEN = 2;
    private static final int REMOVE_STATUS_NONE = 0;
    private static final String TAG = "ChildrenHelper";
    public final o000oOoO HISPj7KHQ7;
    public final C2380OooO0O0 Wja3o2vx62;
    public final ArrayList eyd3OXAZgV;
    private int mRemoveStatus = 0;
    private View mViewInRemoveView;

    public Wja3o2vx62(o000oOoO o000oooo) {
        this.HISPj7KHQ7 = o000oooo;
        this.Wja3o2vx62 = new C2380OooO0O0();
        this.eyd3OXAZgV = new ArrayList();
    }

    public final int BsUTWEAMAI() {
        return this.HISPj7KHQ7.HISPj7KHQ7.getChildCount() - this.eyd3OXAZgV.size();
    }

    public final View DxDJysLV5r(int i) {
        return this.HISPj7KHQ7.HISPj7KHQ7.getChildAt(R7N8DF4OVS(i));
    }

    public final void HISPj7KHQ7(View view, int i, boolean z) {
        o000oOoO o000oooo = this.HISPj7KHQ7;
        int childCount = i < 0 ? o000oooo.HISPj7KHQ7.getChildCount() : R7N8DF4OVS(i);
        this.Wja3o2vx62.BsUTWEAMAI(childCount, z);
        if (z) {
            OyIbF7L6XB(view);
        }
        RecyclerView recyclerView = o000oooo.HISPj7KHQ7;
        recyclerView.addView(view, childCount);
        recyclerView.dispatchChildAttached(view);
    }

    public final int OooO00o(View view) {
        int indexOfChild = this.HISPj7KHQ7.HISPj7KHQ7.indexOfChild(view);
        if (indexOfChild == -1) {
            return -1;
        }
        C2380OooO0O0 oooO0O0 = this.Wja3o2vx62;
        if (oooO0O0.DxDJysLV5r(indexOfChild)) {
            return -1;
        }
        return indexOfChild - oooO0O0.Wja3o2vx62(indexOfChild);
    }

    public final boolean OooO0O0(View view) {
        return this.eyd3OXAZgV.contains(view);
    }

    public final void OooO0OO(View view) {
        o000oOoO o000oooo = this.HISPj7KHQ7;
        int i = this.mRemoveStatus;
        if (i == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        } else if (i != 2) {
            try {
                this.mRemoveStatus = 1;
                this.mViewInRemoveView = view;
                int indexOfChild = o000oooo.HISPj7KHQ7.indexOfChild(view);
                if (indexOfChild < 0) {
                    this.mRemoveStatus = 0;
                    this.mViewInRemoveView = null;
                    return;
                }
                if (this.Wja3o2vx62.R7N8DF4OVS(indexOfChild)) {
                    OooO0o(view);
                }
                o000oooo.HISPj7KHQ7(indexOfChild);
                this.mRemoveStatus = 0;
                this.mViewInRemoveView = null;
            } catch (Throwable th) {
                this.mRemoveStatus = 0;
                this.mViewInRemoveView = null;
                throw th;
            }
        } else {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
    }

    public final void OooO0Oo(int i) {
        o000oOoO o000oooo = this.HISPj7KHQ7;
        int i2 = this.mRemoveStatus;
        if (i2 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        } else if (i2 != 2) {
            try {
                int R7N8DF4OVS = R7N8DF4OVS(i);
                View childAt = o000oooo.HISPj7KHQ7.getChildAt(R7N8DF4OVS);
                if (childAt == null) {
                    this.mRemoveStatus = 0;
                    this.mViewInRemoveView = null;
                    return;
                }
                this.mRemoveStatus = 1;
                this.mViewInRemoveView = childAt;
                if (this.Wja3o2vx62.R7N8DF4OVS(R7N8DF4OVS)) {
                    OooO0o(childAt);
                }
                o000oooo.HISPj7KHQ7(R7N8DF4OVS);
                this.mRemoveStatus = 0;
                this.mViewInRemoveView = null;
            } catch (Throwable th) {
                this.mRemoveStatus = 0;
                this.mViewInRemoveView = null;
                throw th;
            }
        } else {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
    }

    public final void OooO0o(View view) {
        if (this.eyd3OXAZgV.remove(view)) {
            o000oOoO o000oooo = this.HISPj7KHQ7;
            o000oooo.getClass();
            C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(o000oooo.HISPj7KHQ7);
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public final boolean OooO0o0(View view) {
        C2380OooO0O0 oooO0O0 = this.Wja3o2vx62;
        o000oOoO o000oooo = this.HISPj7KHQ7;
        int i = this.mRemoveStatus;
        if (i == 1) {
            if (this.mViewInRemoveView == view) {
                return false;
            }
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
        } else if (i != 2) {
            try {
                this.mRemoveStatus = 2;
                int indexOfChild = o000oooo.HISPj7KHQ7.indexOfChild(view);
                if (indexOfChild == -1) {
                    OooO0o(view);
                    this.mRemoveStatus = 0;
                    return true;
                } else if (oooO0O0.DxDJysLV5r(indexOfChild)) {
                    oooO0O0.R7N8DF4OVS(indexOfChild);
                    OooO0o(view);
                    o000oooo.HISPj7KHQ7(indexOfChild);
                    this.mRemoveStatus = 0;
                    return true;
                } else {
                    this.mRemoveStatus = 0;
                    return false;
                }
            } catch (Throwable th) {
                this.mRemoveStatus = 0;
                throw th;
            }
        } else {
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
        }
    }

    public final void OyIbF7L6XB(View view) {
        this.eyd3OXAZgV.add(view);
        o000oOoO o000oooo = this.HISPj7KHQ7;
        o000oooo.getClass();
        C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            childViewHolderInt.onEnteredHiddenState(o000oooo.HISPj7KHQ7);
        }
    }

    public final int R7N8DF4OVS(int i) {
        if (i < 0) {
            return -1;
        }
        int childCount = this.HISPj7KHQ7.HISPj7KHQ7.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            C2380OooO0O0 oooO0O0 = this.Wja3o2vx62;
            int Wja3o2vx622 = i - (i2 - oooO0O0.Wja3o2vx62(i2));
            if (Wja3o2vx622 == 0) {
                while (oooO0O0.DxDJysLV5r(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += Wja3o2vx622;
        }
        return -1;
    }

    public final int SJowARcXwM() {
        return this.HISPj7KHQ7.HISPj7KHQ7.getChildCount();
    }

    public final void Wja3o2vx62(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        o000oOoO o000oooo = this.HISPj7KHQ7;
        int childCount = i < 0 ? o000oooo.HISPj7KHQ7.getChildCount() : R7N8DF4OVS(i);
        this.Wja3o2vx62.BsUTWEAMAI(childCount, z);
        if (z) {
            OyIbF7L6XB(view);
        }
        o000oooo.getClass();
        C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        RecyclerView recyclerView = o000oooo.HISPj7KHQ7;
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached() || childViewHolderInt.shouldIgnore()) {
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Log.d("RecyclerView", "reAttach " + childViewHolderInt);
                }
                childViewHolderInt.clearTmpDetachFlag();
            } else {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(recyclerView, sb));
            }
        } else if (RecyclerView.sDebugAssertionsEnabled) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            sb2.append(", index: ");
            sb2.append(childCount);
            throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(recyclerView, sb2));
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final View cWbN6pumKk(int i) {
        return this.HISPj7KHQ7.HISPj7KHQ7.getChildAt(i);
    }

    public final void eyd3OXAZgV(int i) {
        int R7N8DF4OVS = R7N8DF4OVS(i);
        this.Wja3o2vx62.R7N8DF4OVS(R7N8DF4OVS);
        RecyclerView recyclerView = this.HISPj7KHQ7.HISPj7KHQ7;
        View childAt = recyclerView.getChildAt(R7N8DF4OVS);
        if (childAt != null) {
            C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
            if (childViewHolderInt != null) {
                if (!childViewHolderInt.isTmpDetached() || childViewHolderInt.shouldIgnore()) {
                    if (RecyclerView.sVerboseLoggingEnabled) {
                        Log.d("RecyclerView", "tmpDetach " + childViewHolderInt);
                    }
                    childViewHolderInt.addFlags(256);
                } else {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(childViewHolderInt);
                    throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(recyclerView, sb));
                }
            }
        } else if (RecyclerView.sDebugAssertionsEnabled) {
            throw new IllegalArgumentException(OooOOO0.R7N8DF4OVS(recyclerView, C2371HISPj7KHQ7.OooO(R7N8DF4OVS, "No view at offset ")));
        }
        recyclerView.detachViewFromParent(R7N8DF4OVS);
    }

    public final String toString() {
        return this.Wja3o2vx62.toString() + ", hidden list:" + this.eyd3OXAZgV.size();
    }
}
