/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.Binds
 *  dagger.Module
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRuleRepository;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.repositories.DataDestinationRuleRepository;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.repositories.DataSourceRuleRepository;
import dagger.Binds;
import dagger.Module;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0002\u001a\u00020\u0005H'J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\u0006\u0010\u0006\u001a\u00020\bH'\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/DiagnosticsModule;", "", "dataDestinationRuleRepository", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRuleRepository;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/repositories/DataDestinationRuleRepository;", "dataSourceRuleRepository", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/repositories/DataSourceRuleRepository;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public interface DiagnosticsModule {
    @Binds
    @Singleton
    @NotNull
    public CapigNotificationDiagnosticRuleRepository<DataSourceDTO> dataSourceRuleRepository(@NotNull DataSourceRuleRepository var1);

    @Binds
    @Singleton
    @NotNull
    public CapigNotificationDiagnosticRuleRepository<DataDestinationDTO> dataDestinationRuleRepository(@NotNull DataDestinationRuleRepository var1);
}

