package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum cv4 implements ro2 {
    BYTE(0),
    CHAR(1),
    SHORT(2),
    INT(3),
    LONG(4),
    FLOAT(5),
    DOUBLE(6),
    BOOLEAN(7),
    STRING(8),
    CLASS(9),
    ENUM(10),
    ANNOTATION(11),
    ARRAY(12);

    public final byte k;

    /* JADX WARN: Multi-variable type inference failed */
    cv4(int i) {
        this.k = i;
    }

    public static cv4 b(int i) {
        switch (i) {
            case 0:
                return BYTE;
            case 1:
                return CHAR;
            case 2:
                return SHORT;
            case 3:
                return INT;
            case 4:
                return LONG;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return FLOAT;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return DOUBLE;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return BOOLEAN;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return STRING;
            case lo8.a /* 9 */:
                return CLASS;
            case lo8.b /* 10 */:
                return ENUM;
            case 11:
                return ANNOTATION;
            case lo8.c /* 12 */:
                return ARRAY;
            default:
                return null;
        }
    }

    @Override // com.aibrowser.runtime.ro2
    public final int a() {
        return this.k;
    }
}
