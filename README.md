# E-Commerce Project C20

### Instructor: Eng. Ali Samir
### Mentor: Eng. Mohammed Osama

## Technology Used

Kotlin Project, JetPack Compose.
Coroutines are used for suspend functions in UI.

## Project Structure

The project is **Feature-Based**. Each feature is divided into three layer:

### 1. Presentation: 
   1. View/Widgets/Composables .
   2. Business Logic (MVI).
### 2. Domain Layer:
   1. Repo (Interfaces).
   2. Use Cases (of features).
   3. Entities: That includes essential data from models. 
### 3. Data Layer: 
   1. DataSource (Interfaces) .
   2. DataSource Implementation (Classes).
   3. Models: Represents Response Data From DataSource.
   4. Mappers: Convert Models to Domain Entities. Domain entities holds only essential needed data from models.
   5. Repo Implementation: (Related to Domain Layer's Repo).
   6. API: Interface that includes service functions that calls API. 

## Features
1. Auth: Login & Authentication.
2. Commerce: Categories, Products and Brands.
3. Wishlist: Wishlist Products List.
4. Cart: For in-app Purchases.

## Permissions needed
1. Internet --> "android.permission.INTERNET"

## Dependencies/Libraries Used

### 1. Retrofit
<br>https://github.com/lysine-dev/retrofit
<br>Used to call API endpoints and retrieve serialized response.
### 2. GSON
<br>https://github.com/google/gson
<br>De-Serializes API response into a model
<br>NOTE: GSON package should have the same version.ref of Retrofit Package in libs.version.toml before sync.
### 3. No external call adapter used. Kotlin suspend functions are applied.
### 4. OkHTTP Logging Interceptor
<br>https://github.com/lysine-dev/okhttp/tree/main/okhttp-logging-interceptor
<br>Used to intercept API calls and responses to do some actions prior to send/recieve.


## Android Studio Plugins/Extensions
1. RoboPOJOGenerator:
   <br>https://plugins.jetbrains.com/plugin/8634-robopojogenerator
   <br>Used to convert a JSON Response Content into a Model.


## Dependency Comparison
1. Retrofit includes Java code. Use Ktor instead for KMP Projects.
<br>https://ktor.io/docs/welcome.html
2. Room package can be used to create local databases to store data.
<br>https://developer.android.com/jetpack/androidx/releases/room
<br>https://developer.android.com/jetpack/androidx/releases/room3
<br>https://developer.android.com/training/data-storage/room