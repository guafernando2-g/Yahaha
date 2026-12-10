package rxnyzv.modmenu;

import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Locale;

/** Indonesian UI strings for the launcher. Hooked into Lang.t(es, en) via smali. */
public final class IdLang {
    private static final HashMap<String, String> MAP = new HashMap<String, String>(640);
    private static volatile int mode = -1; // -1 unknown, 0 off, 1 on

    private IdLang() {}

    private static void fill0() {
        MAP.put("\n\nYour previous saves are in user/%s.", "\n\nSave lama kamu ada di user/%s.");
        MAP.put("%d effect(s) overridden manually", "%d efek diatur manual");
        MAP.put("%d file(s) imported.", "%d file berhasil diimpor.");
        MAP.put("%s\n\nClose the game completely and start it again. To return to the system driver tap Remove.", "%s\n\nTutup game sepenuhnya lalu buka lagi. Untuk kembali ke driver sistem, ketuk Hapus.");
        MAP.put("1080p (sharp text)", "1080p (teks tajam)");
        MAP.put("30 is original; 40 feels smooth on 120 Hz screens", "30 itu aslinya; 40 terasa mulus di layar 120 Hz");
        MAP.put("720p (faster)", "720p (lebih cepat)");
        MAP.put("720p is faster; 1080p makes text and menus crisper", "720p lebih cepat; 1080p bikin teks dan menu lebih tajam");
        MAP.put("ABOUT", "TENTANG");
        MAP.put("ADJUST", "ATUR");
        MAP.put("APPEARANCE", "TAMPILAN");
        MAP.put("ARM64 NCE loader base, NSP/XCI importer & Horizon/NVN-over-Vulkan runtime (MIT)", "Dasar loader ARM64 NCE, importer NSP/XCI, dan runtime Horizon/NVN-over-Vulkan (MIT)");
        MAP.put("AUTO", "OTOMATIS");
        MAP.put("Accept the prompt to pin the shortcut with your picture to your home screen.", "Setujui permintaan untuk menyematkan pintasan dengan gambarmu ke layar utama.");
        MAP.put("Accept the prompt to put the shortcut with your picture on the home screen. The icon in the app drawer stays: Android does not let an app change its own.", "Setujui permintaan untuk menaruh pintasan dengan gambarmu di layar utama. Ikon di laci aplikasi tetap sama: Android tidak mengizinkan aplikasi mengganti ikonnya sendiri.");
        MAP.put("Access", "Akses");
        MAP.put("All effects are on Auto", "Semua efek diatur ke Otomatis");
        MAP.put("All-files access is needed to read the game data.", "Akses semua file diperlukan untuk membaca data game.");
        MAP.put("Already using default wallpaper", "Sudah memakai wallpaper bawaan");
        MAP.put("Already using system driver", "Sudah memakai driver sistem");
        MAP.put("Auto now: %s", "Otomatis sekarang: %s");
        MAP.put("Auto picks the best settings for your phone.", "Otomatis memilih pengaturan terbaik untuk HP kamu.");
        MAP.put("Automatic", "Otomatis");
        MAP.put("Automatic (device language)", "Otomatis (bahasa perangkat)");
        MAP.put("Automatic Effect Tuning", "Penyetelan Efek Otomatis");
        MAP.put("BACK", "KEMBALI");
        MAP.put("BALANCED", "SEIMBANG");
        MAP.put("BTN", "TBL");
        MAP.put("Back", "Kembali");
        MAP.put("Background Blur", "Blur Latar Belakang");
        MAP.put("Balanced profile applied", "Profil Seimbang diterapkan");
        MAP.put("Battle Menu Blur", "Blur Menu Pertarungan");
        MAP.put("Blurs far-away scenery for the miniature diorama look", "Mengaburkan pemandangan jauh untuk tampilan diorama miniatur");
        MAP.put("Bug Report Trace Button", "Tombol Jejak Laporan Bug");
        MAP.put("Build %s is not base Octopath Traveler II 1.0.0.", "Build %s bukan Octopath Traveler II 1.0.0 dasar.");
        MAP.put("Button Opacity", "Transparansi Tombol");
        MAP.put("Button Size", "Ukuran Tombol");
        MAP.put("Button opacity", "Transparansi tombol");
        MAP.put("Button size", "Ukuran tombol");
        MAP.put("CANCEL", "BATAL");
        MAP.put("CHECK AGAIN", "CEK LAGI");
        MAP.put("CHOOSE", "PILIH");
        MAP.put("CHOOSE GAME", "PILIH GAME");
        MAP.put("CHOOSE IMAGE", "PILIH GAMBAR");
        MAP.put("CHOOSE KEYS", "PILIH KEYS");
        MAP.put("CHOOSE YOUR GAME", "PILIH GAME KAMU");
        MAP.put("CLARITY", "KETAJAMAN");
        MAP.put("CLOSE", "TUTUP");
        MAP.put("CONTROLS", "KONTROL");
        MAP.put("CREDITS", "KREDIT");
        MAP.put("Camera Drag Speed", "Kecepatan Geser Kamera");
        MAP.put("Cancel", "Batal");
        MAP.put("Cannot read %s. Please pick your game file again.", "Tidak bisa membaca %s. Pilih lagi file game kamu.");
        MAP.put("Chakeyy - Optimization, UE4/NVN rendering fixes, 5-tap CAS, launcher overhaul & maintenance.\nxg-hinata - Initial engine bring-up & early fixes (handed over to Chakeyy).\n\nUpstream: Brandon04Gonzalez, BelmanteGu, Ryujinx/Ryubing & libadrenotools (MIT).\nEngine only. No game files or keys included.", "Chakeyy - Optimasi, perbaikan rendering UE4/NVN, CAS 5-tap, perombakan launcher & pemeliharaan.\nxg-hinata - Pengembangan awal engine & perbaikan awal (diserahkan ke Chakeyy).\n\nUpstream: Brandon04Gonzalez, BelmanteGu, Ryujinx/Ryubing & libadrenotools (MIT).\nHanya engine. Tidak menyertakan file game atau keys.");
        MAP.put("Character Screen Sparkle", "Kilau Layar Karakter");
        MAP.put("Choose", "Pilih");
        MAP.put("Choose a picture", "Pilih gambar");
        MAP.put("Choose prod.keys", "Pilih prod.keys");
        MAP.put("Choose the base game's .nsp or .xci file (not an update).", "Pilih file .nsp atau .xci game dasar (bukan update).");
        MAP.put("Choose the base game's .nsp or .xci file (not the update's).", "Pilih file .nsp atau .xci game dasar (bukan milik update).");
        MAP.put("Choose the game", "Pilih game");
        MAP.put("Choose your game file (a Octopath Traveler II 1.0.0 .nsp or .xci) and your prod.keys.", "Pilih file game kamu (.nsp atau .xci Octopath Traveler II 1.0.0) dan prod.keys.");
        MAP.put("Cloud Shadows", "Bayangan Awan");
        MAP.put("Compartir archivo de registros", "Bagikan file log");
        MAP.put("Console Keys (prod.keys)", "Kunci Konsol (prod.keys)");
        MAP.put("Controller Button Style", "Gaya Tombol Controller");
        MAP.put("Controls position", "Posisi kontrol");
        MAP.put("Controls saved", "Kontrol disimpan");
        MAP.put("Could not load that image.", "Gambar itu tidak bisa dimuat.");
        MAP.put("Could not write config.txt", "Tidak bisa menulis config.txt");
        MAP.put("Custom GPU Driver", "Driver GPU Kustom");
        MAP.put("Custom image active", "Gambar kustom aktif");
        MAP.put("DARK", "GELAP");
        MAP.put("DATA", "DATA");
        MAP.put("DISPLAY", "LAYAR");
        MAP.put("Data folder ready", "Folder data siap");
        MAP.put("Data ready: %s", "Data siap: %s");
        MAP.put("Default wallpaper restored", "Wallpaper bawaan dikembalikan");
        MAP.put("Done. You can play now.", "Selesai. Kamu bisa main sekarang.");
        MAP.put("Drag and place touch buttons right on screen", "Seret dan taruh tombol sentuh langsung di layar");
    }

