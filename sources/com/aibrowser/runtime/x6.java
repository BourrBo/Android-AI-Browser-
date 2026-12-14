package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x6 {
    public static final x6 k;
    public static final x6 l;
    public static final /* synthetic */ x6[] m;

    static {
        x6 x6Var = new x6("USERNAME", 0);
        k = x6Var;
        x6 x6Var2 = new x6("PASSWORD", 1);
        l = x6Var2;
        m = new x6[]{x6Var, x6Var2};
    }

    public static x6 valueOf(String str) {
        return (x6) Enum.valueOf(x6.class, str);
    }

    public static x6[] values() {
        return (x6[]) m.clone();
    }
}
