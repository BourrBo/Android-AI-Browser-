package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cd3 {
    public static final cd3 k;
    public static final cd3 l;
    public static final cd3 m;
    public static final cd3 n;
    public static final cd3 o;
    public static final /* synthetic */ cd3[] p;

    static {
        cd3 cd3Var = new cd3("DESTROYED", 0);
        k = cd3Var;
        cd3 cd3Var2 = new cd3("INITIALIZED", 1);
        l = cd3Var2;
        cd3 cd3Var3 = new cd3("CREATED", 2);
        m = cd3Var3;
        cd3 cd3Var4 = new cd3("STARTED", 3);
        n = cd3Var4;
        cd3 cd3Var5 = new cd3("RESUMED", 4);
        o = cd3Var5;
        p = new cd3[]{cd3Var, cd3Var2, cd3Var3, cd3Var4, cd3Var5};
    }

    public static cd3 valueOf(String str) {
        return (cd3) Enum.valueOf(cd3.class, str);
    }

    public static cd3[] values() {
        return (cd3[]) p.clone();
    }
}
