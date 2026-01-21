/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.dos;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003JC\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/audience/consumer/dos/AudienceConsumerDO;", "", "id", "", "name", "tenantId", "ruleIds", "", "consumerType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getConsumerType", "()Ljava/lang/String;", "getId", "getName", "getRuleIds", "()Ljava/util/List;", "getTenantId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceConsumerDO {
    @Nullable
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final String tenantId;
    @NotNull
    private final List<String> ruleIds;
    @NotNull
    private final String consumerType;

    public AudienceConsumerDO(@Nullable String id, @NotNull String name, @NotNull String tenantId, @NotNull List<String> ruleIds, @NotNull String consumerType) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter(ruleIds, (String)"ruleIds");
        Intrinsics.checkNotNullParameter((Object)consumerType, (String)"consumerType");
        this.id = id;
        this.name = name;
        this.tenantId = tenantId;
        this.ruleIds = ruleIds;
        this.consumerType = consumerType;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
    }

    @NotNull
    public final List<String> getRuleIds() {
        return this.ruleIds;
    }

    @NotNull
    public final String getConsumerType() {
        return this.consumerType;
    }

    @Nullable
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.tenantId;
    }

    @NotNull
    public final List<String> component4() {
        return this.ruleIds;
    }

    @NotNull
    public final String component5() {
        return this.consumerType;
    }

    @NotNull
    public final AudienceConsumerDO copy(@Nullable String id, @NotNull String name, @NotNull String tenantId, @NotNull List<String> ruleIds, @NotNull String consumerType) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter(ruleIds, (String)"ruleIds");
        Intrinsics.checkNotNullParameter((Object)consumerType, (String)"consumerType");
        return new AudienceConsumerDO(id, name, tenantId, ruleIds, consumerType);
    }

    public static /* synthetic */ AudienceConsumerDO copy$default(AudienceConsumerDO audienceConsumerDO, String string, String string2, String string3, List list, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceConsumerDO.id;
        }
        if ((n & 2) != 0) {
            string2 = audienceConsumerDO.name;
        }
        if ((n & 4) != 0) {
            string3 = audienceConsumerDO.tenantId;
        }
        if ((n & 8) != 0) {
            list = audienceConsumerDO.ruleIds;
        }
        if ((n & 0x10) != 0) {
            string4 = audienceConsumerDO.consumerType;
        }
        return audienceConsumerDO.copy(string, string2, string3, list, string4);
    }

    @NotNull
    public String toString() {
        return "AudienceConsumerDO(id=" + this.id + ", name=" + this.name + ", tenantId=" + this.tenantId + ", ruleIds=" + this.ruleIds + ", consumerType=" + this.consumerType + ")";
    }

    public int hashCode() {
        int result = this.id == null ? 0 : this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.tenantId.hashCode();
        result = result * 31 + ((Object)this.ruleIds).hashCode();
        result = result * 31 + this.consumerType.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceConsumerDO)) {
            return false;
        }
        AudienceConsumerDO audienceConsumerDO = (AudienceConsumerDO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)audienceConsumerDO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)audienceConsumerDO.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)audienceConsumerDO.tenantId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ruleIds, audienceConsumerDO.ruleIds)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.consumerType, (Object)audienceConsumerDO.consumerType);
    }
}

