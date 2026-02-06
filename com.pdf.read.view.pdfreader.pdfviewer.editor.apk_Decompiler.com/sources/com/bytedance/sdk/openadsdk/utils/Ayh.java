package com.bytedance.sdk.openadsdk.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.utils.EM;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.YWK;
import com.bytedance.sdk.openadsdk.feP.Is;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Ayh {
    private static int Da = -1;
    private static int EM = -1;
    private static float Eq = -1.0f;
    private static float Is = -1.0f;
    private static final Object PLq = new Object();
    private static float VH = -1.0f;
    private static ViewConfiguration bTR = null;
    private static boolean eAq = true;
    private static int eV = -1;
    private static Boolean nO = null;
    private static WindowManager rJU = null;
    private static int vDE = -1;

    public static boolean Bm(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) loadClass.getMethod("isFeatureSupport", new Class[]{Integer.TYPE}).invoke(loadClass, new Object[]{32})).booleanValue();
        } catch (ClassNotFoundException | Exception | NoSuchMethodException unused) {
            return false;
        }
    }

    public static float Da(Context context) {
        Is(context);
        return Eq;
    }

    public static int EM(Context context) {
        Is(context);
        return Eq(context, (float) EM);
    }

    private static boolean Eq() {
        return Is < 0.0f || vDE < 0 || Eq < 0.0f || EM < 0 || eV < 0;
    }

    private static boolean Is(int i) {
        return i == 0 || i == 8 || i == 4;
    }

    public static int PLq(Context context) {
        return ((Integer) nO(context).second).intValue();
    }

    public static int VH(Context context) {
        Is(context);
        return vDE;
    }

    public static boolean YWK(Context context) {
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_mainBuiltInDisplayCutout", "string", "android");
            String string = identifier > 0 ? resources.getString(identifier) : null;
            return string != null && !TextUtils.isEmpty(string);
        } catch (Exception unused) {
        }
    }

    public static float bTR(Context context) {
        Is(context, true);
        return Is;
    }

    public static int eAq(Context context) {
        return ((Integer) nO(context).first).intValue();
    }

    public static int eV(Context context) {
        Is(context);
        return eV;
    }

    public static Pair<Integer, Integer> nO(Context context) {
        if (context == null) {
            context = uQ.Is();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new Pair<>(Integer.valueOf(point.x), Integer.valueOf(point.y));
    }

    public static int rJU(Context context) {
        Is(context);
        return Eq(context, (float) eV);
    }

    public static boolean sWS(Context context) {
        String str = Build.MODEL;
        return str.equals("IN2010") || str.equals("IN2020") || str.equals("KB2000") || str.startsWith("ONEPLUS");
    }

    public static boolean uQ(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    public static boolean vZ(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) loadClass.getMethod("hasNotchInScreen", (Class[]) null).invoke(loadClass, (Object[]) null)).booleanValue();
        } catch (ClassNotFoundException | Exception | NoSuchMethodException unused) {
            return false;
        }
    }

    public static int Eq(Context context, float f) {
        Is(context, true);
        float bTR2 = bTR(context);
        if (bTR2 <= 0.0f) {
            bTR2 = 1.0f;
        }
        return (int) ((f / bTR2) + 0.5f);
    }

    public static void Is(Context context) {
        Is(context, false);
    }

    public static int vDE(Context context, float f) {
        if (f == 0.0f) {
            return 0;
        }
        return Float.valueOf(Is(context, f, true)).intValue();
    }

    public static boolean EM(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static void Is(Context context, boolean z) {
        Context Is2 = context == null ? uQ.Is() : context;
        if (Is2 != null) {
            rJU = (WindowManager) Is2.getSystemService("window");
            if (Eq() || z) {
                DisplayMetrics displayMetrics = Is2.getResources().getDisplayMetrics();
                Is = displayMetrics.density;
                vDE = displayMetrics.densityDpi;
                Eq = displayMetrics.scaledDensity;
                EM = displayMetrics.widthPixels;
                eV = displayMetrics.heightPixels;
            }
            if (context != null && context.getResources() != null && context.getResources().getConfiguration() != null) {
                if (context.getResources().getConfiguration().orientation == 1) {
                    int i = EM;
                    int i2 = eV;
                    if (i > i2) {
                        EM = i2;
                        eV = i;
                        return;
                    }
                    return;
                }
                int i3 = EM;
                int i4 = eV;
                if (i3 < i4) {
                    EM = i4;
                    eV = i3;
                }
            }
        }
    }

    public static void bTR(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
    }

    public static void eV(View view) {
        if (view != null) {
            final WeakReference weakReference = new WeakReference(view);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{1.0f, 0.0f});
            ofFloat.addListener(new AnimatorListenerAdapter() {
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    View view = (View) weakReference.get();
                    if (view != null) {
                        Ayh.Is(view, 8);
                        view.setAlpha(1.0f);
                    }
                }
            });
            ofFloat.setDuration(800);
            ofFloat.start();
        }
    }

    public static void rJU(View view) {
        if (view != null) {
            Is(view, 0);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{0.0f, 1.0f});
            ofFloat.addListener(new AnimatorListenerAdapter() {
                public void onAnimationStart(Animator animator) {
                    onAnimationEnd(animator);
                }
            });
            ofFloat.setDuration(300);
            ofFloat.start();
        }
    }

    public static int[] vDE(Context context) {
        if (context == null) {
            return null;
        }
        if (rJU == null) {
            rJU = (WindowManager) uQ.Is().getSystemService("window");
        }
        int[] iArr = new int[2];
        WindowManager windowManager = rJU;
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            try {
                Point point = new Point();
                Display.class.getMethod("getRealSize", new Class[]{Point.class}).invoke(defaultDisplay, new Object[]{point});
                i = point.x;
                i2 = point.y;
            } catch (Exception unused) {
            }
            iArr[0] = i;
            iArr[1] = i2;
        }
        if (iArr[0] <= 0 || iArr[1] <= 0) {
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            iArr[0] = displayMetrics2.widthPixels;
            iArr[1] = displayMetrics2.heightPixels;
        }
        return iArr;
    }

    public static boolean EM(Activity activity) {
        DisplayCutout displayCutout;
        try {
            WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                displayCutout = rootWindowInsets.getDisplayCutout();
                eAq = false;
            } else {
                displayCutout = null;
            }
            if (displayCutout != null) {
                return true;
            }
            return false;
        } catch (Exception e) {
            ySz.Eq("UIUtils", e.getMessage());
            return false;
        }
    }

    public static int Eq(Context context) {
        Is(context);
        return EM;
    }

    @Nullable
    public static int[] Eq(View view) {
        if (view == null) {
            return null;
        }
        return new int[]{view.getWidth(), view.getHeight()};
    }

    public static boolean Eq(Activity activity) {
        if (nO == null) {
            synchronized (PLq) {
                try {
                    if (nO == null) {
                        String Is2 = Is.Is("cutout_devices", "");
                        String str = Build.MODEL;
                        boolean z = false;
                        if (!TextUtils.isEmpty(Is2) && !TextUtils.isEmpty(str)) {
                            JSONArray jSONArray = new JSONArray(Is2);
                            for (int i = 0; i < jSONArray.length(); i++) {
                                if (str.equals(jSONArray.getString(i))) {
                                    nO = Boolean.TRUE;
                                    return true;
                                }
                            }
                        }
                        if (EM(activity) || Is("ro.miui.notch", activity) == 1 || vZ(activity) || uQ(activity) || Bm(activity) || sWS(activity) || YWK(activity)) {
                            z = true;
                        }
                        nO = Boolean.valueOf(z);
                    }
                } catch (Exception e) {
                    ySz.Eq("UIUtils", e.getMessage());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return nO.booleanValue();
    }

    public static float Is(Context context, float f) {
        Is(context);
        return Da(context) * f;
    }

    public static float Is(Context context, float f, boolean z) {
        Is(context);
        return (bTR(context) * f) + (z ? 0.5f : 0.0f);
    }

    public static int[] vDE(View view) {
        if (view == null) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    @Nullable
    public static int[] Is(View view) {
        if (view == null || view.getVisibility() != 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static void vDE(Activity activity) {
        if (activity != null) {
            try {
                activity.getWindow().getDecorView().setSystemUiVisibility(1792);
                activity.getWindow().clearFlags(1792);
            } catch (Exception unused) {
            }
        }
    }

    public static void Is(View view, int i) {
        if (view != null && view.getVisibility() != i && Is(i)) {
            view.setVisibility(i);
        }
    }

    public static boolean vDE() {
        return eAq;
    }

    private static Bitmap vDE(rJU rju) {
        if (rju == null) {
            return null;
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(rju.getWidth(), rju.getHeight(), Bitmap.Config.RGB_565);
            rju.draw(new Canvas(createBitmap));
            return createBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void Is(TextView textView, CharSequence charSequence) {
        if (textView != null && !TextUtils.isEmpty(charSequence)) {
            textView.setText(charSequence);
        }
    }

    /* access modifiers changed from: private */
    public static void Eq(feP fep, String str, String str2, Bitmap bitmap, String str3, long j) {
        if (bitmap != null) {
            try {
                if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                    if (!bitmap.isRecycled()) {
                        final Bitmap bitmap2 = bitmap;
                        final String str4 = str3;
                        final long j2 = j;
                        final feP fep2 = fep;
                        Eq.Is(System.currentTimeMillis(), fep, str, str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                            public JSONObject Is() {
                                try {
                                    int Is2 = Ayh.Is(bitmap2);
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("url", str4);
                                    long j = j2;
                                    if (j != -1) {
                                        jSONObject.put("page_id", j);
                                    }
                                    jSONObject.put("render_type", "h5");
                                    int i = 0;
                                    jSONObject.put("render_type_2", 0);
                                    if (Is2 == 100) {
                                        i = 1;
                                    }
                                    jSONObject.put("is_blank", i);
                                    jSONObject.put("is_playable", SSI.vDE(fep2) ? 1 : 0);
                                    jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Is(fep2) ? 1 : 0);
                                    JSONObject jSONObject2 = new JSONObject();
                                    try {
                                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                                        return jSONObject2;
                                    } catch (JSONException unused) {
                                        return jSONObject2;
                                    }
                                } catch (JSONException unused2) {
                                    return null;
                                }
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                ySz.Eq("UIUtils", "(Developers can ignore this detection exception)checkWebViewIsTransparent->throwable ex>>>".concat(String.valueOf(th)));
            }
        }
    }

    public static void Is(View view, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Is(view, (ViewGroup.MarginLayoutParams) layoutParams, i, i2, i3, i4);
        }
    }

    private static ArrayList<Integer> vDE(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = width * height;
            int[] iArr = new int[i];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = iArr[i2];
                arrayList.add(Integer.valueOf(Color.rgb((16711680 & i3) >> 16, (65280 & i3) >> 8, i3 & 255)));
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void Is(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4) {
        if (view != null && marginLayoutParams != null) {
            if (marginLayoutParams.leftMargin != i || marginLayoutParams.topMargin != i2 || marginLayoutParams.rightMargin != i3 || marginLayoutParams.bottomMargin != i4) {
                if (i != -3) {
                    marginLayoutParams.leftMargin = i;
                }
                if (i2 != -3) {
                    marginLayoutParams.topMargin = i2;
                }
                if (i3 != -3) {
                    marginLayoutParams.rightMargin = i3;
                }
                if (i4 != -3) {
                    marginLayoutParams.bottomMargin = i4;
                }
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    private static Bitmap Is(WebView webView) {
        Bitmap bitmap = null;
        try {
            Picture capturePicture = webView.capturePicture();
            bitmap = Bitmap.createBitmap(capturePicture.getWidth(), capturePicture.getHeight(), Bitmap.Config.ARGB_8888);
            capturePicture.draw(new Canvas(bitmap));
            return bitmap;
        } catch (Throwable th) {
            ySz.Eq("UIUtils", th.getMessage());
            return bitmap;
        }
    }

    public static void vDE(View view, final float f) {
        if (view != null && f > 0.0f) {
            view.setOutlineProvider(new ViewOutlineProvider() {
                public void getOutline(View view, Outline outline) {
                    if (outline != null) {
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), f);
                    }
                }
            });
            view.setClipToOutline(true);
        }
    }

    public static float Is() {
        float f = VH;
        if (f > 0.0f) {
            return f;
        }
        Resources resources = uQ.Is().getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier <= 0) {
            return 0.0f;
        }
        float dimensionPixelSize = (float) resources.getDimensionPixelSize(identifier);
        VH = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static void Is(Activity activity) {
        if (activity != null && !activity.isFinishing()) {
            try {
                activity.getWindow().getDecorView().setSystemUiVisibility(3846);
                activity.getWindow().addFlags(1792);
            } catch (Exception e) {
                ySz.Eq("UIUtils", e.getMessage());
            }
        }
    }

    public static int Is(String str, Activity activity) {
        if (!SSI.eV()) {
            return 0;
        }
        try {
            Class<?> loadClass = activity.getClassLoader().loadClass("android.os.SystemProperties");
            return ((Integer) loadClass.getMethod("getInt", new Class[]{String.class, Integer.TYPE}).invoke(loadClass, new Object[]{new String(str), 0})).intValue();
        } catch (ClassNotFoundException e) {
            ySz.Eq("UIUtils", e.getMessage());
            return 0;
        } catch (NoSuchMethodException e2) {
            ySz.Eq("UIUtils", e2.getMessage());
            return 0;
        } catch (IllegalAccessException e3) {
            ySz.Eq("UIUtils", e3.getMessage());
            return 0;
        } catch (IllegalArgumentException e4) {
            ySz.Eq("UIUtils", e4.getMessage());
            return 0;
        } catch (InvocationTargetException e5) {
            ySz.Eq("UIUtils", e5.getMessage());
            return 0;
        }
    }

    public static void Is(View view, View.OnClickListener onClickListener, String str) {
        if (view == null) {
            ySz.Eq("OnclickListener ", str + " is null , can not set OnClickListener !!!");
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    public static void Is(View view, View.OnTouchListener onTouchListener, String str) {
        if (view == null) {
            ySz.Eq("OnTouchListener ", str + " is null , can not set OnTouchListener !!!");
            return;
        }
        view.setOnTouchListener(onTouchListener);
    }

    public static void Is(View view, float f) {
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public static void Is(TextView textView, YWK ywk, feP fep) {
        Is(textView, ywk, fep, 14);
    }

    public static void Is(TextView textView, YWK ywk, feP fep, int i) {
        Is(textView, ywk, (fep == null || fep.Ucx() == null) ? -1.0d : fep.Ucx().EM(), i);
    }

    public static void Is(TextView textView, YWK ywk, double d, int i) {
        if (d == -1.0d) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            ywk.setVisibility(8);
            return;
        }
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f", new Object[]{Double.valueOf(d)}));
        }
        Is(ywk, d, i);
    }

    public static void Is(YWK ywk, double d, int i) {
        if (d < 0.0d) {
            ywk.setVisibility(8);
            return;
        }
        ywk.setVisibility(0);
        ywk.Is(d, i);
    }

    public static Bitmap Is(rJU rju) {
        WebView webView = rju.getWebView();
        int layerType = webView.getLayerType();
        webView.setLayerType(1, (Paint) null);
        Bitmap vDE2 = vDE(rju);
        if (vDE2 == null) {
            vDE2 = Is(webView);
        }
        webView.setLayerType(layerType, (Paint) null);
        if (vDE2 == null) {
            return null;
        }
        return EM.Is(vDE2, vDE2.getWidth() / 6, vDE2.getHeight() / 6);
    }

    public static void Is(feP fep, String str, String str2, Bitmap bitmap, String str3, long j) {
        final feP fep2 = fep;
        final String str4 = str;
        final String str5 = str2;
        final Bitmap bitmap2 = bitmap;
        final String str6 = str3;
        final long j2 = j;
        jT.vDE(new Da("startCheckPlayableStatusPercentage") {
            public void run() {
                Ayh.Eq(fep2, str4, str5, bitmap2, str6, j2);
            }
        }, 10);
    }

    public static int Is(Bitmap bitmap) {
        try {
            ArrayList<Integer> vDE2 = vDE(bitmap);
            if (vDE2 == null) {
                return -1;
            }
            HashMap hashMap = new HashMap();
            Iterator<Integer> it2 = vDE2.iterator();
            while (it2.hasNext()) {
                Integer next = it2.next();
                if (hashMap.containsKey(next)) {
                    Integer valueOf = Integer.valueOf(((Integer) hashMap.get(next)).intValue() + 1);
                    hashMap.remove(next);
                    hashMap.put(next, valueOf);
                } else {
                    hashMap.put(next, 1);
                }
            }
            int i = 0;
            int i2 = 0;
            for (Map.Entry entry : hashMap.entrySet()) {
                int intValue = ((Integer) entry.getValue()).intValue();
                if (i2 < intValue) {
                    i = ((Integer) entry.getKey()).intValue();
                    i2 = intValue;
                }
            }
            if (i == 0) {
                return -1;
            }
            return (int) ((((float) i2) / (((float) (bitmap.getWidth() * bitmap.getHeight())) * 1.0f)) * 100.0f);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static boolean Is(float f, float f2, Context context) {
        if (!(f == -1.0f || f2 == -1.0f)) {
            if (bTR == null) {
                bTR = ViewConfiguration.get(context);
            }
            if (Da == -1) {
                Da = bTR.getScaledTouchSlop();
            }
            if (f - f2 > ((float) Da)) {
                return true;
            }
        }
        return false;
    }

    public static void Is(boolean z) {
        nO = Boolean.valueOf(z);
    }
}
