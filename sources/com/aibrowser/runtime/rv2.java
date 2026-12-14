package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rv2 {
    public static final c62 a;
    public static final aq0 b;

    static {
        c62 c62Var = new c62("kotlin.jvm.JvmField");
        a = c62Var;
        sc8.b(c62Var);
        sc8.b(new c62("com.aibrowser.runtime.i35"));
        b = sc8.a("kotlin/jvm/internal/RepeatableContainer", false);
    }

    public static final String a(String str) {
        str.getClass();
        return b(str) ? str : "get".concat(tb8.a(str));
    }

    public static final boolean b(String str) {
        char cCharAt;
        str.getClass();
        return q06.c0(str, "is", false) && str.length() != 2 && ('a' > (cCharAt = str.charAt(2)) || cCharAt > 'z');
    }
}
