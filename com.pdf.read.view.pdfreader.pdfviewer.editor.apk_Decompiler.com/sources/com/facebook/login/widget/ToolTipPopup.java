package com.facebook.login.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.cWbN6pumKk;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.R;
import java.lang.ref.WeakReference;
import oOOO0O0O.o0000Oo0.C1220OooO0Oo;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o0OO00oo.C3963Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ToolTipPopup {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    public static final long DEFAULT_POPUP_DISPLAY_TIME = 6000;
    @NotNull
    private final WeakReference<View> anchorViewRef;
    @NotNull
    private final Context context;
    private long nuxDisplayTime = DEFAULT_POPUP_DISPLAY_TIME;
    @Nullable
    private C3963Wja3o2vx62 popupContent;
    @Nullable
    private PopupWindow popupWindow;
    @NotNull
    private final ViewTreeObserver.OnScrollChangedListener scrollListener = new C1220OooO0Oo(this, 1);
    @NotNull
    private Style style = Style.BLUE;
    @NotNull
    private final String text;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public enum Style {
        BLUE,
        BLACK
    }

    public ToolTipPopup(@NotNull String str, @NotNull View view) {
        C8255OooO0o0.OooOOO0(str, "text");
        C8255OooO0o0.OooOOO0(view, "anchor");
        this.text = str;
        this.anchorViewRef = new WeakReference<>(view);
        Context context2 = view.getContext();
        C8255OooO0o0.OooOO0o(context2, "anchor.context");
        this.context = context2;
    }

    public static void HISPj7KHQ7(ToolTipPopup toolTipPopup) {
        PopupWindow popupWindow2;
        Class<ToolTipPopup> cls = ToolTipPopup.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(toolTipPopup, "this$0");
                if (toolTipPopup.anchorViewRef.get() != null && (popupWindow2 = toolTipPopup.popupWindow) != null && popupWindow2.isShowing()) {
                    if (popupWindow2.isAboveAnchor()) {
                        C3963Wja3o2vx62 wja3o2vx62 = toolTipPopup.popupContent;
                        if (wja3o2vx62 != null) {
                            wja3o2vx62.BsUTWEAMAI();
                            return;
                        }
                        return;
                    }
                    C3963Wja3o2vx62 wja3o2vx622 = toolTipPopup.popupContent;
                    if (wja3o2vx622 != null) {
                        wja3o2vx622.R7N8DF4OVS();
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public final void Wja3o2vx62() {
        ViewTreeObserver viewTreeObserver;
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                View view = this.anchorViewRef.get();
                if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                    viewTreeObserver.removeOnScrollChangedListener(this.scrollListener);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void dismiss() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                Wja3o2vx62();
                PopupWindow popupWindow2 = this.popupWindow;
                if (popupWindow2 != null) {
                    popupWindow2.dismiss();
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void setNuxDisplayTime(long j) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                this.nuxDisplayTime = j;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void setStyle(@NotNull Style style2) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(style2, "style");
                this.style = style2;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void show() {
        ViewTreeObserver viewTreeObserver;
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                if (this.anchorViewRef.get() != null) {
                    C3963Wja3o2vx62 wja3o2vx62 = new C3963Wja3o2vx62(this.context);
                    this.popupContent = wja3o2vx62;
                    View findViewById = wja3o2vx62.findViewById(R.id.com_facebook_tooltip_bubble_view_text_body);
                    C8255OooO0o0.OooOO0O(findViewById, "null cannot be cast to non-null type android.widget.TextView");
                    ((TextView) findViewById).setText(this.text);
                    if (this.style == Style.BLUE) {
                        wja3o2vx62.HISPj7KHQ7().setBackgroundResource(R.drawable.com_facebook_tooltip_blue_background);
                        wja3o2vx62.Wja3o2vx62().setImageResource(R.drawable.com_facebook_tooltip_blue_bottomnub);
                        wja3o2vx62.eyd3OXAZgV().setImageResource(R.drawable.com_facebook_tooltip_blue_topnub);
                        wja3o2vx62.DxDJysLV5r().setImageResource(R.drawable.com_facebook_tooltip_blue_xout);
                    } else {
                        wja3o2vx62.HISPj7KHQ7().setBackgroundResource(R.drawable.com_facebook_tooltip_black_background);
                        wja3o2vx62.Wja3o2vx62().setImageResource(R.drawable.com_facebook_tooltip_black_bottomnub);
                        wja3o2vx62.eyd3OXAZgV().setImageResource(R.drawable.com_facebook_tooltip_black_topnub);
                        wja3o2vx62.DxDJysLV5r().setImageResource(R.drawable.com_facebook_tooltip_black_xout);
                    }
                    Context context2 = this.context;
                    C8255OooO0o0.OooOO0O(context2, "null cannot be cast to non-null type android.app.Activity");
                    View decorView = ((Activity) context2).getWindow().getDecorView();
                    C8255OooO0o0.OooOO0o(decorView, "window.decorView");
                    int width = decorView.getWidth();
                    int height = decorView.getHeight();
                    if (!CrashShieldHandler.isObjectCrashing(this)) {
                        Wja3o2vx62();
                        View view = this.anchorViewRef.get();
                        if (!(view == null || (viewTreeObserver = view.getViewTreeObserver()) == null)) {
                            viewTreeObserver.addOnScrollChangedListener(this.scrollListener);
                        }
                    }
                    wja3o2vx62.measure(View.MeasureSpec.makeMeasureSpec(width, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(height, Integer.MIN_VALUE));
                    PopupWindow popupWindow2 = new PopupWindow(wja3o2vx62, wja3o2vx62.getMeasuredWidth(), wja3o2vx62.getMeasuredHeight());
                    this.popupWindow = popupWindow2;
                    popupWindow2.showAsDropDown(this.anchorViewRef.get());
                    if (!CrashShieldHandler.isObjectCrashing(this)) {
                        try {
                            PopupWindow popupWindow3 = this.popupWindow;
                            if (popupWindow3 != null && popupWindow3.isShowing()) {
                                if (popupWindow3.isAboveAnchor()) {
                                    C3963Wja3o2vx62 wja3o2vx622 = this.popupContent;
                                    if (wja3o2vx622 != null) {
                                        wja3o2vx622.BsUTWEAMAI();
                                    }
                                } else {
                                    C3963Wja3o2vx62 wja3o2vx623 = this.popupContent;
                                    if (wja3o2vx623 != null) {
                                        wja3o2vx623.R7N8DF4OVS();
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            CrashShieldHandler.handleThrowable(th, this);
                        }
                    }
                    long j = this.nuxDisplayTime;
                    if (j > 0) {
                        wja3o2vx62.postDelayed(new C3381OooO0Oo(this, 24), j);
                    }
                    popupWindow2.setTouchable(true);
                    wja3o2vx62.setOnClickListener(new cWbN6pumKk(this, 10));
                }
            } catch (Throwable th2) {
                CrashShieldHandler.handleThrowable(th2, this);
            }
        }
    }
}
