package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vv1 {
    public static final vv1 c = new vv1(false, 0);
    public int a;
    public boolean b;

    public vv1(byte[] bArr) {
        this.b = false;
        this.a = 0;
        int i = (bArr[0] & 255) << 8;
        this.a = i;
        int i2 = (i | (bArr[1] & 255)) << 8;
        this.a = i2;
        int i3 = (i2 | (bArr[2] & 255)) << 8;
        this.a = i3;
        this.a = (bArr[3] & 255) | i3;
    }

    public void a(int i) {
        this.a = (1 << (i - 1)) | this.a;
    }

    public vv1(boolean z, int i) {
        this.b = z;
        this.a = i;
    }
}
