package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ly2 {
    public static final ly2 k;
    public static final ly2 l;
    public static final /* synthetic */ ly2[] m;

    static {
        ly2 ly2Var = new ly2("DECLARED", 0);
        k = ly2Var;
        ly2 ly2Var2 = new ly2("INHERITED", 1);
        l = ly2Var2;
        m = new ly2[]{ly2Var, ly2Var2};
    }

    public static ly2 valueOf(String str) {
        return (ly2) Enum.valueOf(ly2.class, str);
    }

    public static ly2[] values() {
        return (ly2[]) m.clone();
    }
}
