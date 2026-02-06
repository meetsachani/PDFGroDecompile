package oOOO0O0O.o0o0OO;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.grow.common.utilities.ads.shimmer.ShimmerFrameLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0o0OO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6256HISPj7KHQ7 {
    @Nullable
    private View adMainLayout;
    @NotNull
    private final Context context;
    private final boolean isShimmerVisible;
    @Nullable
    private NativeAdView nativeAdView;
    @Nullable
    private View shimmerMainLayout;

    /* JADX WARNING: type inference failed for: r2v3, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C6256HISPj7KHQ7(android.content.Context r2, android.view.ViewGroup r3, boolean r4) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.lang.String r0 = "constraintLayout"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            r1.<init>()
            r1.context = r2
            r1.isShimmerVisible = r4
            com.google.android.gms.ads.nativead.NativeAdView r4 = new com.google.android.gms.ads.nativead.NativeAdView
            r4.<init>(r2)
            r1.nativeAdView = r4
            android.view.ViewParent r2 = r4.getParent()
            boolean r4 = r2 instanceof android.view.ViewGroup
            r0 = 0
            if (r4 == 0) goto L_0x0024
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            goto L_0x0025
        L_0x0024:
            r2 = r0
        L_0x0025:
            if (r2 == 0) goto L_0x002e
            com.google.android.gms.ads.nativead.NativeAdView r4 = r1.nativeAdView
            if (r4 == 0) goto L_0x002e
            r4.removeView(r2)
        L_0x002e:
            android.view.ViewParent r2 = r3.getParent()
            boolean r4 = r2 instanceof android.view.ViewGroup
            if (r4 == 0) goto L_0x0039
            r0 = r2
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
        L_0x0039:
            if (r0 == 0) goto L_0x003e
            r0.removeView(r3)
        L_0x003e:
            r1.Wja3o2vx62(r3)
            com.google.android.gms.ads.nativead.NativeAdView r2 = r1.nativeAdView
            if (r2 == 0) goto L_0x0048
            r2.addView(r3)
        L_0x0048:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OO.C6256HISPj7KHQ7.<init>(android.content.Context, android.view.ViewGroup, boolean):void");
    }

    public final void BsUTWEAMAI() {
        View view = this.adMainLayout;
        if (view != null) {
            view.setVisibility(0);
        }
        if (this.isShimmerVisible) {
            View view2 = this.shimmerMainLayout;
            ShimmerFrameLayout shimmerFrameLayout = view2 instanceof ShimmerFrameLayout ? (ShimmerFrameLayout) view2 : null;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.DxDJysLV5r();
            }
        }
        View view3 = this.shimmerMainLayout;
        if (view3 != null) {
            view3.setVisibility(8);
        }
    }

    public final void DxDJysLV5r() {
        View view = this.adMainLayout;
        if (view != null) {
            view.setVisibility(8);
        }
        if (this.isShimmerVisible) {
            View view2 = this.shimmerMainLayout;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.shimmerMainLayout;
            ShimmerFrameLayout shimmerFrameLayout = view3 instanceof ShimmerFrameLayout ? (ShimmerFrameLayout) view3 : null;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.eyd3OXAZgV();
                return;
            }
            return;
        }
        View view4 = this.shimmerMainLayout;
        if (view4 != null) {
            view4.setVisibility(8);
        }
    }

    public final NativeAdView HISPj7KHQ7() {
        return this.nativeAdView;
    }

    public final void Wja3o2vx62(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                ViewGroup viewGroup2 = (ViewGroup) childAt;
                if (viewGroup2.getChildCount() > 0) {
                    if (viewGroup2.getId() != -1) {
                        int id = viewGroup2.getId();
                        if (id == R.id.adLib_gnt_id_vg_adView_main) {
                            this.adMainLayout = childAt;
                        } else if (id == R.id.adLib_gnt_id_vg_shimmer_main) {
                            this.shimmerMainLayout = childAt;
                        }
                    }
                    Wja3o2vx62(viewGroup2);
                }
            }
            if (childAt.getId() != -1) {
                int id2 = childAt.getId();
                if (id2 == R.id.adLib_gnt_id_vg_shimmer_main) {
                    this.shimmerMainLayout = childAt;
                } else if (id2 == R.id.adLib_gnt_id_img_icon) {
                    NativeAdView nativeAdView2 = this.nativeAdView;
                    if (nativeAdView2 != null) {
                        nativeAdView2.setIconView(childAt);
                    }
                } else if (id2 == R.id.adLib_gnt_id_txt_primary) {
                    NativeAdView nativeAdView3 = this.nativeAdView;
                    if (nativeAdView3 != null) {
                        nativeAdView3.setHeadlineView(childAt);
                    }
                } else if (id2 == R.id.adLib_gnt_id_txt_description) {
                    NativeAdView nativeAdView4 = this.nativeAdView;
                    if (nativeAdView4 != null) {
                        nativeAdView4.setBodyView(childAt);
                    }
                } else if (id2 == R.id.adLib_gnt_id_txt_cta) {
                    NativeAdView nativeAdView5 = this.nativeAdView;
                    if (nativeAdView5 != null) {
                        nativeAdView5.setCallToActionView(childAt);
                    }
                } else if (id2 == R.id.adLib_gnt_id_txt_rating) {
                    NativeAdView nativeAdView6 = this.nativeAdView;
                    if (nativeAdView6 != null) {
                        nativeAdView6.setStarRatingView(childAt);
                    }
                } else if (id2 == R.id.adLib_gnt_id_txt_price) {
                    NativeAdView nativeAdView7 = this.nativeAdView;
                    if (nativeAdView7 != null) {
                        nativeAdView7.setPriceView(childAt);
                    }
                } else if (id2 == R.id.adLib_gnt_id_txt_advertiser) {
                    NativeAdView nativeAdView8 = this.nativeAdView;
                    if (nativeAdView8 != null) {
                        nativeAdView8.setAdvertiserView(childAt);
                    }
                } else if (id2 == R.id.adLib_gnt_id_txt_store) {
                    NativeAdView nativeAdView9 = this.nativeAdView;
                    if (nativeAdView9 != null) {
                        nativeAdView9.setStoreView(childAt);
                    }
                } else if (id2 == R.id.adLib_gnt_id_fl_media) {
                    MediaView mediaView = new MediaView(this.context);
                    mediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    ((FrameLayout) childAt).addView(mediaView);
                    NativeAdView nativeAdView10 = this.nativeAdView;
                    if (nativeAdView10 != null) {
                        nativeAdView10.setMediaView(mediaView);
                    }
                }
            }
        }
    }

    public final void eyd3OXAZgV() {
        if (this.isShimmerVisible) {
            View view = this.shimmerMainLayout;
            ShimmerFrameLayout shimmerFrameLayout = view instanceof ShimmerFrameLayout ? (ShimmerFrameLayout) view : null;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.DxDJysLV5r();
            }
        }
        View view2 = this.shimmerMainLayout;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.adMainLayout;
        if (view3 != null) {
            view3.setVisibility(8);
        }
    }
}
