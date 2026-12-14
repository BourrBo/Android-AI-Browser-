package com.aibrowser.runtime;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kg implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ kg(k82 k82Var, String str, String str2, String str3, String str4) {
        this.k = (byte) 2;
        this.p = k82Var;
        this.l = str;
        this.m = str2;
        this.n = str3;
        this.o = str4;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        List listSubList;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.p;
        Object obj3 = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        Object obj6 = this.l;
        switch (b) {
            case 0:
                vc3 vc3Var = (vc3) obj;
                lc3 lc3Var = ((og) obj5).a;
                vc3Var.h = (bb6) obj6;
                vc3Var.i = (rj2) obj4;
                vc3Var.c = (vq5) obj3;
                vc3Var.d = (k82) obj2;
                vc3Var.e = lc3Var != null ? lc3Var.z : null;
                vc3Var.f = lc3Var != null ? lc3Var.A : null;
                vc3Var.g = lc3Var != null ? (as6) t60.s(lc3Var, ay0.t) : null;
                return nm6Var;
            case 1:
                cq4 cq4Var = (cq4) obj6;
                cq4Var.z.addView(cq4Var, cq4Var.A);
                cq4Var.o((z72) obj5, (fq4) obj4, (String) obj3, (p53) obj2);
                return new ze(cq4Var, (byte) 1);
            case 2:
                k82 k82Var = (k82) obj2;
                String str = (String) obj6;
                String str2 = (String) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj3;
                gg4 gg4Var = (gg4) obj;
                gg4Var.getClass();
                int iOrdinal = gg4Var.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        str = str2;
                    } else if (iOrdinal == 2) {
                        str = str3;
                    } else {
                        if (iOrdinal != 3) {
                            bv1.p();
                            return null;
                        }
                        str = str4;
                    }
                }
                k82Var.A(str);
                return nm6Var;
            case 3:
                r46 r46Var = (r46) obj4;
                String str5 = (String) obj3;
                z72 z72Var = (z72) obj2;
                String str6 = (String) obj;
                str6.getClass();
                if (!uc0.U((Context) obj6, str6, (g84) obj5)) {
                    r46.k(r46Var, str5, null, 6);
                }
                z72Var.a();
                return nm6Var;
            case 4:
                yr3 yr3Var = (yr3) obj6;
                m15 m15Var = (m15) obj5;
                j15 j15Var = (j15) obj4;
                hf5 hf5Var = (hf5) obj3;
                i15 i15Var = (i15) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                ur3 ur3VarI = yr3.i(yr3Var.g);
                if (ur3VarI != null) {
                    ba1 ba1Var = yr3Var.e;
                    long j = ur3VarI.b;
                    long j2 = ur3VarI.a;
                    ((uq6) ba1Var.l).a(Float.intBitsToFloat((int) (j2 >> 32)), j);
                    ((uq6) ba1Var.m).a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
                    ur3 ur3VarA = ((ur3) m15Var.k).a(ur3VarI);
                    m15Var.k = ur3VarA;
                    float fJ = hf5Var.j(hf5Var.f(ur3VarA.a));
                    j15Var.k = fJ;
                    i15Var.k = !ir8.a(fJ - fFloatValue);
                }
                return Boolean.valueOf(ur3VarI != null);
            default:
                ArrayList arrayList = (ArrayList) obj5;
                k15 k15Var = (k15) obj4;
                wv3 wv3Var = (wv3) obj3;
                Bundle bundle = (Bundle) obj2;
                pv3 pv3Var = (pv3) obj;
                pv3Var.getClass();
                ((i15) obj6).k = true;
                int iIndexOf = arrayList.indexOf(pv3Var);
                if (iIndexOf != -1) {
                    int i = iIndexOf + 1;
                    listSubList = arrayList.subList(k15Var.k, i);
                    k15Var.k = i;
                } else {
                    listSubList = lq1.k;
                }
                wv3Var.a(pv3Var.l, bundle, pv3Var, listSubList);
                return nm6Var;
        }
    }

    public /* synthetic */ kg(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.o = obj4;
        this.p = obj5;
    }
}
