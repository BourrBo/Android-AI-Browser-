package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qc5 implements o82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ qc5(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        switch (this.k) {
            case 0:
                qb5 qb5Var = (qb5) obj;
                tb6 tb6Var = (tb6) obj2;
                ww5 ww5VarD = tb6Var.d();
                gm2 gm2Var = sc5.i;
                return qp2.p(sc5.a(ww5VarD, gm2Var, qb5Var), sc5.a(tb6Var.a(), gm2Var, qb5Var), sc5.a(tb6Var.b(), gm2Var, qb5Var), sc5.a(tb6Var.c(), gm2Var, qb5Var));
            case 1:
                Collection collection = (List) obj;
                List list = (List) obj2;
                if (collection == null) {
                    collection = lq1.k;
                }
                return is0.T0(collection, list);
            case 2:
                List list2 = (List) obj;
                List list3 = (List) obj2;
                if (list2 == null) {
                    return list3;
                }
                ArrayList arrayList = new ArrayList(list2);
                arrayList.addAll(list3);
                return arrayList;
            case 3:
                Float f = (Float) obj;
                ((Float) obj2).getClass();
                return f;
            case 4:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return (l75) obj;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return (String) obj;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return (nm6) obj;
            case lo8.a /* 9 */:
                List list4 = (List) obj;
                List list5 = (List) obj2;
                if (list4 == null) {
                    return list5;
                }
                ArrayList arrayList2 = new ArrayList(list4);
                arrayList2.addAll(list5);
                return arrayList2;
            case lo8.b /* 10 */:
                return (bq5) obj;
            case 11:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case lo8.c /* 12 */:
                return (v01) obj;
            case 13:
                return (oe) obj;
            case 14:
                return (pf) obj;
            case xb8.e /* 15 */:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).getClass();
                return bool;
            case 16:
                ps4.w(obj);
                ps4.w(obj2);
                return null;
            case 17:
                return obj == null ? obj2 : obj;
            case 18:
                p96 p96Var = (p96) obj2;
                return qp2.W(Float.valueOf(p96Var.a.g()), Boolean.valueOf(((c74) p96Var.f.getValue()) == c74.k));
            case 19:
                s21 s21Var = (s21) obj2;
                if (!(s21Var instanceof xc6)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? s21Var : Integer.valueOf(iIntValue + 1);
            case 20:
                xc6 xc6Var = (xc6) obj;
                s21 s21Var2 = (s21) obj2;
                if (xc6Var != null) {
                    return xc6Var;
                }
                if (s21Var2 instanceof xc6) {
                    return (xc6) s21Var2;
                }
                return null;
            case 21:
                dd6 dd6Var = (dd6) obj;
                s21 s21Var3 = (s21) obj2;
                if (s21Var3 instanceof xc6) {
                    xc6 xc6Var2 = (xc6) s21Var3;
                    u21 u21Var = dd6Var.a;
                    dd6Var.a(xc6Var2, xc6Var2.D());
                }
                return dd6Var;
            default:
                wz7.r.A(obj);
                return nm6.a;
        }
    }
}
