package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gd1 {
    public static final gd1 k;
    public static final /* synthetic */ gd1[] l;

    /* JADX INFO: Fake field, exist only in values array */
    gd1 EF0;

    static {
        gd1 gd1Var = new gd1("WARNING", 0);
        gd1 gd1Var2 = new gd1("ERROR", 1);
        k = gd1Var2;
        l = new gd1[]{gd1Var, gd1Var2, new gd1("HIDDEN", 2)};
    }

    public static gd1 valueOf(String str) {
        return (gd1) Enum.valueOf(gd1.class, str);
    }

    public static gd1[] values() {
        return (gd1[]) l.clone();
    }
}
