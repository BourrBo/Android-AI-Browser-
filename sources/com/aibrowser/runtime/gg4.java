package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gg4 {
    public static final gg4 k;
    public static final gg4 l;
    public static final gg4 m;
    public static final gg4 n;
    public static final /* synthetic */ gg4[] o;

    static {
        gg4 gg4Var = new gg4("EMPTY_PAGE", 0);
        k = gg4Var;
        gg4 gg4Var2 = new gg4("ENGINE_UNAVAILABLE", 1);
        l = gg4Var2;
        gg4 gg4Var3 = new gg4("OFFLINE_VOICE_REQUIRED", 2);
        m = gg4Var3;
        gg4 gg4Var4 = new gg4("SPEECH_FAILED", 3);
        n = gg4Var4;
        o = new gg4[]{gg4Var, gg4Var2, gg4Var3, gg4Var4};
    }

    public static gg4 valueOf(String str) {
        return (gg4) Enum.valueOf(gg4.class, str);
    }

    public static gg4[] values() {
        return (gg4[]) o.clone();
    }
}
