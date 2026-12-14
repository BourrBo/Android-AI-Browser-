package com.aibrowser.runtime;

import android.content.res.Resources;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class so5 implements k82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ so5(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                um5 um5Var = (um5) obj;
                um5Var.getClass();
                sm5.b(um5Var);
                return nm6Var;
            case 1:
                um5 um5Var2 = (um5) obj;
                um5Var2.getClass();
                sm5.b(um5Var2);
                return nm6Var;
            case 2:
                return nm6Var;
            case 3:
                return nm6Var;
            case 4:
                yz2[] yz2VarArr = sm5.a;
                tm5 tm5Var = rm5.m;
                yz2 yz2Var = sm5.a[5];
                Boolean bool = Boolean.TRUE;
                tm5Var.getClass();
                ((um5) obj).a(tm5Var, bool);
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                Resources resources = (Resources) obj;
                resources.getClass();
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                List list = (List) obj;
                Object obj2 = list.get(1);
                obj2.getClass();
                c74 c74Var = ((Boolean) obj2).booleanValue() ? c74.k : c74.l;
                Object obj3 = list.get(0);
                obj3.getClass();
                return new p96(c74Var, ((Float) obj3).floatValue());
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return nm6Var;
            case lo8.a /* 9 */:
                return nm6Var;
            case lo8.b /* 10 */:
                wj5 wj5Var = (wj5) obj;
                long j = wj5Var.f;
                ew5 ew5Var = wj5Var.h;
                if (ew5Var != null) {
                    ew5Var.d(wj5Var, he.R, wj5Var.g);
                }
                long j2 = wj5Var.f;
                if (j != j2) {
                    pj5 pj5Var = wj5Var.o;
                    if (pj5Var != null) {
                        if (pj5Var.a > j2) {
                            wj5Var.x();
                        } else {
                            pj5Var.g = j2;
                            if (pj5Var.b == null) {
                                pj5Var.h = rl3.V((1.0d - ((double) pj5Var.e.a(0))) * wj5Var.f);
                            }
                        }
                    } else if (j2 != 0) {
                        wj5Var.C();
                    }
                }
                return nm6Var;
            case 11:
                return new pm(((Float) obj).floatValue());
            case lo8.c /* 12 */:
                return new pm(((Integer) obj).intValue());
            case 13:
                return Integer.valueOf((int) ((pm) obj).a);
            case 14:
                return new pm(((vk1) obj).k);
            case xb8.e /* 15 */:
                return new vk1(((pm) obj).a);
            case 16:
                xk1 xk1Var = (xk1) obj;
                return new qm(Float.intBitsToFloat((int) (xk1Var.a >> 32)), Float.intBitsToFloat((int) (xk1Var.a & 4294967295L)));
            case 17:
                qm qmVar = (qm) obj;
                return new xk1((((long) Float.floatToRawIntBits(qmVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(qmVar.a)) << 32));
            case 18:
                kt5 kt5Var = (kt5) obj;
                return new qm(Float.intBitsToFloat((int) (kt5Var.a >> 32)), Float.intBitsToFloat((int) (kt5Var.a & 4294967295L)));
            case 19:
                qm qmVar2 = (qm) obj;
                return new kt5((((long) Float.floatToRawIntBits(qmVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(qmVar2.a)) << 32));
            case 20:
                c34 c34Var = (c34) obj;
                return new qm(Float.intBitsToFloat((int) (c34Var.a >> 32)), Float.intBitsToFloat((int) (c34Var.a & 4294967295L)));
            case 21:
                qm qmVar3 = (qm) obj;
                return new c34((((long) Float.floatToRawIntBits(qmVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(qmVar3.a)) << 32));
            case 22:
                long j3 = ((vn2) obj).a;
                return new qm((int) (j3 >> 32), (int) (j3 & 4294967295L));
            case 23:
                qm qmVar4 = (qm) obj;
                return new vn2((((long) Math.round(qmVar4.b)) & 4294967295L) | (((long) Math.round(qmVar4.a)) << 32));
            case 24:
                long j4 = ((eo2) obj).a;
                return new qm((int) (j4 >> 32), (int) (j4 & 4294967295L));
            case 25:
                qm qmVar5 = (qm) obj;
                int iRound = Math.round(qmVar5.a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(qmVar5.b);
                return new eo2((((long) iRound) << 32) | (((long) (iRound2 >= 0 ? iRound2 : 0)) & 4294967295L));
            case 26:
                c15 c15Var = (c15) obj;
                return new sm(c15Var.a, c15Var.b, c15Var.c, c15Var.d);
            case 27:
                sm smVar = (sm) obj;
                return new c15(smVar.a, smVar.b, smVar.c, smVar.d);
            default:
                return Float.valueOf(((pm) obj).a);
        }
    }
}
