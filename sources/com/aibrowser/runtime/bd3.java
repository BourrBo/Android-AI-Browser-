package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bd3 {
    private static final /* synthetic */ ut1 $ENTRIES;
    private static final /* synthetic */ bd3[] $VALUES;
    public static final zc3 Companion;
    public static final bd3 ON_ANY;
    public static final bd3 ON_CREATE;
    public static final bd3 ON_DESTROY;
    public static final bd3 ON_PAUSE;
    public static final bd3 ON_RESUME;
    public static final bd3 ON_START;
    public static final bd3 ON_STOP;

    static {
        bd3 bd3Var = new bd3("ON_CREATE", 0);
        ON_CREATE = bd3Var;
        bd3 bd3Var2 = new bd3("ON_START", 1);
        ON_START = bd3Var2;
        bd3 bd3Var3 = new bd3("ON_RESUME", 2);
        ON_RESUME = bd3Var3;
        bd3 bd3Var4 = new bd3("ON_PAUSE", 3);
        ON_PAUSE = bd3Var4;
        bd3 bd3Var5 = new bd3("ON_STOP", 4);
        ON_STOP = bd3Var5;
        bd3 bd3Var6 = new bd3("ON_DESTROY", 5);
        ON_DESTROY = bd3Var6;
        bd3 bd3Var7 = new bd3("ON_ANY", 6);
        ON_ANY = bd3Var7;
        bd3[] bd3VarArr = {bd3Var, bd3Var2, bd3Var3, bd3Var4, bd3Var5, bd3Var6, bd3Var7};
        $VALUES = bd3VarArr;
        $ENTRIES = new wt1(bd3VarArr);
        Companion = new zc3();
    }

    public static bd3 valueOf(String str) {
        return (bd3) Enum.valueOf(bd3.class, str);
    }

    public static bd3[] values() {
        return (bd3[]) $VALUES.clone();
    }

    public final cd3 a() {
        switch (ad3.a[ordinal()]) {
            case 1:
            case 2:
                return cd3.m;
            case 3:
            case 4:
                return cd3.n;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return cd3.o;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return cd3.k;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                lw.q();
                return null;
        }
    }
}
