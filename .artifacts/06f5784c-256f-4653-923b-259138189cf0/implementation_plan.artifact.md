# Fix Navigation Graph Error

The error `java.lang.IllegalArgumentException: Navigation graph has not been set` occurs because `SelectDate` creates a new, unattached `NavController` instead of using the one from the `NavHost`. Additionally, it's attempting to navigate to an incorrect route (`booking-detail` instead of `detail-booking`).

## Proposed Changes

### Navigation Structure
Pass the root `NavController` from `AppNavigation` down through `DashboardScreen` and `HomeScreen` to `SelectDate`.

#### [MODIFY] [AppNavigation.kt](file:///C:/Users/aldis/AndroidStudioProjects/VRoom/app/src/main/java/com/example/vroom/AppNavigation.kt)
- Pass `navController` to `DashboardScreen`.

#### [MODIFY] [DashBoard.kt](file:///C:/Users/aldis/AndroidStudioProjects/VRoom/app/src/main/java/com/example/vroom/dashboard/DashBoard.kt)
- Update `DashboardScreen` to accept `rootNavController`.
- Pass `rootNavController` to `HomeScreen`.

#### [MODIFY] [HomeScreen.kt](file:///C:/Users/aldis/AndroidStudioProjects/VRoom/app/src/main/java/com/example/vroom/screen/home/HomeScreen.kt)
- Update `HomeScreen` to accept `navController`.
- Pass `navController` to `CarDetail`.
- Pass `navController` from `CarDetail` to `SelectDate`.

#### [MODIFY] [SelectDate.kt](file:///C:/Users/aldis/AndroidStudioProjects/VRoom/app/src/main/java/com/example/vroom/screen/home/SelectDate.kt)
- Remove local `rememberNavController()`.
- Accept `navController` as a parameter.
- Update `LaunchedEffect` to navigate only on `Success` and to the correct route `detail-booking`.

## Verification Plan
1. Build the project.
2. Verify that clicking "Proceed To Checkout" in `SelectDate` successfully navigates to the booking detail screen.
