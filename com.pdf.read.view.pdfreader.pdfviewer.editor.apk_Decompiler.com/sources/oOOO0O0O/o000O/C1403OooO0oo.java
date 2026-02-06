package oOOO0O0O.o000O;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.artifex.sonui.editor.R;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OooOO.C8026OyIbF7L6XB;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: oOOO0O0O.o000O.OooO0oo  reason: case insensitive filesystem */
public final class C1403OooO0oo {
    private static final int ALPHA = 43;
    private static final int ANIMATE_CIRCLE_ANGLE_TO = 82;
    private static final int ANIMATE_RELATIVE_TO = 64;
    private static final int BARRIER_ALLOWS_GONE_WIDGETS = 75;
    private static final int BARRIER_DIRECTION = 72;
    private static final int BARRIER_MARGIN = 73;
    private static final int BARRIER_TYPE = 1;
    private static final int BASELINE_MARGIN = 93;
    private static final int BASELINE_TO_BASELINE = 1;
    private static final int BASELINE_TO_BOTTOM = 92;
    private static final int BASELINE_TO_TOP = 91;
    private static final int BOTTOM_MARGIN = 2;
    private static final int BOTTOM_TO_BOTTOM = 3;
    private static final int BOTTOM_TO_TOP = 4;
    private static final int CHAIN_USE_RTL = 71;
    private static final int CIRCLE = 61;
    private static final int CIRCLE_ANGLE = 63;
    private static final int CIRCLE_RADIUS = 62;
    private static final int CONSTRAINED_HEIGHT = 81;
    private static final int CONSTRAINED_WIDTH = 80;
    private static final int CONSTRAINT_REFERENCED_IDS = 74;
    private static final int CONSTRAINT_TAG = 77;
    private static final boolean DEBUG = false;
    private static final int DIMENSION_RATIO = 5;
    private static final int DRAW_PATH = 66;
    private static final int EDITOR_ABSOLUTE_X = 6;
    private static final int EDITOR_ABSOLUTE_Y = 7;
    private static final int ELEVATION = 44;
    private static final int END_MARGIN = 8;
    private static final int END_TO_END = 9;
    private static final int END_TO_START = 10;
    private static final String ERROR_MESSAGE = "XML parser error must be within a Constraint ";
    private static final int GONE_BASELINE_MARGIN = 94;
    private static final int GONE_BOTTOM_MARGIN = 11;
    private static final int GONE_END_MARGIN = 12;
    private static final int GONE_LEFT_MARGIN = 13;
    private static final int GONE_RIGHT_MARGIN = 14;
    private static final int GONE_START_MARGIN = 15;
    private static final int GONE_TOP_MARGIN = 16;
    private static final int GUIDELINE_USE_RTL = 99;
    private static final int GUIDE_BEGIN = 17;
    private static final int GUIDE_END = 18;
    private static final int GUIDE_PERCENT = 19;
    private static final int HEIGHT_DEFAULT = 55;
    private static final int HEIGHT_MAX = 57;
    private static final int HEIGHT_MIN = 59;
    private static final int HEIGHT_PERCENT = 70;
    private static final int HORIZONTAL_BIAS = 20;
    private static final int HORIZONTAL_STYLE = 41;
    private static final int HORIZONTAL_WEIGHT = 39;
    private static final int INTERNAL_MATCH_CONSTRAINT = -3;
    private static final int INTERNAL_MATCH_PARENT = -1;
    private static final int INTERNAL_WRAP_CONTENT = -2;
    private static final int INTERNAL_WRAP_CONTENT_CONSTRAINED = -4;
    private static final String KEY_PERCENT_PARENT = "parent";
    private static final String KEY_RATIO = "ratio";
    private static final String KEY_WEIGHT = "weight";
    private static final int LAYOUT_CONSTRAINT_HEIGHT = 96;
    private static final int LAYOUT_CONSTRAINT_WIDTH = 95;
    private static final int LAYOUT_HEIGHT = 21;
    private static final int LAYOUT_VISIBILITY = 22;
    private static final int LAYOUT_WIDTH = 23;
    private static final int LAYOUT_WRAP_BEHAVIOR = 97;
    private static final int LEFT_MARGIN = 24;
    private static final int LEFT_TO_LEFT = 25;
    private static final int LEFT_TO_RIGHT = 26;
    private static final int MOTION_STAGGER = 79;
    private static final int MOTION_TARGET = 98;
    private static final int ORIENTATION = 27;
    private static final int PATH_MOTION_ARC = 76;
    private static final int PROGRESS = 68;
    private static final int QUANTIZE_MOTION_INTERPOLATOR = 86;
    private static final int QUANTIZE_MOTION_INTERPOLATOR_ID = 89;
    private static final int QUANTIZE_MOTION_INTERPOLATOR_STR = 90;
    private static final int QUANTIZE_MOTION_INTERPOLATOR_TYPE = 88;
    private static final int QUANTIZE_MOTION_PHASE = 85;
    private static final int QUANTIZE_MOTION_STEPS = 84;
    private static final int RIGHT_MARGIN = 28;
    private static final int RIGHT_TO_LEFT = 29;
    private static final int RIGHT_TO_RIGHT = 30;
    private static final int ROTATION = 60;
    private static final int ROTATION_X = 45;
    private static final int ROTATION_Y = 46;
    private static final int SCALE_X = 47;
    private static final int SCALE_Y = 48;
    private static final int START_MARGIN = 31;
    private static final int START_TO_END = 32;
    private static final int START_TO_START = 33;
    private static final String TAG = "ConstraintSet";
    private static final int TOP_MARGIN = 34;
    private static final int TOP_TO_BOTTOM = 35;
    private static final int TOP_TO_TOP = 36;
    private static final int TRANSFORM_PIVOT_TARGET = 83;
    private static final int TRANSFORM_PIVOT_X = 49;
    private static final int TRANSFORM_PIVOT_Y = 50;
    private static final int TRANSITION_EASING = 65;
    private static final int TRANSITION_PATH_ROTATE = 67;
    private static final int TRANSLATION_X = 51;
    private static final int TRANSLATION_Y = 52;
    private static final int TRANSLATION_Z = 53;
    private static final int UNUSED = 87;
    private static final int VERTICAL_BIAS = 37;
    private static final int VERTICAL_STYLE = 42;
    private static final int VERTICAL_WEIGHT = 40;
    private static final int VIEW_ID = 38;
    /* access modifiers changed from: private */
    public static final int[] VISIBILITY_FLAGS = {0, 4, 8};
    private static final int VISIBILITY_MODE = 78;
    private static final int WIDTH_DEFAULT = 54;
    private static final int WIDTH_MAX = 56;
    private static final int WIDTH_MIN = 58;
    private static final int WIDTH_PERCENT = 69;
    private static SparseIntArray sMapToConstant = new SparseIntArray();
    private static SparseIntArray sOverrideMapToConstant = new SparseIntArray();
    private HashMap<Integer, OooO0OO> mConstraints = new HashMap<>();
    private boolean mForceId = true;
    private String[] mMatchLabels = new String[0];
    private HashMap<String, Wja3o2vx62> mSavedAttributes = new HashMap<>();
    private boolean mValidate;

    static {
        sMapToConstant.append(82, 25);
        sMapToConstant.append(83, 26);
        sMapToConstant.append(85, 29);
        sMapToConstant.append(86, 30);
        sMapToConstant.append(92, 36);
        sMapToConstant.append(91, 35);
        sMapToConstant.append(63, 4);
        sMapToConstant.append(62, 3);
        sMapToConstant.append(58, 1);
        sMapToConstant.append(60, 91);
        sMapToConstant.append(59, 92);
        sMapToConstant.append(101, 6);
        sMapToConstant.append(102, 7);
        sMapToConstant.append(70, 17);
        sMapToConstant.append(71, 18);
        sMapToConstant.append(72, 19);
        sMapToConstant.append(54, 99);
        sMapToConstant.append(0, 27);
        sMapToConstant.append(87, 32);
        sMapToConstant.append(88, 33);
        sMapToConstant.append(69, 10);
        sMapToConstant.append(68, 9);
        sMapToConstant.append(106, 13);
        sMapToConstant.append(109, 16);
        sMapToConstant.append(107, 14);
        sMapToConstant.append(104, 11);
        sMapToConstant.append(108, 15);
        sMapToConstant.append(105, 12);
        sMapToConstant.append(95, 40);
        sMapToConstant.append(80, 39);
        sMapToConstant.append(79, 41);
        sMapToConstant.append(94, 42);
        sMapToConstant.append(78, 20);
        sMapToConstant.append(93, 37);
        sMapToConstant.append(67, 5);
        sMapToConstant.append(81, 87);
        sMapToConstant.append(90, 87);
        sMapToConstant.append(84, 87);
        sMapToConstant.append(61, 87);
        sMapToConstant.append(57, 87);
        sMapToConstant.append(5, 24);
        sMapToConstant.append(7, 28);
        sMapToConstant.append(23, 31);
        sMapToConstant.append(24, 8);
        sMapToConstant.append(6, 34);
        sMapToConstant.append(8, 2);
        sMapToConstant.append(3, 23);
        sMapToConstant.append(4, 21);
        sMapToConstant.append(96, 95);
        sMapToConstant.append(73, 96);
        sMapToConstant.append(2, 22);
        sMapToConstant.append(13, 43);
        sMapToConstant.append(26, 44);
        sMapToConstant.append(21, 45);
        sMapToConstant.append(22, 46);
        sMapToConstant.append(20, 60);
        sMapToConstant.append(18, 47);
        sMapToConstant.append(19, 48);
        sMapToConstant.append(14, 49);
        sMapToConstant.append(15, 50);
        sMapToConstant.append(16, 51);
        sMapToConstant.append(17, 52);
        sMapToConstant.append(25, 53);
        sMapToConstant.append(97, 54);
        sMapToConstant.append(74, 55);
        sMapToConstant.append(98, 56);
        sMapToConstant.append(75, 57);
        sMapToConstant.append(99, 58);
        sMapToConstant.append(76, 59);
        sMapToConstant.append(64, 61);
        sMapToConstant.append(66, 62);
        sMapToConstant.append(65, 63);
        sMapToConstant.append(28, 64);
        sMapToConstant.append(Sdk$SDKError.Reason.TPAT_ERROR_VALUE, 65);
        sMapToConstant.append(35, 66);
        sMapToConstant.append(Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 67);
        sMapToConstant.append(113, 79);
        sMapToConstant.append(1, 38);
        sMapToConstant.append(112, 68);
        sMapToConstant.append(100, 69);
        sMapToConstant.append(77, 70);
        sMapToConstant.append(111, 97);
        sMapToConstant.append(32, 71);
        sMapToConstant.append(30, 72);
        sMapToConstant.append(31, 73);
        sMapToConstant.append(33, 74);
        sMapToConstant.append(29, 75);
        sMapToConstant.append(114, 76);
        sMapToConstant.append(89, 77);
        sMapToConstant.append(Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 78);
        sMapToConstant.append(56, 80);
        sMapToConstant.append(55, 81);
        sMapToConstant.append(116, 82);
        sMapToConstant.append(R.styleable.AppCompatTheme_windowNoTitle, 83);
        sMapToConstant.append(119, 84);
        sMapToConstant.append(118, 85);
        sMapToConstant.append(117, 86);
        sOverrideMapToConstant.append(85, 6);
        sOverrideMapToConstant.append(85, 7);
        sOverrideMapToConstant.append(0, 27);
        sOverrideMapToConstant.append(89, 13);
        sOverrideMapToConstant.append(92, 16);
        sOverrideMapToConstant.append(90, 14);
        sOverrideMapToConstant.append(87, 11);
        sOverrideMapToConstant.append(91, 15);
        sOverrideMapToConstant.append(88, 12);
        sOverrideMapToConstant.append(78, 40);
        sOverrideMapToConstant.append(71, 39);
        sOverrideMapToConstant.append(70, 41);
        sOverrideMapToConstant.append(77, 42);
        sOverrideMapToConstant.append(69, 20);
        sOverrideMapToConstant.append(76, 37);
        sOverrideMapToConstant.append(60, 5);
        sOverrideMapToConstant.append(72, 87);
        sOverrideMapToConstant.append(75, 87);
        sOverrideMapToConstant.append(73, 87);
        sOverrideMapToConstant.append(57, 87);
        sOverrideMapToConstant.append(56, 87);
        sOverrideMapToConstant.append(5, 24);
        sOverrideMapToConstant.append(7, 28);
        sOverrideMapToConstant.append(23, 31);
        sOverrideMapToConstant.append(24, 8);
        sOverrideMapToConstant.append(6, 34);
        sOverrideMapToConstant.append(8, 2);
        sOverrideMapToConstant.append(3, 23);
        sOverrideMapToConstant.append(4, 21);
        sOverrideMapToConstant.append(79, 95);
        sOverrideMapToConstant.append(64, 96);
        sOverrideMapToConstant.append(2, 22);
        sOverrideMapToConstant.append(13, 43);
        sOverrideMapToConstant.append(26, 44);
        sOverrideMapToConstant.append(21, 45);
        sOverrideMapToConstant.append(22, 46);
        sOverrideMapToConstant.append(20, 60);
        sOverrideMapToConstant.append(18, 47);
        sOverrideMapToConstant.append(19, 48);
        sOverrideMapToConstant.append(14, 49);
        sOverrideMapToConstant.append(15, 50);
        sOverrideMapToConstant.append(16, 51);
        sOverrideMapToConstant.append(17, 52);
        sOverrideMapToConstant.append(25, 53);
        sOverrideMapToConstant.append(80, 54);
        sOverrideMapToConstant.append(65, 55);
        sOverrideMapToConstant.append(81, 56);
        sOverrideMapToConstant.append(66, 57);
        sOverrideMapToConstant.append(82, 58);
        sOverrideMapToConstant.append(67, 59);
        sOverrideMapToConstant.append(59, 62);
        sOverrideMapToConstant.append(58, 63);
        sOverrideMapToConstant.append(28, 64);
        sOverrideMapToConstant.append(105, 65);
        sOverrideMapToConstant.append(34, 66);
        sOverrideMapToConstant.append(106, 67);
        sOverrideMapToConstant.append(96, 79);
        sOverrideMapToConstant.append(1, 38);
        sOverrideMapToConstant.append(97, 98);
        sOverrideMapToConstant.append(95, 68);
        sOverrideMapToConstant.append(83, 69);
        sOverrideMapToConstant.append(68, 70);
        sOverrideMapToConstant.append(32, 71);
        sOverrideMapToConstant.append(30, 72);
        sOverrideMapToConstant.append(31, 73);
        sOverrideMapToConstant.append(33, 74);
        sOverrideMapToConstant.append(29, 75);
        sOverrideMapToConstant.append(98, 76);
        sOverrideMapToConstant.append(74, 77);
        sOverrideMapToConstant.append(107, 78);
        sOverrideMapToConstant.append(55, 80);
        sOverrideMapToConstant.append(54, 81);
        sOverrideMapToConstant.append(100, 82);
        sOverrideMapToConstant.append(104, 83);
        sOverrideMapToConstant.append(103, 84);
        sOverrideMapToConstant.append(102, 85);
        sOverrideMapToConstant.append(101, 86);
        sOverrideMapToConstant.append(94, 97);
    }

