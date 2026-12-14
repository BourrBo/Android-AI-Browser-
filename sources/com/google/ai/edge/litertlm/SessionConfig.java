package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.qp2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/google/ai/edge/litertlm/SessionConfig;", "", "samplerConfig", "Lcom/google/ai/edge/litertlm/SamplerConfig;", "loraConfig", "Lcom/google/ai/edge/litertlm/LoraConfig;", "<init>", "(Lcom/google/ai/edge/litertlm/SamplerConfig;Lcom/google/ai/edge/litertlm/LoraConfig;)V", "getSamplerConfig", "()Lcom/google/ai/edge/litertlm/SamplerConfig;", "getLoraConfig", "()Lcom/google/ai/edge/litertlm/LoraConfig;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class SessionConfig {
    private final LoraConfig loraConfig;
    private final SamplerConfig samplerConfig;

    public /* synthetic */ SessionConfig(SamplerConfig samplerConfig, LoraConfig loraConfig, int i, ea1 ea1Var) {
        this((i & 1) != 0 ? null : samplerConfig, (i & 2) != 0 ? null : loraConfig);
    }

    public static /* synthetic */ SessionConfig copy$default(SessionConfig sessionConfig, SamplerConfig samplerConfig, LoraConfig loraConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            samplerConfig = sessionConfig.samplerConfig;
        }
        if ((i & 2) != 0) {
            loraConfig = sessionConfig.loraConfig;
        }
        return sessionConfig.copy(samplerConfig, loraConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SamplerConfig getSamplerConfig() {
        return this.samplerConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LoraConfig getLoraConfig() {
        return this.loraConfig;
    }

    public final SessionConfig copy(SamplerConfig samplerConfig, LoraConfig loraConfig) {
        return new SessionConfig(samplerConfig, loraConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionConfig)) {
            return false;
        }
        SessionConfig sessionConfig = (SessionConfig) other;
        return qp2.o(this.samplerConfig, sessionConfig.samplerConfig) && qp2.o(this.loraConfig, sessionConfig.loraConfig);
    }

    public final LoraConfig getLoraConfig() {
        return this.loraConfig;
    }

    public final SamplerConfig getSamplerConfig() {
        return this.samplerConfig;
    }

    public int hashCode() {
        SamplerConfig samplerConfig = this.samplerConfig;
        int iHashCode = (samplerConfig == null ? 0 : samplerConfig.hashCode()) * 31;
        LoraConfig loraConfig = this.loraConfig;
        return iHashCode + (loraConfig != null ? loraConfig.hashCode() : 0);
    }

    public String toString() {
        return "SessionConfig(samplerConfig=" + this.samplerConfig + ", loraConfig=" + this.loraConfig + ")";
    }

    public SessionConfig(SamplerConfig samplerConfig, LoraConfig loraConfig) {
        this.samplerConfig = samplerConfig;
        this.loraConfig = loraConfig;
    }

    public SessionConfig() {
        this(null, null, 3, null);
    }
}
