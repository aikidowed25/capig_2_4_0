/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.vos;

import com.facebook.business.audience.consumer.vos.AudienceConsumerTypeVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\tH\u00c6\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/audience/consumer/vos/AudienceConsumerVO;", "", "id", "", "name", "tenantId", "ruleIds", "", "type", "Lcom/facebook/business/audience/consumer/vos/AudienceConsumerTypeVO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/audience/consumer/vos/AudienceConsumerTypeVO;)V", "getId", "()Ljava/lang/String;", "getName", "getRuleIds", "()Ljava/util/List;", "getTenantId", "getType", "()Lcom/facebook/business/audience/consumer/vos/AudienceConsumerTypeVO;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceConsumerVO {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final String tenantId;
    @NotNull
    private final List<String> ruleIds;
    @NotNull
    private final AudienceConsumerTypeVO type;

    public AudienceConsumerVO(@NotNull String id, @NotNull String name, @NotNull String tenantId, @NotNull List<String> ruleIds, @NotNull AudienceConsumerTypeVO type) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter(ruleIds, (String)"ruleIds");
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        this.id = id;
        this.name = name;
        this.tenantId = tenantId;
        this.ruleIds = ruleIds;
        this.type = type;
    }

    @NotNull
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
    public final AudienceConsumerTypeVO getType() {
        return this.type;
    }

    @NotNull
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
    public final AudienceConsumerTypeVO component5() {
        return this.type;
    }

    @NotNull
    public final AudienceConsumerVO copy(@NotNull String id, @NotNull String name, @NotNull String tenantId, @NotNull List<String> ruleIds, @NotNull AudienceConsumerTypeVO type) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter(ruleIds, (String)"ruleIds");
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        return new AudienceConsumerVO(id, name, tenantId, ruleIds, type);
    }

    public static /* synthetic */ AudienceConsumerVO copy$default(AudienceConsumerVO audienceConsumerVO, String string, String string2, String string3, List list, AudienceConsumerTypeVO audienceConsumerTypeVO, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceConsumerVO.id;
        }
        if ((n & 2) != 0) {
            string2 = audienceConsumerVO.name;
        }
        if ((n & 4) != 0) {
            string3 = audienceConsumerVO.tenantId;
        }
        if ((n & 8) != 0) {
            list = audienceConsumerVO.ruleIds;
        }
        if ((n & 0x10) != 0) {
            audienceConsumerTypeVO = audienceConsumerVO.type;
        }
        return audienceConsumerVO.copy(string, string2, string3, list, audienceConsumerTypeVO);
    }

    @NotNull
    public String toString() {
        return "AudienceConsumerVO(id=" + this.id + ", name=" + this.name + ", tenantId=" + this.tenantId + ", ruleIds=" + this.ruleIds + ", type=" + this.type + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.tenantId.hashCode();
        result = result * 31 + ((Object)this.ruleIds).hashCode();
        result = result * 31 + this.type.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceConsumerVO)) {
            return false;
        }
        AudienceConsumerVO audienceConsumerVO = (AudienceConsumerVO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)audienceConsumerVO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)audienceConsumerVO.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)audienceConsumerVO.tenantId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ruleIds, audienceConsumerVO.ruleIds)) {
            return false;
        }
        return this.type == audienceConsumerVO.type;
    }
}

