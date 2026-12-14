package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class x5 {
    public static final x5 k;
    public static final x5 l;
    public static final x5 m;
    public static final /* synthetic */ x5[] n;

    static {
        x5 x5Var = new x5("COMPACT", 0);
        k = x5Var;
        x5 x5Var2 = new x5("MEDIUM", 1);
        l = x5Var2;
        x5 x5Var3 = new x5("EXPANDED", 2);
        m = x5Var3;
        n = new x5[]{x5Var, x5Var2, x5Var3};
    }

    public static x5 valueOf(String str) {
        return (x5) Enum.valueOf(x5.class, str);
    }

    public static x5[] values() {
        return (x5[]) n.clone();
    }
}
