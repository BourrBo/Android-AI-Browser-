package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ks2 {
    public static final ks2 k;
    public static final ks2 l;
    public static final ks2 m;
    public static final ks2 n;
    public static final /* synthetic */ ks2[] o;

    static {
        ks2 ks2Var = new ks2("ALERT", 0);
        k = ks2Var;
        ks2 ks2Var2 = new ks2("CONFIRM", 1);
        l = ks2Var2;
        ks2 ks2Var3 = new ks2("PROMPT", 2);
        m = ks2Var3;
        ks2 ks2Var4 = new ks2("BEFORE_UNLOAD", 3);
        n = ks2Var4;
        o = new ks2[]{ks2Var, ks2Var2, ks2Var3, ks2Var4};
    }

    public static ks2 valueOf(String str) {
        return (ks2) Enum.valueOf(ks2.class, str);
    }

    public static ks2[] values() {
        return (ks2[]) o.clone();
    }
}
