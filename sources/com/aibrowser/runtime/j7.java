package com.aibrowser.runtime;

import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j7 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public Object m;
    public /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(wk4 wk4Var, String str, pl4 pl4Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 8;
        this.o = wk4Var;
        this.n = str;
        this.p = pl4Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.p;
        Object obj3 = this.o;
        switch (b) {
            case 0:
                return new j7((String) this.n, (String) obj3, (u95) obj2, g11Var, (byte) 0);
            case 1:
                j7 j7Var = new j7((k82) this.n, (og) obj3, (lc3) obj2, g11Var, (byte) 1);
                j7Var.m = obj;
                return j7Var;
            case 2:
                return new j7((r46) this.n, (cp) obj3, (ku3) obj2, g11Var, (byte) 2);
            case 3:
                return new j7((sw0) this.m, (ScrollCaptureSession) this.n, (Rect) obj3, (Consumer) obj2, g11Var, (byte) 3);
            case 4:
                j7 j7Var2 = new j7((m15) obj3, (jm1) obj2, g11Var, (byte) 4);
                j7Var2.n = obj;
                return j7Var2;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                j7 j7Var3 = new j7((j7) this.n, (tm1) obj3, (c74) obj2, g11Var, (byte) 5);
                j7Var3.m = obj;
                return j7Var3;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                j7 j7Var4 = new j7((tm1) this.n, (ql1) obj3, (c74) obj2, g11Var, (byte) 6);
                j7Var4.m = obj;
                return j7Var4;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                j7 j7Var5 = new j7((m15) obj3, (f12) obj2, g11Var, (byte) 7);
                j7Var5.n = ((rn0) obj).a;
                return j7Var5;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                j7 j7Var6 = new j7((wk4) obj3, (String) this.n, (pl4) obj2, g11Var);
                j7Var6.m = obj;
                return j7Var6;
            case lo8.a /* 9 */:
                j7 j7Var7 = new j7((x75) this.n, (jl0) obj3, (l41) obj2, g11Var, (byte) 9);
                j7Var7.m = obj;
                return j7Var7;
            case lo8.b /* 10 */:
                return new j7((rl5) this.m, (m15) this.n, (m15) obj3, (l15) obj2, g11Var, (byte) 10);
            case 11:
                j7 j7Var8 = new j7((fp4) this.n, (p82) obj3, (k82) obj2, g11Var, (byte) 11);
                j7Var8.m = obj;
                return j7Var8;
            default:
                return new j7((d86) this.m, (ra6) this.n, (fp4) obj3, (m73) obj2, g11Var, (byte) 12);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((j7) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                ((j7) create((lh) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31.k;
            case 2:
                return ((j7) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 3:
                return ((j7) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 4:
                return ((j7) create((k82) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return ((j7) create((zb) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((j7) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                Object obj3 = ((rn0) obj).a;
                j7 j7Var = new j7((m15) this.o, (f12) this.p, (g11) obj2, (byte) 7);
                j7Var.n = obj3;
                return j7Var.invokeSuspend(nm6Var);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ((j7) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.a /* 9 */:
                return ((j7) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.b /* 10 */:
                return ((j7) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 11:
                return ((j7) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((j7) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:158:0x0333  */
    /* JADX WARN: Code duplicated, block: B:235:0x0582 A[Catch: all -> 0x05a6, TRY_LEAVE, TryCatch #1 {all -> 0x05a6, blocks: (B:233:0x0575, B:235:0x0582, B:238:0x058a, B:241:0x0598, B:245:0x05a9, B:246:0x05b0), top: B:255:0x0575 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x058a A[Catch: all -> 0x05a6, TRY_ENTER, TryCatch #1 {all -> 0x05a6, blocks: (B:233:0x0575, B:235:0x0582, B:238:0x058a, B:241:0x0598, B:245:0x05a9, B:246:0x05b0), top: B:255:0x0575 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x0597  */
    /* JADX WARN: Code duplicated, block: B:241:0x0598 A[Catch: all -> 0x05a6, TRY_LEAVE, TryCatch #1 {all -> 0x05a6, blocks: (B:233:0x0575, B:235:0x0582, B:238:0x058a, B:241:0x0598, B:245:0x05a9, B:246:0x05b0), top: B:255:0x0575 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x05a9 A[Catch: all -> 0x05a6, TRY_ENTER, TryCatch #1 {all -> 0x05a6, blocks: (B:233:0x0575, B:235:0x0582, B:238:0x058a, B:241:0x0598, B:245:0x05a9, B:246:0x05b0), top: B:255:0x0575 }] */
    /* JADX WARN: Code duplicated, block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:171:0x0359 -> B:172:0x035b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:173:0x035e -> B:174:0x0361). Please report as a decompilation issue!!! */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        zh2 zh2VarB;
        Object objZ;
        t55 t55VarE;
        zh2 zh2Var;
        v55 v55Var;
        r46 r46Var;
        Object objB;
        Object objA;
        k82 k82Var;
        Object obj2;
        k82 k82Var2;
        m15 m15Var;
        rl1 rl1Var;
        Object objC;
        m15 m15Var2;
        m15 m15Var3;
        Object a65Var;
        Object value;
        ml4 ml4Var;
        String message;
        Object value2;
        Object objO0;
        g11 g11Var;
        Object objO1;
        zb6 zb6Var;
        Object objE;
        long j;
        qs3 qs3Var;
        pb6 pb6Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.p;
        Object obj4 = this.o;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                u95 u95Var = (u95) obj3;
                String str = (String) this.n;
                boolean z = this.l;
                lq1 lq1Var = lq1.k;
                if (!z) {
                    et2.M(obj);
                    if (str.length() >= 2) {
                        kg5.n.getClass();
                        String strH = wz7.h((String) obj4);
                        if (strH == null) {
                            lw.n("Required value was null.");
                            return null;
                        }
                        String strConcat = strH.concat("/autocompleter");
                        yh2 yh2Var = new yh2();
                        yh2Var.d(null, strConcat);
                        yh2 yh2VarG = yh2Var.b().g();
                        yh2VarG.a("q", j06.J0(200, str));
                        zh2VarB = yh2VarG.b();
                        rr rrVar = new rr((byte) 6);
                        rrVar.l = zh2VarB;
                        rrVar.g("Accept", "application/json");
                        rrVar.e();
                        t45 t45Var = new t45(rrVar);
                        oz5 oz5Var = (oz5) u95Var.l;
                        this.m = zh2VarB;
                        this.l = true;
                        objZ = oz5Var.z(strH, t45Var, this);
                        if (objZ == e31Var) {
                            return e31Var;
                        }
                        t55VarE = ((sz4) objZ).e();
                        zh2Var = t55VarE.k.a;
                        u95Var.getClass();
                        if (u95.V(zh2Var, zh2VarB)) {
                            throw new IOException("Private search suggestions redirected to another origin.");
                        }
                        if (t55VarE.A) {
                            v55Var = t55VarE.q;
                            if (v55Var.a() > 131072) {
                                m7 m7Var = m7.a;
                                List listC = m7.c(u95.W(v55Var, 131072L));
                                t55VarE.close();
                                return listC;
                            }
                        }
                        t55VarE.close();
                    }
                } else {
                    if (!z) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zh2 zh2Var2 = (zh2) this.m;
                    et2.M(obj);
                    zh2VarB = zh2Var2;
                    objZ = obj;
                    t55VarE = ((sz4) objZ).e();
                    try {
                        zh2Var = t55VarE.k.a;
                        u95Var.getClass();
                        if (u95.V(zh2Var, zh2VarB)) {
                            throw new IOException("Private search suggestions redirected to another origin.");
                        }
                        if (t55VarE.A) {
                            v55Var = t55VarE.q;
                            if (v55Var.a() > 131072) {
                                m7 m7Var2 = m7.a;
                                List listC2 = m7.c(u95.W(v55Var, 131072L));
                                t55VarE.close();
                                return listC2;
                            }
                        }
                        t55VarE.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            t60.r(t55VarE, th);
                            throw th2;
                        }
                    }
                }
                return lq1Var;
            case 1:
                boolean z2 = this.l;
                if (z2) {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        et2.M(obj);
                    }
                    return null;
                }
                et2.M(obj);
                z6 z6Var = new z6((lh) this.m, (k82) this.n, (og) obj4, (lc3) obj3, null, (byte) 2);
                this.l = true;
                if (qp2.E(z6Var, this) == e31Var) {
                    return e31Var;
                }
                bv1.t();
                return null;
            case 2:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    r46Var = (r46) this.n;
                    Set set = uc0.a;
                    List list = ((m46) ((ku3) obj3).getValue()).a.a;
                    this.m = r46Var;
                    this.l = true;
                    objB = ((cp) obj4).b(list, this);
                    if (objB == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r46 r46Var2 = (r46) this.m;
                    et2.M(obj);
                    r46Var = r46Var2;
                    objB = obj;
                }
                List list2 = (List) objB;
                xy5 xy5Var = r46Var.l;
                list2.getClass();
                if (list2.isEmpty()) {
                    xy5Var.j(null, c46.a((c46) xy5Var.getValue(), null, false, null, false, false, null, null, "Open and load at least one readable standard tab first.", 127));
                    return nm6Var;
                }
                ArrayList arrayList = new ArrayList(js0.p0(list2, 10));
                int i = 0;
                for (Object obj5 : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        qp2.l0();
                        throw null;
                    }
                    gz4 gz4Var = (gz4) obj5;
                    StringBuilder sbP = ps4.p("[Source ", i2, "]\nTitle: ");
                    sbP.append(gz4Var.b);
                    sbP.append("\nURL: ");
                    sbP.append(gz4Var.a);
                    sbP.append('\n');
                    sbP.append(j06.J0(20000, gz4Var.c));
                    arrayList.add(sbP.toString());
                    i = i2;
                }
                String strL0 = is0.L0(arrayList, "\n\n", null, null, null, 62);
                p9 p9Var = r46Var.f;
                String str2 = "Research across " + list2.size() + " open tabs";
                p9Var.getClass();
                p9Var.a.j(null, new o9(str2, null, j06.J0(100000, strL0), false));
                xy5Var.j(null, c46.a((c46) xy5Var.getValue(), null, false, null, false, false, g80.k, null, null, 95));
                return nm6Var;
            case 3:
                boolean z4 = this.l;
                if (!z4) {
                    et2.M(obj);
                    sw0 sw0Var = (sw0) this.m;
                    ScrollCaptureSession scrollCaptureSession = (ScrollCaptureSession) this.n;
                    Rect rect = (Rect) obj4;
                    zn2 zn2Var = new zn2(rect.left, rect.top, rect.right, rect.bottom);
                    this.l = true;
                    objA = sw0Var.a(scrollCaptureSession, zn2Var, this);
                    if (objA == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z4) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                    objA = obj;
                }
                ((Consumer) obj3).accept(wm7.b((zn2) objA));
                return nm6Var;
            case 4:
                m15 m15Var4 = (m15) obj4;
                boolean z5 = this.l;
                if (!z5) {
                    et2.M(obj);
                    k82Var = (k82) this.n;
                    obj2 = m15Var4.k;
                    if (!(obj2 instanceof ql1) || (obj2 instanceof nl1)) {
                        return nm6Var;
                    }
                    ol1 ol1Var = obj2 instanceof ol1 ? (ol1) obj2 : null;
                    if (ol1Var != null) {
                        k82Var.A(ol1Var);
                    }
                    rd0 rd0Var = ((jm1) obj3).E;
                    if (rd0Var != null) {
                        this.n = k82Var;
                        this.m = m15Var4;
                        this.l = true;
                        objC = rd0Var.c(this);
                        if (objC == e31Var) {
                            return e31Var;
                        }
                        k82Var2 = k82Var;
                        m15Var = m15Var4;
                    } else {
                        k82Var2 = k82Var;
                        m15Var = m15Var4;
                        rl1Var = null;
                    }
                    m15Var.k = rl1Var;
                    k82Var = k82Var2;
                    obj2 = m15Var4.k;
                    if (obj2 instanceof ql1) {
                        return nm6Var;
                    }
                    return nm6Var;
                }
                if (!z5) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m15 m15Var5 = (m15) this.m;
                k82 k82Var3 = (k82) this.n;
                et2.M(obj);
                k82Var2 = k82Var3;
                m15Var = m15Var5;
                objC = obj;
                rl1Var = (rl1) objC;
                m15Var.k = rl1Var;
                k82Var = k82Var2;
                obj2 = m15Var4.k;
                if (obj2 instanceof ql1) {
                    return nm6Var;
                }
                return nm6Var;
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
                zb zbVar = (zb) this.m;
                j7 j7Var = (j7) this.n;
                gl1 gl1Var = new gl1(zbVar, (tm1) obj4, (c74) obj3);
                this.l = true;
                return j7Var.invoke(gl1Var, this) == e31Var ? e31Var : nm6Var;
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
                d31 d31Var = (d31) this.m;
                p82 p82Var = ((tm1) this.n).W;
                long jH = sq6.h(1.0f, ((ql1) obj4).a);
                c74 c74Var = (c74) obj3;
                oj0 oj0Var = sm1.a;
                Float f = new Float(c74Var == c74.k ? sq6.e(jH) : sq6.d(jH));
                this.l = true;
                return p82Var.f(d31Var, f, this) == e31Var ? e31Var : nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                Object obj6 = this.n;
                boolean z8 = this.l;
                if (!z8) {
                    et2.M(obj);
                    m15Var2 = (m15) obj4;
                    boolean z9 = obj6 instanceof qn0;
                    if (!z9) {
                        m15Var2.k = obj6;
                    }
                    f12 f12Var = (f12) obj3;
                    if (!z9) {
                        return nm6Var;
                    }
                    pn0 pn0Var = obj6 instanceof pn0 ? (pn0) obj6 : null;
                    Throwable th3 = pn0Var != null ? pn0Var.a : null;
                    if (th3 != null) {
                        throw th3;
                    }
                    Object obj7 = m15Var2.k;
                    if (obj7 != null) {
                        if (obj7 == b91.e) {
                            obj7 = null;
                        }
                        this.n = null;
                        this.m = m15Var2;
                        this.l = true;
                        if (f12Var.d(obj7, this) == e31Var) {
                            return e31Var;
                        }
                        m15Var3 = m15Var2;
                    }
                    m15Var2.k = b91.g;
                    return nm6Var;
                }
                if (!z8) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m15Var3 = (m15) this.m;
                et2.M(obj);
                m15Var2 = m15Var3;
                m15Var2.k = b91.g;
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                pl4 pl4Var = (pl4) obj3;
                boolean z10 = this.l;
                try {
                    if (!z10) {
                        et2.M(obj);
                        wk4 wk4Var = (wk4) obj4;
                        String str3 = (String) this.n;
                        this.m = null;
                        this.l = true;
                        wk4Var.getClass();
                        za1 za1Var = ui1.a;
                        objO0 = qp2.o0(qa1.m, new z6(str3, wk4Var, (g11) null, (byte) 6), this);
                        if (objO0 == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z10) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                        objO0 = obj;
                    }
                    a65Var = (List) objO0;
                    break;
                } catch (Throwable th4) {
                    a65Var = new a65(th4);
                }
                if (!(a65Var instanceof a65)) {
                    List list3 = (List) a65Var;
                    xy5 xy5Var2 = pl4Var.e;
                    do {
                        value2 = xy5Var2.getValue();
                    } while (!xy5Var2.h(value2, ml4.a((ml4) value2, 0, null, null, false, list3, false, false, null, 927)));
                }
                Throwable thA = b65.a(a65Var);
                if (thA == null) {
                    return nm6Var;
                }
                xy5 xy5Var3 = pl4Var.e;
                do {
                    value = xy5Var3.getValue();
                    ml4Var = (ml4) value;
                    message = thA.getMessage();
                    if (message == null) {
                        message = "PDF search failed.";
                    }
                } while (!xy5Var3.h(value, ml4.a(ml4Var, 0, null, null, false, null, false, false, message, 479)));
                return nm6Var;
            case lo8.a /* 9 */:
                boolean z11 = this.l;
                if (!z11) {
                    et2.M(obj);
                    s21 s21VarB0 = ((d31) this.m).w().b0(hq3.m);
                    s21VarB0.getClass();
                    w21 w21Var = (w21) s21VarB0;
                    x75 x75Var = (x75) this.n;
                    u21 u21VarL = t60.L(w21Var, new rf6(w21Var));
                    u21 u21VarT = u21VarL.T(new yc6(u21VarL, x75Var.i));
                    g11Var = (jl0) obj4;
                    this.m = g11Var;
                    this.l = true;
                    objO1 = qp2.o0(u21VarT, (l41) obj3, this);
                    if (objO1 == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z11) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    g11 g11Var2 = (g11) this.m;
                    et2.M(obj);
                    g11Var = g11Var2;
                    objO1 = obj;
                }
                g11Var.resumeWith(objO1);
                return nm6Var;
            case lo8.b /* 10 */:
                m15 m15Var6 = (m15) obj4;
                m15 m15Var7 = (m15) this.n;
                l15 l15Var = (l15) obj3;
                rl5 rl5Var = (rl5) this.m;
                cm5 cm5Var = rl5Var.k;
                boolean z12 = this.l;
                if (!z12) {
                    et2.M(obj);
                    fo4 fo4Var = rl5Var.E;
                    if (fo4Var != null) {
                        CharSequence charSequence = (CharSequence) m15Var7.k;
                        long j2 = ((zb6) m15Var6.k).a;
                        this.l = true;
                        objE = fo4Var.e(charSequence, j2, this);
                        if (objE == e31Var) {
                            return e31Var;
                        }
                    } else {
                        zb6Var = null;
                    }
                    if (zb6Var != null) {
                        return nm6Var;
                    }
                    j = zb6Var.a;
                    if (!zb6.b(j, m15Var6.k) || (qs3Var = (qs3) cm5Var.c.e(l15Var.k)) == null || qs3Var.e() != m15Var7.k || (pb6Var = (pb6) qs3Var.c.a()) == null) {
                        return nm6Var;
                    }
                    int i3 = (int) (j >> 32);
                    pk5 pk5Var = new pk5(xt7.a(pb6Var, i3), i3, l15Var.k);
                    int i4 = (int) (j & 4294967295L);
                    i55 i55VarA = xt7.a(pb6Var, i4);
                    long j3 = l15Var.k;
                    qk5 qk5Var = new qk5(pk5Var, new pk5(i55VarA, i4, j3), false);
                    lt3 lt3Var = pi3.a;
                    lt3 lt3Var2 = new lt3();
                    lt3Var2.i(j3, qk5Var);
                    cm5Var.k.setValue(lt3Var2);
                    rl5Var.n.A(qk5Var);
                    rl5Var.B = null;
                    return nm6Var;
                }
                if (!z12) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                objE = obj;
                zb6Var = (zb6) objE;
                if (zb6Var != null) {
                    return nm6Var;
                }
                j = zb6Var.a;
                return zb6.b(j, m15Var6.k) ? nm6Var : nm6Var;
            case 11:
                fp4 fp4Var = (fp4) this.n;
                boolean z13 = this.l;
                if (!z13) {
                    et2.M(obj);
                    b56 b56Var = new b56((d31) this.m, new ys4(fp4Var), (p82) obj4, (k82) obj3, null);
                    this.l = true;
                    return he.j(fp4Var, b56Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z13) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z14 = this.l;
                if (z14) {
                    if (z14) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                d86 d86Var = (d86) this.m;
                gt3 gt3Var = d86Var.I;
                ra6 ra6Var = (ra6) this.n;
                fp4 fp4Var2 = (fp4) obj4;
                w76 w76Var = new w76(d86Var, (byte) 11);
                this.l = true;
                ra6Var.getClass();
                sa6 sa6Var = new sa6(gt3Var, ra6Var, null);
                vq5 vq5Var = new vq5((m73) obj3, ra6Var, w76Var, (byte) 6);
                oj0 oj0Var2 = f56.a;
                Object objE2 = qp2.E(new z6(fp4Var2, sa6Var, vq5Var, new ys4(fp4Var2), null, (byte) 10), this);
                if (objE2 != e31Var) {
                    objE2 = nm6Var;
                }
                if (objE2 != e31Var) {
                    objE2 = nm6Var;
                }
                if (objE2 != e31Var) {
                    objE2 = nm6Var;
                }
                if (objE2 != e31Var) {
                    objE2 = nm6Var;
                }
                return objE2 == e31Var ? e31Var : nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j7(m15 m15Var, Object obj, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.o = m15Var;
        this.p = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j7(Object obj, Object obj2, Object obj3, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
        this.o = obj2;
        this.p = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j7(Object obj, Object obj2, Object obj3, Object obj4, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
        this.p = obj4;
    }
}
