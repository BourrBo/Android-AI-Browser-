package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class s32 {
    public static final s32 k;
    public static final s32 l;
    public static final s32 m;
    public static final /* synthetic */ s32[] n;

    static {
        s32 s32Var = new s32("Active", 0);
        k = s32Var;
        s32 s32Var2 = new s32("ActiveParent", 1);
        l = s32Var2;
        s32 s32Var3 = new s32("Captured", 2);
        s32 s32Var4 = new s32("Inactive", 3);
        m = s32Var4;
        n = new s32[]{s32Var, s32Var2, s32Var3, s32Var4};
    }

    public static s32 valueOf(String str) {
        return (s32) Enum.valueOf(s32.class, str);
    }

    public static s32[] values() {
        return (s32[]) n.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return true;
        }
        if (iOrdinal == 3) {
            return false;
        }
        lw.q();
        return false;
    }

    public final boolean b() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return false;
                }
                lw.q();
                return false;
            }
        }
        return true;
    }
}
