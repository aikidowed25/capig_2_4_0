/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.KeywordItem
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.whatsapp;

import com.facebook.business.cloudbridge.dataplane.whatsapp.WhatsAppEventInput;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.KeywordItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/MessageKeywordMatch;", "", "keywordItem", "Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/vos/KeywordItem;", "whatsappEventInput", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/WhatsAppEventInput;", "(Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/vos/KeywordItem;Lcom/facebook/business/cloudbridge/dataplane/whatsapp/WhatsAppEventInput;)V", "getKeywordItem", "()Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/vos/KeywordItem;", "getWhatsappEventInput", "()Lcom/facebook/business/cloudbridge/dataplane/whatsapp/WhatsAppEventInput;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class MessageKeywordMatch {
    @NotNull
    private final KeywordItem keywordItem;
    @NotNull
    private final WhatsAppEventInput whatsappEventInput;

    public MessageKeywordMatch(@NotNull KeywordItem keywordItem, @NotNull WhatsAppEventInput whatsappEventInput) {
        Intrinsics.checkNotNullParameter((Object)keywordItem, (String)"keywordItem");
        Intrinsics.checkNotNullParameter((Object)whatsappEventInput, (String)"whatsappEventInput");
        this.keywordItem = keywordItem;
        this.whatsappEventInput = whatsappEventInput;
    }

    @NotNull
    public final KeywordItem getKeywordItem() {
        return this.keywordItem;
    }

    @NotNull
    public final WhatsAppEventInput getWhatsappEventInput() {
        return this.whatsappEventInput;
    }

    @NotNull
    public final KeywordItem component1() {
        return this.keywordItem;
    }

    @NotNull
    public final WhatsAppEventInput component2() {
        return this.whatsappEventInput;
    }

    @NotNull
    public final MessageKeywordMatch copy(@NotNull KeywordItem keywordItem, @NotNull WhatsAppEventInput whatsappEventInput) {
        Intrinsics.checkNotNullParameter((Object)keywordItem, (String)"keywordItem");
        Intrinsics.checkNotNullParameter((Object)whatsappEventInput, (String)"whatsappEventInput");
        return new MessageKeywordMatch(keywordItem, whatsappEventInput);
    }

    public static /* synthetic */ MessageKeywordMatch copy$default(MessageKeywordMatch messageKeywordMatch, KeywordItem keywordItem, WhatsAppEventInput whatsAppEventInput, int n, Object object) {
        if ((n & 1) != 0) {
            keywordItem = messageKeywordMatch.keywordItem;
        }
        if ((n & 2) != 0) {
            whatsAppEventInput = messageKeywordMatch.whatsappEventInput;
        }
        return messageKeywordMatch.copy(keywordItem, whatsAppEventInput);
    }

    @NotNull
    public String toString() {
        return "MessageKeywordMatch(keywordItem=" + this.keywordItem + ", whatsappEventInput=" + this.whatsappEventInput + ")";
    }

    public int hashCode() {
        int result = this.keywordItem.hashCode();
        result = result * 31 + this.whatsappEventInput.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageKeywordMatch)) {
            return false;
        }
        MessageKeywordMatch messageKeywordMatch = (MessageKeywordMatch)other;
        if (!Intrinsics.areEqual((Object)this.keywordItem, (Object)messageKeywordMatch.keywordItem)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.whatsappEventInput, (Object)messageKeywordMatch.whatsappEventInput);
    }
}

