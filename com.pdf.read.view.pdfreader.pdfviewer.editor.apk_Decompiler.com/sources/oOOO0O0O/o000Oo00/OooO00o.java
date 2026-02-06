package oOOO0O0O.o000Oo00;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o000OOoO.R7N8DF4OVS;
import oOOO0O0O.o000OOoO.cWbN6pumKk;
import oOOO0O0O.o000OoOo.C1469OooO0O0;

public abstract class OooO00o extends OyIbF7L6XB {
    private static final String ABORT_CREATION_METHOD = "abortCreation";
    private static final String ADD_FONT_FROM_ASSET_MANAGER_METHOD = "addFontFromAssetManager";
    private static final String ADD_FONT_FROM_BUFFER_METHOD = "addFontFromBuffer";
    private static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
    private static final String FONT_FAMILY_CLASS = "android.graphics.FontFamily";
    private static final String FREEZE_METHOD = "freeze";
    private static final int RESOLVE_BY_FONT_TABLE = -1;
    private static final String TAG = "TypefaceCompatApi26Impl";
    public final Method BsUTWEAMAI;
    public final Method DxDJysLV5r;
    public final Class HISPj7KHQ7;
    public final Method R7N8DF4OVS;
    public final Constructor Wja3o2vx62;
    public final Method cWbN6pumKk;
    public final Method eyd3OXAZgV;

    public OooO00o() {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Constructor<?> constructor;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName(FONT_FAMILY_CLASS);
            constructor = cls2.getConstructor((Class[]) null);
            method4 = OooO0o0(cls2);
            Class cls3 = Integer.TYPE;
            method3 = cls2.getMethod(ADD_FONT_FROM_BUFFER_METHOD, new Class[]{ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3});
            method2 = cls2.getMethod(FREEZE_METHOD, (Class[]) null);
            method = cls2.getMethod(ABORT_CREATION_METHOD, (Class[]) null);
            Class<?> cls4 = cls2;
            method5 = OooO0o(cls2);
            cls = cls4;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e(TAG, "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            method5 = null;
            constructor = null;
            method4 = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        this.HISPj7KHQ7 = cls;
        this.Wja3o2vx62 = constructor;
        this.eyd3OXAZgV = method4;
        this.DxDJysLV5r = method3;
        this.BsUTWEAMAI = method2;
        this.R7N8DF4OVS = method;
        this.cWbN6pumKk = method5;
    }

    public static Method OooO0o0(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod(ADD_FONT_FROM_ASSET_MANAGER_METHOD, new Class[]{AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class});
    }

    public final Typeface DxDJysLV5r(Context context, Resources resources, int i, String str, int i2) {
        if (!OooO0OO()) {
            return super.DxDJysLV5r(context, resources, i, str, i2);
        }
        Object OooO0Oo = OooO0Oo();
        if (OooO0Oo == null) {
            return null;
        }
        if (!OyIbF7L6XB(context, OooO0Oo, str, 0, -1, -1, (FontVariationAxis[]) null)) {
            SJowARcXwM(OooO0Oo);
            return null;
        } else if (!OooO0O0(OooO0Oo)) {
            return null;
        } else {
            return OooO00o(OooO0Oo);
        }
    }

    public final Typeface HISPj7KHQ7(Context context, R7N8DF4OVS r7n8df4ovs, Resources resources, int i) {
        if (!OooO0OO()) {
            return super.HISPj7KHQ7(context, r7n8df4ovs, resources, i);
        }
        Object OooO0Oo = OooO0Oo();
        if (OooO0Oo == null) {
            return null;
        }
        for (cWbN6pumKk cwbn6pumkk : r7n8df4ovs.HISPj7KHQ7()) {
            if (!OyIbF7L6XB(context, OooO0Oo, cwbn6pumkk.HISPj7KHQ7(), cwbn6pumkk.eyd3OXAZgV(), cwbn6pumkk.BsUTWEAMAI(), cwbn6pumkk.R7N8DF4OVS() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(cwbn6pumkk.DxDJysLV5r()))) {
                SJowARcXwM(OooO0Oo);
                return null;
            }
        }
        if (!OooO0O0(OooO0Oo)) {
            return null;
        }
        return OooO00o(OooO0Oo);
    }

    public abstract Typeface OooO00o(Object obj);

    public final boolean OooO0O0(Object obj) {
        try {
            return ((Boolean) this.BsUTWEAMAI.invoke(obj, (Object[]) null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean OooO0OO() {
        Method method = this.eyd3OXAZgV;
        if (method == null) {
            Log.w(TAG, "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public final Object OooO0Oo() {
        try {
            return this.Wja3o2vx62.newInstance((Object[]) null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public abstract Method OooO0o(Class cls);

    public final boolean OyIbF7L6XB(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            Object obj2 = obj;
            return ((Boolean) this.eyd3OXAZgV.invoke(obj, new Object[]{context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final void SJowARcXwM(Object obj) {
        try {
            this.R7N8DF4OVS.invoke(obj, (Object[]) null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final Typeface Wja3o2vx62(Context context, C1469OooO0O0[] oooO0O0Arr, int i) {
        Typeface OooO00o;
        boolean z;
        ParcelFileDescriptor openFileDescriptor;
        if (oooO0O0Arr.length < 1) {
            return null;
        }
        if (!OooO0OO()) {
            C1469OooO0O0 BsUTWEAMAI2 = BsUTWEAMAI(oooO0O0Arr, i);
            try {
                openFileDescriptor = context.getContentResolver().openFileDescriptor(BsUTWEAMAI2.eyd3OXAZgV(), CampaignEx.JSON_KEY_AD_R, (CancellationSignal) null);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(BsUTWEAMAI2.DxDJysLV5r()).setItalic(BsUTWEAMAI2.BsUTWEAMAI()).build();
                openFileDescriptor.close();
                return build;
            } catch (IOException unused) {
                return null;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        } else {
            HashMap hashMap = new HashMap();
            for (C1469OooO0O0 oooO0O0 : oooO0O0Arr) {
                if (oooO0O0.HISPj7KHQ7() == 0) {
                    Uri eyd3OXAZgV2 = oooO0O0.eyd3OXAZgV();
                    if (!hashMap.containsKey(eyd3OXAZgV2)) {
                        hashMap.put(eyd3OXAZgV2, C1451OooO0o0.BsUTWEAMAI(context, eyd3OXAZgV2));
                    }
                }
            }
            Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
            Object OooO0Oo = OooO0Oo();
            if (OooO0Oo == null) {
                return null;
            }
            boolean z2 = false;
            for (C1469OooO0O0 oooO0O02 : oooO0O0Arr) {
                ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(oooO0O02.eyd3OXAZgV());
                if (byteBuffer != null) {
                    try {
                        z = ((Boolean) this.DxDJysLV5r.invoke(OooO0Oo, new Object[]{byteBuffer, Integer.valueOf(oooO0O02.Wja3o2vx62()), null, Integer.valueOf(oooO0O02.DxDJysLV5r()), Integer.valueOf(oooO0O02.BsUTWEAMAI() ? 1 : 0)})).booleanValue();
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                        z = false;
                    }
                    if (!z) {
                        SJowARcXwM(OooO0Oo);
                        return null;
                    }
                    z2 = true;
                }
            }
            if (!z2) {
                SJowARcXwM(OooO0Oo);
                return null;
            } else if (OooO0O0(OooO0Oo) && (OooO00o = OooO00o(OooO0Oo)) != null) {
                return Typeface.create(OooO00o, i);
            } else {
                return null;
            }
        }
        throw th;
    }
}
