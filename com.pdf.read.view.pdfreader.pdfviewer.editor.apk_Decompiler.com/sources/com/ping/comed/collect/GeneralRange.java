package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class GeneralRange<T> implements Serializable {
    private final Comparator<? super T> comparator;
    private final boolean hasLowerBound;
    private final boolean hasUpperBound;
    private final BoundType lowerBoundType;
    private final T lowerEndpoint;
    private transient GeneralRange<T> reverse;
    private final BoundType upperBoundType;
    private final T upperEndpoint;

    private GeneralRange(Comparator<? super T> comparator2, boolean z, T t, BoundType boundType, boolean z2, T t2, BoundType boundType2) {
        comparator2.getClass();
        this.comparator = comparator2;
        this.hasLowerBound = z;
        this.hasUpperBound = z2;
        this.lowerEndpoint = t;
        boundType.getClass();
        this.lowerBoundType = boundType;
        this.upperEndpoint = t2;
        boundType2.getClass();
        this.upperBoundType = boundType2;
        if (z) {
            comparator2.compare(t, t);
        }
        if (z2) {
            comparator2.compare(t2, t2);
        }
        if (z && z2) {
            int compare = comparator2.compare(t, t2);
            boolean z3 = true;
            C6887OooO0oo.OooOO0O(compare <= 0, "lowerEndpoint (%s) > upperEndpoint (%s)", t, t2);
            if (compare == 0) {
                BoundType boundType3 = BoundType.OPEN;
                C6887OooO0oo.OooO((boundType != boundType3) | (boundType2 == boundType3 ? false : z3));
            }
        }
    }

    public static <T> GeneralRange<T> all(Comparator<? super T> comparator2) {
        BoundType boundType = BoundType.OPEN;
        return new GeneralRange(comparator2, false, (Object) null, boundType, false, (Object) null, boundType);
    }

    public static <T> GeneralRange<T> downTo(Comparator<? super T> comparator2, T t, BoundType boundType) {
        return new GeneralRange(comparator2, true, t, boundType, false, (T) null, BoundType.OPEN);
    }

    public static <T extends Comparable> GeneralRange<T> from(Range<T> range) {
        T t = null;
        T lowerEndpoint2 = range.hasLowerBound() ? range.lowerEndpoint() : null;
        BoundType lowerBoundType2 = range.hasLowerBound() ? range.lowerBoundType() : BoundType.OPEN;
        if (range.hasUpperBound()) {
            t = range.upperEndpoint();
        }
        return new GeneralRange(C7003OooooO0.natural(), range.hasLowerBound(), lowerEndpoint2, lowerBoundType2, range.hasUpperBound(), t, range.hasUpperBound() ? range.upperBoundType() : BoundType.OPEN);
    }

    public static <T> GeneralRange<T> range(Comparator<? super T> comparator2, T t, BoundType boundType, T t2, BoundType boundType2) {
        return new GeneralRange(comparator2, true, t, boundType, true, t2, boundType2);
    }

    public static <T> GeneralRange<T> upTo(Comparator<? super T> comparator2, T t, BoundType boundType) {
        return new GeneralRange(comparator2, false, (Object) null, BoundType.OPEN, true, t, boundType);
    }

    public Comparator<? super T> comparator() {
        return this.comparator;
    }

    public boolean contains(T t) {
        return !tooLow(t) && !tooHigh(t);
    }

    public boolean equals(Object obj) {
        if (obj instanceof GeneralRange) {
            GeneralRange generalRange = (GeneralRange) obj;
            return this.comparator.equals(generalRange.comparator) && this.hasLowerBound == generalRange.hasLowerBound && this.hasUpperBound == generalRange.hasUpperBound && getLowerBoundType().equals(generalRange.getLowerBoundType()) && getUpperBoundType().equals(generalRange.getUpperBoundType()) && C9591OooOO0o.OooO0oo(getLowerEndpoint(), generalRange.getLowerEndpoint()) && C9591OooOO0o.OooO0oo(getUpperEndpoint(), generalRange.getUpperEndpoint());
        }
    }

    public BoundType getLowerBoundType() {
        return this.lowerBoundType;
    }

    public T getLowerEndpoint() {
        return this.lowerEndpoint;
    }

    public BoundType getUpperBoundType() {
        return this.upperBoundType;
    }

    public T getUpperEndpoint() {
        return this.upperEndpoint;
    }

    public boolean hasLowerBound() {
        return this.hasLowerBound;
    }

    public boolean hasUpperBound() {
        return this.hasUpperBound;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.comparator, getLowerEndpoint(), getLowerBoundType(), getUpperEndpoint(), getUpperBoundType()});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007b, code lost:
        if (r12.getUpperBoundType() == com.ping.comed.collect.BoundType.OPEN) goto L_0x007d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003f, code lost:
        if (r12.getLowerBoundType() == com.ping.comed.collect.BoundType.OPEN) goto L_0x0041;
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0089 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.ping.comed.collect.GeneralRange<T> intersect(com.ping.comed.collect.GeneralRange<T> r12) {
        /*
            r11 = this;
            r12.getClass()
            java.util.Comparator<? super T> r0 = r11.comparator
            java.util.Comparator<? super T> r1 = r12.comparator
            boolean r0 = r0.equals(r1)
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO(r0)
            boolean r0 = r11.hasLowerBound
            java.lang.Object r1 = r11.getLowerEndpoint()
            com.ping.comed.collect.BoundType r2 = r11.getLowerBoundType()
            boolean r3 = r11.hasLowerBound()
            if (r3 != 0) goto L_0x0021
            boolean r0 = r12.hasLowerBound
            goto L_0x0041
        L_0x0021:
            boolean r3 = r12.hasLowerBound()
            if (r3 == 0) goto L_0x0049
            java.util.Comparator<? super T> r3 = r11.comparator
            java.lang.Object r4 = r11.getLowerEndpoint()
            java.lang.Object r5 = r12.getLowerEndpoint()
            int r3 = r3.compare(r4, r5)
            if (r3 < 0) goto L_0x0041
            if (r3 != 0) goto L_0x0049
            com.ping.comed.collect.BoundType r3 = r12.getLowerBoundType()
            com.ping.comed.collect.BoundType r4 = com.ping.comed.collect.BoundType.OPEN
            if (r3 != r4) goto L_0x0049
        L_0x0041:
            java.lang.Object r1 = r12.getLowerEndpoint()
            com.ping.comed.collect.BoundType r2 = r12.getLowerBoundType()
        L_0x0049:
            r5 = r0
            boolean r0 = r11.hasUpperBound
            java.lang.Object r3 = r11.getUpperEndpoint()
            com.ping.comed.collect.BoundType r4 = r11.getUpperBoundType()
            boolean r6 = r11.hasUpperBound()
            if (r6 != 0) goto L_0x005d
            boolean r0 = r12.hasUpperBound
            goto L_0x007d
        L_0x005d:
            boolean r6 = r12.hasUpperBound()
            if (r6 == 0) goto L_0x0085
            java.util.Comparator<? super T> r6 = r11.comparator
            java.lang.Object r7 = r11.getUpperEndpoint()
            java.lang.Object r8 = r12.getUpperEndpoint()
            int r6 = r6.compare(r7, r8)
            if (r6 > 0) goto L_0x007d
            if (r6 != 0) goto L_0x0085
            com.ping.comed.collect.BoundType r6 = r12.getUpperBoundType()
            com.ping.comed.collect.BoundType r7 = com.ping.comed.collect.BoundType.OPEN
            if (r6 != r7) goto L_0x0085
        L_0x007d:
            java.lang.Object r3 = r12.getUpperEndpoint()
            com.ping.comed.collect.BoundType r4 = r12.getUpperBoundType()
        L_0x0085:
            r8 = r0
            r9 = r3
            if (r5 == 0) goto L_0x00a3
            if (r8 == 0) goto L_0x00a3
            java.util.Comparator<? super T> r12 = r11.comparator
            int r12 = r12.compare(r1, r9)
            if (r12 > 0) goto L_0x009b
            if (r12 != 0) goto L_0x00a3
            com.ping.comed.collect.BoundType r12 = com.ping.comed.collect.BoundType.OPEN
            if (r2 != r12) goto L_0x00a3
            if (r4 != r12) goto L_0x00a3
        L_0x009b:
            com.ping.comed.collect.BoundType r12 = com.ping.comed.collect.BoundType.OPEN
            com.ping.comed.collect.BoundType r0 = com.ping.comed.collect.BoundType.CLOSED
            r7 = r12
            r10 = r0
            r6 = r9
            goto L_0x00a6
        L_0x00a3:
            r6 = r1
            r7 = r2
            r10 = r4
        L_0x00a6:
            com.ping.comed.collect.GeneralRange r12 = new com.ping.comed.collect.GeneralRange
            java.util.Comparator<? super T> r4 = r11.comparator
            r3 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.GeneralRange.intersect(com.ping.comed.collect.GeneralRange):com.ping.comed.collect.GeneralRange");
    }

    public boolean isEmpty() {
        return (hasUpperBound() && tooLow(getUpperEndpoint())) || (hasLowerBound() && tooHigh(getLowerEndpoint()));
    }

    public GeneralRange<T> reverse() {
        GeneralRange<T> generalRange = this.reverse;
        if (generalRange != null) {
            return generalRange;
        }
        GeneralRange generalRange2 = new GeneralRange(C7003OooooO0.from(this.comparator).reverse(), this.hasUpperBound, getUpperEndpoint(), getUpperBoundType(), this.hasLowerBound, getLowerEndpoint(), getLowerBoundType());
        generalRange2.reverse = this;
        this.reverse = generalRange2;
        return generalRange2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.comparator);
        sb.append(":");
        BoundType boundType = this.lowerBoundType;
        BoundType boundType2 = BoundType.CLOSED;
        sb.append(boundType == boundType2 ? '[' : '(');
        sb.append(this.hasLowerBound ? this.lowerEndpoint : "-∞");
        sb.append(',');
        sb.append(this.hasUpperBound ? this.upperEndpoint : "∞");
        sb.append(this.upperBoundType == boundType2 ? ']' : ')');
        return sb.toString();
    }

    public boolean tooHigh(T t) {
        boolean z = false;
        if (!hasUpperBound()) {
            return false;
        }
        int compare = this.comparator.compare(t, getUpperEndpoint());
        boolean z2 = compare > 0;
        boolean z3 = compare == 0;
        if (getUpperBoundType() == BoundType.OPEN) {
            z = true;
        }
        return (z3 & z) | z2;
    }

    public boolean tooLow(T t) {
        boolean z = false;
        if (!hasLowerBound()) {
            return false;
        }
        int compare = this.comparator.compare(t, getLowerEndpoint());
        boolean z2 = compare < 0;
        boolean z3 = compare == 0;
        if (getLowerBoundType() == BoundType.OPEN) {
            z = true;
        }
        return (z3 & z) | z2;
    }
}
