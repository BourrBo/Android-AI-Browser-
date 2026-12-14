package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ab6 {
    public static final /* synthetic */ ab6[] k = {new ab6("Filled", 0), new ab6("Outlined", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    ab6 EF5;

    public static ab6 valueOf(String str) {
        return (ab6) Enum.valueOf(ab6.class, str);
    }

    public static ab6[] values() {
        return (ab6[]) k.clone();
    }
}
