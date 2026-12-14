package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z14 {
    public static final z14 k;
    public static final z14 l;
    public static final z14 m;
    public static final /* synthetic */ z14[] n;

    static {
        z14 z14Var = new z14("NO_OP", 0);
        k = z14Var;
        z14 z14Var2 = new z14("ADD", 1);
        l = z14Var2;
        z14 z14Var3 = new z14("REMOVE", 2);
        m = z14Var3;
        n = new z14[]{z14Var, z14Var2, z14Var3};
    }

    public static z14 valueOf(String str) {
        return (z14) Enum.valueOf(z14.class, str);
    }

    public static z14[] values() {
        return (z14[]) n.clone();
    }
}
