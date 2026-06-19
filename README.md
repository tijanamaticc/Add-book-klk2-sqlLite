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

## 🎓 Zaključak

Ova aplikacija koristi **klasičnu CRUD (Create, Read, Update, Delete) arhitekturu** sa SQLite bazom:

### **Slojevi arhitekture:**
1. **Database Layer** (`MyDatabaseHelper`) - upravlja bazom
   - `onCreate()` - kreira tabelu
   - `addBook()` - INSERT
   - `readAllData()` - SELECT
   - `updateBook()` - UPDATE
   - `deleteBook()` - DELETE

2. **Data Layer** (`MainActivity` + `ArrayList`) - čuva podatke u memoriji
   - `displayData()` - čita iz baze
   - `onResume()` - osvežava podatke svaki put

3. **Presentation Layer** (`CustomAdapter` + `RecyclerView`) - prikazuje UI
   - `onCreateViewHolder()` - kreira red
   - `onBindViewHolder()` - popunjava red
   - `onClick Listener` - otvara UpdateActivity

4. **Input Layer** (`AddActivity` + `UpdateActivity`) - prikuplja podatke od korisnika
   - `AddActivity` - forma za dodavanje
   - `UpdateActivity` - forma za izmenu i brisanje

### **Tok podataka:**
User Input → Activity → Database Helper → SQLite → ArrayList → Adapter → RecyclerView → Display ↻

Sve je povezano i funkcioniše zajedno. Svaki klik i podatak ide kroz ove slojeve! 💾✨

---

## 🔧 ISPRAVKE - VERZIJA 2.1 (Funkcionalnost potpuno ispravljena)

### **Problemi koji su bili:**
❌ Nova knjiga se ne vidi odmah  
❌ Nakon Add/Update/Delete, aplikacija ostaje na toj aktivnosti  
❌ Greške pri parsiranju brojeva (crash)  
❌ Adapter se nije osvežavao  

### **Rešenja koja su primenjena:**

#### **1. Dodao `finish()` u sve aktivnosti**
- **AddActivity** - Linija 58: `finish()` zatvara aktivnost i vraća na MainActivity
- **UpdateActivity** - Linija 58 (Update) i 70 (Delete): `finish()` vraća korisnika
- **Rezultat:** 🎯 Odmah vidis novi/ažurirani/obrisani podatak!

#### **2. Dodao `notifyDataSetChanged()` u MainActivity**
- **MainActivity** - Linija 68: `customAdapter.notifyDataSetChanged()` u `onResume()`
- **CustomAdapter** - Sada je globalna promenljiva (linija 25, 53)
- **Rezultat:** 🎯 RecyclerView se osvežava automatski!

#### **3. Error Handling - Try-Catch blok**
- **AddActivity** - Linija 41-61: Try-catch za NumberFormatException
- **UpdateActivity** - Linija 41-61: Try-catch za NumberFormatException
- **Validacija:** Provera da li su polja popunjena (`.isEmpty()`)
- **Rezultat:** 🎯 Ako korisnik unese "abc" za Pages - prikaže se Toast umesto crash-a!

#### **4. onResume() metoda u MainActivity**
- **MainActivity** - Linija 59-69: Osvežavanje svaki put kad se korisnik vrati
- **Što se dešava:** Clear, displayData(), notifyDataSetChanged()
- **Rezultat:** 🎯 Lista se UVEK ažurira bez osvežavanja ručno!

---

## 🧪 SADA ISPRAVLJENA TESTIRANJA

### **TEST 1: Dodavanje knjige (ADD) - SADA RADI!**
```
1. Pokreni aplikaciju
2. Klikni na "+" dugme
3. Popuni formu:
   - Title: "The Hobbit"
   - Author: "J.R.R. Tolkien"
   - Pages: 310
   - Price: 14.99
4. Klikni "Add"
5. ✅ Toast: "Added Successfully!"
6. ✅ ODMAH se vraćaš na MainActivity
7. ✅ "The Hobbit" je u listi! 🎉
```

