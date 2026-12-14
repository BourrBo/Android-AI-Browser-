package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jl6 extends ko2 {
    public final /* synthetic */ byte b = 0;

    public jl6(byte b) {
        super(Byte.valueOf(b));
    }

    @Override // com.aibrowser.runtime.rz0
    public final s43 a(xq3 xq3Var) {
        zr5 zr5VarZ;
        zr5 zr5VarZ2;
        zr5 zr5VarZ3;
        zr5 zr5VarZ4;
        byte b = this.b;
        vu1 vu1Var = vu1.J;
        xq3Var.getClass();
        switch (b) {
            case 0:
                uq3 uq3VarA = yi8.a(xq3Var, dy5.S);
                return (uq3VarA == null || (zr5VarZ = uq3VarA.Z()) == null) ? xu1.c(vu1Var, "UByte") : zr5VarZ;
            case 1:
                uq3 uq3VarA2 = yi8.a(xq3Var, dy5.U);
                return (uq3VarA2 == null || (zr5VarZ2 = uq3VarA2.Z()) == null) ? xu1.c(vu1Var, "UInt") : zr5VarZ2;
            case 2:
                uq3 uq3VarA3 = yi8.a(xq3Var, dy5.V);
                return (uq3VarA3 == null || (zr5VarZ3 = uq3VarA3.Z()) == null) ? xu1.c(vu1Var, "ULong") : zr5VarZ3;
            default:
                uq3 uq3VarA4 = yi8.a(xq3Var, dy5.T);
                return (uq3VarA4 == null || (zr5VarZ4 = uq3VarA4.Z()) == null) ? xu1.c(vu1Var, "UShort") : zr5VarZ4;
        }
    }

    @Override // com.aibrowser.runtime.rz0
    public final String toString() {
        byte b = this.b;
        Object obj = this.a;
        switch (b) {
            case 0:
                return ((Number) obj).intValue() + ".toUByte()";
            case 1:
                return ((Number) obj).intValue() + ".toUInt()";
            case 2:
                return ((Number) obj).longValue() + ".toULong()";
            default:
                return ((Number) obj).intValue() + ".toUShort()";
        }
    }

    public jl6(short s) {
        super(Short.valueOf(s));
    }

    public jl6(int i) {
        super(Integer.valueOf(i));
    }

    public jl6(long j) {
        super(Long.valueOf(j));
    }
}
