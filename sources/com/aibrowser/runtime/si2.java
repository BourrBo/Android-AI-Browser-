package com.aibrowser.runtime;

import android.graphics.PathMeasure;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class si2 implements z72 {
    public final /* synthetic */ byte k;

    public /* synthetic */ si2(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        byte b2 = 1;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                za1 za1Var = ui1.a;
                return mk3.a.p;
            case 1:
                return (vz4) ap6.a.getValue();
            case 2:
                return hv2.b;
            case 3:
                return wu2.b;
            case 4:
                return su2.b;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return bv2.b;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return st2.b;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new d83(0, 0);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ux.a;
            case lo8.a /* 9 */:
                return fy.a;
            case lo8.b /* 10 */:
                wg3 wg3Var = new wg3(new zv((byte) 0));
                f81.n(wg3Var);
                se8.b(wg3Var, '-');
                f81.h(wg3Var);
                se8.b(wg3Var, '-');
                c81.f(wg3Var);
                return new z71(wg3Var.build(), b2);
            case 11:
                wg3 wg3Var2 = new wg3(new zv((byte) 0));
                f81.n(wg3Var2);
                f81.h(wg3Var2);
                c81.f(wg3Var2);
                return new z71(wg3Var2.build(), b2);
            case lo8.c /* 12 */:
                return null;
            case 13:
                kh3 kh3Var = new kh3(new zv((byte) 0));
                d81.l(kh3Var);
                se8.b(kh3Var, ':');
                d81.m(kh3Var);
                se8.a(kh3Var, new k82[]{new hn2((byte) 18)}, new hn2((byte) 19));
                return new lh3(kh3Var.build());
            case 14:
                return nm6Var;
            case xb8.e /* 15 */:
                return UUID.randomUUID();
            case 16:
                nn5[] nn5VarArr = new nn5[0];
                if (j06.o0("kotlinx.datetime.MonthBased")) {
                    lw.n("Blank serial names are prohibited");
                    return null;
                }
                hq0 hq0Var = new hq0("kotlinx.datetime.MonthBased");
                co2 co2Var = co2.a;
                hq0Var.a("months", co2.b);
                return new pn5("kotlinx.datetime.MonthBased", s06.b, hq0Var.c.size(), ix.d1(nn5VarArr), hq0Var);
            case 17:
                e11 e11VarJ = qp2.j(iq1.k);
                qp2.u(e11VarJ, null);
                return e11VarJ;
            case 18:
                return dj0.a;
            case 19:
                return gm6.a;
            case 20:
                return new x14("com.aibrowser.core.navigation.OfflinePagesDestination", v24.INSTANCE, new Annotation[0]);
            case 21:
                return new xj0(new r34(new q34()));
            case 22:
                throw new IllegalStateException("External launchers require the Activity-owned host.");
            case 23:
                throw new IllegalStateException("External launchers require the Activity-owned result transport.");
            case 24:
            case 25:
            case 26:
                return nm6Var;
            case 27:
                List listV = qp2.V(new xf6(0, lq1.k));
                mg3 mg3Var = mg3.d;
                mg3Var.getClass();
                return new af4(ng3.k, listV, 0, 0, mg3Var, null);
            case 28:
                return new hh(new PathMeasure());
            default:
                return null;
        }
    }
}
