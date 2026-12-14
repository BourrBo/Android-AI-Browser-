package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w74 {
    public static final w74 k;
    public static final w74 l;
    public static final /* synthetic */ w74[] m;

    static {
        w74 w74Var = new w74("RENDER_OVERRIDE", 0);
        k = w74Var;
        w74 w74Var2 = new w74("RENDER_OPEN", 1);
        l = w74Var2;
        m = new w74[]{w74Var, w74Var2, new w74("RENDER_OPEN_OVERRIDE", 2)};
    }

    public static w74 valueOf(String str) {
        return (w74) Enum.valueOf(w74.class, str);
    }

    public static w74[] values() {
        return (w74[]) m.clone();
    }
}
