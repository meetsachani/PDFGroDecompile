package io.grpc.internal;

import com.google.firebase.sessions.settings.RemoteSettings;
import io.grpc.ChannelLogger$ChannelLogLevel;
import io.grpc.ConnectivityState;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7553OooO00o;
import oOOO0O0O.oO00ooOo.C7554OooO0O0;
import oOOO0O0O.oO00ooOo.C7555OooO0OO;
import oOOO0O0O.oO00ooOo.C7558OooO0o0;
import oOOO0O0O.oO00ooOo.C7567OooOOOo;
import oOOO0O0O.oO00ooOo.C7574OooOo0O;
import oOOO0O0O.oO00ooOo.C7575OooOo0o;
import oOOO0O0O.oO00ooOo.C7576OooOoO;
import oOOO0O0O.oO00ooOo.C7590Oooo0oO;
import oOOO0O0O.oO00ooOo.C7593OoooO0;
import oOOO0O0O.oO00ooOo.C7594OoooO00;
import oOOO0O0O.oO00ooOo.C7595OoooO0O;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7619o00000o0;
import oOOO0O0O.oO00ooOo.C7621o00000oo;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o000000O;
import oOOO0O0O.oO00ooOo.o0000OO0;
import oOOO0O0O.oO00ooOo.o0000Ooo;
import oOOO0O0O.oO00ooOo.o000OOo;
import oOOO0O0O.oO00ooOo.o00Ooo;
import oOOO0O0O.oO00ooo0.C7647OooO0Oo;
import oOOO0O0O.oOo0000O.C9608OooOOo;
import oOOO0O0O.oOo0000O.C9609OooOOo0;
import oOOO0O0O.oOo0000O.C9623Oooo00o;
import oOOO0O0O.oOo0000O.C9626Oooo0o;
import oOOO0O0O.oOo0000O.C9632OoooO00;
import oOOO0O0O.oOo0000O.C9635OoooOOO;
import oOOO0O0O.oOo0000O.C9655o0000OOo;
import oOOO0O0O.oOo0000O.C9657o0000Oo0;
import oOOO0O0O.oOo0000O.C9658o0000OoO;
import oOOO0O0O.oOo0000O.C9661o0000o0;
import oOOO0O0O.oOo0000O.C9662o0000o0O;
import oOOO0O0O.oOo0000O.C9665o0000oO0;
import oOOO0O0O.oOo0000O.C9671o000O0o;
import oOOO0O0O.oOo0000O.C9674o000O0oo;
import oOOO0O0O.oOo0000O.C9684o000Ooo;
import oOOO0O0O.oOo0000O.C9695o000o0Oo;
import oOOO0O0O.oOo0000O.C9702o000oo;
import oOOO0O0O.oOo0000O.C9732ooOO;
import oOOO0O0O.oOo0000O.OooOO0O;
import oOOO0O0O.oOo0000O.o00000O;
import oOOO0O0O.oOo0000O.o0000O0;
import oOOO0O0O.oOo0000O.o0000OOO;
import oOOO0O0O.oOo0000O.o000O;
import oOOO0O0O.oOo0000O.o000O000;
import oOOO0O0O.oOo0000O.o000OO;
import oOOO0O0O.oOo0000O.o00O0000;
import oOOO0O0O.oOo0000O.o00O00O;
import oOOO0O0O.oOo0000O.oo0o0O0;
import oOOO0O0O.oOo0000O.oo0oOO0;

