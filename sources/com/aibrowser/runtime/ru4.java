package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ru4 {
    public static final ru4 k;
    public static final ru4 l;
    public static final /* synthetic */ ru4[] m;

    /* JADX INFO: Fake field, exist only in values array */
    ru4 EF0;

    static {
        ru4 ru4Var = new ru4("PRETTY", 0);
        ru4 ru4Var2 = new ru4("DEBUG", 1);
        k = ru4Var2;
        ru4 ru4Var3 = new ru4("NONE", 2);
        l = ru4Var3;
        m = new ru4[]{ru4Var, ru4Var2, ru4Var3};
    }

    public static ru4 valueOf(String str) {
        return (ru4) Enum.valueOf(ru4.class, str);
    }

    public static ru4[] values() {
        return (ru4[]) m.clone();
    }
}
