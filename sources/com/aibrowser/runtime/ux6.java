package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ux6 {
    public static final ux6 k;
    public static final ux6 l;
    public static final ux6 m;
    public static final ux6 n;
    public static final ux6 o;
    public static final ux6 p;
    public static final ux6 q;
    public static final ux6 r;
    public static final ux6 s;
    public static final /* synthetic */ ux6[] t;

    static {
        ux6 ux6Var = new ux6("INT", 0);
        k = ux6Var;
        ux6 ux6Var2 = new ux6("LONG", 1);
        l = ux6Var2;
        ux6 ux6Var3 = new ux6("FLOAT", 2);
        m = ux6Var3;
        ux6 ux6Var4 = new ux6("DOUBLE", 3);
        n = ux6Var4;
        ux6 ux6Var5 = new ux6("BOOLEAN", 4);
        o = ux6Var5;
        ux6 ux6Var6 = new ux6("STRING", 5);
        p = ux6Var6;
        uf0 uf0Var = uf0.m;
        ux6 ux6Var7 = new ux6("BYTE_STRING", 6);
        q = ux6Var7;
        ux6 ux6Var8 = new ux6("ENUM", 7);
        r = ux6Var8;
        ux6 ux6Var9 = new ux6("MESSAGE", 8);
        s = ux6Var9;
        t = new ux6[]{ux6Var, ux6Var2, ux6Var3, ux6Var4, ux6Var5, ux6Var6, ux6Var7, ux6Var8, ux6Var9};
    }

    public static ux6 valueOf(String str) {
        return (ux6) Enum.valueOf(ux6.class, str);
    }

    public static ux6[] values() {
        return (ux6[]) t.clone();
    }
}
