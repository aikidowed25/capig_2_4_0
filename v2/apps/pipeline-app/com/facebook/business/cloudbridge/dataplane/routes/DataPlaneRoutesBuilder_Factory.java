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
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneComponent;
import com.facebook.business.cloudbridge.dataplane.routes.DataPlaneRoutesBuilder;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataPlaneRoutesBuilder_Factory
implements Factory<DataPlaneRoutesBuilder> {
    private final Provider<DataPlaneComponent.Builder> subcomponentProvider;

    public DataPlaneRoutesBuilder_Factory(Provider<DataPlaneComponent.Builder> subcomponentProvider) {
        this.subcomponentProvider = subcomponentProvider;
    }

    public DataPlaneRoutesBuilder get() {
        return DataPlaneRoutesBuilder_Factory.newInstance(this.subcomponentProvider);
    }

    public static DataPlaneRoutesBuilder_Factory create(Provider<DataPlaneComponent.Builder> subcomponentProvider) {
        return new DataPlaneRoutesBuilder_Factory(subcomponentProvider);
    }

    public static DataPlaneRoutesBuilder newInstance(Provider<DataPlaneComponent.Builder> subcomponentProvider) {
        return new DataPlaneRoutesBuilder(subcomponentProvider);
    }
}

