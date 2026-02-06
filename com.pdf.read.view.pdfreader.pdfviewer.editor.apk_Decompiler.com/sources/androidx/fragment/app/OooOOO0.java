package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;
import oOOO0O0O.o000ooo0.C1845OooOoO0;
import oOOO0O0O.o000ooo0.OooOo;
import oOOO0O0O.o0oOoooo.C6441HISPj7KHQ7;

public abstract class OooOOO0 extends PagerAdapter {
    private static final boolean DEBUG = false;
    private static final String TAG = "FragmentPagerAdapter";
    private final int mBehavior;
    private C1845OooOoO0 mCurTransaction = null;
    private Fragment mCurrentPrimaryItem = null;
    private boolean mExecutingFinishUpdate;
    private final OooOO0O mFragmentManager;

    public OooOOO0(OooOO0O oooOO0O) {
        this.mFragmentManager = oooOO0O;
        this.mBehavior = 0;
    }

    public abstract C6441HISPj7KHQ7 HISPj7KHQ7(int i);

    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.mCurTransaction == null) {
            OooOO0O oooOO0O = this.mFragmentManager;
            oooOO0O.getClass();
            this.mCurTransaction = new HISPj7KHQ7(oooOO0O);
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.mCurTransaction;
        hISPj7KHQ7.getClass();
        OooOO0O oooOO0O2 = fragment.mFragmentManager;
        if (oooOO0O2 == null || oooOO0O2 == hISPj7KHQ7.OooO0oo) {
            hISPj7KHQ7.Wja3o2vx62(new OooOo(fragment, 6));
            if (fragment.equals(this.mCurrentPrimaryItem)) {
                this.mCurrentPrimaryItem = null;
                return;
            }
            return;
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: finally extract failed */
    public final void finishUpdate(ViewGroup viewGroup) {
        C1845OooOoO0 oooOoO0 = this.mCurTransaction;
        if (oooOoO0 != null) {
            if (!this.mExecutingFinishUpdate) {
                try {
                    this.mExecutingFinishUpdate = true;
                    HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) oooOoO0;
                    if (!hISPj7KHQ7.cWbN6pumKk) {
                        hISPj7KHQ7.SJowARcXwM = false;
                        hISPj7KHQ7.OooO0oo.OooOoo0(hISPj7KHQ7, true);
                        this.mExecutingFinishUpdate = false;
                    } else {
                        throw new IllegalStateException("This transaction is already being added to the back stack");
                    }
                } catch (Throwable th) {
                    this.mExecutingFinishUpdate = false;
                    throw th;
                }
            }
            this.mCurTransaction = null;
        }
    }

    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        if (this.mCurTransaction == null) {
            OooOO0O oooOO0O = this.mFragmentManager;
            oooOO0O.getClass();
            this.mCurTransaction = new HISPj7KHQ7(oooOO0O);
        }
        long j = (long) i;
        int id = viewGroup.getId();
        Fragment Oooo00O = this.mFragmentManager.Oooo00O("android:switcher:" + id + ":" + j);
        if (Oooo00O != null) {
            C1845OooOoO0 oooOoO0 = this.mCurTransaction;
            oooOoO0.getClass();
            oooOoO0.Wja3o2vx62(new OooOo(Oooo00O, 7));
        } else {
            Oooo00O = HISPj7KHQ7(i);
            C1845OooOoO0 oooOoO02 = this.mCurTransaction;
            int id2 = viewGroup.getId();
            int id3 = viewGroup.getId();
            oooOoO02.eyd3OXAZgV(id2, Oooo00O, "android:switcher:" + id3 + ":" + j, 1);
        }
        if (Oooo00O != this.mCurrentPrimaryItem) {
            Oooo00O.setMenuVisibility(false);
            if (this.mBehavior == 1) {
                this.mCurTransaction.DxDJysLV5r(Oooo00O, Lifecycle.State.STARTED);
            } else {
                Oooo00O.setUserVisibleHint(false);
            }
        }
        return Oooo00O;
    }

    public final boolean isViewFromObject(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
    }

    public final Parcelable saveState() {
        return null;
    }

    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.mCurrentPrimaryItem;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.mBehavior == 1) {
                    if (this.mCurTransaction == null) {
                        OooOO0O oooOO0O = this.mFragmentManager;
                        oooOO0O.getClass();
                        this.mCurTransaction = new HISPj7KHQ7(oooOO0O);
                    }
                    this.mCurTransaction.DxDJysLV5r(this.mCurrentPrimaryItem, Lifecycle.State.STARTED);
                } else {
                    this.mCurrentPrimaryItem.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.mBehavior == 1) {
                if (this.mCurTransaction == null) {
                    OooOO0O oooOO0O2 = this.mFragmentManager;
                    oooOO0O2.getClass();
                    this.mCurTransaction = new HISPj7KHQ7(oooOO0O2);
                }
                this.mCurTransaction.DxDJysLV5r(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.mCurrentPrimaryItem = fragment;
        }
    }

    public final void startUpdate(ViewGroup viewGroup) {
        if (viewGroup.getId() == -1) {
            throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
        }
    }
}
