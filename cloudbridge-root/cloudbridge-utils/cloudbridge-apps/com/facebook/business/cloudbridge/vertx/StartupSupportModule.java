/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings
 *  com.facebook.business.cloudbridge.infra.core.JdbcMetadata
 *  com.facebook.business.cloudbridge.infra.core.StartupMetadata
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings;
import com.facebook.business.cloudbridge.infra.core.JdbcMetadata;
import com.facebook.business.cloudbridge.infra.core.StartupMetadata;
import dagger.Module;
import dagger.Provides;
import java.time.Clock;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@CoverageIgnore(reason="Integrations test for all the interfaces are added separately")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0002\u001a\u00020\u0003H\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/vertx/StartupSupportModule;", "", "startupMetadata", "Lcom/facebook/business/cloudbridge/infra/core/StartupMetadata;", "jdbcMetadata", "Lcom/facebook/business/cloudbridge/infra/core/JdbcMetadata;", "clock", "Ljava/time/Clock;", "(Lcom/facebook/business/cloudbridge/infra/core/StartupMetadata;Lcom/facebook/business/cloudbridge/infra/core/JdbcMetadata;Ljava/time/Clock;)V", "configDaoSettings", "Lcom/facebook/business/cloudbridge/infra/core/ConfigDaoSettings;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
public final class StartupSupportModule {
    @NotNull
    private final StartupMetadata startupMetadata;
    @NotNull
    private final JdbcMetadata jdbcMetadata;
    @NotNull
    private final Clock clock;

    public StartupSupportModule(@NotNull StartupMetadata startupMetadata, @NotNull JdbcMetadata jdbcMetadata, @NotNull Clock clock) {
        Intrinsics.checkNotNullParameter((Object)startupMetadata, (String)"startupMetadata");
        Intrinsics.checkNotNullParameter((Object)jdbcMetadata, (String)"jdbcMetadata");
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        this.startupMetadata = startupMetadata;
        this.jdbcMetadata = jdbcMetadata;
        this.clock = clock;
    }

    public /* synthetic */ StartupSupportModule(StartupMetadata startupMetadata, JdbcMetadata jdbcMetadata, Clock clock, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            Clock clock2 = Clock.systemUTC();
            Intrinsics.checkNotNullExpressionValue((Object)clock2, (String)"systemUTC(...)");
            clock = clock2;
        }
        this(startupMetadata, jdbcMetadata, clock);
    }

    @Singleton
    @Provides
    @NotNull
    public final JdbcMetadata jdbcMetadata() {
        return this.jdbcMetadata;
    }

    @Singleton
    @Provides
    @NotNull
    public final StartupMetadata startupMetadata() {
        return this.startupMetadata;
    }

    @Singleton
    @Provides
    @NotNull
    public final Clock clock() {
        return this.clock;
    }

    @Singleton
    @Provides
    @NotNull
    public final ConfigDaoSettings configDaoSettings() {
        return new ConfigDaoSettings("config_table_" + this.startupMetadata.getInstanceId(), "changelog_table_" + this.startupMetadata.getInstanceId(), this.startupMetadata.getClusterRegion(), this.startupMetadata.getDdbEnabled());
    }
}

