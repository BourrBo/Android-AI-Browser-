package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class un1 implements Comparable {
    public static final zs8 l = new zs8((byte) 21);
    public static final long m = mg8.b(4611686018427387903L);
    public static final long n = mg8.b(-4611686018427387903L);
    public static final long o = 9223372036854759646L;
    public final long k;

    public static final long a(long j, long j2) {
        long j3 = j2 / 1000000;
        long jA = mg8.a(j, j3);
        if (-4611686018426L > jA || jA >= 4611686018427L) {
            return mg8.b(jA);
        }
        long j4 = ((jA * 1000000) + (j2 - (j3 * 1000000))) << 1;
        int i = wn1.a;
        return j4;
    }

    public static final void b(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strU0 = j06.u0(i3, String.valueOf(i2));
            int i4 = -1;
            int length = strU0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strU0.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strU0, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strU0, 0, i6);
            }
        }
        sb.append(str);
    }

    public static int c(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return qp2.B(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    public static final long d(long j) {
        return ((((int) j) & 1) != 1 || f(j)) ? i(j, yn1.MILLISECONDS) : j >> 1;
    }

    public static final int e(long j) {
        if (f(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * 1000000 : (j >> 1) % 1000000000);
    }

    public static final boolean f(long j) {
        return j == m || j == n;
    }

    public static final boolean g(long j) {
        return j > 0;
    }

    public static final long h(long j, long j2) {
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? a(j >> 1, j2 >> 1) : a(j2 >> 1, j >> 1);
        }
        if (i == 0) {
            long j3 = (j >> 1) + (j2 >> 1);
            if (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) {
                return mg8.b(j3 / 1000000);
            }
            long j4 = j3 << 1;
            int i2 = wn1.a;
            return j4;
        }
        long jA = mg8.a(j >> 1, j2 >> 1);
        if (jA == 9223372036854759646L) {
            lw.n("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (jA == 4611686018427387903L || jA == -4611686018427387903L) {
            return mg8.b(jA);
        }
        if (-4611686018426L > jA || jA >= 4611686018427L) {
            return mg8.b(et2.p(jA, -4611686018427387903L, 4611686018427387903L));
        }
        long j5 = (jA * 1000000) << 1;
        int i3 = wn1.a;
        return j5;
    }

    public static final long i(long j, yn1 yn1Var) {
        if (j == m) {
            return Long.MAX_VALUE;
        }
        if (j == n) {
            return Long.MIN_VALUE;
        }
        return yn1Var.k.convert(j >> 1, ((((int) j) & 1) == 0 ? yn1.NANOSECONDS : yn1.MILLISECONDS).k);
    }

    public static final long j(long j) {
        long j2 = ((-(j >> 1)) << 1) + ((long) (((int) j) & 1));
        int i = wn1.a;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.k, ((un1) obj).k);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof un1) {
            return this.k == ((un1) obj).k;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.k);
    }

    public final String toString() {
        long j = this.k;
        if (j == 0) {
            return "0s";
        }
        if (j == m) {
            return "Infinity";
        }
        if (j == n) {
            return "-Infinity";
        }
        int i = 0;
        boolean z = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (j < 0) {
            j = j(j);
        }
        long jI = i(j, yn1.DAYS);
        int i2 = f(j) ? 0 : (int) (i(j, yn1.HOURS) % 24);
        int i3 = f(j) ? 0 : (int) (i(j, yn1.MINUTES) % 60);
        int i4 = f(j) ? 0 : (int) (i(j, yn1.SECONDS) % 60);
        int iE = e(j);
        boolean z2 = jI != 0;
        boolean z3 = i2 != 0;
        boolean z4 = i3 != 0;
        boolean z5 = (i4 == 0 && iE == 0) ? false : true;
        if (z2) {
            sb.append(jI);
            sb.append('d');
            i = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i5 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(i2);
            sb.append('h');
            i = i5;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i6 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(i3);
            sb.append('m');
            i = i6;
        }
        if (z5) {
            int i7 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (i4 != 0 || z2 || z3 || z4) {
                b(sb, i4, iE, 9, "s", false);
            } else if (iE >= 1000000) {
                b(sb, iE / 1000000, iE % 1000000, 6, "ms", false);
            } else if (iE >= 1000) {
                b(sb, iE / 1000, iE % 1000, 3, "us", false);
            } else {
                sb.append(iE);
                sb.append("ns");
            }
            i = i7;
        }
        if (z && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }
}
