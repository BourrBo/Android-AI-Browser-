package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kf0 implements yx1 {
    public final /* synthetic */ byte a;
    public final a74 b;
    public final Object c;

    public /* synthetic */ kf0(Object obj, a74 a74Var, byte b) {
        this.a = b;
        this.c = obj;
        this.b = a74Var;
    }

    @Override // com.aibrowser.runtime.yx1
    public final Object a(ss1 ss1Var) {
        byte b = this.a;
        j51 j51Var = j51.l;
        Object obj = this.c;
        a74 a74Var = this.b;
        switch (b) {
            case 0:
                id0 id0Var = new id0();
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                id0Var.j0(bArr.length, bArr);
                return new rw5(new sw5(id0Var, a74Var.f, null), null, j51Var);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                return new rw5(new sw5(new oz4(new nf0(byteBuffer)), a74Var.f, new of0(byteBuffer)), null, j51Var);
            default:
                Drawable bitmapDrawable = (Drawable) obj;
                Bitmap.Config[] configArr = dp6.a;
                boolean z = bitmapDrawable instanceof VectorDrawable;
                if (z) {
                    bitmapDrawable = new BitmapDrawable(a74Var.a.getResources(), lg8.a(bitmapDrawable, bj2.a(a74Var), a74Var.b, a74Var.c, (jt5) ji8.b(a74Var, aj2.b), a74Var.d == rr4.l));
                }
                return new pi2(gl8.b(bitmapDrawable), z, j51Var);
        }
    }
}
