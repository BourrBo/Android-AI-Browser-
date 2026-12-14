package com.aibrowser.runtime;

import android.net.Uri;
import android.os.Build;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public Object m;
    public Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(hv hvVar, vs vsVar, cd3 cd3Var, boolean z, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 6;
        this.m = hvVar;
        this.n = vsVar;
        this.o = cd3Var;
        this.l = z;
    }

    private final Object e(Object obj) {
        Object a65Var;
        Object value;
        ml4 ml4Var;
        String message;
        Object value2;
        pl4 pl4Var = (pl4) this.n;
        xy5 xy5Var = pl4Var.e;
        boolean z = this.l;
        try {
            if (!z) {
                et2.M(obj);
                ll4 ll4Var = (ll4) this.o;
                tk4 tk4Var = pl4Var.c;
                this.m = null;
                this.l = true;
                za1 za1Var = ui1.a;
                obj = qp2.o0(qa1.m, new q6(tk4Var, ll4Var, (g11) null, (byte) 9), this);
                e31 e31Var = e31.k;
                if (obj == e31Var) {
                    return e31Var;
                }
            } else {
                if (!z) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
            }
            a65Var = (wk4) obj;
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (!(a65Var instanceof a65)) {
            wk4 wk4Var = (wk4) a65Var;
            wk4 wk4Var2 = pl4Var.g;
            if (wk4Var2 != null) {
                wk4Var2.close();
            }
            pl4Var.g = wk4Var;
            do {
                value2 = xy5Var.getValue();
            } while (!xy5Var.h(value2, ml4.a((ml4) value2, wk4Var.n, null, null, false, null, false, false, null, 1018)));
        }
        Throwable thA = b65.a(a65Var);
        if (thA != null) {
            do {
                value = xy5Var.getValue();
                ml4Var = (ml4) value;
                message = thA.getMessage();
                if (message == null) {
                    message = "The PDF could not be opened.";
                }
            } while (!xy5Var.h(value, ml4.a(ml4Var, 0, null, null, false, null, false, false, message, 510)));
        }
        return nm6.a;
    }

    private final Object h(Object obj) {
        Object a65Var;
        Object value;
        ml4 ml4Var;
        String message;
        Object value2;
        Object value3;
        pl4 pl4Var = (pl4) this.o;
        boolean z = this.l;
        try {
            if (!z) {
                et2.M(obj);
                wk4 wk4Var = (wk4) this.n;
                this.m = null;
                this.l = true;
                wk4Var.getClass();
                za1 za1Var = ui1.a;
                obj = qp2.o0(qa1.m, new y(wk4Var, null), this);
                e31 e31Var = e31.k;
                if (obj == e31Var) {
                    return e31Var;
                }
            } else {
                if (!z) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
            }
            a65Var = (String) obj;
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (!(a65Var instanceof a65)) {
            String str = (String) a65Var;
            if (j06.o0(str)) {
                xy5 xy5Var = pl4Var.e;
                do {
                    value3 = xy5Var.getValue();
                } while (!xy5Var.h(value3, ml4.a((ml4) value3, 0, null, null, false, null, false, false, "This PDF has no embedded text for AI.", 383)));
            } else {
                p9 p9Var = pl4Var.d;
                xy5 xy5Var2 = pl4Var.e;
                String str2 = ((ml4) xy5Var2.getValue()).b;
                String str3 = pl4Var.j;
                boolean z2 = pl4Var.k;
                str2.getClass();
                p9Var.getClass();
                p9Var.a.j(null, new o9(str2, str3, j06.J0(100000, str), z2));
                do {
                    value2 = xy5Var2.getValue();
                } while (!xy5Var2.h(value2, ml4.a((ml4) value2, 0, null, null, false, null, false, true, null, 639)));
            }
        }
        Throwable thA = b65.a(a65Var);
        if (thA != null) {
            xy5 xy5Var3 = pl4Var.e;
            do {
                value = xy5Var3.getValue();
                ml4Var = (ml4) value;
                message = thA.getMessage();
                if (message == null) {
                    message = "PDF text extraction failed.";
                }
            } while (!xy5Var3.h(value, ml4.a(ml4Var, 0, null, null, false, null, false, false, message, 383)));
        }
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                return new y((gt3) this.m, (zs4) this.n, (gj1) obj2, g11Var, (byte) 0);
            case 1:
                y yVar = new y((ha) this.n, (o9) obj2, g11Var, (byte) 1);
                yVar.m = obj;
                return yVar;
            case 2:
                return new y((o82) this.m, this.n, (d31) obj2, g11Var, (byte) 2);
            case 3:
                y yVar2 = new y((z72) this.n, (o82) obj2, g11Var, (byte) 3);
                yVar2.m = obj;
                return yVar2;
            case 4:
                y yVar3 = new y((p82) this.n, (ac) obj2, g11Var, (byte) 4);
                yVar3.m = obj;
                return yVar3;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                y yVar4 = new y((q82) this.n, (ac) obj2, g11Var, (byte) 5);
                yVar4.m = obj;
                return yVar4;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new y((hv) this.m, (vs) this.n, (cd3) obj2, this.l, g11Var);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new y((hv) this.m, (rd3) this.n, (vs) obj2, g11Var, (byte) 7);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                y yVar5 = new y((xu) this.n, (qt) obj2, g11Var, (byte) 8);
                yVar5.m = obj;
                return yVar5;
            case lo8.a /* 9 */:
                return new y((x70) this.m, (qz3) this.n, (f8) obj2, g11Var, (byte) 9);
            case lo8.b /* 10 */:
                return new y((m46) this.m, (av5) this.n, (r46) obj2, g11Var, (byte) 10);
            case 11:
                y yVar6 = new y((dt2) this.n, (im1) obj2, g11Var, (byte) 11);
                yVar6.m = obj;
                return yVar6;
            case lo8.c /* 12 */:
                y yVar7 = new y((yt0) this.n, (wg4) obj2, g11Var, (byte) 12);
                yVar7.m = obj;
                return yVar7;
            case 13:
                y yVar8 = new y((db1) this.n, (o82) obj2, g11Var, (byte) 13);
                yVar8.m = obj;
                return yVar8;
            case 14:
                return new y((db1) this.m, (qu3) this.n, (o82) obj2, g11Var, (byte) 14);
            case xb8.e /* 15 */:
                y yVar9 = new y((s12) this.n, (f12) obj2, g11Var, (byte) 15);
                yVar9.m = obj;
                return yVar9;
            case 16:
                y yVar10 = new y((p82) this.n, (lg) obj2, g11Var, (byte) 16);
                yVar10.m = obj;
                return yVar10;
            case 17:
                return new y((gt3) this.m, (mo2) this.n, (gj1) obj2, g11Var, (byte) 17);
            case 18:
                return new y((String) this.n, (d53) obj2, g11Var, (byte) 18);
            case 19:
                y yVar11 = new y((h53) this.n, (String) obj2, g11Var, (byte) 19);
                yVar11.m = obj;
                return yVar11;
            case 20:
                y yVar12 = new y((j24) this.n, (Uri) obj2, g11Var, (byte) 20);
                yVar12.m = obj;
                return yVar12;
            case 21:
                return new y((z24) this.n, (String) obj2, g11Var, (byte) 21);
            case 22:
                y yVar13 = new y((rd0) this.n, (bg4) obj2, g11Var, (byte) 22);
                yVar13.m = obj;
                return yVar13;
            case 23:
                return new y((wk4) obj2, g11Var);
            case 24:
                y yVar14 = new y((pl4) this.n, (ll4) obj2, g11Var, (byte) 24);
                yVar14.m = obj;
                return yVar14;
            case 25:
                y yVar15 = new y((wk4) this.n, (pl4) obj2, g11Var, (byte) 25);
                yVar15.m = obj;
                return yVar15;
            case 26:
                return new y((m15) this.n, (qp4) obj2, g11Var, (byte) 26);
            case 27:
                y yVar16 = new y((zz4) this.n, (yi2) obj2, g11Var, (byte) 27);
                yVar16.m = obj;
                return yVar16;
            case 28:
                y yVar17 = new y((String) this.n, (s85) obj2, g11Var, (byte) 28);
                yVar17.m = obj;
                return yVar17;
            default:
                return new y((x75) this.m, (String) this.n, (s85) obj2, g11Var, (byte) 29);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 3:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 4:
                return ((y) create((yk3) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return ((y) create((gh4) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ((y) create((up5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.a /* 9 */:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.b /* 10 */:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 11:
                return ((y) create((yr5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.c /* 12 */:
                return ((y) create((uf6) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 13:
                return ((y) create((je5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 14:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case xb8.e /* 15 */:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 16:
                return ((y) create(obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 17:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 18:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 19:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 20:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 21:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 22:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 23:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 24:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 25:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 26:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 27:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 28:
                return ((y) create((uf6) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((y) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:378:0x07ac  */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object a65Var;
        Object value;
        Object value2;
        fa faVar;
        String message;
        Object objP;
        Object a65Var2;
        Object a65Var3;
        Integer numE;
        String string;
        b53 b53Var;
        Object a65Var4;
        Object objO0;
        Object a65Var5;
        Object value3;
        i24 i24Var;
        String message2;
        Object value4;
        Object objB;
        xy5 xy5Var;
        Object objE;
        wk4 wk4Var;
        bv3 bv3Var;
        m15 m15Var;
        Object objA;
        byte b = this.k;
        cd3 cd3Var = cd3.o;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    gt3 gt3Var = (gt3) this.m;
                    zs4 zs4Var = (zs4) this.n;
                    this.l = true;
                    if (gt3Var.a(zs4Var, this) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                gj1 gj1Var = (gj1) obj2;
                if (gj1Var == null) {
                    return nm6Var;
                }
                gj1Var.a();
                return nm6Var;
            case 1:
                ha haVar = (ha) this.n;
                boolean z2 = this.l;
                try {
                    if (!z2) {
                        et2.M(obj);
                        o9 o9Var = (o9) obj2;
                        sj3 sj3Var = haVar.b;
                        s9 s9Var = new s9(m9.l, "Summarize the shared page.", null, o9Var, null, 20);
                        sj3Var.getClass();
                        d45 d45Var = new d45(new b0(s9Var, sj3Var, null, (byte) 5), (byte) 26);
                        ga gaVar = new ga(haVar, (byte) 1);
                        this.m = null;
                        this.l = true;
                        if (d45Var.f0(gaVar, this) == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z2) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    a65Var = nm6Var;
                    break;
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
                Throwable thA = b65.a(a65Var);
                if (thA != null) {
                    if (thA instanceof CancellationException) {
                        throw thA;
                    }
                    xy5 xy5Var2 = haVar.c;
                    do {
                        value2 = xy5Var2.getValue();
                        faVar = (fa) value2;
                        message = thA.getMessage();
                        if (message == null) {
                            message = "Summary generation failed.";
                        }
                    } while (!xy5Var2.h(value2, fa.a(faVar, null, null, false, message, 7)));
                }
                xy5 xy5Var3 = haVar.c;
                do {
                    value = xy5Var3.getValue();
                } while (!xy5Var3.h(value, fa.a((fa) value, null, null, false, null, 11)));
                return nm6Var;
            case 2:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    o82 o82Var = (o82) this.m;
                    Object obj3 = this.n;
                    this.l = true;
                    if (o82Var.invoke(obj3, this) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                qp2.u((d31) obj2, new mb());
                return nm6Var;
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
                d31 d31Var = (d31) this.m;
                m15 m15Var2 = new m15();
                d45 d45VarB = fo2.B((z72) this.n);
                rb rbVar = new rb(m15Var2, d31Var, (o82) obj2, (byte) 0);
                this.l = true;
                return d45VarB.f0(rbVar, this) == e31Var ? e31Var : nm6Var;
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
                yk3 yk3Var = (yk3) this.m;
                p82 p82Var = (p82) this.n;
                xb xbVar = ((ac) obj2).m;
                this.l = true;
                return p82Var.f(xbVar, yk3Var, this) == e31Var ? e31Var : nm6Var;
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
                gh4 gh4Var = (gh4) this.m;
                yk3 yk3Var2 = (yk3) gh4Var.k;
                Object obj4 = gh4Var.l;
                q82 q82Var = (q82) this.n;
                xb xbVar2 = ((ac) obj2).m;
                this.l = true;
                return q82Var.F(xbVar2, yk3Var2, obj4, this) == e31Var ? e31Var : nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z7 = this.l;
                vs vsVar = (vs) this.n;
                hi4 hi4Var = vsVar.g;
                et2.M(obj);
                hv hvVar = (hv) this.m;
                if (qp2.o(hvVar, av.a) || qp2.o(hvVar, fv.a)) {
                    hi4Var.setValue(Boolean.FALSE);
                    vsVar.h.setValue(null);
                    vsVar.a.a();
                    vsVar.b.a();
                }
                if ((hvVar instanceof dv) && !vsVar.a() && ((cd3) obj2) == cd3Var) {
                    if (((dv) hvVar).a && z7 && !((Boolean) hi4Var.getValue()).booleanValue()) {
                        hi4Var.setValue(Boolean.TRUE);
                        vsVar.b(hvVar, z7);
                    } else {
                        o32.a(vsVar.c);
                    }
                }
                return nm6Var;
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
                if (!(((hv) this.m) instanceof yu)) {
                    return nm6Var;
                }
                rd3 rd3Var = (rd3) this.n;
                sc scVar = new sc((byte) 2, null, (vs) obj2);
                this.l = true;
                return vp2.u(rd3Var, cd3Var, scVar, this) == e31Var ? e31Var : nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                up5 up5Var = (up5) this.m;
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
                xu xuVar = (xu) this.n;
                boolean z10 = ((qt) obj2).c;
                this.m = null;
                this.l = true;
                up5Var.getClass();
                return up5Var.g(new char[0][], new tp5(up5Var, xuVar, z10, null), this) == e31Var ? e31Var : nm6Var;
            case lo8.a /* 9 */:
                x70 x70Var = (x70) this.m;
                boolean z11 = this.l;
                if (z11) {
                    if (z11) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                j01 j01Var = x70Var.y;
                v70 v70Var = new v70(x70Var, (qz3) this.n, (f8) obj2);
                this.l = true;
                j01Var.getClass();
                c15 c15Var = (c15) v70Var.a();
                if (c15Var == null || j01.g1(j01Var, c15Var, 0L, 0L, 3)) {
                    objP = nm6Var;
                } else {
                    jl0 jl0Var = new jl0(1, vp2.n(this));
                    jl0Var.t();
                    g01 g01Var = new g01(v70Var, jl0Var);
                    q70 q70Var = j01Var.D;
                    nu3 nu3Var = q70Var.a;
                    c15 c15Var2 = (c15) v70Var.a();
                    if (c15Var2 == null) {
                        jl0Var.resumeWith(nm6Var);
                    } else {
                        jl0Var.v(new v(q70Var, g01Var, (byte) 17));
                        yn2 yn2VarR = et2.R(0, nu3Var.m);
                        int i = yn2VarR.k;
                        int i2 = yn2VarR.l;
                        if (i <= i2) {
                            while (true) {
                                c15 c15Var3 = (c15) ((g01) nu3Var.k[i2]).a.a();
                                if (c15Var3 != null) {
                                    c15 c15VarG = c15Var2.g(c15Var3);
                                    if (c15VarG.equals(c15Var2)) {
                                        nu3Var.a(i2 + 1, g01Var);
                                    } else if (!c15VarG.equals(c15Var3)) {
                                        CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                        int i3 = nu3Var.m - 1;
                                        if (i3 <= i2) {
                                            while (true) {
                                                ((g01) nu3Var.k[i2]).b.q(cancellationException);
                                                if (i3 != i2) {
                                                    i3++;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (i2 != i) {
                                    i2--;
                                } else {
                                    nu3Var.a(0, g01Var);
                                }
                            }
                        } else {
                            nu3Var.a(0, g01Var);
                        }
                        if (!j01Var.G) {
                            j01Var.h1(0L);
                        }
                    }
                    objP = jl0Var.p();
                    if (objP != e31Var) {
                        objP = nm6Var;
                    }
                }
                return objP == e31Var ? e31Var : nm6Var;
            case lo8.b /* 10 */:
                boolean z12 = this.l;
                if (!z12) {
                    et2.M(obj);
                    String str = ((m46) this.m).n;
                    if (str == null) {
                        return nm6Var;
                    }
                    av5 av5Var = (av5) this.n;
                    this.l = true;
                    if (av5.b(av5Var, str, this) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z12) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                r46.k((r46) obj2, null, null, 6);
                return nm6Var;
            case 11:
                boolean z13 = this.l;
                if (z13) {
                    if (z13) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                yr5 yr5Var = (yr5) this.m;
                ((dt2) this.n).j(new f0(yr5Var, (byte) 23));
                this.l = true;
                return ((im1) obj2).invoke(yr5Var, this) == e31Var ? e31Var : nm6Var;
            case lo8.c /* 12 */:
                boolean z14 = this.l;
                if (z14) {
                    if (z14) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                uf6 uf6Var = (uf6) this.m;
                mg mgVar = new mg((yt0) this.n, (wg4) obj2, null, (byte) 2);
                this.l = true;
                Object objD = uf6Var.d(tf6.k, mgVar, this);
                return objD == e31Var ? e31Var : objD;
            case 13:
                hi4 hi4Var2 = ((db1) this.n).d;
                boolean z15 = this.l;
                try {
                    if (!z15) {
                        et2.M(obj);
                        je5 je5Var = (je5) this.m;
                        hi4Var2.setValue(Boolean.TRUE);
                        this.l = true;
                        if (((o82) obj2).invoke(je5Var, this) == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z15) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    hi4Var2.setValue(Boolean.FALSE);
                    return nm6Var;
                } catch (Throwable th2) {
                    hi4Var2.setValue(Boolean.FALSE);
                    throw th2;
                }
            case 14:
                boolean z16 = this.l;
                if (z16) {
                    if (z16) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                db1 db1Var = (db1) this.m;
                wu3 wu3Var = db1Var.c;
                cb1 cb1Var = db1Var.b;
                qu3 qu3Var = (qu3) this.n;
                y yVar = new y(db1Var, (o82) obj2, null, (byte) 13);
                this.l = true;
                wu3Var.getClass();
                return qp2.E(new d9(qu3Var, wu3Var, yVar, cb1Var, (g11) null), this) == e31Var ? e31Var : nm6Var;
            case xb8.e /* 15 */:
                d31 d31Var2 = (d31) this.m;
                boolean z17 = this.l;
                if (!z17) {
                    et2.M(obj);
                    this.m = null;
                    this.l = true;
                    return ((s12) this.n).f(d31Var2, (f12) obj2, this) == e31Var ? e31Var : nm6Var;
                }
                if (z17) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                boolean z18 = this.l;
                if (!z18) {
                    et2.M(obj);
                    Object obj5 = this.m;
                    this.l = true;
                    return ((p82) this.n).f((lg) obj2, obj5, this) == e31Var ? e31Var : nm6Var;
                }
                if (z18) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                boolean z19 = this.l;
                if (!z19) {
                    et2.M(obj);
                    gt3 gt3Var2 = (gt3) this.m;
                    mo2 mo2Var = (mo2) this.n;
                    this.l = true;
                    if (gt3Var2.a(mo2Var, this) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z19) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                gj1 gj1Var2 = (gj1) obj2;
                if (gj1Var2 == null) {
                    return nm6Var;
                }
                gj1Var2.a();
                return nm6Var;
            case 18:
                d53 d53Var = (d53) obj2;
                boolean z20 = this.l;
                if (!z20) {
                    et2.M(obj);
                    Set set = f53.e;
                    try {
                        a65Var2 = ap8.b((String) this.n);
                        break;
                    } catch (Throwable th3) {
                        a65Var2 = new a65(th3);
                    }
                    if (a65Var2 instanceof a65) {
                        a65Var2 = null;
                    }
                    f53 f53Var = (f53) a65Var2;
                    if (f53Var != null) {
                        String str2 = f53Var.a;
                        str2.getClass();
                        yh2 yh2Var = new yh2();
                        yh2Var.d(null, str2);
                        zh2 zh2VarB = yh2Var.b();
                        r34 r34VarF = rk7.f(d53Var.a, zh2VarB, hw2.w(f53Var.b), true, f53Var.d);
                        int i4 = w45.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        ev2 ev2VarA = gu2.a(f53Var.c);
                        ev2VarA.getClass();
                        String strJ0 = j06.J0(80, j06.K0(is0.L0(qp2.W(Build.MANUFACTURER, Build.MODEL), " ", null, null, null, 62)).toString());
                        if (j06.o0(strJ0)) {
                            strJ0 = "Android device";
                        }
                        ev2 ev2VarA2 = gu2.a(strJ0);
                        ev2VarA2.getClass();
                        String string2 = new yu2(linkedHashMap).toString();
                        im3 im3VarA = d53.e;
                        Charset charset = ho0.a;
                        if (im3VarA != null) {
                            Charset charsetA = im3.a(im3VarA);
                            if (charsetA == null) {
                                try {
                                    im3VarA = oq8.a(im3VarA + "; charset=utf-8");
                                } catch (IllegalArgumentException unused) {
                                    im3VarA = null;
                                }
                            } else {
                                charset = charsetA;
                            }
                        }
                        byte[] bytes = string2.getBytes(charset);
                        bytes.getClass();
                        int length = bytes.length;
                        kz6.b(bytes.length, 0L, length);
                        v45 v45Var = new v45(im3VarA, length, bytes);
                        rr rrVar = new rr((byte) 6);
                        zh2 zh2VarI = zh2VarB.i("/v1/pair");
                        if (zh2VarI != null) {
                            rrVar.l = zh2VarI;
                            rrVar.g("Accept", "application/json");
                            rrVar.i("POST", v45Var);
                            t55 t55VarE = new sz4(r34VarF, new t45(rrVar)).e();
                            v55 v55Var = t55VarE.q;
                            try {
                                d53.c(t55VarE.k.a, zh2VarB);
                                if (t55VarE.n != 201 || v55Var.a() > 16384) {
                                    throw new IOException("Private server rejected pairing.");
                                }
                                String strB = d53.b(v55Var, 16384L);
                                t55VarE.close();
                                try {
                                    a65Var3 = gu2.g(d53.d.c(strB));
                                } catch (Throwable th4) {
                                    a65Var3 = new a65(th4);
                                }
                                Throwable thA2 = b65.a(a65Var3);
                                if (thA2 != null) {
                                    throw new IOException("Private server returned an invalid pairing response.", thA2);
                                }
                                yu2 yu2Var = (yu2) a65Var3;
                                eu2 eu2Var = (eu2) yu2Var.get("protocol_version");
                                if (eu2Var == null || (numE = gu2.e(gu2.h(eu2Var))) == null || numE.intValue() != 1) {
                                    lw.u("Private server uses an unsupported pairing protocol.");
                                } else {
                                    eu2 eu2Var2 = (eu2) yu2Var.get("access_token");
                                    String strA = eu2Var2 != null ? gu2.h(eu2Var2).a() : null;
                                    if (strA == null || (string = j06.K0(strA).toString()) == null || string.length() <= 0 || string.length() > 4096 || j06.g0(string, '\r') || j06.g0(string, '\n')) {
                                        string = null;
                                    }
                                    if (string != null) {
                                        eu2 eu2Var3 = (eu2) yu2Var.get("server_name");
                                        String strA2 = eu2Var3 != null ? gu2.h(eu2Var3).a() : null;
                                        if (strA2 == null) {
                                            strA2 = "";
                                        }
                                        String strJ1 = j06.J0(100, j06.K0(strA2).toString());
                                        if (j06.o0(strJ1)) {
                                            strJ1 = "AI Browser Private Search";
                                        }
                                        b53 b53Var2 = new b53(string, strJ1);
                                        rr rrVar2 = new rr((byte) 6);
                                        zh2 zh2VarI2 = zh2VarB.i("/config");
                                        if (zh2VarI2 != null) {
                                            rrVar2.l = zh2VarI2;
                                            rrVar2.g("Accept", "application/json");
                                            rrVar2.g("Authorization", "Bearer ".concat(string));
                                            rrVar2.e();
                                            t55 t55VarE2 = new sz4(r34VarF, new t45(rrVar2)).e();
                                            v55 v55Var2 = t55VarE2.q;
                                            try {
                                                d53.c(t55VarE2.k.a, zh2VarB);
                                                if (!t55VarE2.A || v55Var2.a() > 262144) {
                                                    throw new IOException("Paired server search configuration is unavailable.");
                                                }
                                                m7 m7Var = m7.a;
                                                gi5 gi5VarA = m7.a(d53.b(v55Var2, 262144L));
                                                if (gi5VarA == null) {
                                                    throw new IOException("Paired server is not a compatible AI Browser Search service.");
                                                }
                                                if (j06.o0(gi5VarA.a)) {
                                                    throw new IOException("Paired server identity is invalid.");
                                                }
                                                t55VarE2.close();
                                                this.m = b53Var2;
                                                this.l = true;
                                                if (d53Var.a(f53Var, string, this) == e31Var) {
                                                    return e31Var;
                                                }
                                                b53Var = b53Var2;
                                            } catch (Throwable th5) {
                                                try {
                                                    throw th5;
                                                } catch (Throwable th6) {
                                                    t60.r(t55VarE2, th5);
                                                    throw th6;
                                                }
                                            }
                                        } else {
                                            lw.r("Invalid config path.");
                                        }
                                    } else {
                                        lw.u("Private server did not issue a valid device credential.");
                                    }
                                }
                                break;
                            } catch (Throwable th7) {
                                try {
                                    throw th7;
                                } catch (Throwable th8) {
                                    t60.r(t55VarE, th7);
                                    throw th8;
                                }
                            }
                        } else {
                            lw.r("Invalid pairing path.");
                        }
                        break;
                    } else {
                        lw.u("This is not a valid AI Browser private-server pairing code.");
                    }
                    return null;
                }
                if (!z20) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b53Var = (b53) this.m;
                et2.M(obj);
                return b53Var.b;
            case 19:
                h53 h53Var = (h53) this.n;
                boolean z21 = this.l;
                try {
                    if (!z21) {
                        et2.M(obj);
                        String str3 = (String) obj2;
                        d53 d53Var2 = h53Var.b;
                        this.m = null;
                        this.l = true;
                        za1 za1Var = ui1.a;
                        objO0 = qp2.o0(qa1.m, new y(str3, d53Var2, null, (byte) 18), this);
                        if (objO0 == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z21) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                        objO0 = obj;
                    }
                    a65Var4 = (String) objO0;
                    break;
                } catch (Throwable th9) {
                    a65Var4 = new a65(th9);
                }
                Throwable thA3 = b65.a(a65Var4);
                if (thA3 == null) {
                    h53Var.c.j(null, new g53(ps4.l("Connected securely to ", (String) a65Var4, ". AI Browser Search is now the default."), 5, null));
                    return nm6Var;
                }
                xy5 xy5Var4 = h53Var.c;
                String message3 = thA3.getMessage();
                if (message3 == null) {
                    message3 = "Private server pairing failed.";
                }
                xy5Var4.j(null, new g53(null, 3, message3));
                return nm6Var;
            case 20:
                j24 j24Var = (j24) this.n;
                xy5 xy5Var5 = j24Var.d;
                boolean z22 = this.l;
                try {
                    if (!z22) {
                        et2.M(obj);
                        Uri uri = (Uri) obj2;
                        jc jcVar = j24Var.b;
                        this.m = null;
                        this.l = true;
                        objB = jcVar.b(uri, this);
                        if (objB == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z22) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                        objB = obj;
                    }
                    a65Var5 = (String) objB;
                    break;
                } catch (Throwable th10) {
                    a65Var5 = new a65(th10);
                }
                if (!(a65Var5 instanceof a65)) {
                    String str4 = (String) a65Var5;
                    do {
                        value4 = xy5Var5.getValue();
                    } while (!xy5Var5.h(value4, i24.a((i24) value4, str4, j06.o0(str4), null, 17)));
                }
                Throwable thA4 = b65.a(a65Var5);
                if (thA4 == null) {
                    return nm6Var;
                }
                do {
                    value3 = xy5Var5.getValue();
                    i24Var = (i24) value3;
                    message2 = thA4.getMessage();
                    if (message2 == null) {
                        message2 = "Text recognition failed.";
                    }
                } while (!xy5Var5.h(value3, i24.a(i24Var, null, false, message2, 11)));
                return nm6Var;
            case 21:
                boolean z23 = this.l;
                if (!z23) {
                    et2.M(obj);
                    z24 z24Var = (z24) this.n;
                    xy5Var = z24Var.d;
                    this.m = xy5Var;
                    this.l = true;
                    objE = z24Var.b.E((String) obj2, this);
                    if (objE == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z23) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xy5 xy5Var6 = (xy5) this.m;
                    et2.M(obj);
                    xy5Var = xy5Var6;
                    objE = obj;
                }
                a34 a34Var = new a34(false, (l24) objE);
                xy5Var.getClass();
                xy5Var.j(null, a34Var);
                return nm6Var;
            case 22:
                boolean z24 = this.l;
                if (z24) {
                    if (z24) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                d31 d31Var3 = (d31) this.m;
                fn0 fn0VarY = rl3.y((rd0) this.n);
                c9 c9Var = new c9((bg4) obj2, d31Var3, (byte) 6);
                this.l = true;
                return fn0VarY.f0(c9Var, this) == e31Var ? e31Var : nm6Var;
            case 23:
                boolean z25 = this.l;
                if (!z25) {
                    et2.M(obj);
                    wk4Var = (wk4) obj2;
                    bv3 bv3Var2 = wk4Var.m;
                    this.m = bv3Var2;
                    this.n = wk4Var;
                    this.l = true;
                    if (bv3Var2.a(this) == e31Var) {
                        return e31Var;
                    }
                    bv3Var = bv3Var2;
                } else {
                    if (!z25) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wk4Var = (wk4) this.n;
                    bv3Var = (bv3) this.m;
                    et2.M(obj);
                }
                try {
                    String strY = new sa4().y(wk4Var.k);
                    strY.getClass();
                    return j06.J0(80000, j06.K0(strY).toString());
                } finally {
                    bv3Var.b(null);
                }
            case 24:
                return e(obj);
            case 25:
                return h(obj);
            case 26:
                boolean z26 = this.l;
                if (!z26) {
                    et2.M(obj);
                    m15Var = (m15) this.n;
                    this.m = m15Var;
                    this.l = true;
                    objA = ((qp4) obj2).a(this);
                    if (objA == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z26) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    m15Var = (m15) this.m;
                    et2.M(obj);
                    objA = obj;
                }
                m15Var.k = objA;
                return nm6Var;
            case 27:
                yi2 yi2Var = (yi2) obj2;
                zz4 zz4Var = (zz4) this.n;
                d31 d31Var4 = (d31) this.m;
                boolean z27 = this.l;
                if (z27) {
                    if (z27) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                vb1 vb1VarD = tm7.a(yi2Var, qp2.r(d31Var4, (u21) zz4Var.a.c.getValue(), new xz4(zz4Var, yi2Var, null, (byte) 1), 2)).d();
                this.m = null;
                this.l = true;
                Object objG = vb1VarD.G(this);
                return objG == e31Var ? e31Var : objG;
            case 28:
                boolean z28 = this.l;
                if (z28) {
                    if (z28) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                uf6 uf6Var2 = (uf6) this.m;
                String str5 = (String) this.n;
                p50 p50Var = new p50((s85) obj2, (byte) 3);
                this.l = true;
                Object objB2 = uf6Var2.b(str5, p50Var, this);
                return objB2 == e31Var ? e31Var : objB2;
            default:
                boolean z29 = this.l;
                if (z29) {
                    if (z29) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                x75 x75Var = (x75) this.m;
                y yVar2 = new y((String) this.n, (s85) obj2, null, (byte) 28);
                this.l = true;
                Object objM = x75Var.m(true, yVar2, this);
                return objM == e31Var ? e31Var : objM;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(wk4 wk4Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 23;
        this.o = wk4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(Object obj, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
        this.o = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(Object obj, Object obj2, Object obj3, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
    }
}
