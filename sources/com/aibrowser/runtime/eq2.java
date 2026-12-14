package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class eq2 {
    public static final eq2 k;
    public static final eq2 l;
    public static final eq2 m;
    public static final eq2 n;
    public static final /* synthetic */ eq2[] o;

    static {
        eq2 eq2Var = new eq2("IGNORED", 0);
        k = eq2Var;
        eq2 eq2Var2 = new eq2("SCHEDULED", 1);
        l = eq2Var2;
        eq2 eq2Var3 = new eq2("DEFERRED", 2);
        m = eq2Var3;
        eq2 eq2Var4 = new eq2("IMMINENT", 3);
        n = eq2Var4;
        o = new eq2[]{eq2Var, eq2Var2, eq2Var3, eq2Var4};
    }

    public static eq2 valueOf(String str) {
        return (eq2) Enum.valueOf(eq2.class, str);
    }

    public static eq2[] values() {
        return (eq2[]) o.clone();
    }
}
