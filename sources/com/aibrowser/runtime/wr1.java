package com.aibrowser.runtime;

import android.content.Context;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wr1 {
    public static final m35 d = new m35("[A-Za-z0-9-]{1,64}");
    public final Context a;
    public final ei b;
    public final bv3 c;

    public wr1(Context context, ei eiVar) {
        eiVar.getClass();
        this.a = context;
        this.b = eiVar;
        this.c = new bv3();
    }

    public static gs4 a(String str) {
        if (d.d(str)) {
            return new gs4("credential_".concat(str));
        }
        lw.n("Invalid connector identifier.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, h11 h11Var) throws Throwable {
        tr1 tr1Var;
        gs4 gs4VarA;
        yu3 yu3Var;
        Throwable th;
        yu3 yu3Var2;
        if (h11Var instanceof tr1) {
            tr1Var = (tr1) h11Var;
            int i = tr1Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                tr1Var.o = i - Integer.MIN_VALUE;
            } else {
                tr1Var = new tr1(this, h11Var);
            }
        } else {
            tr1Var = new tr1(this, h11Var);
        }
        Object objG = tr1Var.m;
        int i2 = tr1Var.o;
        g11 g11Var = null;
        e31 e31Var = e31.k;
        try {
            if (i2 == 0) {
                et2.M(objG);
                gs4VarA = a(str);
                tr1Var.k = gs4VarA;
                yu3Var = this.c;
                tr1Var.l = yu3Var;
                tr1Var.o = 1;
                if (yu3Var.a(tr1Var) != e31Var) {
                }
                return e31Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yu3Var2 = tr1Var.l;
                try {
                    et2.M(objG);
                    yu3Var2.b(null);
                    return nm6.a;
                } catch (Throwable th2) {
                    th = th2;
                    yu3Var2.b(null);
                    throw th;
                }
            }
            yu3Var = tr1Var.l;
            gs4VarA = tr1Var.k;
            et2.M(objG);
            k51 k51Var = (k51) yf5.b.a(yf5.a[0], this.a);
            tu tuVar = new tu((byte) 7, g11Var, gs4VarA);
            tr1Var.k = null;
            tr1Var.l = yu3Var;
            tr1Var.o = 2;
            objG = hw2.g(k51Var, tuVar, tr1Var);
            if (objG != e31Var) {
                yu3Var2 = yu3Var;
                yu3Var2.b(null);
                return nm6.a;
            }
            return e31Var;
        } catch (Throwable th3) {
            yu3 yu3Var3 = yu3Var;
            th = th3;
            yu3Var2 = yu3Var3;
            yu3Var2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable c(String str, h11 h11Var) {
        ur1 ur1Var;
        String str2;
        gs4 gs4Var;
        Serializable a65Var;
        if (h11Var instanceof ur1) {
            ur1Var = (ur1) h11Var;
            int i = ur1Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ur1Var.o = i - Integer.MIN_VALUE;
            } else {
                ur1Var = new ur1(this, h11Var);
            }
        } else {
            ur1Var = new ur1(this, h11Var);
        }
        Object obj = ur1Var.m;
        int i2 = ur1Var.o;
        if (i2 == 0) {
            et2.M(obj);
            gs4 gs4VarA = a(str);
            e12 data = ((k51) yf5.b.a(yf5.a[0], this.a)).getData();
            ur1Var.k = str;
            ur1Var.l = gs4VarA;
            ur1Var.o = 1;
            Object objS = b91.s(data, ur1Var);
            e31 e31Var = e31.k;
            if (objS == e31Var) {
                return e31Var;
            }
            str2 = str;
            gs4Var = gs4VarA;
            obj = objS;
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gs4Var = ur1Var.l;
            str2 = ur1Var.k;
            et2.M(obj);
        }
        String str3 = (String) ((yt3) obj).c(gs4Var);
        if (str3 == null) {
            return null;
        }
        try {
            byte[] bArrA = this.b.a(str2, str3);
            try {
                a65Var = q06.S(bArrA);
                Arrays.fill(bArrA, 0, bArrA.length, (byte) 0);
            } catch (Throwable th) {
                Arrays.fill(bArrA, 0, bArrA.length, (byte) 0);
                throw th;
            }
        } catch (Throwable th2) {
            a65Var = new a65(th2);
        }
        if (a65Var instanceof a65) {
            return null;
        }
        return a65Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, String str2, h11 h11Var) throws Throwable {
        vr1 vr1Var;
        gs4 gs4VarA;
        String str3;
        yu3 yu3Var;
        Throwable th;
        yu3 yu3Var2;
        byte[] bArrT;
        if (h11Var instanceof vr1) {
            vr1Var = (vr1) h11Var;
            int i = vr1Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                vr1Var.q = i - Integer.MIN_VALUE;
            } else {
                vr1Var = new vr1(this, h11Var);
            }
        } else {
            vr1Var = new vr1(this, h11Var);
        }
        Object objG = vr1Var.o;
        int i2 = vr1Var.q;
        e31 e31Var = e31.k;
        try {
            try {
                if (i2 == 0) {
                    et2.M(objG);
                    gs4VarA = a(str);
                    if (j06.o0(str2) || str2.length() > 4096 || j06.g0(str2, '\r') || j06.g0(str2, '\n')) {
                        lw.n("Connector token must be non-blank, bounded, and single-line.");
                        return null;
                    }
                    vr1Var.k = str;
                    vr1Var.l = str2;
                    vr1Var.m = gs4VarA;
                    bv3 bv3Var = this.c;
                    vr1Var.n = bv3Var;
                    vr1Var.q = 1;
                    if (bv3Var.a(vr1Var) != e31Var) {
                        str3 = str;
                        yu3Var = bv3Var;
                    }
                    return e31Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yu3Var2 = vr1Var.n;
                    try {
                        et2.M(objG);
                        yu3Var2.b(null);
                        return nm6.a;
                    } catch (Throwable th2) {
                        th = th2;
                        yu3Var2.b(null);
                        throw th;
                    }
                }
                yu3Var = vr1Var.n;
                gs4 gs4Var = vr1Var.m;
                String str4 = vr1Var.l;
                str3 = vr1Var.k;
                et2.M(objG);
                gs4VarA = gs4Var;
                str2 = str4;
                String strB = this.b.b(str3, bArrT);
                Arrays.fill(bArrT, 0, bArrT.length, (byte) 0);
                k51 k51Var = (k51) yf5.b.a(yf5.a[0], this.a);
                q6 q6Var = new q6(gs4VarA, strB, (g11) null);
                vr1Var.k = null;
                vr1Var.l = null;
                vr1Var.m = null;
                vr1Var.n = yu3Var;
                vr1Var.q = 2;
                objG = hw2.g(k51Var, q6Var, vr1Var);
                if (objG != e31Var) {
                    yu3Var2 = yu3Var;
                    yu3Var2.b(null);
                    return nm6.a;
                }
                return e31Var;
            } catch (Throwable th3) {
                Arrays.fill(bArrT, 0, bArrT.length, (byte) 0);
                throw th3;
            }
            bArrT = q06.T(str2);
        } catch (Throwable th4) {
            yu3 yu3Var3 = yu3Var;
            th = th4;
            yu3Var2 = yu3Var3;
            yu3Var2.b(null);
            throw th;
        }
    }
}
