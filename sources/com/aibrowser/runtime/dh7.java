package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dh7 implements jh7 {
    public static final int[] l = new int[0];
    public static final Unsafe m;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final nf7 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final nr5 j;
    public final pw5 k;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new qh7());
        } catch (Throwable unused) {
            unsafe = null;
        }
        m = unsafe;
    }

    public dh7(int[] iArr, Object[] objArr, int i, int i2, nf7 nf7Var, int[] iArr2, int i3, int i4, nr5 nr5Var, pw5 pw5Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        boolean z = false;
        if (pw5Var != null && (nf7Var instanceof hg7)) {
            z = true;
        }
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = nr5Var;
        this.k = pw5Var;
        this.e = nf7Var;
    }

    public static Field D(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbR = ps4.r("Field ", str, " for ", name, " not found. Known fields are ");
            sbR.append(string);
            throw new RuntimeException(sbR.toString());
        }
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof kg7) {
            return ((kg7) obj).g();
        }
        return true;
    }

    public static final int r(byte[] bArr, int i, int i2, vh7 vh7Var, Class cls, rf7 rf7Var) {
        vh7 vh7Var2 = vh7.m;
        switch (vh7Var.ordinal()) {
            case 0:
                int i3 = i + 8;
                rf7Var.c = Double.valueOf(Double.longBitsToDouble(ad8.p(i, bArr)));
                return i3;
            case 1:
                int i4 = i + 4;
                rf7Var.c = Float.valueOf(Float.intBitsToFloat(ad8.c(i, bArr)));
                return i4;
            case 2:
            case 3:
                int iL = ad8.l(bArr, i, rf7Var);
                rf7Var.c = Long.valueOf(rf7Var.b);
                return iL;
            case 4:
            case lo8.c /* 12 */:
            case 13:
                int i5 = ad8.i(bArr, i, rf7Var);
                rf7Var.c = Integer.valueOf(rf7Var.a);
                return i5;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case xb8.e /* 15 */:
                int i6 = i + 8;
                rf7Var.c = Long.valueOf(ad8.p(i, bArr));
                return i6;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case 14:
                int i7 = i + 4;
                rf7Var.c = Integer.valueOf(ad8.c(i, bArr));
                return i7;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                int iL2 = ad8.l(bArr, i, rf7Var);
                rf7Var.c = Boolean.valueOf(rf7Var.b != 0);
                return iL2;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ad8.g(bArr, i, rf7Var);
            case lo8.a /* 9 */:
            default:
                throw new RuntimeException("unsupported field type.");
            case lo8.b /* 10 */:
                return ad8.d(gh7.c.a(cls), bArr, i, i2, rf7Var);
            case 11:
                return ad8.b(bArr, i, rf7Var);
            case 16:
                int i8 = ad8.i(bArr, i, rf7Var);
                rf7Var.c = Integer.valueOf(bd8.c(rf7Var.a));
                return i8;
            case 17:
                int iL3 = ad8.l(bArr, i, rf7Var);
                rf7Var.c = Long.valueOf(bd8.d(rf7Var.b));
                return iL3;
        }
    }

    public static ph7 t(Object obj) {
        kg7 kg7Var = (kg7) obj;
        ph7 ph7Var = kg7Var.zbc;
        if (ph7Var != ph7.f) {
            return ph7Var;
        }
        ph7 ph7VarB = ph7.b();
        kg7Var.zbc = ph7VarB;
        return ph7VarB;
    }

    public static int u(long j, Object obj) {
        return ((Integer) sh7.g(j, obj)).intValue();
    }

    public static int w(int i) {
        return (i >>> 20) & 255;
    }

    public static long y(long j, Object obj) {
        return ((Long) sh7.g(j, obj)).longValue();
    }

    public final jh7 A(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        jh7 jh7Var = (jh7) objArr[i3];
        if (jh7Var != null) {
            return jh7Var;
        }
        jh7 jh7VarA = gh7.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = jh7VarA;
        return jh7VarA;
    }

    public final Object B(int i, Object obj) {
        jh7 jh7VarA = A(i);
        int iX = x(i) & 1048575;
        if (!n(i, obj)) {
            return jh7VarA.h();
        }
        Object object = m.getObject(obj, iX);
        if (p(object)) {
            return object;
        }
        Object objH = jh7VarA.h();
        if (object != null) {
            jh7VarA.d(objH, object);
        }
        return objH;
    }

    public final Object C(int i, int i2, Object obj) {
        jh7 jh7VarA = A(i2);
        if (!q(i, i2, obj)) {
            return jh7VarA.h();
        }
        Object object = m.getObject(obj, x(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        Object objH = jh7VarA.h();
        if (object != null) {
            jh7VarA.d(objH, object);
        }
        return objH;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db A[PHI: r1
  0x00db: PHI (r1v34 int) = (r1v10 int), (r1v35 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.aibrowser.runtime.jh7
    public final int a(kg7 kg7Var) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i5 >= iArr.length) {
                int iHashCode = kg7Var.zbc.hashCode() + (i6 * 53);
                if (!this.f) {
                    return iHashCode;
                }
                return ((hg7) kg7Var).zbb.a.hashCode() + (iHashCode * 53);
            }
            int iX = x(i5);
            int i7 = 1048575 & iX;
            int iW = w(iX);
            int i8 = iArr[i5];
            long j = i7;
            int i9 = 1237;
            int iHashCode2 = 37;
            switch (iW) {
                case 0:
                    i = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(sh7.c.f0(j, kg7Var));
                    Charset charset = rg7.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(sh7.c.k0(j, kg7Var));
                    i6 = iFloatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    jDoubleToLongBits = sh7.f(j, kg7Var);
                    Charset charset2 = rg7.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    jDoubleToLongBits = sh7.f(j, kg7Var);
                    Charset charset3 = rg7.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    iFloatToIntBits = sh7.e(j, kg7Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    i = i6 * 53;
                    jDoubleToLongBits = sh7.f(j, kg7Var);
                    Charset charset4 = rg7.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    i2 = i6 * 53;
                    iFloatToIntBits = sh7.e(j, kg7Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    i3 = i6 * 53;
                    boolean zQ0 = sh7.c.q0(j, kg7Var);
                    Charset charset5 = rg7.a;
                    if (zQ0) {
                        i9 = 1231;
                    }
                    i6 = i9 + i3;
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    i2 = i6 * 53;
                    iFloatToIntBits = ((String) sh7.g(j, kg7Var)).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case lo8.a /* 9 */:
                    i4 = i6 * 53;
                    Object objG = sh7.g(j, kg7Var);
                    if (objG != null) {
                        iHashCode2 = objG.hashCode();
                    }
                    i6 = i4 + iHashCode2;
                    break;
                case lo8.b /* 10 */:
                    i2 = i6 * 53;
                    iFloatToIntBits = sh7.g(j, kg7Var).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    iFloatToIntBits = sh7.e(j, kg7Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case lo8.c /* 12 */:
                    i2 = i6 * 53;
                    iFloatToIntBits = sh7.e(j, kg7Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 13:
                    i2 = i6 * 53;
                    iFloatToIntBits = sh7.e(j, kg7Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 14:
                    i = i6 * 53;
                    jDoubleToLongBits = sh7.f(j, kg7Var);
                    Charset charset6 = rg7.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case xb8.e /* 15 */:
                    i2 = i6 * 53;
                    iFloatToIntBits = sh7.e(j, kg7Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    jDoubleToLongBits = sh7.f(j, kg7Var);
                    Charset charset7 = rg7.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object objG2 = sh7.g(j, kg7Var);
                    if (objG2 != null) {
                        iHashCode2 = objG2.hashCode();
                    }
                    i6 = i4 + iHashCode2;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i6 * 53;
                    iFloatToIntBits = sh7.g(j, kg7Var).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    iFloatToIntBits = sh7.g(j, kg7Var).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 51:
                    if (q(i8, i5, kg7Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) sh7.g(j, kg7Var)).doubleValue());
                        Charset charset8 = rg7.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (q(i8, i5, kg7Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) sh7.g(j, kg7Var)).floatValue());
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 53:
                    if (q(i8, i5, kg7Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = y(j, kg7Var);
                        Charset charset9 = rg7.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (q(i8, i5, kg7Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = y(j, kg7Var);
                        Charset charset10 = rg7.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (q(i8, i5, kg7Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = u(j, kg7Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 56:
                    if (q(i8, i5, kg7Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = y(j, kg7Var);
                        Charset charset11 = rg7.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (q(i8, i5, kg7Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = u(j, kg7Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 58:
                    if (q(i8, i5, kg7Var)) {
                        i3 = i6 * 53;
                        boolean zBooleanValue = ((Boolean) sh7.g(j, kg7Var)).booleanValue();
                        Charset charset12 = rg7.a;
                        if (zBooleanValue) {
                            i9 = 1231;
                        }
                        i6 = i9 + i3;
                    }
                    break;
                case 59:
                    if (q(i8, i5, kg7Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = ((String) sh7.g(j, kg7Var)).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 60:
                    if (q(i8, i5, kg7Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = sh7.g(j, kg7Var).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 61:
                    if (q(i8, i5, kg7Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = sh7.g(j, kg7Var).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 62:
                    if (q(i8, i5, kg7Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = u(j, kg7Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 63:
                    if (q(i8, i5, kg7Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = u(j, kg7Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 64:
                    if (q(i8, i5, kg7Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = u(j, kg7Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 65:
                    if (q(i8, i5, kg7Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = y(j, kg7Var);
                        Charset charset13 = rg7.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (q(i8, i5, kg7Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = u(j, kg7Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 67:
                    if (q(i8, i5, kg7Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = y(j, kg7Var);
                        Charset charset14 = rg7.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (q(i8, i5, kg7Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = sh7.g(j, kg7Var).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
            }
            i5 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:186:0x049f  */
    /* JADX WARN: Code duplicated, block: B:219:0x0590  */
    /* JADX WARN: Code duplicated, block: B:222:0x059d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d5  */
    @Override // com.aibrowser.runtime.jh7
    public final int b(nf7 nf7Var) {
        int i;
        int iB;
        int iC;
        int iB2;
        int iC2;
        int iB3;
        int iA;
        int i2;
        int iB4;
        int i3;
        int iA2;
        int iH;
        int iB5;
        int size;
        int iN;
        int iB6;
        int iB7;
        int iB8;
        int size2;
        int iB9;
        int iA3;
        int iB10;
        int iC3;
        int iB11;
        int iC4;
        int iU;
        int iB12;
        dh7 dh7Var = this;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int iC5 = 0;
        while (true) {
            int[] iArr = dh7Var.a;
            if (i6 >= iArr.length) {
                int iA4 = ((kg7) nf7Var).zbc.a() + iC5;
                if (dh7Var.f) {
                    mh7 mh7Var = ((hg7) nf7Var).zbb.a;
                    if (mh7Var.l > 0) {
                        throw null;
                    }
                    Iterator it = mh7Var.a().iterator();
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        entry.getValue();
                        throw null;
                    }
                }
                return iA4;
            }
            int iX = dh7Var.x(i6);
            int iW = w(iX);
            int i8 = iArr[i6];
            int i9 = iArr[i6 + 2];
            int i10 = i9 & i4;
            Unsafe unsafe = m;
            if (iW <= 17) {
                if (i10 != i5) {
                    i7 = i10 == i4 ? 0 : unsafe.getInt(nf7Var, i10);
                    i5 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            int i11 = iX & i4;
            if (iW >= bg7.l.k) {
                byte b = bg7.m.k;
            }
            long j = i11;
            switch (iW) {
                case 0:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        iC5 = gt2.c(i8 << 3, 8, iC5);
                    }
                    break;
                case 1:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        iC5 = gt2.c(i8 << 3, 4, iC5);
                    }
                    dh7Var = this;
                    break;
                case 2:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        long j2 = unsafe.getLong(nf7Var, j);
                        iB = wf7.b(i8 << 3);
                        iC = wf7.c(j2);
                        iC5 += iC + iB;
                    }
                    dh7Var = this;
                    break;
                case 3:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        long j3 = unsafe.getLong(nf7Var, j);
                        iB = wf7.b(i8 << 3);
                        iC = wf7.c(j3);
                        iC5 += iC + iB;
                    }
                    dh7Var = this;
                    break;
                case 4:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        long j4 = unsafe.getInt(nf7Var, j);
                        iB = wf7.b(i8 << 3);
                        iC = wf7.c(j4);
                        iC5 += iC + iB;
                    }
                    dh7Var = this;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        iC5 = gt2.c(i8 << 3, 8, iC5);
                    }
                    dh7Var = this;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        iC5 = gt2.c(i8 << 3, 4, iC5);
                    }
                    dh7Var = this;
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        iC5 = gt2.c(i8 << 3, 1, iC5);
                    }
                    dh7Var = this;
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        int i12 = i8 << 3;
                        Object object = unsafe.getObject(nf7Var, j);
                        if (object instanceof vf7) {
                            iB2 = wf7.b(i12);
                            iC2 = ((vf7) object).c();
                            iC5 = gt2.d(iC2, iC2, iB2, iC5);
                        } else {
                            iB = wf7.b(i12);
                            iC = wf7.a((String) object);
                            iC5 += iC + iB;
                        }
                    }
                    dh7Var = this;
                    break;
                case lo8.a /* 9 */:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        Object object2 = unsafe.getObject(nf7Var, j);
                        jh7 jh7VarA = dh7Var.A(i6);
                        nr5 nr5Var = kh7.a;
                        iB3 = wf7.b(i8 << 3);
                        iA = ((nf7) object2).a(jh7VarA);
                        iC5 = gt2.d(iA, iA, iB3, iC5);
                    }
                    break;
                case lo8.b /* 10 */:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        vf7 vf7Var = (vf7) unsafe.getObject(nf7Var, j);
                        iB2 = wf7.b(i8 << 3);
                        iC2 = vf7Var.c();
                        iC5 = gt2.d(iC2, iC2, iB2, iC5);
                    }
                    dh7Var = this;
                    break;
                case 11:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        i2 = unsafe.getInt(nf7Var, j);
                        iB4 = wf7.b(i8 << 3);
                        iC5 = gt2.c(i2, iB4, iC5);
                    }
                    dh7Var = this;
                    break;
                case lo8.c /* 12 */:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        long j5 = unsafe.getInt(nf7Var, j);
                        iB = wf7.b(i8 << 3);
                        iC = wf7.c(j5);
                        iC5 += iC + iB;
                    }
                    dh7Var = this;
                    break;
                case 13:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        iC5 = gt2.c(i8 << 3, 4, iC5);
                    }
                    dh7Var = this;
                    break;
                case 14:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        iC5 = gt2.c(i8 << 3, 8, iC5);
                    }
                    dh7Var = this;
                    break;
                case xb8.e /* 15 */:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        int i13 = unsafe.getInt(nf7Var, j);
                        iB4 = wf7.b(i8 << 3);
                        i2 = (i13 >> 31) ^ (i13 + i13);
                        iC5 = gt2.c(i2, iB4, iC5);
                    }
                    dh7Var = this;
                    break;
                case 16:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        long j6 = unsafe.getLong(nf7Var, j);
                        iB = wf7.b(i8 << 3);
                        iC = wf7.c((j6 >> 63) ^ (j6 + j6));
                        iC5 += iC + iB;
                    }
                    dh7Var = this;
                    break;
                case 17:
                    if (dh7Var.o(nf7Var, i6, i5, i7, i)) {
                        nf7 nf7Var2 = (nf7) unsafe.getObject(nf7Var, j);
                        jh7 jh7VarA2 = dh7Var.A(i6);
                        int iB13 = wf7.b(i8 << 3);
                        i3 = iB13 + iB13;
                        iA2 = nf7Var2.a(jh7VarA2);
                        iH = iA2 + i3;
                        iC5 += iH;
                    }
                    break;
                case 18:
                    iH = kh7.h(i8, (List) unsafe.getObject(nf7Var, j));
                    iC5 += iH;
                    break;
                case 19:
                    iH = kh7.g(i8, (List) unsafe.getObject(nf7Var, j));
                    iC5 += iH;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var2 = kh7.a;
                    if (list.size() == 0) {
                        iB5 = 0;
                    } else {
                        iB5 = (wf7.b(i8 << 3) * list.size()) + kh7.j(list);
                    }
                    iC5 += iB5;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var3 = kh7.a;
                    size = list2.size();
                    if (size == 0) {
                        iB7 = 0;
                    } else {
                        iN = kh7.n(list2);
                        iB6 = wf7.b(i8 << 3);
                        iB7 = (iB6 * size) + iN;
                    }
                    iC5 += iB7;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var4 = kh7.a;
                    size = list3.size();
                    if (size == 0) {
                        iB7 = 0;
                    } else {
                        iN = kh7.i(list3);
                        iB6 = wf7.b(i8 << 3);
                        iB7 = (iB6 * size) + iN;
                    }
                    iC5 += iB7;
                    break;
                case 23:
                    iH = kh7.h(i8, (List) unsafe.getObject(nf7Var, j));
                    iC5 += iH;
                    break;
                case 24:
                    iH = kh7.g(i8, (List) unsafe.getObject(nf7Var, j));
                    iC5 += iH;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var5 = kh7.a;
                    int size3 = list4.size();
                    if (size3 == 0) {
                        iB5 = 0;
                    } else {
                        iB5 = (wf7.b(i8 << 3) + 1) * size3;
                    }
                    iC5 += iB5;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var6 = kh7.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iB7 = 0;
                    } else {
                        iB7 = wf7.b(i8 << 3) * size4;
                        for (int i14 = 0; i14 < size4; i14++) {
                            Object obj = list5.get(i14);
                            if (obj instanceof vf7) {
                                int iC6 = ((vf7) obj).c();
                                iB7 = gt2.c(iC6, iC6, iB7);
                            } else {
                                iB7 = wf7.a((String) obj) + iB7;
                            }
                        }
                    }
                    iC5 += iB7;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(nf7Var, j);
                    jh7 jh7VarA3 = dh7Var.A(i6);
                    nr5 nr5Var7 = kh7.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iB8 = 0;
                    } else {
                        iB8 = wf7.b(i8 << 3) * size5;
                        for (int i15 = 0; i15 < size5; i15++) {
                            int iA5 = ((nf7) list6.get(i15)).a(jh7VarA3);
                            iB8 = gt2.c(iA5, iA5, iB8);
                        }
                    }
                    iC5 += iB8;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var8 = kh7.a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iB7 = 0;
                    } else {
                        iB7 = wf7.b(i8 << 3) * size6;
                        for (int i16 = 0; i16 < list7.size(); i16++) {
                            int iC7 = ((vf7) list7.get(i16)).c();
                            iB7 = gt2.c(iC7, iC7, iB7);
                        }
                    }
                    iC5 += iB7;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var9 = kh7.a;
                    size = list8.size();
                    if (size == 0) {
                        iB7 = 0;
                    } else {
                        iN = kh7.m(list8);
                        iB6 = wf7.b(i8 << 3);
                        iB7 = (iB6 * size) + iN;
                    }
                    iC5 += iB7;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var10 = kh7.a;
                    size = list9.size();
                    if (size == 0) {
                        iB7 = 0;
                    } else {
                        iN = kh7.f(list9);
                        iB6 = wf7.b(i8 << 3);
                        iB7 = (iB6 * size) + iN;
                    }
                    iC5 += iB7;
                    break;
                case 31:
                    iH = kh7.g(i8, (List) unsafe.getObject(nf7Var, j));
                    iC5 += iH;
                    break;
                case 32:
                    iH = kh7.h(i8, (List) unsafe.getObject(nf7Var, j));
                    iC5 += iH;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var11 = kh7.a;
                    size = list10.size();
                    if (size == 0) {
                        iB7 = 0;
                    } else {
                        iN = kh7.k(list10);
                        iB6 = wf7.b(i8 << 3);
                        iB7 = (iB6 * size) + iN;
                    }
                    iC5 += iB7;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var12 = kh7.a;
                    size = list11.size();
                    if (size == 0) {
                        iB7 = 0;
                    } else {
                        iN = kh7.l(list11);
                        iB6 = wf7.b(i8 << 3);
                        iB7 = (iB6 * size) + iN;
                    }
                    iC5 += iB7;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var13 = kh7.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var14 = kh7.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 37:
                    size2 = kh7.j((List) unsafe.getObject(nf7Var, j));
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 38:
                    size2 = kh7.n((List) unsafe.getObject(nf7Var, j));
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 39:
                    size2 = kh7.i((List) unsafe.getObject(nf7Var, j));
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var15 = kh7.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var16 = kh7.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var17 = kh7.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 43:
                    size2 = kh7.m((List) unsafe.getObject(nf7Var, j));
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 44:
                    size2 = kh7.f((List) unsafe.getObject(nf7Var, j));
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var18 = kh7.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(nf7Var, j);
                    nr5 nr5Var19 = kh7.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 47:
                    size2 = kh7.k((List) unsafe.getObject(nf7Var, j));
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 48:
                    size2 = kh7.l((List) unsafe.getObject(nf7Var, j));
                    if (size2 > 0) {
                        iB9 = wf7.b(i8 << 3);
                        iC5 = gt2.d(size2, iB9, size2, iC5);
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(nf7Var, j);
                    jh7 jh7VarA4 = dh7Var.A(i6);
                    nr5 nr5Var20 = kh7.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        iA3 = 0;
                    } else {
                        iA3 = 0;
                        for (int i17 = 0; i17 < size7; i17++) {
                            nf7 nf7Var3 = (nf7) list19.get(i17);
                            int iB14 = wf7.b(i8 << 3);
                            iA3 += nf7Var3.a(jh7VarA4) + iB14 + iB14;
                        }
                    }
                    iC5 += iA3;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(nf7Var, j);
                    int i18 = i6 / 3;
                    zg7 zg7Var = (zg7) object3;
                    yg7 yg7Var = (yg7) dh7Var.b[i18 + i18];
                    if (zg7Var.isEmpty()) {
                        iB7 = 0;
                    } else {
                        iB7 = 0;
                        for (Map.Entry entry2 : zg7Var.entrySet()) {
                            Object key = entry2.getKey();
                            Object value = entry2.getValue();
                            o oVar = yg7Var.a;
                            int iB15 = wf7.b(i8 << 3);
                            int iA6 = ag7.a((vh7) oVar.n, 2, value) + ag7.a((vh7) oVar.l, 1, key);
                            iB7 = gt2.d(iA6, iA6, iB15, iB7);
                        }
                    }
                    iC5 += iB7;
                    break;
                case 51:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        iC5 = gt2.c(i8 << 3, 8, iC5);
                    }
                    break;
                case 52:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        iC5 = gt2.c(i8 << 3, 4, iC5);
                    }
                    break;
                case 53:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        long jY = y(j, nf7Var);
                        iB10 = wf7.b(i8 << 3);
                        iC3 = wf7.c(jY);
                        iC5 += iC3 + iB10;
                    }
                    break;
                case 54:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        long jY2 = y(j, nf7Var);
                        iB10 = wf7.b(i8 << 3);
                        iC3 = wf7.c(jY2);
                        iC5 += iC3 + iB10;
                    }
                    break;
                case 55:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        long jU = u(j, nf7Var);
                        iB10 = wf7.b(i8 << 3);
                        iC3 = wf7.c(jU);
                        iC5 += iC3 + iB10;
                    }
                    break;
                case 56:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        iC5 = gt2.c(i8 << 3, 8, iC5);
                    }
                    break;
                case 57:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        iC5 = gt2.c(i8 << 3, 4, iC5);
                    }
                    break;
                case 58:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        iC5 = gt2.c(i8 << 3, 1, iC5);
                    }
                    break;
                case 59:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        int i19 = i8 << 3;
                        Object object4 = unsafe.getObject(nf7Var, j);
                        if (object4 instanceof vf7) {
                            iB11 = wf7.b(i19);
                            iC4 = ((vf7) object4).c();
                            iC5 = gt2.d(iC4, iC4, iB11, iC5);
                        } else {
                            iB10 = wf7.b(i19);
                            iC3 = wf7.a((String) object4);
                            iC5 += iC3 + iB10;
                        }
                    }
                    break;
                case 60:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        Object object5 = unsafe.getObject(nf7Var, j);
                        jh7 jh7VarA5 = dh7Var.A(i6);
                        nr5 nr5Var21 = kh7.a;
                        iB3 = wf7.b(i8 << 3);
                        iA = ((nf7) object5).a(jh7VarA5);
                        iC5 = gt2.d(iA, iA, iB3, iC5);
                    }
                    break;
                case 61:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        vf7 vf7Var2 = (vf7) unsafe.getObject(nf7Var, j);
                        iB11 = wf7.b(i8 << 3);
                        iC4 = vf7Var2.c();
                        iC5 = gt2.d(iC4, iC4, iB11, iC5);
                    }
                    break;
                case 62:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        iU = u(j, nf7Var);
                        iB12 = wf7.b(i8 << 3);
                        iC5 = gt2.c(iU, iB12, iC5);
                    }
                    break;
                case 63:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        long jU2 = u(j, nf7Var);
                        iB10 = wf7.b(i8 << 3);
                        iC3 = wf7.c(jU2);
                        iC5 += iC3 + iB10;
                    }
                    break;
                case 64:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        iC5 = gt2.c(i8 << 3, 4, iC5);
                    }
                    break;
                case 65:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        iC5 = gt2.c(i8 << 3, 8, iC5);
                    }
                    break;
                case 66:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        int iU2 = u(j, nf7Var);
                        iB12 = wf7.b(i8 << 3);
                        iU = (iU2 >> 31) ^ (iU2 + iU2);
                        iC5 = gt2.c(iU, iB12, iC5);
                    }
                    break;
                case 67:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        long jY3 = y(j, nf7Var);
                        iB10 = wf7.b(i8 << 3);
                        iC3 = wf7.c((jY3 >> 63) ^ (jY3 + jY3));
                        iC5 += iC3 + iB10;
                    }
                    break;
                case 68:
                    if (dh7Var.q(i8, i6, nf7Var)) {
                        nf7 nf7Var4 = (nf7) unsafe.getObject(nf7Var, j);
                        jh7 jh7VarA6 = dh7Var.A(i6);
                        int iB16 = wf7.b(i8 << 3);
                        i3 = iB16 + iB16;
                        iA2 = nf7Var4.a(jh7VarA6);
                        iH = iA2 + i3;
                        iC5 += iH;
                    }
                    break;
            }
            i6 += 3;
            i4 = 1048575;
        }
    }

    @Override // com.aibrowser.runtime.jh7
    public final void c(Object obj, byte[] bArr, int i, int i2, rf7 rf7Var) {
        s(obj, bArr, i, i2, 0, rf7Var);
    }

    @Override // com.aibrowser.runtime.jh7
    public final void d(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            lw.n("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                Object obj4 = obj;
                kh7.p(obj4, obj2);
                if (this.f) {
                    kh7.o(obj4, obj2);
                    return;
                }
                return;
            }
            int iX = x(i);
            int i2 = iX & 1048575;
            int iW = w(iX);
            int i3 = iArr[i];
            long j = i2;
            switch (iW) {
                case 0:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        l1 l1Var = sh7.c;
                        l1Var.o0(obj3, j, l1Var.f0(j, obj2));
                        l(i, obj3);
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 1:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        l1 l1Var2 = sh7.c;
                        l1Var2.p0(obj3, j, l1Var2.k0(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 2:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        ((Unsafe) sh7.c.k).putLong(obj3, j, sh7.f(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 3:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        ((Unsafe) sh7.c.k).putLong(obj3, j, sh7.f(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 4:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        sh7.h(obj3, j, sh7.e(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        ((Unsafe) sh7.c.k).putLong(obj3, j, sh7.f(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        sh7.h(obj3, j, sh7.e(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        l1 l1Var3 = sh7.c;
                        l1Var3.m0(obj3, j, l1Var3.q0(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        sh7.i(obj3, j, sh7.g(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case lo8.a /* 9 */:
                    obj3 = obj;
                    j(i, obj3, obj2);
                    continue;
                    i += 3;
                    obj = obj3;
                    break;
                case lo8.b /* 10 */:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        sh7.i(obj3, j, sh7.g(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 11:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        sh7.h(obj3, j, sh7.e(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case lo8.c /* 12 */:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        sh7.h(obj3, j, sh7.e(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 13:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        sh7.h(obj3, j, sh7.e(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 14:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        ((Unsafe) sh7.c.k).putLong(obj3, j, sh7.f(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case xb8.e /* 15 */:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        sh7.h(obj3, j, sh7.e(j, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        obj3 = obj;
                        ((Unsafe) sh7.c.k).putLong(obj3, j, sh7.f(j, obj2));
                        l(i, obj3);
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 17:
                    j(i, obj, obj2);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    qg7 qg7VarP = (qg7) sh7.g(j, obj);
                    qg7 qg7Var = (qg7) sh7.g(j, obj2);
                    int size = qg7VarP.size();
                    int size2 = qg7Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((of7) qg7VarP).k) {
                            qg7VarP = qg7VarP.P(size2 + size);
                        }
                        qg7VarP.addAll(qg7Var);
                    }
                    if (size > 0) {
                        qg7Var = qg7VarP;
                    }
                    sh7.i(obj, j, qg7Var);
                    break;
                case 50:
                    nr5 nr5Var = kh7.a;
                    sh7.i(obj, j, qd5.e(sh7.g(j, obj), sh7.g(j, obj2)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (q(i3, i, obj2)) {
                        sh7.i(obj, j, sh7.g(j, obj2));
                        sh7.h(obj, iArr[i + 2] & 1048575, i3);
                    }
                    break;
                case 60:
                    k(i, obj, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i3, i, obj2)) {
                        sh7.i(obj, j, sh7.g(j, obj2));
                        sh7.h(obj, iArr[i + 2] & 1048575, i3);
                    }
                    break;
                case 68:
                    k(i, obj, obj2);
                    break;
            }
            obj3 = obj;
            i += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080 A[SYNTHETIC] */
    @Override // com.aibrowser.runtime.jh7
    public final void e(Object obj) {
        if (!p(obj)) {
            return;
        }
        if (obj instanceof kg7) {
            kg7 kg7Var = (kg7) obj;
            kg7Var.e();
            kg7Var.zba = 0;
            kg7Var.c();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.j.getClass();
                ph7 ph7Var = ((kg7) obj).zbc;
                if (ph7Var.e) {
                    ph7Var.e = false;
                }
                if (this.f) {
                    this.k.getClass();
                    ((hg7) obj).zbb.d();
                    return;
                }
                return;
            }
            int iX = x(i);
            int i2 = 1048575 & iX;
            int iW = w(iX);
            long j = i2;
            Unsafe unsafe = m;
            if (iW != 9) {
                if (iW != 60 && iW != 68) {
                    switch (iW) {
                        case 17:
                            if (n(i, obj)) {
                                A(i).e(unsafe.getObject(obj, j));
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            of7 of7Var = (of7) ((qg7) sh7.g(j, obj));
                            if (of7Var.k) {
                                of7Var.k = false;
                            }
                            break;
                        case 50:
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                ((zg7) object).k = false;
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (q(iArr[i], i, obj)) {
                    A(i).e(unsafe.getObject(obj, j));
                }
            } else if (n(i, obj)) {
                A(i).e(unsafe.getObject(obj, j));
            }
            i += 3;
        }
    }

    @Override // com.aibrowser.runtime.jh7
    public final boolean f(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.h) {
            int i6 = this.g[i4];
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int iX = x(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i5) {
                if (i9 != 1048575) {
                    i3 = m.getInt(obj, i9);
                }
                i2 = i3;
                i = i9;
            } else {
                int i11 = i3;
                i = i5;
                i2 = i11;
            }
            if ((268435456 & iX) == 0 || o(obj, i6, i, i2, i10)) {
                int iW = w(iX);
                if (iW != 9 && iW != 17) {
                    if (iW != 27) {
                        if (iW == 60 || iW == 68) {
                            if (!q(i7, i6, obj) || A(i6).f(sh7.g(iX & 1048575, obj))) {
                                i4++;
                                i5 = i;
                                i3 = i2;
                            }
                        } else if (iW != 49) {
                            if (iW != 50) {
                                continue;
                            } else {
                                zg7 zg7Var = (zg7) sh7.g(iX & 1048575, obj);
                                if (zg7Var.isEmpty()) {
                                    continue;
                                } else {
                                    int i12 = i6 / 3;
                                    if (((vh7) ((yg7) this.b[i12 + i12]).a.n).k == wh7.s) {
                                        jh7 jh7VarA = null;
                                        for (Object obj2 : zg7Var.values()) {
                                            if (jh7VarA == null) {
                                                jh7VarA = gh7.c.a(obj2.getClass());
                                            }
                                            if (!jh7VarA.f(obj2)) {
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            i4++;
                            i5 = i;
                            i3 = i2;
                        }
                    }
                    List list = (List) sh7.g(iX & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        jh7 jh7VarA2 = A(i6);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (jh7VarA2.f(list.get(i13))) {
                            }
                        }
                    }
                    i4++;
                    i5 = i;
                    i3 = i2;
                } else if (!o(obj, i6, i, i2, i10) || A(i6).f(sh7.g(iX & 1048575, obj))) {
                    i4++;
                    i5 = i;
                    i3 = i2;
                }
            }
        }
        return !this.f || ((hg7) obj).zbb.f();
    }

    @Override // com.aibrowser.runtime.jh7
    public final boolean g(kg7 kg7Var, kg7 kg7Var2) {
        boolean zE;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int iX = x(i);
                long j = iX & 1048575;
                switch (w(iX)) {
                    case 0:
                        if (m(kg7Var, kg7Var2, i)) {
                            l1 l1Var = sh7.c;
                            if (Double.doubleToLongBits(l1Var.f0(j, kg7Var)) == Double.doubleToLongBits(l1Var.f0(j, kg7Var2))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 1:
                        if (m(kg7Var, kg7Var2, i)) {
                            l1 l1Var2 = sh7.c;
                            if (Float.floatToIntBits(l1Var2.k0(j, kg7Var)) == Float.floatToIntBits(l1Var2.k0(j, kg7Var2))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 2:
                        if (m(kg7Var, kg7Var2, i) && sh7.f(j, kg7Var) == sh7.f(j, kg7Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (m(kg7Var, kg7Var2, i) && sh7.f(j, kg7Var) == sh7.f(j, kg7Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (m(kg7Var, kg7Var2, i) && sh7.e(j, kg7Var) == sh7.e(j, kg7Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        if (m(kg7Var, kg7Var2, i) && sh7.f(j, kg7Var) == sh7.f(j, kg7Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (m(kg7Var, kg7Var2, i) && sh7.e(j, kg7Var) == sh7.e(j, kg7Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (m(kg7Var, kg7Var2, i)) {
                            l1 l1Var3 = sh7.c;
                            if (l1Var3.q0(j, kg7Var) == l1Var3.q0(j, kg7Var2)) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (m(kg7Var, kg7Var2, i) && kh7.e(sh7.g(j, kg7Var), sh7.g(j, kg7Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case lo8.a /* 9 */:
                        if (m(kg7Var, kg7Var2, i) && kh7.e(sh7.g(j, kg7Var), sh7.g(j, kg7Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case lo8.b /* 10 */:
                        if (m(kg7Var, kg7Var2, i) && kh7.e(sh7.g(j, kg7Var), sh7.g(j, kg7Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (m(kg7Var, kg7Var2, i) && sh7.e(j, kg7Var) == sh7.e(j, kg7Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case lo8.c /* 12 */:
                        if (m(kg7Var, kg7Var2, i) && sh7.e(j, kg7Var) == sh7.e(j, kg7Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (m(kg7Var, kg7Var2, i) && sh7.e(j, kg7Var) == sh7.e(j, kg7Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (m(kg7Var, kg7Var2, i) && sh7.f(j, kg7Var) == sh7.f(j, kg7Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case xb8.e /* 15 */:
                        if (m(kg7Var, kg7Var2, i) && sh7.e(j, kg7Var) == sh7.e(j, kg7Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (m(kg7Var, kg7Var2, i) && sh7.f(j, kg7Var) == sh7.f(j, kg7Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (m(kg7Var, kg7Var2, i) && kh7.e(sh7.g(j, kg7Var), sh7.g(j, kg7Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zE = kh7.e(sh7.g(j, kg7Var), sh7.g(j, kg7Var2));
                        break;
                    case 50:
                        zE = kh7.e(sh7.g(j, kg7Var), sh7.g(j, kg7Var2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j2 = iArr[i + 2] & 1048575;
                        if (sh7.e(j2, kg7Var) == sh7.e(j2, kg7Var2) && kh7.e(sh7.g(j, kg7Var), sh7.g(j, kg7Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        continue;
                        i += 3;
                        break;
                }
                if (zE) {
                    i += 3;
                }
            } else if (kg7Var.zbc.equals(kg7Var2.zbc)) {
                if (this.f) {
                    return ((hg7) kg7Var).zbb.equals(((hg7) kg7Var2).zbb);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.jh7
    public final Object h() {
        return (kg7) ((kg7) this.e).i(4, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.aibrowser.runtime.jh7
    public final void i(Object obj, ln3 ln3Var) {
        Map.Entry entry;
        boolean z;
        int i;
        int i2;
        boolean z2;
        dh7 dh7Var = this;
        if (dh7Var.f) {
            ag7 ag7Var = ((hg7) obj).zbb;
            if (ag7Var.a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) ag7Var.c().next();
            }
        } else {
            entry = null;
        }
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = dh7Var.a;
            int length = iArr.length;
            pw5 pw5Var = dh7Var.k;
            if (i5 >= length) {
                if (entry == null) {
                    ((kg7) obj).zbc.d(ln3Var);
                    return;
                }
                pw5Var.getClass();
                vh7 vh7Var = vh7.m;
                throw null;
            }
            int iX = dh7Var.x(i5);
            int iW = w(iX);
            int i7 = iArr[i5];
            Unsafe unsafe = m;
            if (iW <= 17) {
                int i8 = iArr[i5 + 2];
                z = true;
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                z = true;
                i = 0;
            }
            if (entry != null) {
                if (i7 >= 32149011) {
                    pw5Var.getClass();
                    vh7 vh7Var2 = vh7.m;
                    throw null;
                }
            }
            long j = iX & i3;
            switch (iW) {
                case 0:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        ((wf7) ln3Var.l).i(Double.doubleToRawLongBits(sh7.c.f0(j, obj)), i7);
                    }
                    break;
                case 1:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        ((wf7) ln3Var.l).g(i7, Float.floatToRawIntBits(sh7.c.k0(j, obj)));
                    }
                    break;
                case 2:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        ((wf7) ln3Var.l).q(unsafe.getLong(obj, j), i7);
                    }
                    break;
                case 3:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        ((wf7) ln3Var.l).q(unsafe.getLong(obj, j), i7);
                    }
                    break;
                case 4:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        ((wf7) ln3Var.l).k(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        ((wf7) ln3Var.l).i(unsafe.getLong(obj, j), i7);
                    }
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        ((wf7) ln3Var.l).g(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        boolean zQ0 = sh7.c.q0(j, obj);
                        wf7 wf7Var = (wf7) ln3Var.l;
                        wf7Var.p(i7 << 3);
                        wf7Var.d(zQ0 ? (byte) 1 : (byte) 0);
                    }
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            wf7 wf7Var2 = (wf7) ln3Var.l;
                            wf7Var2.p((i7 << 3) | 2);
                            wf7Var2.m((String) object);
                        } else {
                            wf7 wf7Var3 = (wf7) ln3Var.l;
                            wf7Var3.p((i7 << 3) | 2);
                            wf7Var3.f((vf7) object);
                        }
                    }
                    break;
                case lo8.a /* 9 */:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        ln3Var.C(i7, unsafe.getObject(obj, j), dh7Var.A(i5));
                    }
                    break;
                case lo8.b /* 10 */:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        vf7 vf7Var = (vf7) unsafe.getObject(obj, j);
                        wf7 wf7Var4 = (wf7) ln3Var.l;
                        wf7Var4.p((i7 << 3) | 2);
                        wf7Var4.f(vf7Var);
                    }
                    break;
                case 11:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        ((wf7) ln3Var.l).o(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case lo8.c /* 12 */:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        ((wf7) ln3Var.l).k(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        ((wf7) ln3Var.l).g(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        ((wf7) ln3Var.l).i(unsafe.getLong(obj, j), i7);
                    }
                    break;
                case xb8.e /* 15 */:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        int i10 = unsafe.getInt(obj, j);
                        ((wf7) ln3Var.l).o(i7, (i10 >> 31) ^ (i10 + i10));
                    }
                    break;
                case 16:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((wf7) ln3Var.l).q((j2 >> 63) ^ (j2 + j2), i7);
                    }
                    break;
                case 17:
                    if (dh7Var.o(obj, i5, i4, i6, i)) {
                        ln3Var.A(i7, unsafe.getObject(obj, j), dh7Var.A(i5));
                    }
                    break;
                case 18:
                    i4 = i4;
                    kh7.r(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 19:
                    i4 = i4;
                    kh7.v(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 20:
                    i4 = i4;
                    kh7.x(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 21:
                    i4 = i4;
                    kh7.d(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 22:
                    i4 = i4;
                    kh7.w(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 23:
                    i4 = i4;
                    kh7.u(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 24:
                    i4 = i4;
                    kh7.t(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 25:
                    i4 = i4;
                    kh7.q(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 26:
                    i2 = i4;
                    int i11 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    nr5 nr5Var = kh7.a;
                    if (list != null && !list.isEmpty()) {
                        ln3Var.getClass();
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            wf7 wf7Var5 = (wf7) ln3Var.l;
                            String str = (String) list.get(i12);
                            wf7Var5.p((i11 << 3) | 2);
                            wf7Var5.m(str);
                        }
                    }
                    i4 = i2;
                    break;
                case 27:
                    i2 = i4;
                    int i13 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    jh7 jh7VarA = dh7Var.A(i5);
                    nr5 nr5Var2 = kh7.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            ln3Var.C(i13, list2.get(i14), jh7VarA);
                        }
                    }
                    i4 = i2;
                    break;
                case 28:
                    i2 = i4;
                    int i15 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    nr5 nr5Var3 = kh7.a;
                    if (list3 != null && !list3.isEmpty()) {
                        ln3Var.getClass();
                        for (int i16 = 0; i16 < list3.size(); i16++) {
                            wf7 wf7Var6 = (wf7) ln3Var.l;
                            vf7 vf7Var2 = (vf7) list3.get(i16);
                            wf7Var6.p((i15 << 3) | 2);
                            wf7Var6.f(vf7Var2);
                        }
                    }
                    i4 = i2;
                    break;
                case 29:
                    z2 = false;
                    kh7.c(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 30:
                    z2 = false;
                    kh7.s(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 31:
                    z2 = false;
                    kh7.y(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 32:
                    z2 = false;
                    kh7.z(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 33:
                    z2 = false;
                    kh7.a(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 34:
                    z2 = false;
                    kh7.b(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, false);
                    i4 = i4;
                    break;
                case 35:
                    i2 = i4;
                    kh7.r(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, z);
                    i4 = i2;
                    break;
                case 36:
                    i2 = i4;
                    kh7.v(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, z);
                    i4 = i2;
                    break;
                case 37:
                    i2 = i4;
                    kh7.x(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, z);
                    i4 = i2;
                    break;
                case 38:
                    i2 = i4;
                    kh7.d(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, z);
                    i4 = i2;
                    break;
                case 39:
                    i2 = i4;
                    kh7.w(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, z);
                    i4 = i2;
                    break;
                case 40:
                    i2 = i4;
                    kh7.u(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, z);
                    i4 = i2;
                    break;
                case 41:
                    i2 = i4;
                    kh7.t(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, z);
                    i4 = i2;
                    break;
                case 42:
                    i2 = i4;
                    kh7.q(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, z);
                    i4 = i2;
                    break;
                case 43:
                    i2 = i4;
                    kh7.c(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, z);
                    i4 = i2;
                    break;
                case 44:
                    i2 = i4;
                    kh7.s(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, z);
                    i4 = i2;
                    break;
                case 45:
                    i2 = i4;
                    kh7.y(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, z);
                    i4 = i2;
                    break;
                case 46:
                    i2 = i4;
                    kh7.z(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, z);
                    i4 = i2;
                    break;
                case 47:
                    i2 = i4;
                    kh7.a(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, z);
                    i4 = i2;
                    break;
                case 48:
                    i2 = i4;
                    kh7.b(iArr[i5], (List) unsafe.getObject(obj, j), ln3Var, true);
                    i4 = i2;
                    break;
                case 49:
                    i2 = i4;
                    int i17 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    jh7 jh7VarA2 = dh7Var.A(i5);
                    nr5 nr5Var4 = kh7.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i18 = 0; i18 < list4.size(); i18++) {
                            ln3Var.A(i17, list4.get(i18), jh7VarA2);
                        }
                    }
                    i4 = i2;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        int i19 = i5 / 3;
                        o oVar = ((yg7) dh7Var.b[i19 + i19]).a;
                        vh7 vh7Var3 = (vh7) oVar.n;
                        vh7 vh7Var4 = (vh7) oVar.l;
                        wf7 wf7Var7 = (wf7) ln3Var.l;
                        for (Map.Entry entry2 : ((zg7) object2).entrySet()) {
                            wf7Var7.n(i7, 2);
                            int i20 = i4;
                            boolean z3 = z;
                            wf7Var7.p(ag7.a(vh7Var3, 2, entry2.getValue()) + ag7.a(vh7Var4, z3 ? 1 : 0, entry2.getKey()));
                            Object key = entry2.getKey();
                            Object value = entry2.getValue();
                            ag7.e(wf7Var7, vh7Var4, z3 ? 1 : 0, key);
                            ag7.e(wf7Var7, vh7Var3, 2, value);
                            i4 = i20;
                            z = true;
                        }
                    }
                    break;
                case 51:
                    if (dh7Var.q(i7, i5, obj)) {
                        ((wf7) ln3Var.l).i(Double.doubleToRawLongBits(((Double) sh7.g(j, obj)).doubleValue()), i7);
                    }
                    break;
                case 52:
                    if (dh7Var.q(i7, i5, obj)) {
                        ((wf7) ln3Var.l).g(i7, Float.floatToRawIntBits(((Float) sh7.g(j, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (dh7Var.q(i7, i5, obj)) {
                        ((wf7) ln3Var.l).q(y(j, obj), i7);
                    }
                    break;
                case 54:
                    if (dh7Var.q(i7, i5, obj)) {
                        ((wf7) ln3Var.l).q(y(j, obj), i7);
                    }
                    break;
                case 55:
                    if (dh7Var.q(i7, i5, obj)) {
                        ((wf7) ln3Var.l).k(i7, u(j, obj));
                    }
                    break;
                case 56:
                    if (dh7Var.q(i7, i5, obj)) {
                        ((wf7) ln3Var.l).i(y(j, obj), i7);
                    }
                    break;
                case 57:
                    if (dh7Var.q(i7, i5, obj)) {
                        ((wf7) ln3Var.l).g(i7, u(j, obj));
                    }
                    break;
                case 58:
                    if (dh7Var.q(i7, i5, obj)) {
                        boolean zBooleanValue = ((Boolean) sh7.g(j, obj)).booleanValue();
                        wf7 wf7Var8 = (wf7) ln3Var.l;
                        wf7Var8.p(i7 << 3);
                        wf7Var8.d(zBooleanValue ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 59:
                    if (dh7Var.q(i7, i5, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            wf7 wf7Var9 = (wf7) ln3Var.l;
                            wf7Var9.p(2 | (i7 << 3));
                            wf7Var9.m((String) object3);
                        } else {
                            wf7 wf7Var10 = (wf7) ln3Var.l;
                            wf7Var10.p(2 | (i7 << 3));
                            wf7Var10.f((vf7) object3);
                        }
                    }
                    break;
                case 60:
                    if (dh7Var.q(i7, i5, obj)) {
                        ln3Var.C(i7, unsafe.getObject(obj, j), dh7Var.A(i5));
                    }
                    break;
                case 61:
                    if (dh7Var.q(i7, i5, obj)) {
                        vf7 vf7Var3 = (vf7) unsafe.getObject(obj, j);
                        wf7 wf7Var11 = (wf7) ln3Var.l;
                        wf7Var11.p(2 | (i7 << 3));
                        wf7Var11.f(vf7Var3);
                    }
                    break;
                case 62:
                    if (dh7Var.q(i7, i5, obj)) {
                        ((wf7) ln3Var.l).o(i7, u(j, obj));
                    }
                    break;
                case 63:
                    if (dh7Var.q(i7, i5, obj)) {
                        ((wf7) ln3Var.l).k(i7, u(j, obj));
                    }
                    break;
                case 64:
                    if (dh7Var.q(i7, i5, obj)) {
                        ((wf7) ln3Var.l).g(i7, u(j, obj));
                    }
                    break;
                case 65:
                    if (dh7Var.q(i7, i5, obj)) {
                        ((wf7) ln3Var.l).i(y(j, obj), i7);
                    }
                    break;
                case 66:
                    if (dh7Var.q(i7, i5, obj)) {
                        int iU = u(j, obj);
                        ((wf7) ln3Var.l).o(i7, (iU >> 31) ^ (iU + iU));
                    }
                    break;
                case 67:
                    if (dh7Var.q(i7, i5, obj)) {
                        long jY = y(j, obj);
                        ((wf7) ln3Var.l).q((jY >> 63) ^ (jY + jY), i7);
                    }
                    break;
                case 68:
                    if (dh7Var.q(i7, i5, obj)) {
                        ln3Var.A(i7, unsafe.getObject(obj, j), dh7Var.A(i5));
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i3 = 1048575;
            dh7Var = this;
        }
    }

    public final void j(int i, Object obj, Object obj2) {
        if (n(i, obj2)) {
            long jX = x(i) & 1048575;
            Unsafe unsafe = m;
            Object object = unsafe.getObject(obj2, jX);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2.toString());
            }
            jh7 jh7VarA = A(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    Object objH = jh7VarA.h();
                    jh7VarA.d(objH, object);
                    unsafe.putObject(obj, jX, objH);
                } else {
                    unsafe.putObject(obj, jX, object);
                }
                l(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jX);
            if (!p(object2)) {
                Object objH2 = jh7VarA.h();
                jh7VarA.d(objH2, object2);
                unsafe.putObject(obj, jX, objH2);
                object2 = objH2;
            }
            jh7VarA.d(object2, object);
        }
    }

    public final void k(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, i, obj2)) {
            long jX = x(i) & 1048575;
            Unsafe unsafe = m;
            Object object = unsafe.getObject(obj2, jX);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2.toString());
            }
            jh7 jh7VarA = A(i);
            if (!q(i2, i, obj)) {
                if (p(object)) {
                    Object objH = jh7VarA.h();
                    jh7VarA.d(objH, object);
                    unsafe.putObject(obj, jX, objH);
                } else {
                    unsafe.putObject(obj, jX, object);
                }
                sh7.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, jX);
            if (!p(object2)) {
                Object objH2 = jh7VarA.h();
                jh7VarA.d(objH2, object2);
                unsafe.putObject(obj, jX, objH2);
                object2 = objH2;
            }
            jh7VarA.d(object2, object);
        }
    }

    public final void l(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        sh7.h(obj, j, (1 << (i2 >>> 20)) | sh7.e(j, obj));
    }

    public final boolean m(kg7 kg7Var, kg7 kg7Var2, int i) {
        return n(i, kg7Var) == n(i, kg7Var2);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[RETURN] */
    public final boolean n(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & sh7.e(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iX = x(i);
        long j2 = iX & 1048575;
        switch (w(iX)) {
            case 0:
                if (Double.doubleToRawLongBits(sh7.c.f0(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(sh7.c.k0(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (sh7.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (sh7.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (sh7.e(j2, obj) != 0) {
                    return true;
                }
                return false;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                if (sh7.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                if (sh7.e(j2, obj) != 0) {
                    return true;
                }
                return false;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return sh7.c.q0(j2, obj);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                Object objG = sh7.g(j2, obj);
                if (objG instanceof String) {
                    if (((String) objG).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objG instanceof vf7)) {
                    zu3.m();
                    return false;
                }
                if (vf7.l.equals(objG)) {
                    return false;
                }
                return true;
            case lo8.a /* 9 */:
                if (sh7.g(j2, obj) != null) {
                    return true;
                }
                return false;
            case lo8.b /* 10 */:
                if (vf7.l.equals(sh7.g(j2, obj))) {
                    return false;
                }
                return true;
            case 11:
                if (sh7.e(j2, obj) != 0) {
                    return true;
                }
                return false;
            case lo8.c /* 12 */:
                if (sh7.e(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (sh7.e(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (sh7.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case xb8.e /* 15 */:
                if (sh7.e(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (sh7.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (sh7.g(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                zu3.m();
                return false;
        }
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return n(i, obj);
        }
        return (i3 & i4) != 0;
    }

    public final boolean q(int i, int i2, Object obj) {
        return sh7.e((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 44021. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int s(java.lang.Object r43, byte[] r44, int r45, int r46, int r47, com.aibrowser.runtime.rf7 r48) {
        /*
            Method dump skipped, instruction units count: 4402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.dh7.s(java.lang.Object, byte[], int, int, int, com.aibrowser.runtime.rf7):int");
    }

    public final int v(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final int x(int i) {
        return this.a[i + 1];
    }

    public final mg7 z(int i) {
        int i2 = i / 3;
        return (mg7) this.b[i2 + i2 + 1];
    }
}
