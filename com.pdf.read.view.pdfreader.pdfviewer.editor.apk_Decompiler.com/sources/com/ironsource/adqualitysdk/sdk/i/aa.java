package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.w;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONObject;

public final class aa extends w<View> implements View.OnLayoutChangeListener, jn {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f92 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f93;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int[] f94 = {-195962772, -1974950459, 2032398468, 138799625, 1543825826, -577692779, 1357151006, 1309453754, -554458323, -1350134952, 639469298, -207331019, -66273853, 911925232, -1736004684, 696513830, -243687540, 604323};

    /* renamed from: ｋ  reason: contains not printable characters */
    private WeakHashMap<View, Boolean> f95 = new WeakHashMap<>();

    /* renamed from: ﾇ  reason: contains not printable characters */
    private a f96 = new a(this);

    /* renamed from: ﾒ  reason: contains not printable characters */
    private Class f97;

    public class a extends w.e {

        /* renamed from: ﮐ  reason: contains not printable characters */
        private static int f98 = 1;

        /* renamed from: ﱟ  reason: contains not printable characters */
        private static int f99 = 11;

        /* renamed from: ﺙ  reason: contains not printable characters */
        private static int f100 = 0;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static long f101 = -8479458958448729447L;

        /* renamed from: ﻐ  reason: contains not printable characters */
        private String f102;

        /* renamed from: ｋ  reason: contains not printable characters */
        private String f103;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private String f104;

