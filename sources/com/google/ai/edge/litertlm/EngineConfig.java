package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.qp2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J^\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010!J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\tHÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006'"}, d2 = {"Lcom/google/ai/edge/litertlm/EngineConfig;", "", "modelPath", "", "backend", "Lcom/google/ai/edge/litertlm/Backend;", "visionBackend", "audioBackend", "maxNumTokens", "", "maxNumImages", "cacheDir", "<init>", "(Ljava/lang/String;Lcom/google/ai/edge/litertlm/Backend;Lcom/google/ai/edge/litertlm/Backend;Lcom/google/ai/edge/litertlm/Backend;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getModelPath", "()Ljava/lang/String;", "getBackend", "()Lcom/google/ai/edge/litertlm/Backend;", "getVisionBackend", "getAudioBackend", "getMaxNumTokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxNumImages", "getCacheDir", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Lcom/google/ai/edge/litertlm/Backend;Lcom/google/ai/edge/litertlm/Backend;Lcom/google/ai/edge/litertlm/Backend;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/google/ai/edge/litertlm/EngineConfig;", "equals", "", "other", "hashCode", "toString", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class EngineConfig {
    private final Backend audioBackend;
    private final Backend backend;
    private final String cacheDir;
    private final Integer maxNumImages;
    private final Integer maxNumTokens;
    private final String modelPath;
    private final Backend visionBackend;

    public /* synthetic */ EngineConfig(String str, Backend backend, Backend backend2, Backend backend3, Integer num, Integer num2, String str2, int i, ea1 ea1Var) {
        this(str, (i & 2) != 0 ? new Backend.CPU(null, null, 3, null) : backend, (i & 4) != 0 ? null : backend2, (i & 8) != 0 ? null : backend3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? null : str2);
    }

    public static /* synthetic */ EngineConfig copy$default(EngineConfig engineConfig, String str, Backend backend, Backend backend2, Backend backend3, Integer num, Integer num2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = engineConfig.modelPath;
        }
        if ((i & 2) != 0) {
            backend = engineConfig.backend;
        }
        if ((i & 4) != 0) {
            backend2 = engineConfig.visionBackend;
        }
        if ((i & 8) != 0) {
            backend3 = engineConfig.audioBackend;
        }
        if ((i & 16) != 0) {
            num = engineConfig.maxNumTokens;
        }
        if ((i & 32) != 0) {
            num2 = engineConfig.maxNumImages;
        }
        if ((i & 64) != 0) {
            str2 = engineConfig.cacheDir;
        }
        Integer num3 = num2;
        String str3 = str2;
        Integer num4 = num;
        Backend backend4 = backend2;
        return engineConfig.copy(str, backend, backend4, backend3, num4, num3, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModelPath() {
        return this.modelPath;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Backend getBackend() {
        return this.backend;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Backend getVisionBackend() {
        return this.visionBackend;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Backend getAudioBackend() {
        return this.audioBackend;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getMaxNumTokens() {
        return this.maxNumTokens;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getMaxNumImages() {
        return this.maxNumImages;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCacheDir() {
        return this.cacheDir;
    }

    public final EngineConfig copy(String modelPath, Backend backend, Backend visionBackend, Backend audioBackend, Integer maxNumTokens, Integer maxNumImages, String cacheDir) {
        modelPath.getClass();
        backend.getClass();
        return new EngineConfig(modelPath, backend, visionBackend, audioBackend, maxNumTokens, maxNumImages, cacheDir);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EngineConfig)) {
            return false;
        }
        EngineConfig engineConfig = (EngineConfig) other;
        return qp2.o(this.modelPath, engineConfig.modelPath) && qp2.o(this.backend, engineConfig.backend) && qp2.o(this.visionBackend, engineConfig.visionBackend) && qp2.o(this.audioBackend, engineConfig.audioBackend) && qp2.o(this.maxNumTokens, engineConfig.maxNumTokens) && qp2.o(this.maxNumImages, engineConfig.maxNumImages) && qp2.o(this.cacheDir, engineConfig.cacheDir);
    }

    public final Backend getAudioBackend() {
        return this.audioBackend;
    }

    public final Backend getBackend() {
        return this.backend;
    }

    public final String getCacheDir() {
        return this.cacheDir;
    }

    public final Integer getMaxNumImages() {
        return this.maxNumImages;
    }

    public final Integer getMaxNumTokens() {
        return this.maxNumTokens;
    }

    public final String getModelPath() {
        return this.modelPath;
    }

    public final Backend getVisionBackend() {
        return this.visionBackend;
    }

    public int hashCode() {
        int iHashCode = (this.backend.hashCode() + (this.modelPath.hashCode() * 31)) * 31;
        Backend backend = this.visionBackend;
        int iHashCode2 = (iHashCode + (backend == null ? 0 : backend.hashCode())) * 31;
        Backend backend2 = this.audioBackend;
        int iHashCode3 = (iHashCode2 + (backend2 == null ? 0 : backend2.hashCode())) * 31;
        Integer num = this.maxNumTokens;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxNumImages;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.cacheDir;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        String str = this.modelPath;
        Backend backend = this.backend;
        Backend backend2 = this.visionBackend;
        Backend backend3 = this.audioBackend;
        Integer num = this.maxNumTokens;
        Integer num2 = this.maxNumImages;
        String str2 = this.cacheDir;
        StringBuilder sb = new StringBuilder("EngineConfig(modelPath=");
        sb.append(str);
        sb.append(", backend=");
        sb.append(backend);
        sb.append(", visionBackend=");
        sb.append(backend2);
        sb.append(", audioBackend=");
        sb.append(backend3);
        sb.append(", maxNumTokens=");
        sb.append(num);
        sb.append(", maxNumImages=");
        sb.append(num2);
        sb.append(", cacheDir=");
        return ps4.n(sb, str2, ")");
    }

    public EngineConfig(String str, Backend backend, Backend backend2, Backend backend3, Integer num, Integer num2, String str2) {
        str.getClass();
        backend.getClass();
        this.modelPath = str;
        this.backend = backend;
        this.visionBackend = backend2;
        this.audioBackend = backend3;
        this.maxNumTokens = num;
        this.maxNumImages = num2;
        this.cacheDir = str2;
        if (num != null && num.intValue() <= 0) {
            lw.n("maxNumToken must be positive or null (use the default from model or engine).");
            throw null;
        }
        if (num2 == null || num2.intValue() > 0) {
            return;
        }
        lw.n("maxNumImages must be positive or null (use the default from model or engine).");
        throw null;
    }
}
