/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource;

import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.DataDestinationLinkingStatusCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils.DiagnosticHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataDestinationLinkingStatusCheck_Factory
implements Factory<DataDestinationLinkingStatusCheck> {
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<DiagnosticHelper> diagnosticHelperProvider;

    public DataDestinationLinkingStatusCheck_Factory(Provider<PipelineManager> pipelineManagerProvider, Provider<DiagnosticHelper> diagnosticHelperProvider) {
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.diagnosticHelperProvider = diagnosticHelperProvider;
    }

    public DataDestinationLinkingStatusCheck get() {
        return DataDestinationLinkingStatusCheck_Factory.newInstance((PipelineManager)this.pipelineManagerProvider.get(), (DiagnosticHelper)this.diagnosticHelperProvider.get());
    }

    public static DataDestinationLinkingStatusCheck_Factory create(Provider<PipelineManager> pipelineManagerProvider, Provider<DiagnosticHelper> diagnosticHelperProvider) {
        return new DataDestinationLinkingStatusCheck_Factory(pipelineManagerProvider, diagnosticHelperProvider);
    }

    public static DataDestinationLinkingStatusCheck newInstance(PipelineManager pipelineManager, DiagnosticHelper diagnosticHelper) {
        return new DataDestinationLinkingStatusCheck(pipelineManager, diagnosticHelper);
    }
}

