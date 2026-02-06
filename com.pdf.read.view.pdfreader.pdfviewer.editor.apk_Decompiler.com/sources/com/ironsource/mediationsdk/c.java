package com.ironsource.mediationsdk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.grow.common.utilities.debug.model.AdDebugInfo;
import com.ironsource.ac;
import com.ironsource.b9;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.AdapterDebugInterface;
import com.ironsource.mediationsdk.adunit.adapter.BaseAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterMetaDataInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.no;
import com.ironsource.q9;
import com.ironsource.wj;
import com.ironsource.zb;
import com.unity3d.mediation.adapters.levelplay.LevelPlayBaseAdapter;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0oo0oO0.C6616HISPj7KHQ7;
import oOOO0O0O.o0oo0oO0.C6617Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public class c {
    private static final String k = "IronSource";
    private static final String l = "com.ironsource.adapters";
    private static final String m = "aps";
    private static final c n = new c();
    private static final Object o = new Object();
    private final ConcurrentHashMap<String, AbstractAdapter> a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<String, AdapterBaseWrapper> f4929b = new ConcurrentHashMap<>();
    private String c;
    private String d;
    private Boolean e;
    private final ConcurrentHashMap<String, List<String>> f = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<IronSource.AD_UNIT, JSONObject> g = new ConcurrentHashMap<>();
    private final AtomicBoolean h = new AtomicBoolean(false);
    private b9 i = new b9();
    private final no j = new no();

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.ironsource.mediationsdk.IronSource$AD_UNIT[] r0 = com.ironsource.mediationsdk.IronSource.AD_UNIT.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.INTERSTITIAL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.NATIVE_AD     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.c.a.<clinit>():void");
        }
    }

    private String c(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(uuid != null ? uuid.toString() : "", "-");
        OooOO0o.append(ad_unit.toString());
        OooOO0o.append("-");
        OooOO0o.append(networkSettings.getProviderName());
        return OooOO0o.toString();
    }

    public AbstractAdapter a(NetworkSettings networkSettings) {
        return a(b(networkSettings), networkSettings.getProviderTypeForReflection());
    }

    public AdapterBaseInterface b(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        String b2 = networkSettings.isCustomNetwork() ? b(networkSettings) : c(networkSettings, ad_unit, uuid);
        if (this.f4929b.containsKey(b2)) {
            return this.f4929b.get(b2).getAdapterBaseInterface();
        }
        AdapterBaseInterface a2 = a(b2, networkSettings.isCustomNetwork() ? networkSettings.getCustomNetworkAdapterName((IronSource.AD_UNIT) null) : networkSettings.getProviderTypeForReflection(), networkSettings);
        return (a2 != null || networkSettings.isCustomNetwork()) ? a2 : a(networkSettings, ad_unit, b2);
    }

    public ConcurrentHashMap<String, List<String>> d() {
        return this.f;
    }

    public ConcurrentHashMap<String, AdapterBaseWrapper> e() {
        return this.f4929b;
    }

    public void f() {
        this.a.clear();
        this.f4929b.clear();
    }

    public static c b() {
        return n;
    }

    public AbstractAdapter a(NetworkSettings networkSettings, JSONObject jSONObject, boolean z) {
        AbstractAdapter a2;
        String str;
        String b2 = b(networkSettings);
        String providerTypeForReflection = z ? "IronSource" : networkSettings.getProviderTypeForReflection();
        synchronized (o) {
            try {
                if (this.a.containsKey(b2)) {
                    AbstractAdapter abstractAdapter = this.a.get(b2);
                    return abstractAdapter;
                }
                a2 = a(b2, providerTypeForReflection);
                if (a2 == null) {
                    b(b2 + " adapter was not loaded");
                    return null;
                }
                a2.setProviderNetworkKey(networkSettings.getProviderNetworkKey());
                str = a2.getCoreSDKVersion();
                c(b2 + " was allocated (adapter version: " + a2.getVersion() + ", sdk version: " + str + ")");
                c(a2);
                this.j.a(a2);
                a(a2);
                this.i.a(a2, networkSettings);
                b(a2);
                a(jSONObject, a2, providerTypeForReflection);
                this.a.put(b2, a2);
                return a2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private AbstractAdapter a(String str, String str2) {
        try {
            Class<?> cls = Class.forName(a(str2));
            return (AbstractAdapter) cls.getMethod(IronSourceConstants.START_ADAPTER, new Class[]{String.class}).invoke(cls, new Object[]{str});
        } catch (Exception e2) {
            String str3 = "Error while loading adapter - exception = " + e2.getLocalizedMessage();
            a(ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str3);
            b(str3);
            return null;
        }
    }

    private String b(NetworkSettings networkSettings) {
        return networkSettings.isMultipleInstances() ? networkSettings.getProviderDefaultInstance() : networkSettings.getProviderName();
    }

    private AdapterBaseInterface a(String str, String str2, NetworkSettings networkSettings) {
        String str3;
        if (!networkSettings.isCustomNetwork() || !TextUtils.isEmpty(networkSettings.getCustomNetworkPackage())) {
            if (networkSettings.isCustomNetwork()) {
                str3 = networkSettings.getCustomNetworkPackage() + "." + str2;
            } else {
                str3 = a(str2);
            }
            try {
                BaseAdapter baseAdapter = (BaseAdapter) Class.forName(str3).newInstance();
                IronLog.INTERNAL.info(str3 + " was allocated (adapter version: " + baseAdapter.getAdapterVersion() + ", sdk version: " + baseAdapter.getNetworkSDKVersion() + ")");
                a(str, (AdapterBaseInterface) baseAdapter, networkSettings);
                return baseAdapter;
            } catch (Exception unused) {
                if (networkSettings.isCustomNetwork()) {
                    String OooO0o = C0810OooO0o.OooO0o("failed to load ", str3);
                    IronLog.INTERNAL.error(OooO0o);
                    a(ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, OooO0o);
                }
                return null;
            }
        } else {
            IronLog.INTERNAL.error("missing package definition for " + str);
            return null;
        }
    }

    private JSONObject b(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit) {
        int i2 = a.a[ad_unit.ordinal()];
        if (i2 == 1) {
            return networkSettings.getRewardedVideoSettings();
        }
        if (i2 == 2) {
            return networkSettings.getInterstitialSettings();
        }
        if (i2 == 3) {
            return networkSettings.getBannerSettings();
        }
        if (i2 != 4) {
            return null;
        }
        return networkSettings.getNativeAdSettings();
    }

    private void b(AbstractAdapter abstractAdapter) {
        Boolean bool = this.e;
        if (bool != null) {
            try {
                abstractAdapter.setAdapterDebug(bool);
            } catch (Throwable th) {
                StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("error while setting adapterDebug of ", th);
                OyIbF7L6XB.append(abstractAdapter.getProviderName());
                OyIbF7L6XB.append(": ");
                OyIbF7L6XB.append(th.getLocalizedMessage());
                String sb = OyIbF7L6XB.toString();
                a(ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, sb);
                c(sb);
            }
        }
    }

    public ConcurrentHashMap<String, LevelPlayBaseAdapter> c() {
        ConcurrentHashMap<String, LevelPlayBaseAdapter> concurrentHashMap = new ConcurrentHashMap<>();
        for (String next : this.f4929b.keySet()) {
            AdapterBaseWrapper adapterBaseWrapper = this.f4929b.get(next);
            if (adapterBaseWrapper != null && (adapterBaseWrapper.getAdapterBaseInterface() instanceof LevelPlayBaseAdapter)) {
                concurrentHashMap.put(next, (LevelPlayBaseAdapter) adapterBaseWrapper.getAdapterBaseInterface());
            }
        }
        return concurrentHashMap;
    }

    private void c(AbstractAdapter abstractAdapter) {
        if (abstractAdapter != null) {
            for (String next : this.f.keySet()) {
                List list = this.f.get(next);
                if (list != null) {
                    a((Runnable) new C6616HISPj7KHQ7(abstractAdapter, next, list, 1), abstractAdapter.getProviderName());
                }
            }
        }
    }

    private void c(AdapterBaseInterface adapterBaseInterface) {
        if (adapterBaseInterface != null) {
            for (String next : this.f.keySet()) {
                List list = this.f.get(next);
                if (list != null && (adapterBaseInterface instanceof AdapterMetaDataInterface)) {
                    a((Runnable) new C6617Wja3o2vx62(adapterBaseInterface, next, list, 1), adapterBaseInterface.getClass().getSimpleName());
                }
            }
        }
    }

    private BaseAdAdapter<?, ?> a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit) {
        boolean isCustomNetwork = networkSettings.isCustomNetwork();
        if (!isCustomNetwork || !TextUtils.isEmpty(networkSettings.getCustomNetworkPackage())) {
            String a2 = a(networkSettings, ad_unit, isCustomNetwork, a(networkSettings, ad_unit, isCustomNetwork));
            try {
                return a(a2, networkSettings);
            } catch (Exception e2) {
                if (isCustomNetwork) {
                    a(e2, a2);
                }
                return null;
            }
        } else {
            c(networkSettings);
            return null;
        }
    }

    private void c(NetworkSettings networkSettings) {
        IronLog.INTERNAL.error(C0810OooO0o.OooO0o("Missing package definition for ", networkSettings.getProviderTypeForReflection()));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void b(AbstractAdapter abstractAdapter, String str, List list) {
        abstractAdapter.setMetaData(str, list);
        IronSourceUtils.sendAutomationLog(abstractAdapter.getProviderName() + "Adapter setMetaData key = " + str + ", values = " + list);
    }

    public BaseAdAdapter<?, ?> a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        BaseAdAdapter<?, ?> a2 = a(networkSettings, ad_unit);
        if (a2 != null || networkSettings.isCustomNetwork()) {
            return a2;
        }
        AbstractAdapter a3 = a(networkSettings);
        if (a3 != null) {
            return a.a(a3, networkSettings, ad_unit, uuid);
        }
        String str = "error creating ad adapter " + networkSettings.getProviderName();
        a(ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str);
        IronLog.INTERNAL.error(str);
        return null;
    }

    private BaseAdAdapter<?, ?> a(String str, NetworkSettings networkSettings) throws Exception {
        return (BaseAdAdapter) Class.forName(str).getConstructor(new Class[]{NetworkSettings.class}).newInstance(new Object[]{networkSettings});
    }

    private void b(AdapterBaseInterface adapterBaseInterface) {
        Boolean bool = this.e;
        if (bool != null && (adapterBaseInterface instanceof AdapterDebugInterface)) {
            try {
                ((AdapterDebugInterface) adapterBaseInterface).setAdapterDebug(bool.booleanValue());
            } catch (Exception e2) {
                StringBuilder SJowARcXwM = C5436HISPj7KHQ7.SJowARcXwM(e2, "error while setting adapterDebug of ");
                SJowARcXwM.append(adapterBaseInterface.getClass().getSimpleName());
                SJowARcXwM.append(": ");
                SJowARcXwM.append(e2.getLocalizedMessage());
                String sb = SJowARcXwM.toString();
                a(ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, sb);
                c(sb);
            }
        }
    }

    @Nullable
    private u a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, String str) {
        AbstractAdapter a2 = a(networkSettings, b(networkSettings, ad_unit), false);
        if (a2 != null) {
            u uVar = new u(a2);
            this.f4929b.put(str, new AdapterBaseWrapper(uVar, networkSettings));
            return uVar;
        }
        String str2 = "error creating network adapter " + networkSettings.getProviderName();
        a(ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str2);
        IronLog.INTERNAL.error(str2);
        return null;
    }

    private String a(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == null) {
            return null;
        }
        int i2 = a.a[ad_unit.ordinal()];
        if (i2 == 1) {
            return AdDebugInfo.TYPE_REWARDED;
        }
        if (i2 == 2) {
            return "Interstitial";
        }
        if (i2 == 3) {
            return "Banner";
        }
        if (i2 != 4) {
            return null;
        }
        return "NativeAd";
    }

    private String a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, boolean z) {
        return z ? networkSettings.getCustomNetworkAdapterName(ad_unit) : networkSettings.getProviderTypeForReflection();
    }

    private String a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, boolean z, String str) {
        if (!z) {
            return a(str, ad_unit);
        }
        return networkSettings.getCustomNetworkPackage() + "." + str;
    }

    private void c(String str) {
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "AdapterRepository: " + str, 0);
    }

    @NotNull
    private static String a(String str) {
        return "com.ironsource.adapters." + StringUtils.toLowerCase(str) + "." + str + "Adapter";
    }

    public void c(String str, List<String> list) {
        synchronized (o) {
            try {
                this.f.put(str, list);
                if (!this.a.isEmpty()) {
                    IronSourceUtils.sendAutomationLog("setMetaData key = " + str + ", values = " + list);
                    b(str, list);
                }
                a(str, list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    private String a(String str, IronSource.AD_UNIT ad_unit) {
        StringBuilder sb = new StringBuilder("com.ironsource.adapters.");
        sb.append(StringUtils.toLowerCase(str));
        sb.append(".");
        sb.append(str);
        return C2371HISPj7KHQ7.OooO0oO(sb, a(ad_unit), "Adapter");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void b(AdapterBaseInterface adapterBaseInterface, String str, List list) {
        ((AdapterMetaDataInterface) adapterBaseInterface).setMetaData(str, list);
        IronSourceUtils.sendAutomationLog(adapterBaseInterface.getClass().getSimpleName() + "Adapter setMetaData key = " + str + ", values = " + list);
    }

    public void b(@NotNull v vVar) {
        if (a(vVar)) {
            this.j.a(vVar);
            vVar.a(this.a.values(), this.f4929b.values());
            vVar.b();
            if (StringUtils.toLowerCase(vVar.a()).equals(m)) {
                a(vVar.allData());
            }
        }
    }

    private void b(String str) {
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "AdapterRepository: " + str, 3);
    }

    public void b(String str, String str2) {
        this.c = str;
        this.d = str2;
    }

    private void b(String str, List<String> list) {
        for (AbstractAdapter next : this.a.values()) {
            a((Runnable) new C6616HISPj7KHQ7(next, str, list, 0), next.getProviderName());
        }
    }

    public ConcurrentHashMap<String, AbstractAdapter> a() {
        return this.a;
    }

    private void a(ac acVar, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("reason", str);
            }
            wj.i().a(new zb(acVar, jSONObject));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    public void b(boolean z) {
        synchronized (o) {
            this.i.a(z);
            this.i.a(this.a, this.f4929b);
        }
    }

    private void a(AbstractAdapter abstractAdapter) {
        if (StringUtils.toLowerCase(abstractAdapter.getProviderName()).equals(m) && this.g.size() != 0) {
            for (IronSource.AD_UNIT next : this.g.keySet()) {
                try {
                    JSONObject jSONObject = this.g.get(next);
                    if (jSONObject != null && jSONObject.length() > 0 && (abstractAdapter instanceof SetAPSInterface)) {
                        ((SetAPSInterface) abstractAdapter).setAPSData(next, jSONObject);
                    }
                } catch (Exception e2) {
                    StringBuilder SJowARcXwM = C5436HISPj7KHQ7.SJowARcXwM(e2, "error while setting aps data: ");
                    SJowARcXwM.append(e2.getLocalizedMessage());
                    String sb = SJowARcXwM.toString();
                    a(ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_SET_NETWORK_DATA_INTERNAL_ERROR, sb);
                    c(sb);
                }
            }
            this.g.clear();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(AbstractAdapter abstractAdapter, String str, List list) {
        abstractAdapter.setMetaData(str, list);
        IronSourceUtils.sendAutomationLog(abstractAdapter.getProviderName() + "Adapter setMetaData key = " + str + ", values = " + list);
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(com.ironsource.mediationsdk.IronSource.AD_UNIT r5, org.json.JSONObject r6) {
        /*
            r4 = this;
            if (r6 == 0) goto L_0x00aa
            int r0 = r6.length()
            if (r0 != 0) goto L_0x000a
            goto L_0x00aa
        L_0x000a:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x004b }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x004b }
            r0.<init>(r6)     // Catch:{ Exception -> 0x004b }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.AbstractAdapter> r6 = r4.a     // Catch:{ Exception -> 0x004b }
            boolean r6 = r6.isEmpty()     // Catch:{ Exception -> 0x004b }
            if (r6 != 0) goto L_0x004d
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.AbstractAdapter> r6 = r4.a     // Catch:{ Exception -> 0x004b }
            java.util.Collection r6 = r6.values()     // Catch:{ Exception -> 0x004b }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ Exception -> 0x004b }
        L_0x0025:
            boolean r1 = r6.hasNext()     // Catch:{ Exception -> 0x004b }
            if (r1 == 0) goto L_0x004d
            java.lang.Object r1 = r6.next()     // Catch:{ Exception -> 0x004b }
            com.ironsource.mediationsdk.AbstractAdapter r1 = (com.ironsource.mediationsdk.AbstractAdapter) r1     // Catch:{ Exception -> 0x004b }
            java.lang.String r2 = r1.getProviderName()     // Catch:{ Exception -> 0x004b }
            java.lang.String r2 = com.ironsource.environment.StringUtils.toLowerCase(r2)     // Catch:{ Exception -> 0x004b }
            java.lang.String r3 = "aps"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x004b }
            if (r2 == 0) goto L_0x0025
            boolean r2 = r1 instanceof com.ironsource.mediationsdk.SetAPSInterface     // Catch:{ Exception -> 0x004b }
            if (r2 == 0) goto L_0x0025
            com.ironsource.mediationsdk.SetAPSInterface r1 = (com.ironsource.mediationsdk.SetAPSInterface) r1     // Catch:{ Exception -> 0x004b }
            r1.setAPSData(r5, r0)     // Catch:{ Exception -> 0x004b }
            return
        L_0x004b:
            r5 = move-exception
            goto L_0x0090
        L_0x004d:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper> r6 = r4.f4929b     // Catch:{ Exception -> 0x004b }
            java.util.Collection r6 = r6.values()     // Catch:{ Exception -> 0x004b }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ Exception -> 0x004b }
        L_0x0057:
            boolean r1 = r6.hasNext()     // Catch:{ Exception -> 0x004b }
            if (r1 == 0) goto L_0x0083
            java.lang.Object r1 = r6.next()     // Catch:{ Exception -> 0x004b }
            com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper r1 = (com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper) r1     // Catch:{ Exception -> 0x004b }
            com.ironsource.mediationsdk.model.NetworkSettings r2 = r1.getSettings()     // Catch:{ Exception -> 0x004b }
            java.lang.String r2 = r2.getProviderTypeForReflection()     // Catch:{ Exception -> 0x004b }
            java.lang.String r2 = com.ironsource.environment.StringUtils.toLowerCase(r2)     // Catch:{ Exception -> 0x004b }
            java.lang.String r3 = "aps"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x004b }
            if (r2 == 0) goto L_0x0057
            com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface r6 = r1.getAdapterBaseInterface()     // Catch:{ Exception -> 0x004b }
            if (r6 == 0) goto L_0x0082
            com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAPSDataInterface r6 = (com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAPSDataInterface) r6     // Catch:{ Exception -> 0x004b }
            r6.setAPSData(r5, r0)     // Catch:{ Exception -> 0x004b }
        L_0x0082:
            return
        L_0x0083:
            java.lang.Object r6 = o     // Catch:{ Exception -> 0x004b }
            monitor-enter(r6)     // Catch:{ Exception -> 0x004b }
            java.util.concurrent.ConcurrentHashMap<com.ironsource.mediationsdk.IronSource$AD_UNIT, org.json.JSONObject> r1 = r4.g     // Catch:{ all -> 0x008d }
            r1.put(r5, r0)     // Catch:{ all -> 0x008d }
            monitor-exit(r6)     // Catch:{ all -> 0x008d }
            goto L_0x00a9
        L_0x008d:
            r5 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x008d }
            throw r5     // Catch:{ Exception -> 0x004b }
        L_0x0090:
            java.lang.String r6 = "error while setting APSData: "
            java.lang.StringBuilder r6 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.SJowARcXwM(r5, r6)
            java.lang.String r5 = r5.getLocalizedMessage()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.ironsource.ac r6 = com.ironsource.ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_SET_NETWORK_DATA_INTERNAL_ERROR
            r4.a((com.ironsource.ac) r6, (java.lang.String) r5)
            r4.b((java.lang.String) r5)
        L_0x00a9:
            return
        L_0x00aa:
            com.ironsource.ac r5 = com.ironsource.ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_SET_NETWORK_DATA_INTERNAL_ERROR
            java.lang.String r6 = "APSData is empty"
            r4.a((com.ironsource.ac) r5, (java.lang.String) r6)
            java.lang.String r5 = "APSData is empty"
            r4.b((java.lang.String) r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.c.a(com.ironsource.mediationsdk.IronSource$AD_UNIT, org.json.JSONObject):void");
    }

    private void a(AdapterBaseInterface adapterBaseInterface) {
        if ((adapterBaseInterface instanceof SetAPSInterface) && this.g.size() != 0) {
            for (IronSource.AD_UNIT next : this.g.keySet()) {
                try {
                    JSONObject jSONObject = this.g.get(next);
                    if (jSONObject != null && jSONObject.length() > 0) {
                        ((SetAPSInterface) adapterBaseInterface).setAPSData(next, jSONObject);
                    }
                } catch (Exception e2) {
                    StringBuilder SJowARcXwM = C5436HISPj7KHQ7.SJowARcXwM(e2, "error while setting aps data: ");
                    SJowARcXwM.append(e2.getLocalizedMessage());
                    String sb = SJowARcXwM.toString();
                    a(ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_SET_NETWORK_DATA_INTERNAL_ERROR, sb);
                    c(sb);
                }
            }
            this.g.clear();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(AdapterBaseInterface adapterBaseInterface, String str, List list) {
        ((AdapterMetaDataInterface) adapterBaseInterface).setMetaData(str, list);
        IronSourceUtils.sendAutomationLog(adapterBaseInterface.getClass().getSimpleName() + "Adapter setMetaData key = " + str + ", values = " + list);
    }

    private void a(Exception exc, String str) {
        String OooO0o = C0810OooO0o.OooO0o("Failed to load adapter class: ", str);
        IronLog.INTERNAL.error(OooO0o);
        a(ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, C3038OoooO.OooO0Oo(exc, C2371HISPj7KHQ7.OooOO0o(OooO0o, " - ")));
    }

    private void a(Runnable runnable, String str) {
        try {
            runnable.run();
        } catch (Throwable th) {
            q9.d().a(th);
            String str2 = "Error while setting meta-data for adapter " + str + ": " + th.getLocalizedMessage();
            a(ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, str2);
            c(str2);
        }
    }

    private void a(String str, AdapterBaseInterface adapterBaseInterface, NetworkSettings networkSettings) {
        if (!networkSettings.isCustomNetwork()) {
            c(adapterBaseInterface);
            a(adapterBaseInterface);
        }
        this.i.a(adapterBaseInterface, networkSettings);
        b(adapterBaseInterface);
        this.j.a(new AdapterBaseWrapper(adapterBaseInterface, networkSettings));
        this.f4929b.put(str, new AdapterBaseWrapper(adapterBaseInterface, networkSettings));
    }

    private void a(String str, List<String> list) {
        for (AdapterBaseWrapper next : this.f4929b.values()) {
            AdapterBaseInterface adapterBaseInterface = next.getAdapterBaseInterface();
            if (!next.getSettings().isCustomNetwork() && (adapterBaseInterface instanceof AdapterMetaDataInterface)) {
                a((Runnable) new C6617Wja3o2vx62(adapterBaseInterface, str, list, 0), adapterBaseInterface.getClass().getSimpleName());
            }
        }
    }

    private void a(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONObject optJSONObject = jSONObject.optJSONObject(next);
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
            if (!next.equalsIgnoreCase(ad_unit.toString())) {
                ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
                if (!next.equalsIgnoreCase(ad_unit.toString())) {
                    ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
                    if (!next.equalsIgnoreCase(ad_unit.toString())) {
                    }
                }
            }
            a(ad_unit, optJSONObject);
        }
    }

    private void a(JSONObject jSONObject, AbstractAdapter abstractAdapter, String str) {
        if (str.equalsIgnoreCase("IronSource") && this.h.compareAndSet(false, true)) {
            c(OooOOO0.OooO00o("SDK5 earlyInit  <", str, ">"));
            try {
                abstractAdapter.earlyInit(this.c, this.d, jSONObject);
            } catch (Exception e2) {
                StringBuilder SJowARcXwM = C5436HISPj7KHQ7.SJowARcXwM(e2, "error while calling early init for ");
                SJowARcXwM.append(abstractAdapter.getProviderName());
                SJowARcXwM.append(": ");
                SJowARcXwM.append(e2.getLocalizedMessage());
                String sb = SJowARcXwM.toString();
                a(ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, sb);
                IronLog.INTERNAL.error(sb);
            }
        }
    }

    public void a(boolean z) {
        synchronized (o) {
            try {
                this.e = Boolean.valueOf(z);
                for (AbstractAdapter b2 : this.a.values()) {
                    b(b2);
                }
                for (AdapterBaseWrapper adapterBaseInterface : this.f4929b.values()) {
                    b(adapterBaseInterface.getAdapterBaseInterface());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean a(@NotNull v vVar) {
        ac acVar;
        String str;
        if (vVar.allData().length() == 0) {
            acVar = ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_SET_NETWORK_DATA_INTERNAL_ERROR;
            str = "empty network data";
        } else if (!TextUtils.isEmpty(vVar.a())) {
            return true;
        } else {
            acVar = ac.TROUBLESHOOTING_ADAPTER_REPOSITORY_SET_NETWORK_DATA_INTERNAL_ERROR;
            str = "empty network key";
        }
        a(acVar, str);
        b(str);
        return false;
    }

    public static boolean a(String str, AbstractAdapter abstractAdapter) {
        return (abstractAdapter == null || abstractAdapter.getProviderNetworkKey() == null || !abstractAdapter.getProviderNetworkKey().equalsIgnoreCase(str)) ? false : true;
    }

    public static boolean a(String str, AdapterBaseWrapper adapterBaseWrapper) {
        return (adapterBaseWrapper == null || adapterBaseWrapper.getSettings().getProviderNetworkKey() == null || !adapterBaseWrapper.getSettings().getProviderNetworkKey().equalsIgnoreCase(str)) ? false : true;
    }
}
