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

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookInteractiveButtonReply;", "", "id", "", "title", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class WhatsAppWebhookInteractiveButtonReply {
    @NotNull
    private final String id;
    @NotNull
    private final String title;

    public WhatsAppWebhookInteractiveButtonReply(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="title") @NotNull String title) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        this.id = id;
        this.title = title;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final WhatsAppWebhookInteractiveButtonReply copy(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="title") @NotNull String title) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        return new WhatsAppWebhookInteractiveButtonReply(id, title);
    }

    public static /* synthetic */ WhatsAppWebhookInteractiveButtonReply copy$default(WhatsAppWebhookInteractiveButtonReply whatsAppWebhookInteractiveButtonReply, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = whatsAppWebhookInteractiveButtonReply.id;
        }
        if ((n & 2) != 0) {
            string2 = whatsAppWebhookInteractiveButtonReply.title;
        }
        return whatsAppWebhookInteractiveButtonReply.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "WhatsAppWebhookInteractiveButtonReply(id=" + this.id + ", title=" + this.title + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.title.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsAppWebhookInteractiveButtonReply)) {
            return false;
        }
        WhatsAppWebhookInteractiveButtonReply whatsAppWebhookInteractiveButtonReply = (WhatsAppWebhookInteractiveButtonReply)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)whatsAppWebhookInteractiveButtonReply.id)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.title, (Object)whatsAppWebhookInteractiveButtonReply.title);
    }
}

