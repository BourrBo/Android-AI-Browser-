package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements p82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ qv0(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        mq1 mq1Var = mq1.k;
        nm6 nm6Var = nm6.a;
        final byte b2 = 1;
        boolean z = false;
        switch (b) {
            case 0:
                a11 a11Var = (a11) obj;
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= z92Var.f(a11Var) ? 4 : 2;
                }
                if (z92Var.N(iIntValue & 1, (iIntValue & 19) != 18)) {
                    g70.a(y75.n(qt5.d(ds3.Y(iq3.k, 0.0f, c11.g, 1).y0(qt5.a), c11.f), a11Var.c, rl3.L), z92Var, 0);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 1:
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b91.e(qt5.a, null, null, null, kl7.b, z92Var2, 196614, 30);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            case 2:
                cm3 cm3Var = (cm3) obj;
                final int iB0 = cm3Var.B0(10.0f);
                int i = iB0 * 2;
                final um4 um4VarF = ((vl3) obj2).F(uz0.i(((tz0) obj3).a, i, 0));
                return cm3Var.Z(um4VarF.k - i, um4VarF.l, mq1Var, new k82() { // from class: com.aibrowser.runtime.n3
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj4) {
                        byte b3 = b2;
                        nm6 nm6Var2 = nm6.a;
                        int i2 = iB0;
                        um4 um4Var = um4VarF;
                        tm4 tm4Var = (tm4) obj4;
                        switch (b3) {
                            case 0:
                                tm4.f(tm4Var, um4Var, 0, -i2);
                                break;
                            default:
                                tm4.f(tm4Var, um4Var, -i2, 0);
                                break;
                        }
                        return nm6Var2;
                    }
                });
            case 3:
                cm3 cm3Var2 = (cm3) obj;
                final int iB1 = cm3Var2.B0(10.0f);
                int i2 = iB1 * 2;
                final um4 um4VarF2 = ((vl3) obj2).F(uz0.i(((tz0) obj3).a, 0, i2));
                int i3 = um4VarF2.l - i2;
                int i4 = um4VarF2.k;
                final byte b3 = z ? (byte) 1 : (byte) 0;
                return cm3Var2.Z(i4, i3, mq1Var, new k82() { // from class: com.aibrowser.runtime.n3
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj4) {
                        byte b4 = b3;
                        nm6 nm6Var2 = nm6.a;
                        int i5 = iB1;
                        um4 um4Var = um4VarF2;
                        tm4 tm4Var = (tm4) obj4;
                        switch (b4) {
                            case 0:
                                tm4.f(tm4Var, um4Var, 0, -i5);
                                break;
                            default:
                                tm4.f(tm4Var, um4Var, -i5, 0);
                                break;
                        }
                        return nm6Var2;
                    }
                });
            case 4:
                z92 z92Var3 = (z92) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var3.N(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.ai_chat_stop_reading, z92Var3), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var3, 0, 0, 262142);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                z92 z92Var4 = (z92) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var4.N(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.ai_summary_back, z92Var4), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var4, 0, 0, 262142);
                } else {
                    z92Var4.Q();
                }
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                z92 z92Var5 = (z92) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var5.N(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.lock_reset, z92Var5), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var5, 0, 0, 262142);
                } else {
                    z92Var5.Q();
                }
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                z92 z92Var6 = (z92) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var6.N(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.lock_exit, z92Var6), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var6, 0, 0, 262142);
                } else {
                    z92Var6.Q();
                }
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                z92 z92Var7 = (z92) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var7.N(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.lock_quick, z92Var7), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var7, 0, 0, 262142);
                } else {
                    z92Var7.Q();
                }
                return nm6Var;
            case lo8.a /* 9 */:
                z92 z92Var8 = (z92) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var8.N(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.lock_forgot, z92Var8), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var8, 0, 0, 262142);
                } else {
                    z92Var8.Q();
                }
                return nm6Var;
            case lo8.b /* 10 */:
                z92 z92Var9 = (z92) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var9.N(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.lock_reset, z92Var9), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var9, 0, 0, 262142);
                } else {
                    z92Var9.Q();
                }
                return nm6Var;
            case 11:
                z92 z92Var10 = (z92) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var10.N(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.settings_cancel, z92Var10), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var10, 0, 0, 262142);
                } else {
                    z92Var10.Q();
                }
                return nm6Var;
            case lo8.c /* 12 */:
                z92 z92Var11 = (z92) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var11.N(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.lock_continue, z92Var11), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var11, 0, 0, 262142);
                } else {
                    z92Var11.Q();
                }
                return nm6Var;
            case 13:
                z92 z92Var12 = (z92) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var12.N(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.lock_setup, z92Var12), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var12, 0, 0, 262142);
                } else {
                    z92Var12.Q();
                }
                return nm6Var;
            case 14:
                z92 z92Var13 = (z92) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var13.N(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.lock_change, z92Var13), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var13, 0, 0, 262142);
                } else {
                    z92Var13.Q();
                }
                return nm6Var;
            case xb8.e /* 15 */:
                z92 z92Var14 = (z92) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var14.N(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.lock_disable, z92Var14), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var14, 0, 0, 262142);
                } else {
                    z92Var14.Q();
                }
                return nm6Var;
            case 16:
                z92 z92Var15 = (z92) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var15.N(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.lock_now, z92Var15), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var15, 0, 0, 262142);
                } else {
                    z92Var15.Q();
                }
                return nm6Var;
            case 17:
                z92 z92Var16 = (z92) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var16.N(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.settings_cancel, z92Var16), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var16, 0, 0, 262142);
                } else {
                    z92Var16.Q();
                }
                return nm6Var;
            case 18:
                z92 z92Var17 = (z92) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var17.N(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.bookmarks_back, z92Var17), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var17, 0, 0, 262142);
                } else {
                    z92Var17.Q();
                }
                return nm6Var;
            case 19:
                z92 z92Var18 = (z92) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var18.N(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.bookmarks_delete, z92Var18), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var18, 0, 0, 262142);
                } else {
                    z92Var18.Q();
                }
                return nm6Var;
            case 20:
                z92 z92Var19 = (z92) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var19.N(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.bookmarks_retry, z92Var19), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var19, 0, 0, 262142);
                } else {
                    z92Var19.Q();
                }
                return nm6Var;
            case 21:
                z92 z92Var20 = (z92) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var20.N(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.browser_protection_reset_site, z92Var20), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var20, 0, 0, 262142);
                } else {
                    z92Var20.Q();
                }
                return nm6Var;
            case 22:
                z92 z92Var21 = (z92) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var21.N(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.browser_new_tab, z92Var21), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var21, 0, 0, 262142);
                } else {
                    z92Var21.Q();
                }
                return nm6Var;
            case 23:
                z92 z92Var22 = (z92) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var22.N(iIntValue22 & 1, (iIntValue22 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.browser_new_private_tab, z92Var22), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var22, 0, 0, 262142);
                } else {
                    z92Var22.Q();
                }
                return nm6Var;
            case 24:
                z92 z92Var23 = (z92) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var23.N(iIntValue23 & 1, (iIntValue23 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.browser_restore_tab, z92Var23), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var23, 0, 0, 262142);
                } else {
                    z92Var23.Q();
                }
                return nm6Var;
            case 25:
                z92 z92Var24 = (z92) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var24.N(iIntValue24 & 1, (iIntValue24 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.browser_external_open, z92Var24), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var24, 0, 0, 262142);
                } else {
                    z92Var24.Q();
                }
                return nm6Var;
            case 26:
                z92 z92Var25 = (z92) obj2;
                int iIntValue25 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var25.N(iIntValue25 & 1, (iIntValue25 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.browser_external_cancel, z92Var25), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var25, 0, 0, 262142);
                } else {
                    z92Var25.Q();
                }
                return nm6Var;
            case 27:
                z92 z92Var26 = (z92) obj2;
                int iIntValue26 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var26.N(iIntValue26 & 1, (iIntValue26 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.browser_try_again, z92Var26), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var26, 0, 0, 262142);
                } else {
                    z92Var26.Q();
                }
                return nm6Var;
            case 28:
                z92 z92Var27 = (z92) obj2;
                int iIntValue27 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var27.N(iIntValue27 & 1, (iIntValue27 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.browser_site_permission_allow, z92Var27), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var27, 0, 0, 262142);
                } else {
                    z92Var27.Q();
                }
                return nm6Var;
            default:
                z92 z92Var28 = (z92) obj2;
                int iIntValue28 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var28.N(iIntValue28 & 1, (iIntValue28 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.browser_site_permission_deny, z92Var28), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var28, 0, 0, 262142);
                } else {
                    z92Var28.Q();
                }
                return nm6Var;
        }
    }
}
