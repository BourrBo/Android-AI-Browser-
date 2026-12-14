package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k03 {
    public static final k03 k;
    public static final k03 l;
    public static final k03 m;
    public static final k03 n;
    public static final /* synthetic */ k03[] o;

    static {
        k03 k03Var = new k03("PUBLIC", 0);
        k = k03Var;
        k03 k03Var2 = new k03("PROTECTED", 1);
        l = k03Var2;
        k03 k03Var3 = new k03("INTERNAL", 2);
        m = k03Var3;
        k03 k03Var4 = new k03("PRIVATE", 3);
        n = k03Var4;
        o = new k03[]{k03Var, k03Var2, k03Var3, k03Var4};
    }

    public static k03 valueOf(String str) {
        return (k03) Enum.valueOf(k03.class, str);
    }

    public static k03[] values() {
        return (k03[]) o.clone();
    }
}
