# Book Library SQLite Android Application

## 📚 Šta je Urađeno / Project Overview

Ovo je **Android aplikacija za upravljanje knjižnom bibliotekom** napravljena sa SQLite bazom podataka. Aplikacija omogućava:

✅ **Pregled svih knjiga** u listi sa svim detaljima  
✅ **Dodavanje novih knjiga** preko forme  
✅ **Skladištenje podataka** u SQLite bazi (ne briše se nakon gašenja aplikacije)  
✅ **Dinamički prikaz** knjiga sa RecyclerView adapterm  

---

## 🏗️ Struktura Projekta

```
SQLiteHelper/
│
├── app/
│   ├── src/main/
│   │   ├── java/com/example/sqlitehelper/
│   │   │   ├── MainActivity.java          ← Glavna aktivnost (prikaz liste knjiga)
│   │   │   ├── AddActivity.java           ← Forma za dodavanje knjige
│   │   │   ├── UpdateActivity.java        ← Budući modul za izmenu (placeholders)
│   │   │   ├── MyDatabaseHelper.java      ← SQLite baza podataka
│   │   │   └── CustomAdapter.java         ← RecyclerView adapter
│   │   │
│   │   └── res/layout/
│   │       ├── activity_main.xml          ← UI glavne aktivnosti
│   │       ├── activity_add.xml           ← UI forme za dodavanje
│   │       ├── activity_update.xml        ← UI (placeholders)
│   │       └── row_item.xml               ← Template za jednu knjigu u listi
│   │
│   └── build.gradle                       ← Dependencies
│
└── README.md                              ← Ova datoteka
```

---

## 📖 Kako Dodati Knjigu - KORAK PO KORAK

### 1️⃣ **Nalaziš se na glavnom ekranu (`MainActivity`)**
   - **Vidiš:** Listu svih knjiga sa naslovima, autorima, brojem stranica i cenama
   - **NE VIDIM KNJIGE?** → To je OK, osnovna lista je prazna! 📭

### 2️⃣ **Klikneš na `+` dugme (FloatingActionButton) u desnom donjem uglu**
   - Dugme je kreirano u `activity_main.xml` linija 33-43
   - U `MainActivity.java` linija 40-42 je postavljen click listener koji pali `AddActivity`

### 3️⃣ **Otvorio se ekran "Add Activity"**
   - Popunjaš ČETIRI polja:
     - 📝 **Book Title** (naziv knjige) - `activity_add.xml` linija 23-38
     - ✍️ **Book Author** (autor) - `activity_add.xml` linija 40-54
     - 📄 **Number of pages** (broj stranica) - `activity_add.xml` linija 56-70
     - 💵 **Book Price** (cena) - `activity_add.xml` linija 72-86

### 4️⃣ **Klikneš na "Add" dugme**
   - Trigger se `AddActivity.java` linija 38-47 - onClick listener
   - Fokusira se brisanje belih znakova: `.trim()`
   - Konverzija tipova:
     - Pages → Integer
     - Price → Double

### 5️⃣ **Poziva se `MyDatabaseHelper.addBook()` - BAZA RADI!**
   - 🗄️ Metoda je u `MyDatabaseHelper.java` linija 51-65
   - INSERT komanda se pravi sa `ContentValues` objektom
   - Ako je rezultat `== -1` → GREŠKA! Toast poruka "Failed" 
   - Ako je uspeš → Toast poruka "Added Successfully!" ✅
   - **Knjiga je sada u bazi!**

### 6️⃣ **Vraćaš se na `MainActivity`**
   - Pritiskom unazad ili završetkom `AddActivity`
   - **ALI** — lista još ne prikazuje novu knjigu jer `displayData()` nije ponovno pozvana
   - **Rešenje:** Osvezi aplikaciju (izlazi i ulazi ponovo ILI restartuj app) ⚡

### 7️⃣ **Vidim novu knjigu u listi!**
   - ✅ Knjiga je tamo sa svim detaljima
   - Svaka knjiga ima ID (automatski), Naslov, Autora, Stranице i Cenu
   - Sve je u SQLite bazi - neće biti obrisano čak i ako aplikaciju izgubiš! 💾

---

## 🔧 Detaljni Redosled Koda - KOJE LINIJE KUCA NAD ČEMU

### **FAZA 1: INICIJALIZACIJA BAZE (Startup)**

**Fajl:** `MyDatabaseHelper.java`

