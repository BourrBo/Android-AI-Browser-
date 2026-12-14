package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j03 {
    public static final j03 k;
    public static final j03 l;
    public static final j03 m;
    public static final /* synthetic */ j03[] n;

    static {
        j03 j03Var = new j03("INVARIANT", 0);
        k = j03Var;
        j03 j03Var2 = new j03("IN", 1);
        l = j03Var2;
        j03 j03Var3 = new j03("OUT", 2);
        m = j03Var3;
        n = new j03[]{j03Var, j03Var2, j03Var3};
    }

    public static j03 valueOf(String str) {
        return (j03) Enum.valueOf(j03.class, str);
    }

    public static j03[] values() {
        return (j03[]) n.clone();
    }
}
