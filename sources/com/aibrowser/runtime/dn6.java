package com.aibrowser.runtime;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dn6 extends g83 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dn6(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // com.aibrowser.runtime.g83
    public final boolean f(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (fn6.g) {
                    return fn6.e(j, obj);
                }
                return ((byte) ((fn6.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
            default:
                return ((Unsafe) this.a).getBoolean(obj, j);
        }
    }

    @Override // com.aibrowser.runtime.g83
    public final double h(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Double.longBitsToDouble(((Unsafe) this.a).getLong(obj, j));
            default:
                return ((Unsafe) this.a).getDouble(obj, j);
        }
    }

    @Override // com.aibrowser.runtime.g83
    public final float i(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat(((Unsafe) this.a).getInt(obj, j));
            default:
                return ((Unsafe) this.a).getFloat(obj, j);
        }
    }

    @Override // com.aibrowser.runtime.g83
    public final void l(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!fn6.g) {
                    fn6.l(z ? (byte) 1 : (byte) 0, j, obj);
                } else {
                    fn6.k(z ? (byte) 1 : (byte) 0, j, obj);
                }
                break;
            default:
                ((Unsafe) this.a).putBoolean(obj, j, z);
                break;
        }
    }

    @Override // com.aibrowser.runtime.g83
    public final void m(byte b, long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!fn6.g) {
                    fn6.l(b, j, obj);
                } else {
                    fn6.k(b, j, obj);
                }
                break;
            default:
                ((Unsafe) this.a).putByte(obj, j, b);
                break;
        }
    }

    @Override // com.aibrowser.runtime.g83
    public final void n(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                ((Unsafe) this.a).putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                ((Unsafe) this.a).putDouble(obj, j, d);
                break;
        }
    }

    @Override // com.aibrowser.runtime.g83
    public final void o(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                ((Unsafe) this.a).putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                ((Unsafe) this.a).putFloat(obj, j, f);
                break;
        }
    }

    @Override // com.aibrowser.runtime.g83
    public boolean s() {
        switch (this.b) {
            case 1:
                if (!super.s()) {
                    return false;
                }
                try {
                    Class<?> cls = ((Unsafe) this.a).getClass();
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getByte", Object.class, cls2);
                    cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                    cls.getMethod("getBoolean", Object.class, cls2);
                    cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                    cls.getMethod("getFloat", Object.class, cls2);
                    cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                    cls.getMethod("getDouble", Object.class, cls2);
                    cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                    return true;
                } catch (Throwable th) {
                    fn6.i(th);
                    return false;
                }
            default:
                return super.s();
        }
    }

    @Override // com.aibrowser.runtime.g83
    public final boolean t() {
        switch (this.b) {
            case 0:
                return false;
            default:
                Unsafe unsafe = (Unsafe) this.a;
                if (unsafe == null) {
                    return false;
                }
                try {
                    Class<?> cls = unsafe.getClass();
                    cls.getMethod("objectFieldOffset", Field.class);
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getLong", Object.class, cls2);
                    if (fn6.c() == null) {
                        return false;
                    }
                    try {
                        Class<?> cls3 = unsafe.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        fn6.i(th);
                        return false;
                    }
                } catch (Throwable th2) {
                    fn6.i(th2);
                    return false;
                }
        }
    }
}
