package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class oc8 {
    public static String a(jo0 jo0Var, es2 es2Var) {
        if (jo0Var.a(es2Var)) {
            return null;
        }
        return jo0Var.getDescription();
    }

    public static int b(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return 6;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return 7;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return 8;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return 9;
            case lo8.a /* 9 */:
                return 10;
            case lo8.b /* 10 */:
                return 11;
            case 11:
                return 12;
            case lo8.c /* 12 */:
                return 13;
            case 13:
                return 14;
            case 14:
                return 15;
            default:
                return 0;
        }
    }
}
