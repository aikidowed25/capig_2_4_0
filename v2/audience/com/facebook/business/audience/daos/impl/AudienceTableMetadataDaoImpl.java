/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceBaseAccessPatterns$Entry
 *  com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceTableMetadataData
 *  com.facebook.business.cloudbridge.config.access.AudienceTableMetadataKey
 *  com.facebook.business.cloudbridge.config.access.ConfigKey
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.daos.impl;

import com.facebook.business.audience.daos.impl.AudienceTableMetadataDaoImpl;
import com.facebook.business.audience.daos.impl.AudienceTableMetadataDaoImplKt;
import com.facebook.business.audience.daos.interfaces.AudienceTableMetadataDao;
import com.facebook.business.audience.dos.AudienceTableMetadataDO;
import com.facebook.business.cloudbridge.config.access.AudienceBaseAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceTableMetadataData;
import com.facebook.business.cloudbridge.config.access.AudienceTableMetadataKey;
import com.facebook.business.cloudbridge.config.access.ConfigKey;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0016J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/audience/daos/impl/AudienceTableMetadataDaoImpl;", "Lcom/facebook/business/audience/daos/interfaces/AudienceTableMetadataDao;", "audienceTableMetadataAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceTableMetadataAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/AudienceTableMetadataAccessPatterns;)V", "createTableMetadata", "Lcom/facebook/business/audience/dos/AudienceTableMetadataDO;", "name", "", "version", "", "deleteTableMetadata", "", "getTableMetadataByName", "listTableMetadata", "", "tableMetadataExists", "toAudienceTableMetadataDO", "data", "Lcom/facebook/business/cloudbridge/config/access/AudienceTableMetadataData;", "updateTableMetadata", "tableDO", "updateTableVersion", "newVersion", "Companion", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceTableMetadataDaoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceTableMetadataDaoImpl.kt\ncom/facebook/business/audience/daos/impl/AudienceTableMetadataDaoImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,170:1\n1#2:171\n1557#3:172\n1628#3,3:173\n*S KotlinDebug\n*F\n+ 1 AudienceTableMetadataDaoImpl.kt\ncom/facebook/business/audience/daos/impl/AudienceTableMetadataDaoImpl\n*L\n80#1:172\n80#1:173,3\n*E\n"})
public final class AudienceTableMetadataDaoImpl
implements AudienceTableMetadataDao {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AudienceTableMetadataAccessPatterns audienceTableMetadataAccessPatterns;
    public static final int DEFAULT_VERSION = 1;

    @Inject
    public AudienceTableMetadataDaoImpl(@NotNull AudienceTableMetadataAccessPatterns audienceTableMetadataAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)audienceTableMetadataAccessPatterns, (String)"audienceTableMetadataAccessPatterns");
        this.audienceTableMetadataAccessPatterns = audienceTableMetadataAccessPatterns;
    }

    @Override
    @NotNull
    public AudienceTableMetadataDO createTableMetadata(@NotNull String name, int version) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        AudienceTableMetadataDaoImplKt.access$getLogger$p().info((Function0)new Function0<Object>(name, version){
            final /* synthetic */ String $name;
            final /* synthetic */ int $version;
            {
                this.$name = $name;
                this.$version = $version;
                super(0);
            }

            public final Object invoke() {
                return "Creating audience table metadata for table: " + this.$name + " with version: " + this.$version;
            }
        });
        AudienceTableMetadataKey key = new AudienceTableMetadataKey(name);
        Instant now = Instant.now();
        Intrinsics.checkNotNull((Object)now);
        AudienceTableMetadataData data = new AudienceTableMetadataData(name, version, now, now, "ACTIVE");
        AudienceBaseAccessPatterns.Entry entry = this.audienceTableMetadataAccessPatterns.save((ConfigKey)key, (BaseConfigObject)data);
        return this.toAudienceTableMetadataDO((AudienceTableMetadataData)entry.getData());
    }

    @Override
    @Nullable
    public AudienceTableMetadataDO getTableMetadataByName(@NotNull String name) {
        AudienceTableMetadataDO audienceTableMetadataDO;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        AudienceTableMetadataDaoImplKt.access$getLogger$p().info((Function0)new Function0<Object>(name){
            final /* synthetic */ String $name;
            {
                this.$name = $name;
                super(0);
            }

            public final Object invoke() {
                return "Getting audience table metadata for table: " + this.$name;
            }
        });
        AudienceBaseAccessPatterns.Entry entry = this.audienceTableMetadataAccessPatterns.getByTableName(name);
        AudienceBaseAccessPatterns.Entry entry2 = entry;
        if (entry2 != null && (entry2 = (AudienceTableMetadataData)entry2.getData()) != null) {
            AudienceBaseAccessPatterns.Entry it = entry2;
            boolean bl = false;
            audienceTableMetadataDO = this.toAudienceTableMetadataDO((AudienceTableMetadataData)it);
        } else {
            audienceTableMetadataDO = null;
        }
        return audienceTableMetadataDO;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public List<AudienceTableMetadataDO> listTableMetadata() {
        void $this$mapTo$iv$iv;
        AudienceTableMetadataDaoImplKt.access$getLogger$p().info((Function0)listTableMetadata.1.INSTANCE);
        List entries = this.audienceTableMetadataAccessPatterns.getAll();
        Iterable $this$map$iv = entries;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            AudienceBaseAccessPatterns.Entry entry = (AudienceBaseAccessPatterns.Entry)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.toAudienceTableMetadataDO((AudienceTableMetadataData)it.getData()));
        }
        return (List)destination$iv$iv;
    }

    @Override
    @NotNull
    public AudienceTableMetadataDO updateTableMetadata(@NotNull AudienceTableMetadataDO tableDO) {
        Intrinsics.checkNotNullParameter((Object)tableDO, (String)"tableDO");
        AudienceTableMetadataDaoImplKt.access$getLogger$p().info((Function0)new Function0<Object>(tableDO){
            final /* synthetic */ AudienceTableMetadataDO $tableDO;
            {
                this.$tableDO = $tableDO;
                super(0);
            }

            public final Object invoke() {
                return "Updating audience table metadata for table: " + this.$tableDO.getName();
            }
        });
        AudienceTableMetadataKey key = new AudienceTableMetadataKey(tableDO.getName());
        String string = tableDO.getName();
        int n = tableDO.getVersion();
        Instant instant = tableDO.getCreatedOn();
        Instant instant2 = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)instant2, (String)"now(...)");
        AudienceTableMetadataData data = new AudienceTableMetadataData(string, n, instant, instant2, tableDO.getStatus());
        AudienceBaseAccessPatterns.Entry entry = this.audienceTableMetadataAccessPatterns.save((ConfigKey)key, (BaseConfigObject)data);
        return this.toAudienceTableMetadataDO((AudienceTableMetadataData)entry.getData());
    }

    @Override
    public boolean deleteTableMetadata(@NotNull String name) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        AudienceTableMetadataDaoImplKt.access$getLogger$p().info((Function0)new Function0<Object>(name){
            final /* synthetic */ String $name;
            {
                this.$name = $name;
                super(0);
            }

            public final Object invoke() {
                return "Deleting audience table metadata for table: " + this.$name;
            }
        });
        AudienceTableMetadataKey key = new AudienceTableMetadataKey(name);
        try {
            this.audienceTableMetadataAccessPatterns.delete((ConfigKey)key);
            return true;
        }
        catch (Exception e) {
            AudienceTableMetadataDaoImplKt.access$getLogger$p().error((Throwable)e, (Function0)new Function0<Object>(name){
                final /* synthetic */ String $name;
                {
                    this.$name = $name;
                    super(0);
                }

                public final Object invoke() {
                    return "Failed to delete metadata for table: " + this.$name;
                }
            });
            return false;
        }
    }

    @Override
    public boolean tableMetadataExists(@NotNull String name) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        AudienceTableMetadataDaoImplKt.access$getLogger$p().info((Function0)new Function0<Object>(name){
            final /* synthetic */ String $name;
            {
                this.$name = $name;
                super(0);
            }

            public final Object invoke() {
                return "Checking if audience table metadata exists for table: " + this.$name;
            }
        });
        return this.audienceTableMetadataAccessPatterns.getByTableName(name) != null;
    }

    @Override
    @Nullable
    public AudienceTableMetadataDO updateTableVersion(@NotNull String name, int newVersion) {
        AudienceTableMetadataDO audienceTableMetadataDO;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        AudienceTableMetadataDaoImplKt.access$getLogger$p().info((Function0)new Function0<Object>(name, newVersion){
            final /* synthetic */ String $name;
            final /* synthetic */ int $newVersion;
            {
                this.$name = $name;
                this.$newVersion = $newVersion;
                super(0);
            }

            public final Object invoke() {
                return "Updating version for table: " + this.$name + " to version: " + this.$newVersion;
            }
        });
        AudienceBaseAccessPatterns.Entry entry = this.audienceTableMetadataAccessPatterns.updateTableVersion(name, newVersion);
        AudienceBaseAccessPatterns.Entry entry2 = entry;
        if (entry2 != null && (entry2 = (AudienceTableMetadataData)entry2.getData()) != null) {
            AudienceBaseAccessPatterns.Entry it = entry2;
            boolean bl = false;
            audienceTableMetadataDO = this.toAudienceTableMetadataDO((AudienceTableMetadataData)it);
        } else {
            audienceTableMetadataDO = null;
        }
        return audienceTableMetadataDO;
    }

    private final AudienceTableMetadataDO toAudienceTableMetadataDO(AudienceTableMetadataData data) {
        return new AudienceTableMetadataDO(data.getName(), data.getVersion(), data.getModifyTime(), data.getCreateTime(), data.getStatus());
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/audience/daos/impl/AudienceTableMetadataDaoImpl$Companion;", "", "()V", "DEFAULT_VERSION", "", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

