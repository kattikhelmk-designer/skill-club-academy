package com.skillclubacademy.data.repository;

import com.skillclubacademy.data.remote.GalleryParser;
import com.skillclubacademy.data.remote.SkillClubApi;
import com.skillclubacademy.util.NetworkMonitor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class GalleryRepository_Factory implements Factory<GalleryRepository> {
  private final Provider<SkillClubApi> apiProvider;

  private final Provider<GalleryParser> parserProvider;

  private final Provider<NetworkMonitor> networkMonitorProvider;

  public GalleryRepository_Factory(Provider<SkillClubApi> apiProvider,
      Provider<GalleryParser> parserProvider, Provider<NetworkMonitor> networkMonitorProvider) {
    this.apiProvider = apiProvider;
    this.parserProvider = parserProvider;
    this.networkMonitorProvider = networkMonitorProvider;
  }

  @Override
  public GalleryRepository get() {
    return newInstance(apiProvider.get(), parserProvider.get(), networkMonitorProvider.get());
  }

  public static GalleryRepository_Factory create(Provider<SkillClubApi> apiProvider,
      Provider<GalleryParser> parserProvider, Provider<NetworkMonitor> networkMonitorProvider) {
    return new GalleryRepository_Factory(apiProvider, parserProvider, networkMonitorProvider);
  }

  public static GalleryRepository newInstance(SkillClubApi api, GalleryParser parser,
      NetworkMonitor networkMonitor) {
    return new GalleryRepository(api, parser, networkMonitor);
  }
}
