public class Student {
    //properties
    double mark1;
    double mark2;
    double mark3;

    double total() {
        return mark1 + mark2 + mark3;
    }

    double average() {
        return total() / 3;
    }

    public static void TestOutPut(Student st) {
        System.out.println(st.mark1 + " - " + st.mark2 + " - " + st.mark3);
    }

    @Override
    public String toString() {
        return "Student{" +
                "mark1=" + mark1 +
                ", mark2=" + mark2 +
                ", mark3=" + mark3 +
                '}';
    }
}
