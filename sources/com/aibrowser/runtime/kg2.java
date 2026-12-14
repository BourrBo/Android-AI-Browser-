package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kg2 {
    public final o82 a;
    public final /* synthetic */ byte b;

    public kg2(o82 o82Var, byte b) {
        this.b = b;
        this.a = o82Var;
    }

    public final float a(float f, o53 o53Var, o53 o53Var2) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat((int) (o53Var2.T(o53Var, (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(((int) (o53Var.p() >> 32)) / 2.0f) << 32)) & 4294967295L));
            default:
                return Float.intBitsToFloat((int) (o53Var2.T(o53Var, (((long) Float.floatToRawIntBits(((int) (o53Var.p() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)) >> 32));
        }
    }
}
