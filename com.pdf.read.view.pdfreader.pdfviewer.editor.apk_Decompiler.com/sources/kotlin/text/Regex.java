package kotlin.text;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import oOOO0O0O.oO0oOOoo.C8319OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8332OooO0oO;
import oOOO0O0O.oO0oOo00.C8333OooO0oo;
import oOOO0O0O.oO0oOo00.OooO0OO;
import oOOO0O0O.oO0oOo00.OooO0o;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOo00.R7N8DF4OVS;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Regex implements Serializable {
    @NotNull
    public static final C8333OooO0oo Companion = new Object();
    @Nullable
    private Set<? extends RegexOption> _options;
    /* access modifiers changed from: private */
    @NotNull
    public final Pattern nativePattern;

    public static final class Serialized implements Serializable {
        @NotNull
        public static final HISPj7KHQ7 Companion = new Object();
        private static final long serialVersionUID = 0;
        private final int flags;
        @NotNull
        private final String pattern;

        public Serialized(@NotNull String str, int i) {
            C8255OooO0o0.OooOOO0(str, "pattern");
            this.pattern = str;
            this.flags = i;
        }

        private final Object readResolve() {
            Pattern compile = Pattern.compile(this.pattern, this.flags);
            C8255OooO0o0.OooOO0o(compile, "compile(...)");
            return new Regex(compile);
        }

        public final int getFlags() {
            return this.flags;
        }

        @NotNull
        public final String getPattern() {
            return this.pattern;
        }
    }

    public Regex(@NotNull Pattern pattern) {
        C8255OooO0o0.OooOOO0(pattern, "nativePattern");
        this.nativePattern = pattern;
    }

    public static /* synthetic */ OooO0OO find$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.find(charSequence, i);
    }

    public static /* synthetic */ C8310OooO00o findAll$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.findAll(charSequence, i);
    }

    /* access modifiers changed from: private */
    public static final OooO0OO findAll$lambda$1(Regex regex, CharSequence charSequence, int i) {
        return regex.find(charSequence, i);
    }

    public static /* synthetic */ List split$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.split(charSequence, i);
    }

    public static /* synthetic */ C8310OooO00o splitToSequence$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.splitToSequence(charSequence, i);
    }

    private final Object writeReplace() {
        String pattern = this.nativePattern.pattern();
        C8255OooO0o0.OooOO0o(pattern, "pattern(...)");
        return new Serialized(pattern, this.nativePattern.flags());
    }

    public final boolean containsMatchIn(@NotNull CharSequence charSequence) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        return this.nativePattern.matcher(charSequence).find();
    }

    @Nullable
    public final OooO0OO find(@NotNull CharSequence charSequence, int i) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        Matcher matcher = this.nativePattern.matcher(charSequence);
        C8255OooO0o0.OooOO0o(matcher, "matcher(...)");
        if (!matcher.find(i)) {
            return null;
        }
        return new OooO0o(matcher, charSequence);
    }

    @NotNull
    public final C8310OooO00o findAll(@NotNull CharSequence charSequence, int i) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        if (i < 0 || i > charSequence.length()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Start index out of bounds: ", ", input length: ");
            OooOO0.append(charSequence.length());
            throw new IndexOutOfBoundsException(OooOO0.toString());
        }
        C8332OooO0oO oooO0oO = new C8332OooO0oO(this, charSequence, i);
        Regex$findAll$2 regex$findAll$2 = Regex$findAll$2.INSTANCE;
        C8255OooO0o0.OooOOO0(regex$findAll$2, "nextFunction");
        return new C8319OyIbF7L6XB(oooO0oO, regex$findAll$2);
    }

    @NotNull
    public final Set<RegexOption> getOptions() {
        Set<? extends RegexOption> set = this._options;
        if (set != null) {
            return set;
        }
        int flags = this.nativePattern.flags();
        EnumSet<E> allOf = EnumSet.allOf(RegexOption.class);
        C8255OooO0o0.OooOO0(allOf);
        Iterator<T> it2 = allOf.iterator();
        while (it2.hasNext()) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) ((Enum) it2.next());
            if (!Boolean.valueOf((r7n8df4ovs.getMask() & flags) == r7n8df4ovs.getValue()).booleanValue()) {
                it2.remove();
            }
        }
        Set<? extends RegexOption> unmodifiableSet = Collections.unmodifiableSet(allOf);
        C8255OooO0o0.OooOO0o(unmodifiableSet, "unmodifiableSet(...)");
        this._options = unmodifiableSet;
        return unmodifiableSet;
    }

    @NotNull
    public final String getPattern() {
        String pattern = this.nativePattern.pattern();
        C8255OooO0o0.OooOO0o(pattern, "pattern(...)");
        return pattern;
    }

    @Nullable
    public final OooO0OO matchAt(@NotNull CharSequence charSequence, int i) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        Matcher region = this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length());
        if (region.lookingAt()) {
            return new OooO0o(region, charSequence);
        }
        return null;
    }

    @Nullable
    public final OooO0OO matchEntire(@NotNull CharSequence charSequence) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        Matcher matcher = this.nativePattern.matcher(charSequence);
        C8255OooO0o0.OooOO0o(matcher, "matcher(...)");
        if (!matcher.matches()) {
            return null;
        }
        return new OooO0o(matcher, charSequence);
    }

    public final boolean matches(@NotNull CharSequence charSequence) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        return this.nativePattern.matcher(charSequence).matches();
    }

    public final boolean matchesAt(@NotNull CharSequence charSequence, int i) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        return this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length()).lookingAt();
    }

    @NotNull
    public final String replace(@NotNull CharSequence charSequence, @NotNull String str) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        C8255OooO0o0.OooOOO0(str, "replacement");
        String replaceAll = this.nativePattern.matcher(charSequence).replaceAll(str);
        C8255OooO0o0.OooOO0o(replaceAll, "replaceAll(...)");
        return replaceAll;
    }

    @NotNull
    public final String replaceFirst(@NotNull CharSequence charSequence, @NotNull String str) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        C8255OooO0o0.OooOOO0(str, "replacement");
        String replaceFirst = this.nativePattern.matcher(charSequence).replaceFirst(str);
        C8255OooO0o0.OooOO0o(replaceFirst, "replaceFirst(...)");
        return replaceFirst;
    }

    @NotNull
    public final List<String> split(@NotNull CharSequence charSequence, int i) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        OooOO0.o000OO(i);
        Matcher matcher = this.nativePattern.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return C8368OooOo0o.Oooo0o0(charSequence.toString());
        }
        int i2 = 10;
        if (i > 0 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = i - 1;
        int i4 = 0;
        do {
            arrayList.add(charSequence.subSequence(i4, matcher.start()).toString());
            i4 = matcher.end();
            if ((i3 >= 0 && arrayList.size() == i3) || !matcher.find()) {
                arrayList.add(charSequence.subSequence(i4, charSequence.length()).toString());
            }
            arrayList.add(charSequence.subSequence(i4, matcher.start()).toString());
            i4 = matcher.end();
            break;
        } while (!matcher.find());
        arrayList.add(charSequence.subSequence(i4, charSequence.length()).toString());
        return arrayList;
    }

    @NotNull
    public final C8310OooO00o splitToSequence(@NotNull CharSequence charSequence, int i) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        OooOO0.o000OO(i);
        return new OooO(new Regex$splitToSequence$1(this, charSequence, i, (C9872eyd3OXAZgV<? super Regex$splitToSequence$1>) null), 2);
    }

    @NotNull
    public final Pattern toPattern() {
        return this.nativePattern;
    }

    @NotNull
    public String toString() {
        String pattern = this.nativePattern.toString();
        C8255OooO0o0.OooOO0o(pattern, "toString(...)");
        return pattern;
    }

    @NotNull
    public final String replace(@NotNull CharSequence charSequence, @NotNull Function1<? super OooO0OO, ? extends CharSequence> function1) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        C8255OooO0o0.OooOOO0(function1, "transform");
        int i = 0;
        Object find$default = find$default(this, charSequence, 0, 2, (Object) null);
        if (find$default == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            OooO0o oooO0o = (OooO0o) find$default;
            sb.append(charSequence, i, oooO0o.DxDJysLV5r().OooO0O0().intValue());
            sb.append((CharSequence) function1.invoke(find$default));
            i = oooO0o.DxDJysLV5r().OooO00o().intValue() + 1;
            find$default = oooO0o.R7N8DF4OVS();
            if (i >= length) {
                break;
            }
        } while (find$default != null);
        if (i < length) {
            sb.append(charSequence, i, length);
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "toString(...)");
        return sb2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Regex(@org.jetbrains.annotations.NotNull java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.lang.String r0 = "compile(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r0)
            r1.<init>((java.util.regex.Pattern) r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex.<init>(java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Regex(@org.jetbrains.annotations.NotNull java.lang.String r2, @org.jetbrains.annotations.NotNull kotlin.text.RegexOption r3) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.lang.String r0 = "option"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            oOOO0O0O.oO0oOo00.OooO0oo r0 = Companion
            int r3 = r3.getValue()
            r0.getClass()
            r0 = r3 & 2
            if (r0 == 0) goto L_0x0019
            r3 = r3 | 64
        L_0x0019:
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2, r3)
            java.lang.String r3 = "compile(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)
            r1.<init>((java.util.regex.Pattern) r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex.<init>(java.lang.String, kotlin.text.RegexOption):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Regex(@org.jetbrains.annotations.NotNull java.lang.String r4, @org.jetbrains.annotations.NotNull java.util.Set<? extends kotlin.text.RegexOption> r5) {
        /*
            r3 = this;
            java.lang.String r0 = "pattern"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.String r0 = "options"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            oOOO0O0O.oO0oOo00.OooO0oo r0 = Companion
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            r1 = 0
        L_0x0013:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L_0x0025
            java.lang.Object r2 = r5.next()
            oOOO0O0O.oO0oOo00.R7N8DF4OVS r2 = (oOOO0O0O.oO0oOo00.R7N8DF4OVS) r2
            int r2 = r2.getValue()
            r1 = r1 | r2
            goto L_0x0013
        L_0x0025:
            r0.getClass()
            r5 = r1 & 2
            if (r5 == 0) goto L_0x002e
            r1 = r1 | 64
        L_0x002e:
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4, r1)
            java.lang.String r5 = "compile(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r5)
            r3.<init>((java.util.regex.Pattern) r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex.<init>(java.lang.String, java.util.Set):void");
    }
}
