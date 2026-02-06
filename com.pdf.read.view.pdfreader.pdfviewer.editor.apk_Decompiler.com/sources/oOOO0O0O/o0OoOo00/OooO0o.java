package oOOO0O0O.o0oOoo00;

import android.content.Context;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.o0Oo0oo;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0Oo.C4263OyIbF7L6XB;
import oOOO0O0O.o0Oo0.C4552Ooooooo;
import oOOO0O0O.o0Oo0.o0OoOo0;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0oOo0o0.C4839R7N8DF4OVS;

public final class OooO0o extends C4852OooOO0o {
    private static final String AUDIO_CHANNEL_COUNT_CONSTRAINTS_WARN_MESSAGE = "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.";
    /* access modifiers changed from: private */
    public static final o0Oo0oo FORMAT_VALUE_ORDERING = o0Oo0oo.from(new C4839R7N8DF4OVS(3));
    private static final float FRACTION_TO_CONSIDER_FULLSCREEN = 0.98f;
    /* access modifiers changed from: private */
    public static final o0Oo0oo NO_ORDER = o0Oo0oo.from(new C4839R7N8DF4OVS(4));
    private static final String TAG = "DefaultTrackSelector";
    public static final /* synthetic */ int Wja3o2vx62 = 0;
    public final Context HISPj7KHQ7;
    private C4263OyIbF7L6XB audioAttributes;
    private final boolean deviceIsTV;
    private final Object lock = new Object();
    private C4858SJowARcXwM parameters;
    @Nullable
    private C4847OooO00o spatializer;
    private final C4851OooO0oo trackSelectionFactory;

    public OooO0o(Context context) {
        C4859Wja3o2vx62 wja3o2vx62 = new C4859Wja3o2vx62();
        int i = C4858SJowARcXwM.o000Oo00;
        C4858SJowARcXwM sJowARcXwM = new C4858SJowARcXwM(new C4860cWbN6pumKk(context));
        C4847OooO00o oooO00o = null;
        this.HISPj7KHQ7 = context != null ? context.getApplicationContext() : null;
        this.trackSelectionFactory = wja3o2vx62;
        this.parameters = sJowARcXwM;
        this.audioAttributes = C4263OyIbF7L6XB.o0000Oo;
        boolean z = context != null && C4650Oooo0o0.OooOOoo(context);
        this.deviceIsTV = z;
        if (!z && context != null && C4650Oooo0o0.HISPj7KHQ7 >= 32) {
            AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            this.spatializer = audioManager != null ? new C4847OooO00o(audioManager.getSpatializer()) : oooO00o;
        }
        if (this.parameters.o000OO0o && context == null) {
            C4632OooOOOo.R7N8DF4OVS(TAG, AUDIO_CHANNEL_COUNT_CONSTRAINTS_WARN_MESSAGE);
        }
    }

