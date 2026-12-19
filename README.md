# Portofolio Web Spring Boot & Pengujian HTTPie

Aplikasi web portofolio pribadi berbasis **Spring Boot 4.2.0 (Java 21)** menggunakan **Thymeleaf** untuk tampilan HTML responsif dan **REST API** (JSON) dengan validasi input, yang diuji menggunakan **HTTPie**.

## Teknologi yang Digunakan
- Java 21 & Maven
- Spring Boot (Spring Web MVC, Thymeleaf, Jakarta Validation)
- HTML5, CSS3 (Responsif), JavaScript (`fetch` API)
- HTTPie untuk pengujian endpoint

## Cara Menjalankan Aplikasi
1. Pastikan **Java 21** sudah terpasang (`java -version`).
2. Masuk ke folder proyek lalu jalankan perintah:
   - **Windows (CMD/PowerShell):**
     ```bash
     mvnw.cmd spring-boot:run
     ```
   - **macOS / Linux / Git Bash:**
     ```bash
     ./mvnw spring-boot:run
     ```
3. Buka browser dan akses: `http://localhost:8080/`

## Daftar Endpoint
| Metode | Endpoint | Fungsi | Status |
| :--- | :--- | :--- | :--- |
| `GET` | `/` | Halaman HTML portofolio | `200` |
| `GET` | `/api/profile` | Data profil JSON | `200` |
| `GET` | `/api/skills` | Daftar keahlian JSON | `200` |
| `GET` | `/api/projects` | Daftar proyek JSON | `200` |
| `GET` | `/api/projects/{id}` | Detail satu proyek | `200` / `404` |
| `POST` | `/api/projects` | Tambah proyek baru | `201` / `400` |
| `PUT` | `/api/projects/{id}` | Ubah proyek | `200` / `404` |
| `DELETE` | `/api/projects/{id}` | Hapus proyek | `204` / `404` |
| `POST` | `/api/contact` | Kirim pesan kontak | `201` / `400` |

## Contoh Pengujian dengan HTTPie
```bash
# Membaca data
http --print=hb GET :8080/
http GET :8080/api/profile
http GET :8080/api/skills
http GET :8080/api/projects
http GET :8080/api/projects/1

# Menambah, mengubah, dan menghapus
http POST :8080/api/projects judul="Sistem Absensi" deskripsi="Absensi berbasis web" teknologi="Spring Boot"
http PUT :8080/api/projects/1 judul="Judul Baru" deskripsi="Diperbarui" teknologi="Java"
http DELETE :8080/api/projects/1
http POST :8080/api/contact nama="Budi" email="budi@example.com" pesan="Halo"

# Uji kasus gagal (404 dan 400)
http GET :8080/api/projects/999
http POST :8080/api/contact nama="" email="salah" pesan=""
```

## Catatan Sumber & Bantuan
Struktur awal proyek dihasilkan melalui [start.spring.io](https://start.spring.io/), dan penyusunan kode serta template antarmuka dibantu menggunakan asisten AI (Gemini) untuk kemudian disesuaikan dengan data pribadi mahasiswa.
