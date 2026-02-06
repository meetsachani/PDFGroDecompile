package com.mbridge.msdk.dycreator.binding;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.dycreator.baseview.MBApkInfoView;
import com.mbridge.msdk.dycreator.baseview.MBFeedBack;
import com.mbridge.msdk.dycreator.baseview.MBLogoTextView;
import com.mbridge.msdk.dycreator.baseview.MBSplashClickView;
import com.mbridge.msdk.dycreator.baseview.MBSplashImageBgView;
import com.mbridge.msdk.dycreator.baseview.MBSplashPortView;
import com.mbridge.msdk.dycreator.baseview.MBSplashShakeView;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bridge.MBSplashData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.listener.DyCountDownListenerWrapper;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.subjectfactory.a;
import com.mbridge.msdk.dycreator.viewmodel.BaseViewModel;
import com.mbridge.msdk.dycreator.viewobserver.h;
import com.mbridge.msdk.dycreator.viewobserver.i;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.n0;
import com.mbridge.msdk.foundation.tools.o0;

public final class b {
    private static volatile b g;
    private com.mbridge.msdk.dycreator.viewobserver.d a = ((com.mbridge.msdk.dycreator.viewobserver.d) com.mbridge.msdk.dycreator.subjectfactory.a.a().a(a.b.VIEW_OBSERVER));

    /* renamed from: b  reason: collision with root package name */
    private com.mbridge.msdk.dycreator.viewobserver.c f5486b = ((com.mbridge.msdk.dycreator.viewobserver.c) com.mbridge.msdk.dycreator.subjectfactory.a.a().a(a.b.CLICK_OBSERVER));
    private com.mbridge.msdk.dycreator.viewobserver.f c = ((com.mbridge.msdk.dycreator.viewobserver.f) com.mbridge.msdk.dycreator.subjectfactory.a.a().a(a.b.EFFECT_OBSERVER));
    private h d = ((h) com.mbridge.msdk.dycreator.subjectfactory.a.a().a(a.b.REPORT_OBSERVER));
    private BaseViewModel e;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.shake.b f;

    public class a implements com.mbridge.msdk.dycreator.viewobserver.g {
        final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        public void a(Object obj) {
            try {
                View view = this.a;
                if (view instanceof InterBase) {
                    b.this.b((InterBase) view, obj);
                }
            } catch (Exception e) {
                o0.b("MBDataBinding", e.getMessage());
            }
        }
    }

    /* renamed from: com.mbridge.msdk.dycreator.binding.b$b  reason: collision with other inner class name */
    public class C0163b implements com.mbridge.msdk.dycreator.viewobserver.e {
        final /* synthetic */ View a;

        public C0163b(View view) {
            this.a = view;
        }

        public void a(Object obj) {
            try {
                View view = this.a;
                if (view instanceof InterBase) {
                    b.this.a((InterBase) view, obj);
                }
            } catch (Exception e) {
                o0.b("MBDataBinding", e.getMessage());
            }
        }
    }

    public class c implements i {
        final /* synthetic */ View a;

        public c(View view) {
            this.a = view;
        }

        public void a(Object obj) {
            try {
                View view = this.a;
                if (view instanceof InterBase) {
                    b.this.c((InterBase) view, obj);
                }
            } catch (Exception e) {
                o0.b("MBDataBinding", e.getMessage());
            }
        }
    }

    public class d implements com.mbridge.msdk.dycreator.viewobserver.b {
        final /* synthetic */ View a;

        public d(View view) {
            this.a = view;
        }

        public void a(Object obj) {
            if (obj != null) {
                try {
                    if (com.mbridge.msdk.dycreator.utils.d.a(this.a, (com.mbridge.msdk.dycreator.viewdata.base.a) obj)) {
                        b.this.a(this.a, obj);
                    }
                } catch (Exception e) {
                    o0.b("MBDataBinding", e.getMessage());
                }
            }
        }
    }

    public class e implements DyCountDownListenerWrapper {
        final /* synthetic */ boolean a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5491b;
        final /* synthetic */ String c;
        final /* synthetic */ View d;