public final class OooO00o extends o00Ooo implements C7593OoooO0 {
    public static final C7622o0000oO BsUTWEAMAI;
    public static final Pattern DxDJysLV5r = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");
    /* access modifiers changed from: private */
    public static final C9671o000O0o EMPTY_SERVICE_CONFIG = new C9671o000O0o((o000O000) null, new HashMap(), new HashMap(), (o00O0000) null, (Object) null, (Map) null);
    /* access modifiers changed from: private */
    public static final C7594OoooO00 INITIAL_PENDING_SELECTOR = new Object();
    /* access modifiers changed from: private */
    public static final C7558OooO0o0 NOOP_CALL = new C9632OoooO00(1);
    public static final C7622o0000oO R7N8DF4OVS;
    public static final C7622o0000oO cWbN6pumKk;
    public static final Logger eyd3OXAZgV = Logger.getLogger(OooO00o.class.getName());
    public final o0000OO0 HISPj7KHQ7;
    public final C7647OooO0Oo Wja3o2vx62;
    /* access modifiers changed from: private */
    public final String authorityOverride;
    /* access modifiers changed from: private */
    public final OooOO0O backoffPolicyProvider;
    private final o0000OOO balancerRpcExecutorHolder;
    private final o000O balancerRpcExecutorPool;
    /* access modifiers changed from: private */
    public final C9609OooOOo0 callTracerFactory;
    /* access modifiers changed from: private */
    public final long channelBufferLimit;
    /* access modifiers changed from: private */
    public final C9702o000oo channelBufferUsed = new C9702o000oo();
    /* access modifiers changed from: private */
    public final C9608OooOOo channelCallTracer;
    /* access modifiers changed from: private */
    public final C7555OooO0OO channelLogger;
    /* access modifiers changed from: private */
    public final C9626Oooo0o channelStateManager = new C9626Oooo0o();
    /* access modifiers changed from: private */
    public final eyd3OXAZgV channelTracer;
    /* access modifiers changed from: private */
    public final C7590Oooo0oO channelz;
    /* access modifiers changed from: private */
    public final C7567OooOOOo compressorRegistry;
    /* access modifiers changed from: private */
    public final C7576OooOoO decompressorRegistry;
    /* access modifiers changed from: private */
    public final C9671o000O0o defaultServiceConfig;
    /* access modifiers changed from: private */
    public final C9635OoooOOO delayedTransport;
    private final C9684o000Ooo delayedTransportListener;
    /* access modifiers changed from: private */
    public final Executor executor;
    private final o000O executorPool;
    /* access modifiers changed from: private */
    public boolean fullStreamDecompression;
    private final long idleTimeoutMillis;
    private final C9695o000o0Oo idleTimer;
    private final C7553OooO00o interceptorChannel;
    /* access modifiers changed from: private */
    public ManagedChannelImpl$ResolutionState lastResolutionState = ManagedChannelImpl$ResolutionState.NO_RESOLUTION;
    /* access modifiers changed from: private */
    public C9671o000O0o lastServiceConfig = EMPTY_SERVICE_CONFIG;
    /* access modifiers changed from: private */
    public C9655o0000OOo lbHelper;
    private final Wja3o2vx62 loadBalancerFactory;
    private final C7595OoooO0O logId;
    /* access modifiers changed from: private */
    public final boolean lookUpServiceConfig;
    /* access modifiers changed from: private */
    public final int maxTraceEvents;
    /* access modifiers changed from: private */
    public C7619o00000o0 nameResolver;
    private final o000000O nameResolverArgs;
    private final C7621o00000oo nameResolverRegistry;
    private boolean nameResolverStarted;
    private final o0000OOO offloadExecutorHolder;
    private final Set<Object> oobChannels = new HashSet(1, 0.75f);
    private final C9623Oooo00o oobTransportFactory;
    private final C7554OooO0O0 originalChannelCreds;
    private final C9623Oooo00o originalTransportFactory;
    private boolean panicMode;
    /* access modifiers changed from: private */
    public Collection<C9658o0000OoO> pendingCalls;
    /* access modifiers changed from: private */
    public final Object pendingCallsInUseObject = new Object();
    /* access modifiers changed from: private */
    public final long perRpcBufferLimit;
    /* access modifiers changed from: private */
    public final C9661o0000o0 realChannel;
    /* access modifiers changed from: private */
    public final boolean retryEnabled;
    /* access modifiers changed from: private */
    public final C9662o0000o0O scheduledExecutor;
    /* access modifiers changed from: private */
    public boolean serviceConfigUpdated = false;
    /* access modifiers changed from: private */
    public final AtomicBoolean shutdown = new AtomicBoolean(false);
    private boolean shutdownNowed;
    /* access modifiers changed from: private */
    public final C5382OooOo stopwatchSupplier;
    /* access modifiers changed from: private */
    public volatile C7610Ooooooo subchannelPicker;
    /* access modifiers changed from: private */
    public final Set<o00000O> subchannels = new HashSet(16, 0.75f);
    private final String target;
    /* access modifiers changed from: private */
    public volatile boolean terminated;
    private final CountDownLatch terminatedLatch = new CountDownLatch(1);
    /* access modifiers changed from: private */
    public boolean terminating;
    /* access modifiers changed from: private */
    public final C7574OooOo0O ticker = C7575OooOo0o.DxDJysLV5r();
    /* access modifiers changed from: private */
    public final oo0oOO0 timeProvider;
    /* access modifiers changed from: private */
    public final C9623Oooo00o transportFactory;
    /* access modifiers changed from: private */
    public final List<Object> transportFilters;
    /* access modifiers changed from: private */
    public final oOOO0O0O.oOo0000O.o0000OO0 transportProvider;
    /* access modifiers changed from: private */
    public final C9665o0000oO0 uncommittedRetriableStreamsRegistry = new C9665o0000oO0(this);
    /* access modifiers changed from: private */
    public final String userAgent;

