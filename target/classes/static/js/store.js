/* ==========================================================================
   AURELIUS COLLEGE PORTAL — APPLICATION STORE & STATE
   ========================================================================== */

import { INITIAL_DATA } from './data.js';

const STORAGE_KEY = 'aurelius_portal_state_v1';
const THEME_KEY = 'aurelius_portal_theme';
const AUTH_KEY = 'aurelius_portal_auth_user';

class AppStore {
  constructor() {
    this.listeners = new Set();
    this.state = this.loadState();
    this.theme = localStorage.getItem(THEME_KEY) || 'dark';
    this.currentUser = this.loadAuthUser();
    this.applyTheme(this.theme);
  }

  loadAuthUser() {
    try {
      const saved = localStorage.getItem(AUTH_KEY);
      if (saved) return JSON.parse(saved);
    } catch (e) {
      console.warn('Failed to load auth user', e);
    }
    return null; // Null means unauthenticated (shows login page)
  }

  login(role, email) {
    const demoUser = this.state.demoAccounts[role] || this.state.demoAccounts['admin'];
    this.currentUser = {
      ...demoUser,
      email: email || demoUser.email
    };
    try {
      localStorage.setItem(AUTH_KEY, JSON.stringify(this.currentUser));
    } catch (e) {
      console.warn(e);
    }
    this.notify();
    return this.currentUser;
  }

  signup(userData) {
    const role = userData.role || 'student';
    const initials = userData.name ? userData.name.split(' ').map(n => n[0]).join('').substring(0, 2).toUpperCase() : 'US';
    this.currentUser = {
      id: `usr-${Date.now()}`,
      email: userData.email,
      role: role,
      name: userData.name,
      title: role === 'student' ? 'Undergraduate Student' : role === 'faculty' ? 'Instructor' : 'Administrator',
      initials: initials,
      department: userData.department || 'Computer Science',
      year: userData.year || '1st Year',
      gpa: '3.50',
      attendance: 95,
      creditsCompleted: 0,
      totalCreditsRequired: 120,
      avatarColor: role === 'faculty' ? '#1e3a8a' : role === 'student' ? '#065f46' : '#334155'
    };
    try {
      localStorage.setItem(AUTH_KEY, JSON.stringify(this.currentUser));
    } catch (e) {
      console.warn(e);
    }
    this.notify();
    return this.currentUser;
  }

  logout() {
    this.currentUser = null;
    try {
      localStorage.removeItem(AUTH_KEY);
    } catch (e) {
      console.warn(e);
    }
    this.notify();
  }

  switchRole(role) {
    return this.login(role);
  }

  getCurrentUser() {
    return this.currentUser;
  }

  isAuthenticated() {
    return this.currentUser !== null;
  }

  getFacultyAttendanceRoster(date) {
    const portal = this.state.facultyPortal;
    if (!portal || !portal.liveAttendanceRoster) return [];
    const selectedDate = date || portal.selectedAttendanceDate || '2026-08-14';
    portal.selectedAttendanceDate = selectedDate;
    portal.attendanceHistory = portal.attendanceHistory || {};
    if (!portal.attendanceHistory[selectedDate]) {
      portal.attendanceHistory[selectedDate] = JSON.parse(JSON.stringify(portal.liveAttendanceRoster));
    }
    return portal.attendanceHistory[selectedDate];
  }

  markLiveAttendance(studentId, newStatus, date) {
    const roster = this.getFacultyAttendanceRoster(date);
    const student = roster.find(s => s.studentId === studentId);
    if (student) {
      student.status = newStatus;
      this.saveState();
    }
  }

  saveFacultyAttendance(date) {
    this.getFacultyAttendanceRoster(date);
    this.saveState();
  }

  loadState() {
    try {
      const saved = localStorage.getItem(STORAGE_KEY);
      if (saved) {
        return JSON.parse(saved);
      }
    } catch (e) {
      console.warn('Failed to load state from localStorage', e);
    }
    return JSON.parse(JSON.stringify(INITIAL_DATA));
  }

