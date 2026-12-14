package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class su5 {
    public static final su5 k;
    public static final /* synthetic */ su5[] l;

    static {
        su5 su5Var = new su5("Short", 0);
        k = su5Var;
        l = new su5[]{su5Var, new su5("Long", 1), new su5("Indefinite", 2)};
    }

    public static su5 valueOf(String str) {
        return (su5) Enum.valueOf(su5.class, str);
    }

    public static su5[] values() {
        return (su5[]) l.clone();
    }
}
