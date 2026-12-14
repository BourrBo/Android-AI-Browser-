package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class md2 {
    public static final md2 k;
    public static final md2 l;
    public static final md2 m;
    public static final /* synthetic */ md2[] n;

    static {
        md2 md2Var = new md2("None", 0);
        k = md2Var;
        md2 md2Var2 = new md2("Selection", 1);
        l = md2Var2;
        md2 md2Var3 = new md2("Cursor", 2);
        m = md2Var3;
        n = new md2[]{md2Var, md2Var2, md2Var3};
    }

    public static md2 valueOf(String str) {
        return (md2) Enum.valueOf(md2.class, str);
    }

    public static md2[] values() {
        return (md2[]) n.clone();
    }
}
