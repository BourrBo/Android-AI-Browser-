package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p35 extends b50 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p35(byte b) {
        super((byte) 1);
        this.b = b;
    }

    @Override // com.aibrowser.runtime.b50
    public final boolean d(Number number, Number number2) {
        switch (this.b) {
            case 0:
                return number.floatValue() >= number2.floatValue();
            case 1:
                return number.floatValue() > number2.floatValue();
            case 2:
                return number.floatValue() <= number2.floatValue();
            default:
                return number.floatValue() < number2.floatValue();
        }
    }
}
