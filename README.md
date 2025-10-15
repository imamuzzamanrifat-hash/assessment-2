8137769Assignment2 - Android Application
This project is an Android application developed for the NIT3213 unit. It demonstrates proficiency in modern Android development practices, including API integration, MVVM architecture, dependency injection, and user interface design.

Features
User Authentication: Securely authenticates users against a remote API based on their campus location.

Dynamic Dashboard: Fetches and displays a dynamic list of entities from the server in a RecyclerView after successful authentication.

Detailed View: Allows users to tap on a dashboard item to view its complete details on a separate, cleanly designed screen.

Clean Architecture: Follows the MVVM (Model-View-ViewModel) pattern for a clear separation of concerns, making the code scalable and maintainable.

Robust Networking: Handles API calls, responses, and errors gracefully using Retrofit and Kotlin Coroutines. It correctly manages authentication tokens for protected endpoints.

Technical Stack & Libraries
Language: Kotlin

Architecture: MVVM (Model-View-ViewModel)

Dependency Injection: Hilt

Networking: Retrofit & OkHttp (with logging and interceptors)

Asynchronous Programming: Coroutines & StateFlow

UI: AndroidX, Material Design, View Binding

Navigation: Android Navigation Component (with Safe Args for type-safe argument passing)

Testing: JUnit & Mockito for unit testing ViewModels.

How to Build and Run
Clone the Repository

git clone <your-repository-link>

Open in Android Studio

Open Android Studio (version Giraffe or newer is recommended).

Select "Open" and navigate to the cloned project folder.

Sync Gradle

Android Studio will automatically sync the project and download all the required dependencies. This may take a few minutes.

Run the Application

Select the app configuration from the dropdown menu.

Choose an emulator or connect a physical Android device (API 26 or higher).

Click the "Run" button.

Login Credentials
To test the application, please use the following credentials:

Username: Imamuzzaman

Password: 8137769

Campus: The application is configured to authenticate against the Sydney campus API.