        public a(aa aaVar) {
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public static /* synthetic */ String m286(a aVar) {
            int i = f98 + 35;
            f100 = i % 128;
            int i2 = i % 2;
            String str = aVar.f104;
            if (i2 == 0) {
                return str;
            }
            throw null;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public static /* synthetic */ String m288(a aVar) {
            int i = f98 + 29;
            int i2 = i % 128;
            f100 = i2;
            int i3 = i % 2;
            String str = aVar.f102;
            if (i3 != 0) {
                int i4 = 51 / 0;
            }
            f98 = (i2 + 113) % 128;
            return str;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public static /* synthetic */ String m290(a aVar) {
            int i = f98 + 73;
            f100 = i % 128;
            int i2 = i % 2;
            String str = aVar.f103;
            if (i2 == 0) {
                return str;
            }
            throw null;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private a m291(String str) {
            int i = f98;
            int i2 = i + 33;
            f100 = i2 % 128;
            if (i2 % 2 == 0) {
                this.f103 = str;
                int i3 = i + 91;
                f100 = i3 % 128;
                if (i3 % 2 == 0) {
                    return this;
                }
                throw null;
            }
            this.f103 = str;
            throw null;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        private a m292(String str) {
            int i = f98 + 73;
            int i2 = i % 128;
            f100 = i2;
            if (i % 2 == 0) {
                this.f104 = str;
                f98 = (i2 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
                return this;
            }
            this.f104 = str;
            throw null;
        }

        public a(aa aaVar, JSONObject jSONObject) {
            m287(jSONObject.optString(m289("띹䧱들䥥둹仝뗘九딹侲몙伾먠䲔", 21893 - KeyEvent.keyCodeFromString("")).intern()));
            m292(jSONObject.optString(m293("￿\u0010\u0003￿\u0011￝\u0006￻\r\r￨￻\u0007", 113 - KeyEvent.getDeadChar(0, 0), 12 - TextUtils.lastIndexOf("", '0', 0), false, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern()));
            m291(jSONObject.optString(m289("쪣뉝鯭䎛⬪ჭꀤ觝煇夂ڸ혊뾴", 10330 - ((byte) KeyEvent.getModifierMetaStateMask())).intern()));
            m4204(jSONObject.optString(m293("�\u000e\u0004\r￮\t￣\b\u0004￿", (Process.myPid() >> 22) + 113, 10 - TextUtils.indexOf("", "", 0), false, 1 - MotionEvent.axisFromString("")).intern()));
            m4206(false);
            m4203(!TextUtils.isEmpty(jSONObject.optString(m293("�\u000e\u0004\r￮\t￣\b\u0004￿", 113 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 10, false, 2 - View.resolveSize(0, 0)).intern())) || jSONObject.optBoolean(m289("ꌍ愲❻ꭸ榥⾡돱燜㘘멇硕㹤", 16871 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern()) || jSONObject.optBoolean(m293("\u0000￲\u0000\u000e\u0010\u000f\t\u0000\u0004\u0007￞\u0000\b\n\r\u0003￞�", TextUtils.getTrimmedLength("") + 112, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18, true, 5 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern()));
            m4201(jSONObject.optBoolean(m289("ꌍ愲❻ꭸ榥⾡돱燜㘘멇硕㹤", 16871 - View.resolveSize(0, 0)).intern()));
            m4199(jSONObject.optBoolean(m289("螡⡪촽矍ᢚ봩⟵좋浉", 25931 - KeyEvent.getDeadChar(0, 0)).intern()));
            m4205((List<String>) TextUtils.isEmpty(jSONObject.optString(m293("￼￿\u000e\u000b\b\u0002￦\b￻", TextUtils.indexOf("", '0', 0, 0) + 118, 8 - ImageFormat.getBitsPerPixel(0), false, (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 3).intern())) ? null : Arrays.asList(jSONObject.optString(m293("￼￿\u000e\u000b\b\u0002￦\b￻", 117 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 9 - KeyEvent.getDeadChar(0, 0), false, 4 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))).intern()).split(m289("", 15054 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))).intern())));
            m4208(jSONObject.optBoolean(m289("첚Ꝋ븴鄐槊䂏孢㈠Ԏᷘ", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 5938).intern(), true));
            m4207(false);
            m4198(jSONObject.optBoolean(m293("￿\n\u0002\u000b\u0003\t￻￹\u0004￷\n\t\u0004￟￻\u0002\u0006", 117 - (ViewConfiguration.getFadingEdgeLength() >> 16), KeyEvent.normalizeMetaState(0) + 17, true, TextUtils.getCapsMode("", 0, 0) + 5).intern()));
            m4200(jSONObject.optBoolean(m293("￧\u0006￨\u0007\u000b\f\u0001\u0005\b", KeyEvent.keyCodeFromString("") + 115, (ViewConfiguration.getScrollBarSize() >> 8) + 9, false, (Process.myPid() >> 22) + 6).intern()));
            m4202((List<String>) kc.m3872(jSONObject.optJSONArray(m293("￠\u0006￫\n\u000e￼\u0000\r￼\t\u0006\u0005￾", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 116, Color.blue(0) + 13, true, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 7).intern())));
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        private a m287(String str) {
            int i = f98 + 69;
            f100 = i % 128;
            if (i % 2 == 0) {
                this.f102 = str;
                return this;
            }
            this.f102 = str;
            throw null;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﻛ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m289(java.lang.String r6, int r7) {
            /*
                if (r6 == 0) goto L_0x0006
                char[] r6 = r6.toCharArray()
            L_0x0006:
                char[] r6 = (char[]) r6
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
                monitor-enter(r0)
                com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
                int r7 = r6.length     // Catch:{ all -> 0x002d }
                char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
                r1 = 0
                com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
            L_0x0013:
                int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                int r2 = r6.length     // Catch:{ all -> 0x002d }
                if (r1 >= r2) goto L_0x002f
                char r2 = r6[r1]     // Catch:{ all -> 0x002d }
                int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
                int r3 = r3 * r1
                r2 = r2 ^ r3
                long r2 = (long) r2     // Catch:{ all -> 0x002d }
                long r4 = f101     // Catch:{ all -> 0x002d }
                long r2 = r2 ^ r4
                int r2 = (int) r2     // Catch:{ all -> 0x002d }
                char r2 = (char) r2     // Catch:{ all -> 0x002d }
                r7[r1] = r2     // Catch:{ all -> 0x002d }
                int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                int r1 = r1 + 1
                com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
                goto L_0x0013
            L_0x002d:
                r6 = move-exception
                goto L_0x0036
            L_0x002f:
                java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
                r6.<init>(r7)     // Catch:{ all -> 0x002d }
                monitor-exit(r0)     // Catch:{ all -> 0x002d }
                return r6
            L_0x0036:
                monitor-exit(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.aa.a.m289(java.lang.String, int):java.lang.String");
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﾒ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m293(java.lang.String r6, int r7, int r8, boolean r9, int r10) {
            /*
                if (r6 == 0) goto L_0x0006
                char[] r6 = r6.toCharArray()
            L_0x0006:
                char[] r6 = (char[]) r6
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.b.f694
                monitor-enter(r0)
                char[] r1 = new char[r8]     // Catch:{ all -> 0x002f }
                r2 = 0
                com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
            L_0x0010:
                int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                if (r3 >= r8) goto L_0x0031
                char r3 = r6[r3]     // Catch:{ all -> 0x002f }
                com.ironsource.adqualitysdk.sdk.i.b.f693 = r3     // Catch:{ all -> 0x002f }
                int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                int r4 = com.ironsource.adqualitysdk.sdk.i.b.f693     // Catch:{ all -> 0x002f }
                int r4 = r4 + r7
                char r4 = (char) r4     // Catch:{ all -> 0x002f }
                r1[r3] = r4     // Catch:{ all -> 0x002f }
                int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                char r4 = r1[r3]     // Catch:{ all -> 0x002f }
                int r5 = f99     // Catch:{ all -> 0x002f }
                int r4 = r4 - r5
                char r4 = (char) r4     // Catch:{ all -> 0x002f }
                r1[r3] = r4     // Catch:{ all -> 0x002f }
                int r3 = r3 + 1
                com.ironsource.adqualitysdk.sdk.i.b.f695 = r3     // Catch:{ all -> 0x002f }
                goto L_0x0010
            L_0x002f:
                r6 = move-exception
                goto L_0x0067
            L_0x0031:
                if (r10 <= 0) goto L_0x0048
                com.ironsource.adqualitysdk.sdk.i.b.f696 = r10     // Catch:{ all -> 0x002f }
                char[] r6 = new char[r8]     // Catch:{ all -> 0x002f }
                java.lang.System.arraycopy(r1, r2, r6, r2, r8)     // Catch:{ all -> 0x002f }
                int r7 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
                int r10 = r8 - r7
                java.lang.System.arraycopy(r6, r2, r1, r10, r7)     // Catch:{ all -> 0x002f }
                int r7 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
                int r10 = r8 - r7
                java.lang.System.arraycopy(r6, r7, r1, r2, r10)     // Catch:{ all -> 0x002f }
            L_0x0048:
                if (r9 == 0) goto L_0x0060
                char[] r6 = new char[r8]     // Catch:{ all -> 0x002f }
                com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
            L_0x004e:
                int r7 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                if (r7 >= r8) goto L_0x005f
                int r9 = r8 - r7
                int r9 = r9 + -1
                char r9 = r1[r9]     // Catch:{ all -> 0x002f }
                r6[r7] = r9     // Catch:{ all -> 0x002f }
                int r7 = r7 + 1
                com.ironsource.adqualitysdk.sdk.i.b.f695 = r7     // Catch:{ all -> 0x002f }
                goto L_0x004e
            L_0x005f:
                r1 = r6
            L_0x0060:
                java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002f }
                r6.<init>(r1)     // Catch:{ all -> 0x002f }
                monitor-exit(r0)     // Catch:{ all -> 0x002f }
                return r6
            L_0x0067:
                monitor-exit(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.aa.a.m293(java.lang.String, int, int, boolean, int):java.lang.String");
        }
    }

    public aa(JSONObject jSONObject) {
        super((iq) null);
        m283(jSONObject);
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static View m272(View view) {
        int i = f92;
        int i2 = i + 19;
        f93 = i2 % 128;
        if (i2 % 2 == 0) {
            f93 = (i + 97) % 128;
            return view;
        }
        throw null;
    }

    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        f92 = (f93 + 107) % 128;
        try {
            View r2 = m274(view, this.f97);
            if (r2 != null) {
                int i9 = f93 + 101;
                f92 = i9 % 128;
                if (i9 % 2 != 0) {
                    m277(r2);
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                m277(r2);
                view.removeOnLayoutChangeListener(this);
                throw null;
            }
        } catch (Throwable th) {
            kb.m3855(m275(new int[]{1129516775, -1303352334, -2101213116, 156721360, -1034859228, 1689706910, 154523856, -264714292, -696253829, -1596625137}, 'C' - AndroidCharacter.getMirror('0')).intern(), m275(new int[]{1277651798, -73075828, 1075651811, -1570608783, 1759727075, 77633652, -1305248445, 134319199, 561352239, 1369803384, -1295515608, 403547890}, 23 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), th, false);
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m278() {
        int i = f92 + 33;
        f93 = i % 128;
        if (i % 2 == 0) {
            m4219((p) null);
            jj.m3689().m3696(this);
            return;
        }
        m4219((p) null);
        jj.m3689().m3696(this);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final p<WebView, View> m280() {
        int i = (f93 + 11) % 128;
        f92 = i;
        int i2 = i + 23;
        f93 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 76 / 0;
        }
        return this;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final /* synthetic */ View m282(Object obj) {
        f93 = (f92 + 15) % 128;
        View r3 = m272((View) obj);
        int i = f92 + 65;
        f93 = i % 128;
        if (i % 2 != 0) {
            int i2 = 66 / 0;
        }
        return r3;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final /* synthetic */ void m285(Object obj, List list) {
        int i = f93 + 43;
        f92 = i % 128;
        int i2 = i % 2;
        m271((View) obj, list);
        if (i2 != 0) {
            f93 = (f92 + 97) % 128;
            return;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private View m273(View view, String str) {
        ViewGroup viewGroup;
        int i;
        int i2 = f93 + 79;
        int i3 = i2 % 128;
        f92 = i3;
        if (i2 % 2 != 0) {
            if (view instanceof ViewGroup) {
                int i4 = i3 + 77;
                f93 = i4 % 128;
                if (i4 % 2 != 0) {
                    viewGroup = (ViewGroup) view;
                    i = 1;
                } else {
                    viewGroup = (ViewGroup) view;
                    i = 0;
                }
                while (i < viewGroup.getChildCount()) {
                    View childAt = viewGroup.getChildAt(i);
                    if (!(!childAt.getClass().getName().startsWith(str))) {
                        return childAt;
                    }
                    View r3 = m273(childAt, str);
                    if (r3 != null) {
                        return r3;
                    }
                    i++;
                }
            }
            return null;
        }
        boolean z = view instanceof ViewGroup;
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m281(View view) {
        View r4;
        View r0 = m274(view, this.f97);
        if (r0 != null) {
            m277(r0);
            return;
        }
        if (!(TextUtils.isEmpty(a.m290(this.f96)) || (r4 = m273(view, a.m290(this.f96))) == null)) {
            int i = f92 + 19;
            f93 = i % 128;
            int i2 = i % 2;
            r4.addOnLayoutChangeListener(this);
            if (i2 != 0) {
                throw null;
            }
        }
        int i3 = f92 + 57;
        f93 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m283(JSONObject jSONObject) {
        a aVar = new a(this, jSONObject);
        m4180((w<T>.e) aVar);
        this.f96 = aVar;
        try {
            this.f97 = Class.forName(a.m286(aVar));
            f93 = (f92 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            m276();
            int i = f92 + 95;
            f93 = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        } catch (ClassNotFoundException e) {
            String intern = m275(new int[]{1129516775, -1303352334, -2101213116, 156721360, -1034859228, 1689706910, 154523856, -264714292, -696253829, -1596625137}, 19 - ExpandableListView.getPackedPositionGroup(0)).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m275(new int[]{1277651798, -73075828, 157021924, -1170254582, 994903990, -1347846206, 1359229212, 1802901281, -505145627, -742090904, -768612974, -2144440920, -2094029601, 434054352, 2145809065, 1992710471}, 32 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))).intern());
            sb.append(a.m286(aVar));
            sb.append(m275(new int[]{-1854616036, -2017920942}, 2 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern());
            sb.append(e.getLocalizedMessage());
            n.m3952(intern, sb.toString());
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final ab m284() {
        ad adVar = new ad();
        f92 = (f93 + 77) % 128;
        return adVar;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m277(View view) {
        if (!this.f95.containsKey(view)) {
            f93 = (f92 + 35) % 128;
            this.f95.put(view, Boolean.TRUE);
            m4177(view, Integer.toHexString(view.hashCode()));
            f92 = (f93 + 17) % 128;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m279(View view) {
        int i = f93 + 37;
        f92 = i % 128;
        if (i % 2 != 0) {
            View r0 = m274(view, this.f97);
            if (r0 != null && this.f95.remove(r0) != null) {
                int i2 = f93 + 31;
                f92 = i2 % 128;
                int i3 = i2 % 2;
                m4176(view);
                if (i3 == 0) {
                    int i4 = 14 / 0;
                    return;
                }
                return;
            }
            return;
        }
        m274(view, this.f97);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m276() {
        int i = f93 + 87;
        f92 = i % 128;
        if (i % 2 != 0) {
            jj.m3689().m3695((jn) this);
        } else {
            jj.m3689().m3695((jn) this);
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private View m274(View view, Class cls) {
        f93 = (f92 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = 0;
        while (i < viewGroup.getChildCount()) {
            f93 = (f92 + 35) % 128;
            View childAt = viewGroup.getChildAt(i);
            if (cls.isAssignableFrom(childAt.getClass())) {
                return childAt;
            }
            View r1 = m274(childAt, cls);
            if (r1 != null) {
                return r1;
            }
            i++;
            f93 = (f92 + 57) % 128;
        }
        return null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m271(View view, List<WebView> list) {
        String r3;
        List<String> list2;
        Class<WebView> cls;
        boolean z;
        int i = f93 + 13;
        f92 = i % 128;
        if (i % 2 == 0) {
            r3 = a.m288(this.f96);
            list2 = this.f96.f3072;
            cls = WebView.class;
            z = false;
        } else {
            r3 = a.m288(this.f96);
            list2 = this.f96.f3072;
            cls = WebView.class;
            z = true;
        }
        ke.m3902(view, cls, r3, z, false, (List<Integer>) null, list2, list);
        int i2 = f93 + 115;
        f92 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 8 / 0;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m275(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f94.clone();
                d.f1606 = 0;
                while (true) {
                    int i2 = d.f1606;
                    if (i2 < iArr.length) {
                        int i3 = iArr[i2];
                        char c = (char) (i3 >> 16);
                        cArr[0] = c;
                        char c2 = (char) i3;
                        cArr[1] = c2;
                        char c3 = (char) (iArr[i2 + 1] >> 16);
                        cArr[2] = c3;
                        char c4 = (char) iArr[i2 + 1];
                        cArr[3] = c4;
                        d.f1609 = (c << 16) + c2;
                        d.f1607 = (c3 << 16) + c4;
                        d.m2565(iArr2);
                        for (int i4 = 0; i4 < 16; i4++) {
                            int i5 = d.f1609 ^ iArr2[i4];
                            d.f1609 = i5;
                            int r7 = d.m2564(i5) ^ d.f1607;
                            int i6 = d.f1609;
                            d.f1609 = r7;
                            d.f1607 = i6;
                        }
                        int i7 = d.f1609;
                        int i8 = d.f1607;
                        d.f1609 = i8;
                        d.f1607 = i7;
                        int i9 = i7 ^ iArr2[16];
                        d.f1607 = i9;
                        int i10 = i8 ^ iArr2[17];
                        d.f1609 = i10;
                        cArr[0] = (char) (i10 >>> 16);
                        cArr[1] = (char) i10;
                        cArr[2] = (char) (i9 >>> 16);
                        cArr[3] = (char) i9;
                        d.m2565(iArr2);
                        int i11 = d.f1606;
                        cArr2[i11 << 1] = cArr[0];
                        cArr2[(i11 << 1) + 1] = cArr[1];
                        cArr2[(i11 << 1) + 2] = cArr[2];
                        cArr2[(i11 << 1) + 3] = cArr[3];
                        d.f1606 = i11 + 2;
                    } else {
                        str = new String(cArr2, 0, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
