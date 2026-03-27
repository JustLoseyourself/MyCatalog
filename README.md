# MyCatalog

Catalog viewer app that browse books, search by title, tap for details, and favorite items that persist after app restart

## How to run

```
./gradlew assembleDebug
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Tests

```
./gradlew test
```

## Design decisions

Architecture: MVVM with a repository pattern. Data sources behind interfaces, everything under UDF plus using a repository we may think of adding an API for the json.

Why Hilt and not raw Dagger? Less boilerplate for an app this small.

Why DataStore and not Room for favorites? It's just a Set<String> of book IDs. Room adds complexity the small projects doesn't need unless we would need to track additional information such as timestamps...

Why Serialization lib and not Gson? Compile-time safe, no reflection and it's the standard for Navigation Compose after type-safe routes

Price formatting: Right now it's just String.format("$%.2f") because I'm operating with a single currency. A more complex implementation would need a custom class for managing these values in different currencies maybe strictly supervised via BFFE

Testing: Used hard coded data instead of MockK to avoid complexity, current available data doesn't justify the usage of complex testing techniques