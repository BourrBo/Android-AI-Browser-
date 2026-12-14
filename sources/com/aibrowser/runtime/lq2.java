package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lq2 implements jo0 {
    public static final lq2 b = new lq2(0);
    public static final lq2 c = new lq2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ lq2(byte b2) {
        this.a = b2;
    }

    @Override // com.aibrowser.runtime.jo0
    public final boolean a(es2 es2Var) {
        zr5 zr5VarB;
        switch (this.a) {
            case 0:
                up6 up6Var = (up6) es2Var.K().get(1);
                sr8 sr8Var = l35.c;
                up6Var.getClass();
                int i = tf1.a;
                xq3 xq3VarC = rf1.c(up6Var);
                xq3VarC.getClass();
                sr8Var.getClass();
                uq3 uq3VarA = yi8.a(xq3VarC, dy5.R);
                if (uq3VarA == null) {
                    zr5VarB = null;
                } else {
                    ui6.l.getClass();
                    ui6 ui6Var = ui6.m;
                    List listG = uq3VarA.m().g();
                    listG.getClass();
                    Object objZ0 = is0.Z0(listG);
                    objZ0.getClass();
                    zr5VarB = yo8.b(ui6Var, uq3VarA, qp2.V(new jy5((tj6) objZ0)));
                }
                if (zr5VarB == null) {
                    return false;
                }
                s43 type = up6Var.getType();
                type.getClass();
                return u98.h(zr5VarB, lk6.g(type, false));
            default:
                List<up6> listK = es2Var.K();
                listK.getClass();
                if (!listK.isEmpty()) {
                    for (up6 up6Var2 : listK) {
                        up6Var2.getClass();
                        if (tf1.a(up6Var2) || up6Var2.t != null) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // com.aibrowser.runtime.jo0
    public final /* bridge */ String b(es2 es2Var) {
        switch (this.a) {
            case 0:
                break;
        }
        return oc8.a(this, es2Var);
    }

    @Override // com.aibrowser.runtime.jo0
    public final String getDescription() {
        switch (this.a) {
            case 0:
                return "second parameter must be of type KProperty<*> or its supertype";
            default:
                return "should not have varargs or parameters with default values";
        }
    }
}
