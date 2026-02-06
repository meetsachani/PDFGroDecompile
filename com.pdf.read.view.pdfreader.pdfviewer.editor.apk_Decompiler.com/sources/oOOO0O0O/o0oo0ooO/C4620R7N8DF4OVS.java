package oOOO0O0O.o0Oo0OOo;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import oOOO0O0O.o00oOoo0.C3185OooOO0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0OOo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C4620R7N8DF4OVS extends View implements C4614OooOoo0 {
    private static final String ACCESSIBILITY_CLASS_NAME = "android.widget.SeekBar";
    private static final int DEFAULT_INCREMENT_COUNT = 20;
    private static final int FINE_SCRUB_RATIO = 3;
    private static final int FINE_SCRUB_Y_THRESHOLD_DP = -50;
    private static final float HIDDEN_SCRUBBER_SCALE = 0.0f;
    private static final float SHOWN_SCRUBBER_SCALE = 1.0f;
    private static final long STOP_SCRUBBING_TIMEOUT_MS = 1000;
    private int adGroupCount;
    @Nullable
    private long[] adGroupTimesMs;
    private final Paint adMarkerPaint;
    private final int adMarkerWidth;
    private final int barGravity;
    private final int barHeight;
    private final Rect bufferedBar = new Rect();
    private final Paint bufferedPaint;
    private long bufferedPosition;
    private final float density;
    private long duration;
    private final int fineScrubYThreshold;
    private final StringBuilder formatBuilder;
    private final Formatter formatter;
    private int keyCountIncrement;
    private long keyTimeIncrement;
    private int lastCoarseScrubXPosition;
    private Rect lastExclusionRectangle;
    private final CopyOnWriteArraySet<C4593OooO0Oo> listeners;
    @Nullable
    private boolean[] playedAdGroups;
    private final Paint playedAdMarkerPaint;
    private final Paint playedPaint;
    private long position;
    private final Rect progressBar = new Rect();
    private long scrubPosition;
    private final Rect scrubberBar = new Rect();
    private final int scrubberDisabledSize;
    private final int scrubberDraggedSize;
    @Nullable
    private final Drawable scrubberDrawable;
    private final int scrubberEnabledSize;
    private final int scrubberPadding;
    private boolean scrubberPaddingDisabled;
    private final Paint scrubberPaint;
    private float scrubberScale;
    private ValueAnimator scrubberScalingAnimator;
    private boolean scrubbing;
    private final Rect seekBounds = new Rect();
    private final Runnable stopScrubbingRunnable;
    private final Point touchPosition;
    private final int touchTargetHeight;
    private final Paint unplayedPaint;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4620R7N8DF4OVS(Context context) {
        super(context, (AttributeSet) null, 0);
        Paint paint = new Paint();
        this.playedPaint = paint;
        Paint paint2 = new Paint();
        this.bufferedPaint = paint2;
        Paint paint3 = new Paint();
        this.unplayedPaint = paint3;
        Paint paint4 = new Paint();
        this.adMarkerPaint = paint4;
        Paint paint5 = new Paint();
        this.playedAdMarkerPaint = paint5;
        Paint paint6 = new Paint();
        this.scrubberPaint = paint6;
        paint6.setAntiAlias(true);
        this.listeners = new CopyOnWriteArraySet<>();
        this.touchPosition = new Point();
        float f = context.getResources().getDisplayMetrics().density;
        this.density = f;
        this.fineScrubYThreshold = eyd3OXAZgV(f, FINE_SCRUB_Y_THRESHOLD_DP);
        int eyd3OXAZgV = eyd3OXAZgV(f, 4);
        int eyd3OXAZgV2 = eyd3OXAZgV(f, 26);
        int eyd3OXAZgV3 = eyd3OXAZgV(f, 4);
        int eyd3OXAZgV4 = eyd3OXAZgV(f, 12);
        int eyd3OXAZgV5 = eyd3OXAZgV(f, 0);
        int eyd3OXAZgV6 = eyd3OXAZgV(f, 16);
        this.barHeight = eyd3OXAZgV;
        this.touchTargetHeight = eyd3OXAZgV2;
        this.barGravity = 0;
        this.adMarkerWidth = eyd3OXAZgV3;
        this.scrubberEnabledSize = eyd3OXAZgV4;
        this.scrubberDisabledSize = eyd3OXAZgV5;
        this.scrubberDraggedSize = eyd3OXAZgV6;
        paint.setColor(-1);
        paint6.setColor(-1);
        paint2.setColor(-855638017);
        paint3.setColor(872415231);
        paint4.setColor(-1291845888);
        paint5.setColor(872414976);
        this.scrubberDrawable = null;
        StringBuilder sb = new StringBuilder();
        this.formatBuilder = sb;
        this.formatter = new Formatter(sb, Locale.getDefault());
        this.stopScrubbingRunnable = new C4299cWbN6pumKk(this, 3);
        this.scrubberPadding = (Math.max(eyd3OXAZgV5, Math.max(eyd3OXAZgV4, eyd3OXAZgV6)) + 1) / 2;
        this.scrubberScale = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.scrubberScalingAnimator = valueAnimator;
        valueAnimator.addUpdateListener(new C3185OooOO0(this, 1));
        this.duration = C.TIME_UNSET;
        this.keyTimeIncrement = C.TIME_UNSET;
        this.keyCountIncrement = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static /* synthetic */ void HISPj7KHQ7(C4620R7N8DF4OVS r7n8df4ovs, ValueAnimator valueAnimator) {
        r7n8df4ovs.getClass();
        r7n8df4ovs.scrubberScale = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        r7n8df4ovs.invalidate(r7n8df4ovs.seekBounds);
    }

    public static int eyd3OXAZgV(float f, int i) {
        return (int) ((((float) i) * f) + 0.5f);
    }

    private long getPositionIncrement() {
        long j = this.keyTimeIncrement;
        if (j != C.TIME_UNSET) {
            return j;
        }
        long j2 = this.duration;
        if (j2 == C.TIME_UNSET) {
            return 0;
        }
        return j2 / ((long) this.keyCountIncrement);
    }

    private String getProgressText() {
        return C4650Oooo0o0.OooOO0o(this.formatBuilder, this.formatter, this.position);
    }

    private long getScrubberPosition() {
        if (this.progressBar.width() <= 0 || this.duration == C.TIME_UNSET) {
            return 0;
        }
        return (((long) this.scrubberBar.width()) * this.duration) / ((long) this.progressBar.width());
    }

    public final void BsUTWEAMAI(boolean z) {
        if (this.scrubberScalingAnimator.isStarted()) {
            this.scrubberScalingAnimator.cancel();
        }
        this.scrubberPaddingDisabled = z;
        this.scrubberScale = HIDDEN_SCRUBBER_SCALE;
        invalidate(this.seekBounds);
    }

    public final void DxDJysLV5r() {
        if (this.scrubberScalingAnimator.isStarted()) {
            this.scrubberScalingAnimator.cancel();
        }
        this.scrubberScalingAnimator.setFloatValues(new float[]{this.scrubberScale, 0.0f});
        this.scrubberScalingAnimator.setDuration(250);
        this.scrubberScalingAnimator.start();
    }

    public final void OooO00o(long j) {
        this.scrubPosition = j;
        this.scrubbing = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<C4593OooO0Oo> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            C4603OooOOOo oooOOOo = it2.next().o0000OO0;
            oooOOOo.scrubbing = true;
            if (oooOOOo.positionView != null) {
                oooOOOo.positionView.setText(C4650Oooo0o0.OooOO0o(oooOOOo.formatBuilder, oooOOOo.formatter, j));
            }
            oooOOOo.controlViewLayoutManager.OooOo0O();
        }
    }

    public final void OooO0O0(boolean z) {
        removeCallbacks(this.stopScrubbingRunnable);
        this.scrubbing = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<C4593OooO0Oo> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            long j = this.scrubPosition;
            C4603OooOOOo oooOOOo = it2.next().o0000OO0;
            oooOOOo.scrubbing = false;
            if (!z && oooOOOo.player != null) {
                C4603OooOOOo.OyIbF7L6XB(oooOOOo, oooOOOo.player, j);
            }
            oooOOOo.controlViewLayoutManager.OooOo0o();
        }
    }

    public final void OooO0OO() {
        this.bufferedBar.set(this.progressBar);
        this.scrubberBar.set(this.progressBar);
        long j = this.scrubbing ? this.scrubPosition : this.position;
        if (this.duration > 0) {
            Rect rect = this.bufferedBar;
            Rect rect2 = this.progressBar;
            rect.right = Math.min(rect2.left + ((int) ((((long) this.progressBar.width()) * this.bufferedPosition) / this.duration)), rect2.right);
            int width = (int) ((((long) this.progressBar.width()) * j) / this.duration);
            Rect rect3 = this.scrubberBar;
            Rect rect4 = this.progressBar;
            rect3.right = Math.min(rect4.left + width, rect4.right);
        } else {
            Rect rect5 = this.bufferedBar;
            int i = this.progressBar.left;
            rect5.right = i;
            this.scrubberBar.right = i;
        }
        invalidate(this.seekBounds);
    }

    public final void OooO0Oo(long j) {
        if (this.scrubPosition != j) {
            this.scrubPosition = j;
            Iterator<C4593OooO0Oo> it2 = this.listeners.iterator();
            while (it2.hasNext()) {
                C4603OooOOOo oooOOOo = it2.next().o0000OO0;
                if (oooOOOo.positionView != null) {
                    oooOOOo.positionView.setText(C4650Oooo0o0.OooOO0o(oooOOOo.formatBuilder, oooOOOo.formatter, j));
                }
            }
        }
    }

    public final void OyIbF7L6XB() {
        if (this.scrubberScalingAnimator.isStarted()) {
            this.scrubberScalingAnimator.cancel();
        }
        this.scrubberPaddingDisabled = false;
        this.scrubberScalingAnimator.setFloatValues(new float[]{this.scrubberScale, 1.0f});
        this.scrubberScalingAnimator.setDuration(250);
        this.scrubberScalingAnimator.start();
    }

    public final boolean R7N8DF4OVS(long j) {
        long j2 = this.duration;
        if (j2 <= 0) {
            return false;
        }
        long j3 = this.scrubbing ? this.scrubPosition : this.position;
        long OooO00o = C4650Oooo0o0.OooO00o(j3 + j, 0, j2);
        if (OooO00o == j3) {
            return false;
        }
        if (!this.scrubbing) {
            OooO00o(OooO00o);
        } else {
            OooO0Oo(OooO00o);
        }
        OooO0OO();
        return true;
    }

    public final void SJowARcXwM() {
        if (this.scrubberScalingAnimator.isStarted()) {
            this.scrubberScalingAnimator.cancel();
        }
        this.scrubberPaddingDisabled = false;
        this.scrubberScale = 1.0f;
        invalidate(this.seekBounds);
    }

    public final void Wja3o2vx62(C4593OooO0Oo oooO0Oo) {
        this.listeners.add(oooO0Oo);
    }

    public final void cWbN6pumKk(long[] jArr, boolean[] zArr, int i) {
        C3607eyd3OXAZgV.OooO00o(i == 0 || !(jArr == null || zArr == null));
        this.adGroupCount = i;
        this.adGroupTimesMs = jArr;
        this.playedAdGroups = zArr;
        OooO0OO();
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.scrubberDrawable;
        if (drawable != null && drawable.isStateful() && this.scrubberDrawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    public long getPreferredUpdateDelay() {
        int width = (int) (((float) this.progressBar.width()) / this.density);
        if (width != 0) {
            long j = this.duration;
            if (!(j == 0 || j == C.TIME_UNSET)) {
                return j / ((long) width);
            }
        }
        return Long.MAX_VALUE;
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.scrubberDrawable;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public final void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        canvas.save();
        int height = this.progressBar.height();
        int centerY = this.progressBar.centerY() - (height / 2);
        int i = centerY + height;
        if (this.duration <= 0) {
            Rect rect = this.progressBar;
            canvas.drawRect((float) rect.left, (float) centerY, (float) rect.right, (float) i, this.unplayedPaint);
        } else {
            Rect rect2 = this.bufferedBar;
            int i2 = rect2.left;
            int i3 = rect2.right;
            int max = Math.max(Math.max(this.progressBar.left, i3), this.scrubberBar.right);
            int i4 = this.progressBar.right;
            if (max < i4) {
                canvas.drawRect((float) max, (float) centerY, (float) i4, (float) i, this.unplayedPaint);
            }
            int max2 = Math.max(i2, this.scrubberBar.right);
            if (i3 > max2) {
                canvas.drawRect((float) max2, (float) centerY, (float) i3, (float) i, this.bufferedPaint);
            }
            if (this.scrubberBar.width() > 0) {
                Rect rect3 = this.scrubberBar;
                canvas.drawRect((float) rect3.left, (float) centerY, (float) rect3.right, (float) i, this.playedPaint);
            }
            if (this.adGroupCount != 0) {
                long[] jArr = this.adGroupTimesMs;
                jArr.getClass();
                boolean[] zArr = this.playedAdGroups;
                zArr.getClass();
                int i5 = this.adMarkerWidth / 2;
                for (int i6 = 0; i6 < this.adGroupCount; i6++) {
                    long OooO00o = C4650Oooo0o0.OooO00o(jArr[i6], 0, this.duration);
                    Rect rect4 = this.progressBar;
                    int min = Math.min(rect4.width() - this.adMarkerWidth, Math.max(0, ((int) ((((long) this.progressBar.width()) * OooO00o) / this.duration)) - i5)) + rect4.left;
                    canvas.drawRect((float) min, (float) centerY, (float) (min + this.adMarkerWidth), (float) i, zArr[i6] ? this.playedAdMarkerPaint : this.adMarkerPaint);
                }
            }
        }
        if (this.duration > 0) {
            Rect rect5 = this.scrubberBar;
            int OyIbF7L6XB = C4650Oooo0o0.OyIbF7L6XB(rect5.right, rect5.left, this.progressBar.right);
            int centerY2 = this.scrubberBar.centerY();
            Drawable drawable = this.scrubberDrawable;
            if (drawable == null) {
                canvas2.drawCircle((float) OyIbF7L6XB, (float) centerY2, (float) ((int) ((((float) ((this.scrubbing || isFocused()) ? this.scrubberDraggedSize : isEnabled() ? this.scrubberEnabledSize : this.scrubberDisabledSize)) * this.scrubberScale) / 2.0f)), this.scrubberPaint);
            } else {
                int intrinsicWidth = ((int) (((float) drawable.getIntrinsicWidth()) * this.scrubberScale)) / 2;
                int intrinsicHeight = ((int) (((float) this.scrubberDrawable.getIntrinsicHeight()) * this.scrubberScale)) / 2;
                this.scrubberDrawable.setBounds(OyIbF7L6XB - intrinsicWidth, centerY2 - intrinsicHeight, OyIbF7L6XB + intrinsicWidth, centerY2 + intrinsicHeight);
                this.scrubberDrawable.draw(canvas2);
            }
        }
        canvas.restore();
    }

    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.scrubbing && !z) {
            OooO0O0(false);
        }
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ACCESSIBILITY_CLASS_NAME);
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.duration > 0) {
            if (C4650Oooo0o0.HISPj7KHQ7 >= 21) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
                return;
            }
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0018, code lost:
        if (R7N8DF4OVS(r0) == false) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001a, code lost:
        removeCallbacks(r4.stopScrubbingRunnable);
        postDelayed(r4.stopScrubbingRunnable, 1000);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0026, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onKeyDown(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            boolean r0 = r4.isEnabled()
            if (r0 == 0) goto L_0x0030
            long r0 = r4.getPositionIncrement()
            r2 = 66
            r3 = 1
            if (r5 == r2) goto L_0x0027
            switch(r5) {
                case 21: goto L_0x0013;
                case 22: goto L_0x0014;
                case 23: goto L_0x0027;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0030
        L_0x0013:
            long r0 = -r0
        L_0x0014:
            boolean r0 = r4.R7N8DF4OVS(r0)
            if (r0 == 0) goto L_0x0030
            java.lang.Runnable r5 = r4.stopScrubbingRunnable
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.stopScrubbingRunnable
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L_0x0027:
            boolean r0 = r4.scrubbing
            if (r0 == 0) goto L_0x0030
            r5 = 0
            r4.OooO0O0(r5)
            return r3
        L_0x0030:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0OOo.C4620R7N8DF4OVS.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        Rect rect;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i7 - getPaddingRight();
        int i9 = this.scrubberPaddingDisabled ? 0 : this.scrubberPadding;
        if (this.barGravity == 1) {
            i6 = (i8 - getPaddingBottom()) - this.touchTargetHeight;
            int i10 = this.barHeight;
            i5 = ((i8 - getPaddingBottom()) - i10) - Math.max(i9 - (i10 / 2), 0);
        } else {
            i6 = (i8 - this.touchTargetHeight) / 2;
            i5 = (i8 - this.barHeight) / 2;
        }
        this.seekBounds.set(paddingLeft, i6, paddingRight, this.touchTargetHeight + i6);
        Rect rect2 = this.progressBar;
        Rect rect3 = this.seekBounds;
        rect2.set(rect3.left + i9, i5, rect3.right - i9, this.barHeight + i5);
        if (C4650Oooo0o0.HISPj7KHQ7 >= 29 && !((rect = this.lastExclusionRectangle) != null && rect.width() == i7 && this.lastExclusionRectangle.height() == i8)) {
            Rect rect4 = new Rect(0, 0, i7, i8);
            this.lastExclusionRectangle = rect4;
            setSystemGestureExclusionRects(Collections.singletonList(rect4));
        }
        OooO0OO();
    }

    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.touchTargetHeight;
        } else if (mode != 1073741824) {
            size = Math.min(this.touchTargetHeight, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        Drawable drawable = this.scrubberDrawable;
        if (drawable != null && drawable.isStateful() && this.scrubberDrawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    public final void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.scrubberDrawable;
        if (drawable != null && C4650Oooo0o0.HISPj7KHQ7 >= 23 && drawable.setLayoutDirection(i)) {
            invalidate();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0033, code lost:
        if (r3 != 3) goto L_0x00ac;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.isEnabled()
            r1 = 0
            if (r0 == 0) goto L_0x00ac
            long r2 = r7.duration
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L_0x0011
            goto L_0x00ac
        L_0x0011:
            android.graphics.Point r0 = r7.touchPosition
            float r2 = r8.getX()
            int r2 = (int) r2
            float r3 = r8.getY()
            int r3 = (int) r3
            r0.set(r2, r3)
            android.graphics.Point r0 = r7.touchPosition
            int r2 = r0.x
            int r0 = r0.y
            int r3 = r8.getAction()
            r4 = 1
            if (r3 == 0) goto L_0x0084
            r5 = 3
            if (r3 == r4) goto L_0x0075
            r6 = 2
            if (r3 == r6) goto L_0x0037
            if (r3 == r5) goto L_0x0075
            goto L_0x00ac
        L_0x0037:
            boolean r8 = r7.scrubbing
            if (r8 == 0) goto L_0x00ac
            int r8 = r7.fineScrubYThreshold
            if (r0 >= r8) goto L_0x0055
            int r8 = r7.lastCoarseScrubXPosition
            int r2 = r2 - r8
            int r2 = r2 / r5
            int r2 = r2 + r8
            float r8 = (float) r2
            android.graphics.Rect r0 = r7.scrubberBar
            int r8 = (int) r8
            android.graphics.Rect r1 = r7.progressBar
            int r2 = r1.left
            int r1 = r1.right
            int r8 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OyIbF7L6XB(r8, r2, r1)
            r0.right = r8
            goto L_0x0067
        L_0x0055:
            r7.lastCoarseScrubXPosition = r2
            float r8 = (float) r2
            android.graphics.Rect r0 = r7.scrubberBar
            int r8 = (int) r8
            android.graphics.Rect r1 = r7.progressBar
            int r2 = r1.left
            int r1 = r1.right
            int r8 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OyIbF7L6XB(r8, r2, r1)
            r0.right = r8
        L_0x0067:
            long r0 = r7.getScrubberPosition()
            r7.OooO0Oo(r0)
            r7.OooO0OO()
            r7.invalidate()
            return r4
        L_0x0075:
            boolean r0 = r7.scrubbing
            if (r0 == 0) goto L_0x00ac
            int r8 = r8.getAction()
            if (r8 != r5) goto L_0x0080
            r1 = r4
        L_0x0080:
            r7.OooO0O0(r1)
            return r4
        L_0x0084:
            float r8 = (float) r2
            float r0 = (float) r0
            android.graphics.Rect r2 = r7.seekBounds
            int r8 = (int) r8
            int r0 = (int) r0
            boolean r0 = r2.contains(r8, r0)
            if (r0 == 0) goto L_0x00ac
            android.graphics.Rect r0 = r7.scrubberBar
            android.graphics.Rect r1 = r7.progressBar
            int r2 = r1.left
            int r1 = r1.right
            int r8 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OyIbF7L6XB(r8, r2, r1)
            r0.right = r8
            long r0 = r7.getScrubberPosition()
            r7.OooO00o(r0)
            r7.OooO0OO()
            r7.invalidate()
            return r4
        L_0x00ac:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0OOo.C4620R7N8DF4OVS.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.duration <= 0) {
            return false;
        }
        if (i == 8192) {
            if (R7N8DF4OVS(-getPositionIncrement())) {
                OooO0O0(false);
            }
        } else if (i != 4096) {
            return false;
        } else {
            if (R7N8DF4OVS(getPositionIncrement())) {
                OooO0O0(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(int i) {
        this.adMarkerPaint.setColor(i);
        invalidate(this.seekBounds);
    }

    public void setBufferedColor(int i) {
        this.bufferedPaint.setColor(i);
        invalidate(this.seekBounds);
    }

    public void setBufferedPosition(long j) {
        if (this.bufferedPosition != j) {
            this.bufferedPosition = j;
            OooO0OO();
        }
    }

    public void setDuration(long j) {
        if (this.duration != j) {
            this.duration = j;
            if (this.scrubbing && j == C.TIME_UNSET) {
                OooO0O0(true);
            }
            OooO0OO();
        }
    }

    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.scrubbing && !z) {
            OooO0O0(true);
        }
    }

    public void setKeyCountIncrement(int i) {
        C3607eyd3OXAZgV.OooO00o(i > 0);
        this.keyCountIncrement = i;
        this.keyTimeIncrement = C.TIME_UNSET;
    }

    public void setKeyTimeIncrement(long j) {
        C3607eyd3OXAZgV.OooO00o(j > 0);
        this.keyCountIncrement = -1;
        this.keyTimeIncrement = j;
    }

    public void setPlayedAdMarkerColor(int i) {
        this.playedAdMarkerPaint.setColor(i);
        invalidate(this.seekBounds);
    }

    public void setPlayedColor(int i) {
        this.playedPaint.setColor(i);
        invalidate(this.seekBounds);
    }

    public void setPosition(long j) {
        if (this.position != j) {
            this.position = j;
            setContentDescription(getProgressText());
            OooO0OO();
        }
    }

    public void setScrubberColor(int i) {
        this.scrubberPaint.setColor(i);
        invalidate(this.seekBounds);
    }

    public void setUnplayedColor(int i) {
        this.unplayedPaint.setColor(i);
        invalidate(this.seekBounds);
    }
}
