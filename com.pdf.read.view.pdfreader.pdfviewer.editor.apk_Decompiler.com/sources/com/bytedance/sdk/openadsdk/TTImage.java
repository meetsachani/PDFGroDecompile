package com.bytedance.sdk.openadsdk;

public class TTImage {
    private double EM;
    private final String Eq;
    private final int Is;
    private final int vDE;

    public TTImage(int i, int i2, String str, double d) {
        this.Is = i;
        this.vDE = i2;
        this.Eq = str;
        this.EM = d;
    }

    public double getDuration() {
        return this.EM;
    }

    public int getHeight() {
        return this.Is;
    }

    public String getImageUrl() {
        return this.Eq;
    }

    public int getWidth() {
        return this.vDE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0008, code lost:
        r0 = r1.Eq;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isValid() {
        /*
            r1 = this;
            int r0 = r1.Is
            if (r0 <= 0) goto L_0x0014
            int r0 = r1.vDE
            if (r0 <= 0) goto L_0x0014
            java.lang.String r0 = r1.Eq
            if (r0 == 0) goto L_0x0014
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0014
            r0 = 1
            return r0
        L_0x0014:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.TTImage.isValid():boolean");
    }

    public TTImage(int i, int i2, String str) {
        this(i, i2, str, 0.0d);
    }
}
