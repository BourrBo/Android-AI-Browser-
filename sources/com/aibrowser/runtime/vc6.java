package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class vc6 {
    public static final vc6 k;
    public static final vc6 l;
    public static final vc6 m;
    public static final /* synthetic */ vc6[] n;

    static {
        vc6 vc6Var = new vc6("SYSTEM", 0);
        k = vc6Var;
        vc6 vc6Var2 = new vc6("LIGHT", 1);
        l = vc6Var2;
        vc6 vc6Var3 = new vc6("DARK", 2);
        m = vc6Var3;
        n = new vc6[]{vc6Var, vc6Var2, vc6Var3};
    }

    public static vc6 valueOf(String str) {
        return (vc6) Enum.valueOf(vc6.class, str);
    }

    public static vc6[] values() {
        return (vc6[]) n.clone();
    }
}
