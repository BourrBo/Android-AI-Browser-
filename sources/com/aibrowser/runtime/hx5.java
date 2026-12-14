package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class hx5 {
    public static final hx5 l;
    public static final hx5 m;
    public static final hx5 n;
    public static final gx5 o;
    public static final /* synthetic */ hx5[] p;
    public final Object k;

    static {
        hx5 hx5Var = new hx5(0, null, "NULL");
        l = hx5Var;
        hx5 hx5Var2 = new hx5(1, -1, "INDEX");
        m = hx5Var2;
        hx5 hx5Var3 = new hx5(2, Boolean.FALSE, "FALSE");
        n = hx5Var3;
        gx5 gx5Var = new gx5(3, null, "MAP_GET_OR_DEFAULT");
        o = gx5Var;
        p = new hx5[]{hx5Var, hx5Var2, hx5Var3, gx5Var};
    }

    public hx5(int i, Object obj, String str) {
        super(str, i);
        this.k = obj;
    }

    public static hx5 valueOf(String str) {
        return (hx5) Enum.valueOf(hx5.class, str);
    }

    public static hx5[] values() {
        return (hx5[]) p.clone();
    }
}
