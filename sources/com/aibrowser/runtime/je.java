package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class je {
    public static final je k;
    public static final je l;
    public static final /* synthetic */ je[] m;

    static {
        je jeVar = new je("SHOW_ORIGINAL", 0);
        k = jeVar;
        je jeVar2 = new je("SHOW_TRANSLATED", 1);
        l = jeVar2;
        m = new je[]{jeVar, jeVar2};
    }

    public static je valueOf(String str) {
        return (je) Enum.valueOf(je.class, str);
    }

    public static je[] values() {
        return (je[]) m.clone();
    }
}