```
1. Linija 27-30:    Konstruktor - inicijalizuje pomoćnika baze
2. Linija 33-41:    onCreate() - OVO SE DEŠAVA PRVI PUT!
                    ↳ Pravi tabelu "my_library" sa 5 kolona:
                      _id (INTEGER PRIMARY KEY AUTOINCREMENT)
                      title (TEXT)
                      author (TEXT) 
                      pages (INTEGER)
                      price (REAL)
```

🔹 **VAŽNO:** onCreate() se živa SAMO prvi put kad korisnik pokrene app!  
Nakon toga, baza već postoji.

---

### **FAZA 2: GLAVNA AKTIVNOST - PRIKAZ LISTA**

**Fajl:** `MainActivity.java`

```
1. Linija 28-36:    onCreate() - inicijalizacija aktivnosti
2. Linija 38-39:    findViewById() - hvata RecyclerView i FloatingActionButton
3. Linija 40-42:    Postavlja se onClick listener na "+BUTTON
                    → Otpušta AddActivity
4. Linija 44-49:    Inicijalizuje se:
                    - MyDatabaseHelper myDB
                    - 5 ArrayList-a za podatke
5. Linija 51:       displayData() - čita iz baze!
6. Linija 53-54:    RecyclerView je postavljen sa:
                    - CustomAdapter (pretvara podatke u UI)
                    - LinearLayoutManager (red prikaza)
```

**Fajl:** `MainActivity.java` - Metoda `displayData()`

```
Linija 58:  Izvršava SELECT * iz "my_library" tabele
Linija 59-60: Ako nema nijedne knjige → Toast "No data."
Linija 62-68: Petlja kroz sve rezultate (SVAKA KNJIGA!):
              → getString(0) = ID
              → getString(1) = Title
              → getString(2) = Author
              → getString(3) = Pages
              → getString(4) = Price
              Sve se dodaju u ArrayListe
```

---

### **FAZA 3: FORMA ZA DODAVANJE**

**Fajl:** `AddActivity.java`

```
Linija 20-28:   onCreate() - inicijalizacija
Linija 30-33:   findViewById() - hvata 4 EditText polja iz activity_add.xml
Linija 36:      Hvata "Add" dugme

Linija 38-47:   onClick listener na Add dugme ⬇️
                ├─ Pravi novi MyDatabaseHelper
                └─ Poziva myDB.addBook() sa vrednostima iz EditText-a:
                   • title_input.getText().toString().trim()
                   • author_input.getText().toString().trim()
                   • Integer.parseInt(pages_input.getText().toString().trim())
                   • Double.parseDouble(price_input.getText().toString().trim())
```

---

### **FAZA 4: BAZA - DODAVANJE KNJIGE**

**Fajl:** `MyDatabaseHelper.java` - Metoda `addBook()`

```
Linija 52:      Dobija writable pristup bazi: getWritableDatabase()
Linija 53:      Pravi ContentValues objekat (kao "bag" za podatke)
Linija 55-58:   Stavlja vrednosti u bag:
                cv.put(COLUMN_TITLE, title)
                cv.put(COLUMN_AUTHOR, author)
                cv.put(COLUMN_PAGES, pages)
                cv.put(COLUMN_PRICE, price)
Linija 59:      INSERT u tabelu: db.insert(TABLE_NAME, null, cv)
                → Vraća ID nove knjige (ili -1 ako greška)
Linija 60-64:   Ako result == -1 → "Failed" Toast
                Inače → "Added Successfully!" Toast ✅
```

---

### **FAZA 5: PRIKAZ PODATAKA U LISTI**

**Fajl:** `CustomAdapter.java`

```
Linija 19-31:   Konstruktor - dobija context + 5 ArrayListova sa podacima

Linija 35-38:   onCreateViewHolder() 
                → Napravi jedan red (row_item.xml) za svaku knjgu
                
Linija 41-47:   onBindViewHolder() - POPUNA PODATKE U RED!
                holder.idText.setText(book_id.get(position))
                holder.titleText.setText(book_title.get(position))
                holder.authorText.setText(book_author.get(position))
                holder.pagesText.setText(book_pages.get(position))
                holder.priceText.setText(book_price.get(position))
                
                Position se promenija za svaki red (1, 2, 3...)

Linija 50-52:   getItemCount() - vraća broj knjiga u listi
```

---

## 🎨 UI LAYOUT - EKO PREGLED

### **KOMPLETNA REDOSLED UČITAVANJA:**

