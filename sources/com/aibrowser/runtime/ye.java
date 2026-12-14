package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ye implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ ye(z72 z72Var, z72 z72Var2, yq5 yq5Var, k82 k82Var) {
        this.k = (byte) 6;
        this.l = z72Var;
        this.m = z72Var2;
        this.n = yq5Var;
        this.o = k82Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x007c  */
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj = this.o;
        Object obj2 = this.n;
        Object obj3 = this.m;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                ((qh1) obj3).g((z72) obj4, (nh1) obj2, (p53) obj);
                return nm6Var;
            case 1:
                ((ct) obj3).a();
                ((ct) obj2).a();
                ((ct) obj).a();
                ((z72) obj4).a();
                return nm6Var;
            case 2:
                qp2.U((d31) obj3, null, null, new j7((r46) obj4, (cp) obj2, (ku3) obj, null, (byte) 2), 3);
                return nm6Var;
            case 3:
                xq5 xq5Var = (xq5) obj3;
                xq5Var.d = (qx5) obj4;
                xq5Var.e = (qx5) obj2;
                xq5Var.b = (qx5) obj;
                return nm6Var;
            case 4:
                xq5 xq5Var2 = (xq5) obj3;
                d31 d31Var = (d31) obj2;
                al alVar = (al) obj;
                z72 z72Var = (z72) obj4;
                if (((yq5) xq5Var2.c.g.getValue()) == yq5.l) {
                    yk3 yk3VarD = xq5Var2.c.d();
                    if (yk3VarD.a.containsKey(yq5.m)) {
                        qp2.U(d31Var, null, null, new sc((byte) 11, null, alVar), 3);
                        qp2.U(d31Var, null, null, new wp3(xq5Var2, null, (byte) 0), 3);
                    } else {
                        qp2.U(d31Var, null, null, new wp3(xq5Var2, null, (byte) 1), 3).j(new i8(z72Var, (byte) 4));
                    }
                } else {
                    qp2.U(d31Var, null, null, new wp3(xq5Var2, null, (byte) 1), 3).j(new i8(z72Var, (byte) 4));
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ku3 ku3Var = (ku3) obj;
                ((p82) obj3).f((String) ((ku3) obj4).getValue(), (String) ((ku3) obj2).getValue(), (String) ku3Var.getValue());
                ku3Var.setValue("");
                return nm6Var;
            default:
                return new xq5((z72) obj4, (z72) obj3, (yq5) obj2, (k82) obj);
        }
    }

    public /* synthetic */ ye(Object obj, Object obj2, Object obj3, z72 z72Var, byte b) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
        this.l = z72Var;
    }

    public /* synthetic */ ye(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.k = b;
        this.m = obj;
        this.l = obj2;
        this.n = obj3;
        this.o = obj4;
    }
}
