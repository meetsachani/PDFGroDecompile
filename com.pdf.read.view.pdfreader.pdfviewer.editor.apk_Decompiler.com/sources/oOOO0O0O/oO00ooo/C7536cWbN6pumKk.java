package oOOO0O0O.oO00oOo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO00oOo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C7536cWbN6pumKk extends RelativeLayout {
    private ImageView imageView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7536cWbN6pumKk(@NotNull Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        initView(context);
    }

    private final void initView(Context context) {
        this.imageView = new ImageView(context);
        RelativeLayout.LayoutParams BsUTWEAMAI = C3038OoooO.BsUTWEAMAI(-1, -1, 13);
        ImageView imageView2 = this.imageView;
        if (imageView2 != null) {
            imageView2.setLayoutParams(BsUTWEAMAI);
            ImageView imageView3 = this.imageView;
            if (imageView3 != null) {
                imageView3.setAdjustViewBounds(true);
                ImageView imageView4 = this.imageView;
                if (imageView4 != null) {
                    addView(imageView4);
                    requestLayout();
                    return;
                }
                C8255OooO0o0.Ooooo00("imageView");
                throw null;
            }
            C8255OooO0o0.Ooooo00("imageView");
            throw null;
        }
        C8255OooO0o0.Ooooo00("imageView");
        throw null;
    }

    public final void destroy() {
        try {
            ImageView imageView2 = this.imageView;
            if (imageView2 != null) {
                Drawable drawable = imageView2.getDrawable();
                if (drawable instanceof BitmapDrawable) {
                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
                ImageView imageView3 = this.imageView;
                if (imageView3 != null) {
                    imageView3.setImageDrawable((Drawable) null);
                    ImageView imageView4 = this.imageView;
                    if (imageView4 == null) {
                        C8255OooO0o0.Ooooo00("imageView");
                        throw null;
                    } else if (imageView4.getParent() != null) {
                        ImageView imageView5 = this.imageView;
                        if (imageView5 != null) {
                            ViewParent parent = imageView5.getParent();
                            C8255OooO0o0.OooOO0O(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                            ViewGroup viewGroup = (ViewGroup) parent;
                            ImageView imageView6 = this.imageView;
                            if (imageView6 != null) {
                                viewGroup.removeView(imageView6);
                            } else {
                                C8255OooO0o0.Ooooo00("imageView");
                                throw null;
                            }
                        } else {
                            C8255OooO0o0.Ooooo00("imageView");
                            throw null;
                        }
                    }
                } else {
                    C8255OooO0o0.Ooooo00("imageView");
                    throw null;
                }
            } else {
                C8255OooO0o0.Ooooo00("imageView");
                throw null;
            }
        } catch (Exception e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.w("NativeAd", "error msg: " + e.getLocalizedMessage());
        }
    }

    @NotNull
    public final ImageView getMainImage$vungle_ads_release() {
        ImageView imageView2 = this.imageView;
        if (imageView2 != null) {
            return imageView2;
        }
        C8255OooO0o0.Ooooo00("imageView");
        throw null;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7536cWbN6pumKk(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
        initView(context);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7536cWbN6pumKk(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C8255OooO0o0.OooOOO0(context, "context");
        initView(context);
    }
}
