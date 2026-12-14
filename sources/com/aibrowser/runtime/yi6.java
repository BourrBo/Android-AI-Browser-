package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yi6 {
    public static final yi6 k;
    public static final yi6 l;
    public static final yi6 m;
    public static final /* synthetic */ yi6[] n;

    static {
        yi6 yi6Var = new yi6("FLEXIBLE_LOWER", 0);
        k = yi6Var;
        yi6 yi6Var2 = new yi6("FLEXIBLE_UPPER", 1);
        l = yi6Var2;
        yi6 yi6Var3 = new yi6("INFLEXIBLE", 2);
        m = yi6Var3;
        n = new yi6[]{yi6Var, yi6Var2, yi6Var3};
    }

    public static yi6 valueOf(String str) {
        return (yi6) Enum.valueOf(yi6.class, str);
    }

    public static yi6[] values() {
        return (yi6[]) n.clone();
    }
}
