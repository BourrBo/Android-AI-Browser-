package com.aibrowser.runtime;

import android.graphics.Typeface;
import android.os.Trace;
import java.nio.MappedByteBuffer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j0 implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ j0(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    private final void a() {
        x72 x72Var = (x72) this.l;
        synchronized (x72Var.c) {
            x72Var.e = false;
            if (x72Var.d == 0 && !x72Var.f) {
                x72Var.b.a();
                x72Var.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:99:0x0161  */
    @Override // java.lang.Runnable
    public final void run() {
        int[] iArr;
        int i = 0;
        switch (this.k) {
            case 0:
                ((k0) this.l).c();
                return;
            case 1:
                ((z72) this.l).a();
                return;
            case 2:
                zd zdVar = (zd) this.l;
                Trace.beginSection("Compose:semantics:measureAndLayout");
                try {
                    zdVar.n.r(true);
                    Trace.endSection();
                    Trace.beginSection("Compose:semantics:checkForSemanticsChanges");
                    try {
                        zdVar.i();
                        Trace.endSection();
                        zdVar.S = false;
                        return;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            case 3:
                ne neVar = (ne) this.l;
                boolean zE = neVar.e();
                sd sdVar = neVar.k;
                if (zE) {
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        sdVar.r(true);
                        et3 et3Var = neVar.t;
                        int[] iArr2 = et3Var.b;
                        long[] jArr = et3Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j = jArr[i2];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                                    int i4 = i;
                                    while (i4 < i3) {
                                        if ((255 & j) < 128) {
                                            int i5 = iArr2[(i2 << 3) + i4];
                                            if (!neVar.d().a(i5)) {
                                                neVar.n.add(new b01(i5, neVar.s, c01.l, null));
                                                neVar.q.l(nm6.a);
                                            }
                                        }
                                        j >>= 8;
                                        i4++;
                                        iArr2 = iArr2;
                                    }
                                    iArr = iArr2;
                                    if (i3 == 8) {
                                    }
                                } else {
                                    iArr = iArr2;
                                }
                                if (i2 != length) {
                                    i2++;
                                    iArr2 = iArr;
                                    i = 0;
                                }
                            }
                        }
                        Trace.beginSection("ContentCapture:sendAppearEvents");
                        try {
                            neVar.g(sdVar.getSemanticsOwner().a(), neVar.u);
                            Trace.endSection();
                            neVar.c(neVar.d());
                            neVar.j();
                            neVar.v = false;
                            return;
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                return;
            case 4:
                vu0 vu0Var = (vu0) this.l;
                Runnable runnable = vu0Var.l;
                if (runnable != null) {
                    runnable.run();
                    vu0Var.l = null;
                    return;
                }
                return;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                v42 v42Var = (v42) this.l;
                synchronized (v42Var.c) {
                    try {
                        if (v42Var.g == null) {
                            return;
                        }
                        try {
                            m52 m52VarC = v42Var.c();
                            int i6 = m52VarC.f;
                            if (i6 == 2) {
                                synchronized (v42Var.c) {
                                }
                            }
                            if (i6 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i6 + ")");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Typeface typefaceA = pk6.a(v42Var.a, new m52[]{m52VarC}, 0);
                                MappedByteBuffer mappedByteBufferR = vp2.r(v42Var.a, m52VarC.a);
                                if (mappedByteBufferR == null || typefaceA == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    u51 u51Var = new u51(typefaceA, ao2.w(mappedByteBufferR));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (v42Var.c) {
                                        try {
                                            qp2 qp2Var = v42Var.g;
                                            if (qp2Var != null) {
                                                qp2Var.c0(u51Var);
                                            }
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                        break;
                                    }
                                    v42Var.b();
                                    return;
                                } catch (Throwable th5) {
                                    Trace.endSection();
                                    throw th5;
                                }
                            } catch (Throwable th6) {
                                Trace.endSection();
                                throw th6;
                            }
                            break;
                        } catch (Throwable th7) {
                            synchronized (v42Var.c) {
                                try {
                                    qp2 qp2Var2 = v42Var.g;
                                    if (qp2Var2 != null) {
                                        qp2Var2.Z(th7);
                                    }
                                    v42Var.b();
                                    return;
                                } catch (Throwable th8) {
                                    throw th8;
                                }
                            }
                        }
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                a();
                return;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ut4 ut4Var = (ut4) this.l;
                rd3 rd3Var = ut4Var.p;
                if (ut4Var.l == 0) {
                    ut4Var.m = true;
                    rd3Var.d(bd3.ON_PAUSE);
                }
                if (ut4Var.k == 0 && ut4Var.m) {
                    rd3Var.d(bd3.ON_STOP);
                    ut4Var.n = true;
                    return;
                }
                return;
            default:
                h75.setRippleState$lambda$1((h75) this.l);
                return;
        }
    }
}
