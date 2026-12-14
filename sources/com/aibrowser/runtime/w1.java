package com.aibrowser.runtime;

import android.content.Context;
import android.os.Build;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w1 implements k82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ w1(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        Object a65Var;
        byte b = this.k;
        byte b2 = 3;
        boolean z = false;
        byte b3 = 1;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                jp4 jp4Var = (jp4) obj;
                if (jp4Var != null && jp4Var.a == 2) {
                    z = true;
                }
                return Boolean.valueOf(!z);
            case 1:
                return nm6Var;
            case 2:
                return nm6Var;
            case 3:
                ((rl) obj).getClass();
                return jt1.d(b91.T(220, 6, null), 2).a(new pt1(new qg6((dx1) null, new zt5(new yl(new t4(b3), b2), b91.T(220, 6, null)), (bn0) null, (ed5) null, (LinkedHashMap) null, 125)));
            case 4:
                return Integer.valueOf(((Integer) obj).intValue() / 12);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((rl) obj).getClass();
                return jt1.e(b91.T(140, 6, null), 2);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((rl) obj).getClass();
                return jt1.d(b91.T(220, 6, null), 2);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((rl) obj).getClass();
                byte b4 = 4;
                return jt1.e(b91.T(140, 6, null), 2).a(new gw1(new qg6((dx1) null, new zt5(new yl(new w1(b4), b4), b91.T(140, 6, null)), (bn0) null, (ed5) null, (LinkedHashMap) null, 125)));
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                tt2 tt2Var = (tt2) obj;
                tt2Var.getClass();
                tt2Var.b = true;
                return nm6Var;
            case lo8.a /* 9 */:
                eu2 eu2Var = (eu2) obj;
                eu2Var.getClass();
                try {
                    a65Var = j06.J0(200, j06.K0(gu2.h(eu2Var).a()).toString());
                    break;
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
                return (String) (a65Var instanceof a65 ? null : a65Var);
            case lo8.b /* 10 */:
                return Boolean.TRUE;
            case 11:
                return Boolean.valueOf(fo2.x((nm5) obj));
            case lo8.c /* 12 */:
                yz2[] yz2VarArr = sm5.a;
                ((um5) obj).a(rm5.y, nm6Var);
                return nm6Var;
            case 13:
                ((Long) obj).getClass();
                return nm6Var;
            case 14:
                yz2[] yz2VarArr2 = sm5.a;
                ((um5) obj).a(rm5.x, nm6Var);
                return nm6Var;
            case xb8.e /* 15 */:
                ((Long) obj).getClass();
                return nm6Var;
            case 16:
                return nm6Var;
            case 17:
                ((Long) obj).getClass();
                return nm6Var;
            case 18:
                dk dkVar = (dk) obj;
                dkVar.getHandler().post(new ed(dkVar.B, (byte) 3));
                return nm6Var;
            case 19:
                return nm6Var;
            case 20:
                return nm6Var;
            case 21:
                return nm6Var;
            case 22:
                um5 um5Var = (um5) obj;
                um5Var.getClass();
                sm5.b(um5Var);
                return nm6Var;
            case 23:
                um5 um5Var2 = (um5) obj;
                um5Var2.getClass();
                sm5.l(um5Var2, 0);
                return nm6Var;
            case 24:
                um5 um5Var3 = (um5) obj;
                um5Var3.getClass();
                sm5.b(um5Var3);
                return nm6Var;
            case 25:
                ((um5) obj).getClass();
                return nm6Var;
            case 26:
                um5 um5Var4 = (um5) obj;
                um5Var4.getClass();
                sm5.b(um5Var4);
                return nm6Var;
            case 27:
                return (ay) obj;
            case 28:
                v01.a.getClass();
                sm5.h((um5) obj, u01.b);
                return nm6Var;
            default:
                Context context = (Context) obj;
                return Build.VERSION.SDK_INT >= 37 ? new yn4(context) : new ao4(context);
        }
    }
}
