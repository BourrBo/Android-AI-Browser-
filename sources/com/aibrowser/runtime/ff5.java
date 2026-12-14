package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ff5 {
    public final /* synthetic */ hf5 a;

    public ff5(hf5 hf5Var) {
        this.a = hf5Var;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:105:0x020e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0217  */
    /* JADX WARN: Code duplicated, block: B:109:0x021f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0223  */
    /* JADX WARN: Code duplicated, block: B:113:0x0233  */
    /* JADX WARN: Code duplicated, block: B:115:0x0238  */
    /* JADX WARN: Code duplicated, block: B:117:0x0240  */
    /* JADX WARN: Code duplicated, block: B:118:0x0244  */
    /* JADX WARN: Code duplicated, block: B:120:0x0247 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x024d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0255  */
    /* JADX WARN: Code duplicated, block: B:131:0x0277  */
    /* JADX WARN: Code duplicated, block: B:142:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:153:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:164:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:169:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:172:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:57:0x010c  */
    /* JADX WARN: Code duplicated, block: B:58:0x010f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0142 A[PHI: r8
  0x0142: PHI (r8v9 float) = (r8v8 float), (r8v12 float) binds: [B:77:0x0171, B:66:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0145  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code duplicated, block: B:81:0x018e  */
    /* JADX WARN: Multi-variable type inference failed */
    public final long a(long j, int i) {
        long j2;
        float fIntBitsToFloat;
        int i2;
        float fH;
        float fIntBitsToFloat2;
        long jFloatToRawIntBits;
        long jE;
        long jE2;
        boolean z;
        boolean zF;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        hf5 hf5Var = this.a;
        hf5Var.j = i;
        mf mfVar = hf5Var.b;
        if (mfVar == null || !hf5Var.b()) {
            return hf5Var.d(hf5Var.k, j, i);
        }
        byte b = hf5Var.j;
        hf5 hf5Var2 = (hf5) hf5Var.m.l;
        mo1 mo1Var = mfVar.c;
        if (kt5.e(mfVar.g)) {
            return new c34(hf5Var2.d(hf5Var2.k, j, hf5Var2.j)).a;
        }
        if (!mfVar.f) {
            if (mo1.g(mo1Var.f)) {
                mfVar.g(0L);
            }
            if (mo1.g(mo1Var.g)) {
                mfVar.h(0L);
            }
            if (mo1.g(mo1Var.d)) {
                mfVar.i(0L);
            }
            if (mo1.g(mo1Var.e)) {
                mfVar.f(0L);
            }
            mfVar.f = true;
        }
        int i5 = yg.a;
        float f = b == 2 ? 4.0f : 1.0f;
        long jG = c34.g(f, j);
        int i6 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i6) != 0.0f) {
            if (!mo1.g(mo1Var.d) || Float.intBitsToFloat(i6) >= 0.0f) {
                j2 = 4294967295L;
                if (mo1.g(mo1Var.e) && Float.intBitsToFloat(i6) > 0.0f) {
                    float f2 = mfVar.f(jG);
                    if (!mo1.g(mo1Var.e)) {
                        mo1Var.b().finish();
                    }
                    fIntBitsToFloat = f2 == Float.intBitsToFloat((int) (jG & 4294967295L)) ? Float.intBitsToFloat(i6) : f2 / f;
                }
            } else {
                float fI = mfVar.i(jG);
                j2 = 4294967295L;
                if (!mo1.g(mo1Var.d)) {
                    mo1Var.e().finish();
                }
                fIntBitsToFloat = fI == Float.intBitsToFloat((int) (jG & 4294967295L)) ? Float.intBitsToFloat(i6) : fI / f;
            }
            i2 = (int) (j >> 32);
            if (Float.intBitsToFloat(i2) != 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else if (!mo1.g(mo1Var.f) && Float.intBitsToFloat(i2) < 0.0f) {
                fH = mfVar.g(jG);
                if (!mo1.g(mo1Var.f)) {
                    mo1Var.c().finish();
                }
                if (fH == Float.intBitsToFloat((int) (jG >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                } else {
                    fIntBitsToFloat2 = fH / f;
                }
            } else if (mo1.g(mo1Var.g) || Float.intBitsToFloat(i2) <= 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fH = mfVar.h(jG);
                if (!mo1.g(mo1Var.g)) {
                    mo1Var.d().finish();
                }
                if (fH == Float.intBitsToFloat((int) (jG >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                } else {
                    fIntBitsToFloat2 = fH / f;
                }
            }
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2);
            if (!c34.b(jFloatToRawIntBits, 0L)) {
                mfVar.d();
            }
            jE = c34.e(j, jFloatToRawIntBits);
            long j3 = new c34(hf5Var2.d(hf5Var2.k, jE, hf5Var2.j)).a;
            jE2 = c34.e(jE, j3);
            if ((Float.intBitsToFloat((int) (jE >> 32)) == 0.0f || Float.intBitsToFloat((int) (jE & j2)) != 0.0f) && ((Float.intBitsToFloat((int) (j3 >> 32)) != 0.0f || Float.intBitsToFloat((int) (j3 & j2)) != 0.0f) && (mo1.g(mo1Var.f) || mo1.g(mo1Var.d) || mo1.g(mo1Var.g) || mo1.g(mo1Var.e)))) {
                mfVar.a();
            }
            if (b == 1) {
                i3 = (int) (jE2 >> 32);
                if (Float.intBitsToFloat(i3) > 0.5f) {
                    mfVar.g(jE2);
                } else {
                    if (Float.intBitsToFloat(i3) < -0.5f) {
                        mfVar.h(jE2);
                    } else {
                        z3 = false;
                    }
                    i4 = (int) (jE2 & j2);
                    if (Float.intBitsToFloat(i4) > 1056964608) {
                        mfVar.i(jE2);
                    } else {
                        if (Float.intBitsToFloat(i4) < -1090519040) {
                            mfVar.f(jE2);
                        } else {
                            z4 = false;
                        }
                        if (!z3 || z4) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    z4 = true;
                    if (z3) {
                    }
                    z = true;
                }
                z3 = true;
                i4 = (int) (jE2 & j2);
                if (Float.intBitsToFloat(i4) > 1056964608) {
                    mfVar.i(jE2);
                } else {
                    if (Float.intBitsToFloat(i4) < -1090519040) {
                        mfVar.f(jE2);
                    } else {
                        z4 = false;
                    }
                    if (z3) {
                    }
                    z = true;
                }
                z4 = true;
                if (z3) {
                }
                z = true;
            } else {
                z = false;
            }
            if (!c34.b(jE, 0L)) {
                if (mo1.f(mo1Var.f) || Float.intBitsToFloat(i2) >= 0.0f) {
                    zF = false;
                } else {
                    rg8.f(mo1Var.c(), Float.intBitsToFloat(i2));
                    zF = mo1.f(mo1Var.f);
                }
                if (mo1.f(mo1Var.g) && Float.intBitsToFloat(i2) > 0.0f) {
                    rg8.f(mo1Var.d(), Float.intBitsToFloat(i2));
                    if (!zF || mo1.f(mo1Var.g)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (mo1.f(mo1Var.d) && Float.intBitsToFloat(i6) < 0.0f) {
                    rg8.f(mo1Var.e(), Float.intBitsToFloat(i6));
                    if (!zF || mo1.f(mo1Var.d)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (mo1.f(mo1Var.e) && Float.intBitsToFloat(i6) > 0.0f) {
                    rg8.f(mo1Var.b(), Float.intBitsToFloat(i6));
                    if (!zF || mo1.f(mo1Var.e)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (!zF || z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z = z2;
            }
            if (z) {
                mfVar.d();
            }
            return c34.f(jFloatToRawIntBits, j3);
        }
        j2 = 4294967295L;
        fIntBitsToFloat = 0.0f;
        i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) != 0.0f) {
            fIntBitsToFloat2 = 0.0f;
        } else if (!mo1.g(mo1Var.f)) {
            if (mo1.g(mo1Var.g)) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fIntBitsToFloat2 = 0.0f;
            }
        } else if (mo1.g(mo1Var.g)) {
            fIntBitsToFloat2 = 0.0f;
        } else {
            fIntBitsToFloat2 = 0.0f;
        }
        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2);
        if (!c34.b(jFloatToRawIntBits, 0L)) {
            mfVar.d();
        }
        jE = c34.e(j, jFloatToRawIntBits);
        long j4 = new c34(hf5Var2.d(hf5Var2.k, jE, hf5Var2.j)).a;
        jE2 = c34.e(jE, j4);
        if (Float.intBitsToFloat((int) (jE >> 32)) == 0.0f) {
            mfVar.a();
        } else {
            mfVar.a();
        }
        if (b == 1) {
            i3 = (int) (jE2 >> 32);
            if (Float.intBitsToFloat(i3) > 0.5f) {
                mfVar.g(jE2);
            } else {
                if (Float.intBitsToFloat(i3) < -0.5f) {
                    mfVar.h(jE2);
                } else {
                    z3 = false;
                }
                i4 = (int) (jE2 & j2);
                if (Float.intBitsToFloat(i4) > 1056964608) {
                    mfVar.i(jE2);
                } else {
                    if (Float.intBitsToFloat(i4) < -1090519040) {
                        mfVar.f(jE2);
                    } else {
                        z4 = false;
                    }
                    if (z3) {
                    }
                    z = true;
                }
                z4 = true;
                if (z3) {
                }
                z = true;
            }
            z3 = true;
            i4 = (int) (jE2 & j2);
            if (Float.intBitsToFloat(i4) > 1056964608) {
                mfVar.i(jE2);
            } else {
                if (Float.intBitsToFloat(i4) < -1090519040) {
                    mfVar.f(jE2);
                } else {
                    z4 = false;
                }
                if (z3) {
                }
                z = true;
            }
            z4 = true;
            if (z3) {
            }
            z = true;
        } else {
            z = false;
        }
        if (!c34.b(jE, 0L)) {
            if (mo1.f(mo1Var.f)) {
                zF = false;
            } else {
                zF = false;
            }
            if (mo1.f(mo1Var.g)) {
                rg8.f(mo1Var.d(), Float.intBitsToFloat(i2));
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (mo1.f(mo1Var.d)) {
                rg8.f(mo1Var.e(), Float.intBitsToFloat(i6));
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (mo1.f(mo1Var.e)) {
                rg8.f(mo1Var.b(), Float.intBitsToFloat(i6));
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (zF) {
                z2 = true;
            } else {
                z2 = true;
            }
            z = z2;
        }
        if (z) {
            mfVar.d();
        }
        return c34.f(jFloatToRawIntBits, j4);
    }
}
