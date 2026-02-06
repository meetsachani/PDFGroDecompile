package com.facebook.appevents.codeless.internal;

import android.widget.TextView;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

public final class SensitiveUserDataUtils {
    @NotNull
    public static final SensitiveUserDataUtils INSTANCE = new Object();

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0037 A[Catch:{ all -> 0x0030, all -> 0x00db }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0061 A[Catch:{ all -> 0x0030, all -> 0x00db }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0082 A[Catch:{ all -> 0x0030, all -> 0x00db }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00a2 A[Catch:{ all -> 0x0030, all -> 0x00db }] */
    /* JADX WARNING: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean isSensitiveUserData(@org.jetbrains.annotations.Nullable android.view.View r7) {
        /*
            java.lang.Class<com.facebook.appevents.codeless.internal.SensitiveUserDataUtils> r0 = com.facebook.appevents.codeless.internal.SensitiveUserDataUtils.class
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r0)
            r2 = 0
            if (r1 == 0) goto L_0x000a
            return r2
        L_0x000a:
            boolean r1 = r7 instanceof android.widget.TextView     // Catch:{ all -> 0x00db }
            if (r1 == 0) goto L_0x00de
            com.facebook.appevents.codeless.internal.SensitiveUserDataUtils r1 = INSTANCE     // Catch:{ all -> 0x00db }
            r3 = r7
            android.widget.TextView r3 = (android.widget.TextView) r3     // Catch:{ all -> 0x00db }
            r1.getClass()     // Catch:{ all -> 0x00db }
            boolean r4 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r1)     // Catch:{ all -> 0x00db }
            r5 = 1
            if (r4 == 0) goto L_0x001f
        L_0x001d:
            r1 = r2
            goto L_0x0035
        L_0x001f:
            int r4 = r3.getInputType()     // Catch:{ all -> 0x0030 }
            r6 = 128(0x80, float:1.794E-43)
            if (r4 != r6) goto L_0x0029
            r1 = r5
            goto L_0x0035
        L_0x0029:
            android.text.method.TransformationMethod r3 = r3.getTransformationMethod()     // Catch:{ all -> 0x0030 }
            boolean r1 = r3 instanceof android.text.method.PasswordTransformationMethod     // Catch:{ all -> 0x0030 }
            goto L_0x0035
        L_0x0030:
            r3 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r3, r1)     // Catch:{ all -> 0x00db }
            goto L_0x001d
        L_0x0035:
            if (r1 != 0) goto L_0x00dd
            com.facebook.appevents.codeless.internal.SensitiveUserDataUtils r1 = INSTANCE     // Catch:{ all -> 0x00db }
            r3 = r7
            android.widget.TextView r3 = (android.widget.TextView) r3     // Catch:{ all -> 0x00db }
            boolean r3 = r1.HISPj7KHQ7(r3)     // Catch:{ all -> 0x00db }
            if (r3 != 0) goto L_0x00dd
            r3 = r7
            android.widget.TextView r3 = (android.widget.TextView) r3     // Catch:{ all -> 0x00db }
            r1.getClass()     // Catch:{ all -> 0x00db }
            boolean r4 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r1)     // Catch:{ all -> 0x00db }
            if (r4 == 0) goto L_0x0050
        L_0x004e:
            r1 = r2
            goto L_0x005f
        L_0x0050:
            int r1 = r3.getInputType()     // Catch:{ all -> 0x005a }
            r3 = 96
            if (r1 != r3) goto L_0x004e
            r1 = r5
            goto L_0x005f
        L_0x005a:
            r3 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r3, r1)     // Catch:{ all -> 0x00db }
            goto L_0x004e
        L_0x005f:
            if (r1 != 0) goto L_0x00dd
            com.facebook.appevents.codeless.internal.SensitiveUserDataUtils r1 = INSTANCE     // Catch:{ all -> 0x00db }
            r3 = r7
            android.widget.TextView r3 = (android.widget.TextView) r3     // Catch:{ all -> 0x00db }
            r1.getClass()     // Catch:{ all -> 0x00db }
            boolean r4 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r1)     // Catch:{ all -> 0x00db }
            if (r4 == 0) goto L_0x0071
        L_0x006f:
            r1 = r2
            goto L_0x0080
        L_0x0071:
            int r1 = r3.getInputType()     // Catch:{ all -> 0x007b }
            r3 = 112(0x70, float:1.57E-43)
            if (r1 != r3) goto L_0x006f
            r1 = r5
            goto L_0x0080
        L_0x007b:
            r3 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r3, r1)     // Catch:{ all -> 0x00db }
            goto L_0x006f
        L_0x0080:
            if (r1 != 0) goto L_0x00dd
            com.facebook.appevents.codeless.internal.SensitiveUserDataUtils r1 = INSTANCE     // Catch:{ all -> 0x00db }
            r3 = r7
            android.widget.TextView r3 = (android.widget.TextView) r3     // Catch:{ all -> 0x00db }
            r1.getClass()     // Catch:{ all -> 0x00db }
            boolean r4 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r1)     // Catch:{ all -> 0x00db }
            if (r4 == 0) goto L_0x0092
        L_0x0090:
            r1 = r2
            goto L_0x00a0
        L_0x0092:
            int r1 = r3.getInputType()     // Catch:{ all -> 0x009b }
            r3 = 3
            if (r1 != r3) goto L_0x0090
            r1 = r5
            goto L_0x00a0
        L_0x009b:
            r3 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r3, r1)     // Catch:{ all -> 0x00db }
            goto L_0x0090
        L_0x00a0:
            if (r1 != 0) goto L_0x00dd
            com.facebook.appevents.codeless.internal.SensitiveUserDataUtils r1 = INSTANCE     // Catch:{ all -> 0x00db }
            android.widget.TextView r7 = (android.widget.TextView) r7     // Catch:{ all -> 0x00db }
            r1.getClass()     // Catch:{ all -> 0x00db }
            boolean r3 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r1)     // Catch:{ all -> 0x00db }
            if (r3 == 0) goto L_0x00b1
        L_0x00af:
            r7 = r2
            goto L_0x00d8
        L_0x00b1:
            int r3 = r7.getInputType()     // Catch:{ all -> 0x00d3 }
            r4 = 32
            if (r3 != r4) goto L_0x00bb
            r7 = r5
            goto L_0x00d8
        L_0x00bb:
            java.lang.String r7 = com.facebook.appevents.codeless.internal.ViewHierarchy.getTextOfView(r7)     // Catch:{ all -> 0x00d3 }
            if (r7 == 0) goto L_0x00af
            int r3 = r7.length()     // Catch:{ all -> 0x00d3 }
            if (r3 != 0) goto L_0x00c8
            goto L_0x00af
        L_0x00c8:
            java.util.regex.Pattern r3 = android.util.Patterns.EMAIL_ADDRESS     // Catch:{ all -> 0x00d3 }
            java.util.regex.Matcher r7 = r3.matcher(r7)     // Catch:{ all -> 0x00d3 }
            boolean r7 = r7.matches()     // Catch:{ all -> 0x00d3 }
            goto L_0x00d8
        L_0x00d3:
            r7 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r7, r1)     // Catch:{ all -> 0x00db }
            goto L_0x00af
        L_0x00d8:
            if (r7 == 0) goto L_0x00de
            goto L_0x00dd
        L_0x00db:
            r7 = move-exception
            goto L_0x00df
        L_0x00dd:
            r2 = r5
        L_0x00de:
            return r2
        L_0x00df:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r7, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.codeless.internal.SensitiveUserDataUtils.isSensitiveUserData(android.view.View):boolean");
    }

    public final boolean HISPj7KHQ7(TextView textView) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            String replace = new Regex("\\s").replace((CharSequence) ViewHierarchy.getTextOfView(textView), "");
            int length = replace.length();
            if (length < 12) {
                return false;
            }
            if (length > 19) {
                return false;
            }
            int i = length - 1;
            int i2 = 0;
            boolean z = false;
            while (-1 < i) {
                char charAt = replace.charAt(i);
                if (!Character.isDigit(charAt)) {
                    return false;
                }
                int digit = Character.digit(charAt, 10);
                if (digit >= 0) {
                    if (z && (digit = digit * 2) > 9) {
                        digit = (digit % 10) + 1;
                    }
                    i2 += digit;
                    z = !z;
                    i--;
                } else {
                    throw new IllegalArgumentException("Char " + charAt + " is not a decimal digit");
                }
            }
            return i2 % 10 == 0;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }
}
