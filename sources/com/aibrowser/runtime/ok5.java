package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ok5 {
    public static final ok5 k;
    public static final ok5 l;
    public static final /* synthetic */ ok5[] m;

    static {
        ok5 ok5Var = new ok5("EditableText", 0);
        k = ok5Var;
        ok5 ok5Var2 = new ok5("StaticText", 1);
        l = ok5Var2;
        m = new ok5[]{ok5Var, ok5Var2};
    }

    public static ok5 valueOf(String str) {
        return (ok5) Enum.valueOf(ok5.class, str);
    }

    public static ok5[] values() {
        return (ok5[]) m.clone();
    }
}
