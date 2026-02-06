package oOOO0O0O.oO0OOO0O;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00ooOO.C3393OooOo0o;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooOO0 {
    @NotNull
    public static final OooO0o Companion = new OooO0o((C8263OyIbF7L6XB) null);
    private static final int MIN_VISIBILITY_PERCENTAGE = 1;
    private static final String TAG = OooOO0.class.getSimpleName();
    private static final int VISIBILITY_THROTTLE_MILLIS = 100;
    @NotNull
    private final Rect clipRect;
    /* access modifiers changed from: private */
    public boolean isVisibilityScheduled;
    @NotNull
    private final ViewTreeObserver.OnPreDrawListener onPreDrawListener;
    /* access modifiers changed from: private */
    public boolean setViewTreeObserverSucceed;
    /* access modifiers changed from: private */
    @NotNull
    public final Map<View, C7807OooO0oo> trackedViews;
    @NotNull
    private final Handler visibilityHandler;
    @NotNull
    private final OooO visibilityRunnable;
    @NotNull
    private WeakReference<ViewTreeObserver> weakViewTreeObserver;

    public OooOO0(@NotNull Context context, @NotNull Map<View, C7807OooO0oo> map, @NotNull Handler handler) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(map, "trackedViews");
        C8255OooO0o0.OooOOO0(handler, "visibilityHandler");
        this.trackedViews = map;
        this.visibilityHandler = handler;
        this.clipRect = new Rect();
        this.visibilityRunnable = new OooO(this);
        this.onPreDrawListener = new C3393OooOo0o(this, 2);
        this.weakViewTreeObserver = new WeakReference<>((Object) null);
        this.setViewTreeObserverSucceed = setViewTreeObserver(context, (View) null);
    }

    /* access modifiers changed from: private */
    /* renamed from: _init_$lambda-0  reason: not valid java name */
    public static final boolean m4420_init_$lambda0(OooOO0 oooOO0) {
        C8255OooO0o0.OooOOO0(oooOO0, "this$0");
        oooOO0.scheduleVisibilityCheck();
        return true;
    }

    public static /* synthetic */ void getOnPreDrawListener$annotations() {
    }

    private final View getTopView(Context context, View view) {
        View findViewById = context instanceof Activity ? ((Activity) context).getWindow().getDecorView().findViewById(16908290) : null;
        if (findViewById != null || view == null) {
            return findViewById;
        }
        int i = C1550OoooOo0.HISPj7KHQ7;
        if (!view.isAttachedToWindow()) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            String str = TAG;
            C8255OooO0o0.OooOO0o(str, "TAG");
            oooO0oo.w(str, "Trying to call View#rootView() on an unattached View.");
        }
        View rootView = view.getRootView();
        if (rootView != null) {
            findViewById = rootView.findViewById(16908290);
        }
        return findViewById == null ? rootView : findViewById;
    }

    public static /* synthetic */ void getWeakViewTreeObserver$annotations() {
    }

    /* access modifiers changed from: private */
    public final boolean isVisible(View view, int i) {
        if (view == null || view.getVisibility() != 0 || view.getParent() == null) {
            return false;
        }
        ViewParent parent = view.getParent();
        while (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.getVisibility() != 0) {
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.w("ImpressionTracker", "Parent visibility is not visible: " + parent);
                return false;
            }
            parent = viewGroup.getParent();
        }
        if (!view.getGlobalVisibleRect(this.clipRect)) {
            return false;
        }
        long height = ((long) this.clipRect.height()) * ((long) this.clipRect.width());
        long height2 = ((long) view.getHeight()) * ((long) view.getWidth());
        return height2 > 0 && ((long) 100) * height >= ((long) i) * height2;
    }

    /* access modifiers changed from: private */
    public final void scheduleVisibilityCheck() {
        if (!this.isVisibilityScheduled) {
            this.isVisibilityScheduled = true;
            this.visibilityHandler.postDelayed(this.visibilityRunnable, 100);
        }
    }

    private final boolean setViewTreeObserver(Context context, View view) {
        ViewTreeObserver viewTreeObserver = this.weakViewTreeObserver.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            return true;
        }
        View topView = getTopView(context, view);
        if (topView == null) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            String str = TAG;
            C8255OooO0o0.OooOO0o(str, "TAG");
            oooO0oo.d(str, "Unable to set ViewTreeObserver due to no available root view.");
            return false;
        }
        ViewTreeObserver viewTreeObserver2 = topView.getViewTreeObserver();
        if (!viewTreeObserver2.isAlive()) {
            C7754OooO0oo oooO0oo2 = OooO.Companion;
            String str2 = TAG;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            oooO0oo2.d(str2, "The root view tree observer was not alive");
            return false;
        }
        this.weakViewTreeObserver = new WeakReference<>(viewTreeObserver2);
        viewTreeObserver2.addOnPreDrawListener(this.onPreDrawListener);
        return true;
    }

    public final void addView(@NotNull View view, @Nullable C7806OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(view, "view");
        this.setViewTreeObserverSucceed = setViewTreeObserver(view.getContext(), view);
        C7807OooO0oo oooO0oo = this.trackedViews.get(view);
        if (oooO0oo == null) {
            oooO0oo = new C7807OooO0oo();
            this.trackedViews.put(view, oooO0oo);
            scheduleVisibilityCheck();
        }
        oooO0oo.setMinViewablePercent(1);
        oooO0oo.setImpressionListener(oooO0oO);
    }

    public final void clear() {
        this.trackedViews.clear();
        this.visibilityHandler.removeMessages(0);
        this.isVisibilityScheduled = false;
    }

    public final void destroy() {
        clear();
        ViewTreeObserver viewTreeObserver = this.weakViewTreeObserver.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.onPreDrawListener);
        }
        this.weakViewTreeObserver.clear();
    }

    @NotNull
    public final ViewTreeObserver.OnPreDrawListener getOnPreDrawListener() {
        return this.onPreDrawListener;
    }

    @NotNull
    public final WeakReference<ViewTreeObserver> getWeakViewTreeObserver() {
        return this.weakViewTreeObserver;
    }

    public final void removeView(@NotNull View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        this.trackedViews.remove(view);
    }

    public final void setWeakViewTreeObserver(@NotNull WeakReference<ViewTreeObserver> weakReference) {
        C8255OooO0o0.OooOOO0(weakReference, "<set-?>");
        this.weakViewTreeObserver = weakReference;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public OooOO0(@NotNull Context context) {
        this(context, new WeakHashMap(10), new Handler(Looper.getMainLooper()));
        C8255OooO0o0.OooOOO0(context, "context");
    }
}
