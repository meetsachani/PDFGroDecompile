package com.box.androidsdk.content.models;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo;
import com.box.androidsdk.content.requests.BoxRequest;
import com.box.androidsdk.content.utils.HISPj7KHQ7;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0O000O.OyIbF7L6XB;
import oOOO0O0O.o0O000Oo.BsUTWEAMAI;
import oOOO0O0O.o0O000Oo.SJowARcXwM;
import oOOO0O0O.o0O000Oo.cWbN6pumKk;
import oOOO0O0O.o0O000o.C3585OooO0oO;
import oOOO0O0O.o0O000o.OooOOO0;
import oOOO0O0O.o0OoOoOO.C4742BsUTWEAMAI;
import oOOO0O0O.o0OoOoOO.C4743DxDJysLV5r;
import oOOO0O0O.o0OoOoOO.C4745R7N8DF4OVS;

public class BoxSession extends BoxObject implements BsUTWEAMAI {
    private static final transient ThreadPoolExecutor a;
    private static final long serialVersionUID = 8122900496609434013L;

    /* renamed from: b  reason: collision with root package name */
    private transient Context f3974b;
    private transient BsUTWEAMAI c;
    private transient WeakReference<OyIbF7L6XB> d;
    protected String mAccountEmail;
    protected BoxAuthentication$BoxAuthenticationInfo mAuthInfo;
    protected String mClientId;
    protected String mClientRedirectUrl;
    protected String mClientSecret;
    protected String mDeviceId;
    protected String mDeviceName;
    protected boolean mEnableBoxAppAuthentication;
    protected Long mExpiresAt;
    private String mLastAuthCreationTaskId;
    protected BoxMDMData mMDMData;
    protected cWbN6pumKk mRefreshProvider;
    /* access modifiers changed from: private */
    public boolean mSuppressAuthErrorUIAfterLogin;
    private String mUserAgent;
    private String mUserId;

    public static class BoxSessionAuthCreationRequest extends BoxRequest<BoxSession, BoxSessionAuthCreationRequest> implements BsUTWEAMAI {
        private static final long serialVersionUID = 8123965031279971545L;
        private CountDownLatch authLatch;
        /* access modifiers changed from: private */
        public boolean mIsWaitingForLoginUi;
        /* access modifiers changed from: private */
        public final BoxSession mSession;

        public BoxSessionAuthCreationRequest(BoxSession boxSession, boolean z) {
            super((Class) null, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, (BoxSession) null);
            this.mSession = boxSession;
        }

        private void m() {
            this.authLatch = new CountDownLatch(1);
            this.mIsWaitingForLoginUi = true;
            new Handler(Looper.getMainLooper()).post(new HISPj7KHQ7(this));
            try {
                this.authLatch.await();
            } catch (InterruptedException unused) {
                this.authLatch.countDown();
            }
        }