  saveState() {
    try {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(this.state));
    } catch (e) {
      console.warn('Failed to save state to localStorage', e);
    }
    this.notify();
  }

  resetToDefault() {
    this.state = JSON.parse(JSON.stringify(INITIAL_DATA));
    this.saveState();
  }

  subscribe(listener) {
    this.listeners.add(listener);
    return () => this.listeners.delete(listener);
  }

  notify() {
    for (const listener of this.listeners) {
      try {
        listener(this.state);
      } catch (err) {
        console.error('Error in store listener:', err);
      }
    }
  }

  /* ========================================================================
     THEME MANAGEMENT
     ======================================================================== */
  toggleTheme() {
    this.theme = this.theme === 'dark' ? 'light' : 'dark';
    this.applyTheme(this.theme);
    localStorage.setItem(THEME_KEY, this.theme);
    this.notify();
    return this.theme;
  }

  applyTheme(theme) {
    document.documentElement.setAttribute('data-theme', theme);
  }

  getTheme() {
    return this.theme;
  }

  /* ========================================================================
     STUDENT CRUD
     ======================================================================== */
  addStudent(student) {
    const initials = student.name.split(' ').map(n => n[0]).join('').substring(0, 2).toUpperCase() || 'ST';
    const newStudent = {
      ...student,
      id: student.studentId || `STU${String(this.state.students.length + 1).padStart(3, '0')}`,
      studentId: student.studentId || `STU${String(this.state.students.length + 1).padStart(3, '0')}`,
      initials,
      attendance: Number(student.attendance) || 90,
      gpa: Number(student.gpa).toFixed(2) || '3.50',
      status: student.status || 'active'
    };
    this.state.students.unshift(newStudent);
    
    // Update KPI Total Students
    const kpi = this.state.dashboardKPIs.find(k => k.id === 'students');
    if (kpi) {
      kpi.raw += 1;
      kpi.value = kpi.raw.toLocaleString();
    }

    this.saveState();
    return newStudent;
  }

  updateStudent(studentId, updatedData) {
    const index = this.state.students.findIndex(s => s.studentId === studentId || s.id === studentId);
    if (index !== -1) {
      const initials = updatedData.name ? updatedData.name.split(' ').map(n => n[0]).join('').substring(0, 2).toUpperCase() : this.state.students[index].initials;
      this.state.students[index] = {
        ...this.state.students[index],
        ...updatedData,
        initials
      };
      this.saveState();
      return this.state.students[index];
    }
    return null;
  }

  deleteStudent(studentId) {
    this.state.students = this.state.students.filter(s => s.studentId !== studentId && s.id !== studentId);
    const kpi = this.state.dashboardKPIs.find(k => k.id === 'students');
    if (kpi && kpi.raw > 0) {
      kpi.raw -= 1;
      kpi.value = kpi.raw.toLocaleString();
    }
    this.saveState();
  }

  /* ========================================================================
     COURSE CRUD
     ======================================================================== */
  addCourse(course) {
    const deptClassMap = {
      'Computer Science': 'badge-dept-cs',
      'Engineering': 'badge-dept-eng',
      'Business': 'badge-dept-bus',
      'Sciences': 'badge-dept-sci',
      'Humanities': 'badge-dept-hum',
      'Medicine': 'badge-dept-med'
    };

    const newCourse = {
      ...course,
      id: course.code,
      code: course.code.toUpperCase(),
      enrolled: Number(course.enrolled) || 30,
      credits: course.credits.endsWith('cr') ? course.credits : `${course.credits} cr`,
      badgeClass: deptClassMap[course.department] || 'badge-category'
    };

    this.state.courses.push(newCourse);
    const kpi = this.state.dashboardKPIs.find(k => k.id === 'courses');
    if (kpi) {
      kpi.raw += 1;
      kpi.value = kpi.raw.toLocaleString();
    }

    this.saveState();
    return newCourse;
  }

  updateCourse(courseCode, updatedData) {
    const index = this.state.courses.findIndex(c => c.code === courseCode || c.id === courseCode);
    if (index !== -1) {
      this.state.courses[index] = {
        ...this.state.courses[index],
        ...updatedData
      };
      this.saveState();
      return this.state.courses[index];
    }
    return null;
  }

  deleteCourse(courseCode) {
    this.state.courses = this.state.courses.filter(c => c.code !== courseCode && c.id !== courseCode);
    const kpi = this.state.dashboardKPIs.find(k => k.id === 'courses');
    if (kpi && kpi.raw > 0) {
      kpi.raw -= 1;
      kpi.value = kpi.raw.toLocaleString();
    }
    this.saveState();
  }

  /* ========================================================================
     ANNOUNCEMENT CRUD
     ======================================================================== */
  addAnnouncement(announcement) {
    const newAnnouncement = {
      ...announcement,
      id: `ann-${Date.now()}`,
      date: announcement.date || 'Aug 14, 2026',
      author: announcement.author || 'Academic Office',
      priority: announcement.priority || 'medium',
      category: announcement.category || 'Examinations'
    };
    this.state.announcements.unshift(newAnnouncement);
    this.saveState();
    return newAnnouncement;
  }

  updateAnnouncement(id, updatedData) {
    const index = this.state.announcements.findIndex(a => a.id === id);
    if (index !== -1) {
      this.state.announcements[index] = {
        ...this.state.announcements[index],
        ...updatedData
      };
      this.saveState();
      return this.state.announcements[index];
    }
    return null;
  }

  deleteAnnouncement(id) {
    this.state.announcements = this.state.announcements.filter(a => a.id !== id);
    this.saveState();
  }

  /* ========================================================================
     NOTIFICATIONS
     ======================================================================== */
  markAllNotificationsRead() {
    this.state.notifications.forEach(n => n.unread = false);
    this.state.meta.unreadNotifications = 0;
    this.saveState();
  }
}

export const store = new AppStore();
