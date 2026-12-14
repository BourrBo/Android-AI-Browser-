package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ol extends a53 implements k82 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ol(Object obj, byte b) {
        super(1);
        this.l = b;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.l;
        nm6 nm6Var = nm6.a;
        int i = 0;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                tm4 tm4Var = (tm4) obj;
                pl plVar = (pl) obj2;
                um4[] um4VarArr = plVar.c;
                um4VarArr.getClass();
                int i2 = plVar.e;
                int i3 = plVar.g;
                int length = um4VarArr.length;
                while (i < length) {
                    um4 um4Var = um4VarArr[i];
                    if (um4Var != null) {
                        long jA = plVar.a.b.a((((long) um4Var.k) << 32) | (((long) um4Var.l) & 4294967295L), (((long) i2) << 32) | (((long) i3) & 4294967295L), p53.k);
                        tm4.f(tm4Var, um4Var, (int) (jA >> 32), (int) (jA & 4294967295L));
                    }
                    i++;
                    um4VarArr = um4VarArr;
                    i2 = i2;
                }
                return nm6Var;
            case 1:
                tm4 tm4Var2 = (tm4) obj;
                pl plVar2 = (pl) obj2;
                um4[] um4VarArr2 = plVar2.b;
                um4VarArr2.getClass();
                int i4 = plVar2.d;
                int i5 = plVar2.f;
                int length2 = um4VarArr2.length;
                while (i < length2) {
                    um4 um4Var2 = um4VarArr2[i];
                    if (um4Var2 != null) {
                        bb bbVar = plVar2.a.b;
                        int i6 = um4Var2.k;
                        long jA2 = bbVar.a((((long) um4Var2.l) & 4294967295L) | (((long) i6) << 32), (((long) i4) << 32) | (((long) i5) & 4294967295L), p53.k);
                        tm4.f(tm4Var2, um4Var2, (int) (jA2 >> 32), (int) (jA2 & 4294967295L));
                    }
                    i++;
                    nm6Var = nm6Var;
                    um4VarArr2 = um4VarArr2;
                }
                return nm6Var;
            default:
                return Boolean.valueOf(qp2.o(obj, obj2));
        }
    }
}
