package io.grpc.internal;

import com.itextpdf.text.pdf.PdfBoolean;
import io.grpc.ProxiedSocketAddress;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5386OooOo0o;
import oOOO0O0O.o0Ooo0oO.C5387OooOoO;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO00ooOo.C7578OooOoOO;
import oOOO0O0O.oO00ooOo.C7617o000000o;
import oOOO0O0O.oO00ooOo.C7618o00000Oo;
import oOOO0O0O.oO00ooOo.C7619o00000o0;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0000;
import oOOO0O0O.oO00ooOo.o000000O;
import oOOO0O0O.oO00ooOo.o00000O0;
import oOOO0O0O.oO00ooOo.o0000OO0;
import oOOO0O0O.oOo0000O.C9640Ooooo00;
import oOOO0O0O.oOo0000O.C9641Ooooo0o;
import oOOO0O0O.oOo0000O.C9642OooooO0;
import oOOO0O0O.oOo0000O.C9643OooooOO;
import oOOO0O0O.oOo0000O.C9652o00000o0;
import oOOO0O0O.oOo0000O.C9659o0000Ooo;
import oOOO0O0O.oOo0000O.o00O0O0O;
import oOOO0O0O.oOo0000O.o00O0OO0;
import oOOO0O0O.oOo0000O.o00Ooo;