    /* JADX WARNING: type inference failed for: r0v8, types: [oOOO0O0O.oO00ooOo.OoooO00, java.lang.Object] */
    static {
        C7622o0000oO o0000oo = C7622o0000oO.OooO00o;
        BsUTWEAMAI = o0000oo.OooO0OO("Channel shutdownNow invoked");
        R7N8DF4OVS = o0000oo.OooO0OO("Channel shutdown invoked");
        cWbN6pumKk = o0000oo.OooO0OO("Subchannel shutdown invoked");
    }

    /* JADX WARNING: type inference failed for: r7v14, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o000000] */
    /* JADX WARNING: type inference failed for: r8v8, types: [oOOO0O0O.oO00ooOo.OooO0oO] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OooO00o(oOOO0O0O.oOo0000O.C9669o0000oo0 r20, oOOO0O0O.oO00ooo0.C7657SJowARcXwM r21, oOOO0O0O.oOo0000O.C9674o000O0oo r22, oOOO0O0O.oOo0000O.oo0o0O0 r23, oOOO0O0O.oOo0000O.C9725o00o0O r24, java.util.ArrayList r25) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r23
            r4 = r24
            oOOO0O0O.oOo0000O.o000O0oo r5 = oOOO0O0O.oOo0000O.oo0oOO0.o00000oo
            r19.<init>()
            oOOO0O0O.oO00ooOo.o0000OO0 r6 = new oOOO0O0O.oO00ooOo.o0000OO0
            oOOO0O0O.oOo0000O.o0000O0O r7 = new oOOO0O0O.oOo0000O.o0000O0O
            r7.<init>(r0)
            r6.<init>(r7)
            r0.HISPj7KHQ7 = r6
            oOOO0O0O.oOo0000O.Oooo0o r7 = new oOOO0O0O.oOo0000O.Oooo0o
            r7.<init>()
            r0.channelStateManager = r7
            java.util.HashSet r7 = new java.util.HashSet
            r8 = 16
            r9 = 1061158912(0x3f400000, float:0.75)
            r7.<init>(r8, r9)
            r0.subchannels = r7
            java.lang.Object r7 = new java.lang.Object
            r7.<init>()
            r0.pendingCallsInUseObject = r7
            java.util.HashSet r7 = new java.util.HashSet
            r8 = 1
            r7.<init>(r8, r9)
            r0.oobChannels = r7
            oOOO0O0O.oOo0000O.o0000oO0 r7 = new oOOO0O0O.oOo0000O.o0000oO0
            r7.<init>(r0)
            r0.uncommittedRetriableStreamsRegistry = r7
            java.util.concurrent.atomic.AtomicBoolean r7 = new java.util.concurrent.atomic.AtomicBoolean
            r9 = 0
            r7.<init>(r9)
            r0.shutdown = r7
            java.util.concurrent.CountDownLatch r7 = new java.util.concurrent.CountDownLatch
            r7.<init>(r8)
            r0.terminatedLatch = r7
            io.grpc.internal.ManagedChannelImpl$ResolutionState r7 = io.grpc.internal.ManagedChannelImpl$ResolutionState.NO_RESOLUTION
            r0.lastResolutionState = r7
            oOOO0O0O.oOo0000O.o000O0o r7 = EMPTY_SERVICE_CONFIG
            r0.lastServiceConfig = r7
            r0.serviceConfigUpdated = r9
            oOOO0O0O.oOo0000O.o000oo r7 = new oOOO0O0O.oOo0000O.o000oo
            r7.<init>()
            r0.channelBufferUsed = r7
            oOOO0O0O.oO00ooOo.OooOo0 r7 = oOOO0O0O.oO00ooOo.C7575OooOo0o.DxDJysLV5r()
            r0.ticker = r7
            oOOO0O0O.o0ooOO.R7N8DF4OVS r7 = new oOOO0O0O.o0ooOO.R7N8DF4OVS
            r10 = 20
            r7.<init>(r0, r10)
            r0.delayedTransportListener = r7
            oOOO0O0O.oO00ooo0.OooO0Oo r10 = new oOOO0O0O.oO00ooo0.OooO0Oo
            r11 = 2
            r10.<init>(r0, r11)
            r0.Wja3o2vx62 = r10
            oOOO0O0O.oOo0000O.o0000OO0 r10 = new oOOO0O0O.oOo0000O.o0000OO0
            r10.<init>(r0)
            r0.transportProvider = r10
            java.lang.String r10 = r1.BsUTWEAMAI
            java.lang.String r11 = "target"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r10, r11)
            r0.target = r10
            java.lang.String r11 = "Channel"
            oOOO0O0O.oO00ooOo.OoooO0O r13 = oOOO0O0O.oO00ooOo.C7595OoooO0O.Wja3o2vx62(r11, r10)
            r0.logId = r13
            r0.timeProvider = r5
            oOOO0O0O.oOo0000O.o000O r11 = r1.HISPj7KHQ7
            java.lang.String r12 = "executorPool"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r11, r12)
            r0.executorPool = r11
            oOOO0O0O.oOo0000O.oo0o0O0 r11 = (oOOO0O0O.oOo0000O.oo0o0O0) r11
            java.lang.Object r11 = r11.HISPj7KHQ7()
            java.util.concurrent.Executor r11 = (java.util.concurrent.Executor) r11
            java.lang.String r12 = "executor"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r11, r12)
            r0.executor = r11
            r0.originalTransportFactory = r2
            oOOO0O0O.oOo0000O.o0000OOO r15 = new oOOO0O0O.oOo0000O.o0000OOO
            oOOO0O0O.oOo0000O.o000O r12 = r1.Wja3o2vx62
            java.lang.String r14 = "offloadExecutorPool"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r12, r14)
            r15.<init>(r12)
            r0.offloadExecutorHolder = r15
            oOOO0O0O.oOo0000O.OooOOOo r14 = new oOOO0O0O.oOo0000O.OooOOOo
            r14.<init>(r2, r15)
            r0.transportFactory = r14
            oOOO0O0O.oOo0000O.OooOOOo r12 = new oOOO0O0O.oOo0000O.OooOOOo
            r12.<init>(r2, r15)
            r0.oobTransportFactory = r12
            oOOO0O0O.oOo0000O.o0000o0O r2 = new oOOO0O0O.oOo0000O.o0000o0O
            java.util.concurrent.ScheduledExecutorService r12 = r14.Oooo()
            r2.<init>(r12)
            r0.scheduledExecutor = r2
            r0.maxTraceEvents = r9
            io.grpc.internal.eyd3OXAZgV r12 = new io.grpc.internal.eyd3OXAZgV
            long r16 = r5.OooO0o()
            java.lang.String r8 = "Channel for '"
            java.lang.String r9 = "'"
            java.lang.String r8 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r8, r10, r9)
            r9 = 0
            r21 = r12
            r18 = r14
            r14 = r9
            r9 = r15
            r15 = r16
            r17 = r8
            r12.<init>(r13, r14, r15, r17)
            r8 = r21
            r0.channelTracer = r8
            oOOO0O0O.oOo0000O.OooOo00 r12 = new oOOO0O0O.oOo0000O.OooOo00
            r12.<init>(r8, r5)
            r0.channelLogger = r12
            oOOO0O0O.oOo0000O.o000o00 r5 = oOOO0O0O.oOo0000O.oo000o.OooO0O0
            boolean r8 = r1.OooO0o0
            r0.retryEnabled = r8
            io.grpc.internal.Wja3o2vx62 r13 = new io.grpc.internal.Wja3o2vx62
            java.lang.String r14 = r1.R7N8DF4OVS
            r13.<init>(r14)
            r0.loadBalancerFactory = r13
            oOOO0O0O.oO00ooOo.o00000oo r14 = r1.eyd3OXAZgV
            r0.nameResolverRegistry = r14
            oOOO0O0O.oOo0000O.oOO00O r15 = new oOOO0O0O.oOo0000O.oOO00O
            int r4 = r1.OooO00o
            r16 = r7
            int r7 = r1.OooO0O0
            r15.<init>(r8, r4, r7, r13)
            r4 = 0
            r0.authorityOverride = r4
            oOOO0O0O.oO00ooOo.o000000 r7 = new oOOO0O0O.oO00ooOo.o000000
            r7.<init>()
            int r8 = r20.Wja3o2vx62()
            r7.eyd3OXAZgV(r8)
            r7.R7N8DF4OVS(r5)
            r7.OyIbF7L6XB(r6)
            r7.cWbN6pumKk(r2)
            r7.SJowARcXwM(r15)
            r7.Wja3o2vx62(r12)
            r7.DxDJysLV5r(r9)
            r7.BsUTWEAMAI()
            oOOO0O0O.oO00ooOo.o000000O r2 = r7.HISPj7KHQ7()
            r0.nameResolverArgs = r2
            java.util.Collection r5 = r18.o00000oo()
            oOOO0O0O.oOo0000O.ooOO r2 = OooooOO(r10, r4, r14, r2, r5)
            r0.nameResolver = r2
            r0.balancerRpcExecutorPool = r3
            oOOO0O0O.oOo0000O.o0000OOO r2 = new oOOO0O0O.oOo0000O.o0000OOO
            r2.<init>(r3)
            r0.balancerRpcExecutorHolder = r2
            oOOO0O0O.oOo0000O.OoooOOO r2 = new oOOO0O0O.oOo0000O.OoooOOO
            r2.<init>(r11, r6)
            r0.delayedTransport = r2
            r3 = r16
            r2.cWbN6pumKk(r3)
            r2 = r22
            r0.backoffPolicyProvider = r2
            r0.defaultServiceConfig = r4
            boolean r2 = r1.OooO0oO
            r0.lookUpServiceConfig = r2
            oOOO0O0O.oOo0000O.o0000o0 r3 = new oOOO0O0O.oOo0000O.o0000o0
            oOOO0O0O.oO00ooOo.o00000o0 r5 = r0.nameResolver
            java.lang.String r5 = r5.HISPj7KHQ7()
            r3.<init>(r0, r5)
            r0.realChannel = r3
            java.util.Iterator r5 = r25.iterator()
        L_0x0180:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0193
            java.lang.Object r7 = r5.next()
            oOOO0O0O.oO00ooOo.OooO0o r7 = (oOOO0O0O.oO00ooOo.C7557OooO0o) r7
            oOOO0O0O.oO00ooOo.OooO0oO r8 = new oOOO0O0O.oO00ooOo.OooO0oO
            r8.<init>(r3, r7)
            r3 = r8
            goto L_0x0180
        L_0x0193:
            r0.interceptorChannel = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.ArrayList r5 = r1.DxDJysLV5r
            r3.<init>(r5)
            r0.transportFilters = r3
            java.lang.String r3 = "stopwatchSupplier"
            r5 = r24
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r5, r3)
            r0.stopwatchSupplier = r5
            long r7 = r1.OyIbF7L6XB
            r9 = -1
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x01b2
            r0.idleTimeoutMillis = r7
            goto L_0x01c2
        L_0x01b2:
            long r9 = oOOO0O0O.oOo0000O.C9669o0000oo0.OooO
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 < 0) goto L_0x01ba
            r3 = 1
            goto L_0x01bb
        L_0x01ba:
            r3 = 0
        L_0x01bb:
            java.lang.String r5 = "invalid idleTimeoutMillis %s"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.Oooo0oo(r3, r5, r7)
            r0.idleTimeoutMillis = r7
        L_0x01c2:
            oOOO0O0O.oOo0000O.o000o0Oo r3 = new oOOO0O0O.oOo0000O.o000o0Oo
            oOOO0O0O.o0OOO0O0.Wja3o2vx62 r5 = new oOOO0O0O.o0OOO0O0.Wja3o2vx62
            r7 = 18
            r5.<init>(r0, r7)
            java.util.concurrent.ScheduledExecutorService r7 = r18.Oooo()
            oOOO0O0O.o0Ooo0oO.OooOo0o r8 = new oOOO0O0O.o0Ooo0oO.OooOo0o
            r8.<init>()
            r3.<init>(r5, r6, r7, r8)
            r0.idleTimer = r3
            r3 = 0
            r0.fullStreamDecompression = r3
            oOOO0O0O.oO00ooOo.OooOoO r3 = r1.cWbN6pumKk
            java.lang.String r5 = "decompressorRegistry"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r3, r5)
            r0.decompressorRegistry = r3
            oOOO0O0O.oO00ooOo.OooOOOo r3 = r1.SJowARcXwM
            java.lang.String r5 = "compressorRegistry"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r3, r5)
            r0.compressorRegistry = r3
            r0.userAgent = r4
            long r3 = r1.OooO0OO
            r0.channelBufferLimit = r3
            long r3 = r1.OooO0Oo
            r0.perRpcBufferLimit = r3
            oOOO0O0O.o0ooOO.R7N8DF4OVS r3 = new oOOO0O0O.o0ooOO.R7N8DF4OVS
            r4 = 19
            r3.<init>(r4)
            r0.callTracerFactory = r3
            oOOO0O0O.oOo0000O.OooOOo r3 = r3.Wja3o2vx62()
            r0.channelCallTracer = r3
            oOOO0O0O.oO00ooOo.Oooo0oO r1 = r1.OooO0o
            r1.getClass()
            r0.channelz = r1
            r1.eyd3OXAZgV(r0)
            if (r2 != 0) goto L_0x0216
            r1 = 1
            r0.serviceConfigUpdated = r1
        L_0x0216:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.OooO00o.<init>(oOOO0O0O.oOo0000O.o0000oo0, oOOO0O0O.oO00ooo0.SJowARcXwM, oOOO0O0O.oOo0000O.o000O0oo, oOOO0O0O.oOo0000O.oo0o0O0, oOOO0O0O.oOo0000O.o00o0O, java.util.ArrayList):void");
    }

    public static Executor OooO(OooO00o oooO00o, C7611OyIbF7L6XB oyIbF7L6XB) {
        oooO00o.getClass();
        Executor BsUTWEAMAI2 = oyIbF7L6XB.BsUTWEAMAI();
        return BsUTWEAMAI2 == null ? oooO00o.executor : BsUTWEAMAI2;
    }

    public static void OooO00o(OooO00o oooO00o) {
        oooO00o.Oooooo(true);
        oooO00o.delayedTransport.OooO((C7610Ooooooo) null);
        oooO00o.channelLogger.HISPj7KHQ7(ChannelLogger$ChannelLogLevel.INFO, "Entering IDLE state");
        oooO00o.channelStateManager.HISPj7KHQ7(ConnectivityState.IDLE);
        if (oooO00o.Wja3o2vx62.HISPj7KHQ7(oooO00o.pendingCallsInUseObject, oooO00o.delayedTransport)) {
            oooO00o.OooooO0();
        }
    }

    public static void OooOOO(OooO00o oooO00o) {
        if (oooO00o.shutdownNowed) {
            for (o00000O BsUTWEAMAI2 : oooO00o.subchannels) {
                BsUTWEAMAI2.BsUTWEAMAI(BsUTWEAMAI);
            }
            Iterator<Object> it2 = oooO00o.oobChannels.iterator();
            if (it2.hasNext()) {
                C2371HISPj7KHQ7.OooOo00(it2.next());
                throw null;
            }
        }
    }

    public static void OooOoo(OooO00o oooO00o) {
        oooO00o.HISPj7KHQ7.DxDJysLV5r();
        if (oooO00o.nameResolverStarted) {
            oooO00o.nameResolver.Wja3o2vx62();
        }
    }

    public static void Oooo0OO(OooO00o oooO00o) {
        if (!oooO00o.terminated && oooO00o.shutdown.get() && oooO00o.subchannels.isEmpty() && oooO00o.oobChannels.isEmpty()) {
            oooO00o.channelLogger.HISPj7KHQ7(ChannelLogger$ChannelLogLevel.INFO, "Terminated");
            oooO00o.channelz.cWbN6pumKk(oooO00o);
            ((oo0o0O0) oooO00o.executorPool).Wja3o2vx62(oooO00o.executor);
            oooO00o.balancerRpcExecutorHolder.HISPj7KHQ7();
            oooO00o.offloadExecutorHolder.HISPj7KHQ7();
            oooO00o.transportFactory.close();
            oooO00o.terminated = true;
            oooO00o.terminatedLatch.countDown();
        }
    }

    public static C9732ooOO OooooOO(String str, String str2, C7621o00000oo o00000oo, o000000O o000000o, Collection collection) {
        URI uri;
        StringBuilder sb = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e) {
            sb.append(e.getMessage());
            uri = null;
        }
        o0000Ooo eyd3OXAZgV2 = uri != null ? o00000oo.eyd3OXAZgV(uri.getScheme()) : null;
        String str3 = "";
        if (eyd3OXAZgV2 == null && !DxDJysLV5r.matcher(str).matches()) {
            try {
                uri = new URI(o00000oo.Wja3o2vx62(), str3, RemoteSettings.FORWARD_SLASH_STRING + str, (String) null);
                eyd3OXAZgV2 = o00000oo.eyd3OXAZgV(uri.getScheme());
            } catch (URISyntaxException e2) {
                throw new IllegalArgumentException(e2);
            }
        }
        if (eyd3OXAZgV2 == null) {
            if (sb.length() > 0) {
                str3 = " (" + sb + ")";
            }
            throw new IllegalArgumentException(OooOOO0.OooO00o("Could not find a NameResolverProvider for ", str, str3));
        } else if (collection == null || collection.containsAll(eyd3OXAZgV2.Wja3o2vx62())) {
            DxDJysLV5r HISPj7KHQ72 = eyd3OXAZgV2.HISPj7KHQ7(uri, o000000o);
            if (HISPj7KHQ72 != null) {
                o00O00O o00o00o = new o00O00O(HISPj7KHQ72, new oOOO0O0O.oOo0000O.OooOOO0(new C9674o000O0oo(6), o000000o.DxDJysLV5r(), o000000o.R7N8DF4OVS()), o000000o.R7N8DF4OVS());
                return str2 == null ? o00o00o : new o000OO(o00o00o, str2);
            }
            if (sb.length() > 0) {
                str3 = " (" + sb + ")";
            }
            throw new IllegalArgumentException(OooOOO0.OooO00o("cannot create a NameResolver for ", str, str3));
        } else {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO00o("Address types of NameResolver '", uri.getScheme(), "' for '", str, "' not supported by transport"));
        }
    }

    public final void OooooO0() {
        this.HISPj7KHQ7.DxDJysLV5r();
        if (!this.shutdown.get() && !this.panicMode) {
            if (this.Wja3o2vx62.DxDJysLV5r()) {
                this.idleTimer.SJowARcXwM(false);
            } else {
                Oooooo0();
            }
            if (this.lbHelper == null) {
                this.channelLogger.HISPj7KHQ7(ChannelLogger$ChannelLogLevel.INFO, "Exiting idle mode");
                C9655o0000OOo o0000ooo = new C9655o0000OOo(this);
                Wja3o2vx62 wja3o2vx62 = this.loadBalancerFactory;
                wja3o2vx62.getClass();
                o0000ooo.HISPj7KHQ7 = new HISPj7KHQ7(wja3o2vx62, o0000ooo);
                this.lbHelper = o0000ooo;
                this.nameResolver.DxDJysLV5r(new C9657o0000Oo0(this, o0000ooo, this.nameResolver));
                this.nameResolverStarted = true;
            }
        }
    }

    public final void OooooOo(Throwable th) {
        if (!this.panicMode) {
            this.panicMode = true;
            this.idleTimer.SJowARcXwM(true);
            Oooooo(false);
            OoooooO(new o0000O0(th));
            this.realChannel.OooO0o0((C7594OoooO00) null);
            this.channelLogger.HISPj7KHQ7(ChannelLogger$ChannelLogLevel.ERROR, "PANIC! Entering TRANSIENT_FAILURE");
            this.channelStateManager.HISPj7KHQ7(ConnectivityState.TRANSIENT_FAILURE);
        }
    }

    public final void Oooooo(boolean z) {
        this.HISPj7KHQ7.DxDJysLV5r();
        if (z) {
            C5505OooOOO0.OoooOoO(this.nameResolverStarted, "nameResolver is not started");
            C5505OooOOO0.OoooOoO(this.lbHelper != null, "lbHelper is null");
        }
        C7619o00000o0 o00000o0 = this.nameResolver;
        if (o00000o0 != null) {
            o00000o0.eyd3OXAZgV();
            this.nameResolverStarted = false;
            if (z) {
                this.nameResolver = OooooOO(this.target, this.authorityOverride, this.nameResolverRegistry, this.nameResolverArgs, this.transportFactory.o00000oo());
            } else {
                this.nameResolver = null;
            }
        }
        C9655o0000OOo o0000ooo = this.lbHelper;
        if (o0000ooo != null) {
            o0000ooo.HISPj7KHQ7.Wja3o2vx62();
            this.lbHelper = null;
        }
        this.subchannelPicker = null;
    }

    public final void Oooooo0() {
        long j = this.idleTimeoutMillis;
        if (j != -1) {
            this.idleTimer.OooO00o(j, TimeUnit.MILLISECONDS);
        }
    }

    public final void OoooooO(C7610Ooooooo ooooooo) {
        this.subchannelPicker = ooooooo;
        this.delayedTransport.OooO(ooooooo);
    }

    public final C7558OooO0o0 OyIbF7L6XB(o000OOo o000ooo, C7611OyIbF7L6XB oyIbF7L6XB) {
        return this.interceptorChannel.OyIbF7L6XB(o000ooo, oyIbF7L6XB);
    }

    public final String SJowARcXwM() {
        return this.interceptorChannel.SJowARcXwM();
    }

    public final C7595OoooO0O Wja3o2vx62() {
        return this.logId;
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.Wja3o2vx62(this.logId.eyd3OXAZgV(), "logId");
        o000oOoO.eyd3OXAZgV(this.target, "target");
        return o000oOoO.toString();
    }
}
