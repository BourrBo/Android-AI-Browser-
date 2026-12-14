package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wj7 {
    public static final wj7 k;
    public static final /* synthetic */ wj7[] l;

    static {
        wj7 wj7Var = new wj7("DEFAULT", 0);
        k = wj7Var;
        l = new wj7[]{wj7Var, new wj7("SIGNED", 1), new wj7("FIXED", 2)};
    }

    public static wj7[] values() {
        return (wj7[]) l.clone();
    }
}
