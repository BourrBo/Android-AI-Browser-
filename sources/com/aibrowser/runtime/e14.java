package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e14 {
    public static final e14 k;
    public static final e14 l;
    public static final e14 m;
    public static final /* synthetic */ e14[] n;

    static {
        e14 e14Var = new e14("FORCE_FLEXIBILITY", 0);
        k = e14Var;
        e14 e14Var2 = new e14("NULLABLE", 1);
        l = e14Var2;
        e14 e14Var3 = new e14("NOT_NULL", 2);
        m = e14Var3;
        n = new e14[]{e14Var, e14Var2, e14Var3};
    }

    public static e14 valueOf(String str) {
        return (e14) Enum.valueOf(e14.class, str);
    }

    public static e14[] values() {
        return (e14[]) n.clone();
    }
}
