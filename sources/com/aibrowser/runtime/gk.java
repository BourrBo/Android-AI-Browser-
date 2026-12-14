package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gk implements o82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ gk(int i) {
        this.k = (byte) 7;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        int i;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                bs6 bs6VarC = fn2.c((i63) obj);
                int iOrdinal = ((p53) obj2).ordinal();
                if (iOrdinal == 0) {
                    i = 0;
                } else {
                    if (iOrdinal != 1) {
                        bv1.p();
                        return null;
                    }
                    i = 1;
                }
                bs6VarC.setLayoutDirection(i);
                return nm6Var;
            case 1:
                fn2.c((i63) obj).setUpdateBlock((k82) obj2);
                return nm6Var;
            case 2:
                fn2.c((i63) obj).setReleaseBlock((k82) obj2);
                return nm6Var;
            case 3:
                fn2.c((i63) obj).setModifier((lq3) obj2);
                return nm6Var;
            case 4:
                fn2.c((i63) obj).setDensity((wc1) obj2);
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                fn2.c((i63) obj).setLifecycleOwner((od3) obj2);
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                fn2.c((i63) obj).setSavedStateRegistryOwner((jc5) obj2);
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                ea8.d(hw2.z(1), (z92) obj);
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                String str = (String) obj;
                s21 s21Var = (s21) obj2;
                str.getClass();
                s21Var.getClass();
                if (str.length() == 0) {
                    return s21Var.toString();
                }
                return str + ", " + s21Var;
            case lo8.a /* 9 */:
                StringBuilder sb = (StringBuilder) obj;
                jq3 jq3Var = (jq3) obj2;
                if (sb.length() > 1) {
                    sb.append(", ");
                }
                sb.append(jq3Var);
                return sb;
            case lo8.b /* 10 */:
                boolean z = false;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if ((iIntValue & 3) != 2) {
                    z = true;
                }
                if (z92Var.N(iIntValue & 1, z)) {
                    li2.a(o88.a(), ao2.B(R.string.ai_chat_back, z92Var), null, 0L, z92Var, 0, 12);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 11:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    li2.a(nb8.a(), ao2.B(R.string.ai_chat_read_response, z92Var2), null, 0L, z92Var2, 0, 12);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            case lo8.c /* 12 */:
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.ai_chat_input, z92Var3), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var3, 0, 0, 262142);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
            case 13:
                z92 z92Var4 = (z92) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (z92Var4.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    li2.a(ar8.a(), ao2.B(R.string.ai_chat_voice_question, z92Var4), null, 0L, z92Var4, 0, 12);
                } else {
                    z92Var4.Q();
                }
                return nm6Var;
            case 14:
                z92 z92Var5 = (z92) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!z92Var5.N(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    z92Var5.Q();
                }
                return nm6Var;
            case xb8.e /* 15 */:
                z92 z92Var6 = (z92) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!z92Var6.N(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    z92Var6.Q();
                }
                return nm6Var;
            case 16:
                boolean z2 = false;
                z92 z92Var7 = (z92) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if ((iIntValue7 & 3) != 2) {
                    z2 = true;
                }
                if (z92Var7.N(iIntValue7 & 1, z2)) {
                    hj2 hj2VarB = jl7.f;
                    if (hj2VarB == null) {
                        gj2 gj2Var = new gj2("Outlined.PictureInPictureAlt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i2 = dq6.a;
                        lw5 lw5Var = new lw5(ps0.b);
                        zv zvVar = new zv((byte) 2);
                        zvVar.i(19.0f, 11.0f);
                        zvVar.f(-8.0f);
                        zvVar.m(6.0f);
                        zvVar.f(8.0f);
                        zvVar.m(-6.0f);
                        zvVar.b();
                        zvVar.i(17.0f, 15.0f);
                        zvVar.f(-4.0f);
                        zvVar.m(-2.0f);
                        zvVar.f(4.0f);
                        zvVar.m(2.0f);
                        zvVar.b();
                        zvVar.i(21.0f, 3.0f);
                        zvVar.g(3.0f, 3.0f);
                        zvVar.d(-1.1f, 0.0f, -2.0f, 0.88f, -2.0f, 1.98f);
                        zvVar.g(1.0f, 19.0f);
                        zvVar.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        zvVar.f(18.0f);
                        zvVar.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        zvVar.g(23.0f, 4.98f);
                        zvVar.c(23.0f, 3.88f, 22.1f, 3.0f, 21.0f, 3.0f);
                        zvVar.b();
                        zvVar.i(21.0f, 19.02f);
                        zvVar.g(3.0f, 19.02f);
                        zvVar.g(3.0f, 4.97f);
                        zvVar.f(18.0f);
                        zvVar.m(14.05f);
                        zvVar.b();
                        gj2.a(gj2Var, zvVar.a, lw5Var);
                        hj2VarB = gj2Var.b();
                        jl7.f = hj2VarB;
                    }
                    li2.a(hj2VarB, ao2.B(R.string.browser_picture_in_picture, z92Var7), null, ps0.c, z92Var7, 3072, 4);
                } else {
                    z92Var7.Q();
                }
                return nm6Var;
            case 17:
                z92 z92Var8 = (z92) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (z92Var8.N(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    li2.a(dd8.a(), ao2.B(R.string.browser_exit_fullscreen, z92Var8), null, ps0.c, z92Var8, 3072, 4);
                } else {
                    z92Var8.Q();
                }
                return nm6Var;
            case 18:
                boolean z3 = false;
                z92 z92Var9 = (z92) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if ((iIntValue9 & 3) != 2) {
                    z3 = true;
                }
                if (z92Var9.N(iIntValue9 & 1, z3)) {
                    hj2 hj2VarB2 = ce8.a;
                    if (hj2VarB2 == null) {
                        gj2 gj2Var2 = new gj2("Outlined.CreateNewFolder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i3 = dq6.a;
                        lw5 lw5Var2 = new lw5(ps0.b);
                        zv zvVar2 = new zv((byte) 2);
                        zvVar2.i(20.0f, 6.0f);
                        zvVar2.f(-8.0f);
                        zvVar2.h(-2.0f, -2.0f);
                        zvVar2.g(4.0f, 4.0f);
                        zvVar2.d(-1.11f, 0.0f, -1.99f, 0.89f, -1.99f, 2.0f);
                        zvVar2.g(2.0f, 18.0f);
                        zvVar2.d(0.0f, 1.11f, 0.89f, 2.0f, 2.0f, 2.0f);
                        zvVar2.f(16.0f);
                        zvVar2.d(1.11f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
                        zvVar2.g(22.0f, 8.0f);
                        zvVar2.d(0.0f, -1.11f, -0.89f, -2.0f, -2.0f, -2.0f);
                        zvVar2.b();
                        zvVar2.i(20.0f, 18.0f);
                        zvVar2.g(4.0f, 18.0f);
                        zvVar2.g(4.0f, 6.0f);
                        zvVar2.f(5.17f);
                        zvVar2.h(2.0f, 2.0f);
                        zvVar2.g(20.0f, 8.0f);
                        zvVar2.m(10.0f);
                        zvVar2.b();
                        zvVar2.i(12.0f, 14.0f);
                        zvVar2.f(2.0f);
                        zvVar2.m(2.0f);
                        zvVar2.f(2.0f);
                        zvVar2.m(-2.0f);
                        zvVar2.f(2.0f);
                        zvVar2.m(-2.0f);
                        zvVar2.f(-2.0f);
                        zvVar2.m(-2.0f);
                        zvVar2.f(-2.0f);
                        zvVar2.m(2.0f);
                        zvVar2.f(-2.0f);
                        zvVar2.b();
                        gj2.a(gj2Var2, zvVar2.a, lw5Var2);
                        hj2VarB2 = gj2Var2.b();
                        ce8.a = hj2VarB2;
                    }
                    li2.a(hj2VarB2, ao2.B(R.string.browser_group, z92Var9), null, 0L, z92Var9, 0, 12);
                } else {
                    z92Var9.Q();
                }
                return nm6Var;
            case 19:
                z92 z92Var10 = (z92) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (z92Var10.N(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    li2.a(dd8.a(), ao2.B(R.string.browser_close, z92Var10), null, 0L, z92Var10, 0, 12);
                } else {
                    z92Var10.Q();
                }
                return nm6Var;
            case 20:
                z92 z92Var11 = (z92) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (z92Var11.N(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.browser_external_title, z92Var11), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var11, 0, 0, 262142);
                } else {
                    z92Var11.Q();
                }
                return nm6Var;
            case 21:
                z92 z92Var12 = (z92) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (z92Var12.N(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.browser_site_permission_title, z92Var12), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var12, 0, 0, 262142);
                } else {
                    z92Var12.Q();
                }
                return nm6Var;
            case 22:
                z92 z92Var13 = (z92) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                if (z92Var13.N(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.browser_address, z92Var13), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var13, 0, 0, 262142);
                } else {
                    z92Var13.Q();
                }
                return nm6Var;
            case 23:
                z92 z92Var14 = (z92) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                if (z92Var14.N(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    li2.a(ar8.a(), ao2.B(R.string.browser_voice_search, z92Var14), null, 0L, z92Var14, 0, 12);
                } else {
                    z92Var14.Q();
                }
                return nm6Var;
            case 24:
                boolean z4 = false;
                z92 z92Var15 = (z92) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                if ((iIntValue15 & 3) != 2) {
                    z4 = true;
                }
                if (z92Var15.N(iIntValue15 & 1, z4)) {
                    li2.a(nm7.a(), ao2.B(R.string.browser_scan_qr, z92Var15), null, 0L, z92Var15, 0, 12);
                } else {
                    z92Var15.Q();
                }
                return nm6Var;
            case 25:
                z92 z92Var16 = (z92) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                if (z92Var16.N(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    li2.a(o88.a(), ao2.B(R.string.browser_back, z92Var16), null, 0L, z92Var16, 0, 12);
                } else {
                    z92Var16.Q();
                }
                return nm6Var;
            case 26:
                z92 z92Var17 = (z92) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                if (z92Var17.N(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    li2.a(q88.b(), ao2.B(R.string.browser_forward, z92Var17), null, 0L, z92Var17, 0, 12);
                } else {
                    z92Var17.Q();
                }
                return nm6Var;
            case 27:
                z92 z92Var18 = (z92) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                if (z92Var18.N(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    li2.a(gr8.a(), ao2.B(R.string.browser_page_actions, z92Var18), null, 0L, z92Var18, 0, 12);
                } else {
                    z92Var18.Q();
                }
                return nm6Var;
            case 28:
                z92 z92Var19 = (z92) obj;
                int iIntValue19 = ((Integer) obj2).intValue();
                if (z92Var19.N(iIntValue19 & 1, (iIntValue19 & 3) != 2)) {
                    lq3 lq3VarX = ds3.X(iq3.k, 16.0f, 10.0f);
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var19, 0);
                    int iHashCode = Long.hashCode(z92Var19.T);
                    zl4 zl4VarL = z92Var19.l();
                    lq3 lq3VarD0 = he.d0(z92Var19, lq3VarX);
                    xw0.c.getClass();
                    z92Var19.Z();
                    if (z92Var19.S) {
                        z92Var19.k(i63.c0);
                    } else {
                        z92Var19.j0();
                    }
                    qu2.M(wz7.p, z92Var19, gt0VarA);
                    qu2.M(wz7.o, z92Var19, zl4VarL);
                    qu2.M(wz7.q, z92Var19, Integer.valueOf(iHashCode));
                    qu2.F(z92Var19);
                    qu2.M(wz7.n, z92Var19, lq3VarD0);
                    String strB = ao2.B(R.string.incognito_title, z92Var19);
                    zn1 zn1Var = bl6.a;
                    mb6.b(strB, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var19.j(zn1Var)).i, z92Var19, 0, 0, 131070);
                    mb6.b(ao2.B(R.string.incognito_description, z92Var19), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var19.j(zn1Var)).l, z92Var19, 0, 0, 131070);
                    z92Var19.p(true);
                } else {
                    z92Var19.Q();
                }
                return nm6Var;
            default:
                z92 z92Var20 = (z92) obj;
                int iIntValue20 = ((Integer) obj2).intValue();
                if (z92Var20.N(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.password_origin, z92Var20), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var20, 0, 0, 262142);
                } else {
                    z92Var20.Q();
                }
                return nm6Var;
        }
    }

    public /* synthetic */ gk(byte b) {
        this.k = b;
    }
}
