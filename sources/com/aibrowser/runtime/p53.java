package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class p53 {
    public static final p53 k;
    public static final p53 l;
    public static final /* synthetic */ p53[] m;

    static {
        p53 p53Var = new p53("Ltr", 0);
        k = p53Var;
        p53 p53Var2 = new p53("Rtl", 1);
        l = p53Var2;
        m = new p53[]{p53Var, p53Var2};
    }

    public static p53 valueOf(String str) {
        return (p53) Enum.valueOf(p53.class, str);
    }

    public static p53[] values() {
        return (p53[]) m.clone();
    }
}
