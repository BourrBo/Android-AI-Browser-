package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qr3 {
    public static final qr3 k;
    public static final qr3 l;
    public static final qr3 m;
    public static final qr3 n;
    public static final qr3 o;
    public static final /* synthetic */ qr3[] p;

    static {
        qr3 qr3Var = new qr3("DefaultSpatial", 0);
        k = qr3Var;
        qr3 qr3Var2 = new qr3("FastSpatial", 1);
        l = qr3Var2;
        qr3 qr3Var3 = new qr3("SlowSpatial", 2);
        qr3 qr3Var4 = new qr3("DefaultEffects", 3);
        m = qr3Var4;
        qr3 qr3Var5 = new qr3("FastEffects", 4);
        n = qr3Var5;
        qr3 qr3Var6 = new qr3("SlowEffects", 5);
        o = qr3Var6;
        p = new qr3[]{qr3Var, qr3Var2, qr3Var3, qr3Var4, qr3Var5, qr3Var6};
    }

    public static qr3 valueOf(String str) {
        return (qr3) Enum.valueOf(qr3.class, str);
    }

    public static qr3[] values() {
        return (qr3[]) p.clone();
    }
}
