package oOOO0O0O.OooOOO0;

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
import com.moloco.sdk.acm.db.HISPj7KHQ7;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OooOO0o.C0423Wja3o2vx62;
import oOOO0O0O.OooOO0o.C0424eyd3OXAZgV;
import oOOO0O0O.OooOOoo.R7N8DF4OVS;
import oOOO0O0O.OooOOoo.SJowARcXwM;

public abstract class DxDJysLV5r extends eyd3OXAZgV {
    private static final String ABORT_CREATION_METHOD = "abortCreation";
    private static final String ADD_FONT_FROM_ASSET_MANAGER_METHOD = "addFontFromAssetManager";
    private static final String ADD_FONT_FROM_BUFFER_METHOD = "addFontFromBuffer";
    private static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
    private static final String DEFAULT_FAMILY = "sans-serif";
    private static final String FONT_FAMILY_CLASS = "android.graphics.FontFamily";
    private static final String FREEZE_METHOD = "freeze";
    private static final int RESOLVE_BY_FONT_TABLE = -1;
    private static final String TAG = "TypefaceCompatApi26Impl";
    public final Class BsUTWEAMAI;
    public final Method DxDJysLV5r;
    public final Method HISPj7KHQ7;
    public final Constructor R7N8DF4OVS;
    public final Method Wja3o2vx62;
    public final Method cWbN6pumKk;
    public final Method eyd3OXAZgV;

    public DxDJysLV5r() {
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
            method4 = OooO0O0(cls2);
            Class cls3 = Integer.TYPE;
            method3 = cls2.getMethod(ADD_FONT_FROM_BUFFER_METHOD, new Class[]{ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3});
            method2 = cls2.getMethod(FREEZE_METHOD, (Class[]) null);
            method = cls2.getMethod(ABORT_CREATION_METHOD, (Class[]) null);
            Class<?> cls4 = cls2;
            method5 = OooO0OO(cls2);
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
        this.BsUTWEAMAI = cls;
        this.R7N8DF4OVS = constructor;
        this.Wja3o2vx62 = method4;
        this.eyd3OXAZgV = method3;
        this.cWbN6pumKk = method2;
        this.HISPj7KHQ7 = method;
        this.DxDJysLV5r = method5;
    }

    public static Method OooO0O0(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod(ADD_FONT_FROM_ASSET_MANAGER_METHOD, new Class[]{AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class});
    }

