package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s23 {
    public static final s23 k;
    public static final s23 l;
    public static final s23 m;
    public static final /* synthetic */ s23[] n;

    static {
        s23 s23Var = new s23("INVARIANT", 0);
        k = s23Var;
        s23 s23Var2 = new s23("IN", 1);
        l = s23Var2;
        s23 s23Var3 = new s23("OUT", 2);
        m = s23Var3;
        n = new s23[]{s23Var, s23Var2, s23Var3};
    }

    public static s23 valueOf(String str) {
        return (s23) Enum.valueOf(s23.class, str);
    }

    public static s23[] values() {
        return (s23[]) n.clone();
    }
}
