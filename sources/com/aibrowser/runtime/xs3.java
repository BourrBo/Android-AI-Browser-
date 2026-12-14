package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xs3 {
    public static final xs3 k;
    public static final xs3 l;
    public static final /* synthetic */ xs3[] m;

    static {
        xs3 xs3Var = new xs3("READ_ONLY", 0);
        k = xs3Var;
        xs3 xs3Var2 = new xs3("MUTABLE", 1);
        l = xs3Var2;
        m = new xs3[]{xs3Var, xs3Var2};
    }

    public static xs3 valueOf(String str) {
        return (xs3) Enum.valueOf(xs3.class, str);
    }

    public static xs3[] values() {
        return (xs3[]) m.clone();
    }
}
