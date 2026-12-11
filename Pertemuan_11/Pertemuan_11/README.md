# Jawaban Latihan Pertemuan 11: Exception Handling

Semua source code ada di folder ini (`Soal1.java` sampai `Soal5.java`).
Cara menjalankan lewat terminal:

```
javac Soal1.java
java Soal1
```

---

## Soal 1 — Tebak Output (`try`, `catch`, `finally`)

File: [`Soal1.java`](Soal1.java)

**Output:**

```
A
C
D
E
```

**Alasan:**
Array `angka` hanya memiliki index 0–2, sehingga `angka[3]` melempar `ArrayIndexOutOfBoundsException`. Eksekusi di dalam blok `try` langsung berhenti pada baris tersebut, jadi baris `"B"` **tidak ikut tercetak**. Program kemudian masuk ke blok `catch` (mencetak `"C"`), lalu blok `finally` yang selalu dijalankan (mencetak `"D"`). Karena exception sudah ditangani, program berlanjut normal dan mencetak `"E"`.

---

## Soal 2 — Identifikasi Jenis Exception

File: [`Soal2.java`](Soal2.java) (program demo untuk membuktikan jawaban)

| No | Potongan Kode | Exception yang Muncul |
|----|---------------|-----------------------|
| 1 | `int hasil = 15 / 0;` | `ArithmeticException` (/ by zero) |
| 2 | `String nama = null; System.out.println(nama.length());` | `NullPointerException` |
| 3 | `int nilai = Integer.parseInt("sepuluh");` | `NumberFormatException` |
| 4 | `int[] data = {1, 2}; System.out.println(data[5]);` | `ArrayIndexOutOfBoundsException` |

---

## Soal 3 — Cari dan Perbaiki Bug (Debugging)

File: [`Soal3.java`](Soal3.java) (versi perbaikan)

**1. Urutan `catch` salah.**
`catch (Exception e)` diletakkan **sebelum** `catch (InputMismatchException e)`. `Exception` adalah superclass dari `InputMismatchException`, sehingga sudah menangkap semua exception dan blok `catch` di bawahnya tidak akan pernah tercapai. Hal ini menyebabkan **compile error** (*exception has already been caught*). Catch yang lebih spesifik harus ditulis lebih dulu, baru yang umum.

**2. Buffer `Scanner` tidak dikosongkan.**
Saat user memasukkan bukan angka, `nextInt()` melempar exception, tetapi token yang salah tetap tertinggal di buffer. Pada putaran `while (true)` berikutnya, `nextInt()` membaca token yang sama lagi dan gagal terus-menerus sehingga terjadi **infinite loop**. Solusinya, panggil `sc.nextLine()` di dalam `catch` untuk membuang input yang salah.

---

## Soal 4 — Penggunaan `throw` dan `throws`

File: [`Soal4.java`](Soal4.java)

**Output:**

```
Error: Saldo tidak mencukupi
```

Contoh kasus valid: `tarikSaldo(50000, 20000)` mencetak `Penarikan berhasil. Sisa saldo: 30000`.

---

## Soal 5 — Praktik Ngoding (Multi-catch + Loop + `finally`)

File: [`Soal5.java`](Soal5.java)

**Contoh Output:**

```
Masukkan bilangan a: sepuluh
Input harus berupa angka bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Pembagian dengan 0 tidak diperbolehkan!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 2
Hasil 10 / 2 = 5
--- Proses pengecekan selesai ---
```

Blok `finally` tercetak di setiap percobaan, termasuk saat `break` dijalankan, karena `finally` selalu dieksekusi sebelum keluar dari blok `try`.
