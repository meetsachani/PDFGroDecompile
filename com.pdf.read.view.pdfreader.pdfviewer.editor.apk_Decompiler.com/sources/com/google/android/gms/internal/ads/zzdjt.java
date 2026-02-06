package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.zza;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zzbv;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.Executor;

public final class zzdjt {
    static final ImageView.ScaleType zza = ImageView.ScaleType.CENTER_INSIDE;
    private final zzg zzb;
    private final zzfcw zzc;
    private final zzdiy zzd;
    private final zzdit zze;
    @Nullable
    private final zzdkh zzf;
    @Nullable
    private final zzdkp zzg;
    private final Executor zzh;
    private final Executor zzi;
    private final zzbge zzj;
    private final zzdiq zzk;

    public zzdjt(zzg zzg2, zzfcw zzfcw, zzdiy zzdiy, zzdit zzdit, @Nullable zzdkh zzdkh, @Nullable zzdkp zzdkp, Executor executor, Executor executor2, zzdiq zzdiq) {
        this.zzb = zzg2;
        this.zzc = zzfcw;
        this.zzj = zzfcw.zzi;
        this.zzd = zzdiy;
        this.zze = zzdit;
        this.zzf = zzdkh;
        this.zzg = zzdkp;
        this.zzh = executor;
        this.zzi = executor2;
        this.zzk = zzdiq;
    }

    public static /* synthetic */ void zza(zzdjt zzdjt, ViewGroup viewGroup) {
        zzdit zzdit = zzdjt.zze;
        if (zzdit.zzf() != null) {
            boolean z = viewGroup != null;
            if (zzdit.zzc() == 2 || zzdit.zzc() == 1) {
                zzdjt.zzb.zzF(zzdjt.zzc.zzf, String.valueOf(zzdit.zzc()), z);
            } else if (zzdit.zzc() == 6) {
                zzg zzg2 = zzdjt.zzb;
                String str = zzdjt.zzc.zzf;
                zzg2.zzF(str, "2", z);
                zzg2.zzF(str, "1", z);
            }
        }
    }

