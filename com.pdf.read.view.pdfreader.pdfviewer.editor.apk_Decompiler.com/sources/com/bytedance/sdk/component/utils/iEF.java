package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Method;

public final class iEF {
    private static String EM = null;
    private static Resources Eq = null;
    private static Context Is = null;
    private static boolean eV = false;
    private static boolean rJU = false;
    private static String vDE;

    public static int Da(Context context, String str) {
        return Is(context, str, "color");
    }

    private static String EM(Context context) {
        if (EM == null) {
            EM = context.getPackageName();
        }
        return EM;
    }

    public static Drawable Eq(Context context, String str) {
        try {
            return vDE(context).getDrawable(EM(context, str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static void Is(Context context) {
        Is = context;
    }

    public static int VH(Context context, String str) {
        return Is(context, str, "anim");
    }

    public static int bTR(Context context, String str) {
        return vDE(context).getColor(Da(context, str));
    }

    public static int eV(Context context, String str) {
        return Is(context, str, "id");
    }

    public static int rJU(Context context, String str) {
        return Is(context, str, "style");
    }

    public static int vDE(Context context, String str) {
        return Is(context, str, "string");
    }

    public static void Is(String str) {
        EM = str;
    }

    public static Resources vDE(Context context) {
        Resources resources = Eq;
        if (resources == null) {
            resources = null;
        }
        Context context2 = Is;
        if (context2 != null) {
            resources = context2.getResources();
        }
        return resources == null ? context.getResources() : resources;
    }

    public static synchronized void Eq(Context context) {
        synchronized (iEF.class) {
            try {
                if (!TextUtils.isEmpty(vDE)) {
                    Resources resources = context.getResources();
                    Eq = new Resources(vDE(resources.getAssets(), vDE + "/apk/base-1.apk"), resources.getDisplayMetrics(), resources.getConfiguration());
                    EM = context.getPackageName();
                    eV = true;
                }
            } catch (Throwable th) {
                Log.e("ResourceHelp", "makePluginResources failed", th);
            }
        }
    }

    private static int Is(Context context, String str, String str2) {
        int identifier = vDE(context).getIdentifier(str, str2, EM(context));
        if (identifier != 0) {
            return identifier;
        }
        if (eV) {
            return context.getResources().getIdentifier(str, str2, EM(context));
        }
        Eq(context);
        return vDE(context).getIdentifier(str, str2, EM(context));
    }

    public static int EM(Context context, String str) {
        try {
            return Is(context, str, "drawable");
        } catch (Exception unused) {
            return 0;
        }
    }

    private static AssetManager vDE(AssetManager assetManager, String str) {
        AssetManager assetManager2;
        try {
            if (assetManager.getClass().getName().equals("android.content.res.BaiduAssetManager")) {
                assetManager2 = (AssetManager) Class.forName("android.content.res.BaiduAssetManager").getConstructor((Class[]) null).newInstance((Object[]) null);
            } else {
                assetManager2 = AssetManager.class.newInstance();
            }
            Is(assetManager2, str);
            assetManager = assetManager2;
        } catch (Exception unused) {
            Is(assetManager, str);
        }
        try {
            aW.Is((Object) assetManager, "ensureStringBlocks", new Object[0]);
        } catch (Exception unused2) {
        }
        return assetManager;
    }

    public static String Is(Context context, String str) {
        return vDE(context).getString(vDE(context, str));
    }

    public static boolean Is(AssetManager assetManager, String str) {
        Class<String> cls = String.class;
        Class<AssetManager> cls2 = AssetManager.class;
        Method Is2 = aW.Is((Class<?>) cls2, "addAssetPath", (Class<?>[]) new Class[]{cls});
        if (Is2 == null) {
            Is2 = aW.Is((Class<?>) cls2, "addAssetPath", (Class<?>[]) new Class[]{cls});
        }
        if (Is2 == null) {
            return false;
        }
        int i = 3;
        while (true) {
            int i2 = i - 1;
            if (i < 0) {
                return false;
            }
            try {
                if (((Integer) Is2.invoke(assetManager, new Object[]{str})).intValue() != 0) {
                    return true;
                }
                i = i2;
            } catch (Exception unused) {
            }
        }
    }
}
