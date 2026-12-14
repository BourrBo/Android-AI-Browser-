package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fc3 {
    public static final fc3 k;
    public static final fc3 l;
    public static final /* synthetic */ fc3[] m;

    /* JADX INFO: Fake field, exist only in values array */
    fc3 EF0;

    static {
        fc3 fc3Var = new fc3("SYNCHRONIZED", 0);
        fc3 fc3Var2 = new fc3("PUBLICATION", 1);
        k = fc3Var2;
        fc3 fc3Var3 = new fc3("NONE", 2);
        l = fc3Var3;
        m = new fc3[]{fc3Var, fc3Var2, fc3Var3};
    }

    public static fc3 valueOf(String str) {
        return (fc3) Enum.valueOf(fc3.class, str);
    }

    public static fc3[] values() {
        return (fc3[]) m.clone();
    }
}