    public static /* synthetic */ void zzb(zzdjt zzdjt, zzdkr zzdkr) {
        ViewGroup viewGroup;
        View view;
        ViewGroup viewGroup2;
        zzbgm zza2;
        Drawable drawable;
        zzdiy zzdiy = zzdjt.zzd;
        Context context = null;
        if (zzdiy.zzf() || zzdiy.zze()) {
            String[] strArr = {NativeAd.ASSET_ADCHOICES_CONTAINER_VIEW, "3011"};
            int i = 0;
            while (true) {
                if (i >= 2) {
                    break;
                }
                View zzg2 = zzdkr.zzg(strArr[i]);
                if (zzg2 instanceof ViewGroup) {
                    viewGroup = (ViewGroup) zzg2;
                    break;
                }
                i++;
            }
        }
        viewGroup = null;
        Context context2 = zzdkr.zzf().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        zzdit zzdit = zzdjt.zze;
        if (zzdit.zze() != null) {
            view = zzdit.zze();
            zzbge zzbge = zzdjt.zzj;
            if (zzbge != null && viewGroup == null) {
                zzh(layoutParams, zzbge.zze);
                view.setLayoutParams(layoutParams);
                viewGroup = null;
            }
        } else if (!(zzdit.zzl() instanceof zzbfz)) {
            view = null;
        } else {
            zzbfz zzbfz = (zzbfz) zzdit.zzl();
            if (viewGroup == null) {
                zzh(layoutParams, zzbfz.zzc());
                viewGroup = null;
            }
            zzbga zzbga = new zzbga(context2, zzbfz, layoutParams);
            zzbga.setContentDescription((CharSequence) zzbd.zzc().zzb(zzbde.zzed));
            view = zzbga;
        }
        if (view != null) {
            if (view.getParent() instanceof ViewGroup) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(view);
            } else {
                zza zza3 = new zza(zzdkr.zzf().getContext());
                zza3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                zza3.addView(view);
                FrameLayout zzh2 = zzdkr.zzh();
                if (zzh2 != null) {
                    zzh2.addView(zza3);
                }
            }
            zzdkr.zzq(zzdkr.zzk(), view, true);
        }
        zzfyq zzfyq = zzdjp.zza;
        int size = zzfyq.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                viewGroup2 = null;
                break;
            }
            View zzg3 = zzdkr.zzg((String) zzfyq.get(i2));
            i2++;
            if (zzg3 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) zzg3;
                break;
            }
        }
        zzdjt.zzi.execute(new zzdjq(zzdjt, viewGroup2));
        if (viewGroup2 != null) {
            if (!zzdjt.zzi(viewGroup2, true)) {
                if (!((Boolean) zzbd.zzc().zzb(zzbde.zzkw)).booleanValue() || !zzdjt.zzi(viewGroup2, false)) {
                    viewGroup2.removeAllViews();
                    View zzf2 = zzdkr.zzf();
                    if (zzf2 != null) {
                        context = zzf2.getContext();
                    }
                    if (context != null && (zza2 = zzdjt.zzk.zza()) != null) {
                        try {
                            IObjectWrapper zzi2 = zza2.zzi();
                            if (zzi2 != null && (drawable = (Drawable) ObjectWrapper.unwrap(zzi2)) != null) {
                                ImageView imageView = new ImageView(context);
                                imageView.setImageDrawable(drawable);
                                IObjectWrapper zzj2 = zzdkr.zzj();
                                if (zzj2 != null) {
                                    if (((Boolean) zzbd.zzc().zzb(zzbde.zzgu)).booleanValue()) {
                                        imageView.setScaleType((ImageView.ScaleType) ObjectWrapper.unwrap(zzj2));
                                        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                                        viewGroup2.addView(imageView);
                                    }
                                }
                                imageView.setScaleType(zza);
                                imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                                viewGroup2.addView(imageView);
                            }
                        } catch (RemoteException unused) {
                            int i3 = zze.zza;
                            zzo.zzj("Could not get main image drawable");
                        }
                    }
                } else if (zzdit.zzq() != null) {
                    zzdit.zzq().zzar(new zzdjs(zzdkr, viewGroup2));
                }
            } else if (zzdit.zzs() != null) {
                zzdit.zzs().zzar(new zzdjs(zzdkr, viewGroup2));
            }
        }
    }

    private static void zzh(RelativeLayout.LayoutParams layoutParams, int i) {
        if (i == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    private final boolean zzi(@NonNull ViewGroup viewGroup, boolean z) {
        View zzf2 = z ? this.zze.zzf() : this.zze.zzg();
        if (zzf2 == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (zzf2.getParent() instanceof ViewGroup) {
            ((ViewGroup) zzf2.getParent()).removeView(zzf2);
        }
        viewGroup.addView(zzf2, ((Boolean) zzbd.zzc().zzb(zzbde.zzef)).booleanValue() ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-2, -2, 17));
        return true;
    }

    public final void zzc(@Nullable zzdkr zzdkr) {
        zzdkh zzdkh;
        if (zzdkr != null && (zzdkh = this.zzf) != null && zzdkr.zzh() != null && this.zzd.zzg()) {
            try {
                zzdkr.zzh().addView(zzdkh.zza());
            } catch (zzcfs e) {
                zze.zzb("web view can not be obtained", e);
            }
        }
    }

    public final void zzd(@Nullable zzdkr zzdkr) {
        if (zzdkr != null) {
            Context context = zzdkr.zzf().getContext();
            if (!zzbv.zzi(context, this.zzd.zza)) {
                return;
            }
            if (!(context instanceof Activity)) {
                int i = zze.zza;
                zzo.zze("Activity context is needed for policy validator.");
                return;
            }
            zzdkp zzdkp = this.zzg;
            if (zzdkp != null && zzdkr.zzh() != null) {
                try {
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    windowManager.addView(zzdkp.zza(zzdkr.zzh(), windowManager), zzbv.zzb());
                } catch (zzcfs e) {
                    zze.zzb("web view can not be obtained", e);
                }
            }
        }
    }

    public final void zze(zzdkr zzdkr) {
        this.zzh.execute(new zzdjr(this, zzdkr));
    }

    public final boolean zzf(@NonNull ViewGroup viewGroup) {
        return zzi(viewGroup, false);
    }

    public final boolean zzg(@NonNull ViewGroup viewGroup) {
        return zzi(viewGroup, true);
    }
}