    public static int[] BsUTWEAMAI(HISPj7KHQ7 hISPj7KHQ7, String str) {
        int i;
        Object OooO00o;
        String[] split = str.split(",");
        Context context = hISPj7KHQ7.getContext();
        int[] iArr = new int[split.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < split.length) {
            String trim = split[i2].trim();
            try {
                i = OooOO0.class.getField(trim).getInt((Object) null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i == 0 && hISPj7KHQ7.isInEditMode() && (hISPj7KHQ7.getParent() instanceof ConstraintLayout) && (OooO00o = ((ConstraintLayout) hISPj7KHQ7.getParent()).OooO00o(trim)) != null && (OooO00o instanceof Integer)) {
                i = ((Integer) OooO00o).intValue();
            }
            iArr[i3] = i;
            i2++;
            i3++;
        }
        return i3 != split.length ? Arrays.copyOf(iArr, i3) : iArr;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0043  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void OooO00o(java.lang.Object r7, android.content.res.TypedArray r8, int r9, int r10) {
        /*
            if (r7 != 0) goto L_0x0003
            return
        L_0x0003:
            android.util.TypedValue r0 = r8.peekValue(r9)
            int r0 = r0.type
            r1 = 3
            r2 = 23
            r3 = 21
            r4 = 1
            r5 = 5
            r6 = 0
            if (r0 == r1) goto L_0x006f
            if (r0 == r5) goto L_0x002c
            int r8 = r8.getInt(r9, r6)
            r9 = -4
            r0 = -2
            if (r8 == r9) goto L_0x002a
            r9 = -3
            if (r8 == r9) goto L_0x0025
            if (r8 == r0) goto L_0x0027
            r9 = -1
            if (r8 == r9) goto L_0x0027
        L_0x0025:
            r4 = r6
            goto L_0x0031
        L_0x0027:
            r4 = r6
            r6 = r8
            goto L_0x0031
        L_0x002a:
            r6 = r0
            goto L_0x0031
        L_0x002c:
            int r8 = r8.getDimensionPixelSize(r9, r6)
            goto L_0x0027
        L_0x0031:
            boolean r8 = r7 instanceof oOOO0O0O.o000O.R7N8DF4OVS
            if (r8 == 0) goto L_0x0043
            oOOO0O0O.o000O.R7N8DF4OVS r7 = (oOOO0O0O.o000O.R7N8DF4OVS) r7
            if (r10 != 0) goto L_0x003e
            r7.width = r6
            r7.Oooo0oO = r4
            goto L_0x006e
        L_0x003e:
            r7.height = r6
            r7.Oooo0oo = r4
            goto L_0x006e
        L_0x0043:
            boolean r8 = r7 instanceof oOOO0O0O.o000O.C1400OooO0Oo
            if (r8 == 0) goto L_0x0055
            oOOO0O0O.o000O.OooO0Oo r7 = (oOOO0O0O.o000O.C1400OooO0Oo) r7
            if (r10 != 0) goto L_0x0050
            r7.Wja3o2vx62 = r6
            r7.Ooooo0o = r4
            goto L_0x006e
        L_0x0050:
            r7.eyd3OXAZgV = r6
            r7.OooooO0 = r4
            goto L_0x006e
        L_0x0055:
            boolean r8 = r7 instanceof oOOO0O0O.o000O.OooO0O0
            if (r8 == 0) goto L_0x006e
            oOOO0O0O.o000O.OooO0O0 r7 = (oOOO0O0O.o000O.OooO0O0) r7
            if (r10 != 0) goto L_0x0066
            r7.Wja3o2vx62(r2, r6)
            r8 = 80
            r7.DxDJysLV5r(r8, r4)
            goto L_0x006e
        L_0x0066:
            r7.Wja3o2vx62(r3, r6)
            r8 = 81
            r7.DxDJysLV5r(r8, r4)
        L_0x006e:
            return
        L_0x006f:
            java.lang.String r8 = r8.getString(r9)
            if (r8 != 0) goto L_0x0077
            goto L_0x0177
        L_0x0077:
            r9 = 61
            int r9 = r8.indexOf(r9)
            int r0 = r8.length()
            if (r9 <= 0) goto L_0x0177
            int r0 = r0 - r4
            if (r9 >= r0) goto L_0x0177
            java.lang.String r0 = r8.substring(r6, r9)
            int r9 = r9 + r4
            java.lang.String r8 = r8.substring(r9)
            int r9 = r8.length()
            if (r9 <= 0) goto L_0x0177
            java.lang.String r9 = r0.trim()
            java.lang.String r8 = r8.trim()
            java.lang.String r0 = "ratio"
            boolean r0 = r0.equalsIgnoreCase(r9)
            if (r0 == 0) goto L_0x00cc
            boolean r9 = r7 instanceof oOOO0O0O.o000O.R7N8DF4OVS
            if (r9 == 0) goto L_0x00b7
            oOOO0O0O.o000O.R7N8DF4OVS r7 = (oOOO0O0O.o000O.R7N8DF4OVS) r7
            if (r10 != 0) goto L_0x00b0
            r7.width = r6
            goto L_0x00b2
        L_0x00b0:
            r7.height = r6
        L_0x00b2:
            OooO0O0(r7, r8)
            goto L_0x0177
        L_0x00b7:
            boolean r9 = r7 instanceof oOOO0O0O.o000O.C1400OooO0Oo
            if (r9 == 0) goto L_0x00c1
            oOOO0O0O.o000O.OooO0Oo r7 = (oOOO0O0O.o000O.C1400OooO0Oo) r7
            r7.OooOOOo = r8
            goto L_0x0177
        L_0x00c1:
            boolean r9 = r7 instanceof oOOO0O0O.o000O.OooO0O0
            if (r9 == 0) goto L_0x0177
            oOOO0O0O.o000O.OooO0O0 r7 = (oOOO0O0O.o000O.OooO0O0) r7
            r7.eyd3OXAZgV(r5, r8)
            goto L_0x0177
        L_0x00cc:
            java.lang.String r0 = "weight"
            boolean r0 = r0.equalsIgnoreCase(r9)
            if (r0 == 0) goto L_0x011a
            float r8 = java.lang.Float.parseFloat(r8)     // Catch:{ NumberFormatException -> 0x0177 }
            boolean r9 = r7 instanceof oOOO0O0O.o000O.R7N8DF4OVS     // Catch:{ NumberFormatException -> 0x0177 }
            if (r9 == 0) goto L_0x00ec
            oOOO0O0O.o000O.R7N8DF4OVS r7 = (oOOO0O0O.o000O.R7N8DF4OVS) r7     // Catch:{ NumberFormatException -> 0x0177 }
            if (r10 != 0) goto L_0x00e6
            r7.width = r6     // Catch:{ NumberFormatException -> 0x0177 }
            r7.OooOoO0 = r8     // Catch:{ NumberFormatException -> 0x0177 }
            goto L_0x0177
        L_0x00e6:
            r7.height = r6     // Catch:{ NumberFormatException -> 0x0177 }
            r7.OooOoO = r8     // Catch:{ NumberFormatException -> 0x0177 }
            goto L_0x0177
        L_0x00ec:
            boolean r9 = r7 instanceof oOOO0O0O.o000O.C1400OooO0Oo     // Catch:{ NumberFormatException -> 0x0177 }
            if (r9 == 0) goto L_0x0100
            oOOO0O0O.o000O.OooO0Oo r7 = (oOOO0O0O.o000O.C1400OooO0Oo) r7     // Catch:{ NumberFormatException -> 0x0177 }
            if (r10 != 0) goto L_0x00fa
            r7.Wja3o2vx62 = r6     // Catch:{ NumberFormatException -> 0x0177 }
            r7.Oooo0o0 = r8     // Catch:{ NumberFormatException -> 0x0177 }
            goto L_0x0177
        L_0x00fa:
            r7.eyd3OXAZgV = r6     // Catch:{ NumberFormatException -> 0x0177 }
            r7.Oooo0OO = r8     // Catch:{ NumberFormatException -> 0x0177 }
            goto L_0x0177
        L_0x0100:
            boolean r9 = r7 instanceof oOOO0O0O.o000O.OooO0O0     // Catch:{ NumberFormatException -> 0x0177 }
            if (r9 == 0) goto L_0x0177
            oOOO0O0O.o000O.OooO0O0 r7 = (oOOO0O0O.o000O.OooO0O0) r7     // Catch:{ NumberFormatException -> 0x0177 }
            if (r10 != 0) goto L_0x0111
            r7.Wja3o2vx62(r2, r6)     // Catch:{ NumberFormatException -> 0x0177 }
            r9 = 39
            r7.HISPj7KHQ7(r8, r9)     // Catch:{ NumberFormatException -> 0x0177 }
            goto L_0x0177
        L_0x0111:
            r7.Wja3o2vx62(r3, r6)     // Catch:{ NumberFormatException -> 0x0177 }
            r9 = 40
            r7.HISPj7KHQ7(r8, r9)     // Catch:{ NumberFormatException -> 0x0177 }
            goto L_0x0177
        L_0x011a:
            java.lang.String r0 = "parent"
            boolean r9 = r0.equalsIgnoreCase(r9)
            if (r9 == 0) goto L_0x0177
            float r8 = java.lang.Float.parseFloat(r8)     // Catch:{ NumberFormatException -> 0x0177 }
            r9 = 1065353216(0x3f800000, float:1.0)
            float r8 = java.lang.Math.min(r9, r8)     // Catch:{ NumberFormatException -> 0x0177 }
            r9 = 0
            float r8 = java.lang.Math.max(r9, r8)     // Catch:{ NumberFormatException -> 0x0177 }
            boolean r9 = r7 instanceof oOOO0O0O.o000O.R7N8DF4OVS     // Catch:{ NumberFormatException -> 0x0177 }
            r0 = 2
            if (r9 == 0) goto L_0x0148
            oOOO0O0O.o000O.R7N8DF4OVS r7 = (oOOO0O0O.o000O.R7N8DF4OVS) r7     // Catch:{ NumberFormatException -> 0x0177 }
            if (r10 != 0) goto L_0x0141
            r7.width = r6     // Catch:{ NumberFormatException -> 0x0177 }
            r7.Oooo0 = r8     // Catch:{ NumberFormatException -> 0x0177 }
            r7.OooOoo = r0     // Catch:{ NumberFormatException -> 0x0177 }
            goto L_0x0177
        L_0x0141:
            r7.height = r6     // Catch:{ NumberFormatException -> 0x0177 }
            r7.Oooo0O0 = r8     // Catch:{ NumberFormatException -> 0x0177 }
            r7.OooOooO = r0     // Catch:{ NumberFormatException -> 0x0177 }
            goto L_0x0177
        L_0x0148:
            boolean r9 = r7 instanceof oOOO0O0O.o000O.C1400OooO0Oo     // Catch:{ NumberFormatException -> 0x0177 }
            if (r9 == 0) goto L_0x015e
            oOOO0O0O.o000O.OooO0Oo r7 = (oOOO0O0O.o000O.C1400OooO0Oo) r7     // Catch:{ NumberFormatException -> 0x0177 }
            if (r10 != 0) goto L_0x0157
            r7.Wja3o2vx62 = r6     // Catch:{ NumberFormatException -> 0x0177 }
            r7.OoooOO0 = r8     // Catch:{ NumberFormatException -> 0x0177 }
            r7.Oooo0oo = r0     // Catch:{ NumberFormatException -> 0x0177 }
            goto L_0x0177
        L_0x0157:
            r7.eyd3OXAZgV = r6     // Catch:{ NumberFormatException -> 0x0177 }
            r7.o000oOoO = r8     // Catch:{ NumberFormatException -> 0x0177 }
            r7.Oooo = r0     // Catch:{ NumberFormatException -> 0x0177 }
            goto L_0x0177
        L_0x015e:
            boolean r8 = r7 instanceof oOOO0O0O.o000O.OooO0O0     // Catch:{ NumberFormatException -> 0x0177 }
            if (r8 == 0) goto L_0x0177
            oOOO0O0O.o000O.OooO0O0 r7 = (oOOO0O0O.o000O.OooO0O0) r7     // Catch:{ NumberFormatException -> 0x0177 }
            if (r10 != 0) goto L_0x016f
            r7.Wja3o2vx62(r2, r6)     // Catch:{ NumberFormatException -> 0x0177 }
            r8 = 54
            r7.Wja3o2vx62(r8, r0)     // Catch:{ NumberFormatException -> 0x0177 }
            goto L_0x0177
        L_0x016f:
            r7.Wja3o2vx62(r3, r6)     // Catch:{ NumberFormatException -> 0x0177 }
            r8 = 55
            r7.Wja3o2vx62(r8, r0)     // Catch:{ NumberFormatException -> 0x0177 }
        L_0x0177:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O.C1403OooO0oo.OooO00o(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void OooO0O0(R7N8DF4OVS r7n8df4ovs, String str) {
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            char c = 65535;
            int i = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase("W")) {
                    c = 0;
                } else if (substring.equalsIgnoreCase(C8026OyIbF7L6XB.OooO0o0)) {
                    c = 1;
                }
                i = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            if (indexOf2 < 0 || indexOf2 >= length - 1) {
                String substring2 = str.substring(i);
                if (substring2.length() > 0) {
                    Float.parseFloat(substring2);
                }
            } else {
                String substring3 = str.substring(i, indexOf2);
                String substring4 = str.substring(indexOf2 + 1);
                if (substring3.length() > 0 && substring4.length() > 0) {
                    try {
                        float parseFloat = Float.parseFloat(substring3);
                        float parseFloat2 = Float.parseFloat(substring4);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            if (c == 1) {
                                Math.abs(parseFloat2 / parseFloat);
                            } else {
                                Math.abs(parseFloat / parseFloat2);
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        r7n8df4ovs.OooOo = str;
    }

    public static int OyIbF7L6XB(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARNING: type inference failed for: r14v102, types: [oOOO0O0O.o000O.OooO0O0, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x05b6, code lost:
        r0 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x05c6, code lost:
        r3 = r3 + r0;
        r0 = r17;
        r13 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0622, code lost:
        r0 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x00a7, code lost:
        r0 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0644, code lost:
        r3 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x0645, code lost:
        r0 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x0be4, code lost:
        r8 = r8 + r0;
        r3 = r21;
        r18 = r14;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o000O.OooO0OO R7N8DF4OVS(android.content.Context r19, android.util.AttributeSet r20, boolean r21) {
        /*
            oOOO0O0O.o000O.OooO0OO r1 = new oOOO0O0O.o000O.OooO0OO
            r1.<init>()
            if (r21 == 0) goto L_0x000e
            int[] r2 = oOOO0O0O.o000O.OooOO0O.eyd3OXAZgV
        L_0x0009:
            r3 = r19
            r4 = r20
            goto L_0x0011
        L_0x000e:
            int[] r2 = oOOO0O0O.o000O.OooOO0O.HISPj7KHQ7
            goto L_0x0009
        L_0x0011:
            android.content.res.TypedArray r2 = r3.obtainStyledAttributes(r4, r2)
            java.lang.String[] r3 = oOOO0O0O.o000O0Oo.HISPj7KHQ7.HISPj7KHQ7
            oOOO0O0O.o000O.OooO0o r4 = r1.Wja3o2vx62
            oOOO0O0O.o000O.OooO0oO r5 = r1.BsUTWEAMAI
            oOOO0O0O.o000O.OooO0o0 r6 = r1.eyd3OXAZgV
            oOOO0O0O.o000O.OooO0Oo r7 = r1.DxDJysLV5r
            java.lang.String r10 = "CURRENTLY UNSUPPORTED"
            java.lang.String r11 = "/"
            java.lang.String r12 = "unused attribute 0x"
            java.lang.String r13 = "Unknown attribute 0x"
            java.lang.String r15 = "   "
            java.lang.String r9 = "ConstraintSet"
            if (r21 == 0) goto L_0x05cd
            int r0 = r2.getIndexCount()
            oOOO0O0O.o000O.OooO0O0 r14 = new oOOO0O0O.o000O.OooO0O0
            r14.<init>()
            r8 = 10
            r16 = r3
            int[] r3 = new int[r8]
            r14.HISPj7KHQ7 = r3
            int[] r3 = new int[r8]
            r14.Wja3o2vx62 = r3
            r3 = 0
            r14.eyd3OXAZgV = r3
            int[] r3 = new int[r8]
            r14.DxDJysLV5r = r3
            float[] r3 = new float[r8]
            r14.BsUTWEAMAI = r3
            r3 = 0
            r14.R7N8DF4OVS = r3
            r8 = 5
            int[] r3 = new int[r8]
            r14.cWbN6pumKk = r3
            java.lang.String[] r3 = new java.lang.String[r8]
            r14.SJowARcXwM = r3
            r3 = 0
            r14.OyIbF7L6XB = r3
            r8 = 4
            int[] r3 = new int[r8]
            r14.OooO00o = r3
            boolean[] r3 = new boolean[r8]
            r14.OooO0O0 = r3
            r3 = 0
            r14.OooO0OO = r3
            r6.getClass()
            r7.getClass()
            r4.getClass()
            r5.getClass()
            r3 = 0
        L_0x0075:
            if (r3 >= r0) goto L_0x0bf2
            int r8 = r2.getIndex(r3)
            r17 = r0
            android.util.SparseIntArray r0 = sOverrideMapToConstant
            int r0 = r0.get(r8)
            switch(r0) {
                case 2: goto L_0x05b8;
                case 3: goto L_0x0086;
                case 4: goto L_0x0086;
                case 5: goto L_0x05ac;
                case 6: goto L_0x059e;
                case 7: goto L_0x0590;
                case 8: goto L_0x0581;
                case 9: goto L_0x0086;
                case 10: goto L_0x0086;
                case 11: goto L_0x0572;
                case 12: goto L_0x0563;
                case 13: goto L_0x0554;
                case 14: goto L_0x0545;
                case 15: goto L_0x0536;
                case 16: goto L_0x0527;
                case 17: goto L_0x0518;
                case 18: goto L_0x0509;
                case 19: goto L_0x04fa;
                case 20: goto L_0x04eb;
                case 21: goto L_0x04dc;
                case 22: goto L_0x04c9;
                case 23: goto L_0x04ba;
                case 24: goto L_0x04ab;
                case 25: goto L_0x0086;
                case 26: goto L_0x0086;
                case 27: goto L_0x049c;
                case 28: goto L_0x048d;
                case 29: goto L_0x0086;
                case 30: goto L_0x0086;
                case 31: goto L_0x047e;
                case 32: goto L_0x0086;
                case 33: goto L_0x0086;
                case 34: goto L_0x046f;
                case 35: goto L_0x0086;
                case 36: goto L_0x0086;
                case 37: goto L_0x0460;
                case 38: goto L_0x044f;
                case 39: goto L_0x0440;
                case 40: goto L_0x0431;
                case 41: goto L_0x0422;
                case 42: goto L_0x0413;
                case 43: goto L_0x0404;
                case 44: goto L_0x03f1;
                case 45: goto L_0x03e2;
                case 46: goto L_0x03d3;
                case 47: goto L_0x03c4;
                case 48: goto L_0x03b5;
                case 49: goto L_0x03a6;
                case 50: goto L_0x0397;
                case 51: goto L_0x0388;
                case 52: goto L_0x0379;
                case 53: goto L_0x036a;
                case 54: goto L_0x035b;
                case 55: goto L_0x034c;
                case 56: goto L_0x033d;
                case 57: goto L_0x032e;
                case 58: goto L_0x031f;
                case 59: goto L_0x0310;
                case 60: goto L_0x0301;
                case 61: goto L_0x0086;
                case 62: goto L_0x02f2;
                case 63: goto L_0x02e3;
                case 64: goto L_0x02d4;
                case 65: goto L_0x02af;
                case 66: goto L_0x02a1;
                case 67: goto L_0x0292;
                case 68: goto L_0x0283;
                case 69: goto L_0x0274;
                case 70: goto L_0x0265;
                case 71: goto L_0x025e;
                case 72: goto L_0x024f;
                case 73: goto L_0x0240;
                case 74: goto L_0x0233;
                case 75: goto L_0x0224;
                case 76: goto L_0x0215;
                case 77: goto L_0x0208;
                case 78: goto L_0x01f9;
                case 79: goto L_0x01ea;
                case 80: goto L_0x01db;
                case 81: goto L_0x01cc;
                case 82: goto L_0x01bd;
                case 83: goto L_0x01ae;
                case 84: goto L_0x019f;
                case 85: goto L_0x0190;
                case 86: goto L_0x012e;
                case 87: goto L_0x010b;
                case 88: goto L_0x0086;
                case 89: goto L_0x0086;
                case 90: goto L_0x0086;
                case 91: goto L_0x0086;
                case 92: goto L_0x0086;
                case 93: goto L_0x00fd;
                case 94: goto L_0x00ef;
                case 95: goto L_0x00e8;
                case 96: goto L_0x00e1;
                case 97: goto L_0x00d3;
                case 98: goto L_0x00b9;
                case 99: goto L_0x00ab;
                default: goto L_0x0086;
            }
        L_0x0086:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r13)
            r18 = r13
            java.lang.String r13 = java.lang.Integer.toHexString(r8)
            r0.append(r13)
            r0.append(r15)
            android.util.SparseIntArray r13 = sMapToConstant
            int r8 = r13.get(r8)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r9, r0)
        L_0x00a7:
            r0 = 1
        L_0x00a8:
            r13 = 5
            goto L_0x05c6
        L_0x00ab:
            r18 = r13
            boolean r0 = r7.cWbN6pumKk
            boolean r0 = r2.getBoolean(r8, r0)
            r8 = 99
            r14.DxDJysLV5r(r8, r0)
            goto L_0x00a7
        L_0x00b9:
            r18 = r13
            int r0 = oOOO0O0O.o000O0oo.C1412HISPj7KHQ7.o0000OoO
            android.util.TypedValue r0 = r2.peekValue(r8)
            int r0 = r0.type
            r13 = 3
            if (r0 != r13) goto L_0x00ca
            r2.getString(r8)
            goto L_0x00a7
        L_0x00ca:
            int r0 = r1.HISPj7KHQ7
            int r0 = r2.getResourceId(r8, r0)
            r1.HISPj7KHQ7 = r0
            goto L_0x00a7
        L_0x00d3:
            r18 = r13
            int r0 = r7.OooooOo
            int r0 = r2.getInt(r8, r0)
            r8 = 97
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x00e1:
            r18 = r13
            r0 = 1
            OooO00o(r14, r2, r8, r0)
            goto L_0x00a8
        L_0x00e8:
            r18 = r13
            r0 = 0
            OooO00o(r14, r2, r8, r0)
            goto L_0x00a7
        L_0x00ef:
            r18 = r13
            int r0 = r7.Oooo0O0
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 94
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x00fd:
            r18 = r13
            int r0 = r7.OooOoo
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 93
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x010b:
            r18 = r13
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r12)
            java.lang.String r13 = java.lang.Integer.toHexString(r8)
            r0.append(r13)
            r0.append(r15)
            android.util.SparseIntArray r13 = sMapToConstant
            int r8 = r13.get(r8)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r9, r0)
            goto L_0x00a7
        L_0x012e:
            r18 = r13
            android.util.TypedValue r0 = r2.peekValue(r8)
            int r0 = r0.type
            r13 = 1
            if (r0 != r13) goto L_0x0151
            r13 = -1
            int r0 = r2.getResourceId(r8, r13)
            r6.OyIbF7L6XB = r0
            r8 = 89
            r14.Wja3o2vx62(r8, r0)
            int r0 = r6.OyIbF7L6XB
            if (r0 == r13) goto L_0x00a7
            r0 = -2
            r8 = 88
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0151:
            r13 = 3
            if (r0 != r13) goto L_0x0183
            java.lang.String r0 = r2.getString(r8)
            r6.SJowARcXwM = r0
            r13 = 90
            r14.eyd3OXAZgV(r13, r0)
            java.lang.String r0 = r6.SJowARcXwM
            int r0 = r0.indexOf(r11)
            if (r0 <= 0) goto L_0x017b
            r0 = -1
            int r8 = r2.getResourceId(r8, r0)
            r6.OyIbF7L6XB = r8
            r13 = 89
            r14.Wja3o2vx62(r13, r8)
            r8 = -2
            r13 = 88
            r14.Wja3o2vx62(r13, r8)
            goto L_0x00a7
        L_0x017b:
            r0 = -1
            r13 = 88
            r14.Wja3o2vx62(r13, r0)
            goto L_0x00a7
        L_0x0183:
            r13 = 88
            int r0 = r6.OyIbF7L6XB
            int r0 = r2.getInteger(r8, r0)
            r14.Wja3o2vx62(r13, r0)
            goto L_0x00a7
        L_0x0190:
            r18 = r13
            float r0 = r6.R7N8DF4OVS
            float r0 = r2.getFloat(r8, r0)
            r8 = 85
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x019f:
            r18 = r13
            int r0 = r6.cWbN6pumKk
            int r0 = r2.getInteger(r8, r0)
            r8 = 84
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x01ae:
            r18 = r13
            int r0 = r5.SJowARcXwM
            int r0 = OyIbF7L6XB(r2, r8, r0)
            r8 = 83
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x01bd:
            r18 = r13
            int r0 = r6.Wja3o2vx62
            int r0 = r2.getInteger(r8, r0)
            r8 = 82
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x01cc:
            r18 = r13
            boolean r0 = r7.OooooO0
            boolean r0 = r2.getBoolean(r8, r0)
            r8 = 81
            r14.DxDJysLV5r(r8, r0)
            goto L_0x00a7
        L_0x01db:
            r18 = r13
            boolean r0 = r7.Ooooo0o
            boolean r0 = r2.getBoolean(r8, r0)
            r8 = 80
            r14.DxDJysLV5r(r8, r0)
            goto L_0x00a7
        L_0x01ea:
            r18 = r13
            float r0 = r6.DxDJysLV5r
            float r0 = r2.getFloat(r8, r0)
            r8 = 79
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x01f9:
            r18 = r13
            int r0 = r4.Wja3o2vx62
            int r0 = r2.getInt(r8, r0)
            r8 = 78
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0208:
            r18 = r13
            r0 = 77
            java.lang.String r8 = r2.getString(r8)
            r14.eyd3OXAZgV(r0, r8)
            goto L_0x00a7
        L_0x0215:
            r18 = r13
            int r0 = r6.eyd3OXAZgV
            int r0 = r2.getInt(r8, r0)
            r8 = 76
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0224:
            r18 = r13
            boolean r0 = r7.OooooOO
            boolean r0 = r2.getBoolean(r8, r0)
            r8 = 75
            r14.DxDJysLV5r(r8, r0)
            goto L_0x00a7
        L_0x0233:
            r18 = r13
            r0 = 74
            java.lang.String r8 = r2.getString(r8)
            r14.eyd3OXAZgV(r0, r8)
            goto L_0x00a7
        L_0x0240:
            r18 = r13
            int r0 = r7.OoooOOo
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 73
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x024f:
            r18 = r13
            int r0 = r7.OoooOOO
            int r0 = r2.getInt(r8, r0)
            r8 = 72
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x025e:
            r18 = r13
            android.util.Log.e(r9, r10)
            goto L_0x00a7
        L_0x0265:
            r18 = r13
            r0 = 70
            r13 = 1065353216(0x3f800000, float:1.0)
            float r8 = r2.getFloat(r8, r13)
            r14.HISPj7KHQ7(r8, r0)
            goto L_0x00a7
        L_0x0274:
            r18 = r13
            r13 = 1065353216(0x3f800000, float:1.0)
            r0 = 69
            float r8 = r2.getFloat(r8, r13)
            r14.HISPj7KHQ7(r8, r0)
            goto L_0x00a7
        L_0x0283:
            r18 = r13
            float r0 = r4.DxDJysLV5r
            float r0 = r2.getFloat(r8, r0)
            r8 = 68
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x0292:
            r18 = r13
            float r0 = r6.BsUTWEAMAI
            float r0 = r2.getFloat(r8, r0)
            r8 = 67
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x02a1:
            r18 = r13
            r0 = 66
            r13 = 0
            int r8 = r2.getInt(r8, r13)
            r14.Wja3o2vx62(r0, r8)
            goto L_0x00a7
        L_0x02af:
            r18 = r13
            r13 = 0
            android.util.TypedValue r0 = r2.peekValue(r8)
            int r0 = r0.type
            r13 = 3
            if (r0 != r13) goto L_0x02c6
            java.lang.String r0 = r2.getString(r8)
            r13 = 65
            r14.eyd3OXAZgV(r13, r0)
            goto L_0x00a7
        L_0x02c6:
            r0 = 0
            r13 = 65
            int r8 = r2.getInteger(r8, r0)
            r0 = r16[r8]
            r14.eyd3OXAZgV(r13, r0)
            goto L_0x00a7
        L_0x02d4:
            r18 = r13
            int r0 = r6.HISPj7KHQ7
            int r0 = OyIbF7L6XB(r2, r8, r0)
            r8 = 64
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x02e3:
            r18 = r13
            float r0 = r7.OooOOoo
            float r0 = r2.getFloat(r8, r0)
            r8 = 63
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x02f2:
            r18 = r13
            int r0 = r7.OooOOo
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 62
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0301:
            r18 = r13
            float r0 = r5.HISPj7KHQ7
            float r0 = r2.getFloat(r8, r0)
            r8 = 60
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x0310:
            r18 = r13
            int r0 = r7.OoooO
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 59
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x031f:
            r18 = r13
            int r0 = r7.OoooO0O
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 58
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x032e:
            r18 = r13
            int r0 = r7.OoooO0
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 57
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x033d:
            r18 = r13
            int r0 = r7.OoooO00
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 56
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x034c:
            r18 = r13
            int r0 = r7.Oooo
            int r0 = r2.getInt(r8, r0)
            r8 = 55
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x035b:
            r18 = r13
            int r0 = r7.Oooo0oo
            int r0 = r2.getInt(r8, r0)
            r8 = 54
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x036a:
            r18 = r13
            float r0 = r5.OooO0O0
            float r0 = r2.getDimension(r8, r0)
            r8 = 53
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x0379:
            r18 = r13
            float r0 = r5.OooO00o
            float r0 = r2.getDimension(r8, r0)
            r8 = 52
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x0388:
            r18 = r13
            float r0 = r5.OyIbF7L6XB
            float r0 = r2.getDimension(r8, r0)
            r8 = 51
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x0397:
            r18 = r13
            float r0 = r5.cWbN6pumKk
            float r0 = r2.getDimension(r8, r0)
            r8 = 50
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x03a6:
            r18 = r13
            float r0 = r5.R7N8DF4OVS
            float r0 = r2.getDimension(r8, r0)
            r8 = 49
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x03b5:
            r18 = r13
            float r0 = r5.BsUTWEAMAI
            float r0 = r2.getFloat(r8, r0)
            r8 = 48
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x03c4:
            r18 = r13
            float r0 = r5.DxDJysLV5r
            float r0 = r2.getFloat(r8, r0)
            r8 = 47
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x03d3:
            r18 = r13
            float r0 = r5.eyd3OXAZgV
            float r0 = r2.getFloat(r8, r0)
            r8 = 46
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x03e2:
            r18 = r13
            float r0 = r5.Wja3o2vx62
            float r0 = r2.getFloat(r8, r0)
            r8 = 45
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x03f1:
            r18 = r13
            r0 = 44
            r13 = 1
            r14.DxDJysLV5r(r0, r13)
            float r13 = r5.OooO0Oo
            float r8 = r2.getDimension(r8, r13)
            r14.HISPj7KHQ7(r8, r0)
            goto L_0x00a7
        L_0x0404:
            r18 = r13
            float r0 = r4.eyd3OXAZgV
            float r0 = r2.getFloat(r8, r0)
            r8 = 43
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x0413:
            r18 = r13
            int r0 = r7.Oooo0oO
            int r0 = r2.getInt(r8, r0)
            r8 = 42
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0422:
            r18 = r13
            int r0 = r7.Oooo0o
            int r0 = r2.getInt(r8, r0)
            r8 = 41
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0431:
            r18 = r13
            float r0 = r7.Oooo0OO
            float r0 = r2.getFloat(r8, r0)
            r8 = 40
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x0440:
            r18 = r13
            float r0 = r7.Oooo0o0
            float r0 = r2.getFloat(r8, r0)
            r8 = 39
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x044f:
            r18 = r13
            int r0 = r1.HISPj7KHQ7
            int r0 = r2.getResourceId(r8, r0)
            r1.HISPj7KHQ7 = r0
            r8 = 38
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0460:
            r18 = r13
            float r0 = r7.OooOOOO
            float r0 = r2.getFloat(r8, r0)
            r8 = 37
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x046f:
            r18 = r13
            int r0 = r7.OooOoO0
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 34
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x047e:
            r18 = r13
            int r0 = r7.OooOoo0
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 31
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x048d:
            r18 = r13
            int r0 = r7.OooOo
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 28
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x049c:
            r18 = r13
            int r0 = r7.OooOo0O
            int r0 = r2.getInt(r8, r0)
            r8 = 27
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x04ab:
            r18 = r13
            int r0 = r7.OooOo0o
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 24
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x04ba:
            r18 = r13
            int r0 = r7.Wja3o2vx62
            int r0 = r2.getLayoutDimension(r8, r0)
            r8 = 23
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x04c9:
            r18 = r13
            int[] r0 = VISIBILITY_FLAGS
            int r13 = r4.HISPj7KHQ7
            int r8 = r2.getInt(r8, r13)
            r0 = r0[r8]
            r8 = 22
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x04dc:
            r18 = r13
            int r0 = r7.eyd3OXAZgV
            int r0 = r2.getLayoutDimension(r8, r0)
            r8 = 21
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x04eb:
            r18 = r13
            float r0 = r7.OooOOO
            float r0 = r2.getFloat(r8, r0)
            r8 = 20
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x04fa:
            r18 = r13
            float r0 = r7.R7N8DF4OVS
            float r0 = r2.getFloat(r8, r0)
            r8 = 19
            r14.HISPj7KHQ7(r0, r8)
            goto L_0x00a7
        L_0x0509:
            r18 = r13
            int r0 = r7.BsUTWEAMAI
            int r0 = r2.getDimensionPixelOffset(r8, r0)
            r8 = 18
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0518:
            r18 = r13
            int r0 = r7.DxDJysLV5r
            int r0 = r2.getDimensionPixelOffset(r8, r0)
            r8 = 17
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0527:
            r18 = r13
            int r0 = r7.OooOooo
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 16
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0536:
            r18 = r13
            int r0 = r7.Oooo0
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 15
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0545:
            r18 = r13
            int r0 = r7.Oooo000
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 14
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0554:
            r18 = r13
            int r0 = r7.OooOooO
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 13
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0563:
            r18 = r13
            int r0 = r7.Oooo00o
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 12
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0572:
            r18 = r13
            int r0 = r7.Oooo00O
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 11
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0581:
            r18 = r13
            int r0 = r7.OooOoOO
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 8
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x0590:
            r18 = r13
            int r0 = r7.OooOo0
            int r0 = r2.getDimensionPixelOffset(r8, r0)
            r8 = 7
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x059e:
            r18 = r13
            int r0 = r7.OooOo00
            int r0 = r2.getDimensionPixelOffset(r8, r0)
            r8 = 6
            r14.Wja3o2vx62(r8, r0)
            goto L_0x00a7
        L_0x05ac:
            r18 = r13
            java.lang.String r0 = r2.getString(r8)
            r13 = 5
            r14.eyd3OXAZgV(r13, r0)
        L_0x05b6:
            r0 = 1
            goto L_0x05c6
        L_0x05b8:
            r18 = r13
            r13 = 5
            int r0 = r7.OooOoO
            int r0 = r2.getDimensionPixelSize(r8, r0)
            r8 = 2
            r14.Wja3o2vx62(r8, r0)
            goto L_0x05b6
        L_0x05c6:
            int r3 = r3 + r0
            r0 = r17
            r13 = r18
            goto L_0x0075
        L_0x05cd:
            r16 = r3
            r18 = r13
            r0 = 1
            int r3 = r2.getIndexCount()
            r8 = 0
        L_0x05d7:
            if (r8 >= r3) goto L_0x0beb
            int r13 = r2.getIndex(r8)
            if (r13 == r0) goto L_0x05f4
            r0 = 23
            if (r0 == r13) goto L_0x05f4
            r14 = 24
            if (r14 == r13) goto L_0x05f6
            r6.getClass()
            r7.getClass()
            r4.getClass()
            r5.getClass()
            goto L_0x05f6
        L_0x05f4:
            r14 = 24
        L_0x05f6:
            android.util.SparseIntArray r0 = sMapToConstant
            int r0 = r0.get(r13)
            switch(r0) {
                case 1: goto L_0x0bd5;
                case 2: goto L_0x0bc6;
                case 3: goto L_0x0bb7;
                case 4: goto L_0x0ba8;
                case 5: goto L_0x0b9b;
                case 6: goto L_0x0b8c;
                case 7: goto L_0x0b7d;
                case 8: goto L_0x0b6e;
                case 9: goto L_0x0b5f;
                case 10: goto L_0x0b50;
                case 11: goto L_0x0b41;
                case 12: goto L_0x0b32;
                case 13: goto L_0x0b23;
                case 14: goto L_0x0b14;
                case 15: goto L_0x0b05;
                case 16: goto L_0x0af6;
                case 17: goto L_0x0ae7;
                case 18: goto L_0x0ad8;
                case 19: goto L_0x0ac9;
                case 20: goto L_0x0aba;
                case 21: goto L_0x0aab;
                case 22: goto L_0x0a96;
                case 23: goto L_0x0a87;
                case 24: goto L_0x0a78;
                case 25: goto L_0x0a69;
                case 26: goto L_0x0a5a;
                case 27: goto L_0x0a4b;
                case 28: goto L_0x0a3c;
                case 29: goto L_0x0a2d;
                case 30: goto L_0x0a1e;
                case 31: goto L_0x0a0f;
                case 32: goto L_0x0a00;
                case 33: goto L_0x09f1;
                case 34: goto L_0x09e2;
                case 35: goto L_0x09d3;
                case 36: goto L_0x09c4;
                case 37: goto L_0x09b5;
                case 38: goto L_0x09a6;
                case 39: goto L_0x0997;
                case 40: goto L_0x0988;
                case 41: goto L_0x0979;
                case 42: goto L_0x096a;
                case 43: goto L_0x095b;
                case 44: goto L_0x0949;
                case 45: goto L_0x093a;
                case 46: goto L_0x092b;
                case 47: goto L_0x091c;
                case 48: goto L_0x090d;
                case 49: goto L_0x08fe;
                case 50: goto L_0x08ef;
                case 51: goto L_0x08e0;
                case 52: goto L_0x08d1;
                case 53: goto L_0x08c2;
                case 54: goto L_0x08b3;
                case 55: goto L_0x08a4;
                case 56: goto L_0x0895;
                case 57: goto L_0x0886;
                case 58: goto L_0x0877;
                case 59: goto L_0x0868;
                case 60: goto L_0x0859;
                case 61: goto L_0x084a;
                case 62: goto L_0x083b;
                case 63: goto L_0x082c;
                case 64: goto L_0x081d;
                case 65: goto L_0x07fb;
                case 66: goto L_0x07ec;
                case 67: goto L_0x07dc;
                case 68: goto L_0x07cc;
                case 69: goto L_0x07bd;
                case 70: goto L_0x07ae;
                case 71: goto L_0x07a4;
                case 72: goto L_0x0795;
                case 73: goto L_0x0786;
                case 74: goto L_0x0779;
                case 75: goto L_0x076a;
                case 76: goto L_0x075b;
                case 77: goto L_0x074e;
                case 78: goto L_0x073f;
                case 79: goto L_0x0730;
                case 80: goto L_0x0721;
                case 81: goto L_0x0712;
                case 82: goto L_0x0703;
                case 83: goto L_0x06f4;
                case 84: goto L_0x06e5;
                case 85: goto L_0x06d6;
                case 86: goto L_0x06a0;
                case 87: goto L_0x067c;
                case 88: goto L_0x05ff;
                case 89: goto L_0x05ff;
                case 90: goto L_0x05ff;
                case 91: goto L_0x066f;
                case 92: goto L_0x0662;
                case 93: goto L_0x0655;
                case 94: goto L_0x0648;
                case 95: goto L_0x063c;
                case 96: goto L_0x0633;
                case 97: goto L_0x0626;
                default: goto L_0x05ff;
            }
        L_0x05ff:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r14 = r18
            r0.<init>(r14)
            r21 = r3
            java.lang.String r3 = java.lang.Integer.toHexString(r13)
            r0.append(r3)
            r0.append(r15)
            android.util.SparseIntArray r3 = sMapToConstant
            int r3 = r3.get(r13)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r9, r0)
        L_0x0622:
            r0 = 1
        L_0x0623:
            r3 = 0
            goto L_0x0be4
        L_0x0626:
            r21 = r3
            r14 = r18
            int r0 = r7.OooooOo
            int r0 = r2.getInt(r13, r0)
            r7.OooooOo = r0
            goto L_0x0622
        L_0x0633:
            r21 = r3
            r14 = r18
            r0 = 1
            OooO00o(r7, r2, r13, r0)
            goto L_0x0623
        L_0x063c:
            r21 = r3
            r14 = r18
            r0 = 0
            OooO00o(r7, r2, r13, r0)
        L_0x0644:
            r3 = r0
        L_0x0645:
            r0 = 1
            goto L_0x0be4
        L_0x0648:
            r21 = r3
            r14 = r18
            int r0 = r7.Oooo0O0
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.Oooo0O0 = r0
            goto L_0x0622
        L_0x0655:
            r21 = r3
            r14 = r18
            int r0 = r7.OooOoo
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OooOoo = r0
            goto L_0x0622
        L_0x0662:
            r21 = r3
            r14 = r18
            int r0 = r7.OooO
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooO = r0
            goto L_0x0622
        L_0x066f:
            r21 = r3
            r14 = r18
            int r0 = r7.OooO0oo
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooO0oo = r0
            goto L_0x0622
        L_0x067c:
            r21 = r3
            r14 = r18
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r12)
            java.lang.String r3 = java.lang.Integer.toHexString(r13)
            r0.append(r3)
            r0.append(r15)
            android.util.SparseIntArray r3 = sMapToConstant
            int r3 = r3.get(r13)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r9, r0)
            goto L_0x0622
        L_0x06a0:
            r21 = r3
            r14 = r18
            android.util.TypedValue r0 = r2.peekValue(r13)
            int r0 = r0.type
            r3 = 1
            if (r0 != r3) goto L_0x06b6
            r3 = -1
            int r0 = r2.getResourceId(r13, r3)
            r6.OyIbF7L6XB = r0
            goto L_0x0622
        L_0x06b6:
            r3 = 3
            if (r0 != r3) goto L_0x06ce
            java.lang.String r0 = r2.getString(r13)
            r6.SJowARcXwM = r0
            int r0 = r0.indexOf(r11)
            if (r0 <= 0) goto L_0x0622
            r0 = -1
            int r3 = r2.getResourceId(r13, r0)
            r6.OyIbF7L6XB = r3
            goto L_0x0622
        L_0x06ce:
            r0 = -1
            int r3 = r6.OyIbF7L6XB
            r2.getInteger(r13, r3)
            goto L_0x0622
        L_0x06d6:
            r21 = r3
            r14 = r18
            r0 = -1
            float r3 = r6.R7N8DF4OVS
            float r3 = r2.getFloat(r13, r3)
            r6.R7N8DF4OVS = r3
            goto L_0x0622
        L_0x06e5:
            r21 = r3
            r14 = r18
            r0 = -1
            int r3 = r6.cWbN6pumKk
            int r3 = r2.getInteger(r13, r3)
            r6.cWbN6pumKk = r3
            goto L_0x0622
        L_0x06f4:
            r21 = r3
            r14 = r18
            r0 = -1
            int r3 = r5.SJowARcXwM
            int r3 = OyIbF7L6XB(r2, r13, r3)
            r5.SJowARcXwM = r3
            goto L_0x0622
        L_0x0703:
            r21 = r3
            r14 = r18
            r0 = -1
            int r3 = r6.Wja3o2vx62
            int r3 = r2.getInteger(r13, r3)
            r6.Wja3o2vx62 = r3
            goto L_0x0622
        L_0x0712:
            r21 = r3
            r14 = r18
            r0 = -1
            boolean r3 = r7.OooooO0
            boolean r3 = r2.getBoolean(r13, r3)
            r7.OooooO0 = r3
            goto L_0x0622
        L_0x0721:
            r21 = r3
            r14 = r18
            r0 = -1
            boolean r3 = r7.Ooooo0o
            boolean r3 = r2.getBoolean(r13, r3)
            r7.Ooooo0o = r3
            goto L_0x0622
        L_0x0730:
            r21 = r3
            r14 = r18
            r0 = -1
            float r3 = r6.DxDJysLV5r
            float r3 = r2.getFloat(r13, r3)
            r6.DxDJysLV5r = r3
            goto L_0x0622
        L_0x073f:
            r21 = r3
            r14 = r18
            r0 = -1
            int r3 = r4.Wja3o2vx62
            int r3 = r2.getInt(r13, r3)
            r4.Wja3o2vx62 = r3
            goto L_0x0622
        L_0x074e:
            r21 = r3
            r14 = r18
            r0 = -1
            java.lang.String r3 = r2.getString(r13)
            r7.Ooooo00 = r3
            goto L_0x0622
        L_0x075b:
            r21 = r3
            r14 = r18
            r0 = -1
            int r3 = r6.eyd3OXAZgV
            int r3 = r2.getInt(r13, r3)
            r6.eyd3OXAZgV = r3
            goto L_0x0622
        L_0x076a:
            r21 = r3
            r14 = r18
            r0 = -1
            boolean r3 = r7.OooooOO
            boolean r3 = r2.getBoolean(r13, r3)
            r7.OooooOO = r3
            goto L_0x0622
        L_0x0779:
            r21 = r3
            r14 = r18
            r0 = -1
            java.lang.String r3 = r2.getString(r13)
            r7.OoooOoo = r3
            goto L_0x0622
        L_0x0786:
            r21 = r3
            r14 = r18
            r0 = -1
            int r3 = r7.OoooOOo
            int r3 = r2.getDimensionPixelSize(r13, r3)
            r7.OoooOOo = r3
            goto L_0x0622
        L_0x0795:
            r21 = r3
            r14 = r18
            r0 = -1
            int r3 = r7.OoooOOO
            int r3 = r2.getInt(r13, r3)
            r7.OoooOOO = r3
            goto L_0x0622
        L_0x07a4:
            r21 = r3
            r14 = r18
            r0 = -1
            android.util.Log.e(r9, r10)
            goto L_0x0622
        L_0x07ae:
            r21 = r3
            r14 = r18
            r0 = -1
            r3 = 1065353216(0x3f800000, float:1.0)
            float r13 = r2.getFloat(r13, r3)
            r7.o000oOoO = r13
            goto L_0x0622
        L_0x07bd:
            r21 = r3
            r14 = r18
            r0 = -1
            r3 = 1065353216(0x3f800000, float:1.0)
            float r13 = r2.getFloat(r13, r3)
            r7.OoooOO0 = r13
            goto L_0x0622
        L_0x07cc:
            r21 = r3
            r14 = r18
            r3 = 1065353216(0x3f800000, float:1.0)
            float r0 = r4.DxDJysLV5r
            float r0 = r2.getFloat(r13, r0)
            r4.DxDJysLV5r = r0
            goto L_0x0622
        L_0x07dc:
            r21 = r3
            r14 = r18
            r3 = 1065353216(0x3f800000, float:1.0)
            float r0 = r6.BsUTWEAMAI
            float r0 = r2.getFloat(r13, r0)
            r6.BsUTWEAMAI = r0
            goto L_0x0622
        L_0x07ec:
            r21 = r3
            r14 = r18
            r0 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.getInt(r13, r0)
            r6.getClass()
            goto L_0x0644
        L_0x07fb:
            r21 = r3
            r14 = r18
            r0 = 0
            android.util.TypedValue r3 = r2.peekValue(r13)
            int r3 = r3.type
            r0 = 3
            if (r3 != r0) goto L_0x0811
            r2.getString(r13)
            r6.getClass()
            goto L_0x0622
        L_0x0811:
            r3 = 0
            int r13 = r2.getInteger(r13, r3)
            r13 = r16[r13]
            r6.getClass()
            goto L_0x0645
        L_0x081d:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r6.HISPj7KHQ7
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r6.HISPj7KHQ7 = r0
            goto L_0x0645
        L_0x082c:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r7.OooOOoo
            float r0 = r2.getFloat(r13, r0)
            r7.OooOOoo = r0
            goto L_0x0645
        L_0x083b:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOOo
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OooOOo = r0
            goto L_0x0645
        L_0x084a:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOOo0
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooOOo0 = r0
            goto L_0x0645
        L_0x0859:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r5.HISPj7KHQ7
            float r0 = r2.getFloat(r13, r0)
            r5.HISPj7KHQ7 = r0
            goto L_0x0645
        L_0x0868:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OoooO
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OoooO = r0
            goto L_0x0645
        L_0x0877:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OoooO0O
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OoooO0O = r0
            goto L_0x0645
        L_0x0886:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OoooO0
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OoooO0 = r0
            goto L_0x0645
        L_0x0895:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OoooO00
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OoooO00 = r0
            goto L_0x0645
        L_0x08a4:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.Oooo
            int r0 = r2.getInt(r13, r0)
            r7.Oooo = r0
            goto L_0x0645
        L_0x08b3:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.Oooo0oo
            int r0 = r2.getInt(r13, r0)
            r7.Oooo0oo = r0
            goto L_0x0645
        L_0x08c2:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r5.OooO0O0
            float r0 = r2.getDimension(r13, r0)
            r5.OooO0O0 = r0
            goto L_0x0645
        L_0x08d1:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r5.OooO00o
            float r0 = r2.getDimension(r13, r0)
            r5.OooO00o = r0
            goto L_0x0645
        L_0x08e0:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r5.OyIbF7L6XB
            float r0 = r2.getDimension(r13, r0)
            r5.OyIbF7L6XB = r0
            goto L_0x0645
        L_0x08ef:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r5.cWbN6pumKk
            float r0 = r2.getDimension(r13, r0)
            r5.cWbN6pumKk = r0
            goto L_0x0645
        L_0x08fe:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r5.R7N8DF4OVS
            float r0 = r2.getDimension(r13, r0)
            r5.R7N8DF4OVS = r0
            goto L_0x0645
        L_0x090d:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r5.BsUTWEAMAI
            float r0 = r2.getFloat(r13, r0)
            r5.BsUTWEAMAI = r0
            goto L_0x0645
        L_0x091c:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r5.DxDJysLV5r
            float r0 = r2.getFloat(r13, r0)
            r5.DxDJysLV5r = r0
            goto L_0x0645
        L_0x092b:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r5.eyd3OXAZgV
            float r0 = r2.getFloat(r13, r0)
            r5.eyd3OXAZgV = r0
            goto L_0x0645
        L_0x093a:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r5.Wja3o2vx62
            float r0 = r2.getFloat(r13, r0)
            r5.Wja3o2vx62 = r0
            goto L_0x0645
        L_0x0949:
            r21 = r3
            r14 = r18
            r0 = 1
            r3 = 0
            r5.OooO0OO = r0
            float r0 = r5.OooO0Oo
            float r0 = r2.getDimension(r13, r0)
            r5.OooO0Oo = r0
            goto L_0x0645
        L_0x095b:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r4.eyd3OXAZgV
            float r0 = r2.getFloat(r13, r0)
            r4.eyd3OXAZgV = r0
            goto L_0x0645
        L_0x096a:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.Oooo0oO
            int r0 = r2.getInt(r13, r0)
            r7.Oooo0oO = r0
            goto L_0x0645
        L_0x0979:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.Oooo0o
            int r0 = r2.getInt(r13, r0)
            r7.Oooo0o = r0
            goto L_0x0645
        L_0x0988:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r7.Oooo0OO
            float r0 = r2.getFloat(r13, r0)
            r7.Oooo0OO = r0
            goto L_0x0645
        L_0x0997:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r7.Oooo0o0
            float r0 = r2.getFloat(r13, r0)
            r7.Oooo0o0 = r0
            goto L_0x0645
        L_0x09a6:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r1.HISPj7KHQ7
            int r0 = r2.getResourceId(r13, r0)
            r1.HISPj7KHQ7 = r0
            goto L_0x0645
        L_0x09b5:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r7.OooOOOO
            float r0 = r2.getFloat(r13, r0)
            r7.OooOOOO = r0
            goto L_0x0645
        L_0x09c4:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooO0OO
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooO0OO = r0
            goto L_0x0645
        L_0x09d3:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooO0Oo
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooO0Oo = r0
            goto L_0x0645
        L_0x09e2:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOoO0
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OooOoO0 = r0
            goto L_0x0645
        L_0x09f1:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOO0O
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooOO0O = r0
            goto L_0x0645
        L_0x0a00:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOO0
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooOO0 = r0
            goto L_0x0645
        L_0x0a0f:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOoo0
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OooOoo0 = r0
            goto L_0x0645
        L_0x0a1e:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooO0O0
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooO0O0 = r0
            goto L_0x0645
        L_0x0a2d:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooO00o
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooO00o = r0
            goto L_0x0645
        L_0x0a3c:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOo
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OooOo = r0
            goto L_0x0645
        L_0x0a4b:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOo0O
            int r0 = r2.getInt(r13, r0)
            r7.OooOo0O = r0
            goto L_0x0645
        L_0x0a5a:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OyIbF7L6XB
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OyIbF7L6XB = r0
            goto L_0x0645
        L_0x0a69:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.SJowARcXwM
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.SJowARcXwM = r0
            goto L_0x0645
        L_0x0a78:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOo0o
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OooOo0o = r0
            goto L_0x0645
        L_0x0a87:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.Wja3o2vx62
            int r0 = r2.getLayoutDimension(r13, r0)
            r7.Wja3o2vx62 = r0
            goto L_0x0645
        L_0x0a96:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r4.HISPj7KHQ7
            int r0 = r2.getInt(r13, r0)
            r4.HISPj7KHQ7 = r0
            int[] r13 = VISIBILITY_FLAGS
            r0 = r13[r0]
            r4.HISPj7KHQ7 = r0
            goto L_0x0645
        L_0x0aab:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.eyd3OXAZgV
            int r0 = r2.getLayoutDimension(r13, r0)
            r7.eyd3OXAZgV = r0
            goto L_0x0645
        L_0x0aba:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r7.OooOOO
            float r0 = r2.getFloat(r13, r0)
            r7.OooOOO = r0
            goto L_0x0645
        L_0x0ac9:
            r21 = r3
            r14 = r18
            r3 = 0
            float r0 = r7.R7N8DF4OVS
            float r0 = r2.getFloat(r13, r0)
            r7.R7N8DF4OVS = r0
            goto L_0x0645
        L_0x0ad8:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.BsUTWEAMAI
            int r0 = r2.getDimensionPixelOffset(r13, r0)
            r7.BsUTWEAMAI = r0
            goto L_0x0645
        L_0x0ae7:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.DxDJysLV5r
            int r0 = r2.getDimensionPixelOffset(r13, r0)
            r7.DxDJysLV5r = r0
            goto L_0x0645
        L_0x0af6:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOooo
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OooOooo = r0
            goto L_0x0645
        L_0x0b05:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.Oooo0
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.Oooo0 = r0
            goto L_0x0645
        L_0x0b14:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.Oooo000
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.Oooo000 = r0
            goto L_0x0645
        L_0x0b23:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOooO
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OooOooO = r0
            goto L_0x0645
        L_0x0b32:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.Oooo00o
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.Oooo00o = r0
            goto L_0x0645
        L_0x0b41:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.Oooo00O
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.Oooo00O = r0
            goto L_0x0645
        L_0x0b50:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOO0o
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooOO0o = r0
            goto L_0x0645
        L_0x0b5f:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOOO0
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooOOO0 = r0
            goto L_0x0645
        L_0x0b6e:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOoOO
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OooOoOO = r0
            goto L_0x0645
        L_0x0b7d:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOo0
            int r0 = r2.getDimensionPixelOffset(r13, r0)
            r7.OooOo0 = r0
            goto L_0x0645
        L_0x0b8c:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOo00
            int r0 = r2.getDimensionPixelOffset(r13, r0)
            r7.OooOo00 = r0
            goto L_0x0645
        L_0x0b9b:
            r21 = r3
            r14 = r18
            r3 = 0
            java.lang.String r0 = r2.getString(r13)
            r7.OooOOOo = r0
            goto L_0x0645
        L_0x0ba8:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooO0o0
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooO0o0 = r0
            goto L_0x0645
        L_0x0bb7:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooO0o
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooO0o = r0
            goto L_0x0645
        L_0x0bc6:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooOoO
            int r0 = r2.getDimensionPixelSize(r13, r0)
            r7.OooOoO = r0
            goto L_0x0645
        L_0x0bd5:
            r21 = r3
            r14 = r18
            r3 = 0
            int r0 = r7.OooO0oO
            int r0 = OyIbF7L6XB(r2, r13, r0)
            r7.OooO0oO = r0
            goto L_0x0645
        L_0x0be4:
            int r8 = r8 + r0
            r3 = r21
            r18 = r14
            goto L_0x05d7
        L_0x0beb:
            java.lang.String r0 = r7.OoooOoo
            if (r0 == 0) goto L_0x0bf2
            r0 = 0
            r7.OoooOoO = r0
        L_0x0bf2:
            r2.recycle()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O.C1403OooO0oo.R7N8DF4OVS(android.content.Context, android.util.AttributeSet, boolean):oOOO0O0O.o000O.OooO0OO");
    }

    public final void DxDJysLV5r(float f, int i, int i2) {
        if (!this.mConstraints.containsKey(Integer.valueOf(i))) {
            this.mConstraints.put(Integer.valueOf(i), new OooO0OO());
        }
        C1400OooO0Oo oooO0Oo = this.mConstraints.get(Integer.valueOf(i)).DxDJysLV5r;
        oooO0Oo.OooOOo0 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.circle_center;
        oooO0Oo.OooOOo = i2;
        oooO0Oo.OooOOoo = f;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:120:0x01d1, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM(android.content.Context r12, android.content.res.XmlResourceParser r13) {
        /*
            r11 = this;
            java.lang.String r0 = "Error parsing XML resource"
            java.lang.String r1 = "ConstraintSet"
            int r2 = r13.getEventType()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3 = 0
            r4 = r3
        L_0x000a:
            r5 = 1
            if (r2 == r5) goto L_0x01de
            if (r2 == 0) goto L_0x01ce
            r6 = -1
            r7 = 3
            r8 = 2
            r9 = 0
            if (r2 == r8) goto L_0x0071
            if (r2 == r7) goto L_0x0019
            goto L_0x01d1
        L_0x0019:
            java.lang.String r2 = r13.getName()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.util.Locale r10 = java.util.Locale.ROOT     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.String r2 = r2.toLowerCase(r10)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r10 = r2.hashCode()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            switch(r10) {
                case -2075718416: goto L_0x004f;
                case -190376483: goto L_0x0045;
                case 426575017: goto L_0x003b;
                case 2146106725: goto L_0x002b;
                default: goto L_0x002a;
            }     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x002a:
            goto L_0x0058
        L_0x002b:
            java.lang.String r10 = "constraintset"
            boolean r2 = r2.equals(r10)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x0058
            r6 = r9
            goto L_0x0058
        L_0x0035:
            r12 = move-exception
            goto L_0x01d7
        L_0x0038:
            r12 = move-exception
            goto L_0x01db
        L_0x003b:
            java.lang.String r9 = "constraintoverride"
            boolean r2 = r2.equals(r9)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x0058
            r6 = r8
            goto L_0x0058
        L_0x0045:
            java.lang.String r9 = "constraint"
            boolean r2 = r2.equals(r9)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x0058
            r6 = r5
            goto L_0x0058
        L_0x004f:
            java.lang.String r9 = "guideline"
            boolean r2 = r2.equals(r9)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x0058
            r6 = r7
        L_0x0058:
            if (r6 == 0) goto L_0x0070
            if (r6 == r5) goto L_0x0062
            if (r6 == r8) goto L_0x0062
            if (r6 == r7) goto L_0x0062
            goto L_0x01d1
        L_0x0062:
            java.util.HashMap<java.lang.Integer, oOOO0O0O.o000O.OooO0OO> r2 = r11.mConstraints     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r5 = r4.HISPj7KHQ7     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.put(r5, r4)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r4 = r3
            goto L_0x01d1
        L_0x0070:
            return
        L_0x0071:
            java.lang.String r2 = r13.getName()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r10 = r2.hashCode()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            switch(r10) {
                case -2025855158: goto L_0x00da;
                case -1984451626: goto L_0x00d0;
                case -1962203927: goto L_0x00c6;
                case -1269513683: goto L_0x00bc;
                case -1238332596: goto L_0x00b2;
                case -71750448: goto L_0x00a8;
                case 366511058: goto L_0x009d;
                case 1331510167: goto L_0x0093;
                case 1791837707: goto L_0x0088;
                case 1803088381: goto L_0x007e;
                default: goto L_0x007c;
            }     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x007c:
            goto L_0x00e3
        L_0x007e:
            java.lang.String r7 = "Constraint"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e3
            r6 = r9
            goto L_0x00e3
        L_0x0088:
            java.lang.String r7 = "CustomAttribute"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e3
            r6 = 8
            goto L_0x00e3
        L_0x0093:
            java.lang.String r8 = "Barrier"
            boolean r2 = r2.equals(r8)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e3
            r6 = r7
            goto L_0x00e3
        L_0x009d:
            java.lang.String r7 = "CustomMethod"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e3
            r6 = 9
            goto L_0x00e3
        L_0x00a8:
            java.lang.String r7 = "Guideline"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e3
            r6 = r8
            goto L_0x00e3
        L_0x00b2:
            java.lang.String r7 = "Transform"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e3
            r6 = 5
            goto L_0x00e3
        L_0x00bc:
            java.lang.String r7 = "PropertySet"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e3
            r6 = 4
            goto L_0x00e3
        L_0x00c6:
            java.lang.String r7 = "ConstraintOverride"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e3
            r6 = r5
            goto L_0x00e3
        L_0x00d0:
            java.lang.String r7 = "Motion"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e3
            r6 = 7
            goto L_0x00e3
        L_0x00da:
            java.lang.String r7 = "Layout"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e3
            r6 = 6
        L_0x00e3:
            java.lang.String r2 = "XML parser error must be within a Constraint "
            switch(r6) {
                case 0: goto L_0x01c5;
                case 1: goto L_0x01bc;
                case 2: goto L_0x01af;
                case 3: goto L_0x01a2;
                case 4: goto L_0x017d;
                case 5: goto L_0x0158;
                case 6: goto L_0x0132;
                case 7: goto L_0x010c;
                case 8: goto L_0x00ea;
                case 9: goto L_0x00ea;
                default: goto L_0x00e8;
            }
        L_0x00e8:
            goto L_0x01d1
        L_0x00ea:
            if (r4 == 0) goto L_0x00f3
            java.util.HashMap r2 = r4.R7N8DF4OVS     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            oOOO0O0O.o000O.Wja3o2vx62.HISPj7KHQ7(r12, r13, r2)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d1
        L_0x00f3:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r2)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r13 = r13.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.String r13 = r3.toString()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r12.<init>(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            throw r12     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x010c:
            if (r4 == 0) goto L_0x0119
            oOOO0O0O.o000O.OooO0o0 r2 = r4.eyd3OXAZgV     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            android.util.AttributeSet r5 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.HISPj7KHQ7(r12, r5)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d1
        L_0x0119:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r2)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r13 = r13.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.String r13 = r3.toString()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r12.<init>(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            throw r12     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x0132:
            if (r4 == 0) goto L_0x013f
            oOOO0O0O.o000O.OooO0Oo r2 = r4.DxDJysLV5r     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            android.util.AttributeSet r5 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.HISPj7KHQ7(r12, r5)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d1
        L_0x013f:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r2)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r13 = r13.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.String r13 = r3.toString()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r12.<init>(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            throw r12     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x0158:
            if (r4 == 0) goto L_0x0164
            oOOO0O0O.o000O.OooO0oO r2 = r4.BsUTWEAMAI     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            android.util.AttributeSet r5 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.HISPj7KHQ7(r12, r5)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d1
        L_0x0164:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r2)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r13 = r13.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.String r13 = r3.toString()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r12.<init>(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            throw r12     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x017d:
            if (r4 == 0) goto L_0x0189
            oOOO0O0O.o000O.OooO0o r2 = r4.Wja3o2vx62     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            android.util.AttributeSet r5 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.HISPj7KHQ7(r12, r5)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d1
        L_0x0189:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r2)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r13 = r13.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.String r13 = r3.toString()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r12.<init>(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            throw r12     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x01a2:
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            oOOO0O0O.o000O.OooO0OO r4 = R7N8DF4OVS(r12, r2, r9)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            oOOO0O0O.o000O.OooO0Oo r2 = r4.DxDJysLV5r     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.OoooOo0 = r5     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d1
        L_0x01af:
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            oOOO0O0O.o000O.OooO0OO r4 = R7N8DF4OVS(r12, r2, r9)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            oOOO0O0O.o000O.OooO0Oo r2 = r4.DxDJysLV5r     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.HISPj7KHQ7 = r5     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d1
        L_0x01bc:
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            oOOO0O0O.o000O.OooO0OO r4 = R7N8DF4OVS(r12, r2, r5)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d1
        L_0x01c5:
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            oOOO0O0O.o000O.OooO0OO r4 = R7N8DF4OVS(r12, r2, r9)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d1
        L_0x01ce:
            r13.getName()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x01d1:
            int r2 = r13.next()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x000a
        L_0x01d7:
            android.util.Log.e(r1, r0, r12)
            goto L_0x01de
        L_0x01db:
            android.util.Log.e(r1, r0, r12)
        L_0x01de:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O.C1403OooO0oo.SJowARcXwM(android.content.Context, android.content.res.XmlResourceParser):void");
    }

    /* JADX WARNING: type inference failed for: r7v2, types: [oOOO0O0O.o000O.HISPj7KHQ7, android.view.View, oOOO0O0O.o000O.eyd3OXAZgV] */
    public final void Wja3o2vx62(ConstraintLayout constraintLayout) {
        String str;
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.mConstraints.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.mConstraints.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder("id unknown ");
                try {
                    str = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    str = "UNKNOWN";
                }
                sb.append(str);
                Log.w(TAG, sb.toString());
            } else if (this.mForceId && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (id != -1) {
                if (this.mConstraints.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    OooO0OO oooO0OO = this.mConstraints.get(Integer.valueOf(id));
                    if (oooO0OO != null) {
                        if (childAt instanceof HISPj7KHQ7) {
                            C1400OooO0Oo oooO0Oo = oooO0OO.DxDJysLV5r;
                            oooO0Oo.OoooOo0 = 1;
                            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) childAt;
                            hISPj7KHQ7.setId(id);
                            hISPj7KHQ7.setType(oooO0Oo.OoooOOO);
                            hISPj7KHQ7.setMargin(oooO0Oo.OoooOOo);
                            hISPj7KHQ7.setAllowsGoneWidget(oooO0Oo.OooooOO);
                            int[] iArr = oooO0Oo.OoooOoO;
                            if (iArr != null) {
                                hISPj7KHQ7.setReferencedIds(iArr);
                            } else {
                                String str2 = oooO0Oo.OoooOoo;
                                if (str2 != null) {
                                    int[] BsUTWEAMAI = BsUTWEAMAI(hISPj7KHQ7, str2);
                                    oooO0Oo.OoooOoO = BsUTWEAMAI;
                                    hISPj7KHQ7.setReferencedIds(BsUTWEAMAI);
                                }
                            }
                        }
                        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) childAt.getLayoutParams();
                        r7n8df4ovs.HISPj7KHQ7();
                        oooO0OO.HISPj7KHQ7(r7n8df4ovs);
                        Wja3o2vx62.Wja3o2vx62(childAt, oooO0OO.R7N8DF4OVS);
                        childAt.setLayoutParams(r7n8df4ovs);
                        OooO0o oooO0o = oooO0OO.Wja3o2vx62;
                        if (oooO0o.Wja3o2vx62 == 0) {
                            childAt.setVisibility(oooO0o.HISPj7KHQ7);
                        }
                        childAt.setAlpha(oooO0o.eyd3OXAZgV);
                        C1402OooO0oO oooO0oO = oooO0OO.BsUTWEAMAI;
                        childAt.setRotation(oooO0oO.HISPj7KHQ7);
                        childAt.setRotationX(oooO0oO.Wja3o2vx62);
                        childAt.setRotationY(oooO0oO.eyd3OXAZgV);
                        childAt.setScaleX(oooO0oO.DxDJysLV5r);
                        childAt.setScaleY(oooO0oO.BsUTWEAMAI);
                        if (oooO0oO.SJowARcXwM != -1) {
                            View findViewById = ((View) childAt.getParent()).findViewById(oooO0oO.SJowARcXwM);
                            if (findViewById != null) {
                                float bottom = ((float) (findViewById.getBottom() + findViewById.getTop())) / 2.0f;
                                float right = ((float) (findViewById.getRight() + findViewById.getLeft())) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    childAt.setPivotX(right - ((float) childAt.getLeft()));
                                    childAt.setPivotY(bottom - ((float) childAt.getTop()));
                                }
                            }
                        } else {
                            if (!Float.isNaN(oooO0oO.R7N8DF4OVS)) {
                                childAt.setPivotX(oooO0oO.R7N8DF4OVS);
                            }
                            if (!Float.isNaN(oooO0oO.cWbN6pumKk)) {
                                childAt.setPivotY(oooO0oO.cWbN6pumKk);
                            }
                        }
                        childAt.setTranslationX(oooO0oO.OyIbF7L6XB);
                        childAt.setTranslationY(oooO0oO.OooO00o);
                        childAt.setTranslationZ(oooO0oO.OooO0O0);
                        if (oooO0oO.OooO0OO) {
                            childAt.setElevation(oooO0oO.OooO0Oo);
                        }
                    }
                } else {
                    Log.v(TAG, "WARNING NO CONSTRAINTS for view " + id);
                }
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            OooO0OO oooO0OO2 = this.mConstraints.get(num);
            if (oooO0OO2 != null) {
                C1400OooO0Oo oooO0Oo2 = oooO0OO2.DxDJysLV5r;
                if (oooO0Oo2.OoooOo0 == 1) {
                    ? eyd3oxazgv = new eyd3OXAZgV(constraintLayout.getContext());
                    eyd3oxazgv.setVisibility(8);
                    eyd3oxazgv.setId(num.intValue());
                    int[] iArr2 = oooO0Oo2.OoooOoO;
                    if (iArr2 != null) {
                        eyd3oxazgv.setReferencedIds(iArr2);
                    } else {
                        String str3 = oooO0Oo2.OoooOoo;
                        if (str3 != null) {
                            int[] BsUTWEAMAI2 = BsUTWEAMAI(eyd3oxazgv, str3);
                            oooO0Oo2.OoooOoO = BsUTWEAMAI2;
                            eyd3oxazgv.setReferencedIds(BsUTWEAMAI2);
                        }
                    }
                    eyd3oxazgv.setType(oooO0Oo2.OoooOOO);
                    eyd3oxazgv.setMargin(oooO0Oo2.OoooOOo);
                    R7N8DF4OVS OyIbF7L6XB = ConstraintLayout.OyIbF7L6XB();
                    eyd3oxazgv.OooO0O0();
                    oooO0OO2.HISPj7KHQ7(OyIbF7L6XB);
                    constraintLayout.addView(eyd3oxazgv, OyIbF7L6XB);
                }
                if (oooO0Oo2.HISPj7KHQ7) {
                    Guideline guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    R7N8DF4OVS OyIbF7L6XB2 = ConstraintLayout.OyIbF7L6XB();
                    oooO0OO2.HISPj7KHQ7(OyIbF7L6XB2);
                    constraintLayout.addView(guideline, OyIbF7L6XB2);
                }
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt2 = constraintLayout.getChildAt(i2);
            if (childAt2 instanceof eyd3OXAZgV) {
                ((eyd3OXAZgV) childAt2).R7N8DF4OVS(constraintLayout);
            }
        }
    }

    public final void cWbN6pumKk(int i, Context context) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    OooO0OO R7N8DF4OVS = R7N8DF4OVS(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        R7N8DF4OVS.DxDJysLV5r.HISPj7KHQ7 = true;
                    }
                    this.mConstraints.put(Integer.valueOf(R7N8DF4OVS.HISPj7KHQ7), R7N8DF4OVS);
                }
            }
        } catch (XmlPullParserException e) {
            Log.e(TAG, "Error parsing resource: " + i, e);
        } catch (IOException e2) {
            Log.e(TAG, "Error parsing resource: " + i, e2);
        }
    }

    public final void eyd3OXAZgV(ConstraintLayout constraintLayout) {
        int i;
        C1403OooO0oo oooO0oo = this;
        int childCount = constraintLayout.getChildCount();
        oooO0oo.mConstraints.clear();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = constraintLayout.getChildAt(i2);
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!oooO0oo.mForceId || id != -1) {
                if (!oooO0oo.mConstraints.containsKey(Integer.valueOf(id))) {
                    oooO0oo.mConstraints.put(Integer.valueOf(id), new OooO0OO());
                }
                OooO0OO oooO0OO = oooO0oo.mConstraints.get(Integer.valueOf(id));
                if (oooO0OO == null) {
                    i = childCount;
                } else {
                    HashMap<String, Wja3o2vx62> hashMap = oooO0oo.mSavedAttributes;
                    HashMap hashMap2 = new HashMap();
                    Class<?> cls = childAt.getClass();
                    for (String next : hashMap.keySet()) {
                        Wja3o2vx62 wja3o2vx62 = hashMap.get(next);
                        int i3 = childCount;
                        try {
                            if (next.equals("BackgroundColor")) {
                                hashMap2.put(next, new Wja3o2vx62(wja3o2vx62, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                            } else {
                                hashMap2.put(next, new Wja3o2vx62(wja3o2vx62, cls.getMethod("getMap" + next, (Class[]) null).invoke(childAt, (Object[]) null)));
                            }
                        } catch (NoSuchMethodException e) {
                            Log.e("TransitionLayout", cls.getName() + " must have a method " + next, e);
                        } catch (IllegalAccessException e2) {
                            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0(" Custom Attribute \"", next, "\" not found on ");
                            OooOOO0.append(cls.getName());
                            Log.e("TransitionLayout", OooOOO0.toString(), e2);
                        } catch (InvocationTargetException e3) {
                            StringBuilder OooOOO02 = C2371HISPj7KHQ7.OooOOO0(" Custom Attribute \"", next, "\" not found on ");
                            OooOOO02.append(cls.getName());
                            Log.e("TransitionLayout", OooOOO02.toString(), e3);
                        }
                        ConstraintLayout constraintLayout2 = constraintLayout;
                        childCount = i3;
                    }
                    i = childCount;
                    oooO0OO.R7N8DF4OVS = hashMap2;
                    oooO0OO.HISPj7KHQ7 = id;
                    int i4 = r7n8df4ovs.BsUTWEAMAI;
                    C1400OooO0Oo oooO0Oo = oooO0OO.DxDJysLV5r;
                    oooO0Oo.SJowARcXwM = i4;
                    oooO0Oo.OyIbF7L6XB = r7n8df4ovs.R7N8DF4OVS;
                    oooO0Oo.OooO00o = r7n8df4ovs.cWbN6pumKk;
                    oooO0Oo.OooO0O0 = r7n8df4ovs.SJowARcXwM;
                    oooO0Oo.OooO0OO = r7n8df4ovs.OyIbF7L6XB;
                    oooO0Oo.OooO0Oo = r7n8df4ovs.OooO00o;
                    oooO0Oo.OooO0o0 = r7n8df4ovs.OooO0O0;
                    oooO0Oo.OooO0o = r7n8df4ovs.OooO0OO;
                    oooO0Oo.OooO0oO = r7n8df4ovs.OooO0Oo;
                    oooO0Oo.OooO0oo = r7n8df4ovs.OooO0o0;
                    oooO0Oo.OooO = r7n8df4ovs.OooO0o;
                    oooO0Oo.OooOO0 = r7n8df4ovs.OooOO0;
                    oooO0Oo.OooOO0O = r7n8df4ovs.OooOO0O;
                    oooO0Oo.OooOO0o = r7n8df4ovs.OooOO0o;
                    oooO0Oo.OooOOO0 = r7n8df4ovs.OooOOO0;
                    oooO0Oo.OooOOO = r7n8df4ovs.OooOo0O;
                    oooO0Oo.OooOOOO = r7n8df4ovs.OooOo0o;
                    oooO0Oo.OooOOOo = r7n8df4ovs.OooOo;
                    oooO0Oo.OooOOo0 = r7n8df4ovs.OooO0oO;
                    oooO0Oo.OooOOo = r7n8df4ovs.OooO0oo;
                    oooO0Oo.OooOOoo = r7n8df4ovs.OooO;
                    oooO0Oo.OooOo00 = r7n8df4ovs.Oooo0OO;
                    oooO0Oo.OooOo0 = r7n8df4ovs.Oooo0o0;
                    oooO0Oo.OooOo0O = r7n8df4ovs.Oooo0o;
                    oooO0Oo.R7N8DF4OVS = r7n8df4ovs.eyd3OXAZgV;
                    oooO0Oo.DxDJysLV5r = r7n8df4ovs.HISPj7KHQ7;
                    oooO0Oo.BsUTWEAMAI = r7n8df4ovs.Wja3o2vx62;
                    oooO0Oo.Wja3o2vx62 = r7n8df4ovs.width;
                    oooO0Oo.eyd3OXAZgV = r7n8df4ovs.height;
                    oooO0Oo.OooOo0o = r7n8df4ovs.leftMargin;
                    oooO0Oo.OooOo = r7n8df4ovs.rightMargin;
                    oooO0Oo.OooOoO0 = r7n8df4ovs.topMargin;
                    oooO0Oo.OooOoO = r7n8df4ovs.bottomMargin;
                    oooO0Oo.OooOoo = r7n8df4ovs.OooOo0;
                    oooO0Oo.Oooo0OO = r7n8df4ovs.OooOoO;
                    oooO0Oo.Oooo0o0 = r7n8df4ovs.OooOoO0;
                    oooO0Oo.Oooo0oO = r7n8df4ovs.OooOoo0;
                    oooO0Oo.Oooo0o = r7n8df4ovs.OooOoOO;
                    oooO0Oo.Ooooo0o = r7n8df4ovs.Oooo0oO;
                    oooO0Oo.OooooO0 = r7n8df4ovs.Oooo0oo;
                    oooO0Oo.Oooo0oo = r7n8df4ovs.OooOoo;
                    oooO0Oo.Oooo = r7n8df4ovs.OooOooO;
                    oooO0Oo.OoooO00 = r7n8df4ovs.Oooo00O;
                    oooO0Oo.OoooO0 = r7n8df4ovs.Oooo00o;
                    oooO0Oo.OoooO0O = r7n8df4ovs.OooOooo;
                    oooO0Oo.OoooO = r7n8df4ovs.Oooo000;
                    oooO0Oo.OoooOO0 = r7n8df4ovs.Oooo0;
                    oooO0Oo.o000oOoO = r7n8df4ovs.Oooo0O0;
                    oooO0Oo.Ooooo00 = r7n8df4ovs.Oooo;
                    oooO0Oo.OooOooo = r7n8df4ovs.OooOOOO;
                    oooO0Oo.Oooo00O = r7n8df4ovs.OooOOo0;
                    oooO0Oo.OooOooO = r7n8df4ovs.OooOOO;
                    oooO0Oo.Oooo000 = r7n8df4ovs.OooOOOo;
                    oooO0Oo.Oooo0 = r7n8df4ovs.OooOOo;
                    oooO0Oo.Oooo00o = r7n8df4ovs.OooOOoo;
                    oooO0Oo.Oooo0O0 = r7n8df4ovs.OooOo00;
                    oooO0Oo.OooooOo = r7n8df4ovs.OoooO00;
                    oooO0Oo.OooOoOO = r7n8df4ovs.getMarginEnd();
                    oooO0Oo.OooOoo0 = r7n8df4ovs.getMarginStart();
                    int visibility = childAt.getVisibility();
                    OooO0o oooO0o = oooO0OO.Wja3o2vx62;
                    oooO0o.HISPj7KHQ7 = visibility;
                    oooO0o.eyd3OXAZgV = childAt.getAlpha();
                    float rotation = childAt.getRotation();
                    C1402OooO0oO oooO0oO = oooO0OO.BsUTWEAMAI;
                    oooO0oO.HISPj7KHQ7 = rotation;
                    oooO0oO.Wja3o2vx62 = childAt.getRotationX();
                    oooO0oO.eyd3OXAZgV = childAt.getRotationY();
                    oooO0oO.DxDJysLV5r = childAt.getScaleX();
                    oooO0oO.BsUTWEAMAI = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (!(((double) pivotX) == 0.0d && ((double) pivotY) == 0.0d)) {
                        oooO0oO.R7N8DF4OVS = pivotX;
                        oooO0oO.cWbN6pumKk = pivotY;
                    }
                    oooO0oO.OyIbF7L6XB = childAt.getTranslationX();
                    oooO0oO.OooO00o = childAt.getTranslationY();
                    oooO0oO.OooO0O0 = childAt.getTranslationZ();
                    if (oooO0oO.OooO0OO) {
                        oooO0oO.OooO0Oo = childAt.getElevation();
                    }
                    if (childAt instanceof HISPj7KHQ7) {
                        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) childAt;
                        oooO0Oo.OooooOO = hISPj7KHQ7.getAllowsGoneWidget();
                        oooO0Oo.OoooOoO = hISPj7KHQ7.getReferencedIds();
                        oooO0Oo.OoooOOO = hISPj7KHQ7.getType();
                        oooO0Oo.OoooOOo = hISPj7KHQ7.getMargin();
                    }
                }
                i2++;
                oooO0oo = this;
                childCount = i;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }
}