```
Korak 1: User otvaara aplikaciju
   ↓
Korak 2: Android učitava MainActivity
   |\
   | └─→ onCreate() se poziva
   |      └─→ setContentView(R.layout.activity_main)
   |          └─→ activity_main.xml se učitava sa UI:
   |              - Toolbar sa naslovom "Book Library"
   |              - RecyclerView (prazna lista)
   |              - FloatingActionButton "+" 
   |
   ├─→ displayData() se poziva
   |   └─→ Baza se čita (SELECT *)
   |       └─→ ArrayListe se popunjavaju (ili ostaju prazne)
   |
   └─→ RecyclerView se postavlja sa CustomAdapter
       └─→ PRIKAZ KNJIGA (ako postoje)


Korak 3: User klikne "+"
   ↓
   Android učitava AddActivity
   └─→ onCreate() se poziva
       └─→ setContentView(R.layout.activity_add)
           └─→ activity_add.xml se učitava sa UI:
               - Toolbar
               - 4 EditText polja
               - "Add" dugme

Korak 4: User unese podatke i klinka "Add"
   ↓
   onClick listener se triggeruje
   └─→ AddActivity.java makeCall(myDB.addBook(...))
       └─→ MyDatabaseHelper.addBook() se izvršava
           └─→ INSERT u SQLite bazu
               └─→ Toast poruka (Success/Failed)

Korak 5: User se vrati na MainActivity
   ↓
   📌 PROBLEM: displayData() već je pozvan!
      displayData() mobi se trebati ponovo pozvati
   
   ⚡ REŠENJE: 
   - Restartuj aplikaciju, ILI
   - Pozovi displayData() iz onResume() metode

Korak 6: Baza se čita ponovo
   ↓
   ArrayList-i se popunjavaju sa SVIM knjigama
   └─→ CustomAdapter ažurira RecyclerView
       └─→ BACA NOVE KNJIGE! ✅
```

---

## 💾 KAKO FUNKCIONIŠE SQLite BAZA

### **Šta se dešava u bazi kada dodaš knjigu:**

```sql
-- POČETAK BAZE (kreirana u onCreate())
CREATE TABLE my_library (
    _id INTEGER PRIMARY KEY AUTOINCREMENT,  -- Auto povećava
    title TEXT,                             -- Naziv knjige  
    author TEXT,                            -- Autor
    pages INTEGER,                          -- Broj stranica
    price REAL                              -- Cena (decimale)
);

-- KADA KLIKNEŠ "ADD" NA FORMI (addBook() metoda)
INSERT INTO my_library (title, author, pages, price) 
VALUES ('Vlad the Impaler', 'Steven Runciman', 200, 19.99);
-- Result: Baza vraća ID (npr. 1) = OK!

-- KADA OTVORIŠ GLAVNI EKRAN (displayData() metoda)
SELECT * FROM my_library;
-- Result: 
-- | _id | title          | author           | pages | price |
-- | 1   | Vlad the Imp.. | Steven Runciman  | 200   | 19.99 |
```

---

## 🚀 Redosled Kodiranja Ako Kukaš OD NULE

1. **MyDatabaseHelper.java**
   - Prvo: Deklaracija konstanti (linija 15-23)
   - Drugo: Konstruktor (linija 27-30)
   - Treće: onCreate() metoda - pravi tabelu (linija 33-41)
   - Četvrto: addBook() metoda - INSERT (linija 51-65)
   - Peto: readAllData() metoda - SELECT (linija 67-76)

2. **activity_main.xml** 
   - Prvo: ConstraintLayout
   - Drugo: Toolbar
   - Treće: RecyclerView
   - Četvrto: FloatingActionButton

3. **MainActivity.java**
   - Prvo: Deklaracija UI komponenta (linija 19-25)
   - Drugo: onCreate() - inicijalizacija (linija 28-55)
   - Treće: displayData() - čitanje iz baze (linija 57-70)

4. **activity_add.xml**
   - Prvo: 4 EditText polja
   - Drugo: Button za Submit

5. **AddActivity.java**
   - Prvo: Deklaracija EditText i Button (linija 16-17)
   - Drugo: onCreate() i findViewById() (linija 20-36)
   - Treće: onClick listener sa addBook() pozivom (linija 38-47)

6. **row_item.xml**
   - TextView za ID (hidden)
   - TextView za Title (bold, veći font)
   - TextView za Author
   - TextView za Pages
   - TextView za Price

7. **CustomAdapter.java**
   - Prvo: Konstruktor sa ArrayListama (linija 19-31)
   - Drugo: onCreateViewHolder() - pravi red (linija 35-38)
   - Treće: onBindViewHolder() - popunjava red (linija 41-47)
   - Četvrto: getItemCount() - broj stavki (linija 50-52)
   - Peto: ViewHolder inner class sa findViewById() (linija 54-65)

---

