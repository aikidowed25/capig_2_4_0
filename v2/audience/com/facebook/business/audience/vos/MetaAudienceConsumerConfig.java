/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.vos;

import com.facebook.business.audience.vos.AudienceConsumerConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/audience/vos/MetaAudienceConsumerConfig;", "Lcom/facebook/business/audience/vos/AudienceConsumerConfig;", "accessToken", "", "adAccountId", "customAudienceId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getAdAccountId", "getCustomAudienceId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class MetaAudienceConsumerConfig
extends AudienceConsumerConfig {
    @NotNull
    private final String accessToken;
    @NotNull
    private final String adAccountId;
    @Nullable
    private final String customAudienceId;

    public MetaAudienceConsumerConfig(@NotNull String accessToken, @NotNull String adAccountId, @Nullable String customAudienceId) {
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        Intrinsics.checkNotNullParameter((Object)adAccountId, (String)"adAccountId");
        super(null);
        this.accessToken = accessToken;
        this.adAccountId = adAccountId;
        this.customAudienceId = customAudienceId;
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final String getAdAccountId() {
        return this.adAccountId;
    }

    @Nullable
    public final String getCustomAudienceId() {
        return this.customAudienceId;
    }

    @NotNull
    public final String component1() {
        return this.accessToken;
    }

    @NotNull
    public final String component2() {
        return this.adAccountId;
    }

    @Nullable
    public final String component3() {
        return this.customAudienceId;
    }

    @NotNull
    public final MetaAudienceConsumerConfig copy(@NotNull String accessToken, @NotNull String adAccountId, @Nullable String customAudienceId) {
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        Intrinsics.checkNotNullParameter((Object)adAccountId, (String)"adAccountId");
        return new MetaAudienceConsumerConfig(accessToken, adAccountId, customAudienceId);
    }

    public static /* synthetic */ MetaAudienceConsumerConfig copy$default(MetaAudienceConsumerConfig metaAudienceConsumerConfig, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = metaAudienceConsumerConfig.accessToken;
        }
        if ((n & 2) != 0) {
            string2 = metaAudienceConsumerConfig.adAccountId;
        }
        if ((n & 4) != 0) {
            string3 = metaAudienceConsumerConfig.customAudienceId;
        }
        return metaAudienceConsumerConfig.copy(string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "MetaAudienceConsumerConfig(accessToken=" + this.accessToken + ", adAccountId=" + this.adAccountId + ", customAudienceId=" + this.customAudienceId + ")";
    }

    public int hashCode() {
        int result = this.accessToken.hashCode();
        result = result * 31 + this.adAccountId.hashCode();
        result = result * 31 + (this.customAudienceId == null ? 0 : this.customAudienceId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaAudienceConsumerConfig)) {
            return false;
        }
        MetaAudienceConsumerConfig metaAudienceConsumerConfig = (MetaAudienceConsumerConfig)other;
        if (!Intrinsics.areEqual((Object)this.accessToken, (Object)metaAudienceConsumerConfig.accessToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.adAccountId, (Object)metaAudienceConsumerConfig.adAccountId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.customAudienceId, (Object)metaAudienceConsumerConfig.customAudienceId);
    }
}

