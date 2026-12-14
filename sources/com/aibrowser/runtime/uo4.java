package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class uo4 {
    public static final uo4 k;
    public static final uo4 l;
    public static final uo4 m;
    public static final /* synthetic */ uo4[] n;

    static {
        uo4 uo4Var = new uo4("Initial", 0);
        k = uo4Var;
        uo4 uo4Var2 = new uo4("Main", 1);
        l = uo4Var2;
        uo4 uo4Var3 = new uo4("Final", 2);
        m = uo4Var3;
        n = new uo4[]{uo4Var, uo4Var2, uo4Var3};
    }

    public static uo4 valueOf(String str) {
        return (uo4) Enum.valueOf(uo4.class, str);
    }

    public static uo4[] values() {
        return (uo4[]) n.clone();
    }
}