    private static void fill1() {
        MAP.put("Drag the controls where you want them.\nThe d-pad and A B X Y move together. Red: they touch.", "Seret kontrol ke posisi yang kamu mau.\nD-pad dan A B X Y bergerak bersama. Merah: saling bersentuhan.");
        MAP.put("Driver import failed", "Impor driver gagal");
        MAP.put("Driver imported", "Driver berhasil diimpor");
        MAP.put("EDIT LAYOUT", "UBAH TATA LETAK");
        MAP.put("EFFECTS", "EFEK");
        MAP.put("EXPORT", "EKSPOR");
        MAP.put("Edge Smoothing (FXAA)", "Penghalusan Tepi (FXAA)");
        MAP.put("Edit Button Layout", "Ubah Tata Letak Tombol");
        MAP.put("Export", "Ekspor");
        MAP.put("Export Debug Logs", "Ekspor Log Debug");
        MAP.put("Export failed", "Ekspor gagal");
        MAP.put("Extra reflections on lakes, sea, and wet stone", "Pantulan tambahan di danau, laut, dan batu basah");
        MAP.put("Extra upscaling pass for the final picture", "Tahap upscaling tambahan untuk gambar akhir");
        MAP.put("Extracting the game's shaders (%d of %d)\u2026", "Mengekstrak shader game (%d dari %d)\u2026");
        MAP.put("FAST", "CEPAT");
        MAP.put("FILES", "FILE");
        MAP.put("FOLDER", "FOLDER");
        MAP.put("FPS Counter", "Penghitung FPS");
        MAP.put("FPS counter", "Penghitung FPS");
        MAP.put("Fast", "Cepat");
        MAP.put("Fill Whole Screen", "Penuhi Seluruh Layar");
        MAP.put("Finishing\u2026", "Menyelesaikan\u2026");
        MAP.put("Folder", "Folder");
        MAP.put("Frame Rate Limit", "Batas Frame Rate");
        MAP.put("Frame rate", "Frame rate");
        MAP.put("Frosted blur behind menus in combat", "Blur seperti kaca buram di belakang menu saat bertarung");
        MAP.put("Fullscreen (stretch)", "Layar penuh (rentang)");
        MAP.put("GAME FILE MISSING", "FILE GAME HILANG");
        MAP.put("GAMEPAD", "GAMEPAD");
        MAP.put("GRANT ACCESS", "BERI AKSES");
        MAP.put("GRAPHICS", "GRAFIK");
        MAP.put("Game", "Game");
        MAP.put("Game File (.nsp / .xci)", "File Game (.nsp / .xci)");
        MAP.put("Game Language", "Bahasa Game");
        MAP.put("Game Vibration", "Getaran Game");
        MAP.put("Game file (.nsp / .xci)", "File game (.nsp / .xci)");
        MAP.put("Game ready: %s", "Game siap: %s");
        MAP.put("Game: %s. It needs preparing: once, a few minutes.", "Game: %s. Perlu disiapkan: cukup sekali, beberapa menit.");
        MAP.put("Game: %s. Needs one-time shader setup (a few minutes).", "Game: %s. Perlu penyiapan shader sekali saja (beberapa menit).");
        MAP.put("Grant access", "Beri akses");
        MAP.put("Graphics", "Grafik");
        MAP.put("Graphics Preset", "Preset Grafik");
        MAP.put("Ground & Wall Clarity", "Ketajaman Tanah & Dinding");
        MAP.put("HIGH", "TINGGI");
        MAP.put("HOME", "BERANDA");
        MAP.put("High", "Tinggi");
        MAP.put("Higher looks sharper; lower runs faster", "Lebih tinggi tampak lebih tajam; lebih rendah lebih cepat");
        MAP.put("Higher makes shadows cleaner", "Lebih tinggi bikin bayangan lebih bersih");
        MAP.put("Home Screen Shortcut Icon", "Ikon Pintasan Layar Utama");
        MAP.put("How big the on-screen buttons appear", "Seberapa besar tombol di layar tampil");
        MAP.put("How fast the camera turns when dragging on screen", "Seberapa cepat kamera berputar saat digeser di layar");
        MAP.put("How fast the on-screen movement stick responds", "Seberapa cepat stik gerak di layar merespons");
        MAP.put("How visible the touch buttons are over the game", "Seberapa terlihat tombol sentuh di atas game");
        MAP.put("IMPORT", "IMPOR");
        MAP.put("Icon", "Ikon");
        MAP.put("Import", "Impor");
        MAP.put("Import Saves", "Impor Save");
        MAP.put("Import ZIP/folder (JKSV, Checkpoint) or export backup to Download", "Impor ZIP/folder (JKSV, Checkpoint) atau ekspor cadangan ke Download");
        MAP.put("Import failed", "Impor gagal");
        MAP.put("Import saves", "Impor save");
        MAP.put("Initial Octopath Traveler II engine bring-up & early fixes prior to handoff", "Pengembangan awal engine Octopath Traveler II & perbaikan awal sebelum diserahkan");
        MAP.put("Interface", "Antarmuka");
        MAP.put("Internal storage/%s/exefs/main is not Octopath Traveler II 1.0.0 (build %s). Copy the exefs of the base game, without the update.", "Penyimpanan internal/%s/exefs/main bukan Octopath Traveler II 1.0.0 (build %s). Salin exefs dari game dasar, tanpa update.");
        MAP.put("Invisible Buttons", "Tombol Tak Terlihat");
        MAP.put("Keep touch areas working without showing button icons", "Area sentuh tetap berfungsi tanpa menampilkan ikon tombol");
        MAP.put("Keys", "Keys");
        MAP.put("Keys (prod.keys)", "Keys (prod.keys)");
        MAP.put("LARGE", "BESAR");
        MAP.put("LIGHT", "TERANG");
        MAP.put("LIVE", "LIVE");
        MAP.put("LOGS", "LOG");
        MAP.put("LOW", "RENDAH");
        MAP.put("Language for in-game text and subtitles", "Bahasa untuk teks dan subtitle di dalam game");
        MAP.put("Large", "Besar");
        MAP.put("Launcher Sounds", "Suara Launcher");
        MAP.put("Launcher Vibration", "Getaran Launcher");
        MAP.put("Launcher Wallpaper", "Wallpaper Launcher");
        MAP.put("Light Glow (Bloom)", "Cahaya Berpendar (Bloom)");
        MAP.put("Light tactile vibration on tabs, toggles, and Play", "Getaran ringan saat menekan tab, tombol, dan Main");
        MAP.put("Live enables real compass & touch; Static saves battery", "Live mengaktifkan kompas asli & sentuhan; Statis menghemat baterai");
    }

