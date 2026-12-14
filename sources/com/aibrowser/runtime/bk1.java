package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bk1 {
    public static final bk1 k;
    public static final bk1 l;
    public static final bk1 m;
    public static final bk1 n;
    public static final /* synthetic */ bk1[] o;

    static {
        bk1 bk1Var = new bk1("Up", 0);
        k = bk1Var;
        bk1 bk1Var2 = new bk1("Drag", 1);
        l = bk1Var2;
        bk1 bk1Var3 = new bk1("Timeout", 2);
        m = bk1Var3;
        bk1 bk1Var4 = new bk1("Cancel", 3);
        n = bk1Var4;
        o = new bk1[]{bk1Var, bk1Var2, bk1Var3, bk1Var4};
    }

    public static bk1 valueOf(String str) {
        return (bk1) Enum.valueOf(bk1.class, str);
    }

    public static bk1[] values() {
        return (bk1[]) o.clone();
    }
}
