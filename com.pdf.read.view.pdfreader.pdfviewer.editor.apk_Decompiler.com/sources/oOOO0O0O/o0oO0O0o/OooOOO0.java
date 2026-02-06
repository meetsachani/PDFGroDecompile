package oOOO0O0O.o0oo0O0o;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.C0368OooO0Oo;
import androidx.recyclerview.widget.C0369OooO0o0;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1552OoooOoo;
import oOOO0O0O.o000Oooo.C1553Ooooo00;
import oOOO0O0O.o00OoO.C2448o00o0O;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class OooOOO0 extends C6512Wja3o2vx62 {
    private static final C1553Ooooo00 RESET_TRANSLATION_LISTENER = new Object();
    private static final String TAG = "SwapTargetItemOperator";
    private float mCurTranslationPhase;
    private final Rect mDraggingItemDecorationOffsets;
    private C6501OooO0O0 mDraggingItemInfo;
    private float mReqTranslationPhase;
    private boolean mStarted;
    private final Rect mSwapTargetDecorationOffsets = new Rect();
    private C0372OooOO0o mSwapTargetItem;
    private boolean mSwapTargetItemChanged;
    private final Rect mSwapTargetItemMargins = new Rect();
    private Interpolator mSwapTargetTranslationInterpolator;
    private int mTranslationX;
    private int mTranslationY;

    public OooOOO0(RecyclerView recyclerView, C0372OooOO0o oooOO0o, C6501OooO0O0 oooO0O0) {
        super(recyclerView, oooOO0o);
        Rect rect = new Rect();
        this.mDraggingItemDecorationOffsets = rect;
        this.mDraggingItemInfo = oooO0O0;
        C0369OooO0o0 layoutManager = recyclerView.getLayoutManager();
        View view = this.Wja3o2vx62.itemView;
        rect.left = layoutManager.getLeftDecorationWidth(view);
        rect.right = layoutManager.getRightDecorationWidth(view);
        rect.top = layoutManager.getTopDecorationHeight(view);
        rect.bottom = layoutManager.getBottomDecorationHeight(view);
    }

    public final void OooO00o(C0372OooOO0o oooOO0o) {
        if (oooOO0o == this.mSwapTargetItem) {
            OooO0O0((C0372OooOO0o) null);
        }
    }

    public final void OooO0O0(C0372OooOO0o oooOO0o) {
        C0372OooOO0o oooOO0o2 = this.mSwapTargetItem;
        if (oooOO0o2 != oooOO0o) {
            if (oooOO0o2 != null) {
                C1552OoooOoo Wja3o2vx62 = C1550OoooOo0.Wja3o2vx62(oooOO0o2.itemView);
                Wja3o2vx62.Wja3o2vx62();
                Wja3o2vx62.cWbN6pumKk(10);
                Wja3o2vx62.OooO0Oo(0.0f);
                Wja3o2vx62.OooO0o0(0.0f);
                Wja3o2vx62.OyIbF7L6XB(RESET_TRANSLATION_LISTENER);
                Wja3o2vx62.OooO0OO();
            }
            this.mSwapTargetItem = oooOO0o;
            if (oooOO0o != null) {
                C1550OoooOo0.Wja3o2vx62(oooOO0o.itemView).Wja3o2vx62();
            }
            this.mSwapTargetItemChanged = true;
        }
    }

    public final void OooO0OO(Interpolator interpolator) {
        this.mSwapTargetTranslationInterpolator = interpolator;
    }

    public final void OooO0Oo() {
        if (!this.mStarted) {
            this.HISPj7KHQ7.addItemDecoration(this, 0);
            this.mStarted = true;
        }
    }

    public final void OooO0o(C0372OooOO0o oooOO0o, C0372OooOO0o oooOO0o2, float f) {
        View view = oooOO0o2.itemView;
        int layoutPosition = oooOO0o.getLayoutPosition();
        int layoutPosition2 = oooOO0o2.getLayoutPosition();
        C6501OooO0O0 oooO0O0 = this.mDraggingItemInfo;
        Rect rect = oooO0O0.R7N8DF4OVS;
        Rect rect2 = this.mDraggingItemDecorationOffsets;
        int i = oooO0O0.Wja3o2vx62 + rect.top + rect.bottom + rect2.top + rect2.bottom;
        int i2 = oooO0O0.HISPj7KHQ7 + rect.left + rect.right + rect2.left + rect2.right;
        Interpolator interpolator = this.mSwapTargetTranslationInterpolator;
        if (interpolator != null) {
            f = interpolator.getInterpolation(f);
        }
        int Oooo0 = C8368OooOo0o.Oooo0(this.HISPj7KHQ7);
        if (Oooo0 != 0) {
            if (Oooo0 == 1) {
                if (layoutPosition > layoutPosition2) {
                    view.setTranslationY(f * ((float) i));
                } else {
                    view.setTranslationY((f - 1.0f) * ((float) i));
                }
            }
        } else if (layoutPosition > layoutPosition2) {
            view.setTranslationX(f * ((float) i2));
        } else {
            view.setTranslationX((f - 1.0f) * ((float) i2));
        }
    }

    public final void OooO0o0(int i, int i2) {
        this.mTranslationX = i;
        this.mTranslationY = i2;
    }

    public final void OyIbF7L6XB() {
        boolean z = this.mStarted;
        RecyclerView recyclerView = this.HISPj7KHQ7;
        if (z) {
            recyclerView.removeItemDecoration(this);
        }
        C0368OooO0Oo itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.SJowARcXwM();
        }
        recyclerView.stopScroll();
        C0372OooOO0o oooOO0o = this.mSwapTargetItem;
        if (oooOO0o != null) {
            OooO0o(this.Wja3o2vx62, oooOO0o, this.mCurTranslationPhase);
            R7N8DF4OVS(this.mSwapTargetItem.itemView, 1.0f, 1.0f, 0.0f, 1.0f);
            this.mSwapTargetItem = null;
        }
        this.Wja3o2vx62 = null;
        this.mTranslationX = 0;
        this.mTranslationY = 0;
        this.mCurTranslationPhase = 0.0f;
        this.mReqTranslationPhase = 0.0f;
        this.mStarted = false;
        this.mDraggingItemInfo = null;
    }

    public final void onDraw(Canvas canvas, RecyclerView recyclerView, C2448o00o0O o00o0o) {
        C0372OooOO0o oooOO0o = this.Wja3o2vx62;
        C0372OooOO0o oooOO0o2 = this.mSwapTargetItem;
        if (oooOO0o != null && oooOO0o2 != null && oooOO0o.getItemId() == this.mDraggingItemInfo.eyd3OXAZgV) {
            View view = oooOO0o2.itemView;
            int layoutPosition = oooOO0o.getLayoutPosition();
            int layoutPosition2 = oooOO0o2.getLayoutPosition();
            RecyclerView recyclerView2 = this.HISPj7KHQ7;
            C0369OooO0o0 layoutManager = recyclerView2.getLayoutManager();
            Rect rect = this.mSwapTargetDecorationOffsets;
            rect.left = layoutManager.getLeftDecorationWidth(view);
            rect.right = layoutManager.getRightDecorationWidth(view);
            rect.top = layoutManager.getTopDecorationHeight(view);
            rect.bottom = layoutManager.getBottomDecorationHeight(view);
            C8368OooOo0o.Oooo000(this.mSwapTargetItemMargins, view);
            Rect rect2 = this.mSwapTargetItemMargins;
            Rect rect3 = this.mSwapTargetDecorationOffsets;
            int height = view.getHeight() + rect2.top + rect2.bottom + rect3.top + rect3.bottom;
            int width = view.getWidth() + rect2.left + rect2.right + rect3.left + rect3.right;
            float left = width != 0 ? ((float) (oooOO0o.itemView.getLeft() - this.mTranslationX)) / ((float) width) : 0.0f;
            float top = height != 0 ? ((float) (oooOO0o.itemView.getTop() - this.mTranslationY)) / ((float) height) : 0.0f;
            int Oooo0 = C8368OooOo0o.Oooo0(recyclerView2);
            if (Oooo0 == 1) {
                left = layoutPosition > layoutPosition2 ? top : top + 1.0f;
            } else if (Oooo0 != 0) {
                left = 0.0f;
            } else if (layoutPosition <= layoutPosition2) {
                left += 1.0f;
            }
            float min = Math.min(Math.max(left, 0.0f), 1.0f);
            this.mReqTranslationPhase = min;
            if (this.mSwapTargetItemChanged) {
                this.mSwapTargetItemChanged = false;
                this.mCurTranslationPhase = min;
            } else {
                float f = (0.3f * min) + (this.mCurTranslationPhase * 0.7f);
                if (Math.abs(f - min) >= 0.01f) {
                    min = f;
                }
                this.mCurTranslationPhase = min;
            }
            OooO0o(oooOO0o, oooOO0o2, this.mCurTranslationPhase);
        }
    }
}
