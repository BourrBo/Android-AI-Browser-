package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class li3 {
    public static final /* synthetic */ li3[] k = {new li3("Verbose", 0), new li3("Debug", 1), new li3("Info", 2), new li3("Warn", 3), new li3("Error", 4)};

    /* JADX INFO: Fake field, exist only in values array */
    li3 EF5;

    public static li3 valueOf(String str) {
        return (li3) Enum.valueOf(li3.class, str);
    }

    public static li3[] values() {
        return (li3[]) k.clone();
    }
}
