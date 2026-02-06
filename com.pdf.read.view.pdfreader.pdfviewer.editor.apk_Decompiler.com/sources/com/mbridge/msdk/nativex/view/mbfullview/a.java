package com.mbridge.msdk.nativex.view.mbfullview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.e;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.nativex.view.mbfullview.BaseView;
import java.lang.ref.WeakReference;

public class a {

    /* renamed from: b  reason: collision with root package name */
    private static volatile a f5769b;
    private WeakReference<Context> a;

    /* renamed from: com.mbridge.msdk.nativex.view.mbfullview.a$a  reason: collision with other inner class name */
    public class C0204a implements Runnable {
        final /* synthetic */ BaseView a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f5770b;

        public C0204a(BaseView baseView, boolean z) {
            this.a = baseView;
            this.f5770b = z;
        }

        public void run() {
            this.a.getmAnimationPlayer().setBackgroundColor(Color.parseColor("#ff4c8fdf"));
            this.a.getmAnimationPlayer().getBackground().setAlpha(this.f5770b ? 200 : 255);
            a.this.a((View) this.a.getmAnimationPlayer());
        }
    }

    public static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.mbridge.msdk.nativex.view.mbfullview.BaseView$a[] r0 = com.mbridge.msdk.nativex.view.mbfullview.BaseView.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.mbridge.msdk.nativex.view.mbfullview.BaseView$a r1 = com.mbridge.msdk.nativex.view.mbfullview.BaseView.a.FULL_TOP_VIEW     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.mbridge.msdk.nativex.view.mbfullview.BaseView$a r1 = com.mbridge.msdk.nativex.view.mbfullview.BaseView.a.FULL_MIDDLE_VIEW     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.nativex.view.mbfullview.a.b.<clinit>():void");
        }
    }

    public class c implements com.mbridge.msdk.foundation.same.image.c {
        private WeakReference<MBridgeTopFullView> a;

        public c(MBridgeTopFullView mBridgeTopFullView) {
            this.a = new WeakReference<>(mBridgeTopFullView);
        }

        public void onFailedLoad(String str, String str2) {
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            WeakReference<MBridgeTopFullView> weakReference = this.a;
            if (weakReference != null && weakReference.get() != null) {
                this.a.get().getMBridgeFullViewDisplayIcon().setImageBitmap(a.this.a(bitmap, 25));
            }
        }
    }

    private a(Context context) {
        this.a = new WeakReference<>(context);
    }

    public void b(boolean z, boolean z2, BaseView baseView) {
        if (z2) {
            new Handler().postDelayed(new C0204a(baseView, z), 1000);
        }
    }

    public static a a(Context context) {
        if (f5769b == null) {
            synchronized (a.class) {
                try {
                    if (f5769b == null) {
                        f5769b = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5769b;
    }

    public void a(BaseView.a aVar, CampaignEx campaignEx, BaseView baseView) {
        int i = b.a[aVar.ordinal()];
        if (i == 1) {
            MBridgeTopFullView mBridgeTopFullView = (MBridgeTopFullView) baseView;
            if (mBridgeTopFullView != null) {
                Context context = this.a.get();
                if (context != null) {
                    com.mbridge.msdk.foundation.same.image.b.a(context).a(campaignEx.getIconUrl(), new c(mBridgeTopFullView));
                }
                mBridgeTopFullView.getMBridgeFullViewDisplayTitle().setText(campaignEx.getAppName());
                mBridgeTopFullView.getMBridgeFullViewDisplayDscription().setText(campaignEx.getAppDesc());
                mBridgeTopFullView.getMBridgeFullTvInstall().setText(campaignEx.getAdCall());
                mBridgeTopFullView.getStarLevelLayoutView().setRating((int) campaignEx.getRating());
            }
        } else if (i == 2) {
            baseView.getMBridgeFullTvInstall().setText(campaignEx.getAdCall());
        }
    }

    public void a(boolean z, BaseView baseView) {
        if (baseView instanceof MBridgeTopFullView) {
            MBridgeTopFullView mBridgeTopFullView = (MBridgeTopFullView) baseView;
            int i = z ? 0 : 8;
            mBridgeTopFullView.getMBridgeFullViewDisplayIcon().setVisibility(i);
            mBridgeTopFullView.getMBridgeFullViewDisplayTitle().setVisibility(i);
            mBridgeTopFullView.getMBridgeFullViewDisplayDscription().setVisibility(i);
            mBridgeTopFullView.getStarLevelLayoutView().setVisibility(i);
        }
    }

    public void a(boolean z, BaseView baseView, int i) {
        RelativeLayout.LayoutParams layoutParams;
        int i2;
        Context context = this.a.get();
        if (context != null) {
            if (z) {
                layoutParams = new RelativeLayout.LayoutParams((int) (a(z) / 3.0f), t0.a(context, 45.0f));
                layoutParams.addRule(11);
                layoutParams.addRule(12);
                layoutParams.bottomMargin = t0.a(context, 10.0f);
                if (!e.a(context) || i != 0) {
                    i2 = t0.a(context, 8.0f);
                } else {
                    i2 = t0.a(context, 8.0f) + t0.c(context);
                }
                layoutParams.rightMargin = i2;
            } else {
                layoutParams = new RelativeLayout.LayoutParams(-1, t0.a(context, 45.0f));
                layoutParams.addRule(12);
            }
            baseView.getmAnimationContent().setLayoutParams(layoutParams);
        }
    }

    private float a(boolean z) {
        try {
            Context context = this.a.get();
            if (context == null) {
                return 0.0f;
            }
            float i = (float) t0.i(context);
            return z ? i + ((float) t0.c(context)) : i;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    public void a(boolean z, boolean z2, BaseView baseView) {
        int parseColor = Color.parseColor("#ff264870");
        baseView.getmAnimationPlayer().setBackgroundColor(parseColor);
        Context context = this.a.get();
        if (z) {
            if (baseView.style == BaseView.a.FULL_TOP_VIEW && context != null) {
                baseView.getmAnimationContent().setBackgroundResource(g0.a(context, "mbridge_nativex_fullview_background", "drawable"));
                baseView.getmAnimationPlayer().setBackgroundColor(parseColor);
            }
            if (z2) {
                baseView.getmAnimationPlayer().getBackground().setAlpha(80);
            } else {
                baseView.getmAnimationPlayer().setBackgroundColor(Color.parseColor("#ff4c8fdf"));
                baseView.getmAnimationPlayer().getBackground().setAlpha(200);
            }
            b(z, z2, baseView);
        } else if (baseView.style == BaseView.a.FULL_MIDDLE_VIEW) {
            b(z, z2, baseView);
        } else if (context != null) {
            baseView.getmAnimationContent().setBackgroundResource(g0.a(context, "mbridge_nativex_cta_por_pre", "drawable"));
            baseView.getmAnimationPlayer().setBackgroundResource(g0.a(context, "mbridge_nativex_cta_por_pre", "drawable"));
        }
    }

    public void a(BaseView baseView) {
        baseView.getmAnimationPlayer().clearAnimation();
    }

    /* access modifiers changed from: private */
    public void a(View view) {
        if (view != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.2f, 1.0f);
            alphaAnimation.setDuration(800);
            alphaAnimation.setInterpolator(new LinearInterpolator());
            alphaAnimation.setRepeatCount(2);
            alphaAnimation.setRepeatMode(1);
            view.startAnimation(alphaAnimation);
        }
    }

    /* access modifiers changed from: private */
    public Bitmap a(Bitmap bitmap, int i) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        bitmap.getWidth();
        float f = (float) i;
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    public void a(View view, BaseView baseView) {
        if (view != null && baseView != null) {
            view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            baseView.i.addView(view);
        }
    }

    public void a(BaseView baseView, boolean z) {
        if (baseView != null) {
            baseView.setSystemUiVisibility(z ? 0 : 4098);
        }
    }
}
