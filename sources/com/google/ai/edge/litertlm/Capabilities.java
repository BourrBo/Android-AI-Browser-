package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.lw;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\tR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/google/ai/edge/litertlm/Capabilities;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "", "modelPath", "<init>", "(Ljava/lang/String;)V", "Lcom/aibrowser/runtime/nm6;", "checkInitialized", "()V", "", "hasSpeculativeDecodingSupport", "()Z", "supportsThinking", "supportsFunctionCalling", "Lcom/google/ai/edge/litertlm/SupportedModalities;", "inputModalities", "()Lcom/google/ai/edge/litertlm/SupportedModalities;", "Lcom/google/ai/edge/litertlm/SamplerParameters;", "defaultSamplerParams", "()Lcom/google/ai/edge/litertlm/SamplerParameters;", "", "maxVisionTokenBudget", "()I", "close", "", "lock", "Ljava/lang/Object;", "", "handle", "Ljava/lang/Long;", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class Capabilities implements AutoCloseable {
    private volatile Long handle;
    private final Object lock;

    public Capabilities(String str) {
        str.getClass();
        this.lock = new Object();
        long jNativeCreateCapabilities = LiteRtLmJni.INSTANCE.nativeCreateCapabilities(str);
        if (jNativeCreateCapabilities == 0) {
            throw new LiteRtLmJniException("Failed to load capabilities for model: ".concat(str));
        }
        this.handle = Long.valueOf(jNativeCreateCapabilities);
    }

    private final void checkInitialized() {
        if (this.handle != null) {
            return;
        }
        lw.r("Capabilities instance is already closed.");
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            Long l = this.handle;
            if (l != null) {
                LiteRtLmJni.INSTANCE.nativeDeleteCapabilities(l.longValue());
                this.handle = null;
            }
        }
    }

    public final SamplerParameters defaultSamplerParams() {
        SamplerParameters samplerParameters;
        synchronized (this.lock) {
            checkInitialized();
            LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
            Long l = this.handle;
            l.getClass();
            int iNativeSamplerType = liteRtLmJni.nativeSamplerType(l.longValue());
            Long l2 = this.handle;
            l2.getClass();
            float fNativeSamplerTemp = liteRtLmJni.nativeSamplerTemp(l2.longValue());
            Long l3 = this.handle;
            l3.getClass();
            int iNativeSamplerTopK = liteRtLmJni.nativeSamplerTopK(l3.longValue());
            Long l4 = this.handle;
            l4.getClass();
            samplerParameters = new SamplerParameters(iNativeSamplerType, fNativeSamplerTemp, iNativeSamplerTopK, liteRtLmJni.nativeSamplerTopP(l4.longValue()));
        }
        return samplerParameters;
    }

    public final boolean hasSpeculativeDecodingSupport() {
        boolean zNativeHasSpeculativeDecodingSupport;
        synchronized (this.lock) {
            checkInitialized();
            LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
            Long l = this.handle;
            l.getClass();
            zNativeHasSpeculativeDecodingSupport = liteRtLmJni.nativeHasSpeculativeDecodingSupport(l.longValue());
        }
        return zNativeHasSpeculativeDecodingSupport;
    }

    public final SupportedModalities inputModalities() {
        SupportedModalities supportedModalities;
        synchronized (this.lock) {
            checkInitialized();
            LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
            Long l = this.handle;
            l.getClass();
            boolean zNativeSupportsInputModality = liteRtLmJni.nativeSupportsInputModality(l.longValue(), 0);
            Long l2 = this.handle;
            l2.getClass();
            boolean zNativeSupportsInputModality2 = liteRtLmJni.nativeSupportsInputModality(l2.longValue(), 1);
            Long l3 = this.handle;
            l3.getClass();
            boolean zNativeSupportsInputModality3 = liteRtLmJni.nativeSupportsInputModality(l3.longValue(), 2);
            Long l4 = this.handle;
            l4.getClass();
            supportedModalities = new SupportedModalities(zNativeSupportsInputModality, zNativeSupportsInputModality2, zNativeSupportsInputModality3, liteRtLmJni.nativeSupportsInputModality(l4.longValue(), 3));
        }
        return supportedModalities;
    }

    public final int maxVisionTokenBudget() {
        int iNativeMaxVisionTokenBudget;
        synchronized (this.lock) {
            checkInitialized();
            LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
            Long l = this.handle;
            l.getClass();
            iNativeMaxVisionTokenBudget = liteRtLmJni.nativeMaxVisionTokenBudget(l.longValue());
        }
        return iNativeMaxVisionTokenBudget;
    }

    public final boolean supportsFunctionCalling() {
        boolean zNativeSupportsFunctionCalling;
        synchronized (this.lock) {
            checkInitialized();
            LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
            Long l = this.handle;
            l.getClass();
            zNativeSupportsFunctionCalling = liteRtLmJni.nativeSupportsFunctionCalling(l.longValue());
        }
        return zNativeSupportsFunctionCalling;
    }

    public final boolean supportsThinking() {
        boolean zNativeSupportsThinking;
        synchronized (this.lock) {
            checkInitialized();
            LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
            Long l = this.handle;
            l.getClass();
            zNativeSupportsThinking = liteRtLmJni.nativeSupportsThinking(l.longValue());
        }
        return zNativeSupportsThinking;
    }
}
