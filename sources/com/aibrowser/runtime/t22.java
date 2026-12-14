package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t22 extends x26 implements p82 {
    public final /* synthetic */ byte k;
    public f12 l;
    public byte m;
    public /* synthetic */ f12 n;
    public /* synthetic */ Object[] o;
    public final /* synthetic */ w82 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t22(byte b, g11 g11Var, w82 w82Var) {
        super(3, g11Var);
        this.k = b;
        this.p = w82Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        w82 w82Var = this.p;
        f12 f12Var = (f12) obj;
        Object[] objArr = (Object[]) obj2;
        g11 g11Var = (g11) obj3;
        switch (b) {
            case 0:
                t22 t22Var = new t22((byte) 0, g11Var, (q82) w82Var);
                t22Var.n = f12Var;
                t22Var.o = objArr;
                return t22Var.invokeSuspend(nm6Var);
            case 1:
                t22 t22Var2 = new t22((byte) 1, g11Var, (r82) w82Var);
                t22Var2.n = f12Var;
                t22Var2.o = objArr;
                return t22Var2.invokeSuspend(nm6Var);
            default:
                t22 t22Var3 = new t22((byte) 2, g11Var, (s82) w82Var);
                t22Var3.n = f12Var;
                t22Var3.o = objArr;
                return t22Var3.invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object objF;
        Object objK;
        Object objO;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        w82 w82Var = this.p;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                f12 f12Var = this.n;
                Object[] objArr = this.o;
                byte b2 = this.m;
                if (b2 == 0) {
                    et2.M(obj);
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    this.n = null;
                    this.o = null;
                    this.l = f12Var;
                    this.m = (byte) 1;
                    objF = ((q82) w82Var).F(obj2, obj3, obj4, this);
                    if (objF != e31Var) {
                    }
                    return e31Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f12Var = this.l;
                et2.M(obj);
                objF = obj;
                this.n = null;
                this.o = null;
                this.l = null;
                this.m = (byte) 2;
                if (f12Var.d(objF, this) != e31Var) {
                    return nm6Var;
                }
                return e31Var;
            case 1:
                f12 f12Var2 = this.n;
                Object[] objArr2 = this.o;
                byte b3 = this.m;
                if (b3 == 0) {
                    et2.M(obj);
                    r82 r82Var = (r82) w82Var;
                    Object obj5 = objArr2[0];
                    Object obj6 = objArr2[1];
                    Object obj7 = objArr2[2];
                    Object obj8 = objArr2[3];
                    this.n = null;
                    this.o = null;
                    this.l = f12Var2;
                    this.m = (byte) 1;
                    objK = r82Var.K(obj5, obj6, obj7, obj8, this);
                    if (objK != e31Var) {
                    }
                    return e31Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f12Var2 = this.l;
                et2.M(obj);
                objK = obj;
                this.n = null;
                this.o = null;
                this.l = null;
                this.m = (byte) 2;
                if (f12Var2.d(objK, this) != e31Var) {
                    return nm6Var;
                }
                return e31Var;
            default:
                f12 f12Var3 = this.n;
                Object[] objArr3 = this.o;
                byte b4 = this.m;
                if (b4 == 0) {
                    et2.M(obj);
                    s82 s82Var = (s82) w82Var;
                    Object obj9 = objArr3[0];
                    Object obj10 = objArr3[1];
                    Object obj11 = objArr3[2];
                    Object obj12 = objArr3[3];
                    Object obj13 = objArr3[4];
                    this.n = null;
                    this.o = null;
                    this.l = f12Var3;
                    this.m = (byte) 1;
                    objO = s82Var.O(obj9, obj10, obj11, obj12, obj13, this);
                    if (objO != e31Var) {
                    }
                    return e31Var;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f12Var3 = this.l;
                et2.M(obj);
                objO = obj;
                this.n = null;
                this.o = null;
                this.l = null;
                this.m = (byte) 2;
                if (f12Var3.d(objO, this) != e31Var) {
                    return nm6Var;
                }
                return e31Var;
        }
    }
}
