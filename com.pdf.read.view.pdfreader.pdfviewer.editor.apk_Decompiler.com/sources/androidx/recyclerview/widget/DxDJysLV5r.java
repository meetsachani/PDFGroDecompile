package androidx.recyclerview.widget;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00OoO.C2397OooOo;
import oOOO0O0O.o00OoO.C2401OooOo0o;
import oOOO0O0O.o00OoO.C2432OooooO0;
import oOOO0O0O.o00OoO.C2448o00o0O;
import oOOO0O0O.o00OoO.o0OoOo0;

public final class DxDJysLV5r extends C2432OooooO0 implements o0OoOo0 {
    private static final int ANIMATION_STATE_FADING_IN = 1;
    private static final int ANIMATION_STATE_FADING_OUT = 3;
    private static final int ANIMATION_STATE_IN = 2;
    private static final int ANIMATION_STATE_OUT = 0;
    private static final int DRAG_NONE = 0;
    private static final int DRAG_X = 1;
    private static final int DRAG_Y = 2;
    private static final int[] EMPTY_STATE_SET = new int[0];
    private static final int HIDE_DELAY_AFTER_DRAGGING_MS = 1200;
    private static final int HIDE_DELAY_AFTER_VISIBLE_MS = 1500;
    private static final int HIDE_DURATION_MS = 500;
    private static final int[] PRESSED_STATE_SET = {16842919};
    private static final int SCROLLBAR_FULL_OPAQUE = 255;
    private static final int SHOW_DURATION_MS = 500;
    private static final int STATE_DRAGGING = 2;
    private static final int STATE_HIDDEN = 0;
    private static final int STATE_VISIBLE = 1;
    public float BsUTWEAMAI;
    public int DxDJysLV5r;
    public final StateListDrawable HISPj7KHQ7;
    public int OooO00o;
    public final ValueAnimator OyIbF7L6XB;
    public int R7N8DF4OVS;
    public float SJowARcXwM;
    public final Drawable Wja3o2vx62;
    public int cWbN6pumKk;
    public int eyd3OXAZgV;
    private int mDragState = 0;
    private final Runnable mHideRunnable;
    private final int[] mHorizontalRange = new int[2];
    private final StateListDrawable mHorizontalThumbDrawable;
    private final int mHorizontalThumbHeight;
    private final Drawable mHorizontalTrackDrawable;
    private final int mHorizontalTrackHeight;
    private final int mMargin;
    private boolean mNeedHorizontalScrollbar = false;
    private boolean mNeedVerticalScrollbar = false;
    private final RecyclerView.OnScrollListener mOnScrollListener;
    private RecyclerView mRecyclerView;
    private int mRecyclerViewHeight = 0;
    private int mRecyclerViewWidth = 0;
    private final int mScrollbarMinimumRange;
    private int mState = 0;
    private final int[] mVerticalRange = new int[2];
    private final int mVerticalThumbWidth;
    private final int mVerticalTrackWidth;

