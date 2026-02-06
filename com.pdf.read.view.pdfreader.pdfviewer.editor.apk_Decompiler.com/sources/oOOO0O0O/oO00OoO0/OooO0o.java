package oOOO0O0O.oO00ooo0;

import com.facebook.appevents.integrity.IntegrityManager;
import com.facebook.internal.AnalyticsEvents;
import io.grpc.HttpConnectProxiedSocketAddress;
import io.grpc.MethodDescriptor$MethodType;
import io.grpc.StatusException;
import io.grpc.internal.ClientStreamListener$RpcProgress;
import io.grpc.internal.SJowARcXwM;
import io.grpc.okhttp.DxDJysLV5r;
import io.grpc.okhttp.HISPj7KHQ7;
import io.grpc.okhttp.internal.framed.ErrorCode;
import java.io.EOFException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.oO00ooOo.C7551HISPj7KHQ7;
import oOOO0O0O.oO00ooOo.C7562OooOO0O;
import oOOO0O0O.oO00ooOo.C7589Oooo0o0;
import oOOO0O0O.oO00ooOo.C7595OoooO0O;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o000OOo;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO00ooo.C7632HISPj7KHQ7;
import oOOO0O0O.oO0oooOO.C8792OooOoO;
import oOOO0O0O.oO0oooOO.Oooo000;
import oOOO0O0O.oOo0000O.C9619OooOooO;
import oOOO0O0O.oOo0000O.C9627Oooo0o0;
import oOOO0O0O.oOo0000O.C9654o00000oo;
import oOOO0O0O.oOo0000O.C9684o000Ooo;
import oOOO0O0O.oOo0000O.C9716o00O00oO;
import oOOO0O0O.oOo0000O.C9724o00O0o00;
import oOOO0O0O.oOo0000O.C9725o00o0O;
import oOOO0O0O.oOo0000O.C9731o0ooOoO;
import oOOO0O0O.oOo0000O.o00O0O00;
import oOOO0O0O.oOo0000O.o00O0OOO;
import oOOO0O0O.oOo0000O.o0OOO0o;
import oOOO0O0O.oOo0000O.oo000o;
import oOOO0O0O.oOo000oo.C9748OooO0Oo;
import oOOO0O0O.oOo000oo.C9749OooO0o0;
import oOOO0O0O.oOo000oo.C9750OyIbF7L6XB;
import oOOO0O0O.oOo000oo.OooO00o;
import okhttp3.internal.http2.Settings;

public final class OooO0o implements C9627Oooo0o0, C7644DxDJysLV5r, C7652OooOOOo {
    private static final Map<ErrorCode, C7622o0000oO> ERROR_CODE_TO_STATUS;
    public static final /* synthetic */ int eyd3OXAZgV = 0;
    /* access modifiers changed from: private */
    public static final Logger log = Logger.getLogger(OooO0o.class.getName());
    public final HttpConnectProxiedSocketAddress HISPj7KHQ7;
    public final int Wja3o2vx62;
    /* access modifiers changed from: private */
    public final InetSocketAddress address;
    /* access modifiers changed from: private */
    public C7616eyd3OXAZgV attributes;
    /* access modifiers changed from: private */
    public DxDJysLV5r clientFrameHandler;
    /* access modifiers changed from: private */
    public final C7632HISPj7KHQ7 connectionSpec;
    /* access modifiers changed from: private */
    public int connectionUnacknowledgedBytesRead;
    private final String defaultAuthority;
    private boolean enableKeepAlive;
    /* access modifiers changed from: private */
    public final Executor executor;
    /* access modifiers changed from: private */
    public HISPj7KHQ7 frameWriter;
    private boolean goAwaySent;
    /* access modifiers changed from: private */
    public C7622o0000oO goAwayStatus;
    private boolean hasStream;
    /* access modifiers changed from: private */
    public HostnameVerifier hostnameVerifier;
    private final o0OOO0o inUseState;
    /* access modifiers changed from: private */
    public final int initialWindowSize;
    /* access modifiers changed from: private */
    public SJowARcXwM keepAliveManager;
    private long keepAliveTimeNanos;
    private long keepAliveTimeoutNanos;
    private boolean keepAliveWithoutCalls;
    /* access modifiers changed from: private */
    public C9684o000Ooo listener;
    /* access modifiers changed from: private */
    public final Object lock;
    private final C7595OoooO0O logId;
    /* access modifiers changed from: private */
    public int maxConcurrentStreams;
    /* access modifiers changed from: private */
    public final int maxInboundMetadataSize;
    private final int maxMessageSize;
    private int nextStreamId;
    /* access modifiers changed from: private */
    public C7654OooOOo0 outboundFlow;
    private final Deque<OooO0OO> pendingStreams;
    /* access modifiers changed from: private */
    public C9731o0ooOoO ping;
    private final Random random = new Random();
    private final ScheduledExecutorService scheduler;
    /* access modifiers changed from: private */
    public C7589Oooo0o0 securityInfo;
    private final C9716o00O00oO serializingExecutor;
    /* access modifiers changed from: private */
    public Socket socket;
    /* access modifiers changed from: private */
    public final SocketFactory socketFactory;
    /* access modifiers changed from: private */
    public SSLSocketFactory sslSocketFactory;
    private boolean stopped;
    private final C5382OooOo stopwatchFactory;
    /* access modifiers changed from: private */
    public final Map<Integer, OooO0OO> streams;
    /* access modifiers changed from: private */
    public final Runnable tooManyPingsRunnable;
    private final C9724o00O0o00 transportTracer;
    private final boolean useGetForSafeMethods;
    private final String userAgent;
    /* access modifiers changed from: private */
    public final C9749OooO0o0 variant;

