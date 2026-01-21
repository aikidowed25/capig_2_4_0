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
package com.facebook.business.cloudbridge.infra.core;

import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/DynamoDbConfig;", "", "configTableName", "", "changelogTableName", "changelogTTL", "Ljava/time/Duration;", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/Duration;)V", "getChangelogTTL", "()Ljava/time/Duration;", "getChangelogTableName", "()Ljava/lang/String;", "getConfigTableName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class DynamoDbConfig {
    @NotNull
    private final String configTableName;
    @NotNull
    private final String changelogTableName;
    @NotNull
    private final Duration changelogTTL;

    public DynamoDbConfig(@NotNull String configTableName, @NotNull String changelogTableName, @NotNull Duration changelogTTL) {
        Intrinsics.checkNotNullParameter((Object)configTableName, (String)"configTableName");
        Intrinsics.checkNotNullParameter((Object)changelogTableName, (String)"changelogTableName");
        Intrinsics.checkNotNullParameter((Object)changelogTTL, (String)"changelogTTL");
        this.configTableName = configTableName;
        this.changelogTableName = changelogTableName;
        this.changelogTTL = changelogTTL;
    }

    public /* synthetic */ DynamoDbConfig(String string, String string2, Duration duration, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            Duration duration2 = Duration.ofHours(1L);
            Intrinsics.checkNotNullExpressionValue((Object)duration2, (String)"ofHours(...)");
            duration = duration2;
        }
        this(string, string2, duration);
    }

    @NotNull
    public final String getConfigTableName() {
        return this.configTableName;
    }

    @NotNull
    public final String getChangelogTableName() {
        return this.changelogTableName;
    }

    @NotNull
    public final Duration getChangelogTTL() {
        return this.changelogTTL;
    }

    @NotNull
    public final String component1() {
        return this.configTableName;
    }

    @NotNull
    public final String component2() {
        return this.changelogTableName;
    }

    @NotNull
    public final Duration component3() {
        return this.changelogTTL;
    }

    @NotNull
    public final DynamoDbConfig copy(@NotNull String configTableName, @NotNull String changelogTableName, @NotNull Duration changelogTTL) {
        Intrinsics.checkNotNullParameter((Object)configTableName, (String)"configTableName");
        Intrinsics.checkNotNullParameter((Object)changelogTableName, (String)"changelogTableName");
        Intrinsics.checkNotNullParameter((Object)changelogTTL, (String)"changelogTTL");
        return new DynamoDbConfig(configTableName, changelogTableName, changelogTTL);
    }

    public static /* synthetic */ DynamoDbConfig copy$default(DynamoDbConfig dynamoDbConfig, String string, String string2, Duration duration, int n, Object object) {
        if ((n & 1) != 0) {
            string = dynamoDbConfig.configTableName;
        }
        if ((n & 2) != 0) {
            string2 = dynamoDbConfig.changelogTableName;
        }
        if ((n & 4) != 0) {
            duration = dynamoDbConfig.changelogTTL;
        }
        return dynamoDbConfig.copy(string, string2, duration);
    }

    @NotNull
    public String toString() {
        return "DynamoDbConfig(configTableName=" + this.configTableName + ", changelogTableName=" + this.changelogTableName + ", changelogTTL=" + this.changelogTTL + ")";
    }

    public int hashCode() {
        int result = this.configTableName.hashCode();
        result = result * 31 + this.changelogTableName.hashCode();
        result = result * 31 + this.changelogTTL.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamoDbConfig)) {
            return false;
        }
        DynamoDbConfig dynamoDbConfig = (DynamoDbConfig)other;
        if (!Intrinsics.areEqual((Object)this.configTableName, (Object)dynamoDbConfig.configTableName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.changelogTableName, (Object)dynamoDbConfig.changelogTableName)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.changelogTTL, (Object)dynamoDbConfig.changelogTTL);
    }
}

