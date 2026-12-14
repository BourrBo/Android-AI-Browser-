package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ad8 {
    public static final boolean a(int i) {
        return i == 0;
    }

    public static int b(byte[] bArr, int i, rf7 rf7Var) throws tg7 {
        int i2 = i(bArr, i, rf7Var);
        int i3 = rf7Var.a;
        if (i3 < 0) {
            b35.b("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 > bArr.length - i2) {
            b35.b("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i3 == 0) {
            rf7Var.c = vf7.l;
            return i2;
        }
        rf7Var.c = vf7.f(bArr, i2, i3);
        return i2 + i3;
    }

    public static int c(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int d(jh7 jh7Var, byte[] bArr, int i, int i2, rf7 rf7Var) throws tg7 {
        Object objH = jh7Var.h();
        int iN = n(objH, jh7Var, bArr, i, i2, rf7Var);
        jh7Var.e(objH);
        rf7Var.c = objH;
        return iN;
    }

    public static int e(jh7 jh7Var, int i, byte[] bArr, int i2, int i3, qg7 qg7Var, rf7 rf7Var) throws tg7 {
        int iD = d(jh7Var, bArr, i2, i3, rf7Var);
        qg7Var.add(rf7Var.c);
        while (iD < i3) {
            int i4 = i(bArr, iD, rf7Var);
            if (i != rf7Var.a) {
                break;
            }
            iD = d(jh7Var, bArr, i4, i3, rf7Var);
            qg7Var.add(rf7Var.c);
        }
        return iD;
    }

    public static int f(byte[] bArr, int i, qg7 qg7Var, rf7 rf7Var) throws tg7 {
        lg7 lg7Var = (lg7) qg7Var;
        int i2 = i(bArr, i, rf7Var);
        int i3 = rf7Var.a + i2;
        while (i2 < i3) {
            i2 = i(bArr, i2, rf7Var);
            lg7Var.c(rf7Var.a);
        }
        if (i2 == i3) {
            return i2;
        }
        b35.b("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x009e  */
    /* JADX WARN: Code duplicated, block: B:48:0x009f A[PHI: r5
  0x009f: PHI (r5v6 byte) = (r5v5 byte), (r5v9 byte) binds: [B:45:0x009a, B:47:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00b7 A[SYNTHETIC] */
    public static int g(byte[] bArr, int i, rf7 rf7Var) throws tg7 {
        int i2 = i(bArr, i, rf7Var);
        int i3 = rf7Var.a;
        if (i3 < 0) {
            b35.b("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 == 0) {
            rf7Var.c = "";
            return i2;
        }
        int i4 = uh7.a;
        int length = bArr.length;
        if ((((length - i2) - i3) | i2 | i3) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        int i5 = i2 + i3;
        char[] cArr = new char[i3];
        int i6 = 0;
        while (i2 < i5) {
            byte b = bArr[i2];
            if (b < 0) {
                break;
            }
            i2++;
            cArr[i6] = (char) b;
            i6++;
        }
        while (i2 < i5) {
            int i7 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                cArr[i6] = (char) b2;
                i6++;
                i2 = i7;
                while (i2 < i5) {
                    byte b3 = bArr[i2];
                    if (b3 < 0) {
                        break;
                    }
                    i2++;
                    cArr[i6] = (char) b3;
                    i6++;
                }
            } else {
                if (b2 >= -32) {
                    if (b2 >= -16) {
                        if (i7 >= i5 - 2) {
                            b35.b("Protocol message had invalid UTF-8.");
                            return 0;
                        }
                        byte b4 = bArr[i7];
                        int i8 = i2 + 3;
                        byte b5 = bArr[i2 + 2];
                        i2 += 4;
                        byte b6 = bArr[i8];
                        if (!ed8.b(b4)) {
                            if ((((b4 + 112) + (b2 << 28)) >> 30) == 0 && !ed8.b(b5) && !ed8.b(b6)) {
                                int i9 = ((b4 & 63) << 12) | ((b2 & 7) << 18) | ((b5 & 63) << 6) | (b6 & 63);
                                cArr[i6] = (char) ((i9 >>> 10) + 55232);
                                cArr[i6 + 1] = (char) ((i9 & 1023) + 56320);
                                i6 += 2;
                            }
                        }
                        b35.b("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    if (i7 >= i5 - 1) {
                        b35.b("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    int i10 = i6 + 1;
                    int i11 = i2 + 2;
                    byte b7 = bArr[i7];
                    i2 += 3;
                    byte b8 = bArr[i11];
                    if (!ed8.b(b7)) {
                        if (b2 != -32) {
                            if (b2 != -19) {
                                if (!ed8.b(b8)) {
                                    cArr[i6] = (char) (((b7 & 63) << 6) | ((b2 & 15) << 12) | (b8 & 63));
                                    i6 = i10;
                                }
                            } else if (b7 < -96) {
                                b2 = -19;
                                if (!ed8.b(b8)) {
                                    cArr[i6] = (char) (((b7 & 63) << 6) | ((b2 & 15) << 12) | (b8 & 63));
                                    i6 = i10;
                                }
                            }
                        } else if (b7 >= -96) {
                            b2 = -32;
                            if (b2 != -19) {
                                if (!ed8.b(b8)) {
                                    cArr[i6] = (char) (((b7 & 63) << 6) | ((b2 & 15) << 12) | (b8 & 63));
                                    i6 = i10;
                                }
                            } else if (b7 < -96) {
                                b2 = -19;
                                if (!ed8.b(b8)) {
                                    cArr[i6] = (char) (((b7 & 63) << 6) | ((b2 & 15) << 12) | (b8 & 63));
                                    i6 = i10;
                                }
                            }
                        }
                    }
                    b35.b("Protocol message had invalid UTF-8.");
                    return 0;
                }
                if (i7 >= i5) {
                    b35.b("Protocol message had invalid UTF-8.");
                    return 0;
                }
                int i12 = i6 + 1;
                i2 += 2;
                byte b9 = bArr[i7];
                if (b2 < -62 || ed8.b(b9)) {
                    b35.b("Protocol message had invalid UTF-8.");
                    return 0;
                }
                cArr[i6] = (char) ((b9 & 63) | ((b2 & 31) << 6));
                i6 = i12;
            }
        }
        rf7Var.c = new String(cArr, 0, i6);
        return i5;
    }

    public static int h(int i, byte[] bArr, int i2, int i3, ph7 ph7Var, rf7 rf7Var) throws tg7 {
        if ((i >>> 3) == 0) {
            b35.b("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iL = l(bArr, i2, rf7Var);
            ph7Var.c(i, Long.valueOf(rf7Var.b));
            return iL;
        }
        if (i4 == 1) {
            ph7Var.c(i, Long.valueOf(p(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int i5 = i(bArr, i2, rf7Var);
            int i6 = rf7Var.a;
            if (i6 < 0) {
                b35.b("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i6 > bArr.length - i5) {
                b35.b("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i6 == 0) {
                ph7Var.c(i, vf7.l);
            } else {
                ph7Var.c(i, vf7.f(bArr, i5, i6));
            }
            return i5 + i6;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                ph7Var.c(i, Integer.valueOf(c(i2, bArr)));
                return i2 + 4;
            }
            b35.b("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i7 = (i & (-8)) | 4;
        ph7 ph7VarB = ph7.b();
        int i8 = rf7Var.e + 1;
        rf7Var.e = i8;
        if (i8 >= 100) {
            b35.b("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i9 = 0;
        while (i2 < i3) {
            int i10 = i(bArr, i2, rf7Var);
            int i11 = rf7Var.a;
            if (i11 == i7) {
                i9 = i11;
                i2 = i10;
                break;
            }
            i2 = h(i11, bArr, i10, i3, ph7VarB, rf7Var);
            i9 = i11;
        }
        rf7Var.e--;
        if (i2 > i3 || i9 != i7) {
            b35.b("Failed to parse the message.");
            return 0;
        }
        ph7Var.c(i, ph7VarB);
        return i2;
    }

    public static int i(byte[] bArr, int i, rf7 rf7Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return j(b, bArr, i2, rf7Var);
        }
        rf7Var.a = b;
        return i2;
    }

    public static int j(int i, byte[] bArr, int i2, rf7 rf7Var) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            rf7Var.a = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            rf7Var.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            rf7Var.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            rf7Var.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                rf7Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int k(int i, byte[] bArr, int i2, int i3, qg7 qg7Var, rf7 rf7Var) {
        lg7 lg7Var = (lg7) qg7Var;
        int i4 = i(bArr, i2, rf7Var);
        lg7Var.c(rf7Var.a);
        while (i4 < i3) {
            int i5 = i(bArr, i4, rf7Var);
            if (i != rf7Var.a) {
                break;
            }
            i4 = i(bArr, i5, rf7Var);
            lg7Var.c(rf7Var.a);
        }
        return i4;
    }

    public static int l(byte[] bArr, int i, rf7 rf7Var) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            rf7Var.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        rf7Var.b = j2;
        return i3;
    }

    public static int m(Object obj, jh7 jh7Var, byte[] bArr, int i, int i2, int i3, rf7 rf7Var) throws tg7 {
        dh7 dh7Var = (dh7) jh7Var;
        int i4 = rf7Var.e + 1;
        rf7Var.e = i4;
        if (i4 >= 100) {
            b35.b("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int iS = dh7Var.s(obj, bArr, i, i2, i3, rf7Var);
        rf7Var.e--;
        rf7Var.c = obj;
        return iS;
    }

    public static int n(Object obj, jh7 jh7Var, byte[] bArr, int i, int i2, rf7 rf7Var) throws tg7 {
        int iJ = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iJ = j(i3, bArr, iJ, rf7Var);
            i3 = rf7Var.a;
        }
        int i4 = iJ;
        if (i3 < 0 || i3 > i2 - i4) {
            b35.b("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i5 = rf7Var.e + 1;
        rf7Var.e = i5;
        if (i5 >= 100) {
            b35.b("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i6 = i4 + i3;
        jh7Var.c(obj, bArr, i4, i6, rf7Var);
        rf7Var.e--;
        rf7Var.c = obj;
        return i6;
    }

    public static int o(int i, byte[] bArr, int i2, int i3, rf7 rf7Var) throws tg7 {
        if ((i >>> 3) == 0) {
            b35.b("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return l(bArr, i2, rf7Var);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return i(bArr, i2, rf7Var) + rf7Var.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            b35.b("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = i(bArr, i2, rf7Var);
            i6 = rf7Var.a;
            if (i6 == i5) {
                break;
            }
            i2 = o(i6, bArr, i2, i3, rf7Var);
        }
        if (i2 <= i3 && i6 == i5) {
            return i2;
        }
        b35.b("Failed to parse the message.");
        return 0;
    }

    public static long p(int i, byte[] bArr) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }
}
