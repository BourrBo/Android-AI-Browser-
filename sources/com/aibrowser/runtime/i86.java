package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i86 {
    public static final i86 k;
    public static final i86 l;
    public static final /* synthetic */ i86[] m;

    static {
        i86 i86Var = new i86("MergeIfPossible", 0);
        k = i86Var;
        i86 i86Var2 = new i86("ClearHistory", 1);
        i86 i86Var3 = new i86("NeverMerge", 2);
        l = i86Var3;
        m = new i86[]{i86Var, i86Var2, i86Var3};
    }

    public static i86 valueOf(String str) {
        return (i86) Enum.valueOf(i86.class, str);
    }

    public static i86[] values() {
        return (i86[]) m.clone();
    }
}
