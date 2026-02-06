package oOOO0O0O.o000oo0o;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000oo0o.OooOooO  reason: case insensitive filesystem */
public final class C1787OooOooO extends SpannableStringBuilder {
    private final Class<?> mWatcherClass;
    private final List<C1785OooOoo> mWatchers = new ArrayList();

    public C1787OooOooO(Class cls, CharSequence charSequence) {
        super(charSequence);
        eyd3OXAZgV.OooO0Oo(cls, "watcherClass cannot be null");
        this.mWatcherClass = cls;
    }

    public final void BsUTWEAMAI() {
        for (int i = 0; i < this.mWatchers.size(); i++) {
            this.mWatchers.get(i).Wja3o2vx62();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r2 = r2.getClass();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean DxDJysLV5r(java.lang.Object r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L_0x000c
            java.lang.Class r2 = r2.getClass()
            java.lang.Class<?> r0 = r1.mWatcherClass
            if (r0 != r2) goto L_0x000c
            r2 = 1
            goto L_0x000d
        L_0x000c:
            r2 = 0
        L_0x000d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000oo0o.C1787OooOooO.DxDJysLV5r(java.lang.Object):boolean");
    }

    public final void HISPj7KHQ7() {
        for (int i = 0; i < this.mWatchers.size(); i++) {
            this.mWatchers.get(i).HISPj7KHQ7();
        }
    }

    public final void Wja3o2vx62() {
        BsUTWEAMAI();
        for (int i = 0; i < this.mWatchers.size(); i++) {
            this.mWatchers.get(i).onTextChanged(this, 0, length(), length());
        }
    }

    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    public final Editable delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    public final C1785OooOoo eyd3OXAZgV(Object obj) {
        for (int i = 0; i < this.mWatchers.size(); i++) {
            C1785OooOoo oooOoo = this.mWatchers.get(i);
            if (oooOoo.o0000OO0 == obj) {
                return oooOoo;
            }
        }
        return null;
    }

    public final int getSpanEnd(Object obj) {
        C1785OooOoo eyd3OXAZgV;
        if (DxDJysLV5r(obj) && (eyd3OXAZgV = eyd3OXAZgV(obj)) != null) {
            obj = eyd3OXAZgV;
        }
        return super.getSpanEnd(obj);
    }

    public final int getSpanFlags(Object obj) {
        C1785OooOoo eyd3OXAZgV;
        if (DxDJysLV5r(obj) && (eyd3OXAZgV = eyd3OXAZgV(obj)) != null) {
            obj = eyd3OXAZgV;
        }
        return super.getSpanFlags(obj);
    }

    public final int getSpanStart(Object obj) {
        C1785OooOoo eyd3OXAZgV;
        if (DxDJysLV5r(obj) && (eyd3OXAZgV = eyd3OXAZgV(obj)) != null) {
            obj = eyd3OXAZgV;
        }
        return super.getSpanStart(obj);
    }

    public final Object[] getSpans(int i, int i2, Class cls) {
        if (this.mWatcherClass != cls) {
            return super.getSpans(i, i2, cls);
        }
        C1785OooOoo[] oooOooArr = (C1785OooOoo[]) super.getSpans(i, i2, C1785OooOoo.class);
        Object[] objArr = (Object[]) Array.newInstance(cls, oooOooArr.length);
        for (int i3 = 0; i3 < oooOooArr.length; i3++) {
            objArr[i3] = oooOooArr[i3].o0000OO0;
        }
        return objArr;
    }

    public final Editable insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    public final int nextSpanTransition(int i, int i2, Class<C1785OooOoo> cls) {
        if (cls == null || this.mWatcherClass == cls) {
            cls = C1785OooOoo.class;
        }
        return super.nextSpanTransition(i, i2, cls);
    }

    public final void removeSpan(Object obj) {
        C1785OooOoo oooOoo;
        if (DxDJysLV5r(obj)) {
            oooOoo = eyd3OXAZgV(obj);
            if (oooOoo != null) {
                obj = oooOoo;
            }
        } else {
            oooOoo = null;
        }
        super.removeSpan(obj);
        if (oooOoo != null) {
            this.mWatchers.remove(oooOoo);
        }
    }

    public final void setSpan(Object obj, int i, int i2, int i3) {
        if (DxDJysLV5r(obj)) {
            C1785OooOoo oooOoo = new C1785OooOoo(obj);
            this.mWatchers.add(oooOoo);
            obj = oooOoo;
        }
        super.setSpan(obj, i, i2, i3);
    }

    public final CharSequence subSequence(int i, int i2) {
        return new C1787OooOooO(this.mWatcherClass, this, i, i2);
    }

    /* renamed from: append  reason: collision with other method in class */
    public final SpannableStringBuilder m228append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* renamed from: delete  reason: collision with other method in class */
    public final SpannableStringBuilder m233delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    /* renamed from: insert  reason: collision with other method in class */
    public final SpannableStringBuilder m234insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final Appendable m231append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    public final Editable insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence) {
        HISPj7KHQ7();
        super.replace(i, i2, charSequence);
        BsUTWEAMAI();
        return this;
    }

    public final Editable append(char c) {
        super.append(c);
        return this;
    }

    /* renamed from: insert  reason: collision with other method in class */
    public final SpannableStringBuilder m235insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    public C1787OooOooO(Class cls, CharSequence charSequence, int i, int i2) {
        super(charSequence, i, i2);
        eyd3OXAZgV.OooO0Oo(cls, "watcherClass cannot be null");
        this.mWatcherClass = cls;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final SpannableStringBuilder m227append(char c) {
        super.append(c);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final Appendable m230append(char c) {
        super.append(c);
        return this;
    }

    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        HISPj7KHQ7();
        super.replace(i, i2, charSequence, i3, i4);
        BsUTWEAMAI();
        return this;
    }

    public final Editable append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final SpannableStringBuilder m229append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final Appendable m232append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i) {
        super.append(charSequence, obj, i);
        return this;
    }
}
