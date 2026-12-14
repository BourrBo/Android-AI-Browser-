package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ei6 {
    public static final ei6 k;
    public static final ei6 l;
    public static final ei6 m;
    public static final ei6 n;
    public static final /* synthetic */ ei6[] o;

    static {
        ei6 ei6Var = new ei6("SUCCESSFUL", 0);
        k = ei6Var;
        ei6 ei6Var2 = new ei6("REREGISTER", 1);
        l = ei6Var2;
        ei6 ei6Var3 = new ei6("CANCELLED", 2);
        m = ei6Var3;
        ei6 ei6Var4 = new ei6("ALREADY_SELECTED", 3);
        n = ei6Var4;
        o = new ei6[]{ei6Var, ei6Var2, ei6Var3, ei6Var4};
    }

    public static ei6 valueOf(String str) {
        return (ei6) Enum.valueOf(ei6.class, str);
    }

    public static ei6[] values() {
        return (ei6[]) o.clone();
    }
}
