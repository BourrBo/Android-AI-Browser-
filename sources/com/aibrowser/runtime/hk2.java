package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hk2 {
    public static final hk2 k;
    public static final hk2 l;
    public static final hk2 m;
    public static final hk2 n;
    public static final /* synthetic */ hk2[] o;

    static {
        hk2 hk2Var = new hk2("Untransformed", 0);
        k = hk2Var;
        hk2 hk2Var2 = new hk2("Insertion", 1);
        l = hk2Var2;
        hk2 hk2Var3 = new hk2("Replacement", 2);
        m = hk2Var3;
        hk2 hk2Var4 = new hk2("Deletion", 3);
        n = hk2Var4;
        o = new hk2[]{hk2Var, hk2Var2, hk2Var3, hk2Var4};
    }

    public static hk2 valueOf(String str) {
        return (hk2) Enum.valueOf(hk2.class, str);
    }

    public static hk2[] values() {
        return (hk2[]) o.clone();
    }
}
