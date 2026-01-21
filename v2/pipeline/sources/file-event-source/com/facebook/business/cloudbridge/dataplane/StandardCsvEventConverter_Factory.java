/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dataplane.StandardCsvEventConverter;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class StandardCsvEventConverter_Factory
implements Factory<StandardCsvEventConverter> {
    public StandardCsvEventConverter get() {
        return StandardCsvEventConverter_Factory.newInstance();
    }

    public static StandardCsvEventConverter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static StandardCsvEventConverter newInstance() {
        return new StandardCsvEventConverter();
    }

    private static final class InstanceHolder {
        private static final StandardCsvEventConverter_Factory INSTANCE = new StandardCsvEventConverter_Factory();

        private InstanceHolder() {
        }
    }
}

