package com.applovin.mediation.nativeAds.adPlacer;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C0369OooO0o0;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.applovin.impl.s4;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import java.util.Collection;
import oOOO0O0O.o00OoO.C2427OoooOo0;

public class MaxRecyclerAdapter extends OooO0OO implements MaxAdPlacer.Listener {
    /* access modifiers changed from: private */
    public final MaxAdPlacer a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final OooO0OO f3608b;
    private final b c;
    private RecyclerView d;
    private s4 e;
    private MaxAdPlacer.Listener f;
    /* access modifiers changed from: private */
    public int g = 8;
    /* access modifiers changed from: private */
    public AdPositionBehavior h = AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND;

    public enum AdPositionBehavior {
        DYNAMIC_EXCEPT_ON_APPEND,
        DYNAMIC,
        FIXED
    }

    public static class MaxAdRecyclerViewHolder extends C0372OooOO0o {
        private final ViewGroup a;

        public MaxAdRecyclerViewHolder(View view) {
            super(view);
            this.a = (ViewGroup) view.findViewById(R.id.applovin_native_ad_view_container);
        }

        public ViewGroup getContainerView() {
            return this.a;
        }
    }

    public class a implements s4.a {
        public a() {
        }

        public void a(int i, int i2) {
            MaxRecyclerAdapter.this.a.updateFillablePositions(i, Math.min(MaxRecyclerAdapter.this.g + i2, MaxRecyclerAdapter.this.getItemCount() - 1));
        }
    }

    public MaxRecyclerAdapter(MaxAdPlacerSettings maxAdPlacerSettings, OooO0OO oooO0OO, Activity activity) {
        b bVar = new b(this, (a) null);
        this.c = bVar;
        MaxAdPlacer maxAdPlacer = new MaxAdPlacer(maxAdPlacerSettings, activity);
        this.a = maxAdPlacer;
        maxAdPlacer.setListener(this);
        super.setHasStableIds(oooO0OO.hasStableIds());
        this.f3608b = oooO0OO;
        oooO0OO.registerAdapterDataObserver(bVar);
    }

    public void destroy() {
        try {
            this.f3608b.unregisterAdapterDataObserver(this.c);
        } catch (Exception unused) {
        }
        this.a.destroy();
        s4 s4Var = this.e;
        if (s4Var != null) {
            s4Var.a();
        }
    }

    public MaxAdPlacer getAdPlacer() {
        return this.a;
    }

    public int getAdjustedPosition(int i) {
        return this.a.getAdjustedPosition(i);
    }

    public int getItemCount() {
        return this.a.getAdjustedCount(this.f3608b.getItemCount());
    }

    public long getItemId(int i) {
        if (!this.f3608b.hasStableIds()) {
            return -1;
        }
        return this.a.isFilledPosition(i) ? this.a.getAdItemId(i) : this.f3608b.getItemId(this.a.getOriginalPosition(i));
    }

    public int getItemViewType(int i) {
        if (this.a.isAdPosition(i)) {
            return -42;
        }
        return this.f3608b.getItemViewType(this.a.getOriginalPosition(i));
    }

    public int getOriginalPosition(int i) {
        return this.a.getOriginalPosition(i);
    }

    public void loadAds() {
        this.a.loadAds();
    }

    public void onAdClicked(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.f;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    public void onAdLoaded(int i) {
        notifyItemChanged(i);
        MaxAdPlacer.Listener listener = this.f;
        if (listener != null) {
            listener.onAdLoaded(i);
        }
    }

    public void onAdRemoved(int i) {
        MaxAdPlacer.Listener listener = this.f;
        if (listener != null) {
            listener.onAdRemoved(i);
        }
    }

    public void onAdRevenuePaid(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.f;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.d = recyclerView;
        s4 s4Var = new s4(recyclerView);
        this.e = s4Var;
        s4Var.a((s4.a) new a());
    }

    public void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        this.e.a(oooOO0o.itemView, i);
        if (this.a.isAdPosition(i)) {
            AppLovinSdkUtils.Size adSize = this.a.getAdSize(i, a(i));
            ViewGroup containerView = ((MaxAdRecyclerViewHolder) oooOO0o).getContainerView();
            ViewGroup.LayoutParams layoutParams = containerView.getLayoutParams();
            if (adSize != AppLovinSdkUtils.Size.ZERO) {
                layoutParams.width = adSize.getWidth() < 0 ? adSize.getWidth() : AppLovinSdkUtils.dpToPx(containerView.getContext(), adSize.getWidth());
                layoutParams.height = adSize.getHeight() < 0 ? adSize.getHeight() : AppLovinSdkUtils.dpToPx(containerView.getContext(), adSize.getHeight());
                containerView.setLayoutParams(layoutParams);
                this.a.renderAd(i, containerView);
                return;
            }
            layoutParams.width = -2;
            layoutParams.height = -2;
            containerView.setLayoutParams(layoutParams);
            return;
        }
        this.f3608b.onBindViewHolder(oooOO0o, this.a.getOriginalPosition(i));
    }

