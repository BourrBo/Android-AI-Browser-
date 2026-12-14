package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wu6 {
    public static final wu6 k;
    public static final wu6 l;
    public static final /* synthetic */ wu6[] m;

    static {
        wu6 wu6Var = new wu6("Start", 0);
        k = wu6Var;
        wu6 wu6Var2 = new wu6("End", 1);
        l = wu6Var2;
        m = new wu6[]{wu6Var, wu6Var2};
    }

    public static wu6 valueOf(String str) {
        return (wu6) Enum.valueOf(wu6.class, str);
    }

    public static wu6[] values() {
        return (wu6[]) m.clone();
    }
}
