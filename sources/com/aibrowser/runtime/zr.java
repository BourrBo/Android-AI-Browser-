package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zr extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public qr l;
    public long m;
    public byte n;
    public /* synthetic */ Object o;
    public final /* synthetic */ qs p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zr(qs qsVar, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.p = qsVar;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                zr zrVar = new zr(this.p, g11Var, (byte) 0);
                zrVar.o = obj;
                return zrVar;
            case 1:
                zr zrVar2 = new zr(this.p, g11Var, (byte) 1);
                zrVar2.o = obj;
                return zrVar2;
            case 2:
                zr zrVar3 = new zr(this.p, g11Var, (byte) 2);
                zrVar3.o = obj;
                return zrVar3;
            default:
                zr zrVar4 = new zr(this.p, g11Var, (byte) 3);
                zrVar4.o = obj;
                return zrVar4;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        List list = (List) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((zr) create(list, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:162:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01dc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.aibrowser.runtime.g11, com.aibrowser.runtime.qr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        long jD;
        qs qsVar;
        ?? r7;
        Object objO0;
        qr qrVar;
        Object objO1;
        qr qrVarA;
        long j;
        long jD2;
        qs qsVar2;
        qr qrVar2;
        Object objO2;
        qr qrVar3;
        long j2;
        qr qrVarL;
        long jD3;
        Object objB;
        long j3;
        qr qrVar4;
        Object objO3;
        qr qrVarA2;
        long j4;
        long jD4;
        qs qsVar3;
        qr qrVar5;
        Object objO4;
        qr qrVar6;
        qr qrVar7;
        long j5;
        byte b = this.k;
        nr nrVarW = nr.o;
        nr nrVar = nr.p;
        nr nrVar2 = nr.k;
        gv gvVar = gv.a;
        e31 e31Var = e31.k;
        byte b2 = 2;
        byte b3 = 0;
        switch (b) {
            case 0:
                List list = (List) this.o;
                byte b4 = this.n;
                qs qsVar4 = this.p;
                if (b4 == 0) {
                    et2.M(obj);
                    qr qrVarL2 = qsVar4.l();
                    if (qrVarL2 == null) {
                        return qsVar4.v();
                    }
                    if (qrVarL2.b != bt.m || qsVar4.A) {
                        return nrVar;
                    }
                    if (qsVar4.p() <= 0) {
                        jD = qsVar4.d();
                        qsVar4.h.j(null, gvVar);
                        qsVar4.f();
                        char[] cArr = (char[]) list.get(0);
                        this.o = list;
                        this.l = qrVarL2;
                        this.m = jD;
                        this.n = (byte) 1;
                        qsVar = qsVar4;
                        r7 = 0;
                        objO0 = qp2.o0(qsVar4.d, new q6(qsVar4, cArr, qrVarL2, null, (byte) 1), this);
                        if (objO0 != e31Var) {
                            qrVar = qrVarL2;
                        }
                        qrVar = r7;
                        return e31Var;
                    }
                    return nrVarW;
                }
                if (b4 == 1) {
                    long j6 = this.m;
                    qr qrVar8 = this.l;
                    et2.M(obj);
                    qrVar = qrVar8;
                    jD = j6;
                    objO0 = obj;
                    r7 = 0;
                    qsVar = qsVar4;
                } else {
                    if (b4 == 2) {
                        et2.M(obj);
                        return obj;
                    }
                    if (b4 == 3) {
                        long j7 = this.m;
                        qrVar = this.l;
                        et2.M(obj);
                        jD = j7;
                        qr qrVar9 = 0;
                        qsVar = qsVar4;
                        objO1 = obj;
                        qrVar9 = r7;
                        qrVarA = qr.a(qrVar, (ts) objO1, false, null, 0, 0L, 27);
                        this.o = qrVar9;
                        this.l = qrVar9;
                        this.m = jD;
                        this.n = (byte) 4;
                        if (qsVar.r(qrVarA, this) != e31Var) {
                            j = jD;
                        }
                        qrVar9 = r7;
                        return e31Var;
                    }
                    if (b4 != 4) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = this.m;
                    et2.M(obj);
                    qsVar = qsVar4;
                }
                qsVar.z = true;
                qsVar.q(new Long(j));
                return nrVar2;
                if (((Boolean) objO0).booleanValue()) {
                    char[] cArr2 = (char[]) list.get(1);
                    char[] cArr3 = (char[]) list.get(2);
                    qsVar.getClass();
                    nrVarW = qs.w(cArr2, cArr3);
                    if (nrVarW != null) {
                        qsVar.q(new Long(jD));
                        return nrVarW;
                    }
                    za1 za1Var = qsVar.d;
                    yr yrVar = new yr(qsVar, list, r7, b3);
                    this.o = r7;
                    this.l = qrVar;
                    this.m = jD;
                    this.n = (byte) 3;
                    objO1 = qp2.o0(za1Var, yrVar, this);
                    if (objO1 != e31Var) {
                        qrVar9 = r7;
                        qrVarA = qr.a(qrVar, (ts) objO1, false, null, 0, 0L, 27);
                        this.o = qrVar9;
                        this.l = qrVar9;
                        this.m = jD;
                        this.n = (byte) 4;
                        if (qsVar.r(qrVarA, this) != e31Var) {
                            j = jD;
                            qsVar.z = true;
                            qsVar.q(new Long(j));
                            return nrVar2;
                        }
                    }
                } else {
                    this.o = r7;
                    this.l = r7;
                    this.m = jD;
                    this.n = (byte) 2;
                    Enum enumN = qsVar.n(qrVar, this);
                    if (enumN != e31Var) {
                        return enumN;
                    }
                }
                qrVar9 = r7;
                return e31Var;
            case 1:
                List list2 = (List) this.o;
                byte b5 = this.n;
                qs qsVar5 = this.p;
                if (b5 != 0) {
                    if (b5 == 1) {
                        long j8 = this.m;
                        qr qrVar10 = this.l;
                        et2.M(obj);
                        jD2 = j8;
                        qrVar3 = qrVar10;
                        qrVar2 = null;
                        qsVar2 = qsVar5;
                        objO2 = obj;
                    } else {
                        if (b5 == 2) {
                            et2.M(obj);
                            return obj;
                        }
                        if (b5 != 3) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j2 = this.m;
                        et2.M(obj);
                        qsVar2 = qsVar5;
                    }
                    qsVar2.z = false;
                    qsVar2.q(new Long(j2));
                    return nrVar2;
                }
                et2.M(obj);
                qr qrVarL3 = qsVar5.l();
                if (qrVarL3 == null) {
                    return qsVar5.v();
                }
                if (qrVarL3.b != bt.m || qsVar5.A) {
                    return nrVar;
                }
                if (qsVar5.p() > 0) {
                    return nrVarW;
                }
                jD2 = qsVar5.d();
                qsVar5.h.j(null, gvVar);
                qsVar5.f();
                char[] cArr4 = (char[]) list2.get(0);
                this.o = null;
                this.l = qrVarL3;
                this.m = jD2;
                this.n = (byte) 1;
                za1 za1Var2 = qsVar5.d;
                q6 q6Var = new q6(qsVar5, cArr4, qrVarL3, null, (byte) 1);
                qsVar2 = qsVar5;
                qrVar2 = null;
                objO2 = qp2.o0(za1Var2, q6Var, this);
                if (objO2 != e31Var) {
                    qrVar3 = qrVarL3;
                }
                return e31Var;
                if (((Boolean) objO2).booleanValue()) {
                    qr qrVar11 = new qr(null, null, false, null, 127);
                    this.o = qrVar2;
                    this.l = qrVar2;
                    this.m = jD2;
                    this.n = (byte) 3;
                    if (qsVar2.r(qrVar11, this) != e31Var) {
                        j2 = jD2;
                        qsVar2.z = false;
                        qsVar2.q(new Long(j2));
                        return nrVar2;
                    }
                } else {
                    this.o = qrVar2;
                    this.l = qrVar2;
                    this.m = jD2;
                    this.n = (byte) 2;
                    Enum enumN2 = qsVar2.n(qrVar3, this);
                    if (enumN2 != e31Var) {
                        return enumN2;
                    }
                }
                return e31Var;
            case 2:
                List list3 = (List) this.o;
                byte b6 = this.n;
                qs qsVar6 = this.p;
                if (b6 == 0) {
                    et2.M(obj);
                    qrVarL = qsVar6.l();
                    if (qrVarL == null) {
                        return qsVar6.v();
                    }
                    if (qrVarL.b != bt.n || qsVar6.A) {
                        return nrVar;
                    }
                    jD3 = qsVar6.d();
                    this.o = list3;
                    this.l = qrVarL;
                    this.m = jD3;
                    this.n = (byte) 1;
                    objB = qsVar6.b(ot.l, this);
                    if (objB != e31Var) {
                    }
                    return e31Var;
                }
                if (b6 == 1) {
                    jD3 = this.m;
                    qrVarL = this.l;
                    et2.M(obj);
                    objB = obj;
                } else {
                    if (b6 == 2) {
                        long j9 = this.m;
                        qrVar4 = this.l;
                        et2.M(obj);
                        j3 = j9;
                        objO3 = obj;
                        qr qrVar12 = qrVar4;
                        ts tsVar = (ts) objO3;
                        at atVar = bt.Companion;
                        qrVarA2 = qr.a(qrVar12, tsVar, false, null, 0, 0L, 25);
                        this.o = null;
                        this.l = null;
                        this.m = j3;
                        this.n = (byte) 3;
                        if (qsVar6.r(qrVarA2, this) != e31Var) {
                            j4 = j3;
                        }
                        return e31Var;
                    }
                    if (b6 != 3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4 = this.m;
                    et2.M(obj);
                }
                qsVar6.z = true;
                qsVar6.C = false;
                qsVar6.q(new Long(j4));
                return nrVar2;
                j3 = jD3;
                qrVar4 = qrVarL;
                if (!((Boolean) objB).booleanValue()) {
                    return nr.q;
                }
                char[] cArr5 = (char[]) list3.get(0);
                char[] cArr6 = (char[]) list3.get(1);
                qsVar6.getClass();
                nr nrVarW2 = qs.w(cArr5, cArr6);
                if (nrVarW2 != null) {
                    qsVar6.q(null);
                    return nrVarW2;
                }
                qsVar6.h.j(null, gvVar);
                qsVar6.f();
                za1 za1Var3 = qsVar6.d;
                yr yrVar2 = new yr(qsVar6, list3, null, b2);
                this.o = null;
                this.l = qrVar4;
                this.m = j3;
                this.n = (byte) 2;
                objO3 = qp2.o0(za1Var3, yrVar2, this);
                if (objO3 != e31Var) {
                    qr qrVar13 = qrVar4;
                    ts tsVar2 = (ts) objO3;
                    at atVar2 = bt.Companion;
                    qrVarA2 = qr.a(qrVar13, tsVar2, false, null, 0, 0L, 25);
                    this.o = null;
                    this.l = null;
                    this.m = j3;
                    this.n = (byte) 3;
                    if (qsVar6.r(qrVarA2, this) != e31Var) {
                        j4 = j3;
                        qsVar6.z = true;
                        qsVar6.C = false;
                        qsVar6.q(new Long(j4));
                        return nrVar2;
                    }
                }
                return e31Var;
            default:
                List list4 = (List) this.o;
                byte b7 = this.n;
                qs qsVar7 = this.p;
                if (b7 != 0) {
                    if (b7 == 1) {
                        long j10 = this.m;
                        qr qrVar14 = this.l;
                        et2.M(obj);
                        jD4 = j10;
                        qrVar6 = qrVar14;
                        objO4 = obj;
                        qsVar3 = qsVar7;
                        qrVar5 = null;
                    } else {
                        if (b7 == 2) {
                            et2.M(obj);
                            return obj;
                        }
                        if (b7 != 3) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j5 = this.m;
                        qr qrVar15 = this.l;
                        et2.M(obj);
                        qrVar7 = qrVar15;
                        qsVar3 = qsVar7;
                    }
                    qsVar3.w = qr.a(qrVar7, null, false, null, 0, 0L, 31);
                    qsVar3.h();
                    qsVar3.z = true;
                    qsVar3.q(new Long(j5));
                    return nrVar2;
                }
                et2.M(obj);
                qr qrVarL4 = qsVar7.l();
                if (qrVarL4 == null) {
                    return qsVar7.v();
                }
                if (qrVarL4.b != bt.m || qsVar7.A) {
                    return nrVar;
                }
                if (qsVar7.p() > 0) {
                    return nrVarW;
                }
                jD4 = qsVar7.d();
                qsVar7.h.j(null, gvVar);
                qsVar7.f();
                char[] cArr7 = (char[]) list4.get(0);
                this.o = null;
                this.l = qrVarL4;
                this.m = jD4;
                this.n = (byte) 1;
                za1 za1Var4 = qsVar7.d;
                q6 q6Var2 = new q6(qsVar7, cArr7, qrVarL4, null, (byte) 1);
                qsVar3 = qsVar7;
                qrVar5 = null;
                objO4 = qp2.o0(za1Var4, q6Var2, this);
                if (objO4 != e31Var) {
                    qrVar6 = qrVarL4;
                }
                return e31Var;
                if (((Boolean) objO4).booleanValue()) {
                    lr1 lr1Var = qsVar3.a;
                    this.o = qrVar5;
                    this.l = qrVar6;
                    this.m = jD4;
                    this.n = (byte) 3;
                    if (lr1Var.g(0, 0L, this) != e31Var) {
                        qrVar7 = qrVar6;
                        j5 = jD4;
                        qsVar3.w = qr.a(qrVar7, null, false, null, 0, 0L, 31);
                        qsVar3.h();
                        qsVar3.z = true;
                        qsVar3.q(new Long(j5));
                        return nrVar2;
                    }
                } else {
                    this.o = qrVar5;
                    this.l = qrVar5;
                    this.m = jD4;
                    this.n = (byte) 2;
                    Enum enumN3 = qsVar3.n(qrVar6, this);
                    if (enumN3 != e31Var) {
                        return enumN3;
                    }
                }
                return e31Var;
        }
    }
}
