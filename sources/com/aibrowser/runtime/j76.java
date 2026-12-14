package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j76 {
    public static final j76 k;
    public static final j76 l;
    public static final j76 m;
    public static final /* synthetic */ j76[] n;

    static {
        j76 j76Var = new j76("Insert", 0);
        k = j76Var;
        j76 j76Var2 = new j76("Delete", 1);
        l = j76Var2;
        j76 j76Var3 = new j76("Replace", 2);
        m = j76Var3;
        n = new j76[]{j76Var, j76Var2, j76Var3};
    }

    public static j76 valueOf(String str) {
        return (j76) Enum.valueOf(j76.class, str);
    }

    public static j76[] values() {
        return (j76[]) n.clone();
    }
}
