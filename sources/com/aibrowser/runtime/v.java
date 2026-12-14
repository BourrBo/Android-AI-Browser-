package com.aibrowser.runtime;

import android.view.View;
import android.view.Window;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ v(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        iv ivVarB;
        byte b = 0;
        byte b2 = 1;
        w72Var = null;
        w72 w72Var = null;
        switch (this.k) {
            case 0:
                ((gt3) this.l).b((zs4) this.m);
                return nm6.a;
            case 1:
                ld1 ld1Var = (ld1) this.l;
                bo boVar = (bo) this.m;
                ((vd0) obj).getClass();
                xf0 xf0Var = boVar.e;
                ld1Var.getClass();
                xf0Var.getClass();
                ld1Var.m().a0(xf0Var);
                ld1Var.b = boVar.c;
                return nm6.a;
            case 2:
                m9 m9Var = (m9) this.l;
                k82 k82Var = (k82) this.m;
                ya3 ya3Var = (ya3) obj;
                ya3Var.getClass();
                List list = x8.a;
                u8 u8Var = u8.r;
                ya3Var.N(list.size(), new p8(list, (byte) 2), new p8(list, (byte) 3, false), new mv0(802480018, true, new w8(list, m9Var, k82Var, b)));
                return nm6.a;
            case 3:
                List list2 = (List) this.l;
                o82 o82Var = (o82) this.m;
                ya3 ya3Var2 = (ya3) obj;
                ya3Var2.getClass();
                ya3Var2.N(list2.size(), null, new p8(list2, (byte) 1, false), new mv0(802480018, true, new ij4(list2, o82Var, (byte) 2)));
                return nm6.a;
            case 4:
                h9 h9Var = (h9) this.l;
                i9 i9Var = (i9) this.m;
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                h9Var.b.H(va5Var, i9Var);
                return nm6.a;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                h9 h9Var2 = (h9) this.l;
                k9 k9Var = (k9) this.m;
                va5 va5Var2 = (va5) obj;
                va5Var2.getClass();
                h9Var2.c.H(va5Var2, k9Var);
                return nm6.a;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new hm2((jo4) this.l, new s6((lh) this.m, (byte) 1));
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                cq4 cq4Var = (cq4) this.l;
                cq4Var.setPositionProvider((eq4) this.m);
                cq4Var.r();
                return new sh((byte) 0);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((i63) this.l).e0(((lq3) obj).y0((lq3) this.m));
                return nm6.a;
            case lo8.a /* 9 */:
                od3 od3Var = (od3) this.l;
                ct[] ctVarArr = (ct[]) this.m;
                ((ej1) obj).getClass();
                kc kcVar = new kc(ctVarArr, (byte) 1);
                od3Var.m().a(kcVar);
                return new jl(ctVarArr, od3Var, kcVar, (byte) 1);
            case lo8.b /* 10 */:
                o00 o00Var = (o00) this.l;
                p00 p00Var = (p00) this.m;
                nm6 nm6Var = nm6.a;
                hd6 hd6Var = o00Var.y;
                if (hd6Var != null) {
                    hd6Var.b();
                }
                o00Var.y = null;
                du0 du0Var = p00Var.l;
                if (du0Var != null) {
                    du0Var.V(nm6Var);
                }
                p00Var.l = null;
                return nm6Var;
            case 11:
                x00 x00Var = (x00) this.l;
                ew0 ew0Var = (ew0) this.m;
                u51 u51Var = x00Var.a;
                if (u51Var != null) {
                    u51.i(u51Var, ew0Var.b);
                } else {
                    f44 f44Var = x00Var.b;
                    if (f44Var == null) {
                        lw.r("Unreachable");
                        return null;
                    }
                    v00 v00Var = ew0Var.a;
                    v00Var.getClass();
                    y34 y34Var = new y34(v00Var, new a44(null, v00Var));
                    v00Var.a.add(y34Var);
                    u51.i(f44Var.b().c, y34Var);
                }
                return new b10(x00Var, ew0Var, (byte) 0);
            case lo8.c /* 12 */:
                bb6 bb6Var = (bb6) this.l;
                k82 k82Var2 = (k82) this.m;
                bb6 bb6Var2 = (bb6) obj;
                if (!qp2.o(bb6Var, bb6Var2)) {
                    k82Var2.A(bb6Var2);
                }
                return nm6.a;
            case 13:
                qp2.U((d31) this.l, null, null, new w((s32) obj, (ff6) this.m, null, (byte) 15), 3);
                return nm6.a;
            case 14:
                r50 r50Var = (r50) this.l;
                ArrayList arrayList = (ArrayList) this.m;
                va5 va5Var3 = (va5) obj;
                va5Var3.getClass();
                r50Var.b.I(va5Var3, arrayList);
                return nm6.a;
            case xb8.e /* 15 */:
                r50 r50Var2 = (r50) this.l;
                s50 s50Var = (s50) this.m;
                va5 va5Var4 = (va5) obj;
                va5Var4.getClass();
                r50Var2.b.H(va5Var4, s50Var);
                return nm6.a;
            case 16:
                f74 f74Var = (f74) this.l;
                ed0 ed0Var = (ed0) this.m;
                k63 k63Var = (k63) obj;
                k63Var.b();
                zm1.B(k63Var, f74Var.b, ed0Var, 0.0f, null, 60);
                return nm6.a;
            case 17:
                ((q70) this.l).a.j((g01) this.m);
                return nm6.a;
            case 18:
                View view = (View) this.l;
                ga0 ga0Var = (ga0) this.m;
                ((ej1) obj).getClass();
                oh1 oh1Var = (oh1) hn5.I(new fz1(hn5.L(view, new o20((byte) 8)), true, th.o));
                Window window = oh1Var != null ? oh1Var.getWindow() : null;
                if (window != null) {
                    ga0Var.getClass();
                    window.addFlags(8192);
                    ivVarB = ga0Var.b(new s6(window, (byte) 11));
                } else {
                    ivVarB = ga0Var.b(new s6(view.getRootView(), (byte) 10));
                }
                return new ze(ivVarB, (byte) 7);
            case 19:
                ku3 ku3Var = (ku3) this.l;
                ku3 ku3Var2 = (ku3) this.m;
                s32 s32Var = (s32) obj;
                s32Var.getClass();
                if (s32Var.b() && !((Boolean) ku3Var.getValue()).booleanValue()) {
                    ku3Var2.setValue(bb6.a((bb6) ku3Var2.getValue(), null, fo2.d(0, ((bb6) ku3Var2.getValue()).a.l.length()), 5));
                }
                ku3Var.setValue(Boolean.valueOf(s32Var.b()));
                return nm6.a;
            case 20:
                fx3 fx3Var = (fx3) this.l;
                ku3 ku3Var3 = (ku3) this.m;
                bb6 bb6Var3 = (bb6) obj;
                bb6Var3.getClass();
                ku3Var3.setValue(bb6Var3);
                fx3Var.a.A(bb6Var3.a.l);
                return nm6.a;
            case 21:
                ku3 ku3Var4 = (ku3) this.l;
                uk ukVar = (uk) this.m;
                x90 x90Var = (x90) obj;
                if (x90Var != null && ukVar != null) {
                    w72Var = new w72(ukVar, x90Var);
                }
                ku3Var4.setValue(w72Var);
                return nm6.a;
            case 22:
                r46 r46Var = (r46) this.l;
                String str = (String) this.m;
                String str2 = (String) obj;
                str2.getClass();
                if (!j06.o0(str2)) {
                    str = str2;
                }
                r46.k(r46Var, str, null, 6);
                return nm6.a;
            case 23:
                uk ukVar2 = (uk) this.l;
                od3 od3Var2 = (od3) this.m;
                ((ej1) obj).getClass();
                if (ukVar2 == null) {
                    return new sh((byte) 1);
                }
                kc kcVar2 = new kc(ukVar2, (byte) 2);
                od3Var2.m().a(kcVar2);
                if (od3Var2.m().i.compareTo(cd3.o) >= 0) {
                    ukVar2.n(true);
                }
                return new jl(od3Var2, kcVar2, ukVar2, (byte) 2);
            case 24:
                uk ukVar3 = (uk) this.l;
                k82 k82Var3 = (k82) this.m;
                aa0 aa0Var = (aa0) obj;
                aa0Var.getClass();
                if (!(aa0Var instanceof z90)) {
                    if (!(aa0Var instanceof y90)) {
                        bv1.p();
                        return null;
                    }
                    k82Var3.A(((y90) aa0Var).a);
                } else if (ukVar3 != null) {
                    ukVar3.j(((z90) aa0Var).a);
                }
                return nm6.a;
            case 25:
                cp cpVar = (cp) this.l;
                r46 r46Var2 = (r46) this.m;
                wc0 wc0Var = (wc0) obj;
                wc0Var.getClass();
                String str3 = wc0Var.a;
                cpVar.h(str3);
                xy5 xy5Var = r46Var2.k;
                xy5 xy5Var2 = r46Var2.j;
                if (wc0Var.g) {
                    Iterable iterable = (Iterable) xy5Var2.getValue();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : iterable) {
                        if (!qp2.o(((wc0) obj2).a, str3)) {
                            arrayList2.add(obj2);
                        }
                    }
                    xy5Var2.j(null, arrayList2);
                    if (qp2.o(xy5Var.getValue(), str3)) {
                        wc0 wc0Var2 = (wc0) is0.O0((List) xy5Var2.getValue());
                        xy5Var.i(wc0Var2 != null ? wc0Var2.a : null);
                    }
                } else {
                    qp2.U(b91.D(r46Var2), null, null, new p46(r46Var2, wc0Var, null, (byte) 0), 3);
                }
                xy5 xy5Var3 = r46Var2.l;
                xy5Var3.j(null, c46.a((c46) xy5Var3.getValue(), null, false, null, false, false, null, null, null, 254));
                return nm6.a;
            case 26:
                m46 m46Var = (m46) this.l;
                k36 k36Var = (k36) this.m;
                k73 k73Var = (k73) obj;
                k73Var.getClass();
                List list3 = m46Var.a.a;
                qc0 qc0Var = qc0.r;
                k73Var.c.a(list3.size(), new i73(new p8(list3, (byte) 4), k73.e, new p8(list3, (byte) 5, false), new mv0(-1117249557, true, new w8(list3, m46Var, k36Var, b2))));
                return nm6.a;
            case 27:
                pa0 pa0Var = (pa0) this.l;
                k82 k82Var4 = (k82) this.m;
                aa0 aa0Var2 = (aa0) obj;
                aa0Var2.getClass();
                if (aa0Var2 instanceof z90) {
                    uk ukVar4 = pa0Var.d;
                    if (ukVar4 != null) {
                        ukVar4.j(((z90) aa0Var2).a);
                    }
                } else {
                    if (!(aa0Var2 instanceof y90)) {
                        bv1.p();
                        return null;
                    }
                    k82Var4.A(((y90) aa0Var2).a);
                }
                return nm6.a;
            case 28:
                li1 li1Var = (li1) this.l;
                ld1 ld1Var2 = (ld1) this.m;
                ((IOException) obj).getClass();
                synchronized (li1Var) {
                    ld1Var2.g();
                }
                return nm6.a;
            default:
                fk1 fk1Var = (fk1) this.l;
                gk1 gk1Var = (gk1) this.m;
                va5 va5Var5 = (va5) obj;
                va5Var5.getClass();
                fk1Var.b.P(va5Var5, gk1Var);
                return nm6.a;
        }
    }
}
