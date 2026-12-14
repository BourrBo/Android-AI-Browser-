package com.aibrowser.runtime;

import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class us extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public byte l;
    public Object m;
    public Object n;
    public Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us(vs vsVar, hv hvVar, char[] cArr, char[] cArr2, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 0;
        this.n = vsVar;
        this.o = hvVar;
        this.p = cArr;
        this.q = cArr2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.q;
        Object obj3 = this.p;
        switch (b) {
            case 0:
                return new us((vs) this.n, (hv) this.o, (char[]) obj3, (char[]) obj2, g11Var);
            case 1:
                return new us((bj5) obj3, (ob5) obj2, g11Var, (byte) 1);
            default:
                us usVar = new us((cd0) obj3, (up5) obj2, g11Var, (byte) 2);
                usVar.o = obj;
                return usVar;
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
        }
        return ((us) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #1 {all -> 0x0031, blocks: (B:10:0x002c, B:16:0x0042, B:42:0x00b0, B:44:0x00b4, B:19:0x004f, B:31:0x0081, B:33:0x0085, B:22:0x0058, B:24:0x005c), top: B:122:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:60:0x010c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.aibrowser.runtime.bj5] */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.aibrowser.runtime.bj5] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object objInvoke;
        vs vsVar;
        Object objF;
        nr nrVar;
        ?? r2;
        ob5 ob5Var;
        yu3 yu3Var;
        bj5 bj5Var;
        Object a65Var;
        cd0 cd0Var;
        up5 up5Var;
        Object objB;
        byte b = this.k;
        ?? r3 = this.p;
        e31 e31Var = e31.k;
        Object obj2 = this.q;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                char[] cArr = (char[]) obj2;
                char[] cArr2 = (char[]) r3;
                vs vsVar2 = (vs) this.n;
                byte b2 = this.l;
                try {
                    if (b2 == 0) {
                        et2.M(obj);
                        if (qp2.o((hv) this.o, bv.a)) {
                            p82 p82Var = (p82) vsVar2.e.n;
                            this.m = vsVar2;
                            this.l = (byte) 1;
                            objF = p82Var.f(cArr2, cArr, this);
                            if (objF == e31Var) {
                                return e31Var;
                            }
                            vsVar = vsVar2;
                            nrVar = (nr) objF;
                        } else {
                            o82 o82Var = (o82) vsVar2.e.l;
                            this.m = vsVar2;
                            this.l = (byte) 2;
                            objInvoke = o82Var.invoke(cArr2, this);
                            if (objInvoke == e31Var) {
                                return e31Var;
                            }
                            vsVar = vsVar2;
                            nrVar = (nr) objInvoke;
                        }
                    } else if (b2 == 1) {
                        vs vsVar3 = (vs) this.m;
                        et2.M(obj);
                        vsVar = vsVar3;
                        objF = obj;
                        nrVar = (nr) objF;
                    } else {
                        if (b2 != 2) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        vs vsVar4 = (vs) this.m;
                        et2.M(obj);
                        vsVar = vsVar4;
                        objInvoke = obj;
                        nrVar = (nr) objInvoke;
                    }
                    vsVar.h.setValue(nrVar);
                    Arrays.fill(cArr2, 0, cArr2.length, (char) 0);
                    Arrays.fill(cArr, 0, cArr.length, (char) 0);
                    vsVar2.c(false);
                    return nm6Var;
                } catch (Throwable th) {
                    Arrays.fill(cArr2, 0, cArr2.length, (char) 0);
                    Arrays.fill(cArr, 0, cArr.length, (char) 0);
                    vsVar2.c(false);
                    throw th;
                }
            case 1:
                ?? r1 = this.l;
                try {
                    try {
                        if (r1 != 0) {
                            if (r1 == 1) {
                                ob5 ob5Var2 = (ob5) this.o;
                                bj5 bj5Var2 = (bj5) this.n;
                                yu3 yu3Var2 = (yu3) this.m;
                                et2.M(obj);
                                ob5Var = ob5Var2;
                                bj5Var = bj5Var2;
                                yu3Var = yu3Var2;
                            } else {
                                if (r1 != 2) {
                                    lw.r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                bj5 bj5Var3 = (bj5) this.n;
                                yu3 yu3Var3 = (yu3) this.m;
                                et2.M(obj);
                                r1 = bj5Var3;
                                r3 = yu3Var3;
                            }
                            xy5 xy5Var = r1.r;
                            Boolean bool = Boolean.FALSE;
                            xy5Var.getClass();
                            xy5Var.j(null, bool);
                            r2 = r3;
                            r2.b(null);
                            return nm6Var;
                        }
                        et2.M(obj);
                        bj5 bj5Var4 = (bj5) r3;
                        bv3 bv3Var = bj5Var4.q;
                        ob5Var = (ob5) obj2;
                        this.m = bv3Var;
                        this.n = bj5Var4;
                        this.o = ob5Var;
                        this.l = (byte) 1;
                        if (bv3Var.a(this) == e31Var) {
                            return e31Var;
                        }
                        yu3Var = bv3Var;
                        bj5Var = bj5Var4;
                        g71 g71Var = bj5Var.g;
                        this.m = yu3Var;
                        this.n = bj5Var;
                        this.o = null;
                        this.l = (byte) 2;
                        r1 = bj5Var;
                        r3 = yu3Var;
                        if (g71Var.d(ob5Var, this) == e31Var) {
                            return e31Var;
                        }
                        xy5 xy5Var2 = r1.r;
                        Boolean bool2 = Boolean.FALSE;
                        xy5Var2.getClass();
                        xy5Var2.j(null, bool2);
                        r2 = r3;
                        break;
                    } catch (IOException unused) {
                        xy5 xy5Var3 = r1.r;
                        Boolean bool3 = Boolean.TRUE;
                        xy5Var3.getClass();
                        xy5Var3.j(null, bool3);
                        r2 = r3;
                    } catch (CancellationException e) {
                        throw e;
                    }
                    r2.b(null);
                    return nm6Var;
                } catch (Throwable th2) {
                    r3.b(null);
                    throw th2;
                }
            default:
                up5 up5Var2 = (up5) obj2;
                byte b3 = this.l;
                try {
                    if (b3 != 0) {
                        if (b3 == 1) {
                            up5Var = (up5) this.n;
                            cd0Var = (cd0) this.m;
                            et2.M(obj);
                        } else if (b3 == 2) {
                            up5Var = (up5) this.n;
                            cd0Var = (cd0) this.m;
                            et2.M(obj);
                            if (cd0Var.c) {
                                gm2 gm2Var = (gm2) up5Var.d.m;
                                this.o = null;
                                this.m = null;
                                this.n = null;
                                this.l = (byte) 3;
                                objB = ke8.b(this, new uc5((byte) 10), ((wg5) gm2Var.k).a, false, true);
                                if (objB != e31Var) {
                                    objB = nm6Var;
                                }
                                if (objB != e31Var) {
                                    objB = nm6Var;
                                }
                                if (objB == e31Var) {
                                    return e31Var;
                                }
                            }
                        } else {
                            if (b3 != 3) {
                                lw.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            et2.M(obj);
                        }
                        a65Var = nm6Var;
                        if (!(a65Var instanceof a65)) {
                            xy5 xy5Var4 = up5Var2.m;
                            lp5 lp5VarA = lp5.a((lp5) xy5Var4.getValue(), null, false, false, po5.k, 5);
                            xy5Var4.getClass();
                            xy5Var4.j(null, lp5VarA);
                        }
                        if (b65.a(a65Var) != null) {
                            xy5 xy5Var5 = up5Var2.m;
                            lp5 lp5VarA2 = lp5.a((lp5) xy5Var5.getValue(), null, false, false, po5.o, 5);
                            xy5Var5.getClass();
                            xy5Var5.j(null, lp5VarA2);
                        }
                        return nm6Var;
                    }
                    et2.M(obj);
                    cd0Var = (cd0) r3;
                    if (cd0Var.a) {
                        tc tcVar = up5Var2.c;
                        this.o = null;
                        this.m = cd0Var;
                        this.n = up5Var2;
                        this.l = (byte) 1;
                        tcVar.getClass();
                        za1 za1Var = ui1.a;
                        Object objO0 = qp2.o0(mk3.a.p, new sc((byte) 0, null, tcVar), this);
                        if (objO0 != e31Var) {
                            objO0 = nm6Var;
                        }
                        if (objO0 == e31Var) {
                            return e31Var;
                        }
                    }
                    up5Var = up5Var2;
                    if (cd0Var.b) {
                        oz5 oz5Var = (oz5) up5Var.d.l;
                        this.o = null;
                        this.m = cd0Var;
                        this.n = up5Var;
                        this.l = (byte) 2;
                        Object objB2 = ke8.b(this, new vm0((byte) 21), ((xe2) oz5Var.m).a, false, true);
                        if (objB2 != e31Var) {
                            objB2 = nm6Var;
                        }
                        if (objB2 != e31Var) {
                            objB2 = nm6Var;
                        }
                        if (objB2 == e31Var) {
                            return e31Var;
                        }
                    }
                    if (cd0Var.c) {
                        gm2 gm2Var2 = (gm2) up5Var.d.m;
                        this.o = null;
                        this.m = null;
                        this.n = null;
                        this.l = (byte) 3;
                        objB = ke8.b(this, new uc5((byte) 10), ((wg5) gm2Var2.k).a, false, true);
                        if (objB != e31Var) {
                            objB = nm6Var;
                        }
                        if (objB != e31Var) {
                            objB = nm6Var;
                        }
                        if (objB == e31Var) {
                            return e31Var;
                        }
                    }
                    a65Var = nm6Var;
                } catch (Throwable th3) {
                    a65Var = new a65(th3);
                }
                if (!(a65Var instanceof a65)) {
                    xy5 xy5Var6 = up5Var2.m;
                    lp5 lp5VarA3 = lp5.a((lp5) xy5Var6.getValue(), null, false, false, po5.k, 5);
                    xy5Var6.getClass();
                    xy5Var6.j(null, lp5VarA3);
                }
                if (b65.a(a65Var) != null) {
                    xy5 xy5Var7 = up5Var2.m;
                    lp5 lp5VarA4 = lp5.a((lp5) xy5Var7.getValue(), null, false, false, po5.o, 5);
                    xy5Var7.getClass();
                    xy5Var7.j(null, lp5VarA4);
                }
                return nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ us(Object obj, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.p = obj;
        this.q = obj2;
    }
}
