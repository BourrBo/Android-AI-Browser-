package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class w75 {
    public static final w75 k;
    public static final w75 l;
    public static final /* synthetic */ w75[] m;

    /* JADX INFO: Fake field, exist only in values array */
    w75 EF0;

    static {
        w75 w75Var = new w75("AUTOMATIC", 0);
        w75 w75Var2 = new w75("TRUNCATE", 1);
        k = w75Var2;
        w75 w75Var3 = new w75("WRITE_AHEAD_LOGGING", 2);
        l = w75Var3;
        m = new w75[]{w75Var, w75Var2, w75Var3};
    }

    public static w75 valueOf(String str) {
        return (w75) Enum.valueOf(w75.class, str);
    }

    public static w75[] values() {
        return (w75[]) m.clone();
    }
}
