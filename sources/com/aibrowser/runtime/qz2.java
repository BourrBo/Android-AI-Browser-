package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qz2 {
    public static final qz2 k;
    public static final qz2 l;
    public static final qz2 m;
    public static final qz2 n;
    public static final /* synthetic */ qz2[] o;

    static {
        qz2 qz2Var = new qz2("INSTANCE", 0);
        k = qz2Var;
        qz2 qz2Var2 = new qz2("CONTEXT", 1);
        l = qz2Var2;
        qz2 qz2Var3 = new qz2("EXTENSION_RECEIVER", 2);
        m = qz2Var3;
        qz2 qz2Var4 = new qz2("VALUE", 3);
        n = qz2Var4;
        o = new qz2[]{qz2Var, qz2Var2, qz2Var3, qz2Var4};
    }

    public static qz2 valueOf(String str) {
        return (qz2) Enum.valueOf(qz2.class, str);
    }

    public static qz2[] values() {
        return (qz2[]) o.clone();
    }
}
