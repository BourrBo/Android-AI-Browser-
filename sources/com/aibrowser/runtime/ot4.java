package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ot4 {
    public static final ot4 k;
    public static final ot4 l;
    public static final ot4 m;
    public static final /* synthetic */ ot4[] n;

    static {
        ot4 ot4Var = new ot4("DEFAULT", 0);
        k = ot4Var;
        ot4 ot4Var2 = new ot4("VERY_LOW", 1);
        l = ot4Var2;
        ot4 ot4Var3 = new ot4("HIGHEST", 2);
        m = ot4Var3;
        n = new ot4[]{ot4Var, ot4Var2, ot4Var3};
    }

    public static ot4 valueOf(String str) {
        return (ot4) Enum.valueOf(ot4.class, str);
    }

    public static ot4[] values() {
        return (ot4[]) n.clone();
    }
}
