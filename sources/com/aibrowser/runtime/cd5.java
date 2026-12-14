package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cd5 {
    public static final cd5 k;
    public static final cd5 l;
    public static final cd5 m;
    public static final cd5 n;
    public static final cd5 o;
    public static final /* synthetic */ cd5[] p;

    static {
        cd5 cd5Var = new cd5("TopBar", 0);
        k = cd5Var;
        cd5 cd5Var2 = new cd5("MainContent", 1);
        l = cd5Var2;
        cd5 cd5Var3 = new cd5("Snackbar", 2);
        m = cd5Var3;
        cd5 cd5Var4 = new cd5("Fab", 3);
        n = cd5Var4;
        cd5 cd5Var5 = new cd5("BottomBar", 4);
        o = cd5Var5;
        p = new cd5[]{cd5Var, cd5Var2, cd5Var3, cd5Var4, cd5Var5};
    }

    public static cd5 valueOf(String str) {
        return (cd5) Enum.valueOf(cd5.class, str);
    }

    public static cd5[] values() {
        return (cd5[]) p.clone();
    }
}
