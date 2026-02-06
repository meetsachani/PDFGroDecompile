package com.bytedance.sdk.component.Da;

public class eV {
    private static nO Is = new nO() {
        public VH createThreadFactory(int i, String str) {
            return new VH(i, str);
        }
    };

    public static void Is(nO nOVar) {
        Is = nOVar;
    }

    public static nO Is() {
        return Is;
    }
}
