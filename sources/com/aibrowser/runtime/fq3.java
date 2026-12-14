package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fq3 {
    public static final vj8 k;
    public static final fq3 l;
    public static final fq3 m;
    public static final fq3 n;
    public static final fq3 o;
    public static final /* synthetic */ fq3[] p;

    static {
        fq3 fq3Var = new fq3("FINAL", 0);
        l = fq3Var;
        fq3 fq3Var2 = new fq3("SEALED", 1);
        m = fq3Var2;
        fq3 fq3Var3 = new fq3("OPEN", 2);
        n = fq3Var3;
        fq3 fq3Var4 = new fq3("ABSTRACT", 3);
        o = fq3Var4;
        p = new fq3[]{fq3Var, fq3Var2, fq3Var3, fq3Var4};
        k = new vj8((byte) 26);
    }

    public static fq3 valueOf(String str) {
        return (fq3) Enum.valueOf(fq3.class, str);
    }

    public static fq3[] values() {
        return (fq3[]) p.clone();
    }
}
