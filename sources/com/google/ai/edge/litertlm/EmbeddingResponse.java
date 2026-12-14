package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ps4;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000b\u001a\u00020\fH\u0096\u0080\u0004J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/google/ai/edge/litertlm/EmbeddingResponse;", "", "embedding", "", "<init>", "([F)V", "getEmbedding", "()[F", "equals", "", "other", "hashCode", "", "component1", "copy", "toString", "", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class EmbeddingResponse {
    private final float[] embedding;

    public EmbeddingResponse(float[] fArr) {
        fArr.getClass();
        this.embedding = fArr;
    }

    public static /* synthetic */ EmbeddingResponse copy$default(EmbeddingResponse embeddingResponse, float[] fArr, int i, Object obj) {
        if ((i & 1) != 0) {
            fArr = embeddingResponse.embedding;
        }
        return embeddingResponse.copy(fArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float[] getEmbedding() {
        return this.embedding;
    }

    public final EmbeddingResponse copy(float[] embedding) {
        embedding.getClass();
        return new EmbeddingResponse(embedding);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof EmbeddingResponse) {
            return Arrays.equals(this.embedding, ((EmbeddingResponse) other).embedding);
        }
        return false;
    }

    public final float[] getEmbedding() {
        return this.embedding;
    }

    public int hashCode() {
        return Arrays.hashCode(this.embedding);
    }

    public String toString() {
        return ps4.l("EmbeddingResponse(embedding=", Arrays.toString(this.embedding), ")");
    }
}
