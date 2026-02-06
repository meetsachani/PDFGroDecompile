package oOOO0O0O.o00o0oO;

/* renamed from: oOOO0O0O.o00o0oO.OooOO0O  reason: case insensitive filesystem */
public abstract /* synthetic */ class C2903OooOO0O {
    public static final /* synthetic */ int[] DxDJysLV5r;
    public static final /* synthetic */ int[] HISPj7KHQ7;
    public static final /* synthetic */ int[] Wja3o2vx62;
    public static final /* synthetic */ int[] eyd3OXAZgV;

    /* JADX WARNING: Can't wrap try/catch for region: R(33:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|(2:19|20)|21|23|24|(2:25|26)|27|29|30|31|32|33|34|35|36|37|38|39|41|42|(2:43|44)|45|47) */
    /* JADX WARNING: Can't wrap try/catch for region: R(37:0|1|2|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|(2:19|20)|21|23|24|25|26|27|29|30|31|32|33|34|35|36|37|38|39|41|42|43|44|45|47) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0034 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x004e */
    /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0067 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x006f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0077 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x007f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x0098 */
    static {
        /*
            androidx.work.WorkInfo$State[] r0 = androidx.work.WorkInfo$State.values()
            int r0 = r0.length
            int[] r0 = new int[r0]
            r1 = 1
            androidx.work.WorkInfo$State r2 = androidx.work.WorkInfo$State.ENQUEUED     // Catch:{ NoSuchFieldError -> 0x0010 }
            int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
            r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
        L_0x0010:
            r2 = 2
            androidx.work.WorkInfo$State r3 = androidx.work.WorkInfo$State.RUNNING     // Catch:{ NoSuchFieldError -> 0x0019 }
            int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
            r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
        L_0x0019:
            r3 = 3
            androidx.work.WorkInfo$State r4 = androidx.work.WorkInfo$State.SUCCEEDED     // Catch:{ NoSuchFieldError -> 0x0022 }
            int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
            r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
        L_0x0022:
            r4 = 4
            androidx.work.WorkInfo$State r5 = androidx.work.WorkInfo$State.FAILED     // Catch:{ NoSuchFieldError -> 0x002b }
            int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
            r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
        L_0x002b:
            r5 = 5
            androidx.work.WorkInfo$State r6 = androidx.work.WorkInfo$State.BLOCKED     // Catch:{ NoSuchFieldError -> 0x0034 }
            int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
            r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
        L_0x0034:
            androidx.work.WorkInfo$State r6 = androidx.work.WorkInfo$State.CANCELLED     // Catch:{ NoSuchFieldError -> 0x003d }
            int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
            r7 = 6
            r0[r6] = r7     // Catch:{ NoSuchFieldError -> 0x003d }
        L_0x003d:
            HISPj7KHQ7 = r0
            androidx.work.BackoffPolicy[] r0 = androidx.work.BackoffPolicy.values()
            int r0 = r0.length
            int[] r0 = new int[r0]
            androidx.work.BackoffPolicy r6 = androidx.work.BackoffPolicy.EXPONENTIAL     // Catch:{ NoSuchFieldError -> 0x004e }
            int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
            r0[r6] = r1     // Catch:{ NoSuchFieldError -> 0x004e }
        L_0x004e:
            androidx.work.BackoffPolicy r6 = androidx.work.BackoffPolicy.LINEAR     // Catch:{ NoSuchFieldError -> 0x0056 }
            int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0056 }
            r0[r6] = r2     // Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            Wja3o2vx62 = r0
            androidx.work.NetworkType[] r0 = androidx.work.NetworkType.values()
            int r0 = r0.length
            int[] r0 = new int[r0]
            androidx.work.NetworkType r6 = androidx.work.NetworkType.NOT_REQUIRED     // Catch:{ NoSuchFieldError -> 0x0067 }
            int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0067 }
            r0[r6] = r1     // Catch:{ NoSuchFieldError -> 0x0067 }
        L_0x0067:
            androidx.work.NetworkType r6 = androidx.work.NetworkType.CONNECTED     // Catch:{ NoSuchFieldError -> 0x006f }
            int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x006f }
            r0[r6] = r2     // Catch:{ NoSuchFieldError -> 0x006f }
        L_0x006f:
            androidx.work.NetworkType r6 = androidx.work.NetworkType.UNMETERED     // Catch:{ NoSuchFieldError -> 0x0077 }
            int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0077 }
            r0[r6] = r3     // Catch:{ NoSuchFieldError -> 0x0077 }
        L_0x0077:
            androidx.work.NetworkType r3 = androidx.work.NetworkType.NOT_ROAMING     // Catch:{ NoSuchFieldError -> 0x007f }
            int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x007f }
            r0[r3] = r4     // Catch:{ NoSuchFieldError -> 0x007f }
        L_0x007f:
            androidx.work.NetworkType r3 = androidx.work.NetworkType.METERED     // Catch:{ NoSuchFieldError -> 0x0087 }
            int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0087 }
            r0[r3] = r5     // Catch:{ NoSuchFieldError -> 0x0087 }
        L_0x0087:
            eyd3OXAZgV = r0
            androidx.work.OutOfQuotaPolicy[] r0 = androidx.work.OutOfQuotaPolicy.values()
            int r0 = r0.length
            int[] r0 = new int[r0]
            androidx.work.OutOfQuotaPolicy r3 = androidx.work.OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST     // Catch:{ NoSuchFieldError -> 0x0098 }
            int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0098 }
            r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0098 }
        L_0x0098:
            androidx.work.OutOfQuotaPolicy r1 = androidx.work.OutOfQuotaPolicy.DROP_WORK_REQUEST     // Catch:{ NoSuchFieldError -> 0x00a0 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a0 }
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a0 }
        L_0x00a0:
            DxDJysLV5r = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0oO.C2903OooOO0O.<clinit>():void");
    }
}
