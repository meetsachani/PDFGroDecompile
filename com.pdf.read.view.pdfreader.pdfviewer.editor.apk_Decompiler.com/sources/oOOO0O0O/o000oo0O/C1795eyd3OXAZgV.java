package oOOO0O0O.o000oo0o;

/* renamed from: oOOO0O0O.o000oo0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1795eyd3OXAZgV {
    private static final String DEFAULT_EMOJI_QUERY = "emojicompat-emoji-font";
    private static final String INTENT_LOAD_EMOJI_FONT = "androidx.content.action.LOAD_EMOJI_FONT";
    private static final String TAG = "emoji2.text.DefaultEmojiConfig";
    private final C1766DxDJysLV5r mHelper = new Object();

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o000oo0o.C1781OooOo0o HISPj7KHQ7(android.content.Context r9) {
        /*
            r8 = this;
            android.content.pm.PackageManager r0 = r9.getPackageManager()
            java.lang.String r1 = "Package manager required to locate emoji font provider"
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooO0Oo(r0, r1)
            oOOO0O0O.o000oo0o.DxDJysLV5r r1 = r8.mHelper
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "androidx.content.action.LOAD_EMOJI_FONT"
            r2.<init>(r3)
            java.util.List r1 = r1.eyd3OXAZgV(r0, r2)
            java.util.Iterator r1 = r1.iterator()
        L_0x001a:
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto L_0x003a
            java.lang.Object r2 = r1.next()
            android.content.pm.ResolveInfo r2 = (android.content.pm.ResolveInfo) r2
            oOOO0O0O.o000oo0o.DxDJysLV5r r4 = r8.mHelper
            android.content.pm.ProviderInfo r2 = r4.HISPj7KHQ7(r2)
            if (r2 == 0) goto L_0x001a
            android.content.pm.ApplicationInfo r4 = r2.applicationInfo
            if (r4 == 0) goto L_0x001a
            int r4 = r4.flags
            r5 = 1
            r4 = r4 & r5
            if (r4 != r5) goto L_0x001a
            goto L_0x003b
        L_0x003a:
            r2 = r3
        L_0x003b:
            if (r2 != 0) goto L_0x003f
        L_0x003d:
            r4 = r3
            goto L_0x0071
        L_0x003f:
            java.lang.String r1 = r2.authority     // Catch:{ NameNotFoundException -> 0x006a }
            java.lang.String r2 = r2.packageName     // Catch:{ NameNotFoundException -> 0x006a }
            oOOO0O0O.o000oo0o.DxDJysLV5r r4 = r8.mHelper     // Catch:{ NameNotFoundException -> 0x006a }
            android.content.pm.Signature[] r0 = r4.Wja3o2vx62(r0, r2)     // Catch:{ NameNotFoundException -> 0x006a }
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ NameNotFoundException -> 0x006a }
            r4.<init>()     // Catch:{ NameNotFoundException -> 0x006a }
            int r5 = r0.length     // Catch:{ NameNotFoundException -> 0x006a }
            r6 = 0
        L_0x0050:
            if (r6 >= r5) goto L_0x005e
            r7 = r0[r6]     // Catch:{ NameNotFoundException -> 0x006a }
            byte[] r7 = r7.toByteArray()     // Catch:{ NameNotFoundException -> 0x006a }
            r4.add(r7)     // Catch:{ NameNotFoundException -> 0x006a }
            int r6 = r6 + 1
            goto L_0x0050
        L_0x005e:
            java.util.List r0 = java.util.Collections.singletonList(r4)     // Catch:{ NameNotFoundException -> 0x006a }
            oOOO0O0O.o000OoOo.R7N8DF4OVS r4 = new oOOO0O0O.o000OoOo.R7N8DF4OVS     // Catch:{ NameNotFoundException -> 0x006a }
            java.lang.String r5 = "emojicompat-emoji-font"
            r4.<init>(r1, r2, r5, r0)     // Catch:{ NameNotFoundException -> 0x006a }
            goto L_0x0071
        L_0x006a:
            r0 = move-exception
            java.lang.String r1 = "emoji2.text.DefaultEmojiConfig"
            android.util.Log.wtf(r1, r0)
            goto L_0x003d
        L_0x0071:
            if (r4 != 0) goto L_0x0074
            goto L_0x0079
        L_0x0074:
            oOOO0O0O.o000oo0o.OooOo0o r3 = new oOOO0O0O.o000oo0o.OooOo0o
            r3.<init>(r9, r4)
        L_0x0079:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000oo0o.C1795eyd3OXAZgV.HISPj7KHQ7(android.content.Context):oOOO0O0O.o000oo0o.OooOo0o");
    }
}
