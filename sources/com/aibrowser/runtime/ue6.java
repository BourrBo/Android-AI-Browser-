package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class ue6 {
    public static final te6 Companion;
    public static final b73 k;
    public static final ue6 l;
    public static final ue6 m;
    public static final /* synthetic */ ue6[] n;
    public static final /* synthetic */ wt1 o;

    static {
        ue6 ue6Var = new ue6("TOP", 0);
        l = ue6Var;
        ue6 ue6Var2 = new ue6("BOTTOM", 1);
        m = ue6Var2;
        ue6[] ue6VarArr = {ue6Var, ue6Var2};
        n = ue6VarArr;
        o = new wt1(ue6VarArr);
        Companion = new te6();
        k = hw2.t(fc3.k, new nq4((byte) 25));
    }

    public static wt1 a() {
        return o;
    }

    public static ue6 valueOf(String str) {
        return (ue6) Enum.valueOf(ue6.class, str);
    }

    public static ue6[] values() {
        return (ue6[]) n.clone();
    }
}
