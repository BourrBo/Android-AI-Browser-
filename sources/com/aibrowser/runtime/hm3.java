package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hm3 {
    public static final hm3 k;
    public static final hm3 l;
    public static final /* synthetic */ hm3[] m;

    static {
        hm3 hm3Var = new hm3("Width", 0);
        k = hm3Var;
        hm3 hm3Var2 = new hm3("Height", 1);
        l = hm3Var2;
        m = new hm3[]{hm3Var, hm3Var2};
    }

    public static hm3 valueOf(String str) {
        return (hm3) Enum.valueOf(hm3.class, str);
    }

    public static hm3[] values() {
        return (hm3[]) m.clone();
    }
}
