package oOOO0O0O.Oooo0o0;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.lang.reflect.Constructor;
import oOOO0O0O.OoooO0.C0671OooO0oo;
import oOOO0O0O.OoooO0.C0672OooOO0;
import oOOO0O0O.OoooO0.C0682OooOo;
import oOOO0O0O.OoooOo0.C0787OooOOo;

/* renamed from: oOOO0O0O.Oooo0o0.OooOoo0  reason: case insensitive filesystem */
public class C0635OooOoo0 {
    private static final String LOG_TAG = "AppCompatViewInflater";
    private static final int[] sAccessibilityHeading = {16844160};
    private static final int[] sAccessibilityPaneTitle = {16844156};
    private static final String[] sClassPrefixList = {"android.widget.", "android.view.", "android.webkit."};
    private static final C0787OooOOo sConstructorMap = new C0787OooOOo();
    private static final Class<?>[] sConstructorSignature = {Context.class, AttributeSet.class};
    private static final int[] sOnClickAttrs = {16843375};
    private static final int[] sScreenReaderFocusable = {16844148};
    private final Object[] mConstructorArgs = new Object[2];

    public AppCompatTextView BsUTWEAMAI(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    public C0682OooOo DxDJysLV5r(Context context, AttributeSet attributeSet) {
        return new C0682OooOo(context, attributeSet);
    }

    public C0671OooO0oo HISPj7KHQ7(Context context, AttributeSet attributeSet) {
        return new C0671OooO0oo(context, attributeSet);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: oOOO0O0O.Oooo.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v68, resolved type: oOOO0O0O.OoooO0.OooOoO0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v69, resolved type: oOOO0O0O.OoooO0.OooOO0O} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v70, resolved type: oOOO0O0O.OoooO0.OooOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v71, resolved type: androidx.appcompat.widget.AppCompatTextView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v72, resolved type: oOOO0O0O.OoooO0.OooOOoo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v73, resolved type: oOOO0O0O.OoooO0.OooOoOO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v74, resolved type: androidx.appcompat.widget.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v75, resolved type: oOOO0O0O.OoooO0.OooOo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v76, resolved type: oOOO0O0O.OoooO0.o000oOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v77, resolved type: androidx.appcompat.widget.AppCompatImageView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v78, resolved type: oOOO0O0O.OoooO0.OooO0oo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v79, resolved type: androidx.appcompat.widget.AppCompatCheckBox} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v80, resolved type: androidx.appcompat.widget.AppCompatEditText} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v81, resolved type: oOOO0O0O.OoooO0.OooOO0} */
    /* JADX WARNING: type inference failed for: r4v2 */
    /* JADX WARNING: type inference failed for: r4v3, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r4v6 */
    /* JADX WARNING: type inference failed for: r0v13, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r4v12, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r4v27 */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00cc, code lost:
        if (r0.equals("ImageButton") == false) goto L_0x0055;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View R7N8DF4OVS(android.view.View r17, java.lang.String r18, android.content.Context r19, android.util.AttributeSet r20, boolean r21, boolean r22) {
        /*
            r16 = this;
            r1 = r16
            r0 = r18
            r2 = r20
            r3 = -1
            r4 = 4
            r5 = 1
            if (r21 == 0) goto L_0x0012
            if (r17 == 0) goto L_0x0012
            android.content.Context r6 = r17.getContext()
            goto L_0x0014
        L_0x0012:
            r6 = r19
        L_0x0014:
            int[] r7 = oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7.OooOOOo
            r14 = 0
            android.content.res.TypedArray r7 = r6.obtainStyledAttributes(r2, r7, r14, r14)
            if (r22 == 0) goto L_0x0022
            int r8 = r7.getResourceId(r14, r14)
            goto L_0x0023
        L_0x0022:
            r8 = r14
        L_0x0023:
            if (r8 != 0) goto L_0x0032
            int r8 = r7.getResourceId(r4, r14)
            if (r8 == 0) goto L_0x0032
            java.lang.String r9 = "AppCompatViewInflater"
            java.lang.String r10 = "app:theme is now deprecated. Please move to using android:theme instead."
            android.util.Log.i(r9, r10)
        L_0x0032:
            r7.recycle()
            if (r8 == 0) goto L_0x004a
            boolean r7 = r6 instanceof oOOO0O0O.Oooo.C0571BsUTWEAMAI
            if (r7 == 0) goto L_0x0044
            r7 = r6
            oOOO0O0O.Oooo.BsUTWEAMAI r7 = (oOOO0O0O.Oooo.C0571BsUTWEAMAI) r7
            int r7 = r7.Wja3o2vx62()
            if (r7 == r8) goto L_0x004a
        L_0x0044:
            oOOO0O0O.Oooo.BsUTWEAMAI r7 = new oOOO0O0O.Oooo.BsUTWEAMAI
            r7.<init>((android.content.Context) r6, (int) r8)
            r6 = r7
        L_0x004a:
            r18.getClass()
            r7 = 0
            int r8 = r18.hashCode()
            switch(r8) {
                case -1946472170: goto L_0x00f3;
                case -1455429095: goto L_0x00e7;
                case -1346021293: goto L_0x00db;
                case -938935918: goto L_0x00cf;
                case -937446323: goto L_0x00c6;
                case -658531749: goto L_0x00bb;
                case -339785223: goto L_0x00b0;
                case 776382189: goto L_0x00a5;
                case 799298502: goto L_0x0099;
                case 1125864064: goto L_0x008c;
                case 1413872058: goto L_0x007f;
                case 1601505219: goto L_0x0072;
                case 1666676343: goto L_0x0065;
                case 2001146706: goto L_0x0058;
                default: goto L_0x0055;
            }
        L_0x0055:
            r4 = r3
            goto L_0x00fe
        L_0x0058:
            java.lang.String r4 = "Button"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L_0x0061
            goto L_0x0055
        L_0x0061:
            r4 = 13
            goto L_0x00fe
        L_0x0065:
            java.lang.String r4 = "EditText"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L_0x006e
            goto L_0x0055
        L_0x006e:
            r4 = 12
            goto L_0x00fe
        L_0x0072:
            java.lang.String r4 = "CheckBox"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L_0x007b
            goto L_0x0055
        L_0x007b:
            r4 = 11
            goto L_0x00fe
        L_0x007f:
            java.lang.String r4 = "AutoCompleteTextView"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L_0x0088
            goto L_0x0055
        L_0x0088:
            r4 = 10
            goto L_0x00fe
        L_0x008c:
            java.lang.String r4 = "ImageView"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L_0x0095
            goto L_0x0055
        L_0x0095:
            r4 = 9
            goto L_0x00fe
        L_0x0099:
            java.lang.String r4 = "ToggleButton"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L_0x00a2
            goto L_0x0055
        L_0x00a2:
            r4 = 8
            goto L_0x00fe
        L_0x00a5:
            java.lang.String r4 = "RadioButton"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L_0x00ae
            goto L_0x0055
        L_0x00ae:
            r4 = 7
            goto L_0x00fe
        L_0x00b0:
            java.lang.String r4 = "Spinner"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L_0x00b9
            goto L_0x0055
        L_0x00b9:
            r4 = 6
            goto L_0x00fe
        L_0x00bb:
            java.lang.String r4 = "SeekBar"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L_0x00c4
            goto L_0x0055
        L_0x00c4:
            r4 = 5
            goto L_0x00fe
        L_0x00c6:
            java.lang.String r8 = "ImageButton"
            boolean r8 = r0.equals(r8)
            if (r8 != 0) goto L_0x00fe
            goto L_0x0055
        L_0x00cf:
            java.lang.String r4 = "TextView"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L_0x00d9
            goto L_0x0055
        L_0x00d9:
            r4 = 3
            goto L_0x00fe
        L_0x00db:
            java.lang.String r4 = "MultiAutoCompleteTextView"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L_0x00e5
            goto L_0x0055
        L_0x00e5:
            r4 = 2
            goto L_0x00fe
        L_0x00e7:
            java.lang.String r4 = "CheckedTextView"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L_0x00f1
            goto L_0x0055
        L_0x00f1:
            r4 = r5
            goto L_0x00fe
        L_0x00f3:
            java.lang.String r4 = "RatingBar"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L_0x00fd
            goto L_0x0055
        L_0x00fd:
            r4 = 0
        L_0x00fe:
            switch(r4) {
                case 0: goto L_0x014f;
                case 1: goto L_0x0149;
                case 2: goto L_0x0143;
                case 3: goto L_0x013e;
                case 4: goto L_0x0135;
                case 5: goto L_0x012f;
                case 6: goto L_0x0129;
                case 7: goto L_0x0124;
                case 8: goto L_0x011e;
                case 9: goto L_0x0118;
                case 10: goto L_0x0113;
                case 11: goto L_0x010e;
                case 12: goto L_0x0108;
                case 13: goto L_0x0103;
                default: goto L_0x0101;
            }
        L_0x0101:
            r4 = r7
            goto L_0x0154
        L_0x0103:
            oOOO0O0O.OoooO0.OooOO0 r4 = r1.Wja3o2vx62(r6, r2)
            goto L_0x0154
        L_0x0108:
            androidx.appcompat.widget.AppCompatEditText r4 = new androidx.appcompat.widget.AppCompatEditText
            r4.<init>(r6, r2)
            goto L_0x0154
        L_0x010e:
            androidx.appcompat.widget.AppCompatCheckBox r4 = r1.eyd3OXAZgV(r6, r2)
            goto L_0x0154
        L_0x0113:
            oOOO0O0O.OoooO0.OooO0oo r4 = r1.HISPj7KHQ7(r6, r2)
            goto L_0x0154
        L_0x0118:
            androidx.appcompat.widget.AppCompatImageView r4 = new androidx.appcompat.widget.AppCompatImageView
            r4.<init>(r6, r2)
            goto L_0x0154
        L_0x011e:
            oOOO0O0O.OoooO0.o000oOoO r4 = new oOOO0O0O.OoooO0.o000oOoO
            r4.<init>(r6, r2)
            goto L_0x0154
        L_0x0124:
            oOOO0O0O.OoooO0.OooOo r4 = r1.DxDJysLV5r(r6, r2)
            goto L_0x0154
        L_0x0129:
            androidx.appcompat.widget.eyd3OXAZgV r4 = new androidx.appcompat.widget.eyd3OXAZgV
            r4.<init>(r6, r2)
            goto L_0x0154
        L_0x012f:
            oOOO0O0O.OoooO0.OooOoOO r4 = new oOOO0O0O.OoooO0.OooOoOO
            r4.<init>(r6, r2)
            goto L_0x0154
        L_0x0135:
            oOOO0O0O.OoooO0.OooOOoo r4 = new oOOO0O0O.OoooO0.OooOOoo
            r8 = 2130969280(0x7f0402c0, float:1.7547237E38)
            r4.<init>(r6, r2, r8)
            goto L_0x0154
        L_0x013e:
            androidx.appcompat.widget.AppCompatTextView r4 = r1.BsUTWEAMAI(r6, r2)
            goto L_0x0154
        L_0x0143:
            oOOO0O0O.OoooO0.OooOo0 r4 = new oOOO0O0O.OoooO0.OooOo0
            r4.<init>(r6, r2)
            goto L_0x0154
        L_0x0149:
            oOOO0O0O.OoooO0.OooOO0O r4 = new oOOO0O0O.OoooO0.OooOO0O
            r4.<init>(r6, r2)
            goto L_0x0154
        L_0x014f:
            oOOO0O0O.OoooO0.OooOoO0 r4 = new oOOO0O0O.OoooO0.OooOoO0
            r4.<init>(r6, r2)
        L_0x0154:
            if (r4 != 0) goto L_0x01b1
            r8 = r19
            if (r8 == r6) goto L_0x01b1
            java.lang.String r4 = "view"
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x0168
            java.lang.String r0 = "class"
            java.lang.String r0 = r2.getAttributeValue(r7, r0)
        L_0x0168:
            java.lang.Object[] r4 = r1.mConstructorArgs     // Catch:{ Exception -> 0x01aa, all -> 0x018e }
            r4[r14] = r6     // Catch:{ Exception -> 0x01aa, all -> 0x018e }
            r4[r5] = r2     // Catch:{ Exception -> 0x01aa, all -> 0x018e }
            r4 = 46
            int r4 = r0.indexOf(r4)     // Catch:{ Exception -> 0x01aa, all -> 0x018e }
            if (r3 != r4) goto L_0x0197
            r3 = r14
        L_0x0177:
            java.lang.String[] r4 = sClassPrefixList     // Catch:{ Exception -> 0x01aa, all -> 0x018e }
            int r8 = r4.length     // Catch:{ Exception -> 0x01aa, all -> 0x018e }
            if (r3 >= r8) goto L_0x0190
            r4 = r4[r3]     // Catch:{ Exception -> 0x01aa, all -> 0x018e }
            android.view.View r4 = r1.cWbN6pumKk(r6, r0, r4)     // Catch:{ Exception -> 0x01aa, all -> 0x018e }
            if (r4 == 0) goto L_0x018c
            java.lang.Object[] r0 = r1.mConstructorArgs
            r0[r14] = r7
            r0[r5] = r7
            r7 = r4
            goto L_0x01b0
        L_0x018c:
            int r3 = r3 + r5
            goto L_0x0177
        L_0x018e:
            r0 = move-exception
            goto L_0x01a3
        L_0x0190:
            java.lang.Object[] r0 = r1.mConstructorArgs
            r0[r14] = r7
            r0[r5] = r7
            goto L_0x01b0
        L_0x0197:
            android.view.View r0 = r1.cWbN6pumKk(r6, r0, r7)     // Catch:{ Exception -> 0x01aa, all -> 0x018e }
            java.lang.Object[] r3 = r1.mConstructorArgs
            r3[r14] = r7
            r3[r5] = r7
            r7 = r0
            goto L_0x01b0
        L_0x01a3:
            java.lang.Object[] r2 = r1.mConstructorArgs
            r2[r14] = r7
            r2[r5] = r7
            throw r0
        L_0x01aa:
            java.lang.Object[] r0 = r1.mConstructorArgs
            r0[r14] = r7
            r0[r5] = r7
        L_0x01b0:
            r4 = r7
        L_0x01b1:
            if (r4 == 0) goto L_0x0253
            android.content.Context r0 = r4.getContext()
            boolean r3 = r0 instanceof android.content.ContextWrapper
            if (r3 == 0) goto L_0x01d9
            boolean r3 = r4.hasOnClickListeners()
            if (r3 != 0) goto L_0x01c2
            goto L_0x01d9
        L_0x01c2:
            int[] r3 = sOnClickAttrs
            android.content.res.TypedArray r0 = r0.obtainStyledAttributes(r2, r3)
            java.lang.String r3 = r0.getString(r14)
            if (r3 == 0) goto L_0x01d6
            oOOO0O0O.Oooo0o0.OooOoOO r5 = new oOOO0O0O.Oooo0o0.OooOoOO
            r5.<init>(r4, r3)
            r4.setOnClickListener(r5)
        L_0x01d6:
            r0.recycle()
        L_0x01d9:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r0 <= r3) goto L_0x01e1
            goto L_0x0253
        L_0x01e1:
            int[] r0 = sAccessibilityHeading
            android.content.res.TypedArray r0 = r6.obtainStyledAttributes(r2, r0)
            boolean r5 = r0.hasValue(r14)
            java.lang.Class<java.lang.Boolean> r7 = java.lang.Boolean.class
            if (r5 == 0) goto L_0x0209
            boolean r5 = r0.getBoolean(r14, r14)
            int r8 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            oOOO0O0O.o000Oooo.Oooo0o0 r15 = new oOOO0O0O.o000Oooo.Oooo0o0
            r9 = 2131363486(0x7f0a069e, float:1.8346782E38)
            r13 = 3
            r8 = r15
            r10 = r7
            r11 = r14
            r12 = r3
            r8.<init>(r9, r10, r11, r12, r13)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r15.DxDJysLV5r(r4, r5)
        L_0x0209:
            r0.recycle()
            int[] r0 = sAccessibilityPaneTitle
            android.content.res.TypedArray r0 = r6.obtainStyledAttributes(r2, r0)
            boolean r5 = r0.hasValue(r14)
            if (r5 == 0) goto L_0x021f
            java.lang.String r5 = r0.getString(r14)
            oOOO0O0O.o000Oooo.C1550OoooOo0.OooO0o(r4, r5)
        L_0x021f:
            r0.recycle()
            int[] r0 = sScreenReaderFocusable
            android.content.res.TypedArray r0 = r6.obtainStyledAttributes(r2, r0)
            boolean r2 = r0.hasValue(r14)
            if (r2 == 0) goto L_0x0250
            boolean r2 = r0.getBoolean(r14, r14)
            int r5 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            oOOO0O0O.o000Oooo.Oooo0o0 r5 = new oOOO0O0O.o000Oooo.Oooo0o0
            r6 = 2131363491(0x7f0a06a3, float:1.8346792E38)
            r8 = 0
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r14
            r21 = r3
            r22 = r8
            r17.<init>(r18, r19, r20, r21, r22)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r5.DxDJysLV5r(r4, r2)
        L_0x0250:
            r0.recycle()
        L_0x0253:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooo0o0.C0635OooOoo0.R7N8DF4OVS(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet, boolean, boolean):android.view.View");
    }

    public C0672OooOO0 Wja3o2vx62(Context context, AttributeSet attributeSet) {
        return new C0672OooOO0(context, attributeSet, R.attr.buttonStyle);
    }

    public final View cWbN6pumKk(Context context, String str, String str2) {
        String str3;
        C0787OooOOo oooOOo = sConstructorMap;
        Constructor<? extends U> constructor = (Constructor) oooOOo.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(sConstructorSignature);
            oooOOo.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.mConstructorArgs);
    }

    public AppCompatCheckBox eyd3OXAZgV(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }
}
