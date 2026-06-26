package com.skillclubacademy.data.remote;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class GalleryParser_Factory implements Factory<GalleryParser> {
  @Override
  public GalleryParser get() {
    return newInstance();
  }

  public static GalleryParser_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static GalleryParser newInstance() {
    return new GalleryParser();
  }

  private static final class InstanceHolder {
    private static final GalleryParser_Factory INSTANCE = new GalleryParser_Factory();
  }
}
