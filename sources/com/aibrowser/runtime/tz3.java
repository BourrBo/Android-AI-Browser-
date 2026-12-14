package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tz3 {
    public static final tz3 k;
    public static final tz3 l;
    public static final /* synthetic */ tz3[] m;

    static {
        tz3 tz3Var = new tz3("Min", 0);
        k = tz3Var;
        tz3 tz3Var2 = new tz3("Max", 1);
        l = tz3Var2;
        m = new tz3[]{tz3Var, tz3Var2};
    }

    public static tz3 valueOf(String str) {
        return (tz3) Enum.valueOf(tz3.class, str);
    }

    public static tz3[] values() {
        return (tz3[]) m.clone();
    }
}
