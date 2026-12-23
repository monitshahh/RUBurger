# RU Burger

RU Burger is a Java Android ordering app developed by Hiya Savaliya and Monit Shah as a Rutgers Software Methodology coursework project. It connects customizable menu items with a current order and a list of placed orders.

## Features

- Customize burgers and sandwiches with bread, protein or patty selections, and add-ons.
- Select beverages and sides, or build a combo with permitted drink and side choices.
- Update displayed prices as selections and quantities change.
- Review the current order, remove items, clear the order, and view subtotal, sales tax, and total.
- Place an order, review placed-order details, and cancel a placed order.

## Implementation

- **Language and UI:** Java, Android XML layouts, AndroidX, Material Components, RecyclerView, and ListView.
- **Menu models:** An abstract `MenuItem` defines quantity and pricing behavior. `Sandwich`, `Burger`, `Beverage`, `Side`, and `Combo` implement the menu choices and their prices.
- **Order calculations:** `Order` groups menu items and calculates the subtotal, configured sales tax, and total with rounding to cents.
- **Shared state:** A singleton `OrderManager` manages the current order, sequential order numbers, and placed orders across activities.
- **Screens:** `MainActivity`, `BurgerActivity`, `FoodActivity`, `CurrentOrderActivity`, and `PlacedOrdersActivity` handle navigation, customization, and order review.

The order list is stored in memory for the current app process. This coursework app does not include a server, database, user accounts, payment processing, or production fulfillment.

## Open and run

1. Open this directory in Android Studio as an existing project.
2. Allow the IDE to sync the supplied Gradle configuration and install the Android SDK components requested by the project.
3. Select an emulator or connected device running Android API 24 or later.
4. Run the `app` configuration.

The submitted configuration declares compile/target SDK 37, minimum SDK 24, and Java 17 source compatibility. The Gradle wrapper and Android Gradle Plugin versions are preserved from the submission in `gradle/wrapper/gradle-wrapper.properties` and `gradle/libs.versions.toml`. Use a JDK compatible with that configured toolchain.

To build a debug APK from the project root after the SDK and toolchain are installed:

```sh
./gradlew assembleDebug
```

On Windows:

```bat
gradlew.bat assembleDebug
```

The APK is generated at `app/build/outputs/apk/debug/app-debug.apk` after a successful build. Each developer supplies their own Android SDK path through Android Studio or a local `local.properties` file.

## Verification status

The application source and resources were preserved from the submitted project. This prepared copy excludes generated build output, Gradle caches, local SDK paths, and Android Studio metadata.

Packaging checks verified archive integrity, XML well-formedness, TOML syntax, and byte-for-byte preservation of application source and resources. A full Android build and emulator run were not performed during this preparation. The included test files are Android Studio example tests, not a feature-level automated test suite.

For a manual walkthrough, customize an item, change its quantity, add it to the current order, check totals, remove an item, place a nonempty order, and review and cancel that placed order. Confirm that an empty order cannot be placed.

## Team credits

This was a two-person project by **Hiya Savaliya and Monit Shah**. Original author comments are retained in the source. The project description reflects the team's implementation and does not assign individual ownership of jointly credited features.
