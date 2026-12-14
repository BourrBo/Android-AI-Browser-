package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ak6 implements k82 {
    public final /* synthetic */ byte k;

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Exception {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                f03 f03Var = (f03) obj;
                f03Var.getClass();
                j03 j03Var = f03Var.a;
                if (j03Var == null) {
                    return "*";
                }
                a03 a03Var = f03Var.b;
                bk6 bk6Var = a03Var instanceof bk6 ? (bk6) a03Var : null;
                String strA = bk6Var != null ? bk6Var.a(true) : String.valueOf(a03Var);
                int iOrdinal = j03Var.ordinal();
                if (iOrdinal == 0) {
                    return strA;
                }
                if (iOrdinal == 1) {
                    return "in ".concat(strA);
                }
                if (iOrdinal == 2) {
                    return "out ".concat(strA);
                }
                bv1.p();
                return null;
            case 1:
                e81 e81Var = (e81) obj;
                e81Var.getClass();
                se8.b(e81Var, ':');
                e81.j(e81Var);
                return nm6Var;
            case 2:
                e81 e81Var2 = (e81) obj;
                e81Var2.getClass();
                e81.j(e81Var2);
                return nm6Var;
            case 3:
                e81 e81Var3 = (e81) obj;
                e81Var3.getClass();
                e81Var3.a("z");
                return nm6Var;
            case 4:
                e81 e81Var4 = (e81) obj;
                e81Var4.getClass();
                se8.c(e81Var4, "Z", new ak6((byte) 7));
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                e81 e81Var5 = (e81) obj;
                e81Var5.getClass();
                e81Var5.a("z");
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                e81 e81Var6 = (e81) obj;
                e81Var6.getClass();
                se8.c(e81Var6, "Z", new ak6((byte) 8));
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                e81 e81Var7 = (e81) obj;
                e81Var7.getClass();
                e81.p(e81Var7);
                se8.b(e81Var7, ':');
                e81.d(e81Var7);
                se8.c(e81Var7, "", new ak6((byte) 1));
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                e81 e81Var8 = (e81) obj;
                e81Var8.getClass();
                e81.p(e81Var8);
                se8.c(e81Var8, "", new ak6((byte) 9));
                return nm6Var;
            case lo8.a /* 9 */:
                e81 e81Var9 = (e81) obj;
                e81Var9.getClass();
                e81.d(e81Var9);
                se8.c(e81Var9, "", new ak6((byte) 2));
                return nm6Var;
            case lo8.b /* 10 */:
                y71 y71Var = (y71) obj;
                se8.a(y71Var, new k82[]{new ak6((byte) 19)}, new ak6((byte) 24));
                y71Var.g(new c20(new u81(pe4.k)));
                se8.a(y71Var, new k82[]{new ak6((byte) 25)}, new ak6((byte) 26));
                se8.a(y71Var, new k82[]{new ak6((byte) 27)}, new ak6((byte) 11));
                se8.a(y71Var, new k82[]{new ak6((byte) 12)}, new ak6((byte) 13));
                se8.a(y71Var, new k82[]{new ak6((byte) 14)}, new ak6((byte) 15));
                se8.b(y71Var, ' ');
                d81.l(y71Var);
                se8.b(y71Var, ':');
                d81.m(y71Var);
                se8.c(y71Var, ":0", new ak6((byte) 20));
                y71Var.a(" ");
                se8.a(y71Var, new k82[]{new ak6((byte) 21), new ak6((byte) 22)}, new ak6((byte) 23));
                return nm6Var;
            case 11:
                y71 y71Var2 = (y71) obj;
                ir3 ir3Var = ir3.b;
                y71Var2.getClass();
                ir3Var.getClass();
                y71Var2.g(new c20(new gr3(ir3Var)));
                return nm6Var;
            case lo8.c /* 12 */:
                se8.b((y71) obj, '-');
                return nm6Var;
            case 13:
                se8.b((y71) obj, ' ');
                return nm6Var;
            case 14:
                y71 y71Var3 = (y71) obj;
                y71Var3.getClass();
                y71Var3.g(new c20(new h15()));
                return nm6Var;
            case xb8.e /* 15 */:
                f81.n((y71) obj);
                return nm6Var;
            case 16:
                y71 y71Var4 = (y71) obj;
                ho6 ho6Var = (ho6) io6.c.getValue();
                y71Var4.getClass();
                ho6Var.getClass();
                y71Var4.a.a(ho6Var.a);
                return nm6Var;
            case 17:
                se8.b((y71) obj, ',');
                return nm6Var;
            case 18:
                ((y71) obj).a(", ");
                return nm6Var;
            case 19:
                return nm6Var;
            case 20:
                y71 y71Var5 = (y71) obj;
                se8.b(y71Var5, ':');
                d81.i(y71Var5);
                return nm6Var;
            case 21:
                ((y71) obj).a("UT");
                return nm6Var;
            case 22:
                ((y71) obj).a("Z");
                return nm6Var;
            case 23:
                se8.c((y71) obj, "GMT", new ak6((byte) 16));
                return nm6Var;
            case 24:
                y71 y71Var6 = (y71) obj;
                y81 y81Var = y81.b;
                y71Var6.getClass();
                y81Var.getClass();
                y71Var6.g(new c20(new w81(y81Var)));
                se8.a(y71Var6, new k82[]{new ak6((byte) 17)}, new ak6((byte) 18));
                return nm6Var;
            case 25:
                se8.b((y71) obj, '-');
                return nm6Var;
            case 26:
                se8.b((y71) obj, ' ');
                return nm6Var;
            case 27:
                c81.f((y71) obj);
                return nm6Var;
            case 28:
                return nm6Var;
            default:
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0("SELECT * FROM web_apps ORDER BY updatedAt DESC");
                try {
                    int iA = or7.a(ab5VarD0, "id");
                    int iA2 = or7.a(ab5VarD0, "manifestUrl");
                    int iA3 = or7.a(ab5VarD0, "startUrl");
                    int iA4 = or7.a(ab5VarD0, "scopeUrl");
                    int iA5 = or7.a(ab5VarD0, "name");
                    int iA6 = or7.a(ab5VarD0, "shortName");
                    int iA7 = or7.a(ab5VarD0, "displayMode");
                    int iA8 = or7.a(ab5VarD0, "themeColorArgb");
                    int iA9 = or7.a(ab5VarD0, "installedAt");
                    int iA10 = or7.a(ab5VarD0, "updatedAt");
                    ArrayList arrayList = new ArrayList();
                    while (ab5VarD0.Y()) {
                        arrayList.add(new fu6(ab5VarD0.F(iA), ab5VarD0.F(iA2), ab5VarD0.F(iA3), ab5VarD0.F(iA4), ab5VarD0.F(iA5), ab5VarD0.F(iA6), ab5VarD0.F(iA7), ab5VarD0.isNull(iA8) ? null : Long.valueOf(ab5VarD0.getLong(iA8)), ab5VarD0.getLong(iA9), ab5VarD0.getLong(iA10)));
                        break;
                    }
                    return arrayList;
                } finally {
                    ab5VarD0.close();
                }
        }
    }

    public /* synthetic */ ak6(byte b) {
        this.k = b;
    }
}
