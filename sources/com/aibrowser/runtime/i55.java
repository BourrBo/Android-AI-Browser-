package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i55 {
    public static final i55 k;
    public static final i55 l;
    public static final /* synthetic */ i55[] m;

    static {
        i55 i55Var = new i55("Ltr", 0);
        k = i55Var;
        i55 i55Var2 = new i55("Rtl", 1);
        l = i55Var2;
        m = new i55[]{i55Var, i55Var2};
    }

    public static i55 valueOf(String str) {
        return (i55) Enum.valueOf(i55.class, str);
    }

    public static i55[] values() {
        return (i55[]) m.clone();
    }
}
