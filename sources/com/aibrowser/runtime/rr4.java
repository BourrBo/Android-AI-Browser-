package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rr4 {
    public static final rr4 k;
    public static final rr4 l;
    public static final /* synthetic */ rr4[] m;

    static {
        rr4 rr4Var = new rr4("EXACT", 0);
        k = rr4Var;
        rr4 rr4Var2 = new rr4("INEXACT", 1);
        l = rr4Var2;
        m = new rr4[]{rr4Var, rr4Var2};
    }

    public static rr4 valueOf(String str) {
        return (rr4) Enum.valueOf(rr4.class, str);
    }

    public static rr4[] values() {
        return (rr4[]) m.clone();
    }
}
