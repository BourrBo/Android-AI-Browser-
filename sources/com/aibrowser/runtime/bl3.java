package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bl3 {
    public final kr a;

    public bl3(sx6 sx6Var, sx6 sx6Var2, qs4 qs4Var) {
        this.a = new kr((Object) sx6Var, (Object) sx6Var2, (Object) qs4Var, (byte) 10);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0104  */
    /* JADX WARN: Code duplicated, block: B:41:0x010d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0113  */
    /* JADX WARN: Code duplicated, block: B:44:0x0124  */
    /* JADX WARN: Code duplicated, block: B:45:0x0135  */
    /* JADX WARN: Code duplicated, block: B:47:0x013d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0145  */
    /* JADX WARN: Code duplicated, block: B:50:0x0152  */
    /* JADX WARN: Code duplicated, block: B:51:0x015e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0162  */
    /* JADX WARN: Code duplicated, block: B:55:0x0170  */
    /* JADX WARN: Code duplicated, block: B:56:0x0178  */
    /* JADX WARN: Code duplicated, block: B:57:0x0185  */
    /* JADX WARN: Code duplicated, block: B:58:0x018e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0192  */
    /* JADX WARN: Code duplicated, block: B:61:0x019d  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01df  */
    public static int a(kr krVar, Object obj, Object obj2) {
        int iJ;
        int size;
        int i;
        int i2;
        sx6 sx6Var;
        int iH;
        int size2;
        int i3;
        sx6 sx6Var2 = (sx6) krVar.l;
        int i4 = gy1.c;
        int iJ2 = 1;
        int iH2 = bs0.h(1);
        mx6 mx6Var = sx6.n;
        if (sx6Var2 == mx6Var) {
            iH2 *= 2;
        }
        switch (sx6Var2.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iJ = 8;
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue >> 31) ^ (iIntValue << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue >> 63) ^ (jLongValue << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 1:
                ((Float) obj).getClass();
                iJ = 4;
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue2 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 2:
                iJ = bs0.j(((Long) obj).longValue());
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue3 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue3 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 3:
                iJ = bs0.j(((Long) obj).longValue());
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue4 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue4 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 4:
                iJ = bs0.j(((Integer) obj).intValue());
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue5 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue5 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((Long) obj).getClass();
                iJ = 8;
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue6 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue6 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj).getClass();
                iJ = 4;
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue7 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue7 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Boolean) obj).getClass();
                iJ = 1;
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue8 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue8 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                if (obj instanceof uf0) {
                    size = ((uf0) obj).size();
                    i = bs0.i(size);
                    iJ = size + i;
                } else {
                    iJ = bs0.g((String) obj);
                }
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue9 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue9 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case lo8.a /* 9 */:
                iJ = ((ra2) ((e1) obj)).a(null);
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue10 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue10 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case lo8.b /* 10 */:
                size = ((ra2) ((e1) obj)).a(null);
                i = bs0.i(size);
                iJ = size + i;
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue11 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue11 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 11:
                if (obj instanceof uf0) {
                    size = ((uf0) obj).size();
                    i = bs0.i(size);
                } else {
                    size = ((byte[]) obj).length;
                    i = bs0.i(size);
                }
                iJ = size + i;
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue12 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue12 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case lo8.c /* 12 */:
                iJ = bs0.i(((Integer) obj).intValue());
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue13 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue13 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 13:
                iJ = bs0.j(((Integer) obj).intValue());
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue14 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue14 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 14:
                ((Integer) obj).getClass();
                iJ = 4;
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue15 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue15 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case xb8.e /* 15 */:
                ((Long) obj).getClass();
                iJ = 8;
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue16 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue16 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 16:
                int iIntValue17 = ((Integer) obj).intValue();
                iJ = bs0.i((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue18 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue17 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 17:
                long jLongValue18 = ((Long) obj).longValue();
                iJ = bs0.j((jLongValue18 >> 63) ^ (jLongValue18 << 1));
                i2 = iJ + iH2;
                sx6Var = (sx6) krVar.m;
                iH = bs0.h(2);
                if (sx6Var == mx6Var) {
                    iH *= 2;
                }
                switch (sx6Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 2:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = bs0.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                            iJ2 = i3 + size2;
                        } else {
                            iJ2 = bs0.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case lo8.a /* 9 */:
                        iJ2 = ((ra2) ((e1) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case lo8.b /* 10 */:
                        size2 = ((ra2) ((e1) obj2)).a(null);
                        i3 = bs0.i(size2);
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof uf0) {
                            size2 = ((uf0) obj2).size();
                            i3 = bs0.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i3 = bs0.i(size2);
                        }
                        iJ2 = i3 + size2;
                        return iJ2 + iH + i2;
                    case lo8.c /* 12 */:
                        iJ2 = bs0.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = bs0.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case xb8.e /* 15 */:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue19 = ((Integer) obj2).intValue();
                        iJ2 = bs0.i((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue19 = ((Long) obj2).longValue();
                        iJ2 = bs0.j((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                        return iJ2 + iH + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
