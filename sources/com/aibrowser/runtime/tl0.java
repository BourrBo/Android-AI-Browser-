package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tl0 {
    public static final tl0 k;
    public static final /* synthetic */ tl0[] l;

    static {
        tl0 tl0Var = new tl0("FOR_SUBTYPING", 0);
        k = tl0Var;
        l = new tl0[]{tl0Var, new tl0("FOR_INCORPORATION", 1), new tl0("FROM_EXPRESSION", 2)};
    }

    public static tl0 valueOf(String str) {
        return (tl0) Enum.valueOf(tl0.class, str);
    }

    public static tl0[] values() {
        return (tl0[]) l.clone();
    }
}
