package org.junit.internal;

enum Throwables$State {
    PROCESSING_OTHER_CODE {
        public Throwables$State processLine(String str) {
            return HISPj7KHQ7.HISPj7KHQ7(str) ? Throwables$State.PROCESSING_TEST_FRAMEWORK_CODE : this;
        }
    },
    PROCESSING_TEST_FRAMEWORK_CODE {
        public Throwables$State processLine(String str) {
            return HISPj7KHQ7.Wja3o2vx62(str) ? Throwables$State.PROCESSING_REFLECTION_CODE : HISPj7KHQ7.HISPj7KHQ7(str) ? this : Throwables$State.PROCESSING_OTHER_CODE;
        }
    },
    PROCESSING_REFLECTION_CODE {
        public Throwables$State processLine(String str) {
            return HISPj7KHQ7.Wja3o2vx62(str) ? this : HISPj7KHQ7.HISPj7KHQ7(str) ? Throwables$State.PROCESSING_TEST_FRAMEWORK_CODE : Throwables$State.DONE;
        }
    },
    DONE {
        public Throwables$State processLine(String str) {
            return this;
        }
    };

    public abstract Throwables$State processLine(String str);

    public final Throwables$State processStackTraceElement(StackTraceElement stackTraceElement) {
        return processLine(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + "()");
    }
}
