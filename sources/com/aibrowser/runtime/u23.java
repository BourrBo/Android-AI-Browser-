package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u23 {
    public static final u23 k;
    public static final u23 l;
    public static final u23 m;
    public static final /* synthetic */ u23[] n;

    static {
        u23 u23Var = new u23("WARNING", 0);
        k = u23Var;
        u23 u23Var2 = new u23("ERROR", 1);
        l = u23Var2;
        u23 u23Var3 = new u23("HIDDEN", 2);
        m = u23Var3;
        n = new u23[]{u23Var, u23Var2, u23Var3};
    }

    public static u23 valueOf(String str) {
        return (u23) Enum.valueOf(u23.class, str);
    }

    public static u23[] values() {
        return (u23[]) n.clone();
    }
}
