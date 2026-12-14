package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a42 extends j92 implements o82 {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a42(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.r = b;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        boolean zB;
        byte b = this.r;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                s32 s32Var = (s32) obj;
                s32 s32Var2 = (s32) obj2;
                b42 b42Var = (b42) obj3;
                if (b42Var.x && (zB = s32Var2.b()) != s32Var.b()) {
                    k82 k82Var = b42Var.B;
                    if (k82Var != null) {
                        k82Var.A(Boolean.valueOf(zB));
                    }
                    if (zB) {
                        qp2.U(b42Var.S0(), null, g31.n, new sc((byte) 5, null, b42Var), 1);
                        m15 m15Var = new m15();
                        fo2.z(b42Var, new f8(m15Var, b42Var, (byte) 25));
                        fa3 fa3Var = (fa3) m15Var.k;
                        if (fa3Var != null) {
                            fa3Var.a();
                        } else {
                            fa3Var = null;
                        }
                        b42Var.D = fa3Var;
                        qz3 qz3Var = b42Var.E;
                        if (qz3Var != null && qz3Var.Y0().x) {
                            b42Var.i1();
                        }
                    } else {
                        fa3 fa3Var2 = b42Var.D;
                        if (fa3Var2 != null) {
                            fa3Var2.b();
                        }
                        b42Var.D = null;
                        b42Var.i1();
                    }
                    hw2.q(b42Var);
                    gt3 gt3Var = b42Var.A;
                    if (gt3Var != null) {
                        c32 c32Var = b42Var.C;
                        if (zB) {
                            if (c32Var != null) {
                                b42Var.h1(gt3Var, new d32(c32Var));
                                b42Var.C = null;
                            }
                            c32 c32Var2 = new c32();
                            b42Var.h1(gt3Var, c32Var2);
                            b42Var.C = c32Var2;
                        } else if (c32Var != null) {
                            b42Var.h1(gt3Var, new d32(c32Var));
                            b42Var.C = null;
                        }
                    }
                }
                return nm6.a;
            default:
                return y75.r((g11) obj2, (k82) obj, (x75) obj3);
        }
    }
}