### **TEST 2: Ažuriranje knjige (UPDATE) - SADA RADI!**
```
1. Vidiš listu sa knjigama
2. Klikni na red "The Hobbit"
3. Otvara se forma popunjena sa starim podacima
4. Menjam Pages: 310 → 320
5. Klikni "Update"
6. ✅ Toast: "Updated Successfully!"
7. ✅ ODMAH se vraćaš na MainActivity
8. ✅ "The Hobbit" ima 320 stranica! 🎉
```

### **TEST 3: Brisanje knjige (DELETE) - SADA RADI!**
```
1. Vidiš listu sa knjigama
2. Klikni na red "The Hobbit"
3. Klikni "Delete" dugme (crveno)
4. ✅ Toast: "Deleted Successfully!"
5. ✅ ODMAH se vraćaš na MainActivity
6. ✅ "The Hobbit" je obrisana! 🎉
```

### **TEST 4: Error Handling**
```
1. Dodaj novu knjigu
2. U Fields unesi "abc" za Pages
3. Klikni "Add"
4. ✅ Toast: "Pages and Price must be numbers!"
5. ✅ Aplikacija se ne pada (crash) - nastavlja normalno!
```

---

## 📊 FINALNI PREGLED - KOD

### **Redosled svih komponenti sada:**

**MainActivity.java:**
```
- onCreate() → inicijalizacija UI i baze
- customAdapter = nova instanca → globalnu promenljivu
- onResume() → osvežavanje + notifyDataSetChanged() + displayData()
```

**AddActivity.java:**
```
- onCreate() → inicijalizacija polja
- onClick Add → try-catch → validacija → addBook() → finish()
```

**UpdateActivity.java:**
```
- onCreate() → getIntentData() → popunjavanje forme
- onClick Update → try-catch → validacija → updateBook() → finish()
- onClick Delete → deleteBook() → finish()
```

**MyDatabaseHelper.java:**
```
- onCreate() → CREATE TABLE
- addBook() → INSERT + Toast
- updateBook() → UPDATE + Toast
- deleteBook() → DELETE + Toast
- readAllData() → SELECT *
```

**CustomAdapter.java:**
```
- onClick na red → Intent sa 5 vrednosti → UpdateActivity
- onBindViewHolder() → popunjavanje reda
- notifyDataSetChanged() → osvežavanje iz MainActivity
```

---

**Napravljeno:** June 2026  
**Verzija:** 2.1 (Kompletan CRUD - Sve ispravljeno!)  
**Status:** ✅ Potpuno Funkcionalno  
**Autor:** Dijital Developer  
**Jezik:** Serbian (srpski)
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

## ✏️ Kako Izmeniti Knjigu (UPDATE) - KORAK PO KORAK

### 1️⃣ **Nalaziš se na glavnom ekranu sa listom knjiga**
   - Vidim sve knjige koje sam do sada dodao
   - Svaka knjiga je prikazana kao red sa naslovna, autorom, brojem stranica i cenom

### 2️⃣ **Klikneš na BILO KOJI RED (red sa knjigom)**
   - Click listener u `CustomAdapter.java` linija 47-55 se aktivira
   - Prikupljaju se svi podaci iz tog reda (ID, Title, Author, Pages, Price)
   - Intent se pravi sa `putExtra()` metodom - pošilje se 5 vrednosti
   - `UpdateActivity` se otvara

### 3️⃣ **Otvorio se ekran "Update Book"**
   - Vidiš istu formu kao za "Add", ALI ona je VEĆ POPUNJENA!
   - `getIntentData()` metoda u `UpdateActivity.java` linija 59-79 čita podatke iz Intent-a
   - EditText polja se automatski popunjavaju sa `setText()` (linija 72-75)
   - Vidim dva dugmeta: 
     - 🔵 **"Update"** dugme (plavo) za izmenu
     - 🔴 **"Delete"** dugme (crveno) za brisanje

### 4️⃣ **Menjam podatke što želim**
   - Mogu promeniti:
     - 📝 Naslov knjige
     - ✍️ Autora
     - 📄 Broj stranica
     - 💵 Cenu
   - Ili ostavim kako je bilo