public final class DxDJysLV5r extends C7619o00000o0 {
    public static final boolean BsUTWEAMAI;
    public static final boolean DxDJysLV5r;
    private static final String JNDI_LOCALHOST_PROPERTY;
    private static final String JNDI_PROPERTY;
    private static final String JNDI_TXT_PROPERTY;
    public static final boolean R7N8DF4OVS;
    private static final String SERVICE_CONFIG_CHOICE_CLIENT_HOSTNAME_KEY = "clientHostname";
    private static final String SERVICE_CONFIG_CHOICE_CLIENT_LANGUAGE_KEY = "clientLanguage";
    private static final Set<String> SERVICE_CONFIG_CHOICE_KEYS = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{SERVICE_CONFIG_CHOICE_CLIENT_LANGUAGE_KEY, SERVICE_CONFIG_CHOICE_PERCENTAGE_KEY, SERVICE_CONFIG_CHOICE_CLIENT_HOSTNAME_KEY, SERVICE_CONFIG_CHOICE_SERVICE_CONFIG_KEY})));
    private static final String SERVICE_CONFIG_CHOICE_PERCENTAGE_KEY = "percentage";
    private static final String SERVICE_CONFIG_CHOICE_SERVICE_CONFIG_KEY = "serviceConfig";
    private static final String SERVICE_CONFIG_NAME_PREFIX = "_grpc_config.";
    private static String localHostname;
    /* access modifiers changed from: private */
    public static final Logger logger;
    private static final C9643OooooOO resourceResolverFactory = null;
    public final o0000 HISPj7KHQ7;
    public volatile C9640Ooooo00 Wja3o2vx62 = DnsNameResolver$JdkAddressResolver.INSTANCE;
    private final String authority;
    /* access modifiers changed from: private */
    public final long cacheTtlNanos;
    private Executor executor;
    private final o00O0O0O executorResource;
    public boolean eyd3OXAZgV;
    /* access modifiers changed from: private */
    public final String host;
    private o00000O0 listener;
    private final int port;
    private final Random random = new Random();
    /* access modifiers changed from: private */
    public boolean resolving;
    private final AtomicReference<Object> resourceResolver = new AtomicReference<>();
    private final C7618o00000Oo serviceConfigParser;
    private boolean shutdown;
    /* access modifiers changed from: private */
    public final C5386OooOo0o stopwatch;
    /* access modifiers changed from: private */
    public final o0000OO0 syncContext;
    private final boolean usingExecutorResource;

    static {
        Class<DxDJysLV5r> cls = DxDJysLV5r.class;
        logger = Logger.getLogger(cls.getName());
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        JNDI_PROPERTY = property;
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", PdfBoolean.FALSE);
        JNDI_LOCALHOST_PROPERTY = property2;
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", PdfBoolean.FALSE);
        JNDI_TXT_PROPERTY = property3;
        DxDJysLV5r = Boolean.parseBoolean(property);
        BsUTWEAMAI = Boolean.parseBoolean(property2);
        R7N8DF4OVS = Boolean.parseBoolean(property3);
        try {
            try {
                try {
                    C2371HISPj7KHQ7.OooOo00(Class.forName("oOOO0O0O.oOo0000O.o00000OO", true, cls.getClassLoader()).asSubclass(C9643OooooOO.class).getConstructor((Class[]) null).newInstance((Object[]) null));
                    throw null;
                } catch (Exception e) {
                    logger.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", e);
                }
            } catch (Exception e2) {
                logger.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", e2);
            }
        } catch (ClassNotFoundException e3) {
            logger.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", e3);
        } catch (ClassCastException e4) {
            logger.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", e4);
        }
    }

    public DxDJysLV5r(String str, o000000O o000000o, o00Ooo o00ooo, C5386OooOo0o oooOo0o, boolean z) {
        C5505OooOOO0.OoooO0O(o000000o, "args");
        this.executorResource = o00ooo;
        C5505OooOOO0.OoooO0O(str, "name");
        URI create = URI.create("//".concat(str));
        boolean z2 = false;
        C5505OooOOO0.Oooo0o0(str, "Invalid DNS name: %s", create.getHost() != null);
        String authority2 = create.getAuthority();
        if (authority2 != null) {
            this.authority = authority2;
            this.host = create.getHost();
            if (create.getPort() == -1) {
                this.port = o000000o.HISPj7KHQ7();
            } else {
                this.port = create.getPort();
            }
            o0000 eyd3OXAZgV2 = o000000o.eyd3OXAZgV();
            C5505OooOOO0.OoooO0O(eyd3OXAZgV2, "proxyDetector");
            this.HISPj7KHQ7 = eyd3OXAZgV2;
            long j = 0;
            if (!z) {
                String property = System.getProperty("networkaddress.cache.ttl");
                long j2 = 30;
                if (property != null) {
                    try {
                        j2 = Long.parseLong(property);
                    } catch (NumberFormatException unused) {
                        logger.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                    }
                }
                j = j2 > 0 ? TimeUnit.SECONDS.toNanos(j2) : j2;
            }
            this.cacheTtlNanos = j;
            this.stopwatch = oooOo0o;
            o0000OO0 R7N8DF4OVS2 = o000000o.R7N8DF4OVS();
            C5505OooOOO0.OoooO0O(R7N8DF4OVS2, "syncContext");
            this.syncContext = R7N8DF4OVS2;
            Executor Wja3o2vx622 = o000000o.Wja3o2vx62();
            this.executor = Wja3o2vx622;
            this.usingExecutorResource = Wja3o2vx622 == null ? true : z2;
            C7618o00000Oo BsUTWEAMAI2 = o000000o.BsUTWEAMAI();
            C5505OooOOO0.OoooO0O(BsUTWEAMAI2, "serviceConfigParser");
            this.serviceConfigParser = BsUTWEAMAI2;
            return;
        }
        throw new NullPointerException(C6676OooO0o.o0Oo0oo("nameUri (%s) doesn't have an authority", create));
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x009d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.Map OooO0Oo(java.util.Map r6, java.util.Random r7, java.lang.String r8) {
        /*
            java.util.Set r0 = r6.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0008:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0024
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.util.Set<java.lang.String> r2 = SERVICE_CONFIG_CHOICE_KEYS
            java.lang.Object r3 = r1.getKey()
            boolean r2 = r2.contains(r3)
            java.lang.String r3 = "Bad key: %s"
            oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOoOO(r1, r3, r2)
            goto L_0x0008
        L_0x0024:
            java.lang.String r0 = "clientLanguage"
            java.util.List r0 = oOOO0O0O.oOo0000O.C9659o0000Ooo.DxDJysLV5r(r0, r6)
            r1 = 0
            if (r0 == 0) goto L_0x004d
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L_0x004d
            java.util.Iterator r0 = r0.iterator()
        L_0x0037:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x004c
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "java"
            boolean r2 = r3.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x0037
            goto L_0x004d
        L_0x004c:
            return r1
        L_0x004d:
            java.lang.String r0 = "percentage"
            java.lang.Double r0 = oOOO0O0O.oOo0000O.C9659o0000Ooo.BsUTWEAMAI(r0, r6)
            if (r0 == 0) goto L_0x006e
            int r2 = r0.intValue()
            r3 = 100
            if (r2 < 0) goto L_0x0061
            if (r2 > r3) goto L_0x0061
            r4 = 1
            goto L_0x0062
        L_0x0061:
            r4 = 0
        L_0x0062:
            java.lang.String r5 = "Bad percentage: %s"
            oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOoOO(r0, r5, r4)
            int r7 = r7.nextInt(r3)
            if (r7 < r2) goto L_0x006e
            return r1
        L_0x006e:
            java.lang.String r7 = "clientHostname"
            java.util.List r7 = oOOO0O0O.oOo0000O.C9659o0000Ooo.DxDJysLV5r(r7, r6)
            if (r7 == 0) goto L_0x0094
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L_0x0094
            java.util.Iterator r7 = r7.iterator()
        L_0x0080:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x0093
            java.lang.Object r0 = r7.next()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x0080
            goto L_0x0094
        L_0x0093:
            return r1
        L_0x0094:
            java.lang.String r7 = "serviceConfig"
            java.util.Map r8 = oOOO0O0O.oOo0000O.C9659o0000Ooo.cWbN6pumKk(r7, r6)
            if (r8 == 0) goto L_0x009d
            return r8
        L_0x009d:
            com.google.common.base.VerifyException r8 = new com.google.common.base.VerifyException
            java.lang.String r0 = "key '%s' missing in '%s'"
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7}
            java.lang.String r6 = java.lang.String.format(r0, r6)
            r8.<init>((java.lang.String) r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.DxDJysLV5r.OooO0Oo(java.util.Map, java.util.Random, java.lang.String):java.util.Map");
    }

    public static ArrayList OooO0o0(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (!str.startsWith("grpc_config=")) {
                logger.log(Level.FINE, "Ignoring non service config {0}", new Object[]{str});
            } else {
                Object HISPj7KHQ72 = C9652o00000o0.HISPj7KHQ7(str.substring(12));
                if (HISPj7KHQ72 instanceof List) {
                    List list2 = (List) HISPj7KHQ72;
                    C9659o0000Ooo.HISPj7KHQ7(list2);
                    arrayList.addAll(list2);
                } else {
                    throw new ClassCastException(C0810OooO0o.OooO0O0(HISPj7KHQ72, "wrong type "));
                }
            }
        }
        return arrayList;
    }

    public static C7578OooOoOO SJowARcXwM(DxDJysLV5r dxDJysLV5r) {
        ProxiedSocketAddress HISPj7KHQ72 = dxDJysLV5r.HISPj7KHQ7.HISPj7KHQ7(InetSocketAddress.createUnresolved(dxDJysLV5r.host, dxDJysLV5r.port));
        if (HISPj7KHQ72 != null) {
            return new C7578OooOoOO(HISPj7KHQ72);
        }
        return null;
    }

    public final void DxDJysLV5r(o00000O0 o00000o0) {
        C5505OooOOO0.OoooOoO(this.listener == null, "already started");
        if (this.usingExecutorResource) {
            this.executor = (Executor) o00O0OO0.DxDJysLV5r(this.executorResource);
        }
        this.listener = o00000o0;
        OooO0o();
    }

    public final String HISPj7KHQ7() {
        return this.authority;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oOo0000O.Ooooo0o] */
    public final C9641Ooooo0o OooO0OO() {
        C7617o000000o o000000o;
        ? obj = new Object();
        try {
            obj.addresses = OooO0oO();
            if (R7N8DF4OVS) {
                List emptyList = Collections.emptyList();
                String str = this.host;
                boolean z = false;
                if (DxDJysLV5r) {
                    if ("localhost".equalsIgnoreCase(str)) {
                        z = BsUTWEAMAI;
                    } else if (!str.contains(":")) {
                        boolean z2 = true;
                        for (int i = 0; i < str.length(); i++) {
                            char charAt = str.charAt(i);
                            if (charAt != '.') {
                                z2 &= charAt >= '0' && charAt <= '9';
                            }
                        }
                        z = !z2;
                    }
                }
                if (z) {
                    C2371HISPj7KHQ7.OooOo00(this.resourceResolver.get());
                }
                C7617o000000o o000000o2 = null;
                if (!emptyList.isEmpty()) {
                    Random random2 = this.random;
                    if (localHostname == null) {
                        try {
                            localHostname = InetAddress.getLocalHost().getHostName();
                        } catch (UnknownHostException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    String str2 = localHostname;
                    try {
                        Iterator it2 = OooO0o0(emptyList).iterator();
                        Map map = null;
                        while (it2.hasNext()) {
                            try {
                                map = OooO0Oo((Map) it2.next(), random2, str2);
                                if (map != null) {
                                    break;
                                }
                            } catch (RuntimeException e2) {
                                o000000o = new C7617o000000o(C7622o0000oO.eyd3OXAZgV.OooO0OO("failed to pick service config choice").OooO0O0(e2));
                            }
                        }
                        o000000o = map == null ? null : new C7617o000000o((Object) map);
                    } catch (IOException | RuntimeException e3) {
                        o000000o = new C7617o000000o(C7622o0000oO.eyd3OXAZgV.OooO0OO("failed to parse TXT records").OooO0O0(e3));
                    }
                    if (o000000o != null) {
                        o000000o2 = o000000o.Wja3o2vx62() != null ? new C7617o000000o(o000000o.Wja3o2vx62()) : this.serviceConfigParser.HISPj7KHQ7((Map) o000000o.HISPj7KHQ7());
                    }
                } else {
                    logger.log(Level.FINE, "No TXT records found for {0}", new Object[]{this.host});
                }
                obj.config = o000000o2;
            }
            return obj;
        } catch (Exception e4) {
            obj.error = C7622o0000oO.OooO00o.OooO0OO("Unable to resolve host " + this.host).OooO0O0(e4);
            return obj;
        }
    }

    public final void OooO0o() {
        int i;
        if (!this.resolving && !this.shutdown) {
            if (!this.eyd3OXAZgV || this.cacheTtlNanos == 0 || (i > 0 && this.stopwatch.HISPj7KHQ7(TimeUnit.NANOSECONDS) > this.cacheTtlNanos)) {
                this.resolving = true;
                this.executor.execute(new C9642OooooO0(this, this.listener));
            }
        }
    }

    public final List OooO0oO() {
        try {
            List<InetAddress> resolveAddress = this.Wja3o2vx62.resolveAddress(this.host);
            ArrayList arrayList = new ArrayList(resolveAddress.size());
            for (InetAddress inetSocketAddress : resolveAddress) {
                arrayList.add(new C7578OooOoOO(new InetSocketAddress(inetSocketAddress, this.port)));
            }
            return Collections.unmodifiableList(arrayList);
        } catch (Exception e) {
            int i = C5387OooOoO.HISPj7KHQ7;
            if (!(e instanceof RuntimeException)) {
                throw new RuntimeException(e);
            }
            throw ((RuntimeException) e);
        } catch (Throwable th) {
            if (e != null) {
                logger.log(Level.FINE, "Address resolution failure", e);
            }
            throw th;
        }
    }

    public final void Wja3o2vx62() {
        C5505OooOOO0.OoooOoO(this.listener != null, "not started");
        OooO0o();
    }

    public final void eyd3OXAZgV() {
        if (!this.shutdown) {
            this.shutdown = true;
            Executor executor2 = this.executor;
            if (executor2 != null && this.usingExecutorResource) {
                o00O0OO0.BsUTWEAMAI(this.executorResource, executor2);
                this.executor = null;
            }
        }
    }
}
