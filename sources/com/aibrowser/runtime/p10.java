package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p10 {
    public static final /* synthetic */ p10[] k = {new p10("PRESENT", 0), new p10("ABSENT", 1), new p10("PRESENT_OPTIONAL", 2), new p10("ABSENT_OPTIONAL", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    p10 EF5;

    public static p10 valueOf(String str) {
        return (p10) Enum.valueOf(p10.class, str);
    }

    public static p10[] values() {
        return (p10[]) k.clone();
    }
}
