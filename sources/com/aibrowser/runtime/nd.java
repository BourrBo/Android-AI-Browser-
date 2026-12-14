package com.aibrowser.runtime;

import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nd extends j92 implements z72 {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nd(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.r = b;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x009f A[LOOP:0: B:23:0x006d->B:33:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0159 A[LOOP:4: B:73:0x012b->B:83:0x0159, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x015c A[SYNTHETIC] */
    @Override // com.aibrowser.runtime.z72
    public final Object a() throws Exception {
        eu3 eu3Var;
        jz3 jz3Var;
        byte b = this.r;
        nm6 nm6Var = nm6.a;
        Object obj = this.l;
        switch (b) {
            case 0:
                View view = (View) obj;
                if (Build.VERSION.SDK_INT >= 30) {
                    f3.d(view);
                }
                ContentCaptureSession contentCaptureSession = view.getContentCaptureSession();
                if (contentCaptureSession == null) {
                    return null;
                }
                return eh0.p0(contentCaptureSession, view);
            case 1:
                f32 f32Var = (f32) obj;
                eu3 eu3Var2 = f32Var.c;
                eu3 eu3Var3 = f32Var.d;
                k32 k32Var = f32Var.a;
                w32 w32VarF = k32Var.f();
                s32 s32Var = s32.m;
                if (w32VarF == null) {
                    Object[] objArr = eu3Var3.b;
                    long[] jArr = eu3Var3.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        while (true) {
                            long j = jArr[i];
                            eu3Var = eu3Var3;
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i2 = 8 - ((~(i - length)) >>> 31);
                                for (int i3 = 0; i3 < i2; i3++) {
                                    if ((j & 255) < 128) {
                                        ((y22) objArr[(i << 3) + i3]).D(s32Var);
                                    }
                                    j >>= 8;
                                }
                                if (i2 == 8) {
                                    if (i != length) {
                                        i++;
                                        eu3Var3 = eu3Var;
                                    }
                                }
                            } else if (i != length) {
                                i++;
                                eu3Var3 = eu3Var;
                            }
                        }
                    } else {
                        eu3Var = eu3Var3;
                    }
                } else {
                    eu3Var = eu3Var3;
                    if (w32VarF.x) {
                        if (eu3Var2.c(w32VarF)) {
                            w32VarF.k1();
                        }
                        s32 s32VarJ1 = w32VarF.j1();
                        if (!w32VarF.k.x) {
                            rl2.b("visitAncestors called on an unattached node");
                        }
                        kq3 kq3Var = w32VarF.k;
                        i63 i63VarQ = t60.Q(w32VarF);
                        int i4 = 0;
                        while (i63VarQ != null) {
                            if ((i63VarQ.P.f.n & 5120) != 0) {
                                while (kq3Var != null) {
                                    int i5 = kq3Var.m;
                                    if ((i5 & 5120) != 0) {
                                        if ((i5 & 1024) != 0) {
                                            i4++;
                                        }
                                        if ((kq3Var instanceof y22) && eu3Var.c(kq3Var)) {
                                            if (i4 <= 1) {
                                                ((y22) kq3Var).D(s32VarJ1);
                                            } else {
                                                ((y22) kq3Var).D(s32.l);
                                            }
                                            eu3Var.l(kq3Var);
                                        }
                                    }
                                    kq3Var = kq3Var.o;
                                }
                            }
                            i63VarQ = i63VarQ.u();
                            kq3Var = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
                        }
                        Object[] objArr2 = eu3Var.b;
                        long[] jArr2 = eu3Var.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j2 = jArr2[i6];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                    for (int i8 = 0; i8 < i7; i8++) {
                                        if ((j2 & 255) < 128) {
                                            ((y22) objArr2[(i6 << 3) + i8]).D(s32Var);
                                        }
                                        j2 >>= 8;
                                    }
                                    if (i7 == 8) {
                                        if (i6 != length2) {
                                            i6++;
                                        }
                                    }
                                } else if (i6 != length2) {
                                    i6++;
                                }
                            }
                        }
                    }
                }
                if (k32Var.f() == null || k32Var.c.j1() == s32Var) {
                    k32Var.c();
                }
                eu3Var2.b();
                eu3Var.b();
                f32Var.e = false;
                return nm6Var;
            case 2:
                return Boolean.valueOf(((b42) obj).F.l1(7));
            default:
                x75 x75Var = (x75) obj;
                e11 e11Var = x75Var.a;
                if (e11Var == null) {
                    qp2.m0("coroutineScope");
                    throw null;
                }
                qp2.u(e11Var, null);
                x75Var.f();
                xl3 xl3Var = x75Var.e;
                if (xl3Var == null) {
                    qp2.m0("connectionManager");
                    throw null;
                }
                ((qy0) xl3Var.f).close();
                g26 g26Var = (g26) xl3Var.g;
                if (g26Var != null) {
                    g26Var.close();
                }
                return nm6Var;
        }
    }
}
