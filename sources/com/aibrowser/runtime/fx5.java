package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fx5 {
    public static final fx5 k;
    public static final fx5 l;
    public static final fx5 m;
    public static final /* synthetic */ fx5[] n;

    static {
        fx5 fx5Var = new fx5("ONE_COLLECTION_PARAMETER", 0);
        k = fx5Var;
        fx5 fx5Var2 = new fx5("OBJECT_PARAMETER_NON_GENERIC", 1);
        l = fx5Var2;
        fx5 fx5Var3 = new fx5("OBJECT_PARAMETER_GENERIC", 2);
        m = fx5Var3;
        n = new fx5[]{fx5Var, fx5Var2, fx5Var3};
    }

    public static fx5 valueOf(String str) {
        return (fx5) Enum.valueOf(fx5.class, str);
    }

    public static fx5[] values() {
        return (fx5[]) n.clone();
    }
}
