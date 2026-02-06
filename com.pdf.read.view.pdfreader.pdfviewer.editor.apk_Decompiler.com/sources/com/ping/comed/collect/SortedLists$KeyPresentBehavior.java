package com.ping.comed.collect;

import java.util.Comparator;
import java.util.List;

public enum SortedLists$KeyPresentBehavior {
    ANY_PRESENT {
        public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i) {
            return i;
        }
    },
    LAST_PRESENT {
        public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i) {
            int size = list.size() - 1;
            while (i < size) {
                int i2 = ((i + size) + 1) >>> 1;
                if (comparator.compare(list.get(i2), e) > 0) {
                    size = i2 - 1;
                } else {
                    i = i2;
                }
            }
            return i;
        }
    },
    FIRST_PRESENT {
        public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i) {
            int i2 = 0;
            while (i2 < i) {
                int i3 = (i2 + i) >>> 1;
                if (comparator.compare(list.get(i3), e) < 0) {
                    i2 = i3 + 1;
                } else {
                    i = i3;
                }
            }
            return i2;
        }
    },
    FIRST_AFTER {
        public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i) {
            return SortedLists$KeyPresentBehavior.LAST_PRESENT.resultIndex(comparator, e, list, i) + 1;
        }
    },
    LAST_BEFORE {
        public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i) {
            return SortedLists$KeyPresentBehavior.FIRST_PRESENT.resultIndex(comparator, e, list, i) - 1;
        }
    };

    public abstract <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i);
}
