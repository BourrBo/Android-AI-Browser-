package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class uz3 {
    public static final uz3 k;
    public static final uz3 l;
    public static final /* synthetic */ uz3[] m;

    static {
        uz3 uz3Var = new uz3("Width", 0);
        k = uz3Var;
        uz3 uz3Var2 = new uz3("Height", 1);
        l = uz3Var2;
        m = new uz3[]{uz3Var, uz3Var2};
    }

    public static uz3 valueOf(String str) {
        return (uz3) Enum.valueOf(uz3.class, str);
    }

    public static uz3[] values() {
        return (uz3[]) m.clone();
    }
}
