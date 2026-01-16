import java.util.*;

public class Main {
    public static void main(String[] args) {
        // === Университет ===
        University uni = new University();
        uni.setName("Воронежский государственный университет");
        uni.setNumberOfEmployees(0);

        // === Факультет ===
        Faculty fkn = new Faculty();
        fkn.setName("Факультет компьютерных наук");

        // === Декан (сотрудник) ===
        Employee dean = new Employee();
        dean.setSocialSecurityNumber(12345);
        dean.setName("Иванов Иван Иванович");
        dean.setEmail("dean@vsu.ru");
        fkn.setDean(dean);

        // === Кафедра ===
        Institute itDept = new Institute();
        itDept.setName("Кафедра ИТ");
        itDept.setAddress("Университетская пл., 1");

        List<Institute> facultiesInstitutes = new ArrayList<>();
        facultiesInstitutes.add(itDept);
        fkn.setInstitutes(facultiesInstitutes);

        // === Научный сотрудник ===
        Research researchStaff = new Research();
        researchStaff.setSocialSecurityNumber(67890);
        researchStaff.setName("Петров Пётр Петрович");
        researchStaff.setEmail("petrov@vsu.ru");
        researchStaff.setResearchArea("Искусственный интеллект");

        // Прикрепляем к кафедре
        List<Institute> staffInstitutes = new ArrayList<>();
        staffInstitutes.add(itDept);
        researchStaff.setInstitutes(staffInstitutes);

        // === Проект ===
        Project aiProject = new Project();
        aiProject.setName("AI-2026");
        aiProject.setStartingDate("2026-01-01");
        aiProject.setEndDate("2026-12-31");

        // Связываем сотрудника с проектом (с часами)
        List<Project> projects = new ArrayList<>();
        projects.add(aiProject);
        researchStaff.setProjects(projects);

        List<Integer> hours = new ArrayList<>();
        hours.add(20); // 20 часов на проект AI-2026
        researchStaff.setHours(hours);

        // === Преподаватель (тот же человек, что и научный сотрудник) ===
        Lecturer lecturer = new Lecturer();
        lecturer.setSocialSecurityNumber(researchStaff.getSocialSecurityNumber());
        lecturer.setName(researchStaff.getName());
        lecturer.setEmail(researchStaff.getEmail());
        lecturer.setResearchArea(researchStaff.getResearchArea());

        // === Курс ===
        Course course = new Course();
        course.setUniqueNumber(101);
        course.setName("Основы ИИ");
        course.setWeeklyDuration(4);

        List<Course> courses = new ArrayList<>();
        courses.add(course);
        lecturer.setCourses(courses);

        // === ВЫВОД ===
        System.out.println("=== Университет ===");
        System.out.println("Название: " + uni.getName());
        System.out.println();

        System.out.println("=== Факультет ===");
        System.out.println("Название: " + fkn.getName());
        System.out.println("Декан: " + fkn.getDean().getName());
        System.out.println();

        System.out.println("=== Кафедра ===");
        System.out.println("Название: " + itDept.getName());
        System.out.println("Адрес: " + itDept.getAddress());
        System.out.println();

        System.out.println("=== Научный сотрудник ===");
        System.out.println("Имя: " + researchStaff.getName());
        System.out.println("Область исследований: " + researchStaff.getResearchArea());

        // Вывод проектов с часами
        System.out.println("Проекты:");
        for (int i = 0; i < researchStaff.getProjects().size(); i++) {
            Project p = researchStaff.getProjects().get(i);
            int h = researchStaff.getHours().get(i);
            System.out.println("  - " + p.getName() + " (" + h + " ч/нед)");
        }
        System.out.println();

        System.out.println("=== Курс ===");
        System.out.println("ID: " + course.getUniqueNumber());
        System.out.println("Название: " + course.getName());
        System.out.println("Часов в неделю: " + course.getWeeklyDuration());
    }
}