package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nr {
    public static final nr k;
    public static final nr l;
    public static final nr m;
    public static final nr n;
    public static final nr o;
    public static final nr p;
    public static final nr q;
    public static final nr r;
    public static final nr s;
    public static final nr t;
    public static final /* synthetic */ nr[] u;

    static {
        nr nrVar = new nr("SUCCESS", 0);
        k = nrVar;
        nr nrVar2 = new nr("WRONG_PASSWORD", 1);
        l = nrVar2;
        nr nrVar3 = new nr("INVALID_PASSWORD", 2);
        m = nrVar3;
        nr nrVar4 = new nr("CONFIRMATION_MISMATCH", 3);
        n = nrVar4;
        nr nrVar5 = new nr("COOLDOWN", 4);
        o = nrVar5;
        nr nrVar6 = new nr("NOT_ALLOWED", 5);
        p = nrVar6;
        nr nrVar7 = new nr("NOT_AUTHENTICATED", 6);
        q = nrVar7;
        nr nrVar8 = new nr("BUSY", 7);
        r = nrVar8;
        nr nrVar9 = new nr("CORRUPT", 8);
        s = nrVar9;
        nr nrVar10 = new nr("STORAGE_FAILURE", 9);
        t = nrVar10;
        u = new nr[]{nrVar, nrVar2, nrVar3, nrVar4, nrVar5, nrVar6, nrVar7, nrVar8, nrVar9, nrVar10};
    }

    public static nr valueOf(String str) {
        return (nr) Enum.valueOf(nr.class, str);
    }

    public static nr[] values() {
        return (nr[]) u.clone();
    }
}
