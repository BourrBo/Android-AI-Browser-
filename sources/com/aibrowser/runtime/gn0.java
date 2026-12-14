package com.aibrowser.runtime;

import android.view.View;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gn0 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gn0(Object obj, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                gn0 gn0Var = new gn0((byte) 0, g11Var, (hn0) obj2);
                gn0Var.m = obj;
                return gn0Var;
            case 1:
                gn0 gn0Var2 = new gn0((byte) 1, g11Var, (List) obj2);
                gn0Var2.m = obj;
                return gn0Var2;
            case 2:
                return new gn0((o82) this.m, (e51) obj2, g11Var, (byte) 2);
            case 3:
                gn0 gn0Var3 = new gn0((byte) 3, g11Var, (o61) obj2);
                gn0Var3.m = obj;
                return gn0Var3;
            case 4:
                return new gn0((gt3) this.m, (ku3) obj2, g11Var, (byte) 4);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new gn0((vy5) this.m, (kr3) obj2, g11Var, (byte) 5);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                gn0 gn0Var4 = new gn0((byte) 6, g11Var, (bi) obj2);
                gn0Var4.m = obj;
                return gn0Var4;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                gn0 gn0Var5 = new gn0((byte) 7, g11Var, (up5) obj2);
                gn0Var5.m = obj;
                return gn0Var5;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new gn0((xu5) this.m, (z2) obj2, g11Var, (byte) 8);
            default:
                return new gn0((y05) this.m, (View) obj2, g11Var, (byte) 9);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((gn0) create((du4) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((gn0) create((s51) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((gn0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 3:
                return ((gn0) create((ho3) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 4:
                return ((gn0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((gn0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31.k;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((gn0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((gn0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ((gn0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((gn0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a8  */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object a65Var;
        Object objO0;
        long j;
        byte b = this.k;
        byte b2 = 3;
        int i = 2;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        Object obj2 = this.n;
        byte b3 = 1;
        g11 g11Var = null;
        switch (b) {
            case 0:
                du4 du4Var = (du4) this.m;
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    this.m = null;
                    this.l = true;
                    return ((hn0) obj2).b(du4Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    s51 s51Var = (s51) this.m;
                    this.l = true;
                    return ds3.i.o((List) obj2, s51Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z2) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.l;
                if (z3) {
                    if (z3) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                o82 o82Var = (o82) this.m;
                Object obj3 = ((e51) obj2).b;
                this.l = true;
                Object objInvoke = o82Var.invoke(obj3, this);
                return objInvoke == e31Var ? e31Var : objInvoke;
            case 3:
                boolean z4 = this.l;
                if (!z4) {
                    et2.M(obj);
                    ho3 ho3Var = (ho3) this.m;
                    this.l = true;
                    return ((o61) obj2).d(ho3Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z4) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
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
                ArrayList arrayList = new ArrayList();
                lq5 lq5Var = ((gt3) this.m).a;
                bs1 bs1Var = new bs1(arrayList, (ku3) obj2, (byte) 4);
                this.l = true;
                lq5Var.f0(bs1Var, this);
                return e31Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.l;
                if (z6) {
                    if (!z6) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        et2.M(obj);
                    }
                    return null;
                }
                et2.M(obj);
                vy5 vy5Var = (vy5) this.m;
                mv mvVar = new mv((kr3) obj2, b2);
                this.l = true;
                if (vy5Var.f0(mvVar, this) == e31Var) {
                    return e31Var;
                }
                lw.m();
                return null;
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
                bi biVar = (bi) obj2;
                lq5 lq5Var2 = biVar.y.a;
                bs1 bs1Var2 = new bs1(biVar, d31Var, (byte) 5);
                this.l = true;
                lq5Var2.f0(bs1Var2, this);
                return e31Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                up5 up5Var = (up5) obj2;
                xy5 xy5Var = up5Var.m;
                boolean z8 = this.l;
                try {
                    if (!z8) {
                        et2.M(obj);
                        di diVar = up5Var.e;
                        this.m = null;
                        this.l = true;
                        diVar.getClass();
                        za1 za1Var = ui1.a;
                        objO0 = qp2.o0(qa1.m, new ci(diVar, null), this);
                        if (objO0 == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z8) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                        objO0 = obj;
                    }
                    a65Var = (sa5) objO0;
                    break;
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
                if (!(a65Var instanceof a65)) {
                    lp5 lp5VarA = lp5.a((lp5) xy5Var.getValue(), (sa5) a65Var, false, false, null, 14);
                    xy5Var.getClass();
                    xy5Var.j(null, lp5VarA);
                }
                if (b65.a(a65Var) == null) {
                    return nm6Var;
                }
                lp5 lp5VarA2 = lp5.a((lp5) xy5Var.getValue(), null, false, false, po5.o, 7);
                xy5Var.getClass();
                xy5Var.j(null, lp5VarA2);
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                xu5 xu5Var = (xu5) this.m;
                boolean z9 = this.l;
                if (z9) {
                    if (!z9) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                    xu5Var.a();
                    return nm6Var;
                }
                et2.M(obj);
                if (xu5Var == null) {
                    return nm6Var;
                }
                su5 su5VarA = xu5Var.b().a();
                xu5Var.b().getClass();
                z2 z2Var = (z2) obj2;
                int iOrdinal = su5VarA.ordinal();
                long j2 = Long.MAX_VALUE;
                if (iOrdinal == 0) {
                    j = 4000;
                } else if (iOrdinal == 1) {
                    j = 10000;
                } else {
                    if (iOrdinal != 2) {
                        lw.q();
                        return null;
                    }
                    j = Long.MAX_VALUE;
                }
                if (z2Var == null) {
                    j2 = j;
                } else {
                    hc hcVar = (hc) z2Var;
                    if (j >= 2147483647L) {
                        j2 = j;
                    } else {
                        int iA = x78.a(hcVar.a, (int) j, 3);
                        if (iA != Integer.MAX_VALUE) {
                            j2 = iA;
                        }
                    }
                }
                this.l = true;
                if (he.x(j2, this) == e31Var) {
                    return e31Var;
                }
                xu5Var.a();
                return nm6Var;
            default:
                y05 y05Var = (y05) this.m;
                View view = (View) obj2;
                boolean z10 = this.l;
                try {
                    if (!z10) {
                        et2.M(obj);
                        this.l = true;
                        Object objT = b91.t(y05Var.u, new v51(i, g11Var, b3), this);
                        if (objT != e31Var) {
                            objT = nm6Var;
                        }
                        if (objT == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z10) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    if (hx6.a(view) != y05Var) {
                        return nm6Var;
                    }
                    view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    return nm6Var;
                } catch (Throwable th2) {
                    if (hx6.a(view) == y05Var) {
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    }
                    throw th2;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gn0(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
    }
}
