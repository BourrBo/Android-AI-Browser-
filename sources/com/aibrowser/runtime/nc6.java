package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nc6 {
    public static final nc6 k;
    public static final nc6 l;
    public static final nc6 m;
    public static final /* synthetic */ nc6[] n;

    static {
        nc6 nc6Var = new nc6("None", 0);
        k = nc6Var;
        nc6 nc6Var2 = new nc6("Cursor", 1);
        l = nc6Var2;
        nc6 nc6Var3 = new nc6("Selection", 2);
        m = nc6Var3;
        n = new nc6[]{nc6Var, nc6Var2, nc6Var3};
    }

    public static nc6 valueOf(String str) {
        return (nc6) Enum.valueOf(nc6.class, str);
    }

    public static nc6[] values() {
        return (nc6[]) n.clone();
    }
}
