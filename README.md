# 🇩🇿 Algerian Academic Apps (BAC & LMD)

An open-source collection of dedicated Android applications built for Algerian students to simplify grade and GPA calculations.

---

## 📂 Apps in this Repository

### 1. [`CS-GPA/`](./CS-GPA) — University GPA Calculator (CS / LMD Edition)
A clean, fast Android application for **Computer Science (LMD)** students to calculate semester GPA and earned credits across **L1, L2, L3, M1, and M2**.

#### ✨ Key Features
- **⚡ Real-Time Calculation (`TextWatcher`):** Automatically recalculates both **GPA** and **total earned Credits** instantaneously as you type—no "Calculate" button needed.
- **🛡️ Smart Input Validation:** Built-in validation checks every grade in real time; if a value exceeds **20**, the field is automatically cleared to prevent calculation errors.
- **📚 Complete LMD Curriculum Support:** Organized by academic year (**First Year L1** through **Master 2 M2**) with a **Bottom Sheet** menu to pick your semester (`S1`–`S6`, etc.).
- **🧮 Accurate Weighting System:** Displays each module's **Coefficient** and **Credit**, showing only the required input fields (**Exam**, **TD**, **TP**).
- **🎨 Clean Material UI:** Minimalist design built with `MaterialCardView`, custom rounded icons, and a numeric keyboard optimized for rapid entry.

#### 🛠️ Tech Stack
- **Language:** Java
- **UI & Layout:** XML, Material Components (`MaterialCardView`, `BottomSheetDialog`, `ConstraintLayout`)
- **Build System:** Gradle (Kotlin DSL)
- **IDE:** Android Studio

---

### 2. BAC GPA Calculator *(Coming Soon)*
A dedicated app for calculating Algerian Baccalaureate (BAC) averages.

---

## 📱 Screenshots (`CS-GPA`)

| Home Screen | Semester Selection | GPA Calculation |
| :---: | :---: | :---: |
| <!-- اسحب صورة الشاشة الرئيسية هنا --> | <!-- اسحب صورة اختيار الفصل هنا --> | <!-- اسحب صورة شاشة الحساب هنا --> |

---

## 🚀 Getting Started

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/CCHABANE/Algerian-Academic-Apps-.git](https://github.com/CCHABANE/Algerian-Academic-Apps-.git)
