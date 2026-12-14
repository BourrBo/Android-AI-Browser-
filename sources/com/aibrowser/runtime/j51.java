package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j51 {
    public static final j51 k;
    public static final j51 l;
    public static final j51 m;
    public static final j51 n;
    public static final /* synthetic */ j51[] o;

    static {
        j51 j51Var = new j51("MEMORY_CACHE", 0);
        k = j51Var;
        j51 j51Var2 = new j51("MEMORY", 1);
        l = j51Var2;
        j51 j51Var3 = new j51("DISK", 2);
        m = j51Var3;
        j51 j51Var4 = new j51("NETWORK", 3);
        n = j51Var4;
        o = new j51[]{j51Var, j51Var2, j51Var3, j51Var4};
    }

    public static j51 valueOf(String str) {
        return (j51) Enum.valueOf(j51.class, str);
    }

    public static j51[] values() {
        return (j51[]) o.clone();
    }
}
