package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nv0 implements p82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ nv0(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        iq3 iq3Var = iq3.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    z92Var.Q();
                } else {
                    mb6.b(ao2.B(R.string.browser_continue_verification, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                }
                break;
            case 1:
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    z92Var2.Q();
                } else {
                    mb6.b(ao2.B(R.string.browser_try_another_search, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                }
                break;
            case 2:
                z92 z92Var3 = (z92) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    z92Var3.Q();
                } else {
                    li2.a(gr8.a(), null, null, 0L, z92Var3, 48, 12);
                    mb6.b(ao2.B(R.string.browser_page_actions, z92Var3), ds3.Z(iq3.k, 8.0f, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var3, 48, 0, 262140);
                }
                break;
            case 3:
                z92 z92Var4 = (z92) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (!z92Var4.N(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    z92Var4.Q();
                } else {
                    String strB = ao2.B(R.string.browser_menu, z92Var4);
                    lq3 lq3VarX = ds3.X(iq3Var, 12.0f, 8.0f);
                    Object objK = z92Var4.K();
                    if (objK == dx0.a) {
                        objK = new vm0((byte) 4);
                        z92Var4.g0(objK);
                    }
                    mb6.b(strB, jm5.a(lq3VarX, false, (k82) objK), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var4.j(bl6.a)).g, z92Var4, 0, 0, 131068);
                }
                break;
            case 4:
                ((Integer) obj3).getClass();
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                z92 z92Var5 = (z92) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var5.N(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    z92Var5.Q();
                } else {
                    mb6.b(ao2.B(R.string.downloads_close_player, z92Var5), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var5, 0, 0, 262142);
                }
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                z92 z92Var6 = (z92) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var6.N(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    z92Var6.Q();
                } else {
                    mb6.b(ao2.B(R.string.downloads_back, z92Var6), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var6, 0, 0, 262142);
                }
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                z92 z92Var7 = (z92) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var7.N(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    z92Var7.Q();
                } else {
                    mb6.b(ao2.B(R.string.downloads_open, z92Var7), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var7, 0, 0, 262142);
                }
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                z92 z92Var8 = (z92) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var8.N(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    z92Var8.Q();
                } else {
                    mb6.b(ao2.B(R.string.downloads_remove, z92Var8), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var8, 0, 0, 262142);
                }
                break;
            case lo8.a /* 9 */:
                z92 z92Var9 = (z92) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var9.N(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    z92Var9.Q();
                } else {
                    mb6.b(ao2.B(R.string.downloads_retry, z92Var9), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var9, 0, 0, 262142);
                }
                break;
            case lo8.b /* 10 */:
                z92 z92Var10 = (z92) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var10.N(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    z92Var10.Q();
                } else {
                    mb6.b(ao2.B(R.string.extensions_back, z92Var10), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var10, 0, 0, 262142);
                }
                break;
            case 11:
                z92 z92Var11 = (z92) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (!z92Var11.N(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    z92Var11.Q();
                } else {
                    lq3 lq3VarW = ds3.W(iq3Var, 16.0f);
                    gt0 gt0VarA = et0.a(new pw(8.0f, new lw((byte) 0)), lr0.x, z92Var11, 6);
                    int iHashCode = Long.hashCode(z92Var11.T);
                    zl4 zl4VarL = z92Var11.l();
                    lq3 lq3VarD0 = he.d0(z92Var11, lq3VarW);
                    xw0.c.getClass();
                    z92Var11.Z();
                    if (z92Var11.S) {
                        z92Var11.k(i63.c0);
                    } else {
                        z92Var11.j0();
                    }
                    qu2.M(wz7.p, z92Var11, gt0VarA);
                    qu2.M(wz7.o, z92Var11, zl4VarL);
                    qu2.M(wz7.q, z92Var11, Integer.valueOf(iHashCode));
                    qu2.F(z92Var11);
                    qu2.M(wz7.n, z92Var11, lq3VarD0);
                    String strB2 = ao2.B(R.string.extensions_reviewed_title, z92Var11);
                    zn1 zn1Var = bl6.a;
                    mb6.b(strB2, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var11.j(zn1Var)).h, z92Var11, 0, 0, 131070);
                    mb6.b(ao2.B(R.string.extensions_reviewed_body, z92Var11), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var11, 0, 0, 262142);
                    mb6.b(ao2.B(R.string.extensions_private_note, z92Var11), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var11.j(zn1Var)).l, z92Var11, 0, 0, 131070);
                    z92Var11.p(true);
                }
                break;
            case lo8.c /* 12 */:
                z92 z92Var12 = (z92) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var12.N(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    z92Var12.Q();
                } else {
                    mb6.b(ao2.B(R.string.history_delete, z92Var12), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var12, 0, 0, 262142);
                }
                break;
            case 13:
                z92 z92Var13 = (z92) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var13.N(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    z92Var13.Q();
                } else {
                    mb6.b(ao2.B(R.string.history_back, z92Var13), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var13, 0, 0, 262142);
                }
                break;
            case 14:
                z92 z92Var14 = (z92) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var14.N(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    z92Var14.Q();
                } else {
                    mb6.b(ao2.B(R.string.history_retry, z92Var14), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var14, 0, 0, 262142);
                }
                break;
            case xb8.e /* 15 */:
                z92 z92Var15 = (z92) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var15.N(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    z92Var15.Q();
                } else {
                    mb6.b(ao2.B(R.string.ocr_back, z92Var15), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var15, 0, 0, 262142);
                }
                break;
            case 16:
                z92 z92Var16 = (z92) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var16.N(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    z92Var16.Q();
                } else {
                    mb6.b(ao2.B(R.string.ocr_ask_ai, z92Var16), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var16, 0, 0, 262142);
                }
                break;
            case 17:
                z92 z92Var17 = (z92) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var17.N(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    z92Var17.Q();
                } else {
                    mb6.b(ao2.B(R.string.offline_original, z92Var17), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var17, 0, 0, 262142);
                }
                break;
            case 18:
                z92 z92Var18 = (z92) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var18.N(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    z92Var18.Q();
                } else {
                    mb6.b(ao2.B(R.string.offline_back, z92Var18), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var18, 0, 0, 262142);
                }
                break;
            case 19:
                z92 z92Var19 = (z92) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var19.N(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    z92Var19.Q();
                } else {
                    mb6.b(ao2.B(R.string.offline_delete, z92Var19), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var19, 0, 0, 262142);
                }
                break;
            case 20:
                z92 z92Var20 = (z92) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var20.N(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    z92Var20.Q();
                } else {
                    mb6.b(ao2.B(R.string.offline_open, z92Var20), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var20, 0, 0, 262142);
                }
                break;
            case 21:
                z92 z92Var21 = (z92) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var21.N(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    z92Var21.Q();
                } else {
                    mb6.b(ao2.B(R.string.password_back, z92Var21), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var21, 0, 0, 262142);
                }
                break;
            case 22:
                z92 z92Var22 = (z92) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var22.N(iIntValue22 & 1, (iIntValue22 & 17) != 16)) {
                    z92Var22.Q();
                } else {
                    mb6.b(ao2.B(R.string.password_unlock, z92Var22), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var22, 0, 0, 262142);
                }
                break;
            case 23:
                z92 z92Var23 = (z92) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var23.N(iIntValue23 & 1, (iIntValue23 & 17) != 16)) {
                    z92Var23.Q();
                } else {
                    mb6.b(ao2.B(R.string.password_back, z92Var23), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var23, 0, 0, 262142);
                }
                break;
            case 24:
                z92 z92Var24 = (z92) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var24.N(iIntValue24 & 1, (iIntValue24 & 17) != 16)) {
                    z92Var24.Q();
                } else {
                    mb6.b(ao2.B(R.string.password_enable_autofill, z92Var24), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var24, 0, 0, 262142);
                }
                break;
            case 25:
                z92 z92Var25 = (z92) obj2;
                int iIntValue25 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var25.N(iIntValue25 & 1, (iIntValue25 & 17) != 16)) {
                    z92Var25.Q();
                } else {
                    mb6.b(ao2.B(R.string.password_save, z92Var25), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var25, 0, 0, 262142);
                }
                break;
            case 26:
                z92 z92Var26 = (z92) obj2;
                int iIntValue26 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var26.N(iIntValue26 & 1, (iIntValue26 & 17) != 16)) {
                    z92Var26.Q();
                } else {
                    mb6.b(ao2.B(R.string.password_delete, z92Var26), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var26, 0, 0, 262142);
                }
                break;
            case 27:
                z92 z92Var27 = (z92) obj2;
                int iIntValue27 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var27.N(iIntValue27 & 1, (iIntValue27 & 17) != 16)) {
                    z92Var27.Q();
                } else {
                    mb6.b(ao2.B(R.string.pdf_back, z92Var27), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var27, 0, 0, 262142);
                }
                break;
            case 28:
                z92 z92Var28 = (z92) obj2;
                int iIntValue28 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var28.N(iIntValue28 & 1, (iIntValue28 & 17) != 16)) {
                    z92Var28.Q();
                } else {
                    mb6.b(ao2.B(R.string.browser_tools_close, z92Var28), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var28, 0, 0, 262142);
                }
                break;
            default:
                z92 z92Var29 = (z92) obj2;
                int iIntValue29 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var29.N(iIntValue29 & 1, (iIntValue29 & 17) != 16)) {
                    z92Var29.Q();
                } else {
                    mb6.b(ao2.B(R.string.reader_decrease_text, z92Var29), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var29, 0, 0, 262142);
                }
                break;
        }
        return nm6Var;
    }
}
