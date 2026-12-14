package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mh0 {
    public int f;
    public int a = 0;
    public String b = null;
    public String c = null;
    public String d = null;
    public int e = 4;
    public final ArrayList g = new ArrayList();
    public final HashMap h = new HashMap();
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();
    public final ArrayList k = new ArrayList();
    public int l = -1;

    public static int c(int i, byte[] bArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 << 8) | (bArr[i3] & 255);
        }
        return i2;
    }

    public final void a(String str, byte[] bArr) {
        this.i.put(str, bArr.clone());
        int i = 0;
        for (byte b : bArr) {
            i = (i << 8) | ((b + 256) % 256);
        }
        this.h.put(Integer.valueOf(i), str);
        if (" ".equals(str)) {
            this.l = i;
        }
    }

    public final int b(int i) {
        Integer num = (Integer) this.j.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        for (kh0 kh0Var : this.k) {
            char c = (char) i;
            char c2 = kh0Var.a;
            int i2 = (c2 > c || c > kh0Var.b) ? -1 : (c - c2) + kh0Var.c;
            if (i2 != -1) {
                return i2;
            }
        }
        return 0;
    }

    public final String toString() {
        return this.b;
    }
}
