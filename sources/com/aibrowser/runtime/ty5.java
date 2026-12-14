package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ty5 {
    public static final ty5 k;
    public static final ty5 l;
    public static final ty5 m;
    public static final /* synthetic */ ty5[] n;

    static {
        ty5 ty5Var = new ty5("BEGINNING", 0);
        k = ty5Var;
        ty5 ty5Var2 = new ty5("MIDDLE", 1);
        l = ty5Var2;
        ty5 ty5Var3 = new ty5("AFTER_DOT", 2);
        m = ty5Var3;
        n = new ty5[]{ty5Var, ty5Var2, ty5Var3};
    }

    public static ty5 valueOf(String str) {
        return (ty5) Enum.valueOf(ty5.class, str);
    }

    public static ty5[] values() {
        return (ty5[]) n.clone();
    }
}
