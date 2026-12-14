package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ly3 implements xx1 {
    public final o36 a;
    public final o36 b;
    public final d14 c;
    public final o36 d;

    public ly3(z72 z72Var, t6 t6Var, int i) {
        z72 si2Var = (i & 2) != 0 ? new si2((byte) 18) : t6Var;
        ky3 ky3Var = ky3.r;
        si2 si2Var2 = new si2((byte) 19);
        this.a = new o36(z72Var);
        this.b = new o36(si2Var);
        d14 d14Var = new d14((byte) 20, false);
        d14Var.l = ky3Var;
        d14Var.m = sr8.v;
        this.c = d14Var;
        this.d = new o36(si2Var2);
    }

    @Override // com.aibrowser.runtime.xx1
    public final yx1 a(Object obj, a74 a74Var, zz4 zz4Var) {
        vn6 vn6Var = (vn6) obj;
        if (!qp2.o(vn6Var.c, "http") && !qp2.o(vn6Var.c, "https")) {
            return null;
        }
        String str = vn6Var.a;
        o36 o36Var = this.a;
        o36 o36Var2 = new o36(new p73(zz4Var, (byte) 7));
        o36 o36Var3 = this.b;
        d14 d14Var = this.c;
        Context context = a74Var.a;
        Object obj2 = d14Var.m;
        sr8 sr8Var = sr8.v;
        if (obj2 == sr8Var) {
            synchronized (d14Var) {
                obj2 = d14Var.m;
                if (obj2 == sr8Var) {
                    k82 k82Var = (k82) d14Var.l;
                    k82Var.getClass();
                    Object objA = k82Var.A(context);
                    d14Var.m = objA;
                    d14Var.l = null;
                    obj2 = objA;
                }
            }
        }
        return new qy3(str, a74Var, o36Var, o36Var2, o36Var3, new kl2(obj2), this.d);
    }
}
