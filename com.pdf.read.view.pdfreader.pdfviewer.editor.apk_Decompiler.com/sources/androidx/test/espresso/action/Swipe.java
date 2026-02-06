package androidx.test.espresso.action;

import androidx.test.espresso.UiController;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.Array;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public enum Swipe {
    FAST {
        public Swiper$Status sendSwipe(UiController uiController, float[] fArr, float[] fArr2, float[] fArr3) {
            return Swipe.sendLinearSwipe(uiController, fArr, fArr2, fArr3, Swipe.SWIPE_FAST_DURATION_MS);
        }
    },
    SLOW {
        public Swiper$Status sendSwipe(UiController uiController, float[] fArr, float[] fArr2, float[] fArr3) {
            return Swipe.sendLinearSwipe(uiController, fArr, fArr2, fArr3, 1500);
        }
    };
    
    private static final int SWIPE_EVENT_COUNT = 10;
    private static final int SWIPE_FAST_DURATION_MS = 150;
    private static final int SWIPE_SLOW_DURATION_MS = 1500;
    private static final String TAG = null;

    static {
        TAG = "Swipe";
    }

    private static String badElementIndex(int i, int i2, String str) {
        if (i < 0) {
            return str + " (" + i + ") must not be negative";
        } else if (i2 >= 0) {
            return str + " (" + i + ") must be less than size (" + i2 + ")";
        } else {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "negative size: "));
        }
    }

    private static int checkElementIndex(int i, int i2) {
        return checkElementIndex(i, i2, FirebaseAnalytics.Param.INDEX);
    }

    private static float[][] interpolate(float[] fArr, float[] fArr2, int i) {
        checkElementIndex(1, fArr.length);
        checkElementIndex(1, fArr2.length);
        int[] iArr = new int[2];
        iArr[1] = 2;
        iArr[0] = i;
        float[][] fArr3 = (float[][]) Array.newInstance(Float.TYPE, iArr);
        for (int i2 = 1; i2 < i + 1; i2++) {
            float[] fArr4 = fArr3[i2 - 1];
            float f = fArr[0];
            float f2 = (float) i2;
            float f3 = ((float) i) + 2.0f;
            fArr4[0] = (((fArr2[0] - f) * f2) / f3) + f;
            float f4 = fArr[1];
            fArr4[1] = (((fArr2[1] - f4) * f2) / f3) + f4;
        }
        return fArr3;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:14|15|16|(2:19|17)|28|20) */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r0 = androidx.test.espresso.action.Swiper$Status.FAILURE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x007c, code lost:
        r1 = r13.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0084, code lost:
        if (r1.hasNext() != false) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0086, code lost:
        ((android.view.MotionEvent) r1.next()).recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0090, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0091, code lost:
        r1 = r13.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0099, code lost:
        if (r1.hasNext() != false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x009b, code lost:
        ((android.view.MotionEvent) r1.next()).recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00a5, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0056, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x007a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.test.espresso.action.Swiper$Status sendLinearSwipe(androidx.test.espresso.UiController r16, float[] r17, float[] r18, float[] r19, int r20) {
        /*
            r0 = r18
            r16.getClass()
            r17.getClass()
            r18.getClass()
            r19.getClass()
            r1 = 10
            r7 = r17
            float[][] r1 = interpolate(r7, r0, r1)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            r14 = 0
            r15 = 1
            r17.getClass()
            r19.getClass()
            long r4 = android.os.SystemClock.uptimeMillis()
            r11 = 0
            r8 = r19[r11]
            r2 = 1
            r9 = r19[r2]
            r6 = 0
            r2 = r4
            r7 = r17
            r10 = r14
            r12 = r15
            android.view.MotionEvent r2 = androidx.test.espresso.action.MotionEvents.HISPj7KHQ7(r2, r4, r6, r7, r8, r9, r10, r11, r12)
            r13.add(r2)
            int r3 = r1.length     // Catch:{ Exception -> 0x007a }
            int r3 = r20 / r3
            long r3 = (long) r3     // Catch:{ Exception -> 0x007a }
            long r5 = r2.getDownTime()     // Catch:{ Exception -> 0x007a }
            int r7 = r1.length     // Catch:{ Exception -> 0x007a }
        L_0x0043:
            if (r14 >= r7) goto L_0x0058
            r8 = r1[r14]     // Catch:{ Exception -> 0x007a }
            long r5 = r5 + r3
            r8.getClass()     // Catch:{ Exception -> 0x007a }
            r9 = 2
            android.view.MotionEvent r8 = androidx.test.espresso.action.MotionEvents.Wja3o2vx62(r2, r5, r9, r8)     // Catch:{ Exception -> 0x007a }
            r13.add(r8)     // Catch:{ Exception -> 0x007a }
            int r14 = r14 + 1
            goto L_0x0043
        L_0x0056:
            r0 = move-exception
            goto L_0x0091
        L_0x0058:
            long r5 = r5 + r3
            android.view.MotionEvent r0 = androidx.test.espresso.action.MotionEvents.Wja3o2vx62(r2, r5, r15, r0)     // Catch:{ Exception -> 0x007a }
            r13.add(r0)     // Catch:{ Exception -> 0x007a }
            r16.HISPj7KHQ7()     // Catch:{ Exception -> 0x007a }
            java.util.Iterator r0 = r13.iterator()
        L_0x0067:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0077
            java.lang.Object r1 = r0.next()
            android.view.MotionEvent r1 = (android.view.MotionEvent) r1
            r1.recycle()
            goto L_0x0067
        L_0x0077:
            androidx.test.espresso.action.Swiper$Status r0 = androidx.test.espresso.action.Swiper$Status.SUCCESS
            return r0
        L_0x007a:
            androidx.test.espresso.action.Swiper$Status r0 = androidx.test.espresso.action.Swiper$Status.FAILURE     // Catch:{ all -> 0x0056 }
            java.util.Iterator r1 = r13.iterator()
        L_0x0080:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0090
            java.lang.Object r2 = r1.next()
            android.view.MotionEvent r2 = (android.view.MotionEvent) r2
            r2.recycle()
            goto L_0x0080
        L_0x0090:
            return r0
        L_0x0091:
            java.util.Iterator r1 = r13.iterator()
        L_0x0095:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00a5
            java.lang.Object r2 = r1.next()
            android.view.MotionEvent r2 = (android.view.MotionEvent) r2
            r2.recycle()
            goto L_0x0095
        L_0x00a5:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.test.espresso.action.Swipe.sendLinearSwipe(androidx.test.espresso.UiController, float[], float[], float[], int):androidx.test.espresso.action.Swiper$Status");
    }

    private static int checkElementIndex(int i, int i2, String str) {
        if (i >= 0 && i < i2) {
            return i;
        }
        throw new IndexOutOfBoundsException(badElementIndex(i, i2, str));
    }
}
