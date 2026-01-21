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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookInteractiveListReply;", "", "id", "", "title", "description", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getId", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class WhatsAppWebhookInteractiveListReply {
    @NotNull
    private final String id;
    @NotNull
    private final String title;
    @NotNull
    private final String description;

    public WhatsAppWebhookInteractiveListReply(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="title") @NotNull String title, @JsonProperty(value="description") @NotNull String description) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        this.id = id;
        this.title = title;
        this.description = description;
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
    public final String getDescription() {
        return this.description;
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
    public final String component3() {
        return this.description;
    }

    @NotNull
    public final WhatsAppWebhookInteractiveListReply copy(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="title") @NotNull String title, @JsonProperty(value="description") @NotNull String description) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        return new WhatsAppWebhookInteractiveListReply(id, title, description);
    }

    public static /* synthetic */ WhatsAppWebhookInteractiveListReply copy$default(WhatsAppWebhookInteractiveListReply whatsAppWebhookInteractiveListReply, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = whatsAppWebhookInteractiveListReply.id;
        }
        if ((n & 2) != 0) {
            string2 = whatsAppWebhookInteractiveListReply.title;
        }
        if ((n & 4) != 0) {
            string3 = whatsAppWebhookInteractiveListReply.description;
        }
        return whatsAppWebhookInteractiveListReply.copy(string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "WhatsAppWebhookInteractiveListReply(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.title.hashCode();
        result = result * 31 + this.description.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsAppWebhookInteractiveListReply)) {
            return false;
        }
        WhatsAppWebhookInteractiveListReply whatsAppWebhookInteractiveListReply = (WhatsAppWebhookInteractiveListReply)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)whatsAppWebhookInteractiveListReply.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.title, (Object)whatsAppWebhookInteractiveListReply.title)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.description, (Object)whatsAppWebhookInteractiveListReply.description);
    }
}

