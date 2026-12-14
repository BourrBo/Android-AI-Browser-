package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b92 {

    /* JADX INFO: Fake field, exist only in values array */
    b92 EF5;
    public static final /* synthetic */ b92[] l = {new b92("Function", 0), new b92("SuspendFunction", 1), new b92("KFunction", 2), new b92("KSuspendFunction", 3), new b92("UNKNOWN", 4)};
    public static final pm8 k = new pm8(23);

    public static b92 valueOf(String str) {
        return (b92) Enum.valueOf(b92.class, str);
    }

    public static b92[] values() {
        return (b92[]) l.clone();
    }
}
