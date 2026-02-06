package oOOO0O0O.Oooo0o0;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Calendar;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

/* renamed from: oOOO0O0O.Oooo0o0.Oooo0OO  reason: case insensitive filesystem */
public final class C0641Oooo0OO {
    private static final int SUNRISE = 6;
    private static final int SUNSET = 22;
    private static final String TAG = "TwilightManager";
    private static C0641Oooo0OO sInstance;
    private final Context mContext;
    private final LocationManager mLocationManager;
    private final C0640Oooo0O0 mTwilightState = new Object();

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.Oooo0o0.Oooo0O0, java.lang.Object] */
    public C0641Oooo0OO(Context context, LocationManager locationManager) {
        this.mContext = context;
        this.mLocationManager = locationManager;
    }

    public static C0641Oooo0OO HISPj7KHQ7(Context context) {
        if (sInstance == null) {
            Context applicationContext = context.getApplicationContext();
            sInstance = new C0641Oooo0OO(applicationContext, (LocationManager) applicationContext.getSystemService(FirebaseAnalytics.Param.LOCATION));
        }
        return sInstance;
    }

    public final Location Wja3o2vx62(String str) {
        try {
            if (this.mLocationManager.isProviderEnabled(str)) {
                return this.mLocationManager.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d(TAG, "Failed to get last known location", e);
            return null;
        }
    }

    public final boolean eyd3OXAZgV() {
        long j;
        C0640Oooo0O0 oooo0O0 = this.mTwilightState;
        if (oooo0O0.Wja3o2vx62 > System.currentTimeMillis()) {
            return oooo0O0.HISPj7KHQ7;
        }
        Location location = null;
        Location Wja3o2vx62 = C6676OooO0o.Oooo0OO(this.mContext, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? Wja3o2vx62("network") : null;
        if (C6676OooO0o.Oooo0OO(this.mContext, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location = Wja3o2vx62("gps");
        }
        if (location == null || Wja3o2vx62 == null ? location != null : location.getTime() > Wja3o2vx62.getTime()) {
            Wja3o2vx62 = location;
        }
        boolean z = false;
        if (Wja3o2vx62 != null) {
            C0640Oooo0O0 oooo0O02 = this.mTwilightState;
            long currentTimeMillis = System.currentTimeMillis();
            Oooo0 Wja3o2vx622 = Oooo0.Wja3o2vx62();
            Oooo0 oooo0 = Wja3o2vx622;
            oooo0.HISPj7KHQ7(Wja3o2vx62.getLatitude(), Wja3o2vx62.getLongitude(), currentTimeMillis - SignalManager.TWENTY_FOUR_HOURS_MILLIS);
            oooo0.HISPj7KHQ7(Wja3o2vx62.getLatitude(), Wja3o2vx62.getLongitude(), currentTimeMillis);
            if (Wja3o2vx622.eyd3OXAZgV == 1) {
                z = true;
            }
            long j2 = Wja3o2vx622.Wja3o2vx62;
            long j3 = Wja3o2vx622.HISPj7KHQ7;
            long j4 = j2;
            Wja3o2vx622.HISPj7KHQ7(Wja3o2vx62.getLatitude(), Wja3o2vx62.getLongitude(), currentTimeMillis + SignalManager.TWENTY_FOUR_HOURS_MILLIS);
            long j5 = Wja3o2vx622.Wja3o2vx62;
            if (j4 == -1 || j3 == -1) {
                j = currentTimeMillis + 43200000;
            } else {
                if (currentTimeMillis <= j3) {
                    j5 = currentTimeMillis > j4 ? j3 : j4;
                }
                j = j5 + ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
            }
            oooo0O02.HISPj7KHQ7 = z;
            oooo0O02.Wja3o2vx62 = j;
            return oooo0O0.HISPj7KHQ7;
        }
        Log.i(TAG, "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }
}
