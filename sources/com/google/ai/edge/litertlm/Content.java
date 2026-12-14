package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.q10;
import com.aibrowser.runtime.qp2;
import com.aibrowser.runtime.zu2;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H ¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/google/ai/edge/litertlm/Content;", "", "<init>", "()V", "Lcom/aibrowser/runtime/zu2;", "toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android", "()Lcom/aibrowser/runtime/zu2;", "toJson", "Text", "ImageBytes", "ImageFile", "AudioBytes", "AudioFile", "ToolResponse", "Lcom/google/ai/edge/litertlm/Content$AudioBytes;", "Lcom/google/ai/edge/litertlm/Content$AudioFile;", "Lcom/google/ai/edge/litertlm/Content$ImageBytes;", "Lcom/google/ai/edge/litertlm/Content$ImageFile;", "Lcom/google/ai/edge/litertlm/Content$Text;", "Lcom/google/ai/edge/litertlm/Content$ToolResponse;", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class Content {

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/google/ai/edge/litertlm/Content$AudioBytes;", "Lcom/google/ai/edge/litertlm/Content;", "", "bytes", "<init>", "([B)V", "Lcom/aibrowser/runtime/zu2;", "toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android", "()Lcom/aibrowser/runtime/zu2;", "toJson", "component1", "()[B", "copy", "([B)Lcom/google/ai/edge/litertlm/Content$AudioBytes;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "[B", "getBytes", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class AudioBytes extends Content {
        private final byte[] bytes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AudioBytes(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.bytes = bArr;
        }

        public static /* synthetic */ AudioBytes copy$default(AudioBytes audioBytes, byte[] bArr, int i, Object obj) {
            if ((i & 1) != 0) {
                bArr = audioBytes.bytes;
            }
            return audioBytes.copy(bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getBytes() {
            return this.bytes;
        }

        public final AudioBytes copy(byte[] bytes) {
            bytes.getClass();
            return new AudioBytes(bytes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AudioBytes) && qp2.o(this.bytes, ((AudioBytes) other).bytes);
        }

        public final byte[] getBytes() {
            return this.bytes;
        }

        public int hashCode() {
            return Arrays.hashCode(this.bytes);
        }

        @Override // com.google.ai.edge.litertlm.Content
        public zu2 toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
            zu2 zu2Var = new zu2();
            zu2Var.e("type", "audio");
            zu2Var.e("blob", q10.a(q10.e, this.bytes));
            return zu2Var;
        }

        public String toString() {
            return ps4.l("AudioBytes(bytes=", Arrays.toString(this.bytes), ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/google/ai/edge/litertlm/Content$AudioFile;", "Lcom/google/ai/edge/litertlm/Content;", "", "absolutePath", "<init>", "(Ljava/lang/String;)V", "Lcom/aibrowser/runtime/zu2;", "toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android", "()Lcom/aibrowser/runtime/zu2;", "toJson", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/google/ai/edge/litertlm/Content$AudioFile;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAbsolutePath", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class AudioFile extends Content {
        private final String absolutePath;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AudioFile(String str) {
            super(null);
            str.getClass();
            this.absolutePath = str;
        }

        public static /* synthetic */ AudioFile copy$default(AudioFile audioFile, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = audioFile.absolutePath;
            }
            return audioFile.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAbsolutePath() {
            return this.absolutePath;
        }

        public final AudioFile copy(String absolutePath) {
            absolutePath.getClass();
            return new AudioFile(absolutePath);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AudioFile) && qp2.o(this.absolutePath, ((AudioFile) other).absolutePath);
        }

        public final String getAbsolutePath() {
            return this.absolutePath;
        }

        public int hashCode() {
            return this.absolutePath.hashCode();
        }

        @Override // com.google.ai.edge.litertlm.Content
        public zu2 toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
            zu2 zu2Var = new zu2();
            zu2Var.e("type", "audio");
            zu2Var.e("path", this.absolutePath);
            return zu2Var;
        }

        public String toString() {
            return ps4.l("AudioFile(absolutePath=", this.absolutePath, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/google/ai/edge/litertlm/Content$ImageBytes;", "Lcom/google/ai/edge/litertlm/Content;", "", "bytes", "<init>", "([B)V", "Lcom/aibrowser/runtime/zu2;", "toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android", "()Lcom/aibrowser/runtime/zu2;", "toJson", "component1", "()[B", "copy", "([B)Lcom/google/ai/edge/litertlm/Content$ImageBytes;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "[B", "getBytes", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class ImageBytes extends Content {
        private final byte[] bytes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageBytes(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.bytes = bArr;
        }

        public static /* synthetic */ ImageBytes copy$default(ImageBytes imageBytes, byte[] bArr, int i, Object obj) {
            if ((i & 1) != 0) {
                bArr = imageBytes.bytes;
            }
            return imageBytes.copy(bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getBytes() {
            return this.bytes;
        }

        public final ImageBytes copy(byte[] bytes) {
            bytes.getClass();
            return new ImageBytes(bytes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ImageBytes) && qp2.o(this.bytes, ((ImageBytes) other).bytes);
        }

        public final byte[] getBytes() {
            return this.bytes;
        }

        public int hashCode() {
            return Arrays.hashCode(this.bytes);
        }

        @Override // com.google.ai.edge.litertlm.Content
        public zu2 toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
            zu2 zu2Var = new zu2();
            zu2Var.e("type", "image");
            zu2Var.e("blob", q10.a(q10.e, this.bytes));
            return zu2Var;
        }

        public String toString() {
            return ps4.l("ImageBytes(bytes=", Arrays.toString(this.bytes), ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/google/ai/edge/litertlm/Content$ImageFile;", "Lcom/google/ai/edge/litertlm/Content;", "", "absolutePath", "<init>", "(Ljava/lang/String;)V", "Lcom/aibrowser/runtime/zu2;", "toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android", "()Lcom/aibrowser/runtime/zu2;", "toJson", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/google/ai/edge/litertlm/Content$ImageFile;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAbsolutePath", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class ImageFile extends Content {
        private final String absolutePath;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageFile(String str) {
            super(null);
            str.getClass();
            this.absolutePath = str;
        }

        public static /* synthetic */ ImageFile copy$default(ImageFile imageFile, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = imageFile.absolutePath;
            }
            return imageFile.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAbsolutePath() {
            return this.absolutePath;
        }

        public final ImageFile copy(String absolutePath) {
            absolutePath.getClass();
            return new ImageFile(absolutePath);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ImageFile) && qp2.o(this.absolutePath, ((ImageFile) other).absolutePath);
        }

        public final String getAbsolutePath() {
            return this.absolutePath;
        }

        public int hashCode() {
            return this.absolutePath.hashCode();
        }

        @Override // com.google.ai.edge.litertlm.Content
        public zu2 toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
            zu2 zu2Var = new zu2();
            zu2Var.e("type", "image");
            zu2Var.e("path", this.absolutePath);
            return zu2Var;
        }

        public String toString() {
            return ps4.l("ImageFile(absolutePath=", this.absolutePath, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/google/ai/edge/litertlm/Content$Text;", "Lcom/google/ai/edge/litertlm/Content;", "", "text", "<init>", "(Ljava/lang/String;)V", "Lcom/aibrowser/runtime/zu2;", "toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android", "()Lcom/aibrowser/runtime/zu2;", "toJson", "toString", "()Ljava/lang/String;", "component1", "copy", "(Ljava/lang/String;)Lcom/google/ai/edge/litertlm/Content$Text;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Text extends Content {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(String str) {
            super(null);
            str.getClass();
            this.text = str;
        }

        public static /* synthetic */ Text copy$default(Text text, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = text.text;
            }
            return text.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Text copy(String text) {
            text.getClass();
            return new Text(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Text) && qp2.o(this.text, ((Text) other).text);
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @Override // com.google.ai.edge.litertlm.Content
        public zu2 toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
            zu2 zu2Var = new zu2();
            zu2Var.e("type", "text");
            zu2Var.e("text", this.text);
            return zu2Var;
        }

        public String toString() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0010¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/google/ai/edge/litertlm/Content$ToolResponse;", "Lcom/google/ai/edge/litertlm/Content;", "", "name", "", "response", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lcom/aibrowser/runtime/zu2;", "toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android", "()Lcom/aibrowser/runtime/zu2;", "toJson", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Object;", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/ai/edge/litertlm/Content$ToolResponse;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "Ljava/lang/Object;", "getResponse", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class ToolResponse extends Content {
        private final String name;
        private final Object response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToolResponse(String str, Object obj) {
            super(null);
            str.getClass();
            this.name = str;
            this.response = obj;
        }

        public static /* synthetic */ ToolResponse copy$default(ToolResponse toolResponse, String str, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                str = toolResponse.name;
            }
            if ((i & 2) != 0) {
                obj = toolResponse.response;
            }
            return toolResponse.copy(str, obj);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Object getResponse() {
            return this.response;
        }

        public final ToolResponse copy(String name, Object response) {
            name.getClass();
            return new ToolResponse(name, response);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolResponse)) {
                return false;
            }
            ToolResponse toolResponse = (ToolResponse) other;
            return qp2.o(this.name, toolResponse.name) && qp2.o(this.response, toolResponse.response);
        }

        public final String getName() {
            return this.name;
        }

        public final Object getResponse() {
            return this.response;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Object obj = this.response;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        @Override // com.google.ai.edge.litertlm.Content
        public zu2 toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
            zu2 zu2Var = new zu2();
            zu2Var.e("type", "tool_response");
            zu2Var.e("name", this.name);
            zu2Var.c("response", JsonConvertersKt.toJsonElement(this.response));
            return zu2Var;
        }

        public String toString() {
            return "ToolResponse(name=" + this.name + ", response=" + this.response + ")";
        }
    }

    public /* synthetic */ Content(ea1 ea1Var) {
        this();
    }

    public abstract zu2 toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android();

    private Content() {
    }
}
