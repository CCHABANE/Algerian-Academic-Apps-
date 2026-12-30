# 🎓 University GPA Calculator (CS / LMD Edition)

A clean, lightweight Android application designed for **Computer Science (LMD)** students to calculate their semester GPA and earned credits quickly and accurately across **L1, L2, L3, M1, and M2**.

Built with **Material Design 3** components, the app eliminates the need for a "Calculate" button by computing results instantly as you type.

---

##  Features

- ** Real-Time Calculation (`TextWatcher`):** Automatically recalculates both the **semester GPA** and **total earned credits** instantaneously on every keystroke.
- ** Automatic Grade Validation (0–20):** Validates input in real time; any grade entered above **20** is automatically cleared to prevent calculation mistakes.
- ** Full LMD Curriculum Structure:** Supports academic years from **First Year (L1)** through **Master 2 (M2)**, with a **Bottom Sheet** dialog for fast semester selection (e.g., `S1`, `S2`, `S4`).
- ** Accurate Module Weighting:** Each module card clearly shows its **Coefficient** and **Credit**, displaying only the applicable fields (**Exam**, **TD**, **TP**).
- ** Clean Material UI:** Minimalist layout using `MaterialCardView`, rounded year icons, and a numeric keyboard optimized for fast data entry.

---

##  Screenshots

<table>
  <tr>
    <th align="center">Home Screen</th>
    <th align="center">Semester Selection</th>
    <th align="center">GPA Calculation</th>
  </tr>
  <tr>
    <td align="center">
      <!-- ضع رابط صورة الشاشة الرئيسية هنا بدلاً من النص التالي -->
      <img src="LINK_HOME_SCREEN" alt="Home Screen" width="220" />
    </td>
    <td align="center">
      <!-- ضع رابط صورة اختيار الفصل هنا بدلاً من النص التالي -->
      <img src="LINK_SEMESTERS" alt="Semester Selection" width="220" />
    </td>
    <td align="center">
      <!-- ضع رابط صورة شاشة الحساب هنا بدلاً من النص التالي -->
      <img src="LINK_CALCULATOR" alt="GPA Calculation" width="220" />
    </td>
  </tr>
</table>

## 🛠️ Tech Stack

- **Language:** Java
- **UI & Layout:** XML, Material Components (`MaterialCardView`, `BottomSheetDialog`, `ConstraintLayout`)
- **Build System:** Gradle (Kotlin DSL)
- **IDE:** Android Studio

---

## 🚀 Getting Started

1. **Open the project in Android Studio:**
   Select the **`CS-GPA`** folder and wait for Gradle sync to finish.
2. **Run the app:**
   Connect an Android device or start an emulator, then click **Run**.

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
