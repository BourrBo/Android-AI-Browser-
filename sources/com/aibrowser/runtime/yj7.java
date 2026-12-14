package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yj7 {
    public static final yj7 k;
    public static final /* synthetic */ yj7[] l;

    static {
        yj7 yj7Var = new yj7("DEFAULT", 0);
        k = yj7Var;
        l = new yj7[]{yj7Var, new yj7("SIGNED", 1), new yj7("FIXED", 2)};
    }

    public static yj7[] values() {
        return (yj7[]) l.clone();
    }
}
