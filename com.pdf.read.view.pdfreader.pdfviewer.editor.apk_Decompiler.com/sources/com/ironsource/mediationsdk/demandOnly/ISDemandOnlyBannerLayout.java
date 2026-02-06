package com.ironsource.mediationsdk.demandOnly;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.s5;

public class ISDemandOnlyBannerLayout extends FrameLayout {
    /* access modifiers changed from: private */
    public View a;

    /* renamed from: b  reason: collision with root package name */
    private ISBannerSize f4934b;
    private String c;
    private Activity d;
    private boolean e = false;
    private s5 f;

    public class a implements Runnable {
        final /* synthetic */ View a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FrameLayout.LayoutParams f4935b;

        public a(View view, FrameLayout.LayoutParams layoutParams) {
            this.a = view;
            this.f4935b = layoutParams;
        }

        public void run() {
            ISDemandOnlyBannerLayout.this.removeAllViews();
            ViewParent parent = this.a.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.a);
            }
            View unused = ISDemandOnlyBannerLayout.this.a = this.a;
            ISDemandOnlyBannerLayout.this.addView(this.a, 0, this.f4935b);
        }
    }

    public ISDemandOnlyBannerLayout(Activity activity, ISBannerSize iSBannerSize) {
        super(activity);
        this.d = activity;
        this.f4934b = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
        this.f = new s5();
    }

    public Activity getActivity() {
        return this.d;
    }

    public ISDemandOnlyBannerListener getBannerDemandOnlyListener() {
        return (ISDemandOnlyBannerListener) this.f.a();
    }

    public View getBannerView() {
        return this.a;
    }

    public s5 getListener() {
        return this.f;
    }

    public String getPlacementName() {
        return this.c;
    }

    public ISBannerSize getSize() {
        return this.f4934b;
    }

    public boolean isDestroyed() {
        return this.e;
    }

    public void removeBannerListener() {
        IronLog.API.info();
        this.f.b(null);
    }

    public void setBannerDemandOnlyListener(ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
        IronLog.API.info();
        this.f.b(iSDemandOnlyBannerListener);
    }

    public void setPlacementName(String str) {
        this.c = str;
    }

    private ISDemandOnlyBannerLayout(Context context) {
        super(context);
    }

    public void a() {
        this.e = true;
        this.d = null;
        this.f4934b = null;
        this.c = null;
        this.a = null;
        removeBannerListener();
    }

    public void a(View view, FrameLayout.LayoutParams layoutParams) {
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(view, layoutParams));
    }
}
