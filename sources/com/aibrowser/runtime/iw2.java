package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class iw2 {
    public final String a;

    public iw2(String str) {
        if (str != null) {
            this.a = str;
        } else {
            a(7);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 3 && i != 5) {
            switch (i) {
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                case lo8.a /* 9 */:
                case lo8.b /* 10 */:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 3 && i != 5) {
            switch (i) {
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                case lo8.a /* 9 */:
                case lo8.b /* 10 */:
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
            case 2:
                objArr[0] = "classId";
                break;
            case 3:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            case 4:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "fqName";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i == 3) {
            objArr[1] = "internalNameByClassId";
        } else if (i != 5) {
            switch (i) {
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    objArr[1] = "getFqNameForClassNameWithoutDollars";
                    break;
                case lo8.a /* 9 */:
                    objArr[1] = "getPackageFqName";
                    break;
                case lo8.b /* 10 */:
                    objArr[1] = "getInternalName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                    break;
            }
        } else {
            objArr[1] = "byFqNameWithoutInnerClasses";
        }
        switch (i) {
            case 1:
                objArr[2] = "byClassId";
                break;
            case 2:
                objArr[2] = "internalNameByClassId";
                break;
            case 3:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
                break;
            case 4:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[2] = "byFqNameWithoutInnerClasses";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "byInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 3 && i != 5) {
            switch (i) {
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                case lo8.a /* 9 */:
                case lo8.b /* 10 */:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static iw2 b(String str) {
        if (str != null) {
            return new iw2(str);
        }
        a(0);
        throw null;
    }

    public static String c(aq0 aq0Var) {
        c62 c62Var = aq0Var.a;
        String strReplace = aq0Var.b.a.a.replace('.', '$');
        if (!c62Var.a.c()) {
            strReplace = c62Var.a.a.replace('.', '/') + "/" + strReplace;
        }
        if (strReplace != null) {
            return strReplace;
        }
        a(3);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || iw2.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((iw2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
