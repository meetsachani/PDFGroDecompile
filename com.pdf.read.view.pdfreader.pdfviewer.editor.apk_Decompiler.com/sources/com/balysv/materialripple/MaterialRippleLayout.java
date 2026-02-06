package com.balysv.materialripple;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import oOOO0O0O.OooO.SJowARcXwM;
import oOOO0O0O.OooO.Wja3o2vx62;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.o0O000.DxDJysLV5r;
import oOOO0O0O.o0O000.HISPj7KHQ7;
import oOOO0O0O.o0O000.eyd3OXAZgV;

public class MaterialRippleLayout extends FrameLayout {
    private static final float DEFAULT_ALPHA = 0.2f;
    private static final int DEFAULT_BACKGROUND = 0;
    private static final int DEFAULT_COLOR = -16777216;
    private static final boolean DEFAULT_DELAY_CLICK = true;
    private static final float DEFAULT_DIAMETER_DP = 35.0f;
    private static final int DEFAULT_DURATION = 350;
    private static final int DEFAULT_FADE_DURATION = 75;
    private static final boolean DEFAULT_HOVER = true;
    private static final boolean DEFAULT_PERSISTENT = false;
    private static final boolean DEFAULT_RIPPLE_OVERLAY = false;
    private static final int DEFAULT_ROUNDED_CORNERS = 0;
    private static final boolean DEFAULT_SEARCH_ADAPTER = false;
    private static final int FADE_EXTRA_DELAY = 50;
    private static final long HOVER_DURATION = 2500;
    private final Rect bounds = new Rect();
    /* access modifiers changed from: private */
    public View childView;
    private Property<MaterialRippleLayout, Integer> circleAlphaProperty = new Wja3o2vx62("rippleAlpha", 16, Integer.class);
    private Point currentCoords = new Point();
    private boolean eventCancelled;
    private GestureDetector gestureDetector;
    /* access modifiers changed from: private */
    public boolean hasPerformedLongPress;
    private ObjectAnimator hoverAnimator;
    private int layerType;
    private GestureDetector.SimpleOnGestureListener longClickListener = new HISPj7KHQ7(0, this);
    private final Paint paint;
    private AdapterView parentAdapter;
    private oOOO0O0O.o0O000.Wja3o2vx62 pendingClickEvent;
    private eyd3OXAZgV pendingPressEvent;
    private int positionInAdapter;
    /* access modifiers changed from: private */
    public boolean prepressed;
    private Point previousCoords = new Point();
    private float radius;
    private Property<MaterialRippleLayout, Float> radiusProperty = new Wja3o2vx62("radius", 15, Float.class);
    /* access modifiers changed from: private */
    public int rippleAlpha;
    private AnimatorSet rippleAnimator;
    private Drawable rippleBackground;
    private int rippleColor;
    /* access modifiers changed from: private */
    public boolean rippleDelayClick;
    private int rippleDiameter;
    private int rippleDuration;
    private int rippleFadeDuration;
    /* access modifiers changed from: private */
    public boolean rippleHover;
    /* access modifiers changed from: private */
    public boolean rippleInAdapter;
    private boolean rippleOverlay;
    /* access modifiers changed from: private */
    public boolean ripplePersistent;
    private float rippleRoundedCorners;

