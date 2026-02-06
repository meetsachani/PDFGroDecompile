package com.google.android.gms.ads.nativead;

import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.client.zzff;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzbgm;
import com.google.android.gms.internal.ads.zzbgt;

public final class NativeAdView extends FrameLayout {
    private final FrameLayout zza;
    @Nullable
    private final zzbgt zzb = zze();

    public NativeAdView(@NonNull Context context) {
        super(context);
        this.zza = zzd(context);
    }

    public static /* synthetic */ void zzb(@NonNull NativeAdView nativeAdView, @NonNull ImageView.ScaleType scaleType) {
        zzbgt zzbgt = nativeAdView.zzb;
        if (zzbgt != null && scaleType != null) {
            try {
                zzbgt.zzdA(ObjectWrapper.wrap(scaleType));
            } catch (RemoteException e) {
                zzo.zzh("Unable to call setMediaViewImageScaleType on delegate", e);
            }
        }
    }

    public static /* synthetic */ void zzc(@NonNull NativeAdView nativeAdView, @NonNull MediaContent mediaContent) {
        zzbgt zzbgt = nativeAdView.zzb;
        if (zzbgt != null) {
            try {
                if (mediaContent instanceof zzff) {
                    zzbgt.zzdz(((zzff) mediaContent).zzc());
                } else if (mediaContent == null) {
                    zzbgt.zzdz((zzbgm) null);
                } else {
                    zzo.zze("Use MediaContent provided by NativeAd.getMediaContent");
                }
            } catch (RemoteException e) {
                zzo.zzh("Unable to call setMediaContent on delegate", e);
            }
        }
    }

    private final FrameLayout zzd(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        return frameLayout;
    }

    @Nullable
    private final zzbgt zze() {
        if (isInEditMode()) {
            return null;
        }
        FrameLayout frameLayout = this.zza;
        return zzbb.zza().zzj(frameLayout.getContext(), this, frameLayout);
    }

    private final void zzf(String str, @Nullable View view) {
        zzbgt zzbgt = this.zzb;
        if (zzbgt != null) {
            try {
                zzbgt.zzdx(str, ObjectWrapper.wrap(view));
            } catch (RemoteException e) {
                zzo.zzh("Unable to call setAssetView on delegate", e);
            }
        }
    }

    public final void addView(@NonNull View view, int i, @NonNull ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        super.bringChildToFront(this.zza);
    }

    public final void bringChildToFront(@NonNull View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.zza;
        if (frameLayout != view) {
            super.bringChildToFront(frameLayout);
        }
    }

    public void destroy() {
        zzbgt zzbgt = this.zzb;
        if (zzbgt != null) {
            try {
                zzbgt.zzc();
            } catch (RemoteException e) {
                zzo.zzh("Unable to destroy native ad view", e);
            }
        }
    }

    public final boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        zzbgt zzbgt = this.zzb;
        if (zzbgt != null) {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzlW)).booleanValue()) {
                try {
                    zzbgt.zzd(ObjectWrapper.wrap(motionEvent));
                } catch (RemoteException e) {
                    zzo.zzh("Unable to call handleTouchEvent on delegate", e);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Nullable
    public AdChoicesView getAdChoicesView() {
        View zza2 = zza("3011");
        if (zza2 instanceof AdChoicesView) {
            return (AdChoicesView) zza2;
        }
        return null;
    }

    @Nullable
    public final View getAdvertiserView() {
        return zza("3005");
    }

    @Nullable
    public final View getBodyView() {
        return zza("3004");
    }

    @Nullable
    public final View getCallToActionView() {
        return zza("3002");
    }

    @Nullable
    public final View getHeadlineView() {
        return zza("3001");
    }

    @Nullable
    public final View getIconView() {
        return zza("3003");
    }

    @Nullable
    public final View getImageView() {
        return zza("3008");
    }

    @Nullable
    public final MediaView getMediaView() {
        View zza2 = zza("3010");
        if (zza2 instanceof MediaView) {
            return (MediaView) zza2;
        }
        if (zza2 == null) {
            return null;
        }
        zzo.zze("View is not an instance of MediaView");
        return null;
    }

    @Nullable
    public final View getPriceView() {
        return zza("3007");
    }

    @Nullable
    public final View getStarRatingView() {
        return zza("3009");
    }

    @Nullable
    public final View getStoreView() {
        return zza("3006");
    }

    public final void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        zzbgt zzbgt = this.zzb;
        if (zzbgt != null) {
            try {
                zzbgt.zze(ObjectWrapper.wrap(view), i);
            } catch (RemoteException e) {
                zzo.zzh("Unable to call onVisibilityChanged on delegate", e);
            }
        }
    }

    public final void removeAllViews() {
        super.removeAllViews();
        addView(this.zza);
    }

    public final void removeView(@NonNull View view) {
        if (this.zza != view) {
            super.removeView(view);
        }
    }

    public void setAdChoicesView(@Nullable AdChoicesView adChoicesView) {
        zzf("3011", adChoicesView);
    }

    public final void setAdvertiserView(@Nullable View view) {
        zzf("3005", view);
    }

    public final void setBodyView(@Nullable View view) {
        zzf("3004", view);
    }

    public final void setCallToActionView(@Nullable View view) {
        zzf("3002", view);
    }

    public final void setClickConfirmingView(@Nullable View view) {
        zzbgt zzbgt = this.zzb;
        if (zzbgt != null) {
            try {
                zzbgt.zzdy(ObjectWrapper.wrap(view));
            } catch (RemoteException e) {
                zzo.zzh("Unable to call setClickConfirmingView on delegate", e);
            }
        }
    }

    public final void setHeadlineView(@Nullable View view) {
        zzf("3001", view);
    }

    public final void setIconView(@Nullable View view) {
        zzf("3003", view);
    }

    public final void setImageView(@Nullable View view) {
        zzf("3008", view);
    }

    public final void setMediaView(@Nullable MediaView mediaView) {
        zzf("3010", mediaView);
        if (mediaView != null) {
            mediaView.zza(new zzb(this));
            mediaView.zzb(new zzc(this));
        }
    }

    public void setNativeAd(@NonNull NativeAd nativeAd) {
        zzbgt zzbgt = this.zzb;
        if (zzbgt != null) {
            try {
                zzbgt.zzdB((IObjectWrapper) nativeAd.zza());
            } catch (RemoteException e) {
                zzo.zzh("Unable to call setNativeAd on delegate", e);
            }
        }
    }

    public final void setPriceView(@Nullable View view) {
        zzf("3007", view);
    }

    public final void setStarRatingView(@Nullable View view) {
        zzf("3009", view);
    }

    public final void setStoreView(@Nullable View view) {
        zzf("3006", view);
    }

    @Nullable
    public final View zza(@NonNull String str) {
        zzbgt zzbgt = this.zzb;
        if (zzbgt != null) {
            try {
                IObjectWrapper zzb2 = zzbgt.zzb(str);
                if (zzb2 != null) {
                    return (View) ObjectWrapper.unwrap(zzb2);
                }
            } catch (RemoteException e) {
                zzo.zzh("Unable to call getAssetView on delegate", e);
            }
        }
        return null;
    }

    public NativeAdView(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.zza = zzd(context);
    }

    public NativeAdView(@NonNull Context context, @NonNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.zza = zzd(context);
    }

    public NativeAdView(@NonNull Context context, @NonNull AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.zza = zzd(context);
    }
}
