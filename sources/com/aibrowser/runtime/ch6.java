package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ch6 {
    public static final ch6 k;
    public static final ch6 l;
    public static final ch6 m;
    public static final /* synthetic */ ch6[] n;

    static {
        ch6 ch6Var = new ch6("ContinueTraversal", 0);
        k = ch6Var;
        ch6 ch6Var2 = new ch6("SkipSubtreeAndContinueTraversal", 1);
        l = ch6Var2;
        ch6 ch6Var3 = new ch6("CancelTraversal", 2);
        m = ch6Var3;
        n = new ch6[]{ch6Var, ch6Var2, ch6Var3};
    }

    public static ch6 valueOf(String str) {
        return (ch6) Enum.valueOf(ch6.class, str);
    }

    public static ch6[] values() {
        return (ch6[]) n.clone();
    }
}
