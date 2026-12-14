package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xv0 implements o82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ xv0(int i) {
        this.k = (byte) 27;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    mb6.b(ao2.B(R.string.password_username, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 1:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.password_value, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            case 2:
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    li2.a(o88.a(), ao2.B(R.string.pdf_back, z92Var3), null, 0L, z92Var3, 0, 12);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
            case 3:
                z92 z92Var4 = (z92) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (z92Var4.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    hj2 hj2VarB = kc8.a;
                    if (hj2VarB == null) {
                        gj2 gj2Var = new gj2("Outlined.ZoomOut", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i = dq6.a;
                        lw5 lw5Var = new lw5(ps0.b);
                        zv zvVar = new zv((byte) 2);
                        zvVar.i(15.5f, 14.0f);
                        zvVar.f(-0.79f);
                        zvVar.h(-0.28f, -0.27f);
                        zvVar.c(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
                        zvVar.c(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
                        zvVar.j(3.0f, 5.91f, 3.0f, 9.5f);
                        zvVar.j(5.91f, 16.0f, 9.5f, 16.0f);
                        zvVar.d(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
                        zvVar.h(0.27f, 0.28f);
                        zvVar.m(0.79f);
                        zvVar.h(5.0f, 4.99f);
                        zvVar.g(20.49f, 19.0f);
                        zvVar.h(-4.99f, -5.0f);
                        zvVar.b();
                        zvVar.i(9.5f, 14.0f);
                        zvVar.c(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
                        zvVar.j(7.01f, 5.0f, 9.5f, 5.0f);
                        zvVar.j(14.0f, 7.01f, 14.0f, 9.5f);
                        zvVar.j(11.99f, 14.0f, 9.5f, 14.0f);
                        zvVar.b();
                        zvVar.i(7.0f, 9.0f);
                        zvVar.f(5.0f);
                        zvVar.m(1.0f);
                        zvVar.g(7.0f, 10.0f);
                        zvVar.b();
                        gj2.a(gj2Var, zvVar.a, lw5Var);
                        hj2VarB = gj2Var.b();
                        kc8.a = hj2VarB;
                    }
                    li2.a(hj2VarB, ao2.B(R.string.pdf_zoom_out, z92Var4), null, 0L, z92Var4, 0, 12);
                } else {
                    z92Var4.Q();
                }
                return nm6Var;
            case 4:
                z92 z92Var5 = (z92) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (z92Var5.N(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    hj2 hj2VarB2 = hc8.a;
                    if (hj2VarB2 == null) {
                        gj2 gj2Var2 = new gj2("Outlined.ZoomIn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i2 = dq6.a;
                        lw5 lw5Var2 = new lw5(ps0.b);
                        zv zvVar2 = new zv((byte) 2);
                        zvVar2.i(15.5f, 14.0f);
                        zvVar2.f(-0.79f);
                        zvVar2.h(-0.28f, -0.27f);
                        zvVar2.c(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
                        zvVar2.c(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
                        zvVar2.j(3.0f, 5.91f, 3.0f, 9.5f);
                        zvVar2.j(5.91f, 16.0f, 9.5f, 16.0f);
                        zvVar2.d(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
                        zvVar2.h(0.27f, 0.28f);
                        zvVar2.m(0.79f);
                        zvVar2.h(5.0f, 4.99f);
                        zvVar2.g(20.49f, 19.0f);
                        zvVar2.h(-4.99f, -5.0f);
                        zvVar2.b();
                        zvVar2.i(9.5f, 14.0f);
                        zvVar2.c(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
                        zvVar2.j(7.01f, 5.0f, 9.5f, 5.0f);
                        zvVar2.j(14.0f, 7.01f, 14.0f, 9.5f);
                        zvVar2.j(11.99f, 14.0f, 9.5f, 14.0f);
                        zvVar2.b();
                        zvVar2.i(10.0f, 7.0f);
                        zvVar2.g(9.0f, 7.0f);
                        zvVar2.m(2.0f);
                        zvVar2.g(7.0f, 9.0f);
                        zvVar2.m(1.0f);
                        zvVar2.f(2.0f);
                        zvVar2.m(2.0f);
                        zvVar2.f(1.0f);
                        zvVar2.m(-2.0f);
                        zvVar2.f(2.0f);
                        zvVar2.g(12.0f, 9.0f);
                        zvVar2.f(-2.0f);
                        zvVar2.b();
                        gj2.a(gj2Var2, zvVar2.a, lw5Var2);
                        hj2VarB2 = gj2Var2.b();
                        hc8.a = hj2VarB2;
                    }
                    li2.a(hj2VarB2, ao2.B(R.string.pdf_zoom_in, z92Var5), null, 0L, z92Var5, 0, 12);
                } else {
                    z92Var5.Q();
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                z92 z92Var6 = (z92) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (z92Var6.N(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.pdf_search, z92Var6), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var6, 0, 0, 262142);
                } else {
                    z92Var6.Q();
                }
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                z92 z92Var7 = (z92) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (z92Var7.N(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    li2.a(ht7.c(), ao2.B(R.string.pdf_search, z92Var7), null, 0L, z92Var7, 0, 12);
                } else {
                    z92Var7.Q();
                }
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                z92 z92Var8 = (z92) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (z92Var8.N(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.browser_tools_qr_title, z92Var8), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var8, 0, 0, 262142);
                } else {
                    z92Var8.Q();
                }
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                z92 z92Var9 = (z92) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (z92Var9.N(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.search_ai_browser_endpoint, z92Var9), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var9, 0, 0, 262142);
                } else {
                    z92Var9.Q();
                }
                return nm6Var;
            case lo8.a /* 9 */:
                z92 z92Var10 = (z92) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (z92Var10.N(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.search_connector_endpoint, z92Var10), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var10, 0, 0, 262142);
                } else {
                    z92Var10.Q();
                }
                return nm6Var;
            case lo8.b /* 10 */:
                z92 z92Var11 = (z92) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (z92Var11.N(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.search_connector_token, z92Var11), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var11, 0, 0, 262142);
                } else {
                    z92Var11.Q();
                }
                return nm6Var;
            case 11:
                z92 z92Var12 = (z92) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (z92Var12.N(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.search_connector_pins, z92Var12), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var12, 0, 0, 262142);
                } else {
                    z92Var12.Q();
                }
                return nm6Var;
            case lo8.c /* 12 */:
                z92 z92Var13 = (z92) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                if (z92Var13.N(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.search_connector_pins_help, z92Var13), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var13, 0, 0, 262142);
                } else {
                    z92Var13.Q();
                }
                return nm6Var;
            case 13:
                z92 z92Var14 = (z92) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                if (z92Var14.N(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.search_query, z92Var14), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var14, 0, 0, 262142);
                } else {
                    z92Var14.Q();
                }
                return nm6Var;
            case 14:
                z92 z92Var15 = (z92) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                if (z92Var15.N(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.search_domain_label, z92Var15), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var15, 0, 0, 262142);
                } else {
                    z92Var15.Q();
                }
                return nm6Var;
            case xb8.e /* 15 */:
                z92 z92Var16 = (z92) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                if (z92Var16.N(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.search_domain_example, z92Var16), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var16, 0, 0, 262142);
                } else {
                    z92Var16.Q();
                }
                return nm6Var;
            case 16:
                z92 z92Var17 = (z92) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                if (z92Var17.N(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.search_workspace_name, z92Var17), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var17, 0, 0, 262142);
                } else {
                    z92Var17.Q();
                }
                return nm6Var;
            case 17:
                z92 z92Var18 = (z92) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                if (z92Var18.N(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.translate_source, z92Var18), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var18, 0, 0, 262142);
                } else {
                    z92Var18.Q();
                }
                return nm6Var;
            case 18:
                z92 z92Var19 = (z92) obj;
                int iIntValue19 = ((Integer) obj2).intValue();
                if (z92Var19.N(iIntValue19 & 1, (iIntValue19 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.translate_target, z92Var19), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var19, 0, 0, 262142);
                } else {
                    z92Var19.Q();
                }
                return nm6Var;
            case 19:
                ((Integer) obj2).getClass();
                return jt1.d(b91.R(1.0f, 1600.0f, null, 4), 2);
            case 20:
                ((Integer) obj2).getClass();
                ji6 ji6Var = jt1.a;
                return new gw1(new qg6((dx1) null, (zt5) null, (bn0) null, new ed5(0.7f, wf6.b, b91.R(0.0f, 400.0f, null, 5)), (LinkedHashMap) null, 119));
            case 21:
                ((Integer) obj2).intValue();
                return new bd2(jp8.a(1));
            case 22:
                d83 d83Var = (d83) obj2;
                return qp2.W(Integer.valueOf(((ei4) d83Var.d.b).g()), Integer.valueOf(((ei4) d83Var.d.c).g()));
            case 23:
                return Integer.valueOf(((vl3) obj).V(((Integer) obj2).intValue()));
            case 24:
                return Integer.valueOf(((vl3) obj).w(((Integer) obj2).intValue()));
            case 25:
                return Integer.valueOf(((vl3) obj).b(((Integer) obj2).intValue()));
            case 26:
                return Integer.valueOf(((vl3) obj).q(((Integer) obj2).intValue()));
            case 27:
                ((Integer) obj2).getClass();
                ir7.c(hw2.z(1), (z92) obj);
                return nm6Var;
            case 28:
                xn4 xn4Var = (xn4) obj2;
                Boolean boolValueOf = Boolean.valueOf(xn4Var.a);
                gm2 gm2Var = sc5.a;
                return qp2.p(boolValueOf, sc5.a(new vp1(xn4Var.b), ss7.b, (qb5) obj));
            default:
                return Integer.valueOf(((vp1) obj2).a);
        }
    }

    public /* synthetic */ xv0(byte b) {
        this.k = b;
    }
}
