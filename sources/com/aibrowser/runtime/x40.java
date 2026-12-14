package com.aibrowser.runtime;

import android.graphics.ImageDecoder;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x40 {
    public final /* synthetic */ byte a = 1;
    public final a74 b;
    public final an5 c;
    public final Object d;
    public final Object e;

    public x40(dj2 dj2Var, a74 a74Var, an5 an5Var, ew1 ew1Var) {
        this.d = dj2Var;
        this.b = a74Var;
        this.c = an5Var;
        this.e = ew1Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    public final Object a(h11 h11Var) throws Throwable {
        w40 w40Var;
        an5 an5Var;
        s6 s6Var;
        iz5 iz5Var;
        byte b = this.a;
        an5 an5Var2 = this.c;
        e31 e31Var = e31.k;
        g11 g11Var = null;
        switch (b) {
            case 0:
                if (h11Var instanceof w40) {
                    w40Var = (w40) h11Var;
                    int i = w40Var.n;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        w40Var.n = i - Integer.MIN_VALUE;
                    } else {
                        w40Var = new w40(this, h11Var);
                    }
                } else {
                    w40Var = new w40(this, h11Var);
                }
                Object objO0 = w40Var.l;
                int i2 = w40Var.n;
                try {
                    try {
                        if (i2 == 0) {
                            et2.M(objO0);
                            w40Var.k = an5Var2;
                            w40Var.n = 1;
                            if (an5Var2.c(w40Var) == e31Var) {
                                return e31Var;
                            }
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    lw.r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                an5Var = w40Var.k;
                                try {
                                    et2.M(objO0);
                                    q91 q91Var = (q91) objO0;
                                    an5Var.e();
                                    return q91Var;
                                } catch (Throwable th) {
                                    th = th;
                                    an5Var.e();
                                    throw th;
                                }
                            }
                            an5Var2 = w40Var.k;
                            et2.M(objO0);
                        }
                        objO0 = qp2.o0(iq1.k, new tu((byte) 8, g11Var, s6Var), w40Var);
                        if (objO0 == e31Var) {
                            return e31Var;
                        }
                        an5Var = an5Var2;
                        q91 q91Var2 = (q91) objO0;
                        an5Var.e();
                        return q91Var2;
                    } catch (Throwable th2) {
                        th = th2;
                        an5Var = an5Var2;
                        an5Var.e();
                        throw th;
                    }
                    s6Var = new s6(this, (byte) 6);
                    w40Var.k = an5Var2;
                    w40Var.n = 2;
                } catch (Throwable th3) {
                    th = th3;
                }
                break;
            default:
                if (h11Var instanceof iz5) {
                    iz5Var = (iz5) h11Var;
                    int i3 = iz5Var.n;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        iz5Var.n = i3 - Integer.MIN_VALUE;
                    } else {
                        iz5Var = new iz5(this, h11Var);
                    }
                } else {
                    iz5Var = new iz5(this, h11Var);
                }
                Object obj = iz5Var.l;
                int i4 = iz5Var.n;
                if (i4 == 0) {
                    et2.M(obj);
                    iz5Var.k = an5Var2;
                    iz5Var.n = 1;
                    if (an5Var2.c(iz5Var) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (i4 != 1) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    an5Var2 = iz5Var.k;
                    et2.M(obj);
                }
                try {
                    AutoCloseable autoCloseable = (AutoCloseable) this.e;
                    try {
                        i15 i15Var = new i15();
                        q91 q91Var3 = new q91(new z40(ImageDecoder.decodeBitmap((ImageDecoder.Source) this.d, new jz5(this, i15Var))), i15Var.k);
                        a98.a(autoCloseable, null);
                        an5Var2.e();
                        return q91Var3;
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            a98.a(autoCloseable, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    an5Var2.e();
                    throw th6;
                }
        }
    }

    public x40(ImageDecoder.Source source, AutoCloseable autoCloseable, a74 a74Var, an5 an5Var) {
        this.d = source;
        this.e = autoCloseable;
        this.b = a74Var;
        this.c = an5Var;
    }
}
