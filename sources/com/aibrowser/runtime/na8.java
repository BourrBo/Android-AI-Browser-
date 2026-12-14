package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class na8 {
    public static final qu1 a(yi2 yi2Var, Throwable th) {
        ni2 ni2Var;
        if (th instanceof z04) {
            k82 k82Var = yi2Var.n;
            wi2 wi2Var = yi2Var.t;
            ni2Var = (ni2) k82Var.A(yi2Var);
            if (ni2Var == null) {
                ni2Var = (ni2) wi2Var.j.A(yi2Var);
            }
            if (ni2Var == null && (ni2Var = (ni2) yi2Var.m.A(yi2Var)) == null) {
                ni2Var = (ni2) wi2Var.i.A(yi2Var);
            }
        } else {
            ni2Var = (ni2) yi2Var.m.A(yi2Var);
            if (ni2Var == null) {
                ni2Var = (ni2) yi2Var.t.i.A(yi2Var);
            }
        }
        return new qu1(ni2Var, yi2Var, th);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:3:0x0006, B:10:0x0024, B:12:0x003b, B:13:0x003e, B:15:0x0044, B:17:0x0048, B:18:0x005a, B:20:0x005c, B:21:0x005f), top: B:35:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:3:0x0006, B:10:0x0024, B:12:0x003b, B:13:0x003e, B:15:0x0044, B:17:0x0048, B:18:0x005a, B:20:0x005c, B:21:0x005f), top: B:35:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    public static oe0 b(c62 c62Var, ci3 ci3Var, xq3 xq3Var, InputStream inputStream) throws IOException {
        ew4 ew4Var;
        d1 d1Var;
        c62Var.getClass();
        xq3Var.getClass();
        try {
            je0 je0Var = je0.f;
            je0 je0VarB = ma8.b(inputStream);
            je0 je0Var2 = je0.f;
            int i = je0VarB.c;
            je0Var2.getClass();
            int i2 = je0Var2.c;
            int i3 = je0VarB.b;
            int i4 = je0Var2.b;
            if (i3 == 0) {
                if (i4 == 0 && i == i2) {
                    nw1 nw1VarA = zh8.a(ez4.r);
                    ix2 ix2Var = ew4.v;
                    ix2Var.getClass();
                    yr0 yr0Var = new yr0(inputStream);
                    d1Var = (d1) ix2Var.b(yr0Var, nw1VarA);
                    try {
                        yr0Var.a(0);
                        if (d1Var.c()) {
                            zp2 zp2Var = new zp2(new lu0((byte) 11).getMessage());
                            zp2Var.k = d1Var;
                            throw zp2Var;
                        }
                        ew4Var = (ew4) d1Var;
                    } catch (zp2 e) {
                        e.k = d1Var;
                        throw e;
                    }
                } else {
                    ew4Var = null;
                }
            } else if (i3 != i4 || i > i2) {
                ew4Var = null;
            } else {
                nw1 nw1VarA2 = zh8.a(ez4.r);
                ix2 ix2Var2 = ew4.v;
                ix2Var2.getClass();
                yr0 yr0Var2 = new yr0(inputStream);
                d1Var = (d1) ix2Var2.b(yr0Var2, nw1VarA2);
                yr0Var2.a(0);
                if (d1Var.c()) {
                    zp2 zp2Var2 = new zp2(new lu0((byte) 11).getMessage());
                    zp2Var2.k = d1Var;
                    throw zp2Var2;
                }
                ew4Var = (ew4) d1Var;
            }
            ew4 ew4Var2 = ew4Var;
            inputStream.close();
            if (ew4Var2 != null) {
                return new oe0(c62Var, ci3Var, xq3Var, ew4Var2, je0VarB);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + je0Var2 + ", actual " + je0VarB + ". Please update Kotlin");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                t60.r(inputStream, th);
                throw th2;
            }
        }
    }
}
