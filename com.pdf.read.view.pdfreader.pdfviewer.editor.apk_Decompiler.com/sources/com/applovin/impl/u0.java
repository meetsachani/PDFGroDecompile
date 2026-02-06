package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.applovin.impl.p0;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.q0;
import com.applovin.impl.s0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.applovin.sdk.R;
import com.facebook.bolts.SJowARcXwM;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import oOOO0O0O.o00ooOO.C3395OooOoO0;

public class u0 {
    /* access modifiers changed from: private */
    public final k a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3538b;
    private List c;
    private String d;
    /* access modifiers changed from: private */
    public q0 e;
    private p0.c f;
    /* access modifiers changed from: private */
    public q0 g;
    /* access modifiers changed from: private */
    public Dialog h;
    /* access modifiers changed from: private */
    public p0.b i = new p0.b();
    private final b j = new a();

    public class a extends b {
        public a() {
        }

        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            if (!(activity instanceof AppLovinWebViewActivity) && u0.this.g != null) {
                if (u0.this.h != null) {
                    u0 u0Var = u0.this;
                    if (!d.a(u0Var.a(u0Var.h))) {
                        u0.this.h.dismiss();
                    }
                    Dialog unused = u0.this.h = null;
                }
                q0 a2 = u0.this.g;
                q0 unused2 = u0.this.g = null;
                u0 u0Var2 = u0.this;
                u0Var2.a(u0Var2.e, a2, activity);
            }
        }
    }

    public class b implements DialogInterface.OnClickListener {
        final /* synthetic */ s0 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q0 f3539b;
        final /* synthetic */ Activity c;

        public b(s0 s0Var, q0 q0Var, Activity activity) {
            this.a = s0Var;
            this.f3539b = q0Var;
            this.c = activity;
        }

        public void onClick(DialogInterface dialogInterface, int i) {
            q0 unused = u0.this.g = null;
            Dialog unused2 = u0.this.h = null;
            q0 a2 = u0.this.a(this.a.a());
            if (a2 == null) {
                u0.this.a("Destination state for TOS/PP alert is null");
                return;
            }
            u0.this.a(this.f3539b, a2, this.c);
            if (a2.c() != q0.b.ALERT) {
                dialogInterface.dismiss();
            }
        }
    }

    public class c extends ClickableSpan {
        final /* synthetic */ Uri a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f3540b;

        public c(Uri uri, Activity activity) {
            this.a = uri;
            this.f3540b = activity;
        }

        public void onClick(View view) {
            a7.a(this.a, this.f3540b, u0.this.a);
        }
    }

    public class d extends ClickableSpan {
        final /* synthetic */ Uri a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f3541b;

        public d(Uri uri, Activity activity) {
            this.a = uri;
            this.f3541b = activity;
        }

        public void onClick(View view) {
            a7.a(this.a, this.f3541b, u0.this.a);
        }
    }

    public class e implements CmpServiceImpl.e {
        final /* synthetic */ q0 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f3542b;

        public e(q0 q0Var, Activity activity) {
            this.a = q0Var;
            this.f3542b = activity;
        }

        public void a(AppLovinCmpError appLovinCmpError) {
            u0.this.i.a(appLovinCmpError);
            u0.this.a(this.a, this.f3542b, Boolean.valueOf(appLovinCmpError == null));
        }
    }

    public class f implements CmpServiceImpl.e {
        final /* synthetic */ q0 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f3543b;

        public f(q0 q0Var, Activity activity) {
            this.a = q0Var;
            this.f3543b = activity;
        }

        public void a(AppLovinCmpError appLovinCmpError) {
            u0.this.i.a(appLovinCmpError);
            u0.this.a(this.a, this.f3543b, Boolean.valueOf(appLovinCmpError == null));
        }
    }

    public class g implements CmpServiceImpl.f {
        final /* synthetic */ q0 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f3544b;

        public g(q0 q0Var, Activity activity) {
            this.a = q0Var;
            this.f3544b = activity;
        }

        public void a(AppLovinCmpError appLovinCmpError) {
            if (appLovinCmpError != null) {
                u0.this.i.a(appLovinCmpError);
            } else {
                u0.this.i.c();
            }
            u0.this.b(this.a, this.f3544b);
        }
    }

    public class h implements Runnable {
        final /* synthetic */ q0 a;

        public h(q0 q0Var) {
            this.a = q0Var;
        }

        public void run() {
            u0 u0Var = u0.this;
            u0Var.a(u0Var.e, this.a, u0.this.a.u0());
        }
    }

    public u0(k kVar) {
        this.a = kVar;
        this.f3538b = ((Integer) kVar.a(l4.t6)).intValue();
    }

    private void c(q0 q0Var, Activity activity) {
        AppLovinSdkUtils.runOnUiThread(new SJowARcXwM(this, 21, q0Var, activity));
    }

    /* access modifiers changed from: private */
    public void b(q0 q0Var, Activity activity) {
        a(q0Var, activity, (Boolean) null);
    }

    private void b() {
        this.c = null;
        this.e = null;
        this.a.e().b(this.j);
        p0.c cVar = this.f;
        if (cVar != null) {
            cVar.a(this.i);
            this.f = null;
        }
        this.i = new p0.b();
    }

    public void a(Activity activity, p0.c cVar) {
        a(q0.a.IS_AL_GDPR.b(), activity, cVar);
    }

    public void a(int i2, Activity activity, p0.c cVar) {
        if (this.c != null) {
            this.a.O();
            if (o.a()) {
                o O = this.a.O();
                O.a("ConsentFlowStateMachine", "Unable to start states: " + this.c);
            }
            this.a.O();
            if (o.a()) {
                o O2 = this.a.O();
                O2.a("ConsentFlowStateMachine", "Consent flow already in progress for states: " + this.c);
            }
            cVar.a(new p0.b(new o0(o0.d, "Consent flow is already in progress.")));
            return;
        }
        List a2 = v0.a(this.a);
        this.c = a2;
        this.d = String.valueOf(a2);
        this.f = cVar;
        q0 a3 = a(i2);
        this.a.O();
        if (o.a()) {
            o O3 = this.a.O();
            O3.a("ConsentFlowStateMachine", "Starting consent flow with states: " + this.c + "\nInitial state: " + a3);
        }
        k.a((Context) activity).a(this.j);
        a((q0) null, a3, activity);
    }

    public boolean a() {
        return this.c != null;
    }

    /* access modifiers changed from: private */
    public void a(q0 q0Var, Activity activity, Boolean bool) {
        a(q0Var, a(q0Var.a(bool)), activity);
    }

    /* access modifiers changed from: private */
    public void a(q0 q0Var, q0 q0Var2, Activity activity) {
        this.e = q0Var;
        c(q0Var2, activity);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(q0 q0Var, Activity activity) {
        SpannableString spannableString;
        if (q0Var == null) {
            a("Consent flow state is null");
            return;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("ConsentFlowStateMachine", "Transitioning to state: " + q0Var);
        }
        boolean z = false;
        if (q0Var.c() == q0.b.ALERT) {
            if (d.a(activity)) {
                a(q0Var);
                return;
            }
            this.a.G().trackEvent("cf_start");
            r0 r0Var = (r0) q0Var;
            this.g = r0Var;
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setCancelable(false);
            for (s0 s0Var : r0Var.d()) {
                b bVar = new b(s0Var, q0Var, activity);
                if (s0Var.c() == s0.a.POSITIVE) {
                    builder.setPositiveButton(s0Var.d(), bVar);
                } else if (s0Var.c() == s0.a.NEGATIVE) {
                    builder.setNegativeButton(s0Var.d(), bVar);
                } else {
                    builder.setNeutralButton(s0Var.d(), bVar);
                }
            }
            String f2 = r0Var.f();
            if (StringUtils.isValidString(f2)) {
                spannableString = new SpannableString(f2);
                String a2 = k.a(R.string.applovin_terms_of_service_text);
                String a3 = k.a(R.string.applovin_privacy_policy_text);
                if (StringUtils.containsAtLeastOneSubstring(f2, Arrays.asList(new String[]{a2, a3}))) {
                    Uri h2 = this.a.y().h();
                    if (h2 != null) {
                        StringUtils.addLinks(spannableString, Pattern.compile(a2), new c(h2, activity), true);
                    }
                    StringUtils.addLinks(spannableString, Pattern.compile(a3), new d(this.a.y().f(), activity), true);
                }
            } else {
                spannableString = null;
            }
            AlertDialog create = builder.setTitle(spannableString).setMessage(r0Var.e()).create();
            create.setOnShowListener(new C3395OooOoO0(this, create, activity));
            this.h = create;
            create.show();
            this.i.d();
        } else if (q0Var.c() == q0.b.POST_ALERT) {
            if (!this.a.y().k() || !this.a.y().m()) {
                a(q0Var, activity, Boolean.FALSE);
            } else if (d.a(activity)) {
                a(q0Var);
            } else {
                this.a.t().loadCmp(activity, new e(q0Var, activity));
            }
        } else if (q0Var.c() == q0.b.EVENT) {
            t0 t0Var = (t0) q0Var;
            String e2 = t0Var.e();
            Map d2 = t0Var.d();
            if (d2 == null) {
                d2 = new HashMap(1);
            }
            d2.put("flow_type", "unified");
            this.a.G().trackEvent(e2, d2);
            b((q0) t0Var, activity);
        } else if (q0Var.c() == q0.b.CMP_LOAD) {
            if (d.a(activity)) {
                a(q0Var);
            } else if (this.a.y().m()) {
                this.a.t().preloadCmp(activity);
                a(q0Var, activity, Boolean.FALSE);
            } else {
                this.a.t().loadCmp(activity, new f(q0Var, activity));
            }
        } else if (q0Var.c() == q0.b.CMP_SHOW) {
            if (d.a(activity)) {
                a(q0Var);
                return;
            }
            if (!this.a.y().m()) {
                this.a.G().trackEvent("cf_start");
            }
            this.a.t().showCmp(activity, new g(q0Var, activity));
        } else if (q0Var.c() == q0.b.DECISION) {
            q0.a a4 = q0Var.a();
            if (a4 == q0.a.IS_AL_GDPR) {
                a(q0Var, activity, Boolean.valueOf(this.a.y().k()));
            } else if (a4 == q0.a.IS_ELIGIBLE_FOR_TERMS_AND_PRIVACY_POLICY_ALERT) {
                boolean z2 = !this.a.z0();
                Boolean bool = (Boolean) this.a.a(n4.r, (Object) Boolean.FALSE);
                if (z2 || bool.booleanValue()) {
                    z = true;
                }
                a(q0Var, activity, Boolean.valueOf(z));
            } else if (a4 == q0.a.HAS_TERMS_OF_SERVICE_URI) {
                if (this.a.y().h() != null) {
                    z = true;
                }
                a(q0Var, activity, Boolean.valueOf(z));
            } else {
                a("Invalid consent flow decision type: " + a4);
            }
        } else if (q0Var.c() == q0.b.REINIT) {
            b();
        } else {
            a("Invalid consent flow destination state: " + q0Var);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(AlertDialog alertDialog, Activity activity, DialogInterface dialogInterface) {
        TextView textView = (TextView) alertDialog.findViewById(alertDialog.getContext().getResources().getIdentifier("android:id/alertTitle", (String) null, (String) null));
        textView.setLinkTextColor(textView.getCurrentTextColor());
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setMaxLines(this.f3538b);
        textView.setMinHeight(AppLovinSdkUtils.dpToPx(activity, 48));
    }

    private void a(q0 q0Var) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new h(q0Var), TimeUnit.SECONDS.toMillis(1));
    }

    /* access modifiers changed from: private */
    public void a(String str) {
        g1.a(str, new Object[0]);
        this.a.E().a(y1.t0, str, (Map) CollectionUtils.hashMap("details", "Last started states: " + this.d + "\nLast successful state: " + this.e));
        p0.b bVar = this.i;
        if (bVar != null) {
            bVar.a(new o0(o0.e, str));
        }
        b();
    }

    /* access modifiers changed from: private */
    public q0 a(int i2) {
        List<q0> list = this.c;
        if (list == null) {
            return null;
        }
        for (q0 q0Var : list) {
            if (i2 == q0Var.b()) {
                return q0Var;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public Activity a(Dialog dialog) {
        Context context = dialog.getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        if (baseContext instanceof Activity) {
            return (Activity) baseContext;
        }
        return null;
    }
}
