package com.ping.comed.collect;

public enum SortedLists$KeyAbsentBehavior {
    NEXT_LOWER {
        public int resultIndex(int i) {
            return i - 1;
        }
    },
    NEXT_HIGHER {
        public int resultIndex(int i) {
            return i;
        }
    },
    INVERTED_INSERTION_INDEX {
        public int resultIndex(int i) {
            return i;
        }
    };

    public abstract int resultIndex(int i);
}