    private static void fill2() {
        MAP.put("Live preview behind this list as you adjust darkness", "Pratinjau langsung di belakang daftar ini saat kamu mengatur kegelapan");
        MAP.put("Logs exported to Download/octopath2-log.txt", "Log diekspor ke Download/octopath2-log.txt");
        MAP.put("Look again", "Cek lagi");
        MAP.put("Low", "Rendah");
        MAP.put("Low (0.5x - best performance)", "Rendah (0.5x - performa terbaik)");
        MAP.put("MED", "SED");
        MAP.put("MENU", "MENU");
        MAP.put("MISSING PROD.KEYS", "PROD.KEYS HILANG");
        MAP.put("Makes scenery and pixel art look crisper", "Bikin pemandangan dan pixel art tampak lebih tajam");
        MAP.put("Match A / B layout for Bluetooth or USB controllers", "Sesuaikan tata letak A / B untuk controller Bluetooth atau USB");
        MAP.put("Maxwell-to-SPIR-V shader translator (.NET NativeAOT) & custom Vulkan driver loader", "Penerjemah shader Maxwell ke SPIR-V (.NET NativeAOT) & pemuat driver Vulkan kustom");
        MAP.put("Medium", "Sedang");
        MAP.put("Memory Saver (3D Textures)", "Hemat Memori (Tekstur 3D)");
        MAP.put("Menu Sharpness", "Ketajaman Menu");
        MAP.put("Move", "Pindah");
        MAP.put("Move Stick Speed", "Kecepatan Stik Gerak");
        MAP.put("Moving cloud shadows drifting across outdoor areas", "Bayangan awan bergerak melintasi area luar ruangan");
        MAP.put("Multi-Thread Rendering", "Rendering Multi-Thread");
        MAP.put("No .so file inside", "Tidak ada file .so di dalamnya");
        MAP.put("No game file selected", "Belum ada file game dipilih");
        MAP.put("No save files were found in the selected ZIP or folder.", "Tidak ada file save di ZIP atau folder yang dipilih.");
        MAP.put("No saves", "Tidak ada save");
        MAP.put("No saves found", "Save tidak ditemukan");
        MAP.put("Normal", "Normal");
        MAP.put("Not a game file", "Bukan file game");
        MAP.put("Not a keys file", "Bukan file keys");
        MAP.put("OFF", "MATI");
        MAP.put("ON", "NYALA");
        MAP.put("ONE-TIME SETUP", "PENYIAPAN SEKALI");
        MAP.put("OPEN", "BUKA");
        MAP.put("ORIGINAL", "ASLI");
        MAP.put("Octopath Traveler II 1.0.0 base game", "Game dasar Octopath Traveler II 1.0.0");
        MAP.put("Off", "Mati");
        MAP.put("Off looks sharper on pixel art and runs faster", "Mati tampak lebih tajam di pixel art dan lebih cepat");
        MAP.put("On", "Nyala");
        MAP.put("On-Screen Buttons", "Tombol di Layar");
        MAP.put("On-screen controls", "Kontrol di layar");
        MAP.put("One-tap recommended setup (you can still fine-tune below)", "Pengaturan rekomendasi sekali ketuk (masih bisa disetel di bawah)");
        MAP.put("Only needed when capturing visual bug reports", "Hanya perlu saat mengambil laporan bug visual");
        MAP.put("Opening the game\u2026", "Membuka game\u2026");
        MAP.put("Optimization, UE4/NVN rendering fixes, 5-tap CAS, launcher overhaul & maintenance", "Optimasi, perbaikan rendering UE4/NVN, CAS 5-tap, perombakan launcher & pemeliharaan");
        MAP.put("Original (1.0x)", "Asli (1.0x)");
        MAP.put("Original Switch", "Switch Asli");
        MAP.put("Original Switch profile applied", "Profil Switch Asli diterapkan");
        MAP.put("PAGE", "HAL");
        MAP.put("PERFORMANCE", "PERFORMA");
        MAP.put("PERMISSION NEEDED", "BUTUH IZIN");
        MAP.put("PLAY", "MAIN");
        MAP.put("PLAY  \u25b6", "MAIN  \u25b6");
        MAP.put("PREPARE", "SIAPKAN");
        MAP.put("PREPARE GAME", "SIAPKAN GAME");
        MAP.put("Pending (one-time setup)", "Menunggu (penyiapan sekali)");
        MAP.put("Pick a ZIP file or a folder with Octopath Traveler II saves (as JKSV or Checkpoint export them, or the ZIP the Export button makes). Your current saves are copied aside first.", "Pilih file ZIP atau folder berisi save Octopath Traveler II (hasil ekspor JKSV atau Checkpoint, atau ZIP dari tombol Ekspor). Save kamu saat ini disalin dulu ke tempat lain.");
        MAP.put("Pick a ZIP file or folder with Octopath Traveler II saves (JKSV, Checkpoint, or an exported backup). Your current saves are backed up first.", "Pilih file ZIP atau folder berisi save Octopath Traveler II (JKSV, Checkpoint, atau cadangan hasil ekspor). Save kamu saat ini dicadangkan dulu.");
        MAP.put("Pick your Octopath Traveler II 1.0.0 .nsp or .xci file and prod.keys.", "Pilih file .nsp atau .xci Octopath Traveler II 1.0.0 dan prod.keys kamu.");
        MAP.put("Pick your console's prod.keys file so the launcher can open the game.", "Pilih file prod.keys konsolmu supaya launcher bisa membuka game.");
        MAP.put("Picture Sharpness", "Ketajaman Gambar");
        MAP.put("Pin a custom picture shortcut on your phone's home screen", "Sematkan pintasan gambar kustom di layar utama HP kamu");
        MAP.put("Play", "Main");
        MAP.put("Prepare", "Siapkan");
        MAP.put("Prepare the game", "Siapkan game");
        MAP.put("Prepared once to avoid in-game stutter", "Disiapkan sekali supaya game tidak patah-patah");
        MAP.put("Preparing the game", "Menyiapkan game");
        MAP.put("Prevents freezes when new effects appear", "Mencegah macet saat efek baru muncul");
        MAP.put("Quick Profile", "Profil Cepat");
        MAP.put("READY TO PLAY", "SIAP DIMAINKAN");
        MAP.put("REMOVE", "HAPUS");
        MAP.put("RESET", "ATUR ULANG");
        MAP.put("RESET TO AUTO", "KEMBALI KE OTOMATIS");
        MAP.put("ROW", "BARIS");
        MAP.put("Ready", "Siap");
        MAP.put("Ready (%d shaders)", "Siap (%d shader)");
        MAP.put("Remove %s and switch back to the system GPU driver?", "Hapus %s dan kembali ke driver GPU sistem?");
        MAP.put("Remove Custom Driver", "Hapus Driver Kustom");
        MAP.put("Remove your custom image and return to the default backdrop?", "Hapus gambar kustom dan kembali ke latar bawaan?");
        MAP.put("Required to open .nsp / .xci files", "Diperlukan untuk membuka file .nsp / .xci");
        MAP.put("Reset", "Atur ulang");
        MAP.put("Reset Wallpaper", "Atur Ulang Wallpaper");
        MAP.put("Resolution", "Resolusi");
        MAP.put("Rumble strength while playing", "Kekuatan getaran saat bermain");
    }

