package androidx.test.espresso.action;

import android.util.Log;
import android.view.ViewConfiguration;
import androidx.test.espresso.UiController;
import java.lang.reflect.InvocationTargetException;

public enum Tap {
    SINGLE {
        public Tapper$Status sendTap(UiController uiController, float[] fArr, float[] fArr2) {
            return sendTap(uiController, fArr, fArr2, 0, 0);
        }

        public Tapper$Status sendTap(UiController uiController, float[] fArr, float[] fArr2, int i, int i2) {
            Tapper$Status access$100 = Tap.sendSingleTap(uiController, fArr, fArr2, i, i2);
            if (Tapper$Status.SUCCESS == access$100) {
                ViewConfiguration.getTapTimeout();
                uiController.Wja3o2vx62();
            }
            return access$100;
        }
    },
    LONG {
        public Tapper$Status sendTap(UiController uiController, float[] fArr, float[] fArr2, int i, int i2) {
            uiController.getClass();
            fArr.getClass();
            fArr2.getClass();
            throw null;
        }

        public Tapper$Status sendTap(UiController uiController, float[] fArr, float[] fArr2) {
            return sendTap(uiController, fArr, fArr2, 0, 0);
        }
    },
    DOUBLE {
        public Tapper$Status sendTap(UiController uiController, float[] fArr, float[] fArr2, int i, int i2) {
            uiController.getClass();
            fArr.getClass();
            fArr2.getClass();
            Tapper$Status access$100 = Tap.sendSingleTap(uiController, fArr, fArr2, i, i2);
            Tapper$Status tapper$Status = Tapper$Status.FAILURE;
            if (access$100 == tapper$Status) {
                return tapper$Status;
            }
            if (Tap.DOUBLE_TAP_MIN_TIMEOUT > 0) {
                int unused = Tap.DOUBLE_TAP_MIN_TIMEOUT;
                uiController.Wja3o2vx62();
            }
            Tapper$Status access$1002 = Tap.sendSingleTap(uiController, fArr, fArr2, i, i2);
            if (access$1002 == tapper$Status) {
                return tapper$Status;
            }
            Tapper$Status tapper$Status2 = Tapper$Status.WARNING;
            return (access$1002 == tapper$Status2 || access$100 == tapper$Status2) ? tapper$Status2 : Tapper$Status.SUCCESS;
        }

        public Tapper$Status sendTap(UiController uiController, float[] fArr, float[] fArr2) {
            return sendTap(uiController, fArr, fArr2, 0, 0);
        }
    };
    
    /* access modifiers changed from: private */
    public static final int DOUBLE_TAP_MIN_TIMEOUT = 0;
    private static final String TAG = null;

    static {
        int i;
        TAG = "Tap";
        try {
            i = ((Integer) ViewConfiguration.class.getDeclaredMethod("getDoubleTapMinTime", (Class[]) null).invoke((Object) null, (Object[]) null)).intValue();
        } catch (NoSuchMethodException e) {
            Log.w(TAG, "Expected to find getDoubleTapMinTime", e);
        } catch (InvocationTargetException e2) {
            Log.w(TAG, "Unable to query double tap min time!", e2);
        } catch (IllegalAccessException e3) {
            Log.w(TAG, "Unable to query double tap min time!", e3);
        }
        DOUBLE_TAP_MIN_TIMEOUT = i;
    }

    /* access modifiers changed from: private */
    public static Tapper$Status sendSingleTap(UiController uiController, float[] fArr, float[] fArr2, int i, int i2) {
        uiController.getClass();
        fArr.getClass();
        fArr2.getClass();
        throw null;
    }
}
