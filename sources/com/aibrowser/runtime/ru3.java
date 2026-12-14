package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ru3 {
    public static final ru3 k;
    public static final /* synthetic */ ru3[] l;

    static {
        ru3 ru3Var = new ru3("Default", 0);
        k = ru3Var;
        l = new ru3[]{ru3Var, new ru3("UserInput", 1), new ru3("PreventUserInput", 2)};
    }

    public static ru3 valueOf(String str) {
        return (ru3) Enum.valueOf(ru3.class, str);
    }

    public static ru3[] values() {
        return (ru3[]) l.clone();
    }
}
