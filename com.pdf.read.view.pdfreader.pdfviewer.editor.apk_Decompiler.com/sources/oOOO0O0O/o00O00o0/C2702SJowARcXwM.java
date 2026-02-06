package oOOO0O0O.o00o00O0;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.HISPj7KHQ7;
import androidx.fragment.app.OooOO0O;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.RecyclerView;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.OoooOo0.C0769DxDJysLV5r;
import oOOO0O0O.OoooOo0.C0795SJowARcXwM;
import oOOO0O0O.OoooOo0.C0796Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: oOOO0O0O.o00o00O0.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C2702SJowARcXwM extends OooO0OO implements C2699OooO00o {
    private static final long GRACE_WINDOW_TIME_MS = 10000;
    private static final String KEY_PREFIX_FRAGMENT = "f#";
    private static final String KEY_PREFIX_STATE = "s#";
    public boolean BsUTWEAMAI = false;
    public final C2705eyd3OXAZgV DxDJysLV5r = new C2705eyd3OXAZgV();
    public final Lifecycle HISPj7KHQ7;
    public final OooOO0O Wja3o2vx62;
    public final C0795SJowARcXwM eyd3OXAZgV = new C0795SJowARcXwM();
    private C2701R7N8DF4OVS mFragmentMaxLifecycleEnforcer;
    private boolean mHasStaleFragments = false;
    private final C0795SJowARcXwM mItemIdToViewHolder = new C0795SJowARcXwM();
    private final C0795SJowARcXwM mSavedStates = new C0795SJowARcXwM();

    public C2702SJowARcXwM(OooOO0O oooOO0O, Lifecycle lifecycle) {
        this.Wja3o2vx62 = oooOO0O;
        this.HISPj7KHQ7 = lifecycle;
        super.setHasStableIds(true);
    }

    public static void HISPj7KHQ7(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        } else if (view.getParent() != frameLayout) {
            if (frameLayout.getChildCount() > 0) {
                frameLayout.removeAllViews();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            frameLayout.addView(view);
        }
    }

    public final Long BsUTWEAMAI(int i) {
        Long l = null;
        for (int i2 = 0; i2 < this.mItemIdToViewHolder.OyIbF7L6XB(); i2++) {
            if (((Integer) this.mItemIdToViewHolder.OooO00o(i2)).intValue() == i) {
                if (l == null) {
                    l = Long.valueOf(this.mItemIdToViewHolder.R7N8DF4OVS(i2));
                } else {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
            }
        }
        return l;
    }

    public final void DxDJysLV5r() {
        C0795SJowARcXwM sJowARcXwM;
        Fragment fragment;
        View view;
        if (this.mHasStaleFragments && !this.Wja3o2vx62.Ooooo0o()) {
            C0769DxDJysLV5r dxDJysLV5r = new C0769DxDJysLV5r(0);
            int i = 0;
            while (true) {
                sJowARcXwM = this.eyd3OXAZgV;
                if (i >= sJowARcXwM.OyIbF7L6XB()) {
                    break;
                }
                long R7N8DF4OVS = sJowARcXwM.R7N8DF4OVS(i);
                if (!Wja3o2vx62(R7N8DF4OVS)) {
                    dxDJysLV5r.add(Long.valueOf(R7N8DF4OVS));
                    this.mItemIdToViewHolder.SJowARcXwM(R7N8DF4OVS);
                }
                i++;
            }
            if (!this.BsUTWEAMAI) {
                this.mHasStaleFragments = false;
                for (int i2 = 0; i2 < sJowARcXwM.OyIbF7L6XB(); i2++) {
                    long R7N8DF4OVS2 = sJowARcXwM.R7N8DF4OVS(i2);
                    if (this.mItemIdToViewHolder.BsUTWEAMAI(R7N8DF4OVS2) < 0 && ((fragment = (Fragment) sJowARcXwM.DxDJysLV5r(R7N8DF4OVS2)) == null || (view = fragment.getView()) == null || view.getParent() == null)) {
                        dxDJysLV5r.add(Long.valueOf(R7N8DF4OVS2));
                    }
                }
            }
            C0796Wja3o2vx62 wja3o2vx62 = new C0796Wja3o2vx62(dxDJysLV5r);
            while (wja3o2vx62.hasNext()) {
                cWbN6pumKk(((Long) wja3o2vx62.next()).longValue());
            }
        }
    }

    public final Parcelable OyIbF7L6XB() {
        C0795SJowARcXwM sJowARcXwM = this.eyd3OXAZgV;
        Bundle bundle = new Bundle(this.mSavedStates.OyIbF7L6XB() + sJowARcXwM.OyIbF7L6XB());
        for (int i = 0; i < sJowARcXwM.OyIbF7L6XB(); i++) {
            long R7N8DF4OVS = sJowARcXwM.R7N8DF4OVS(i);
            Fragment fragment = (Fragment) sJowARcXwM.DxDJysLV5r(R7N8DF4OVS);
            if (fragment != null && fragment.isAdded()) {
                this.Wja3o2vx62.o00Oo0(bundle, OooOOO0.BsUTWEAMAI(R7N8DF4OVS, KEY_PREFIX_FRAGMENT), fragment);
            }
        }
        for (int i2 = 0; i2 < this.mSavedStates.OyIbF7L6XB(); i2++) {
            long R7N8DF4OVS2 = this.mSavedStates.R7N8DF4OVS(i2);
            if (Wja3o2vx62(R7N8DF4OVS2)) {
                bundle.putParcelable(OooOOO0.BsUTWEAMAI(R7N8DF4OVS2, KEY_PREFIX_STATE), (Parcelable) this.mSavedStates.DxDJysLV5r(R7N8DF4OVS2));
            }
        }
        return bundle;
    }

    public final void R7N8DF4OVS(C2700OyIbF7L6XB oyIbF7L6XB) {
        Fragment fragment = (Fragment) this.eyd3OXAZgV.DxDJysLV5r(oyIbF7L6XB.getItemId());
        if (fragment != null) {
            FrameLayout frameLayout = (FrameLayout) oyIbF7L6XB.itemView;
            View view = fragment.getView();
            if (fragment.isAdded() || view == null) {
                boolean isAdded = fragment.isAdded();
                OooOO0O oooOO0O = this.Wja3o2vx62;
                if (isAdded && view == null) {
                    oooOO0O.o00Ooo(new R7N8DF4OVS(this, fragment, frameLayout, false, 5));
                } else if (!fragment.isAdded() || view.getParent() == null) {
                    if (fragment.isAdded()) {
                        HISPj7KHQ7(view, frameLayout);
                    } else if (!oooOO0O.Ooooo0o()) {
                        oooOO0O.o00Ooo(new R7N8DF4OVS(this, fragment, frameLayout, false, 5));
                        ArrayList eyd3OXAZgV2 = this.DxDJysLV5r.eyd3OXAZgV();
                        try {
                            fragment.setMenuVisibility(false);
                            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(oooOO0O);
                            hISPj7KHQ7.eyd3OXAZgV(0, fragment, "f" + oyIbF7L6XB.getItemId(), 1);
                            hISPj7KHQ7.DxDJysLV5r(fragment, Lifecycle.State.STARTED);
                            hISPj7KHQ7.cWbN6pumKk();
                            this.mFragmentMaxLifecycleEnforcer.DxDJysLV5r(false);
                        } finally {
                            C2705eyd3OXAZgV.Wja3o2vx62(eyd3OXAZgV2);
                        }
                    } else if (!oooOO0O.OoooOOo()) {
                        this.HISPj7KHQ7.addObserver(new C2698HISPj7KHQ7(this, oyIbF7L6XB));
                    }
                } else if (view.getParent() != frameLayout) {
                    HISPj7KHQ7(view, frameLayout);
                }
            } else {
                throw new IllegalStateException("Design assumption violated.");
            }
        } else {
            throw new IllegalStateException("Design assumption violated.");
        }
    }

    public final void SJowARcXwM(Parcelable parcelable) {
        String next;
        if (this.mSavedStates.OyIbF7L6XB() == 0) {
            C0795SJowARcXwM sJowARcXwM = this.eyd3OXAZgV;
            if (sJowARcXwM.OyIbF7L6XB() == 0) {
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(getClass().getClassLoader());
                }
                Iterator<String> it2 = bundle.keySet().iterator();
                while (true) {
                    boolean z = true;
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (!next.startsWith(KEY_PREFIX_FRAGMENT) || next.length() <= 2) {
                            z = false;
                        }
                        if (z) {
                            sJowARcXwM.cWbN6pumKk(Long.parseLong(next.substring(2)), this.Wja3o2vx62.Oooo0O0(bundle, next));
                        } else if (next.startsWith(KEY_PREFIX_STATE) && next.length() > 2) {
                            long parseLong = Long.parseLong(next.substring(2));
                            Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(next);
                            if (Wja3o2vx62(parseLong)) {
                                this.mSavedStates.cWbN6pumKk(parseLong, savedState);
                            }
                        }
                    } else if (sJowARcXwM.OyIbF7L6XB() != 0) {
                        this.mHasStaleFragments = true;
                        this.BsUTWEAMAI = true;
                        DxDJysLV5r();
                        Handler handler = new Handler(Looper.getMainLooper());
                        C0404OooO0Oo oooO0Oo = new C0404OooO0Oo((Object) this, 21);
                        this.HISPj7KHQ7.addObserver(new C2703Wja3o2vx62(handler, oooO0Oo));
                        handler.postDelayed(oooO0Oo, GRACE_WINDOW_TIME_MS);
                        return;
                    } else {
                        return;
                    }
                }
                throw new IllegalArgumentException("Unexpected key in savedState: ".concat(next));
            }
        }
        throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
    }

    public final boolean Wja3o2vx62(long j) {
        return j >= 0 && j < ((long) getItemCount());
    }

    public final void cWbN6pumKk(long j) {
        ViewParent parent;
        C0795SJowARcXwM sJowARcXwM = this.eyd3OXAZgV;
        Fragment fragment = (Fragment) sJowARcXwM.DxDJysLV5r(j);
        if (fragment != null) {
            if (!(fragment.getView() == null || (parent = fragment.getView().getParent()) == null)) {
                ((FrameLayout) parent).removeAllViews();
            }
            if (!Wja3o2vx62(j)) {
                this.mSavedStates.SJowARcXwM(j);
            }
            if (!fragment.isAdded()) {
                sJowARcXwM.SJowARcXwM(j);
                return;
            }
            OooOO0O oooOO0O = this.Wja3o2vx62;
            if (oooOO0O.Ooooo0o()) {
                this.mHasStaleFragments = true;
                return;
            }
            boolean isAdded = fragment.isAdded();
            C2705eyd3OXAZgV eyd3oxazgv = this.DxDJysLV5r;
            if (isAdded && Wja3o2vx62(j)) {
                ArrayList BsUTWEAMAI2 = eyd3oxazgv.BsUTWEAMAI();
                Fragment.SavedState o0ooOoO = oooOO0O.o0ooOoO(fragment);
                C2705eyd3OXAZgV.Wja3o2vx62(BsUTWEAMAI2);
                this.mSavedStates.cWbN6pumKk(j, o0ooOoO);
            }
            ArrayList DxDJysLV5r2 = eyd3oxazgv.DxDJysLV5r();
            try {
                HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(oooOO0O);
                hISPj7KHQ7.OooO00o(fragment);
                hISPj7KHQ7.cWbN6pumKk();
                sJowARcXwM.SJowARcXwM(j);
            } finally {
                C2705eyd3OXAZgV.Wja3o2vx62(DxDJysLV5r2);
            }
        }
    }

    public abstract Fragment eyd3OXAZgV(int i);

    public final long getItemId(int i) {
        return (long) i;
    }

    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (this.mFragmentMaxLifecycleEnforcer == null) {
            C2701R7N8DF4OVS r7n8df4ovs = new C2701R7N8DF4OVS(this);
            this.mFragmentMaxLifecycleEnforcer = r7n8df4ovs;
            r7n8df4ovs.Wja3o2vx62(recyclerView);
            return;
        }
        throw new IllegalArgumentException();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C2700OyIbF7L6XB oyIbF7L6XB = (C2700OyIbF7L6XB) oooOO0o;
        long itemId = oyIbF7L6XB.getItemId();
        int id = ((FrameLayout) oyIbF7L6XB.itemView).getId();
        Long BsUTWEAMAI2 = BsUTWEAMAI(id);
        if (!(BsUTWEAMAI2 == null || BsUTWEAMAI2.longValue() == itemId)) {
            cWbN6pumKk(BsUTWEAMAI2.longValue());
            this.mItemIdToViewHolder.SJowARcXwM(BsUTWEAMAI2.longValue());
        }
        this.mItemIdToViewHolder.cWbN6pumKk(itemId, Integer.valueOf(id));
        long j = (long) i;
        C0795SJowARcXwM sJowARcXwM = this.eyd3OXAZgV;
        if (sJowARcXwM.BsUTWEAMAI(j) < 0) {
            Fragment eyd3OXAZgV2 = eyd3OXAZgV(i);
            eyd3OXAZgV2.setInitialSavedState((Fragment.SavedState) this.mSavedStates.DxDJysLV5r(j));
            sJowARcXwM.cWbN6pumKk(j, eyd3OXAZgV2);
        }
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        if (((FrameLayout) oyIbF7L6XB.itemView).isAttachedToWindow()) {
            R7N8DF4OVS(oyIbF7L6XB);
        }
        DxDJysLV5r();
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = C2700OyIbF7L6XB.Wja3o2vx62;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        int i3 = C1550OoooOo0.HISPj7KHQ7;
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new C0372OooOO0o(frameLayout);
    }

    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.mFragmentMaxLifecycleEnforcer.eyd3OXAZgV(recyclerView);
        this.mFragmentMaxLifecycleEnforcer = null;
    }

    public final /* bridge */ /* synthetic */ boolean onFailedToRecycleView(C0372OooOO0o oooOO0o) {
        C2700OyIbF7L6XB oyIbF7L6XB = (C2700OyIbF7L6XB) oooOO0o;
        return true;
    }

    public final void onViewAttachedToWindow(C0372OooOO0o oooOO0o) {
        R7N8DF4OVS((C2700OyIbF7L6XB) oooOO0o);
        DxDJysLV5r();
    }

    public final void onViewRecycled(C0372OooOO0o oooOO0o) {
        Long BsUTWEAMAI2 = BsUTWEAMAI(((FrameLayout) ((C2700OyIbF7L6XB) oooOO0o).itemView).getId());
        if (BsUTWEAMAI2 != null) {
            cWbN6pumKk(BsUTWEAMAI2.longValue());
            this.mItemIdToViewHolder.SJowARcXwM(BsUTWEAMAI2.longValue());
        }
    }

    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }
}
