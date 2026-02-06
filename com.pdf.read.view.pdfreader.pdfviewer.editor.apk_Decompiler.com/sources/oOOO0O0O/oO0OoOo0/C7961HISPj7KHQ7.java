package oOOO0O0O.oO0OoOO0;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OoOO0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7961HISPj7KHQ7 {
    @Nullable
    private static Boolean isLottieCapable;
    @NotNull
    private static final Map<Integer, WeakReference<C7962Wja3o2vx62>> loadingViews = new LinkedHashMap();

    public static void HISPj7KHQ7(Activity activity) {
        C7962Wja3o2vx62 wja3o2vx62;
        C8255OooO0o0.OooOOO0(activity, "activity");
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(16908290);
        C8255OooO0o0.OooOO0(viewGroup);
        WeakReference weakReference = loadingViews.get(Integer.valueOf(viewGroup.hashCode()));
        if (weakReference != null && (wja3o2vx62 = (C7962Wja3o2vx62) weakReference.get()) != null) {
            wja3o2vx62.HISPj7KHQ7();
        }
    }

    public static void Wja3o2vx62(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(16908290);
        C8255OooO0o0.OooOO0(viewGroup);
        int hashCode = viewGroup.hashCode();
        Context context = viewGroup.getContext();
        Map<Integer, WeakReference<C7962Wja3o2vx62>> map = loadingViews;
        WeakReference weakReference = map.get(Integer.valueOf(hashCode));
        C7962Wja3o2vx62 wja3o2vx62 = weakReference != null ? (C7962Wja3o2vx62) weakReference.get() : null;
        boolean z = true;
        if (wja3o2vx62 != null) {
            Boolean bool = isLottieCapable;
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                int i = DeviceExtKt.HISPj7KHQ7;
            }
            wja3o2vx62.Wja3o2vx62(z);
        } else {
            C8255OooO0o0.OooOO0(context);
            wja3o2vx62 = new C7962Wja3o2vx62(context, viewGroup);
            Boolean bool2 = isLottieCapable;
            if (bool2 != null) {
                z = bool2.booleanValue();
            } else {
                int i2 = DeviceExtKt.HISPj7KHQ7;
            }
            wja3o2vx62.Wja3o2vx62(z);
            map.put(Integer.valueOf(hashCode), new WeakReference(wja3o2vx62));
        }
        wja3o2vx62.eyd3OXAZgV("dialog_loading");
    }
}