    public static Pair OooO(int i, OooOO0O oooOO0O, int[][][] iArr, OooO0OO oooO0OO, Comparator comparator) {
        int i2;
        Object obj;
        boolean z;
        OooOO0O oooOO0O2 = oooOO0O;
        ArrayList arrayList = new ArrayList();
        int Wja3o2vx622 = oooOO0O.Wja3o2vx62();
        int i3 = 0;
        while (i3 < Wja3o2vx622) {
            if (i == oooOO0O2.eyd3OXAZgV(i3)) {
                o0OoOo0 DxDJysLV5r = oooOO0O2.DxDJysLV5r(i3);
                int i4 = 0;
                while (i4 < DxDJysLV5r.o0000OO0) {
                    C4552Ooooooo HISPj7KHQ72 = DxDJysLV5r.HISPj7KHQ7(i4);
                    ImmutableList Wja3o2vx623 = oooO0OO.Wja3o2vx62(i3, HISPj7KHQ72, iArr[i3][i4]);
                    int i5 = HISPj7KHQ72.o0000OO0;
                    boolean[] zArr = new boolean[i5];
                    int i6 = 0;
                    while (i6 < i5) {
                        C4848OooO0Oo oooO0Oo = (C4848OooO0Oo) Wja3o2vx623.get(i6);
                        int HISPj7KHQ73 = oooO0Oo.HISPj7KHQ7();
                        if (zArr[i6] || HISPj7KHQ73 == 0) {
                            i2 = Wja3o2vx622;
                        } else {
                            if (HISPj7KHQ73 == 1) {
                                obj = ImmutableList.of(oooO0Oo);
                                i2 = Wja3o2vx622;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(oooO0Oo);
                                int i7 = i6 + 1;
                                while (i7 < i5) {
                                    C4848OooO0Oo oooO0Oo2 = (C4848OooO0Oo) Wja3o2vx623.get(i7);
                                    int i8 = Wja3o2vx622;
                                    if (oooO0Oo2.HISPj7KHQ7() != 2 || !oooO0Oo.Wja3o2vx62(oooO0Oo2)) {
                                        z = true;
                                    } else {
                                        arrayList2.add(oooO0Oo2);
                                        z = true;
                                        zArr[i7] = true;
                                    }
                                    i7++;
                                    boolean z2 = z;
                                    Wja3o2vx622 = i8;
                                    OooOO0O oooOO0O3 = oooOO0O;
                                }
                                i2 = Wja3o2vx622;
                                obj = arrayList2;
                            }
                            arrayList.add(obj);
                        }
                        i6++;
                        OooOO0O oooOO0O4 = oooOO0O;
                        Wja3o2vx622 = i2;
                    }
                    int i9 = Wja3o2vx622;
                    i4++;
                    OooOO0O oooOO0O5 = oooOO0O;
                }
            }
            OooO0OO oooO0OO2 = oooO0OO;
            i3++;
            oooOO0O2 = oooOO0O;
            Wja3o2vx622 = Wja3o2vx622;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((C4848OooO0Oo) list.get(i10)).o0000OOO;
        }
        C4848OooO0Oo oooO0Oo3 = (C4848OooO0Oo) list.get(0);
        return Pair.create(new C4850OooO0oO(0, oooO0Oo3.o0000OO, iArr2), Integer.valueOf(oooO0Oo3.o0000OO0));
    }

    public static void OooO0OO(o0OoOo0 o0oooo0, OooOOOO oooOOOO, HashMap hashMap) {
        for (int i = 0; i < o0oooo0.o0000OO0; i++) {
            OooOOO0 oooOOO0 = (OooOOO0) oooOOOO.o000O00O.get(o0oooo0.HISPj7KHQ7(i));
            if (oooOOO0 != null) {
                C4552Ooooooo ooooooo = oooOOO0.o0000OO0;
                OooOOO0 oooOOO02 = (OooOOO0) hashMap.get(Integer.valueOf(ooooooo.o0000OOO));
                if (oooOOO02 == null || (oooOOO02.o0000OO.isEmpty() && !oooOOO0.o0000OO.isEmpty())) {
                    hashMap.put(Integer.valueOf(ooooooo.o0000OOO), oooOOO0);
                }
            }
        }
    }

