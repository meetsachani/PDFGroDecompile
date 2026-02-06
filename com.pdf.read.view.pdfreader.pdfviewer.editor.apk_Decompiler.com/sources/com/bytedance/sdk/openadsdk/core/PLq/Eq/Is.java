package com.bytedance.sdk.openadsdk.core.PLq.Eq;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import java.util.HashSet;
import java.util.Set;

public class Is {
    public static final Set<String> Is = new HashSet<String>() {
        {
            add("image/jpeg");
            add("image/png");
            add("image/bmp");
            add("image/gif");
            add("image/jpg");
        }
    };
    public static Set<String> vDE = new HashSet<String>() {
        {
            add("application/x-javascript");
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$Is  reason: collision with other inner class name */
    public enum C0075Is {
        NONE,
        IMAGE,
        JAVASCRIPT
    }

    public enum vDE {
        HTML_RESOURCE,
        STATIC_RESOURCE,
        IFRAME_RESOURCE
    }

    @NonNull
    public static Point Is(Context context, int i, int i2, vDE vde) {
        if (context == null) {
            context = uQ.Is();
        }
        Point point = new Point(i, i2);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        int vDE2 = Ayh.vDE(context, (float) i);
        int vDE3 = Ayh.vDE(context, (float) i2);
        if (vDE2 <= width && vDE3 <= height) {
            return point;
        }
        Point point2 = new Point();
        if (vDE.HTML_RESOURCE == vde) {
            point2.x = Math.min(width, vDE2);
            point2.y = Math.min(height, vDE3);
        } else {
            float f = (float) vDE2;
            float f2 = f / ((float) width);
            float f3 = (float) vDE3;
            float f4 = f3 / ((float) height);
            if (f2 >= f4) {
                point2.x = width;
                point2.y = (int) (f3 / f2);
            } else {
                point2.x = (int) (f / f4);
                point2.y = height;
            }
        }
        int i3 = point2.x;
        if (i3 < 0 || point2.y < 0) {
            return point;
        }
        point2.x = Ayh.Eq(context, (float) i3);
        point2.y = Ayh.Eq(context, (float) point2.y);
        return point2;
    }
}
