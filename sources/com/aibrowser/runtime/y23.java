package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y23 {
    public static final cv3 e = cv3.g("<built-ins module>");
    public yq3 a;
    public final ai3 b;
    public final xh3 c;
    public final ci3 d;

    public y23(ci3 ci3Var) {
        this.d = ci3Var;
        ci3Var.a(new w23(this, (byte) 0));
        byte b = 1;
        this.b = new ai3(ci3Var, new w23(this, b));
        this.c = ci3Var.b(new sn(this, b));
    }

    public static boolean A(f91 f91Var) {
        if (f91Var != null) {
            return rf1.h(f91Var, oe0.class, false) != null;
        }
        a(9);
        throw null;
    }

    public static boolean B(s43 s43Var, d62 d62Var) {
        if (s43Var == null) {
            a(97);
            throw null;
        }
        if (d62Var != null) {
            return I(s43Var.o0(), d62Var);
        }
        a(98);
        throw null;
    }

    public static boolean C(s43 s43Var, d62 d62Var) {
        if (d62Var != null) {
            return B(s43Var, d62Var) && !s43Var.p0();
        }
        a(135);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean D(i91 i91Var) {
        if (i91Var.s0().getAnnotations().J(dy5.m)) {
            return true;
        }
        if (!(i91Var instanceof su4)) {
            return false;
        }
        su4 su4Var = (su4) i91Var;
        boolean zT = su4Var.T();
        vu4 vu4VarB = su4Var.b();
        zu4 zu4VarC = su4Var.c();
        if (vu4VarB == null || !D(vu4VarB)) {
            return false;
        }
        if (zT) {
            return zu4VarC != null && D(zu4VarC);
        }
        return true;
    }

    public static boolean E(s43 s43Var, d62 d62Var) {
        if (s43Var == null) {
            a(105);
            throw null;
        }
        if (d62Var != null) {
            return !s43Var.p0() && B(s43Var, d62Var);
        }
        a(106);
        throw null;
    }

    public static boolean F(s43 s43Var) {
        if (s43Var != null) {
            return B(s43Var, dy5.b) && !lk6.e(s43Var);
        }
        a(136);
        throw null;
    }

    public static boolean G(s43 s43Var) {
        if (s43Var.p0()) {
            return false;
        }
        pq0 pq0VarA = s43Var.o0().A();
        return (pq0VarA instanceof uq3) && u((uq3) pq0VarA) != null;
    }

    public static boolean H(s43 s43Var) {
        return E(s43Var, dy5.f);
    }

    public static boolean I(zi6 zi6Var, d62 d62Var) {
        if (zi6Var == null) {
            a(101);
            throw null;
        }
        if (d62Var != null) {
            pq0 pq0VarA = zi6Var.A();
            return (pq0VarA instanceof uq3) && b((uq3) pq0VarA, d62Var);
        }
        a(102);
        throw null;
    }

    public static boolean J(f91 f91Var) {
        while (f91Var != null) {
            if (f91Var instanceof ie4) {
                c62 c62Var = ((je4) ((ie4) f91Var)).o;
                cv3 cv3Var = ey5.j;
                c62Var.getClass();
                cv3Var.getClass();
                return c62Var.a.h(cv3Var);
            }
            f91Var = f91Var.q();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 11 && i != 13 && i != 15 && i != 69 && i != 74 && i != 81 && i != 84 && i != 86 && i != 87) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 3:
                case 4:
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 11 && i != 13 && i != 15 && i != 69 && i != 74 && i != 81 && i != 84 && i != 86 && i != 87) {
            switch (i) {
                case 3:
                case 4:
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    i2 = 2;
                    break;
                default:
                    switch (i) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            i2 = 2;
                            break;
                        default:
                            switch (i) {
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    i2 = 2;
                                    break;
                                default:
                                    switch (i) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            i2 = 2;
                                            break;
                                        default:
                                            i2 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 72:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 11:
            case 13:
            case xb8.e /* 15 */:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 76:
            case 77:
            case 89:
            case 96:
            case 103:
            case 107:
            case 108:
            case 143:
            case 146:
            case 147:
            case 149:
            case 157:
            case 158:
            case 159:
                objArr[0] = "descriptor";
                break;
            case lo8.c /* 12 */:
            case 98:
            case 100:
            case 102:
            case 104:
            case 106:
            case 135:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case 88:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 97:
            case 99:
            case 105:
            case 109:
            case 110:
            case 111:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 144:
            case 145:
            case 148:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 161:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
            case 70:
                objArr[0] = "arrayType";
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case 83:
            case 85:
                objArr[0] = "argument";
                break;
            case 80:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case 112:
                objArr[0] = "classDescriptor";
                break;
            case 160:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 11) {
            objArr[1] = "getBuiltInsPackageScope";
        } else if (i == 13) {
            objArr[1] = "getBuiltInClassByFqName";
        } else if (i == 15) {
            objArr[1] = "getBuiltInClassByName";
        } else if (i == 69) {
            objArr[1] = "getArrayElementType";
        } else if (i == 74) {
            objArr[1] = "getPrimitiveArrayKotlinType";
        } else if (i == 81 || i == 84) {
            objArr[1] = "getArrayType";
        } else if (i == 86) {
            objArr[1] = "getEnumType";
        } else if (i != 87) {
            switch (i) {
                case 3:
                    objArr[1] = "getAdditionalClassPartsProvider";
                    break;
                case 4:
                    objArr[1] = "getPlatformDependentDeclarationFilter";
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    objArr[1] = "getClassDescriptorFactories";
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    objArr[1] = "getStorageManager";
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    objArr[1] = "getBuiltInsModule";
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    objArr[1] = "getBuiltInPackagesImportedByDefault";
                    break;
                default:
                    switch (i) {
                        case 18:
                            objArr[1] = "getSuspendFunction";
                            break;
                        case 19:
                            objArr[1] = "getKFunction";
                            break;
                        case 20:
                            objArr[1] = "getKSuspendFunction";
                            break;
                        case 21:
                            objArr[1] = "getKClass";
                            break;
                        case 22:
                            objArr[1] = "getKType";
                            break;
                        case 23:
                            objArr[1] = "getKCallable";
                            break;
                        case 24:
                            objArr[1] = "getKProperty";
                            break;
                        case 25:
                            objArr[1] = "getKProperty0";
                            break;
                        case 26:
                            objArr[1] = "getKProperty1";
                            break;
                        case 27:
                            objArr[1] = "getKProperty2";
                            break;
                        case 28:
                            objArr[1] = "getKMutableProperty0";
                            break;
                        case 29:
                            objArr[1] = "getKMutableProperty1";
                            break;
                        case 30:
                            objArr[1] = "getKMutableProperty2";
                            break;
                        case 31:
                            objArr[1] = "getIterator";
                            break;
                        case 32:
                            objArr[1] = "getIterable";
                            break;
                        case 33:
                            objArr[1] = "getMutableIterable";
                            break;
                        case 34:
                            objArr[1] = "getMutableIterator";
                            break;
                        case 35:
                            objArr[1] = "getCollection";
                            break;
                        case 36:
                            objArr[1] = "getMutableCollection";
                            break;
                        case 37:
                            objArr[1] = "getList";
                            break;
                        case 38:
                            objArr[1] = "getMutableList";
                            break;
                        case 39:
                            objArr[1] = "getSet";
                            break;
                        case 40:
                            objArr[1] = "getMutableSet";
                            break;
                        case 41:
                            objArr[1] = "getMap";
                            break;
                        case 42:
                            objArr[1] = "getMutableMap";
                            break;
                        case 43:
                            objArr[1] = "getMapEntry";
                            break;
                        case 44:
                            objArr[1] = "getMutableMapEntry";
                            break;
                        case 45:
                            objArr[1] = "getListIterator";
                            break;
                        case 46:
                            objArr[1] = "getMutableListIterator";
                            break;
                        default:
                            switch (i) {
                                case 48:
                                    objArr[1] = "getBuiltInTypeByClassName";
                                    break;
                                case 49:
                                    objArr[1] = "getNothingType";
                                    break;
                                case 50:
                                    objArr[1] = "getNullableNothingType";
                                    break;
                                case 51:
                                    objArr[1] = "getAnyType";
                                    break;
                                case 52:
                                    objArr[1] = "getNullableAnyType";
                                    break;
                                case 53:
                                    objArr[1] = "getDefaultBound";
                                    break;
                                default:
                                    switch (i) {
                                        case 55:
                                            objArr[1] = "getPrimitiveKotlinType";
                                            break;
                                        case 56:
                                            objArr[1] = "getNumberType";
                                            break;
                                        case 57:
                                            objArr[1] = "getByteType";
                                            break;
                                        case 58:
                                            objArr[1] = "getShortType";
                                            break;
                                        case 59:
                                            objArr[1] = "getIntType";
                                            break;
                                        case 60:
                                            objArr[1] = "getLongType";
                                            break;
                                        case 61:
                                            objArr[1] = "getFloatType";
                                            break;
                                        case 62:
                                            objArr[1] = "getDoubleType";
                                            break;
                                        case 63:
                                            objArr[1] = "getCharType";
                                            break;
                                        case 64:
                                            objArr[1] = "getBooleanType";
                                            break;
                                        case 65:
                                            objArr[1] = "getUnitType";
                                            break;
                                        case 66:
                                            objArr[1] = "getStringType";
                                            break;
                                        case 67:
                                            objArr[1] = "getIterableType";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "getAnnotationType";
        }
        switch (i) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 11:
            case 13:
            case xb8.e /* 15 */:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                break;
            case lo8.a /* 9 */:
                objArr[2] = "isBuiltIn";
                break;
            case lo8.b /* 10 */:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case lo8.c /* 12 */:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case 70:
                objArr[2] = "getArrayElementTypeOrNull";
                break;
            case 71:
            case 72:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case 89:
            case 90:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 91:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case 102:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 103:
            case 104:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 108:
            case 109:
                objArr[2] = "isAny";
                break;
            case 110:
            case 112:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case 114:
                objArr[2] = "isChar";
                break;
            case 115:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 116:
                objArr[2] = "isInt";
                break;
            case 117:
                objArr[2] = "isByte";
                break;
            case 118:
                objArr[2] = "isLong";
                break;
            case 119:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 120:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case 124:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case 126:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case 128:
                objArr[2] = "isUByteArray";
                break;
            case 129:
                objArr[2] = "isUShortArray";
                break;
            case 130:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case 132:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 133:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 136:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 139:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 140:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case 143:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 144:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 145:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 146:
                objArr[2] = "isMemberOfAny";
                break;
            case 147:
            case 148:
                objArr[2] = "isEnum";
                break;
            case 149:
            case 150:
                objArr[2] = "isComparable";
                break;
            case 151:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 152:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 154:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 155:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 156:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case 158:
                objArr[2] = "isKClass";
                break;
            case 159:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 160:
                objArr[2] = "isDeprecated";
                break;
            case 161:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 11 && i != 13 && i != 15 && i != 69 && i != 74 && i != 81 && i != 84 && i != 86 && i != 87) {
            switch (i) {
                case 3:
                case 4:
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    break;
                default:
                    switch (i) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            break;
                        default:
                            switch (i) {
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    break;
                                default:
                                    switch (i) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(uq3 uq3Var, d62 d62Var) {
        if (uq3Var == null) {
            a(103);
            throw null;
        }
        if (d62Var != null) {
            return uq3Var.getName().equals(d62Var.g()) && d62Var.equals(rf1.f(uq3Var));
        }
        a(104);
        throw null;
    }

    public static mt4 s(pq0 pq0Var) {
        if (dy5.e0.contains(pq0Var.getName())) {
            return (mt4) dy5.g0.get(rf1.f(pq0Var));
        }
        return null;
    }

    public static mt4 u(uq3 uq3Var) {
        if (dy5.d0.contains(uq3Var.getName())) {
            return (mt4) dy5.f0.get(rf1.f(uq3Var));
        }
        return null;
    }

    public static boolean y(s43 s43Var) {
        if (s43Var != null) {
            return B(s43Var, dy5.a);
        }
        a(139);
        throw null;
    }

    public static boolean z(s43 s43Var) {
        if (s43Var != null) {
            return B(s43Var, dy5.g);
        }
        a(88);
        throw null;
    }

    public final void c() throws IOException {
        cv3 cv3Var = e;
        cv3Var.getClass();
        ci3 ci3Var = this.d;
        yq3 yq3Var = new yq3(cv3Var, ci3Var, this, 48);
        this.a = yq3Var;
        me0.a.getClass();
        me0 me0Var = (me0) le0.b.getValue();
        yq3 yq3Var2 = this.a;
        Iterable iterableM = m();
        rn4 rn4VarQ = q();
        e6 e6VarD = d();
        ((ne0) me0Var).getClass();
        yq3Var2.getClass();
        iterableM.getClass();
        rn4VarQ.getClass();
        e6VarD.getClass();
        Set<c62> set = ey5.q;
        set.getClass();
        ArrayList arrayList = new ArrayList();
        for (c62 c62Var : set) {
            ie0.m.getClass();
            InputStream inputStreamU = qe0.u(ie0.a(c62Var));
            oe0 oe0VarB = inputStreamU != null ? na8.b(c62Var, ci3Var, yq3Var2, inputStreamU) : null;
            if (oe0VarB != null) {
                arrayList.add(oe0VarB);
            }
        }
        ke4 ke4Var = new ke4(arrayList);
        o oVar = new o(ci3Var, yq3Var2);
        sj3 sj3Var = new sj3(ke4Var, (byte) 17);
        ie0 ie0Var = ie0.m;
        wf1 wf1Var = new wf1(ci3Var, yq3Var2, sj3Var, new eh0(yq3Var2, oVar, ie0Var), ke4Var, iterableM, oVar, e6VarD, rn4VarQ, ie0Var.a, null, new pb5(ci3Var), 851968);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((oe0) it.next()).u0(wf1Var);
        }
        yq3Var.r = ke4Var;
        yq3 yq3Var3 = this.a;
        yq3Var3.getClass();
        yq3Var3.q = new ri1(ix.d1(new yq3[]{yq3Var3}));
    }

    public e6 d() {
        return vj8.m;
    }

    public final zr5 e() {
        zr5 zr5VarZ = k("Any").Z();
        if (zr5VarZ != null) {
            return zr5VarZ;
        }
        a(51);
        throw null;
    }

    public final s43 f(s43 s43Var) {
        if (s43Var == null) {
            a(68);
            throw null;
        }
        s43 s43VarG = g(s43Var);
        if (s43VarG != null) {
            return s43VarG;
        }
        lw.o("not array: ", s43Var);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    public final s43 g(s43 s43Var) {
        aq0 aq0VarF;
        aq0 aq0Var;
        uq3 uq3VarA;
        zr5 zr5VarZ;
        if (s43Var == null) {
            a(70);
            throw null;
        }
        if (!z(s43Var)) {
            pn6 pn6VarG = lk6.g(s43Var, false);
            s43 s43Var2 = (s43) ((x23) this.b.a()).b.get(pn6VarG);
            if (s43Var2 != null) {
                return s43Var2;
            }
            int i = rf1.a;
            pq0 pq0VarA = pn6VarG.o0().A();
            xq3 xq3VarD = pq0VarA == null ? null : rf1.d(pq0VarA);
            if (xq3VarD != null) {
                pq0 pq0VarA2 = pn6VarG.o0().A();
                if (pq0VarA2 == null) {
                    zr5VarZ = null;
                } else {
                    Set set = ln6.a;
                    cv3 name = pq0VarA2.getName();
                    name.getClass();
                    if (!ln6.d.contains(name) || (aq0VarF = tf1.f(pq0VarA2)) == null || (aq0Var = (aq0) ln6.b.get(aq0VarF)) == null || (uq3VarA = yi8.a(xq3VarD, aq0Var)) == null) {
                        zr5VarZ = null;
                    } else {
                        zr5VarZ = uq3VarA.Z();
                    }
                }
                if (zr5VarZ != null) {
                    return zr5VarZ;
                }
            }
        } else if (s43Var.m0().size() == 1) {
            return ((zj6) s43Var.m0().get(0)).b();
        }
        return null;
    }

    public final zr5 h(s43 s43Var) {
        if (s43Var != null) {
            return i(yp6.m, s43Var, pm8.m);
        }
        a(83);
        throw null;
    }

    public final zr5 i(yp6 yp6Var, s43 s43Var, wn wnVar) {
        if (s43Var != null) {
            return yo8.b(d98.b(wnVar), k("Array"), Collections.singletonList(new jy5(s43Var, yp6Var)));
        }
        a(79);
        throw null;
    }

    public final uq3 j(c62 c62Var) {
        if (c62Var == null) {
            a(12);
            throw null;
        }
        uq3 uq3VarB = rf8.b(l(), c62Var);
        if (uq3VarB != null) {
            return uq3VarB;
        }
        a(13);
        throw null;
    }

    public final uq3 k(String str) {
        if (str != null) {
            return (uq3) this.c.A(cv3.e(str));
        }
        a(14);
        throw null;
    }

    public final yq3 l() {
        this.a.getClass();
        yq3 yq3Var = this.a;
        if (yq3Var != null) {
            return yq3Var;
        }
        a(7);
        throw null;
    }

    public Iterable m() {
        List listSingletonList = Collections.singletonList(new ge0(this.d, l()));
        if (listSingletonList != null) {
            return listSingletonList;
        }
        a(5);
        throw null;
    }

    public final zr5 n() {
        zr5 zr5VarP = p();
        if (zr5VarP != null) {
            return zr5VarP;
        }
        a(53);
        throw null;
    }

    public final zr5 o() {
        zr5 zr5VarZ = k("Nothing").Z();
        if (zr5VarZ != null) {
            return zr5VarZ;
        }
        a(49);
        throw null;
    }

    public final zr5 p() {
        zr5 zr5VarS0 = e().s0(true);
        if (zr5VarS0 != null) {
            return zr5VarS0;
        }
        a(52);
        throw null;
    }

    public rn4 q() {
        return zs8.t;
    }

    public final zr5 r(mt4 mt4Var) {
        if (mt4Var == null) {
            a(73);
            throw null;
        }
        zr5 zr5Var = (zr5) ((x23) this.b.a()).a.get(mt4Var);
        if (zr5Var != null) {
            return zr5Var;
        }
        a(74);
        throw null;
    }

    public final zr5 t(mt4 mt4Var) {
        if (mt4Var == null) {
            a(54);
            throw null;
        }
        zr5 zr5VarZ = k(mt4Var.k.b()).Z();
        if (zr5VarZ != null) {
            return zr5VarZ;
        }
        a(55);
        throw null;
    }

    public final zr5 v() {
        zr5 zr5VarZ = k("String").Z();
        if (zr5VarZ != null) {
            return zr5VarZ;
        }
        a(66);
        throw null;
    }

    public final uq3 w(int i) {
        uq3 uq3VarJ = j(ey5.f.a(cv3.e(n92.d.b + i)));
        if (uq3VarJ != null) {
            return uq3VarJ;
        }
        a(18);
        throw null;
    }

    public final zr5 x() {
        zr5 zr5VarZ = k("Unit").Z();
        if (zr5VarZ != null) {
            return zr5VarZ;
        }
        a(65);
        throw null;
    }
}