    public C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != -42) {
            return this.f3608b.onCreateViewHolder(viewGroup, i);
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.max_native_ad_recycler_view_item, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
        C0369OooO0o0 layoutManager = this.d.getLayoutManager();
        if (layoutManager == null || !layoutManager.canScrollHorizontally()) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        } else {
            layoutParams.width = -2;
            layoutParams.height = -1;
        }
        inflate.setLayoutParams(layoutParams);
        return new MaxAdRecyclerViewHolder(inflate);
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.d = null;
        s4 s4Var = this.e;
        if (s4Var != null) {
            s4Var.a();
            this.e = null;
        }
    }

    public boolean onFailedToRecycleView(C0372OooOO0o oooOO0o) {
        return oooOO0o instanceof MaxAdRecyclerViewHolder ? super.onFailedToRecycleView(oooOO0o) : this.f3608b.onFailedToRecycleView(oooOO0o);
    }

    public void onViewAttachedToWindow(C0372OooOO0o oooOO0o) {
        if (oooOO0o instanceof MaxAdRecyclerViewHolder) {
            super.onViewAttachedToWindow(oooOO0o);
        } else {
            this.f3608b.onViewAttachedToWindow(oooOO0o);
        }
    }

    public void onViewDetachedFromWindow(C0372OooOO0o oooOO0o) {
        if (oooOO0o instanceof MaxAdRecyclerViewHolder) {
            super.onViewDetachedFromWindow(oooOO0o);
        } else {
            this.f3608b.onViewDetachedFromWindow(oooOO0o);
        }
    }

    public void onViewRecycled(C0372OooOO0o oooOO0o) {
        s4 s4Var = this.e;
        if (s4Var != null) {
            s4Var.b(oooOO0o.itemView);
        }
        if (oooOO0o instanceof MaxAdRecyclerViewHolder) {
            if (this.a.isFilledPosition(oooOO0o.getBindingAdapterPosition())) {
                ((MaxAdRecyclerViewHolder) oooOO0o).getContainerView().removeAllViews();
            }
            super.onViewRecycled(oooOO0o);
            return;
        }
        this.f3608b.onViewRecycled(oooOO0o);
    }

    public void setAdPositionBehavior(AdPositionBehavior adPositionBehavior) {
        this.h = adPositionBehavior;
    }

    public void setHasStableIds(boolean z) {
        super.setHasStableIds(z);
        this.f3608b.unregisterAdapterDataObserver(this.c);
        this.f3608b.setHasStableIds(z);
        this.f3608b.registerAdapterDataObserver(this.c);
    }

    public void setListener(MaxAdPlacer.Listener listener) {
        this.f = listener;
    }

    public void setLookAhead(int i) {
        this.g = i;
    }

    public class b extends C2427OoooOo0 {
        private b() {
        }

        public void onChanged() {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        public void onItemRangeChanged(int i, int i2) {
            int adjustedPosition = MaxRecyclerAdapter.this.a.getAdjustedPosition(i);
            MaxRecyclerAdapter.this.notifyItemRangeChanged(adjustedPosition, (MaxRecyclerAdapter.this.a.getAdjustedPosition((i + i2) - 1) - adjustedPosition) + 1);
        }

        public void onItemRangeInserted(int i, int i2) {
            boolean z = i + i2 >= MaxRecyclerAdapter.this.f3608b.getItemCount();
            if (MaxRecyclerAdapter.this.h == AdPositionBehavior.FIXED || (MaxRecyclerAdapter.this.h == AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND && z)) {
                MaxRecyclerAdapter.this.notifyDataSetChanged();
                return;
            }
            int adjustedPosition = MaxRecyclerAdapter.this.a.getAdjustedPosition(i);
            for (int i3 = 0; i3 < i2; i3++) {
                MaxRecyclerAdapter.this.a.insertItem(adjustedPosition);
            }
            MaxRecyclerAdapter.this.notifyItemRangeInserted(adjustedPosition, i2);
        }

        public void onItemRangeMoved(int i, int i2, int i3) {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        public void onItemRangeRemoved(int i, int i2) {
            int itemCount = MaxRecyclerAdapter.this.f3608b.getItemCount();
            boolean z = i + i2 >= itemCount;
            if (MaxRecyclerAdapter.this.h == AdPositionBehavior.FIXED || (MaxRecyclerAdapter.this.h == AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND && z)) {
                MaxRecyclerAdapter.this.notifyDataSetChanged();
                return;
            }
            int adjustedPosition = MaxRecyclerAdapter.this.a.getAdjustedPosition(i);
            int adjustedCount = MaxRecyclerAdapter.this.a.getAdjustedCount(itemCount + i2);
            for (int i3 = 0; i3 < i2; i3++) {
                MaxRecyclerAdapter.this.a.removeItem(adjustedPosition);
            }
            int adjustedCount2 = MaxRecyclerAdapter.this.a.getAdjustedCount(itemCount);
            int i4 = adjustedCount - adjustedCount2;
            Collection<Integer> clearTrailingAds = MaxRecyclerAdapter.this.a.clearTrailingAds(adjustedCount2 - 1);
            if (!clearTrailingAds.isEmpty()) {
                i4 += clearTrailingAds.size();
            }
            MaxRecyclerAdapter.this.notifyItemRangeRemoved(adjustedPosition - (i4 - i2), i4);
        }

        public /* synthetic */ b(MaxRecyclerAdapter maxRecyclerAdapter, a aVar) {
            this();
        }
    }

    private int a(int i) {
        int pxToDp = AppLovinSdkUtils.pxToDp(this.d.getContext(), this.d.getWidth());
        C0369OooO0o0 layoutManager = this.d.getLayoutManager();
        if (!(layoutManager instanceof GridLayoutManager)) {
            return layoutManager instanceof StaggeredGridLayoutManager ? pxToDp / ((StaggeredGridLayoutManager) layoutManager).OooO() : pxToDp;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
        int i2 = gridLayoutManager.Wja3o2vx62;
        gridLayoutManager.cWbN6pumKk.getClass();
        return pxToDp / i2;
    }
}