### 5️⃣ **Klikneš na "Update" dugme**
   - Trigger se onClick listener u `UpdateActivity.java` linija 35-46
   - Čitaju se NOVE vrednosti iz EditText polja (sa `.trim()` za whitespace)
   - `MyDatabaseHelper.updateBook()` metoda se poziva sa:
     - ID knjige (OSTAJE ISTA!)
     - Novi title, author, pages, price

### 6️⃣ **UPDATE se dešava u bazi - BAZA RADI!**
   - 🗄️ Metoda je u `MyDatabaseHelper.java` linija 78-92
   - UPDATE komanda se pravi sa `db.update()` metodom
   - WHERE klauzula: `COLUMN_ID + "=?"` - ažurira se samo ta knjiga (po ID-u)
   - Ako je result == -1 → "Failed to update" Toast
   - Ako je uspeš → "Updated Successfully!" Toast ✅
   - **Knjiga u bazi je sada izmenjena!**

### 7️⃣ **Vraćaš se na MainActivity**
   - ALI lista JE DALJE STARA (kao i kod ADD)
   - **Rešenje:** Restartuj app ili koristi `onResume()` za osvežavanje

---

## 🗑️ Kako Obrisati Knjigu (DELETE) - KORAK PO KORAK

### 1️⃣ **Nalaziš se na ekranu "Update Book"**
   - Već si kliknuo na red da izmeniš/obrišeš

### 2️⃣ **Klikneš na "Delete" dugme (crveno)**
   - Trigger se onClick listener u `UpdateActivity.java` linija 48-54
   - `MyDatabaseHelper.deleteBook()` metoda se poziva sa ID-om knjige

### 3️⃣ **DELETE se dešava u bazi - BAZA RADI!**
   - 🗄️ Metoda je u `MyDatabaseHelper.java` linija 94-104
   - DELETE komanda se pravi sa `db.delete()` metodom
   - WHERE klauzula: `COLUMN_ID + "=?"` - briše se samo ta knjiga (po ID-u)
   - Ako je result == -1 → "Failed to delete" Toast
   - Ako je uspeš → "Deleted Successfully!" Toast ✅
   - **Knjiga je ZAUVEK OBRISANA iz baze!**

### 4️⃣ **Vraćaš se na MainActivity**
   - Lista je stara
   - **Rešenje:** Restartuj app ili osvežavanje

---

## 🔧 Detaljni Redosled Koda - UPDATE i DELETE

### **FAZA A: CLICK NA RED U LISTI**

**Fajl:** `CustomAdapter.java` - onBindViewHolder() metoda

```
Linija 47-55:   holder.itemView.setOnClickListener() se postavlja
                ├─ Intent se pravi ka UpdateActivity
                └─ putExtra() - pošinje se 5 vrednosti:
                   • "id" → book_id.get(position)
                   • "title" → book_title.get(position)
                   • "author" → book_author.get(position)
                   • "pages" → book_pages.get(position)
                   • "price" → book_price.get(position)
                   
                └─ startActivity(intent) → UpdateActivity se otvara
```

---

### **FAZA B: UČITAVANJE PODATAKA U FORMU**

**Fajl:** `UpdateActivity.java` - getIntentData() metoda

```
Linija 59-79:   getIntentData() se poziva iz onCreate()
                ├─ Proverava se da li Intent ima sve 5 vrednosti
                │  getIntent().hasExtra("id"), hasExtra("title"), itd.
                │
                ├─ Ako ima - čita se sve:
                │  String id = getIntent().getStringExtra("id")
                │  String title = getIntent().getStringExtra("title")
                │  ... itd za sve 5
                │
                └─ findViewById() i setText() - popunjava se forma!
                   title_input.setText(title) ← Pre-popuni naslov
                   author_input.setText(author) ← Pre-popuni autora
                   pages_input.setText(pages) ← Pre-popuni stranice
                   price_input.setText(price) ← Pre-popuni cenu
```

---

