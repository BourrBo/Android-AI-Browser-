package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class e31 {
    public static final e31 k;
    public static final e31 l;
    public static final e31 m;
    public static final /* synthetic */ e31[] n;

    static {
        e31 e31Var = new e31("COROUTINE_SUSPENDED", 0);
        k = e31Var;
        e31 e31Var2 = new e31("UNDECIDED", 1);
        l = e31Var2;
        e31 e31Var3 = new e31("RESUMED", 2);
        m = e31Var3;
        n = new e31[]{e31Var, e31Var2, e31Var3};
    }

    public static e31 valueOf(String str) {
        return (e31) Enum.valueOf(e31.class, str);
    }

    public static e31[] values() {
        return (e31[]) n.clone();
    }
}
