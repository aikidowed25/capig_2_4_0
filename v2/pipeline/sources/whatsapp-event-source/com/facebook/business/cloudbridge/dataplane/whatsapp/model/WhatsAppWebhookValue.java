/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.whatsapp.model;

import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookValueMessages;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookValueMetadata;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\bH\u00c6\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0003\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookValue;", "", "messagingProduct", "", "messages", "", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookValueMessages;", "metadata", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookValueMetadata;", "(Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookValueMetadata;)V", "getMessages", "()Ljava/util/List;", "getMessagingProduct", "()Ljava/lang/String;", "getMetadata", "()Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookValueMetadata;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class WhatsAppWebhookValue {
    @NotNull
    private final String messagingProduct;
    @NotNull
    private final List<WhatsAppWebhookValueMessages> messages;
    @NotNull
    private final WhatsAppWebhookValueMetadata metadata;

    public WhatsAppWebhookValue(@JsonProperty(value="messaging_product") @NotNull String messagingProduct, @JsonProperty(value="messages") @NotNull List<WhatsAppWebhookValueMessages> messages, @JsonProperty(value="metadata") @NotNull WhatsAppWebhookValueMetadata metadata) {
        Intrinsics.checkNotNullParameter((Object)messagingProduct, (String)"messagingProduct");
        Intrinsics.checkNotNullParameter(messages, (String)"messages");
        Intrinsics.checkNotNullParameter((Object)metadata, (String)"metadata");
        this.messagingProduct = messagingProduct;
        this.messages = messages;
        this.metadata = metadata;
    }

    @NotNull
    public final String getMessagingProduct() {
        return this.messagingProduct;
    }

    @NotNull
    public final List<WhatsAppWebhookValueMessages> getMessages() {
        return this.messages;
    }

    @NotNull
    public final WhatsAppWebhookValueMetadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final String component1() {
        return this.messagingProduct;
    }

    @NotNull
    public final List<WhatsAppWebhookValueMessages> component2() {
        return this.messages;
    }

    @NotNull
    public final WhatsAppWebhookValueMetadata component3() {
        return this.metadata;
    }

    @NotNull
    public final WhatsAppWebhookValue copy(@JsonProperty(value="messaging_product") @NotNull String messagingProduct, @JsonProperty(value="messages") @NotNull List<WhatsAppWebhookValueMessages> messages, @JsonProperty(value="metadata") @NotNull WhatsAppWebhookValueMetadata metadata) {
        Intrinsics.checkNotNullParameter((Object)messagingProduct, (String)"messagingProduct");
        Intrinsics.checkNotNullParameter(messages, (String)"messages");
        Intrinsics.checkNotNullParameter((Object)metadata, (String)"metadata");
        return new WhatsAppWebhookValue(messagingProduct, messages, metadata);
    }

    public static /* synthetic */ WhatsAppWebhookValue copy$default(WhatsAppWebhookValue whatsAppWebhookValue, String string, List list, WhatsAppWebhookValueMetadata whatsAppWebhookValueMetadata, int n, Object object) {
        if ((n & 1) != 0) {
            string = whatsAppWebhookValue.messagingProduct;
        }
        if ((n & 2) != 0) {
            list = whatsAppWebhookValue.messages;
        }
        if ((n & 4) != 0) {
            whatsAppWebhookValueMetadata = whatsAppWebhookValue.metadata;
        }
        return whatsAppWebhookValue.copy(string, list, whatsAppWebhookValueMetadata);
    }

    @NotNull
    public String toString() {
        return "WhatsAppWebhookValue(messagingProduct=" + this.messagingProduct + ", messages=" + this.messages + ", metadata=" + this.metadata + ")";
    }

    public int hashCode() {
        int result = this.messagingProduct.hashCode();
        result = result * 31 + ((Object)this.messages).hashCode();
        result = result * 31 + this.metadata.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsAppWebhookValue)) {
            return false;
        }
        WhatsAppWebhookValue whatsAppWebhookValue = (WhatsAppWebhookValue)other;
        if (!Intrinsics.areEqual((Object)this.messagingProduct, (Object)whatsAppWebhookValue.messagingProduct)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.messages, whatsAppWebhookValue.messages)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.metadata, (Object)whatsAppWebhookValue.metadata);
    }
}

