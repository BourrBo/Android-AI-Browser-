package com.google.android.libraries.vision.visionkit.pipeline.alt;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.Keep;
import com.aibrowser.runtime.c17;
import com.aibrowser.runtime.e87;
import com.aibrowser.runtime.oa;
import com.aibrowser.runtime.pc8;
import com.aibrowser.runtime.tg7;
import com.aibrowser.runtime.yf7;
import com.google.android.apps.common.proguard.UsedByNative;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
class NativePipelineImpl implements c17 {
    public yf7 k;
    public a l;
    public a m;
    public a n;

    public NativePipelineImpl(a aVar, a aVar2, a aVar3, yf7 yf7Var) {
        this.l = aVar;
        this.m = aVar2;
        this.n = aVar3;
        this.k = yf7Var;
    }

    @Override // com.aibrowser.runtime.c17
    public final void c() {
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
    }

    @Override // com.aibrowser.runtime.c17
    public native void close(long j, long j2, long j3, long j4, long j5);

    @Keep
    @UsedByNative("pipeline_jni.cc")
    public void closeFileDescriptor(int i) {
        this.n.getClass();
        Log.w("VKP", "closeFileDescriptor called but is not available for this pipeline. Ignoring call.");
    }

    @Override // com.aibrowser.runtime.c17
    public native long initialize(byte[] bArr, long j, long j2, long j3, long j4, long j5);

    @Override // com.aibrowser.runtime.c17
    public native long initializeFrameBufferReleaseCallback(long j);

    @Override // com.aibrowser.runtime.c17
    public native long initializeFrameManager();

    @Override // com.aibrowser.runtime.c17
    public native long initializeIsolationCallback();

    @Override // com.aibrowser.runtime.c17
    public native long initializeResultsCallback();

    @Keep
    @UsedByNative("pipeline_jni.cc")
    public void onReleaseAtTimestampUs(long j) {
        oa oaVar = this.l.a;
        synchronized (oaVar) {
            ((HashMap) oaVar.m).remove(Long.valueOf(j));
        }
    }

    @Keep
    @UsedByNative("pipeline_jni.cc")
    public void onResult(byte[] bArr) {
        try {
            e87 e87VarP = e87.p(bArr, this.k);
            a aVar = this.m;
            aVar.getClass();
            String strConcat = "Pipeline received results: ".concat(String.valueOf(e87VarP));
            if (Log.isLoggable("VisionKit", 4)) {
                Log.i("VisionKit", pc8.a(strConcat, aVar));
            }
        } catch (tg7 e) {
            if (Log.isLoggable("VisionKit", 6)) {
                Log.e("VisionKit", "Error in result from JNI layer", e);
            }
        }
    }

    @Keep
    @UsedByNative("pipeline_jni.cc")
    public int openFileDescriptor(String str) {
        this.n.getClass();
        Log.w("VKP", "openFileDescriptor called but is not available for this pipeline. Ignoring call.");
        return -1;
    }

    @Override // com.aibrowser.runtime.c17
    public native byte[] process(long j, long j2, long j3, byte[] bArr, int i, int i2, int i3, int i4);

    @Override // com.aibrowser.runtime.c17
    public native byte[] processBitmap(long j, long j2, Bitmap bitmap, int i, int i2, int i3, int i4);

    @Override // com.aibrowser.runtime.c17
    public native byte[] processYuvFrame(long j, long j2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2, int i3, int i4, int i5, int i6);

    @Override // com.aibrowser.runtime.c17
    public native void start(long j);

    @Override // com.aibrowser.runtime.c17
    public native boolean stop(long j);

    @Override // com.aibrowser.runtime.c17
    public native void waitUntilIdle(long j);
}
