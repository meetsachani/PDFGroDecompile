package oOOO0O0O.o00oOoo0;

import android.content.Context;
import com.airbnb.lottie.AsyncUpdates;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o00o0Oo.C2811OooO0oo;
import oOOO0O0O.o00oo0OO.C3265HISPj7KHQ7;
import oOOO0O0O.o00oo0oO.C3306DxDJysLV5r;
import oOOO0O0O.o00oo0oO.C3308R7N8DF4OVS;
import oOOO0O0O.o00oo0oO.C3309Wja3o2vx62;
import oOOO0O0O.o00oo0oO.C3310eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3322R7N8DF4OVS;

/* renamed from: oOOO0O0O.o00oOoo0.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C3204eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static C3309Wja3o2vx62 cacheProvider = null;
    private static AsyncUpdates defaultAsyncUpdates = AsyncUpdates.AUTOMATIC;
    private static boolean disablePathInterpolatorCache = true;
    private static C3310eyd3OXAZgV fetcher = null;
    private static ThreadLocal<C3322R7N8DF4OVS> lottieTrace = null;
    private static volatile C3306DxDJysLV5r networkCache = null;
    private static boolean networkCacheEnabled = true;
    private static volatile C3308R7N8DF4OVS networkFetcher = null;
    private static C3265HISPj7KHQ7 reducedMotionOption = new C2264OooO0o0(18);
    private static boolean traceEnabled = false;

    public static C3265HISPj7KHQ7 BsUTWEAMAI() {
        return reducedMotionOption;
    }

    public static boolean DxDJysLV5r() {
        return disablePathInterpolatorCache;
    }

    public static void HISPj7KHQ7(String str) {
        if (traceEnabled) {
            C3322R7N8DF4OVS r7n8df4ovs = lottieTrace.get();
            if (r7n8df4ovs == null) {
                r7n8df4ovs = new C3322R7N8DF4OVS();
                lottieTrace.set(r7n8df4ovs);
            }
            r7n8df4ovs.HISPj7KHQ7(str);
        }
    }

    public static boolean R7N8DF4OVS() {
        return traceEnabled;
    }

    public static C3308R7N8DF4OVS SJowARcXwM(Context context) {
        C3308R7N8DF4OVS r7n8df4ovs = networkFetcher;
        if (r7n8df4ovs == null) {
            synchronized (C3308R7N8DF4OVS.class) {
                try {
                    r7n8df4ovs = networkFetcher;
                    if (r7n8df4ovs == null) {
                        C3306DxDJysLV5r cWbN6pumKk = cWbN6pumKk(context);
                        C3310eyd3OXAZgV eyd3oxazgv = fetcher;
                        if (eyd3oxazgv == null) {
                            eyd3oxazgv = new C2264OooO0o0(19);
                        }
                        r7n8df4ovs = new C3308R7N8DF4OVS(cWbN6pumKk, eyd3oxazgv);
                        networkFetcher = r7n8df4ovs;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return r7n8df4ovs;
    }

    public static float Wja3o2vx62(String str) {
        if (!traceEnabled) {
            return 0.0f;
        }
        C3322R7N8DF4OVS r7n8df4ovs = lottieTrace.get();
        if (r7n8df4ovs == null) {
            r7n8df4ovs = new C3322R7N8DF4OVS();
            lottieTrace.set(r7n8df4ovs);
        }
        return r7n8df4ovs.Wja3o2vx62(str);
    }

    public static C3306DxDJysLV5r cWbN6pumKk(Context context) {
        if (!networkCacheEnabled) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        C3306DxDJysLV5r dxDJysLV5r = networkCache;
        if (dxDJysLV5r == null) {
            synchronized (C3306DxDJysLV5r.class) {
                try {
                    dxDJysLV5r = networkCache;
                    if (dxDJysLV5r == null) {
                        C3309Wja3o2vx62 wja3o2vx62 = cacheProvider;
                        if (wja3o2vx62 == null) {
                            wja3o2vx62 = new C2811OooO0oo(applicationContext);
                        }
                        dxDJysLV5r = new C3306DxDJysLV5r(wja3o2vx62);
                        networkCache = dxDJysLV5r;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dxDJysLV5r;
    }

    public static AsyncUpdates eyd3OXAZgV() {
        return defaultAsyncUpdates;
    }
}
