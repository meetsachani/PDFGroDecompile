package oOOO0O0O.oO0OOOo0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooOo extends FrameLayout {
    private static final int AD_OPTIONS_VIEW_SIZE = 20;
    @NotNull
    public static final C7826OooOo0o Companion = new C7826OooOo0o((C8263OyIbF7L6XB) null);
    private ImageView icon;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOo(@NotNull Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        initView(context);
    }

    private final void initView(Context context) {
        this.icon = new ImageView(context);
        int dpToPixels = OooOo00.INSTANCE.dpToPixels(context, 20);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dpToPixels, dpToPixels);
        ImageView imageView = this.icon;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams);
            ImageView imageView2 = this.icon;
            if (imageView2 != null) {
                addView(imageView2);
            } else {
                C8255OooO0o0.Ooooo00("icon");
                throw null;
            }
        } else {
            C8255OooO0o0.Ooooo00("icon");
            throw null;
        }
    }

    public final void destroy() {
        try {
            ImageView imageView = this.icon;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof BitmapDrawable) {
                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
                ImageView imageView2 = this.icon;
                if (imageView2 != null) {
                    imageView2.setImageDrawable((Drawable) null);
                    removeAllViews();
                    if (getParent() != null) {
                        ViewParent parent = getParent();
                        C8255OooO0o0.OooOO0O(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((ViewGroup) parent).removeView(this);
                        return;
                    }
                    return;
                }
                C8255OooO0o0.Ooooo00("icon");
                throw null;
            }
            C8255OooO0o0.Ooooo00("icon");
            throw null;
        } catch (Exception e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.w("NativeAd", "error msg: " + e.getLocalizedMessage());
        }
    }

    @NotNull
    public final ImageView getPrivacyIcon$vungle_ads_release() {
        ImageView imageView = this.icon;
        if (imageView != null) {
            return imageView;
        }
        C8255OooO0o0.Ooooo00("icon");
        throw null;
    }

    public final void renderTo(@NotNull FrameLayout frameLayout, int i) {
        C8255OooO0o0.OooOOO0(frameLayout, "rootView");
        if (getParent() != null) {
            ViewParent parent = getParent();
            C8255OooO0o0.OooOO0O(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(this);
        }
        frameLayout.addView(this);
        OooOo00 oooOo00 = OooOo00.INSTANCE;
        Context context = getContext();
        C8255OooO0o0.OooOO0o(context, "context");
        int dpToPixels = oooOo00.dpToPixels(context, 20);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dpToPixels, dpToPixels);
        if (i == 0) {
            layoutParams.gravity = 8388659;
        } else if (i == 1) {
            layoutParams.gravity = 8388661;
        } else if (i == 2) {
            layoutParams.gravity = 8388691;
        } else if (i != 3) {
            layoutParams.gravity = 8388661;
        } else {
            layoutParams.gravity = 8388693;
        }
        setLayoutParams(layoutParams);
        frameLayout.requestLayout();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOo(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
        initView(context);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOo(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C8255OooO0o0.OooOOO0(context, "context");
        initView(context);
    }
}
