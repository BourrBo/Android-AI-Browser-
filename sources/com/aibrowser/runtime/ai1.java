package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ai1 {
    public static final ai1 k;
    public static final ai1 l;
    public static final ai1 m;
    public static final /* synthetic */ ai1[] n;

    static {
        ai1 ai1Var = new ai1("Vertical", 0);
        k = ai1Var;
        ai1 ai1Var2 = new ai1("Horizontal", 1);
        l = ai1Var2;
        ai1 ai1Var3 = new ai1(od4.t, 2);
        m = ai1Var3;
        n = new ai1[]{ai1Var, ai1Var2, ai1Var3};
    }

    public static ai1 valueOf(String str) {
        return (ai1) Enum.valueOf(ai1.class, str);
    }

    public static ai1[] values() {
        return (ai1[]) n.clone();
    }
}