### **FAZA C: UPDATE KNJIGE - KLIK NA "UPDATE" DUGME**

**Fajl:** `UpdateActivity.java` - onClick listener

```
Linija 35-46:   onClick listener na buttonUpdate
                ├─ Pravi novi MyDatabaseHelper
                └─ Poziva: myDB.updateBook(id,
                            title_input.getText().toString().trim(),
                            author_input.getText().toString().trim(),
                            Integer.parseInt(pages_input.getText().toString().trim()),
                            Double.parseDouble(price_input.getText().toString().trim()))
```

**Fajl:** `MyDatabaseHelper.java` - updateBook() metoda

```
Linija 78:      Dobija writable pristup bazi: getWritableDatabase()
Linija 79:      Pravi ContentValues objekat
Linija 81-84:   Stavlja NOVE vrednosti u ContentValues:
                cv.put(COLUMN_TITLE, title) ← NOVA vrednost
                cv.put(COLUMN_AUTHOR, author) ← NOVA vrednost
                cv.put(COLUMN_PAGES, pages) ← NOVA vrednost
                cv.put(COLUMN_PRICE, price) ← NOVA vrednost

Linija 86:      db.update(TABLE_NAME, cv, COLUMN_ID + "=?", new String[]{id})
                ↳ Pronalazi red gde je _id == id
                ↳ Zamenjuje vrednosti sa novim iz ContentValues
                ↳ Rezultat: 1 (ako je OK) ili -1 (ako greška)

Linija 87-91:   Ako result == -1 → "Failed to update" Toast
                Inače → "Updated Successfully!" Toast ✅
```

---

### **FAZA D: DELETE KNJIGE - KLIK NA "DELETE" DUGME**

**Fajl:** `UpdateActivity.java` - onClick listener

```
Linija 48-54:   onClick listener na buttonDelete
                ├─ Pravi novi MyDatabaseHelper
                └─ Poziva: myDB.deleteBook(id)
                           (samo ID se prosleđuje!)
```

**Fajl:** `MyDatabaseHelper.java` - deleteBook() metoda

```
Linija 95:      Dobija writable pristup bazi: getWritableDatabase()
Linija 96:      db.delete(TABLE_NAME, COLUMN_ID + "=?", new String[]{id})
                ↳ Pronalazi red gde je _id == id
                ↳ Briše taj red ZAUVEK iz baze!
                ↳ Rezultat: 1 (ako je OK) ili -1 (ako greška)

Linija 97-101:  Ako result == -1 → "Failed to delete" Toast
                Inače → "Deleted Successfully!" Toast ✅
```

---

## 💾 KAKO FUNKCIONIŠE SQLite UPDATE i DELETE

### **UPDATE komanda:**

```sql
-- POČETNA BAZA
SELECT * FROM my_library;
-- | _id | title          | author           | pages | price |
-- | 1   | Vlad the Imp.. | Steven Runciman  | 200   | 19.99 |

-- UPDATE komanda (kada klikneš Update)
UPDATE my_library 
SET title='Vlad the Impaler (2nd Edition)', 
    author='Steven Runciman', 
    pages=250, 
    price=24.99 
WHERE _id = 1;

-- POSLE UPDATE
SELECT * FROM my_library;
-- | _id | title                    | author           | pages | price |
-- | 1   | Vlad the Impaler (2nd..) | Steven Runciman  | 250   | 24.99 |
```

### **DELETE komanda:**

```sql
-- PRE DELETE
SELECT * FROM my_library;
-- | _id | title    | author | pages | price |
-- | 1   | Book 1   | Author | 200   | 19.99 |
-- | 2   | Book 2   | Author | 300   | 29.99 |

-- DELETE komanda (kada klikneš Delete)
DELETE FROM my_library WHERE _id = 1;

-- POSLE DELETE - BOOK 1 JE OBRISANA!
SELECT * FROM my_library;
-- | _id | title    | author | pages | price |
-- | 2   | Book 2   | Author | 300   | 29.99 |
```

---

## 🎨 UI LAYOUT - UPDATE EKRAN

