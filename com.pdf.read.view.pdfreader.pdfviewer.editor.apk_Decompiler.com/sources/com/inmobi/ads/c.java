package com.inmobi.ads;

public abstract /* synthetic */ class c {
    public static final /* synthetic */ int[] a;

    /* JADX WARNING: Can't wrap try/catch for region: R(46:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|(2:43|44)|45|47) */
    /* JADX WARNING: Can't wrap try/catch for region: R(47:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|47) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0050 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005a */
    /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0064 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006e */
    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0078 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0082 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x008c */
    /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0096 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00a0 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00aa */
    /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00b4 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00be */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00c8 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00d2 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
    static {
        /*
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode[] r0 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.values()
            int r0 = r0.length
            int[] r0 = new int[r0]
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR     // Catch:{ NoSuchFieldError -> 0x0010 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
            r2 = 1
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
        L_0x0010:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE     // Catch:{ NoSuchFieldError -> 0x0019 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
            r2 = 2
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
        L_0x0019:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.REQUEST_INVALID     // Catch:{ NoSuchFieldError -> 0x0022 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
            r2 = 3
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
        L_0x0022:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.REQUEST_PENDING     // Catch:{ NoSuchFieldError -> 0x002b }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
            r2 = 4
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
        L_0x002b:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT     // Catch:{ NoSuchFieldError -> 0x0034 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
            r2 = 5
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
        L_0x0034:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.SERVER_ERROR     // Catch:{ NoSuchFieldError -> 0x003d }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
            r2 = 6
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
        L_0x003d:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.NO_FILL     // Catch:{ NoSuchFieldError -> 0x0046 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
            r2 = 7
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
        L_0x0046:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.AD_ACTIVE     // Catch:{ NoSuchFieldError -> 0x0050 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
            r2 = 8
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
        L_0x0050:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST     // Catch:{ NoSuchFieldError -> 0x005a }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
            r2 = 9
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005a }
        L_0x005a:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE     // Catch:{ NoSuchFieldError -> 0x0064 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
            r2 = 10
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
        L_0x0064:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES     // Catch:{ NoSuchFieldError -> 0x006e }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
            r2 = 11
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
        L_0x006e:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD     // Catch:{ NoSuchFieldError -> 0x0078 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
            r2 = 12
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
        L_0x0078:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED     // Catch:{ NoSuchFieldError -> 0x0082 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0082 }
            r2 = 13
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0082 }
        L_0x0082:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.GET_SIGNALS_CALLED_WHILE_LOADING     // Catch:{ NoSuchFieldError -> 0x008c }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008c }
            r2 = 14
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008c }
        L_0x008c:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING     // Catch:{ NoSuchFieldError -> 0x0096 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0096 }
            r2 = 15
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0096 }
        L_0x0096:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.INVALID_RESPONSE_IN_LOAD     // Catch:{ NoSuchFieldError -> 0x00a0 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a0 }
            r2 = 16
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a0 }
        L_0x00a0:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED     // Catch:{ NoSuchFieldError -> 0x00aa }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00aa }
            r2 = 17
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00aa }
        L_0x00aa:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.CALLED_FROM_WRONG_THREAD     // Catch:{ NoSuchFieldError -> 0x00b4 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
            r2 = 18
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
        L_0x00b4:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR     // Catch:{ NoSuchFieldError -> 0x00be }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00be }
            r2 = 19
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00be }
        L_0x00be:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.LOW_MEMORY     // Catch:{ NoSuchFieldError -> 0x00c8 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c8 }
            r2 = 20
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c8 }
        L_0x00c8:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.FEATURE_DISABLED     // Catch:{ NoSuchFieldError -> 0x00d2 }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d2 }
            r2 = 21
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d2 }
        L_0x00d2:
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.DEVICE_AUDIO_LEVEL_LOW     // Catch:{ NoSuchFieldError -> 0x00dc }
            int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00dc }
            r2 = 22
            r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00dc }
        L_0x00dc:
            a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.ads.c.<clinit>():void");
    }
}
