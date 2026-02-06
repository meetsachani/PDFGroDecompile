package androidx.navigation;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOooo0o.C3488OooO0O0;
import oOOO0O0O.oOooo0o.C3489OooO0OO;
import oOOO0O0O.oOooo0o.C3490OooO0Oo;
import oOOO0O0O.oOooo0o.C3491OooO0o;
import oOOO0O0O.oOooo0o.C3500OooOOOO;
import oOOO0O0O.oOooo0o.C3507OooOo0O;
import oOOO0O0O.oOooo0o.C3515R7N8DF4OVS;

public final class R7N8DF4OVS {
    private static final C3488OooO0O0 Companion = new Object();
    private static final Pattern FILL_IN_PATTERN = Pattern.compile("\\{(.+?)\\}");
    private static final String PATH_REGEX = "([^/]*?|)";
    private static final Pattern SCHEME_PATTERN = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");
    private static final String SCHEME_REGEX = "http[s]?://";
    private static final String WILDCARD_REGEX = ".*";
    private static final String WILDCARD_REGEX_ESCAPED = OooOOO0.OooO00o("\\E", ".*", "\\Q");
    private final String action;
    private final C8218SJowARcXwM fragArgs$delegate;
    private final C8218SJowARcXwM fragArgsAndRegex$delegate;
    private final C8218SJowARcXwM fragPattern$delegate;
    private final C8218SJowARcXwM fragRegex$delegate;
    private boolean isExactDeepLink;
    private final C8218SJowARcXwM isParameterizedQuery$delegate = HISPj7KHQ7.Wja3o2vx62(new NavDeepLink$isParameterizedQuery$2(this));
    private boolean isSingleQueryParamValueOnly;
    private final String mimeType;
    private final C8218SJowARcXwM mimeTypePattern$delegate;
    /* access modifiers changed from: private */
    public String mimeTypeRegex;
    private final List<String> pathArgs;
    private final C8218SJowARcXwM pathPattern$delegate = HISPj7KHQ7.Wja3o2vx62(new NavDeepLink$pathPattern$2(this));
    /* access modifiers changed from: private */
    public String pathRegex;
    private final C8218SJowARcXwM queryArgsMap$delegate;
    private final String uriPattern;

