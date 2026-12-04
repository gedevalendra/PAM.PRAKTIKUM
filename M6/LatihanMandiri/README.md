
### 1. JSONPlaceholder
`GET` `https://jsonplaceholder.typicode.com/users/1` -> `200 OK`

![Respon JSONPlaceholder](./image/Respon-jsonplaceholder.typicode.png)

### 2. GitHub API
`GET` `https://api.github.com/users/octocat` -> `200 OK`

![Respon GitHub API](./image/Respon-api.github.png)

### 3. Google
`GET` `https://www.google.com/` -> `200 OK`

![Respon Google](./image/Respon-google.png)

---

### Perbandingan curl -i ke /users/1 dan /users/999

1. GET https://jsonplaceholder.typicode.com/users/1
   - Kode Status: HTTP/1.1 200 OK
   - Content-Length: 509 bytes
   - Body: JSON lengkap berisi data user (id 1, name Leanne Graham, username Bret, email, address, phone, website, dan company)

2. GET https://jsonplaceholder.typicode.com/users/999
   - Kode Status: HTTP/1.1 404 Not Found
   - Content-Length: 2 bytes
   - Body: JSON kosong {} karena data dengan ID 999 tidak ditemukan di server

Hasil pengujian : keduanya mengembalikan Content-Type application/json. Endpoint /users/1 berhasil mengembalikan data lengkap (200 OK), sedangkan /users/999 gagal menemukan data (404 Not Found) sehingga body-nya kosong {}.

---

### Tabel REST Entitas Utama Proyek Kelompok

1. GET /peminjaman
   - Fungsi: Mengambil semua daftar pengajuan peminjaman ruang kelas dan LAB
   - Kode Status Sukses: 200 OK

2. GET /peminjaman/P001
   - Fungsi: Mengambil detail satu peminjaman berdasarkan ID (contoh: P001)
   - Kode Status Sukses: 200 OK (atau 404 Not Found jika ID tidak ada)

3. POST /peminjaman
   - Fungsi: Membuat atau mengajukan peminjaman ruang kelas atau LAB baru
   - Kode Status Sukses: 201 Created

4. PUT /peminjaman/P001
   - Fungsi: Mengubah atau memperbarui data peminjaman ID P001
   - Kode Status Sukses: 200 OK

5. DELETE /peminjaman/P001
   - Fungsi: Menghapus atau membatalkan data peminjaman ID P001
   - Kode Status Sukses: 200 OK atau 204 No Content

---

### Uji Mode Pesawat (Keadaan Gagal + Coba Lagi)
![Mode Pesawat On](./image/ModePesawatOn.png)