    public MaterialRippleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint2 = new Paint(1);
        this.paint = paint2;
        setWillNotDraw(false);
        this.gestureDetector = new GestureDetector(context, this.longClickListener);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DxDJysLV5r.HISPj7KHQ7);
        this.rippleColor = obtainStyledAttributes.getColor(2, DEFAULT_COLOR);
        this.rippleDiameter = obtainStyledAttributes.getDimensionPixelSize(4, (int) TypedValue.applyDimension(1, DEFAULT_DIAMETER_DP, getResources().getDisplayMetrics()));
        this.rippleOverlay = obtainStyledAttributes.getBoolean(9, false);
        this.rippleHover = obtainStyledAttributes.getBoolean(7, true);
        this.rippleDuration = obtainStyledAttributes.getInt(5, DEFAULT_DURATION);
        this.rippleAlpha = (int) (obtainStyledAttributes.getFloat(0, DEFAULT_ALPHA) * 255.0f);
        this.rippleDelayClick = obtainStyledAttributes.getBoolean(3, true);
        this.rippleFadeDuration = obtainStyledAttributes.getInteger(6, 75);
        this.rippleBackground = new ColorDrawable(obtainStyledAttributes.getColor(1, 0));
        this.ripplePersistent = obtainStyledAttributes.getBoolean(10, false);
        this.rippleInAdapter = obtainStyledAttributes.getBoolean(8, false);
        this.rippleRoundedCorners = (float) obtainStyledAttributes.getDimensionPixelSize(11, 0);
        obtainStyledAttributes.recycle();
        paint2.setColor(this.rippleColor);
        paint2.setAlpha(this.rippleAlpha);
    }

    public static void DxDJysLV5r(MaterialRippleLayout materialRippleLayout) {
        if (!materialRippleLayout.eventCancelled) {
            ObjectAnimator objectAnimator = materialRippleLayout.hoverAnimator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            double pow = Math.pow((double) materialRippleLayout.getWidth(), 2.0d);
            ObjectAnimator duration = ObjectAnimator.ofFloat(materialRippleLayout, materialRippleLayout.radiusProperty, new float[]{(float) materialRippleLayout.rippleDiameter, (float) (Math.sqrt(Math.pow((double) materialRippleLayout.getHeight(), 2.0d) + pow) * 1.2000000476837158d)}).setDuration(HOVER_DURATION);
            materialRippleLayout.hoverAnimator = duration;
            duration.setInterpolator(new LinearInterpolator());
            materialRippleLayout.hoverAnimator.start();
        }
    }

    private float getEndRadius() {
        int width = getWidth();
        int height = getHeight();
        int i = width / 2;
        int i2 = height / 2;
        Point point = this.currentCoords;
        int i3 = point.x;
        float f = i > i3 ? (float) (width - i3) : (float) i3;
        int i4 = point.y;
        return ((float) Math.sqrt(Math.pow((double) (i2 > i4 ? (float) (height - i4) : (float) i4), 2.0d) + Math.pow((double) f, 2.0d))) * 1.2f;
    }

    /* access modifiers changed from: private */
    public float getRadius() {
        return this.radius;
    }

    public final void OooO0OO() {
        eyd3OXAZgV eyd3oxazgv = this.pendingPressEvent;
        if (eyd3oxazgv != null) {
            removeCallbacks(eyd3oxazgv);
            this.prepressed = false;
        }
    }

    public final boolean OooO0Oo(int i, View view, int i2) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                View childAt = viewGroup.getChildAt(i3);
                Rect rect = new Rect();
                childAt.getHitRect(rect);
                if (rect.contains(i, i2)) {
                    return OooO0Oo(i - rect.left, childAt, i2 - rect.top);
                }
            }
        } else if (view != this.childView) {
            if (view.isEnabled()) {
                return view.isClickable() || view.isLongClickable() || view.isFocusableInTouchMode();
            }
            return false;
        }
        return view.isFocusableInTouchMode();
    }

    public final void OooO0o(Runnable runnable) {
        if (!this.eventCancelled) {
            float endRadius = getEndRadius();
            AnimatorSet animatorSet = this.rippleAnimator;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.rippleAnimator.removeAllListeners();
            }
            ObjectAnimator objectAnimator = this.hoverAnimator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.rippleAnimator = animatorSet2;
            animatorSet2.addListener(new SJowARcXwM(6, (Object) this, (Object) runnable));
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, this.radiusProperty, new float[]{this.radius, endRadius});
            ofFloat.setDuration((long) this.rippleDuration);
            ofFloat.setInterpolator(new DecelerateInterpolator());
            ObjectAnimator ofInt = ObjectAnimator.ofInt(this, this.circleAlphaProperty, new int[]{this.rippleAlpha, 0});
            ofInt.setDuration((long) this.rippleFadeDuration);
            ofInt.setInterpolator(new AccelerateInterpolator());
            ofInt.setStartDelay((long) ((this.rippleDuration - this.rippleFadeDuration) - 50));
            if (this.ripplePersistent) {
                this.rippleAnimator.play(ofFloat);
            } else if (getRadius() > endRadius) {
                ofInt.setStartDelay(0);
                this.rippleAnimator.play(ofInt);
            } else {
                this.rippleAnimator.playTogether(new Animator[]{ofFloat, ofInt});
            }
            this.rippleAnimator.start();
        }
    }

    public final AdapterView OooO0o0() {
        AdapterView adapterView = this.parentAdapter;
        if (adapterView != null) {
            return adapterView;
        }
        ViewParent parent = getParent();
        while (!(parent instanceof AdapterView)) {
            try {
                parent = parent.getParent();
            } catch (NullPointerException unused) {
                throw new RuntimeException("Could not find a parent AdapterView");
            }
        }
        AdapterView adapterView2 = (AdapterView) parent;
        this.parentAdapter = adapterView2;
        return adapterView2;
    }

    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            this.childView = view;
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("MaterialRippleLayout can host only one child");
    }

    public final void draw(Canvas canvas) {
        boolean z = false;
        if (this.rippleInAdapter) {
            int positionForView = OooO0o0().getPositionForView(this);
            boolean z2 = positionForView != this.positionInAdapter;
            this.positionInAdapter = positionForView;
            if (z2) {
                OooO0OO();
                AnimatorSet animatorSet = this.rippleAnimator;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.rippleAnimator.removeAllListeners();
                }
                ObjectAnimator objectAnimator = this.hoverAnimator;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                this.childView.setPressed(false);
                setRadius(0.0f);
            }
            z = z2;
        }
        if (this.rippleOverlay) {
            if (!z) {
                this.rippleBackground.draw(canvas);
            }
            super.draw(canvas);
            if (!z) {
                if (this.rippleRoundedCorners != 0.0f) {
                    Path path = new Path();
                    RectF rectF = new RectF(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight());
                    float f = this.rippleRoundedCorners;
                    path.addRoundRect(rectF, f, f, Path.Direction.CW);
                    canvas.clipPath(path);
                }
                Point point = this.currentCoords;
                canvas.drawCircle((float) point.x, (float) point.y, this.radius, this.paint);
                return;
            }
            return;
        }
        if (!z) {
            this.rippleBackground.draw(canvas);
            Point point2 = this.currentCoords;
            canvas.drawCircle((float) point2.x, (float) point2.y, this.radius, this.paint);
        }
        super.draw(canvas);
    }

    public <T extends View> T getChildView() {
        return this.childView;
    }

    public int getRippleAlpha() {
        return this.paint.getAlpha();
    }

    public final boolean isInEditMode() {
        return true;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !OooO0Oo((int) motionEvent.getX(), this.childView, (int) motionEvent.getY());
    }

    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.bounds.set(0, 0, i, i2);
        this.rippleBackground.setBounds(this.bounds);
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (!isEnabled() || !this.childView.isEnabled()) {
            return onTouchEvent;
        }
        boolean contains = this.bounds.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        if (contains) {
            Point point = this.previousCoords;
            Point point2 = this.currentCoords;
            point.set(point2.x, point2.y);
            this.currentCoords.set((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.gestureDetector.onTouchEvent(motionEvent) && !this.hasPerformedLongPress) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (this.rippleInAdapter) {
                    this.positionInAdapter = OooO0o0().getPositionForView(this);
                }
                this.eventCancelled = false;
                this.pendingPressEvent = new eyd3OXAZgV(this, motionEvent);
                ViewParent parent = getParent();
                while (true) {
                    if (parent == null || !(parent instanceof ViewGroup)) {
                        this.pendingPressEvent.run();
                    } else if (((ViewGroup) parent).shouldDelayChildPressedState()) {
                        OooO0OO();
                        this.prepressed = true;
                        postDelayed(this.pendingPressEvent, (long) ViewConfiguration.getTapTimeout());
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
                this.pendingPressEvent.run();
            } else if (actionMasked == 1) {
                this.pendingClickEvent = new oOOO0O0O.o0O000.Wja3o2vx62(this);
                if (this.prepressed) {
                    this.childView.setPressed(true);
                    postDelayed(new C0404OooO0Oo((Object) this, 24), (long) ViewConfiguration.getPressedStateDuration());
                }
                if (contains) {
                    OooO0o(this.pendingClickEvent);
                } else if (!this.rippleHover) {
                    setRadius(0.0f);
                }
                if (!this.rippleDelayClick && contains) {
                    this.pendingClickEvent.run();
                }
                OooO0OO();
            } else if (actionMasked == 2) {
                if (this.rippleHover) {
                    if (contains && !this.eventCancelled) {
                        invalidate();
                    } else if (!contains) {
                        OooO0o((Runnable) null);
                    }
                }
                if (!contains) {
                    OooO0OO();
                    ObjectAnimator objectAnimator = this.hoverAnimator;
                    if (objectAnimator != null) {
                        objectAnimator.cancel();
                    }
                    this.childView.onTouchEvent(motionEvent);
                    this.eventCancelled = true;
                }
            } else if (actionMasked == 3) {
                if (this.rippleInAdapter) {
                    Point point3 = this.currentCoords;
                    Point point4 = this.previousCoords;
                    point3.set(point4.x, point4.y);
                    this.previousCoords = new Point();
                }
                this.childView.onTouchEvent(motionEvent);
                if (!this.rippleHover) {
                    this.childView.setPressed(false);
                } else if (!this.prepressed) {
                    OooO0o((Runnable) null);
                }
                OooO0OO();
            }
        }
        return true;
    }

    public void setDefaultRippleAlpha(int i) {
        this.rippleAlpha = i;
        this.paint.setAlpha(i);
        invalidate();
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        View view = this.childView;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            return;
        }
        throw new IllegalStateException("MaterialRippleLayout must have a child view to handle clicks");
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        View view = this.childView;
        if (view != null) {
            view.setOnLongClickListener(onLongClickListener);
            return;
        }
        throw new IllegalStateException("MaterialRippleLayout must have a child view to handle clicks");
    }

    public void setRadius(float f) {
        this.radius = f;
        invalidate();
    }

    public void setRippleAlpha(Integer num) {
        this.paint.setAlpha(num.intValue());
        invalidate();
    }

    public void setRippleBackground(int i) {
        ColorDrawable colorDrawable = new ColorDrawable(i);
        this.rippleBackground = colorDrawable;
        colorDrawable.setBounds(this.bounds);
        invalidate();
    }

    public void setRippleColor(int i) {
        this.rippleColor = i;
        this.paint.setColor(i);
        this.paint.setAlpha(this.rippleAlpha);
        invalidate();
    }

    public void setRippleDelayClick(boolean z) {
        this.rippleDelayClick = z;
    }

    public void setRippleDiameter(int i) {
        this.rippleDiameter = i;
    }

    public void setRippleDuration(int i) {
        this.rippleDuration = i;
    }

    public void setRippleFadeDuration(int i) {
        this.rippleFadeDuration = i;
    }

    public void setRippleHover(boolean z) {
        this.rippleHover = z;
    }

    public void setRippleInAdapter(boolean z) {
        this.rippleInAdapter = z;
    }

    public void setRippleOverlay(boolean z) {
        this.rippleOverlay = z;
    }

    public void setRipplePersistent(boolean z) {
        this.ripplePersistent = z;
    }

    public void setRippleRoundedCorners(int i) {
        this.rippleRoundedCorners = (float) i;
    }
}
