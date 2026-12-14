package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tf6 {
    public static final tf6 k;
    public static final tf6 l;
    public static final /* synthetic */ tf6[] m;

    static {
        tf6 tf6Var = new tf6("DEFERRED", 0);
        k = tf6Var;
        tf6 tf6Var2 = new tf6("IMMEDIATE", 1);
        l = tf6Var2;
        m = new tf6[]{tf6Var, tf6Var2, new tf6("EXCLUSIVE", 2)};
    }

    public static tf6 valueOf(String str) {
        return (tf6) Enum.valueOf(tf6.class, str);
    }

    public static tf6[] values() {
        return (tf6[]) m.clone();
    }
}
