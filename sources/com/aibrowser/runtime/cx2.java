package com.aibrowser.runtime;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum cx2 {
    BOOLEAN(mt4.BOOLEAN, "boolean", "Z", "java.lang.Boolean"),
    CHAR(mt4.CHAR, "char", "C", "java.lang.Character"),
    BYTE(mt4.BYTE, "byte", "B", "java.lang.Byte"),
    SHORT(mt4.SHORT, "short", o94.l, "java.lang.Short"),
    INT(mt4.INT, "int", "I", "java.lang.Integer"),
    FLOAT(mt4.FLOAT, "float", "F", "java.lang.Float"),
    LONG(mt4.LONG, "long", "J", "java.lang.Long"),
    DOUBLE(mt4.DOUBLE, "double", o94.m, "java.lang.Double");

    public final mt4 k;
    public final String l;
    public final String m;
    public final c62 n;
    public static final HashMap w = new HashMap();
    public static final EnumMap x = new EnumMap(mt4.class);
    public static final HashMap y = new HashMap();
    public static final HashSet z = new HashSet();
    public static final HashMap A = new HashMap();

    static {
        for (cx2 cx2Var : values()) {
            HashMap map = w;
            String str = cx2Var.l;
            String str2 = cx2Var.m;
            map.put(str, cx2Var);
            x.put(cx2Var.c(), cx2Var);
            y.put(str2, cx2Var);
            String strReplace = cx2Var.n.a.a.replace('.', '/');
            z.add(strReplace);
            A.put(strReplace, ps4.m("(", str2, ")L", strReplace, ";"));
        }
    }

    cx2(mt4 mt4Var, String str, String str2, String str3) {
        if (mt4Var == null) {
            a(8);
            throw null;
        }
        this.k = mt4Var;
        this.l = str;
        this.m = str2;
        this.n = new c62(str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 4 && i != 6) {
            switch (i) {
                case lo8.c /* 12 */:
                case 13:
                case 14:
                case xb8.e /* 15 */:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 4 && i != 6) {
            switch (i) {
                case lo8.c /* 12 */:
                case 13:
                case 14:
                case xb8.e /* 15 */:
                    i2 = 2;
                    break;
                default:
                    i2 = 3;
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "methodDescriptor";
                break;
            case 3:
            case lo8.a /* 9 */:
                objArr[0] = "name";
                break;
            case 4:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case lo8.c /* 12 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[0] = "type";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.b /* 10 */:
                objArr[0] = "desc";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "primitiveType";
                break;
            case 11:
                objArr[0] = "wrapperClassName";
                break;
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i != 4 && i != 6) {
            switch (i) {
                case lo8.c /* 12 */:
                    objArr[1] = "getPrimitiveType";
                    break;
                case 13:
                    objArr[1] = "getJavaKeywordName";
                    break;
                case 14:
                    objArr[1] = "getDesc";
                    break;
                case xb8.e /* 15 */:
                    objArr[1] = "getWrapperFqName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                    break;
            }
        } else {
            objArr[1] = "get";
        }
        switch (i) {
            case 1:
            case 2:
                objArr[2] = "isBoxingMethodDescriptor";
                break;
            case 3:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[2] = "get";
                break;
            case 4:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case lo8.c /* 12 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[2] = "getByDesc";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "isWrapperClassInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 6) {
            switch (i) {
                case lo8.c /* 12 */:
                case 13:
                case 14:
                case xb8.e /* 15 */:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static cx2 b(String str) {
        cx2 cx2Var = (cx2) w.get(str);
        if (cx2Var != null) {
            return cx2Var;
        }
        throw new AssertionError("Non-primitive type name passed: ".concat(str));
    }

    public final mt4 c() {
        mt4 mt4Var = this.k;
        if (mt4Var != null) {
            return mt4Var;
        }
        a(12);
        throw null;
    }
}
