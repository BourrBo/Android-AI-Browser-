package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k45 {
    public static final k45 k;
    public static final k45 l;
    public static final k45 m;
    public static final k45 n;
    public static final k45 o;
    public static final k45 p;
    public static final k45 q;
    public static final k45 r;
    public static final k45[] s;
    public static final /* synthetic */ k45[] t;

    static {
        k45 k45Var = new k45("FILL", 0);
        k = k45Var;
        k45 k45Var2 = new k45("STROKE", 1);
        l = k45Var2;
        k45 k45Var3 = new k45("FILL_STROKE", 2);
        m = k45Var3;
        k45 k45Var4 = new k45("NEITHER", 3);
        n = k45Var4;
        k45 k45Var5 = new k45("FILL_CLIP", 4);
        o = k45Var5;
        k45 k45Var6 = new k45("STROKE_CLIP", 5);
        p = k45Var6;
        k45 k45Var7 = new k45("FILL_STROKE_CLIP", 6);
        q = k45Var7;
        k45 k45Var8 = new k45("NEITHER_CLIP", 7);
        r = k45Var8;
        t = new k45[]{k45Var, k45Var2, k45Var3, k45Var4, k45Var5, k45Var6, k45Var7, k45Var8};
        s = values();
    }

    public static k45 valueOf(String str) {
        return (k45) Enum.valueOf(k45.class, str);
    }

    public static k45[] values() {
        return (k45[]) t.clone();
    }
}
