# Aurelius — Interactive College Management Portal

A high-performance, pixel-perfect web application extracted from the Figma design (`Interactive-College-Management-Page`), featuring deep Dark and Light modes, responsive layouts, native SVG interactive charts, and complete CRUD functionality.

---

## 🎨 Design & Aesthetic Features

- **Collegiate Dark Theme (Figma Default)**: Deep slate/navy tones (`#0c1017`, `#111722`, `#161e2e`) with warm gold/amber brand accents (`#f59e0b` / `#fbbf24`), subtle borders, and glowing elevation.
- **Light Theme Switcher**: Refined academic paper styling (`#f8fafc` / `#ffffff`) with crisp typography and tailored contrast tokens, switchable anytime via the top bar icon.
- **High-Contrast Editorial Typography**: Playfair Display serif headers paired with Plus Jakarta Sans body and tabular JetBrains Mono metrics.
- **Interactive SVG Data Visualizations**:
  - **Enrollment Trend Area Chart**: Smooth bezier curves with gradient area fill and interactive data point tooltips.
  - **Grade Distribution Donut Chart**: Multi-segment SVG donut with hover breakdowns and legend metrics.
  - **Department Attendance Horizontal Bars**: Smooth gradient progress bars.
  - **Weekly Attendance Bar Chart**: Interactive weekly attendance tracking.

---

## 📂 Project Structure

```
aurelius-college-portal/
├── index.html            # Master semantic HTML structure & modal dialogs
├── css/
│   ├── tokens.css        # Dark & Light theme tokens, color systems, typography
│   ├── base.css          # Reset, Google Fonts imports, custom scrollbars
│   ├── layout.css        # Sidebar, topbar, responsive shell
│   ├── components.css    # Cards, buttons, tables, badges, pills, modals, toasts
│   └── charts.css        # SVG chart graphics & tooltip animations
├── js/
│   ├── data.js           # Exact mock dataset matching Figma design
│   ├── store.js          # Reactive state store with LocalStorage persistence
│   ├── charts.js         # Native SVG chart renderers
│   ├── components.js     # Modal management, Toast notifications, CSV export
│   ├── views.js          # View renderers for all 7 portal sections
│   └── app.js            # Main application controller, routing & event wiring
└── README.md             # Project documentation
```

---

## 🚀 Key Modules & Interactive Views

1. **Dashboard**: Top 4 KPI metric cards, Enrollment Trend curve, Grade Distribution donut, Department Attendance bars, and Recent Announcements list.
2. **Courses**: 6 course cards (CS401, ENG301, BUS201, PHY201, HUM101, MED401) with credit badges, instructor details, enrollment counts, schedule info, department filtering, search, and "Add Course" modal.
3. **Students**: Roster table with student avatars, department, year, GPA, colored attendance percentages, status badges (`active`, `warning`, `at-risk`), action buttons (edit, delete), search, department filter, CSV export, and "Add Student" modal.
4. **Attendance**: Course selector pills (`CS401`, `ENG301`, etc.), summary metrics card, weekly attendance bar chart, student attendance records table, and CSV export.
5. **Announcements**: Category pills (`All`, `Examinations`, `Facilities`, `Events`, `Financial`, `Infrastructure`), priority badges (`high`, `medium`), left border highlights, and complete CRUD (Create, Edit, Delete).
6. **Grades & Schedule**: Full supporting views for GPA distributions, honor rolls, and master lecture timetables.
7. **Global Utilities**:
   - 🌓 **Dark / Light Mode Toggle** (persisted in LocalStorage)
   - 🔍 **Quick Search** (`⌘K` / `Ctrl+K`)
   - 🔔 **Notifications Popover** with unread count badge ("5") and "Mark all as read"
   - 📋 **One-Click CSV Export** for students, attendance, and grades
   - 💬 **Toast Notification System** for all actions
   - 📐 **Collapsible Sidebar** with icon-only compact mode

---

## 🖥️ How to Run Locally

You can open `index.html` directly in any web browser, or serve it using any local web server:

```bash
# Using Python
python -m http.server 3000

# Using Node / npx (e.g. serve or live-server)
npx serve .
```

Then visit `http://localhost:3000` in your browser.
