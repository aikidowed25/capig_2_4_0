/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver
 *  com.meta.business.cloudbridge.pipeline.observers.MissingRequiredParameterObserver
 *  com.meta.business.cloudbridge.pipeline.observers.PixelSdkProfilingDataObserver
 *  com.meta.business.cloudbridge.pipeline.observers.PurchaseEventValidationObserver
 *  com.meta.business.cloudbridge.pipeline.observers.SDKVersionUpdateObserver
 *  com.meta.business.cloudbridge.pipeline.observers.TestEventsObserver
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule;
import com.facebook.business.pipeline.api.PreProcessingPipelineObserver;
import com.meta.business.cloudbridge.pipeline.observers.MissingRequiredParameterObserver;
import com.meta.business.cloudbridge.pipeline.observers.PixelSdkProfilingDataObserver;
import com.meta.business.cloudbridge.pipeline.observers.PurchaseEventValidationObserver;
import com.meta.business.cloudbridge.pipeline.observers.SDKVersionUpdateObserver;
import com.meta.business.cloudbridge.pipeline.observers.TestEventsObserver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.List;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class DataPlaneModule_ProvidePreProcessingPipelineObserverListFactory
implements Factory<List<PreProcessingPipelineObserver>> {
    private final DataPlaneModule module;
    private final Provider<PurchaseEventValidationObserver> purchaseEventValidationObserverProvider;
    private final Provider<TestEventsObserver> testEventsObserverProvider;
    private final Provider<SDKVersionUpdateObserver> sdkVersionUpdateObserverProvider;
    private final Provider<MissingRequiredParameterObserver> missingRequiredParameterObserverProvider;
    private final Provider<PixelSdkProfilingDataObserver> pixelSdkProfilingDataObserverProvider;

    public DataPlaneModule_ProvidePreProcessingPipelineObserverListFactory(DataPlaneModule module, Provider<PurchaseEventValidationObserver> purchaseEventValidationObserverProvider, Provider<TestEventsObserver> testEventsObserverProvider, Provider<SDKVersionUpdateObserver> sdkVersionUpdateObserverProvider, Provider<MissingRequiredParameterObserver> missingRequiredParameterObserverProvider, Provider<PixelSdkProfilingDataObserver> pixelSdkProfilingDataObserverProvider) {
        this.module = module;
        this.purchaseEventValidationObserverProvider = purchaseEventValidationObserverProvider;
        this.testEventsObserverProvider = testEventsObserverProvider;
        this.sdkVersionUpdateObserverProvider = sdkVersionUpdateObserverProvider;
        this.missingRequiredParameterObserverProvider = missingRequiredParameterObserverProvider;
        this.pixelSdkProfilingDataObserverProvider = pixelSdkProfilingDataObserverProvider;
    }

    public List<PreProcessingPipelineObserver> get() {
        return DataPlaneModule_ProvidePreProcessingPipelineObserverListFactory.providePreProcessingPipelineObserverList(this.module, (PurchaseEventValidationObserver)this.purchaseEventValidationObserverProvider.get(), (TestEventsObserver)this.testEventsObserverProvider.get(), (SDKVersionUpdateObserver)this.sdkVersionUpdateObserverProvider.get(), (MissingRequiredParameterObserver)this.missingRequiredParameterObserverProvider.get(), (PixelSdkProfilingDataObserver)this.pixelSdkProfilingDataObserverProvider.get());
    }

    public static DataPlaneModule_ProvidePreProcessingPipelineObserverListFactory create(DataPlaneModule module, Provider<PurchaseEventValidationObserver> purchaseEventValidationObserverProvider, Provider<TestEventsObserver> testEventsObserverProvider, Provider<SDKVersionUpdateObserver> sdkVersionUpdateObserverProvider, Provider<MissingRequiredParameterObserver> missingRequiredParameterObserverProvider, Provider<PixelSdkProfilingDataObserver> pixelSdkProfilingDataObserverProvider) {
        return new DataPlaneModule_ProvidePreProcessingPipelineObserverListFactory(module, purchaseEventValidationObserverProvider, testEventsObserverProvider, sdkVersionUpdateObserverProvider, missingRequiredParameterObserverProvider, pixelSdkProfilingDataObserverProvider);
    }

    public static List<PreProcessingPipelineObserver> providePreProcessingPipelineObserverList(DataPlaneModule instance, PurchaseEventValidationObserver purchaseEventValidationObserver, TestEventsObserver testEventsObserver, SDKVersionUpdateObserver sdkVersionUpdateObserver, MissingRequiredParameterObserver missingRequiredParameterObserver, PixelSdkProfilingDataObserver pixelSdkProfilingDataObserver) {
        return (List)Preconditions.checkNotNullFromProvides(instance.providePreProcessingPipelineObserverList(purchaseEventValidationObserver, testEventsObserver, sdkVersionUpdateObserver, missingRequiredParameterObserver, pixelSdkProfilingDataObserver));
    }
}

