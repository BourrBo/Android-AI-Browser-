package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ng3 {
    public static final ng3 k;
    public static final ng3 l;
    public static final ng3 m;
    public static final /* synthetic */ ng3[] n;

    static {
        ng3 ng3Var = new ng3("REFRESH", 0);
        k = ng3Var;
        ng3 ng3Var2 = new ng3("PREPEND", 1);
        l = ng3Var2;
        ng3 ng3Var3 = new ng3("APPEND", 2);
        m = ng3Var3;
        n = new ng3[]{ng3Var, ng3Var2, ng3Var3};
    }

    public static ng3 valueOf(String str) {
        return (ng3) Enum.valueOf(ng3.class, str);
    }

    public static ng3[] values() {
        return (ng3[]) n.clone();
    }
}