        public e(boolean z, String str, String str2, View view) {
            this.a = z;
            this.f5491b = str;
            this.c = str2;
            this.d = view;
        }

        public void getCountDownValue(int i) {
            if (i == 0) {
                SplashResData splashResData = new SplashResData();
                splashResData.seteAction(EAction.CLOSE);
                EventBus.getDefault().post(splashResData);
                return;
            }
            ((TextView) this.d).setText(com.mbridge.msdk.dycreator.utils.d.a(this.a, i, this.f5491b, this.c));
        }
    }

    public class f implements com.mbridge.msdk.foundation.same.image.c {
        final /* synthetic */ com.mbridge.msdk.dycreator.viewdata.base.a a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f5492b;

        public f(com.mbridge.msdk.dycreator.viewdata.base.a aVar, View view) {
            this.a = aVar;
            this.f5492b = view;
        }

        public void onFailedLoad(String str, String str2) {
            View view = this.f5492b;
            if (view != null) {
                ((ImageView) view).setBackgroundColor(-7829368);
            }
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (bitmap != null) {
                try {
                    if (!bitmap.isRecycled()) {
                        boolean z = bitmap.getWidth() > bitmap.getHeight();
                        if ((this.a.getEffectData().getOrientation() == 1 ? this.f5492b.getResources().getConfiguration().orientation : this.a.getEffectData().getOrientation()) == 1) {
                            if (z) {
                                View view = this.f5492b;
                                if (view instanceof MBSplashPortView) {
                                    if (view.getParent() != null) {
                                        ((ViewGroup) this.f5492b.getParent()).setVisibility(8);
                                        return;
                                    }
                                    return;
                                } else if (view instanceof MBSplashImageBgView) {
                                    view.setVisibility(0);
                                    Bitmap a2 = n0.a(bitmap);
                                    ((MBSplashImageBgView) this.f5492b).setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    ((MBSplashImageBgView) this.f5492b).setImageBitmap(a2);
                                    return;
                                }
                            } else {
                                View view2 = this.f5492b;
                                if (view2 instanceof MBSplashPortView) {
                                    view2.setVisibility(0);
                                    ((MBSplashPortView) this.f5492b).setScaleType(ImageView.ScaleType.FIT_CENTER);
                                    ((MBSplashPortView) this.f5492b).setImageBitmap(bitmap);
                                    return;
                                } else if (view2 instanceof MBSplashImageBgView) {
                                    view2.setVisibility(8);
                                    return;
                                } else if (view2 instanceof InterBase) {
                                    String effectDes = ((InterBase) view2).getEffectDes();
                                    ViewGroup viewGroup = (ViewGroup) this.f5492b.getParent();
                                    if (viewGroup != null) {
                                        com.mbridge.msdk.dycreator.utils.d.a(effectDes, viewGroup, true);
                                    }
                                }
                            }
                        } else if (z) {
                            View view3 = this.f5492b;
                            if (view3 instanceof MBSplashPortView) {
                                view3.setVisibility(0);
                                ((MBSplashPortView) this.f5492b).setScaleType(ImageView.ScaleType.FIT_XY);
                                ((ImageView) this.f5492b).setImageBitmap(bitmap);
                                return;
                            } else if (view3 instanceof MBSplashImageBgView) {
                                view3.setVisibility(8);
                                ((MBSplashImageBgView) this.f5492b).setImageBitmap(n0.a(bitmap));
                                return;
                            } else if (view3 instanceof InterBase) {
                                String effectDes2 = ((InterBase) view3).getEffectDes();
                                ViewGroup viewGroup2 = (ViewGroup) this.f5492b.getParent();
                                if (viewGroup2 != null) {
                                    com.mbridge.msdk.dycreator.utils.d.a(effectDes2, viewGroup2, true);
                                }
                            }
                        } else {
                            View view4 = this.f5492b;
                            if (view4 instanceof MBSplashPortView) {
                                view4.setVisibility(0);
                                ((MBSplashPortView) this.f5492b).setImageBitmap(bitmap);
                                return;
                            } else if (view4 instanceof MBSplashImageBgView) {
                                view4.setVisibility(0);
                                Bitmap a3 = n0.a(bitmap);
                                ((MBSplashImageBgView) this.f5492b).setScaleType(ImageView.ScaleType.CENTER_CROP);
                                ((MBSplashImageBgView) this.f5492b).setImageBitmap(a3);
                                return;
                            } else if (view4 instanceof InterBase) {
                                String effectDes3 = ((InterBase) view4).getEffectDes();
                                ViewGroup viewGroup3 = (ViewGroup) this.f5492b.getParent();
                                if (viewGroup3 != null) {
                                    com.mbridge.msdk.dycreator.utils.d.a(effectDes3, viewGroup3, true);
                                }
                            }
                        }
                        ((ImageView) this.f5492b).setImageBitmap(bitmap);
                        return;
                    }
                } catch (Exception e) {
                    o0.b("MBDataBinding", e.getMessage());
                    return;
                }
            }
            ((ImageView) this.f5492b).setBackgroundColor(-7829368);
        }
    }

