# Penganalisis Leksikal JFlex - Panduan Pengguna

## Apakah projek ini?

Projek ini adalah **penganalisis leksikal** (juga dipanggil **tokenizer**) untuk bahasa pengaturcaraan Java. Fikirkan ia sebagai alat yang membaca kod Java dan memecahkannya kepada bahagian-bahagian kecil yang bermakna dipanggil **token**.

### Apa yang dilakukannya?
- Membaca kod Java (dari fail atau teks)
- Mengenal pasti bahagian-bahagian berbeza seperti kata kunci, nombor, pengendali, dll.
- Melaporkan sebarang ralat yang dijumpai
- Menunjukkan kepada anda pecahan terperinci tentang apa yang dijumpai

## Keperluan Awal

Sebelum anda bermula, pastikan anda mempunyai:
- **Java JDK 8 atau lebih tinggi** dipasang pada komputer anda
- **Windows PowerShell** (untuk muat turun automatik)
- Pengetahuan asas tentang cara menggunakan baris arahan

### Cara memeriksa jika Java dipasang:
1. Buka Command Prompt atau PowerShell
2. Taip: `java -version`
3. Jika anda melihat maklumat versi, Java telah dipasang
4. Jika anda mendapat ralat, muat turun dan pasang Java dari [laman web Oracle](https://www.oracle.com/java/technologies/downloads/)

## Memulakan

### Langkah 1: Muat Turun dan Persediaan

1. **Muat turun fail projek** (jika anda belum melakukannya)
2. **Buka Command Prompt atau PowerShell**
3. **Pergi ke folder projek:**
   ```bash
   cd C:\JFLEX
   ```

### Langkah 2: Membina Projek

1. **Jalankan skrip pembinaan:**
   ```bash
   build.bat
   ```

2. **Apa yang berlaku semasa pembinaan:**
   - Memuat turun alat JFlex (jika belum dimuat turun)
   - Menjana JavaLexer.java dari JavaLexer.flex
   - Mengkompil semua fail Java

3. **Anda sepatutnya melihat:**
   ```
   Building JFlex Lexical Analyzer...
   Generating JavaLexer.java from JavaLexer.flex...
   Compiling Java files...
   Build completed successfully!
   ```

### Langkah 3: Menjalankan Penganalisis Leksikal

#### Pilihan A: Jalankan dengan kod sampel lalai
```bash
java Main
```

#### Pilihan B: Analisis fail Java tertentu
```bash
java Main Example1_NoErrors.java
```

## Memahami Output

Apabila anda menjalankan penganalisis leksikal, anda akan melihat output seperti ini:

```
============================================================
ANALISIS LEKSIKAL: Example1_NoErrors.java
============================================================

ANALISIS TOKEN:
------------------------------------------------------------
No.   Jenis Token          Leksem          Lokasi
------------------------------------------------------------
1     IDENTIFIER          public          Line 0, Col 0
2     IDENTIFIER          class           Line 0, Col 0
3     IDENTIFIER          Example1_NoErrors Line 0, Col 0
4     DELIMITER           {               Line 0, Col 0
...
```

### Apa maksud setiap lajur:

| Lajur | Penerangan |
|-------|------------|
| **No.** | Nombor token (1, 2, 3, dll.) |
| **Jenis Token** | Jenis token apa (kata kunci, pengendali, dll.) |
| **Leksem** | Teks sebenar yang dijumpai dalam kod |
| **Lokasi** | Di mana dalam fail ia dijumpai (baris dan lajur) |

### Jenis Token Biasa:

| Jenis Token | Contoh | Penerangan |
|-------------|--------|------------|
| `IDENTIFIER` | `public`, `class`, `main`, `x` | Nama kelas, kaedah, pembolehubah |
| `VAR_DECL_KEYWORD` | `int`, `String`, `boolean` | Kata kunci jenis pembolehubah |
| `ASSIGNMENT_OP` | `=`, `+=`, `-=` | Pengendali pemberian nilai |
| `INTEGER_LITERAL` | `42`, `100`, `0` | Nombor |
| `STRING_LITERAL` | `"Hello World"` | Teks dalam tanda petikan |
| `DELIMITER` | `{`, `}`, `(`, `)`, `;` | Tanda baca |
| `COMMENT` | `// Ini adalah komen` | Komen dalam kod |

## Program Contoh yang Disertakan

Projek ini datang dengan beberapa fail Java contoh untuk diuji:

### Program Tanpa Ralat:
- **Example1_NoErrors.java** - Program mudah dengan semua 5 komponen
- **Example2_NoErrors.java** - Program yang lebih kompleks dengan jenis data berbeza

### Program dengan Ralat:
- **Example3_WithErrors.java** - Mengandungi ralat yang sengaja
- **Example4_WithErrors.java** - Jenis ralat yang berbeza
- **SimpleErrorTest.java** - Demonstrasi ralat mudah

## Menguji Senario Berbeza

### Ujian 1: Kod Java yang Sah
```bash
java Main Example1_NoErrors.java
```
**Hasil Dijangka:** Tiada ralat dijumpai, senarai token terperinci

### Ujian 2: Kod dengan Ralat
```bash
java Main SimpleErrorTest.java
```
**Hasil Dijangka:** Mesej ralat menunjukkan apa yang salah

### Ujian 3: Sampel Lalai
```bash
java Main
```
**Hasil Dijangka:** Analisis kod sampel terbina dalam

## Memahami Mesej Ralat

Apabila penganalisis menjumpai ralat, anda akan melihat sesuatu seperti:

```
RALAT YANG DIJUMPAI:
------------------------------------------------------------
  Ralat pada Line 7, Col 0: '@'
  Ralat pada Line 9, Col 0: '''
```

### Jenis Ralat Biasa:

| Ralat | Apa maksudnya | Contoh |
|-------|---------------|--------|
| `@` | Aksara tidak sah | `int @invalid = 5;` |
| `'` | Literal aksara tidak tertutup | `char c = 'AB';` |
| Nombor dalam pengenalan | Nama pembolehubah tidak sah | `int 123bad = 5;` |

## Mencipta Fail Ujian Sendiri

Anda boleh mencipta fail Java sendiri untuk diuji:

1. **Cipta fail baru** (cth., `MyTest.java`)
2. **Tambah beberapa kod Java** (dengan atau tanpa ralat)
3. **Jalankan penganalisis:**
   ```bash
   java Main MyTest.java
   ```

### Contoh fail ujian:
```java
public class MyTest {
    public static void main(String[] args) {
        int x = 10;
        String message = "Hello";
        
        if (x > 5) {
            System.out.println(message);
        }
    }
}
```

## Penyelesaian Masalah

### Masalah: "Build failed"
**Penyelesaian:**
1. Pastikan Java dipasang: `java -version`
2. Periksa anda berada dalam direktori yang betul
3. Cuba jalankan `build.bat` lagi

### Masalah: "File not found"
**Penyelesaian:**
1. Pastikan fail wujud dalam direktori semasa
2. Periksa ejaan nama fail
3. Gunakan sambungan fail yang betul (.java)

### Masalah: "Permission denied"
**Penyelesaian:**
1. Jalankan Command Prompt sebagai Administrator
2. Periksa kebenaran fail
3. Pastikan anda mempunyai akses tulis ke direktori

### Masalah: "Java not found"
**Penyelesaian:**
1. Pasang Java JDK
2. Tambah Java ke PATH sistem anda
3. Mulakan semula Command Prompt selepas pemasangan

## Penggunaan Lanjutan

### Menganalisis Berbilang Fail
Anda boleh menganalisis berbilang fail satu persatu:
```bash
java Main file1.java
java Main file2.java
java Main file3.java
```

### Memahami Taburan Token
Ringkasan menunjukkan berapa banyak token setiap jenis yang dijumpai:
```
Taburan token:
  IDENTIFIER           : 15
  DELIMITER            : 12
  VAR_DECL_KEYWORD     : 4
  ASSIGNMENT_OP        : 3
```

### Nombor Baris dan Lajur
Lokasi menunjukkan tepat di mana setiap token dijumpai:
- **Line 0, Col 0** = Aksara pertama fail
- **Line 5, Col 10** = Aksara ke-10 pada baris 6

## Apa Maksud 5 Komponen Java

Penganalisis mengenali 5 komponen utama Java ini:

1. **Pengisytiharan Pembolehubah** - Apabila anda mengisytiharkan pembolehubah seperti `int x;`
2. **Pemberian Nilai** - Apabila anda memberikan nilai seperti `x = 5;`
3. **Pemilihan** - Apabila anda menggunakan pernyataan `if`, `else`, `switch`
4. **Gelung** - Apabila anda menggunakan gelung `for`, `while`, `do`
5. **Cetak** - Apabila anda menggunakan `System.out.println()` atau `System.out.print()`

## Petua untuk Hasil Terbaik

1. **Gunakan kod Java mudah** untuk ujian
2. **Periksa sintaks fail anda** sebelum menganalisis
3. **Lihat mesej ralat** untuk memahami apa yang salah
4. **Mulakan dengan fail contoh** untuk melihat bagaimana ia berfungsi
5. **Baca jenis token** untuk memahami apa yang dijumpai

## Mendapatkan Bantuan

Jika anda menghadapi masalah:
1. Periksa panduan pengguna ini dahulu
2. Lihat fail contoh untuk rujukan
3. Pastikan kod Java anda betul secara sintaks
4. Cuba contoh mudah sebelum yang kompleks

## Ringkasan

Penganalisis leksikal ini membantu anda:
- ✅ Memahami bagaimana kod Java dipecahkan kepada token
- ✅ Mencari ralat sintaks dalam kod Java anda
- ✅ Belajar tentang bahagian berbeza pengaturcaraan Java
- ✅ Berlatih konsep analisis leksikal

Ingat: Ini adalah alat pembelajaran yang direka untuk membantu anda memahami bagaimana pengkompil berfungsi dan bagaimana kod Java diproses!

## Istilah Penting

**Token:** Unit terkecil yang bermakna dalam bahasa pengaturcaraan
**Leksem:** Urutan aksara yang membentuk token
**Penganalisis Leksikal:** Program yang memecahkan kod sumber kepada token
**JFlex:** Alat untuk menjana penganalisis leksikal dalam Java
**Kompilasi:** Proses menukar kod sumber kepada kod mesin

## Contoh Penggunaan Praktikal

### Senario 1: Belajar Java
- Analisis kod Java mudah untuk memahami struktur
- Lihat bagaimana kata kunci dan pengendali dikenali

### Senario 2: Debugging
- Cari ralat sintaks dalam kod Java anda
- Fahami di mana ralat berlaku dalam fail

### Senario 3: Pendidikan
- Gunakan sebagai alat pengajaran untuk analisis leksikal
- Demonstrasi bagaimana pengkompil memproses kod

Dengan panduan ini, anda sepatutnya dapat menggunakan penganalisis leksikal JFlex dengan mudah dan berkesan!
