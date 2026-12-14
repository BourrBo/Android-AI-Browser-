package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ct {
    public final yt0 a = new yt0((byte) 1);
    public final hi4 b = ip2.A(Boolean.FALSE);

    public final void a() {
        yt0 yt0Var = this.a;
        k76 k76VarJ = yt0Var.j();
        try {
            k76VarJ.c(0, "", k76VarJ.l.length());
            yt0Var.a(k76VarJ);
            yt0Var.c();
            d14 d14Var = (d14) ((yt0) ((ln3) yt0Var.h).l).b;
            ((hi4) d14Var.m).setValue(null);
            d14 d14Var2 = (d14) d14Var.l;
            ((cw5) d14Var2.l).clear();
            ((cw5) d14Var2.m).clear();
            this.b.setValue(Boolean.FALSE);
        } catch (Throwable th) {
            yt0Var.c();
            throw th;
        }
    }

    public final char[] b() {
        yt0 yt0Var = this.a;
        int length = yt0Var.d().m.length();
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = yt0Var.d().m.charAt(i);
        }
        a();
        return cArr;
    }

    public final String toString() {
        return "AppLockPasswordEntry(redacted)";
    }
}
