package com.aibrowser.runtime;

import android.content.Context;
import android.view.View;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o20 implements k82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ o20(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Exception {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return nm6Var;
            case 1:
                Long l = (Long) obj;
                l.longValue();
                return l;
            case 2:
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0("DELETE FROM bookmarks");
                try {
                    ab5VarD0.Y();
                    return nm6Var;
                } finally {
                    ab5VarD0.close();
                }
            case 3:
                va5 va5Var2 = (va5) obj;
                va5Var2.getClass();
                ab5 ab5VarD1 = va5Var2.d0("SELECT * FROM bookmarks ORDER BY updatedAt DESC");
                try {
                    int iA = or7.a(ab5VarD1, "id");
                    int iA2 = or7.a(ab5VarD1, "url");
                    int iA3 = or7.a(ab5VarD1, "title");
                    int iA4 = or7.a(ab5VarD1, "createdAt");
                    int iA5 = or7.a(ab5VarD1, "updatedAt");
                    ArrayList arrayList = new ArrayList();
                    while (ab5VarD1.Y()) {
                        arrayList.add(new s50(ab5VarD1.getLong(iA), ab5VarD1.F(iA2), ab5VarD1.F(iA3), ab5VarD1.getLong(iA4), ab5VarD1.getLong(iA5)));
                    }
                    ab5VarD1.close();
                    return arrayList;
                } catch (Throwable th) {
                    ab5VarD1.close();
                    throw th;
                }
            case 4:
                ((k63) obj).b();
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                zl4 zl4Var = (zl4) obj;
                zn1 zn1Var = ie.b;
                zl4Var.getClass();
                if (((Context) qp2.g0(zl4Var, zn1Var)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return c80.b;
                }
                a80.a.getClass();
                return z70.c;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                String str = (String) obj;
                str.getClass();
                return new os0(j06.A0(str, new char[]{','}, 6), (byte) 0);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                String str2 = (String) obj;
                str2.getClass();
                String lowerCase = j06.K0(j06.G0(str2, ';')).toString().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return lowerCase;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                View view = (View) obj;
                view.getClass();
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case lo8.a /* 9 */:
                ((x4) obj).getClass();
                return nm6Var;
            case lo8.b /* 10 */:
                um5 um5Var = (um5) obj;
                um5Var.getClass();
                sm5.b(um5Var);
                return nm6Var;
            case 11:
                um5 um5Var2 = (um5) obj;
                um5Var2.getClass();
                sm5.b(um5Var2);
                return nm6Var;
            case lo8.c /* 12 */:
                um5 um5Var3 = (um5) obj;
                um5Var3.getClass();
                sm5.b(um5Var3);
                return nm6Var;
            case 13:
                jp6 jp6Var = (jp6) obj;
                jp6Var.getClass();
                return qp2.W(Long.valueOf(jp6Var.a), Long.valueOf(jp6Var.b));
            case 14:
                List list = (List) obj;
                list.getClass();
                Object obj2 = list.get(0);
                obj2.getClass();
                long jLongValue = ((Long) obj2).longValue();
                Object obj3 = list.get(1);
                obj3.getClass();
                Object obj4 = list.get(2);
                obj4.getClass();
                return new st4(jLongValue, (za) obj3, (xf0) obj4);
            case xb8.e /* 15 */:
                List list2 = (List) obj;
                list2.getClass();
                Object obj5 = list2.get(0);
                obj5.getClass();
                long jLongValue2 = ((Long) obj5).longValue();
                Object obj6 = list2.get(1);
                obj6.getClass();
                return new jp6(jLongValue2, ((Long) obj6).longValue());
            case 16:
                if (qp2.o(obj, "1.2.840.113549.1.1.11")) {
                    return u5.f;
                }
                if (qp2.o(obj, "1.2.840.113549.1.1.1")) {
                    return u5.f;
                }
                if (qp2.o(obj, "1.2.840.10045.2.1")) {
                    return u5.g;
                }
                return null;
            case 17:
                za zaVar = (za) obj;
                zaVar.getClass();
                return qp2.W(zaVar.a, zaVar.b);
            case 18:
                List list3 = (List) obj;
                list3.getClass();
                Object obj7 = list3.get(0);
                obj7.getClass();
                return new za((String) obj7, list3.get(1));
            case 19:
                z10 z10Var = (z10) obj;
                z10Var.getClass();
                return qp2.W(Boolean.valueOf(z10Var.a), z10Var.b);
            case 20:
                List list4 = (List) obj;
                list4.getClass();
                Object obj8 = list4.get(0);
                obj8.getClass();
                return new z10(((Boolean) obj8).booleanValue(), (Long) list4.get(1));
            case 21:
                if (qp2.o(obj, "2.5.29.17")) {
                    return wm0.d;
                }
                if (qp2.o(obj, "2.5.29.19")) {
                    return wm0.a;
                }
                return null;
            case 22:
                jw1 jw1Var = (jw1) obj;
                jw1Var.getClass();
                return qp2.W(jw1Var.a, Boolean.valueOf(jw1Var.b), jw1Var.c);
            case 23:
                List list5 = (List) obj;
                list5.getClass();
                Object obj9 = list5.get(0);
                obj9.getClass();
                Object obj10 = list5.get(1);
                obj10.getClass();
                return new jw1((String) obj9, ((Boolean) obj10).booleanValue(), list5.get(2));
            case 24:
                ly lyVar = (ly) obj;
                lyVar.getClass();
                return qp2.W(lyVar.a, lyVar.b);
            case 25:
                List list6 = (List) obj;
                list6.getClass();
                Object obj11 = list6.get(0);
                obj11.getClass();
                return new ly((String) obj11, list6.get(1));
            case 26:
                i16 i16Var = (i16) obj;
                i16Var.getClass();
                return qp2.W(i16Var.a, i16Var.b);
            case 27:
                List list7 = (List) obj;
                list7.getClass();
                Object obj12 = list7.get(0);
                obj12.getClass();
                Object obj13 = list7.get(1);
                obj13.getClass();
                return new i16((za) obj12, (t40) obj13);
            case 28:
                s56 s56Var = (s56) obj;
                s56Var.getClass();
                Long lValueOf = Long.valueOf(s56Var.a);
                BigInteger bigInteger = s56Var.b;
                za zaVar2 = s56Var.c;
                b20 b20Var = wm0.e;
                return qp2.W(lValueOf, bigInteger, zaVar2, new gh4(b20Var, s56Var.d), s56Var.e, new gh4(b20Var, s56Var.f), s56Var.g, s56Var.h, s56Var.i, s56Var.j);
            default:
                List list8 = (List) obj;
                list8.getClass();
                Object obj14 = list8.get(0);
                obj14.getClass();
                long jLongValue3 = ((Long) obj14).longValue();
                Object obj15 = list8.get(1);
                obj15.getClass();
                BigInteger bigInteger2 = (BigInteger) obj15;
                Object obj16 = list8.get(2);
                obj16.getClass();
                za zaVar3 = (za) obj16;
                Object obj17 = list8.get(3);
                obj17.getClass();
                Object obj18 = ((gh4) obj17).l;
                obj18.getClass();
                List list9 = (List) obj18;
                Object obj19 = list8.get(4);
                obj19.getClass();
                jp6 jp6Var2 = (jp6) obj19;
                Object obj20 = list8.get(5);
                obj20.getClass();
                Object obj21 = ((gh4) obj20).l;
                obj21.getClass();
                List list10 = (List) obj21;
                Object obj22 = list8.get(6);
                obj22.getClass();
                i16 i16Var2 = (i16) obj22;
                t40 t40Var = (t40) list8.get(7);
                t40 t40Var2 = (t40) list8.get(8);
                Object obj23 = list8.get(9);
                obj23.getClass();
                return new s56(jLongValue3, bigInteger2, zaVar3, list9, jp6Var2, list10, i16Var2, t40Var, t40Var2, (List) obj23);
        }
    }
}
