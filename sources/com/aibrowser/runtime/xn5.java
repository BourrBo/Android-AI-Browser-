package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.ToolKt;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xn5 implements k82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ xn5(byte b) {
        this.k = b;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x014e  */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Exception {
        int iOffsetByCodePoints;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Integer numValueOf = null;
        switch (b) {
            case 0:
                gy2 gy2Var = (gy2) obj;
                gy2Var.getClass();
                zz2 zz2VarK = qu2.K(gy2Var);
                if (zz2VarK == null) {
                    zz2VarK = hw2.m(gy2Var).isInterface() ? new np4(gy2Var) : null;
                }
                if (zz2VarK != null) {
                    return pa8.e(zz2VarK);
                }
                return null;
            case 1:
                ((Boolean) obj).getClass();
                return nm6Var;
            case 2:
                ((x4) obj).getClass();
                return nm6Var;
            case 3:
                ((y73) obj).getClass();
                return new bd2(jp8.a(y73.b));
            case 4:
                um5 um5Var = (um5) obj;
                um5Var.getClass();
                sm5.l(um5Var, 0);
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                String str = (String) obj;
                str.getClass();
                return str;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0("SELECT * FROM tabs ORDER BY isPinned DESC, position ASC");
                try {
                    int iA = or7.a(ab5VarD0, "id");
                    int iA2 = or7.a(ab5VarD0, "url");
                    int iA3 = or7.a(ab5VarD0, "title");
                    int iA4 = or7.a(ab5VarD0, "position");
                    int iA5 = or7.a(ab5VarD0, "groupId");
                    int iA6 = or7.a(ab5VarD0, "isPinned");
                    int iA7 = or7.a(ab5VarD0, "isActive");
                    int iA8 = or7.a(ab5VarD0, "createdAt");
                    int iA9 = or7.a(ab5VarD0, "lastAccessedAt");
                    ArrayList arrayList = new ArrayList();
                    while (ab5VarD0.Y()) {
                        arrayList.add(new f46(ab5VarD0.F(iA), ab5VarD0.F(iA2), ab5VarD0.F(iA3), (int) ab5VarD0.getLong(iA4), ab5VarD0.isNull(iA5) ? null : ab5VarD0.F(iA5), ((int) ab5VarD0.getLong(iA6)) != 0, ((int) ab5VarD0.getLong(iA7)) != 0, ab5VarD0.getLong(iA8), ab5VarD0.getLong(iA9)));
                        break;
                    }
                    return arrayList;
                } finally {
                    ab5VarD0.close();
                }
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                va5 va5Var2 = (va5) obj;
                va5Var2.getClass();
                ab5 ab5VarD1 = va5Var2.d0("DELETE FROM tabs");
                try {
                    ab5VarD1.Y();
                    return nm6Var;
                } finally {
                    ab5VarD1.close();
                }
            case lo8.a /* 9 */:
                va5 va5Var3 = (va5) obj;
                va5Var3.getClass();
                ab5 ab5VarD2 = va5Var3.d0("SELECT MAX(position) FROM tabs");
                try {
                    if (ab5VarD2.Y() && !ab5VarD2.isNull(0)) {
                        numValueOf = Integer.valueOf((int) ab5VarD2.getLong(0));
                        break;
                    }
                    return numValueOf;
                } finally {
                    ab5VarD2.close();
                }
            case lo8.b /* 10 */:
                va5 va5Var4 = (va5) obj;
                va5Var4.getClass();
                ab5 ab5VarD3 = va5Var4.d0("UPDATE tabs SET isActive = 0");
                try {
                    ab5VarD3.Y();
                    return nm6Var;
                } finally {
                    ab5VarD3.close();
                }
            case 11:
                va5 va5Var5 = (va5) obj;
                va5Var5.getClass();
                ab5 ab5VarD4 = va5Var5.d0("SELECT * FROM tabs ORDER BY isPinned DESC, position ASC");
                try {
                    int iA10 = or7.a(ab5VarD4, "id");
                    int iA11 = or7.a(ab5VarD4, "url");
                    int iA12 = or7.a(ab5VarD4, "title");
                    int iA13 = or7.a(ab5VarD4, "position");
                    int iA14 = or7.a(ab5VarD4, "groupId");
                    int iA15 = or7.a(ab5VarD4, "isPinned");
                    int iA16 = or7.a(ab5VarD4, "isActive");
                    int iA17 = or7.a(ab5VarD4, "createdAt");
                    int iA18 = or7.a(ab5VarD4, "lastAccessedAt");
                    ArrayList arrayList2 = new ArrayList();
                    while (ab5VarD4.Y()) {
                        arrayList2.add(new f46(ab5VarD4.F(iA10), ab5VarD4.F(iA11), ab5VarD4.F(iA12), (int) ab5VarD4.getLong(iA13), ab5VarD4.isNull(iA14) ? null : ab5VarD4.F(iA14), ((int) ab5VarD4.getLong(iA15)) != 0, ((int) ab5VarD4.getLong(iA16)) != 0, ab5VarD4.getLong(iA17), ab5VarD4.getLong(iA18)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    ab5VarD4.close();
                }
            case lo8.c /* 12 */:
                va5 va5Var6 = (va5) obj;
                va5Var6.getClass();
                ab5 ab5VarD5 = va5Var6.d0("SELECT * FROM tab_groups ORDER BY position ASC");
                try {
                    int iA19 = or7.a(ab5VarD5, "id");
                    int iA20 = or7.a(ab5VarD5, "name");
                    int iA21 = or7.a(ab5VarD5, "colorArgb");
                    int iA22 = or7.a(ab5VarD5, "position");
                    int iA23 = or7.a(ab5VarD5, "createdAt");
                    ArrayList arrayList3 = new ArrayList();
                    while (ab5VarD5.Y()) {
                        arrayList3.add(new h46((int) ab5VarD5.getLong(iA22), ab5VarD5.getLong(iA21), ab5VarD5.getLong(iA23), ab5VarD5.F(iA19), ab5VarD5.F(iA20)));
                    }
                    ab5VarD5.close();
                    return arrayList3;
                } catch (Throwable th) {
                    ab5VarD5.close();
                    throw th;
                }
            case 13:
                va5 va5Var7 = (va5) obj;
                va5Var7.getClass();
                ab5 ab5VarD6 = va5Var7.d0("DELETE FROM tab_groups");
                try {
                    ab5VarD6.Y();
                    return nm6Var;
                } finally {
                    ab5VarD6.close();
                }
            case 14:
                va5 va5Var8 = (va5) obj;
                va5Var8.getClass();
                ab5 ab5VarD7 = va5Var8.d0("SELECT MAX(position) FROM tab_groups");
                try {
                    if (ab5VarD7.Y() && !ab5VarD7.isNull(0)) {
                        numValueOf = Integer.valueOf((int) ab5VarD7.getLong(0));
                        break;
                    }
                    return numValueOf;
                } finally {
                    ab5VarD7.close();
                }
            case xb8.e /* 15 */:
                va5 va5Var9 = (va5) obj;
                va5Var9.getClass();
                ab5 ab5VarD8 = va5Var9.d0("SELECT * FROM tab_groups ORDER BY position ASC");
                try {
                    int iA24 = or7.a(ab5VarD8, "id");
                    int iA25 = or7.a(ab5VarD8, "name");
                    int iA26 = or7.a(ab5VarD8, "colorArgb");
                    int iA27 = or7.a(ab5VarD8, "position");
                    int iA28 = or7.a(ab5VarD8, "createdAt");
                    ArrayList arrayList4 = new ArrayList();
                    while (ab5VarD8.Y()) {
                        arrayList4.add(new h46((int) ab5VarD8.getLong(iA27), ab5VarD8.getLong(iA26), ab5VarD8.getLong(iA28), ab5VarD8.F(iA24), ab5VarD8.F(iA25)));
                    }
                    ab5VarD8.close();
                    return arrayList4;
                } catch (Throwable th2) {
                    ab5VarD8.close();
                    throw th2;
                }
            case 16:
                ((Integer) obj).intValue();
                return g86.a;
            case 17:
                i96 i96Var = (i96) obj;
                String str2 = i96Var.g.l;
                long j = i96Var.f;
                int i = zb6.c;
                int i2 = (int) (j & 4294967295L);
                if (i2 > 0) {
                    fp1 fp1VarC = l48.c();
                    if (fp1VarC != null) {
                        int iB = fp1VarC.b(i2 - 1, str2);
                        if (iB >= 0) {
                            iOffsetByCodePoints = iB;
                        } else if (i2 <= 0) {
                            iOffsetByCodePoints = -1;
                        } else {
                            iOffsetByCodePoints = Character.offsetByCodePoints(str2, i2, -1);
                        }
                    } else if (i2 <= 0) {
                        iOffsetByCodePoints = -1;
                    } else {
                        iOffsetByCodePoints = Character.offsetByCodePoints(str2, i2, -1);
                    }
                } else {
                    iOffsetByCodePoints = -1;
                }
                if (iOffsetByCodePoints == -1) {
                    return null;
                }
                return new rc1(((int) (i96Var.f & 4294967295L)) - iOffsetByCodePoints, 0);
            case 18:
                i96 i96Var2 = (i96) obj;
                int iE = i96Var2.e();
                if (iE == -1) {
                    return null;
                }
                long jH = i96Var2.h();
                int i3 = zb6.c;
                return new rc1(0, iE - ((int) (jH & 4294967295L)));
            case 19:
                i96 i96Var3 = (i96) obj;
                Integer numG = i96Var3.g();
                if (numG == null) {
                    return null;
                }
                int iIntValue = numG.intValue();
                long jH2 = i96Var3.h();
                int i4 = zb6.c;
                return new rc1(((int) (jH2 & 4294967295L)) - iIntValue, 0);
            case 20:
                i96 i96Var4 = (i96) obj;
                Integer numF = i96Var4.f();
                if (numF == null) {
                    return null;
                }
                int iIntValue2 = numF.intValue();
                long jH3 = i96Var4.h();
                int i5 = zb6.c;
                return new rc1(0, iIntValue2 - ((int) (jH3 & 4294967295L)));
            case 21:
                i96 i96Var5 = (i96) obj;
                Integer numD = i96Var5.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue3 = numD.intValue();
                long jH4 = i96Var5.h();
                int i6 = zb6.c;
                return new rc1(((int) (jH4 & 4294967295L)) - iIntValue3, 0);
            case 22:
                i96 i96Var6 = (i96) obj;
                Integer numC = i96Var6.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue4 = numC.intValue();
                long jH5 = i96Var6.h();
                int i7 = zb6.c;
                return new rc1(0, iIntValue4 - ((int) (jH5 & 4294967295L)));
            case 23:
                return Boolean.valueOf(((c15) obj) == null);
            case 24:
                return nm6Var;
            case 25:
                return nm6Var;
            case 26:
                return ToolKt.snakeToCamelCase$lambda$0((kl3) obj);
            case 27:
                return ToolKt.camelToSnakeCase$lambda$0((kl3) obj);
            case 28:
                ab5 ab5Var = (ab5) obj;
                ab5Var.getClass();
                return Boolean.valueOf(ab5Var.Y());
            default:
                ab5 ab5Var2 = (ab5) obj;
                ab5Var2.getClass();
                do5 do5Var = new do5();
                while (ab5Var2.Y()) {
                    do5Var.add(Integer.valueOf((int) ab5Var2.getLong(0)));
                }
                return do5Var.b();
        }
    }
}