    public static int OooO0Oo(Oooo000 oooo000, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(oooo000.o0000OOO)) {
            return 4;
        }
        String OooO0oo = OooO0oo(str);
        String OooO0oo2 = OooO0oo(oooo000.o0000OOO);
        if (OooO0oo2 == null || OooO0oo == null) {
            return (!z || OooO0oo2 != null) ? 0 : 1;
        }
        if (OooO0oo2.startsWith(OooO0oo) || OooO0oo.startsWith(OooO0oo2)) {
            return 3;
        }
        int i = C4650Oooo0o0.HISPj7KHQ7;
        return OooO0oo2.split("-", 2)[0].equals(OooO0oo.split("-", 2)[0]) ? 2 : 0;
    }

    public static boolean OooO0o(int i, boolean z) {
        int i2 = i & 7;
        return i2 == 4 || (z && i2 == 3);
    }

    public static String OooO0oo(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    public static int OyIbF7L6XB(int i, int i2) {
        if (i == 0 || i != i2) {
            return Integer.bitCount(i & i2);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0036, code lost:
        if (r4.equals("audio/ac4") == false) goto L_0x0023;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x005e, code lost:
        if (r2.BsUTWEAMAI() != false) goto L_0x0060;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean SJowARcXwM(oOOO0O0O.o0oOoo00.OooO0o r8, oOOO0O0O.o0OOo0O.Oooo000 r9) {
        /*
            r0 = 1
            r1 = 0
            r2 = 2
            java.lang.Object r3 = r8.lock
            monitor-enter(r3)
            oOOO0O0O.o0oOoo00.SJowARcXwM r4 = r8.parameters     // Catch:{ all -> 0x0089 }
            boolean r4 = r4.o000OO0o     // Catch:{ all -> 0x0089 }
            if (r4 == 0) goto L_0x008c
            boolean r4 = r8.deviceIsTV     // Catch:{ all -> 0x0089 }
            if (r4 != 0) goto L_0x008c
            int r4 = r9.o000O00O     // Catch:{ all -> 0x0089 }
            if (r4 <= r2) goto L_0x008c
            java.lang.String r4 = r9.o0000oO0     // Catch:{ all -> 0x0089 }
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
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7     // Catch:{ all -> 0x0089 }
            if (r2 < r5) goto L_0x008c
            oOOO0O0O.o0oOoo00.OooO00o r2 = r8.spatializer     // Catch:{ all -> 0x0089 }
            if (r2 == 0) goto L_0x008c
            boolean r2 = r2.BsUTWEAMAI()     // Catch:{ all -> 0x0089 }
            if (r2 == 0) goto L_0x008c
        L_0x0060:
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7     // Catch:{ all -> 0x0089 }
            if (r2 < r5) goto L_0x008b
            oOOO0O0O.o0oOoo00.OooO00o r2 = r8.spatializer     // Catch:{ all -> 0x0089 }
            if (r2 == 0) goto L_0x008b
            boolean r2 = r2.BsUTWEAMAI()     // Catch:{ all -> 0x0089 }
            if (r2 == 0) goto L_0x008b
            oOOO0O0O.o0oOoo00.OooO00o r2 = r8.spatializer     // Catch:{ all -> 0x0089 }
            boolean r2 = r2.eyd3OXAZgV()     // Catch:{ all -> 0x0089 }
            if (r2 == 0) goto L_0x008b
            oOOO0O0O.o0oOoo00.OooO00o r2 = r8.spatializer     // Catch:{ all -> 0x0089 }
            boolean r2 = r2.DxDJysLV5r()     // Catch:{ all -> 0x0089 }
            if (r2 == 0) goto L_0x008b
            oOOO0O0O.o0oOoo00.OooO00o r2 = r8.spatializer     // Catch:{ all -> 0x0089 }
            oOOO0O0O.o0OOo0Oo.OyIbF7L6XB r8 = r8.audioAttributes     // Catch:{ all -> 0x0089 }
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOoo00.OooO0o.SJowARcXwM(oOOO0O0O.o0oOoo00.OooO0o, oOOO0O0O.o0OOo0O.Oooo000):boolean");
    }

    public final void BsUTWEAMAI() {
        C4847OooO00o oooO00o;
        synchronized (this.lock) {
            try {
                if (C4650Oooo0o0.HISPj7KHQ7 >= 32 && (oooO00o = this.spatializer) != null) {
                    oooO00o.R7N8DF4OVS();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        super.BsUTWEAMAI();
    }

    public final C4858SJowARcXwM OooO0o0() {
        C4858SJowARcXwM sJowARcXwM;
        synchronized (this.lock) {
            sJowARcXwM = this.parameters;
        }
        return sJowARcXwM;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        r1 = r3.spatializer;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0oO() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.lock
            monitor-enter(r0)
            oOOO0O0O.o0oOoo00.SJowARcXwM r1 = r3.parameters     // Catch:{ all -> 0x001f }
            boolean r1 = r1.o000OO0o     // Catch:{ all -> 0x001f }
            if (r1 == 0) goto L_0x0021
            boolean r1 = r3.deviceIsTV     // Catch:{ all -> 0x001f }
            if (r1 != 0) goto L_0x0021
            int r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7     // Catch:{ all -> 0x001f }
            r2 = 32
            if (r1 < r2) goto L_0x0021
            oOOO0O0O.o0oOoo00.OooO00o r1 = r3.spatializer     // Catch:{ all -> 0x001f }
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOoo00.OooO0o.OooO0oO():void");
    }

    public final void OooOO0(C4858SJowARcXwM sJowARcXwM) {
        boolean z;
        sJowARcXwM.getClass();
        synchronized (this.lock) {
            z = !this.parameters.equals(sJowARcXwM);
            this.parameters = sJowARcXwM;
        }
        if (z) {
            if (sJowARcXwM.o000OO0o && this.HISPj7KHQ7 == null) {
                C4632OooOOOo.R7N8DF4OVS(TAG, AUDIO_CHANNEL_COUNT_CONSTRAINTS_WARN_MESSAGE);
            }
            eyd3OXAZgV();
        }
    }

    public final void R7N8DF4OVS(C4263OyIbF7L6XB oyIbF7L6XB) {
        boolean z;
        synchronized (this.lock) {
            z = !this.audioAttributes.equals(oyIbF7L6XB);
            this.audioAttributes = oyIbF7L6XB;
        }
        if (z) {
            OooO0oO();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:125:0x024e, code lost:
        if (r5 == 2) goto L_0x0255;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.util.Pair cWbN6pumKk(oOOO0O0O.o0oOoo00.OooOO0O r22, int[][][] r23, int[] r24, oOOO0O0O.o0Oo0.OooOo00 r25, oOOO0O0O.o0OOo0O.C4204o00000oO r26) {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            r2 = r23
            java.lang.Object r3 = r1.lock
            monitor-enter(r3)
            oOOO0O0O.o0oOoo00.SJowARcXwM r4 = r1.parameters     // Catch:{ all -> 0x0024 }
            boolean r5 = r4.o000OO0o     // Catch:{ all -> 0x0024 }
            r6 = 32
            if (r5 == 0) goto L_0x0027
            int r5 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7     // Catch:{ all -> 0x0024 }
            if (r5 < r6) goto L_0x0027
            oOOO0O0O.o0oOoo00.OooO00o r5 = r1.spatializer     // Catch:{ all -> 0x0024 }
            if (r5 == 0) goto L_0x0027
            android.os.Looper r7 = android.os.Looper.myLooper()     // Catch:{ all -> 0x0024 }
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r7)     // Catch:{ all -> 0x0024 }
            r5.Wja3o2vx62(r1, r7)     // Catch:{ all -> 0x0024 }
            goto L_0x0027
        L_0x0024:
            r0 = move-exception
            goto L_0x02ac
        L_0x0027:
            monitor-exit(r3)     // Catch:{ all -> 0x0024 }
            int r3 = r22.Wja3o2vx62()
            int r5 = r22.Wja3o2vx62()
            oOOO0O0O.o0oOoo00.OooO0oO[] r7 = new oOOO0O0O.o0oOoo00.C4850OooO0oO[r5]
            oOOO0O0O.o0o00OOO.OyIbF7L6XB r8 = new oOOO0O0O.o0o00OOO.OyIbF7L6XB
            r9 = 11
            r10 = r24
            r8.<init>(r9, r4, r10)
            oOOO0O0O.o0oOo0o0.R7N8DF4OVS r9 = new oOOO0O0O.o0oOo0o0.R7N8DF4OVS
            r10 = 5
            r9.<init>(r10)
            r10 = 2
            android.util.Pair r8 = OooO(r10, r0, r2, r8, r9)
            if (r8 == 0) goto L_0x0056
            java.lang.Object r9 = r8.second
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            java.lang.Object r8 = r8.first
            oOOO0O0O.o0oOoo00.OooO0oO r8 = (oOOO0O0O.o0oOoo00.C4850OooO0oO) r8
            r7[r9] = r8
        L_0x0056:
            r8 = 0
            r9 = r8
        L_0x0058:
            int r11 = r22.Wja3o2vx62()
            r12 = 1
            if (r9 >= r11) goto L_0x0072
            int r11 = r0.eyd3OXAZgV(r9)
            if (r10 != r11) goto L_0x006f
            oOOO0O0O.o0Oo0.o0OoOo0 r11 = r0.DxDJysLV5r(r9)
            int r11 = r11.o0000OO0
            if (r11 <= 0) goto L_0x006f
            r9 = r12
            goto L_0x0073
        L_0x006f:
            int r9 = r9 + 1
            goto L_0x0058
        L_0x0072:
            r9 = r8
        L_0x0073:
            oOOO0O0O.o00ooo0O.BsUTWEAMAI r11 = new oOOO0O0O.o00ooo0O.BsUTWEAMAI
            r11.<init>((java.lang.Object) r1, (java.lang.Object) r4, (boolean) r9)
            oOOO0O0O.o0oOo0o0.R7N8DF4OVS r9 = new oOOO0O0O.o0oOo0o0.R7N8DF4OVS
            r13 = 6
            r9.<init>(r13)
            android.util.Pair r9 = OooO(r12, r0, r2, r11, r9)
            if (r9 == 0) goto L_0x0092
            java.lang.Object r11 = r9.second
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            java.lang.Object r13 = r9.first
            oOOO0O0O.o0oOoo00.OooO0oO r13 = (oOOO0O0O.o0oOoo00.C4850OooO0oO) r13
            r7[r11] = r13
        L_0x0092:
            if (r9 != 0) goto L_0x0096
            r9 = 0
            goto L_0x00a6
        L_0x0096:
            java.lang.Object r9 = r9.first
            oOOO0O0O.o0oOoo00.OooO0oO r9 = (oOOO0O0O.o0oOoo00.C4850OooO0oO) r9
            oOOO0O0O.o0Oo0.Ooooooo r13 = r9.HISPj7KHQ7
            int[] r9 = r9.Wja3o2vx62
            r9 = r9[r8]
            oOOO0O0O.o0OOo0O.Oooo000 r9 = r13.Wja3o2vx62(r9)
            java.lang.String r9 = r9.o0000OOO
        L_0x00a6:
            oOOO0O0O.o0o00OOO.OyIbF7L6XB r13 = new oOOO0O0O.o0o00OOO.OyIbF7L6XB
            r14 = 12
            r13.<init>(r14, r4, r9)
            oOOO0O0O.o0oOo0o0.R7N8DF4OVS r9 = new oOOO0O0O.o0oOo0o0.R7N8DF4OVS
            r14 = 7
            r9.<init>(r14)
            r14 = 3
            android.util.Pair r9 = OooO(r14, r0, r2, r13, r9)
            if (r9 == 0) goto L_0x00c8
            java.lang.Object r13 = r9.second
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            java.lang.Object r9 = r9.first
            oOOO0O0O.o0oOoo00.OooO0oO r9 = (oOOO0O0O.o0oOoo00.C4850OooO0oO) r9
            r7[r13] = r9
        L_0x00c8:
            r9 = r8
        L_0x00c9:
            if (r9 >= r5) goto L_0x014d
            int r13 = r0.eyd3OXAZgV(r9)
            if (r13 == r10) goto L_0x013f
            if (r13 == r12) goto L_0x013f
            if (r13 == r14) goto L_0x013f
            oOOO0O0O.o0Oo0.o0OoOo0 r13 = r0.DxDJysLV5r(r9)
            r15 = r2[r9]
            r14 = r8
            r16 = r14
            r6 = 0
            r17 = 0
        L_0x00e1:
            int r10 = r13.o0000OO0
            if (r14 >= r10) goto L_0x012c
            oOOO0O0O.o0Oo0.Ooooooo r10 = r13.HISPj7KHQ7(r14)
            r18 = r15[r14]
            r11 = r8
            r12 = r17
        L_0x00ee:
            int r8 = r10.o0000OO0
            if (r11 >= r8) goto L_0x0121
            r8 = r18[r11]
            r19 = r5
            boolean r5 = r4.o000OOO
            boolean r5 = OooO0o(r8, r5)
            if (r5 == 0) goto L_0x0118
            oOOO0O0O.o0OOo0O.Oooo000 r5 = r10.Wja3o2vx62(r11)
            oOOO0O0O.o0oOoo00.R7N8DF4OVS r8 = new oOOO0O0O.o0oOoo00.R7N8DF4OVS
            r20 = r6
            r6 = r18[r11]
            r8.<init>(r5, r6)
            if (r12 == 0) goto L_0x0113
            int r5 = r8.compareTo(r12)
            if (r5 <= 0) goto L_0x011a
        L_0x0113:
            r12 = r8
            r6 = r10
            r16 = r11
            goto L_0x011c
        L_0x0118:
            r20 = r6
        L_0x011a:
            r6 = r20
        L_0x011c:
            int r11 = r11 + 1
            r5 = r19
            goto L_0x00ee
        L_0x0121:
            r19 = r5
            r20 = r6
            int r14 = r14 + 1
            r17 = r12
            r8 = 0
            r12 = 1
            goto L_0x00e1
        L_0x012c:
            r19 = r5
            if (r6 != 0) goto L_0x0132
            r5 = 0
            goto L_0x013c
        L_0x0132:
            oOOO0O0O.o0oOoo00.OooO0oO r5 = new oOOO0O0O.o0oOoo00.OooO0oO
            int[] r8 = new int[]{r16}
            r10 = 0
            r5.<init>(r10, r6, r8)
        L_0x013c:
            r7[r9] = r5
            goto L_0x0141
        L_0x013f:
            r19 = r5
        L_0x0141:
            int r9 = r9 + 1
            r5 = r19
            r6 = 32
            r8 = 0
            r10 = 2
            r12 = 1
            r14 = 3
            goto L_0x00c9
        L_0x014d:
            int r5 = r22.Wja3o2vx62()
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r10 = 0
        L_0x0157:
            if (r10 >= r5) goto L_0x0163
            oOOO0O0O.o0Oo0.o0OoOo0 r8 = r0.DxDJysLV5r(r10)
            OooO0OO(r8, r4, r6)
            int r10 = r10 + 1
            goto L_0x0157
        L_0x0163:
            oOOO0O0O.o0Oo0.o0OoOo0 r8 = r22.R7N8DF4OVS()
            OooO0OO(r8, r4, r6)
            r10 = 0
        L_0x016b:
            r8 = -1
            if (r10 >= r5) goto L_0x01a6
            int r9 = r0.eyd3OXAZgV(r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object r9 = r6.get(r9)
            oOOO0O0O.o0oOoo00.OooOOO0 r9 = (oOOO0O0O.o0oOoo00.OooOOO0) r9
            if (r9 != 0) goto L_0x0180
            r12 = 0
            goto L_0x01a3
        L_0x0180:
            com.google.common.collect.ImmutableList r11 = r9.o0000OO
            boolean r12 = r11.isEmpty()
            if (r12 != 0) goto L_0x019f
            oOOO0O0O.o0Oo0.o0OoOo0 r12 = r0.DxDJysLV5r(r10)
            oOOO0O0O.o0Oo0.Ooooooo r9 = r9.o0000OO0
            int r12 = r12.Wja3o2vx62(r9)
            if (r12 == r8) goto L_0x019f
            oOOO0O0O.o0oOoo00.OooO0oO r8 = new oOOO0O0O.o0oOoo00.OooO0oO
            int[] r11 = com.google.common.primitives.HISPj7KHQ7.BsUTWEAMAI(r11)
            r12 = 0
            r8.<init>(r12, r9, r11)
            goto L_0x01a1
        L_0x019f:
            r12 = 0
            r8 = 0
        L_0x01a1:
            r7[r10] = r8
        L_0x01a3:
            int r10 = r10 + 1
            goto L_0x016b
        L_0x01a6:
            r12 = 0
            int r5 = r22.Wja3o2vx62()
            r10 = r12
        L_0x01ac:
            if (r10 >= r5) goto L_0x01d8
            oOOO0O0O.o0Oo0.o0OoOo0 r6 = r0.DxDJysLV5r(r10)
            boolean r9 = r4.BsUTWEAMAI(r10, r6)
            if (r9 != 0) goto L_0x01b9
            goto L_0x01d5
        L_0x01b9:
            oOOO0O0O.o0oOoo00.OyIbF7L6XB r9 = r4.DxDJysLV5r(r10, r6)
            if (r9 == 0) goto L_0x01d2
            int[] r11 = r9.o0000OO
            int r13 = r11.length
            if (r13 == 0) goto L_0x01d2
            oOOO0O0O.o0oOoo00.OooO0oO r13 = new oOOO0O0O.o0oOoo00.OooO0oO
            int r14 = r9.o0000OO0
            oOOO0O0O.o0Oo0.Ooooooo r6 = r6.HISPj7KHQ7(r14)
            int r9 = r9.o0000OOO
            r13.<init>(r9, r6, r11)
            goto L_0x01d3
        L_0x01d2:
            r13 = 0
        L_0x01d3:
            r7[r10] = r13
        L_0x01d5:
            int r10 = r10 + 1
            goto L_0x01ac
        L_0x01d8:
            r10 = r12
        L_0x01d9:
            if (r10 >= r3) goto L_0x01fa
            int r5 = r0.eyd3OXAZgV(r10)
            boolean r6 = r4.eyd3OXAZgV(r10)
            if (r6 != 0) goto L_0x01f1
            com.google.common.collect.ImmutableSet r6 = r4.o000O0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L_0x01f3
        L_0x01f1:
            r5 = 0
            goto L_0x01f5
        L_0x01f3:
            r5 = 0
            goto L_0x01f7
        L_0x01f5:
            r7[r10] = r5
        L_0x01f7:
            int r10 = r10 + 1
            goto L_0x01d9
        L_0x01fa:
            r5 = 0
            oOOO0O0O.o0oOoo00.OooO0oo r6 = r1.trackSelectionFactory
            oOOO0O0O.o0Oo0Oo0.cWbN6pumKk r9 = r21.HISPj7KHQ7()
            oOOO0O0O.o0oOoo00.Wja3o2vx62 r6 = (oOOO0O0O.o0oOoo00.C4859Wja3o2vx62) r6
            oOOO0O0O.o0oOoo00.OooO[] r6 = r6.HISPj7KHQ7(r7, r9)
            oOOO0O0O.o0OOo0O.o000000[] r7 = new oOOO0O0O.o0OOo0O.o000000[r3]
            r10 = r12
        L_0x020a:
            if (r10 >= r3) goto L_0x0237
            int r9 = r0.eyd3OXAZgV(r10)
            boolean r11 = r4.eyd3OXAZgV(r10)
            if (r11 != 0) goto L_0x0231
            com.google.common.collect.ImmutableSet r11 = r4.o000O0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            boolean r9 = r11.contains(r9)
            if (r9 == 0) goto L_0x0223
            goto L_0x0231
        L_0x0223:
            int r9 = r0.eyd3OXAZgV(r10)
            r11 = -2
            if (r9 == r11) goto L_0x022e
            r9 = r6[r10]
            if (r9 == 0) goto L_0x0231
        L_0x022e:
            oOOO0O0O.o0OOo0O.o000000 r9 = oOOO0O0O.o0OOo0O.o000000.Wja3o2vx62
            goto L_0x0232
        L_0x0231:
            r9 = r5
        L_0x0232:
            r7[r10] = r9
            int r10 = r10 + 1
            goto L_0x020a
        L_0x0237:
            boolean r3 = r4.o000OOo0
            if (r3 == 0) goto L_0x02a7
            r3 = r8
            r4 = r3
            r10 = r12
        L_0x023e:
            int r5 = r22.Wja3o2vx62()
            if (r10 >= r5) goto L_0x0291
            int r5 = r0.eyd3OXAZgV(r10)
            r9 = r6[r10]
            r11 = 1
            if (r5 == r11) goto L_0x0254
            r11 = 2
            if (r5 != r11) goto L_0x0251
            goto L_0x0255
        L_0x0251:
            r12 = 32
            goto L_0x028d
        L_0x0254:
            r11 = 2
        L_0x0255:
            if (r9 == 0) goto L_0x0251
            r13 = r2[r10]
            oOOO0O0O.o0Oo0.o0OoOo0 r14 = r0.DxDJysLV5r(r10)
            oOOO0O0O.o0Oo0.Ooooooo r15 = r9.getTrackGroup()
            int r14 = r14.Wja3o2vx62(r15)
            r15 = r12
        L_0x0266:
            int r11 = r9.length()
            if (r15 >= r11) goto L_0x027e
            r11 = r13[r14]
            int r16 = r9.getIndexInTrackGroup(r15)
            r11 = r11[r16]
            r12 = 32
            r11 = r11 & r12
            if (r11 == r12) goto L_0x027a
            goto L_0x028d
        L_0x027a:
            int r15 = r15 + 1
            r12 = 0
            goto L_0x0266
        L_0x027e:
            r11 = 1
            r12 = 32
            if (r5 != r11) goto L_0x0289
            if (r4 == r8) goto L_0x0287
        L_0x0285:
            r10 = 0
            goto L_0x0292
        L_0x0287:
            r4 = r10
            goto L_0x028d
        L_0x0289:
            if (r3 == r8) goto L_0x028c
            goto L_0x0285
        L_0x028c:
            r3 = r10
        L_0x028d:
            int r10 = r10 + 1
            r12 = 0
            goto L_0x023e
        L_0x0291:
            r10 = 1
        L_0x0292:
            if (r4 == r8) goto L_0x0298
            if (r3 == r8) goto L_0x0298
            r8 = 1
            goto L_0x0299
        L_0x0298:
            r8 = 0
        L_0x0299:
            r0 = r10 & r8
            if (r0 == 0) goto L_0x02a7
            oOOO0O0O.o0OOo0O.o000000 r0 = new oOOO0O0O.o0OOo0O.o000000
            r2 = 1
            r0.<init>(r2)
            r7[r4] = r0
            r7[r3] = r0
        L_0x02a7:
            android.util.Pair r0 = android.util.Pair.create(r7, r6)
            return r0
        L_0x02ac:
            monitor-exit(r3)     // Catch:{ all -> 0x0024 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOoo00.OooO0o.cWbN6pumKk(oOOO0O0O.o0oOoo00.OooOO0O, int[][][], int[], oOOO0O0O.o0Oo0.OooOo00, oOOO0O0O.o0OOo0O.o00000oO):android.util.Pair");
    }
}
