package androidx.test.services.events.internal;

import java.util.AbstractList;

abstract class Throwables {
    private static final String[] REFLECTION_METHOD_NAME_PREFIXES = {"sun.reflect.", "java.lang.reflect.", "jdk.internal.reflect.", "org.junit.rules.RunRules.<init>(", "org.junit.rules.RunRules.applyAll(", "org.junit.runners.BlockJUnit4ClassRunner.withMethodRules(", "junit.framework.TestCase.runBare("};
    private static final String[] TEST_FRAMEWORK_METHOD_NAME_PREFIXES = {"org.junit.runner.", "org.junit.runners.", "org.junit.experimental.runners.", "org.junit.internal.", "junit."};
    private static final String[] TEST_FRAMEWORK_TEST_METHOD_NAME_PREFIXES = {"org.junit.internal.StackTracesTest"};

    /* renamed from: androidx.test.services.events.internal.Throwables$1  reason: invalid class name */
    abstract class AnonymousClass1 extends AbstractList<Object> {
    }

    public enum State {
        PROCESSING_OTHER_CODE {
            public State processLine(String str) {
                return Throwables.HISPj7KHQ7(str) ? State.PROCESSING_TEST_FRAMEWORK_CODE : this;
            }
        },
        PROCESSING_TEST_FRAMEWORK_CODE {
            public State processLine(String str) {
                return Throwables.Wja3o2vx62(str) ? State.PROCESSING_REFLECTION_CODE : Throwables.HISPj7KHQ7(str) ? this : State.PROCESSING_OTHER_CODE;
            }
        },
        PROCESSING_REFLECTION_CODE {
            public State processLine(String str) {
                return Throwables.Wja3o2vx62(str) ? this : Throwables.HISPj7KHQ7(str) ? State.PROCESSING_TEST_FRAMEWORK_CODE : State.DONE;
            }
        },
        DONE {
            public State processLine(String str) {
                return this;
            }
        };

        public abstract State processLine(String str);

        public final State processStackTraceElement(StackTraceElement stackTraceElement) {
            return processLine(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + "()");
        }
    }

    public static boolean HISPj7KHQ7(String str) {
        return eyd3OXAZgV(str, TEST_FRAMEWORK_METHOD_NAME_PREFIXES) && !eyd3OXAZgV(str, TEST_FRAMEWORK_TEST_METHOD_NAME_PREFIXES);
    }

    public static boolean Wja3o2vx62(String str) {
        return eyd3OXAZgV(str, REFLECTION_METHOD_NAME_PREFIXES);
    }

    public static boolean eyd3OXAZgV(String str, String[] strArr) {
        for (String startsWith : strArr) {
            if (str.startsWith(startsWith)) {
                return true;
            }
        }
        return false;
    }
}
