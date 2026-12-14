package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pr5 {
    public static final pr5 k;
    public static final pr5 l;
    public static final pr5 m;
    public static final /* synthetic */ pr5[] n;

    static {
        pr5 pr5Var = new pr5("FUNCTION", 0);
        k = pr5Var;
        pr5 pr5Var2 = new pr5("PROPERTY", 1);
        l = pr5Var2;
        pr5 pr5Var3 = new pr5("FIELD_IN_JAVA_CLASS", 2);
        m = pr5Var3;
        n = new pr5[]{pr5Var, pr5Var2, pr5Var3};
    }

    public static pr5 valueOf(String str) {
        return (pr5) Enum.valueOf(pr5.class, str);
    }

    public static pr5[] values() {
        return (pr5[]) n.clone();
    }
}
