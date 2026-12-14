package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ga6 {
    public static final ga6 k;
    public static final ga6 l;
    public static final ga6 m;
    public static final /* synthetic */ ga6[] n;

    static {
        ga6 ga6Var = new ga6("None", 0);
        k = ga6Var;
        ga6 ga6Var2 = new ga6("Touch", 1);
        l = ga6Var2;
        ga6 ga6Var3 = new ga6("Mouse", 2);
        m = ga6Var3;
        n = new ga6[]{ga6Var, ga6Var2, ga6Var3};
    }

    public static ga6 valueOf(String str) {
        return (ga6) Enum.valueOf(ga6.class, str);
    }

    public static ga6[] values() {
        return (ga6[]) n.clone();
    }
}
