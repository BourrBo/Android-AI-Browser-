package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lk1 {
    public static final lk1 k;
    public static final lk1 l;
    public static final lk1 m;
    public static final lk1 n;
    public static final lk1 o;
    public static final /* synthetic */ lk1[] p;

    static {
        lk1 lk1Var = new lk1("PENDING", 0);
        k = lk1Var;
        lk1 lk1Var2 = new lk1("RUNNING", 1);
        l = lk1Var2;
        lk1 lk1Var3 = new lk1("PAUSED", 2);
        m = lk1Var3;
        lk1 lk1Var4 = new lk1("SUCCESSFUL", 3);
        n = lk1Var4;
        lk1 lk1Var5 = new lk1("FAILED", 4);
        o = lk1Var5;
        p = new lk1[]{lk1Var, lk1Var2, lk1Var3, lk1Var4, lk1Var5};
    }

    public static lk1 valueOf(String str) {
        return (lk1) Enum.valueOf(lk1.class, str);
    }

    public static lk1[] values() {
        return (lk1[]) p.clone();
    }
}
