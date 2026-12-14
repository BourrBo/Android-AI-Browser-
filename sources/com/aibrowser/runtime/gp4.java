package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gp4 {
    public static final gp4 k;
    public static final gp4 l;
    public static final gp4 m;
    public static final /* synthetic */ gp4[] n;

    static {
        gp4 gp4Var = new gp4("Unknown", 0);
        k = gp4Var;
        gp4 gp4Var2 = new gp4("Dispatching", 1);
        l = gp4Var2;
        gp4 gp4Var3 = new gp4("NotDispatching", 2);
        m = gp4Var3;
        n = new gp4[]{gp4Var, gp4Var2, gp4Var3};
    }

    public static gp4 valueOf(String str) {
        return (gp4) Enum.valueOf(gp4.class, str);
    }

    public static gp4[] values() {
        return (gp4[]) n.clone();
    }
}
