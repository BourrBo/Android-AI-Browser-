package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.qp2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/google/ai/edge/litertlm/LoraConfig;", "", "loraPath", "", "audioLoraPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLoraPath", "()Ljava/lang/String;", "getAudioLoraPath", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class LoraConfig {
    private final String audioLoraPath;
    private final String loraPath;

    public /* synthetic */ LoraConfig(String str, String str2, int i, ea1 ea1Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ LoraConfig copy$default(LoraConfig loraConfig, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = loraConfig.loraPath;
        }
        if ((i & 2) != 0) {
            str2 = loraConfig.audioLoraPath;
        }
        return loraConfig.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLoraPath() {
        return this.loraPath;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAudioLoraPath() {
        return this.audioLoraPath;
    }

    public final LoraConfig copy(String loraPath, String audioLoraPath) {
        return new LoraConfig(loraPath, audioLoraPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoraConfig)) {
            return false;
        }
        LoraConfig loraConfig = (LoraConfig) other;
        return qp2.o(this.loraPath, loraConfig.loraPath) && qp2.o(this.audioLoraPath, loraConfig.audioLoraPath);
    }

    public final String getAudioLoraPath() {
        return this.audioLoraPath;
    }

    public final String getLoraPath() {
        return this.loraPath;
    }

    public int hashCode() {
        String str = this.loraPath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.audioLoraPath;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return ps4.m("LoraConfig(loraPath=", this.loraPath, ", audioLoraPath=", this.audioLoraPath, ")");
    }

    public LoraConfig(String str, String str2) {
        this.loraPath = str;
        this.audioLoraPath = str2;
    }

    public LoraConfig() {
        this(null, null, 3, null);
    }
}
