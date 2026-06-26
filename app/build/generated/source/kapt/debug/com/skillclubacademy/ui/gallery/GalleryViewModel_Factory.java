package com.skillclubacademy.ui.gallery;

import com.skillclubacademy.data.repository.GalleryRepository;
import com.skillclubacademy.util.NetworkMonitor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class GalleryViewModel_Factory implements Factory<GalleryViewModel> {
  private final Provider<GalleryRepository> galleryRepositoryProvider;

  private final Provider<NetworkMonitor> networkMonitorProvider;

  public GalleryViewModel_Factory(Provider<GalleryRepository> galleryRepositoryProvider,
      Provider<NetworkMonitor> networkMonitorProvider) {
    this.galleryRepositoryProvider = galleryRepositoryProvider;
    this.networkMonitorProvider = networkMonitorProvider;
  }

  @Override
  public GalleryViewModel get() {
    return newInstance(galleryRepositoryProvider.get(), networkMonitorProvider.get());
  }

  public static GalleryViewModel_Factory create(
      Provider<GalleryRepository> galleryRepositoryProvider,
      Provider<NetworkMonitor> networkMonitorProvider) {
    return new GalleryViewModel_Factory(galleryRepositoryProvider, networkMonitorProvider);
  }

  public static GalleryViewModel newInstance(GalleryRepository galleryRepository,
      NetworkMonitor networkMonitor) {
    return new GalleryViewModel(galleryRepository, networkMonitor);
  }
}
