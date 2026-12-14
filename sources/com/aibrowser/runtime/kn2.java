package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kn2 implements zz2 {
    public static final kn2 a = new kn2();
    public static final kt4 b = new kt4("com.aibrowser.runtime.en2", ht4.b);

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        en2 en2Var = (en2) obj;
        en2Var.getClass();
        heVar.S(en2Var.toString());
    }

    /* JADX WARN: Code duplicated, block: B:196:0x045d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0473  */
    /* JADX WARN: Instruction removed from duplicated block: B:197:0x0473, please report this as an issue */
    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        int i;
        int i2;
        int i3;
        jn2 jn2VarD;
        int i4;
        int i5;
        char cCharAt;
        char cCharAt2;
        en2 en2Var = en2.m;
        String strM = t91Var.m();
        strM.getClass();
        if (strM.length() == 0) {
            jn2VarD = new hc2("An empty string is not a valid Instant", strM);
        } else {
            char cCharAt3 = strM.charAt(0);
            if (cCharAt3 == '+' || cCharAt3 == '-') {
                i = 1;
            } else {
                i = 0;
                cCharAt3 = ' ';
            }
            int iCharAt = 0;
            int i6 = i;
            while (i6 < strM.length() && '0' <= (cCharAt2 = strM.charAt(i6)) && cCharAt2 < ':') {
                iCharAt = (iCharAt * 10) + (strM.charAt(i6) - '0');
                i6++;
            }
            int i7 = i6 - i;
            if (i7 > 10) {
                jn2VarD = dn7.d(strM, "Expected at most 10 digits for the year number, got " + i7 + " digits");
            } else if (i7 == 10 && strM.charAt(i) >= '2') {
                jn2VarD = dn7.d(strM, "Expected at most 9 digits for the year number or year 1000000000, got " + i7 + " digits");
            } else if (i7 < 4) {
                jn2VarD = dn7.d(strM, "The year number must be padded to 4 digits, got " + i7 + " digits");
            } else if (cCharAt3 == '+' && i7 == 4) {
                jn2VarD = dn7.d(strM, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
            } else if (cCharAt3 != ' ' || i7 == 4) {
                if (cCharAt3 == '-') {
                    iCharAt = -iCharAt;
                }
                int i8 = i6 + 16;
                if (strM.length() < i8) {
                    jn2VarD = dn7.d(strM, "The input string is too short");
                } else {
                    hc2 hc2VarC = dn7.c(strM, "'-'", i6, new vm0((byte) 27));
                    if (hc2VarC == null && (hc2VarC = dn7.c(strM, "'-'", i6 + 3, new vm0((byte) 28))) == null && (hc2VarC = dn7.c(strM, "'T' or 't'", i6 + 6, new vm0((byte) 29))) == null && (hc2VarC = dn7.c(strM, "':'", i6 + 9, new hn2((byte) 0))) == null && (hc2VarC = dn7.c(strM, "':'", i6 + 12, new hn2((byte) 1))) == null) {
                        for (int i9 = 0; i9 < 10; i9++) {
                            jn2VarD = dn7.c(strM, "an ASCII digit", dn7.b[i9] + i6, new hn2((byte) 2));
                            if (jn2VarD == null) {
                            }
                        }
                        int iE = dn7.e(i6 + 1, strM);
                        int iE2 = dn7.e(i6 + 4, strM);
                        int iE3 = dn7.e(i6 + 7, strM);
                        int iE4 = dn7.e(i6 + 10, strM);
                        int iE5 = dn7.e(i6 + 13, strM);
                        int i10 = i6 + 15;
                        if (strM.charAt(i10) == '.') {
                            i10 = i8;
                            int iCharAt2 = 0;
                            while (i10 < strM.length() && '0' <= (cCharAt = strM.charAt(i10)) && cCharAt < ':') {
                                iCharAt2 = (iCharAt2 * 10) + (strM.charAt(i10) - '0');
                                i10++;
                            }
                            int i11 = i10 - i8;
                            if (1 > i11 || i11 >= 10) {
                                jn2VarD = dn7.d(strM, "1..9 digits are supported for the fraction of the second, got " + i11 + " digits");
                            } else {
                                i2 = iCharAt2 * dn7.a[9 - i11];
                            }
                        } else {
                            i2 = 0;
                        }
                        if (i10 >= strM.length()) {
                            jn2VarD = dn7.d(strM, "The UTC offset at the end of the string is missing");
                        } else {
                            char cCharAt4 = strM.charAt(i10);
                            if (cCharAt4 == '+' || cCharAt4 == '-') {
                                int length = strM.length() - i10;
                                if (length > 9) {
                                    jn2VarD = dn7.d(strM, "The UTC offset string \"" + dn7.f(16, strM.subSequence(i10, strM.length()).toString()) + "\" is too long");
                                } else if (length % 3 != 0) {
                                    jn2VarD = dn7.d(strM, "Invalid UTC offset string \"" + strM.subSequence(i10, strM.length()).toString() + '\"');
                                } else {
                                    for (int i12 = 0; i12 < 2 && (i5 = dn7.c[i12] + i10) < strM.length(); i12++) {
                                        if (strM.charAt(i5) != ':') {
                                            StringBuilder sbP = ps4.p("Expected ':' at index ", i5, ", got '");
                                            sbP.append(strM.charAt(i5));
                                            sbP.append('\'');
                                            jn2VarD = dn7.d(strM, sbP.toString());
                                        }
                                    }
                                    int i13 = 0;
                                    while (i13 < 6 && (i4 = dn7.d[i13] + i10) < strM.length()) {
                                        char cCharAt5 = strM.charAt(i4);
                                        int i14 = i13;
                                        if ('0' > cCharAt5 || cCharAt5 >= ':') {
                                            StringBuilder sbP2 = ps4.p("Expected an ASCII digit at index ", i4, ", got '");
                                            sbP2.append(strM.charAt(i4));
                                            sbP2.append('\'');
                                            jn2VarD = dn7.d(strM, sbP2.toString());
                                        } else {
                                            i13 = i14 + 1;
                                        }
                                    }
                                    int iE6 = dn7.e(i10 + 1, strM);
                                    int iE7 = length > 3 ? dn7.e(i10 + 4, strM) : 0;
                                    int iE8 = length > 6 ? dn7.e(i10 + 7, strM) : 0;
                                    if (iE7 > 59) {
                                        jn2VarD = dn7.d(strM, "Expected offset-minute-of-hour in 0..59, got " + iE7);
                                    } else if (iE8 > 59) {
                                        jn2VarD = dn7.d(strM, "Expected offset-second-of-minute in 0..59, got " + iE8);
                                    } else if (iE6 <= 17 || (iE6 == 18 && iE7 == 0 && iE8 == 0)) {
                                        i3 = ((iE7 * 60) + (iE6 * 3600) + iE8) * (cCharAt4 == '-' ? -1 : 1);
                                        if (1 <= iE || iE >= 13) {
                                            jn2VarD = dn7.d(strM, "Expected a month number in 1..12, got " + iE);
                                        } else if (1 > iE2) {
                                            StringBuilder sbQ = ps4.q("Expected a valid day-of-month for month ", iE, " of year ", iCharAt, ", got ");
                                            sbQ.append(iE2);
                                            jn2VarD = dn7.d(strM, sbQ.toString());
                                        } else {
                                            int i15 = iCharAt & 3;
                                            if (iE2 > (iE != 2 ? (iE == 4 || iE == 6 || iE == 9 || iE == 11) ? 30 : 31 : i15 == 0 && (iCharAt % 100 != 0 || iCharAt % 400 == 0) ? 29 : 28)) {
                                                StringBuilder sbQ2 = ps4.q("Expected a valid day-of-month for month ", iE, " of year ", iCharAt, ", got ");
                                                sbQ2.append(iE2);
                                                jn2VarD = dn7.d(strM, sbQ2.toString());
                                            } else if (iE3 > 23) {
                                                jn2VarD = dn7.d(strM, "Expected hour in 0..23, got " + iE3);
                                            } else if (iE4 > 59) {
                                                jn2VarD = dn7.d(strM, "Expected minute-of-hour in 0..59, got " + iE4);
                                            } else if (iE5 > 59) {
                                                jn2VarD = dn7.d(strM, "Expected second-of-minute in 0..59, got " + iE5);
                                            } else {
                                                long j = iCharAt;
                                                long j2 = 365 * j;
                                                long j3 = (j >= 0 ? ((j + 399) / 400) + (((j + 3) / 4) - ((j + 99) / 100)) + j2 : j2 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + ((long) (((iE * 367) - 362) / 12)) + ((long) (iE2 - 1));
                                                if (iE > 2) {
                                                    j3 = (i15 != 0 || (iCharAt % 100 == 0 && iCharAt % 400 != 0)) ? j3 - 2 : (-1) + j3;
                                                }
                                                jn2VarD = new in2((((j3 - 719528) * 86400) + ((long) (((iE4 * 60) + (iE3 * 3600)) + iE5))) - ((long) i3), i2);
                                            }
                                        }
                                    } else {
                                        jn2VarD = dn7.d(strM, "Expected an offset in -18:00..+18:00, got " + strM.subSequence(i10, strM.length()).toString());
                                    }
                                }
                            } else if (cCharAt4 == 'Z' || cCharAt4 == 'z') {
                                int i16 = i10 + 1;
                                if (strM.length() == i16) {
                                    i3 = 0;
                                    if (1 <= iE) {
                                        jn2VarD = dn7.d(strM, "Expected a month number in 1..12, got " + iE);
                                    } else {
                                        jn2VarD = dn7.d(strM, "Expected a month number in 1..12, got " + iE);
                                    }
                                } else {
                                    jn2VarD = dn7.d(strM, "Extra text after the instant at position " + i16);
                                }
                            } else {
                                jn2VarD = dn7.d(strM, "Expected the UTC offset at position " + i10 + ", got '" + cCharAt4 + '\'');
                            }
                        }
                    } else {
                        jn2VarD = hc2VarC;
                    }
                }
            } else {
                jn2VarD = dn7.d(strM, "A '+' or '-' sign is required for year numbers longer than 4 digits");
            }
        }
        return jn2VarD.toInstant();
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
