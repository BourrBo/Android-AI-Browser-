package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hg4 {
    public static final hg4 k;
    public static final hg4 l;
    public static final hg4 m;
    public static final hg4 n;
    public static final /* synthetic */ hg4[] o;

    static {
        hg4 hg4Var = new hg4("SECURE", 0);
        k = hg4Var;
        hg4 hg4Var2 = new hg4("INSECURE", 1);
        l = hg4Var2;
        hg4 hg4Var3 = new hg4("LOCAL", 2);
        m = hg4Var3;
        hg4 hg4Var4 = new hg4("UNKNOWN", 3);
        n = hg4Var4;
        o = new hg4[]{hg4Var, hg4Var2, hg4Var3, hg4Var4};
    }

    public static hg4 valueOf(String str) {
        return (hg4) Enum.valueOf(hg4.class, str);
    }

    public static hg4[] values() {
        return (hg4[]) o.clone();
    }
}
