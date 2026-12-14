package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bi3 {
    public static final bi3 k;
    public static final bi3 l;
    public static final bi3 m;
    public static final /* synthetic */ bi3[] n;

    static {
        bi3 bi3Var = new bi3("NOT_COMPUTED", 0);
        k = bi3Var;
        bi3 bi3Var2 = new bi3("COMPUTING", 1);
        l = bi3Var2;
        bi3 bi3Var3 = new bi3("RECURSION_WAS_DETECTED", 2);
        m = bi3Var3;
        n = new bi3[]{bi3Var, bi3Var2, bi3Var3};
    }

    public static bi3 valueOf(String str) {
        return (bi3) Enum.valueOf(bi3.class, str);
    }

    public static bi3[] values() {
        return (bi3[]) n.clone();
    }
}