    public class g extends com.mbridge.msdk.shake.b {
        final /* synthetic */ View g;
        final /* synthetic */ MBSplashData h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(int i2, int i3, View view, MBSplashData mBSplashData) {
            super(i2, i3);
            this.g = view;
            this.h = mBSplashData;
        }

        public void a() {
            View view = this.g;
            if (view != null) {
                try {
                    if (view.getGlobalVisibleRect(new Rect())) {
                        SplashResData splashResData = new SplashResData();
                        this.h.setClickType(4);
                        splashResData.setBaseViewData(this.h);
                        splashResData.seteAction(EAction.DOWNLOAD);
                        EventBus.getDefault().post(splashResData);
                        com.mbridge.msdk.shake.a.a().b(b.this.f);
                    }
                } catch (Exception e) {
                    o0.b("MBDataBinding", e.getMessage());
                }
            }
        }
    }

    private b() {
    }

    public void d(View view) {
        a((com.mbridge.msdk.dycreator.viewobserver.g) new a(view), view.getId());
    }

    public void b(View view) {
        a((i) new c(view), view.getId());
    }

    public void c(View view) {
        a((com.mbridge.msdk.dycreator.viewobserver.e) new C0163b(view), view.getId());
    }

    public static b a() {
        if (g == null) {
            synchronized (b.class) {
                try {
                    if (g == null) {
                        g = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return g;
    }

    /* access modifiers changed from: private */
    public void b(InterBase interBase, Object obj) {
        if (interBase != null && obj != null) {
            String reportDes = interBase.getReportDes();
            if (!TextUtils.isEmpty(reportDes)) {
                try {
                    if ((obj instanceof com.mbridge.msdk.dycreator.viewdata.base.a) && ((com.mbridge.msdk.dycreator.viewdata.base.a) obj).getBindData() != null) {
                        interBase.setDynamicReport(reportDes, ((com.mbridge.msdk.dycreator.viewdata.base.a) obj).getBindData());
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void c(InterBase interBase, Object obj) {
        if (interBase != null && obj != null) {
            String bindDataDes = interBase.getBindDataDes();
            if (!TextUtils.isEmpty(bindDataDes)) {
                try {
                    Object a2 = com.mbridge.msdk.dycreator.utils.d.a(obj, bindDataDes);
                    if (a2 != null) {
                        if (interBase instanceof ViewGroup) {
                            b((ViewGroup) interBase, a2, (com.mbridge.msdk.dycreator.viewdata.base.a) obj);
                        } else if (interBase instanceof View) {
                            a((View) interBase, a2, (com.mbridge.msdk.dycreator.viewdata.base.a) obj);
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private void a(i iVar, int i) {
        com.mbridge.msdk.dycreator.viewobserver.d dVar = this.a;
        if (dVar != null) {
            dVar.a(iVar, i);
        }
    }

    private void b(ViewGroup viewGroup, Object obj, com.mbridge.msdk.dycreator.viewdata.base.a aVar) {
        if (viewGroup != null) {
            if (viewGroup instanceof MBSplashClickView) {
                if (aVar == null || aVar.getEffectData() == null || !aVar.getEffectData().isClickButtonVisible()) {
                    viewGroup.setVisibility(8);
                } else if (aVar.getEffectData().isShakeVisible()) {
                    viewGroup.setVisibility(8);
                } else if (obj != null && !TextUtils.isEmpty(obj.toString())) {
                    viewGroup.setVisibility(0);
                    ((MBSplashClickView) viewGroup).initView(obj.toString());
                }
            }
            if (!(viewGroup instanceof MBSplashShakeView)) {
                return;
            }
            if (aVar == null || aVar.getEffectData() == null || !aVar.getEffectData().isShakeVisible()) {
                viewGroup.setVisibility(8);
            } else if (obj != null && !TextUtils.isEmpty(obj.toString())) {
                viewGroup.setVisibility(0);
                ((MBSplashShakeView) viewGroup).initView(obj.toString());
            }
        }
    }

    private void a(com.mbridge.msdk.dycreator.viewobserver.b bVar, int i) {
        com.mbridge.msdk.dycreator.viewobserver.c cVar = this.f5486b;
        if (cVar != null) {
            cVar.a(bVar, i);
        }
    }

    private void a(com.mbridge.msdk.dycreator.viewobserver.e eVar, int i) {
        com.mbridge.msdk.dycreator.viewobserver.f fVar = this.c;
        if (fVar != null) {
            fVar.a(eVar, i);
        }
    }

    private void a(com.mbridge.msdk.dycreator.viewobserver.g gVar, int i) {
        h hVar = this.d;
        if (hVar != null) {
            hVar.a(gVar, i);
        }
    }

    public void a(View view) {
        if (view != null) {
            try {
                if (view instanceof InterBase) {
                    String actionDes = ((InterBase) view).getActionDes();
                    if (TextUtils.isEmpty(actionDes)) {
                        return;
                    }
                    if (actionDes.startsWith("click")) {
                        a((com.mbridge.msdk.dycreator.viewobserver.b) new d(view), view.getId());
                    } else if (!actionDes.equals("move")) {
                        if (!actionDes.equals("long_click")) {
                            actionDes.equals("wobble");
                        }
                    }
                }
            } catch (Exception e2) {
                o0.b("MBDataBinding", e2.getMessage());
            }
        }
    }

    public synchronized void b() {
        try {
            com.mbridge.msdk.dycreator.viewobserver.c cVar = this.f5486b;
            if (cVar != null) {
                cVar.a();
            }
            com.mbridge.msdk.dycreator.viewobserver.d dVar = this.a;
            if (dVar != null) {
                dVar.a();
            }
            com.mbridge.msdk.dycreator.viewobserver.f fVar = this.c;
            if (fVar != null) {
                fVar.a();
            }
            if (this.e != null) {
                this.e = null;
            }
            if (this.f != null) {
                this.f = null;
            }
            if (g != null) {
                g = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* access modifiers changed from: private */
    public void a(InterBase interBase, Object obj) {
        if (interBase != null && obj != null) {
            String effectDes = interBase.getEffectDes();
            if (!TextUtils.isEmpty(effectDes)) {
                try {
                    if (interBase instanceof ViewGroup) {
                        a((ViewGroup) interBase, (Object) effectDes, (com.mbridge.msdk.dycreator.viewdata.base.a) obj);
                    } else if (interBase instanceof View) {
                        a((View) interBase, (Object) effectDes, obj);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private void a(ViewGroup viewGroup, Object obj, com.mbridge.msdk.dycreator.viewdata.base.a aVar) {
        if (obj != null && (obj instanceof String)) {
            if (obj.equals("wobble") && (viewGroup instanceof MBSplashShakeView)) {
                if (aVar.getEffectData().isShakeVisible()) {
                    if (this.f != null) {
                        com.mbridge.msdk.shake.a.a().b(this.f);
                    }
                    com.mbridge.msdk.shake.a.a().a(a((View) viewGroup, (MBSplashData) aVar));
                } else if (this.f != null) {
                    com.mbridge.msdk.shake.a.a().b(this.f);
                }
            }
            if (obj.equals("visible") && (viewGroup instanceof MBApkInfoView)) {
                if (!aVar.getEffectData().isApkInfoVisible()) {
                    viewGroup.setVisibility(8);
                } else if (!(aVar instanceof MBSplashData) || TextUtils.isEmpty(((MBSplashData) aVar).getAppInfo())) {
                    viewGroup.setVisibility(4);
                } else {
                    viewGroup.setVisibility(0);
                }
            }
            obj.equals("anim");
        }
    }

    private void a(View view, Object obj, Object obj2) {
        boolean z;
        int i;
        if (obj != null && (obj instanceof String)) {
            com.mbridge.msdk.dycreator.viewdata.base.a aVar = (com.mbridge.msdk.dycreator.viewdata.base.a) obj2;
            if (obj.equals("countdown") && view != null && (view instanceof TextView) && aVar != null) {
                TextView textView = (TextView) view;
                String str = (String) textView.getText();
                String p = k0.p(view.getContext());
                DyOption effectData = aVar.getEffectData();
                if (effectData != null) {
                    boolean isCanSkip = effectData.isCanSkip();
                    i = effectData.getCountDownTime();
                    z = isCanSkip;
                } else {
                    i = 5;
                    z = false;
                }
                textView.setText(com.mbridge.msdk.dycreator.utils.d.a(z, i, str, p));
                aVar.getEffectData().setDyCountDownListenerWrapper(new e(z, str, p, view));
            }
            obj.equals("anim");
            if (obj.equals("visible")) {
                if (view instanceof MBFeedBack) {
                    if (com.mbridge.msdk.foundation.feedback.b.b().a()) {
                        view.setVisibility(0);
                    } else {
                        view.setVisibility(8);
                    }
                }
                if ((view instanceof MBLogoTextView) && aVar != null && aVar.getEffectData() != null && !aVar.getEffectData().isLogoVisible()) {
                    ((MBLogoTextView) view).setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                }
            }
        }
    }

    private void a(View view, Object obj, com.mbridge.msdk.dycreator.viewdata.base.a aVar) {
        if (view != null && obj != null) {
            try {
                if (view instanceof TextView) {
                    try {
                        ((TextView) view).setText(String.valueOf(obj).replace("\\n", "\n"));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else if (view instanceof ImageView) {
                    if (obj instanceof Integer) {
                        ((ImageView) view).setImageResource(((Integer) obj).intValue());
                    }
                    if (obj instanceof String) {
                        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(obj.toString(), new f(aVar, view));
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(View view, Object obj) {
        if (view != null && obj != null && (obj instanceof com.mbridge.msdk.dycreator.viewdata.base.a)) {
            view.setOnClickListener(new a((com.mbridge.msdk.dycreator.viewdata.base.a) obj));
        }
    }

    public void a(BaseViewModel baseViewModel) {
        this.e = baseViewModel;
        if (baseViewModel != null) {
            baseViewModel.setClickSubject(this.f5486b);
            this.e.setConcreteSubject(this.a);
            this.e.setEffectSubject(this.c);
            this.e.setReportSubject(this.d);
        }
    }

    private com.mbridge.msdk.shake.b a(View view, MBSplashData mBSplashData) {
        if (mBSplashData != null) {
            try {
                DyOption dyOption = mBSplashData.getDyOption();
                if (dyOption != null && dyOption.isShakeVisible() && this.f == null) {
                    this.f = new g(dyOption.getShakeStrenght(), dyOption.getShakeTime() * 1000, view, mBSplashData);
                }
            } catch (Exception e2) {
                o0.b("MBDataBinding", e2.getMessage());
            }
        }
        return this.f;
    }
}
