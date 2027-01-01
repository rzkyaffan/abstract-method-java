<!-- ========================================== -->
<!-- SLIDE 1: COVER                             -->
<!-- ========================================== -->
# 🎮 Belajar Java OOP: Abstract Class & Method
### *Panduan Ringkas: Inheritance, Abstraction, `@Override`, `this` vs `super`, & Object Casting*

---

<!-- ========================================== -->
<!-- SLIDE 2: APA ITU ABSTRACT CLASS?           -->
<!-- ========================================== -->
## 📌 Slide 1: Apa itu `abstract class`?

`abstract class` adalah kelas yang bersifat **konsep umum / blueprint** dan **tidak boleh dibuat menjadi objek secara langsung**.

* **Masalah:** Dalam game, tidak ada karakter yang kelasnya hanya "Hero" tanpa tipe. Yang ada adalah `HeroAgility` atau `HeroIntel`.
* **Solusi:** Beri keyword `abstract` pada `Hero` agar tidak ada yang bisa melakukan `new Hero()`.
* **Keuntungan:** Tetap bisa menampung **atribut**, **constructor**, dan **method biasa** yang akan diwariskan ke semua anaknya.

```text
          [ Hero ]  <-- abstract class (tidak pernah dibuat objek)
          /      \
      is-a        is-a
        /          \
[ HeroAgility ]  [ HeroIntel ]  <-- subclass (yang dibuat jadi objek)
```

> **Aturan Emas:**
> * `Hero h = new Hero();` ❌ **ERROR** (`Hero is abstract; cannot be instantiated`)
> * `Hero h = new HeroAgility("Jajang");` ✅ **BISA** (*upcasting* / polimorfisme)

---

<!-- ========================================== -->
<!-- SLIDE 3: APA ITU ABSTRACT METHOD?          -->
<!-- ========================================== -->
## 📌 Slide 2: Apa itu `abstract method`?

Method di dalam `abstract class` **tidak otomatis** ikut abstrak. Kita bisa mencampur dua jenis method:

1. **Concrete Method (Method Biasa):** Punya *body* `{ ... }`. Dipakai untuk perilaku yang **sama** di semua anak (contoh: `display()`, `setLevel()`).
2. **Abstract Method:** **Tidak punya *body***, diakhiri titik koma `;`. Dipakai untuk **"memaksa"** setiap anak membuat isi versinya sendiri (contoh: `levelUp()`).

| Aturan | Keterangan |
| :--- | :--- |
| **Lokasi** | Hanya boleh ada di dalam `abstract class` |
| **Penulisan** | `public abstract void levelUp();` *(tanpa `{ }`)* |
| **Efek** | Semua *subclass* **wajib** mengimplementasikannya, jika tidak akan *compile error* |

---

<!-- ========================================== -->
<!-- SLIDE 4: @OVERRIDE & THIS VS SUPER         -->
<!-- ========================================== -->
## 📌 Slide 3: `@Override`, `this.`, dan `super.`

### 1. Kenapa pakai `@Override`?
* Secara sintaks **tidak wajib**, tapi **sangat disarankan**.
* Berfungsi sebagai **pengaman anti-*typo*** (jika salah ketik `levelup()`, compiler langsung memberi tahu error).
* Memperjelas bahwa method tersebut menimpa/mengisi method dari *superclass*.

### 2. `this.setLevel(2)` vs `super.setLevel(2)`
Selama `HeroAgility` tidak meng-*override* method `setLevel()`:
* **`this.setLevel(2)`** → Mencari `setLevel` di `HeroAgility`, karena tidak ada, Java otomatis naik ke `Hero`.
* **`super.setLevel(2)`** → Langsung memanggil `setLevel` milik `Hero`.
* **Hasilnya sama persis.** Keduanya baru berbeda jika `HeroAgility` juga punya method `setLevel()` sendiri.

---

<!-- ========================================== -->
<!-- SLIDE 5: BONUS RECALL — OBJECT CASTING     -->
<!-- ========================================== -->
## 📌 Slide 4: Bonus Recall — Object Casting

*Casting* mengubah **tipe referensi**, bukan objek aslinya di memori. Hanya bisa dilakukan secara **vertikal**:

* **Upcasting (Subclass → Superclass):** Otomatis & aman.
  ```java
  Hero h = new HeroAgility("Jajang");
  ```
* **Downcasting (Superclass → Subclass):** Manual pakai `()`, berisiko `ClassCastException`.
  ```java
  HeroAgility ha = (HeroAgility) h;
  ```
  *Tips aman:* Cek dulu dengan `if (h instanceof HeroAgility ha)`.
* **Sibling Casting (Antar Saudara):** ❌ **TIDAK BISA** (`HeroAgility` tidak bisa di-cast ke `HeroIntel`).

---

<!-- ========================================== -->
<!-- SLIDE 6: STRUKTUR PROJECT                  -->
<!-- ========================================== -->
## 📌 Slide 5: Struktur Project

```text
abstract-method/
└── src/
    └── com/
        ├── abstrakinaja/
        │   └── Main.java
        └── hero/
            ├── Hero.java
            ├── HeroAgility.java
            └── HeroIntel.java
```

---

<!-- ========================================== -->
<!-- SLIDE 7: KODE LENGKAP (FULL CODE)          -->
<!-- ========================================== -->
## 📌 Slide 6: Implementasi Kode Lengkap

### 1. `src/com/hero/Hero.java`
> **Bug Fix:** Di `setLevel(int deltaLevel)`, gunakan `this.level += deltaLevel;` (bukan `this.level += level;`).

```java
package com.hero;

// Abstract Class
public abstract class Hero {
    public String name;
    private int level;

    public Hero(String name) {
        this.name = name;
        this.level = 1;
    }

    // Concrete method
    public void display() {
        System.out.println("Aku adalah " + this.name);
        System.out.println("Levelku adalah " + this.level);
    }

    // Abstract method (wajib tanpa body "{}")
    public abstract void levelUp();

    // Setter
    public void setLevel(int deltaLevel) {
        this.level += deltaLevel;
    }
}
```

### 2. `src/com/hero/HeroAgility.java`
```java
package com.hero;

// Inheritance dari abstract class
public class HeroAgility extends Hero {

    public HeroAgility(String name) {
        super(name);
    }

    @Override
    public void levelUp() {
        this.setLevel(2); // bisa juga super.setLevel(2) atau langsung setLevel(2)
    }
}
```

### 3. `src/com/hero/HeroIntel.java`
```java
package com.hero;

public class HeroIntel extends Hero {

    public HeroIntel(String name) {
        super(name);
    }

    @Override
    public void levelUp() {
        this.setLevel(1);
    }
}
```

### 4. `src/com/abstrakinaja/Main.java`
```java
package com.abstrakinaja;

import com.hero.Hero;
import com.hero.HeroAgility;
import com.hero.HeroIntel;

public class Main {
    public static void main(String[] args) {
        // Hero hero = new Hero("Error"); // ERROR: Hero is abstract!

        HeroAgility hero1 = new HeroAgility("Jajang");
        HeroIntel hero2 = new HeroIntel("Ucup");

        hero1.display();
        hero1.levelUp(); // Naik 2 level
        hero1.display();

        System.out.println("---");

        hero2.display();
        hero2.levelUp(); // Naik 1 level
        hero2.display();
    }
}
```