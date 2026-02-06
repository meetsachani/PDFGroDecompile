package oOOO0O0O.o0Oo0oOo;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o0OOo0O.OooOo00;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0OoO.C4686OooO0OO;

/* renamed from: oOOO0O0O.o0Oo0oOo.OooO0o  reason: case insensitive filesystem */
public final class C4714OooO0o extends GLSurfaceView {
    private static final int FIELD_OF_VIEW_DEGREES = 90;
    private static final float PX_PER_DEGREES = 25.0f;
    private static final float Z_FAR = 100.0f;
    private static final float Z_NEAR = 0.1f;
    private boolean isOrientationListenerRegistered;
    private boolean isStarted;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final C4707BsUTWEAMAI orientationListener;
    @Nullable
    private final Sensor orientationSensor;
    private final C4713OooO0Oo scene;
    private final SensorManager sensorManager;
    @Nullable
    private Surface surface;
    @Nullable
    private SurfaceTexture surfaceTexture;
    private final C4717OooO0oo touchTracker;
    private boolean useSensorRotation;
    private final CopyOnWriteArrayList<OooOo00> videoSurfaceListeners = new CopyOnWriteArrayList<>();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4714OooO0o(Context context) {
        super(context, (AttributeSet) null);
        Sensor sensor = null;
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager2 = (SensorManager) systemService;
        this.sensorManager = sensorManager2;
        sensor = C4650Oooo0o0.HISPj7KHQ7 >= 18 ? sensorManager2.getDefaultSensor(15) : sensor;
        this.orientationSensor = sensor == null ? sensorManager2.getDefaultSensor(11) : sensor;
        C4713OooO0Oo oooO0Oo = new C4713OooO0Oo();
        this.scene = oooO0Oo;
        C4715OooO0o0 oooO0o0 = new C4715OooO0o0(this, oooO0Oo);
        C4717OooO0oo oooO0oo = new C4717OooO0oo(context, oooO0o0);
        this.touchTracker = oooO0oo;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.orientationListener = new C4707BsUTWEAMAI(windowManager.getDefaultDisplay(), oooO0oo, oooO0o0);
        this.useSensorRotation = true;
        setEGLContextClientVersion(2);
        setRenderer(oooO0o0);
        setOnTouchListener(oooO0oo);
    }

    public static void HISPj7KHQ7(C4714OooO0o oooO0o) {
        Surface surface2 = oooO0o.surface;
        if (surface2 != null) {
            Iterator<OooOo00> it2 = oooO0o.videoSurfaceListeners.iterator();
            while (it2.hasNext()) {
                it2.next().o0000OO0.o0000O0O((Object) null);
            }
        }
        SurfaceTexture surfaceTexture2 = oooO0o.surfaceTexture;
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
        }
        if (surface2 != null) {
            surface2.release();
        }
        oooO0o.surfaceTexture = null;
        oooO0o.surface = null;
    }

    public static void Wja3o2vx62(C4714OooO0o oooO0o, SurfaceTexture surfaceTexture2) {
        SurfaceTexture surfaceTexture3 = oooO0o.surfaceTexture;
        Surface surface2 = oooO0o.surface;
        Surface surface3 = new Surface(surfaceTexture2);
        oooO0o.surfaceTexture = surfaceTexture2;
        oooO0o.surface = surface3;
        Iterator<OooOo00> it2 = oooO0o.videoSurfaceListeners.iterator();
        while (it2.hasNext()) {
            it2.next().o0000OO0.o0000O0O(surface3);
        }
        if (surfaceTexture3 != null) {
            surfaceTexture3.release();
        }
        if (surface2 != null) {
            surface2.release();
        }
    }

    public static void eyd3OXAZgV(C4714OooO0o oooO0o, SurfaceTexture surfaceTexture2) {
        oooO0o.mainHandler.post(new C4504eyd3OXAZgV(6, oooO0o, surfaceTexture2));
    }

    public final void BsUTWEAMAI(OooOo00 oooOo00) {
        this.videoSurfaceListeners.remove(oooOo00);
    }

    public final void DxDJysLV5r(OooOo00 oooOo00) {
        this.videoSurfaceListeners.add(oooOo00);
    }

    public final void R7N8DF4OVS() {
        boolean z = this.useSensorRotation && this.isStarted;
        Sensor sensor = this.orientationSensor;
        if (sensor != null && z != this.isOrientationListenerRegistered) {
            if (z) {
                this.sensorManager.registerListener(this.orientationListener, sensor, 0);
            } else {
                this.sensorManager.unregisterListener(this.orientationListener);
            }
            this.isOrientationListenerRegistered = z;
        }
    }

    public C4709HISPj7KHQ7 getCameraMotionListener() {
        return this.scene;
    }

    public C4686OooO0OO getVideoFrameMetadataListener() {
        return this.scene;
    }

    @Nullable
    public Surface getVideoSurface() {
        return this.surface;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mainHandler.post(new C4299cWbN6pumKk(this, 5));
    }

    public final void onPause() {
        this.isStarted = false;
        R7N8DF4OVS();
        super.onPause();
    }

    public final void onResume() {
        super.onResume();
        this.isStarted = true;
        R7N8DF4OVS();
    }

    public void setDefaultStereoMode(int i) {
        this.scene.cWbN6pumKk(i);
    }

    public void setUseSensorRotation(boolean z) {
        this.useSensorRotation = z;
        R7N8DF4OVS();
    }
}
