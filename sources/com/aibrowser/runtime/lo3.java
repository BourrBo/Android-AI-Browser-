package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lo3 implements ld5 {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final e1 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final xy3 j;
    public final ff3 k;
    public final rm6 l;
    public final fl3 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new cn6());
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public lo3(int[] iArr, Object[] objArr, int i, int i2, e1 e1Var, int[] iArr2, int i3, int i4, xy3 xy3Var, ff3 ff3Var, rm6 rm6Var, pw1 pw1Var, fl3 fl3Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = e1Var instanceof ra2;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = xy3Var;
        this.k = ff3Var;
        this.l = rm6Var;
        this.e = e1Var;
        this.m = fl3Var;
    }

    public static Field F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static int I(int i) {
        return (i & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof ra2) {
            return ((ra2) obj).g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0272  */
    /* JADX WARN: Code duplicated, block: B:129:0x0288  */
    /* JADX WARN: Code duplicated, block: B:130:0x028b  */
    public static lo3 w(wy4 wy4Var, xy3 xy3Var, ff3 ff3Var, rm6 rm6Var, pw1 pw1Var, fl3 fl3Var) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i20;
        int i21;
        int iObjectFieldOffset3;
        Field fieldF;
        char cCharAt9;
        int i22;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldF2;
        int i26;
        Object obj2;
        Field fieldF3;
        int i27;
        char cCharAt10;
        int i28;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        if (!(wy4Var instanceof wy4)) {
            zu3.c();
            return null;
        }
        String str = wy4Var.b;
        int length = str.length();
        char c = 55296;
        if (str.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if (str.charAt(i32) < 55296) {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i34 = iCharAt2 & 8191;
            int i35 = 13;
            while (true) {
                i31 = i33 + 1;
                cCharAt13 = str.charAt(i33);
                if (cCharAt13 < 55296) {
                    break;
                }
                i34 |= (cCharAt13 & 8191) << i35;
                i35 += 13;
                i33 = i31;
            }
            iCharAt2 = i34 | (cCharAt13 << i35);
            i33 = i31;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = n;
            i4 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt3 = str.charAt(i33);
            if (iCharAt3 >= 55296) {
                int i37 = iCharAt3 & 8191;
                int i38 = 13;
                while (true) {
                    i15 = i36 + 1;
                    cCharAt8 = str.charAt(i36);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt8 & 8191) << i38;
                    i38 += 13;
                    i36 = i15;
                }
                iCharAt3 = i37 | (cCharAt8 << i38);
                i36 = i15;
            }
            int i39 = i36 + 1;
            int iCharAt4 = str.charAt(i36);
            if (iCharAt4 >= 55296) {
                int i40 = iCharAt4 & 8191;
                int i41 = 13;
                while (true) {
                    i14 = i39 + 1;
                    cCharAt7 = str.charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i14;
                }
                iCharAt4 = i40 | (cCharAt7 << i41);
                i39 = i14;
            }
            int i42 = i39 + 1;
            int iCharAt5 = str.charAt(i39);
            if (iCharAt5 >= 55296) {
                int i43 = iCharAt5 & 8191;
                int i44 = 13;
                while (true) {
                    i13 = i42 + 1;
                    cCharAt6 = str.charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i13;
                }
                iCharAt5 = i43 | (cCharAt6 << i44);
                i42 = i13;
            }
            int i45 = i42 + 1;
            int iCharAt6 = str.charAt(i42);
            if (iCharAt6 >= 55296) {
                int i46 = iCharAt6 & 8191;
                int i47 = 13;
                while (true) {
                    i12 = i45 + 1;
                    cCharAt5 = str.charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i12;
                }
                iCharAt6 = i46 | (cCharAt5 << i47);
                i45 = i12;
            }
            int i48 = i45 + 1;
            iCharAt = str.charAt(i45);
            if (iCharAt >= 55296) {
                int i49 = iCharAt & 8191;
                int i50 = 13;
                while (true) {
                    i11 = i48 + 1;
                    cCharAt4 = str.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i11;
                }
                iCharAt = i49 | (cCharAt4 << i50);
                i48 = i11;
            }
            int i51 = i48 + 1;
            int iCharAt7 = str.charAt(i48);
            if (iCharAt7 >= 55296) {
                int i52 = iCharAt7 & 8191;
                int i53 = 13;
                while (true) {
                    i10 = i51 + 1;
                    cCharAt3 = str.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i10;
                }
                iCharAt7 = i52 | (cCharAt3 << i53);
                i51 = i10;
            }
            int i54 = i51 + 1;
            int iCharAt8 = str.charAt(i51);
            if (iCharAt8 >= 55296) {
                int i55 = iCharAt8 & 8191;
                int i56 = 13;
                while (true) {
                    i9 = i54 + 1;
                    cCharAt2 = str.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i9;
                }
                iCharAt8 = i55 | (cCharAt2 << i56);
                i54 = i9;
            }
            int i57 = i54 + 1;
            int iCharAt9 = str.charAt(i54);
            if (iCharAt9 >= 55296) {
                int i58 = iCharAt9 & 8191;
                int i59 = 13;
                while (true) {
                    i8 = i57 + 1;
                    cCharAt = str.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i8;
                }
                iCharAt9 = i58 | (cCharAt << i59);
                i57 = i8;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i60 = (iCharAt3 * 2) + iCharAt4;
            int i61 = iCharAt7;
            i2 = iCharAt5;
            i3 = i61;
            i4 = iCharAt3;
            i33 = i57;
            iArr = iArr2;
            i5 = iCharAt6;
            i6 = i60;
            i7 = iCharAt9;
        }
        Object[] objArr = wy4Var.c;
        Class<?> cls = wy4Var.a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i62 = i7 + i3;
        int i63 = i62;
        int i64 = i7;
        int i65 = 0;
        int i66 = 0;
        while (i33 < length) {
            int i67 = i33 + 1;
            int iCharAt10 = str.charAt(i33);
            if (iCharAt10 >= c) {
                int i68 = iCharAt10 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i30 = i69 + 1;
                    cCharAt12 = str.charAt(i69);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i68 |= (cCharAt12 & 8191) << i70;
                    i70 += 13;
                    i69 = i30;
                }
                iCharAt10 = i68 | (cCharAt12 << i70);
                i16 = i30;
            } else {
                i16 = i67;
            }
            int i71 = i16 + 1;
            int iCharAt11 = str.charAt(i16);
            if (iCharAt11 >= c) {
                int i72 = iCharAt11 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i29 = i73 + 1;
                    cCharAt11 = str.charAt(i73);
                    i17 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i72 |= (cCharAt11 & 8191) << i74;
                    i74 += 13;
                    i73 = i29;
                    length = i17;
                }
                iCharAt11 = i72 | (cCharAt11 << i74);
                i18 = i29;
            } else {
                i17 = length;
                i18 = i71;
            }
            int i75 = iCharAt11 & 255;
            int i76 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            int i77 = i4;
            Unsafe unsafe = o;
            if (i75 >= 51) {
                int i78 = i18 + 1;
                int iCharAt12 = str.charAt(i18);
                if (iCharAt12 >= 55296) {
                    int i79 = iCharAt12 & 8191;
                    int i80 = i78;
                    int i81 = 13;
                    while (true) {
                        i27 = i80 + 1;
                        cCharAt10 = str.charAt(i80);
                        i28 = i79;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i79 = i28 | ((cCharAt10 & 8191) << i81);
                        i81 += 13;
                        i80 = i27;
                    }
                    iCharAt12 = i28 | (cCharAt10 << i81);
                    i23 = i27;
                } else {
                    i23 = i78;
                }
                int i82 = iCharAt12;
                int i83 = i75 - 51;
                int i84 = i23;
                if (i83 == 9 || i83 == 17) {
                    i24 = i6 + 1;
                    objArr2[((i66 / 3) * 2) + 1] = objArr[i6];
                } else {
                    if (i83 == 12 && (ps4.a(wy4Var.a(), 1) || (iCharAt11 & 2048) != 0)) {
                        i24 = i6 + 1;
                        objArr2[((i66 / 3) * 2) + 1] = objArr[i6];
                    }
                    i25 = i82 * 2;
                    obj = objArr[i25];
                    if (obj instanceof Field) {
                        fieldF2 = (Field) obj;
                    } else {
                        fieldF2 = F(cls, (String) obj);
                        objArr[i25] = fieldF2;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF2);
                    i26 = i25 + 1;
                    obj2 = objArr[i26];
                    if (obj2 instanceof Field) {
                        fieldF3 = (Field) obj2;
                    } else {
                        fieldF3 = F(cls, (String) obj2);
                        objArr[i26] = fieldF3;
                    }
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldF3);
                    objArr2 = objArr2;
                    i20 = i84;
                    i21 = 0;
                }
                i6 = i24;
                i25 = i82 * 2;
                obj = objArr[i25];
                if (obj instanceof Field) {
                    fieldF2 = (Field) obj;
                } else {
                    fieldF2 = F(cls, (String) obj);
                    objArr[i25] = fieldF2;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF2);
                i26 = i25 + 1;
                obj2 = objArr[i26];
                if (obj2 instanceof Field) {
                    fieldF3 = (Field) obj2;
                } else {
                    fieldF3 = F(cls, (String) obj2);
                    objArr[i26] = fieldF3;
                }
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldF3);
                objArr2 = objArr2;
                i20 = i84;
                i21 = 0;
            } else {
                int i85 = i6 + 1;
                Field fieldF4 = F(cls, (String) objArr[i6]);
                if (i75 == 9 || i75 == 17) {
                    i19 = i85;
                    objArr2[((i66 / 3) * 2) + 1] = fieldF4.getType();
                } else {
                    if (i75 == 27 || i75 == 49) {
                        i22 = i6 + 2;
                        objArr2[((i66 / 3) * 2) + 1] = objArr[i85];
                    } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                        i19 = i85;
                        if (wy4Var.a() == 1 || (iCharAt11 & 2048) != 0) {
                            i22 = i6 + 2;
                            objArr2[((i66 / 3) * 2) + 1] = objArr[i19];
                        }
                    } else if (i75 == 50) {
                        int i86 = i64 + 1;
                        iArr[i64] = i66;
                        int i87 = (i66 / 3) * 2;
                        i19 = i6 + 2;
                        objArr2[i87] = objArr[i85];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr2[i87 + 1] = objArr[i19];
                            i19 = i6 + 3;
                        }
                        i64 = i86;
                    } else {
                        i19 = i85;
                    }
                    i19 = i22;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                if ((iCharAt11 & 4096) == 0 || i75 > 17) {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i18;
                    i21 = 0;
                } else {
                    int i88 = i18 + 1;
                    int iCharAt13 = str.charAt(i18);
                    if (iCharAt13 >= 55296) {
                        int i89 = iCharAt13 & 8191;
                        int i90 = 13;
                        while (true) {
                            i20 = i88 + 1;
                            cCharAt9 = str.charAt(i88);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i89 |= (cCharAt9 & 8191) << i90;
                            i90 += 13;
                            i88 = i20;
                        }
                        iCharAt13 = i89 | (cCharAt9 << i90);
                    } else {
                        i20 = i88;
                    }
                    int i91 = (iCharAt13 / 32) + (i77 * 2);
                    Object obj3 = objArr[i91];
                    if (obj3 instanceof Field) {
                        fieldF = (Field) obj3;
                    } else {
                        fieldF = F(cls, (String) obj3);
                        objArr[i91] = fieldF;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF);
                    i21 = iCharAt13 % 32;
                }
                if (i75 < 18 || i75 > 49) {
                    iObjectFieldOffset3 = iObjectFieldOffset2;
                } else {
                    iArr[i63] = iObjectFieldOffset;
                    iObjectFieldOffset3 = iObjectFieldOffset2;
                    i63++;
                }
                i6 = i19;
            }
            int i92 = i66 + 1;
            iArr3[i66] = i76;
            int i93 = i66 + 2;
            String str2 = str;
            iArr3[i92] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i75 << 20) | iObjectFieldOffset;
            i66 += 3;
            iArr3[i93] = (i21 << 20) | iObjectFieldOffset3;
            objArr2 = objArr2;
            str = str2;
            i33 = i20;
            length = i17;
            i4 = i77;
            iArr3 = iArr3;
            i62 = i62;
            c = 55296;
        }
        return new lo3(iArr3, objArr2, i2, i5, wy4Var.a, iArr, i7, i62, xy3Var, ff3Var, rm6Var, pw1Var, fl3Var);
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) fn6.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) fn6.h(j, obj)).longValue();
    }

    public final int A(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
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

    public final void B(Object obj, long j, zr0 zr0Var, ld5 ld5Var, ow1 ow1Var) throws yp2 {
        int iZ;
        this.k.getClass();
        mx4 mx4VarA = ff3.a(j, obj);
        vn0 vn0Var = (vn0) zr0Var.d;
        int i = zr0Var.a;
        if ((i & 7) != 3) {
            throw aq2.b();
        }
        do {
            ra2 ra2VarI = ld5Var.i();
            zr0Var.d(ra2VarI, ld5Var, ow1Var);
            ld5Var.c(ra2VarI);
            mx4VarA.add(ra2VarI);
            if (vn0Var.d() || zr0Var.c != 0) {
                return;
            } else {
                iZ = vn0Var.z();
            }
        } while (iZ == i);
        zr0Var.c = iZ;
    }

    public final void C(Object obj, int i, zr0 zr0Var, ld5 ld5Var, ow1 ow1Var) throws aq2 {
        int iZ;
        this.k.getClass();
        mx4 mx4VarA = ff3.a(i & 1048575, obj);
        vn0 vn0Var = (vn0) zr0Var.d;
        int i2 = zr0Var.a;
        if ((i2 & 7) != 2) {
            throw aq2.b();
        }
        do {
            ra2 ra2VarI = ld5Var.i();
            zr0Var.e(ra2VarI, ld5Var, ow1Var);
            ld5Var.c(ra2VarI);
            mx4VarA.add(ra2VarI);
            if (vn0Var.d() || zr0Var.c != 0) {
                return;
            } else {
                iZ = vn0Var.z();
            }
        } while (iZ == i2);
        zr0Var.c = iZ;
    }

    public final void D(int i, zr0 zr0Var, Object obj) throws yp2 {
        if ((536870912 & i) != 0) {
            zr0Var.y(2);
            fn6.o(obj, i & 1048575, ((vn0) zr0Var.d).y());
        } else if (!this.f) {
            fn6.o(obj, i & 1048575, zr0Var.g());
        } else {
            zr0Var.y(2);
            fn6.o(obj, i & 1048575, ((vn0) zr0Var.d).x());
        }
    }

    public final void E(int i, zr0 zr0Var, Object obj) throws yp2 {
        boolean z = (536870912 & i) != 0;
        ff3 ff3Var = this.k;
        if (z) {
            ff3Var.getClass();
            zr0Var.u(ff3.a(i & 1048575, obj), true);
        } else {
            ff3Var.getClass();
            zr0Var.u(ff3.a(i & 1048575, obj), false);
        }
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        fn6.m(obj, j, (1 << (i2 >>> 20)) | fn6.f(j, obj));
    }

    public final void H(int i, int i2, Object obj) {
        fn6.m(obj, this.a[i2 + 2] & 1048575, i);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d7 A[PHI: r3
  0x00d7: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x01f0, B:41:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.aibrowser.runtime.ld5
    public final int a(ra2 ra2Var) {
        int i;
        int iB;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iJ = J(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iJ;
            int i6 = 1237;
            int iHashCode = 37;
            switch (I(iJ)) {
                case 0:
                    i = i3 * 53;
                    iB = uo2.b(Double.doubleToLongBits(fn6.c.h(j, ra2Var)));
                    i3 = iB + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iB = Float.floatToIntBits(fn6.c.i(j, ra2Var));
                    i3 = iB + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iB = uo2.b(fn6.g(j, ra2Var));
                    i3 = iB + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iB = uo2.b(fn6.g(j, ra2Var));
                    i3 = iB + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iB = fn6.f(j, ra2Var);
                    i3 = iB + i;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    i = i3 * 53;
                    iB = uo2.b(fn6.g(j, ra2Var));
                    i3 = iB + i;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    i = i3 * 53;
                    iB = fn6.f(j, ra2Var);
                    i3 = iB + i;
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    i2 = i3 * 53;
                    boolean zF = fn6.c.f(j, ra2Var);
                    Charset charset = uo2.a;
                    if (zF) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    i = i3 * 53;
                    iB = ((String) fn6.h(j, ra2Var)).hashCode();
                    i3 = iB + i;
                    break;
                case lo8.a /* 9 */:
                    Object objH = fn6.h(j, ra2Var);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case lo8.b /* 10 */:
                    i = i3 * 53;
                    iB = fn6.h(j, ra2Var).hashCode();
                    i3 = iB + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iB = fn6.f(j, ra2Var);
                    i3 = iB + i;
                    break;
                case lo8.c /* 12 */:
                    i = i3 * 53;
                    iB = fn6.f(j, ra2Var);
                    i3 = iB + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iB = fn6.f(j, ra2Var);
                    i3 = iB + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iB = uo2.b(fn6.g(j, ra2Var));
                    i3 = iB + i;
                    break;
                case xb8.e /* 15 */:
                    i = i3 * 53;
                    iB = fn6.f(j, ra2Var);
                    i3 = iB + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iB = uo2.b(fn6.g(j, ra2Var));
                    i3 = iB + i;
                    break;
                case 17:
                    Object objH2 = fn6.h(j, ra2Var);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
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
                    i = i3 * 53;
                    iB = fn6.h(j, ra2Var).hashCode();
                    i3 = iB + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iB = fn6.h(j, ra2Var).hashCode();
                    i3 = iB + i;
                    break;
                case 51:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = uo2.b(Double.doubleToLongBits(((Double) fn6.h(j, ra2Var)).doubleValue()));
                        i3 = iB + i;
                    }
                    break;
                case 52:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = Float.floatToIntBits(((Float) fn6.h(j, ra2Var)).floatValue());
                        i3 = iB + i;
                    }
                    break;
                case 53:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = uo2.b(z(j, ra2Var));
                        i3 = iB + i;
                    }
                    break;
                case 54:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = uo2.b(z(j, ra2Var));
                        i3 = iB + i;
                    }
                    break;
                case 55:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = y(j, ra2Var);
                        i3 = iB + i;
                    }
                    break;
                case 56:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = uo2.b(z(j, ra2Var));
                        i3 = iB + i;
                    }
                    break;
                case 57:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = y(j, ra2Var);
                        i3 = iB + i;
                    }
                    break;
                case 58:
                    if (q(i5, i4, ra2Var)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) fn6.h(j, ra2Var)).booleanValue();
                        Charset charset2 = uo2.a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = ((String) fn6.h(j, ra2Var)).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 60:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = fn6.h(j, ra2Var).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 61:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = fn6.h(j, ra2Var).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 62:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = y(j, ra2Var);
                        i3 = iB + i;
                    }
                    break;
                case 63:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = y(j, ra2Var);
                        i3 = iB + i;
                    }
                    break;
                case 64:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = y(j, ra2Var);
                        i3 = iB + i;
                    }
                    break;
                case 65:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = uo2.b(z(j, ra2Var));
                        i3 = iB + i;
                    }
                    break;
                case 66:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = y(j, ra2Var);
                        i3 = iB + i;
                    }
                    break;
                case 67:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = uo2.b(z(j, ra2Var));
                        i3 = iB + i;
                    }
                    break;
                case 68:
                    if (q(i5, i4, ra2Var)) {
                        i = i3 * 53;
                        iB = fn6.h(j, ra2Var).hashCode();
                        i3 = iB + i;
                    }
                    break;
            }
        }
        this.l.getClass();
        return ra2Var.unknownFields.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // com.aibrowser.runtime.ld5
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            zu3.v("Mutating immutable message: ", obj);
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                od5.k(this.l, obj, obj2);
                return;
            }
            int iJ = J(i);
            long j = 1048575 & iJ;
            int i2 = iArr[i];
            switch (I(iJ)) {
                case 0:
                    if (!n(i, obj2)) {
                        obj3 = obj;
                    } else {
                        g83 g83Var = fn6.c;
                        obj3 = obj;
                        g83Var.n(obj3, j, g83Var.h(j, obj2));
                        G(i, obj3);
                    }
                    break;
                case 1:
                    if (n(i, obj2)) {
                        g83 g83Var2 = fn6.c;
                        g83Var2.o(obj, j, g83Var2.i(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i, obj2)) {
                        fn6.n(obj, j, fn6.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i, obj2)) {
                        fn6.n(obj, j, fn6.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i, obj2)) {
                        fn6.m(obj, j, fn6.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    if (n(i, obj2)) {
                        fn6.n(obj, j, fn6.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (n(i, obj2)) {
                        fn6.m(obj, j, fn6.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (n(i, obj2)) {
                        g83 g83Var3 = fn6.c;
                        g83Var3.l(obj, j, g83Var3.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    if (n(i, obj2)) {
                        fn6.o(obj, j, fn6.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case lo8.a /* 9 */:
                    s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case lo8.b /* 10 */:
                    if (n(i, obj2)) {
                        fn6.o(obj, j, fn6.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i, obj2)) {
                        fn6.m(obj, j, fn6.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case lo8.c /* 12 */:
                    if (n(i, obj2)) {
                        fn6.m(obj, j, fn6.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i, obj2)) {
                        fn6.m(obj, j, fn6.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i, obj2)) {
                        fn6.n(obj, j, fn6.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case xb8.e /* 15 */:
                    if (n(i, obj2)) {
                        fn6.m(obj, j, fn6.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        fn6.n(obj, j, fn6.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    s(i, obj, obj2);
                    obj3 = obj;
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
                    this.k.getClass();
                    so2 so2Var = (so2) fn6.h(j, obj);
                    so2 so2Var2 = (so2) fn6.h(j, obj2);
                    mx4 mx4VarG = (mx4) so2Var;
                    int size = mx4VarG.size();
                    mx4 mx4Var = (mx4) so2Var2;
                    int size2 = mx4Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!mx4VarG.e()) {
                            mx4VarG = mx4VarG.g(size2 + size);
                        }
                        mx4VarG.addAll(mx4Var);
                    }
                    if (size > 0) {
                        mx4Var = mx4VarG;
                    }
                    fn6.o(obj, j, mx4Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = od5.a;
                    Object objH = fn6.h(j, obj);
                    Object objH2 = fn6.h(j, obj2);
                    this.m.getClass();
                    fn6.o(obj, j, fl3.a(objH, objH2));
                    obj3 = obj;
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
                    if (q(i2, i, obj2)) {
                        fn6.o(obj, j, fn6.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i2, i, obj2)) {
                        fn6.o(obj, j, fn6.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x008a A[SYNTHETIC] */
    @Override // com.aibrowser.runtime.ld5
    public final void c(Object obj) {
        if (p(obj)) {
            if (obj instanceof ra2) {
                ra2 ra2Var = (ra2) obj;
                ra2Var.k(Integer.MAX_VALUE);
                ra2Var.memoizedHashCode = 0;
                ra2Var.h();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iJ = J(i);
                long j = 1048575 & iJ;
                int I = I(iJ);
                Unsafe unsafe = o;
                if (I != 9) {
                    if (I != 60 && I != 68) {
                        switch (I) {
                            case 17:
                                if (n(i, obj)) {
                                    m(i).c(unsafe.getObject(obj, j));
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
                                this.k.getClass();
                                ((mx4) ((so2) fn6.h(j, obj))).f();
                                break;
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((el3) object).k = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (q(iArr[i], i, obj)) {
                        m(i).c(unsafe.getObject(obj, j));
                    }
                } else if (n(i, obj)) {
                    m(i).c(unsafe.getObject(obj, j));
                }
            }
            this.l.getClass();
            qm6 qm6Var = ((ra2) obj).unknownFields;
            if (qm6Var.e) {
                qm6Var.e = false;
            }
        }
    }

    @Override // com.aibrowser.runtime.ld5
    public final boolean d(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.h) {
            int i6 = this.g[i5];
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int iJ = J(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = o.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                int i11 = i4;
                i = i3;
                i2 = i11;
            }
            if ((268435456 & iJ) == 0 || o(obj, i6, i, i2, i10)) {
                int I = I(iJ);
                if (I != 9 && I != 17) {
                    if (I != 27) {
                        if (I == 60 || I == 68) {
                            if (!q(i7, i6, obj) || m(i6).d(fn6.h(iJ & 1048575, obj))) {
                                i5++;
                                i3 = i;
                                i4 = i2;
                            }
                        } else if (I != 49) {
                            if (I != 50) {
                                continue;
                            } else {
                                Object objH = fn6.h(iJ & 1048575, obj);
                                this.m.getClass();
                                el3 el3Var = (el3) objH;
                                if (el3Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((sx6) ((bl3) this.b[(i6 / 3) * 2]).a.m).k != ux6.s) {
                                        continue;
                                    } else {
                                        ld5 ld5VarA = null;
                                        for (Object obj2 : el3Var.values()) {
                                            if (ld5VarA == null) {
                                                ld5VarA = lx4.c.a(obj2.getClass());
                                            }
                                            if (!ld5VarA.d(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) fn6.h(iJ & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        ld5 ld5VarM = m(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (ld5VarM.d(list.get(i12))) {
                            }
                        }
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                } else if (!o(obj, i6, i, i2, i10) || m(i6).d(fn6.h(iJ & 1048575, obj))) {
                    i5++;
                    i3 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:88:0x01ce  */
    @Override // com.aibrowser.runtime.ld5
    public final int e(ra2 ra2Var) {
        int i;
        int iH;
        int iH2;
        int iH3;
        int iJ;
        int iH4;
        int iJ2;
        int iH5;
        int iH6;
        int iH7;
        int iA;
        int i2;
        int iF;
        int iH8;
        int iA2;
        int iC;
        int iH9;
        int size;
        int i3;
        int iH10;
        int iH11;
        int size2;
        int iH12;
        int i4;
        int iA3;
        int iH13;
        int iH14;
        int iJ3;
        int iH15;
        int iJ4;
        int i5;
        lo3 lo3Var = this;
        ra2 ra2Var2 = ra2Var;
        int i6 = 0;
        int i7 = 0;
        int iF2 = 0;
        int i8 = 1048575;
        while (true) {
            int[] iArr = lo3Var.a;
            if (i6 >= iArr.length) {
                lo3Var.l.getClass();
                return ra2Var2.unknownFields.b() + iF2;
            }
            int iJ5 = lo3Var.J(i6);
            int I = I(iJ5);
            int i9 = iArr[i6];
            int i10 = iArr[i6 + 2];
            int i11 = i10 & 1048575;
            Unsafe unsafe = o;
            if (I <= 17) {
                if (i11 != i8) {
                    i7 = i11 == 1048575 ? 0 : unsafe.getInt(ra2Var2, i11);
                    i8 = i11;
                }
                i = 1 << (i10 >>> 20);
            } else {
                i = 0;
            }
            long j = iJ5 & 1048575;
            if (I >= hy1.l.k) {
                byte b = hy1.m.k;
            }
            switch (I) {
                case 0:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        iH = bs0.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 1:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        iH2 = bs0.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    lo3Var = this;
                    ra2Var2 = ra2Var;
                    break;
                case 2:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        long j2 = unsafe.getLong(ra2Var2, j);
                        iH3 = bs0.h(i9);
                        iJ = bs0.j(j2);
                        iF2 += iJ + iH3;
                    }
                    lo3Var = this;
                    break;
                case 3:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        long j3 = unsafe.getLong(ra2Var2, j);
                        iH3 = bs0.h(i9);
                        iJ = bs0.j(j3);
                        iF2 += iJ + iH3;
                    }
                    lo3Var = this;
                    break;
                case 4:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        int i12 = unsafe.getInt(ra2Var2, j);
                        iH4 = bs0.h(i9);
                        iJ2 = bs0.j(i12);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    lo3Var = this;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        iH5 = bs0.h(i9);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    lo3Var = this;
                    ra2Var2 = ra2Var;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        iH2 = bs0.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    lo3Var = this;
                    ra2Var2 = ra2Var;
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        iH6 = bs0.h(i9) + 1;
                        iF2 += iH6;
                    }
                    lo3Var = this;
                    ra2Var2 = ra2Var;
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        Object object = unsafe.getObject(ra2Var2, j);
                        iF2 = (object instanceof uf0 ? bs0.f(i9, (uf0) object) : bs0.g((String) object) + bs0.h(i9)) + iF2;
                    }
                    lo3Var = this;
                    break;
                case lo8.a /* 9 */:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        Object object2 = unsafe.getObject(ra2Var2, j);
                        ld5 ld5VarM = lo3Var.m(i6);
                        Class cls = od5.a;
                        iH7 = bs0.h(i9);
                        iA = ((e1) object2).a(ld5VarM);
                        i2 = bs0.i(iA);
                        i5 = i2 + iA + iH7;
                        iF2 += i5;
                    }
                    break;
                case lo8.b /* 10 */:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        iF = bs0.f(i9, (uf0) unsafe.getObject(ra2Var2, j));
                        iF2 += iF;
                    }
                    lo3Var = this;
                    break;
                case 11:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        int i13 = unsafe.getInt(ra2Var2, j);
                        iH4 = bs0.h(i9);
                        iJ2 = bs0.i(i13);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    lo3Var = this;
                    break;
                case lo8.c /* 12 */:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        int i14 = unsafe.getInt(ra2Var2, j);
                        iH4 = bs0.h(i9);
                        iJ2 = bs0.j(i14);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    lo3Var = this;
                    break;
                case 13:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        iH2 = bs0.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    lo3Var = this;
                    ra2Var2 = ra2Var;
                    break;
                case 14:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        iH5 = bs0.h(i9);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    lo3Var = this;
                    ra2Var2 = ra2Var;
                    break;
                case xb8.e /* 15 */:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        int i15 = unsafe.getInt(ra2Var2, j);
                        iH4 = bs0.h(i9);
                        iJ2 = bs0.i((i15 >> 31) ^ (i15 << 1));
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    lo3Var = this;
                    break;
                case 16:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        long j4 = unsafe.getLong(ra2Var2, j);
                        iH3 = bs0.h(i9);
                        iJ = bs0.j((j4 << 1) ^ (j4 >> 63));
                        iF2 += iJ + iH3;
                    }
                    lo3Var = this;
                    break;
                case 17:
                    if (lo3Var.o(ra2Var2, i6, i8, i7, i)) {
                        e1 e1Var = (e1) unsafe.getObject(ra2Var2, j);
                        ld5 ld5VarM2 = lo3Var.m(i6);
                        iH8 = bs0.h(i9) * 2;
                        iA2 = e1Var.a(ld5VarM2);
                        iC = iA2 + iH8;
                        iF2 += iC;
                    }
                    break;
                case 18:
                    iC = od5.c(i9, (List) unsafe.getObject(ra2Var2, j));
                    iF2 += iC;
                    break;
                case 19:
                    iC = od5.b(i9, (List) unsafe.getObject(ra2Var2, j));
                    iF2 += iC;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(ra2Var2, j);
                    Class cls2 = od5.a;
                    if (list.size() == 0) {
                        iH9 = 0;
                    } else {
                        iH9 = (bs0.h(i9) * list.size()) + od5.e(list);
                    }
                    iF2 += iH9;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls3 = od5.a;
                    size = list2.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = od5.i(list2);
                        iH10 = bs0.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls4 = od5.a;
                    size = list3.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = od5.d(list3);
                        iH10 = bs0.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case 23:
                    iC = od5.c(i9, (List) unsafe.getObject(ra2Var2, j));
                    iF2 += iC;
                    break;
                case 24:
                    iC = od5.b(i9, (List) unsafe.getObject(ra2Var2, j));
                    iF2 += iC;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls5 = od5.a;
                    int size3 = list4.size();
                    iF2 += size3 == 0 ? 0 : (bs0.h(i9) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls6 = od5.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iH9 = 0;
                    } else {
                        iH9 = bs0.h(i9) * size4;
                        for (int i16 = 0; i16 < size4; i16++) {
                            Object obj = list5.get(i16);
                            if (obj instanceof uf0) {
                                int size5 = ((uf0) obj).size();
                                iH9 = bs0.i(size5) + size5 + iH9;
                            } else {
                                iH9 = bs0.g((String) obj) + iH9;
                            }
                        }
                    }
                    iF2 += iH9;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(ra2Var2, j);
                    ld5 ld5VarM3 = lo3Var.m(i6);
                    Class cls7 = od5.a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iH11 = 0;
                    } else {
                        iH11 = bs0.h(i9) * size6;
                        for (int i17 = 0; i17 < size6; i17++) {
                            int iA4 = ((e1) list6.get(i17)).a(ld5VarM3);
                            iH11 += bs0.i(iA4) + iA4;
                        }
                    }
                    iF2 += iH11;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls8 = od5.a;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iH9 = 0;
                    } else {
                        iH9 = bs0.h(i9) * size7;
                        for (int i18 = 0; i18 < list7.size(); i18++) {
                            int size8 = ((uf0) list7.get(i18)).size();
                            iH9 += bs0.i(size8) + size8;
                        }
                    }
                    iF2 += iH9;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls9 = od5.a;
                    size = list8.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = od5.h(list8);
                        iH10 = bs0.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls10 = od5.a;
                    size = list9.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = od5.a(list9);
                        iH10 = bs0.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case 31:
                    iC = od5.b(i9, (List) unsafe.getObject(ra2Var2, j));
                    iF2 += iC;
                    break;
                case 32:
                    iC = od5.c(i9, (List) unsafe.getObject(ra2Var2, j));
                    iF2 += iC;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls11 = od5.a;
                    size = list10.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = od5.f(list10);
                        iH10 = bs0.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls12 = od5.a;
                    size = list11.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = od5.g(list11);
                        iH10 = bs0.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls13 = od5.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls14 = od5.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 37:
                    size2 = od5.e((List) unsafe.getObject(ra2Var2, j));
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 38:
                    size2 = od5.i((List) unsafe.getObject(ra2Var2, j));
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 39:
                    size2 = od5.d((List) unsafe.getObject(ra2Var2, j));
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls15 = od5.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls16 = od5.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls17 = od5.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 43:
                    size2 = od5.h((List) unsafe.getObject(ra2Var2, j));
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 44:
                    size2 = od5.a((List) unsafe.getObject(ra2Var2, j));
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls18 = od5.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(ra2Var2, j);
                    Class cls19 = od5.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 47:
                    size2 = od5.f((List) unsafe.getObject(ra2Var2, j));
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 48:
                    size2 = od5.g((List) unsafe.getObject(ra2Var2, j));
                    if (size2 > 0) {
                        iH12 = bs0.h(i9);
                        i4 = bs0.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(ra2Var2, j);
                    ld5 ld5VarM4 = lo3Var.m(i6);
                    Class cls20 = od5.a;
                    int size9 = list19.size();
                    if (size9 == 0) {
                        iA3 = 0;
                    } else {
                        iA3 = 0;
                        for (int i19 = 0; i19 < size9; i19++) {
                            iA3 += ((e1) list19.get(i19)).a(ld5VarM4) + (bs0.h(i9) * 2);
                        }
                    }
                    iF2 += iA3;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(ra2Var2, j);
                    Object obj2 = lo3Var.b[(i6 / 3) * 2];
                    lo3Var.m.getClass();
                    el3 el3Var = (el3) object3;
                    bl3 bl3Var = (bl3) obj2;
                    if (el3Var.isEmpty()) {
                        iH9 = 0;
                    } else {
                        iH9 = 0;
                        for (Map.Entry entry : el3Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            bl3Var.getClass();
                            int iH16 = bs0.h(i9);
                            int iA5 = bl3.a(bl3Var.a, key, value);
                            iH9 += bs0.i(iA5) + iA5 + iH16;
                        }
                    }
                    iF2 += iH9;
                    break;
                case 51:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        iH = bs0.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 52:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        iH13 = bs0.h(i9);
                        iC = iH13 + 4;
                        iF2 += iC;
                    }
                    break;
                case 53:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        long jZ = z(j, ra2Var2);
                        iH14 = bs0.h(i9);
                        iJ3 = bs0.j(jZ);
                        i5 = iJ3 + iH14;
                        iF2 += i5;
                    }
                    break;
                case 54:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        long jZ2 = z(j, ra2Var2);
                        iH14 = bs0.h(i9);
                        iJ3 = bs0.j(jZ2);
                        i5 = iJ3 + iH14;
                        iF2 += i5;
                    }
                    break;
                case 55:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        int iY = y(j, ra2Var2);
                        iH15 = bs0.h(i9);
                        iJ4 = bs0.j(iY);
                        iC = iJ4 + iH15;
                        iF2 += iC;
                    }
                    break;
                case 56:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        iH = bs0.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 57:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        iH13 = bs0.h(i9);
                        iC = iH13 + 4;
                        iF2 += iC;
                    }
                    break;
                case 58:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        iC = bs0.h(i9) + 1;
                        iF2 += iC;
                    }
                    break;
                case 59:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        Object object4 = unsafe.getObject(ra2Var2, j);
                        iF2 = (object4 instanceof uf0 ? bs0.f(i9, (uf0) object4) : bs0.g((String) object4) + bs0.h(i9)) + iF2;
                    }
                    break;
                case 60:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        Object object5 = unsafe.getObject(ra2Var2, j);
                        ld5 ld5VarM5 = lo3Var.m(i6);
                        Class cls21 = od5.a;
                        iH7 = bs0.h(i9);
                        iA = ((e1) object5).a(ld5VarM5);
                        i2 = bs0.i(iA);
                        i5 = i2 + iA + iH7;
                        iF2 += i5;
                    }
                    break;
                case 61:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        iC = bs0.f(i9, (uf0) unsafe.getObject(ra2Var2, j));
                        iF2 += iC;
                    }
                    break;
                case 62:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        int iY2 = y(j, ra2Var2);
                        iH15 = bs0.h(i9);
                        iJ4 = bs0.i(iY2);
                        iC = iJ4 + iH15;
                        iF2 += iC;
                    }
                    break;
                case 63:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        int iY3 = y(j, ra2Var2);
                        iH15 = bs0.h(i9);
                        iJ4 = bs0.j(iY3);
                        iC = iJ4 + iH15;
                        iF2 += iC;
                    }
                    break;
                case 64:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        iH13 = bs0.h(i9);
                        iC = iH13 + 4;
                        iF2 += iC;
                    }
                    break;
                case 65:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        iH = bs0.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 66:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        int iY4 = y(j, ra2Var2);
                        iH15 = bs0.h(i9);
                        iJ4 = bs0.i((iY4 >> 31) ^ (iY4 << 1));
                        iC = iJ4 + iH15;
                        iF2 += iC;
                    }
                    break;
                case 67:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        long jZ3 = z(j, ra2Var2);
                        iH14 = bs0.h(i9);
                        iJ3 = bs0.j((jZ3 << 1) ^ (jZ3 >> 63));
                        i5 = iJ3 + iH14;
                        iF2 += i5;
                    }
                    break;
                case 68:
                    if (lo3Var.q(i9, i6, ra2Var2)) {
                        e1 e1Var2 = (e1) unsafe.getObject(ra2Var2, j);
                        ld5 ld5VarM6 = lo3Var.m(i6);
                        iH8 = bs0.h(i9) * 2;
                        iA2 = e1Var2.a(ld5VarM6);
                        iC = iA2 + iH8;
                        iF2 += iC;
                    }
                    break;
            }
            i6 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:160:0x082a A[Catch: all -> 0x0500, TryCatch #0 {all -> 0x0500, blocks: (B:158:0x0825, B:160:0x082a, B:161:0x082f, B:114:0x04fb, B:117:0x0503, B:118:0x051b, B:119:0x0533, B:120:0x054b, B:121:0x0563, B:122:0x057b, B:123:0x0593, B:124:0x05ab, B:125:0x05c3, B:126:0x05eb, B:127:0x060b, B:128:0x062b, B:129:0x064c, B:130:0x066d, B:131:0x0690, B:132:0x06b0, B:133:0x06c9, B:134:0x06f1, B:135:0x0702, B:136:0x0724, B:137:0x0745, B:138:0x0766, B:139:0x0786, B:140:0x07a6, B:141:0x07c5, B:142:0x07e7, B:148:0x0809), top: B:179:0x0825 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0839 A[LOOP:2: B:164:0x0837->B:165:0x0839, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:171:0x0850 A[LOOP:3: B:170:0x084e->B:171:0x0850, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x085a  */
    /* JADX WARN: Code duplicated, block: B:208:0x0835 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    @Override // com.aibrowser.runtime.ld5
    public final void f(Object obj, zr0 zr0Var, ow1 ow1Var) throws Throwable {
        int[] iArr;
        int i;
        int i2;
        zr0 zr0Var2;
        ow1 ow1Var2;
        int i3;
        lo3 lo3Var = this;
        Object obj2 = obj;
        zr0 zr0Var3 = zr0Var;
        ow1 ow1Var3 = ow1Var;
        ow1Var3.getClass();
        if (!p(obj2)) {
            zu3.v("Mutating immutable message: ", obj2);
            return;
        }
        rm6 rm6Var = lo3Var.l;
        int[] iArr2 = lo3Var.g;
        int i4 = lo3Var.i;
        int i5 = lo3Var.h;
        qm6 qm6VarA = null;
        while (true) {
            try {
                int iA = zr0Var3.a();
                int iA2 = lo3Var.A(iA);
                if (iA2 >= 0) {
                    int iJ = lo3Var.J(iA2);
                    try {
                        try {
                            int I = I(iJ);
                            Unsafe unsafe = o;
                            ff3 ff3Var = lo3Var.k;
                            switch (I) {
                                case 0:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX = x(iJ);
                                    zr0Var2.y(1);
                                    try {
                                        try {
                                            fn6.c.n(obj, jX, ((vn0) zr0Var2.d).m());
                                            obj2 = obj;
                                            lo3Var.G(iA2, obj2);
                                        } catch (yp2 unused) {
                                            obj2 = obj;
                                            try {
                                                rm6Var.getClass();
                                                if (qm6VarA == null) {
                                                    qm6VarA = rm6.a(obj2);
                                                }
                                                if (!rm6.b(0, zr0Var2, qm6VarA)) {
                                                    i3 = i2;
                                                    while (i5 < i3) {
                                                        lo3Var.k(iArr[i5], obj2, qm6VarA);
                                                        i5++;
                                                    }
                                                    if (qm6VarA == null) {
                                                        return;
                                                    }
                                                    ((ra2) obj2).unknownFields = qm6VarA;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                i = i2;
                                                while (i5 < i) {
                                                    lo3Var.k(iArr[i5], obj2, qm6VarA);
                                                    i5++;
                                                }
                                                if (qm6VarA != null) {
                                                    rm6Var.getClass();
                                                    ((ra2) obj2).unknownFields = qm6VarA;
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            obj2 = obj;
                                            i = i2;
                                            while (i5 < i) {
                                                lo3Var.k(iArr[i5], obj2, qm6VarA);
                                                i5++;
                                            }
                                            if (qm6VarA != null) {
                                                rm6Var.getClass();
                                                ((ra2) obj2).unknownFields = qm6VarA;
                                            }
                                            throw th;
                                        }
                                    } catch (yp2 unused2) {
                                        obj2 = obj;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj2 = obj;
                                    }
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 1:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX2 = x(iJ);
                                    zr0Var2.y(5);
                                    fn6.c.o(obj2, jX2, ((vn0) zr0Var2.d).q());
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 2:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX3 = x(iJ);
                                    zr0Var2.y(0);
                                    fn6.n(obj2, jX3, ((vn0) zr0Var2.d).s());
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 3:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX4 = x(iJ);
                                    zr0Var2.y(0);
                                    fn6.n(obj2, jX4, ((vn0) zr0Var2.d).B());
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 4:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX5 = x(iJ);
                                    zr0Var2.y(0);
                                    fn6.m(obj2, jX5, ((vn0) zr0Var2.d).r());
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX6 = x(iJ);
                                    zr0Var2.y(1);
                                    fn6.n(obj2, jX6, ((vn0) zr0Var2.d).p());
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX7 = x(iJ);
                                    zr0Var2.y(5);
                                    fn6.m(obj2, jX7, ((vn0) zr0Var2.d).o());
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX8 = x(iJ);
                                    zr0Var2.y(0);
                                    fn6.c.l(obj2, jX8, ((vn0) zr0Var2.d).k());
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    lo3Var.D(iJ, zr0Var2, obj2);
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case lo8.a /* 9 */:
                                    lo3Var = lo3Var;
                                    iArr = iArr2;
                                    i2 = i4;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    e1 e1Var = (e1) lo3Var.u(iA2, obj2);
                                    ld5 ld5VarM = lo3Var.m(iA2);
                                    zr0Var2.y(2);
                                    zr0Var2.e(e1Var, ld5VarM, ow1Var2);
                                    unsafe.putObject(obj2, lo3Var.J(iA2) & 1048575, e1Var);
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case lo8.b /* 10 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    fn6.o(obj2, x(iJ), zr0Var2.g());
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 11:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX9 = x(iJ);
                                    zr0Var2.y(0);
                                    fn6.m(obj2, jX9, ((vn0) zr0Var2.d).A());
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case lo8.c /* 12 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var2.y(0);
                                    int iN = ((vn0) zr0Var2.d).n();
                                    lo3Var.l(iA2);
                                    fn6.m(obj2, x(iJ), iN);
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 13:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX10 = x(iJ);
                                    zr0Var2.y(5);
                                    fn6.m(obj2, jX10, ((vn0) zr0Var2.d).t());
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 14:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX11 = x(iJ);
                                    zr0Var2.y(1);
                                    fn6.n(obj2, jX11, ((vn0) zr0Var2.d).u());
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case xb8.e /* 15 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX12 = x(iJ);
                                    zr0Var2.y(0);
                                    fn6.m(obj2, jX12, ((vn0) zr0Var2.d).v());
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 16:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX13 = x(iJ);
                                    zr0Var2.y(0);
                                    fn6.n(obj2, jX13, ((vn0) zr0Var2.d).w());
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 17:
                                    lo3Var = lo3Var;
                                    iArr = iArr2;
                                    i2 = i4;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    e1 e1Var2 = (e1) lo3Var.u(iA2, obj2);
                                    ld5 ld5VarM2 = lo3Var.m(iA2);
                                    zr0Var2.y(3);
                                    zr0Var2.d(e1Var2, ld5VarM2, ow1Var2);
                                    unsafe.putObject(obj2, lo3Var.J(iA2) & 1048575, e1Var2);
                                    lo3Var.G(iA2, obj2);
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 18:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX14 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var2.i(ff3.a(jX14, obj2));
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 19:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX15 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var2.n(ff3.a(jX15, obj2));
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 20:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX16 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var2.p(ff3.a(jX16, obj2));
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 21:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX17 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var2.w(ff3.a(jX17, obj2));
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 22:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX18 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var2.o(ff3.a(jX18, obj2));
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 23:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX19 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var2.m(ff3.a(jX19, obj2));
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 24:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX20 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var2.l(ff3.a(jX20, obj2));
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 25:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    long jX21 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var2.f(ff3.a(jX21, obj2));
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 26:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    try {
                                        lo3Var.E(iJ, zr0Var2, obj2);
                                    } catch (yp2 unused3) {
                                        rm6Var.getClass();
                                        if (qm6VarA == null) {
                                            qm6VarA = rm6.a(obj2);
                                        }
                                        if (!rm6.b(0, zr0Var2, qm6VarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                lo3Var.k(iArr[i5], obj2, qm6VarA);
                                                i5++;
                                            }
                                            if (qm6VarA == null) {
                                                return;
                                            }
                                            ((ra2) obj2).unknownFields = qm6VarA;
                                        }
                                    }
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 27:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        lo3Var.C(obj2, iJ, zr0Var3, lo3Var.m(iA2), ow1Var);
                                        zr0Var2 = zr0Var3;
                                        ow1Var2 = ow1Var;
                                        lo3Var = lo3Var;
                                    } catch (yp2 unused4) {
                                        zr0Var2 = zr0Var3;
                                        ow1Var2 = ow1Var;
                                        lo3Var = lo3Var;
                                        rm6Var.getClass();
                                        if (qm6VarA == null) {
                                            qm6VarA = rm6.a(obj2);
                                        }
                                        if (!rm6.b(0, zr0Var2, qm6VarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                lo3Var.k(iArr[i5], obj2, qm6VarA);
                                                i5++;
                                            }
                                            if (qm6VarA == null) {
                                                return;
                                            }
                                            ((ra2) obj2).unknownFields = qm6VarA;
                                        }
                                    }
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 28:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX22 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.h(ff3.a(jX22, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 29:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX23 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.v(ff3.a(jX23, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 30:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX24 = x(iJ);
                                    ff3Var.getClass();
                                    mx4 mx4VarA = ff3.a(jX24, obj2);
                                    zr0Var3.j(mx4VarA);
                                    lo3Var.l(iA2);
                                    od5.j(obj2, iA, mx4VarA, qm6VarA, rm6Var);
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 31:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX25 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.q(ff3.a(jX25, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 32:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX26 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.r(ff3.a(jX26, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 33:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX27 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.s(ff3.a(jX27, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 34:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX28 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.t(ff3.a(jX28, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 35:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX29 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.i(ff3.a(jX29, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 36:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX30 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.n(ff3.a(jX30, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 37:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX31 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.p(ff3.a(jX31, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 38:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX32 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.w(ff3.a(jX32, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 39:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX33 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.o(ff3.a(jX33, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 40:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX34 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.m(ff3.a(jX34, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 41:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX35 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.l(ff3.a(jX35, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 42:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX36 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.f(ff3.a(jX36, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 43:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX37 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.v(ff3.a(jX37, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 44:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX38 = x(iJ);
                                    ff3Var.getClass();
                                    mx4 mx4VarA2 = ff3.a(jX38, obj2);
                                    zr0Var3.j(mx4VarA2);
                                    lo3Var.l(iA2);
                                    od5.j(obj2, iA, mx4VarA2, qm6VarA, rm6Var);
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 45:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX39 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.q(ff3.a(jX39, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 46:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX40 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.r(ff3.a(jX40, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 47:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX41 = x(iJ);
                                    ff3Var.getClass();
                                    zr0Var3.s(ff3.a(jX41, obj2));
                                    ow1Var2 = ow1Var;
                                    lo3Var = lo3Var;
                                    zr0Var2 = zr0Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 48:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        long jX42 = x(iJ);
                                        ff3Var.getClass();
                                        zr0Var3.t(ff3.a(jX42, obj2));
                                        ow1Var2 = ow1Var;
                                        lo3Var = lo3Var;
                                        zr0Var2 = zr0Var3;
                                    } catch (yp2 unused5) {
                                        ow1Var2 = ow1Var;
                                        lo3Var = lo3Var;
                                        zr0Var2 = zr0Var3;
                                        rm6Var.getClass();
                                        if (qm6VarA == null) {
                                            qm6VarA = rm6.a(obj2);
                                        }
                                        if (!rm6.b(0, zr0Var2, qm6VarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                lo3Var.k(iArr[i5], obj2, qm6VarA);
                                                i5++;
                                            }
                                            if (qm6VarA == null) {
                                                return;
                                            }
                                            ((ra2) obj2).unknownFields = qm6VarA;
                                        }
                                    }
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 49:
                                    iArr = iArr2;
                                    i2 = i4;
                                    obj2 = obj;
                                    try {
                                        lo3Var.B(obj2, x(iJ), zr0Var, lo3Var.m(iA2), ow1Var);
                                        zr0Var3 = zr0Var;
                                        ow1Var2 = ow1Var;
                                        lo3Var = lo3Var;
                                        zr0Var2 = zr0Var3;
                                    } catch (yp2 unused6) {
                                        ow1Var2 = ow1Var;
                                        lo3Var = lo3Var;
                                        zr0Var2 = zr0Var;
                                        rm6Var.getClass();
                                        if (qm6VarA == null) {
                                            qm6VarA = rm6.a(obj2);
                                        }
                                        if (!rm6.b(0, zr0Var2, qm6VarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                lo3Var.k(iArr[i5], obj2, qm6VarA);
                                                i5++;
                                            }
                                            if (qm6VarA == null) {
                                                return;
                                            }
                                            ((ra2) obj2).unknownFields = qm6VarA;
                                        }
                                    }
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 50:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        lo3Var.r(obj2, iA2, lo3Var.b[(iA2 / 3) * 2], ow1Var3, zr0Var3);
                                        obj2 = obj;
                                        zr0Var2 = zr0Var;
                                        ow1Var2 = ow1Var;
                                        lo3Var = lo3Var;
                                    } catch (yp2 unused7) {
                                        obj2 = obj;
                                        zr0Var2 = zr0Var;
                                        ow1Var2 = ow1Var;
                                        lo3Var = lo3Var;
                                        rm6Var.getClass();
                                        if (qm6VarA == null) {
                                            qm6VarA = rm6.a(obj2);
                                        }
                                        if (!rm6.b(0, zr0Var2, qm6VarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                lo3Var.k(iArr[i5], obj2, qm6VarA);
                                                i5++;
                                            }
                                            if (qm6VarA == null) {
                                                return;
                                            }
                                            ((ra2) obj2).unknownFields = qm6VarA;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        obj2 = obj;
                                        lo3Var = lo3Var;
                                        i = i2;
                                        while (i5 < i) {
                                            lo3Var.k(iArr[i5], obj2, qm6VarA);
                                            i5++;
                                        }
                                        if (qm6VarA != null) {
                                            rm6Var.getClass();
                                            ((ra2) obj2).unknownFields = qm6VarA;
                                        }
                                        throw th;
                                    }
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 51:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX43 = x(iJ);
                                    zr0Var3.y(1);
                                    fn6.o(obj2, jX43, Double.valueOf(((vn0) zr0Var3.d).m()));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 52:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX44 = x(iJ);
                                    zr0Var3.y(5);
                                    fn6.o(obj2, jX44, Float.valueOf(((vn0) zr0Var3.d).q()));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 53:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX45 = x(iJ);
                                    zr0Var3.y(0);
                                    fn6.o(obj2, jX45, Long.valueOf(((vn0) zr0Var3.d).s()));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 54:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX46 = x(iJ);
                                    zr0Var3.y(0);
                                    fn6.o(obj2, jX46, Long.valueOf(((vn0) zr0Var3.d).B()));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 55:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX47 = x(iJ);
                                    zr0Var3.y(0);
                                    fn6.o(obj2, jX47, Integer.valueOf(((vn0) zr0Var3.d).r()));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 56:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX48 = x(iJ);
                                    zr0Var3.y(1);
                                    fn6.o(obj2, jX48, Long.valueOf(((vn0) zr0Var3.d).p()));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 57:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX49 = x(iJ);
                                    zr0Var3.y(5);
                                    fn6.o(obj2, jX49, Integer.valueOf(((vn0) zr0Var3.d).o()));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 58:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX50 = x(iJ);
                                    zr0Var3.y(0);
                                    fn6.o(obj2, jX50, Boolean.valueOf(((vn0) zr0Var3.d).k()));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 59:
                                    iArr = iArr2;
                                    i2 = i4;
                                    lo3Var.D(iJ, zr0Var3, obj2);
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 60:
                                    iArr = iArr2;
                                    i2 = i4;
                                    e1 e1Var3 = (e1) lo3Var.v(iA, iA2, obj2);
                                    ld5 ld5VarM3 = lo3Var.m(iA2);
                                    zr0Var3.y(2);
                                    zr0Var3.e(e1Var3, ld5VarM3, ow1Var3);
                                    unsafe.putObject(obj2, lo3Var.J(iA2) & 1048575, e1Var3);
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 61:
                                    iArr = iArr2;
                                    i2 = i4;
                                    fn6.o(obj2, x(iJ), zr0Var3.g());
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 62:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX51 = x(iJ);
                                    zr0Var3.y(0);
                                    fn6.o(obj2, jX51, Integer.valueOf(((vn0) zr0Var3.d).A()));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 63:
                                    iArr = iArr2;
                                    i2 = i4;
                                    zr0Var3.y(0);
                                    int iN2 = ((vn0) zr0Var3.d).n();
                                    lo3Var.l(iA2);
                                    fn6.o(obj2, x(iJ), Integer.valueOf(iN2));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 64:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX52 = x(iJ);
                                    zr0Var3.y(5);
                                    fn6.o(obj2, jX52, Integer.valueOf(((vn0) zr0Var3.d).t()));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 65:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX53 = x(iJ);
                                    zr0Var3.y(1);
                                    fn6.o(obj2, jX53, Long.valueOf(((vn0) zr0Var3.d).u()));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 66:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX54 = x(iJ);
                                    zr0Var3.y(0);
                                    fn6.o(obj2, jX54, Integer.valueOf(((vn0) zr0Var3.d).v()));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 67:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX55 = x(iJ);
                                    zr0Var3.y(0);
                                    fn6.o(obj2, jX55, Long.valueOf(((vn0) zr0Var3.d).w()));
                                    lo3Var.H(iA, iA2, obj2);
                                    zr0Var2 = zr0Var3;
                                    ow1Var2 = ow1Var3;
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                case 68:
                                    try {
                                        e1 e1Var4 = (e1) lo3Var.v(iA, iA2, obj2);
                                        ld5 ld5VarM4 = lo3Var.m(iA2);
                                        zr0Var3.y(3);
                                        zr0Var3.d(e1Var4, ld5VarM4, ow1Var3);
                                        iArr = iArr2;
                                        i2 = i4;
                                        try {
                                            try {
                                                unsafe.putObject(obj2, lo3Var.J(iA2) & 1048575, e1Var4);
                                                lo3Var.H(iA, iA2, obj2);
                                                zr0Var2 = zr0Var3;
                                                ow1Var2 = ow1Var3;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                lo3Var = lo3Var;
                                                i = i2;
                                                while (i5 < i) {
                                                    lo3Var.k(iArr[i5], obj2, qm6VarA);
                                                    i5++;
                                                }
                                                if (qm6VarA != null) {
                                                    rm6Var.getClass();
                                                    ((ra2) obj2).unknownFields = qm6VarA;
                                                }
                                                throw th;
                                            }
                                        } catch (yp2 unused8) {
                                            zr0Var2 = zr0Var3;
                                            ow1Var2 = ow1Var3;
                                            rm6Var.getClass();
                                            if (qm6VarA == null) {
                                                qm6VarA = rm6.a(obj2);
                                            }
                                            if (!rm6.b(0, zr0Var2, qm6VarA)) {
                                                i3 = i2;
                                                while (i5 < i3) {
                                                    lo3Var.k(iArr[i5], obj2, qm6VarA);
                                                    i5++;
                                                }
                                                if (qm6VarA == null) {
                                                    return;
                                                }
                                                ((ra2) obj2).unknownFields = qm6VarA;
                                            }
                                        }
                                    } catch (yp2 unused9) {
                                        iArr = iArr2;
                                        i2 = i4;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        iArr = iArr2;
                                        i2 = i4;
                                    }
                                    zr0Var3 = zr0Var2;
                                    ow1Var3 = ow1Var2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    lo3Var = lo3Var;
                                    break;
                                default:
                                    if (qm6VarA == null) {
                                        rm6Var.getClass();
                                        qm6VarA = rm6.a(obj2);
                                    }
                                    rm6Var.getClass();
                                    if (rm6.b(0, zr0Var3, qm6VarA)) {
                                        iArr = iArr2;
                                        i2 = i4;
                                        zr0Var2 = zr0Var3;
                                        ow1Var2 = ow1Var3;
                                        zr0Var3 = zr0Var2;
                                        ow1Var3 = ow1Var2;
                                        iArr2 = iArr;
                                        i4 = i2;
                                        lo3Var = lo3Var;
                                    } else {
                                        while (i5 < i4) {
                                            lo3Var.k(iArr2[i5], obj2, qm6VarA);
                                            i5++;
                                        }
                                        if (qm6VarA == null) {
                                            return;
                                        }
                                    }
                                    break;
                            }
                        } catch (yp2 unused10) {
                            iArr = iArr2;
                            i2 = i4;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        lo3Var = lo3Var;
                        iArr = iArr2;
                        i2 = i4;
                    }
                } else if (iA == Integer.MAX_VALUE) {
                    while (i5 < i4) {
                        lo3Var.k(iArr2[i5], obj2, qm6VarA);
                        i5++;
                    }
                    if (qm6VarA == null) {
                        return;
                    } else {
                        rm6Var.getClass();
                    }
                } else {
                    rm6Var.getClass();
                    if (qm6VarA == null) {
                        qm6VarA = rm6.a(obj2);
                    }
                    if (!rm6.b(0, zr0Var3, qm6VarA)) {
                        while (i5 < i4) {
                            lo3Var.k(iArr2[i5], obj2, qm6VarA);
                            i5++;
                        }
                        if (qm6VarA == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                lo3Var = lo3Var;
                iArr = iArr2;
                i = i4;
            }
        }
        ((ra2) obj2).unknownFields = qm6VarA;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    @Override // com.aibrowser.runtime.ld5
    public final boolean g(ra2 ra2Var, ra2 ra2Var2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zL = true;
            if (i < length) {
                int iJ = J(i);
                long j = iJ & 1048575;
                switch (I(iJ)) {
                    case 0:
                        if (!j(ra2Var, ra2Var2, i)) {
                            zL = false;
                        } else {
                            g83 g83Var = fn6.c;
                            if (Double.doubleToLongBits(g83Var.h(j, ra2Var)) != Double.doubleToLongBits(g83Var.h(j, ra2Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 1:
                        if (!j(ra2Var, ra2Var2, i)) {
                            zL = false;
                        } else {
                            g83 g83Var2 = fn6.c;
                            if (Float.floatToIntBits(g83Var2.i(j, ra2Var)) != Float.floatToIntBits(g83Var2.i(j, ra2Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 2:
                        if (!j(ra2Var, ra2Var2, i) || fn6.g(j, ra2Var) != fn6.g(j, ra2Var2)) {
                            zL = false;
                        }
                        break;
                    case 3:
                        if (!j(ra2Var, ra2Var2, i) || fn6.g(j, ra2Var) != fn6.g(j, ra2Var2)) {
                            zL = false;
                        }
                        break;
                    case 4:
                        if (!j(ra2Var, ra2Var2, i) || fn6.f(j, ra2Var) != fn6.f(j, ra2Var2)) {
                            zL = false;
                        }
                        break;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        if (!j(ra2Var, ra2Var2, i) || fn6.g(j, ra2Var) != fn6.g(j, ra2Var2)) {
                            zL = false;
                        }
                        break;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (!j(ra2Var, ra2Var2, i) || fn6.f(j, ra2Var) != fn6.f(j, ra2Var2)) {
                            zL = false;
                        }
                        break;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (!j(ra2Var, ra2Var2, i)) {
                            zL = false;
                        } else {
                            g83 g83Var3 = fn6.c;
                            if (g83Var3.f(j, ra2Var) != g83Var3.f(j, ra2Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        if (!j(ra2Var, ra2Var2, i) || !od5.l(fn6.h(j, ra2Var), fn6.h(j, ra2Var2))) {
                            zL = false;
                        }
                        break;
                    case lo8.a /* 9 */:
                        if (!j(ra2Var, ra2Var2, i) || !od5.l(fn6.h(j, ra2Var), fn6.h(j, ra2Var2))) {
                            zL = false;
                        }
                        break;
                    case lo8.b /* 10 */:
                        if (!j(ra2Var, ra2Var2, i) || !od5.l(fn6.h(j, ra2Var), fn6.h(j, ra2Var2))) {
                            zL = false;
                        }
                        break;
                    case 11:
                        if (!j(ra2Var, ra2Var2, i) || fn6.f(j, ra2Var) != fn6.f(j, ra2Var2)) {
                            zL = false;
                        }
                        break;
                    case lo8.c /* 12 */:
                        if (!j(ra2Var, ra2Var2, i) || fn6.f(j, ra2Var) != fn6.f(j, ra2Var2)) {
                            zL = false;
                        }
                        break;
                    case 13:
                        if (!j(ra2Var, ra2Var2, i) || fn6.f(j, ra2Var) != fn6.f(j, ra2Var2)) {
                            zL = false;
                        }
                        break;
                    case 14:
                        if (!j(ra2Var, ra2Var2, i) || fn6.g(j, ra2Var) != fn6.g(j, ra2Var2)) {
                            zL = false;
                        }
                        break;
                    case xb8.e /* 15 */:
                        if (!j(ra2Var, ra2Var2, i) || fn6.f(j, ra2Var) != fn6.f(j, ra2Var2)) {
                            zL = false;
                        }
                        break;
                    case 16:
                        if (!j(ra2Var, ra2Var2, i) || fn6.g(j, ra2Var) != fn6.g(j, ra2Var2)) {
                            zL = false;
                        }
                        break;
                    case 17:
                        if (!j(ra2Var, ra2Var2, i) || !od5.l(fn6.h(j, ra2Var), fn6.h(j, ra2Var2))) {
                            zL = false;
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
                        zL = od5.l(fn6.h(j, ra2Var), fn6.h(j, ra2Var2));
                        break;
                    case 50:
                        zL = od5.l(fn6.h(j, ra2Var), fn6.h(j, ra2Var2));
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
                        if (fn6.f(j2, ra2Var) != fn6.f(j2, ra2Var2) || !od5.l(fn6.h(j, ra2Var), fn6.h(j, ra2Var2))) {
                            zL = false;
                        }
                        break;
                }
                if (zL) {
                    i += 3;
                }
            } else {
                this.l.getClass();
                if (ra2Var.unknownFields.equals(ra2Var2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.ld5
    public final void h(Object obj, d45 d45Var) throws IOException {
        int i;
        int i2;
        boolean z;
        lo3 lo3Var = this;
        d45Var.getClass();
        bs0 bs0Var = (bs0) d45Var.l;
        int[] iArr = lo3Var.a;
        int length = iArr.length;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iJ = lo3Var.J(i5);
            int i7 = iArr[i5];
            int I = I(iJ);
            Unsafe unsafe = o;
            if (I <= 17) {
                int i8 = iArr[i5 + 2];
                i = 1;
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i = 1;
                i2 = 0;
            }
            long j = iJ & i3;
            switch (I) {
                case 0:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        double dH = fn6.c.h(j, obj);
                        bs0Var.getClass();
                        bs0Var.t(Double.doubleToRawLongBits(dH), i7);
                    }
                    break;
                case 1:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        float fI = fn6.c.i(j, obj);
                        bs0Var.getClass();
                        bs0Var.r(i7, Float.floatToRawIntBits(fI));
                    }
                    lo3Var = this;
                    break;
                case 2:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        bs0Var.E(unsafe.getLong(obj, j), i7);
                    }
                    lo3Var = this;
                    break;
                case 3:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        bs0Var.E(unsafe.getLong(obj, j), i7);
                    }
                    lo3Var = this;
                    break;
                case 4:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        bs0Var.v(i7, unsafe.getInt(obj, j));
                    }
                    lo3Var = this;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        bs0Var.t(unsafe.getLong(obj, j), i7);
                    }
                    lo3Var = this;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        bs0Var.r(i7, unsafe.getInt(obj, j));
                    }
                    lo3Var = this;
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        bs0Var.o(i7, fn6.c.f(j, obj));
                    }
                    lo3Var = this;
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            bs0Var.z(i7, (String) object);
                        } else {
                            bs0Var.p(i7, (uf0) object);
                        }
                    }
                    lo3Var = this;
                    break;
                case lo8.a /* 9 */:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        bs0Var.y(i7, (e1) unsafe.getObject(obj, j), lo3Var.m(i5));
                    }
                    break;
                case lo8.b /* 10 */:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        bs0Var.p(i7, (uf0) unsafe.getObject(obj, j));
                    }
                    lo3Var = this;
                    break;
                case 11:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        bs0Var.C(i7, unsafe.getInt(obj, j));
                    }
                    lo3Var = this;
                    break;
                case lo8.c /* 12 */:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        bs0Var.v(i7, unsafe.getInt(obj, j));
                    }
                    lo3Var = this;
                    break;
                case 13:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        bs0Var.r(i7, unsafe.getInt(obj, j));
                    }
                    lo3Var = this;
                    break;
                case 14:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        bs0Var.t(unsafe.getLong(obj, j), i7);
                    }
                    lo3Var = this;
                    break;
                case xb8.e /* 15 */:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        int i10 = unsafe.getInt(obj, j);
                        bs0Var.C(i7, (i10 >> 31) ^ (i10 << 1));
                    }
                    lo3Var = this;
                    break;
                case 16:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        bs0Var.E((j2 >> 63) ^ (j2 << 1), i7);
                    }
                    lo3Var = this;
                    break;
                case 17:
                    if (lo3Var.o(obj, i5, i4, i6, i2)) {
                        d45Var.w(i7, unsafe.getObject(obj, j), lo3Var.m(i5));
                    }
                    break;
                case 18:
                    od5.n(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 19:
                    od5.r(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 20:
                    od5.t(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 21:
                    od5.z(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 22:
                    od5.s(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 23:
                    od5.q(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 24:
                    od5.p(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 25:
                    od5.m(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 26:
                    int i11 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = od5.a;
                    if (list != null && !list.isEmpty()) {
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            bs0Var.z(i11, (String) list.get(i12));
                        }
                    }
                    break;
                case 27:
                    int i13 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    ld5 ld5VarM = lo3Var.m(i5);
                    Class cls2 = od5.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            bs0Var.y(i13, (e1) list2.get(i14), ld5VarM);
                        }
                    }
                    break;
                case 28:
                    int i15 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = od5.a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i16 = 0; i16 < list3.size(); i16++) {
                            bs0Var.p(i15, (uf0) list3.get(i16));
                        }
                    }
                    break;
                case 29:
                    z = false;
                    od5.y(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 30:
                    z = false;
                    od5.o(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 31:
                    z = false;
                    od5.u(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 32:
                    z = false;
                    od5.v(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 33:
                    z = false;
                    od5.w(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 34:
                    z = false;
                    od5.x(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, false);
                    break;
                case 35:
                    od5.n(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, i);
                    break;
                case 36:
                    od5.r(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, i);
                    break;
                case 37:
                    od5.t(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, i);
                    break;
                case 38:
                    od5.z(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, i);
                    break;
                case 39:
                    od5.s(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, i);
                    break;
                case 40:
                    od5.q(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, i);
                    break;
                case 41:
                    od5.p(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, i);
                    break;
                case 42:
                    od5.m(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, i);
                    break;
                case 43:
                    od5.y(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, i);
                    break;
                case 44:
                    od5.o(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, i);
                    break;
                case 45:
                    od5.u(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, i);
                    break;
                case 46:
                    od5.v(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, i);
                    break;
                case 47:
                    od5.w(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, i);
                    break;
                case 48:
                    od5.x(iArr[i5], (List) unsafe.getObject(obj, j), d45Var, true);
                    break;
                case 49:
                    int i17 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    ld5 ld5VarM2 = lo3Var.m(i5);
                    Class cls4 = od5.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i18 = 0; i18 < list4.size(); i18++) {
                            d45Var.w(i17, list4.get(i18), ld5VarM2);
                        }
                    }
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        int i19 = 2;
                        Object obj2 = lo3Var.b[(i5 / 3) * 2];
                        lo3Var.m.getClass();
                        kr krVar = ((bl3) obj2).a;
                        bs0Var.getClass();
                        for (Map.Entry entry : ((el3) object2).entrySet()) {
                            bs0Var.B(i7, i19);
                            bs0Var.D(bl3.a(krVar, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            gy1.b(bs0Var, (sx6) krVar.l, i, key);
                            i19 = 2;
                            gy1.b(bs0Var, (sx6) krVar.m, 2, value);
                            i = 1;
                        }
                    }
                    break;
                case 51:
                    if (lo3Var.q(i7, i5, obj)) {
                        double dDoubleValue = ((Double) fn6.h(j, obj)).doubleValue();
                        bs0Var.getClass();
                        bs0Var.t(Double.doubleToRawLongBits(dDoubleValue), i7);
                    }
                    break;
                case 52:
                    if (lo3Var.q(i7, i5, obj)) {
                        float fFloatValue = ((Float) fn6.h(j, obj)).floatValue();
                        bs0Var.getClass();
                        bs0Var.r(i7, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (lo3Var.q(i7, i5, obj)) {
                        bs0Var.E(z(j, obj), i7);
                    }
                    break;
                case 54:
                    if (lo3Var.q(i7, i5, obj)) {
                        bs0Var.E(z(j, obj), i7);
                    }
                    break;
                case 55:
                    if (lo3Var.q(i7, i5, obj)) {
                        bs0Var.v(i7, y(j, obj));
                    }
                    break;
                case 56:
                    if (lo3Var.q(i7, i5, obj)) {
                        bs0Var.t(z(j, obj), i7);
                    }
                    break;
                case 57:
                    if (lo3Var.q(i7, i5, obj)) {
                        bs0Var.r(i7, y(j, obj));
                    }
                    break;
                case 58:
                    if (lo3Var.q(i7, i5, obj)) {
                        bs0Var.o(i7, ((Boolean) fn6.h(j, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (lo3Var.q(i7, i5, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            bs0Var.z(i7, (String) object3);
                        } else {
                            bs0Var.p(i7, (uf0) object3);
                        }
                    }
                    break;
                case 60:
                    if (lo3Var.q(i7, i5, obj)) {
                        bs0Var.y(i7, (e1) unsafe.getObject(obj, j), lo3Var.m(i5));
                    }
                    break;
                case 61:
                    if (lo3Var.q(i7, i5, obj)) {
                        bs0Var.p(i7, (uf0) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (lo3Var.q(i7, i5, obj)) {
                        bs0Var.C(i7, y(j, obj));
                    }
                    break;
                case 63:
                    if (lo3Var.q(i7, i5, obj)) {
                        bs0Var.v(i7, y(j, obj));
                    }
                    break;
                case 64:
                    if (lo3Var.q(i7, i5, obj)) {
                        bs0Var.r(i7, y(j, obj));
                    }
                    break;
                case 65:
                    if (lo3Var.q(i7, i5, obj)) {
                        bs0Var.t(z(j, obj), i7);
                    }
                    break;
                case 66:
                    if (lo3Var.q(i7, i5, obj)) {
                        int iY = y(j, obj);
                        bs0Var.C(i7, (iY >> 31) ^ (iY << 1));
                    }
                    break;
                case 67:
                    if (lo3Var.q(i7, i5, obj)) {
                        long jZ = z(j, obj);
                        bs0Var.E((jZ << i) ^ (jZ >> 63), i7);
                    }
                    break;
                case 68:
                    if (lo3Var.q(i7, i5, obj)) {
                        d45Var.w(i7, unsafe.getObject(obj, j), lo3Var.m(i5));
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
        lo3Var.l.getClass();
        ((ra2) obj).unknownFields.d(d45Var);
    }

    @Override // com.aibrowser.runtime.ld5
    public final ra2 i() {
        this.j.getClass();
        return ((ra2) this.e).i();
    }

    public final boolean j(ra2 ra2Var, ra2 ra2Var2, int i) {
        return n(i, ra2Var) == n(i, ra2Var2);
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (fn6.h(J(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) * 2) + 1] == null) {
            return;
        }
        zu3.c();
    }

    public final ld5 m(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        ld5 ld5Var = (ld5) objArr[i2];
        if (ld5Var != null) {
            return ld5Var;
        }
        ld5 ld5VarA = lx4.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = ld5VarA;
        return ld5VarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[RETURN] */
    public final boolean n(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & fn6.f(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iJ = J(i);
        long j2 = iJ & 1048575;
        switch (I(iJ)) {
            case 0:
                if (Double.doubleToRawLongBits(fn6.c.h(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(fn6.c.i(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (fn6.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (fn6.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (fn6.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                if (fn6.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                if (fn6.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return fn6.c.f(j2, obj);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                Object objH = fn6.h(j2, obj);
                if (objH instanceof String) {
                    return !((String) objH).isEmpty();
                }
                if (objH instanceof uf0) {
                    return !uf0.m.equals(objH);
                }
                zu3.m();
                return false;
            case lo8.a /* 9 */:
                if (fn6.h(j2, obj) != null) {
                    return true;
                }
                return false;
            case lo8.b /* 10 */:
                return !uf0.m.equals(fn6.h(j2, obj));
            case 11:
                if (fn6.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case lo8.c /* 12 */:
                if (fn6.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (fn6.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (fn6.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case xb8.e /* 15 */:
                if (fn6.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (fn6.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (fn6.h(j2, obj) != null) {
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
        return fn6.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final void r(Object obj, int i, Object obj2, ow1 ow1Var, zr0 zr0Var) throws yp2 {
        long J = J(i) & 1048575;
        Object objH = fn6.h(J, obj);
        fl3 fl3Var = this.m;
        if (objH == null) {
            fl3Var.getClass();
            objH = el3.l.c();
            fn6.o(obj, J, objH);
        } else {
            fl3Var.getClass();
            if (!((el3) objH).k) {
                Object objC = el3.l.c();
                fl3.a(objC, objH);
                fn6.o(obj, J, objC);
                objH = objC;
            }
        }
        fl3Var.getClass();
        el3 el3Var = (el3) objH;
        kr krVar = ((bl3) obj2).a;
        zr0Var.y(2);
        vn0 vn0Var = (vn0) zr0Var.d;
        int iJ = vn0Var.j(vn0Var.A());
        Object obj3 = krVar.n;
        Object objK = "";
        Object objK2 = obj3;
        while (true) {
            try {
                int iA = zr0Var.a();
                if (iA == Integer.MAX_VALUE || vn0Var.d()) {
                    break;
                }
                if (iA == 1) {
                    objK = zr0Var.k((sx6) krVar.l, null, null);
                } else if (iA != 2) {
                    try {
                        if (!zr0Var.z()) {
                            throw new aq2("Unable to parse map entry.");
                        }
                    } catch (yp2 unused) {
                        if (!zr0Var.z()) {
                            throw new aq2("Unable to parse map entry.");
                        }
                    }
                } else {
                    objK2 = zr0Var.k((sx6) krVar.m, obj3.getClass(), ow1Var);
                }
            } catch (Throwable th) {
                vn0Var.i(iJ);
                throw th;
            }
        }
        el3Var.put(objK, objK2);
        vn0Var.i(iJ);
    }

    public final void s(int i, Object obj, Object obj2) {
        if (n(i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2);
            }
            ld5 ld5VarM = m(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    ra2 ra2VarI = ld5VarM.i();
                    ld5VarM.b(ra2VarI, object);
                    unsafe.putObject(obj, J, ra2VarI);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                ra2 ra2VarI2 = ld5VarM.i();
                ld5VarM.b(ra2VarI2, object2);
                unsafe.putObject(obj, J, ra2VarI2);
                object2 = ra2VarI2;
            }
            ld5VarM.b(object2, object);
        }
    }

    public final void t(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            ld5 ld5VarM = m(i);
            if (!q(i2, i, obj)) {
                if (p(object)) {
                    ra2 ra2VarI = ld5VarM.i();
                    ld5VarM.b(ra2VarI, object);
                    unsafe.putObject(obj, J, ra2VarI);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                ra2 ra2VarI2 = ld5VarM.i();
                ld5VarM.b(ra2VarI2, object2);
                unsafe.putObject(obj, J, ra2VarI2);
                object2 = ra2VarI2;
            }
            ld5VarM.b(object2, object);
        }
    }

    public final Object u(int i, Object obj) {
        ld5 ld5VarM = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return ld5VarM.i();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        ra2 ra2VarI = ld5VarM.i();
        if (object != null) {
            ld5VarM.b(ra2VarI, object);
        }
        return ra2VarI;
    }

    public final Object v(int i, int i2, Object obj) {
        ld5 ld5VarM = m(i2);
        if (!q(i, i2, obj)) {
            return ld5VarM.i();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        ra2 ra2VarI = ld5VarM.i();
        if (object != null) {
            ld5VarM.b(ra2VarI, object);
        }
        return ra2VarI;
    }
}
