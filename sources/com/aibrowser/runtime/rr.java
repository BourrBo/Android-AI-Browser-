package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rr implements k33, b73 {
    public final /* synthetic */ byte k;
    public Object l;
    public Object m;
    public Object n;
    public Object o;
    public Object p;

    public rr(gv0 gv0Var) {
        this.k = (byte) 4;
        this.l = is0.k1(gv0Var.a);
        this.m = is0.k1(gv0Var.b);
        this.n = is0.k1(gv0Var.c);
        List list = (List) gv0Var.f.getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new s6((gh4) it.next(), (byte) 15));
        }
        this.o = arrayList;
        List list2 = (List) gv0Var.g.getValue();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new fv0((s91) it2.next(), (byte) 0));
        }
        this.p = arrayList2;
    }

    public void a(uj ujVar, gy2 gy2Var) {
        ((ArrayList) this.m).add(new gh4(ujVar, gy2Var));
    }

    @Override // com.aibrowser.runtime.k33
    public void b() {
        ((zz) this.m).b();
        zz zzVar = (zz) this.n;
        ((HashMap) zzVar.m).put((cv3) this.o, new un((jn) is0.Z0((ArrayList) this.p)));
    }

    public void c(xx1 xx1Var, gy2 gy2Var) {
        ((ArrayList) this.o).add(new f8(xx1Var, gy2Var, (byte) 19));
    }

    public gv0 d() {
        return new gv0(gd8.a((ArrayList) this.l), gd8.a((ArrayList) this.m), gd8.a((ArrayList) this.n), gd8.a((ArrayList) this.o), gd8.a((ArrayList) this.p));
    }

    public void e() {
        i("GET", null);
    }

    @Override // com.aibrowser.runtime.k33
    public k33 f(aq0 aq0Var, cv3 cv3Var) {
        return ((zz) this.l).f(aq0Var, cv3Var);
    }

    public void g(String str, String str2) {
        str2.getClass();
        fe2 fe2Var = (fe2) this.n;
        fe2Var.getClass();
        ki6.g(str);
        ki6.h(str2, str);
        fe2Var.f(str);
        ki6.a(fe2Var, str, str2);
    }

    @Override // com.aibrowser.runtime.b73
    public Object getValue() {
        gs6 gs6Var = (gs6) this.p;
        if (gs6Var != null) {
            return gs6Var;
        }
        u51 u51Var = new u51(((gk3) this.m).l.f(), ((gk3) this.n).l.d(), ((gk3) this.o).l.e());
        gy2 gy2Var = (gy2) this.l;
        gy2Var.getClass();
        String strQ = gy2Var.q();
        if (strQ == null) {
            lw.n("Local and anonymous classes can not be ViewModels");
            return null;
        }
        gs6 gs6VarT = u51Var.t(gy2Var, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strQ));
        this.p = gs6VarT;
        return gs6VarT;
    }

    @Override // com.aibrowser.runtime.k33
    public void h(cv3 cv3Var, Object obj) {
        ((zz) this.l).h(cv3Var, obj);
    }

    public void i(String str, w45 w45Var) {
        str.getClass();
        if (str.length() <= 0) {
            lw.n("method.isEmpty() == true");
            return;
        }
        if (w45Var == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("QUERY") || str.equals("REPORT")) {
                lw.e(ps4.l("method ", str, " must have a request body."));
                return;
            }
        } else if (!uk8.b(str)) {
            lw.e(ps4.l("method ", str, " must not have a request body."));
            return;
        }
        this.m = str;
        this.o = w45Var;
    }

    public void j(String str) {
        str.getClass();
        if (q06.c0(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (q06.c0(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        yh2 yh2Var = new yh2();
        yh2Var.d(null, str);
        this.l = yh2Var.b();
    }

    @Override // com.aibrowser.runtime.k33
    public void k(cv3 cv3Var, dq0 dq0Var) {
        ((zz) this.l).k(cv3Var, dq0Var);
    }

    @Override // com.aibrowser.runtime.k33
    public l33 l(cv3 cv3Var) {
        return ((zz) this.l).l(cv3Var);
    }

    @Override // com.aibrowser.runtime.k33
    public void n(cv3 cv3Var, aq0 aq0Var, cv3 cv3Var2) {
        ((zz) this.l).n(cv3Var, aq0Var, cv3Var2);
    }

    public String toString() {
        String str;
        switch (this.k) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                StringBuilder sb = new StringBuilder("KmVersionRequirement(kind=");
                v23 v23Var = (v23) this.l;
                if (v23Var == null) {
                    qp2.m0("kind");
                    throw null;
                }
                sb.append(v23Var);
                sb.append(", level=");
                u23 u23Var = (u23) this.m;
                if (u23Var == null) {
                    qp2.m0("level");
                    throw null;
                }
                sb.append(u23Var);
                sb.append(", version=");
                t23 t23Var = (t23) this.p;
                if (t23Var == null) {
                    qp2.m0("version");
                    throw null;
                }
                sb.append(t23Var);
                sb.append(", errorCode=");
                sb.append((Integer) this.n);
                sb.append(", message=");
                return l8.j(sb, (String) this.o, ')');
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            default:
                return super.toString();
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                String str2 = (String) this.p;
                StringBuilder sb2 = new StringBuilder("since ");
                sb2.append((br6) this.l);
                sb2.append(' ');
                sb2.append((fd1) this.n);
                Integer num = (Integer) this.o;
                if (num != null) {
                    str = " error " + num.intValue();
                } else {
                    str = "";
                }
                sb2.append(str);
                sb2.append(str2 != null ? ": ".concat(str2) : "");
                return sb2.toString();
        }
    }

    public /* synthetic */ rr(boolean z) {
        this.k = (byte) 6;
    }

    public rr(br6 br6Var, cx4 cx4Var, fd1 fd1Var, Integer num, String str) {
        this.k = (byte) 7;
        cx4Var.getClass();
        this.l = br6Var;
        this.m = cx4Var;
        this.n = fd1Var;
        this.o = num;
        this.p = str;
    }

    public rr(gy2 gy2Var, gk3 gk3Var, gk3 gk3Var2, gk3 gk3Var3) {
        this.k = (byte) 8;
        gy2Var.getClass();
        this.l = gy2Var;
        this.m = gk3Var;
        this.n = gk3Var2;
        this.o = gk3Var3;
    }

    public rr(e12 e12Var, nr0 nr0Var) {
        this.k = (byte) 3;
        e12Var.getClass();
        this.l = new yf((byte) 4);
        lq5 lq5VarF = y75.f(1, Integer.MAX_VALUE, kd0.k);
        this.m = lq5VarF;
        g11 g11Var = null;
        this.n = new n16(lq5VarF, new b0((byte) 4, g11Var, this));
        vx5 vx5VarU = qp2.U(nr0Var, null, g31.l, new w(e12Var, this, g11Var, (byte) 20), 1);
        vx5VarU.j(new f0(this, (byte) 22));
        this.o = vx5VarU;
        this.p = new d45((Object) new w((byte) 19, g11Var, (Object) this), (byte) 26);
    }

    public rr(lc lcVar, oz5 oz5Var, oz5 oz5Var2, gm2 gm2Var, oz5 oz5Var3) {
        this.k = (byte) 2;
        this.l = lcVar;
        this.m = oz5Var;
        this.n = oz5Var2;
        this.o = gm2Var;
        this.p = oz5Var3;
    }

    public rr(byte b) {
        this.k = b;
        switch (b) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                this.p = tq1.a;
                this.m = "GET";
                this.n = new fe2();
                break;
            default:
                this.l = new ArrayList();
                this.m = new ArrayList();
                this.n = new ArrayList();
                this.o = new ArrayList();
                this.p = new ArrayList();
                break;
        }
    }

    public /* synthetic */ rr(byte b, boolean z) {
        this.k = b;
    }

    public rr(zz zzVar, zz zzVar2, cv3 cv3Var, ArrayList arrayList) {
        this.k = (byte) 1;
        this.m = zzVar;
        this.n = zzVar2;
        this.o = cv3Var;
        this.p = arrayList;
        this.l = zzVar;
    }

    public rr(o82 o82Var, k82 k82Var, p82 p82Var, z72 z72Var, o oVar) {
        this.k = (byte) 0;
        o82Var.getClass();
        k82Var.getClass();
        p82Var.getClass();
        z72Var.getClass();
        this.l = o82Var;
        this.m = k82Var;
        this.n = p82Var;
        this.o = z72Var;
        this.p = oVar;
    }
}
