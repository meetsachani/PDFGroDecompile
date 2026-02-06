package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class d3 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f4683b = new a((C8263OyIbF7L6XB) null);
    private static final int c = -1;
    @NotNull
    private final j1 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class b<T> implements Comparator {
        public final int compare(T t, T t2) {
            return eyd3OXAZgV.OooO0o0(Integer.valueOf(((LevelPlayAdSize) t2).getWidth()), Integer.valueOf(((LevelPlayAdSize) t).getWidth()));
        }
    }

    public static final class c<T> implements Comparator {
        final /* synthetic */ Comparator a;

        public c(Comparator comparator) {
            this.a = comparator;
        }

        public final int compare(T t, T t2) {
            int compare = this.a.compare(t, t2);
            return compare != 0 ? compare : eyd3OXAZgV.OooO0o0(Integer.valueOf(((LevelPlayAdSize) t2).getHeight()), Integer.valueOf(((LevelPlayAdSize) t).getHeight()));
        }
    }

    public d3(@NotNull j1 j1Var) {
        C8255OooO0o0.OooOOO0(j1Var, "adSizeTools");
        this.a = j1Var;
    }

    private final int a(Integer num, Context context) {
        if (num != null && num.intValue() < 0) {
            IronLog.API.info(j1.a(this.a, "Width is invalid, screen width will be used", (String) null, 2, (Object) null));
        } else if (num != null) {
            return num.intValue();
        }
        return bb.a.b(context);
    }

    @Nullable
    public final LevelPlayAdSize a(@NotNull Context context, @Nullable Integer num) {
        IronLog ironLog;
        j1 j1Var;
        String str;
        LevelPlayAdSize levelPlayAdSize;
        LevelPlayAdSize levelPlayAdSize2;
        int i;
        C8255OooO0o0.OooOOO0(context, "context");
        if (!this.a.d()) {
            ironLog = IronLog.API;
            j1Var = this.a;
            str = "The SDK must be successfully initialized to create an Adaptive Ad Size";
        } else {
            Integer b2 = this.a.b(context);
            if (b2 != null) {
                int intValue = b2.intValue();
                int a2 = a(num, context);
                int a3 = this.a.a(a2);
                List<LevelPlayAdSize> a4 = a();
                Iterator<T> it2 = a(a4, intValue, a2).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        levelPlayAdSize = null;
                        break;
                    }
                    levelPlayAdSize = (LevelPlayAdSize) it2.next();
                    if (levelPlayAdSize.getWidth() > a2 || (levelPlayAdSize.getHeight() > a3 && a3 != -1)) {
                    }
                }
                a3 = Math.max(a3, levelPlayAdSize.getHeight());
                if (levelPlayAdSize == null) {
                    int height = ((LevelPlayAdSize) OooOO0.o000OO(a4)).getHeight();
                    i = height;
                    levelPlayAdSize2 = LevelPlayAdSize.Companion.createCustomSize(a2, height);
                } else {
                    i = a3;
                    levelPlayAdSize2 = levelPlayAdSize;
                }
                IronLog.INTERNAL.info(j1.a(this.a, "Adaptive: " + a2 + 'x' + i + " Fallback: " + levelPlayAdSize2, (String) null, 2, (Object) null));
                return new LevelPlayAdSize(a2, i, l.f, true, levelPlayAdSize2);
            }
            ironLog = IronLog.API;
            j1Var = this.a;
            str = "Error getting max current orientation banner height";
        }
        ironLog.error(j1.a(j1Var, str, (String) null, 2, (Object) null));
        return null;
    }

    private final List<LevelPlayAdSize> a() {
        return OooOO0.o0000o0o(this.a.b(), new c(new b()));
    }

    private final List<LevelPlayAdSize> a(List<LevelPlayAdSize> list, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        for (T next : list) {
            LevelPlayAdSize levelPlayAdSize = (LevelPlayAdSize) next;
            if (levelPlayAdSize.getHeight() <= i && levelPlayAdSize.getWidth() <= i2) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
