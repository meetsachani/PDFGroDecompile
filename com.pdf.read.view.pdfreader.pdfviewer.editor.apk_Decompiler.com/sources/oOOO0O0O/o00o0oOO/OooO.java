package oOOO0O0O.o00O0OOo;

import android.content.Context;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.common.Wja3o2vx62;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.o0Oo0oo;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6937OooO0Oo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import oOOO0O0O.o00O000.C1900OoooOOo;
import oOOO0O0O.o00O000.SJowARcXwM;
import oOOO0O0O.o00O000.o000oOoO;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o0.C2009ooOO;
import oOOO0O0O.o00O00o0.o0OoOo0;
import oOOO0O0O.o00O0OO0.C2126o00ooo;

public final class OooO extends OooOOOO implements C2009ooOO {
    private static final String AUDIO_CHANNEL_COUNT_CONSTRAINTS_WARN_MESSAGE = "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.";
    /* access modifiers changed from: private */
    public static final o0Oo0oo FORMAT_VALUE_ORDERING = o0Oo0oo.from(new C6937OooO0Oo(6));
    private static final float FRACTION_TO_CONSIDER_FULLSCREEN = 0.98f;
    private static final String TAG = "DefaultTrackSelector";
    public static final /* synthetic */ int Wja3o2vx62 = 0;
    public final Context HISPj7KHQ7;
    private SJowARcXwM audioAttributes;
    private final boolean deviceIsTV;
    private final Object lock = new Object();
    private OooO0O0 parameters;
    private C2131OooO0Oo spatializer;
    private final OooOO0O trackSelectionFactory;

    public OooO(Context context) {
        C2141Wja3o2vx62 wja3o2vx62 = new C2141Wja3o2vx62();
        int i = OooO0O0.Oooo0;
        OooO0O0 oooO0O0 = new OooO0O0(new OooO00o(context));
        C2131OooO0Oo oooO0Oo = null;
        this.HISPj7KHQ7 = context != null ? context.getApplicationContext() : null;
        this.trackSelectionFactory = wja3o2vx62;
        this.parameters = oooO0O0;
        this.audioAttributes = SJowARcXwM.R7N8DF4OVS;
        boolean z = context != null && C1919OooOo0o.OooOo0(context);
        this.deviceIsTV = z;
        if (!z && context != null && C1919OooOo0o.HISPj7KHQ7 >= 32) {
            AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            this.spatializer = audioManager != null ? new C2131OooO0Oo(audioManager.getSpatializer()) : oooO0Oo;
        }
        if (this.parameters.OooOooO && context == null) {
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(TAG, AUDIO_CHANNEL_COUNT_CONSTRAINTS_WARN_MESSAGE);
        }
    }

    public static int OooO00o(int i, int i2) {
        if (i == 0 || i != i2) {
            return Integer.bitCount(i & i2);
        }
        return Integer.MAX_VALUE;
    }

