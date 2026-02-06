package com.facebook;

import com.facebook.internal.FeatureManager;
import com.facebook.internal.instrument.errorreport.ErrorReportHandler;
import java.util.Random;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class FacebookException extends RuntimeException {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    public static final long serialVersionUID = 1;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public FacebookException() {
    }

    /* access modifiers changed from: private */
    public static final void _init_$lambda$0(String str, boolean z) {
        if (z) {
            try {
                ErrorReportHandler.save(str);
            } catch (Exception unused) {
            }
        }
    }

    @NotNull
    public String toString() {
        String message = getMessage();
        return message == null ? "" : message;
    }

    public FacebookException(@Nullable String str) {
        super(str);
        Random random = new Random();
        if (str != null && FacebookSdk.isInitialized() && random.nextInt(100) > 50) {
            FeatureManager.checkFeature(FeatureManager.Feature.ErrorReport, new SJowARcXwM(str));
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public FacebookException(@org.jetbrains.annotations.Nullable java.lang.String r2, @org.jetbrains.annotations.NotNull java.lang.Object... r3) {
        /*
            r1 = this;
            java.lang.String r0 = "args"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            if (r2 == 0) goto L_0x0016
            int r0 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r0)
            int r0 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r0)
            java.lang.String r2 = java.lang.String.format(r2, r3)
            goto L_0x0017
        L_0x0016:
            r2 = 0
        L_0x0017:
            r1.<init>((java.lang.String) r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.FacebookException.<init>(java.lang.String, java.lang.Object[]):void");
    }

    public FacebookException(@Nullable String str, @Nullable Throwable th) {
        super(str, th);
    }

    public FacebookException(@Nullable Throwable th) {
        super(th);
    }
}
