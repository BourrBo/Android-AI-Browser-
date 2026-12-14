package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qu3 {
    public static final qu3 k;
    public static final qu3 l;
    public static final qu3 m;
    public static final /* synthetic */ qu3[] n;

    static {
        qu3 qu3Var = new qu3("Default", 0);
        k = qu3Var;
        qu3 qu3Var2 = new qu3("UserInput", 1);
        l = qu3Var2;
        qu3 qu3Var3 = new qu3("PreventUserInput", 2);
        m = qu3Var3;
        n = new qu3[]{qu3Var, qu3Var2, qu3Var3};
    }

    public static qu3 valueOf(String str) {
        return (qu3) Enum.valueOf(qu3.class, str);
    }

    public static qu3[] values() {
        return (qu3[]) n.clone();
    }
}
