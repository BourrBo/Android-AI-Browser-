package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lu1 {
    public static final /* synthetic */ lu1[] k = {new lu1("ERROR_CLASS", 0), new lu1("ERROR_FUNCTION", 1), new lu1("ERROR_SCOPE", 2), new lu1("ERROR_MODULE", 3), new lu1("ERROR_PROPERTY", 4), new lu1("ERROR_TYPE", 5), new lu1("PARENT_OF_ERROR_SCOPE", 6)};

    /* JADX INFO: Fake field, exist only in values array */
    lu1 EF5;

    public static lu1 valueOf(String str) {
        return (lu1) Enum.valueOf(lu1.class, str);
    }

    public static lu1[] values() {
        return (lu1[]) k.clone();
    }
}