```
┌──────────────────────────────────────┐
│       📋 Update Book (Toolbar)       │
├──────────────────────────────────────┤
│                                      │
│  📝 Book Title (EditText - popunjeno)│
│  ✍️ Book Author (EditText - popunjeno) │
│  📄 Number of Pages (EditText - popu..)│
│  💵 Book Price (EditText - popunjeno) │
│                                      │
│  [  Update  ]  [  Delete  ]         │
│   (plavo)       (crveno)             │
│                                      │
└──────────────────────────────────────┘
```

---

## 🚀 Redosled Kompletan - ADD, UPDATE, DELETE

```
POČETAK:
┌─────────────────────────────────────────────────┐
│ MainActivity sa listom knjiga                   │
│ ┌────────────┬────────────┬────────────┐        │
│ │ Book 1     │ Book 2     │ Book 3     │        │
│ └────────────┴────────────┴────────────┘        │
└─────────────────────────────────────────────────┘
           │
           ├─ Klik na "+"
           │  └─→ AddActivity (prazna forma)
           │      └─→ User unese podatke
           │          └─→ Klik "Add"
           │              └─→ INSERT u bazu
           │                  └─→ Nazad na MainActivity
           │                      └─→ 📌 Lista JE STARA!
           │
           └─ Klik na red (Book 1)
              └─→ CustomAdapter onClick (linija 47-55)
                  └─→ Intent sa 5 vrednosti
                      └─→ UpdateActivity (forma popunjena!)
                          ├─ Klik Update
                          │  └─→ UPDATE u bazi
                          │      └─→ Toast "Updated Successfully!"
                          │          └─→ Nazad na MainActivity
                          │              └─→ 📌 Lista JE STARA!
                          │
                          └─ Klik Delete
                             └─→ DELETE iz baze
                                 └─→ Toast "Deleted Successfully!"
                                     └─→ Nazad na MainActivity
                                         └─→ 📌 Lista JE STARA!
                                             └─→ Book 1 je ZAUVEK obrisana
```

---

## ⚠️ Važne Napomene - UPDATE i DELETE

### **Problem: Lista se ne ažurira posle Update/Delete**
- **Razlog:** `displayData()` se poziva samo jednom u `onCreate()`
- **Rešenje:** Implementiraj `onResume()` u MainActivity da pozove `displayData()` ponovo
  ```java
  @Override
  protected void onResume() {
      super.onResume();
      displayData(); // Osvežiti podatke svaki put kad se vratiš
  }
  ```

### **Problem: Ne mogu da obrišem bez Update**
- **Razlog:** UPDATE i DELETE dugmeta su na istoj aktivnosti
- **Rešenje:** Korisnik može prvo da izmeni, pa onda obriše ako želi

### **Problem: WHERE _id = ? ne radi**
- **Razlog:** Pogrešan format WHERE klauzule
- **Rešenje:** Koristi `COLUMN_ID + "=?"` sa new String[]{id} kao parametrom

---

## 🧪 KOMPLETAN TEST - KAK TESTIRATI SVE FUNKCIONALNOSTI

### **TEST 1: Dodavanje knjige (ADD)**
```
1. Pokreni aplikaciju
2. Klikni na "+" dugme u donjem desnom uglu
3. Popuni formu:
   - Title: "The Hobbit"
   - Author: "J.R.R. Tolkien"
   - Pages: 310
   - Price: 14.99
4. Klikni "Add"
5. Vidiš Toast: "Added Successfully!"
6. Vratiš se na MainActivity
7. ✅ Sa onResume() - lista se AUTOMATSKI osvežava!
8. ✅ "The Hobbit" se pojavljuje u listi!
```

### **TEST 2: Ažuriranje knjige (UPDATE)**
```
1. Vidiš listu sa knjigama (ako nema, prvo dodaj neke)
2. Klikni na red "The Hobbit"
3. Otvorio se ekran "Update Book"
4. Forma je već popunjena sa starim podacima
5. Menjam samo jednu vrednost, npr. Pages: 310 → 320
6. Klikni "Update" dugme
7. Vidiš Toast: "Updated Successfully!"
8. Vratiš se na MainActivity - AUTOMATSKI se osvežava sa onResume()!
9. ✅ "The Hobbit" sada ima 320 stranica!
```

