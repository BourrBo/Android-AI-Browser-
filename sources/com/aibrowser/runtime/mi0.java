package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mi0 implements Closeable {
    public static final byte[] k;
    public static final byte[] l;
    public static final byte[] m;
    public static final byte[] n;

    static {
        Charset charset = go0.a;
        k = "<<".getBytes(charset);
        l = ">>".getBytes(charset);
        "PDF-1.4".getBytes(charset);
        "%%EOF".getBytes(charset);
        "R".getBytes(charset);
        "xref".getBytes(charset);
        "f".getBytes(charset);
        "n".getBytes(charset);
        "trailer".getBytes(charset);
        "startxref".getBytes(charset);
        "obj".getBytes(charset);
        "endobj".getBytes(charset);
        m = "[".getBytes(charset);
        n = "]".getBytes(charset);
        "stream".getBytes(charset);
        "endstream".getBytes(charset);
    }

    public static void a(OutputStream outputStream, byte[] bArr) throws IOException {
        int i = 0;
        for (byte b : bArr) {
            if (b < 0 || b == 13 || b == 10) {
                outputStream.write(60);
                int length = bArr.length;
                while (i < length) {
                    wm7.e(bArr[i], outputStream);
                    i++;
                }
                outputStream.write(62);
                return;
            }
        }
        outputStream.write(40);
        int length2 = bArr.length;
        while (i < length2) {
            byte b2 = bArr[i];
            if (b2 == 40 || b2 == 41 || b2 == 92) {
                outputStream.write(92);
                outputStream.write(b2);
            } else {
                outputStream.write(b2);
            }
            i++;
        }
        outputStream.write(41);
    }
}
