/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerMetaConfigDTO;", "", "id", "", "adAccountId", "accessToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getAdAccountId", "getId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AudienceConsumerMetaConfigDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String id;
    @NotNull
    private final String adAccountId;
    @NotNull
    private final String accessToken;
    @NotNull
    private static final String ID_PREFIX = "META_";

    public AudienceConsumerMetaConfigDTO(@NotNull String id, @NotNull String adAccountId, @NotNull String accessToken) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)adAccountId, (String)"adAccountId");
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        this.id = id;
        this.adAccountId = adAccountId;
        this.accessToken = accessToken;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getAdAccountId() {
        return this.adAccountId;
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.adAccountId;
    }

    @NotNull
    public final String component3() {
        return this.accessToken;
    }

    @NotNull
    public final AudienceConsumerMetaConfigDTO copy(@NotNull String id, @NotNull String adAccountId, @NotNull String accessToken) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)adAccountId, (String)"adAccountId");
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        return new AudienceConsumerMetaConfigDTO(id, adAccountId, accessToken);
    }

    public static /* synthetic */ AudienceConsumerMetaConfigDTO copy$default(AudienceConsumerMetaConfigDTO audienceConsumerMetaConfigDTO, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceConsumerMetaConfigDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = audienceConsumerMetaConfigDTO.adAccountId;
        }
        if ((n & 4) != 0) {
            string3 = audienceConsumerMetaConfigDTO.accessToken;
        }
        return audienceConsumerMetaConfigDTO.copy(string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "AudienceConsumerMetaConfigDTO(id=" + this.id + ", adAccountId=" + this.adAccountId + ", accessToken=" + this.accessToken + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.adAccountId.hashCode();
        result = result * 31 + this.accessToken.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceConsumerMetaConfigDTO)) {
            return false;
        }
        AudienceConsumerMetaConfigDTO audienceConsumerMetaConfigDTO = (AudienceConsumerMetaConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)audienceConsumerMetaConfigDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.adAccountId, (Object)audienceConsumerMetaConfigDTO.adAccountId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.accessToken, (Object)audienceConsumerMetaConfigDTO.accessToken);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerMetaConfigDTO$Companion;", "", "()V", "ID_PREFIX", "", "create", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerMetaConfigDTO;", "audienceConsumerId", "adAccountId", "accessToken", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AudienceConsumerMetaConfigDTO create(@NotNull String audienceConsumerId, @NotNull String adAccountId, @NotNull String accessToken) {
            Intrinsics.checkNotNullParameter((Object)audienceConsumerId, (String)"audienceConsumerId");
            Intrinsics.checkNotNullParameter((Object)adAccountId, (String)"adAccountId");
            Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
            return new AudienceConsumerMetaConfigDTO(ID_PREFIX + audienceConsumerId, adAccountId, accessToken);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