    public final void BsUTWEAMAI(Object obj) {
        try {
            this.HISPj7KHQ7.invoke(obj, (Object[]) null);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public final Typeface HISPj7KHQ7(Context context, C0423Wja3o2vx62 wja3o2vx62, Resources resources, int i) {
        if (!OyIbF7L6XB()) {
            return super.HISPj7KHQ7(context, wja3o2vx62, resources, i);
        }
        Object OooO00o = OooO00o();
        for (C0424eyd3OXAZgV eyd3oxazgv : wja3o2vx62.HISPj7KHQ7()) {
            if (!R7N8DF4OVS(context, OooO00o, eyd3oxazgv.HISPj7KHQ7(), eyd3oxazgv.eyd3OXAZgV(), eyd3oxazgv.BsUTWEAMAI(), eyd3oxazgv.R7N8DF4OVS() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(eyd3oxazgv.DxDJysLV5r()))) {
                BsUTWEAMAI(OooO00o);
                return null;
            }
        }
        if (!SJowARcXwM(OooO00o)) {
            return null;
        }
        return cWbN6pumKk(OooO00o);
    }

    public final Object OooO00o() {
        try {
            return this.R7N8DF4OVS.newInstance((Object[]) null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public abstract Method OooO0OO(Class cls);

    public final boolean OyIbF7L6XB() {
        Method method = this.Wja3o2vx62;
        if (method == null) {
            Log.w(TAG, "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public final boolean R7N8DF4OVS(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            Object obj2 = obj;
            return ((Boolean) this.Wja3o2vx62.invoke(obj, new Object[]{context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public final boolean SJowARcXwM(Object obj) {
        try {
            return ((Boolean) this.cWbN6pumKk.invoke(obj, (Object[]) null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public final Typeface Wja3o2vx62(Context context, R7N8DF4OVS[] r7n8df4ovsArr, int i) {
        MappedByteBuffer mappedByteBuffer;
        Throwable th;
        Throwable th2;
        R7N8DF4OVS[] r7n8df4ovsArr2 = r7n8df4ovsArr;
        int i2 = i;
        if (r7n8df4ovsArr2.length < 1) {
            return null;
        }
        if (!OyIbF7L6XB()) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) R7N8DF4OVS.DxDJysLV5r(r7n8df4ovsArr2, i2, new HISPj7KHQ7(15));
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(r7n8df4ovs.eyd3OXAZgV(), CampaignEx.JSON_KEY_AD_R, (CancellationSignal) null);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(r7n8df4ovs.DxDJysLV5r()).setItalic(r7n8df4ovs.BsUTWEAMAI()).build();
                    openFileDescriptor.close();
                    return build;
                } catch (Throwable th3) {
                    Throwable th4 = th3;
                    openFileDescriptor.close();
                    throw th4;
                }
            } catch (IOException unused) {
                return null;
            } catch (Throwable th5) {
                th2.addSuppressed(th5);
            }
        } else {
            Object obj = SJowARcXwM.HISPj7KHQ7;
            HashMap hashMap = new HashMap();
            for (R7N8DF4OVS r7n8df4ovs2 : r7n8df4ovsArr2) {
                if (r7n8df4ovs2.HISPj7KHQ7() == 0) {
                    Uri eyd3OXAZgV2 = r7n8df4ovs2.eyd3OXAZgV();
                    if (hashMap.containsKey(eyd3OXAZgV2)) {
                        continue;
                    } else {
                        try {
                            ParcelFileDescriptor openFileDescriptor2 = context.getContentResolver().openFileDescriptor(eyd3OXAZgV2, CampaignEx.JSON_KEY_AD_R, (CancellationSignal) null);
                            if (openFileDescriptor2 == null) {
                                if (openFileDescriptor2 != null) {
                                    openFileDescriptor2.close();
                                }
                                mappedByteBuffer = null;
                                hashMap.put(eyd3OXAZgV2, mappedByteBuffer);
                            } else {
                                try {
                                    FileInputStream fileInputStream = new FileInputStream(openFileDescriptor2.getFileDescriptor());
                                    try {
                                        FileChannel channel = fileInputStream.getChannel();
                                        mappedByteBuffer = channel.map(FileChannel.MapMode.READ_ONLY, 0, channel.size());
                                        fileInputStream.close();
                                        openFileDescriptor2.close();
                                        hashMap.put(eyd3OXAZgV2, mappedByteBuffer);
                                    } catch (Throwable th6) {
                                        Throwable th7 = th6;
                                        fileInputStream.close();
                                        throw th7;
                                    }
                                } catch (Throwable th8) {
                                    openFileDescriptor2.close();
                                    throw th;
                                } finally {
                                    th = th8;
                                }
                            }
                        } catch (IOException unused2) {
                        } catch (Throwable th9) {
                            th.addSuppressed(th9);
                        }
                    }
                }
            }
            Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
            Object OooO00o = OooO00o();
            boolean z = false;
            for (R7N8DF4OVS r7n8df4ovs3 : r7n8df4ovsArr2) {
                ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(r7n8df4ovs3.eyd3OXAZgV());
                if (byteBuffer != null) {
                    try {
                        if (!((Boolean) this.eyd3OXAZgV.invoke(OooO00o, new Object[]{byteBuffer, Integer.valueOf(r7n8df4ovs3.Wja3o2vx62()), null, Integer.valueOf(r7n8df4ovs3.DxDJysLV5r()), Integer.valueOf(r7n8df4ovs3.BsUTWEAMAI() ? 1 : 0)})).booleanValue()) {
                            BsUTWEAMAI(OooO00o);
                            return null;
                        }
                        z = true;
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            if (!z) {
                BsUTWEAMAI(OooO00o);
                return null;
            } else if (!SJowARcXwM(OooO00o)) {
                return null;
            } else {
                return Typeface.create(cWbN6pumKk(OooO00o), i2);
            }
        }
    }

    public abstract Typeface cWbN6pumKk(Object obj);

    public final Typeface eyd3OXAZgV(Context context, Resources resources, int i, String str, int i2) {
        if (!OyIbF7L6XB()) {
            return super.eyd3OXAZgV(context, resources, i, str, i2);
        }
        Object OooO00o = OooO00o();
        if (!R7N8DF4OVS(context, OooO00o, str, 0, -1, -1, (FontVariationAxis[]) null)) {
            BsUTWEAMAI(OooO00o);
            return null;
        } else if (!SJowARcXwM(OooO00o)) {
            return null;
        } else {
            return cWbN6pumKk(OooO00o);
        }
    }
}