    private static void fill3() {
        MAP.put("SCREEN", "LAYAR");
        MAP.put("SELECT", "PILIH");
        MAP.put("SETTINGS", "PENGATURAN");
        MAP.put("SHARP", "TAJAM");
        MAP.put("SMALL", "KECIL");
        MAP.put("SMART", "PINTAR");
        MAP.put("SMOOTH 30", "MULUS 30");
        MAP.put("SOFT", "LEMBUT");
        MAP.put("SPEED", "KECEPATAN");
        MAP.put("STATIC", "STATIS");
        MAP.put("Save", "Simpan");
        MAP.put("Save Data", "Data Save");
        MAP.put("Saved to Download/%s. The Import button takes it back as is.", "Disimpan ke Download/%s. Tombol Impor bisa mengembalikannya apa adanya.");
        MAP.put("Saved to Download/%s. Use Import to restore.", "Disimpan ke Download/%s. Gunakan Impor untuk memulihkan.");
        MAP.put("Saves", "Save");
        MAP.put("Saves RAM on world textures; character sprites stay sharp", "Menghemat RAM di tekstur dunia; sprite karakter tetap tajam");
        MAP.put("Saves exported", "Save diekspor");
        MAP.put("Saves imported", "Save diimpor");
        MAP.put("Saves logcat and nx.log to Download/octopath2-log.txt", "Simpan logcat dan nx.log ke Download/octopath2-log.txt");
        MAP.put("Sets automatic visual effects for your phone", "Mengatur efek visual otomatis untuk HP kamu");
        MAP.put("Shader Cache", "Cache Shader");
        MAP.put("Shadow quality", "Kualitas bayangan");
        MAP.put("Shadows", "Bayangan");
        MAP.put("Share log file", "Bagikan file log");
        MAP.put("Sharp", "Tajam");
        MAP.put("Sharp keeps distant textures clear; Soft can help older phones", "Tajam menjaga tekstur jauh tetap jelas; Lembut bisa membantu HP lama");
        MAP.put("Shimmer effect on character story cards", "Efek berkilau pada kartu cerita karakter");
        MAP.put("Show or hide the virtual touch controller", "Tampilkan atau sembunyikan controller sentuh virtual");
        MAP.put("Shows live frame rate in the corner while playing", "Menampilkan frame rate langsung di pojok layar saat bermain");
        MAP.put("Small", "Kecil");
        MAP.put("Smooth 30 fps profile applied", "Profil mulus 30 fps diterapkan");
        MAP.put("Smooth Loading", "Loading Mulus");
        MAP.put("Soft", "Lembut");
        MAP.put("Soft glow around lanterns, fire, and magic", "Cahaya lembut di sekitar lentera, api, dan sihir");
        MAP.put("Soft menu chimes when switching tabs and tapping Play", "Bunyi lembut saat pindah tab dan menekan Main");
        MAP.put("Splits graphics work across CPU cores for higher FPS", "Membagi kerja grafik ke beberapa inti CPU untuk FPS lebih tinggi");
        MAP.put("Stick", "Stik");
        MAP.put("Storage access is needed to read your Octopath Traveler II files.", "Akses penyimpanan diperlukan untuk membaca file Octopath Traveler II kamu.");
        MAP.put("Stretches the picture to remove black side bars", "Merentangkan gambar untuk menghilangkan bar hitam di samping");
        MAP.put("Super Resolution (FSR)", "Super Resolusi (FSR)");
        MAP.put("Super resolution (FSR 1.0)", "Super resolusi (FSR 1.0)");
        MAP.put("System Driver", "Driver Sistem");
        MAP.put("System driver", "Driver sistem");
        MAP.put("System driver restored", "Driver sistem dikembalikan");
        MAP.put("TOUCH", "SENTUH");
        MAP.put("Text and subtitle language", "Bahasa teks dan subtitle");
        MAP.put("That file has no keys (header_key). Choose your console's prod.keys.", "File itu tidak punya keys (header_key). Pilih prod.keys konsolmu.");
        MAP.put("That picture could not be used.", "Gambar itu tidak bisa dipakai.");
        MAP.put("The game could not be opened", "Game tidak bisa dibuka");
        MAP.put("The game could not be prepared: ", "Game tidak bisa disiapkan: ");
        MAP.put("The game file can no longer be read (%s): choose it again.", "File game tidak bisa dibaca lagi (%s): pilih ulang.");
        MAP.put("There are no saves yet.", "Belum ada save.");
        MAP.put("This is needed only once. Keep the app open until it ends (a few minutes).", "Ini hanya perlu sekali. Biarkan aplikasi terbuka sampai selesai (beberapa menit).");
        MAP.put("Todos los efectos est\u00e1n en Auto", "Semua efek diatur ke Otomatis");
        MAP.put("Translating the shaders (%d of %d)\u2026", "Menerjemahkan shader (%d dari %d)\u2026");
        MAP.put("Turns character and world shadows on or off", "Menyalakan atau mematikan bayangan karakter dan dunia");
        MAP.put("Using default Sea Chart & Real Compass", "Memakai Peta Laut & Kompas Asli bawaan");
        MAP.put("Visual effects reset to Auto", "Efek visual dikembalikan ke Otomatis");
        MAP.put("WRONG GAME VERSION", "VERSI GAME SALAH");
        MAP.put("Wallpaper", "Wallpaper");
        MAP.put("Wallpaper Dim", "Redup Wallpaper");
        MAP.put("Wallpaper Motion", "Gerakan Wallpaper");
        MAP.put("Wallpaper applied", "Wallpaper diterapkan");
        MAP.put("Water Reflections", "Pantulan Air");
        MAP.put("Writes technical info to nx.log for troubleshooting", "Menulis info teknis ke nx.log untuk pemecahan masalah");
        MAP.put("Your home screen does not support shortcuts.", "Layar utama kamu tidak mendukung pintasan.");
        MAP.put("Your prod.keys file is missing.", "File prod.keys kamu tidak ada.");
        MAP.put("ZIP FILE", "FILE ZIP");
        MAP.put("ZIP file", "File ZIP");
        MAP.put("prod.keys installed", "prod.keys terpasang");
        MAP.put("prod.keys missing", "prod.keys tidak ada");
    }

