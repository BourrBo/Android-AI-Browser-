package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tc5 implements o82 {
    public final /* synthetic */ byte k;

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        pk5 pk5Var;
        i55 i55Var;
        pk5 pk5Var2;
        pk5 pk5Var3;
        pk5 pk5Var4;
        i55 i55Var2;
        pk5 pk5Var5;
        pk5 pk5Var6;
        switch (this.k) {
            case 0:
                return Integer.valueOf(((ge3) obj2).a);
            case 1:
                vb6 vb6Var = (vb6) obj2;
                return qp2.p(sc5.a(new ub6(vb6Var.a), ss7.e, (qb5) obj), Boolean.valueOf(vb6Var.b));
            case 2:
                return Integer.valueOf(((ub6) obj2).a);
            case 3:
                return Integer.valueOf(((le5) obj2).a.g());
            case 4:
                ((Integer) obj2).getClass();
                bt7.B(hw2.z(1), (z92) obj);
                return nm6.a;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                qk5 qk5VarD = ((qs3) obj).d();
                if (qk5VarD != null) {
                    return zBooleanValue ? new qk5(qk5VarD.b, qk5VarD.a, true) : qk5VarD;
                }
                return null;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return Long.valueOf(((cm5) obj2).d.get());
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                qb5 qb5Var = (qb5) obj;
                em5 em5Var = (em5) obj2;
                List list = (List) em5Var.c.getValue();
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(((o82) an.o.k).invoke(qb5Var, (an) list.get(i)));
                }
                qk5 qk5VarA = em5Var.a();
                Integer numValueOf = (qk5VarA == null || (pk5Var6 = qk5VarA.a) == null) ? null : Integer.valueOf(pk5Var6.b);
                qk5 qk5VarA2 = em5Var.a();
                Long lValueOf = (qk5VarA2 == null || (pk5Var5 = qk5VarA2.a) == null) ? null : Long.valueOf(pk5Var5.c);
                qk5 qk5VarA3 = em5Var.a();
                String strName = (qk5VarA3 == null || (pk5Var4 = qk5VarA3.a) == null || (i55Var2 = pk5Var4.a) == null) ? null : i55Var2.name();
                qk5 qk5VarA4 = em5Var.a();
                Integer numValueOf2 = (qk5VarA4 == null || (pk5Var3 = qk5VarA4.b) == null) ? null : Integer.valueOf(pk5Var3.b);
                qk5 qk5VarA5 = em5Var.a();
                Long lValueOf2 = (qk5VarA5 == null || (pk5Var2 = qk5VarA5.b) == null) ? null : Long.valueOf(pk5Var2.c);
                qk5 qk5VarA6 = em5Var.a();
                String strName2 = (qk5VarA6 == null || (pk5Var = qk5VarA6.b) == null || (i55Var = pk5Var.a) == null) ? null : i55Var.name();
                qk5 qk5VarA7 = em5Var.a();
                return qp2.W(arrayList, numValueOf, lValueOf, strName, numValueOf2, lValueOf2, strName2, qk5VarA7 != null ? Boolean.valueOf(qk5VarA7.c) : null);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                nm5 nm5Var = (nm5) obj2;
                Object objValueOf = Float.valueOf(0.0f);
                hm5 hm5Var = ((nm5) obj).d;
                tm5 tm5Var = rm5.u;
                Object objG = hm5Var.k.g(tm5Var);
                if (objG == null) {
                    objG = objValueOf;
                }
                float fFloatValue = ((Number) objG).floatValue();
                Object objG2 = nm5Var.d.k.g(tm5Var);
                if (objG2 != null) {
                    objValueOf = objG2;
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf).floatValue()));
            case lo8.a /* 9 */:
                gy2 gy2Var = (gy2) obj;
                List list2 = (List) obj2;
                gy2Var.getClass();
                list2.getClass();
                ArrayList arrayListL = qu2.L(rl3.M, list2, true);
                arrayListL.getClass();
                return qu2.B(gy2Var, arrayListL, new rd2(list2, (byte) 1));
            case lo8.b /* 10 */:
                gy2 gy2Var2 = (gy2) obj;
                List list3 = (List) obj2;
                gy2Var2.getClass();
                list3.getClass();
                ArrayList arrayListL2 = qu2.L(rl3.M, list3, true);
                arrayListL2.getClass();
                zz2 zz2VarB = qu2.B(gy2Var2, arrayListL2, new rd2(list3, (byte) 2));
                if (zz2VarB != null) {
                    return pa8.e(zz2VarB);
                }
                return null;
            default:
                return (yq5) ((xq5) obj2).c.g.getValue();
        }
    }

    public /* synthetic */ tc5(byte b) {
        this.k = b;
    }
}
