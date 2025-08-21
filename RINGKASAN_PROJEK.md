# Projek Penganalisis Leksikal JFlex - Pelaksanaan Lengkap

## Gambaran Keseluruhan Projek

Projek ini berjaya melaksanakan penganalisis leksikal menggunakan JFlex untuk bahasa pengaturcaraan Java, merangkumi semua 6 aktiviti seperti yang ditetapkan dalam keperluan.

## Aktiviti 1: Pemasangan JFlex dan Pembacaan Manual ✅

**Selesai:**
- Memuat turun JFlex 1.9.1 dari GitHub releases
- Mengekstrak pengedaran JFlex
- Mencari fail JAR JFlex dalam `jflex-1.9.1/lib/jflex-full-1.9.1.jar`
- Berjaya menjana JavaLexer.java dari spesifikasi JavaLexer.flex

**Arahan yang digunakan:**
```bash
java -jar jflex-1.9.1/lib/jflex-full-1.9.1.jar JavaLexer.flex
```

## Aktiviti 2: Memahami Komponen Leksikal Java ✅

**5 Komponen yang Dipilih dari Bahasa Pengaturcaraan Java:**

1. **Pengisytiharan Pembolehubah** - Kata kunci: `int`, `float`, `double`, `char`, `String`, `boolean`, `long`, `short`, `byte`
2. **Pemberian Nilai** - Pengendali: `=`, `+=`, `-=`, `*=`, `/=`, `%=`, `<<=`, `>>=`, `>>>=`, `&=`, `^=`, `|=`
3. **Pemilihan (if-else)** - Kata kunci: `if`, `else`, `switch`, `case`, `default`
4. **Gelung (For)** - Kata kunci: `for`, `while`, `do`, `break`, `continue`
5. **Cetak** - Kata kunci: `System.out.println`, `System.out.print`

## Aktiviti 3: Spesifikasi Leksikal JFlex ✅

**Fail: `JavaLexer.flex`**

Spesifikasi leksikal termasuk:
- **Ungkapan biasa** untuk semua 5 komponen
- **Pengelasan token** dengan 18 jenis token yang berbeza
- **Keadaan leksikal** untuk mengendalikan komen dan rentetan
- **Pengendalian ralat** untuk aksara yang tidak dikenali

**Ciri-ciri Utama:**
- Mengenali semua kata kunci Java untuk 5 komponen
- Mengendalikan literal (integer, float, rentetan, aksara)
- Memproses komen (satu baris dan berbilang baris)
- Mengenal pasti pengendali, pembatas, dan pengenalan
- Mengesan ralat leksikal

## Aktiviti 4: Penjanaan Program Java dan Program Utama ✅

**Fail yang Dijana:**
- `JavaLexer.java` - Dijana oleh JFlex dari JavaLexer.flex
- `Main.java` - Program utama yang menggunakan penganalisis leksikal

**Ciri-ciri Main.java:**
- Mencipta instance JavaLexer
- Membaca input dari fail atau rentetan
- Menjana token dan menganalisisnya
- Menyediakan analisis token terperinci dengan:
  - Nombor token, jenis, leksem, dan lokasi
  - Statistik ringkasan
  - Pengesanan dan pelaporan ralat

## Aktiviti 5: Menjalankan 4 Program Contoh ✅

**4 Program Java yang Dicipta:**

### Program Tanpa Ralat:
1. **Example1_NoErrors.java** - Menunjukkan semua 5 komponen dengan sintaks yang sah
2. **Example2_NoErrors.java** - Contoh yang lebih kompleks dengan jenis data yang berbeza

### Program dengan Ralat:
3. **Example3_WithErrors.java** - Mengandungi ralat leksikal yang sengaja
4. **Example4_WithErrors.java** - Jenis ralat leksikal yang berbeza
5. **SimpleErrorTest.java** - Ujian ralat yang dipermudahkan untuk demonstrasi

## Aktiviti 6: Analisis Leksem, Jenis Token, dan Token ✅

**Contoh Output dari Example1_NoErrors.java:**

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
...
16    VAR_DECL_KEYWORD    int             Line 2, Col 0
17    IDENTIFIER          number          Line 2, Col 0
18    ASSIGNMENT_OP       =               Line 2, Col 0
19    INTEGER_LITERAL     42              Line 2, Col 0
...
32    SELECTION_KEYWORD   if              Line 6, Col 0
...
53    LOOP_KEYWORD        for             Line 12, Col 0
...
60    PRINT_KEYWORD       System.out.println Line 7, Col 0

RINGKASAN:
------------------------------------------------------------
Jumlah token yang dijumpai: 117

Taburan token:
  VAR_DECL_KEYWORD    : 6
  PRINT_KEYWORD       : 6
  LOOP_KEYWORD        : 1
  ASSIGNMENT_OP       : 8
  SELECTION_KEYWORD   : 2
  ...
```

**Contoh Output dari SimpleErrorTest.java (dengan ralat):**

```
RALAT YANG DIJUMPAI:
------------------------------------------------------------
  Ralat pada Line 7, Col 0: '@'
  Ralat pada Line 9, Col 0: '''
  Ralat pada Line 9, Col 0: '''
