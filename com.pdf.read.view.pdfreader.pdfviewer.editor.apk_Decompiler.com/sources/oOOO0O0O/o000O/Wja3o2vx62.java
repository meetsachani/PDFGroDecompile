package oOOO0O0O.o000O;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute$AttributeType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class Wja3o2vx62 {
    private static final boolean DEBUG = false;
    private static final String TAG = "TransitionLayout";
    public boolean HISPj7KHQ7;
    private int mColorValue;
    private float mFloatValue;
    private int mIntegerValue;
    private boolean mMethod = false;
    private String mStringValue;
    private ConstraintAttribute$AttributeType mType;

    public Wja3o2vx62(Wja3o2vx62 wja3o2vx62, Object obj) {
        wja3o2vx62.getClass();
        this.mType = wja3o2vx62.mType;
        eyd3OXAZgV(obj);
    }

    /* JADX WARNING: type inference failed for: r12v1, types: [java.lang.Object, oOOO0O0O.o000O.Wja3o2vx62] */
    public static void HISPj7KHQ7(Context context, XmlResourceParser xmlResourceParser, HashMap hashMap) {
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType;
        Object valueOf;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), OooOO0O.DxDJysLV5r);
        int indexCount = obtainStyledAttributes.getIndexCount();
        String str = null;
        Object obj = null;
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType2 = null;
        boolean z = false;
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 0) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == 10) {
                str = obtainStyledAttributes.getString(index);
                z = true;
            } else if (index == 1) {
                obj = Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                constraintAttribute$AttributeType2 = ConstraintAttribute$AttributeType.BOOLEAN_TYPE;
            } else {
                if (index == 3) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.COLOR_TYPE;
                    valueOf = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                } else if (index == 2) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.COLOR_DRAWABLE_TYPE;
                    valueOf = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                } else if (index == 7) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.DIMENSION_TYPE;
                    valueOf = Float.valueOf(TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == 4) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.DIMENSION_TYPE;
                    valueOf = Float.valueOf(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 5) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.FLOAT_TYPE;
                    valueOf = Float.valueOf(obtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == 6) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.INT_TYPE;
                    valueOf = Integer.valueOf(obtainStyledAttributes.getInteger(index, -1));
                } else if (index == 9) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.STRING_TYPE;
                    valueOf = obtainStyledAttributes.getString(index);
                } else if (index == 8) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.REFERENCE_TYPE;
                    int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = obtainStyledAttributes.getInt(index, -1);
                    }
                    valueOf = Integer.valueOf(resourceId);
                }
                Object obj2 = valueOf;
                constraintAttribute$AttributeType2 = constraintAttribute$AttributeType;
                obj = obj2;
            }
        }
        if (!(str == null || obj == null)) {
            ? obj3 = new Object();
            obj3.mType = constraintAttribute$AttributeType2;
            obj3.mMethod = z;
            obj3.eyd3OXAZgV(obj);
            hashMap.put(str, obj3);
        }
        obtainStyledAttributes.recycle();
    }

    public static void Wja3o2vx62(View view, HashMap hashMap) {
        Class<?> cls = view.getClass();
        for (String str : hashMap.keySet()) {
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) hashMap.get(str);
            String OooO0o = !wja3o2vx62.mMethod ? C0810OooO0o.OooO0o("set", str) : str;
            try {
                switch (wja3o2vx62.mType.ordinal()) {
                    case 0:
                        cls.getMethod(OooO0o, new Class[]{Integer.TYPE}).invoke(view, new Object[]{Integer.valueOf(wja3o2vx62.mIntegerValue)});
                        break;
                    case 1:
                        cls.getMethod(OooO0o, new Class[]{Float.TYPE}).invoke(view, new Object[]{Float.valueOf(wja3o2vx62.mFloatValue)});
                        break;
                    case 2:
                        cls.getMethod(OooO0o, new Class[]{Integer.TYPE}).invoke(view, new Object[]{Integer.valueOf(wja3o2vx62.mColorValue)});
                        break;
                    case 3:
                        Method method = cls.getMethod(OooO0o, new Class[]{Drawable.class});
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(wja3o2vx62.mColorValue);
                        method.invoke(view, new Object[]{colorDrawable});
                        break;
                    case 4:
                        cls.getMethod(OooO0o, new Class[]{CharSequence.class}).invoke(view, new Object[]{wja3o2vx62.mStringValue});
                        break;
                    case 5:
                        cls.getMethod(OooO0o, new Class[]{Boolean.TYPE}).invoke(view, new Object[]{Boolean.valueOf(wja3o2vx62.HISPj7KHQ7)});
                        break;
                    case 6:
                        cls.getMethod(OooO0o, new Class[]{Float.TYPE}).invoke(view, new Object[]{Float.valueOf(wja3o2vx62.mFloatValue)});
                        break;
                    case 7:
                        cls.getMethod(OooO0o, new Class[]{Integer.TYPE}).invoke(view, new Object[]{Integer.valueOf(wja3o2vx62.mIntegerValue)});
                        break;
                }
            } catch (NoSuchMethodException e) {
                Log.e(TAG, cls.getName() + " must have a method " + OooO0o, e);
            } catch (IllegalAccessException e2) {
                StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0(" Custom Attribute \"", str, "\" not found on ");
                OooOOO0.append(cls.getName());
                Log.e(TAG, OooOOO0.toString(), e2);
            } catch (InvocationTargetException e3) {
                StringBuilder OooOOO02 = C2371HISPj7KHQ7.OooOOO0(" Custom Attribute \"", str, "\" not found on ");
                OooOOO02.append(cls.getName());
                Log.e(TAG, OooOOO02.toString(), e3);
            }
        }
    }

    public final void eyd3OXAZgV(Object obj) {
        switch (this.mType.ordinal()) {
            case 0:
            case 7:
                this.mIntegerValue = ((Integer) obj).intValue();
                return;
            case 1:
                this.mFloatValue = ((Float) obj).floatValue();
                return;
            case 2:
            case 3:
                this.mColorValue = ((Integer) obj).intValue();
                return;
            case 4:
                this.mStringValue = (String) obj;
                return;
            case 5:
                this.HISPj7KHQ7 = ((Boolean) obj).booleanValue();
                return;
            case 6:
                this.mFloatValue = ((Float) obj).floatValue();
                return;
            default:
                return;
        }
    }
}
