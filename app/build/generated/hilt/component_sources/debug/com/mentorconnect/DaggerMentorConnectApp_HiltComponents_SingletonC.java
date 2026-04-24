package com.mentorconnect;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.messaging.FirebaseMessaging;
import com.mentorconnect.data.repository.AuthRepositoryImpl;
import com.mentorconnect.data.repository.BookingRepositoryImpl;
import com.mentorconnect.data.repository.ChatRepositoryImpl;
import com.mentorconnect.data.repository.UserRepositoryImpl;
import com.mentorconnect.di.AppModule_ProvideFirebaseAuthFactory;
import com.mentorconnect.di.AppModule_ProvideFirebaseFirestoreFactory;
import com.mentorconnect.di.AppModule_ProvideFirebaseMessagingFactory;
import com.mentorconnect.domain.repository.AuthRepository;
import com.mentorconnect.domain.repository.BookingRepository;
import com.mentorconnect.domain.repository.ChatRepository;
import com.mentorconnect.domain.repository.UserRepository;
import com.mentorconnect.presentation.screens.auth.AuthViewModel;
import com.mentorconnect.presentation.screens.auth.AuthViewModel_HiltModules;
import com.mentorconnect.presentation.screens.availability.AvailabilityViewModel;
import com.mentorconnect.presentation.screens.availability.AvailabilityViewModel_HiltModules;
import com.mentorconnect.presentation.screens.booking.BookingViewModel;
import com.mentorconnect.presentation.screens.booking.BookingViewModel_HiltModules;
import com.mentorconnect.presentation.screens.chat.ChatViewModel;
import com.mentorconnect.presentation.screens.chat.ChatViewModel_HiltModules;
import com.mentorconnect.presentation.screens.home.HomeViewModel;
import com.mentorconnect.presentation.screens.home.HomeViewModel_HiltModules;
import com.mentorconnect.presentation.screens.mentordetail.MentorDetailViewModel;
import com.mentorconnect.presentation.screens.mentordetail.MentorDetailViewModel_HiltModules;
import com.mentorconnect.presentation.screens.onboarding.OnboardingViewModel;
import com.mentorconnect.presentation.screens.onboarding.OnboardingViewModel_HiltModules;
import com.mentorconnect.presentation.screens.profile.ProfileViewModel;
import com.mentorconnect.presentation.screens.profile.ProfileViewModel_HiltModules;
import com.mentorconnect.presentation.screens.search.SearchViewModel;
import com.mentorconnect.presentation.screens.search.SearchViewModel_HiltModules;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerMentorConnectApp_HiltComponents_SingletonC {
  private DaggerMentorConnectApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static MentorConnectApp_HiltComponents.SingletonC create() {
    return new Builder().build();
  }

  public static final class Builder {
    private Builder() {
    }

    /**
     * @deprecated This module is declared, but an instance is not used in the component. This method is a no-op. For more, see https://dagger.dev/unused-modules.
     */
    @Deprecated
    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public MentorConnectApp_HiltComponents.SingletonC build() {
      return new SingletonCImpl();
    }
  }

  private static final class ActivityRetainedCBuilder implements MentorConnectApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public MentorConnectApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements MentorConnectApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public MentorConnectApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements MentorConnectApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public MentorConnectApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements MentorConnectApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public MentorConnectApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements MentorConnectApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public MentorConnectApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements MentorConnectApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public MentorConnectApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements MentorConnectApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public MentorConnectApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends MentorConnectApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends MentorConnectApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends MentorConnectApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends MentorConnectApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity arg0) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>builderWithExpectedSize(9).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_auth_AuthViewModel, AuthViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_availability_AvailabilityViewModel, AvailabilityViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_booking_BookingViewModel, BookingViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_chat_ChatViewModel, ChatViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_home_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_mentordetail_MentorDetailViewModel, MentorDetailViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_onboarding_OnboardingViewModel, OnboardingViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_profile_ProfileViewModel, ProfileViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_search_SearchViewModel, SearchViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_mentorconnect_presentation_screens_onboarding_OnboardingViewModel = "com.mentorconnect.presentation.screens.onboarding.OnboardingViewModel";

      static String com_mentorconnect_presentation_screens_profile_ProfileViewModel = "com.mentorconnect.presentation.screens.profile.ProfileViewModel";

      static String com_mentorconnect_presentation_screens_home_HomeViewModel = "com.mentorconnect.presentation.screens.home.HomeViewModel";

      static String com_mentorconnect_presentation_screens_mentordetail_MentorDetailViewModel = "com.mentorconnect.presentation.screens.mentordetail.MentorDetailViewModel";

      static String com_mentorconnect_presentation_screens_search_SearchViewModel = "com.mentorconnect.presentation.screens.search.SearchViewModel";

      static String com_mentorconnect_presentation_screens_auth_AuthViewModel = "com.mentorconnect.presentation.screens.auth.AuthViewModel";

      static String com_mentorconnect_presentation_screens_availability_AvailabilityViewModel = "com.mentorconnect.presentation.screens.availability.AvailabilityViewModel";

      static String com_mentorconnect_presentation_screens_booking_BookingViewModel = "com.mentorconnect.presentation.screens.booking.BookingViewModel";

      static String com_mentorconnect_presentation_screens_chat_ChatViewModel = "com.mentorconnect.presentation.screens.chat.ChatViewModel";

      @KeepFieldType
      OnboardingViewModel com_mentorconnect_presentation_screens_onboarding_OnboardingViewModel2;

      @KeepFieldType
      ProfileViewModel com_mentorconnect_presentation_screens_profile_ProfileViewModel2;

      @KeepFieldType
      HomeViewModel com_mentorconnect_presentation_screens_home_HomeViewModel2;

      @KeepFieldType
      MentorDetailViewModel com_mentorconnect_presentation_screens_mentordetail_MentorDetailViewModel2;

      @KeepFieldType
      SearchViewModel com_mentorconnect_presentation_screens_search_SearchViewModel2;

      @KeepFieldType
      AuthViewModel com_mentorconnect_presentation_screens_auth_AuthViewModel2;

      @KeepFieldType
      AvailabilityViewModel com_mentorconnect_presentation_screens_availability_AvailabilityViewModel2;

      @KeepFieldType
      BookingViewModel com_mentorconnect_presentation_screens_booking_BookingViewModel2;

      @KeepFieldType
      ChatViewModel com_mentorconnect_presentation_screens_chat_ChatViewModel2;
    }
  }

  private static final class ViewModelCImpl extends MentorConnectApp_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<AvailabilityViewModel> availabilityViewModelProvider;

    private Provider<BookingViewModel> bookingViewModelProvider;

    private Provider<ChatViewModel> chatViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<MentorDetailViewModel> mentorDetailViewModelProvider;

    private Provider<OnboardingViewModel> onboardingViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private Provider<SearchViewModel> searchViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.availabilityViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.bookingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.chatViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.mentorDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.onboardingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.searchViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(9).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_auth_AuthViewModel, ((Provider) authViewModelProvider)).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_availability_AvailabilityViewModel, ((Provider) availabilityViewModelProvider)).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_booking_BookingViewModel, ((Provider) bookingViewModelProvider)).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_chat_ChatViewModel, ((Provider) chatViewModelProvider)).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_home_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_mentordetail_MentorDetailViewModel, ((Provider) mentorDetailViewModelProvider)).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_onboarding_OnboardingViewModel, ((Provider) onboardingViewModelProvider)).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_profile_ProfileViewModel, ((Provider) profileViewModelProvider)).put(LazyClassKeyProvider.com_mentorconnect_presentation_screens_search_SearchViewModel, ((Provider) searchViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_mentorconnect_presentation_screens_profile_ProfileViewModel = "com.mentorconnect.presentation.screens.profile.ProfileViewModel";

      static String com_mentorconnect_presentation_screens_chat_ChatViewModel = "com.mentorconnect.presentation.screens.chat.ChatViewModel";

      static String com_mentorconnect_presentation_screens_home_HomeViewModel = "com.mentorconnect.presentation.screens.home.HomeViewModel";

      static String com_mentorconnect_presentation_screens_onboarding_OnboardingViewModel = "com.mentorconnect.presentation.screens.onboarding.OnboardingViewModel";

      static String com_mentorconnect_presentation_screens_availability_AvailabilityViewModel = "com.mentorconnect.presentation.screens.availability.AvailabilityViewModel";

      static String com_mentorconnect_presentation_screens_mentordetail_MentorDetailViewModel = "com.mentorconnect.presentation.screens.mentordetail.MentorDetailViewModel";

      static String com_mentorconnect_presentation_screens_search_SearchViewModel = "com.mentorconnect.presentation.screens.search.SearchViewModel";

      static String com_mentorconnect_presentation_screens_auth_AuthViewModel = "com.mentorconnect.presentation.screens.auth.AuthViewModel";

      static String com_mentorconnect_presentation_screens_booking_BookingViewModel = "com.mentorconnect.presentation.screens.booking.BookingViewModel";

      @KeepFieldType
      ProfileViewModel com_mentorconnect_presentation_screens_profile_ProfileViewModel2;

      @KeepFieldType
      ChatViewModel com_mentorconnect_presentation_screens_chat_ChatViewModel2;

      @KeepFieldType
      HomeViewModel com_mentorconnect_presentation_screens_home_HomeViewModel2;

      @KeepFieldType
      OnboardingViewModel com_mentorconnect_presentation_screens_onboarding_OnboardingViewModel2;

      @KeepFieldType
      AvailabilityViewModel com_mentorconnect_presentation_screens_availability_AvailabilityViewModel2;

      @KeepFieldType
      MentorDetailViewModel com_mentorconnect_presentation_screens_mentordetail_MentorDetailViewModel2;

      @KeepFieldType
      SearchViewModel com_mentorconnect_presentation_screens_search_SearchViewModel2;

      @KeepFieldType
      AuthViewModel com_mentorconnect_presentation_screens_auth_AuthViewModel2;

      @KeepFieldType
      BookingViewModel com_mentorconnect_presentation_screens_booking_BookingViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.mentorconnect.presentation.screens.auth.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.bindAuthRepositoryProvider.get(), singletonCImpl.bindUserRepositoryProvider.get(), singletonCImpl.provideFirebaseMessagingProvider.get());

          case 1: // com.mentorconnect.presentation.screens.availability.AvailabilityViewModel 
          return (T) new AvailabilityViewModel(singletonCImpl.bindAuthRepositoryProvider.get(), singletonCImpl.bindBookingRepositoryProvider.get());

          case 2: // com.mentorconnect.presentation.screens.booking.BookingViewModel 
          return (T) new BookingViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.bindAuthRepositoryProvider.get(), singletonCImpl.bindUserRepositoryProvider.get(), singletonCImpl.bindBookingRepositoryProvider.get());

          case 3: // com.mentorconnect.presentation.screens.chat.ChatViewModel 
          return (T) new ChatViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.bindAuthRepositoryProvider.get(), singletonCImpl.bindChatRepositoryProvider.get(), singletonCImpl.bindBookingRepositoryProvider.get());

          case 4: // com.mentorconnect.presentation.screens.home.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.bindAuthRepositoryProvider.get(), singletonCImpl.bindUserRepositoryProvider.get(), singletonCImpl.bindBookingRepositoryProvider.get());

          case 5: // com.mentorconnect.presentation.screens.mentordetail.MentorDetailViewModel 
          return (T) new MentorDetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.bindUserRepositoryProvider.get());

          case 6: // com.mentorconnect.presentation.screens.onboarding.OnboardingViewModel 
          return (T) new OnboardingViewModel(singletonCImpl.bindAuthRepositoryProvider.get(), singletonCImpl.bindUserRepositoryProvider.get());

          case 7: // com.mentorconnect.presentation.screens.profile.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.bindAuthRepositoryProvider.get(), singletonCImpl.bindUserRepositoryProvider.get());

          case 8: // com.mentorconnect.presentation.screens.search.SearchViewModel 
          return (T) new SearchViewModel(singletonCImpl.bindUserRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends MentorConnectApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends MentorConnectApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends MentorConnectApp_HiltComponents.SingletonC {
    private final SingletonCImpl singletonCImpl = this;

    private Provider<FirebaseAuth> provideFirebaseAuthProvider;

    private Provider<FirebaseFirestore> provideFirebaseFirestoreProvider;

    private Provider<AuthRepositoryImpl> authRepositoryImplProvider;

    private Provider<AuthRepository> bindAuthRepositoryProvider;

    private Provider<UserRepositoryImpl> userRepositoryImplProvider;

    private Provider<UserRepository> bindUserRepositoryProvider;

    private Provider<FirebaseMessaging> provideFirebaseMessagingProvider;

    private Provider<BookingRepositoryImpl> bookingRepositoryImplProvider;

    private Provider<BookingRepository> bindBookingRepositoryProvider;

    private Provider<ChatRepositoryImpl> chatRepositoryImplProvider;

    private Provider<ChatRepository> bindChatRepositoryProvider;

    private SingletonCImpl() {

      initialize();

    }

    @SuppressWarnings("unchecked")
    private void initialize() {
      this.provideFirebaseAuthProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseAuth>(singletonCImpl, 1));
      this.provideFirebaseFirestoreProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseFirestore>(singletonCImpl, 2));
      this.authRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 0);
      this.bindAuthRepositoryProvider = DoubleCheck.provider((Provider) authRepositoryImplProvider);
      this.userRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 3);
      this.bindUserRepositoryProvider = DoubleCheck.provider((Provider) userRepositoryImplProvider);
      this.provideFirebaseMessagingProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseMessaging>(singletonCImpl, 4));
      this.bookingRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 5);
      this.bindBookingRepositoryProvider = DoubleCheck.provider((Provider) bookingRepositoryImplProvider);
      this.chatRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 6);
      this.bindChatRepositoryProvider = DoubleCheck.provider((Provider) chatRepositoryImplProvider);
    }

    @Override
    public void injectMentorConnectApp(MentorConnectApp mentorConnectApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.mentorconnect.data.repository.AuthRepositoryImpl 
          return (T) new AuthRepositoryImpl(singletonCImpl.provideFirebaseAuthProvider.get(), singletonCImpl.provideFirebaseFirestoreProvider.get());

          case 1: // com.google.firebase.auth.FirebaseAuth 
          return (T) AppModule_ProvideFirebaseAuthFactory.provideFirebaseAuth();

          case 2: // com.google.firebase.firestore.FirebaseFirestore 
          return (T) AppModule_ProvideFirebaseFirestoreFactory.provideFirebaseFirestore();

          case 3: // com.mentorconnect.data.repository.UserRepositoryImpl 
          return (T) new UserRepositoryImpl(singletonCImpl.provideFirebaseFirestoreProvider.get());

          case 4: // com.google.firebase.messaging.FirebaseMessaging 
          return (T) AppModule_ProvideFirebaseMessagingFactory.provideFirebaseMessaging();

          case 5: // com.mentorconnect.data.repository.BookingRepositoryImpl 
          return (T) new BookingRepositoryImpl(singletonCImpl.provideFirebaseFirestoreProvider.get());

          case 6: // com.mentorconnect.data.repository.ChatRepositoryImpl 
          return (T) new ChatRepositoryImpl(singletonCImpl.provideFirebaseFirestoreProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
