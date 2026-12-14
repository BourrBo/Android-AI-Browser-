package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class g21 extends x26 implements o82 {
    public final /* synthetic */ byte k = 1;
    public boolean l;
    public Object m;
    public /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g21(uc3 uc3Var, ku3 ku3Var, hb6 hb6Var, y96 y96Var, rj2 rj2Var, g11 g11Var) {
        super(2, g11Var);
        this.m = uc3Var;
        this.n = ku3Var;
        this.o = hb6Var;
        this.p = y96Var;
        this.q = rj2Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.q;
        Object obj3 = this.p;
        Object obj4 = this.o;
        switch (b) {
            case 0:
                return new g21((uc3) this.m, (ku3) this.n, (hb6) obj4, (y96) obj3, (rj2) obj2, g11Var);
            case 1:
                g21 g21Var = new g21((rd3) this.n, (cd3) obj4, (u21) obj3, (e12) obj2, g11Var);
                g21Var.m = obj;
                return g21Var;
            default:
                g21 g21Var2 = new g21((y05) obj4, (x05) obj3, (tj) obj2, g11Var);
                g21Var2.n = obj;
                return g21Var2;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((g21) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((g21) create((bu4) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((g21) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0153 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0186 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fe A[Catch: all -> 0x0129, TryCatch #3 {all -> 0x0129, blocks: (B:43:0x00eb, B:44:0x00f1, B:46:0x00f6, B:47:0x00f7, B:49:0x00fe, B:51:0x010c, B:53:0x0112, B:56:0x0118, B:58:0x011c, B:59:0x011f, B:60:0x0122, B:64:0x012b, B:84:0x017a, B:85:0x017b, B:45:0x00f2), top: B:143:0x00eb, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x010c A[Catch: all -> 0x0129, TryCatch #3 {all -> 0x0129, blocks: (B:43:0x00eb, B:44:0x00f1, B:46:0x00f6, B:47:0x00f7, B:49:0x00fe, B:51:0x010c, B:53:0x0112, B:56:0x0118, B:58:0x011c, B:59:0x011f, B:60:0x0122, B:64:0x012b, B:84:0x017a, B:85:0x017b, B:45:0x00f2), top: B:143:0x00eb, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0112 A[Catch: all -> 0x0129, TryCatch #3 {all -> 0x0129, blocks: (B:43:0x00eb, B:44:0x00f1, B:46:0x00f6, B:47:0x00f7, B:49:0x00fe, B:51:0x010c, B:53:0x0112, B:56:0x0118, B:58:0x011c, B:59:0x011f, B:60:0x0122, B:64:0x012b, B:84:0x017a, B:85:0x017b, B:45:0x00f2), top: B:143:0x00eb, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0115  */
    /* JADX WARN: Code duplicated, block: B:66:0x0145  */
    /* JADX WARN: Code duplicated, block: B:67:0x0147  */
    /* JADX WARN: Code duplicated, block: B:72:0x0157 A[Catch: all -> 0x015a, TryCatch #5 {all -> 0x015a, blocks: (B:70:0x0153, B:72:0x0157, B:75:0x015d, B:77:0x0163), top: B:146:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0163 A[Catch: all -> 0x015a, TRY_LEAVE, TryCatch #5 {all -> 0x015a, blocks: (B:70:0x0153, B:72:0x0157, B:75:0x015d, B:77:0x0163), top: B:146:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x018a A[Catch: all -> 0x018d, TryCatch #6 {all -> 0x018d, blocks: (B:88:0x0186, B:90:0x018a, B:93:0x0190, B:95:0x0196), top: B:148:0x0186 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0196 A[Catch: all -> 0x018d, TRY_LEAVE, TryCatch #6 {all -> 0x018d, blocks: (B:88:0x0186, B:90:0x018a, B:93:0x0190, B:95:0x0196), top: B:148:0x0186 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00fe, please report this as an issue */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        xy5 xy5Var;
        km4 km4Var;
        km4 km4Var2;
        bt2 bt2Var;
        Throwable th;
        c44 c44Var;
        y05 y05Var;
        List listD;
        int size;
        int i;
        dm dmVar;
        int i2;
        s05 s05Var;
        tx0 tx0Var;
        y05 y05Var2;
        y05 y05Var3;
        switch (this.k) {
            case 0:
                uc3 uc3Var = (uc3) this.m;
                e31 e31Var = e31.k;
                boolean z = this.l;
                try {
                    if (!z) {
                        et2.M(obj);
                        d45 d45VarB = fo2.B(new f21((ku3) this.n, (byte) 0));
                        nn0 nn0Var = new nn0(uc3Var, (hb6) this.o, (y96) this.p, (rj2) this.q, (byte) 1);
                        this.l = true;
                        if (d45VarB.f0(nn0Var, this) == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    pj6.Y(uc3Var);
                    return nm6.a;
                } catch (Throwable th2) {
                    pj6.Y(uc3Var);
                    throw th2;
                }
            case 1:
                e31 e31Var2 = e31.k;
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    bu4 bu4Var = (bu4) this.m;
                    rd3 rd3Var = (rd3) this.n;
                    cd3 cd3Var = (cd3) this.o;
                    c0 c0Var = new c0((u21) this.p, (e12) this.q, bu4Var, null, (byte) 2);
                    this.l = true;
                    if (vp2.u(rd3Var, cd3Var, c0Var, this) == e31Var2) {
                        return e31Var2;
                    }
                } else {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6.a;
            default:
                e31 e31Var3 = e31.k;
                boolean z3 = this.l;
                if (z3) {
                    if (!z3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c44Var = (c44) this.m;
                    bt2Var = (bt2) this.n;
                    try {
                        et2.M(obj);
                        c44Var.a();
                        y05Var3 = (y05) this.o;
                        synchronized (y05Var3.c) {
                            try {
                                if (y05Var3.d == bt2Var) {
                                    y05Var3.d = null;
                                }
                                if (y05Var3.y() != null) {
                                    ix0.a("called outside of runRecomposeAndApplyChanges");
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                            break;
                        }
                        xy5 xy5Var2 = y05.z;
                        ao2.y(((y05) this.o).y);
                        return nm6.a;
                    } catch (Throwable th4) {
                        th = th4;
                        c44Var.a();
                        y05Var2 = (y05) this.o;
                        synchronized (y05Var2.c) {
                            try {
                                if (y05Var2.d == bt2Var) {
                                    y05Var2.d = null;
                                }
                                if (y05Var2.y() != null) {
                                    ix0.a("called outside of runRecomposeAndApplyChanges");
                                    break;
                                }
                                xy5 xy5Var3 = y05.z;
                                ao2.y(((y05) this.o).y);
                                throw th;
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                    }
                }
                et2.M(obj);
                bt2 bt2VarV = et2.v(((d31) this.n).w());
                y05 y05Var4 = (y05) this.o;
                xy5 xy5Var4 = y05.z;
                synchronized (y05Var4.c) {
                    Throwable th6 = y05Var4.e;
                    if (th6 != null) {
                        throw th6;
                    }
                    if (((v05) y05Var4.u.getValue()).compareTo(v05.l) <= 0) {
                        throw new IllegalStateException("Recomposer shut down");
                    }
                    if (y05Var4.d != null) {
                        throw new IllegalStateException("Recomposer already running");
                    }
                    y05Var4.d = bt2VarV;
                    if (y05Var4.y() != null) {
                        ix0.a("called outside of runRecomposeAndApplyChanges");
                    }
                }
                i0 i0Var = new i0((y05) this.o, (byte) 9);
                sv5.b(sv5.a);
                synchronized (sv5.c) {
                    sv5.h = is0.U0(sv5.h, i0Var);
                }
                c44 c44Var2 = new c44(i0Var);
                wz7 wz7Var = ((y05) this.o).y;
                try {
                    do {
                        xy5Var = y05.z;
                        km4Var = (km4) xy5Var.getValue();
                        hq3 hq3Var = hq3.n;
                        am4 am4Var = km4Var.m;
                        if (am4Var.containsKey(wz7Var)) {
                            km4Var2 = km4Var;
                        } else if (km4Var.isEmpty()) {
                            km4Var2 = new km4(wz7Var, wz7Var, am4Var.a(wz7Var, new bf3(hq3Var, hq3Var)));
                        } else {
                            Object obj2 = km4Var.l;
                            Object obj3 = am4Var.get(obj2);
                            obj3.getClass();
                            km4Var2 = new km4(km4Var.k, wz7Var, am4Var.a(obj2, new bf3(((bf3) obj3).a, wz7Var)).a(wz7Var, new bf3(obj2, hq3Var)));
                        }
                        if (km4Var != km4Var2) {
                        }
                        y05Var = (y05) this.o;
                        synchronized (y05Var.c) {
                            listD = y05Var.D();
                        }
                        size = listD.size();
                        for (i = 0; i < size; i++) {
                            for (Object obj4 : ((tx0) listD.get(i)).p.m) {
                                if (obj4 instanceof s05) {
                                    s05Var = (s05) obj4;
                                } else {
                                    s05Var = null;
                                }
                                if (s05Var == null && (tx0Var = s05Var.a) != null) {
                                    tx0Var.s(s05Var, null);
                                }
                            }
                        }
                        dmVar = new dm((x05) this.p, (tj) this.q, null, (byte) 4);
                        this.n = bt2VarV;
                        this.m = c44Var2;
                        this.l = true;
                        if (qp2.E(dmVar, this) == e31Var3) {
                            return e31Var3;
                        }
                        bt2Var = bt2VarV;
                        c44Var = c44Var2;
                        c44Var.a();
                        y05Var3 = (y05) this.o;
                        synchronized (y05Var3.c) {
                            if (y05Var3.d == bt2Var) {
                                y05Var3.d = null;
                            }
                            if (y05Var3.y() != null) {
                                ix0.a("called outside of runRecomposeAndApplyChanges");
                                break;
                            }
                            xy5 xy5Var5 = y05.z;
                            ao2.y(((y05) this.o).y);
                            return nm6.a;
                        }
                    } while (!xy5Var.h(km4Var, km4Var2));
                    y05Var = (y05) this.o;
                    synchronized (y05Var.c) {
                        listD = y05Var.D();
                        size = listD.size();
                        while (i < size) {
                            while (i2 < r9) {
                                if (obj4 instanceof s05) {
                                    s05Var = (s05) obj4;
                                } else {
                                    s05Var = null;
                                }
                                if (s05Var == null) {
                                }
                            }
                        }
                        dmVar = new dm((x05) this.p, (tj) this.q, null, (byte) 4);
                        this.n = bt2VarV;
                        this.m = c44Var2;
                        this.l = true;
                        if (qp2.E(dmVar, this) == e31Var3) {
                            return e31Var3;
                        }
                        bt2Var = bt2VarV;
                        c44Var = c44Var2;
                        c44Var.a();
                        y05Var3 = (y05) this.o;
                        synchronized (y05Var3.c) {
                            if (y05Var3.d == bt2Var) {
                                y05Var3.d = null;
                            }
                            if (y05Var3.y() != null) {
                                ix0.a("called outside of runRecomposeAndApplyChanges");
                                break;
                            }
                            xy5 xy5Var6 = y05.z;
                            ao2.y(((y05) this.o).y);
                            return nm6.a;
                        }
                    }
                } catch (Throwable th7) {
                    bt2Var = bt2VarV;
                    th = th7;
                    c44Var = c44Var2;
                    c44Var.a();
                    y05Var2 = (y05) this.o;
                    synchronized (y05Var2.c) {
                        if (y05Var2.d == bt2Var) {
                            y05Var2.d = null;
                        }
                        if (y05Var2.y() != null) {
                            ix0.a("called outside of runRecomposeAndApplyChanges");
                        }
                        break;
                    }
                    xy5 xy5Var7 = y05.z;
                    ao2.y(((y05) this.o).y);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g21(rd3 rd3Var, cd3 cd3Var, u21 u21Var, e12 e12Var, g11 g11Var) {
        super(2, g11Var);
        this.n = rd3Var;
        this.o = cd3Var;
        this.p = u21Var;
        this.q = e12Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g21(y05 y05Var, x05 x05Var, tj tjVar, g11 g11Var) {
        super(2, g11Var);
        this.o = y05Var;
        this.p = x05Var;
        this.q = tjVar;
    }
}
