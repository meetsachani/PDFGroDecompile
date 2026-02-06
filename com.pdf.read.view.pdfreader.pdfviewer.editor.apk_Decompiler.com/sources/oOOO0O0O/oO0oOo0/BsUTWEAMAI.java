package oOOO0O0O.oo0oOO0;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public abstract class BsUTWEAMAI {
    private static Method buildScaleAndRotateTransformationMethod;
    private static Constructor<?> scaleAndRotateTransformationBuilderConstructor;
    private static Method setRotationMethod;

    public static void HISPj7KHQ7(float f) {
        try {
            Wja3o2vx62();
            Object newInstance = scaleAndRotateTransformationBuilderConstructor.newInstance((Object[]) null);
            setRotationMethod.invoke(newInstance, new Object[]{Float.valueOf(f)});
            Object invoke = buildScaleAndRotateTransformationMethod.invoke(newInstance, (Object[]) null);
            invoke.getClass();
            C8900eyd3OXAZgV.OooO0O0(invoke);
            throw null;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public static void Wja3o2vx62() {
        if (scaleAndRotateTransformationBuilderConstructor == null || setRotationMethod == null || buildScaleAndRotateTransformationMethod == null) {
            Class<?> cls = Class.forName("androidx.media3.effect.ScaleAndRotateTransformation$Builder");
            scaleAndRotateTransformationBuilderConstructor = cls.getConstructor((Class[]) null);
            setRotationMethod = cls.getMethod("setRotationDegrees", new Class[]{Float.TYPE});
            buildScaleAndRotateTransformationMethod = cls.getMethod(InAppPurchaseConstants.METHOD_BUILD, (Class[]) null);
        }
    }
}
