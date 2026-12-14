package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gj5 {
    public static final gj5 k;
    public static final gj5 l;
    public static final /* synthetic */ gj5[] m;

    static {
        gj5 gj5Var = new gj5("Inherit", 0);
        k = gj5Var;
        gj5 gj5Var2 = new gj5("SecureOn", 1);
        l = gj5Var2;
        m = new gj5[]{gj5Var, gj5Var2, new gj5("SecureOff", 2)};
    }

    public static gj5 valueOf(String str) {
        return (gj5) Enum.valueOf(gj5.class, str);
    }

    public static gj5[] values() {
        return (gj5[]) m.clone();
    }
}
