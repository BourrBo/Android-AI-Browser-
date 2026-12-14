package com.aibrowser.runtime;

import android.graphics.Rect;
import android.graphics.RectF;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wm7 {
    public static final byte[] a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static char[] a(short s) {
        char[] cArr = b;
        return new char[]{cArr[(s >> 12) & 15], cArr[(s >> 8) & 15], cArr[(s >> 4) & 15], cArr[s & 15]};
    }

    public static final Rect b(zn2 zn2Var) {
        return new Rect(zn2Var.a, zn2Var.b, zn2Var.c, zn2Var.d);
    }

    public static final RectF c(c15 c15Var) {
        return new RectF(c15Var.a, c15Var.b, c15Var.c, c15Var.d);
    }

    public static final c15 d(RectF rectF) {
        return new c15(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static void e(byte b2, OutputStream outputStream) {
        byte[] bArr = a;
        outputStream.write(bArr[(b2 & 240) >> 4]);
        outputStream.write(bArr[b2 & 15]);
    }
}
