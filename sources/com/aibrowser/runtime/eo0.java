package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class eo0 extends ko2 {
    @Override // com.aibrowser.runtime.rz0
    public final s43 a(xq3 xq3Var) {
        xq3Var.getClass();
        y23 y23VarF = xq3Var.f();
        y23VarF.getClass();
        return y23VarF.t(mt4.CHAR);
    }

    @Override // com.aibrowser.runtime.rz0
    public final String toString() {
        String strValueOf;
        Object obj = this.a;
        Integer numValueOf = Integer.valueOf(((Character) obj).charValue());
        char cCharValue = ((Character) obj).charValue();
        switch (cCharValue) {
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                strValueOf = "\\b";
                break;
            case lo8.a /* 9 */:
                strValueOf = "\\t";
                break;
            case lo8.b /* 10 */:
                strValueOf = "\\n";
                break;
            case 11:
            default:
                byte type = (byte) Character.getType(cCharValue);
                strValueOf = (type != 0 && type != 13 && type != 14 && type != 15 && type != 16 && type != 18 && type != 19) ? String.valueOf(cCharValue) : "?";
                break;
            case lo8.c /* 12 */:
                strValueOf = "\\f";
                break;
            case '\r':
                strValueOf = "\\r";
                break;
        }
        return String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{numValueOf, strValueOf}, 2));
    }
}
