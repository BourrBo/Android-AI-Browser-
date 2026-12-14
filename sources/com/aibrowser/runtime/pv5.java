package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pv5 implements Iterable, az2 {
    public static final pv5 o = new pv5(0, 0, 0, null);
    public final long k;
    public final long l;
    public final long m;
    public final long[] n;

    public pv5(long j, long j2, long j3, long[] jArr) {
        this.k = j;
        this.l = j2;
        this.m = j3;
        this.n = jArr;
    }

    public final pv5 a(pv5 pv5Var) {
        long[] jArr;
        pv5 pv5VarB = this;
        pv5 pv5Var2 = o;
        if (pv5Var == pv5Var2) {
            return pv5VarB;
        }
        if (pv5VarB == pv5Var2) {
            return pv5Var2;
        }
        long j = pv5Var.m;
        long j2 = pv5Var.m;
        long[] jArr2 = pv5Var.n;
        long j3 = pv5Var.l;
        long j4 = pv5Var.k;
        long j5 = pv5VarB.m;
        if (j == j5 && jArr2 == (jArr = pv5VarB.n)) {
            return new pv5(pv5VarB.k & (~j4), pv5VarB.l & (~j3), j5, jArr);
        }
        if (jArr2 != null) {
            for (long j6 : jArr2) {
                pv5VarB = pv5VarB.b(j6);
            }
        }
        if (j3 != 0) {
            for (int i = 0; i < 64; i++) {
                if (((1 << i) & j3) != 0) {
                    pv5VarB = pv5VarB.b(((long) i) + j2);
                }
            }
        }
        if (j4 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j4) != 0) {
                    pv5VarB = pv5VarB.b(((long) i2) + j2 + 64);
                }
            }
        }
        return pv5VarB;
    }

    public final pv5 b(long j) {
        long[] jArr;
        int iJ;
        long[] jArr2;
        long j2 = j - this.m;
        if (qp2.B(j2, 0L) >= 0 && qp2.B(j2, 64L) < 0) {
            long j3 = 1 << ((int) j2);
            long j4 = this.l;
            if ((j4 & j3) != 0) {
                return new pv5(this.k, j4 & (~j3), this.m, this.n);
            }
        } else if (qp2.B(j2, 64L) >= 0 && qp2.B(j2, 128L) < 0) {
            long j5 = 1 << (((int) j2) - 64);
            long j6 = this.k;
            if ((j6 & j5) != 0) {
                return new pv5(j6 & (~j5), this.l, this.m, this.n);
            }
        } else if (qp2.B(j2, 0L) < 0 && (jArr = this.n) != null && (iJ = ao2.j(jArr, j)) >= 0) {
            int length = jArr.length;
            int i = length - 1;
            if (i == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i];
                if (iJ > 0) {
                    ix.x0(jArr, jArr3, 0, 0, iJ);
                }
                if (iJ < i) {
                    ix.x0(jArr, jArr3, iJ, iJ + 1, length);
                }
                jArr2 = jArr3;
            }
            return new pv5(this.k, this.l, this.m, jArr2);
        }
        return this;
    }

    public final boolean c(long j) {
        long[] jArr;
        long j2 = j - this.m;
        if (qp2.B(j2, 0L) >= 0 && qp2.B(j2, 64L) < 0) {
            return ((1 << ((int) j2)) & this.l) != 0;
        }
        if (qp2.B(j2, 64L) < 0 || qp2.B(j2, 128L) >= 0) {
            return qp2.B(j2, 0L) <= 0 && (jArr = this.n) != null && ao2.j(jArr, j) >= 0;
        }
        return ((1 << (((int) j2) + (-64))) & this.k) != 0;
    }

    public final pv5 e(pv5 pv5Var) {
        pv5 pv5VarF;
        long[] jArr;
        pv5 pv5VarF2 = this;
        pv5 pv5Var2 = o;
        if (pv5Var == pv5Var2) {
            return pv5VarF2;
        }
        if (pv5VarF2 == pv5Var2) {
            return pv5Var;
        }
        long j = pv5Var.m;
        long j2 = pv5Var.m;
        long[] jArr2 = pv5Var.n;
        long j3 = pv5Var.l;
        long j4 = pv5Var.k;
        long j5 = pv5VarF2.m;
        long j6 = pv5VarF2.l;
        long j7 = pv5VarF2.k;
        if (j == j5 && jArr2 == (jArr = pv5VarF2.n)) {
            return new pv5(j7 | j4, j6 | j3, j5, jArr);
        }
        int i = 0;
        long[] jArr3 = pv5VarF2.n;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j8 : jArr2) {
                    pv5VarF2 = pv5VarF2.f(j8);
                }
            }
            if (j3 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j3) != 0) {
                        pv5VarF2 = pv5VarF2.f(((long) i2) + j2);
                    }
                }
            }
            if (j4 != 0) {
                while (i < 64) {
                    if (((1 << i) & j4) != 0) {
                        pv5VarF2 = pv5VarF2.f(((long) i) + j2 + 64);
                    }
                    i++;
                }
            }
            return pv5VarF2;
        }
        if (jArr3 != null) {
            pv5VarF = pv5Var;
            for (long j9 : jArr3) {
                pv5VarF = pv5VarF.f(j9);
            }
        } else {
            pv5VarF = pv5Var;
        }
        long j10 = pv5VarF2.m;
        if (j6 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j6) != 0) {
                    pv5VarF = pv5VarF.f(((long) i3) + j10);
                }
            }
        }
        if (j7 != 0) {
            while (i < 64) {
                if (((1 << i) & j7) != 0) {
                    pv5VarF = pv5VarF.f(((long) i) + j10 + 64);
                }
                i++;
            }
        }
        return pv5VarF;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00fa  */
    public final pv5 f(long j) {
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        long j4 = this.m;
        long j5 = j - j4;
        long j6 = 0;
        int iB = qp2.B(j5, 0L);
        long j7 = this.l;
        if (iB < 0 || qp2.B(j5, 64L) >= 0) {
            int iB2 = qp2.B(j5, 64L);
            long j8 = this.k;
            int i2 = 64;
            if (iB2 < 0 || qp2.B(j5, 128L) >= 0) {
                int iB3 = qp2.B(j5, 128L);
                long[] jArr3 = this.n;
                if (iB3 < 0) {
                    if (jArr3 == null) {
                        return new pv5(this.k, this.l, this.m, new long[]{j});
                    }
                    int iJ = ao2.j(jArr3, j);
                    if (iJ < 0) {
                        int i3 = -(iJ + 1);
                        int length = jArr3.length;
                        long[] jArr4 = new long[length + 1];
                        ix.x0(jArr3, jArr4, 0, 0, i3);
                        ix.x0(jArr3, jArr4, i3 + 1, i3, length);
                        jArr4[i3] = j;
                        return new pv5(this.k, this.l, this.m, jArr4);
                    }
                } else if (!c(j)) {
                    long j9 = ((j + 1) / 64) * 64;
                    if (qp2.B(j9, 0L) < 0) {
                        j9 = 9223372036854775680L;
                    }
                    long j10 = j8;
                    nv5 nv5Var = null;
                    while (true) {
                        if (qp2.B(j4, j9) >= 0) {
                            j2 = j4;
                            j3 = j7;
                            break;
                        }
                        if (j7 != j6) {
                            if (nv5Var == null) {
                                nv5Var = new nv5(jArr3);
                            }
                            int i4 = 0;
                            i = i2;
                            while (i4 < i) {
                                if ((j7 & (1 << i4)) != j6) {
                                    ((kt3) nv5Var.l).a(((long) i4) + j4);
                                }
                                i4++;
                                j6 = j6;
                            }
                        } else {
                            i = i2;
                        }
                        long j11 = j6;
                        if (j10 == j11) {
                            j2 = j9;
                            j3 = j11;
                            break;
                        }
                        j4 += 64;
                        j6 = j11;
                        j7 = j10;
                        i2 = i;
                        j10 = j6;
                    }
                    if (nv5Var == null) {
                        jArr = jArr3;
                    } else {
                        kt3 kt3Var = (kt3) nv5Var.l;
                        int i5 = kt3Var.b;
                        if (i5 == 0) {
                            jArr2 = null;
                        } else {
                            long[] jArr5 = new long[i5];
                            long[] jArr6 = kt3Var.a;
                            for (int i6 = 0; i6 < i5; i6++) {
                                jArr5[i6] = jArr6[i6];
                            }
                            jArr2 = jArr5;
                        }
                        if (jArr2 == null) {
                            jArr = jArr3;
                        } else {
                            jArr = jArr2;
                        }
                    }
                    return new pv5(j10, j3, j2, jArr).f(j);
                }
            } else {
                long j12 = 1 << (((int) j5) - 64);
                if ((j8 & j12) == 0) {
                    return new pv5(j8 | j12, this.l, this.m, this.n);
                }
            }
        } else {
            long j13 = 1 << ((int) j5);
            if ((j7 & j13) == 0) {
                return new pv5(this.k, j7 | j13, this.m, this.n);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new lx(new ov5(this, null), (byte) 2).iterator();
    }

    public final String toString() {
        String string = super.toString();
        ArrayList arrayList = new ArrayList(js0.p0(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) obj.toString());
            }
        }
        sb.append((CharSequence) "");
        return string + " [" + sb.toString() + "]";
    }
}
