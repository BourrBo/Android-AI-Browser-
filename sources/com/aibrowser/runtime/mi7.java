package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mi7 implements mg7 {
    public static final mi7 b = new mi7(0);
    public static final mi7 c = new mi7(1);
    public static final mi7 d = new mi7(2);
    public static final mi7 e = new mi7(3);
    public static final mi7 f = new mi7(4);
    public static final mi7 g = new mi7(5);
    public static final mi7 h = new mi7(6);
    public static final mi7 i = new mi7(7);
    public static final mi7 j = new mi7(8);
    public final /* synthetic */ byte a;

    public /* synthetic */ mi7(byte b2) {
        this.a = b2;
    }

    @Override // com.aibrowser.runtime.mg7
    public final boolean a(int i2) {
        switch (this.a) {
            case 0:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case 1:
                return i2 == 0 || i2 == 1;
            case 2:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case 3:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 4:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 8 || i2 == 16 || i2 == 32 || i2 == 64 || i2 == 128;
            default:
                return i2 == 0 || i2 == 1;
        }
    }
}
