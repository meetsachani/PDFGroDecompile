package oOOO0O0O.o00OoOO0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.SetBuilder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public final class OooOOO {
    private final OooO0o observer;
    private final Set<String> singleTableSet;
    private final int[] tableIds;
    private final String[] tableNames;

    public OooOOO(OooO0o oooO0o, int[] iArr, String[] strArr) {
        C8255OooO0o0.OooOOO0(oooO0o, "observer");
        C8255OooO0o0.OooOOO0(iArr, "tableIds");
        C8255OooO0o0.OooOOO0(strArr, "tableNames");
        this.observer = oooO0o;
        this.tableIds = iArr;
        this.tableNames = strArr;
        if (iArr.length == strArr.length) {
            this.singleTableSet = (strArr.length == 0) ^ true ? Wja3o2vx62.OoooO0O(strArr[0]) : EmptySet.INSTANCE;
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final void DxDJysLV5r(Set set) {
        Set set2;
        C8255OooO0o0.OooOOO0(set, "invalidatedTablesNames");
        int length = this.tableNames.length;
        if (length == 0) {
            set2 = EmptySet.INSTANCE;
        } else if (length != 1) {
            SetBuilder setBuilder = new SetBuilder();
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                String[] strArr = this.tableNames;
                int length2 = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length2) {
                        break;
                    }
                    String str2 = strArr[i];
                    if (C8337OooOOo0.o00Oo0(str2, str, true)) {
                        setBuilder.add(str2);
                        break;
                    }
                    i++;
                }
            }
            set2 = setBuilder.build();
        } else {
            Iterable iterable = set;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it3 = iterable.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (C8337OooOOo0.o00Oo0((String) it3.next(), this.tableNames[0], true)) {
                            set2 = this.singleTableSet;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            set2 = EmptySet.INSTANCE;
        }
        if (!set2.isEmpty()) {
            this.observer.Wja3o2vx62(set2);
        }
    }

    public final OooO0o HISPj7KHQ7() {
        return this.observer;
    }

    public final int[] Wja3o2vx62() {
        return this.tableIds;
    }

    public final void eyd3OXAZgV(Set set) {
        Set set2;
        C8255OooO0o0.OooOOO0(set, "invalidatedTablesIds");
        int[] iArr = this.tableIds;
        int length = iArr.length;
        if (length != 0) {
            int i = 0;
            if (length != 1) {
                SetBuilder setBuilder = new SetBuilder();
                int[] iArr2 = this.tableIds;
                int length2 = iArr2.length;
                int i2 = 0;
                while (i < length2) {
                    int i3 = i2 + 1;
                    if (set.contains(Integer.valueOf(iArr2[i]))) {
                        setBuilder.add(this.tableNames[i2]);
                    }
                    i++;
                    i2 = i3;
                }
                set2 = setBuilder.build();
            } else {
                set2 = set.contains(Integer.valueOf(iArr[0])) ? this.singleTableSet : EmptySet.INSTANCE;
            }
        } else {
            set2 = EmptySet.INSTANCE;
        }
        if (!set2.isEmpty()) {
            this.observer.Wja3o2vx62(set2);
        }
    }
}