### **TEST 3: Brisanje knjige (DELETE)**
```
1. Vidiš listu sa knjigama
2. Klikni na red "The Hobbit"
3. Otvorio se ekran "Update Book"
4. Klikni "Delete" dugme (crveno)
5. Vidiš Toast: "Deleted Successfully!"
6. Vratiš se na MainActivity
7. ✅ "The Hobbit" JE ZAUVEK OBRISANA iz baze!
```

### **TEST 4: Više knjiga**
```
1. Dodaj nekoliko knjiga:
   - "1984" - George Orwell - 328 - 13.99
   - "Fiesta" - Ernest Hemingway - 226 - 12.99
   - "Stranac" - Albert Camus - 154 - 11.99

2. Svaki put kad dodaš, vidiš Toast "Added Successfully!"

3. AUTOMATSKI osvežavanje sa onResume()!

4. ✅ Lista treba da prikaže SVE knjige (3+ reda)

5. Klikni na red, izmeni podatke, klikni Update

6. Vratiš se - lista se AUTOMATSKI osvežava sa NEW UPDATED podacima!

7. Klikni na drugi red, klikni Delete

8. Vratiš se - ta knjiga je obrisana i nije u listi!
```

---

## 📱 FINALNI PREGLED - KOMPLETNA ARHITEKTURA

```
                     ┌────────────────────────┐
                     │   SQLITE DATABASE      │
                     │   my_library.db        │
                     │ ─────────────────────  │
                     │ _id  │ title  │ author │
                     │ ──────────────────────│
                     │  1  │ Book 1 │ Auth 1 │
                     │  2  │ Book 2 │ Auth 2 │
                     │  3  │ Book 3 │ Auth 3 │
                     └────────────────────────┘
                               ▲
                               │ CREATE, READ, UPDATE, DELETE
                               │
                     ┌─────────┴──────────┐
                     │ MyDatabaseHelper   │
                     │ ───────────────────│
                     │ onCreate()         │ PRAVI TABELU
                     │ addBook()          │ INSERT
                     │ readAllData()      │ SELECT
                     │ updateBook()       │ UPDATE
                     │ deleteBook()       │ DELETE
                     └─────────┬──────────┘
                               │
                   ┌───────────┼───────────┐
                   │           │           │
            ┌──────▼────┐  ┌───▼────┐  ┌──▼─────────┐
            │MainActivity│  │AddActivity       │ UpdateActivity│
            │ ──────────  │  │─────────────  │ ─────────────│
            │ Prikaži     │  │   Forma za   │  │ Forma za │
            │ listu       │  │   dodavanje  │  │ izmenu i  │
            │             │  │              │  │ brisanje  │
            │ onResume()  │  │ onClick Add  │  │           │
            │ osvežava!  │  │ putExtra()   │  │ onClick Upd│
            │             │  │              │  │ onClick Del│
            └──────┬────┘  └────┬────┘  └──┬─────────┘
                   │            │          │
                   └────────────┼──────────┘
                                │
                        ┌───────▼────────┐
                        │ CustomAdapter  │
                        │ ─────────────  │
                        │ onCreateHolder │ Napravi red
                        │ onBindViewHolder│ Popuni red sa podacima
                        │ onClick Listener│ OTVARA UpdateActivity
                        └────────────────┘
                                │
                        ┌───────▼────────┐
                        │  RecyclerView  │
                        │                │
                        │ ┌────────────┐ │
                        │ │ Book 1     │ ◄─── KLIK → UpdateActivity
                        │ ├────────────┤ │
                        │ │ Book 2     │ ◄─── KLIK → UpdateActivity
                        │ ├────────────┤ │
                        │ │ Book 3     │ ◄─── KLIK → UpdateActivity
                        │ └────────────┘ │
                        └────────────────┘
```

---

## 🎓 Zaključak

