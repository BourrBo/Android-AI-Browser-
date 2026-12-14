package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ke6 {
    public static final ke6 k;
    public static final ke6 l;
    public static final ke6 m;
    public static final /* synthetic */ ke6[] n;

    static {
        ke6 ke6Var = new ke6("On", 0);
        k = ke6Var;
        ke6 ke6Var2 = new ke6("Off", 1);
        l = ke6Var2;
        ke6 ke6Var3 = new ke6("Indeterminate", 2);
        m = ke6Var3;
        n = new ke6[]{ke6Var, ke6Var2, ke6Var3};
    }

    public static ke6 valueOf(String str) {
        return (ke6) Enum.valueOf(ke6.class, str);
    }

    public static ke6[] values() {
        return (ke6[]) n.clone();
    }
}
