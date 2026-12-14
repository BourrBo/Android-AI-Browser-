package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class br0 {
    public static final br0 k;
    public static final /* synthetic */ br0[] l;

    /* JADX INFO: Fake field, exist only in values array */
    br0 EF0;

    static {
        br0 br0Var = new br0("UNKNOWN", 0);
        br0 br0Var2 = new br0("ANDROID_FIREBASE", 1);
        k = br0Var2;
        l = new br0[]{br0Var, br0Var2};
    }

    public static br0 valueOf(String str) {
        return (br0) Enum.valueOf(br0.class, str);
    }

    public static br0[] values() {
        return (br0[]) l.clone();
    }
}
