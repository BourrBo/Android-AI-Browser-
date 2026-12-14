package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bp6 {
    public static final z71 a;

    static {
        vj8 vj8Var = w71.b;
        ak6 ak6Var = new ak6((byte) 10);
        vj8Var.getClass();
        y71 y71Var = new y71(new zv((byte) 0));
        ak6Var.A(y71Var);
        a = new z71(y71Var.build(), (byte) 0);
    }

    public static final int a(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
