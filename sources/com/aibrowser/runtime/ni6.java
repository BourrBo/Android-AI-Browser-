package com.aibrowser.runtime;

import android.graphics.Path;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ni6 implements mi6, xq1, e42 {
    public String k = "";
    public v2 l = null;
    public ArrayList m = new ArrayList();
    public ArrayList n = new ArrayList();
    public String o = "";
    public final ArrayList p;
    public final LinkedHashMap q;
    public final ConcurrentHashMap r;

    public ni6() {
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        this.p = new ArrayList();
        this.q = new LinkedHashMap();
        this.r = new ConcurrentHashMap();
    }

    public static ni6 b(FileInputStream fileInputStream) throws IOException {
        eh0 eh0Var = new eh0((byte) 2);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[65535];
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i == -1) {
                eh0Var.Z(byteArrayOutputStream.toByteArray());
                d14 d14Var = new d14((byte) 23, false);
                byte[] bArrCopyOfRange = Arrays.copyOfRange((byte[]) eh0Var.l, 0, ((int[]) eh0Var.m)[0]);
                byte[] bArr2 = (byte[]) eh0Var.l;
                int[] iArr = (int[]) eh0Var.m;
                int i2 = iArr[0];
                return d14Var.O0(bArrCopyOfRange, Arrays.copyOfRange(bArr2, i2, iArr[1] + i2));
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static ni6 c(byte[] bArr) throws IOException {
        eh0 eh0Var = new eh0((byte) 2);
        eh0Var.Z(bArr);
        d14 d14Var = new d14((byte) 23, false);
        byte[] bArrCopyOfRange = Arrays.copyOfRange((byte[]) eh0Var.l, 0, ((int[]) eh0Var.m)[0]);
        byte[] bArr2 = (byte[]) eh0Var.l;
        int[] iArr = (int[]) eh0Var.m;
        int i = iArr[0];
        return d14Var.O0(bArrCopyOfRange, Arrays.copyOfRange(bArr2, i, iArr[1] + i));
    }

    @Override // com.aibrowser.runtime.xq1
    public final v2 a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.e42
    public final List d() {
        return Collections.unmodifiableList(this.m);
    }

    @Override // com.aibrowser.runtime.e42
    public final String getName() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.e42
    public final y60 j() {
        return new y60(this.n);
    }

    @Override // com.aibrowser.runtime.e42
    public final boolean m(String str) {
        return this.q.get(str) != null;
    }

    @Override // com.aibrowser.runtime.e42
    public final float t(String str) {
        return u(str).b();
    }

    public final String toString() {
        return ni6.class.getName() + "[fontName=" + this.k + ", fullName=" + this.o + ", encoding=" + this.l + ", charStringsDict=" + this.q + "]";
    }

    @Override // com.aibrowser.runtime.mi6
    public final li6 u(String str) {
        ConcurrentHashMap concurrentHashMap = this.r;
        li6 li6Var = (li6) concurrentHashMap.get(str);
        if (li6Var != null) {
            return li6Var;
        }
        LinkedHashMap linkedHashMap = this.q;
        byte[] bArr = (byte[]) linkedHashMap.get(str);
        if (bArr == null) {
            bArr = (byte[]) linkedHashMap.get(".notdef");
        }
        hc2 hc2Var = new hc2(this.k, str);
        ArrayList arrayList = new ArrayList();
        hc2Var.b(bArr, this.p, arrayList);
        li6 li6Var2 = new li6(this, this.k, str);
        li6Var2.j = arrayList;
        concurrentHashMap.put(str, li6Var2);
        return li6Var2;
    }

    @Override // com.aibrowser.runtime.e42
    public final Path w(String str) {
        return u(str).a();
    }
}
