package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jl5 {
    public static final jl5 k;
    public static final jl5 l;
    public static final jl5 m;
    public static final /* synthetic */ jl5[] n;

    static {
        jl5 jl5Var = new jl5("Left", 0);
        k = jl5Var;
        jl5 jl5Var2 = new jl5(sb4.t0, 1);
        l = jl5Var2;
        jl5 jl5Var3 = new jl5("Right", 2);
        m = jl5Var3;
        n = new jl5[]{jl5Var, jl5Var2, jl5Var3};
    }

    public static jl5 valueOf(String str) {
        return (jl5) Enum.valueOf(jl5.class, str);
    }

    public static jl5[] values() {
        return (jl5[]) n.clone();
    }
}
