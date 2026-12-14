package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jk6 {
    public static final jk6 k;
    public static final jk6 l;
    public static final /* synthetic */ jk6[] m;

    static {
        jk6 jk6Var = new jk6("SUPERTYPE", 0);
        k = jk6Var;
        jk6 jk6Var2 = new jk6("COMMON", 1);
        l = jk6Var2;
        m = new jk6[]{jk6Var, jk6Var2};
    }

    public static jk6 valueOf(String str) {
        return (jk6) Enum.valueOf(jk6.class, str);
    }

    public static jk6[] values() {
        return (jk6[]) m.clone();
    }
}