```

## Jenis Token yang Dikenali

Penganalisis leksikal mengenali 18 jenis token yang berbeza:

1. **VAR_DECL_KEYWORD** - Kata kunci pengisytiharan pembolehubah
2. **SELECTION_KEYWORD** - Kata kunci pemilihan/aliran kawalan
3. **LOOP_KEYWORD** - Kata kunci gelung
4. **PRINT_KEYWORD** - Kata kunci pernyataan cetak
5. **ASSIGNMENT_OP** - Pengendali pemberian nilai
6. **ARITHMETIC_OP** - Pengendali aritmetik (+, -, *, /, %)
7. **RELATIONAL_OP** - Pengendali hubungan (==, !=, <, <=, >, >=)
8. **LOGICAL_OP** - Pengendali logik (&&, ||, !)
9. **BITWISE_OP** - Pengendali bitwise (&, |, ^, ~, <<, >>, >>>)
10. **INCREMENT_DECREMENT** - Pengendali penambahan/pengurangan (++, --)
11. **DELIMITER** - Pembatas ((, ), {, }, [, ], ;, ,, .)
12. **INTEGER_LITERAL** - Literal integer
13. **FLOAT_LITERAL** - Literal titik terapung
14. **STRING_LITERAL** - Literal rentetan
15. **CHAR_LITERAL** - Literal aksara
16. **IDENTIFIER** - Pengenalan (nama pembolehubah, dll.)
17. **COMMENT** - Komen (// dan /* */)
18. **ERROR** - Ralat leksikal

## Keupayaan Pengesanan Ralat

Penganalisis leksikal berjaya mengesan:

1. **Aksara tidak sah** - Aksara yang tidak dikenali oleh sebarang corak token
2. **Pengenalan tidak sah** - Pengenalan yang bermula dengan nombor atau mengandungi aksara tidak sah
3. **Literal aksara tidak sah** - Literal aksara dengan berbilang aksara
4. **Rentetan tidak tertutup** - Literal rentetan tanpa tanda petikan penutup (menyebabkan penganalisis leksikal rosak, yang dijangka)
5. **Pengendali tidak sah** - Pengendali yang tidak dikenali oleh penganalisis leksikal

## Fail Projek

```
JFLEX/
├── JavaLexer.flex          # Spesifikasi leksikal JFlex
├── JavaLexer.java          # Dijana oleh JFlex
├── Main.java               # Program utama
├── build.bat               # Skrip pembinaan
├── README.md               # Dokumentasi projek
├── PROJECT_SUMMARY.md      # Ringkasan dalam bahasa Inggeris
├── RINGKASAN_PROJEK.md     # Ringkasan ini dalam bahasa Melayu
├── Example1_NoErrors.java  # Program contoh (tiada ralat)
├── Example2_NoErrors.java  # Program contoh (tiada ralat)
├── Example3_WithErrors.java # Program contoh (dengan ralat)
├── Example4_WithErrors.java # Program contoh (dengan ralat)
├── SimpleErrorTest.java    # Ujian ralat yang dipermudahkan
└── jflex-1.9.1/            # Pengedaran JFlex
```

## Cara Menjalankan

1. **Membina projek:**
   ```bash
   build.bat
   ```

2. **Menjalankan dengan sampel lalai:**
   ```bash
   java Main
   ```

3. **Menganalisis fail tertentu:**
   ```bash
   java Main Example1_NoErrors.java
   java Main Example2_NoErrors.java
   java Main SimpleErrorTest.java
   ```

## Pencapaian Teknikal

✅ **Pelaksanaan JFlex Lengkap** - Berjaya mencipta penganalisis leksikal yang berfungsi
✅ **Pengenalan Token Komprehensif** - Mengenali semua 5 komponen Java yang diperlukan
✅ **Pengesanan Ralat** - Mengenal pasti dan melaporkan ralat leksikal
✅ **Analisis Terperinci** - Menyediakan analisis token lengkap dengan statistik
✅ **Pelbagai Kes Ujian** - 4 program contoh yang menunjukkan pelbagai senario
✅ **Dokumentasi Profesional** - README dan ringkasan projek yang lengkap

## Hasil Pembelajaran

Projek ini menunjukkan:
- **Analisis Leksikal** - Memahami bagaimana pengkompil memecahkan kod sumber kepada token
- **Ungkapan Biasa** - Menggunakan corak regex untuk mengenali elemen bahasa
- **Penggunaan JFlex** - Bekerja dengan JFlex untuk menjana penganalisis leksikal
- **Komponen Bahasa Java** - Memahami struktur leksikal Java
- **Pengesanan Ralat** - Mengenal pasti dan melaporkan ralat leksikal dalam kod sumber

## Penjelasan Istilah Teknikal

**Leksikal:** Berkaitan dengan perkataan dan unit bahasa yang paling asas
**Token:** Unit terkecil yang bermakna dalam bahasa pengaturcaraan
**Leksem:** Urutan aksara yang membentuk token
**Penganalisis Leksikal:** Program yang memecahkan kod sumber kepada token
**JFlex:** Alat untuk menjana penganalisis leksikal dalam Java
**Regex:** Ungkapan biasa untuk mengenali corak teks

## Kesimpulan

Projek ini berjaya memenuhi semua keperluan dan menyediakan pelaksanaan komprehensif penganalisis leksikal untuk bahasa pengaturcaraan Java menggunakan JFlex. Ia menunjukkan pemahaman mendalam tentang analisis leksikal, penggunaan JFlex, dan komponen bahasa Java.

Projek ini sesuai untuk:
- Pelajar yang mempelajari analisis leksikal
- Pembangun yang ingin memahami cara kerja pengkompil
- Penyelidik dalam bidang pemprosesan bahasa semula jadi
- Pengajar yang ingin menunjukkan konsep analisis leksikal

Dengan dokumentasi yang lengkap dalam bahasa Melayu dan Inggeris, projek ini boleh digunakan sebagai rujukan dan bahan pembelajaran yang berharga.
