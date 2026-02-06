package oOOO0O0O.OooOoO0;

import android.content.Context;
import android.content.res.TypedArray;
import android.supportv1.v7.appcompat.R;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Map;
import oOOO0O0O.OooOo0.C0450Wja3o2vx62;
import oOOO0O0O.OooOoo.C0480DxDJysLV5r;

public final class OooOOOO {
    private static final String LOG_TAG = "AppCompatViewInflater";
    private static final String[] sClassPrefixList = {"android.widget.", "android.view.", "android.webkit."};
    private static final Map<String, Constructor<? extends View>> sConstructorMap = new C0450Wja3o2vx62();
    private static final Class<?>[] sConstructorSignature = {Context.class, AttributeSet.class};
    private static final int[] sOnClickAttrs = {16843375};
    private final Object[] mConstructorArgs = new Object[2];

    public static Context eyd3OXAZgV(Context context, AttributeSet attributeSet, boolean z) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.View, 0, 0);
        int resourceId = z ? obtainStyledAttributes.getResourceId(R.styleable.View_android_theme, 0) : 0;
        if (resourceId == 0 && (resourceId = obtainStyledAttributes.getResourceId(R.styleable.View_theme, 0)) != 0) {
            Log.i(LOG_TAG, "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? (!(context instanceof C0480DxDJysLV5r) || ((C0480DxDJysLV5r) context).HISPj7KHQ7() != resourceId) ? new C0480DxDJysLV5r(context, resourceId) : context : context;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v63, resolved type: oOOO0O0O.OooOooo.OooOOOo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v64, resolved type: oOOO0O0O.OooOooo.OooO0OO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v65, resolved type: oOOO0O0O.OooOooo.OooOO0o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v66, resolved type: oOOO0O0O.OooOooo.OooOoOO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v67, resolved type: oOOO0O0O.OooOooo.OooO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v68, resolved type: oOOO0O0O.OooOooo.OooOOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v69, resolved type: oOOO0O0O.OooOooo.OooOoO0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v70, resolved type: oOOO0O0O.OooOooo.OooOOOO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v71, resolved type: oOOO0O0O.OooOooo.OooOO0O} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v72, resolved type: oOOO0O0O.OooOooo.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v73, resolved type: oOOO0O0O.OooOooo.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v74, resolved type: oOOO0O0O.OooOooo.OooO0oo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v75, resolved type: oOOO0O0O.OooOooo.OooO00o} */
    /* JADX WARNING: type inference failed for: r9v3 */
    /* JADX WARNING: type inference failed for: r9v4, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r9v5 */
    /* JADX WARNING: type inference failed for: r4v7, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r9v8, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r9v22 */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View HISPj7KHQ7(android.view.View r4, java.lang.String r5, android.content.Context r6, android.util.AttributeSet r7, boolean r8, boolean r9) {
        /*
            r3 = this;
            r0 = -1
            r1 = 0
            r2 = 1
            if (r8 == 0) goto L_0x000c
            if (r4 == 0) goto L_0x000c
            android.content.Context r4 = r4.getContext()
            goto L_0x000d
        L_0x000c:
            r4 = r6
        L_0x000d:
            android.content.Context r4 = eyd3OXAZgV(r4, r7, r9)
            r5.getClass()
            r8 = 0
            int r9 = r5.hashCode()
            switch(r9) {
                case -1946472170: goto L_0x00af;
                case -1455429095: goto L_0x00a3;
                case -1346021293: goto L_0x0097;
                case -938935918: goto L_0x008c;
                case -937446323: goto L_0x0081;
                case -658531749: goto L_0x0076;
                case -339785223: goto L_0x006b;
                case 776382189: goto L_0x0060;
                case 1125864064: goto L_0x0053;
                case 1413872058: goto L_0x0046;
                case 1601505219: goto L_0x0039;
                case 1666676343: goto L_0x002c;
                case 2001146706: goto L_0x001f;
                default: goto L_0x001c;
            }
        L_0x001c:
            r9 = r0
            goto L_0x00ba
        L_0x001f:
            java.lang.String r9 = "Button"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x0028
            goto L_0x001c
        L_0x0028:
            r9 = 12
            goto L_0x00ba
        L_0x002c:
            java.lang.String r9 = "EditText"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x0035
            goto L_0x001c
        L_0x0035:
            r9 = 11
            goto L_0x00ba
        L_0x0039:
            java.lang.String r9 = "CheckBox"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x0042
            goto L_0x001c
        L_0x0042:
            r9 = 10
            goto L_0x00ba
        L_0x0046:
            java.lang.String r9 = "AutoCompleteTextView"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x004f
            goto L_0x001c
        L_0x004f:
            r9 = 9
            goto L_0x00ba
        L_0x0053:
            java.lang.String r9 = "ImageView"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x005c
            goto L_0x001c
        L_0x005c:
            r9 = 8
            goto L_0x00ba
        L_0x0060:
            java.lang.String r9 = "RadioButton"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x0069
            goto L_0x001c
        L_0x0069:
            r9 = 7
            goto L_0x00ba
        L_0x006b:
            java.lang.String r9 = "Spinner"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x0074
            goto L_0x001c
        L_0x0074:
            r9 = 6
            goto L_0x00ba
        L_0x0076:
            java.lang.String r9 = "SeekBar"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x007f
            goto L_0x001c
        L_0x007f:
            r9 = 5
            goto L_0x00ba
        L_0x0081:
            java.lang.String r9 = "ImageButton"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x008a
            goto L_0x001c
        L_0x008a:
            r9 = 4
            goto L_0x00ba
        L_0x008c:
            java.lang.String r9 = "TextView"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x0095
            goto L_0x001c
        L_0x0095:
            r9 = 3
            goto L_0x00ba
        L_0x0097:
            java.lang.String r9 = "MultiAutoCompleteTextView"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x00a1
            goto L_0x001c
        L_0x00a1:
            r9 = 2
            goto L_0x00ba
        L_0x00a3:
            java.lang.String r9 = "CheckedTextView"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x00ad
            goto L_0x001c
        L_0x00ad:
            r9 = r2
            goto L_0x00ba
        L_0x00af:
            java.lang.String r9 = "RatingBar"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x00b9
            goto L_0x001c
        L_0x00b9:
            r9 = r1
        L_0x00ba:
            switch(r9) {
                case 0: goto L_0x0107;
                case 1: goto L_0x0101;
                case 2: goto L_0x00fb;
                case 3: goto L_0x00f5;
                case 4: goto L_0x00ef;
                case 5: goto L_0x00e9;
                case 6: goto L_0x00e3;
                case 7: goto L_0x00dd;
                case 8: goto L_0x00d7;
                case 9: goto L_0x00d1;
                case 10: goto L_0x00cb;
                case 11: goto L_0x00c5;
                case 12: goto L_0x00bf;
                default: goto L_0x00bd;
            }
        L_0x00bd:
            r9 = r8
            goto L_0x010c
        L_0x00bf:
            oOOO0O0O.OooOooo.OooO00o r9 = new oOOO0O0O.OooOooo.OooO00o
            r9.<init>(r4, r7)
            goto L_0x010c
        L_0x00c5:
            oOOO0O0O.OooOooo.OooO0oo r9 = new oOOO0O0O.OooOooo.OooO0oo
            r9.<init>(r4, r7)
            goto L_0x010c
        L_0x00cb:
            oOOO0O0O.OooOooo.OooO0O0 r9 = new oOOO0O0O.OooOooo.OooO0O0
            r9.<init>(r4, r7)
            goto L_0x010c
        L_0x00d1:
            oOOO0O0O.OooOooo.SJowARcXwM r9 = new oOOO0O0O.OooOooo.SJowARcXwM
            r9.<init>(r4, r7)
            goto L_0x010c
        L_0x00d7:
            oOOO0O0O.OooOooo.OooOO0O r9 = new oOOO0O0O.OooOooo.OooOO0O
            r9.<init>(r4, r7, r1)
            goto L_0x010c
        L_0x00dd:
            oOOO0O0O.OooOooo.OooOOOO r9 = new oOOO0O0O.OooOooo.OooOOOO
            r9.<init>(r4, r7)
            goto L_0x010c
        L_0x00e3:
            oOOO0O0O.OooOooo.OooOoO0 r9 = new oOOO0O0O.OooOooo.OooOoO0
            r9.<init>(r4, r7)
            goto L_0x010c
        L_0x00e9:
            oOOO0O0O.OooOooo.OooOOo0 r9 = new oOOO0O0O.OooOooo.OooOOo0
            r9.<init>(r4, r7)
            goto L_0x010c
        L_0x00ef:
            oOOO0O0O.OooOooo.OooO r9 = new oOOO0O0O.OooOooo.OooO
            r9.<init>(r4, r7)
            goto L_0x010c
        L_0x00f5:
            oOOO0O0O.OooOooo.OooOoOO r9 = new oOOO0O0O.OooOooo.OooOoOO
            r9.<init>(r4, r7)
            goto L_0x010c
        L_0x00fb:
            oOOO0O0O.OooOooo.OooOO0o r9 = new oOOO0O0O.OooOooo.OooOO0o
            r9.<init>(r4, r7)
            goto L_0x010c
        L_0x0101:
            oOOO0O0O.OooOooo.OooO0OO r9 = new oOOO0O0O.OooOooo.OooO0OO
            r9.<init>(r4, r7)
            goto L_0x010c
        L_0x0107:
            oOOO0O0O.OooOooo.OooOOOo r9 = new oOOO0O0O.OooOooo.OooOOOo
            r9.<init>(r4, r7)
        L_0x010c:
            if (r9 != 0) goto L_0x0167
            if (r6 == r4) goto L_0x0167
            java.lang.String r6 = "view"
            boolean r6 = r5.equals(r6)
            if (r6 == 0) goto L_0x011e
            java.lang.String r5 = "class"
            java.lang.String r5 = r7.getAttributeValue(r8, r5)
        L_0x011e:
            java.lang.Object[] r6 = r3.mConstructorArgs     // Catch:{ Exception -> 0x0160, all -> 0x0144 }
            r6[r1] = r4
            r6[r2] = r7
            r6 = 46
            int r6 = r5.indexOf(r6)     // Catch:{ Exception -> 0x0160, all -> 0x0144 }
            if (r0 != r6) goto L_0x014d
            r6 = r1
        L_0x012d:
            java.lang.String[] r9 = sClassPrefixList     // Catch:{ Exception -> 0x0160, all -> 0x0144 }
            int r0 = r9.length     // Catch:{ Exception -> 0x0160, all -> 0x0144 }
            if (r6 >= r0) goto L_0x0146
            r9 = r9[r6]     // Catch:{ Exception -> 0x0160, all -> 0x0144 }
            android.view.View r9 = r3.Wja3o2vx62(r4, r5, r9)     // Catch:{ Exception -> 0x0160, all -> 0x0144 }
            if (r9 == 0) goto L_0x0142
            java.lang.Object[] r4 = r3.mConstructorArgs
            r4[r1] = r8
            r4[r2] = r8
            r8 = r9
            goto L_0x0166
        L_0x0142:
            int r6 = r6 + r2
            goto L_0x012d
        L_0x0144:
            r4 = move-exception
            goto L_0x0159
        L_0x0146:
            java.lang.Object[] r4 = r3.mConstructorArgs
            r4[r1] = r8
            r4[r2] = r8
            goto L_0x0166
        L_0x014d:
            android.view.View r4 = r3.Wja3o2vx62(r4, r5, r8)     // Catch:{ Exception -> 0x0160, all -> 0x0144 }
            java.lang.Object[] r5 = r3.mConstructorArgs
            r5[r1] = r8
            r5[r2] = r8
            r8 = r4
            goto L_0x0166
        L_0x0159:
            java.lang.Object[] r5 = r3.mConstructorArgs
            r5[r1] = r8
            r5[r2] = r8
            throw r4
        L_0x0160:
            java.lang.Object[] r4 = r3.mConstructorArgs
            r4[r1] = r8
            r4[r2] = r8
        L_0x0166:
            r9 = r8
        L_0x0167:
            if (r9 == 0) goto L_0x0191
            android.content.Context r4 = r9.getContext()
            boolean r5 = r4 instanceof android.content.ContextWrapper
            if (r5 == 0) goto L_0x0191
            int r5 = oOOO0O0O.OooOo0O.C0456R7N8DF4OVS.HISPj7KHQ7
            boolean r5 = r9.hasOnClickListeners()
            if (r5 != 0) goto L_0x017a
            goto L_0x0191
        L_0x017a:
            int[] r5 = sOnClickAttrs
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r7, r5)
            java.lang.String r5 = r4.getString(r1)
            if (r5 == 0) goto L_0x018e
            oOOO0O0O.OooOoO0.OooOOO r6 = new oOOO0O0O.OooOoO0.OooOOO
            r6.<init>(r9, r5)
            r9.setOnClickListener(r6)
        L_0x018e:
            r4.recycle()
        L_0x0191:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOoO0.OooOOOO.HISPj7KHQ7(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet, boolean, boolean):android.view.View");
    }

    public final View Wja3o2vx62(Context context, String str, String str2) {
        Map<String, Constructor<? extends View>> map = sConstructorMap;
        Constructor<? extends U> constructor = map.get(str);
        if (constructor == null) {
            try {
                constructor = context.getClassLoader().loadClass(str2 != null ? str2.concat(str) : str).asSubclass(View.class).getConstructor(sConstructorSignature);
                map.put(str, constructor);
            } catch (Exception unused) {
                return null;
            }
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.mConstructorArgs);
    }
}
