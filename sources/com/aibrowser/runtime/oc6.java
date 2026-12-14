package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class oc6 {
    public static final oc6 k;
    public static final /* synthetic */ oc6[] l;

    /* JADX INFO: Fake field, exist only in values array */
    oc6 EF0;

    static {
        oc6 oc6Var = new oc6("Shown", 0);
        oc6 oc6Var2 = new oc6(sb4.d0, 1);
        k = oc6Var2;
        l = new oc6[]{oc6Var, oc6Var2};
    }

    public static oc6 valueOf(String str) {
        return (oc6) Enum.valueOf(oc6.class, str);
    }

    public static oc6[] values() {
        return (oc6[]) l.clone();
    }
}
