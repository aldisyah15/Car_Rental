# Rencana Implementasi Navigasi VRoom

Rencana ini akan mengimplementasikan sistem navigasi menggunakan Jetpack Navigation untuk berpindah antar layar seperti Home, Favorite, Bookings, Profile, dan Car Detail.

## User Review Required

> [!IMPORTANT]
> Saya akan memindahkan logika state `isActive` dari `BottomBar` ke sistem navigasi formal (`NavController`). Ini berarti setiap item di Bottom Bar akan memicu perpindahan layar (Route).

> [!NOTE]
> Saat ini `CarDetail` di `HomeScreen.kt` berfungsi sebagai komponen kartu (card). Saya akan menyarankan untuk membuat `CarDetailScreen` terpisah untuk tampilan detail penuh.

## Proposed Changes

### [Navigation & Routes]

#### [MODIFY] [AppNavigation.kt](file:///C:/Users/aldis/AndroidStudioProjects/VRoom/app/src/main/java/com/example/vroom/AppNavigation.kt)
- Menambahkan rute baru: `favorite`, `bookings`, `profile`, dan `car_detail/{carId}`.
- Menyiapkan `NavHost` untuk menangani layar-layar tersebut.

### [Screens]

#### [NEW] [FavoriteScreen.kt](file:///C:/Users/aldis/AndroidStudioProjects/VRoom/app/src/main/java/com/example/vroom/screen/favorite/FavoriteScreen.kt)
- Membuat layar placeholder untuk Favorite.

#### [NEW] [BookingsScreen.kt](file:///C:/Users/aldis/AndroidStudioProjects/VRoom/app/src/main/java/com/example/vroom/screen/booking/BookingsScreen.kt)
- Membuat layar placeholder untuk Bookings.

#### [NEW] [ProfileScreen.kt](file:///C:/Users/aldis/AndroidStudioProjects/VRoom/app/src/main/java/com/example/vroom/screen/profile/ProfileScreen.kt)
- Membuat layar placeholder untuk Profile.

#### [NEW] [CarDetailScreen.kt](file:///C:/Users/aldis/AndroidStudioProjects/VRoom/app/src/main/java/com/example/vroom/screen/detail/CarDetailScreen.kt)
- Membuat layar detail untuk menampilkan informasi lengkap mobil berdasarkan ID.

### [Home Screen Refactoring]

#### [MODIFY] [HomeScreen.kt](file:///C:/Users/aldis/AndroidStudioProjects/VRoom/app/src/main/java/com/example/vroom/screen/home/HomeScreen.kt)
- Menambahkan parameter `navController: NavHostController` ke `HomeScreen`.
- Memperbarui `BottomBar` agar menggunakan `navController` untuk navigasi.
- Menambahkan `onClick` pada komponen `CarDetail` (kartu mobil) untuk navigasi ke `CarDetailScreen`.

---

## Verification Plan

### Manual Verification
1. Jalankan aplikasi dan login.
2. Klik ikon di Bottom Bar (Favorite, Bookings, Profile) dan pastikan layar berpindah.
3. Klik salah satu kartu mobil di HomeScreen dan pastikan masuk ke layar detail mobil.
4. Gunakan tombol back sistem untuk kembali ke Home.
