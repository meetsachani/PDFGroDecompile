package androidx.test.internal.util;

import android.os.Looper;
import androidx.test.internal.platform.ServiceLoaderWrapper;
import androidx.test.internal.platform.ThreadChecker;

public abstract class Checks {

    public static class ThreadCheckerSingleton {
        public static final /* synthetic */ int HISPj7KHQ7 = 0;
        /* access modifiers changed from: private */
        public static final ThreadChecker INSTANCE = ((ThreadChecker) ServiceLoaderWrapper.HISPj7KHQ7(ThreadChecker.class, new Object()));
    }

    public static void HISPj7KHQ7() {
        ((ThreadCheckerSingleton.AnonymousClass1) ThreadCheckerSingleton.INSTANCE).getClass();
        boolean equals = Thread.currentThread().equals(Looper.getMainLooper().getThread());
        Object[] objArr = {Thread.currentThread().getName()};
        if (!equals) {
            throw new IllegalStateException(eyd3OXAZgV("Method cannot be called off the main application thread (on: %s)", objArr));
        }
    }

    public static void Wja3o2vx62(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static String eyd3OXAZgV(String str, Object... objArr) {
        int indexOf;
        String valueOf = String.valueOf(str);
        StringBuilder sb = new StringBuilder((objArr.length * 16) + valueOf.length());
        int i = 0;
        int i2 = 0;
        while (i < objArr.length && (indexOf = valueOf.indexOf("%s", i2)) != -1) {
            sb.append(valueOf.substring(i2, indexOf));
            sb.append(objArr[i]);
            i2 = indexOf + 2;
            i++;
        }
        sb.append(valueOf.substring(i2));
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i3 = i + 1; i3 < objArr.length; i3++) {
                sb.append(", ");
                sb.append(objArr[i3]);
            }
            sb.append(']');
        }
        return sb.toString();
    }
}
