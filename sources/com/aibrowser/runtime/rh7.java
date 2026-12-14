package com.aibrowser.runtime;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rh7 extends l1 {
    public final /* synthetic */ byte l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rh7(Unsafe unsafe, byte b) {
        super(unsafe);
        this.l = b;
    }

    @Override // com.aibrowser.runtime.l1
    public final double f0(long j, Object obj) {
        byte b = this.l;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(((Unsafe) obj2).getLong(obj, j));
    }

    @Override // com.aibrowser.runtime.l1
    public final float k0(long j, Object obj) {
        byte b = this.l;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(((Unsafe) obj2).getInt(obj, j));
    }

    @Override // com.aibrowser.runtime.l1
    public final void m0(Object obj, long j, boolean z) {
        switch (this.l) {
            case 0:
                if (!sh7.g) {
                    sh7.d(z ? (byte) 1 : (byte) 0, j, obj);
                } else {
                    sh7.c(z ? (byte) 1 : (byte) 0, j, obj);
                }
                break;
            default:
                if (!sh7.g) {
                    sh7.d(z ? (byte) 1 : (byte) 0, j, obj);
                } else {
                    sh7.c(z ? (byte) 1 : (byte) 0, j, obj);
                }
                break;
        }
    }

    @Override // com.aibrowser.runtime.l1
    public final void n0(byte b, long j, Object obj) {
        switch (this.l) {
            case 0:
                if (!sh7.g) {
                    sh7.d(b, j, obj);
                } else {
                    sh7.c(b, j, obj);
                }
                break;
            default:
                if (!sh7.g) {
                    sh7.d(b, j, obj);
                } else {
                    sh7.c(b, j, obj);
                }
                break;
        }
    }

    @Override // com.aibrowser.runtime.l1
    public final void o0(Object obj, long j, double d) {
        byte b = this.l;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                ((Unsafe) obj2).putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                ((Unsafe) obj2).putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // com.aibrowser.runtime.l1
    public final void p0(Object obj, long j, float f) {
        byte b = this.l;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                ((Unsafe) obj2).putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                ((Unsafe) obj2).putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // com.aibrowser.runtime.l1
    public final boolean q0(long j, Object obj) {
        switch (this.l) {
            case 0:
                return sh7.g ? sh7.j(j, obj) : sh7.k(j, obj);
            default:
                return sh7.g ? sh7.j(j, obj) : sh7.k(j, obj);
        }
    }
}