        /* JADX WARNING: type inference failed for: r1v15, types: [oOOO0O0O.o0O000O.HISPj7KHQ7, oOOO0O0O.o0O000O.BsUTWEAMAI] */
        /* JADX WARNING: type inference failed for: r1v45, types: [oOOO0O0O.o0O000O.HISPj7KHQ7, oOOO0O0O.o0O000O.BsUTWEAMAI] */
        /* renamed from: a */
        public BoxSession c() throws BoxException {
            int i;
            BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo;
            Context context;
            Context context2;
            synchronized (this.mSession) {
                try {
                    i = 2131624028;
                    if (this.mSession.d() == null) {
                        if (this.mSession.f() != null && !HISPj7KHQ7.cWbN6pumKk(this.mSession.f().b()) && this.mSession.d() == null) {
                            BoxUser boxUser = (BoxUser) new oOOO0O0O.o0O000O.HISPj7KHQ7(this.mSession).DxDJysLV5r().f();
                            this.mSession.a(boxUser.b());
                            this.mSession.f().a(boxUser);
                            SJowARcXwM.DxDJysLV5r().BsUTWEAMAI(this.mSession.f(), this.mSession.b());
                            BoxSession boxSession = this.mSession;
                            return boxSession;
                        }
                        SJowARcXwM.DxDJysLV5r().cWbN6pumKk(this);
                        m();
                        BoxSession boxSession2 = this.mSession;
                        return boxSession2;
                    }
                    SJowARcXwM DxDJysLV5r = SJowARcXwM.DxDJysLV5r();
                    String e = this.mSession.e();
                    Context b2 = this.mSession.b();
                    if (e == null) {
                        DxDJysLV5r.getClass();
                        boxAuthentication$BoxAuthenticationInfo = null;
                    } else {
                        boxAuthentication$BoxAuthenticationInfo = (BoxAuthentication$BoxAuthenticationInfo) DxDJysLV5r.OooO0o0(b2).get(e);
                    }
                    if (boxAuthentication$BoxAuthenticationInfo != null) {
                        BoxAuthentication$BoxAuthenticationInfo.a(this.mSession.mAuthInfo, boxAuthentication$BoxAuthenticationInfo);
                        if (!HISPj7KHQ7.cWbN6pumKk(this.mSession.f().b()) || !HISPj7KHQ7.cWbN6pumKk(this.mSession.f().c())) {
                            if (boxAuthentication$BoxAuthenticationInfo.g() == null || HISPj7KHQ7.cWbN6pumKk(boxAuthentication$BoxAuthenticationInfo.g().b())) {
                                BoxUser boxUser2 = (BoxUser) new oOOO0O0O.o0O000O.HISPj7KHQ7(this.mSession).DxDJysLV5r().f();
                                this.mSession.a(boxUser2.b());
                                this.mSession.f().a(boxUser2);
                                BoxSession boxSession3 = this.mSession;
                                boxSession3.b(boxSession3.f());
                                BoxSession boxSession4 = this.mSession;
                                return boxSession4;
                            }
                            BoxSession boxSession5 = this.mSession;
                            boxSession5.b(boxSession5.f());
                            BoxSession boxSession6 = this.mSession;
                            return boxSession6;
                        }
                        SJowARcXwM.DxDJysLV5r().cWbN6pumKk(this);
                    } else {
                        this.mSession.mAuthInfo.a((BoxUser) null);
                    }
                    m();
                    BoxSession boxSession62 = this.mSession;
                    return boxSession62;
                } catch (BoxException e2) {
                    C3585OooO0oO.Wja3o2vx62();
                    if ((e2 instanceof BoxException.RefreshFailure) && ((BoxException.RefreshFailure) e2).e()) {
                        context = this.mSession.b();
                        i = 2131624026;
                    } else if (e2.d() == BoxException.ErrorType.TERMS_OF_SERVICE_REQUIRED) {
                        context = this.mSession.b();
                    } else {
                        this.mSession.a((BoxAuthentication$BoxAuthenticationInfo) null, (Exception) e2);
                        throw e2;
                    }
                    BoxSession.b(context, i);
                } catch (BoxException e3) {
                    C3585OooO0oO.Wja3o2vx62();
                    if ((e3 instanceof BoxException.RefreshFailure) && ((BoxException.RefreshFailure) e3).e()) {
                        context2 = this.mSession.b();
                        i = 2131624026;
                    } else if (e3.d() == BoxException.ErrorType.TERMS_OF_SERVICE_REQUIRED) {
                        context2 = this.mSession.b();
                    } else {
                        this.mSession.a((BoxAuthentication$BoxAuthenticationInfo) null, (Exception) e3);
                        throw e3;
                    }
                    BoxSession.b(context2, i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public OyIbF7L6XB b() {
            return new OyIbF7L6XB(this);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof BoxSessionAuthCreationRequest) || !((BoxSessionAuthCreationRequest) obj).mSession.equals(this.mSession)) {
                return false;
            }
            return super.equals(obj);
        }

        public int hashCode() {
            return this.mSession.hashCode() + super.hashCode();
        }

        public void b(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo) {
            this.authLatch.countDown();
        }

        public void b(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo, Exception exc) {
        }

        public void a(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo) {
        }

        public void a(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo, Exception exc) {
            this.authLatch.countDown();
        }
    }

    public static class BoxSessionLogoutRequest extends BoxRequest<BoxSession, BoxSessionLogoutRequest> {
        private static final long serialVersionUID = 8123965031279971582L;
        private BoxSession mSession;

        public BoxSessionLogoutRequest(BoxSession boxSession) {
            super((Class) null, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, (BoxSession) null);
            this.mSession = boxSession;
        }

        /* renamed from: a */
        public BoxSession c() throws BoxException {
            synchronized (this.mSession) {
                try {
                    if (this.mSession.d() != null) {
                        SJowARcXwM.DxDJysLV5r().OooO00o(this.mSession);
                        this.mSession.f().h();
                        this.mSession.a((String) null);
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            return this.mSession;
        }
    }

    public static class BoxSessionRefreshRequest extends BoxRequest<BoxSession, BoxSessionRefreshRequest> {
        private static final long serialVersionUID = 8123965031279971587L;
        private BoxSession mSession;

        public BoxSessionRefreshRequest(BoxSession boxSession) {
            super((Class) null, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, (BoxSession) null);
            this.mSession = boxSession;
        }

        /* renamed from: a */
        public BoxSession c() throws BoxException {
            BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo = null;
            try {
                BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo2 = (BoxAuthentication$BoxAuthenticationInfo) SJowARcXwM.DxDJysLV5r().OooO0OO(this.mSession).get();
            } catch (Exception e) {
                C3585OooO0oO.Wja3o2vx62();
                Exception exc = e.getCause() instanceof BoxException ? (Exception) e.getCause() : e;
                if (!(exc instanceof BoxException)) {
                    throw new BoxException("BoxSessionRefreshRequest failed", (Throwable) exc);
                } else if (this.mSession.mSuppressAuthErrorUIAfterLogin) {
                    this.mSession.a((BoxAuthentication$BoxAuthenticationInfo) null, exc);
                } else if ((exc instanceof BoxException.RefreshFailure) && ((BoxException.RefreshFailure) exc).e()) {
                    BoxSession.b(this.mSession.b(), 2131624026);
                    this.mSession.s();
                    BoxSession boxSession = this.mSession;
                    boxSession.a(boxSession.f(), exc);
                    throw ((BoxException) exc);
                } else if (((BoxException) e).d() == BoxException.ErrorType.TERMS_OF_SERVICE_REQUIRED) {
                    BoxSession.b(this.mSession.b(), 2131624028);
                    this.mSession.s();
                    BoxSession boxSession2 = this.mSession;
                    boxSession2.a(boxSession2.f(), exc);
                    C3585OooO0oO.Wja3o2vx62();
                    throw ((BoxException) exc);
                } else {
                    this.mSession.a((BoxAuthentication$BoxAuthenticationInfo) null, exc);
                    throw ((BoxException) exc);
                }
            }
            BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo3 = this.mSession.mAuthInfo;
            SJowARcXwM DxDJysLV5r = SJowARcXwM.DxDJysLV5r();
            String e2 = this.mSession.e();
            Context b2 = this.mSession.b();
            if (e2 == null) {
                DxDJysLV5r.getClass();
            } else {
                boxAuthentication$BoxAuthenticationInfo = (BoxAuthentication$BoxAuthenticationInfo) DxDJysLV5r.OooO0o0(b2).get(e2);
            }
            BoxAuthentication$BoxAuthenticationInfo.a(boxAuthentication$BoxAuthenticationInfo3, boxAuthentication$BoxAuthenticationInfo);
            return this.mSession;
        }
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, oOOO0O0O.o0O000o.OooOO0O] */
    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        int i = HISPj7KHQ7.Wja3o2vx62;
        a = new OooOOO0(1, 20, timeUnit, new LinkedBlockingQueue(), new Object());
    }

    public BoxSession(Context context) {
        this(context, c(context));
    }

    private static String c(Context context) {
        String SJowARcXwM = SJowARcXwM.DxDJysLV5r().SJowARcXwM(context);
        ConcurrentHashMap OooO0o0 = SJowARcXwM.DxDJysLV5r().OooO0o0(context);
        if (OooO0o0 == null) {
            return null;
        }
        if (!HISPj7KHQ7.BsUTWEAMAI(SJowARcXwM) && OooO0o0.get(SJowARcXwM) != null) {
            return SJowARcXwM;
        }
        if (OooO0o0.size() != 1) {
            return null;
        }
        Iterator it2 = OooO0o0.keySet().iterator();
        if (it2.hasNext()) {
            return (String) it2.next();
        }
        return null;
    }

    private static BoxAuthentication$BoxAuthenticationInfo d(String str) {
        BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo = new BoxAuthentication$BoxAuthenticationInfo();
        boxAuthentication$BoxAuthenticationInfo.b(str);
        return boxAuthentication$BoxAuthenticationInfo;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        Context context = oOOO0O0O.o0O000O.cWbN6pumKk.eyd3OXAZgV;
        if (context != null) {
            a(context);
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
    }

    public OyIbF7L6XB a(Context context, oOOO0O0O.o0O000O.SJowARcXwM sJowARcXwM) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            this.f3974b = applicationContext;
            oOOO0O0O.o0O000O.cWbN6pumKk.eyd3OXAZgV = applicationContext;
        }
        if (!HISPj7KHQ7.cWbN6pumKk(this.mLastAuthCreationTaskId)) {
            ThreadPoolExecutor threadPoolExecutor = a;
            if (threadPoolExecutor instanceof OooOOO0) {
                Runnable HISPj7KHQ7 = ((OooOOO0) threadPoolExecutor).HISPj7KHQ7(this.mLastAuthCreationTaskId);
                if (HISPj7KHQ7 instanceof C4745R7N8DF4OVS) {
                    C4745R7N8DF4OVS r7n8df4ovs = (C4745R7N8DF4OVS) HISPj7KHQ7;
                    if (sJowARcXwM != null) {
                        r7n8df4ovs.Wja3o2vx62(sJowARcXwM);
                    }
                    BoxRequest boxRequest = r7n8df4ovs.o0000OO0;
                    if (boxRequest instanceof BoxSessionAuthCreationRequest) {
                        BoxSessionAuthCreationRequest boxSessionAuthCreationRequest = (BoxSessionAuthCreationRequest) boxRequest;
                        if (boxSessionAuthCreationRequest.mIsWaitingForLoginUi) {
                            boxSessionAuthCreationRequest.mSession.s();
                        }
                    }
                    return r7n8df4ovs;
                }
            }
        }
        OyIbF7L6XB b2 = new BoxSessionAuthCreationRequest(this, this.mEnableBoxAppAuthentication).b();
        if (sJowARcXwM != null) {
            b2.Wja3o2vx62(sJowARcXwM);
        }
        this.mLastAuthCreationTaskId = b2.toString();
        a.execute(b2);
        return b2;
    }

    public Context b() {
        return this.f3974b;
    }

    public String e() {
        return this.mUserId;
    }

    public BoxAuthentication$BoxAuthenticationInfo f() {
        return this.mAuthInfo;
    }

    public cWbN6pumKk g() {
        SJowARcXwM.DxDJysLV5r().getClass();
        return null;
    }

    public String h() {
        return this.mDeviceId;
    }

    public String i() {
        return this.mDeviceName;
    }

    public String j() {
        return this.mUserAgent;
    }

    public BoxMDMData k() {
        return this.mMDMData;
    }

    public Long l() {
        return this.mExpiresAt;
    }

    public String m() {
        return this.mAccountEmail;
    }

    public OyIbF7L6XB n() {
        OyIbF7L6XB b2 = new BoxSessionLogoutRequest(this).b();
        new C4743DxDJysLV5r(b2, 0).start();
        return b2;
    }

    public OyIbF7L6XB o() {
        WeakReference<OyIbF7L6XB> weakReference = this.d;
        if (!(weakReference == null || weakReference.get() == null)) {
            OyIbF7L6XB oyIbF7L6XB = this.d.get();
            if (!oyIbF7L6XB.isCancelled() && !oyIbF7L6XB.isDone()) {
                return oyIbF7L6XB;
            }
        }
        OyIbF7L6XB b2 = new BoxSessionRefreshRequest(this).b();
        new C4743DxDJysLV5r(b2, 1).start();
        this.d = new WeakReference<>(b2);
        return b2;
    }

    public boolean p() {
        return this.mSuppressAuthErrorUIAfterLogin;
    }

    public File q() {
        return new File(b().getFilesDir(), e());
    }

    public void r() {
        File[] listFiles;
        File q = q();
        if (q.exists() && (listFiles = q.listFiles()) != null) {
            for (File a2 : listFiles) {
                a(a2);
            }
        }
    }

    public void s() {
        SJowARcXwM DxDJysLV5r = SJowARcXwM.DxDJysLV5r();
        synchronized (DxDJysLV5r) {
            DxDJysLV5r.OooO0oO(this);
        }
    }

    public String t() {
        return this.mClientId;
    }

    public String u() {
        return this.mClientSecret;
    }

    public String v() {
        return this.mClientRedirectUrl;
    }

    public <E extends cWbN6pumKk & Serializable> BoxSession(Context context, BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo, E e) {
        this.mUserAgent = "com.box.sdk.android";
        this.f3974b = oOOO0O0O.o0O000O.cWbN6pumKk.eyd3OXAZgV;
        this.mSuppressAuthErrorUIAfterLogin = false;
        this.mEnableBoxAppAuthentication = false;
        this.f3974b = context.getApplicationContext();
        c(boxAuthentication$BoxAuthenticationInfo);
        c();
    }

    public OyIbF7L6XB b(Context context) {
        return a(context, (oOOO0O0O.o0O000O.SJowARcXwM) null);
    }

    public BoxUser d() {
        return this.mAuthInfo.g();
    }

    public BoxSession(Context context, String str) {
        this(context, str, oOOO0O0O.o0O000O.cWbN6pumKk.HISPj7KHQ7, oOOO0O0O.o0O000O.cWbN6pumKk.Wja3o2vx62, "https://app.box.com/static/sync_redirect.html");
    }

    /* access modifiers changed from: private */
    public static void b(Context context, int i) {
        HISPj7KHQ7.HISPj7KHQ7(context, i);
    }

    private boolean d(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo) {
        return (boxAuthentication$BoxAuthenticationInfo == null || boxAuthentication$BoxAuthenticationInfo.g() == null || e() == null || !e().equals(boxAuthentication$BoxAuthenticationInfo.g().b())) ? false : true;
    }

    public void c() {
        try {
            Context context = this.f3974b;
            if (!(context == null || context.getPackageManager() == null)) {
                if (oOOO0O0O.o0O000O.cWbN6pumKk.eyd3OXAZgV == null) {
                    oOOO0O0O.o0O000O.cWbN6pumKk.eyd3OXAZgV = this.f3974b;
                }
                int i = this.f3974b.getPackageManager().getPackageInfo(this.f3974b.getPackageName(), 0).applicationInfo.flags & 2;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        SJowARcXwM.DxDJysLV5r().cWbN6pumKk(this);
    }

    public BoxSession(Context context, String str, String str2, String str3, String str4) {
        BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo;
        this.mUserAgent = "com.box.sdk.android";
        this.f3974b = oOOO0O0O.o0O000O.cWbN6pumKk.eyd3OXAZgV;
        this.mSuppressAuthErrorUIAfterLogin = false;
        this.mEnableBoxAppAuthentication = false;
        this.mClientId = str2;
        this.mClientSecret = str3;
        this.mClientRedirectUrl = str4;
        g();
        if (HISPj7KHQ7.BsUTWEAMAI(this.mClientId) || HISPj7KHQ7.BsUTWEAMAI(this.mClientSecret)) {
            throw new RuntimeException("Session must have a valid client id and client secret specified.");
        }
        this.f3974b = context.getApplicationContext();
        if (!HISPj7KHQ7.BsUTWEAMAI(str)) {
            SJowARcXwM DxDJysLV5r = SJowARcXwM.DxDJysLV5r();
            if (str == null) {
                DxDJysLV5r.getClass();
                boxAuthentication$BoxAuthenticationInfo = null;
            } else {
                boxAuthentication$BoxAuthenticationInfo = (BoxAuthentication$BoxAuthenticationInfo) DxDJysLV5r.OooO0o0(context).get(str);
            }
            this.mAuthInfo = boxAuthentication$BoxAuthenticationInfo;
            this.mUserId = str;
        }
        if (this.mAuthInfo == null) {
            this.mUserId = str;
            this.mAuthInfo = new BoxAuthentication$BoxAuthenticationInfo();
        }
        this.mAuthInfo.a(this.mClientId);
        c();
    }

    public void a(Context context) {
        this.f3974b = context.getApplicationContext();
    }

    public void b(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo) {
        if (d(boxAuthentication$BoxAuthenticationInfo) || e() == null) {
            BoxAuthentication$BoxAuthenticationInfo.a(this.mAuthInfo, boxAuthentication$BoxAuthenticationInfo);
            if (boxAuthentication$BoxAuthenticationInfo.g() != null) {
                a(boxAuthentication$BoxAuthenticationInfo.g().b());
            }
            BsUTWEAMAI bsUTWEAMAI = this.c;
            if (bsUTWEAMAI != null) {
                bsUTWEAMAI.b(boxAuthentication$BoxAuthenticationInfo);
            }
        }
    }

    public void c(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo) {
        if (boxAuthentication$BoxAuthenticationInfo == null) {
            BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo2 = new BoxAuthentication$BoxAuthenticationInfo();
            this.mAuthInfo = boxAuthentication$BoxAuthenticationInfo2;
            boxAuthentication$BoxAuthenticationInfo2.a(this.mClientId);
        } else {
            this.mAuthInfo = boxAuthentication$BoxAuthenticationInfo;
        }
        a((this.mAuthInfo.g() == null || HISPj7KHQ7.cWbN6pumKk(this.mAuthInfo.g().b())) ? null : this.mAuthInfo.g().b());
    }

    public void b(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo, Exception exc) {
        if (d(boxAuthentication$BoxAuthenticationInfo)) {
            boxAuthentication$BoxAuthenticationInfo.h();
            f().h();
            a((String) null);
            BsUTWEAMAI bsUTWEAMAI = this.c;
            if (bsUTWEAMAI != null) {
                bsUTWEAMAI.b(boxAuthentication$BoxAuthenticationInfo, exc);
            }
        }
    }

    public void c(String str) {
        this.mDeviceName = str;
    }

    public void a(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo) {
        if (d(boxAuthentication$BoxAuthenticationInfo)) {
            BoxAuthentication$BoxAuthenticationInfo.a(this.mAuthInfo, boxAuthentication$BoxAuthenticationInfo);
            BsUTWEAMAI bsUTWEAMAI = this.c;
            if (bsUTWEAMAI != null) {
                bsUTWEAMAI.a(boxAuthentication$BoxAuthenticationInfo);
            }
        }
    }

    public void b(String str) {
        this.mDeviceId = str;
    }

    public void a(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo, Exception exc) {
        if (d(boxAuthentication$BoxAuthenticationInfo) || (boxAuthentication$BoxAuthenticationInfo == null && e() == null)) {
            BsUTWEAMAI bsUTWEAMAI = this.c;
            if (bsUTWEAMAI != null) {
                bsUTWEAMAI.a(boxAuthentication$BoxAuthenticationInfo, exc);
            }
            if (exc instanceof BoxException) {
                if (C4742BsUTWEAMAI.HISPj7KHQ7[((BoxException) exc).d().ordinal()] == 1) {
                    b(this.f3974b, 2131624027);
                }
            }
        }
    }

    public <E extends cWbN6pumKk & Serializable> BoxSession(Context context, String str, E e) {
        this(context, d(str), e);
    }

    private void a(File file) {
        File[] listFiles;
        if (file != null) {
            if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                for (File a2 : listFiles) {
                    a(a2);
                }
            }
            file.delete();
        }
    }

    public void a(String str) {
        this.mUserId = str;
    }

    public void a(BsUTWEAMAI bsUTWEAMAI) {
        this.c = bsUTWEAMAI;
    }

    public boolean a() {
        return this.mEnableBoxAppAuthentication;
    }
}