    public R7N8DF4OVS(String str, String str2, String str3) {
        this.uriPattern = str;
        this.action = str2;
        this.mimeType = str3;
        ArrayList arrayList = new ArrayList();
        this.pathArgs = arrayList;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.queryArgsMap$delegate = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new NavDeepLink$queryArgsMap$2(this));
        this.fragArgsAndRegex$delegate = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new NavDeepLink$fragArgsAndRegex$2(this));
        this.fragArgs$delegate = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new NavDeepLink$fragArgs$2(this));
        this.fragRegex$delegate = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new NavDeepLink$fragRegex$2(this));
        this.fragPattern$delegate = HISPj7KHQ7.Wja3o2vx62(new NavDeepLink$fragPattern$2(this));
        this.mimeTypePattern$delegate = HISPj7KHQ7.Wja3o2vx62(new NavDeepLink$mimeTypePattern$2(this));
        if (str != null) {
            StringBuilder sb = new StringBuilder("^");
            if (!SCHEME_PATTERN.matcher(str).find()) {
                sb.append(SCHEME_REGEX);
            }
            Matcher matcher = Pattern.compile("(\\?|\\#|$)").matcher(str);
            matcher.find();
            String substring = str.substring(0, matcher.start());
            C8255OooO0o0.OooOO0o(substring, "substring(...)");
            cWbN6pumKk(substring, arrayList, sb);
            String str4 = WILDCARD_REGEX;
            this.isExactDeepLink = !OooOO0.o0Oo0oo(sb, str4, false) && !OooOO0.o0Oo0oo(sb, PATH_REGEX, false);
            sb.append("($|(\\?(.)*)|(\\#(.)*))");
            String sb2 = sb.toString();
            C8255OooO0o0.OooOO0o(sb2, "uriRegex.toString()");
            this.pathRegex = C8337OooOOo0.o00oO0o(sb2, str4, WILDCARD_REGEX_ESCAPED, false);
        }
        if (str3 != null) {
            if (Pattern.compile("^[\\s\\S]+/[\\s\\S]+$").matcher(str3).matches()) {
                C3489OooO0OO oooO0OO = new C3489OooO0OO(str3);
                this.mimeTypeRegex = C8337OooOOo0.o00oO0o("^(" + oooO0OO.eyd3OXAZgV() + "|[*]+)/(" + oooO0OO.Wja3o2vx62() + "|[*]+)$", "*|[*]", "[\\s\\S]", false);
                return;
            }
            throw new IllegalArgumentException(OooOOO0.OooO00o("The given mimeType ", str3, " does not match to required \"type/subtype\" format").toString());
        }
    }

    public static final Pair BsUTWEAMAI(R7N8DF4OVS r7n8df4ovs) {
        String str = r7n8df4ovs.uriPattern;
        if (str == null || Uri.parse(str).getFragment() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String fragment = Uri.parse(r7n8df4ovs.uriPattern).getFragment();
        StringBuilder sb = new StringBuilder();
        C8255OooO0o0.OooOO0(fragment);
        cWbN6pumKk(fragment, arrayList, sb);
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "fragRegex.toString()");
        return new Pair(arrayList, sb2);
    }

    public static final Pair HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs) {
        return (Pair) r7n8df4ovs.fragArgsAndRegex$delegate.getValue();
    }

    public static void OooOO0o(Bundle bundle, String str, String str2, C3515R7N8DF4OVS r7n8df4ovs) {
        if (r7n8df4ovs != null) {
            C3507OooOo0O HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
            HISPj7KHQ7.getClass();
            C8255OooO0o0.OooOOO0(str, "key");
            HISPj7KHQ7.R7N8DF4OVS(bundle, str, HISPj7KHQ7.BsUTWEAMAI(str2));
            return;
        }
        bundle.putString(str, str2);
    }

    public static final LinkedHashMap R7N8DF4OVS(R7N8DF4OVS r7n8df4ovs) {
        r7n8df4ovs.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (r7n8df4ovs.OooOO0()) {
            Uri parse = Uri.parse(r7n8df4ovs.uriPattern);
            for (String next : parse.getQueryParameterNames()) {
                StringBuilder sb = new StringBuilder();
                List<String> queryParameters = parse.getQueryParameters(next);
                if (queryParameters.size() <= 1) {
                    String str = (String) oOOO0O0O.oO0oO0.OooOO0.o0000(queryParameters);
                    if (str == null) {
                        r7n8df4ovs.isSingleQueryParamValueOnly = true;
                        str = next;
                    }
                    Matcher matcher = FILL_IN_PATTERN.matcher(str);
                    C3490OooO0Oo oooO0Oo = new C3490OooO0Oo();
                    int i = 0;
                    while (matcher.find()) {
                        String group = matcher.group(1);
                        C8255OooO0o0.OooOO0O(group, "null cannot be cast to non-null type kotlin.String");
                        oooO0Oo.HISPj7KHQ7(group);
                        C8255OooO0o0.OooOO0o(str, "queryParam");
                        String substring = str.substring(i, matcher.start());
                        C8255OooO0o0.OooOO0o(substring, "substring(...)");
                        sb.append(Pattern.quote(substring));
                        sb.append("(.+?)?");
                        i = matcher.end();
                    }
                    if (i < str.length()) {
                        String substring2 = str.substring(i);
                        C8255OooO0o0.OooOO0o(substring2, "substring(...)");
                        sb.append(Pattern.quote(substring2));
                    }
                    String sb2 = sb.toString();
                    C8255OooO0o0.OooOO0o(sb2, "argRegex.toString()");
                    oooO0Oo.DxDJysLV5r(C8337OooOOo0.o00oO0o(sb2, WILDCARD_REGEX, WILDCARD_REGEX_ESCAPED, false));
                    C8255OooO0o0.OooOO0o(next, "paramName");
                    linkedHashMap.put(next, oooO0Oo);
                } else {
                    throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOOO0("Query parameter ", next, " must only be present once in "), r7n8df4ovs.uriPattern, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                }
            }
        }
        return linkedHashMap;
    }

    public static final String Wja3o2vx62(R7N8DF4OVS r7n8df4ovs) {
        return (String) r7n8df4ovs.fragRegex$delegate.getValue();
    }

    public static void cWbN6pumKk(String str, List list, StringBuilder sb) {
        Matcher matcher = FILL_IN_PATTERN.matcher(str);
        int i = 0;
        while (matcher.find()) {
            String group = matcher.group(1);
            C8255OooO0o0.OooOO0O(group, "null cannot be cast to non-null type kotlin.String");
            list.add(group);
            if (matcher.start() > i) {
                String substring = str.substring(i, matcher.start());
                C8255OooO0o0.OooOO0o(substring, "substring(...)");
                sb.append(Pattern.quote(substring));
            }
            sb.append(PATH_REGEX);
            i = matcher.end();
        }
        if (i < str.length()) {
            String substring2 = str.substring(i);
            C8255OooO0o0.OooOO0o(substring2, "substring(...)");
            sb.append(Pattern.quote(substring2));
        }
    }

    public final boolean OooO() {
        return this.isExactDeepLink;
    }

    public final ArrayList OooO00o() {
        Collection collection = this.pathArgs;
        ArrayList arrayList = new ArrayList();
        for (C3490OooO0Oo Wja3o2vx62 : ((Map) this.queryArgsMap$delegate.getValue()).values()) {
            C8182OooOOOo.o0OOO0o(Wja3o2vx62.Wja3o2vx62(), arrayList);
        }
        return oOOO0O0O.oO0oO0.OooOO0.o0000OOo((List) this.fragArgs$delegate.getValue(), oOOO0O0O.oO0oO0.OooOO0.o0000OOo(arrayList, collection));
    }

    public final Bundle OooO0O0(Uri uri, Map map) {
        C8255OooO0o0.OooOOO0(map, "arguments");
        Pattern OooO0oO = OooO0oO();
        Matcher matcher = OooO0oO != null ? OooO0oO.matcher(uri.toString()) : null;
        if (matcher == null || !matcher.matches()) {
            return null;
        }
        Bundle bundle = new Bundle();
        if (!OooO0OO(matcher, bundle, map)) {
            return null;
        }
        if (OooOO0() && !OooO0Oo(uri, bundle, map)) {
            return null;
        }
        String fragment = uri.getFragment();
        Pattern pattern = (Pattern) this.fragPattern$delegate.getValue();
        Matcher matcher2 = pattern != null ? pattern.matcher(String.valueOf(fragment)) : null;
        if (matcher2 != null && matcher2.matches()) {
            Iterable iterable = (List) this.fragArgs$delegate.getValue();
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
            int i = 0;
            for (Object next : iterable) {
                int i2 = i + 1;
                if (i >= 0) {
                    String str = (String) next;
                    String decode = Uri.decode(matcher2.group(i2));
                    C3515R7N8DF4OVS r7n8df4ovs = (C3515R7N8DF4OVS) map.get(str);
                    try {
                        C8255OooO0o0.OooOO0o(decode, "value");
                        OooOO0o(bundle, str, decode, r7n8df4ovs);
                        arrayList.add(Unit.INSTANCE);
                        i = i2;
                    } catch (IllegalArgumentException unused) {
                    }
                } else {
                    OooOO0O.o00oO0O();
                    throw null;
                }
            }
        }
        if (!C3607eyd3OXAZgV.Oooo00o(map, new NavDeepLink$getMatchingArguments$missingRequiredArguments$1(bundle)).isEmpty()) {
            return null;
        }
        return bundle;
    }

    public final boolean OooO0OO(Matcher matcher, Bundle bundle, Map map) {
        Iterable iterable = this.pathArgs;
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
        int i = 0;
        for (Object next : iterable) {
            int i2 = i + 1;
            if (i >= 0) {
                String str = (String) next;
                String decode = Uri.decode(matcher.group(i2));
                C3515R7N8DF4OVS r7n8df4ovs = (C3515R7N8DF4OVS) map.get(str);
                try {
                    C8255OooO0o0.OooOO0o(decode, "value");
                    OooOO0o(bundle, str, decode, r7n8df4ovs);
                    arrayList.add(Unit.INSTANCE);
                    i = i2;
                } catch (IllegalArgumentException unused) {
                    return false;
                }
            } else {
                OooOO0O.o00oO0O();
                throw null;
            }
        }
        return true;
    }

    public final boolean OooO0Oo(Uri uri, Bundle bundle, Map map) {
        Object obj;
        boolean z;
        String query;
        Map map2 = map;
        for (Map.Entry entry : ((Map) this.queryArgsMap$delegate.getValue()).entrySet()) {
            C3490OooO0Oo oooO0Oo = (C3490OooO0Oo) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters((String) entry.getKey());
            if (this.isSingleQueryParamValueOnly && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = C8368OooOo0o.Oooo0o0(query);
            }
            C8255OooO0o0.OooOO0o(queryParameters, "inputParams");
            boolean z2 = false;
            Bundle OooO00o = C8258OooOO0.OooO00o(new Pair[0]);
            for (String str : oooO0Oo.Wja3o2vx62()) {
                C3515R7N8DF4OVS r7n8df4ovs = (C3515R7N8DF4OVS) map2.get(str);
                C3507OooOo0O HISPj7KHQ7 = r7n8df4ovs != null ? r7n8df4ovs.HISPj7KHQ7() : null;
                if ((HISPj7KHQ7 instanceof C3500OooOOOO) && !r7n8df4ovs.Wja3o2vx62()) {
                    HISPj7KHQ7.R7N8DF4OVS(OooO00o, str, ((C3500OooOOOO) HISPj7KHQ7).OyIbF7L6XB());
                }
            }
            for (String str2 : queryParameters) {
                String eyd3OXAZgV = oooO0Oo.eyd3OXAZgV();
                Matcher matcher = eyd3OXAZgV != null ? Pattern.compile(eyd3OXAZgV, 32).matcher(str2) : null;
                if (matcher == null || !matcher.matches()) {
                    return z2;
                }
                Iterable Wja3o2vx62 = oooO0Oo.Wja3o2vx62();
                ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(Wja3o2vx62, 10));
                Iterator it2 = Wja3o2vx62.iterator();
                int i = z2;
                while (true) {
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        int i2 = i + 1;
                        if (i >= 0) {
                            String str3 = (String) next;
                            String group = matcher.group(i2);
                            if (group == null) {
                                group = "";
                            }
                            C3515R7N8DF4OVS r7n8df4ovs2 = (C3515R7N8DF4OVS) map2.get(str3);
                            try {
                                if (!OooO00o.containsKey(str3)) {
                                    OooOO0o(OooO00o, str3, group, r7n8df4ovs2);
                                    obj = Unit.INSTANCE;
                                } else {
                                    if (!OooO00o.containsKey(str3)) {
                                        z = true;
                                    } else {
                                        if (r7n8df4ovs2 != null) {
                                            C3507OooOo0O HISPj7KHQ72 = r7n8df4ovs2.HISPj7KHQ7();
                                            Object HISPj7KHQ73 = HISPj7KHQ72.HISPj7KHQ7(OooO00o, str3);
                                            C8255OooO0o0.OooOOO0(str3, "key");
                                            if (OooO00o.containsKey(str3)) {
                                                HISPj7KHQ72.R7N8DF4OVS(OooO00o, str3, HISPj7KHQ72.DxDJysLV5r(HISPj7KHQ73, group));
                                            } else {
                                                throw new IllegalArgumentException("There is no previous value in this bundle.");
                                            }
                                        }
                                        z = false;
                                    }
                                    obj = Boolean.valueOf(z);
                                }
                            } catch (IllegalArgumentException unused) {
                                obj = Unit.INSTANCE;
                            }
                            arrayList.add(obj);
                            i = i2;
                            z2 = false;
                        } else {
                            OooOO0O.o00oO0O();
                            throw null;
                        }
                    }
                }
            }
            bundle.putAll(OooO00o);
        }
        return true;
    }

    public final int OooO0o(String str) {
        if (this.mimeType != null) {
            Pattern pattern = (Pattern) this.mimeTypePattern$delegate.getValue();
            C8255OooO0o0.OooOO0(pattern);
            if (pattern.matcher(str).matches()) {
                return new C3489OooO0OO(this.mimeType).compareTo(new C3489OooO0OO(str));
            }
        }
        return -1;
    }

    public final String OooO0o0() {
        return this.mimeType;
    }

    public final Pattern OooO0oO() {
        return (Pattern) this.pathPattern$delegate.getValue();
    }

    public final String OooO0oo() {
        return this.uriPattern;
    }

    public final boolean OooOO0() {
        return ((Boolean) this.isParameterizedQuery$delegate.getValue()).booleanValue();
    }

    public final boolean OooOO0O(C3491OooO0o oooO0o) {
        boolean z;
        boolean z2;
        Uri eyd3OXAZgV = oooO0o.eyd3OXAZgV();
        if (OooO0oO() == null) {
            z = true;
        } else if (eyd3OXAZgV == null) {
            z = false;
        } else {
            Pattern OooO0oO = OooO0oO();
            C8255OooO0o0.OooOO0(OooO0oO);
            z = OooO0oO.matcher(eyd3OXAZgV.toString()).matches();
        }
        if (!z) {
            return false;
        }
        String HISPj7KHQ7 = oooO0o.HISPj7KHQ7();
        String str = this.action;
        if (!(str == null ? true : HISPj7KHQ7 == null ? false : str.equals(HISPj7KHQ7))) {
            return false;
        }
        String Wja3o2vx62 = oooO0o.Wja3o2vx62();
        if (this.mimeType == null) {
            z2 = true;
        } else if (Wja3o2vx62 == null) {
            z2 = false;
        } else {
            Pattern pattern = (Pattern) this.mimeTypePattern$delegate.getValue();
            C8255OooO0o0.OooOO0(pattern);
            z2 = pattern.matcher(Wja3o2vx62).matches();
        }
        return z2;
    }

    public final String OyIbF7L6XB() {
        return this.action;
    }

    public final int SJowARcXwM(Uri uri) {
        if (uri == null || this.uriPattern == null) {
            return 0;
        }
        List<String> pathSegments = uri.getPathSegments();
        Iterable pathSegments2 = Uri.parse(this.uriPattern).getPathSegments();
        C8255OooO0o0.OooOO0o(pathSegments, "requestedPathSegments");
        C8255OooO0o0.OooOO0o(pathSegments2, "uriPathSegments");
        Iterable iterable = pathSegments2;
        Set o000O000 = oOOO0O0O.oO0oO0.OooOO0.o000O000(pathSegments);
        Collection collection = o000O000;
        if (!(iterable instanceof Collection)) {
            iterable = oOOO0O0O.oO0oO0.OooOO0.o0000oo0(iterable);
        }
        collection.retainAll((Collection) iterable);
        return o000O000.size();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        return C8255OooO0o0.OooO0o(this.uriPattern, r7n8df4ovs.uriPattern) && C8255OooO0o0.OooO0o(this.action, r7n8df4ovs.action) && C8255OooO0o0.OooO0o(this.mimeType, r7n8df4ovs.mimeType);
    }

    public final int hashCode() {
        String str = this.uriPattern;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.action;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.mimeType;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }
}
