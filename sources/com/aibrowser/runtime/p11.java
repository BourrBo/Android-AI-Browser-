package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@tn5
public final class p11 {
    public static final o11 Companion;
    public static final b73 k;
    public static final p11 l;
    public static final p11 m;
    public static final p11 n;
    public static final /* synthetic */ p11[] o;
    public static final /* synthetic */ wt1 p;

    static {
        p11 p11Var = new p11("ALLOW_ALL", 0);
        l = p11Var;
        p11 p11Var2 = new p11("BLOCK_THIRD_PARTY", 1);
        m = p11Var2;
        p11 p11Var3 = new p11("BLOCK_ALL", 2);
        n = p11Var3;
        p11[] p11VarArr = {p11Var, p11Var2, p11Var3};
        o = p11VarArr;
        p = new wt1(p11VarArr);
        Companion = new o11();
        k = hw2.t(fc3.k, new xx0((byte) 12));
    }

    public static p11 valueOf(String str) {
        return (p11) Enum.valueOf(p11.class, str);
    }

    public static p11[] values() {
        return (p11[]) o.clone();
    }
}
