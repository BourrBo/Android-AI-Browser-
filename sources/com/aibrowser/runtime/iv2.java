package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class iv2 implements Closeable {
    public final StringReader k;
    public long r;
    public int s;
    public int[] t;
    public String[] v;
    public int[] w;
    public int x = 2;
    public final char[] l = new char[1024];
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public int q = 0;
    public int u = 1;

    public iv2(StringReader stringReader) {
        int[] iArr = new int[32];
        this.t = iArr;
        iArr[0] = 6;
        this.v = new String[32];
        this.w = new int[32];
        this.k = stringReader;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    public final String D() throws ok3 {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.m + i2;
                int i4 = this.n;
                char[] cArr = this.l;
                if (i3 < i4) {
                    char c = cArr[i3];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        a();
                    }
                    i = i2;
                } else if (i2 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(cArr, this.m, i2);
                    this.m += i2;
                    if (!d(1)) {
                    }
                } else if (!d(i2 + 1)) {
                    i = i2;
                }
                int i5 = this.m;
                if (sb == null) {
                    string = new String(cArr, i5, i);
                } else {
                    sb.append(cArr, i5, i);
                    string = sb.toString();
                }
                this.m += i;
                return string;
            }
        }
    }

    public final void G(int i) throws ok3 {
        int i2 = this.u;
        if (i2 - 1 >= 255) {
            throw new ok3("Nesting limit 255 reached".concat(m()));
        }
        int[] iArr = this.t;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.t = Arrays.copyOf(iArr, i3);
            this.w = Arrays.copyOf(this.w, i3);
            this.v = (String[]) Arrays.copyOf(this.v, i3);
        }
        int[] iArr2 = this.t;
        int i4 = this.u;
        this.u = i4 + 1;
        iArr2[i4] = i;
    }

    public final void H() {
        char c;
        do {
            if (this.m >= this.n && !d(1)) {
                return;
            }
            int i = this.m;
            int i2 = i + 1;
            this.m = i2;
            c = this.l[i];
            if (c == '\n') {
                this.o++;
                this.p = i2;
                return;
            }
        } while (c != '\r');
    }

    public final void J(String str) throws ok3 {
        throw new ok3(str + m() + "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json");
    }

    public final IllegalStateException L(String str) {
        return new IllegalStateException("Expected " + str + " but was " + gt2.B(peek()) + m() + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(peek() == 9 ? "adapter-not-null-safe" : "unexpected-json-structure"));
    }

    public final void a() throws ok3 {
        if (this.x == 1) {
            return;
        }
        J("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x0185  */
    /* JADX WARN: Code duplicated, block: B:123:0x0196  */
    /* JADX WARN: Code duplicated, block: B:126:0x019c  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ad A[PHI: r1 r10
  0x01ad: PHI (r1v56 int) = (r1v55 int), (r1v72 int) binds: [B:122:0x0194, B:130:0x01a9] A[DONT_GENERATE, DONT_INLINE]
  0x01ad: PHI (r10v6 int) = (r10v5 int), (r10v7 int) binds: [B:122:0x0194, B:130:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:133:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:176:0x0227  */
    /* JADX WARN: Code duplicated, block: B:177:0x0229  */
    /* JADX WARN: Code duplicated, block: B:190:0x024c A[DONT_INVERT, PHI: r8
  0x024c: PHI (r8v20 char) = (r8v19 char), (r8v21 char) binds: [B:175:0x0225, B:181:0x0232] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:191:0x024e  */
    /* JADX WARN: Code duplicated, block: B:204:0x026a  */
    /* JADX WARN: Code duplicated, block: B:206:0x026d  */
    /* JADX WARN: Code duplicated, block: B:209:0x0272 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x027e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:214:0x027f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0289  */
    /* JADX WARN: Code duplicated, block: B:218:0x0291  */
    /* JADX WARN: Code duplicated, block: B:280:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x01a4 A[SYNTHETIC] */
    public final int b() throws IOException {
        int iT;
        int i;
        String str;
        String str2;
        int i2;
        int i3;
        char c;
        int i4;
        int i5;
        boolean z;
        int i6;
        char c2;
        char c3;
        int i7;
        char c4;
        int[] iArr = this.t;
        boolean z2 = true;
        int i8 = this.u - 1;
        int i9 = iArr[i8];
        char[] cArr = this.l;
        if (i9 == 1) {
            iArr[i8] = 2;
        } else if (i9 == 2) {
            int iT2 = t(true);
            if (iT2 != 44) {
                if (iT2 != 59) {
                    if (iT2 == 93) {
                        this.q = 4;
                        return 4;
                    }
                    J("Unterminated array");
                    throw null;
                }
                a();
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i8] = 4;
                if (i9 == 5 && (iT = t(true)) != 44) {
                    if (iT != 59) {
                        if (iT == 125) {
                            this.q = 2;
                            return 2;
                        }
                        J("Unterminated object");
                        throw null;
                    }
                    a();
                }
                int iT3 = t(true);
                if (iT3 == 34) {
                    this.q = 13;
                    return 13;
                }
                if (iT3 == 39) {
                    a();
                    this.q = 12;
                    return 12;
                }
                if (iT3 == 125) {
                    if (i9 != 5) {
                        this.q = 2;
                        return 2;
                    }
                    J("Expected name");
                    throw null;
                }
                a();
                this.m--;
                if (j((char) iT3)) {
                    this.q = 14;
                    return 14;
                }
                J("Expected name");
                throw null;
            }
            if (i9 == 4) {
                iArr[i8] = 5;
                int iT4 = t(true);
                if (iT4 != 58) {
                    if (iT4 != 61) {
                        J("Expected ':'");
                        throw null;
                    }
                    a();
                    if (this.m < this.n || d(1)) {
                        int i10 = this.m;
                        if (cArr[i10] == '>') {
                            this.m = i10 + 1;
                        }
                    }
                }
            } else if (i9 == 6) {
                if (this.x == 1) {
                    t(true);
                    int i11 = this.m;
                    this.m = i11 - 1;
                    if (i11 + 4 <= this.n || d(5)) {
                        int i12 = this.m;
                        if (cArr[i12] == ')' && cArr[i12 + 1] == ']' && cArr[i12 + 2] == '}' && cArr[i12 + 3] == '\'' && cArr[i12 + 4] == '\n') {
                            this.m = i12 + 5;
                        }
                    }
                }
                this.t[this.u - 1] = 7;
            } else if (i9 == 7) {
                if (t(false) == -1) {
                    this.q = 17;
                    return 17;
                }
                a();
                this.m--;
            } else if (i9 == 8) {
                lw.r("JsonReader is closed");
                return 0;
            }
        }
        int iT5 = t(true);
        if (iT5 == 34) {
            this.q = 9;
            return 9;
        }
        if (iT5 == 39) {
            a();
            this.q = 8;
            return 8;
        }
        if (iT5 == 44 || iT5 == 59) {
            i = 1;
        } else {
            if (iT5 == 91) {
                this.q = 3;
                return 3;
            }
            if (iT5 != 93) {
                if (iT5 == 123) {
                    this.q = 1;
                    return 1;
                }
                int i13 = this.m - 1;
                this.m = i13;
                char c5 = cArr[i13];
                if (c5 == 't' || c5 == 'T') {
                    str = "true";
                    str2 = "TRUE";
                    i2 = 5;
                } else {
                    if (c5 != 'f' && c5 != 'F') {
                        if (c5 != 'n' && c5 != 'N') {
                            i3 = 0;
                            break;
                        }
                        str = "null";
                        str2 = "NULL";
                        i2 = 7;
                        if (i3 != 0) {
                            return i3;
                        }
                        i4 = this.m;
                        i5 = this.n;
                        z = true;
                        i6 = 0;
                        long j = 0;
                        boolean z3 = false;
                        c2 = 0;
                        while (true) {
                            if (i4 + i6 != i5) {
                                c3 = cArr[i4 + i6];
                                if (c3 != '+') {
                                    if (c3 != 'E' || c3 == 'e') {
                                        if (c2 != 2 || c2 == 4) {
                                            c2 = 5;
                                            i6++;
                                            z2 = true;
                                        }
                                    } else if (c3 == '-') {
                                        if (c2 == 0) {
                                            z3 = true;
                                            c2 = 1;
                                        } else {
                                            if (c2 != 5) {
                                            }
                                            c2 = 6;
                                        }
                                        i6++;
                                        z2 = true;
                                    } else if (c3 != '.') {
                                        if (c3 >= '0' && c3 <= '9') {
                                            if (c2 == z2 || c2 == 0) {
                                                j = -(c3 - '0');
                                                c2 = 2;
                                            } else if (c2 != 2) {
                                                long j2 = j;
                                                if (c2 == 3) {
                                                    j = j2;
                                                    c2 = 4;
                                                } else if (c2 == 5 || c2 == 6) {
                                                    j = j2;
                                                    c2 = 7;
                                                } else {
                                                    j = j2;
                                                }
                                            } else if (j != 0) {
                                                long j3 = j;
                                                long j4 = (10 * j) - ((long) (c3 - '0'));
                                                z &= j3 > -922337203685477580L || (j3 == -922337203685477580L && j4 < j3);
                                                j = j4;
                                            }
                                            i6++;
                                            z2 = true;
                                        } else if (!j(c3)) {
                                            c4 = 2;
                                            if (c2 != 2) {
                                                if (c2 != c4 || c2 == 4 || c2 == 7) {
                                                    this.s = i6;
                                                    i7 = 16;
                                                    this.q = 16;
                                                }
                                            } else if (z || ((j == Long.MIN_VALUE && !z3) || (j == 0 && z3))) {
                                                c4 = 2;
                                                if (c2 != c4) {
                                                }
                                                this.s = i6;
                                                i7 = 16;
                                                this.q = 16;
                                            } else {
                                                long j5 = j;
                                                if (!z3) {
                                                    j5 = -j5;
                                                }
                                                this.r = j5;
                                                this.m += i6;
                                                i7 = 15;
                                                this.q = 15;
                                            }
                                        }
                                    } else if (c2 == 2) {
                                        c2 = 3;
                                        i6++;
                                        z2 = true;
                                    }
                                    if (i7 != 0) {
                                        return i7;
                                    }
                                    if (j(cArr[this.m])) {
                                        J("Expected value");
                                        throw null;
                                    }
                                    a();
                                    this.q = 10;
                                    return 10;
                                }
                                if (c2 != 5) {
                                }
                                c2 = 6;
                                i6++;
                                z2 = true;
                            } else if (i6 != cArr.length) {
                                if (!d(i6 + 1)) {
                                    i4 = this.m;
                                    i5 = this.n;
                                    c3 = cArr[i4 + i6];
                                    if (c3 != '+') {
                                        if (c3 != 'E') {
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i6++;
                                            z2 = true;
                                        } else {
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i6++;
                                            z2 = true;
                                        }
                                        if (i7 != 0) {
                                            return i7;
                                        }
                                        if (j(cArr[this.m])) {
                                            J("Expected value");
                                            throw null;
                                        }
                                        a();
                                        this.q = 10;
                                        return 10;
                                    }
                                    if (c2 != 5) {
                                    }
                                    c2 = 6;
                                    i6++;
                                    z2 = true;
                                }
                                c4 = 2;
                                if (c2 != 2) {
                                    if (c2 != c4) {
                                    }
                                    this.s = i6;
                                    i7 = 16;
                                    this.q = 16;
                                } else {
                                    if (z) {
                                    }
                                    c4 = 2;
                                    if (c2 != c4) {
                                    }
                                    this.s = i6;
                                    i7 = 16;
                                    this.q = 16;
                                }
                                if (i7 != 0) {
                                    return i7;
                                }
                                if (j(cArr[this.m])) {
                                    J("Expected value");
                                    throw null;
                                }
                                a();
                                this.q = 10;
                                return 10;
                            }
                            i7 = 0;
                            if (i7 != 0) {
                                return i7;
                            }
                            if (j(cArr[this.m])) {
                                J("Expected value");
                                throw null;
                            }
                            a();
                            this.q = 10;
                            return 10;
                        }
                    }
                    str = "false";
                    str2 = "FALSE";
                    i2 = 6;
                }
                boolean z4 = this.x != 3;
                int length = str.length();
                int i14 = 0;
                while (true) {
                    int i15 = this.m;
                    int i16 = this.n;
                    if (i14 >= length) {
                        if ((i15 + length >= i16 && !d(length + 1)) || !j(cArr[this.m + length])) {
                            this.m += length;
                            this.q = i2;
                            i3 = i2;
                            break;
                        }
                        break;
                    }
                    if ((i15 + i14 < i16 || d(i14 + 1)) && ((c = cArr[this.m + i14]) == str.charAt(i14) || (z4 && c == str2.charAt(i14)))) {
                        i14++;
                    }
                    i3 = 0;
                    break;
                }
                if (i3 != 0) {
                    return i3;
                }
                i4 = this.m;
                i5 = this.n;
                z = true;
                i6 = 0;
                long j6 = 0;
                boolean z5 = false;
                c2 = 0;
                while (true) {
                    if (i4 + i6 != i5) {
                        c3 = cArr[i4 + i6];
                        if (c3 != '+') {
                            if (c3 != 'E') {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i6++;
                                z2 = true;
                            } else {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i6++;
                                z2 = true;
                            }
                            if (i7 != 0) {
                                return i7;
                            }
                            if (j(cArr[this.m])) {
                                J("Expected value");
                                throw null;
                            }
                            a();
                            this.q = 10;
                            return 10;
                        }
                        if (c2 != 5) {
                        }
                        c2 = 6;
                        i6++;
                        z2 = true;
                    } else if (i6 != cArr.length) {
                        if (!d(i6 + 1)) {
                            i4 = this.m;
                            i5 = this.n;
                            c3 = cArr[i4 + i6];
                            if (c3 != '+') {
                                if (c3 != 'E') {
                                    if (c2 != 2) {
                                    }
                                    c2 = 5;
                                    i6++;
                                    z2 = true;
                                } else {
                                    if (c2 != 2) {
                                    }
                                    c2 = 5;
                                    i6++;
                                    z2 = true;
                                }
                                if (i7 != 0) {
                                    return i7;
                                }
                                if (j(cArr[this.m])) {
                                    J("Expected value");
                                    throw null;
                                }
                                a();
                                this.q = 10;
                                return 10;
                            }
                            if (c2 != 5) {
                            }
                            c2 = 6;
                            i6++;
                            z2 = true;
                        }
                        c4 = 2;
                        if (c2 != 2) {
                            if (c2 != c4) {
                            }
                            this.s = i6;
                            i7 = 16;
                            this.q = 16;
                        } else {
                            if (z) {
                            }
                            c4 = 2;
                            if (c2 != c4) {
                            }
                            this.s = i6;
                            i7 = 16;
                            this.q = 16;
                        }
                        if (i7 != 0) {
                            return i7;
                        }
                        if (j(cArr[this.m])) {
                            J("Expected value");
                            throw null;
                        }
                        a();
                        this.q = 10;
                        return 10;
                    }
                    i7 = 0;
                    if (i7 != 0) {
                        return i7;
                    }
                    if (j(cArr[this.m])) {
                        J("Expected value");
                        throw null;
                    }
                    a();
                    this.q = 10;
                    return 10;
                }
            }
            i = 1;
            if (i9 == 1) {
                this.q = 4;
                return 4;
            }
        }
        if (i9 != i && i9 != 2) {
            J("Unexpected value");
            throw null;
        }
        a();
        this.m -= i;
        this.q = 7;
        return 7;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.q = 0;
        this.t[0] = 8;
        this.u = 1;
        this.k.close();
    }

    public final boolean d(int i) throws IOException {
        int i2;
        int i3;
        int i4 = this.p;
        int i5 = this.m;
        this.p = i4 - i5;
        int i6 = this.n;
        char[] cArr = this.l;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.n = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.n = 0;
        }
        this.m = 0;
        do {
            int i8 = this.n;
            int i9 = this.k.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.n + i9;
            this.n = i2;
            if (this.o == 0 && (i3 = this.p) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.m++;
                this.p = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public final boolean j(char c) throws ok3 {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        a();
        return false;
    }

    public final String m() {
        StringBuilder sbQ = ps4.q(" at line ", this.o + 1, " column ", (this.m - this.p) + 1, " path ");
        StringBuilder sb = new StringBuilder("$");
        for (int i = 0; i < this.u; i++) {
            int i2 = this.t[i];
            switch (i2) {
                case 1:
                case 2:
                    int i3 = this.w[i];
                    sb.append('[');
                    sb.append(i3);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    sb.append('.');
                    String str = this.v[i];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    break;
                default:
                    throw new AssertionError(ps4.h(i2, "Unknown scope value: "));
            }
        }
        sbQ.append(sb.toString());
        return sbQ.toString();
    }

    public final int peek() throws IOException {
        int iB = this.q;
        if (iB == 0) {
            iB = b();
        }
        switch (iB) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return 8;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return 9;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
                return 6;
            case lo8.c /* 12 */:
            case 13:
            case 14:
                return 5;
            case xb8.e /* 15 */:
            case 16:
                return 7;
            case 17:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final int t(boolean z) throws IOException {
        int i = this.m;
        int i2 = this.n;
        while (true) {
            if (i == i2) {
                this.m = i;
                if (!d(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(m()));
                    }
                    return -1;
                }
                i = this.m;
                i2 = this.n;
            }
            int i3 = i + 1;
            char[] cArr = this.l;
            char c = cArr[i];
            if (c == '\n') {
                this.o++;
                this.p = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.m = i3;
                    if (i3 == i2) {
                        this.m = i;
                        boolean zD = d(2);
                        this.m++;
                        if (!zD) {
                        }
                        return c;
                    }
                    a();
                    int i4 = this.m;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.m = i4 + 1;
                        while (true) {
                            if (this.m + 2 > this.n && !d(2)) {
                                J("Unterminated comment");
                                throw null;
                            }
                            int i5 = this.m;
                            if (cArr[i5] != '\n') {
                                int i6 = 0;
                                while (true) {
                                    int i7 = this.m;
                                    if (i6 >= 2) {
                                        i = i7 + 2;
                                        i2 = this.n;
                                        break;
                                    }
                                    if (cArr[i7 + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                this.o++;
                                this.p = i5 + 1;
                            }
                            this.m++;
                        }
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.m = i4 + 1;
                        H();
                        i = this.m;
                        i2 = this.n;
                    }
                } else {
                    if (c != '#') {
                        this.m = i3;
                        return c;
                    }
                    this.m = i3;
                    a();
                    H();
                    i = this.m;
                    i2 = this.n;
                }
            }
            i = i3;
        }
    }

    public final String toString() {
        return iv2.class.getSimpleName().concat(m());
    }

    public final String w(char c) throws ok3 {
        int i;
        char[] cArr;
        int i2;
        StringBuilder sb = null;
        do {
            int i3 = this.m;
            int i4 = this.n;
            while (true) {
                int i5 = i4;
                i = i3;
                while (true) {
                    cArr = this.l;
                    if (i3 < i5) {
                        int i6 = i3 + 1;
                        char c2 = cArr[i3];
                        if (this.x == 3 && c2 < ' ') {
                            J("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                            throw null;
                        }
                        if (c2 == c) {
                            this.m = i6;
                            int i7 = (i6 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i7);
                            }
                            sb.append(cArr, i, i7);
                            return sb.toString();
                        }
                        char c3 = '\n';
                        if (c2 == '\\') {
                            this.m = i6;
                            int i8 = i6 - i;
                            int i9 = i8 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i8 * 2, 16));
                            }
                            sb.append(cArr, i, i9);
                            if (this.m == this.n && !d(1)) {
                                J("Unterminated escape sequence");
                                throw null;
                            }
                            int i10 = this.m;
                            int i11 = i10 + 1;
                            this.m = i11;
                            char c4 = cArr[i10];
                            if (c4 != '\n') {
                                if (c4 == '\"') {
                                    c3 = c4;
                                } else {
                                    if (c4 != '\'') {
                                        if (c4 != '/' && c4 != '\\') {
                                            if (c4 == 'b') {
                                                c3 = '\b';
                                            } else if (c4 == 'f') {
                                                c3 = '\f';
                                            } else if (c4 == 'n') {
                                                continue;
                                            } else if (c4 == 'r') {
                                                c3 = '\r';
                                            } else if (c4 == 't') {
                                                c3 = '\t';
                                            } else {
                                                if (c4 != 'u') {
                                                    J("Invalid escape sequence");
                                                    throw null;
                                                }
                                                if (i10 + 5 > this.n && !d(4)) {
                                                    J("Unterminated escape sequence");
                                                    throw null;
                                                }
                                                int i12 = this.m;
                                                int i13 = i12 + 4;
                                                int i14 = 0;
                                                while (i12 < i13) {
                                                    char c5 = cArr[i12];
                                                    int i15 = i14 << 4;
                                                    if (c5 >= '0' && c5 <= '9') {
                                                        i2 = c5 - '0';
                                                    } else if (c5 >= 'a' && c5 <= 'f') {
                                                        i2 = c5 - 'W';
                                                    } else {
                                                        if (c5 < 'A' || c5 > 'F') {
                                                            J("Malformed Unicode escape \\u".concat(new String(cArr, this.m, 4)));
                                                            throw null;
                                                        }
                                                        i2 = c5 - '7';
                                                    }
                                                    i14 = i2 + i15;
                                                    i12++;
                                                }
                                                this.m += 4;
                                                c3 = (char) i14;
                                            }
                                        }
                                    }
                                    c3 = c4;
                                }
                                sb.append(c3);
                                i3 = this.m;
                                i4 = this.n;
                            } else {
                                if (this.x == 3) {
                                    J("Cannot escape a newline character in strict mode");
                                    throw null;
                                }
                                this.o++;
                                this.p = i11;
                            }
                            if (this.x == 3) {
                                J("Invalid escaped character \"'\" in strict mode");
                                throw null;
                            }
                            c3 = c4;
                            sb.append(c3);
                            i3 = this.m;
                            i4 = this.n;
                        } else {
                            if (c2 == '\n') {
                                this.o++;
                                this.p = i6;
                            }
                            i3 = i6;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i3 - i) * 2, 16));
            }
            sb.append(cArr, i, i3 - i);
            this.m = i3;
        } while (d(1));
        J("Unterminated string");
        throw null;
    }

    public final String x() throws IOException {
        String str;
        int iB = this.q;
        if (iB == 0) {
            iB = b();
        }
        if (iB == 10) {
            str = D();
        } else if (iB == 8) {
            str = w('\'');
        } else if (iB == 9) {
            str = w('\"');
        } else if (iB == 11) {
            str = null;
        } else if (iB == 15) {
            str = Long.toString(this.r);
        } else {
            if (iB != 16) {
                throw L("a string");
            }
            str = new String(this.l, this.m, this.s);
            this.m += this.s;
        }
        this.q = 0;
        int[] iArr = this.w;
        int i = this.u - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }
}
