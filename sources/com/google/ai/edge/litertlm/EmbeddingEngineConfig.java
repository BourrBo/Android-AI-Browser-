package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.qp2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bk\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u001a\u0002\b\u000f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0018Jl\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010%J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\nHÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0015\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018¨\u0006+"}, d2 = {"Lcom/google/ai/edge/litertlm/EmbeddingEngineConfig;", "", "modelPath", "", "backend", "Lcom/google/ai/edge/litertlm/Backend;", "visionBackend", "audioBackend", "cacheDir", "modelFd", "", "maxInputLength", "visionTokensPerImage", "<init>", "(Ljava/lang/String;Lcom/google/ai/edge/litertlm/Backend;Lcom/google/ai/edge/litertlm/Backend;Lcom/google/ai/edge/litertlm/Backend;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lkotlin/jvm/JvmOverloads;", "getModelPath", "()Ljava/lang/String;", "getBackend", "()Lcom/google/ai/edge/litertlm/Backend;", "getVisionBackend", "getAudioBackend", "getCacheDir", "getModelFd", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxInputLength", "getVisionTokensPerImage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lcom/google/ai/edge/litertlm/Backend;Lcom/google/ai/edge/litertlm/Backend;Lcom/google/ai/edge/litertlm/Backend;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/google/ai/edge/litertlm/EmbeddingEngineConfig;", "equals", "", "other", "hashCode", "toString", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class EmbeddingEngineConfig {
    private final Backend audioBackend;
    private final Backend backend;
    private final String cacheDir;
    private final Integer maxInputLength;
    private final Integer modelFd;
    private final String modelPath;
    private final Backend visionBackend;
    private final Integer visionTokensPerImage;

    public EmbeddingEngineConfig(String str, Backend backend, Backend backend2, Backend backend3, String str2, Integer num, Integer num2, Integer num3) {
        backend.getClass();
        this.modelPath = str;
        this.backend = backend;
        this.visionBackend = backend2;
        this.audioBackend = backend3;
        this.cacheDir = str2;
        this.modelFd = num;
        this.maxInputLength = num2;
        this.visionTokensPerImage = num3;
        boolean z = false;
        boolean z2 = !(str == null || str.length() == 0);
        if (num != null && num.intValue() >= 0) {
            z = true;
        }
        if (z ^ z2) {
            return;
        }
        lw.n("Either model path or model file descriptor must be specified, but not both.");
        throw null;
    }

    public static /* synthetic */ EmbeddingEngineConfig copy$default(EmbeddingEngineConfig embeddingEngineConfig, String str, Backend backend, Backend backend2, Backend backend3, String str2, Integer num, Integer num2, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = embeddingEngineConfig.modelPath;
        }
        if ((i & 2) != 0) {
            backend = embeddingEngineConfig.backend;
        }
        if ((i & 4) != 0) {
            backend2 = embeddingEngineConfig.visionBackend;
        }
        if ((i & 8) != 0) {
            backend3 = embeddingEngineConfig.audioBackend;
        }
        if ((i & 16) != 0) {
            str2 = embeddingEngineConfig.cacheDir;
        }
        if ((i & 32) != 0) {
            num = embeddingEngineConfig.modelFd;
        }
        if ((i & 64) != 0) {
            num2 = embeddingEngineConfig.maxInputLength;
        }
        if ((i & 128) != 0) {
            num3 = embeddingEngineConfig.visionTokensPerImage;
        }
        Integer num4 = num2;
        Integer num5 = num3;
        String str3 = str2;
        Integer num6 = num;
        return embeddingEngineConfig.copy(str, backend, backend2, backend3, str3, num6, num4, num5);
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
    public final String getCacheDir() {
        return this.cacheDir;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getModelFd() {
        return this.modelFd;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMaxInputLength() {
        return this.maxInputLength;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getVisionTokensPerImage() {
        return this.visionTokensPerImage;
    }

    public final EmbeddingEngineConfig copy(String modelPath, Backend backend, Backend visionBackend, Backend audioBackend, String cacheDir, Integer modelFd, Integer maxInputLength, Integer visionTokensPerImage) {
        backend.getClass();
        return new EmbeddingEngineConfig(modelPath, backend, visionBackend, audioBackend, cacheDir, modelFd, maxInputLength, visionTokensPerImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmbeddingEngineConfig)) {
            return false;
        }
        EmbeddingEngineConfig embeddingEngineConfig = (EmbeddingEngineConfig) other;
        return qp2.o(this.modelPath, embeddingEngineConfig.modelPath) && qp2.o(this.backend, embeddingEngineConfig.backend) && qp2.o(this.visionBackend, embeddingEngineConfig.visionBackend) && qp2.o(this.audioBackend, embeddingEngineConfig.audioBackend) && qp2.o(this.cacheDir, embeddingEngineConfig.cacheDir) && qp2.o(this.modelFd, embeddingEngineConfig.modelFd) && qp2.o(this.maxInputLength, embeddingEngineConfig.maxInputLength) && qp2.o(this.visionTokensPerImage, embeddingEngineConfig.visionTokensPerImage);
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

    public final Integer getMaxInputLength() {
        return this.maxInputLength;
    }

    public final Integer getModelFd() {
        return this.modelFd;
    }

    public final String getModelPath() {
        return this.modelPath;
    }

    public final Backend getVisionBackend() {
        return this.visionBackend;
    }

    public final Integer getVisionTokensPerImage() {
        return this.visionTokensPerImage;
    }

    public int hashCode() {
        String str = this.modelPath;
        int iHashCode = (this.backend.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        Backend backend = this.visionBackend;
        int iHashCode2 = (iHashCode + (backend == null ? 0 : backend.hashCode())) * 31;
        Backend backend2 = this.audioBackend;
        int iHashCode3 = (iHashCode2 + (backend2 == null ? 0 : backend2.hashCode())) * 31;
        String str2 = this.cacheDir;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.modelFd;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxInputLength;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.visionTokensPerImage;
        return iHashCode6 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "EmbeddingEngineConfig(modelPath=" + this.modelPath + ", backend=" + this.backend + ", visionBackend=" + this.visionBackend + ", audioBackend=" + this.audioBackend + ", cacheDir=" + this.cacheDir + ", modelFd=" + this.modelFd + ", maxInputLength=" + this.maxInputLength + ", visionTokensPerImage=" + this.visionTokensPerImage + ")";
    }

    public EmbeddingEngineConfig(String str) {
        this(str, null, null, null, null, null, null, null, 254, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmbeddingEngineConfig(String str, Backend backend) {
        this(str, backend, null, null, null, null, null, null, 252, null);
        backend.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmbeddingEngineConfig(String str, Backend backend, Backend backend2) {
        this(str, backend, backend2, null, null, null, null, null, 248, null);
        backend.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmbeddingEngineConfig(String str, Backend backend, Backend backend2, Backend backend3) {
        this(str, backend, backend2, backend3, null, null, null, null, 240, null);
        backend.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmbeddingEngineConfig(String str, Backend backend, Backend backend2, Backend backend3, String str2) {
        this(str, backend, backend2, backend3, str2, null, null, null, 224, null);
        backend.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmbeddingEngineConfig(String str, Backend backend, Backend backend2, Backend backend3, String str2, Integer num) {
        this(str, backend, backend2, backend3, str2, num, null, null, 192, null);
        backend.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmbeddingEngineConfig(String str, Backend backend, Backend backend2, Backend backend3, String str2, Integer num, Integer num2) {
        this(str, backend, backend2, backend3, str2, num, num2, null, 128, null);
        backend.getClass();
    }

    public EmbeddingEngineConfig() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public /* synthetic */ EmbeddingEngineConfig(String str, Backend backend, Backend backend2, Backend backend3, String str2, Integer num, Integer num2, Integer num3, int i, ea1 ea1Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? new Backend.CPU(null, null, 3, null) : backend, (i & 4) != 0 ? null : backend2, (i & 8) != 0 ? null : backend3, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : num3);
    }
}