    static {
        EnumMap enumMap = new EnumMap(ErrorCode.class);
        ErrorCode errorCode = ErrorCode.NO_ERROR;
        C7622o0000oO o0000oo = C7622o0000oO.OyIbF7L6XB;
        enumMap.put(errorCode, o0000oo.OooO0OO("No error: A GRPC status of OK should have been sent"));
        enumMap.put(ErrorCode.PROTOCOL_ERROR, o0000oo.OooO0OO("Protocol error"));
        enumMap.put(ErrorCode.INTERNAL_ERROR, o0000oo.OooO0OO("Internal error"));
        enumMap.put(ErrorCode.FLOW_CONTROL_ERROR, o0000oo.OooO0OO("Flow control error"));
        enumMap.put(ErrorCode.STREAM_CLOSED, o0000oo.OooO0OO("Stream closed"));
        enumMap.put(ErrorCode.FRAME_TOO_LARGE, o0000oo.OooO0OO("Frame too large"));
        enumMap.put(ErrorCode.REFUSED_STREAM, C7622o0000oO.OooO00o.OooO0OO("Refused stream"));
        enumMap.put(ErrorCode.CANCEL, C7622o0000oO.Wja3o2vx62.OooO0OO(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED));
        enumMap.put(ErrorCode.COMPRESSION_ERROR, o0000oo.OooO0OO("Compression error"));
        enumMap.put(ErrorCode.CONNECT_ERROR, o0000oo.OooO0OO("Connect error"));
        enumMap.put(ErrorCode.ENHANCE_YOUR_CALM, C7622o0000oO.cWbN6pumKk.OooO0OO("Enhance your calm"));
        enumMap.put(ErrorCode.INADEQUATE_SECURITY, C7622o0000oO.BsUTWEAMAI.OooO0OO("Inadequate security"));
        ERROR_CODE_TO_STATUS = Collections.unmodifiableMap(enumMap);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.oOo000oo.OooO0o0] */
    public OooO0o(C7657SJowARcXwM sJowARcXwM, InetSocketAddress inetSocketAddress, String str, String str2, C7616eyd3OXAZgV eyd3oxazgv, HttpConnectProxiedSocketAddress httpConnectProxiedSocketAddress, Wja3o2vx62 wja3o2vx62) {
        C9725o00o0O o00o0o = oo000o.OooO0o;
        ? obj = new Object();
        Object obj2 = new Object();
        this.lock = obj2;
        this.streams = new HashMap();
        this.maxConcurrentStreams = 0;
        this.pendingStreams = new LinkedList();
        this.inUseState = new C7647OooO0Oo(this, 0);
        this.Wja3o2vx62 = 30000;
        C5505OooOOO0.OoooO0O(inetSocketAddress, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        this.address = inetSocketAddress;
        this.defaultAuthority = str;
        this.maxMessageSize = sJowARcXwM.o0000o0;
        this.initialWindowSize = sJowARcXwM.o0000o0O;
        Executor executor2 = sJowARcXwM.o0000OO0;
        C5505OooOOO0.OoooO0O(executor2, "executor");
        this.executor = executor2;
        this.serializingExecutor = new C9716o00O00oO(sJowARcXwM.o0000OO0);
        ScheduledExecutorService scheduledExecutorService = sJowARcXwM.o0000OO;
        C5505OooOOO0.OoooO0O(scheduledExecutorService, "scheduledExecutorService");
        this.scheduler = scheduledExecutorService;
        this.nextStreamId = 3;
        SocketFactory socketFactory2 = sJowARcXwM.o0000OOo;
        this.socketFactory = socketFactory2 == null ? SocketFactory.getDefault() : socketFactory2;
        this.sslSocketFactory = sJowARcXwM.o0000Oo0;
        this.hostnameVerifier = sJowARcXwM.o0000Oo;
        C7632HISPj7KHQ7 hISPj7KHQ7 = sJowARcXwM.o0000OoO;
        C5505OooOOO0.OoooO0O(hISPj7KHQ7, "connectionSpec");
        this.connectionSpec = hISPj7KHQ7;
        C5505OooOOO0.OoooO0O(o00o0o, "stopwatchFactory");
        this.stopwatchFactory = o00o0o;
        this.variant = obj;
        StringBuilder sb = new StringBuilder();
        if (str2 != null) {
            sb.append(str2);
            sb.append(' ');
        }
        sb.append("grpc-java-okhttp/1.62.2");
        this.userAgent = sb.toString();
        this.HISPj7KHQ7 = httpConnectProxiedSocketAddress;
        this.tooManyPingsRunnable = wja3o2vx62;
        this.maxInboundMetadataSize = sJowARcXwM.o0000o0o;
        C9724o00O0o00 HISPj7KHQ72 = sJowARcXwM.o0000OOO.HISPj7KHQ7();
        this.transportTracer = HISPj7KHQ72;
        this.logId = C7595OoooO0O.HISPj7KHQ7(OooO0o.class, inetSocketAddress.toString());
        C7551HISPj7KHQ7 hISPj7KHQ72 = new C7551HISPj7KHQ7(C7616eyd3OXAZgV.HISPj7KHQ7);
        hISPj7KHQ72.eyd3OXAZgV(o00O0O00.o0000OO, eyd3oxazgv);
        this.attributes = hISPj7KHQ72.HISPj7KHQ7();
        this.useGetForSafeMethods = sJowARcXwM.o0000o;
        synchronized (obj2) {
            HISPj7KHQ72.cWbN6pumKk(new C6668Wja3o2vx62(28));
        }
    }

    public static void OooOOOO(OooO0o oooO0o, ErrorCode errorCode, String str) {
        oooO0o.getClass();
        oooO0o.OoooO(0, errorCode, OoooOo0(errorCode).eyd3OXAZgV(str));
    }

    public static /* synthetic */ void OooOOo(OooO0o oooO0o, int i) {
        oooO0o.connectionUnacknowledgedBytesRead += i;
    }

    /* JADX WARNING: type inference failed for: r6v13, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:22|(2:23|24)|28|29|30|31|32) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:30:0x00f6 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.net.Socket OooOoOO(oOOO0O0O.oO00ooo0.OooO0o r5, java.net.InetSocketAddress r6, java.net.InetSocketAddress r7, java.lang.String r8, java.lang.String r9) {
        /*
            r5.getClass()
            java.lang.String r0 = "\r\n"
            java.lang.String r1 = "CONNECT "
            r2 = 0
            java.net.InetAddress r3 = r7.getAddress()     // Catch:{ IOException -> 0x001e }
            if (r3 == 0) goto L_0x0021
            javax.net.SocketFactory r3 = r5.socketFactory     // Catch:{ IOException -> 0x001e }
            java.net.InetAddress r4 = r7.getAddress()     // Catch:{ IOException -> 0x001e }
            int r7 = r7.getPort()     // Catch:{ IOException -> 0x001e }
            java.net.Socket r7 = r3.createSocket(r4, r7)     // Catch:{ IOException -> 0x001e }
        L_0x001c:
            r2 = r7
            goto L_0x0030
        L_0x001e:
            r5 = move-exception
            goto L_0x012d
        L_0x0021:
            javax.net.SocketFactory r3 = r5.socketFactory     // Catch:{ IOException -> 0x001e }
            java.lang.String r4 = r7.getHostName()     // Catch:{ IOException -> 0x001e }
            int r7 = r7.getPort()     // Catch:{ IOException -> 0x001e }
            java.net.Socket r7 = r3.createSocket(r4, r7)     // Catch:{ IOException -> 0x001e }
            goto L_0x001c
        L_0x0030:
            r7 = 1
            r2.setTcpNoDelay(r7)     // Catch:{ IOException -> 0x001e }
            int r7 = r5.Wja3o2vx62     // Catch:{ IOException -> 0x001e }
            r2.setSoTimeout(r7)     // Catch:{ IOException -> 0x001e }
            oOOO0O0O.oO0oooOO.Oooo000 r7 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo000(r2)     // Catch:{ IOException -> 0x001e }
            oOOO0O0O.oO0oooOO.OooOooO r3 = oOOO0O0O.o00O0O.SJowARcXwM.OooOoo0(r2)     // Catch:{ IOException -> 0x001e }
            oOOO0O0O.oO0oooOO.OooOoO r3 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0OO(r3)     // Catch:{ IOException -> 0x001e }
            oOOO0O0O.oOo000o0.eyd3OXAZgV r5 = r5.OooOooo(r6, r8, r9)     // Catch:{ IOException -> 0x001e }
            oOOO0O0O.oOo000o0.HISPj7KHQ7 r6 = r5.Wja3o2vx62()     // Catch:{ IOException -> 0x001e }
            java.util.Locale r8 = java.util.Locale.US     // Catch:{ IOException -> 0x001e }
            java.lang.String r8 = r6.Wja3o2vx62()     // Catch:{ IOException -> 0x001e }
            int r6 = r6.eyd3OXAZgV()     // Catch:{ IOException -> 0x001e }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x001e }
            r9.<init>(r1)     // Catch:{ IOException -> 0x001e }
            r9.append(r8)     // Catch:{ IOException -> 0x001e }
            java.lang.String r8 = ":"
            r9.append(r8)     // Catch:{ IOException -> 0x001e }
            r9.append(r6)     // Catch:{ IOException -> 0x001e }
            java.lang.String r6 = " HTTP/1.1"
            r9.append(r6)     // Catch:{ IOException -> 0x001e }
            java.lang.String r6 = r9.toString()     // Catch:{ IOException -> 0x001e }
            r3.OooOoO(r6)     // Catch:{ IOException -> 0x001e }
            r3.OooOoO(r0)     // Catch:{ IOException -> 0x001e }
            oOOO0O0O.oO00ooo.DxDJysLV5r r6 = r5.HISPj7KHQ7()     // Catch:{ IOException -> 0x001e }
            int r6 = r6.Wja3o2vx62()     // Catch:{ IOException -> 0x001e }
            r8 = 0
            r9 = r8
        L_0x0080:
            if (r9 >= r6) goto L_0x00a3
            oOOO0O0O.oO00ooo.DxDJysLV5r r1 = r5.HISPj7KHQ7()     // Catch:{ IOException -> 0x001e }
            java.lang.String r1 = r1.HISPj7KHQ7(r9)     // Catch:{ IOException -> 0x001e }
            r3.OooOoO(r1)     // Catch:{ IOException -> 0x001e }
            java.lang.String r1 = ": "
            r3.OooOoO(r1)     // Catch:{ IOException -> 0x001e }
            oOOO0O0O.oO00ooo.DxDJysLV5r r1 = r5.HISPj7KHQ7()     // Catch:{ IOException -> 0x001e }
            java.lang.String r1 = r1.eyd3OXAZgV(r9)     // Catch:{ IOException -> 0x001e }
            r3.OooOoO(r1)     // Catch:{ IOException -> 0x001e }
            r3.OooOoO(r0)     // Catch:{ IOException -> 0x001e }
            int r9 = r9 + 1
            goto L_0x0080
        L_0x00a3:
            r3.OooOoO(r0)     // Catch:{ IOException -> 0x001e }
            r3.flush()     // Catch:{ IOException -> 0x001e }
            java.lang.String r5 = OoooO00(r7)     // Catch:{ IOException -> 0x001e }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r5 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB.HISPj7KHQ7(r5)     // Catch:{ IOException -> 0x001e }
        L_0x00b1:
            java.lang.String r6 = OoooO00(r7)     // Catch:{ IOException -> 0x001e }
            java.lang.String r9 = ""
            boolean r6 = r6.equals(r9)     // Catch:{ IOException -> 0x001e }
            if (r6 != 0) goto L_0x00be
            goto L_0x00b1
        L_0x00be:
            r6 = 200(0xc8, float:2.8E-43)
            int r9 = r5.o0000OO
            if (r9 < r6) goto L_0x00cc
            r6 = 300(0x12c, float:4.2E-43)
            if (r9 >= r6) goto L_0x00cc
            r2.setSoTimeout(r8)     // Catch:{ IOException -> 0x001e }
            return r2
        L_0x00cc:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r6 = new oOOO0O0O.oO0oooOO.OyIbF7L6XB     // Catch:{ IOException -> 0x001e }
            r6.<init>()     // Catch:{ IOException -> 0x001e }
            r2.shutdownOutput()     // Catch:{ IOException -> 0x00da }
            r0 = 1024(0x400, double:5.06E-321)
            r7.read(r6, r0)     // Catch:{ IOException -> 0x00da }
            goto L_0x00f3
        L_0x00da:
            r7 = move-exception
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x001e }
            r8.<init>()     // Catch:{ IOException -> 0x001e }
            java.lang.String r0 = "Unable to read body: "
            r8.append(r0)     // Catch:{ IOException -> 0x001e }
            java.lang.String r7 = r7.toString()     // Catch:{ IOException -> 0x001e }
            r8.append(r7)     // Catch:{ IOException -> 0x001e }
            java.lang.String r7 = r8.toString()     // Catch:{ IOException -> 0x001e }
            r6.o0000OOo(r7)     // Catch:{ IOException -> 0x001e }
        L_0x00f3:
            r2.close()     // Catch:{ IOException -> 0x00f6 }
        L_0x00f6:
            java.util.Locale r7 = java.util.Locale.US     // Catch:{ IOException -> 0x001e }
            java.lang.Object r5 = r5.o0000OOo     // Catch:{ IOException -> 0x001e }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ IOException -> 0x001e }
            java.lang.String r6 = r6.Oooo0o0()     // Catch:{ IOException -> 0x001e }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x001e }
            r7.<init>()     // Catch:{ IOException -> 0x001e }
            java.lang.String r8 = "Response returned from proxy was not successful (expected 2xx, got "
            r7.append(r8)     // Catch:{ IOException -> 0x001e }
            r7.append(r9)     // Catch:{ IOException -> 0x001e }
            java.lang.String r8 = " "
            r7.append(r8)     // Catch:{ IOException -> 0x001e }
            r7.append(r5)     // Catch:{ IOException -> 0x001e }
            java.lang.String r5 = "). Response body:\n"
            r7.append(r5)     // Catch:{ IOException -> 0x001e }
            r7.append(r6)     // Catch:{ IOException -> 0x001e }
            java.lang.String r5 = r7.toString()     // Catch:{ IOException -> 0x001e }
            oOOO0O0O.oO00ooOo.o0000oO r6 = oOOO0O0O.oO00ooOo.C7622o0000oO.OooO00o     // Catch:{ IOException -> 0x001e }
            oOOO0O0O.oO00ooOo.o0000oO r5 = r6.OooO0OO(r5)     // Catch:{ IOException -> 0x001e }
            io.grpc.StatusException r6 = new io.grpc.StatusException     // Catch:{ IOException -> 0x001e }
            r6.<init>(r5)     // Catch:{ IOException -> 0x001e }
            throw r6     // Catch:{ IOException -> 0x001e }
        L_0x012d:
            if (r2 == 0) goto L_0x0132
            oOOO0O0O.oOo0000O.oo000o.eyd3OXAZgV(r2)
        L_0x0132:
            oOOO0O0O.oO00ooOo.o0000oO r6 = oOOO0O0O.oO00ooOo.C7622o0000oO.OooO00o
            java.lang.String r7 = "Failed trying to connect with proxy"
            oOOO0O0O.oO00ooOo.o0000oO r6 = r6.OooO0OO(r7)
            oOOO0O0O.oO00ooOo.o0000oO r5 = r6.OooO0O0(r5)
            io.grpc.StatusException r6 = new io.grpc.StatusException
            r6.<init>(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooo0.OooO0o.OooOoOO(oOOO0O0O.oO00ooo0.OooO0o, java.net.InetSocketAddress, java.net.InetSocketAddress, java.lang.String, java.lang.String):java.net.Socket");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public static String OoooO00(Oooo000 oooo000) {
        ? obj = new Object();
        while (oooo000.read(obj, 1) != -1) {
            if (obj.OooO0O0(obj.o000oOoO() - 1) == 10) {
                return obj.OooOo0(Long.MAX_VALUE);
            }
        }
        throw new EOFException("\\n not found: " + obj.o0ooOOo().hex());
    }

    public static C7622o0000oO OoooOo0(ErrorCode errorCode) {
        C7622o0000oO o0000oo = ERROR_CODE_TO_STATUS.get(errorCode);
        if (o0000oo != null) {
            return o0000oo;
        }
        C7622o0000oO o0000oo2 = C7622o0000oO.eyd3OXAZgV;
        return o0000oo2.OooO0OO("Unknown http2 error code: " + errorCode.httpCode);
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    public final void BsUTWEAMAI(C7622o0000oO o0000oo) {
        DxDJysLV5r(o0000oo);
        synchronized (this.lock) {
            try {
                Iterator<Map.Entry<Integer, OooO0OO>> it2 = this.streams.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry next = it2.next();
                    it2.remove();
                    ((OooO0OO) next.getValue()).OooOoo0().OooOo00(o0000oo, new Object(), false);
                    Oooo0oo((OooO0OO) next.getValue());
                }
                for (OooO0OO next2 : this.pendingStreams) {
                    next2.OooOoo0().OooOOoo(o0000oo, ClientStreamListener$RpcProgress.MISCARRIED, true, new Object());
                    Oooo0oo(next2);
                }
                this.pendingStreams.clear();
                OoooOOO();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void DxDJysLV5r(C7622o0000oO o0000oo) {
        synchronized (this.lock) {
            try {
                if (this.goAwayStatus == null) {
                    this.goAwayStatus = o0000oo;
                    this.listener.OooO0oO(o0000oo);
                    OoooOOO();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0052, code lost:
        r1.HISPj7KHQ7(r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0055, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.oOo0000O.C9653o00000oO r9, java.util.concurrent.Executor r10) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.lock
            monitor-enter(r0)
            io.grpc.okhttp.HISPj7KHQ7 r1 = r8.frameWriter     // Catch:{ all -> 0x001c }
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x000b
            r1 = r2
            goto L_0x000c
        L_0x000b:
            r1 = r3
        L_0x000c:
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooOo0(r1)     // Catch:{ all -> 0x001c }
            boolean r1 = r8.stopped     // Catch:{ all -> 0x001c }
            if (r1 == 0) goto L_0x001e
            io.grpc.StatusException r1 = r8.Oooo0OO()     // Catch:{ all -> 0x001c }
            oOOO0O0O.oOo0000O.C9731o0ooOoO.DxDJysLV5r(r9, r10, r1)     // Catch:{ all -> 0x001c }
            monitor-exit(r0)     // Catch:{ all -> 0x001c }
            return
        L_0x001c:
            r9 = move-exception
            goto L_0x0056
        L_0x001e:
            oOOO0O0O.oOo0000O.o0ooOoO r1 = r8.ping     // Catch:{ all -> 0x001c }
            if (r1 == 0) goto L_0x0026
            r4 = 0
            r2 = r3
            goto L_0x0044
        L_0x0026:
            java.util.Random r1 = r8.random     // Catch:{ all -> 0x001c }
            long r4 = r1.nextLong()     // Catch:{ all -> 0x001c }
            oOOO0O0O.o0Ooo0oO.OooOo r1 = r8.stopwatchFactory     // Catch:{ all -> 0x001c }
            java.lang.Object r1 = r1.get()     // Catch:{ all -> 0x001c }
            oOOO0O0O.o0Ooo0oO.OooOo0o r1 = (oOOO0O0O.o0Ooo0oO.C5386OooOo0o) r1     // Catch:{ all -> 0x001c }
            r1.eyd3OXAZgV()     // Catch:{ all -> 0x001c }
            oOOO0O0O.oOo0000O.o0ooOoO r6 = new oOOO0O0O.oOo0000O.o0ooOoO     // Catch:{ all -> 0x001c }
            r6.<init>(r4, r1)     // Catch:{ all -> 0x001c }
            r8.ping = r6     // Catch:{ all -> 0x001c }
            oOOO0O0O.oOo0000O.o00O0o00 r1 = r8.transportTracer     // Catch:{ all -> 0x001c }
            r1.Wja3o2vx62()     // Catch:{ all -> 0x001c }
            r1 = r6
        L_0x0044:
            if (r2 == 0) goto L_0x0051
            io.grpc.okhttp.HISPj7KHQ7 r2 = r8.frameWriter     // Catch:{ all -> 0x001c }
            r6 = 32
            long r6 = r4 >>> r6
            int r6 = (int) r6     // Catch:{ all -> 0x001c }
            int r4 = (int) r4     // Catch:{ all -> 0x001c }
            r2.ping(r3, r6, r4)     // Catch:{ all -> 0x001c }
        L_0x0051:
            monitor-exit(r0)     // Catch:{ all -> 0x001c }
            r1.HISPj7KHQ7(r9, r10)
            return
        L_0x0056:
            monitor-exit(r0)     // Catch:{ all -> 0x001c }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooo0.OooO0o.HISPj7KHQ7(oOOO0O0O.oOo0000O.o00000oO, java.util.concurrent.Executor):void");
    }

    /* JADX WARNING: type inference failed for: r8v14, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v30, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0206, code lost:
        throw new java.lang.AssertionError();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0094, code lost:
        r3 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00ae, code lost:
        r3 = 16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0115, code lost:
        if ((r7 - r11) != 0) goto L_0x0118;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0178, code lost:
        if (r15 == r3) goto L_0x018d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x017b, code lost:
        if (r9 != -1) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x017e, code lost:
        r6 = r15 - r9;
        java.lang.System.arraycopy(r13, r9, r13, 16 - r6, r6);
        r3 = 0;
        java.util.Arrays.fill(r13, r9, (16 - r15) + r9, (byte) 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x018d, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:?, code lost:
        r6 = java.net.InetAddress.getByAddress(r13);
     */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x0240  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x02f3  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0197  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oOo000o0.eyd3OXAZgV OooOooo(java.net.InetSocketAddress r20, java.lang.String r21, java.lang.String r22) {
        /*
            r19 = this;
            r0 = r21
            r1 = r22
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB
            r2.<init>()
            r3 = -1
            r2.o0000OO = r3
            java.lang.String r4 = "https"
            r2.o0000OOO = r4
            java.lang.String r4 = r20.getHostName()
            java.lang.String r5 = "host == null"
            if (r4 == 0) goto L_0x0301
            int r6 = r4.length()
            r7 = 0
            r8 = r7
        L_0x001e:
            if (r8 >= r6) goto L_0x006b
            char r9 = r4.charAt(r8)
            r10 = 37
            if (r9 == r10) goto L_0x002b
            int r8 = r8 + 1
            goto L_0x001e
        L_0x002b:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r9 = new oOOO0O0O.oO0oooOO.OyIbF7L6XB
            r9.<init>()
            r9.o0000OOO(r7, r8, r4)
        L_0x0033:
            if (r8 >= r6) goto L_0x0066
            int r11 = r4.codePointAt(r8)
            if (r11 != r10) goto L_0x005d
            int r12 = r8 + 2
            if (r12 >= r6) goto L_0x005d
            int r13 = r8 + 1
            char r13 = r4.charAt(r13)
            int r13 = oOOO0O0O.oOo000o0.C9743HISPj7KHQ7.HISPj7KHQ7(r13)
            char r14 = r4.charAt(r12)
            int r14 = oOOO0O0O.oOo000o0.C9743HISPj7KHQ7.HISPj7KHQ7(r14)
            if (r13 == r3) goto L_0x005d
            if (r14 == r3) goto L_0x005d
            int r8 = r13 << 4
            int r8 = r8 + r14
            r9.o00000o0(r8)
            r8 = r12
            goto L_0x0060
        L_0x005d:
            r9.o0000Oo0(r11)
        L_0x0060:
            int r11 = java.lang.Character.charCount(r11)
            int r8 = r8 + r11
            goto L_0x0033
        L_0x0066:
            java.lang.String r6 = r9.Oooo0o0()
            goto L_0x006f
        L_0x006b:
            java.lang.String r6 = r4.substring(r7, r6)
        L_0x006f:
            java.lang.String r8 = "["
            boolean r8 = r6.startsWith(r8)
            java.lang.String r10 = ":"
            if (r8 == 0) goto L_0x0207
            java.lang.String r8 = "]"
            boolean r8 = r6.endsWith(r8)
            if (r8 == 0) goto L_0x0207
            int r8 = r6.length()
            r11 = 1
            int r8 = r8 - r11
            r12 = 16
            byte[] r13 = new byte[r12]
            r9 = r3
            r16 = r9
            r15 = r7
            r14 = r11
        L_0x0090:
            if (r14 >= r8) goto L_0x0175
            if (r15 != r12) goto L_0x0098
        L_0x0094:
            r3 = r7
        L_0x0095:
            r6 = 0
            goto L_0x0192
        L_0x0098:
            int r11 = r14 + 2
            r12 = 2
            if (r11 > r8) goto L_0x00b7
            java.lang.String r3 = "::"
            boolean r3 = r6.regionMatches(r14, r3, r7, r12)
            if (r3 == 0) goto L_0x00b7
            r3 = -1
            if (r9 == r3) goto L_0x00a9
            goto L_0x0094
        L_0x00a9:
            int r15 = r15 + 2
            if (r11 != r8) goto L_0x00b2
            r9 = r15
        L_0x00ae:
            r3 = 16
            goto L_0x0178
        L_0x00b2:
            r14 = r11
            r9 = r15
        L_0x00b4:
            r3 = 1
            goto L_0x0138
        L_0x00b7:
            if (r15 == 0) goto L_0x0134
            r3 = 1
            boolean r11 = r6.regionMatches(r14, r10, r7, r3)
            if (r11 == 0) goto L_0x00c4
            int r14 = r14 + 1
            goto L_0x0138
        L_0x00c4:
            java.lang.String r11 = "."
            boolean r3 = r6.regionMatches(r14, r11, r7, r3)
            if (r3 == 0) goto L_0x0094
            int r3 = r15 + -2
            r12 = r3
            r11 = r16
        L_0x00d1:
            if (r11 >= r8) goto L_0x0125
            r14 = 16
            if (r12 != r14) goto L_0x00d8
            goto L_0x012b
        L_0x00d8:
            if (r12 == r3) goto L_0x00e5
            char r14 = r6.charAt(r11)
            r7 = 46
            if (r14 == r7) goto L_0x00e3
            goto L_0x012b
        L_0x00e3:
            int r11 = r11 + 1
        L_0x00e5:
            r7 = r11
            r14 = 0
        L_0x00e7:
            r17 = r3
            if (r7 >= r8) goto L_0x0111
            char r3 = r6.charAt(r7)
            r18 = r9
            r9 = 48
            if (r3 < r9) goto L_0x0113
            r9 = 57
            if (r3 <= r9) goto L_0x00fa
            goto L_0x0113
        L_0x00fa:
            if (r14 != 0) goto L_0x00ff
            if (r11 == r7) goto L_0x00ff
            goto L_0x012b
        L_0x00ff:
            int r14 = r14 * 10
            int r14 = r14 + r3
            r3 = 48
            int r14 = r14 - r3
            r3 = 255(0xff, float:3.57E-43)
            if (r14 <= r3) goto L_0x010a
            goto L_0x012b
        L_0x010a:
            int r7 = r7 + 1
            r3 = r17
            r9 = r18
            goto L_0x00e7
        L_0x0111:
            r18 = r9
        L_0x0113:
            int r3 = r7 - r11
            if (r3 != 0) goto L_0x0118
            goto L_0x012b
        L_0x0118:
            int r3 = r12 + 1
            byte r9 = (byte) r14
            r13[r12] = r9
            r12 = r3
            r11 = r7
            r3 = r17
            r9 = r18
            r7 = 0
            goto L_0x00d1
        L_0x0125:
            r18 = r9
            int r3 = r15 + 2
            if (r12 == r3) goto L_0x012e
        L_0x012b:
            r3 = 0
            goto L_0x0095
        L_0x012e:
            int r15 = r15 + 2
            r9 = r18
            goto L_0x00ae
        L_0x0134:
            r18 = r9
            goto L_0x00b4
        L_0x0138:
            r7 = r14
            r11 = 0
        L_0x013a:
            if (r7 >= r8) goto L_0x0150
            char r17 = r6.charAt(r7)
            int r3 = oOOO0O0O.oOo000o0.C9743HISPj7KHQ7.HISPj7KHQ7(r17)
            r12 = -1
            if (r3 != r12) goto L_0x0148
            goto L_0x0150
        L_0x0148:
            int r11 = r11 << 4
            int r11 = r11 + r3
            int r7 = r7 + 1
            r3 = 1
            r12 = 2
            goto L_0x013a
        L_0x0150:
            int r3 = r7 - r14
            if (r3 == 0) goto L_0x012b
            r12 = 4
            if (r3 <= r12) goto L_0x0158
            goto L_0x012b
        L_0x0158:
            int r3 = r15 + 1
            int r12 = r11 >>> 8
            r18 = r7
            r7 = 255(0xff, float:3.57E-43)
            r7 = r7 & r12
            byte r7 = (byte) r7
            r13[r15] = r7
            r7 = 2
            int r15 = r15 + r7
            r7 = r11 & 255(0xff, float:3.57E-43)
            byte r7 = (byte) r7
            r13[r3] = r7
            r16 = r14
            r14 = r18
            r3 = -1
            r7 = 0
            r12 = 16
            goto L_0x0090
        L_0x0175:
            r18 = r9
            r3 = r12
        L_0x0178:
            if (r15 == r3) goto L_0x018d
            r6 = -1
            if (r9 != r6) goto L_0x017e
            goto L_0x012b
        L_0x017e:
            int r6 = r15 - r9
            int r7 = 16 - r6
            java.lang.System.arraycopy(r13, r9, r13, r7, r6)
            int r12 = 16 - r15
            int r12 = r12 + r9
            r3 = 0
            java.util.Arrays.fill(r13, r9, r12, r3)
            goto L_0x018e
        L_0x018d:
            r3 = 0
        L_0x018e:
            java.net.InetAddress r6 = java.net.InetAddress.getByAddress(r13)     // Catch:{ UnknownHostException -> 0x0201 }
        L_0x0192:
            if (r6 != 0) goto L_0x0197
        L_0x0194:
            r9 = 0
            goto L_0x023e
        L_0x0197:
            byte[] r6 = r6.getAddress()
            int r7 = r6.length
            r8 = 16
            if (r7 != r8) goto L_0x01fb
            r9 = r3
            r11 = r9
            r7 = -1
        L_0x01a3:
            int r12 = r6.length
            if (r9 >= r12) goto L_0x01c3
            r12 = r9
        L_0x01a7:
            if (r12 >= r8) goto L_0x01b8
            byte r8 = r6[r12]
            if (r8 != 0) goto L_0x01b8
            int r8 = r12 + 1
            byte r8 = r6[r8]
            if (r8 != 0) goto L_0x01b8
            int r12 = r12 + 2
            r8 = 16
            goto L_0x01a7
        L_0x01b8:
            int r8 = r12 - r9
            if (r8 <= r11) goto L_0x01be
            r11 = r8
            r7 = r9
        L_0x01be:
            int r9 = r12 + 2
            r8 = 16
            goto L_0x01a3
        L_0x01c3:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r8 = new oOOO0O0O.oO0oooOO.OyIbF7L6XB
            r8.<init>()
        L_0x01c8:
            int r9 = r6.length
            if (r3 >= r9) goto L_0x01f6
            r9 = 58
            if (r3 != r7) goto L_0x01db
            r8.o00000o0(r9)
            int r3 = r3 + r11
            r12 = 16
            if (r3 != r12) goto L_0x01c8
            r8.o00000o0(r9)
            goto L_0x01c8
        L_0x01db:
            r12 = 16
            if (r3 <= 0) goto L_0x01e2
            r8.o00000o0(r9)
        L_0x01e2:
            byte r9 = r6[r3]
            r13 = 255(0xff, float:3.57E-43)
            r9 = r9 & r13
            int r9 = r9 << 8
            int r14 = r3 + 1
            byte r14 = r6[r14]
            r14 = r14 & r13
            r9 = r9 | r14
            long r14 = (long) r9
            r8.o0000O0(r14)
            int r3 = r3 + 2
            goto L_0x01c8
        L_0x01f6:
            java.lang.String r9 = r8.Oooo0o0()
            goto L_0x023e
        L_0x01fb:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        L_0x0201:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        L_0x0207:
            r3 = r7
            java.lang.String r6 = java.net.IDN.toASCII(r6)     // Catch:{ IllegalArgumentException -> 0x0194 }
            java.util.Locale r7 = java.util.Locale.US     // Catch:{ IllegalArgumentException -> 0x0194 }
            java.lang.String r6 = r6.toLowerCase(r7)     // Catch:{ IllegalArgumentException -> 0x0194 }
            boolean r7 = r6.isEmpty()     // Catch:{ IllegalArgumentException -> 0x0194 }
            if (r7 == 0) goto L_0x021a
            goto L_0x0194
        L_0x021a:
            r7 = r3
        L_0x021b:
            int r3 = r6.length()     // Catch:{ IllegalArgumentException -> 0x0194 }
            if (r7 >= r3) goto L_0x023d
            char r3 = r6.charAt(r7)     // Catch:{ IllegalArgumentException -> 0x0194 }
            r8 = 31
            if (r3 <= r8) goto L_0x0194
            r8 = 127(0x7f, float:1.78E-43)
            if (r3 < r8) goto L_0x022f
            goto L_0x0194
        L_0x022f:
            java.lang.String r8 = " #%/:?@[\\]"
            int r3 = r8.indexOf(r3)     // Catch:{ IllegalArgumentException -> 0x0194 }
            r8 = -1
            if (r3 == r8) goto L_0x023a
            goto L_0x0194
        L_0x023a:
            int r7 = r7 + 1
            goto L_0x021b
        L_0x023d:
            r9 = r6
        L_0x023e:
            if (r9 == 0) goto L_0x02f3
            r2.o0000OOo = r9
            int r3 = r20.getPort()
            if (r3 <= 0) goto L_0x02e5
            r4 = 65535(0xffff, float:9.1834E-41)
            if (r3 > r4) goto L_0x02e5
            r2.o0000OO = r3
            java.lang.Object r3 = r2.o0000OOO
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L_0x02db
            java.lang.Object r3 = r2.o0000OOo
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L_0x02d3
            oOOO0O0O.oOo000o0.HISPj7KHQ7 r3 = new oOOO0O0O.oOo000o0.HISPj7KHQ7
            r3.<init>(r2)
            oOOO0O0O.oOo000o0.Wja3o2vx62 r2 = new oOOO0O0O.oOo000o0.Wja3o2vx62
            r2.<init>()
            r2.BsUTWEAMAI(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r3.Wja3o2vx62()
            r4.append(r5)
            r4.append(r10)
            int r3 = r3.eyd3OXAZgV()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "Host"
            r2.DxDJysLV5r(r4, r3)
            java.lang.String r3 = "User-Agent"
            r6 = r19
            java.lang.String r4 = r6.userAgent
            r2.DxDJysLV5r(r3, r4)
            if (r0 == 0) goto L_0x02ce
            if (r1 == 0) goto L_0x02ce
            java.lang.String r3 = "Basic "
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ UnsupportedEncodingException -> 0x02c8 }
            r4.<init>()     // Catch:{ UnsupportedEncodingException -> 0x02c8 }
            r4.append(r0)     // Catch:{ UnsupportedEncodingException -> 0x02c8 }
            r4.append(r10)     // Catch:{ UnsupportedEncodingException -> 0x02c8 }
            r4.append(r1)     // Catch:{ UnsupportedEncodingException -> 0x02c8 }
            java.lang.String r0 = r4.toString()     // Catch:{ UnsupportedEncodingException -> 0x02c8 }
            java.lang.String r1 = "ISO-8859-1"
            byte[] r0 = r0.getBytes(r1)     // Catch:{ UnsupportedEncodingException -> 0x02c8 }
            okio.ByteString r0 = okio.ByteString.of((byte[]) r0)     // Catch:{ UnsupportedEncodingException -> 0x02c8 }
            java.lang.String r0 = r0.base64()     // Catch:{ UnsupportedEncodingException -> 0x02c8 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ UnsupportedEncodingException -> 0x02c8 }
            r1.<init>(r3)     // Catch:{ UnsupportedEncodingException -> 0x02c8 }
            r1.append(r0)     // Catch:{ UnsupportedEncodingException -> 0x02c8 }
            java.lang.String r0 = r1.toString()     // Catch:{ UnsupportedEncodingException -> 0x02c8 }
            java.lang.String r1 = "Proxy-Authorization"
            r2.DxDJysLV5r(r1, r0)
            goto L_0x02ce
        L_0x02c8:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        L_0x02ce:
            oOOO0O0O.oOo000o0.eyd3OXAZgV r0 = r2.eyd3OXAZgV()
            return r0
        L_0x02d3:
            r6 = r19
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r5)
            throw r0
        L_0x02db:
            r6 = r19
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "scheme == null"
            r0.<init>(r1)
            throw r0
        L_0x02e5:
            r6 = r19
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "unexpected port: "
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r3, r1)
            r0.<init>(r1)
            throw r0
        L_0x02f3:
            r6 = r19
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "unexpected host: "
            java.lang.String r1 = r1.concat(r4)
            r0.<init>(r1)
            throw r0
        L_0x0301:
            r6 = r19
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooo0.OooO0o.OooOooo(java.net.InetSocketAddress, java.lang.String, java.lang.String):oOOO0O0O.oOo000o0.eyd3OXAZgV");
    }

    public final void Oooo(Exception exc) {
        OoooO(0, ErrorCode.INTERNAL_ERROR, C7622o0000oO.OooO00o.OooO0O0(exc));
    }

    public final String Oooo0() {
        URI Wja3o2vx622 = oo000o.Wja3o2vx62(this.defaultAuthority);
        return Wja3o2vx622.getHost() != null ? Wja3o2vx622.getHost() : this.defaultAuthority;
    }

    public final void Oooo000(long j, long j2, boolean z) {
        this.enableKeepAlive = true;
        this.keepAliveTimeNanos = j;
        this.keepAliveTimeoutNanos = j2;
        this.keepAliveWithoutCalls = z;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: oOOO0O0O.oO00ooOo.o0OO00O} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: oOOO0O0O.oO00ooOo.o0OO00O} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: oOOO0O0O.oO00ooOo.o0OO00O} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo00O(int r4, oOOO0O0O.oO00ooOo.C7622o0000oO r5, io.grpc.internal.ClientStreamListener$RpcProgress r6, boolean r7, io.grpc.okhttp.internal.framed.ErrorCode r8, oOOO0O0O.oO00ooOo.o0OO00O r9) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.lock
            monitor-enter(r0)
            java.util.Map<java.lang.Integer, oOOO0O0O.oO00ooo0.OooO0OO> r1 = r3.streams     // Catch:{ all -> 0x001b }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x001b }
            java.lang.Object r1 = r1.remove(r2)     // Catch:{ all -> 0x001b }
            oOOO0O0O.oO00ooo0.OooO0OO r1 = (oOOO0O0O.oO00ooo0.OooO0OO) r1     // Catch:{ all -> 0x001b }
            if (r1 == 0) goto L_0x003a
            if (r8 == 0) goto L_0x001d
            io.grpc.okhttp.HISPj7KHQ7 r8 = r3.frameWriter     // Catch:{ all -> 0x001b }
            io.grpc.okhttp.internal.framed.ErrorCode r2 = io.grpc.okhttp.internal.framed.ErrorCode.CANCEL     // Catch:{ all -> 0x001b }
            r8.o0000oo(r4, r2)     // Catch:{ all -> 0x001b }
            goto L_0x001d
        L_0x001b:
            r4 = move-exception
            goto L_0x003c
        L_0x001d:
            if (r5 == 0) goto L_0x002e
            oOOO0O0O.oO00ooo0.OooO0O0 r4 = r1.OooOoo0()     // Catch:{ all -> 0x001b }
            if (r9 == 0) goto L_0x0026
            goto L_0x002b
        L_0x0026:
            oOOO0O0O.oO00ooOo.o0OO00O r9 = new oOOO0O0O.oO00ooOo.o0OO00O     // Catch:{ all -> 0x001b }
            r9.<init>()     // Catch:{ all -> 0x001b }
        L_0x002b:
            r4.OooOOoo(r5, r6, r7, r9)     // Catch:{ all -> 0x001b }
        L_0x002e:
            boolean r4 = r3.OoooOO0()     // Catch:{ all -> 0x001b }
            if (r4 != 0) goto L_0x003a
            r3.OoooOOO()     // Catch:{ all -> 0x001b }
            r3.Oooo0oo(r1)     // Catch:{ all -> 0x001b }
        L_0x003a:
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            return
        L_0x003c:
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooo0.OooO0o.Oooo00O(int, oOOO0O0O.oO00ooOo.o0000oO, io.grpc.internal.ClientStreamListener$RpcProgress, boolean, io.grpc.okhttp.internal.framed.ErrorCode, oOOO0O0O.oO00ooOo.o0OO00O):void");
    }

    public final OooOOOO[] Oooo00o() {
        OooOOOO[] oooOOOOArr;
        synchronized (this.lock) {
            try {
                oooOOOOArr = new OooOOOO[this.streams.size()];
                int i = 0;
                for (OooO0OO OooOoo0 : this.streams.values()) {
                    oooOOOOArr[i] = OooOoo0.OooOoo0().OooOooO();
                    i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooOOOOArr;
    }

    public final int Oooo0O0() {
        URI Wja3o2vx622 = oo000o.Wja3o2vx62(this.defaultAuthority);
        return Wja3o2vx622.getPort() != -1 ? Wja3o2vx622.getPort() : this.address.getPort();
    }

    public final StatusException Oooo0OO() {
        synchronized (this.lock) {
            try {
                C7622o0000oO o0000oo = this.goAwayStatus;
                if (o0000oo != null) {
                    StatusException statusException = new StatusException(o0000oo);
                    return statusException;
                }
                StatusException statusException2 = new StatusException(C7622o0000oO.OooO00o.OooO0OO("Connection closed"));
                return statusException2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean Oooo0o() {
        return this.sslSocketFactory == null;
    }

    public final OooO0OO Oooo0o0(int i) {
        OooO0OO oooO0OO;
        synchronized (this.lock) {
            oooO0OO = this.streams.get(Integer.valueOf(i));
        }
        return oooO0OO;
    }

    public final boolean Oooo0oO(int i) {
        boolean z;
        synchronized (this.lock) {
            if (i < this.nextStreamId) {
                z = true;
                if ((i & 1) == 1) {
                }
            }
            z = false;
        }
        return z;
    }

    public final void Oooo0oo(OooO0OO oooO0OO) {
        if (this.hasStream && this.pendingStreams.isEmpty() && this.streams.isEmpty()) {
            this.hasStream = false;
            SJowARcXwM sJowARcXwM = this.keepAliveManager;
            if (sJowARcXwM != null) {
                sJowARcXwM.OooO0o0();
            }
        }
        if (oooO0OO.OooOOOo()) {
            this.inUseState.BsUTWEAMAI(oooO0OO, false);
        }
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    /* JADX WARNING: type inference failed for: r6v0, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    public final void OoooO(int i, ErrorCode errorCode, C7622o0000oO o0000oo) {
        synchronized (this.lock) {
            try {
                if (this.goAwayStatus == null) {
                    this.goAwayStatus = o0000oo;
                    this.listener.OooO0oO(o0000oo);
                }
                if (errorCode != null && !this.goAwaySent) {
                    this.goAwaySent = true;
                    this.frameWriter.Ooooooo(errorCode, new byte[0]);
                }
                Iterator<Map.Entry<Integer, OooO0OO>> it2 = this.streams.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry next = it2.next();
                    if (((Integer) next.getKey()).intValue() > i) {
                        it2.remove();
                        ((OooO0OO) next.getValue()).OooOoo0().OooOOoo(o0000oo, ClientStreamListener$RpcProgress.REFUSED, false, new Object());
                        Oooo0oo((OooO0OO) next.getValue());
                    }
                }
                for (OooO0OO next2 : this.pendingStreams) {
                    next2.OooOoo0().OooOOoo(o0000oo, ClientStreamListener$RpcProgress.MISCARRIED, true, new Object());
                    Oooo0oo(next2);
                }
                this.pendingStreams.clear();
                OoooOOO();
            } finally {
            }
        }
    }

    public final void OoooO0(OooO0OO oooO0OO) {
        this.pendingStreams.remove(oooO0OO);
        Oooo0oo(oooO0OO);
    }

    public final void OoooO0O() {
        synchronized (this.lock) {
            try {
                this.frameWriter.connectionPreface();
                C9748OooO0Oo oooO0Oo = new C9748OooO0Oo();
                oooO0Oo.BsUTWEAMAI(7, this.initialWindowSize);
                this.frameWriter.Oooo0oo(oooO0Oo);
                int i = this.initialWindowSize;
                if (i > 65535) {
                    this.frameWriter.windowUpdate(0, (long) (i - Settings.DEFAULT_INITIAL_WINDOW_SIZE));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean OoooOO0() {
        boolean z = false;
        while (!this.pendingStreams.isEmpty() && this.streams.size() < this.maxConcurrentStreams) {
            o000oOoO(this.pendingStreams.poll());
            z = true;
        }
        return z;
    }

    public final void OoooOOO() {
        if (this.goAwayStatus != null && this.streams.isEmpty() && this.pendingStreams.isEmpty() && !this.stopped) {
            this.stopped = true;
            SJowARcXwM sJowARcXwM = this.keepAliveManager;
            if (sJowARcXwM != null) {
                sJowARcXwM.OooO0oO();
            }
            C9731o0ooOoO o0ooooo = this.ping;
            if (o0ooooo != null) {
                o0ooooo.eyd3OXAZgV(Oooo0OO());
                this.ping = null;
            }
            if (!this.goAwaySent) {
                this.goAwaySent = true;
                this.frameWriter.Ooooooo(ErrorCode.NO_ERROR, new byte[0]);
            }
            this.frameWriter.close();
        }
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    public final void OoooOOo(OooO0OO oooO0OO) {
        if (this.goAwayStatus != null) {
            oooO0OO.OooOoo0().OooOOoo(this.goAwayStatus, ClientStreamListener$RpcProgress.MISCARRIED, true, new Object());
        } else if (this.streams.size() >= this.maxConcurrentStreams) {
            this.pendingStreams.add(oooO0OO);
            if (!this.hasStream) {
                this.hasStream = true;
                SJowARcXwM sJowARcXwM = this.keepAliveManager;
                if (sJowARcXwM != null) {
                    sJowARcXwM.OooO0Oo();
                }
            }
            if (oooO0OO.OooOOOo()) {
                this.inUseState.BsUTWEAMAI(oooO0OO, true);
            }
        } else {
            o000oOoO(oooO0OO);
        }
    }

    public final C9619OooOooO R7N8DF4OVS(o000OOo o000ooo, o0OO00O o0oo00o, C7611OyIbF7L6XB oyIbF7L6XB, C7562OooOO0O[] oooOO0OArr) {
        Object obj;
        o0OO00O o0oo00o2 = o0oo00o;
        C7562OooOO0O[] oooOO0OArr2 = oooOO0OArr;
        C5505OooOOO0.OoooO0O(o000ooo, "method");
        C5505OooOOO0.OoooO0O(o0oo00o2, "headers");
        C7616eyd3OXAZgV eyd3oxazgv = this.attributes;
        o00O0OOO o00o0ooo = new o00O0OOO(oooOO0OArr2);
        for (C7562OooOO0O OooO0o0 : oooOO0OArr2) {
            OooO0o0.OooO0o0(eyd3oxazgv, o0oo00o2);
        }
        Object obj2 = this.lock;
        synchronized (obj2) {
            try {
                obj = obj2;
                OooO0OO oooO0OO = new OooO0OO(o000ooo, o0oo00o, this.frameWriter, this, this.outboundFlow, this.lock, this.maxMessageSize, this.initialWindowSize, this.defaultAuthority, this.userAgent, o00o0ooo, this.transportTracer, oyIbF7L6XB, this.useGetForSafeMethods);
                return oooO0OO;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        }
    }

    public final C7595OoooO0O Wja3o2vx62() {
        return this.logId;
    }

    /* JADX INFO: finally extract failed */
    public final Runnable cWbN6pumKk(C9684o000Ooo o000ooo) {
        this.listener = o000ooo;
        if (this.enableKeepAlive) {
            SJowARcXwM sJowARcXwM = new SJowARcXwM(new C9654o00000oo(this), this.scheduler, this.keepAliveTimeNanos, this.keepAliveTimeoutNanos, this.keepAliveWithoutCalls);
            this.keepAliveManager = sJowARcXwM;
            sJowARcXwM.OooO0o();
        }
        C7660eyd3OXAZgV eyd3oxazgv = new C7660eyd3OXAZgV(this.serializingExecutor, this);
        C9749OooO0o0 oooO0o0 = this.variant;
        C8792OooOoO OooO0OO = oOOO0O0O.o00O0O.SJowARcXwM.OooO0OO(eyd3oxazgv);
        ((OooO00o) oooO0o0).getClass();
        C7658Wja3o2vx62 wja3o2vx62 = new C7658Wja3o2vx62(eyd3oxazgv, new C9750OyIbF7L6XB(OooO0OO));
        synchronized (this.lock) {
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(this, wja3o2vx62);
            this.frameWriter = hISPj7KHQ7;
            this.outboundFlow = new C7654OooOOo0(this, hISPj7KHQ7);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.serializingExecutor.execute(new oOOO0O0O.OooOOoo.OooO00o(this, countDownLatch, eyd3oxazgv, false, 6));
        try {
            OoooO0O();
            countDownLatch.countDown();
            this.serializingExecutor.execute(new Wja3o2vx62(this, 9));
            return null;
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    public final C7616eyd3OXAZgV eyd3OXAZgV() {
        return this.attributes;
    }

    public final void o000oOoO(OooO0OO oooO0OO) {
        C5505OooOOO0.OoooOoO(oooO0OO.OooOoo0().OooOooo() == -1, "StreamId already assigned");
        this.streams.put(Integer.valueOf(this.nextStreamId), oooO0OO);
        if (!this.hasStream) {
            this.hasStream = true;
            SJowARcXwM sJowARcXwM = this.keepAliveManager;
            if (sJowARcXwM != null) {
                sJowARcXwM.OooO0Oo();
            }
        }
        if (oooO0OO.OooOOOo()) {
            this.inUseState.BsUTWEAMAI(oooO0OO, true);
        }
        oooO0OO.OooOoo0().Oooo00O(this.nextStreamId);
        if (!(oooO0OO.OooOoOO() == MethodDescriptor$MethodType.UNARY || oooO0OO.OooOoOO() == MethodDescriptor$MethodType.SERVER_STREAMING) || oooO0OO.OooOoo()) {
            this.frameWriter.flush();
        }
        int i = this.nextStreamId;
        if (i >= 2147483645) {
            this.nextStreamId = Integer.MAX_VALUE;
            OoooO(Integer.MAX_VALUE, ErrorCode.NO_ERROR, C7622o0000oO.OooO00o.OooO0OO("Stream ids exhausted"));
            return;
        }
        this.nextStreamId = i + 2;
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.Wja3o2vx62(this.logId.eyd3OXAZgV(), "logId");
        o000oOoO.eyd3OXAZgV(this.address, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        return o000oOoO.toString();
    }
}
