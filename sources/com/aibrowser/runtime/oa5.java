package com.aibrowser.runtime;

import com.aibrowser.core.database.AiBrowserDatabase;
import java.net.URI;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oa5 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa5(ra6 ra6Var, fp4 fp4Var, m73 m73Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 8;
        this.m = ra6Var;
        this.n = fp4Var;
        this.o = m73Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.o;
        Object obj3 = this.n;
        switch (b) {
            case 0:
                oa5 oa5Var = new oa5((du0) obj3, (o82) obj2, g11Var, (byte) 0);
                oa5Var.m = obj;
                return oa5Var;
            case 1:
                oa5 oa5Var2 = new oa5((j7) obj3, (hf5) obj2, g11Var, (byte) 1);
                oa5Var2.m = obj;
                return oa5Var2;
            case 2:
                oa5 oa5Var3 = new oa5((hf5) obj3, (o82) obj2, g11Var, (byte) 2);
                oa5Var3.m = obj;
                return oa5Var3;
            case 3:
                oa5 oa5Var4 = new oa5((uy5) obj3, (al) obj2, g11Var, (byte) 3);
                oa5Var4.m = obj;
                return oa5Var4;
            case 4:
                oa5 oa5Var5 = new oa5((up5) obj3, (nj5) obj2, g11Var, (byte) 4);
                oa5Var5.m = obj;
                return oa5Var5;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                oa5 oa5Var6 = new oa5((rd0) obj3, (o82) obj2, g11Var, (byte) 5);
                oa5Var6.m = obj;
                return oa5Var6;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                oa5 oa5Var7 = new oa5((r46) obj3, (uk) obj2, g11Var, (byte) 6);
                oa5Var7.m = obj;
                return oa5Var7;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new oa5((r46) obj3, (wc0) obj2, g11Var, (byte) 7);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new oa5((ra6) this.m, (fp4) obj3, (m73) obj2, g11Var);
            case lo8.a /* 9 */:
                oa5 oa5Var8 = new oa5((ra6) obj3, (fp4) obj2, this.l, g11Var);
                oa5Var8.m = obj;
                return oa5Var8;
            case lo8.b /* 10 */:
                oa5 oa5Var9 = new oa5((wg6) obj3, (vg6) obj2, g11Var, (byte) 10);
                oa5Var9.m = obj;
                return oa5Var9;
            default:
                oa5 oa5Var10 = new oa5((nu6) obj3, (String) obj2, g11Var, (byte) 11);
                oa5Var10.m = obj;
                return oa5Var10;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((oa5) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((oa5) create((ff5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((oa5) create((je5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 3:
                return ((oa5) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 4:
                return ((oa5) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return ((oa5) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((oa5) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((oa5) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ((oa5) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.a /* 9 */:
                return ((oa5) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.b /* 10 */:
                return ((oa5) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((oa5) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d7  */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        du0 du0Var;
        Object objInvoke;
        Object a65Var;
        Object a65Var2;
        Object objI;
        xy5 xy5Var;
        Object a65Var3;
        Object objR;
        Object a65Var4;
        Object value;
        Object value2;
        vg6 vg6Var;
        String message;
        byte b = this.k;
        byte b2 = 2;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.o;
        Object obj3 = this.n;
        g11 g11Var = null;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    d31 d31Var = (d31) this.m;
                    du0 du0Var2 = (du0) obj3;
                    o82 o82Var = (o82) obj2;
                    try {
                        this.m = du0Var2;
                        this.l = true;
                        objInvoke = o82Var.invoke(d31Var, this);
                        if (objInvoke == e31Var) {
                            return e31Var;
                        }
                        du0Var = du0Var2;
                    } catch (Throwable th) {
                        th = th;
                        du0Var = du0Var2;
                        objInvoke = new a65(th);
                    }
                } else {
                    if (!z) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    du0Var = (du0) this.m;
                    try {
                        et2.M(obj);
                        objInvoke = obj;
                    } catch (Throwable th2) {
                        th = th2;
                        objInvoke = new a65(th);
                    }
                }
                Throwable thA = b65.a(objInvoke);
                if (thA == null) {
                    du0Var.V(objInvoke);
                } else {
                    du0Var.getClass();
                    du0Var.V(new ku0(thA, false));
                }
                return nm6Var;
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    gl1 gl1Var = new gl1((ff5) this.m, (hf5) obj2, (byte) 24);
                    this.l = true;
                    if (((j7) obj3).invoke(gl1Var, this) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            case 2:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    hf5 hf5Var = (hf5) obj3;
                    hf5Var.k = (je5) this.m;
                    ff5 ff5Var = hf5Var.l;
                    this.l = true;
                    if (((o82) obj2).invoke(ff5Var, this) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            case 3:
                boolean z4 = this.l;
                if (!z4) {
                    et2.M(obj);
                    d31 d31Var2 = (d31) this.m;
                    d45 d45VarB = fo2.B(new sw3((uy5) obj3, b2));
                    c9 c9Var = new c9((al) obj2, d31Var2, (byte) 10);
                    this.l = true;
                    if (d45VarB.f0(c9Var, this) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z4) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            case 4:
                up5 up5Var = (up5) obj3;
                boolean z5 = this.l;
                try {
                    if (!z5) {
                        et2.M(obj);
                        nj5 nj5Var = (nj5) obj2;
                        hs1 hs1Var = up5Var.b;
                        this.m = null;
                        this.l = true;
                        if (hs1Var.d(nj5Var, this) == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z5) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    a65Var = nm6Var;
                    break;
                } catch (Throwable th3) {
                    a65Var = new a65(th3);
                }
                if (b65.a(a65Var) != null) {
                    xy5 xy5Var2 = up5Var.m;
                    lp5 lp5VarA = lp5.a((lp5) xy5Var2.getValue(), null, false, false, po5.o, 7);
                    xy5Var2.getClass();
                    xy5Var2.j(null, lp5VarA);
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.l;
                if (!z6) {
                    et2.M(obj);
                    yr5 yr5Var = new yr5((d31) this.m, (rd0) obj3);
                    this.l = true;
                    if (((o82) obj2).invoke(yr5Var, this) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z6) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z7 = this.l;
                try {
                    if (!z7) {
                        et2.M(obj);
                        uk ukVar = (uk) obj2;
                        this.m = null;
                        this.l = true;
                        objI = ukVar.i(this);
                        if (objI == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z7) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                        objI = obj;
                    }
                    a65Var2 = (gz4) objI;
                    break;
                } catch (Throwable th4) {
                    a65Var2 = new a65(th4);
                }
                if (a65Var2 instanceof a65) {
                    a65Var2 = null;
                }
                gz4 gz4Var = (gz4) a65Var2;
                xy5 xy5Var3 = ((r46) obj3).l;
                c46 c46VarA = c46.a((c46) xy5Var3.getValue(), null, false, gz4Var, false, false, null, null, null, 243);
                xy5Var3.getClass();
                xy5Var3.j(null, c46VarA);
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z8 = this.l;
                if (z8) {
                    if (!z8) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xy5 xy5Var4 = (xy5) this.m;
                    et2.M(obj);
                    xy5Var = xy5Var4;
                    objR = obj;
                    xy5Var.i(objR);
                    return nm6Var;
                }
                et2.M(obj);
                r46 r46Var = (r46) obj3;
                xy5Var = (xy5) r46Var.m.n;
                oz5 oz5Var = (oz5) r46Var.b.n;
                wc0 wc0Var = (wc0) obj2;
                String str = wc0Var.b;
                String str2 = wc0Var.c;
                this.m = xy5Var;
                this.l = true;
                str.getClass();
                g11 g11Var2 = null;
                if (!str.equals("about:blank")) {
                    try {
                        a65Var3 = new URI(str).getScheme();
                    } catch (Throwable th5) {
                        a65Var3 = new a65(th5);
                    }
                    if (a65Var3 instanceof a65) {
                        a65Var3 = null;
                    }
                    String str3 = (String) a65Var3;
                    if (q06.V(str3, "http", true) || q06.V(str3, "https", true)) {
                        if (!str.equals("about:blank")) {
                            objR = y75.R(this, new s75(oz5Var, str, str2, g11Var2, (byte) 0), (AiBrowserDatabase) oz5Var.l);
                            if (objR == e31Var) {
                                return e31Var;
                            }
                            xy5Var.i(objR);
                            return nm6Var;
                        }
                    }
                    break;
                } else if (!str.equals("about:blank")) {
                    objR = y75.R(this, new s75(oz5Var, str, str2, g11Var2, (byte) 0), (AiBrowserDatabase) oz5Var.l);
                    if (objR == e31Var) {
                        return e31Var;
                    }
                    xy5Var.i(objR);
                    return nm6Var;
                }
                lw.n("Only loaded web pages can be bookmarked.");
                return null;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                boolean z9 = this.l;
                if (!z9) {
                    et2.M(obj);
                    ra6 ra6Var = (ra6) this.m;
                    m73 m73Var = (m73) obj2;
                    this.l = true;
                    ra6Var.getClass();
                    Object objI2 = et2.i((fp4) obj3, new ha6(ra6Var, m73Var), new ia6(ra6Var, m73Var), this);
                    if (objI2 != e31Var) {
                        objI2 = nm6Var;
                    }
                    if (objI2 != e31Var) {
                        objI2 = nm6Var;
                    }
                    if (objI2 != e31Var) {
                        objI2 = nm6Var;
                    }
                    if (objI2 == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z9) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            case lo8.a /* 9 */:
                et2.M(obj);
                d31 d31Var3 = (d31) this.m;
                ra6 ra6Var2 = (ra6) obj3;
                fp4 fp4Var = (fp4) obj2;
                b86 b86Var = new b86(ra6Var2, fp4Var, g11Var, (byte) 4);
                g31 g31Var = g31.n;
                qp2.U(d31Var3, null, g31Var, b86Var, 1);
                boolean z10 = this.l;
                qp2.U(d31Var3, null, g31Var, new pa6(fp4Var, ra6Var2, z10, (g11) null), 1).j(new t20(ra6Var2, (byte) 2));
                return qp2.U(d31Var3, null, g31Var, new pa6(ra6Var2, fp4Var, z10, (g11) null), 1);
            case lo8.b /* 10 */:
                wg6 wg6Var = (wg6) obj3;
                boolean z11 = this.l;
                try {
                    if (!z11) {
                        et2.M(obj);
                        vg6 vg6Var2 = (vg6) obj2;
                        d45 d45Var = new d45(new b0(new s9(m9.I, vg6Var2.a, null, null, vg6Var2.b, 12), wg6Var.b, null, (byte) 5), (byte) 26);
                        lg lgVar = new lg(wg6Var, (byte) 15);
                        this.m = null;
                        this.l = true;
                        if (d45Var.f0(lgVar, this) == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z11) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    a65Var4 = nm6Var;
                    break;
                } catch (Throwable th6) {
                    a65Var4 = new a65(th6);
                }
                Throwable thA2 = b65.a(a65Var4);
                if (thA2 != null) {
                    if (thA2 instanceof CancellationException) {
                        throw thA2;
                    }
                    xy5 xy5Var5 = wg6Var.c;
                    do {
                        value2 = xy5Var5.getValue();
                        vg6Var = (vg6) value2;
                        message = thA2.getMessage();
                        if (message == null) {
                            message = "Translation failed.";
                        }
                    } while (!xy5Var5.h(value2, vg6.a(vg6Var, null, null, null, false, message, 15)));
                }
                xy5 xy5Var6 = wg6Var.c;
                do {
                    value = xy5Var6.getValue();
                } while (!xy5Var6.h(value, vg6.a((vg6) value, null, null, null, false, null, 23)));
                return nm6Var;
            default:
                boolean z12 = this.l;
                try {
                    if (!z12) {
                        et2.M(obj);
                        nu6 nu6Var = (nu6) obj3;
                        String str4 = (String) obj2;
                        nu6Var.c.b(str4);
                        d14 d14Var = nu6Var.b;
                        this.m = null;
                        this.l = true;
                        Object objC = le8.c(this, new h30(str4, (byte) 25), ((bu6) d14Var.l).a, false, true);
                        if (objC != e31Var) {
                            objC = nm6Var;
                        }
                        if (objC != e31Var) {
                            objC = nm6Var;
                        }
                        if (objC == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z12) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    break;
                } catch (Throwable unused) {
                }
                return nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa5(ra6 ra6Var, fp4 fp4Var, boolean z, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 9;
        this.n = ra6Var;
        this.o = fp4Var;
        this.l = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oa5(Object obj, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
        this.o = obj2;
    }
}
