package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cq0 {
    public static final cq0 k;
    public static final cq0 l;
    public static final cq0 m;
    public static final cq0 n;
    public static final cq0 o;
    public static final cq0 p;
    public static final /* synthetic */ cq0[] q;

    static {
        cq0 cq0Var = new cq0("CLASS", 0);
        k = cq0Var;
        cq0 cq0Var2 = new cq0("INTERFACE", 1);
        l = cq0Var2;
        cq0 cq0Var3 = new cq0("ENUM_CLASS", 2);
        m = cq0Var3;
        cq0 cq0Var4 = new cq0("ENUM_ENTRY", 3);
        n = cq0Var4;
        cq0 cq0Var5 = new cq0("ANNOTATION_CLASS", 4);
        o = cq0Var5;
        cq0 cq0Var6 = new cq0("OBJECT", 5);
        p = cq0Var6;
        q = new cq0[]{cq0Var, cq0Var2, cq0Var3, cq0Var4, cq0Var5, cq0Var6};
    }

    public static cq0 valueOf(String str) {
        return (cq0) Enum.valueOf(cq0.class, str);
    }

    public static cq0[] values() {
        return (cq0[]) q.clone();
    }

    public final boolean a() {
        return this == p || this == n;
    }
}
