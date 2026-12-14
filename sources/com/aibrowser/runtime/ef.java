package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ef extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ long m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ef(Object obj, long j, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
        this.m = j;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                return new ef((ff) obj2, this.m, g11Var, (byte) 0);
            case 1:
                return new ef((dk) obj2, this.m, g11Var, (byte) 1);
            case 2:
                return new ef((tv) obj2, this.m, g11Var, (byte) 2);
            case 3:
                return new ef((a60) obj2, this.m, g11Var, (byte) 3);
            case 4:
                return new ef((tk1) obj2, this.m, g11Var, (byte) 4);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new ef((cf2) obj2, this.m, g11Var, (byte) 5);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new ef((mj4) obj2, this.m, g11Var, (byte) 6);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new ef((al) obj2, this.m, g11Var, (byte) 7);
            default:
                return new ef((g96) obj2, this.m, g11Var, (byte) 8);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
        }
        return ((ef) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.k;
        long j = this.m;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.n;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                ff ffVar = (ff) obj2;
                boolean z = this.l;
                if (z) {
                    if (z) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                ffVar.b.remove(j);
                fr2 fr2Var = ffVar.c;
                this.l = true;
                Object objC = le8.c(this, new te(j, (byte) 3), ((fk1) fr2Var.l).a, false, true);
                if (objC != e31Var) {
                    objC = nm6Var;
                }
                if (objC != e31Var) {
                    objC = nm6Var;
                }
                return objC == e31Var ? e31Var : nm6Var;
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    xx3 xx3Var = ((dk) obj2).k;
                    this.l = true;
                    return xx3Var.b(j, this) == e31Var ? e31Var : nm6Var;
                }
                if (z2) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                tv tvVar = (tv) obj2;
                boolean z3 = this.l;
                try {
                    if (!z3) {
                        et2.M(obj);
                        oz5 oz5Var = tvVar.c;
                        this.l = true;
                        Object objJ = ((qs) oz5Var.l).j(this);
                        if (objJ != e31Var) {
                            objJ = nm6Var;
                        }
                        if (objJ == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z3) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    if (tvVar.k == j) {
                        tvVar.l = new Long(j);
                        if (tvVar.h || tvVar.j) {
                            tvVar.g = false;
                        }
                        tvVar.g();
                        break;
                    }
                    Long l = tvVar.m;
                    if (l != null && l.longValue() == j) {
                        tvVar.m = null;
                    }
                    tvVar.g();
                    return nm6Var;
                } catch (Throwable th) {
                    Long l2 = tvVar.m;
                    if (l2 != null && l2.longValue() == j) {
                        tvVar.m = null;
                    }
                    tvVar.g();
                    throw th;
                }
            case 3:
                boolean z4 = this.l;
                if (z4) {
                    if (z4) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                oz5 oz5Var2 = ((a60) obj2).b;
                this.l = true;
                Object objC2 = le8.c(this, new te(j, (byte) 1), ((r50) oz5Var2.m).a, false, true);
                if (objC2 != e31Var) {
                    objC2 = nm6Var;
                }
                if (objC2 != e31Var) {
                    objC2 = nm6Var;
                }
                return objC2 == e31Var ? e31Var : nm6Var;
            case 4:
                boolean z5 = this.l;
                if (z5) {
                    if (z5) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                ff ffVar2 = ((tk1) obj2).b;
                this.l = true;
                ffVar2.getClass();
                za1 za1Var = ui1.a;
                Object objO0 = qp2.o0(qa1.m, new ef(ffVar2, this.m, null, (byte) 0), this);
                if (objO0 != e31Var) {
                    objO0 = nm6Var;
                }
                return objO0 == e31Var ? e31Var : nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.l;
                if (z6) {
                    if (z6) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                oz5 oz5Var3 = ((cf2) obj2).b;
                this.l = true;
                Object objC3 = le8.c(this, new te(j, (byte) 5), ((xe2) oz5Var3.m).a, false, true);
                if (objC3 != e31Var) {
                    objC3 = nm6Var;
                }
                if (objC3 != e31Var) {
                    objC3 = nm6Var;
                }
                return objC3 == e31Var ? e31Var : nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z7 = this.l;
                if (z7) {
                    if (z7) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                fr2 fr2Var2 = ((mj4) obj2).b;
                this.l = true;
                Object objC4 = le8.c(this, new te(j, (byte) 6), ((cj4) fr2Var2.l).a, false, true);
                if (objC4 != e31Var) {
                    objC4 = nm6Var;
                }
                if (objC4 != e31Var) {
                    objC4 = nm6Var;
                }
                return objC4 == e31Var ? e31Var : nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z8 = this.l;
                if (z8) {
                    if (z8) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                c34 c34Var = new c34(j);
                qx5 qx5Var = ol5.d;
                this.l = true;
                return al.a((al) obj2, c34Var, qx5Var, this, 12) == e31Var ? e31Var : nm6Var;
            default:
                boolean z9 = this.l;
                if (z9) {
                    if (z9) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                al alVar = ((g96) obj2).F;
                c34 c34Var2 = new c34(j);
                qx5 qx5Var2 = ol5.d;
                this.l = true;
                return al.a(alVar, c34Var2, qx5Var2, this, 12) == e31Var ? e31Var : nm6Var;
        }
    }
}
