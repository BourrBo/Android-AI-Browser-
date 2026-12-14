package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class e41 {
    public static final e41 k;
    public static final e41 l;
    public static final e41 m;
    public static final /* synthetic */ e41[] n;

    static {
        e41 e41Var = new e41("None", 0);
        k = e41Var;
        e41 e41Var2 = new e41("Cancelled", 1);
        l = e41Var2;
        e41 e41Var3 = new e41("Redirected", 2);
        m = e41Var3;
        n = new e41[]{e41Var, e41Var2, e41Var3, new e41("RedirectCancelled", 3)};
    }

    public static e41 valueOf(String str) {
        return (e41) Enum.valueOf(e41.class, str);
    }

    public static e41[] values() {
        return (e41[]) n.clone();
    }
}
