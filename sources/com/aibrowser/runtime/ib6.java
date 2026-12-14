package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ib6 {
    public static final ib6 k;
    public static final ib6 l;
    public static final ib6 m;
    public static final ib6 n;
    public static final /* synthetic */ ib6[] o;

    static {
        ib6 ib6Var = new ib6("StartInput", 0);
        k = ib6Var;
        ib6 ib6Var2 = new ib6("StopInput", 1);
        l = ib6Var2;
        ib6 ib6Var3 = new ib6("ShowKeyboard", 2);
        m = ib6Var3;
        ib6 ib6Var4 = new ib6("HideKeyboard", 3);
        n = ib6Var4;
        o = new ib6[]{ib6Var, ib6Var2, ib6Var3, ib6Var4};
    }

    public static ib6 valueOf(String str) {
        return (ib6) Enum.valueOf(ib6.class, str);
    }

    public static ib6[] values() {
        return (ib6[]) o.clone();
    }
}
