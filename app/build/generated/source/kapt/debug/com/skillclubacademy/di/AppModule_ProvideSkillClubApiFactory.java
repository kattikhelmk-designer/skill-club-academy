package com.skillclubacademy.di;

import com.skillclubacademy.data.remote.SkillClubApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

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
public final class AppModule_ProvideSkillClubApiFactory implements Factory<SkillClubApi> {
  private final Provider<Retrofit> retrofitProvider;

  public AppModule_ProvideSkillClubApiFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public SkillClubApi get() {
    return provideSkillClubApi(retrofitProvider.get());
  }

  public static AppModule_ProvideSkillClubApiFactory create(Provider<Retrofit> retrofitProvider) {
    return new AppModule_ProvideSkillClubApiFactory(retrofitProvider);
  }

  public static SkillClubApi provideSkillClubApi(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideSkillClubApi(retrofit));
  }
}
