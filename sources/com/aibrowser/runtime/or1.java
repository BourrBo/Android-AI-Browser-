package com.aibrowser.runtime;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.aibrowser.core.database.AiBrowserDatabase;
import java.io.FileOutputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class or1 extends x26 implements o82 {
    public Object k;
    public int l;
    public long m;
    public byte n;
    public final /* synthetic */ rr1 o;
    public final /* synthetic */ char[] p;
    public final /* synthetic */ Uri q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or1(Uri uri, g11 g11Var, rr1 rr1Var, char[] cArr) {
        super(2, g11Var);
        this.o = rr1Var;
        this.p = cArr;
        this.q = uri;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new or1(this.q, g11Var, this.o, this.p);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((or1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:25:0x0102  */
    /* JADX WARN: Code duplicated, block: B:50:0x0157 A[Catch: all -> 0x0144, TryCatch #1 {all -> 0x0144, blocks: (B:28:0x0111, B:33:0x013a, B:50:0x0157, B:51:0x015e, B:48:0x0153, B:49:0x0156, B:46:0x0151, B:30:0x0121, B:32:0x0137, B:44:0x014d, B:45:0x0150), top: B:61:0x0111, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x016a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object objT;
        Object objS;
        int i;
        long j;
        nj5 nj5Var;
        xq4 xq4Var;
        Object objR;
        xq4 xq4Var2;
        long j2;
        byte[] bArrT;
        byte[] bArrC;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileOutputStream fileOutputStream;
        byte b = this.n;
        rr1 rr1Var = this.o;
        e31 e31Var = e31.k;
        if (b == 0) {
            et2.M(obj);
            mz4 mz4Var = rr1Var.c.e;
            hj0 hj0Var = new hj0(2, null, (byte) 3);
            this.n = (byte) 1;
            objT = b91.t(mz4Var, hj0Var, this);
            if (objT != e31Var) {
            }
            return e31Var;
        }
        if (b == 1) {
            et2.M(obj);
            objT = obj;
        } else {
            if (b == 2) {
                j = this.m;
                int i2 = this.l;
                nj5 nj5Var2 = (nj5) this.k;
                et2.M(obj);
                nj5Var = nj5Var2;
                i = i2;
                objS = obj;
                xq4Var = new xq4(nj5Var.a, nj5Var.b, nj5Var.c, nj5Var.d, nj5Var.e, nj5Var.f, nj5Var.g, nj5Var.h, nj5Var.i, nj5Var.j, nj5Var.k, nj5Var.l, nj5Var.m, nj5Var.n, nj5Var.o, nj5Var.p, nj5Var.r, nj5Var.s, ((kg5) objS).k);
                ln3 ln3Var = rr1Var.b;
                this.k = xq4Var;
                this.l = i;
                this.m = j;
                this.n = (byte) 3;
                objR = y75.R(this, new r85(ln3Var, null), (AiBrowserDatabase) ln3Var.l);
                if (objR != e31Var) {
                    xq4Var2 = xq4Var;
                    j2 = j;
                }
                return e31Var;
            }
            if (b != 3) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = this.m;
            int i3 = this.l;
            xq4 xq4Var3 = (xq4) this.k;
            et2.M(obj);
            j2 = j3;
            i = i3;
            xq4Var2 = xq4Var3;
            objR = obj;
        }
        bArrT = q06.T(rr1Var.h.b(jq4.Companion.serializer(), new jq4(i, j2, xq4Var2, (qq4) objR)));
        if (bArrT.length <= 31457280) {
            lw.n("The browser data exceeds the portable backup limit.");
            return null;
        }
        try {
            byte[] bArr = gq4.a;
            bArrC = gq4.c(bArrT, this.p, rr1Var.g);
            Arrays.fill(bArrT, 0, bArrT.length, (byte) 0);
            try {
                parcelFileDescriptorOpenFileDescriptor = rr1Var.a.getContentResolver().openFileDescriptor(this.q, "wt");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    throw new IllegalArgumentException("The selected backup destination is unavailable.");
                }
                try {
                    fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        fileOutputStream.write(bArrC);
                        fileOutputStream.flush();
                        parcelFileDescriptorOpenFileDescriptor.getFileDescriptor().sync();
                        fileOutputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        Arrays.fill(bArrC, 0, bArrC.length, (byte) 0);
                        return nm6.a;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            t60.r(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        t60.r(parcelFileDescriptorOpenFileDescriptor, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                Arrays.fill(bArrC, 0, bArrC.length, (byte) 0);
                throw th5;
            }
        } catch (Throwable th6) {
            Arrays.fill(bArrT, 0, bArrT.length, (byte) 0);
            throw th6;
        }
        nj5 nj5Var3 = ((kj5) objT).a;
        long jMillis = rr1Var.e.millis();
        b71 b71Var = rr1Var.d.e;
        this.k = nj5Var3;
        this.l = 1;
        this.m = jMillis;
        this.n = (byte) 2;
        objS = b91.s(b71Var, this);
        if (objS != e31Var) {
            i = 1;
            j = jMillis;
            nj5Var = nj5Var3;
            xq4Var = new xq4(nj5Var.a, nj5Var.b, nj5Var.c, nj5Var.d, nj5Var.e, nj5Var.f, nj5Var.g, nj5Var.h, nj5Var.i, nj5Var.j, nj5Var.k, nj5Var.l, nj5Var.m, nj5Var.n, nj5Var.o, nj5Var.p, nj5Var.r, nj5Var.s, ((kg5) objS).k);
            ln3 ln3Var2 = rr1Var.b;
            this.k = xq4Var;
            this.l = i;
            this.m = j;
            this.n = (byte) 3;
            objR = y75.R(this, new r85(ln3Var2, null), (AiBrowserDatabase) ln3Var2.l);
            if (objR != e31Var) {
                xq4Var2 = xq4Var;
                j2 = j;
                bArrT = q06.T(rr1Var.h.b(jq4.Companion.serializer(), new jq4(i, j2, xq4Var2, (qq4) objR)));
                if (bArrT.length <= 31457280) {
                    lw.n("The browser data exceeds the portable backup limit.");
                    return null;
                }
                byte[] bArr2 = gq4.a;
                bArrC = gq4.c(bArrT, this.p, rr1Var.g);
                Arrays.fill(bArrT, 0, bArrT.length, (byte) 0);
                parcelFileDescriptorOpenFileDescriptor = rr1Var.a.getContentResolver().openFileDescriptor(this.q, "wt");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    throw new IllegalArgumentException("The selected backup destination is unavailable.");
                }
                fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                fileOutputStream.write(bArrC);
                fileOutputStream.flush();
                parcelFileDescriptorOpenFileDescriptor.getFileDescriptor().sync();
                fileOutputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
                Arrays.fill(bArrC, 0, bArrC.length, (byte) 0);
                return nm6.a;
            }
        }
        return e31Var;
    }
}
