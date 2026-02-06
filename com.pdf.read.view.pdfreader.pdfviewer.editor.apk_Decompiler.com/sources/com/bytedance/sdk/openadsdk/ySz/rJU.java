package com.bytedance.sdk.openadsdk.ySz;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.core.app.NotificationCompat;
import com.ironsource.d9;
import com.ironsource.ne;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public class rJU {
    /* access modifiers changed from: private */
    public SensorEventListener EM = new SensorEventListener() {
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        public void onSensorChanged(SensorEvent sensorEvent) {
            Da Is2;
            if (sensorEvent.sensor.getType() == 1 && (Is2 = rJU.this.EM()) != null) {
                float[] fArr = sensorEvent.values;
                float f = fArr[0];
                float f2 = fArr[1];
                float f3 = fArr[2];
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("x", (double) f);
                    jSONObject.put("y", (double) f2);
                    jSONObject.put("z", (double) f3);
                    Is2.Is("accelerometer_callback", jSONObject);
                } catch (Throwable unused) {
                }
            }
        }
    };
    private Map<String, Is> Eq = new HashMap();
    /* access modifiers changed from: private */
    public Context Is;
    /* access modifiers changed from: private */
    public SensorEventListener bTR = new SensorEventListener() {
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                float[] fArr = sensorEvent.values;
                float[] fArr2 = nO.vDE;
                System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            } else if (sensorEvent.sensor.getType() == 2) {
                float[] fArr3 = sensorEvent.values;
                float[] fArr4 = nO.Eq;
                System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
            }
            float[] fArr5 = nO.EM;
            SensorManager.getRotationMatrix(fArr5, (float[]) null, nO.vDE, nO.Eq);
            float[] fArr6 = nO.eV;
            SensorManager.getOrientation(fArr5, fArr6);
            Da Is2 = rJU.this.EM();
            if (Is2 != null) {
                float f = fArr6[0];
                float f2 = fArr6[1];
                float f3 = fArr6[2];
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("alpha", (double) f);
                    jSONObject.put("beta", (double) f2);
                    jSONObject.put("gamma", (double) f3);
                    Is2.Is("rotation_vector_callback", jSONObject);
                } catch (Throwable unused) {
                }
            }
        }
    };
    /* access modifiers changed from: private */
    public SensorEventListener eV = new SensorEventListener() {
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        public void onSensorChanged(SensorEvent sensorEvent) {
            Da Is2;
            if (sensorEvent.sensor.getType() == 4 && (Is2 = rJU.this.EM()) != null) {
                float degrees = (float) Math.toDegrees((double) sensorEvent.values[0]);
                float degrees2 = (float) Math.toDegrees((double) sensorEvent.values[1]);
                float degrees3 = (float) Math.toDegrees((double) sensorEvent.values[2]);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("x", (double) degrees);
                    jSONObject.put("y", (double) degrees2);
                    jSONObject.put("z", (double) degrees3);
                    Is2.Is("gyro_callback", jSONObject);
                } catch (Throwable unused) {
                }
            }
        }
    };
    /* access modifiers changed from: private */
    public SensorEventListener rJU = new SensorEventListener() {
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        public void onSensorChanged(SensorEvent sensorEvent) {
            Da Is2;
            if (sensorEvent.sensor.getType() == 10 && (Is2 = rJU.this.EM()) != null) {
                float[] fArr = sensorEvent.values;
                float f = fArr[0];
                float f2 = fArr[1];
                float f3 = fArr[2];
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("x", (double) f);
                    jSONObject.put("y", (double) f2);
                    jSONObject.put("z", (double) f3);
                    Is2.Is("accelerometer_grativityless_callback", jSONObject);
                } catch (Throwable unused) {
                }
            }
        }
    };
    private WeakReference<Da> vDE;

    public interface Is {
        JSONObject Is(JSONObject jSONObject) throws Throwable;
    }

    public rJU(Da da) {
        this.Is = da.Is();
        this.vDE = new WeakReference<>(da);
        Eq();
    }

    /* access modifiers changed from: private */
    public Da EM() {
        WeakReference<Da> weakReference = this.vDE;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    private void Eq() {
        this.Eq.put("adInfo", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                if (Is2 != null) {
                    JSONObject Dv = Is2.Dv();
                    if (Dv != null) {
                        Dv.put("code", 1);
                        return Dv;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", -1);
                return jSONObject3;
            }
        });
        this.Eq.put("appInfo", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                JSONArray jSONArray = new JSONArray();
                for (String put : rJU.this.Is()) {
                    jSONArray.put(put);
                }
                jSONObject2.put("supportList", jSONArray);
                Da Is2 = rJU.this.EM();
                if (Is2 != null) {
                    jSONObject2.put("deviceId", Is2.bTR());
                    jSONObject2.put("netType", Is2.YWK());
                    jSONObject2.put("innerAppName", Is2.EM());
                    jSONObject2.put("appName", Is2.eV());
                    jSONObject2.put("appVersion", Is2.rJU());
                    Map<String, String> vDE = Is2.vDE();
                    for (String next : vDE.keySet()) {
                        jSONObject2.put(next, vDE.get(next));
                    }
                }
                return jSONObject2;
            }
        });
        this.Eq.put("playableSDKInfo", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                jSONObject2.put(ne.E, "android");
                return jSONObject2;
            }
        });
        this.Eq.put("subscribe_app_ad", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Is vDE = rJU.this.eV();
                JSONObject jSONObject2 = new JSONObject();
                if (vDE == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("download_app_ad", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Is vDE = rJU.this.eV();
                JSONObject jSONObject2 = new JSONObject();
                if (vDE == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put(d9.h.o, new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                if (Is2 == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("viewStatus", Is2.VH());
                return jSONObject3;
            }
        });
        this.Eq.put("getVolume", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                if (Is2 == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("endcard_mute", Is2.Da());
                return jSONObject3;
            }
        });
        this.Eq.put("getScreenSize", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                if (Is2 == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject ID = Is2.ID();
                ID.put("code", 1);
                return ID;
            }
        });
        this.Eq.put("start_accelerometer_observer", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int i = 2;
                if (jSONObject != null) {
                    try {
                        i = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        bTR.Is("PlayableJsBridge", "invoke start_accelerometer_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                nO.Is(rJU.this.Is, rJU.this.EM, i);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("close_accelerometer_observer", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    nO.Is(rJU.this.Is, rJU.this.EM);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    bTR.Is("PlayableJsBridge", "invoke close_accelerometer_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.Eq.put("start_gyro_observer", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int i = 2;
                if (jSONObject != null) {
                    try {
                        i = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        bTR.Is("PlayableJsBridge", "invoke start_gyro_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                nO.vDE(rJU.this.Is, rJU.this.eV, i);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("close_gyro_observer", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    nO.Is(rJU.this.Is, rJU.this.eV);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    bTR.Is("PlayableJsBridge", "invoke close_gyro_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.Eq.put("start_accelerometer_grativityless_observer", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int i = 2;
                if (jSONObject != null) {
                    try {
                        i = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        bTR.Is("PlayableJsBridge", "invoke start_accelerometer_grativityless_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                nO.Eq(rJU.this.Is, rJU.this.rJU, i);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("close_accelerometer_grativityless_observer", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    nO.Is(rJU.this.Is, rJU.this.rJU);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    bTR.Is("PlayableJsBridge", "invoke close_accelerometer_grativityless_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.Eq.put("start_rotation_vector_observer", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int i = 2;
                if (jSONObject != null) {
                    try {
                        i = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        bTR.Is("PlayableJsBridge", "invoke start_rotation_vector_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                nO.EM(rJU.this.Is, rJU.this.bTR, i);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("close_rotation_vector_observer", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    nO.Is(rJU.this.Is, rJU.this.bTR);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    bTR.Is("PlayableJsBridge", "invoke close_rotation_vector_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.Eq.put("device_shake", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    nO.Is(rJU.this.Is, 300);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    bTR.Is("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.Eq.put("device_shake_short", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    nO.Is(rJU.this.Is, 150);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    bTR.Is("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.Eq.put("playable_style", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 != null) {
                    JSONObject Eq = Is2.Eq();
                    Eq.put("code", 1);
                    return Eq;
                }
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
        });
        this.Eq.put("sendReward", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 != null) {
                    Is2.feP();
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                }
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
        });
        this.Eq.put("playableInteractionTriggered", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 != null) {
                    Is2.HO();
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                }
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
        });
        this.Eq.put("webview_time_track", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                return new JSONObject();
            }
        });
        this.Eq.put("playable_event", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null || jSONObject == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.vDE(jSONObject.optString(NotificationCompat.CATEGORY_EVENT, (String) null), jSONObject.optJSONObject("params"));
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("reportAd", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("close", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("openAdLandPageLinks", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("get_viewport", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject ySz = Is2.ySz();
                ySz.put("code", 1);
                return ySz;
            }
        });
        this.Eq.put("jssdk_load_finish", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.by();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_material_render_result", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.VH(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("detect_change_playable_click", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject nO = Is2.nO();
                nO.put("code", 1);
                return nO;
            }
        });
        this.Eq.put("check_camera_permission", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject vZ = Is2.vZ();
                vZ.put("code", 1);
                return vZ;
            }
        });
        this.Eq.put("check_external_storage", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject Bm = Is2.Bm();
                if (Bm.isNull("result")) {
                    Bm.put("code", -1);
                } else {
                    Bm.put("code", 1);
                }
                return Bm;
            }
        });
        this.Eq.put("playable_open_camera", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_pick_photo", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_download_media_in_photos", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.Is(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_preventTouchEvent", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.vDE(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_settings_info", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject sWS = Is2.sWS();
                sWS.put("code", 1);
                return sWS;
            }
        });
        this.Eq.put("playable_load_main_scene", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.iEF();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_enter_section", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.EM(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_end", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.Xfp();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_finish_play_playable", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.DaZ();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_transfrom_module_show", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.SSI();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_transfrom_module_change_color", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.hi();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_set_scroll_rect", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_click_area", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.eV(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_real_play_start", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_material_first_frame_show", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.zN();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_stuck_check_pong", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.aW();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_material_adnormal_mask", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                Is2.rJU(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_long_press_panel", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_alpha_player_play", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_transfrom_module_highlight", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_send_click_event", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_query_media_permission_declare", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject bTR = Is2.bTR(jSONObject);
                bTR.put("code", 1);
                return bTR;
            }
        });
        this.Eq.put("playable_query_media_permission_enable", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Da Is2 = rJU.this.EM();
                JSONObject jSONObject2 = new JSONObject();
                if (Is2 == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject Da = Is2.Da(jSONObject);
                Da.put("code", 1);
                return Da;
            }
        });
        this.Eq.put("playable_apply_media_permission", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Is vDE = rJU.this.eV();
                JSONObject jSONObject2 = new JSONObject();
                if (vDE == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_start_kws", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Is vDE = rJU.this.eV();
                JSONObject jSONObject2 = new JSONObject();
                if (vDE == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_close_kws", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Is vDE = rJU.this.eV();
                JSONObject jSONObject2 = new JSONObject();
                if (vDE == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_video_preload_task_add", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Is vDE = rJU.this.eV();
                JSONObject jSONObject2 = new JSONObject();
                if (vDE == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.Eq.put("playable_video_preload_task_cancel", new Is() {
            public JSONObject Is(JSONObject jSONObject) throws Throwable {
                Is vDE = rJU.this.eV();
                JSONObject jSONObject2 = new JSONObject();
                if (vDE == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
    }

    /* access modifiers changed from: private */
    public Is eV() {
        Da EM2 = EM();
        if (EM2 == null) {
            return null;
        }
        return EM2.uQ();
    }

    public Set<String> Is() {
        return this.Eq.keySet();
    }

    public void vDE() {
        nO.Is(this.Is, this.EM);
        nO.Is(this.Is, this.eV);
        nO.Is(this.Is, this.rJU);
        nO.Is(this.Is, this.bTR);
    }

    public JSONObject Is(String str, JSONObject jSONObject) {
        try {
            Is is = this.Eq.get(str);
            if (is != null) {
                return is.Is(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", -1);
            return jSONObject2;
        } catch (Throwable th) {
            bTR.Is("PlayableJsBridge", "invoke error", th);
            return null;
        }
    }
}