## ⚠️ Važne Napomene

### **Problem: Nove knjige nisu vidljive odmah**
- **Razlog:** `displayData()` se poziva samo jednom u `onCreate()`
- **Rešenje:** Pozovi `displayData()` ponovo kad se vraćaš na MainActivity (koristi `onResume()`)

### **Problem: Greška pri parsiranju broja**
- **Razlog:** Korisnik je unesen "abc" umesto broja
- **Rešenje:** Dodaj try-catch blok oko `Integer.parseInt()` i `Double.parseDouble()`

### **Problem: Toast poruke se ne vide**
- **Razlog:** Toast se prikazuje samo 2 sekunde
- **Rešenje:** Poruka je već proslala, ponovi akciju

---

## 🎯 Šta Nedostaje (Future Updates)

- ❌ Update (izmena) postojeće knjige → UpdateActivity (placeholders)
- ❌ Delete (brisanje) knjige
- ❌ Search/Filter funkcionalnost
- ❌ Sortiranje po popisu, ceni, itd.

---

## 📱 Finalni Pregled - Kako Radi Sve Zajedno

```
┌─────────────────────────────────────────────────────────┐
│ USER POKREĆE APP                                        │
└─────────────────┬───────────────────────────────────────┘
                  │
                  ▼
┌─────────────────────────────────────────────────────────┐
│ MainActivity UČITAVA se                                 │
│ ↳ myDB = new MyDatabaseHelper() → baza se kreira       │
│ ↳ displayData() → čita sve knjige iz baze               │
│ ↳ RecyclerView prikazuje listu                          │
└─────────────────┬───────────────────────────────────────┘
                  │
                  ├────────────────────────────┐
                  │                            │
                  ▼                            ▼
    ┌─────────────────────┐  ┌──────────────────────────┐
    │ USER KLINKA "+"     │  │ LISTA JE PRAZNA/PUNA     │
    └────────────┬────────┘  └──────────────────────────┘
                 │
                 ▼
    ┌─────────────────────────────────────────┐
    │ AddActivity UČITAVA se                  │
    │ ↳ Forma sa 4 polja                      │
    └────────────┬────────────────────────────┘
                 │
                 ▼
    ┌─────────────────────────────────────────┐
    │ USER POPUNJAVA PODATKE                  │
    │ ↳ Title                                 │
    │ ↳ Author                                │
    │ ↳ Pages                                 │
    │ ↳ Price                                 │
    └────────────┬────────────────────────────┘
                 │
                 ▼
    ┌─────────────────────────────────────────┐
    │ USER KLINKA "ADD" DUGME                 │
    └────────────┬────────────────────────────┘
                 │
                 ▼
    ┌─────────────────────────────────────────┐
    │ MyDatabaseHelper.addBook() se poziva    │
    │ ↳ INSERT se desava u bazi               │
    │ ↳ Toast: "Added Successfully!" ili ...  │
    └────────────┬────────────────────────────┘
                 │
                 ▼
    ┌─────────────────────────────────────────┐
    │ USER SE VRATI NA MAINACTIVITY           │
    │ ⚠️ PROBLEM: Lista nije ažurirana!       │
    │ ✅ REŠENJE: Restartuj app ili...       │
    │    Koristi onResume() da ponoveš čitanje│
    └────────────┬────────────────────────────┘
                 │
                 ▼
    ┌─────────────────────────────────────────┐
    │ displayData() PONOVO se poziva          │
    │ ↳ SELECT * iz baze                      │
    │ ↳ Novi i stari podaci se učitavaju      │
    │ ↳ RecyclerView se AŽURIRA!              │
    └─────────────────────────────────────────┘
                 │
                 ▼
    ┌─────────────────────────────────────────┐
    │ ✅ NOVA KNJIGA JE U LISTI!              │
    │ Ponos i sreća! 🎉                       │
    └─────────────────────────────────────────┘
```

---

## 📚 Zaključak

Ova aplikacija koristi **osnovnu SQLite arhitekturu**:

1. **Database Layer** (MyDatabaseHelper) - upravlja bazom
2. **Data Layer** (MainActivity + ArrayList) - čuva podatke u memoriji
3. **Presentation Layer** (CustomAdapter + RecyclerView) - prikazuje UI
4. **Input Layer** (AddActivity) - prikuplja podatke od korisnika

Sve je povezano i funkcioniše zajedno. Svaki klik i podatak ide kroz ove slojeve i završava u bazi! 💾✨

---

**Napravljeno:** June 2026  
**Verzija:** 1.0 (Basic Book Management)  
**Status:** ✅ Funkcionalno

