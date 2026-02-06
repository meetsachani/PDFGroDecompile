package com.facebook.appevents.codeless.internal;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class ViewHierarchy {
    @NotNull
    private static final String CLASS_RCTROOTVIEW = "com.facebook.react.ReactRootView";
    @NotNull
    private static final String CLASS_RCTVIEWGROUP = "com.facebook.react.views.view.ReactViewGroup";
    @NotNull
    private static final String CLASS_TOUCHTARGETHELPER = "com.facebook.react.uimanager.TouchTargetHelper";
    private static final int ICON_MAX_EDGE_LENGTH = 44;
    @NotNull
    public static final ViewHierarchy INSTANCE = new Object();
    @NotNull
    private static final String METHOD_FIND_TOUCHTARGET_VIEW = "findTouchTargetView";
    @NotNull
    private static WeakReference<View> RCTRootViewReference = new WeakReference<>((Object) null);
    private static final String TAG = "com.facebook.appevents.codeless.internal.ViewHierarchy";
    @Nullable
    private static Method methodFindTouchTargetView;

    @Nullable
    public static final View findRCTRootView(@Nullable View view) {
        ViewHierarchy viewHierarchy;
        boolean z;
        Class<ViewHierarchy> cls = ViewHierarchy.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        while (view != null) {
            try {
                viewHierarchy = INSTANCE;
                viewHierarchy.getClass();
                z = false;
                if (!CrashShieldHandler.isObjectCrashing(viewHierarchy)) {
                    z = view.getClass().getName().equals(CLASS_RCTROOTVIEW);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
            if (!z) {
                ViewParent parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                return view;
            }
        }
        return null;
    }

    @NotNull
    public static final List<View> getChildrenOfView(@Nullable View view) {
        Class<ViewHierarchy> cls = ViewHierarchy.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof ViewGroup) {
                int childCount = ((ViewGroup) view).getChildCount();
                for (int i = 0; i < childCount; i++) {
                    arrayList.add(((ViewGroup) view).getChildAt(i));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0067, code lost:
        if (r7.isInstance(r3) != false) goto L_0x0069;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0050 A[Catch:{ ClassNotFoundException -> 0x003c, all -> 0x0043, all -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0053 A[Catch:{ ClassNotFoundException -> 0x003c, all -> 0x0043, all -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0093 A[Catch:{ all -> 0x008d }] */
    /* JADX WARNING: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int getClassTypeBitmask(@org.jetbrains.annotations.NotNull android.view.View r8) {
        /*
            java.lang.Class<com.facebook.appevents.codeless.internal.ViewHierarchy> r0 = com.facebook.appevents.codeless.internal.ViewHierarchy.class
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r0)
            r2 = 0
            if (r1 == 0) goto L_0x000a
            return r2
        L_0x000a:
            java.lang.String r1 = "view"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r1)     // Catch:{ all -> 0x008d }
            boolean r1 = r8 instanceof android.widget.ImageView     // Catch:{ all -> 0x008d }
            if (r1 == 0) goto L_0x0015
            r1 = 2
            goto L_0x0016
        L_0x0015:
            r1 = r2
        L_0x0016:
            boolean r3 = r8.isClickable()     // Catch:{ all -> 0x008d }
            if (r3 == 0) goto L_0x001e
            r1 = r1 | 32
        L_0x001e:
            boolean r3 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r0)     // Catch:{ all -> 0x008d }
            if (r3 == 0) goto L_0x0025
            goto L_0x006f
        L_0x0025:
            android.view.ViewParent r3 = r8.getParent()     // Catch:{ all -> 0x0051 }
            boolean r4 = r3 instanceof android.widget.AdapterView     // Catch:{ all -> 0x0051 }
            if (r4 == 0) goto L_0x002e
            goto L_0x0069
        L_0x002e:
            com.facebook.appevents.codeless.internal.ViewHierarchy r4 = INSTANCE     // Catch:{ all -> 0x0051 }
            java.lang.String r5 = "android.support.v4.view.NestedScrollingChild"
            r4.getClass()     // Catch:{ all -> 0x0051 }
            boolean r6 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r4)     // Catch:{ all -> 0x0051 }
            r7 = 0
            if (r6 == 0) goto L_0x003e
        L_0x003c:
            r5 = r7
            goto L_0x0048
        L_0x003e:
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ ClassNotFoundException -> 0x003c, all -> 0x0043 }
            goto L_0x0048
        L_0x0043:
            r5 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r5, r4)     // Catch:{ all -> 0x0051 }
            goto L_0x003c
        L_0x0048:
            if (r5 == 0) goto L_0x0053
            boolean r5 = r5.isInstance(r3)     // Catch:{ all -> 0x0051 }
            if (r5 == 0) goto L_0x0053
            goto L_0x0069
        L_0x0051:
            r3 = move-exception
            goto L_0x006c
        L_0x0053:
            boolean r5 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r4)     // Catch:{ all -> 0x0051 }
            if (r5 == 0) goto L_0x005a
            goto L_0x0061
        L_0x005a:
            java.lang.Class<oOOO0O0O.o000Oooo.OooOOo0> r7 = oOOO0O0O.o000Oooo.C1522OooOOo0.class
            goto L_0x0061
        L_0x005d:
            r5 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r5, r4)     // Catch:{ all -> 0x0051 }
        L_0x0061:
            if (r7 == 0) goto L_0x006f
            boolean r3 = r7.isInstance(r3)     // Catch:{ all -> 0x0051 }
            if (r3 == 0) goto L_0x006f
        L_0x0069:
            r1 = r1 | 512(0x200, float:7.175E-43)
            goto L_0x006f
        L_0x006c:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r3, r0)     // Catch:{ all -> 0x008d }
        L_0x006f:
            boolean r3 = r8 instanceof android.widget.TextView     // Catch:{ all -> 0x008d }
            if (r3 == 0) goto L_0x0096
            r3 = r1 | 1025(0x401, float:1.436E-42)
            boolean r4 = r8 instanceof android.widget.Button     // Catch:{ all -> 0x008d }
            if (r4 == 0) goto L_0x008b
            r3 = r1 | 1029(0x405, float:1.442E-42)
            boolean r4 = r8 instanceof android.widget.Switch     // Catch:{ all -> 0x008d }
            if (r4 == 0) goto L_0x0082
            r1 = r1 | 9221(0x2405, float:1.2921E-41)
            goto L_0x008f
        L_0x0082:
            boolean r4 = r8 instanceof android.widget.CheckBox     // Catch:{ all -> 0x008d }
            if (r4 == 0) goto L_0x008b
            r3 = 33797(0x8405, float:4.736E-41)
            r1 = r1 | r3
            goto L_0x008f
        L_0x008b:
            r1 = r3
            goto L_0x008f
        L_0x008d:
            r8 = move-exception
            goto L_0x00c8
        L_0x008f:
            boolean r8 = r8 instanceof android.widget.EditText     // Catch:{ all -> 0x008d }
            if (r8 == 0) goto L_0x00c7
            r1 = r1 | 2048(0x800, float:2.87E-42)
            goto L_0x00c7
        L_0x0096:
            boolean r3 = r8 instanceof android.widget.Spinner     // Catch:{ all -> 0x008d }
            if (r3 != 0) goto L_0x00c5
            boolean r3 = r8 instanceof android.widget.DatePicker     // Catch:{ all -> 0x008d }
            if (r3 == 0) goto L_0x009f
            goto L_0x00c5
        L_0x009f:
            boolean r3 = r8 instanceof android.widget.RatingBar     // Catch:{ all -> 0x008d }
            if (r3 == 0) goto L_0x00a7
            r8 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 | r8
            goto L_0x00c7
        L_0x00a7:
            boolean r3 = r8 instanceof android.widget.RadioGroup     // Catch:{ all -> 0x008d }
            if (r3 == 0) goto L_0x00ae
            r1 = r1 | 16384(0x4000, float:2.2959E-41)
            goto L_0x00c7
        L_0x00ae:
            boolean r3 = r8 instanceof android.view.ViewGroup     // Catch:{ all -> 0x008d }
            if (r3 == 0) goto L_0x00c7
            com.facebook.appevents.codeless.internal.ViewHierarchy r3 = INSTANCE     // Catch:{ all -> 0x008d }
            java.lang.ref.WeakReference<android.view.View> r4 = RCTRootViewReference     // Catch:{ all -> 0x008d }
            java.lang.Object r4 = r4.get()     // Catch:{ all -> 0x008d }
            android.view.View r4 = (android.view.View) r4     // Catch:{ all -> 0x008d }
            boolean r8 = r3.isRCTButton(r8, r4)     // Catch:{ all -> 0x008d }
            if (r8 == 0) goto L_0x00c7
            r1 = r1 | 64
            goto L_0x00c7
        L_0x00c5:
            r1 = r1 | 4096(0x1000, float:5.74E-42)
        L_0x00c7:
            return r1
        L_0x00c8:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r8, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.codeless.internal.ViewHierarchy.getClassTypeBitmask(android.view.View):int");
    }

    @NotNull
    public static final JSONObject getDictionaryOfView(@NotNull View view) {
        JSONObject jSONObject;
        Class<ViewHierarchy> cls = ViewHierarchy.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(view, "view");
            if (view.getClass().getName().equals(CLASS_RCTROOTVIEW)) {
                RCTRootViewReference = new WeakReference<>(view);
            }
            jSONObject = new JSONObject();
            updateBasicInfoOfView(view, jSONObject);
            JSONArray jSONArray = new JSONArray();
            List<View> childrenOfView = getChildrenOfView(view);
            int size = childrenOfView.size();
            for (int i = 0; i < size; i++) {
                jSONArray.put(getDictionaryOfView(childrenOfView.get(i)));
            }
            jSONObject.put(ViewHierarchyConstants.CHILDREN_VIEW_KEY, jSONArray);
        } catch (JSONException e) {
            Log.e(TAG, "Failed to create JSONObject for view.", e);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
        return jSONObject;
    }

    @Nullable
    public static final View.OnClickListener getExistingOnClickListener(@Nullable View view) {
        Field declaredField;
        Class<ViewHierarchy> cls = ViewHierarchy.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type android.view.View.OnClickListener");
            return (View.OnClickListener) obj2;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final View.OnTouchListener getExistingOnTouchListener(@Nullable View view) {
        Field declaredField;
        Class<ViewHierarchy> cls = ViewHierarchy.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type android.view.View.OnTouchListener");
            return (View.OnTouchListener) obj2;
        } catch (NoSuchFieldException e) {
            Utility.logd(TAG, (Exception) e);
        } catch (ClassNotFoundException e2) {
            Utility.logd(TAG, (Exception) e2);
        } catch (IllegalAccessException e3) {
            Utility.logd(TAG, (Exception) e3);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
        return null;
    }

    @NotNull
    public static final String getHintOfView(@Nullable View view) {
        String obj;
        Class<ViewHierarchy> cls = ViewHierarchy.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            CharSequence hint = view instanceof EditText ? ((EditText) view).getHint() : view instanceof TextView ? ((TextView) view).getHint() : null;
            return (hint == null || (obj = hint.toString()) == null) ? "" : obj;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final ViewGroup getParentOfView(@Nullable View view) {
        Class<ViewHierarchy> cls = ViewHierarchy.class;
        if (CrashShieldHandler.isObjectCrashing(cls) || view == null) {
            return null;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                return (ViewGroup) parent;
            }
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @NotNull
    public static final String getTextOfView(@Nullable View view) {
        Object obj;
        String obj2;
        Object selectedItem;
        Class<ViewHierarchy> cls = ViewHierarchy.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            if (view instanceof TextView) {
                obj = ((TextView) view).getText();
                if (view instanceof Switch) {
                    obj = ((Switch) view).isChecked() ? "1" : "0";
                }
            } else {
                if (view instanceof Spinner) {
                    if (((Spinner) view).getCount() > 0 && (selectedItem = ((Spinner) view).getSelectedItem()) != null) {
                        obj = selectedItem.toString();
                    }
                } else if (view instanceof DatePicker) {
                    obj = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((DatePicker) view).getYear()), Integer.valueOf(((DatePicker) view).getMonth()), Integer.valueOf(((DatePicker) view).getDayOfMonth())}, 3));
                } else if (view instanceof TimePicker) {
                    Integer currentHour = ((TimePicker) view).getCurrentHour();
                    C8255OooO0o0.OooOO0o(currentHour, "view.currentHour");
                    int intValue = currentHour.intValue();
                    Integer currentMinute = ((TimePicker) view).getCurrentMinute();
                    C8255OooO0o0.OooOO0o(currentMinute, "view.currentMinute");
                    obj = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(intValue), Integer.valueOf(currentMinute.intValue())}, 2));
                } else if (view instanceof RadioGroup) {
                    int checkedRadioButtonId = ((RadioGroup) view).getCheckedRadioButtonId();
                    int childCount = ((RadioGroup) view).getChildCount();
                    int i = 0;
                    while (true) {
                        if (i >= childCount) {
                            break;
                        }
                        View childAt = ((RadioGroup) view).getChildAt(i);
                        if (childAt.getId() == checkedRadioButtonId && (childAt instanceof RadioButton)) {
                            obj = ((RadioButton) childAt).getText();
                            break;
                        }
                        i++;
                    }
                } else if (view instanceof RatingBar) {
                    obj = String.valueOf(((RatingBar) view).getRating());
                }
                obj = null;
            }
            return (obj == null || (obj2 = obj.toString()) == null) ? "" : obj2;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x002e A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void setOnClickListener(@org.jetbrains.annotations.NotNull android.view.View r5, @org.jetbrains.annotations.Nullable android.view.View.OnClickListener r6) {
        /*
            java.lang.Class<com.facebook.appevents.codeless.internal.ViewHierarchy> r0 = com.facebook.appevents.codeless.internal.ViewHierarchy.class
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r0)
            if (r1 == 0) goto L_0x0009
            return
        L_0x0009:
            java.lang.String r1 = "view"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r1)     // Catch:{ all -> 0x0028 }
            r1 = 0
            java.lang.String r2 = "android.view.View"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException | NoSuchFieldException -> 0x002a }
            java.lang.String r3 = "mListenerInfo"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch:{ ClassNotFoundException | NoSuchFieldException -> 0x002a }
            java.lang.String r3 = "android.view.View$ListenerInfo"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ ClassNotFoundException | NoSuchFieldException -> 0x002b }
            java.lang.String r4 = "mOnClickListener"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)     // Catch:{ ClassNotFoundException | NoSuchFieldException -> 0x002b }
            goto L_0x002c
        L_0x0028:
            r5 = move-exception
            goto L_0x004d
        L_0x002a:
            r2 = r1
        L_0x002b:
            r3 = r1
        L_0x002c:
            if (r2 == 0) goto L_0x0049
            if (r3 != 0) goto L_0x0031
            goto L_0x0049
        L_0x0031:
            r4 = 1
            r2.setAccessible(r4)     // Catch:{ Exception -> 0x004c }
            r3.setAccessible(r4)     // Catch:{ Exception -> 0x004c }
            r2.setAccessible(r4)     // Catch:{ IllegalAccessException -> 0x003f }
            java.lang.Object r1 = r2.get(r5)     // Catch:{ IllegalAccessException -> 0x003f }
        L_0x003f:
            if (r1 != 0) goto L_0x0045
            r5.setOnClickListener(r6)     // Catch:{ Exception -> 0x004c }
            return
        L_0x0045:
            r3.set(r1, r6)     // Catch:{ Exception -> 0x004c }
            goto L_0x004c
        L_0x0049:
            r5.setOnClickListener(r6)     // Catch:{ Exception -> 0x004c }
        L_0x004c:
            return
        L_0x004d:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.codeless.internal.ViewHierarchy.setOnClickListener(android.view.View, android.view.View$OnClickListener):void");
    }

    public static final void updateAppearanceOfView(@NotNull View view, @NotNull JSONObject jSONObject, float f) {
        Bitmap bitmap;
        Typeface typeface;
        Class<ViewHierarchy> cls = ViewHierarchy.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(view, "view");
                C8255OooO0o0.OooOOO0(jSONObject, "json");
                JSONObject jSONObject2 = new JSONObject();
                if ((view instanceof TextView) && (typeface = ((TextView) view).getTypeface()) != null) {
                    jSONObject2.put(ViewHierarchyConstants.TEXT_SIZE, (double) ((TextView) view).getTextSize());
                    jSONObject2.put(ViewHierarchyConstants.TEXT_IS_BOLD, typeface.isBold());
                    jSONObject2.put(ViewHierarchyConstants.TEXT_IS_ITALIC, typeface.isItalic());
                    jSONObject.put(ViewHierarchyConstants.TEXT_STYLE, jSONObject2);
                }
                if (view instanceof ImageView) {
                    Drawable drawable = ((ImageView) view).getDrawable();
                    if ((drawable instanceof BitmapDrawable) && ((float) view.getHeight()) / f <= 44.0f && ((float) view.getWidth()) / f <= 44.0f && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                        jSONObject.put(ViewHierarchyConstants.ICON_BITMAP, Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0));
                    }
                }
            } catch (JSONException e) {
                Utility.logd(TAG, (Exception) e);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void updateBasicInfoOfView(@NotNull View view, @NotNull JSONObject jSONObject) {
        Class<ViewHierarchy> cls = ViewHierarchy.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(view, "view");
                C8255OooO0o0.OooOOO0(jSONObject, "json");
                String textOfView = getTextOfView(view);
                String hintOfView = getHintOfView(view);
                Object tag = view.getTag();
                CharSequence contentDescription = view.getContentDescription();
                jSONObject.put(ViewHierarchyConstants.CLASS_NAME_KEY, view.getClass().getCanonicalName());
                jSONObject.put(ViewHierarchyConstants.CLASS_TYPE_BITMASK_KEY, getClassTypeBitmask(view));
                jSONObject.put("id", view.getId());
                if (!SensitiveUserDataUtils.isSensitiveUserData(view)) {
                    jSONObject.put("text", Utility.coerceValueIfNullOrEmpty(Utility.sha256hash(textOfView), ""));
                } else {
                    jSONObject.put("text", "");
                    jSONObject.put(ViewHierarchyConstants.IS_USER_INPUT_KEY, true);
                }
                jSONObject.put(ViewHierarchyConstants.HINT_KEY, Utility.coerceValueIfNullOrEmpty(Utility.sha256hash(hintOfView), ""));
                if (tag != null) {
                    jSONObject.put("tag", Utility.coerceValueIfNullOrEmpty(Utility.sha256hash(tag.toString()), ""));
                }
                if (contentDescription != null) {
                    jSONObject.put("description", Utility.coerceValueIfNullOrEmpty(Utility.sha256hash(contentDescription.toString()), ""));
                }
                jSONObject.put(ViewHierarchyConstants.DIMENSION_KEY, INSTANCE.HISPj7KHQ7(view));
            } catch (JSONException e) {
                Utility.logd(TAG, (Exception) e);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public final JSONObject HISPj7KHQ7(View view) {
        JSONObject jSONObject;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            jSONObject = new JSONObject();
            jSONObject.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, view.getTop());
            jSONObject.put("left", view.getLeft());
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put(ViewHierarchyConstants.DIMENSION_SCROLL_X_KEY, view.getScrollX());
            jSONObject.put(ViewHierarchyConstants.DIMENSION_SCROLL_Y_KEY, view.getScrollY());
            jSONObject.put(ViewHierarchyConstants.DIMENSION_VISIBILITY_KEY, view.getVisibility());
        } catch (JSONException e) {
            Log.e(TAG, "Failed to create JSONObject for dimension.", e);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
        return jSONObject;
    }

    public final View Wja3o2vx62(View view, float[] fArr) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            eyd3OXAZgV();
            Method method = methodFindTouchTargetView;
            if (!(method == null || view == null)) {
                if (method != null) {
                    Object invoke = method.invoke((Object) null, new Object[]{fArr, view});
                    C8255OooO0o0.OooOO0O(invoke, "null cannot be cast to non-null type android.view.View");
                    View view2 = (View) invoke;
                    if (view2.getId() > 0) {
                        ViewParent parent = view2.getParent();
                        C8255OooO0o0.OooOO0O(parent, "null cannot be cast to non-null type android.view.View");
                        return (View) parent;
                    }
                } else {
                    throw new IllegalStateException("Required value was null.".toString());
                }
            }
        } catch (IllegalAccessException e) {
            Utility.logd(TAG, (Exception) e);
        } catch (InvocationTargetException e2) {
            Utility.logd(TAG, (Exception) e2);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
        return null;
    }

    public final void eyd3OXAZgV() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                if (methodFindTouchTargetView == null) {
                    Method declaredMethod = Class.forName(CLASS_TOUCHTARGETHELPER).getDeclaredMethod(METHOD_FIND_TOUCHTARGET_VIEW, new Class[]{float[].class, ViewGroup.class});
                    methodFindTouchTargetView = declaredMethod;
                    if (declaredMethod != null) {
                        declaredMethod.setAccessible(true);
                        return;
                    }
                    throw new IllegalStateException("Required value was null.".toString());
                }
            } catch (ClassNotFoundException e) {
                Utility.logd(TAG, (Exception) e);
            } catch (NoSuchMethodException e2) {
                Utility.logd(TAG, (Exception) e2);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final boolean isRCTButton(@NotNull View view, @Nullable View view2) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            C8255OooO0o0.OooOOO0(view, "view");
            if (!view.getClass().getName().equals(CLASS_RCTVIEWGROUP)) {
                return false;
            }
            float[] fArr = null;
            if (!CrashShieldHandler.isObjectCrashing(this)) {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                fArr = new float[]{(float) iArr[0], (float) iArr[1]};
            }
            View Wja3o2vx62 = Wja3o2vx62(view2, fArr);
            return Wja3o2vx62 != null && Wja3o2vx62.getId() == view.getId();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }
}