    public DxDJysLV5r(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.OyIbF7L6XB = ofFloat;
        this.OooO00o = 0;
        C0404OooO0Oo oooO0Oo = new C0404OooO0Oo((Object) this, 18);
        this.mHideRunnable = oooO0Oo;
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this);
        this.mOnScrollListener = eyd3oxazgv;
        this.HISPj7KHQ7 = stateListDrawable;
        this.Wja3o2vx62 = drawable;
        this.mHorizontalThumbDrawable = stateListDrawable2;
        this.mHorizontalTrackDrawable = drawable2;
        this.mVerticalThumbWidth = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.mVerticalTrackWidth = Math.max(i, drawable.getIntrinsicWidth());
        this.mHorizontalThumbHeight = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.mHorizontalTrackHeight = Math.max(i, drawable2.getIntrinsicWidth());
        this.mScrollbarMinimumRange = i2;
        this.mMargin = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new C2401OooOo0o(this));
        ofFloat.addUpdateListener(new C2397OooOo(this, 0));
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                recyclerView2.removeItemDecoration(this);
                this.mRecyclerView.removeOnItemTouchListener(this);
                this.mRecyclerView.removeOnScrollListener(eyd3oxazgv);
                this.mRecyclerView.removeCallbacks(oooO0Oo);
            }
            this.mRecyclerView = recyclerView;
            if (recyclerView != null) {
                recyclerView.addItemDecoration(this);
                this.mRecyclerView.addOnItemTouchListener(this);
                this.mRecyclerView.addOnScrollListener(eyd3oxazgv);
            }
        }
    }

    public static int OyIbF7L6XB(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 == 0) {
            return 0;
        }
        int i5 = i - i3;
        int i6 = (int) (((f2 - f) / ((float) i4)) * ((float) i5));
        int i7 = i2 + i6;
        if (i7 >= i5 || i7 < 0) {
            return 0;
        }
        return i6;
    }

    public final void BsUTWEAMAI(boolean z) {
    }

    public final void HISPj7KHQ7(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.mState != 0) {
            if (motionEvent.getAction() == 0) {
                boolean cWbN6pumKk2 = cWbN6pumKk(motionEvent.getX(), motionEvent.getY());
                boolean R7N8DF4OVS2 = R7N8DF4OVS(motionEvent.getX(), motionEvent.getY());
                if (cWbN6pumKk2 || R7N8DF4OVS2) {
                    if (R7N8DF4OVS2) {
                        this.mDragState = 1;
                        this.SJowARcXwM = (float) ((int) motionEvent.getX());
                    } else if (cWbN6pumKk2) {
                        this.mDragState = 2;
                        this.BsUTWEAMAI = (float) ((int) motionEvent.getY());
                    }
                    OooO00o(2);
                }
            } else if (motionEvent.getAction() == 1 && this.mState == 2) {
                this.BsUTWEAMAI = 0.0f;
                this.SJowARcXwM = 0.0f;
                OooO00o(1);
                this.mDragState = 0;
            } else if (motionEvent.getAction() == 2 && this.mState == 2) {
                OooO0O0();
                if (this.mDragState == 1) {
                    float x = motionEvent.getX();
                    int[] iArr = this.mHorizontalRange;
                    int i = this.mMargin;
                    iArr[0] = i;
                    int i2 = this.mRecyclerViewWidth - i;
                    iArr[1] = i2;
                    float max = Math.max((float) i, Math.min((float) i2, x));
                    if (Math.abs(((float) this.cWbN6pumKk) - max) >= 2.0f) {
                        int OyIbF7L6XB2 = OyIbF7L6XB(this.SJowARcXwM, max, iArr, this.mRecyclerView.computeHorizontalScrollRange(), this.mRecyclerView.computeHorizontalScrollOffset(), this.mRecyclerViewWidth);
                        if (OyIbF7L6XB2 != 0) {
                            this.mRecyclerView.scrollBy(OyIbF7L6XB2, 0);
                        }
                        this.SJowARcXwM = max;
                    }
                }
                if (this.mDragState == 2) {
                    float y = motionEvent.getY();
                    int[] iArr2 = this.mVerticalRange;
                    int i3 = this.mMargin;
                    iArr2[0] = i3;
                    int i4 = this.mRecyclerViewHeight - i3;
                    iArr2[1] = i4;
                    float max2 = Math.max((float) i3, Math.min((float) i4, y));
                    if (Math.abs(((float) this.DxDJysLV5r) - max2) >= 2.0f) {
                        int OyIbF7L6XB3 = OyIbF7L6XB(this.BsUTWEAMAI, max2, iArr2, this.mRecyclerView.computeVerticalScrollRange(), this.mRecyclerView.computeVerticalScrollOffset(), this.mRecyclerViewHeight);
                        if (OyIbF7L6XB3 != 0) {
                            this.mRecyclerView.scrollBy(0, OyIbF7L6XB3);
                        }
                        this.BsUTWEAMAI = max2;
                    }
                }
            }
        }
    }

    public final void OooO00o(int i) {
        StateListDrawable stateListDrawable = this.HISPj7KHQ7;
        if (i == 2 && this.mState != 2) {
            stateListDrawable.setState(PRESSED_STATE_SET);
            this.mRecyclerView.removeCallbacks(this.mHideRunnable);
        }
        if (i == 0) {
            SJowARcXwM();
        } else {
            OooO0O0();
        }
        if (this.mState == 2 && i != 2) {
            stateListDrawable.setState(EMPTY_STATE_SET);
            this.mRecyclerView.removeCallbacks(this.mHideRunnable);
            this.mRecyclerView.postDelayed(this.mHideRunnable, (long) 1200);
        } else if (i == 1) {
            this.mRecyclerView.removeCallbacks(this.mHideRunnable);
            this.mRecyclerView.postDelayed(this.mHideRunnable, (long) 1500);
        }
        this.mState = i;
    }

    public final void OooO0O0() {
        int i = this.OooO00o;
        ValueAnimator valueAnimator = this.OyIbF7L6XB;
        if (i != 0) {
            if (i == 3) {
                valueAnimator.cancel();
            } else {
                return;
            }
        }
        this.OooO00o = 1;
        valueAnimator.setFloatValues(new float[]{((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f});
        valueAnimator.setDuration(500);
        valueAnimator.setStartDelay(0);
        valueAnimator.start();
    }

    public final void OooO0OO(int i, int i2) {
        int computeVerticalScrollRange = this.mRecyclerView.computeVerticalScrollRange();
        int i3 = this.mRecyclerViewHeight;
        this.mNeedVerticalScrollbar = computeVerticalScrollRange - i3 > 0 && i3 >= this.mScrollbarMinimumRange;
        int computeHorizontalScrollRange = this.mRecyclerView.computeHorizontalScrollRange();
        int i4 = this.mRecyclerViewWidth;
        boolean z = computeHorizontalScrollRange - i4 > 0 && i4 >= this.mScrollbarMinimumRange;
        this.mNeedHorizontalScrollbar = z;
        boolean z2 = this.mNeedVerticalScrollbar;
        if (z2 || z) {
            if (z2) {
                float f = (float) i3;
                this.DxDJysLV5r = (int) ((((f / 2.0f) + ((float) i2)) * f) / ((float) computeVerticalScrollRange));
                this.eyd3OXAZgV = Math.min(i3, (i3 * i3) / computeVerticalScrollRange);
            }
            if (this.mNeedHorizontalScrollbar) {
                float f2 = (float) i4;
                this.cWbN6pumKk = (int) ((((f2 / 2.0f) + ((float) i)) * f2) / ((float) computeHorizontalScrollRange));
                this.R7N8DF4OVS = Math.min(i4, (i4 * i4) / computeHorizontalScrollRange);
            }
            int i5 = this.mState;
            if (i5 == 0 || i5 == 1) {
                OooO00o(1);
            }
        } else if (this.mState != 0) {
            OooO00o(0);
        }
    }

    public final boolean R7N8DF4OVS(float f, float f2) {
        if (f2 >= ((float) (this.mRecyclerViewHeight - this.mHorizontalThumbHeight))) {
            int i = this.cWbN6pumKk;
            int i2 = this.R7N8DF4OVS;
            return f >= ((float) (i - (i2 / 2))) && f <= ((float) ((i2 / 2) + i));
        }
    }

    public final void SJowARcXwM() {
        this.mRecyclerView.invalidate();
    }

    public final boolean cWbN6pumKk(float f, float f2) {
        RecyclerView recyclerView = this.mRecyclerView;
        int i = C1550OoooOo0.HISPj7KHQ7;
        if (recyclerView.getLayoutDirection() != 1 ? f >= ((float) (this.mRecyclerViewWidth - this.mVerticalThumbWidth)) : f <= ((float) this.mVerticalThumbWidth)) {
            int i2 = this.DxDJysLV5r;
            int i3 = this.eyd3OXAZgV / 2;
            return f2 >= ((float) (i2 - i3)) && f2 <= ((float) (i3 + i2));
        }
    }

    public final boolean eyd3OXAZgV(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i = this.mState;
        if (i == 1) {
            boolean cWbN6pumKk2 = cWbN6pumKk(motionEvent.getX(), motionEvent.getY());
            boolean R7N8DF4OVS2 = R7N8DF4OVS(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!cWbN6pumKk2 && !R7N8DF4OVS2) {
                return false;
            }
            if (R7N8DF4OVS2) {
                this.mDragState = 1;
                this.SJowARcXwM = (float) ((int) motionEvent.getX());
            } else if (cWbN6pumKk2) {
                this.mDragState = 2;
                this.BsUTWEAMAI = (float) ((int) motionEvent.getY());
            }
            OooO00o(2);
        } else if (i != 2) {
            return false;
        }
        return true;
    }

    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, C2448o00o0O o00o0o) {
        if (this.mRecyclerViewWidth != this.mRecyclerView.getWidth() || this.mRecyclerViewHeight != this.mRecyclerView.getHeight()) {
            this.mRecyclerViewWidth = this.mRecyclerView.getWidth();
            this.mRecyclerViewHeight = this.mRecyclerView.getHeight();
            OooO00o(0);
        } else if (this.OooO00o != 0) {
            if (this.mNeedVerticalScrollbar) {
                int i = this.mRecyclerViewWidth;
                int i2 = this.mVerticalThumbWidth;
                int i3 = i - i2;
                int i4 = this.DxDJysLV5r;
                int i5 = this.eyd3OXAZgV;
                int i6 = i4 - (i5 / 2);
                StateListDrawable stateListDrawable = this.HISPj7KHQ7;
                stateListDrawable.setBounds(0, 0, i2, i5);
                int i7 = this.mVerticalTrackWidth;
                int i8 = this.mRecyclerViewHeight;
                Drawable drawable = this.Wja3o2vx62;
                drawable.setBounds(0, 0, i7, i8);
                RecyclerView recyclerView2 = this.mRecyclerView;
                int i9 = C1550OoooOo0.HISPj7KHQ7;
                if (recyclerView2.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate((float) this.mVerticalThumbWidth, (float) i6);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate((float) (-this.mVerticalThumbWidth), (float) (-i6));
                } else {
                    canvas.translate((float) i3, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, (float) i6);
                    stateListDrawable.draw(canvas);
                    canvas.translate((float) (-i3), (float) (-i6));
                }
            }
            if (this.mNeedHorizontalScrollbar) {
                int i10 = this.mRecyclerViewHeight;
                int i11 = this.mHorizontalThumbHeight;
                int i12 = i10 - i11;
                int i13 = this.cWbN6pumKk;
                int i14 = this.R7N8DF4OVS;
                int i15 = i13 - (i14 / 2);
                this.mHorizontalThumbDrawable.setBounds(0, 0, i14, i11);
                this.mHorizontalTrackDrawable.setBounds(0, 0, this.mRecyclerViewWidth, this.mHorizontalTrackHeight);
                canvas.translate(0.0f, (float) i12);
                this.mHorizontalTrackDrawable.draw(canvas);
                canvas.translate((float) i15, 0.0f);
                this.mHorizontalThumbDrawable.draw(canvas);
                canvas.translate((float) (-i15), (float) (-i12));
            }
        }
    }
}
