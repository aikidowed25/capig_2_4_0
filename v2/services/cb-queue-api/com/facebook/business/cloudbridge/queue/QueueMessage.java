/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.queue;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/queue/QueueMessage;", "", "payload", "", "messageId", "deliveryAttempt", "", "attributeMap", "", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V", "getAttributeMap", "()Ljava/util/Map;", "getDeliveryAttempt", "()I", "getMessageId", "()Ljava/lang/String;", "getPayload", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.services.cb-queue-api.jar-java17"})
public final class QueueMessage {
    @NotNull
    private final String payload;
    @NotNull
    private final String messageId;
    private final int deliveryAttempt;
    @NotNull
    private final Map<String, String> attributeMap;

    public QueueMessage(@NotNull String payload, @NotNull String messageId, int deliveryAttempt, @NotNull Map<String, String> attributeMap) {
        Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
        Intrinsics.checkNotNullParameter((Object)messageId, (String)"messageId");
        Intrinsics.checkNotNullParameter(attributeMap, (String)"attributeMap");
        this.payload = payload;
        this.messageId = messageId;
        this.deliveryAttempt = deliveryAttempt;
        this.attributeMap = attributeMap;
    }

    public /* synthetic */ QueueMessage(String string, String string2, int n, Map map, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 4) != 0) {
            n = 1;
        }
        if ((n2 & 8) != 0) {
            map = MapsKt.emptyMap();
        }
        this(string, string2, n, map);
    }

    @NotNull
    public final String getPayload() {
        return this.payload;
    }

    @NotNull
    public final String getMessageId() {
        return this.messageId;
    }

    public final int getDeliveryAttempt() {
        return this.deliveryAttempt;
    }

    @NotNull
    public final Map<String, String> getAttributeMap() {
        return this.attributeMap;
    }

    @NotNull
    public final String component1() {
        return this.payload;
    }

    @NotNull
    public final String component2() {
        return this.messageId;
    }

    public final int component3() {
        return this.deliveryAttempt;
    }

    @NotNull
    public final Map<String, String> component4() {
        return this.attributeMap;
    }

    @NotNull
    public final QueueMessage copy(@NotNull String payload, @NotNull String messageId, int deliveryAttempt, @NotNull Map<String, String> attributeMap) {
        Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
        Intrinsics.checkNotNullParameter((Object)messageId, (String)"messageId");
        Intrinsics.checkNotNullParameter(attributeMap, (String)"attributeMap");
        return new QueueMessage(payload, messageId, deliveryAttempt, attributeMap);
    }

    public static /* synthetic */ QueueMessage copy$default(QueueMessage queueMessage, String string, String string2, int n, Map map, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = queueMessage.payload;
        }
        if ((n2 & 2) != 0) {
            string2 = queueMessage.messageId;
        }
        if ((n2 & 4) != 0) {
            n = queueMessage.deliveryAttempt;
        }
        if ((n2 & 8) != 0) {
            map = queueMessage.attributeMap;
        }
        return queueMessage.copy(string, string2, n, map);
    }

    @NotNull
    public String toString() {
        return "QueueMessage(payload=" + this.payload + ", messageId=" + this.messageId + ", deliveryAttempt=" + this.deliveryAttempt + ", attributeMap=" + this.attributeMap + ")";
    }

    public int hashCode() {
        int result = this.payload.hashCode();
        result = result * 31 + this.messageId.hashCode();
        result = result * 31 + Integer.hashCode(this.deliveryAttempt);
        result = result * 31 + ((Object)this.attributeMap).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueueMessage)) {
            return false;
        }
        QueueMessage queueMessage = (QueueMessage)other;
        if (!Intrinsics.areEqual((Object)this.payload, (Object)queueMessage.payload)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.messageId, (Object)queueMessage.messageId)) {
            return false;
        }
        if (this.deliveryAttempt != queueMessage.deliveryAttempt) {
            return false;
        }
        return Intrinsics.areEqual(this.attributeMap, queueMessage.attributeMap);
    }
}

