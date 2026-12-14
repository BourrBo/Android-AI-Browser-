package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pb5 implements c17, bh7, rs8, cg6 {
    public final /* synthetic */ byte k;

    public pb5(ci3 ci3Var) {
        this.k = (byte) 0;
        String str = ci3.d;
        new ConcurrentHashMap(3, 1.0f, 2);
    }

    @Override // com.aibrowser.runtime.bh7
    public ih7 a(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // com.aibrowser.runtime.cg6
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // com.aibrowser.runtime.bh7
    public boolean b(Class cls) {
        return false;
    }

    @Override // com.aibrowser.runtime.rs8
    public Object d(Object obj) {
        switch (this.k) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                it8 it8Var = (it8) obj;
                x56 x56Var = new x56(it8Var.k, it8Var.l, it8Var.m, it8Var.n, null);
                List arrayList = it8Var.q;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                md8.b(arrayList, new nb5((byte) 6));
                return x56Var;
            default:
                ve8 ve8Var = (ve8) obj;
                tw7 tw7Var = ve8Var.l;
                String str = ve8Var.q;
                List listD = gd8.d(tw7Var);
                String str2 = ve8Var.o;
                if (be8.c(str2)) {
                    str2 = "";
                }
                String str3 = str2;
                Rect rectC = gd8.c(listD);
                if (be8.c(str)) {
                    str = "und";
                }
                String str4 = str;
                md8.b(Arrays.asList(ve8Var.k), new ce5());
                float f = ve8Var.l.o;
                return new y56(str3, rectC, listD, str4, null);
        }
    }

    @Override // com.aibrowser.runtime.c17
    public long initialize(byte[] bArr, long j, long j2, long j3, long j4, long j5) {
        return 1L;
    }

    @Override // com.aibrowser.runtime.c17
    public long initializeFrameBufferReleaseCallback(long j) {
        return 1L;
    }

    @Override // com.aibrowser.runtime.c17
    public long initializeFrameManager() {
        return 1L;
    }

    @Override // com.aibrowser.runtime.c17
    public long initializeIsolationCallback() {
        return 1L;
    }

    @Override // com.aibrowser.runtime.c17
    public long initializeResultsCallback() {
        return 1L;
    }

    @Override // com.aibrowser.runtime.c17
    public byte[] process(long j, long j2, long j3, byte[] bArr, int i, int i2, int i3, int i4) {
        return e87.o().b();
    }

    @Override // com.aibrowser.runtime.c17
    public byte[] processBitmap(long j, long j2, Bitmap bitmap, int i, int i2, int i3, int i4) {
        return e87.o().b();
    }

    @Override // com.aibrowser.runtime.c17
    public byte[] processYuvFrame(long j, long j2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2, int i3, int i4, int i5, int i6) {
        return e87.o().b();
    }

    @Override // com.aibrowser.runtime.c17
    public boolean stop(long j) {
        return true;
    }

    public /* synthetic */ pb5(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.c17
    public void c() {
    }

    @Override // com.aibrowser.runtime.c17
    public void start(long j) {
    }

    @Override // com.aibrowser.runtime.c17
    public void waitUntilIdle(long j) {
    }

    @Override // com.aibrowser.runtime.c17
    public void close(long j, long j2, long j3, long j4, long j5) {
    }
}
