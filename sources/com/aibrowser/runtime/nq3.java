package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nq3 {
    public final sd a;
    public tt3 b;
    public tt3 c;
    public tt3 d;
    public tt3 e;
    public boolean f;

    public nq3(sd sdVar) {
        this.a = sdVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v4 */
    public static void b(kq3 kq3Var, mq3 mq3Var) {
        if (!kq3Var.k.x) {
            rl2.b("visitSubtreeIf called on an unattached node");
        }
        nu3 nu3Var = new nu3(0, new kq3[16]);
        kq3 kq3Var2 = kq3Var.k;
        kq3 kq3Var3 = kq3Var2.p;
        if (kq3Var3 == null) {
            t60.i(nu3Var, kq3Var2);
        } else {
            nu3Var.b(kq3Var3);
        }
        while (true) {
            int i = nu3Var.m;
            if (i == 0) {
                return;
            }
            kq3 kq3Var4 = (kq3) nu3Var.k(i - 1);
            if ((kq3Var4.n & 32) != 0) {
                kq3 kq3Var5 = kq3Var4;
                while (true) {
                    if (kq3Var5 != null && kq3Var5.x) {
                        if ((kq3Var5.m & 32) != 0) {
                            ?? M = kq3Var5;
                            ?? nu3Var2 = 0;
                            while (M != 0) {
                                if (M instanceof oq3) {
                                    if (((oq3) M).a0().a(mq3Var)) {
                                        break;
                                    }
                                } else if ((M.m & 32) != 0 && (M instanceof ic1)) {
                                    kq3 kq3Var6 = ((ic1) M).z;
                                    int i2 = 0;
                                    M = M;
                                    nu3Var2 = nu3Var2;
                                    while (kq3Var6 != null) {
                                        if ((kq3Var6.m & 32) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nu3Var2 = nu3Var2;
                                                M = kq3Var6;
                                            } else {
                                                if (nu3Var2 == 0) {
                                                    nu3Var2 = new nu3(0, new kq3[16]);
                                                }
                                                if (M != 0) {
                                                    nu3Var2.b(M);
                                                    M = 0;
                                                }
                                                nu3Var2.b(kq3Var6);
                                            }
                                        }
                                        kq3Var6 = kq3Var6.p;
                                        M = M;
                                        nu3Var2 = nu3Var2;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                M = t60.M(nu3Var2);
                            }
                        }
                        kq3Var5 = kq3Var5.p;
                    }
                }
            }
            t60.i(nu3Var, kq3Var4);
        }
    }

    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        p73 p73Var = new p73(this, (byte) 3);
        tt3 tt3Var = this.a.A0;
        if (tt3Var.e(p73Var)) {
            return;
        }
        tt3Var.a(p73Var);
    }
}
