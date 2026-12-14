package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vm0 implements k82 {
    public final /* synthetic */ byte k;

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Exception {
        byte b = this.k;
        boolean z = true;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                um0 um0Var = (um0) obj;
                um0Var.getClass();
                return qp2.W(um0Var.a, um0Var.b, um0Var.c);
            case 1:
                List list = (List) obj;
                list.getClass();
                Object obj2 = list.get(0);
                obj2.getClass();
                Object obj3 = list.get(1);
                obj3.getClass();
                Object obj4 = list.get(2);
                obj4.getClass();
                return new um0((s56) obj2, (za) obj3, (t40) obj4);
            case 2:
                st4 st4Var = (st4) obj;
                st4Var.getClass();
                return qp2.W(Long.valueOf(st4Var.a), st4Var.b, st4Var.c);
            case 3:
                sm5.n((um5) obj, 0);
                return nm6Var;
            case 4:
                um5 um5Var = (um5) obj;
                um5Var.getClass();
                sm5.b(um5Var);
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                um5 um5Var2 = (um5) obj;
                um5Var2.getClass();
                sm5.b(um5Var2);
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Long) obj).getClass();
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                tt2 tt2Var = (tt2) obj;
                tt2Var.getClass();
                tt2Var.b = true;
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return jt1.d(b91.T(700, 6, null), 2);
            case lo8.a /* 9 */:
                return jt1.e(b91.T(700, 6, null), 2);
            case lo8.b /* 10 */:
                sm5.r((um5) obj);
                return nm6Var;
            case 11:
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0("SELECT systemId FROM downloads WHERE status IN ('PENDING', 'RUNNING', 'PAUSED')");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (ab5VarD0.Y()) {
                        arrayList.add(Long.valueOf(ab5VarD0.getLong(0)));
                    }
                    ab5VarD0.close();
                    return arrayList;
                } catch (Throwable th) {
                    ab5VarD0.close();
                    throw th;
                }
            case lo8.c /* 12 */:
                return Boolean.TRUE;
            case 13:
                return Boolean.FALSE;
            case 14:
                tt2 tt2Var2 = (tt2) obj;
                tt2Var2.getClass();
                tt2Var2.a = true;
                tt2Var2.b = false;
                return nm6Var;
            case xb8.e /* 15 */:
                tt2 tt2Var3 = (tt2) obj;
                tt2Var3.getClass();
                tt2Var3.a = true;
                tt2Var3.b = false;
                return nm6Var;
            case 16:
                um5 um5Var3 = (um5) obj;
                um5Var3.getClass();
                sm5.b(um5Var3);
                return nm6Var;
            case 17:
                return 250L;
            case 18:
                return nm6Var;
            case 19:
                return nm6Var;
            case 20:
                String str = (String) obj;
                str.getClass();
                List listA0 = j06.A0(str, new char[]{'='}, 2);
                if (listA0.size() == 2) {
                    return listA0;
                }
                return null;
            case 21:
                va5 va5Var2 = (va5) obj;
                va5Var2.getClass();
                ab5 ab5VarD1 = va5Var2.d0("DELETE FROM history");
                try {
                    ab5VarD1.Y();
                    return nm6Var;
                } finally {
                    ab5VarD1.close();
                }
            case 22:
                va5 va5Var3 = (va5) obj;
                va5Var3.getClass();
                ab5 ab5VarD2 = va5Var3.d0("SELECT * FROM history ORDER BY lastVisitedAt DESC");
                try {
                    int iA = or7.a(ab5VarD2, "id");
                    int iA2 = or7.a(ab5VarD2, "url");
                    int iA3 = or7.a(ab5VarD2, "title");
                    int iA4 = or7.a(ab5VarD2, "lastVisitedAt");
                    int iA5 = or7.a(ab5VarD2, "visitCount");
                    ArrayList arrayList2 = new ArrayList();
                    while (ab5VarD2.Y()) {
                        arrayList2.add(new ze2((int) ab5VarD2.getLong(iA5), ab5VarD2.getLong(iA), ab5VarD2.getLong(iA4), ab5VarD2.F(iA2), ab5VarD2.F(iA3)));
                    }
                    ab5VarD2.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    ab5VarD2.close();
                    throw th2;
                }
            case 23:
                ya3 ya3Var = (ya3) obj;
                ya3Var.getClass();
                ya3.M(ya3Var, y75.k);
                return nm6Var;
            case 24:
                ((qg2) obj).getClass();
                return Boolean.TRUE;
            case 25:
                return nm6Var;
            case 26:
                ((k76) obj).f(null);
                return nm6Var;
            case 27:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 28:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            default:
                char cCharValue = ((Character) obj).charValue();
                if (cCharValue != 'T' && cCharValue != 't') {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ vm0(byte b) {
        this.k = b;
    }
}
