package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uc5 implements k82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ uc5(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Exception {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        boolean z = false;
        z = false;
        boolean z2 = false;
        boolean z3 = true;
        switch (b) {
            case 0:
                obj.getClass();
                return new ge3(((Integer) obj).intValue());
            case 1:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                ub6 ub6Var = (qp2.o(obj2, Boolean.FALSE) || obj2 == null) ? null : (ub6) ((k82) ss7.e.l).A(obj2);
                ub6Var.getClass();
                int i = ub6Var.a;
                Object obj3 = list.get(1);
                Boolean bool = obj3 != null ? (Boolean) obj3 : null;
                bool.getClass();
                return new vb6(i, bool.booleanValue());
            case 2:
                obj.getClass();
                return new ub6(((Integer) obj).intValue());
            case 3:
                return Integer.valueOf(((yd5) obj).b);
            case 4:
                return Integer.valueOf(((yd5) obj).c.b());
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new le5(((Integer) obj).intValue());
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0("SELECT * FROM search_connectors ORDER BY updatedAt DESC, name COLLATE NOCASE ASC");
                try {
                    int iA = or7.a(ab5VarD0, "id");
                    int iA2 = or7.a(ab5VarD0, "name");
                    int iA3 = or7.a(ab5VarD0, "baseUrl");
                    int iA4 = or7.a(ab5VarD0, "categories");
                    int iA5 = or7.a(ab5VarD0, "certificatePins");
                    int iA6 = or7.a(ab5VarD0, "authenticated");
                    int iA7 = or7.a(ab5VarD0, "enabled");
                    int iA8 = or7.a(ab5VarD0, "consentedAt");
                    int iA9 = or7.a(ab5VarD0, "createdAt");
                    int iA10 = or7.a(ab5VarD0, "updatedAt");
                    ArrayList arrayList = new ArrayList();
                    while (ab5VarD0.Y()) {
                        arrayList.add(new cg5(ab5VarD0.F(iA), ab5VarD0.F(iA2), ab5VarD0.F(iA3), ab5VarD0.F(iA4), ab5VarD0.F(iA5), ((int) ab5VarD0.getLong(iA6)) != 0, ((int) ab5VarD0.getLong(iA7)) != 0, ab5VarD0.getLong(iA8), ab5VarD0.getLong(iA9), ab5VarD0.getLong(iA10)));
                    }
                    ab5VarD0.close();
                    return arrayList;
                } catch (Throwable th) {
                    ab5VarD0.close();
                    throw th;
                }
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                String str = (String) obj;
                str.getClass();
                List listA0 = j06.A0(str, new char[]{'='}, 2);
                if (listA0.size() == 2) {
                    return listA0;
                }
                return null;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                va5 va5Var2 = (va5) obj;
                va5Var2.getClass();
                ab5 ab5VarD1 = va5Var2.d0("DELETE FROM search_health_samples");
                try {
                    ab5VarD1.Y();
                    return nm6Var;
                } finally {
                    ab5VarD1.close();
                }
            case lo8.a /* 9 */:
                va5 va5Var3 = (va5) obj;
                va5Var3.getClass();
                ab5 ab5VarD2 = va5Var3.d0("SELECT * FROM search_health_samples ORDER BY recordedAt DESC, id DESC LIMIT ?");
                try {
                    ab5VarD2.c(24L, 1);
                    int iA11 = or7.a(ab5VarD2, "id");
                    int iA12 = or7.a(ab5VarD2, "operation");
                    int iA13 = or7.a(ab5VarD2, "successful");
                    int iA14 = or7.a(ab5VarD2, "latencyMillis");
                    int iA15 = or7.a(ab5VarD2, "resultCount");
                    int iA16 = or7.a(ab5VarD2, "unavailableEngineCount");
                    int iA17 = or7.a(ab5VarD2, "recordedAt");
                    ArrayList arrayList2 = new ArrayList();
                    while (ab5VarD2.Y()) {
                        boolean z4 = z;
                        arrayList2.add(new sg5(ab5VarD2.getLong(iA11), ab5VarD2.F(iA12), ((int) ab5VarD2.getLong(iA13)) != 0 ? z3 : z, ab5VarD2.getLong(iA14), (int) ab5VarD2.getLong(iA15), (int) ab5VarD2.getLong(iA16), ab5VarD2.getLong(iA17)));
                        z3 = true;
                        z = z4;
                    }
                    ab5VarD2.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    ab5VarD2.close();
                    throw th2;
                }
            case lo8.b /* 10 */:
                va5 va5Var4 = (va5) obj;
                va5Var4.getClass();
                ab5 ab5VarD3 = va5Var4.d0("DELETE FROM search_history");
                try {
                    ab5VarD3.Y();
                    return nm6Var;
                } finally {
                    ab5VarD3.close();
                }
            case 11:
                va5 va5Var5 = (va5) obj;
                va5Var5.getClass();
                ab5 ab5VarD4 = va5Var5.d0("SELECT * FROM search_history ORDER BY searchedAt DESC");
                try {
                    int iA18 = or7.a(ab5VarD4, "id");
                    int iA19 = or7.a(ab5VarD4, "query");
                    int iA20 = or7.a(ab5VarD4, "searchedAt");
                    ArrayList arrayList3 = new ArrayList();
                    while (ab5VarD4.Y()) {
                        arrayList3.add(new xg5(ab5VarD4.getLong(iA18), ab5VarD4.getLong(iA20), ab5VarD4.F(iA19)));
                    }
                    ab5VarD4.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    ab5VarD4.close();
                    throw th3;
                }
            case lo8.c /* 12 */:
                va5 va5Var6 = (va5) obj;
                va5Var6.getClass();
                ab5 ab5VarD5 = va5Var6.d0("SELECT * FROM search_history ORDER BY searchedAt DESC LIMIT ?");
                try {
                    ab5VarD5.c(20L, 1);
                    int iA21 = or7.a(ab5VarD5, "id");
                    int iA22 = or7.a(ab5VarD5, "query");
                    int iA23 = or7.a(ab5VarD5, "searchedAt");
                    ArrayList arrayList4 = new ArrayList();
                    while (ab5VarD5.Y()) {
                        arrayList4.add(new xg5(ab5VarD5.getLong(iA21), ab5VarD5.getLong(iA23), ab5VarD5.F(iA22)));
                    }
                    ab5VarD5.close();
                    return arrayList4;
                } catch (Throwable th4) {
                    ab5VarD5.close();
                    throw th4;
                }
            case 13:
                t7 t7Var = (t7) obj;
                t7Var.getClass();
                return Boolean.valueOf(!j06.o0(t7Var.c));
            case 14:
                nf5 nf5Var = (nf5) obj;
                nf5Var.getClass();
                return nf5Var.d + " [" + nf5Var.a + "]";
            case xb8.e /* 15 */:
                String str2 = (String) obj;
                str2.getClass();
                if (str2.length() >= 3 && !ih5.a.contains(str2)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 16:
                zb5 zb5Var = (zb5) obj;
                zb5Var.getClass();
                return zb5Var.a;
            case 17:
                return ps4.h(((Integer) obj).intValue(), "image-row-");
            case 18:
                va5 va5Var7 = (va5) obj;
                va5Var7.getClass();
                ab5 ab5VarD6 = va5Var7.d0("DELETE FROM search_workspaces");
                try {
                    ab5VarD6.Y();
                    return nm6Var;
                } finally {
                    ab5VarD6.close();
                }
            case 19:
                va5 va5Var8 = (va5) obj;
                va5Var8.getClass();
                ab5 ab5VarD7 = va5Var8.d0("SELECT * FROM search_workspaces ORDER BY updatedAt DESC, name COLLATE NOCASE ASC");
                try {
                    int iA24 = or7.a(ab5VarD7, "id");
                    int iA25 = or7.a(ab5VarD7, "name");
                    int iA26 = or7.a(ab5VarD7, "query");
                    int iA27 = or7.a(ab5VarD7, "category");
                    int iA28 = or7.a(ab5VarD7, "timeRange");
                    int iA29 = or7.a(ab5VarD7, "language");
                    int iA30 = or7.a(ab5VarD7, "domain");
                    int iA31 = or7.a(ab5VarD7, "createdAt");
                    int iA32 = or7.a(ab5VarD7, "updatedAt");
                    ArrayList arrayList5 = new ArrayList();
                    while (ab5VarD7.Y()) {
                        arrayList5.add(new ej5(ab5VarD7.F(iA24), ab5VarD7.F(iA25), ab5VarD7.F(iA26), ab5VarD7.F(iA27), ab5VarD7.F(iA28), ab5VarD7.F(iA29), ab5VarD7.isNull(iA30) ? null : ab5VarD7.F(iA30), ab5VarD7.getLong(iA31), ab5VarD7.getLong(iA32)));
                        break;
                    }
                    return arrayList5;
                } finally {
                    ab5VarD7.close();
                }
            case 20:
                va5 va5Var9 = (va5) obj;
                va5Var9.getClass();
                ab5 ab5VarD8 = va5Var9.d0("SELECT * FROM search_workspaces ORDER BY updatedAt DESC, name COLLATE NOCASE ASC");
                try {
                    int iA33 = or7.a(ab5VarD8, "id");
                    int iA34 = or7.a(ab5VarD8, "name");
                    int iA35 = or7.a(ab5VarD8, "query");
                    int iA36 = or7.a(ab5VarD8, "category");
                    int iA37 = or7.a(ab5VarD8, "timeRange");
                    int iA38 = or7.a(ab5VarD8, "language");
                    int iA39 = or7.a(ab5VarD8, "domain");
                    int iA40 = or7.a(ab5VarD8, "createdAt");
                    int iA41 = or7.a(ab5VarD8, "updatedAt");
                    ArrayList arrayList6 = new ArrayList();
                    while (ab5VarD8.Y()) {
                        arrayList6.add(new ej5(ab5VarD8.F(iA33), ab5VarD8.F(iA34), ab5VarD8.F(iA35), ab5VarD8.F(iA36), ab5VarD8.F(iA37), ab5VarD8.F(iA38), ab5VarD8.isNull(iA39) ? null : ab5VarD8.F(iA39), ab5VarD8.getLong(iA40), ab5VarD8.getLong(iA41)));
                        break;
                    }
                    return arrayList6;
                } finally {
                    ab5VarD8.close();
                }
            case 21:
                c34 c34Var = (c34) obj;
                long j = c34Var.a;
                return (9223372034707292159L & j) != 9205357640488583168L ? new qm(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (c34Var.a & 4294967295L))) : ol5.a;
            case 22:
                qm qmVar = (qm) obj;
                return new c34((((long) Float.floatToRawIntBits(qmVar.a)) << 32) | (((long) Float.floatToRawIntBits(qmVar.b)) & 4294967295L));
            case 23:
                return Long.valueOf(((qs3) obj).a);
            case 24:
                return new cm5(((Long) obj).longValue());
            case 25:
                List list2 = (List) obj;
                em5 em5Var = new em5();
                Object obj4 = list2.get(0);
                obj4.getClass();
                List list3 = (List) obj4;
                gm2 gm2Var = an.o;
                gm2Var.getClass();
                ArrayList arrayList7 = new ArrayList(list3.size());
                int size = list3.size();
                for (int i2 = 0; i2 < size; i2++) {
                    an anVar = (an) ((k82) gm2Var.l).A(list3.get(i2));
                    if (anVar != null) {
                        arrayList7.add(anVar);
                    }
                }
                em5Var.c.setValue(arrayList7);
                Object obj5 = list2.get(1);
                Integer num = obj5 instanceof Integer ? (Integer) obj5 : null;
                if (num != null) {
                    Object obj6 = list2.get(2);
                    obj6.getClass();
                    long jLongValue = ((Long) obj6).longValue();
                    Object obj7 = list2.get(3);
                    obj7.getClass();
                    Object obj8 = list2.get(4);
                    obj8.getClass();
                    int iIntValue = ((Integer) obj8).intValue();
                    Object obj9 = list2.get(5);
                    obj9.getClass();
                    long jLongValue2 = ((Long) obj9).longValue();
                    Object obj10 = list2.get(6);
                    obj10.getClass();
                    Object obj11 = list2.get(7);
                    obj11.getClass();
                    em5Var.a.setValue(new qk5(new pk5(i55.valueOf((String) obj7), num.intValue(), jLongValue), new pk5(i55.valueOf((String) obj10), iIntValue, jLongValue2), ((Boolean) obj11).booleanValue()));
                }
                return em5Var;
            case 26:
                fn5 fn5Var = (fn5) obj;
                fn5Var.getClass();
                return fn5Var.iterator();
            case 27:
                return obj;
            case 28:
                return Boolean.valueOf(obj == null);
            default:
                gy2 gy2Var = (gy2) obj;
                gy2Var.getClass();
                Object objK = qu2.K(gy2Var);
                if (objK == null) {
                    if (!hw2.m(gy2Var).isInterface()) {
                        return null;
                    }
                    objK = new np4(gy2Var);
                }
                return objK;
        }
    }
}
