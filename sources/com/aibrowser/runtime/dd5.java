package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dd5 {
    public static final dd5 k;
    public static final dd5 l;
    public static final /* synthetic */ dd5[] m;

    static {
        dd5 dd5Var = new dd5("FILL", 0);
        k = dd5Var;
        dd5 dd5Var2 = new dd5("FIT", 1);
        l = dd5Var2;
        m = new dd5[]{dd5Var, dd5Var2};
    }

    public static dd5 valueOf(String str) {
        return (dd5) Enum.valueOf(dd5.class, str);
    }

    public static dd5[] values() {
        return (dd5[]) m.clone();
    }
}
