package com.aibrowser.runtime;

import android.content.Context;
import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tk4 {
    public static final byte[] c = q06.T("%PDF-");
    public final Context a;
    public final r34 b;

    public tk4(Context context, r34 r34Var) {
        r34Var.getClass();
        this.a = context;
        this.b = r34Var;
    }

    public static void b(InputStream inputStream, BufferedOutputStream bufferedOutputStream) throws IOException {
        BufferedInputStream bufferedInputStream = inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192);
        try {
            byte[] bArr = c;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            if (bufferedInputStream.read(bArr2) != length || !Arrays.equals(bArr2, bArr)) {
                throw new IOException("The response is not a valid PDF document.");
            }
            bufferedOutputStream.write(bArr2);
            long j = length;
            byte[] bArr3 = new byte[16384];
            while (true) {
                int i = bufferedInputStream.read(bArr3);
                if (i < 0) {
                    bufferedInputStream.close();
                    return;
                }
                j += (long) i;
                if (j > 83886080) {
                    throw new IOException("The PDF exceeds the size limit.");
                }
                bufferedOutputStream.write(bArr3, 0, i);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                t60.r(bufferedInputStream, th);
                throw th2;
            }
        }
    }

    public final void a(jl4 jl4Var, File file) throws IOException {
        if (!j06.G0(jl4Var.b, ';').equalsIgnoreCase("application/pdf")) {
            lw.n("The selected download is not a PDF document.");
            return;
        }
        Uri uri = Uri.parse(jl4Var.a);
        uri.getClass();
        if (!qp2.o(uri.getScheme(), "content")) {
            lw.n("Only content-provider PDF URIs are supported.");
            return;
        }
        InputStream inputStreamOpenInputStream = this.a.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            lw.u("The downloaded PDF is unavailable.");
            return;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), 8192);
        try {
            b(inputStreamOpenInputStream, bufferedOutputStream);
            bufferedOutputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                t60.r(bufferedOutputStream, th);
                throw th2;
            }
        }
    }

    public final void c(x80 x80Var, File file) throws IOException {
        String str = x80Var.a;
        if (!q06.c0(str, "https://", true)) {
            lw.n("Only HTTPS PDF documents are supported.");
            return;
        }
        rr rrVar = new rr((byte) 6);
        rrVar.j(str);
        rrVar.e();
        String str2 = x80Var.b;
        if (!j06.o0(str2)) {
            rrVar.g("User-Agent", str2);
        }
        String str3 = x80Var.c;
        v55 v55Var = null;
        if (str3 != null) {
            if (!q06.c0(str3, "https://", true)) {
                str3 = null;
            }
            if (str3 != null) {
                rrVar.g("Referer", str3);
            }
        }
        String str4 = x80Var.d;
        if (str4 != null) {
            if (j06.o0(str4)) {
                str4 = null;
            }
            if (str4 != null) {
                rrVar.g("Cookie", str4);
            }
        }
        t45 t45Var = new t45(rrVar);
        r34 r34Var = this.b;
        r34Var.getClass();
        t55 t55VarE = new sz4(r34Var, t45Var).e();
        try {
            if (t55VarE.A) {
                v55 v55Var2 = t55VarE.q;
                if (v55Var2.a() <= 83886080) {
                    v55Var = v55Var2;
                } else {
                    lw.u("The PDF exceeds the size limit.");
                }
            } else {
                lw.u(ps4.i("PDF server returned HTTP ", t55VarE.n, "."));
            }
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), 8192);
            try {
                b(v55Var.W().e0(), bufferedOutputStream);
                bufferedOutputStream.close();
                t55VarE.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    t60.r(bufferedOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                t60.r(t55VarE, th3);
                throw th4;
            }
        }
    }
}