    static {
        fill0();
        fill1();
        fill2();
        fill3();
    }

    private static File marker() {
        try {
            return new File(ModMenu.gameDir(), "launcher_lang.txt");
        } catch (Throwable t) {
            return null;
        }
    }

    private static int resolve() {
        try {
            File f = marker();
            if (f != null && f.isFile()) {
                java.io.FileInputStream in = new java.io.FileInputStream(f);
                byte[] b = new byte[16];
                int n = in.read(b);
                in.close();
                String s = n > 0 ? new String(b, 0, n, "UTF-8").trim().toLowerCase(Locale.ROOT) : "";
                if (s.equals("id")) return 1;
                if (s.equals("en")) return 0;
            }
        } catch (Throwable ignored) {
        }
        String l = Locale.getDefault().getLanguage();
        return (l.equals("in") || l.equals("id")) ? 1 : 0;
    }

    public static boolean isEnabled() {
        if (mode < 0) mode = resolve();
        return mode == 1;
    }

    /** Returns true if the choice was also saved to disk. */
    public static boolean setEnabled(boolean on) {
        mode = on ? 1 : 0;
        try {
            File f = marker();
            if (f == null) return false;
            FileOutputStream o = new FileOutputStream(f);
            o.write((on ? "id" : "en").getBytes("UTF-8"));
            o.close();
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    /** Called from Lang.t: translated text, or null to keep the original behaviour. */
    public static String tr(String en) {
        if (en == null) return null;
        try {
            if (!isEnabled()) return null;
            return MAP.get(en);
        } catch (Throwable t) {
            return null;
        }
    }
}