    public static int OooO0OO(Wja3o2vx62 wja3o2vx62, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(wja3o2vx62.DxDJysLV5r)) {
            return 4;
        }
        String OooO0o0 = OooO0o0(str);
        String OooO0o02 = OooO0o0(wja3o2vx62.DxDJysLV5r);
        if (OooO0o02 == null || OooO0o0 == null) {
            return (!z || OooO0o02 != null) ? 0 : 1;
        }
        if (OooO0o02.startsWith(OooO0o0) || OooO0o0.startsWith(OooO0o02)) {
            return 3;
        }
        int i = C1919OooOo0o.HISPj7KHQ7;
        return OooO0o02.split("-", 2)[0].equals(OooO0o0.split("-", 2)[0]) ? 2 : 0;
    }

    public static String OooO0o0(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    public static boolean OooO0oO(OooO0O0 oooO0O0, int i, Wja3o2vx62 wja3o2vx62) {
        if ((i & 3584) == 0) {
            return false;
        }
        C1900OoooOOo ooooOOo = oooO0O0.OooOO0;
        if (ooooOOo.eyd3OXAZgV && (i & 2048) == 0) {
            return false;
        }
        if (!ooooOOo.Wja3o2vx62) {
            return true;
        }
        return !(wja3o2vx62.OooOo0O != 0 || wja3o2vx62.OooOo0o != 0) || ((i & 1024) != 0);
    }

    public static Pair OooO0oo(int i, OooOOO oooOOO, int[][][] iArr, OooO0o oooO0o, Comparator comparator) {
        int i2;
        Object obj;
        boolean z;
        OooOOO oooOOO2 = oooOOO;
        ArrayList arrayList = new ArrayList();
        int Wja3o2vx622 = oooOOO.Wja3o2vx62();
        int i3 = 0;
        while (i3 < Wja3o2vx622) {
            if (i == oooOOO2.eyd3OXAZgV(i3)) {
                C2126o00ooo DxDJysLV5r = oooOOO2.DxDJysLV5r(i3);
                int i4 = 0;
                while (i4 < DxDJysLV5r.HISPj7KHQ7) {
                    o000oOoO HISPj7KHQ72 = DxDJysLV5r.HISPj7KHQ7(i4);
                    ImmutableList cWbN6pumKk = oooO0o.cWbN6pumKk(i3, HISPj7KHQ72, iArr[i3][i4]);
                    int i5 = HISPj7KHQ72.HISPj7KHQ7;
                    boolean[] zArr = new boolean[i5];
                    int i6 = 0;
                    while (i6 < i5) {
                        C2133OooO0oO oooO0oO = (C2133OooO0oO) cWbN6pumKk.get(i6);
                        int HISPj7KHQ73 = oooO0oO.HISPj7KHQ7();
                        if (zArr[i6] || HISPj7KHQ73 == 0) {
                            i2 = Wja3o2vx622;
                        } else {
                            if (HISPj7KHQ73 == 1) {
                                obj = ImmutableList.of(oooO0oO);
                                i2 = Wja3o2vx622;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(oooO0oO);
                                int i7 = i6 + 1;
                                while (i7 < i5) {
                                    C2133OooO0oO oooO0oO2 = (C2133OooO0oO) cWbN6pumKk.get(i7);
                                    int i8 = Wja3o2vx622;
                                    if (oooO0oO2.HISPj7KHQ7() != 2 || !oooO0oO.Wja3o2vx62(oooO0oO2)) {
                                        z = true;
                                    } else {
                                        arrayList2.add(oooO0oO2);
                                        z = true;
                                        zArr[i7] = true;
                                    }
                                    i7++;
                                    boolean z2 = z;
                                    Wja3o2vx622 = i8;
                                    OooOOO oooOOO3 = oooOOO;
                                }
                                i2 = Wja3o2vx622;
                                obj = arrayList2;
                            }
                            arrayList.add(obj);
                        }
                        i6++;
                        OooOOO oooOOO4 = oooOOO;
                        Wja3o2vx622 = i2;
                    }
                    int i9 = Wja3o2vx622;
                    i4++;
                    OooOOO oooOOO5 = oooOOO;
                }
            }
            OooO0o oooO0o2 = oooO0o;
            i3++;
            oooOOO2 = oooOOO;
            Wja3o2vx622 = Wja3o2vx622;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((C2133OooO0oO) list.get(i10)).o0000OOO;
        }
        C2133OooO0oO oooO0oO3 = (C2133OooO0oO) list.get(0);
        return Pair.create(new OooOO0(oooO0oO3.o0000OO, iArr2), Integer.valueOf(oooO0oO3.o0000OO0));
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0036, code lost:
        if (r4.equals("audio/ac4") == false) goto L_0x0023;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x005e, code lost:
        if (r2.BsUTWEAMAI() != false) goto L_0x0060;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean OyIbF7L6XB(oOOO0O0O.o00O0OOo.OooO r8, androidx.media3.common.Wja3o2vx62 r9) {
        /*
            r0 = 1
            r1 = 0
            r2 = 2
            java.lang.Object r3 = r8.lock
            monitor-enter(r3)
            oOOO0O0O.o00O0OOo.OooO0O0 r4 = r8.parameters     // Catch:{ all -> 0x0089 }
            boolean r4 = r4.OooOooO     // Catch:{ all -> 0x0089 }
            if (r4 == 0) goto L_0x008c
            boolean r4 = r8.deviceIsTV     // Catch:{ all -> 0x0089 }
            if (r4 != 0) goto L_0x008c
            int r4 = r9.OooOOoo     // Catch:{ all -> 0x0089 }
            if (r4 <= r2) goto L_0x008c
            java.lang.String r4 = r9.OooO0o0     // Catch:{ all -> 0x0089 }
            r5 = 32
            if (r4 != 0) goto L_0x001b
            goto L_0x0060
        L_0x001b:
            r6 = -1
            int r7 = r4.hashCode()
            switch(r7) {
                case -2123537834: goto L_0x0044;
                case 187078296: goto L_0x0039;
                case 187078297: goto L_0x0030;
                case 1504578661: goto L_0x0025;
                default: goto L_0x0023;
            }
        L_0x0023:
            r2 = r6
            goto L_0x004e
        L_0x0025:
            java.lang.String r2 = "audio/eac3"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x002e
            goto L_0x0023
        L_0x002e:
            r2 = 3
            goto L_0x004e
        L_0x0030:
            java.lang.String r7 = "audio/ac4"
            boolean r4 = r4.equals(r7)
            if (r4 != 0) goto L_0x004e
            goto L_0x0023
        L_0x0039:
            java.lang.String r2 = "audio/ac3"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x0042
            goto L_0x0023
        L_0x0042:
            r2 = r0
            goto L_0x004e
        L_0x0044:
            java.lang.String r2 = "audio/eac3-joc"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x004d
            goto L_0x0023
        L_0x004d:
            r2 = r1
        L_0x004e:
            switch(r2) {
                case 0: goto L_0x0052;
                case 1: goto L_0x0052;
                case 2: goto L_0x0052;
                case 3: goto L_0x0052;
                default: goto L_0x0051;
            }
        L_0x0051:
            goto L_0x0060
        L_0x0052:
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7     // Catch:{ all -> 0x0089 }
            if (r2 < r5) goto L_0x008c
            oOOO0O0O.o00O0OOo.OooO0Oo r2 = r8.spatializer     // Catch:{ all -> 0x0089 }
            if (r2 == 0) goto L_0x008c
            boolean r2 = r2.BsUTWEAMAI()     // Catch:{ all -> 0x0089 }
            if (r2 == 0) goto L_0x008c
        L_0x0060:
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7     // Catch:{ all -> 0x0089 }
            if (r2 < r5) goto L_0x008b
            oOOO0O0O.o00O0OOo.OooO0Oo r2 = r8.spatializer     // Catch:{ all -> 0x0089 }
            if (r2 == 0) goto L_0x008b
            boolean r2 = r2.BsUTWEAMAI()     // Catch:{ all -> 0x0089 }
            if (r2 == 0) goto L_0x008b
            oOOO0O0O.o00O0OOo.OooO0Oo r2 = r8.spatializer     // Catch:{ all -> 0x0089 }
            boolean r2 = r2.eyd3OXAZgV()     // Catch:{ all -> 0x0089 }
            if (r2 == 0) goto L_0x008b
            oOOO0O0O.o00O0OOo.OooO0Oo r2 = r8.spatializer     // Catch:{ all -> 0x0089 }
            boolean r2 = r2.DxDJysLV5r()     // Catch:{ all -> 0x0089 }
            if (r2 == 0) goto L_0x008b
            oOOO0O0O.o00O0OOo.OooO0Oo r2 = r8.spatializer     // Catch:{ all -> 0x0089 }
            oOOO0O0O.o00O000.SJowARcXwM r8 = r8.audioAttributes     // Catch:{ all -> 0x0089 }
            boolean r8 = r2.HISPj7KHQ7(r9, r8)     // Catch:{ all -> 0x0089 }
            if (r8 == 0) goto L_0x008b
            goto L_0x008c
        L_0x0089:
            r8 = move-exception
            goto L_0x008e
        L_0x008b:
            r0 = r1
        L_0x008c:
            monitor-exit(r3)     // Catch:{ all -> 0x0089 }
            return r0
        L_0x008e:
            monitor-exit(r3)     // Catch:{ all -> 0x0089 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OOo.OooO.OyIbF7L6XB(oOOO0O0O.o00O0OOo.OooO, androidx.media3.common.Wja3o2vx62):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        r1 = r3.spatializer;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0Oo() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.lock
            monitor-enter(r0)
            oOOO0O0O.o00O0OOo.OooO0O0 r1 = r3.parameters     // Catch:{ all -> 0x001f }
            boolean r1 = r1.OooOooO     // Catch:{ all -> 0x001f }
            if (r1 == 0) goto L_0x0021
            boolean r1 = r3.deviceIsTV     // Catch:{ all -> 0x001f }
            if (r1 != 0) goto L_0x0021
            int r1 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7     // Catch:{ all -> 0x001f }
            r2 = 32
            if (r1 < r2) goto L_0x0021
            oOOO0O0O.o00O0OOo.OooO0Oo r1 = r3.spatializer     // Catch:{ all -> 0x001f }
            if (r1 == 0) goto L_0x0021
            boolean r1 = r1.BsUTWEAMAI()     // Catch:{ all -> 0x001f }
            if (r1 == 0) goto L_0x0021
            r1 = 1
            goto L_0x0022
        L_0x001f:
            r1 = move-exception
            goto L_0x0029
        L_0x0021:
            r1 = 0
        L_0x0022:
            monitor-exit(r0)     // Catch:{ all -> 0x001f }
            if (r1 == 0) goto L_0x0028
            r3.eyd3OXAZgV()
        L_0x0028:
            return
        L_0x0029:
            monitor-exit(r0)     // Catch:{ all -> 0x001f }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OOo.OooO.OooO0Oo():void");
    }

    public final void OooO0o(o0OoOo0 o0oooo0) {
        boolean z;
        synchronized (this.lock) {
            z = this.parameters.Oooo00o;
        }
        if (z) {
            DxDJysLV5r(o0oooo0);
        }
    }

    public final void R7N8DF4OVS() {
        C2131OooO0Oo oooO0Oo;
        synchronized (this.lock) {
            try {
                if (C1919OooOo0o.HISPj7KHQ7 >= 32 && (oooO0Oo = this.spatializer) != null) {
                    oooO0Oo.R7N8DF4OVS();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        super.R7N8DF4OVS();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0288, code lost:
        if (r10 == 2) goto L_0x0290;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.util.Pair SJowARcXwM(oOOO0O0O.o00O0OOo.OooOOO r22, int[][][] r23, int[] r24, oOOO0O0O.o00O0OO0.C2091OooOoO0 r25, oOOO0O0O.o00O000.C1898OoooOO0 r26) {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            r2 = r23
            r3 = r24
            java.lang.Object r4 = r1.lock
            monitor-enter(r4)
            oOOO0O0O.o00O0OOo.OooO0O0 r5 = r1.parameters     // Catch:{ all -> 0x0026 }
            boolean r6 = r5.OooOooO     // Catch:{ all -> 0x0026 }
            r7 = 32
            if (r6 == 0) goto L_0x0029
            int r6 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7     // Catch:{ all -> 0x0026 }
            if (r6 < r7) goto L_0x0029
            oOOO0O0O.o00O0OOo.OooO0Oo r6 = r1.spatializer     // Catch:{ all -> 0x0026 }
            if (r6 == 0) goto L_0x0029
            android.os.Looper r8 = android.os.Looper.myLooper()     // Catch:{ all -> 0x0026 }
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r8)     // Catch:{ all -> 0x0026 }
            r6.Wja3o2vx62(r1, r8)     // Catch:{ all -> 0x0026 }
            goto L_0x0029
        L_0x0026:
            r0 = move-exception
            goto L_0x0355
        L_0x0029:
            monitor-exit(r4)     // Catch:{ all -> 0x0026 }
            int r4 = r22.Wja3o2vx62()
            int r6 = r22.Wja3o2vx62()
            oOOO0O0O.o00O0OOo.OooOO0[] r8 = new oOOO0O0O.o00O0OOo.OooOO0[r6]
            oOOO0O0O.o00O000.OoooOOo r9 = r5.OooOO0
            int r9 = r9.HISPj7KHQ7
            r10 = 2
            if (r9 != r10) goto L_0x003d
            r9 = 0
            goto L_0x004e
        L_0x003d:
            com.facebook.login.BsUTWEAMAI r9 = new com.facebook.login.BsUTWEAMAI
            r12 = 7
            r9.<init>(r12, r5, r3)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0Oo r12 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0Oo
            r13 = 9
            r12.<init>(r13)
            android.util.Pair r9 = OooO0oo(r10, r0, r2, r9, r12)
        L_0x004e:
            boolean r12 = r5.OooOOOO
            oOOO0O0O.o00O000.OoooOOo r13 = r5.OooOO0
            r14 = 4
            if (r12 != 0) goto L_0x005a
            if (r9 != 0) goto L_0x0058
            goto L_0x005a
        L_0x0058:
            r7 = 0
            goto L_0x0070
        L_0x005a:
            int r12 = r13.HISPj7KHQ7
            if (r12 != r10) goto L_0x005f
            goto L_0x0058
        L_0x005f:
            com.facebook.gamingservices.Wja3o2vx62 r12 = new com.facebook.gamingservices.Wja3o2vx62
            r15 = 17
            r12.<init>(r5, r15)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0Oo r15 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0Oo
            r7 = 7
            r15.<init>(r7)
            android.util.Pair r7 = OooO0oo(r14, r0, r2, r12, r15)
        L_0x0070:
            if (r7 == 0) goto L_0x0081
            java.lang.Object r9 = r7.second
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            java.lang.Object r7 = r7.first
            oOOO0O0O.o00O0OOo.OooOO0 r7 = (oOOO0O0O.o00O0OOo.OooOO0) r7
            r8[r9] = r7
            goto L_0x0091
        L_0x0081:
            if (r9 == 0) goto L_0x0091
            java.lang.Object r7 = r9.second
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            java.lang.Object r9 = r9.first
            oOOO0O0O.o00O0OOo.OooOO0 r9 = (oOOO0O0O.o00O0OOo.OooOO0) r9
            r8[r7] = r9
        L_0x0091:
            r7 = 0
            r9 = r7
        L_0x0093:
            int r12 = r22.Wja3o2vx62()
            r15 = 1
            if (r9 >= r12) goto L_0x00ad
            int r12 = r0.eyd3OXAZgV(r9)
            if (r10 != r12) goto L_0x00aa
            oOOO0O0O.o00O0OO0.o00ooo r12 = r0.DxDJysLV5r(r9)
            int r12 = r12.HISPj7KHQ7
            if (r12 <= 0) goto L_0x00aa
            r9 = r15
            goto L_0x00ae
        L_0x00aa:
            int r9 = r9 + 1
            goto L_0x0093
        L_0x00ad:
            r9 = r7
        L_0x00ae:
            oOOO0O0O.o00O0OOo.BsUTWEAMAI r12 = new oOOO0O0O.o00O0OOo.BsUTWEAMAI
            r12.<init>(r1, r5, r9, r3)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0Oo r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0Oo
            r9 = 8
            r3.<init>(r9)
            android.util.Pair r3 = OooO0oo(r15, r0, r2, r12, r3)
            if (r3 == 0) goto L_0x00ce
            java.lang.Object r9 = r3.second
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            java.lang.Object r12 = r3.first
            oOOO0O0O.o00O0OOo.OooOO0 r12 = (oOOO0O0O.o00O0OOo.OooOO0) r12
            r8[r9] = r12
        L_0x00ce:
            if (r3 != 0) goto L_0x00d2
            r3 = 0
            goto L_0x00e2
        L_0x00d2:
            java.lang.Object r3 = r3.first
            oOOO0O0O.o00O0OOo.OooOO0 r3 = (oOOO0O0O.o00O0OOo.OooOO0) r3
            oOOO0O0O.o00O000.o000oOoO r9 = r3.HISPj7KHQ7
            int[] r3 = r3.Wja3o2vx62
            r3 = r3[r7]
            androidx.media3.common.Wja3o2vx62 r3 = r9.HISPj7KHQ7(r3)
            java.lang.String r3 = r3.DxDJysLV5r
        L_0x00e2:
            int r9 = r13.HISPj7KHQ7
            r12 = 3
            if (r9 != r10) goto L_0x00e9
            r3 = 0
            goto L_0x00fb
        L_0x00e9:
            com.facebook.login.BsUTWEAMAI r9 = new com.facebook.login.BsUTWEAMAI
            r7 = 8
            r9.<init>(r7, r5, r3)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0Oo r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0Oo
            r7 = 10
            r3.<init>(r7)
            android.util.Pair r3 = OooO0oo(r12, r0, r2, r9, r3)
        L_0x00fb:
            if (r3 == 0) goto L_0x010b
            java.lang.Object r7 = r3.second
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            java.lang.Object r3 = r3.first
            oOOO0O0O.o00O0OOo.OooOO0 r3 = (oOOO0O0O.o00O0OOo.OooOO0) r3
            r8[r7] = r3
        L_0x010b:
            r3 = 0
        L_0x010c:
            if (r3 >= r6) goto L_0x01a1
            int r7 = r0.eyd3OXAZgV(r3)
            if (r7 == r10) goto L_0x0195
            if (r7 == r15) goto L_0x0195
            if (r7 == r12) goto L_0x0195
            if (r7 == r14) goto L_0x0195
            oOOO0O0O.o00O0OO0.o00ooo r7 = r0.DxDJysLV5r(r3)
            r9 = r2[r3]
            int r12 = r13.HISPj7KHQ7
            if (r12 != r10) goto L_0x0129
            r19 = r6
            r11 = 0
            goto L_0x0192
        L_0x0129:
            r12 = 0
            r14 = 0
            r16 = 0
            r17 = 0
        L_0x012f:
            int r10 = r7.HISPj7KHQ7
            if (r12 >= r10) goto L_0x0182
            oOOO0O0O.o00O000.o000oOoO r10 = r7.HISPj7KHQ7(r12)
            r18 = r9[r12]
            r15 = r17
            r17 = r16
            r16 = r14
            r14 = 0
        L_0x0140:
            int r11 = r10.HISPj7KHQ7
            if (r14 >= r11) goto L_0x0174
            r11 = r18[r14]
            r19 = r6
            boolean r6 = r5.OooOooo
            boolean r6 = oOOO0O0O.o00O00o0.o00O0O.cWbN6pumKk(r11, r6)
            if (r6 == 0) goto L_0x016b
            androidx.media3.common.Wja3o2vx62 r6 = r10.HISPj7KHQ7(r14)
            oOOO0O0O.o00O0OOo.OyIbF7L6XB r11 = new oOOO0O0O.o00O0OOo.OyIbF7L6XB
            r20 = r7
            r7 = r18[r14]
            r11.<init>(r6, r7)
            if (r15 == 0) goto L_0x0165
            int r6 = r11.compareTo(r15)
            if (r6 <= 0) goto L_0x016d
        L_0x0165:
            r16 = r10
            r15 = r11
            r17 = r14
            goto L_0x016d
        L_0x016b:
            r20 = r7
        L_0x016d:
            int r14 = r14 + 1
            r6 = r19
            r7 = r20
            goto L_0x0140
        L_0x0174:
            r19 = r6
            r20 = r7
            int r12 = r12 + 1
            r14 = r16
            r16 = r17
            r17 = r15
            r15 = 1
            goto L_0x012f
        L_0x0182:
            r19 = r6
            if (r14 != 0) goto L_0x0188
            r6 = 0
            goto L_0x0191
        L_0x0188:
            oOOO0O0O.o00O0OOo.OooOO0 r6 = new oOOO0O0O.o00O0OOo.OooOO0
            int[] r7 = new int[]{r16}
            r6.<init>(r14, r7)
        L_0x0191:
            r11 = r6
        L_0x0192:
            r8[r3] = r11
            goto L_0x0197
        L_0x0195:
            r19 = r6
        L_0x0197:
            int r3 = r3 + 1
            r6 = r19
            r10 = 2
            r12 = 3
            r14 = 4
            r15 = 1
            goto L_0x010c
        L_0x01a1:
            int r3 = r22.Wja3o2vx62()
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r7 = 0
        L_0x01ab:
            if (r7 >= r3) goto L_0x01c9
            oOOO0O0O.o00O0OO0.o00ooo r9 = r0.DxDJysLV5r(r7)
            r10 = 0
        L_0x01b2:
            int r11 = r9.HISPj7KHQ7
            if (r10 >= r11) goto L_0x01c6
            oOOO0O0O.o00O000.o000oOoO r11 = r9.HISPj7KHQ7(r10)
            com.google.common.collect.ImmutableMap r12 = r5.OooOOo
            java.lang.Object r11 = r12.get(r11)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r11)
            int r10 = r10 + 1
            goto L_0x01b2
        L_0x01c6:
            int r7 = r7 + 1
            goto L_0x01ab
        L_0x01c9:
            oOOO0O0O.o00O0OO0.o00ooo r7 = r22.R7N8DF4OVS()
            r9 = 0
        L_0x01ce:
            int r10 = r7.HISPj7KHQ7
            if (r9 >= r10) goto L_0x01e2
            oOOO0O0O.o00O000.o000oOoO r10 = r7.HISPj7KHQ7(r9)
            com.google.common.collect.ImmutableMap r11 = r5.OooOOo
            java.lang.Object r10 = r11.get(r10)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r10)
            int r9 = r9 + 1
            goto L_0x01ce
        L_0x01e2:
            r7 = 0
        L_0x01e3:
            if (r7 >= r3) goto L_0x01f7
            int r9 = r0.eyd3OXAZgV(r7)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object r9 = r6.get(r9)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r9)
            int r7 = r7 + 1
            goto L_0x01e3
        L_0x01f7:
            int r3 = r22.Wja3o2vx62()
            r6 = 0
        L_0x01fc:
            if (r6 >= r3) goto L_0x0212
            oOOO0O0O.o00O0OO0.o00ooo r7 = r0.DxDJysLV5r(r6)
            boolean r9 = r5.eyd3OXAZgV(r6, r7)
            if (r9 != 0) goto L_0x0209
            goto L_0x020f
        L_0x0209:
            r5.Wja3o2vx62(r6, r7)
            r7 = 0
            r8[r6] = r7
        L_0x020f:
            int r6 = r6 + 1
            goto L_0x01fc
        L_0x0212:
            r3 = 0
        L_0x0213:
            if (r3 >= r4) goto L_0x0234
            int r6 = r0.eyd3OXAZgV(r3)
            boolean r7 = r5.HISPj7KHQ7(r3)
            if (r7 != 0) goto L_0x022b
            com.google.common.collect.ImmutableSet r7 = r5.OooOOoo
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            boolean r6 = r7.contains(r6)
            if (r6 == 0) goto L_0x022d
        L_0x022b:
            r7 = 0
            goto L_0x022f
        L_0x022d:
            r7 = 0
            goto L_0x0231
        L_0x022f:
            r8[r3] = r7
        L_0x0231:
            int r3 = r3 + 1
            goto L_0x0213
        L_0x0234:
            r7 = 0
            oOOO0O0O.o00O0OOo.OooOO0O r3 = r1.trackSelectionFactory
            oOOO0O0O.o00O0Oo0.R7N8DF4OVS r6 = r21.HISPj7KHQ7()
            oOOO0O0O.o00O0OOo.Wja3o2vx62 r3 = (oOOO0O0O.o00O0OOo.C2141Wja3o2vx62) r3
            oOOO0O0O.o00O0OOo.OooOO0o[] r3 = r3.HISPj7KHQ7(r8, r6)
            oOOO0O0O.o00O00o0.o00Oo0[] r6 = new oOOO0O0O.o00O00o0.o00Oo0[r4]
            r8 = 0
        L_0x0244:
            if (r8 >= r4) goto L_0x0271
            int r9 = r0.eyd3OXAZgV(r8)
            boolean r10 = r5.HISPj7KHQ7(r8)
            if (r10 != 0) goto L_0x026b
            com.google.common.collect.ImmutableSet r10 = r5.OooOOoo
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            boolean r9 = r10.contains(r9)
            if (r9 == 0) goto L_0x025d
            goto L_0x026b
        L_0x025d:
            int r9 = r0.eyd3OXAZgV(r8)
            r10 = -2
            if (r9 == r10) goto L_0x0268
            r9 = r3[r8]
            if (r9 == 0) goto L_0x026b
        L_0x0268:
            oOOO0O0O.o00O00o0.o00Oo0 r9 = oOOO0O0O.o00O00o0.o00Oo0.eyd3OXAZgV
            goto L_0x026c
        L_0x026b:
            r9 = r7
        L_0x026c:
            r6[r8] = r9
            int r8 = r8 + 1
            goto L_0x0244
        L_0x0271:
            boolean r4 = r5.Oooo000
            if (r4 == 0) goto L_0x02e4
            r4 = 0
            r8 = -1
            r9 = -1
        L_0x0278:
            int r10 = r22.Wja3o2vx62()
            if (r4 >= r10) goto L_0x02cc
            int r10 = r0.eyd3OXAZgV(r4)
            r11 = r3[r4]
            r12 = 1
            if (r10 == r12) goto L_0x028f
            r12 = 2
            if (r10 != r12) goto L_0x028b
            goto L_0x0290
        L_0x028b:
            r7 = 32
        L_0x028d:
            r10 = -1
            goto L_0x02c9
        L_0x028f:
            r12 = 2
        L_0x0290:
            if (r11 == 0) goto L_0x028b
            r13 = r2[r4]
            oOOO0O0O.o00O0OO0.o00ooo r14 = r0.DxDJysLV5r(r4)
            oOOO0O0O.o00O000.o000oOoO r15 = r11.getTrackGroup()
            int r14 = r14.eyd3OXAZgV(r15)
            r15 = 0
        L_0x02a1:
            int r12 = r11.length()
            if (r15 >= r12) goto L_0x02b8
            r12 = r13[r14]
            int r16 = r11.getIndexInTrackGroup(r15)
            r12 = r12[r16]
            r7 = 32
            r12 = r12 & r7
            if (r12 == r7) goto L_0x02b5
            goto L_0x028d
        L_0x02b5:
            int r15 = r15 + 1
            goto L_0x02a1
        L_0x02b8:
            r7 = 32
            r12 = 1
            if (r10 != r12) goto L_0x02c4
            r10 = -1
            if (r9 == r10) goto L_0x02c2
        L_0x02c0:
            r4 = 0
            goto L_0x02ce
        L_0x02c2:
            r9 = r4
            goto L_0x02c9
        L_0x02c4:
            r10 = -1
            if (r8 == r10) goto L_0x02c8
            goto L_0x02c0
        L_0x02c8:
            r8 = r4
        L_0x02c9:
            int r4 = r4 + 1
            goto L_0x0278
        L_0x02cc:
            r10 = -1
            r4 = 1
        L_0x02ce:
            if (r9 == r10) goto L_0x02d4
            if (r8 == r10) goto L_0x02d4
            r7 = 1
            goto L_0x02d5
        L_0x02d4:
            r7 = 0
        L_0x02d5:
            r4 = r4 & r7
            if (r4 == 0) goto L_0x02e5
            oOOO0O0O.o00O00o0.o00Oo0 r4 = new oOOO0O0O.o00O00o0.o00Oo0
            r7 = 0
            r11 = 1
            r4.<init>(r7, r11)
            r6[r9] = r4
            r6[r8] = r4
            goto L_0x02e5
        L_0x02e4:
            r10 = -1
        L_0x02e5:
            oOOO0O0O.o00O000.OoooOOo r4 = r5.OooOO0
            int r4 = r4.HISPj7KHQ7
            if (r4 == 0) goto L_0x0350
            r4 = 0
            r7 = 0
        L_0x02ed:
            int r8 = r22.Wja3o2vx62()
            if (r7 >= r8) goto L_0x0332
            int r8 = r0.eyd3OXAZgV(r7)
            r9 = r3[r7]
            r11 = 1
            if (r8 == r11) goto L_0x02ff
            if (r9 == 0) goto L_0x02ff
            goto L_0x0350
        L_0x02ff:
            if (r8 != r11) goto L_0x032e
            if (r9 == 0) goto L_0x032e
            int r8 = r9.length()
            if (r8 != r11) goto L_0x032e
            oOOO0O0O.o00O0OO0.o00ooo r8 = r0.DxDJysLV5r(r7)
            oOOO0O0O.o00O000.o000oOoO r11 = r9.getTrackGroup()
            int r8 = r8.eyd3OXAZgV(r11)
            r11 = r2[r7]
            r8 = r11[r8]
            r11 = 0
            int r12 = r9.getIndexInTrackGroup(r11)
            r8 = r8[r12]
            androidx.media3.common.Wja3o2vx62 r9 = r9.getSelectedFormat()
            boolean r8 = OooO0oO(r5, r8, r9)
            if (r8 == 0) goto L_0x032f
            int r4 = r4 + 1
            r10 = r7
            goto L_0x032f
        L_0x032e:
            r11 = 0
        L_0x032f:
            int r7 = r7 + 1
            goto L_0x02ed
        L_0x0332:
            r7 = 1
            r11 = 0
            if (r4 != r7) goto L_0x0350
            oOOO0O0O.o00O00o0.o00Oo0 r0 = new oOOO0O0O.o00O00o0.o00Oo0
            oOOO0O0O.o00O000.OoooOOo r2 = r5.OooOO0
            boolean r2 = r2.Wja3o2vx62
            if (r2 == 0) goto L_0x0340
            r2 = r7
            goto L_0x0341
        L_0x0340:
            r2 = 2
        L_0x0341:
            r4 = r6[r10]
            if (r4 == 0) goto L_0x034a
            boolean r4 = r4.Wja3o2vx62
            if (r4 == 0) goto L_0x034a
            goto L_0x034b
        L_0x034a:
            r7 = r11
        L_0x034b:
            r0.<init>(r2, r7)
            r6[r10] = r0
        L_0x0350:
            android.util.Pair r0 = android.util.Pair.create(r6, r3)
            return r0
        L_0x0355:
            monitor-exit(r4)     // Catch:{ all -> 0x0026 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OOo.OooO.SJowARcXwM(oOOO0O0O.o00O0OOo.OooOOO, int[][][], int[], oOOO0O0O.o00O0OO0.OooOoO0, oOOO0O0O.o00O000.OoooOO0):android.util.Pair");
    }

    public final void cWbN6pumKk(SJowARcXwM sJowARcXwM) {
        boolean z;
        synchronized (this.lock) {
            z = !this.audioAttributes.equals(sJowARcXwM);
            this.audioAttributes = sJowARcXwM;
        }
        if (z) {
            OooO0Oo();
        }
    }
}
