package com.google.android.libraries.vision.visionkit.pipeline.alt;

import android.graphics.Bitmap;
import android.util.Log;
import com.aibrowser.runtime.c17;
import com.aibrowser.runtime.dg7;
import com.aibrowser.runtime.e87;
import com.aibrowser.runtime.gh7;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.m77;
import com.aibrowser.runtime.oa;
import com.aibrowser.runtime.pb5;
import com.aibrowser.runtime.pc8;
import com.aibrowser.runtime.rb7;
import com.aibrowser.runtime.tb7;
import com.aibrowser.runtime.tg7;
import com.aibrowser.runtime.w67;
import com.aibrowser.runtime.y77;
import com.aibrowser.runtime.yf7;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public final oa a;
    public final c17 b;
    public long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final yf7 h;

    public a(m77 m77Var) {
        c17 nativePipelineImpl;
        yf7 yf7VarB;
        yf7 yf7Var = yf7.a;
        if (yf7Var == null) {
            synchronized (yf7.class) {
                try {
                    yf7VarB = yf7.a;
                    if (yf7VarB == null) {
                        gh7 gh7Var = gh7.c;
                        yf7VarB = dg7.b();
                        yf7.a = yf7VarB;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            yf7Var = yf7VarB;
        }
        if (yf7Var == null) {
            gh7 gh7Var2 = gh7.c;
            yf7Var = yf7.b;
        }
        if (m77Var.t()) {
            nativePipelineImpl = new pb5((byte) 4);
            this.b = nativePipelineImpl;
        } else if (m77Var.s()) {
            nativePipelineImpl = new NativePipelineImpl(this, this, this, yf7Var);
            this.b = nativePipelineImpl;
        } else {
            nativePipelineImpl = new NativePipelineImpl(this, this, this, yf7Var);
            System.loadLibrary("mlkit_google_ocr_pipeline");
            this.b = nativePipelineImpl;
        }
        c17 c17Var = nativePipelineImpl;
        if (m77Var.u()) {
            this.a = new oa(m77Var.o());
        } else {
            this.a = new oa(10);
        }
        this.h = yf7Var;
        long jInitializeFrameManager = c17Var.initializeFrameManager();
        this.d = jInitializeFrameManager;
        long jInitializeFrameBufferReleaseCallback = c17Var.initializeFrameBufferReleaseCallback(jInitializeFrameManager);
        this.e = jInitializeFrameBufferReleaseCallback;
        long jInitializeResultsCallback = c17Var.initializeResultsCallback();
        this.f = jInitializeResultsCallback;
        long jInitializeIsolationCallback = c17Var.initializeIsolationCallback();
        this.g = jInitializeIsolationCallback;
        this.c = c17Var.initialize(m77Var.b(), jInitializeFrameBufferReleaseCallback, jInitializeResultsCallback, jInitializeIsolationCallback, 0L, 0L);
    }

    public final tb7 a(w67 w67Var) {
        if (this.c == 0) {
            lw.r("Pipeline has been closed or was not initialized");
            return null;
        }
        oa oaVar = this.a;
        long j = w67Var.b;
        synchronized (oaVar) {
            if (((HashMap) oaVar.m).size() == oaVar.l) {
                String str = "Buffer is full. Drop frame " + j;
                if (Log.isLoggable("VisionKit", 5)) {
                    Log.w("VisionKit", pc8.a(str, oaVar));
                }
            } else {
                ((HashMap) oaVar.m).put(Long.valueOf(j), w67Var);
                c17 c17Var = this.b;
                long j2 = this.c;
                long j3 = this.d;
                long j4 = w67Var.b;
                byte[] bArr = w67Var.a;
                y77 y77Var = w67Var.c;
                byte[] bArrProcess = c17Var.process(j2, j3, j4, bArr, y77Var.a, y77Var.b, 1, w67Var.d - 1);
                if (bArrProcess != null) {
                    try {
                        return tb7.d(e87.p(bArrProcess, this.h));
                    } catch (tg7 e) {
                        throw new IllegalStateException("Could not parse results", e);
                    }
                }
            }
        }
        return rb7.k;
    }

    public final tb7 b(long j, Bitmap bitmap, int i) {
        if (this.c == 0) {
            lw.r("Pipeline has been closed or was not initialized");
            return null;
        }
        if (bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
            lw.n("Unsupported bitmap config ".concat(String.valueOf(bitmap.getConfig())));
            return null;
        }
        byte[] bArrProcessBitmap = this.b.processBitmap(this.c, j, bitmap, bitmap.getWidth(), bitmap.getHeight(), 0, i - 1);
        if (bArrProcessBitmap == null) {
            return rb7.k;
        }
        try {
            return tb7.d(e87.p(bArrProcessBitmap, this.h));
        } catch (tg7 e) {
            throw new IllegalStateException("Could not parse results", e);
        }
    }

    public final tb7 c(long j, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2, int i3, int i4, int i5, int i6) {
        if (this.c == 0) {
            lw.r("Pipeline has been closed or was not initialized");
            return null;
        }
        if (!byteBuffer.isDirect() || !byteBuffer2.isDirect() || !byteBuffer3.isDirect()) {
            lw.r("Byte buffers are not direct.");
            return null;
        }
        byte[] bArrProcessYuvFrame = this.b.processYuvFrame(this.c, j, byteBuffer, byteBuffer2, byteBuffer3, i, i2, i3, i4, i5, i6 - 1);
        if (bArrProcessYuvFrame == null) {
            return rb7.k;
        }
        try {
            return tb7.d(e87.p(bArrProcessYuvFrame, this.h));
        } catch (tg7 e) {
            throw new IllegalStateException("Could not parse results", e);
        }
    }
}
