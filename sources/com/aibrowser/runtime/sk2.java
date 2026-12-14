package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sk2 {
    public static final sk2 k;
    public static final sk2 l;
    public static final sk2 m;
    public static final /* synthetic */ sk2[] n;

    static {
        sk2 sk2Var = new sk2("Yes", 0);
        k = sk2Var;
        sk2 sk2Var2 = new sk2("No", 1);
        l = sk2Var2;
        sk2 sk2Var3 = new sk2("NotInitialized", 2);
        m = sk2Var3;
        n = new sk2[]{sk2Var, sk2Var2, sk2Var3};
    }

    public static sk2 valueOf(String str) {
        return (sk2) Enum.valueOf(sk2.class, str);
    }

    public static sk2[] values() {
        return (sk2[]) n.clone();
    }
}
